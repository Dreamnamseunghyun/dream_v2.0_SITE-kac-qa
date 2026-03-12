<%--===========================================================================
수범사례
author  kim21017
version $Id: workMngBestDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.work.mng.action.WorkMngBestDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<html>
<head>
<!-- 수범사례-->
<title><bean:message key="TAB.workMngBestList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var fdLocAc;

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("workMngBestDetailDTO.description");
	setForUpdate();
	
	 //공항명
    fdLocAc = new autoC({"workMngBestDetailDTO.fdlocDesc":"full_desc"});
    fdLocAc.setTable("TAEQLOC");
    fdLocAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       ,"eqloc_lvl_type":"L"
       });
    fdLocAc.setKeyName("workMngBestDetailDTO.fdlocId");
    fdLocAc.setAcResultMap({
        "workMngBestDetailDTO.fdlocId":"eqloc_id"
    });
    fdLocAc.init();
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAMNGINSBEST_ID');
	// 공항명도 가지고 와야 함
    var ifm = getParentIframe("workMngDetail");
    workMngBestDetailForm.elements['workMngBestDetailDTO.aplocId'].value=ifm.workMngDetailForm.elements['workMngDetailDTO.aplocId'].value
    workMngBestDetailForm.elements['workMngBestDetailDTO.aplocDesc'].value=ifm.workMngDetailForm.elements['workMngDetailDTO.aplocDesc'].value
}

function setSequenceVal(sequenceVal)
{
	workMngBestDetailForm.elements['workMngBestDetailDTO.mnginsbestId'].value = sequenceVal;
	workMngBestDetailForm.elements['workMngBestListDTO.mnginsbestId'].value = sequenceVal;
}

function goSave(){
	if(ckCreate(currentPageId)) workMngBestDetailForm.strutsAction.value = '<%=WorkMngBestDetailAction.FIELD_DETAIL_INPUT%>';
	else workMngBestDetailForm.strutsAction.value = '<%= WorkMngBestDetailAction.FIELD_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/workMngBestDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(workMngBestDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(workMngBestDetailForm.elements['workMngBestListDTO.mnginsbestId'].value);
    getTopPage().afterSaveAll(currentPageId);
}


function goOpen(pageId)
{
    goTabPage(pageId);
}

function goTabPage(pageId)
{
    var form = document.workMngBestDetailForm;

    if(pageId == "maDocLibList" || pageId == "workMngBestDocLibList")
    {   
        workMngBestDetailForm.elements['maDocLibCommonDTO.objectId'].value = workMngBestDetailForm.elements['workMngBestListDTO.mnginsbestId'].value;
        workMngBestDetailForm.elements['maDocLibCommonDTO.objectType'].value = "MNGBEST";
        workMngBestDetailForm.elements['maDocLibCommonDTO.description'].value = workMngBestDetailForm.elements['workMngBestDetailDTO.description'].value;
        goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
    }
    else
        goCommonTabPage(form, '' , pageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/workMngBestDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="workMngCommonDTO.mnginslstId"/>
    <html:hidden property="workMngBestListDTO.mnginsbestId"/>
    <html:hidden property="workMngBestListDTO.mnginslstId"/>
    <html:hidden property="workMngBestDetailDTO.mnginsbestId"/>
    <html:hidden property="workMngBestDetailDTO.mnginslstId"/>
    
    <html:hidden property="workMngBestDetailDTO.aplocId"/>
    <html:hidden property="workMngBestDetailDTO.fdlocId"/>
    
    <html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
    <html:hidden property="maDocLibCommonDTO.objectType" />
    <html:hidden property="maDocLibCommonDTO.description" />
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
		   <!-- 공항명 -->
			<div class="field">
				<label><bean:message key="LABEL.airportDesc"/></label>
				<div class="input_read">
					<html:text property="workMngBestDetailDTO.aplocDesc" tabindex="10" readonly="true"/>
				</div>
			</div>
		  <!-- 현장명 -->
			<div class="field">
				<label><bean:message key="LABEL.mngFieldDesc"/></label>
				<div class="input_box">
					<html:text property="workMngBestDetailDTO.fdlocDesc" tabindex="20"/>
					<p class="open_spop"><a> <span>조회</span></a></p>
				</div>
			</div>
			<!--제목 -->
			<div class="field">
				<label><bean:message key="LABEL.title"/></label>
				<div class="input_box">
					<html:text property="workMngBestDetailDTO.description" tabindex="30"/>
				</div>
			</div>
			<!-- 내용 -->
			<div class="field_long">
				<label><bean:message key="LABEL.contents"/></label>
				<div class="input_box">
					<html:textarea property="workMngBestDetailDTO.contents" tabindex="40" styleClass="ta50"/>
				</div>
			</div>
			<!-- 비고 -->
            <div class="field_long">
                <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                    <html:textarea property="workMngBestDetailDTO.remark" styleClass="ta50" tabindex="95" />
                </div>
            </div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>