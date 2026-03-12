<%--===========================================================================
결제요청내역 상세
author  kim21017
version $Id: appReqPrcDetail.jsp,v 1.0 2015/12/04 04:13:54 kim21017 Exp $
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
<%@ page import="dream.pers.appreq.action.AppReqPrcDetailAction"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html:html>
<head>
<title><bean:message key="LABEL.qnaAns"/>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">

function loadPage() 
{
	goTabPage("appReqPrcLineList");
	
	setTitle("appReqPrcDetailDTO.title");
	
	setForUpdate();
}

function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.appReqPrcDetailForm;

	goCommonTabPage(form, '' , pageId);
}
 
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/appReqPrcDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="appReqPrcCommonDTO.apprlistId" />
	<html:hidden property="appReqPrcDetailDTO.apprlistId" />
	<html:hidden property="appReqPrcDetailDTO.apprStatus" />
	<html:hidden property="appReqPrcDetailDTO.apprType" />

	<div class="article_box">
		<div class="form_box">
				<!-- 제목 -->
				<div class="field">
					<label><bean:message key="LABEL.title"/></label>
					<div class="input_read">
						<html:text property="appReqPrcDetailDTO.title" tabindex="10" readonly="true"/>
					</div>
				</div>
				<!-- 요청상태 -->
				<div class="field">
					<label><bean:message key="LABEL.apprStatus"/></label>
					<div class="input_read">
						<html:text property="appReqPrcDetailDTO.apprStatusDesc" tabindex="20" readonly="true"/>
					</div>
				</div>
				<!-- 요청타입 -->
				<div class="field">
					<label><bean:message key="LABEL.apprType"/></label>
					<div class="input_read">
						<html:text property="appReqPrcDetailDTO.apprTypeDesc" tabindex="30" readonly="true"/>
					</div>
				</div>
				<!-- 요청일자 -->
				<div class="field">
					<label><bean:message key="LABEL.appReqDate"/></label>
					<div class="input_read">
						<html:text property="appReqPrcDetailDTO.apprReqDate" tabindex="40" readonly="true"/>
					</div>
				</div>
				<!-- 비고 -->
				<div class="field_long">
					<label><bean:message key="LABEL.contents"/></label>
					<div class="input_read">
						<html:textarea property="appReqPrcDetailDTO.remark" styleClass="ta50" tabindex="50" readonly="true"/>
					</div>
				</div>
			</div> <!-- End of Form_box -->
		</div> <!-- End of Article_box -->
	</html:form>
</body>
</html:html>