<%--===========================================================================
비행점검 본검사 결과 - 상세
author  kim21017
version $Id: workPmiFRegInsDetail.jsp,v 1.0 2015/12/04 04:13:54 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="common.bean.User"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@ page import="dream.work.pmi.list.action.WorkPmiDetailAction"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html:html>
<head>
<!-- WO # -->
<title><bean:message key='LABEL.woNo' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
var saveStrutsAction;

/** 자동완성 변수  */
var equipDescAc;
var mainMngAc;
var deptAc;
var wkCtrDescAc;

function loadPage() 
{	
	// 확정 취소 버튼 숨김
	$('.b_canconfirm').hide();
	
	setTitle("workPmiDetailDTO.pminslistId","workPmiDetailDTO.pmiDesc");
	
	setForUpdate();
	goUpdate();
	
	$("input[name='workPmiDetailDTO.endDate']").blur( function(){
		setWorkTime("workPmiDetailDTO.startDate", "workPmiDetailDTO.startTime", "workPmiDetailDTO.endDate", "workPmiDetailDTO.endTime", "workPmiDetailDTO.workTime");
    });
	$("input[name='workPmiDetailDTO.endTime']").blur( function(){
		setWorkTime("workPmiDetailDTO.startDate", "workPmiDetailDTO.startTime", "workPmiDetailDTO.endDate", "workPmiDetailDTO.endTime", "workPmiDetailDTO.workTime")
    });
	$("input[name='workPmiFInsDetailDTO.endDate']").blur( function(){
		setWorkTime("workPmiFInsDetailDTO.startDate", "workPmiFInsDetailDTO.startTime", "workPmiFInsDetailDTO.endDate", "workPmiFInsDetailDTO.endTime", "workPmiFInsDetailDTO.flyTime");
    });
	$("input[name='workPmiFInsDetailDTO.endTime']").blur( function(){
		setWorkTime("workPmiFInsDetailDTO.startDate", "workPmiFInsDetailDTO.startTime", "workPmiFInsDetailDTO.endDate", "workPmiFInsDetailDTO.endTime", "workPmiFInsDetailDTO.flyTime")
    });
	
	equipDescAc = new autoC({"workPmiDetailDTO.equipDesc":"a.description"});
    equipDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   ,"EQ_STATUS":"R+S"
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
    	"maWoResultMstrDetailDTO.equipId":"equip_id"
       ,"maWoResultMstrDetailDTO.eqLocId":"eqloc_id"
       ,"maWoResultMstrDetailDTO.eqLocDesc":"eqLocDesc"
    });
    equipDescAc.setKeyName("workPmiDetailDTO.equipId"); 
    equipDescAc.init();
    
    mainMngAc = new autoC({"workPmiDetailDTO.empDesc":"emp_name"});
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"is_join":"Y"
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setKeyName("workPmiDetailDTO.empId");
    mainMngAc.setAcResultMap({
        "workPmiDetailDTO.empId":"emp_id"
    });
    mainMngAc.init();
    
    deptAc = new autoC({"workPmiDetailDTO.deptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setKeyName("workPmiDetailDTO.deptId");
    deptAc.setAcResultMap({
        "workPmiDetailDTO.deptId":"dept_id"
    });
    deptAc.init();
    
    wkCtrDescAc = new autoC({"workPmiDetailDTO.wkCtrDesc":"description"});
    wkCtrDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    wkCtrDescAc.setTable("TAWKCTR");
    wkCtrDescAc.setAcResultMap({
        "workPmiDetailDTO.wkCtrId":"wkctr_id"
    });
    wkCtrDescAc.init();
    
    /** 작업분류*/
    acSysDesc("workPmiDetailDTO.workKindDesc","workPmiDetailDTO.workKind","WORK_KIND",true);
    acSysDesc("workPmiDetailDTO.shiftTypeDesc","workPmiDetailDTO.shiftTypeId","SHIFT_TYPE");
    acSysDesc("workPmiDetailDTO.pmPointRsltStatusDesc","workPmiDetailDTO.pmPointRsltStatus","PM_POINT_RSLT_STATUS");
    acSysDesc("workPmiDetailDTO.isLimitPass","workPmiDetailDTO.isLimitPass","IS_USE");
    //alert(workPmiDetailForm.elements['workPmiDetailDTO.pmschedStatusId'].value);
    if(workPmiDetailForm.elements['workPmiDetailDTO.pmschedStatusId'].value=="C")
	{
    	setDisableAll();
    	$(".b_canconfirm").css("display","");
    	$('.b_confirm').hide();
	}
    else
    {
    	setEnableAll();
    	$(".b_confirm").css("display","");
    	$('.b_canconfirm').hide();
    }
}

function goUpdate(){	
	workPmiDetailForm.elements['workPmiDetailDTO.pmschedStatusDesc'].readOnly="true";
	workPmiDetailForm.elements['workPmiDetailDTO.workTime'].readOnly="true";
	workPmiDetailForm.elements['workPmiFInsDetailDTO.flyTime'].readOnly="true";
	
	//예방점검기준서에 의해 생성된 작업결과는 설비를 변경하지못함.
	workPmiDetailForm.elements['workPmiDetailDTO.equipDesc'].readOnly = true;
    document.getElementById("equipDiv").className = "input_read"; 
    document.getElementById("equipPopDiv").style.display = "none";
    
    if(workPmiDetailForm.elements['workPmiDetailDTO.pmschedStatusId'].value=="C")
	{
    	setDisableAll();
    	$(".b_canconfirm").css("display","");
    	$('.b_confirm').hide();	
	}
    else
    {
    	setEnableAll();
    	$(".b_confirm").css("display","");
    	$('.b_canconfirm').hide();	
    }
}

function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.workPmiDetailForm;
	
	if(pageId == "maDocLibList" || pageId == "workPmiDocLibList")
	{	
		workPmiDetailForm.elements['maDocLibCommonDTO.objectId'].value = workPmiDetailForm.elements['workPmiCommonDTO.pminslistId'].value;
		workPmiDetailForm.elements['maDocLibCommonDTO.objectType'].value = "FLYINS";  //WORESULT
		workPmiDetailForm.elements['maDocLibCommonDTO.description'].value = workPmiDetailForm.elements['workPmiDetailDTO.pmiDesc'].value;  //제목
		goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
	}
	else
		goCommonTabPage(form, '' , pageId);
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
	
	workPmiDetailForm.strutsAction.value = '<%=WorkPmiDetailAction.WORK_PMI_DETAIL_UPDATE%>';
	
// 	setWorkTime();
	setWorkTime("workPmiDetailDTO.startDate", "workPmiDetailDTO.startTime", "workPmiDetailDTO.endDate", "workPmiDetailDTO.endTime", "workPmiDetailDTO.workTime");
	setWorkTime("workPmiFInsDetailDTO.startDate", "workPmiFInsDetailDTO.startTime", "workPmiFInsDetailDTO.endDate", "workPmiFInsDetailDTO.endTime", "workPmiFInsDetailDTO.flyTime")
	var actionUrl = contextPath + "/workPmiFRegInsDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(workPmiDetailForm), 'afterSave');
}

/**
 * Time 세팅되고 호출되는 Callback
 */
function afterSetTime(_name)
{
// 	setWorkTime();
	setWorkTime("workPmiDetailDTO.startDate", "workPmiDetailDTO.startTime", "workPmiDetailDTO.endDate", "workPmiDetailDTO.endTime", "workPmiDetailDTO.workTime");
	setWorkTime("workPmiFInsDetailDTO.startDate", "workPmiFInsDetailDTO.startTime", "workPmiFInsDetailDTO.endDate", "workPmiFInsDetailDTO.endTime", "workPmiFInsDetailDTO.flyTime")
}

/**
 * Date 세팅되고 호출되는 Callback
 */
function afterSetDate(_name)
{
	setWorkTime("workPmiDetailDTO.startDate", "workPmiDetailDTO.startTime", "workPmiDetailDTO.endDate", "workPmiDetailDTO.endTime", "workPmiDetailDTO.workTime");
	setWorkTime("workPmiFInsDetailDTO.startDate", "workPmiFInsDetailDTO.startTime", "workPmiFInsDetailDTO.endDate", "workPmiFInsDetailDTO.endTime", "workPmiFInsDetailDTO.flyTime")
// 	setWorkTime();
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	workPmiDetailForm.elements['workPmiDetailDTO.pminslistId'].value = workPmiDetailForm.elements['workPmiCommonDTO.pminslistId'].value;
	if (parent.findGridRow)	parent.findGridRow(workPmiDetailForm.elements['workPmiDetailDTO.pminslistId'].value);
	
	getTopPage().afterSaveAll(currentPageId);
	//저장후 완료버튼 보이기
	$(".b_confirm").css("display","");
	$('.b_canconfirm').hide();
 }
 
 function setWorkTime(strDate, strTime, enDate, enTime, woTime){
	var startDate = M$(strDate).value;
 	var startTime = M$(strTime).value;
 	var endDate =  M$(enDate).value;
 	var endTime =  M$(enTime).value;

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
			M$(enTime).value = "";
    		alertMessage1("<bean:message key='MESSAGE.MSG0110' />");
    		M$(enTime).focus();
    		return;
		}
		else
		{
			
			var tempTime = Math.floor((eDate.getTime() - sDate.getTime())/60000);
			
			M$(woTime).value = setNumberFormat(tempTime);
		}
		
 	}
 }
 
 /**
  * 점검항목의 모든 결과값이 들어있는지 확인.
  */
 var isValid = 0;

 function checkPoint()
 {
 	isValid=0;
 	
 	var actionUrl = contextPath + "/workPmiFRegInsDetail.do";
     var param =  "&strutsAction=" + '<%= WorkPmiDetailAction.WORK_PMI_DETAIL_CHECKPOINT %>'
               +  "&" + FormQueryString(workPmiDetailForm);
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
	workPmiDetailForm.strutsAction.value = '<%=WorkPmiDetailAction.WORK_PMI_DETAIL_COMPLETE%>';
	var actionUrl = contextPath + "/workPmiFRegInsDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(workPmiDetailForm), 'afterConfirm');
}

 /**
  * 작업완료
  */
  function goConfirm(){
 	 if(checkIsUpdate(document)){
 		 alertMessage1("<bean:message key='MESSAGE.MSG0033'/>");
 	 }else{
 		 getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0017'/>", function(result){
 			 if(result){
 				//================================
 				// 필수 항목 체크한다.
 				//================================
 				if(checkValidation()) return;
 				//================================
 				// 필수 확정항목 체크한다.
 				//================================
 				if(checkConfirmValidation()) return;
 				if(checkRequireValue('workPmiDetailDTO.endDate','<bean:message key="LABEL.woDate"/>')) return;
 				
 				//작업시간이 미래라면 완료 처리 안됨
 				var todayStr = getToday().split("-").join("");
 				var startDate = workPmiDetailForm.elements['workPmiDetailDTO.startDate'].value;
 				startDate = startDate.split("-").join("");
 				
 				if(todayStr < startDate)
 				{
 					alertMessage1("<bean:message key='MESSAGE.MSG0034'/>");
 					return;
 				}
 				checkEqLoc('confirm');
 			 }
 		});
 	 }
 }
  /**
   * 완료후 호출
   */
function afterConfirm(ajaxXmlDoc)
{
	alertMessage1("<bean:message key='MESSAGE.MSG0015'/>");
	//작업상태 = C - 작업완료
	workPmiDetailForm.elements['workPmiDetailDTO.pmschedStatusId'].value = "C";
	valSysDirCode('workPmiDetailDTO.pmschedStatusId', 'workPmiDetailDTO.pmschedStatusDesc', 'PMSCHED_STATUS', true);
	//확정자명 = 로그인 유저
 	if (parent.findGridRow)	parent.findGridRow(workPmiDetailForm.elements['workPmiDetailDTO.pminslistId'].value);
	
 	setDisableAll();
 	$(".b_canconfirm").css("display","");
}

//시설 lvl, 로그인 사용자 lvl 비교 (0 = 사용자 lvl이 낮음 / 1 = 사용자 lvl이 높음)
function checkEqLoc(btnType) {
	isValid = 0;
	
	if(<%="".equals(user.getEqLocId()) || "null".equals(user.getEqLocId())%>) {
    	alertMessage1("<bean:message key='MESSAGE.MSG0242' />");
    	return
    } else {
		var actionUrl = contextPath + "/workPmiFRegInsDetail.do";
	    var param =  "&strutsAction=" + '<%= WorkPmiDetailAction.EQ_LOC_CHECK %>'
	              +  "&" + FormQueryString(workPmiDetailForm);
		
	    if (btnType == 'canConfirm') {
			XMLHttpPostVal(actionUrl, param, 'beforeCanConfirm');
		} else if(btnType == 'confirm') {
			XMLHttpPostVal(actionUrl, param, 'beforeConfirm');
		}
    }
}  

//lvl비교 후 확정 전
function beforeConfirm(ajaxXmlDoc) {
	isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
	if(isValid == '1') {
		checkPoint();
	} else {
		alertMessage1("<bean:message key='MESSAGE.MSG0242' />");
	    return;
	}
}

//lvl비교 후 확정취소 전
function beforeCanConfirm(ajaxXmlDoc) {
	isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
	if(isValid == '1') {
		getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0240'/>", function(result){
			if(result){
				workPmiDetailForm.strutsAction.value = '<%=WorkPmiDetailAction.WORK_PMI_DETAIL_CANCEL%>';
		 		
				var actionUrl = contextPath + "/workPmiRInsDetail.do";
		 		
				XMLHttpPost(actionUrl, FormQueryString(workPmiDetailForm), 'afterCanConfirm');
			}
		});
	} else {
		alertMessage1("<bean:message key='MESSAGE.MSG0242' />");
	    return;
	}
}

/**
 *  확정 취소
 */
function goCanconfirm() {
	checkEqLoc('canConfirm');
}

/**
 * 확정 취소 후 호출
 */
function afterCanConfirm(ajaxXmlDoc)
{
	alertMessage1("<bean:message key='MESSAGE.MSG0241'/>"); // 메시지 출력(취소 처리 하였습니다.) 
	//작업상태 = S - 계획확정
	workPmiDetailForm.elements['workPmiDetailDTO.pmschedStatusId'].value = "S";
	valSysDirCode('workPmiDetailDTO.pmschedStatusId', 'workPmiDetailDTO.pmschedStatusId', 'PMSCHED_STATUS', true);
	
	
	if (parent.findGridRow)	parent.findGridRow(workPmiDetailForm.elements['workPmiDetailDTO.pminslistId'].value);
	
	setEnableAll();
	$('.b_canconfirm').hide();
}

function goNotam()
{
    //페이지만들기
    var fileName = "kacBdDetail";
    var url   = contextPath + "/"+fileName+".do";
    var popWidth = 1010;
    var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);
    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
    var param;
    var refId=workPmiDetailForm.elements['workPmiCommonDTO.pminslistId'].value;
    
    if(workPmiDetailForm.elements['workPmiDetailDTO.bdlstId'].value==null||workPmiDetailForm.elements['workPmiDetailDTO.bdlstId'].value=="")
    {
    	/** refType은 NOTAM을 통해서 등록 할 때 TABDLST에서 참조 할 TYPE 이고 KEY도 선언해주어야 한다.*/
        var refType="PMIFREG";
        var startDate=workPmiDetailForm.elements['workPmiDetailDTO.startDate'].value.split("-").join("");
        var endDate=workPmiDetailForm.elements['workPmiDetailDTO.endDate'].value.split("-").join("");
        var startTime=workPmiDetailForm.elements['workPmiDetailDTO.startTime'].value.split(":").join("");
        var endTime=workPmiDetailForm.elements['workPmiDetailDTO.endTime'].value.split(":").join("");
        var workTime=workPmiDetailForm.elements['workPmiDetailDTO.workTime'].value;
        var equipId=workPmiDetailForm.elements['workPmiDetailDTO.equipId'].value;
        var equipDesc=workPmiDetailForm.elements['workPmiDetailDTO.equipDesc'].value;
        var model=workPmiDetailForm.elements['workPmiDetailDTO.model'].value;
        
    param = "strutsAction="+"&kacBdDetailDTO.refId="+refId+"&kacBdDetailDTO.refType="+refType+
        "&kacBdDetailDTO.bdlstType=I"+"&kacBdDetailDTO.bdStartDate="+startDate+"&kacBdDetailDTO.bdStartTime="+startTime+
        "&kacBdDetailDTO.bdEndDate="+endDate+"&kacBdDetailDTO.bdEndTime="+endTime+"&kacBdDetailDTO.eqStopSDate="+startDate+
        "&kacBdDetailDTO.eqStopSTime="+startTime+"&kacBdDetailDTO.eqStopEDate="+endDate+"&kacBdDetailDTO.eqStopETime="+endTime+
        "&kacBdDetailDTO.eqStopTime="+workTime+"&kacBdDetailDTO.equipId="+equipId+"&kacBdDetailDTO.equipDesc="+equipDesc
        +"&kacBdDetailDTO.model="+model;
    }
    else
    {
        param = "strutsAction=1001&kacBdCommonDTO.bdlstId="+workPmiDetailForm.elements['workPmiDetailDTO.bdlstId'].value;
    }
    openWindowWithPost(url, "PM_DETAIL", param, pos);
}

function goRefdoc()
{
	var equipId = workPmiDetailForm.elements['workPmiDetailDTO.equipId'].value;
	
	openEquipDocPopup(equipId);
}

/*
 * Audit Trail 보기
 */
function goAudtraillink()
{
	var objectId = workPmiDetailForm.elements['workPmiCommonDTO.pminslistId'].value;
	var fileName = currentPageId;

	if(typeof objectId=="undefined") return;

	goAudTrailList(objectId, fileName);
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/workPmiFRegInsDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="currentPageId"/>
	<html:hidden property="workPmiCommonDTO.pminslistId" />
	<html:hidden property="workPmiDetailDTO.equipId" />
	<html:hidden property="workPmiDetailDTO.woTypeId" />
	<html:hidden property="workPmiDetailDTO.pmschedStatusId" />
	<html:hidden property="workPmiDetailDTO.pmTypeId" />
	<html:hidden property="workPmiDetailDTO.deptId" />
	<html:hidden property="workPmiDetailDTO.empId" />
	<html:hidden property="workPmiDetailDTO.shiftTypeId" />
 	<html:hidden property="workPmiDetailDTO.eqLocId" />
 	<html:hidden property="workPmiDetailDTO.wkCtrId" />
 	<html:hidden property="workPmiDetailDTO.pmId" />
 	<html:hidden property="workPmiDetailDTO.pmInscchedId" />
 	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.securGrade" />
 	<html:hidden property="maDocLibCommonDTO.docCateg" />
 	<html:hidden property="maDocLibCommonDTO.description" />
 	<html:hidden property="workPmiCommonDTO.woReqId" />
 	<html:hidden property="workPmiDetailDTO.workKind" />
 	<html:hidden property="workPmiDetailDTO.model" />
 	<html:hidden property="workPmiDetailDTO.bdlstId" /> <!-- NOTAM, 장애보고REFID KEY 값-->
 	<html:hidden property="workPmiDetailDTO.pmPointRsltStatus" />
 
	<div class="article_box">
		<div class="form_box">
			<!-- 점검작업No -->
			<div class="field">
				<label><bean:message key="LABEL.pmiNo"/></label>
				<div class="input_read">
					<html:text property="workPmiDetailDTO.pminslistId" tabindex="10" readonly="true"/>
				</div>
			</div>
			<!-- 점검작업상태 -->
			<div class="field">
				<label><bean:message key="LABEL.pmschedStatus"/></label>
				<div class="input_read">
					<html:text property="workPmiDetailDTO.pmschedStatusDesc" tabindex="20" readonly="true"/>
				</div>
			</div>
			<!-- 작업종류  -->
			<div class="field">
				<label><bean:message key="LABEL.woType"/></label>
				<div class="input_read">
					<html:text property="workPmiDetailDTO.woTypeDesc" tabindex="30" readonly="true" />
				</div>
			</div>
			<!-- 작업형태  -->
			<div class="field">
				<label><bean:message key="LABEL.pmType"/></label>
				<div class="input_read">
					<html:text property="workPmiDetailDTO.pmTypeDesc" tabindex="40" readonly="true" />
				</div>
			</div>
			<!-- 작업분류  -->
            <div class="field">
                <label><bean:message key="LABEL.workKind"/></label>
                <div class="input_read">
                    <html:text property="workPmiDetailDTO.workKindDesc" tabindex="45" readonly="true" />
                </div>
            </div>
			<!-- 설비 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.equipment"/></label>
				<div class="input_box" id="equipDiv">
					<html:text property="workPmiDetailDTO.equipDesc" tabindex="50" />
					<p class="open_spop" id="equipPopDiv">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 설비위치 -->
			<div class="field">
				<label><bean:message key="LABEL.location"/></label>
				<div class="input_read">
					<html:text property="workPmiDetailDTO.eqLocDesc" tabindex="60" readonly="true"/>
				</div>
			</div>
			<!-- 점검명 -->
			<div class="field_long">
				<label class="check"><bean:message key="LABEL.pmiDesc"/></label>
				<div class="input_box">
					<html:text property="workPmiDetailDTO.pmiDesc" tabindex="70" />
				</div>
			</div>
			<!-- 점검일자 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.inspectDate"/></label>
				<div class="input_box">
					<html:text property="workPmiDetailDTO.wkorDate" tabindex="80" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 담당부서 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.manageDept"/></label>
				<div class="input_box">
					<html:text property="workPmiDetailDTO.deptDesc" tabindex="90"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 작업그룹 -->
			<div class="field">
				<label><bean:message key="LABEL.wkCtr"/></label>
				<div class="input_box">
					<html:text property="workPmiDetailDTO.wkCtrDesc" tabindex="95"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 교대조 -->
			<div class="field">
				<label><bean:message key="LABEL.shiftType"/></label>
				<div class="input_box">
					<html:text property="workPmiDetailDTO.shiftTypeDesc" tabindex="100" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 점검시작시간 -->
			<div class="field">
				<label class="lastcheck"><bean:message key="LABEL.pmiFromTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="workPmiDetailDTO.startDate" tabindex="110" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="workPmiDetailDTO.startTime" tabindex="120"/>
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 담당자 -->
			<div class="field">
				<label class="lastcheck"><bean:message key="LABEL.manager"/></label>
				<div class="input_box">
					<html:text property="workPmiDetailDTO.empDesc" tabindex="150"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 점검종료시간-->
			<div class="field">
				<label class="lastcheck"><bean:message key="LABEL.pmiToTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="workPmiDetailDTO.endDate" tabindex="130" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="workPmiDetailDTO.endTime" tabindex="140" />
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 점검시간(분) -->
			<div class="field">
				<label><bean:message key="LABEL.pmiWorkTime"/></label>
				<div class="input_box">
					<html:text property="workPmiDetailDTO.workTime" tabindex="160" styleClass="num"/>
				</div>
			</div>
			<!-- 수검시작시간 -->
			<div class="field">
				<label><bean:message key="LABEL.examStartDate"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="workPmiFInsDetailDTO.startDate"  tabindex="170" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="workPmiFInsDetailDTO.startTime"   tabindex="180"/>
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 수검자 -->
			<div class="field">
				<label><bean:message key="LABEL.examBy"/></label>
				<div class="input_box">
					<html:text property="workPmiFInsDetailDTO.examiner" tabindex="210" />
				</div>
			</div>
			<!-- 수검종료시간-->
			<div class="field">
				<label><bean:message key="LABEL.examEndDate"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="workPmiFInsDetailDTO.endDate" tabindex="190" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="workPmiFInsDetailDTO.endTime" tabindex="200" />
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 비행시간(분) -->
			<div class="field">
				<label><bean:message key="LABEL.flyTime"/></label>
				<div class="input_box">
					<html:text property="workPmiFInsDetailDTO.flyTime" tabindex="220" styleClass="num"/>
				</div>
			</div>
			<!-- 점검항공기 -->
			<div class="field">
				<label><bean:message key="LABEL.insFlight"/></label>
				<div class="input_box">
					<html:text property="workPmiFInsDetailDTO.aircraft" tabindex="230" />
				</div>
			</div>
			<!-- 점검결과  -->
			<div class="field">
				<label><bean:message key="LABEL.rsltStatusDesc"/></label>
				<div class="input_box">
					<html:text property="workPmiDetailDTO.pmPointRsltStatusDesc" tabindex="10" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 제한합격여부 -->
			<div class="field">
				<label class="lastcheck"><bean:message key="LABEL.isLimitPass"/></label>
				<div class="input_box">
					<html:text property="workPmiDetailDTO.isLimitPass" tabindex="150"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 비행검사 수검시장비조정 내용 및 기타 특이사항 -->
			<div class="field_long">
				<label><bean:message key="LABEL.uniqueness"/></label>
				<div class="input_box">
					<html:textarea property="workPmiFInsDetailDTO.uniqueness" styleClass="ta50" tabindex="240" />
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="workPmiDetailDTO.remark" styleClass="ta50" tabindex="250" />
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>