<%--===========================================================================
교육훈련기록 교육
author  kim21017
version $Id: eduHistUsrplanDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="enhance.kac.edu.hist.action.EduHistUsrplanDetailAction"%>
<html>
<head>
<!-- 기능정의-->
<title><bean:message key="TAB.eduHistUsrplanList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
function loadPage() 
{
	setTitle("eduHistUsrplanDetailDTO.description");
	setForUpdate();
}

function goSave(){
	if(checkValidation()) return;
	
	eduHistUsrplanDetailForm.strutsAction.value = '<%= EduHistUsrplanDetailAction.EDU_HIST_USRPLAN_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/eduHistUsrplanDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(eduHistUsrplanDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    
	if (parent.findGridRow)	parent.findGridRow(eduHistUsrplanDetailForm.elements['eduHistUsrplanDetailDTO.eduUsrplanId'].value);
	setTitle("eduHistUsrplanDetailDTO.description");
    getTopPage().afterSaveAll(currentPageId);
}


//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/eduHistUsrplanDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="eduHistCommonDTO.empId"/>
	<html:hidden property="eduHistUsrplanDetailDTO.eduUsrplanId"/>
	
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 교육명 -->
			<div class="field">
				<label><bean:message key="LABEL.trainDesc"/></label>
				<div class="input_read">
					<html:text property="eduHistUsrplanDetailDTO.description" tabindex="10" readonly="true"/>
				</div>
			</div>
			<!-- 교육종류 -->
			<div class="field">
				<label><bean:message key="LABEL.eduType"/></label>
				<div class="input_read">
					<html:text property="eduHistUsrplanDetailDTO.eduCrslstType" tabindex="20" readonly="true"/>
				</div>
			</div>
			<!-- 교육기관 -->
			<div class="field">
				<label><bean:message key="LABEL.trainAgency"/></label>
				<div class="input_read">
					<html:text property="eduHistUsrplanDetailDTO.eduInst" tabindex="30" readonly="true"/>
				</div>
			</div>
			<!-- 입교일자 -->
			<div class="field">
				<label><bean:message key="LABEL.eduEnterDate"/></label>
				<div class="input_read">
					<html:text property="eduHistUsrplanDetailDTO.startDate" tabindex="40" readonly="true"/>
				</div>
			</div>
			<!-- 수료일자 -->
			<div class="field">
				<label><bean:message key="LABEL.eduCompDate"/></label>
				<div class="input_read">
					<html:text property="eduHistUsrplanDetailDTO.endDate" tabindex="50" readonly="true"/>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="eduHistUsrplanDetailDTO.remark" styleClass="ta50" tabindex="70"/>
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>