<%--===========================================================================
예방작업기준 - 상세(특별점검)
author  jung7126
version $Id: maPmInsMstrDetail.jsp,v 1.0 2015/12/04 04:13:54 jung7126 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="dream.work.pm.list.action.MaPmMstrDetailAction"%>
<%@ page import="common.bean.User"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html:html>
<head>
<!-- 예방작업기준 -->
<title><bean:message key='LABEL.pmNo' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
var saveStrutsAction;

/** 자동완성 변수 */
var mainMngAc;
var isUseAc;
var deptAc;
var wkCtrDescAc;
var wrkCalAc;
var workKindAc;

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else 
	{
		goUpdate();
		goTabPage("workPmListEInsEquipList");
	}
	
	setTitle("maPmMstrDetailDTO.pmNo","maPmMstrDetailDTO.description");
	
	setForUpdate();
	
	autoWorkKind();
	
// 	workKindCtrl();
	
    mainMngAc = new autoC({"maPmMstrDetailDTO.empName":"emp_name"});
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"is_join":"Y"
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setKeyName("maPmMstrDetailDTO.empId");
    mainMngAc.setAcResultMap({
        "maPmMstrDetailDTO.empId":"emp_id"
    });
    mainMngAc.init();
    
    deptAc = new autoC({"maPmMstrDetailDTO.deptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setKeyName("maPmMstrDetailDTO.deptId");
    deptAc.setAcResultMap({
        "maPmMstrDetailDTO.deptId":"dept_id"
    });
    deptAc.init();
    
	wkCtrDescAc = new autoC({"maPmMstrDetailDTO.wkCtrDesc":"description"});
	wkCtrDescAc.setAcConditionMap({
		"comp_no":loginUser.compNo
	  });
	wkCtrDescAc.setTable("TAWKCTR");
	wkCtrDescAc.setKeyName("maPmMstrDetailDTO.wkCtrId");
	wkCtrDescAc.setAcResultMap({
	    "maPmMstrDetailDTO.wkCtrId":"wkctr_id"
	});
	wkCtrDescAc.init();

	wrkCalAc = new autoC({"maPmMstrDetailDTO.wrkcalListDesc":"description"});
	wrkCalAc.setAcConditionMap({
		"comp_no":loginUser.compNo
	  });
	wrkCalAc.setTable("TAWRKCALLIST");
	wrkCalAc.setKeyName("maPmMstrDetailDTO.wrkcalListId");
	wrkCalAc.setAcResultMap({
	    "maPmMstrDetailDTO.wrkcalListId":"wrkcallist_id"
	});
	wrkCalAc.init();

	workKindAc = new autoC({"maPmMstrDetailDTO.workKindDesc":"description"});
    workKindAc.setAcConditionMap({
    	"is_use":"Y",
    	"list_type":"WORK_KIND"
  	   });
    workKindAc.setAcDConditionMap({
    	"param1":"maPmMstrCommonDTO.workKindGrp"
  	   });
    workKindAc.setTable("TACDSYSD");
    workKindAc.setAcResultMap({
        "maPmMstrDetailDTO.workKind":"cdsysd_no"
    });
    workKindAc.setKeyName("maPmMstrDetailDTO.workKind");
    workKindAc.init();
    
	acSysDesc("maPmMstrDetailDTO.isActive","maPmMstrDetailDTO.isActive","IS_USE",true);
	acSysDesc("maPmMstrDetailDTO.pmCategDesc","maPmMstrDetailDTO.pmCateg","PM_CATEG",true);
	acSysDesc("maPmMstrDetailDTO.isStopEq","maPmMstrDetailDTO.isStopEq","IS_STOPEQ",true);
	// 요일
    acSysDesc("maPmMstrDetailDTO.dowDesc","maPmMstrDetailDTO.dow","DOW", true);
	
	// 제/개정 화면제어
	revDisplayCtrl(M$('maPmMstrDetailDTO.revisionStatusId').value, M$('maPmMstrDetailDTO.isLastVersion').value)
}

function afterDisable()
{
	$('.b_pmsched').show();
	$('.b_colsetting').show();
	$('.b_revisionhistory').show();
	
	

	if(maPmMstrDetailForm.elements['maPmMstrDetailDTO.isLastVersion'].value == "Y"
			&& maPmMstrDetailForm.elements['maPmMstrDetailDTO.revisionStatusId'].value == "C")
	{
		$('.b_revision').show();	
	}
}

function afterEnable()
{
	if(M$('maPmMstrDetailDTO.revisionStatusId').value == "W")
	{
		$('.b_revisionhistory').hide();
		$('.b_revision').hide();	
	} 
	else if(M$('maPmMstrDetailDTO.revisionStatusId').value == "P")
	{
		$('.b_revision').hide();	
	}
	
	if(M$('maPmMstrDetailDTO.isLastVersion').value == "Y")
	{
		$('.b_save').hide();
		$('.b_revcompleted').hide();
		$('.b_revision').hide();
	}
}

function autoWorkKind()
{
	var workKindGrp = M$('maPmMstrCommonDTO.workKindGrp').value;
	
	if("RINS" == workKindGrp || "FLYINS" == workKindGrp || "RADIOINS" == workKindGrp)
	{
		
	}
	else 
	{
		M$('maPmMstrDetailDTO.workKind').value = workKindGrp;
		M$('maPmMstrDetailDTO.workKindDesc').value = workKindGrp;
		valSysDir('maPmMstrDetailDTO.workKind', 'maPmMstrDetailDTO.workKindDesc', 'WORK_KIND', true);
	}
}

function workKindCtrl()
{
	var workKindGrp = maPmMstrDetailForm.elements['maPmMstrCommonDTO.workKindGrp'].value;
	
	if ("RINS" == workKindGrp)
	{
		$("#workKindId").hide();
	} 
}

function goUpdate()
{
}

function goInput()
{
	sequenceNextVal('SQAPM_ID');
	//시행여부 세팅
	maPmMstrDetailForm.elements['maPmMstrDetailDTO.isActive'].value = 'Y';

	//작업종류
	var selectedWoType = maPmMstrDetailForm.elements['maPmMstrCommonDTO.selectedWoType'].value;
	maPmMstrDetailForm.elements['maPmMstrDetailDTO.woTypeDesc'].value = selectedWoType;
	maPmMstrDetailForm.elements['maPmMstrDetailDTO.woType'].value = selectedWoType;
	valSysDir('maPmMstrDetailDTO.woType', 'maPmMstrDetailDTO.woTypeDesc', 'WO_TYPE', true);
	
	//작업형태
	var selectedPmType = maPmMstrDetailForm.elements['maPmMstrCommonDTO.selectedPmType'].value;
	maPmMstrDetailForm.elements['maPmMstrDetailDTO.pmTypeDesc'].value = selectedPmType;
	maPmMstrDetailForm.elements['maPmMstrDetailDTO.pmType'].value = selectedPmType;
	valSysDir('maPmMstrDetailDTO.pmType', 'maPmMstrDetailDTO.pmTypeDesc', selectedWoType+'_TYPE', true);
	//부서정보 세팅
	maPmMstrDetailForm.elements['maPmMstrDetailDTO.deptId'].value = "<%=user.getDeptId()%>";
	maPmMstrDetailForm.elements['maPmMstrDetailDTO.deptDesc'].value = "<%=user.getDeptDesc()%>";

	//1일 작업횟수 = 1
	maPmMstrDetailForm.elements['maPmMstrDetailDTO.workNumber'].value = 1;
}

function setSequenceVal(sequenceVal)
{
	//TAPMLST 테이블의 다음 pm_no 번호를 가져온다.
	maPmMstrDetailForm.elements['maPmMstrDetailDTO.pmId'].value = sequenceVal;
	maPmMstrDetailForm.elements['maPmMstrDetailDTO.pmNo'].value = sequenceVal;
	maPmMstrDetailForm.elements['maPmMstrCommonDTO.pmId'].value = sequenceVal;

}

function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.maPmMstrDetailForm;
	maPmMstrDetailForm.elements['maPmMstrCommonDTO.equipId'].value  = maPmMstrDetailForm.elements['maPmMstrDetailDTO.equipId'].value ;
	goCommonTabPage(form, '' , pageId);
    
}

/**
 * 저장
 */ 
function goSave()
{
	if(checkValidation()) return;

	//strutsAction 셋팅.
	if(ckCreate(currentPageId)) maPmMstrDetailForm.strutsAction.value = '<%=MaPmMstrDetailAction.PM_MSTR_DETAIL_INPUT%>';
	else maPmMstrDetailForm.strutsAction.value = '<%=MaPmMstrDetailAction.PM_MSTR_DETAIL_UPDATE%>';
	
	var actionUrl = contextPath + "/maPmMstrDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maPmMstrDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	maPmMstrDetailForm.elements['maPmMstrCommonDTO.pmId'].value = maPmMstrDetailForm.elements['maPmMstrDetailDTO.pmId'].value;

	//조회후 선택!
	if (parent.findGridRow)	parent.findGridRow(maPmMstrDetailForm.elements['maPmMstrCommonDTO.pmId'].value);
	
	getTopPage().afterSaveAll(currentPageId);
 }
 
 /**
 *작업일정 보기 
 */
 function goPmsched(){
	var pmNo = maPmMstrDetailForm.elements['maPmMstrDetailDTO.pmNo'].value;
		
	var url;
	var popWidth = 1010;
	var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	
	var param;

	if(maPmMstrDetailForm.elements['maPmMstrDetailDTO.woType'].value == 'PMI' && (maPmMstrDetailForm.elements['maPmMstrDetailDTO.pmType'].value == 'RINS' || maPmMstrDetailForm.elements['maPmMstrDetailDTO.pmType'].value == 'EINS')) {
		param = "isDecoratorName=popupPage"+
					"&workCalPmRInsPeriodCommonDTO.filterPmNo="+pmNo+
					"&workCalPmRInsPeriodCommonDTO.strutsAction="+
					"&workCalPmRInsPeriodCommonDTO.filterStartDate="+getMinusMonth(-1)+"-01"+
					"&workCalPmRInsPeriodCommonDTO.filterEndDate="+getToday()
					+"&ACTION_FUNCTION=goSearch";
		url   = contextPath + "/workCalPmRInsPeriodList.do";
	}
	else {
		param = "isDecoratorName=popupPage"+
					"&maWoSchedCommonDTO.strutsAction="+
					"&maWoSchedCommonDTO.filterPmNo="+pmNo+
					"&maWoSchedCommonDTO.filterStartDate="+getMinusMonth(-1)+"-01"+
					"&maWoSchedCommonDTO.filterEndDate="+getToday()
					+"&ACTION_FUNCTION=goSearch";
		url   = contextPath + "/maWoSchedList.do";
	}
	//post 전송
	openWindowWithPost(url, "PMSCHED_LIST_POPUP", param, pos);
 }
 
//PM Validation
function validObjectNo()
{
 	var url = contextPath + "/maPmMstrDetail.do";
 	var param = "&strutsAction=" + '<%=MaPmMstrDetailAction.PM_MSTR_EQUIP_CHECK%>'
	+  "&" + FormQueryString(maPmMstrDetailForm);
	
	XMLHttpPostVal(url, param, 'afterValidItemNo');
}

var isValid;
function afterValidItemNo(ajaxXmlDoc)
{
	isValid = '0';
	isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
	if(isValid != '0') alertMessage1("동일 설비의 "+ maPmMstrDetailForm.elements['maPmMstrDetailDTO.workKindDesc'].value +"이 있습니다.");
}
 
/**
 * 제개정 완료
 */ 
function goRevcompleted()
{
	validObjectNo();
	if(isValid!='0') return; 
	
	var revStatus = maPmMstrDetailForm.elements['maPmMstrDetailDTO.revisionStatusId'].value;
	var objId = maPmMstrDetailForm.elements['maPmMstrDetailDTO.pmId'].value;
	var objNo = maPmMstrDetailForm.elements['maPmMstrDetailDTO.pmNo'].value;
	var revhistId = maPmMstrDetailForm.elements['maPmMstrDetailDTO.revisionhistId'].value;
	var isActive = maPmMstrDetailForm.elements['maPmMstrDetailDTO.isActive'].value;
 
	revCompleted(revStatus, objId, objNo, revhistId, "PMSTD", isActive);
}

function afterRevcompleted(ajaxXmlDoc)
{
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	alertMessage1("<bean:message key='MESSAGE.CMSG102'/>");
	//조회후 선택!
	if(parent.findGridRow) parent.findGridRow(maPmMstrDetailForm.elements['maPmMstrCommonDTO.pmId'].value);
	if(parent.goTabPage) parent.goTabPage(currentPageId);
}

function goRevision()
{
	var revhistId = maPmMstrDetailForm.elements['maPmMstrDetailDTO.revisionhistId'].value;
	var desc = maPmMstrDetailForm.elements['maPmMstrDetailDTO.description'].value;
	
	openRev("commRevRevision", revhistId, desc, currentPageId);
}

function goRevisionhistory()
{
	openRevHistory(maPmMstrDetailForm.elements['maPmMstrDetailDTO.pmId'].value, maPmMstrDetailForm.elements['maPmMstrDetailDTO.pmNo'].value);
}
 
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maPmMstrDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maPmMstrCommonDTO.pmId" />
	<html:hidden property="maPmMstrCommonDTO.equipId" />
	<html:hidden property="maPmMstrCommonDTO.selectedPmType" />
 	<html:hidden property="maPmMstrCommonDTO.selectedWoType" />
	<html:hidden property="maPmMstrCommonDTO.workKindGrp" />
	<html:hidden property="maPmMstrDetailDTO.pmId" />
 	<html:hidden property="maPmMstrDetailDTO.equipId" />
 	<html:hidden property="maPmMstrDetailDTO.pmType" />
 	<html:hidden property="maPmMstrDetailDTO.deptId" />
 	<html:hidden property="maPmMstrDetailDTO.scheduleType" />
 	<html:hidden property="maPmMstrDetailDTO.periodType" />
 	<html:hidden property="maPmMstrDetailDTO.woType" />
 	<html:hidden property="maPmMstrDetailDTO.pmCateg" />
 	<html:hidden property="maPmMstrDetailDTO.empId" />
 	<html:hidden property="maPmMstrDetailDTO.wkCtrId" />
 	<html:hidden property="maPmMstrDetailDTO.eqLocId" />
 	<html:hidden property="maPmMstrDetailDTO.lastSchDate" />
 	<html:hidden property="maPmMstrDetailDTO.wrkcalListId" />
 	<html:hidden property="maPmMstrDetailDTO.revisionhistId" />
 	<html:hidden property="maPmMstrDetailDTO.revisionStatusId" />
 	<html:hidden property="maPmMstrDetailDTO.workNumber" />
 	<html:hidden property="maPmMstrDetailDTO.workKind" />
 	<html:hidden property="maPmMstrDetailDTO.dow" />
	<div class="article_box">
		<div class="form_box">
			
			<!-- 작업종류 -->
		    <div class="field">
				<label><bean:message key="LABEL.woTypeDesc"/></label>
				<div class="input_read">
					<html:text property="maPmMstrDetailDTO.woTypeDesc" tabindex="10" readonly="true"/>
				</div>
			</div>
			<!-- 작업형태-->
		    <div class="field">
				<label><bean:message key="LABEL.pmTypeDesc"/></label>
				<div class="input_read">
					<html:text property="maPmMstrDetailDTO.pmTypeDesc" tabindex="20" readonly="true" />
				</div>
			</div>
			<!-- 작업분류 -->
			<div class="field" id="workKindId">
				<label><bean:message key="LABEL.workKind"/></label>
				<div class="input_box">
					<html:text property="maPmMstrDetailDTO.workKindDesc" tabindex="28" />
					 <p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 카테고리 -->
			<div class="field">
				<label><bean:message key="LABEL.pmCategDesc"/></label>
				<div class="input_box">
					<html:text property="maPmMstrDetailDTO.pmCategDesc" tabindex="30" />
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 예방작업번호 -->
			<div class="field">
				<label><bean:message key="LABEL.pmNo"/></label>
				<div class="input_read">
					<html:text property="maPmMstrDetailDTO.pmNo" tabindex="40" readonly="true"/>
				</div>
			</div>
		  <!-- 운영중지 -->
            <div class="field">
                <label><bean:message key="LABEL.runStop"/></label>
                <div class="input_box">
                    <html:text property="maPmMstrDetailDTO.isStopEq" tabindex="50" />
                     <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
			<!-- 작업명 -->
			<div class="field_long">
				<label class="check"><bean:message key="LABEL.pmDesc"/></label>
				<div class="input_box">
					<html:text property="maPmMstrDetailDTO.description" tabindex="70" />
				</div>
			</div>
			<!-- 부서 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.deptDesc"/></label>
				<div class="input_box">
					<html:text property="maPmMstrDetailDTO.deptDesc" tabindex="140" />
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 작업그룹 -->
			<div class="field">
				<label><bean:message key="LABEL.wkCtr"/></label>
				<div class="input_box">
					<html:text property="maPmMstrDetailDTO.wkCtrDesc" tabindex="145"/>
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 담당자 -->
			<div class="field">
				<label><bean:message key="LABEL.manager"/></label>
				<div class="input_box">
					<html:text property="maPmMstrDetailDTO.empName" tabindex="150"/>
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 사용여부 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.isActive"/></label>
				<div class="input_box">
					<html:text property="maPmMstrDetailDTO.isActive" tabindex="60"/>
                    <p class="open_spop">
                        <a><span>조회</span></a>
                    </p>
				</div>
			</div>
			<!--근무달력 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.workCal"/></label>
				<div class="input_box">
					<html:text property="maPmMstrDetailDTO.wrkcalListDesc" tabindex="140" />
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- Revision상태 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.revisionStatus"/></label>
				<div class="input_read">
					<html:text property="maPmMstrDetailDTO.revisionStatusDesc" tabindex="160" readonly="true"/>
				</div>
			</div>
			<!-- 최신 Revision 여부 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.isLastVersion"/></label>
				<div class="input_read">
					<html:text property="maPmMstrDetailDTO.isLastVersion" tabindex="170" readonly="true"/>
				</div>
			</div>
			<div class="field">
				<!-- 점검기한 -->
				<label><bean:message key="LABEL.periodDate"/></label>
				<div class="input_box">
					<html:text property="maPmMstrDetailDTO.periodDate" tabindex="175" />
				</div>
			</div>
			<!-- 요일 -->
			<div class="field">
				<label><bean:message key="LABEL.day2"/></label>
				<div class="datetime_wrap">
                    <div class="input_box">
                        <html:text property="maPmMstrDetailDTO.weekNd" tabindex="179" styleClass="num"/>
                    </div>
                    <div class="input_box">
						<html:text property="maPmMstrDetailDTO.dowDesc" tabindex="180"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
                </div>
			</div>
			<!-- 점검기준시간 -->
			<div class="field">
				<label><bean:message key="LABEL.insStdTime"/></label>
				<div class="calendar_wrap">
					<div class="input_box">
						<html:text property="maPmMstrDetailDTO.startTime"  tabindex="185" />
						<p class="open_time"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="maPmMstrDetailDTO.endTime"   tabindex="190"/>
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maPmMstrDetailDTO.remark" styleClass="ta50" tabindex="180" />
				</div>
			</div>
			
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>