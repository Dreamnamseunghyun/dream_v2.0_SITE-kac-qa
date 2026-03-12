<%--===========================================================================
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.part.rpt.mawopthist.action.MaWoPtHistDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="common.bean.User"%>
<%
    User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<title><bean:message key='MENU.PTUSELIST' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">// 저장 시 수행되는 action

function loadPage() 
{
    setTitle("maWoPtHistDetailDTO.partId","maWoPtHistDetailDTO.partDesc");
    setForUpdate();
}

function goTabPage(pageId)
{
	var form = document.maWoPtHistDetailForm;
	goCommonTabPage(form, '' , pageId);
}

</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maWoPtHistDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maWoPtHistCommonDTO.partId" />
	<html:hidden property="maWoPtHistDetailDTO.partId" />
    <div class="article_box">
        <div class="form_box">
            <div class="field">
				<label><bean:message key="LABEL.partNo"/></label>
				<div class="input_read">
					<html:text property="maWoPtHistDetailDTO.partNo"  tabindex="10" readonly="true" />
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.partNameSize"/></label>
				<div class="input_read">
		            <html:text property="maWoPtHistDetailDTO.partDesc" tabindex="20" readonly="true"/>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.parentPart"/></label>
				<div class="input_read">
		            <html:text property="maWoPtHistDetailDTO.parentPart" tabindex="25" readonly="true"/>
				</div>
			</div>
            <div class="field">
				<label><bean:message key="LABEL.issQty"/></label>
				<div class="input_read">
					<html:text property="maWoPtHistDetailDTO.issueQty"  tabindex="30"  readonly="true"/>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.amt"/></label>
				<div class="input_read">
		            <html:text property="maWoPtHistDetailDTO.totPrice" tabindex="40" readonly="true"/>
				</div>
			</div>
	    </div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>             
</body>
</html>
