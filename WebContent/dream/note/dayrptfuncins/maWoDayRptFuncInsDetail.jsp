<%--===========================================================================
 - 상세
author  kim21017
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@page import="common.bean.MwareConfig"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@ page import="dream.note.dayrpt.action.MaWoDayRptDetailAction"%>
<%@ page import="intf.kac.app.action.IntfAppAction"%>
<%@ page import="dream.pers.appreq.action.AppReqDetailAction"%>
<%@ page import="common.bean.User"%>
<%
    User loginUser = (User)request.getSession().getAttribute(request.getSession().getId()); 
	String appAsUrl = MwareConfig.getAppAsopenurl();
%>
<html:html>
<head>
<title><bean:message key='LABEL.date' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
var eqLocDescAc;

function loadPage() 
{
	//결재보기에서 열었을때.
    if(parent.currentPageId == "appReadyList") setDisableAll();
	
	if(ckCreate(currentPageId)) goInput();
	else 
	{
		goUpdate(); 
	}
	
	setTitle("maWoDayRptDetailDTO.startDate", "maWoDayRptDetailDTO.deptDesc");
	setForUpdate();
	chkStatus();
	
	eqLocDescAc = new autoC({"maWoDayRptDetailDTO.eqLocDesc":"full_desc"});
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "maWoDayRptDetailDTO.eqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
	
	acSysDesc("maWoDayRptDetailDTO.wrkdayrptTypeDesc","maWoDayRptDetailDTO.wrkdayrptType","WRKDAYRPT_TYPE", true);
}

/**
 * 상태체크하여 버튼 컨트롤
 */
function chkStatus()
{
    //W:작성중 , R:결재요청 , P:결재중 , C:결재완료,  D: 결재반려
	var wrkdayrptStatus = maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.wrkDayRptStatus'].value;
	var boxEmpId = maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.empId'].value;
	var loginEmpId = loginUser.empId;
    if(wrkdayrptStatus=="W" || wrkdayrptStatus=="D")
    {
        setEnableAll();
        hideBtn('apprhist');
        hideBtn('appintf');
        hideBtn('withdraw');
        hideBtn('reapproval');
        hideBtn('approval');
        
        if(boxEmpId == loginEmpId)
    	{
        	if(wrkdayrptStatus=="W")
        	{
        		showBtn('approval');
        	}
        	else if(wrkdayrptStatus=="D")
        	{
        		showBtn('reapproval');
        	}
    	}
    }
    else
    {
        setDisableAll();
        showBtn('apprhist');
    	
        if(wrkdayrptStatus=="R")
        {
        	if(boxEmpId == loginEmpId) 
        	{
        		showBtn('withdraw');	
        	}
        }
    }
}
	
function goTabPage(pageId)
{
	var form = document.maWoDayRptDetailForm;

	if(pageId == "maDocLibList" || pageId == "maWoDayRptDocLibList")
	{	
		maWoDayRptDetailForm.elements['maDocLibCommonDTO.objectId'].value = maWoDayRptDetailForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value;
		maWoDayRptDetailForm.elements['maDocLibCommonDTO.objectType'].value = "WRKDAYRPT"; 
		maWoDayRptDetailForm.elements['maDocLibCommonDTO.securGrade'].value = "3";  //보안등급-일반
		maWoDayRptDetailForm.elements['maDocLibCommonDTO.docCateg'].value = "DOC";  //문서타입-일반
		maWoDayRptDetailForm.elements['maDocLibCommonDTO.description'].value = 
		maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.title'].value;  //제목
		goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
	}
	else
	goCommonTabPage(form, '' , pageId);  
}

function goInput()
{
	sequenceNextVal('SQAWRKDAYRPT_ID');
	
	maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.startDate'].value   = getToday();
	maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.endDate'].value   = getToday();
	maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.empId'].value      = loginUser.empId;
	maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.empDesc'].value    = loginUser.empName;
	maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.deptId'].value     = loginUser.deptId;
	maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.deptDesc'].value   = loginUser.deptDesc;
	maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.eqLocId'].value 		= loginUser.eqLocId;
	maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.eqLocDesc'].value 	= loginUser.eqLocDesc;
	
	//W:작성중 , R:결재요청 , P:결재중 , C:결재완료,  D: 결재반려
	maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.wrkDayRptStatus'].value ="W";
	maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.wrkDayRptStatusDesc'].value ="W";
	valSysDir('maWoDayRptDetailDTO.wrkDayRptStatus', 'maWoDayRptDetailDTO.wrkDayRptStatusDesc', 'WRKDAYRPT_STATUS', true);
}

function setSequenceVal(sequenceVal)
{
		maWoDayRptDetailForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = sequenceVal;
		maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.wrkDayRptId'].value = sequenceVal;
}

function goUpdate(){}
/**
 * 저장
 */ 
function goSave()
{
	//================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;
    
	//strutsAction 셋팅.
	if(ckCreate(currentPageId)) maWoDayRptDetailForm.strutsAction.value = '<%=MaWoDayRptDetailAction.DETAIL_INPUT%>';
	else maWoDayRptDetailForm.strutsAction.value = '<%=MaWoDayRptDetailAction.DETAIL_UPDATE%>';
	
	var actionUrl = contextPath + "/maWoDayRptFuncInsDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maWoDayRptDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
function afterSave(ajaxXmlDoc)
{
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	if (parent.findGridRow)	parent.findGridRow(maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.wrkDayRptId'].value);
    
	goUpdate();
	getTopPage().afterSaveAll(currentPageId);
	chkStatus();
}

/*
 * 결제
 */
function goApproval()
{
	isBdCheck();
}

function isBdCheck() 
{
	var actionUrl = contextPath + "/maWoDayRptFuncInsDetail.do";
    var param =  "&strutsAction=" + '<%= MaWoDayRptDetailAction.IS_BD_CHECK %>'
              +  "&" + FormQueryString(maWoDayRptDetailForm);
    XMLHttpPostVal(actionUrl, param, 'setIsBdCheck');
}


function setIsBdCheck(ajaxXmlDoc) 
{
	rtnMsg = parseXmlDoc(ajaxXmlDoc, 'DESC');

 	if("-1"!=rtnMsg)
 	{
 	   	closeModal();
 	   getTopPage().dhtmlx.confirm(rtnMsg[0], function(result){
			 if(result){				
				 chkPmListCnt();
			 }
		});
     } 
 	else
 	{
 		if(checkIsUpdate(document)){
 			 // 저장후 사용하세요.
 			 alertMessage1("<bean:message key='MESSAGE.MSG0036'/>");
 		 }
 		 else
 		 {
 			chkPmListCnt();
 		 }
 	}
}


function chkPmListCnt() {
	maWoDayRptDetailForm.strutsAction.value = '<%=MaWoDayRptDetailAction.CHECK_PM_LIST%>';
	var actionUrl = contextPath + "/maWoDayRptFuncInsDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maWoDayRptDetailForm), 'afterChkPmListCnt');
}

function afterChkPmListCnt(ajaxXmlDoc) {
	var rtnValue = parseXmlDoc(ajaxXmlDoc, 'DESC');
	if(rtnValue == "0"){
		alertMessage1('<bean:message key="MESSAGE.MSG0245"/>');
        return;
	} else {
		chkPmListComplete();
	}
}

function chkPmListComplete()
{
	maWoDayRptDetailForm.strutsAction.value = '<%=MaWoDayRptDetailAction.CHECK_PM_LIST_COMPLETE%>';
	var actionUrl = contextPath + "/maWoDayRptFuncInsDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maWoDayRptDetailForm), 'afterChkPmListComplete');
}

function afterChkPmListComplete(ajaxXmlDoc) {
	var rtnValue = parseXmlDoc(ajaxXmlDoc, 'DESC');
	if(rtnValue > 0){
		alertMessage1('<bean:message key="MESSAGE.Z180.313"/>');
        return;
	} else {
		var manualId = maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.wrkDayRptId'].value;
		
		appAction(manualId, "WRKFUNCDAY");
	}
}


function chkPmListCnt() {
	maWoDayRptDetailForm.strutsAction.value = '<%=MaWoDayRptDetailAction.CHECK_PM_LIST%>';
	var actionUrl = contextPath + "/maWoDayRptFuncInsDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maWoDayRptDetailForm), 'afterChkPmListCnt');
}

function afterChkPmListCnt(ajaxXmlDoc) {
	var rtnValue = parseXmlDoc(ajaxXmlDoc, 'DESC');
	if(rtnValue == "0"){
		alertMessage1('<bean:message key="MESSAGE.MSG0245"/>');
        return;
	} else {
		chkPmListComplete();
	}
}

function chkPmListComplete()
{
	maWoDayRptDetailForm.strutsAction.value = '<%=MaWoDayRptDetailAction.CHECK_PM_LIST_COMPLETE%>';
	var actionUrl = contextPath + "/maWoDayRptFuncInsDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maWoDayRptDetailForm), 'afterChkPmListComplete');
}

function afterChkPmListComplete(ajaxXmlDoc) {
	var rtnValue = parseXmlDoc(ajaxXmlDoc, 'DESC');
	if(rtnValue > 0){
		alertMessage1('<bean:message key="MESSAGE.Z180.313"/>');
        return;
	} else {
		var manualId = maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.wrkDayRptId'].value;
		
		appAction(manualId, "WRKFUNCDAY");
	}
}

function appAction(objectId, apprType)
{
    var param = "strutsAction="+strutsActionApproval + 
               "&appReqCommonDTO.objectId="+objectId +
               "&appReqCommonDTO.apprType=" + apprType +
               "&appReqCommonDTO.title="+M$("maWoDayRptDetailDTO.title").value +
               "&appReqCommonDTO.remark="+M$("maWoDayRptDetailDTO.contents").value
               ;
     
    openLayerPopup("appReqDetail",param);
}

function afterApproval()
{
   if (parent.findGridRow) parent.findGridRow(maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.wrkDayRptId'].value);
   goClose('maWoDayRptFuncInsDetail');
}

/**
 * 결재이력 팝업
 */
function goApprhist()
{
    
    var objectId = maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.wrkDayRptId'].value;
    var apprType = "WRKDAYRPT";
     
    var param = "appReqCommonDTO.objectId="+objectId +
                "&appReqCommonDTO.apprType="+apprType;
    openLayerPopup("maAppPrcList", param);
}

/**
 * 결재회수
 */
function goWithdraw()
{
	var url = contextPath + "/appReqDetail.do"; 
	var param = "&strutsAction=" + '<%=AppReqDetailAction.APP_REQ_WITHDRAW%>' +
	"&" + "appReqDetailDTO.objectId=" + maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.wrkDayRptId'].value +
	"&" + "appReqDetailDTO.apprType=WRKFUNCDAY";
	
	XMLHttpPostVal(url, param, 'afterWithdraw');
}

function afterWithdraw(ajaxXmlDoc)
{
	alertMessage1("결재를 회수하였습니다.");
	
	if (parent.findGridRow)	parent.findGridRow(maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.wrkDayRptId'].value);
	
	goClose('maWoDayRptFuncInsDetail');
}

/**
 * 재결재 요청
 */
function goReapproval()
{
	var url = contextPath + "/appReqDetail.do"; 
	var param = "&strutsAction=" + '<%=AppReqDetailAction.APP_REQ_WITHDRAW%>' +
	"&" + "appReqDetailDTO.objectId=" + maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.wrkDayRptId'].value +
	"&" + "appReqDetailDTO.apprType=WRKFUNCDAY";
	
	XMLHttpPostVal(url, param, 'afterReapproval');
}

function afterReapproval()
{
	alertMessage1("결재를 재요청합니다.");
	goApproval();
}

/**
 * 전자결재 인터페이스
 */
function goAppintf()
{	
	sequenceNextVal('SQAEQASSLIST_ID','APP');
	
	maWoDayRptDetailForm.strutsAction.value = '<%=IntfAppAction.INTF_APP_REQ%>';
  	var url = contextPath + "/intfApp.do";
	
    var param ="strutsAction=" + '<%=IntfAppAction.INTF_APP_REQ%>' +
    "&" + "intfAppDTO.subject=" + maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.title'].value+
    "&" + "intfAppDTO.creator=" + maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.empDesc'].value+
    "&" + "intfAppDTO.documentType=" + "woDayRpt"+
    "&" + "intfAppDTO.documentID=" + maWoDayRptDetailForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value+
    "&" + "intfAppDTO.reportNameArr=" + "woDayRpt"+","+"finsExam"
    "&" + "intfAppDTO.wrkDayRptId=" + maWoDayRptDetailForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value+
    "&" + "intfAppDTO.arg=" + "reportName#woDayRpt#wrkDayRptId#"+maWoDayRptDetailForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value+
    "#strutsAction#0#compNo#"+"<%=loginUser.getCompNo()%>"+"#";
  	
    
    XMLHttpPostVal(url, param, 'afterApp');
}

function afterApp(ajaxXmlDoc)
{
	code = parseXmlDoc(ajaxXmlDoc, 'DESC');
	//XML 결과값 1은 정상
	if(code[0]=="0")
	{
	    var url   = "<%=appAsUrl%>";

	    var popWidth = 650;
	    var popHeight = 600;

	    // pop up이 중앙에 위치하게 한다.
	    var TopPosition  = (screen.height/2 - popHeight/2);
	    var LeftPosition = (screen.width/2 - popWidth/2);

	    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
	              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
	    pos = pos + ",toolbar=no, scrollbars=no, status=no";
	    
	    var user ="<%=loginUser.getEmpId()%>";
	     var param = "?" + "userID=" + user +
	                "&" + "docID=" + code[1]; 
   
	     //alert(url+param);
	    window.open(url + param, "", pos);
	}
	else
	{
		//인터페이스에 에러가 있습니다. 관리자에게 확인해주세요.
		alertMessage1('<bean:message key="MESSAGE.CMSG103"/>');
        return;
	}
}

/**
 * goBDREPORT
 */
 function goBdreport(){
     //goPrint();
     var wrkDayRptId=maWoDayRptDetailForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value;
     if(wrkDayRptId ==""||wrkDayRptId==null){
         alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
         return;
     }
 
     openUbiReport("woDayRpt", "compNo="+loginUser.compNo+"&wrkDayRptId="+wrkDayRptId);
 }
 
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maWoDayRptFuncInsDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maWoDayRptCommonDTO.wrkDayRptId" />
	<html:hidden property="maWoDayRptDetailDTO.wrkDayRptId" />
	<html:hidden property="maWoDayRptDetailDTO.empId" />
	<html:hidden property="maWoDayRptDetailDTO.deptId" />
	<html:hidden property="maWoDayRptDetailDTO.wrkDayRptStatus" />
	<html:hidden property="maWoDayRptDetailDTO.eqLocId" />
	<html:hidden property="appReqCommonDTO.objectId"/>
	<html:hidden property="appReqCommonDTO.apprType"/>
 	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.securGrade" />
 	<html:hidden property="maDocLibCommonDTO.docCateg" />
 	<html:hidden property="maDocLibCommonDTO.description" />
	<div class="article_box">
		<div class="form_box">
			<!-- 작성자 -->
			<div class="field">
				<label><bean:message key="LABEL.writeBy"/></label>
				<div class="input_read">
					<html:text property="maWoDayRptDetailDTO.empDesc" readonly="true"/>
				</div>
			</div>
			<!-- 부서 -->
			<div class="field">
				<label><bean:message key="LABEL.dept"/></label>
				<div class="input_read">
					<html:text property="maWoDayRptDetailDTO.deptDesc" readonly="true"/>
				</div>
			</div>
			<!-- 시설위치 -->
			<div class="field">
				<label><bean:message key="LABEL.mngFieldDesc"/></label>
				<div class="input_box">
					<html:text property="maWoDayRptDetailDTO.eqLocDesc" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 일자 -->
			<div class="field">
				<label><bean:message key="LABEL.date"/></label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="maWoDayRptDetailDTO.startDate" tabindex="20" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box input_carendar">
						<html:text property="maWoDayRptDetailDTO.endDate" tabindex="30" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
			</div>
			<!-- 시간 -->
			<div class="field">
				<label><bean:message key="LABEL.time"/></label>
				<div class="input_box">
					<html:text property="maWoDayRptDetailDTO.workTime"  tabindex="20" />
				</div>
			</div>
			<!--상태 -->
            <div class="field">
            	<label><bean:message key="LABEL.status"/></label>
                <div class="input_read">
                  <html:text property="maWoDayRptDetailDTO.wrkDayRptStatusDesc" readonly="true" />
                </div>
          	</div>
			<!-- 제목 -->
			<div class="field_long">
				<label><bean:message key="LABEL.title"/></label>
				<div class="input_box">
					<html:text property="maWoDayRptDetailDTO.title" tabindex="30"/>
				</div>
			</div>
			<!-- 내용 -->
			<div class="field_long">
				<label><bean:message key="LABEL.contents"/></label>
				<div class="input_box">
					<html:textarea property="maWoDayRptDetailDTO.contents" styleClass="ta150" tabindex="40" />
				</div>
			</div>
			
			<!-- 계획일자 -->
            <div class="field">
                <label><bean:message key="LABEL.planDate"/></label>
                <div class="input_box">
                    <html:text property="maWoDayRptDetailDTO.planDate"  tabindex="50" />
                    <p class="open_calendar"><span>날짜</span></p>
                </div>
            </div>
            <!-- 시간 -->
            <div class="field">
                <label><bean:message key="LABEL.planWrkTime"/></label>
                <div class="input_box">
                    <html:text property="maWoDayRptDetailDTO.planTime"  tabindex="60" />
                </div>
            </div>
            <!-- 내용 -->
            <div class="field_long">
                <label><bean:message key="LABEL.planContents"/></label>
                <div class="input_box">
                    <html:textarea property="maWoDayRptDetailDTO.planContents" styleClass="ta150" tabindex="70" />
                </div>
            </div>
            <!-- 종류 -->
			<div class="field">
				<label><bean:message key="LABEL.wrkdayrptType"/></label>
				<div class="input_box">
					<html:text property="maWoDayRptDetailDTO.wrkdayrptTypeDesc" tabindex="30" />
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
            <!-- 작성일자 -->
			<div class="field">
				<label><bean:message key="LABEL.updDate"/></label>
				<div class="input_read input_carendar">
					<html:text property="maWoDayRptDetailDTO.wrkDate" readonly="true"/>
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>