<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="common.bean.User"%>
<%@ page import="enhance.kac.rpt.rins.edit.kacrptrinsedit.action.KacRptRinsEditListAction" %>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html:html>
<head>
<title><bean:message key='LABEL.Z180A135' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
var saveStrutsAction;

/** 자동완성 변수  */
var empAc;


function loadPage() 
{		
	setForUpdate();
	goUpdate();
	
	$("input[name='rptRinsEditDTO.startDate']").blur( function(){
		setWorkTime();
	});
	$("input[name='rptRinsEditDTO.endDate']").blur( function(){
		setWorkTime();
	});
	$("input[name='rptRinsEditDTO.startTime']").blur( function(){
		setWorkTime();
	});
	$("input[name='rptRinsEditDTO.endTime']").blur( function(){
		setWorkTime();
	});

	setTitle("rptRinsEditDTO.pminslistId","rptRinsEditDTO.insDesc");
	
	
	//사원 자동완성
    empAc = new autoC({"rptRinsEditDTO.modifierName":"emp_name"});
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "rptRinsEditDTO.modifierId":"emp_id"
        ,"rptRinsEditDTO.modifierDeptDesc":"deptDesc"
        ,"rptRinsEditDTO.modifierDeptId":"dept_id"
    });
    empAc.setKeyName("rptRinsEditDTO.modifierId");
    empAc.init();
    
	if(kacRptRinsEditListForm.elements['rptRinsEditDTO.status'].value=="C")
	{
		hideBtn("CONFIRM");
		/* $('.b_confirm').hide();	 */
	}
}

function goUpdate()
{
	if(kacRptRinsEditListForm.elements['rptRinsEditDTO.statusId'].value=="C")
	{
		setDisableAll();
		$('.b_confirm').hide();
	}
	else
	{
		setEnableAll();
		$(".b_confirm").css("display","");
	}
}

function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.kacRptRinsEditListForm;
	
	goCommonTabPage(form, '' , pageId);
}

function goConfirm(){
    if(checkIsUpdate(document)){
    	//저장후 완료해주세요
       alertMessage1("<bean:message key='MESSAGE.MSG0033'/>");
    }else{
       getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG045'/>", function(result){
          if(result){
            //================================
            // 필수 항목 체크한다.
            //================================
            if(checkValidation()) return;
            //================================
            // 필수 확정항목 체크한다.
            //================================
            if(checkConfirmValidation()) return;
            if(checkRequireValue('rptRinsEditDTO.endDate','<bean:message key="LABEL.woDate"/>')) return;
            
            //작업시간이 미래라면 완료 처리 안됨
            var todayStr = getToday().split("-").join("");
            var startDate = kacRptRinsEditListForm.elements['rptRinsEditDTO.startDate'].value;
            startDate = startDate.split("-").join("");
            
            if(todayStr < startDate)
            {
               alertMessage1("<bean:message key='MESSAGE.MSG0034'/>");
               return;
            }
          }
          checkBeforeConfirm('confirm');
      });
    }
}

function checkBeforeConfirm(btnType) 
{
	if(btnType == 'confirm') {
		checkPoint();
	}
}

function checkPoint()
{
    var actionUrl = contextPath + "/kacRptRinsEditDetail.do";
    var param =  "&strutsAction=" + '<%= KacRptRinsEditListAction.RPT_RINS_EDIT_DETAIL_CHECKPOINT %>'
              +  "&" + FormQueryString(kacRptRinsEditListForm);
    XMLHttpPostVal(actionUrl, param, 'setValidCheckPoint');
}

function setValidCheckPoint(ajaxXmlDoc)
{
   isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
   if(isValid == '0' || isValid == '1')
   {
	   if (isValid == '1'){
		   // 점검항목 결과에 '이상'이 존재합니다.
		   // 유지보수일지 기입 必
		   getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.Z180.320'/>", function(result){
			   if(result){
				   goConfirmAction();
			   }else{
				   return;
			   }
		   });
	   } else {
		   goConfirmAction();
	   }
    }else{
       alertMessage1("<bean:message key='MESSAGE.MSG0112' />");
       return;
    }
}

function goConfirmAction(){
	kacRptRinsEditListForm.strutsAction.value = '<%=KacRptRinsEditListAction.RPT_RINS_EDIT_DETAIL_COMFIRM%>';
	var actionUrl = contextPath + "/kacRptRinsEditDetail.do";

	setModal('<bean:message key="MESSAGE.MSG0083"/>');

	XMLHttpPost(actionUrl, FormQueryString(kacRptRinsEditListForm), 'afterConfirm');
}

function afterConfirm(ajaxXmlDoc)
{
	kacRptRinsEditListForm.elements['rptRinsEditDTO.statusId'].value = "C";	
	valSysDirCode('rptRinsEditDTO.statusId', 'rptRinsEditDTO.status', 'INSUPD_STATUS', true);

	setDisableAll();
	$('.b_confirm').hide();
	
	closeModal();
	
	alertMessage1("<bean:message key='MESSAGE.MSG044'/>");
	
	if (parent.findGridRow)   parent.findGridRow(kacRptRinsEditListForm.elements['rptRinsEditDTO.zpminslistId'].value);
}

/**
 * 저장
 */ 
function goSave()
{
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	
	kacRptRinsEditListForm.strutsAction.value = '<%=KacRptRinsEditListAction.DETAIL_UPDATE%>';
	setWorkTime();

	var actionUrl = contextPath + "/kacRptRinsEditDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(kacRptRinsEditListForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	kacRptRinsEditListForm.elements['rptRinsEditDTO.zpminslistId'].value = kacRptRinsEditListForm.elements['rptRinsEditDTO.zpminslistId'].value;
	if (parent.findGridRow)	parent.findGridRow(kacRptRinsEditListForm.elements['rptRinsEditDTO.zpminslistId'].value,"Y");
	
	getTopPage().afterSaveAll(currentPageId);
 }
 
 /**
  * Time 세팅되고 호출되는 Callback
  */
 function afterSetTime(_name)
 {
    setWorkTime();
 }

 /**
  * Date 세팅되고 호출되는 Callback
  */
 function afterSetDate(_name)
 {
    setWorkTime();
 }

 
 function setWorkTime()
 {
		var startDate = kacRptRinsEditListForm.elements['rptRinsEditDTO.startDate'].value;
		var startTime = kacRptRinsEditListForm.elements['rptRinsEditDTO.startTime'].value;
		var endDate = kacRptRinsEditListForm.elements['rptRinsEditDTO.endDate'].value;
		var endTime = kacRptRinsEditListForm.elements['rptRinsEditDTO.endTime'].value;

	    if(startDate != "" && startTime != "" && endDate != "" && endTime != "")
	    {
	      var sDate = new Date();
	      sDate.setFullYear(startDate.substring(0,4));
	      sDate.setMonth(Number(startDate.substring(5,7)) -1);
	      sDate.setDate(startDate.substring(8,10));
	      sDate.setHours(startTime.substring(0,2));
	      sDate.setMinutes(startTime.substring(3,5));
	      var eDate = new Date();
	      eDate.setFullYear(endDate.substring(0,4));
	      eDate.setMonth(Number(endDate.substring(5,7)) -1);
	      eDate.setDate(endDate.substring(8,10));
	      eDate.setHours(endTime.substring(0,2));
	      eDate.setMinutes(Number(endTime.substring(3,5))+1);
	      var caleDate = new Date();
	      caleDate.setFullYear(endDate.substring(0,4));
	      caleDate.setMonth(Number(endDate.substring(5,7)) -1);
	      caleDate.setDate(endDate.substring(8,10));
	      caleDate.setHours(endTime.substring(0,2));
	      caleDate.setMinutes(Number(endTime.substring(3,5)));
	      
	      //종료일자가 시작일자보다 큰경우 입력 불가
	      if(sDate>caleDate)
	      {
	         kacRptRinsEditListForm.elements['rptRinsEditDTO.endTime'].value = "";
	          alertMessage1("<bean:message key='MESSAGE.MSG0110' />");
	          kacRptRinsEditListForm.elements['rptRinsEditDTO.endTime'].focus();
	          return;
	      }
	      else
	      {
	         kacRptRinsEditListForm.elements['rptRinsEditDTO.workTime'].value = setNumberFormat(getMinInterval(kacRptRinsEditListForm.elements['rptRinsEditDTO.startDate'], kacRptRinsEditListForm.elements['rptRinsEditDTO.startTime'], kacRptRinsEditListForm.elements['rptRinsEditDTO.endDate'],kacRptRinsEditListForm.elements['rptRinsEditDTO.endTime']));
	      }
	      
	    }
	 }

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/kacRptRinsEditDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="currentPageId"/>
<html:hidden property="rptRinsEditDTO.zpminslistId"/>
<html:hidden property="rptRinsEditDTO.pmId"/>
<html:hidden property="rptRinsEditDTO.filterInsId"/>
<html:hidden property="rptRinsEditDTO.filterInsId"/>
<html:hidden property="rptRinsEditDTO.filterEqLocId"/>
<html:hidden property="rptRinsEditDTO.filterDeptId"/>
<html:hidden property="rptRinsEditDTO.filterEqCtgId"/>
<html:hidden property="rptRinsEditDTO.filterEquipId"/>
<html:hidden property="rptRinsEditDTO.pmKind"/>
<html:hidden property="rptRinsEditDTO.equipId"/>
<html:hidden property="rptRinsEditDTO.insId"/>
<html:hidden property="rptRinsEditDTO.empId"/>
<html:hidden property="rptRinsEditDTO.deptId"/>
<html:hidden property="rptRinsEditDTO.modifierId"/>
<html:hidden property="rptRinsEditDTO.modifierDeptId"/>
<html:hidden property="rptRinsEditDTO.param"/>
<html:hidden property="rptRinsEditDTO.pminslistId"/>
<html:hidden property="rptRinsEditDTO.statusId"/>

	<div class="article_box" id="rptCtrl">
		<div class="form_box">
			<!-- 점검종류 -->
			<div class="field">
				<label><bean:message key="LABEL.procSubType"/></label>
				<div class="input_read">
					<html:text property="rptRinsEditDTO.pmKind" tabindex="10" readonly="true"/>
				</div>
			</div>
			<!-- 상태 -->
			<div class="field">
				<label><bean:message key="LABEL.status"/></label>
				<div class="input_read">
					<html:text property="rptRinsEditDTO.status" tabindex="20" readonly="true"/>
				</div>
			</div>
			<!-- 시설  -->
			<div class="field">
				<label><bean:message key="LABEL.equipment"/></label>
				<div class="input_read">
					<html:text property="rptRinsEditDTO.equipDesc" tabindex="30" readonly="true" />
				</div>
			</div>
			<!-- 점검명 -->
			<div class="field_long">
				<label><bean:message key="LABEL.Z180.1010"/></label>
				<div class="input_read">
					<html:text property="rptRinsEditDTO.insDesc" tabindex="40"  readonly="true"/>
				</div>
			</div>
			<!-- 점검일자 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.inspectDate"/></label>
				<div class="input_box">
					<html:text property="rptRinsEditDTO.wkorDate" tabindex="50" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 점검시작시간 -->
			<div class="field">
				<label><bean:message key="LABEL.pmiFromTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="rptRinsEditDTO.startDate" tabindex="60" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="rptRinsEditDTO.startTime" tabindex="65"/>
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			
			<!-- 점검종료시간-->
			<div class="field">
				<label class="lastcheck"><bean:message key="LABEL.pmiToTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="rptRinsEditDTO.endDate" tabindex="70" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="rptRinsEditDTO.endTime" tabindex="75" />
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			
			<!-- 점검시간(분) -->
			<div class="field">
				<label><bean:message key="LABEL.Z180.1011"/></label>
				<div class="input_box">
					<html:text property="rptRinsEditDTO.workTime" tabindex="80" styleClass="num" readonly="true" />
				</div>
			</div>
			<!-- 담당자 -->
			<div class="field">
				<label class="lastcheck"><bean:message key="LABEL.manager"/></label>
				<div class="input_box">
					<html:text property="rptRinsEditDTO.empName" tabindex="90" readonly="true" />
				</div>
			</div>			
			<!-- 담당부서 -->
			<div class="field">
				<label><bean:message key="LABEL.manageDept"/></label>
				<div class="input_read">
					<html:text property="rptRinsEditDTO.deptDesc" tabindex="100" readonly="true" />
				</div>
			</div>
			<!-- 수정자 -->
			<div class="field">
				<label class="lastcheck"><bean:message key="LABEL.Z180.1012"/></label>
				<div class="input_box">
					<html:text property="rptRinsEditDTO.modifierName" tabindex="110"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>			
			<!-- 수정부서 -->
			<div class="field">
				<label><bean:message key="LABEL.Z180.1013"/></label>
				<div class="input_read">
					<html:text property="rptRinsEditDTO.modifierDeptDesc" tabindex="120" readonly="true" />
				</div>
			</div>			
			<!-- 수정사유 -->
			<div class="field">
				<label><bean:message key="LABEL.modReason"/></label>
				<div class="input_box">
					<html:text property="rptRinsEditDTO.modifyReason" tabindex="130"/>
				</div>
			</div>
			<!-- 수정내용 -->
			<div class="field_long">
				<label><bean:message key="LABEL.Z180.1014"/></label>
				<div class="input_box">
					<html:textarea property="rptRinsEditDTO.modifyContent" styleClass="ta50" tabindex="140" />
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>