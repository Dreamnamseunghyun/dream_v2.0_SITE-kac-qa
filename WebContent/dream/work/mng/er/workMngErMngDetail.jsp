<%--===========================================================================
지적사항
author  kim21017
version $Id: workMngErMngDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.work.mng.er.action.WorkMngErMngDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<html>
<head>
<!-- 지적사항-->
<title><bean:message key="TAB.workMngErList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var fdLocAc;

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("workMngErDetailDTO.description");
	setForUpdate();
	
	//중요정도
	acSysDesc("workMngErDetailDTO.imptGradeDesc","workMngErDetailDTO.imptGrade","IMPT_GRADE",true);
	//종결여부
	acSysDesc("workMngErDetailDTO.mnginserStatusDesc","workMngErDetailDTO.mnginserStatus","MNGINSER_STATUS",true);
}

function goSave(){
	
	workMngErMngDetailForm.strutsAction.value = '<%= WorkMngErMngDetailAction.FIELD_DETAIL_UPDATE %>';
	var actionUrl = contextPath + "/workMngErMngDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(workMngErMngDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(workMngErMngDetailForm.elements['workMngErMngCommonDTO.mnginserId'].value);
    getTopPage().afterSaveAll(currentPageId);
}




function goOpen(pageId)
{
    goTabPage(pageId);
}

function goTabPage(pageId)
{
    var form = document.workMngErMngDetailForm;

    if(pageId == "maDocLibList" || pageId == "workMngErDocLibList")
    {   
        workMngErMngDetailForm.elements['maDocLibCommonDTO.objectId'].value = workMngErMngDetailForm.elements['workMngErMngCommonDTO.mnginserId'].value;
        workMngErMngDetailForm.elements['maDocLibCommonDTO.objectType'].value = "MNGER";
        workMngErMngDetailForm.elements['maDocLibCommonDTO.description'].value = workMngErMngDetailForm.elements['workMngErDetailDTO.description'].value;
        goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
    }
    else
        goCommonTabPage(form, '' , pageId);
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/workMngErMngDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="workMngErMngCommonDTO.mnginserId"/>
	<html:hidden property="workMngErDetailDTO.mnginserId"/>
	<html:hidden property="workMngErDetailDTO.mnginslstId"/>
	<html:hidden property="workMngErDetailDTO.aplocId"/>
	<html:hidden property="workMngErDetailDTO.fdlocId"/>
	<html:hidden property="workMngErDetailDTO.imptGrade"/>
	<html:hidden property="workMngErDetailDTO.mnginserStatus"/>
	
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
                    <html:text property="workMngErDetailDTO.mnginsDesc" tabindex="05" readonly="true"/>
                </div>
            </div>
            <div class="field_blank"></div>
		<!-- 공항명 -->
            <div class="field">
                <label><bean:message key="LABEL.airportDesc"/></label>
                <div class="input_read">
                    <html:text property="workMngErDetailDTO.aplocDesc" tabindex="10" readonly="true"/>
                </div>
            </div>
		    <!-- 현장명 -->
			<div class="field">
				<label><bean:message key="LABEL.mngFieldDesc"/></label>
				<div class="input_read">
					<html:text property="workMngErDetailDTO.fdlocDesc" tabindex="20" readonly="true"/>
				</div>
			</div>
			<!--제목 -->
			<div class="field_long">
				<label><bean:message key="LABEL.title"/></label>
				<div class="input_read">
					<html:text property="workMngErDetailDTO.description" tabindex="30" readonly="true"/>
				</div>
			</div>
			<!-- 팀장 -->
			<div class="field">
				<label><bean:message key="LABEL.teamLeader"/></label>
				<div class="input_box">
					<html:text property="workMngErDetailDTO.tleader" tabindex="40"/>
				</div>
			</div>
			<!-- 검사관 -->
            <div class="field">
                <label><bean:message key="LABEL.examiner"/></label>
                <div class="input_box">
                    <html:text property="workMngErDetailDTO.examiner" tabindex="50"/>
                </div>
            </div>
            <!-- 중요정보 -->
            <div class="field">
                <label><bean:message key="LABEL.imptGrade"/></label>
                <div class="input_box">
                    <html:text property="workMngErDetailDTO.imptGradeDesc" tabindex="60"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
            <!-- 종결여부 -->
            <div class="field">
                <label><bean:message key="LABEL.mngInsStatus"/></label>
                <div class="input_box">
                    <html:text property="workMngErDetailDTO.mnginserStatusDesc" tabindex="70"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
            <!-- 부적합사항 -->
            <div class="field_long">
                <label><bean:message key="LABEL.modcdDesc"/></label>
                <div class="input_read">
                    <html:textarea property="workMngErDetailDTO.nonconformity" styleClass="ta50" tabindex="80" readonly="true"/>
                </div>
            </div>
            <!-- 조치(권고)사항 -->
            <div class="field_long">
                <label><bean:message key="LABEL.recommend"/></label>
                <div class="input_box">
                    <html:textarea property="workMngErDetailDTO.recommend" styleClass="ta50" tabindex="90" />
                </div>
            </div>
			<!-- 조치결과 -->
            <div class="field_long">
                <label><bean:message key="LABEL.reCdResult"/></label>
                <div class="input_box">
                    <html:textarea property="workMngErDetailDTO.result" styleClass="ta50" tabindex="100" />
                </div>
            </div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>