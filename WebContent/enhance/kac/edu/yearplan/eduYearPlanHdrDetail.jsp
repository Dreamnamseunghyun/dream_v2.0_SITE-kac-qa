<%--===========================================================================
교육훈련계획 - 상세
author  
version $Id: $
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
<%@ page import="enhance.kac.edu.yearplan.action.EduYearPlanHdrDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<title>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript"> // 저장 시 수행되는 action
<!--//

function loadPage() 
{
    if(ckCreate(currentPageId))
	{
    	goInput();
	}
    else 
    {
    	goUpdate();
    }
    
    setTitle("eduYearPlanHdrDetailDTO.title");
    
    setForUpdate();
}

function goInput()
{
	$('.b_pdf').hide();
	$('.b_bdreport').hide();
    sequenceNextVal('SQAEDUYEARPLAN_ID'); 
}

function goUpdate()
{
	$('.b_pdf').show();
	$('.b_bdreport').show();
}

function setSequenceVal(sequenceVal)
{
    eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.eduId'].value = sequenceVal;
    eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.eduNo'].value = sequenceVal;
    eduYearPlanHdrDetailForm.elements['eduYearPlanCommonDTO.eduId'].value = sequenceVal;
}

function goSave()
{
    //================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;
    
    //strutsAction 셋팅.
    if(ckCreate(currentPageId)) eduYearPlanHdrDetailForm.strutsAction.value = "<%=EduYearPlanHdrDetailAction.STD_HDR_DETAIL_INPUT%>";
    else eduYearPlanHdrDetailForm.strutsAction.value = '<%=EduYearPlanHdrDetailAction.STD_HDR_DETAIL_UPDATE%>'; 
    
    var actionUrl = contextPath + "/eduYearPlanHdrDetail.do";

    XMLHttpPost(actionUrl, FormQueryString(eduYearPlanHdrDetailForm), 'afterSave');
}

 function afterSave(ajaxXmlDoc)
 {
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     eduYearPlanHdrDetailForm.elements['eduYearPlanCommonDTO.eduId'].value = eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.eduId'].value;

     if (parent.findGridRow)	parent.findGridRow(eduYearPlanHdrDetailForm.elements['eduYearPlanCommonDTO.eduId'].value);
     setTitle("eduYearPlanHdrDetailDTO.title");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
 }
 
function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.eduYearPlanHdrDetailForm;

    //결재
    eduYearPlanHdrDetailForm.elements['appReqCommonDTO.objectId'].value = eduYearPlanHdrDetailForm.elements['eduYearPlanCommonDTO.eduId'].value;
    eduYearPlanHdrDetailForm.elements['appReqCommonDTO.apprType'].value = "EDUYEAR";
    
	if(pageId == "eduYearPlanDocList")
	{	
		eduYearPlanHdrDetailForm.elements['maDocLibCommonDTO.objectId'].value = eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.eduId'].value;
		eduYearPlanHdrDetailForm.elements['maDocLibCommonDTO.objectType'].value = "EDUYEAR";  //EQMSTR docDesc
		eduYearPlanHdrDetailForm.elements['maDocLibCommonDTO.description'].value = eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.title'].value;
		goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
	}
	else
		goCommonTabPage(form, '' , pageId);
    
}

/**
 * 적용
 */
function goConfirm(){
	return;
	/*
	if(checkIsUpdate(document)){
		 alertMessage1("<bean:message key='MESSAGE.MSG0036'/>");
	 }else{
		 getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0037'/>", function(result){
			 if(result){
				//================================
				// 필수 항목 체크한다.
				//================================
				if(checkValidation()) return;
				
				 eduYearPlanHdrDetailForm.strutsAction.value = '< %=EduYearPlanHdrDetailAction.STD_HDR_DETAIL_CONFIRM%>';
				 var actionUrl = contextPath + "/eduYearPlanHdrDetail.do";
					XMLHttpPost(actionUrl, FormQueryString(eduYearPlanHdrDetailForm), 'afterConfirm');
			 }
			});
	 }
	*/
}

/**
 * 적용 후 호출
 */
function afterConfirm(ajaxXmlDoc)
{
	alertMessage1("<bean:message key='MESSAGE.MSG0038'/>");
	//작성상태 = C - 적용
		eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.status'].value = "C";
		valSysDirCode('eduYearPlanHdrDetailDTO.status', 'eduYearPlanHdrDetailDTO.statusDesc', 'EDUYEARPLAN_STATUS', true);
	 if (parent.findGridRow)	parent.findGridRow(eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.eduId'].value);
}

/**
 * 완료
 */ 
function goRevcompleted()
{
	var revStatus = eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.revisionStatusId'].value;
	var objId = eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.eduId'].value;
	var objNo = eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.eduNo'].value;
	var revhistId = eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.revisionhistId'].value;
 
	revCompleted(revStatus, objId, objNo, revhistId, "EDUYEAR");
}

function afterRevcompleted(ajaxXmlDoc)
{
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	alertMessage1("<bean:message key='MESSAGE.CMSG102'/>");
	//조회후 선택!
	if(parent.findGridRow) parent.findGridRow(eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.eduId'].value);
	if(parent.goTabPage) parent.goTabPage(currentPageId);
}

/**
 * 개정
 */ 
function goRevision()
{
	var revhistId = eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.revisionhistId'].value;
	var desc = eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.title'].value;
	
	openRev("commRevRevision", revhistId, desc, currentPageId);
}

function goRevisionhistory()
{
	openRevHistory(eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.eduId'].value, eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.eduNo'].value);
}

/**
 * 결재모듈
 */ 
function goApproval()
{
	 if(checkIsUpdate(document)){
		 alertMessage1("<bean:message key='MESSAGE.MSG0033'/>");
	 }else{
		 var eduId = eduYearPlanHdrDetailForm.elements['eduYearPlanCommonDTO.eduId'].value;
		 
		 //APPR_TYPE:결재구분상태[예:일일작업:WODAY] , OBJECT_ID, 
		 appAction(eduId, "EDUYEAR");
	 }
}

function appAction(objectId, apprType)
{
	 var param = "strutsAction="+strutsActionApproval + 
		        "&appReqCommonDTO.objectId="+objectId +
	 			"&appReqCommonDTO.apprType=" + apprType;
	  
	 openLayerPopup("appReqDetail",param);
}

function afterApproval()
{
	if (parent.findGridRow)	parent.findGridRow(eduYearPlanHdrDetailForm.elements['eduYearPlanCommonDTO.eduId'].value);
	goClose('eduYearPlanHdrDetail');
}

/**
 * 결재이력 팝업
 */
function goApprhist()
{
    
    var objectId = eduYearPlanHdrDetailForm.elements['appReqCommonDTO.objectId'].value;
    var apprType = eduYearPlanHdrDetailForm.elements['appReqCommonDTO.apprType'].value;
     
    var param = "appReqCommonDTO.objectId="+objectId +
                "&appReqCommonDTO.apprType="+apprType;
    openLayerPopup("maAppPrcList", param);
}

/**
 * Check Status 
 */
function chkStatus()
{
    var manualStatus = eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.status'].value;
     //W:작성중 , R:결재요청 , P:결재중 , C:결재완료,  D: 결재반려

    if(manualStatus=="W")
    {
        hideBtn('apprhist');
        
        if("W"!=eduYearPlanHdrDetailForm.elements['eduYearPlanHdrDetailDTO.revisionStatusId'].value)
        {
        	 showBtn('approval');
        }       
    }
    else
    {
        hideBtn('approval');
        showBtn('apprhist');
    }
    
 
}


function goPdf(){
    
    var eduyearplanId=eduYearPlanHdrDetailForm.elements['eduYearPlanCommonDTO.eduId'].value;
    openUbiReport("eduYearPlan", "compNo="+loginUser.compNo+"&eduyearplanId="+eduyearplanId);
}

function goWopdf(){
    
    var eduyearplanId=eduYearPlanHdrDetailForm.elements['eduYearPlanCommonDTO.eduId'].value;
    openUbiReport("edutraterm", "compNo="+loginUser.compNo+"&eduyearplanId="+eduyearplanId);
}

function goBdreport(){
    
    var eduyearplanId=eduYearPlanHdrDetailForm.elements['eduYearPlanCommonDTO.eduId'].value;
    openUbiReport("eduTraEmp", "compNo="+loginUser.compNo+"&eduyearplanId="+eduyearplanId);
}

function goEqpdf(){
    return;
    /*
    var eduyearplanId=eduYearPlanHdrDetailForm.elements['eduYearPlanCommonDTO.eduId'].value;
    openUbiReport("eduTch", "compNo="+loginUser.compNo+"&eduyearplanId="+eduyearplanId);
    */
}
 
//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/eduYearPlanHdrDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="eduYearPlanCommonDTO.eduId"/>
	<html:hidden property="eduYearPlanHdrDetailDTO.eduId"/>
	<html:hidden property="eduYearPlanHdrDetailDTO.eduNo"/>
	<html:hidden property="eduYearPlanHdrDetailDTO.status"/>
	<html:hidden property="eduYearPlanHdrDetailDTO.statusDesc"/>
	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.description" />
 	<html:hidden property="eduYearPlanHdrDetailDTO.revisionhistId" />
	<html:hidden property="eduYearPlanHdrDetailDTO.revisionStatusId" />
	<html:hidden property="eduYearPlanHdrDetailDTO.isLastVersion" />
	
	<html:hidden property="appReqCommonDTO.objectId"/>
	<html:hidden property="appReqCommonDTO.apprType"/>
	
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 제목 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.title"/></label>
				<div class="input_box">
					<html:text property="eduYearPlanHdrDetailDTO.title" tabindex="30" />
				</div>
			</div>
			<!-- 년도 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.year"/></label>
				<div class="input_box">
					<html:text property="eduYearPlanHdrDetailDTO.year" tabindex="20" onkeydown="javascript:onlyNumberInput(event);"  maxlength="4"/>
					<p class="open_year_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="eduYearPlanHdrDetailDTO.remark" styleClass="ta50" tabindex="50" />
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
