<%--===========================================================================
교육훈련기록 자격
author  kim21017
version $Id: eduHistUsrcertDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="enhance.kac.edu.hist.action.EduHistUsrcertDetailAction"%>
<html>
<head>
<!-- 기능정의-->
<title><bean:message key="TAB.eduHistUsrcertList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	setTitle("eduHistUsrcertDetailDTO.description");
	setForUpdate();
}

function goInput()
{
}

function goUpdate()
{
}

function goTabPage(pageId)
{
	var form = document.eduHistUsrcertDetailForm;

	goCommonTabPage(form, '' , pageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/eduHistUsrcertDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="eduHistCommonDTO.empId"/>
	<html:hidden property="eduHistUsrcertDetailDTO.eduUsrcertId"/>
	<html:hidden property="eduHistUsrcertDetailDTO.eduCrscertId"/>
	
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 자격증 -->
			<div class="field">
				<label><bean:message key="LABEL.certifi"/></label>
				<div class="input_read">
					<html:text property="eduHistUsrcertDetailDTO.description" tabindex="10" readonly="true"/>
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>