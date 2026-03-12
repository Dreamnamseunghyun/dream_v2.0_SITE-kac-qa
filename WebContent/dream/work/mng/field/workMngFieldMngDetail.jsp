<%--===========================================================================
현장-상세
author  kim21017
version $Id: workMngFieldMngDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.work.mng.field.action.WorkMngFieldMngDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<html>
<head>
<!-- 현장-상세-->
<title><bean:message key="TAB.workMngFieldMngList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	setTitle("workMngFieldDetailDTO.fdlocDesc");
	setForUpdate();
	
	acSysDesc("workMngFieldDetailDTO.mnginsfieldStatusDesc","workMngFieldDetailDTO.mnginsfieldStatus","MNGINSFIELD_STATUS",true);
}

function goSave(){
	workMngFieldMngDetailForm.strutsAction.value = '<%= WorkMngFieldMngDetailAction.DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/workMngFieldMngDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(workMngFieldMngDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(workMngFieldMngDetailForm.elements['workMngFieldDetailDTO.mnginsfieldId'].value);
    getTopPage().afterSaveAll(currentPageId);
}


function goOpen(pageId)
{
    goTabPage(pageId);
}

function goTabPage(pageId)
{
    var form = document.workMngFieldMngDetailForm;

    if(pageId == "maDocLibList" || pageId == "workMngFieldMngDocLibList")
    {   
        workMngFieldMngDetailForm.elements['maDocLibCommonDTO.objectId'].value = workMngFieldMngDetailForm.elements['workMngFieldMngCommonDTO.mnginsfieldId'].value;
        workMngFieldMngDetailForm.elements['maDocLibCommonDTO.objectType'].value = "MNGFIELD";
        workMngFieldMngDetailForm.elements['maDocLibCommonDTO.description'].value = workMngFieldMngDetailForm.elements['workMngFieldDetailDTO.fdlocDesc'].value;
        goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
    }
    else
        goCommonTabPage(form, '' , pageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/workMngFieldMngDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="workMngFieldMngCommonDTO.mnginsfieldId" />
	<html:hidden property="workMngFieldDetailDTO.mnginsfieldId" /><!-- key 값  -->
	<html:hidden property="workMngFieldDetailDTO.mnginslstId" />
	<html:hidden property="workMngFieldDetailDTO.mnginsfieldStatus" />
	<html:hidden property="workMngFieldDetailDTO.fdlocId" />
	<html:hidden property="workMngFieldDetailDTO.aplocId" />
	
	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
    <html:hidden property="maDocLibCommonDTO.objectType" />
    <html:hidden property="maDocLibCommonDTO.description" />
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
		<!-- 관리검사명 -->
            <div class="field">
                <label><bean:message key="LABEL.mngDesc"/></label>
                <div class="input_read">
                    <html:text property="workMngFieldDetailDTO.fdlocDesc" tabindex="10" readonly="true"/>
                </div>
            </div>
            <!-- 공항명 -->
            <div class="field">
                <label><bean:message key="LABEL.airportDesc"/></label>
                <div class="input_read">
                    <html:text property="workMngFieldDetailDTO.fdlocDesc" tabindex="20" readonly="true"/>
                </div>
            </div>
		   <!-- 현장 -->
			<div class="field">
				<label><bean:message key="LABEL.mngFieldDesc"/></label>
				<div class="input_read">
					<html:text property="workMngFieldDetailDTO.fdlocDesc" tabindex="30" readonly="true"/>
				</div>
			</div>
		      
		   <!-- 진행상태 -->
			<div class="field">
				<label><bean:message key="LABEL.proStatus"/></label>
				<div class="input_box">
					<html:text property="workMngFieldDetailDTO.mnginsfieldStatusDesc" tabindex="40"/>
					<p class="open_spop"><a> <span>조회</span></a></p>
				</div>
			</div>
			<!--수검시작일자 -->
			<div class="field">
				<label><bean:message key="LABEL.examStartDate1"/></label>
				<div class="input_read">
					<html:text property="workMngFieldDetailDTO.startDate" tabindex="50" readonly="true"/>
				</div>
			</div>
			<!-- 수검종료일자 -->
			<div class="field">
				<label><bean:message key="LABEL.examEndDate1"/></label>
				<div class="input_read">
					<html:text property="workMngFieldDetailDTO.endDate" tabindex="60" readonly="true"/>
				</div>
			</div>
			<!-- 비고 -->
            <div class="field_long">
                <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                    <html:textarea property="workMngFieldDetailDTO.remark" styleClass="ta50" tabindex="95" />
                </div>
            </div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>