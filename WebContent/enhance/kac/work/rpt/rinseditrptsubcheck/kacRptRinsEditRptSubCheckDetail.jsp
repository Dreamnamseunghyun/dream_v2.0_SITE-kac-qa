<%--===========================================================================
점검결과수정결재 - 상세
author  kane9529
version $Id$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.work.rpt.rinseditrptsubcheck.action.KacRptRinsEditRptSubCheckAction" %>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html>
<head>
<!-- 근무보고(본사) -->
<title><bean:message key="PAGE.kacRptRinsEditRptSubCheckDetail"/>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">

var empAc;
function loadPage() 
{
// 	setTitle("kacRptRinsEditRptSubCheckDTO.zpmlinslistId","");
}

function goUpdate()
{
	
}

 function goTabPage(pageId)
 {
 	var form = document.kacRptRinsEditRptSubCheckForm;
 	
	goCommonTabPage(form, '', pageId);
 }
 
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/kacRptRinsEditRptSubCheckDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="kacRptRinsEditRptSubCheckDTO.zpmlinslistId" />
	<html:hidden property="kacRptRinsEditRptSubCheckDTO.pmPointId" />
	
	
	<div class="article_box">
		<div class="form_box">
		
		    <div class="field">
				<label>점검결과</label>
				<div class="input_box">
					<html:text property="kacRptRinsEditRptSubCheckDTO.pmPointRsltStatusDesc" tabindex="110" readonly="true"/>
				</div>
			</div>			
			
			<div class="field">
				<label>점검값</label>
				<div class="input_box">
					<html:text property="kacRptRinsEditRptSubCheckDTO.resultValue"  tabindex="120" readonly="true"/>
				</div>
			</div>
		
			<div class="field_long">
				<label>변경사유</label>
				<div class="input_box">
					<html:textarea property="kacRptRinsEditRptSubCheckDTO.remark"  tabindex="130" readonly="true"/>
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>