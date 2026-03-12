<%--===========================================================================
점검일지 수정이력
author  hankyul
version $Id$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="dream.mgr.dtchange.action.MgrDtChangeDetailAction"%>
<%@ page import="common.bean.User"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html:html>
<head>
<!-- Audit Trail -->
<title><bean:message key='MENU.DTCHANGE' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">

function loadPage() 
{
	setTitle("mgrDtChangeDetailDTO.updTime","mgrDtChangeDetailDTO.dataCudTypeDesc");
	
	setForUpdate();
	
	goTabPage("mgrDtChangeHistList");
}

function goTabPage(pageId) 
{
    var form = document.mgrDtChangeDetailForm;
    
    goCommonTabPage(form, '' , pageId);
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/mgrDtChangeDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="mgrDtChangeCommonDTO.datachangelogId" />
	<html:hidden property="mgrDtChangeCommonDTO.datachangelogDtlId" />
	<html:hidden property="mgrDtChangeCommonDTO.objectId" />
	<html:hidden property="mgrDtChangeDetailDTO.datachangelogId" />
	<html:hidden property="mgrDtChangeDetailDTO.datachangelogDtlId" />
	<html:hidden property="mgrDtChangeDetailDTO.eqlocId" />
	<html:hidden property="mgrDtChangeDetailDTO.equipId" />
	<html:hidden property="mgrDtChangeDetailDTO.procSubTypeId" />
	<html:hidden property="mgrDtChangeDetailDTO.updBy" />
	<html:hidden property="mgrDtChangeDetailDTO.objectId" />
	<html:hidden property="mgrDtChangeHistListDTO.datachangelogDtlId" />
	<html:hidden property="mgrDtChangeHistListDTO.datachangelogId" />
	<html:hidden property="mgrDtChangeHistListDTO.objectId" />
	
	<div class="article_box">
		<div class="form_box">
			<!-- 시설위치 -->
			<div class="field">
				<label><bean:message key="LABEL.location"/></label>
				<div class="input_read">
					<html:text property="mgrDtChangeDetailDTO.eqlocDesc" tabindex="10" readonly="true"/>
				</div>
			</div>
			<!-- 시설명 -->
			<div class="field">
				<label><bean:message key="LABEL.equipDesc"/></label>
				<div class="input_read">
					<html:text property="mgrDtChangeDetailDTO.eqDesc" tabindex="20" readonly="true"/>
				</div>
			</div>
			<!-- 점검종류 -->
			<div class="field">
				<label><bean:message key="LABEL.procSubType"/></label>
				<div class="input_read">
					<html:text property="mgrDtChangeDetailDTO.procSubTypeDesc" tabindex="30" readonly="true"/>
				</div>
			</div>
			<!-- 변경자 -->
			<div class="field">
				<label><bean:message key="LABEL.changeBy"/></label>
				<div class="input_read">
					<html:text property="mgrDtChangeDetailDTO.updByDesc" tabindex="40" readonly="true"/>
				</div>
			</div>
			<!-- 변경일자 -->
			<div class="field">
				<label><bean:message key="LABEL.changeDate"/></label>
				<div class="input_read">
					<html:text property="mgrDtChangeDetailDTO.updTime" tabindex="50" readonly="true"/>
				</div>
			</div>
			<!-- 점검항목 -->
			<div class="field">
				<label><bean:message key="LABEL.checkPoint"/></label>
				<div class="input_read">
					<html:text property="mgrDtChangeDetailDTO.pmDesc" tabindex="60" readonly="true"/>
				</div>
			</div>
			<!-- 변경항목 
			<div class="field">
				<label><bean:message key="LABEL.changePointDesc"/></label>
				<div class="input_read">
					<html:text property="mgrDtChangeDetailDTO.changePointDesc" tabindex="70" readonly="true"/>
				</div>
			</div>
			-->
			<!-- 변경사유 -->
			<div class="field">
				<label><bean:message key="LABEL.changeReason"/></label>
				<div class="input_read">
					<html:text property="mgrDtChangeDetailDTO.changeReason" tabindex="80" readonly="true"/>
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>