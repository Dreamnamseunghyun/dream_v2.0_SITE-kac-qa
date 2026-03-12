<%--===========================================================================
조지아 레포트
author  kim21017
version $Id: maGaReport.jsp,v 1.5 2014/07/02 04:13:54 kim21017 Exp $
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
<%@ page import="enhance.dymos.mareport.magareport.action.MaGaDailyReportAction"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<title><bean:message key='MENU.GADAILYREPORT' /></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">

<script language="javascript">
<!--//
var lang = loginUser.locale;

function loadPage() 
{
	maGaDailyReportForm.elements['maGaDailyReportCommonDTO.filterDate'].value = getToday();
	maGaDailyReportForm.elements['maGaDailyReportCommonDTO.filterTime'].value   = '06:30';
}

function goReportprint()
{
	if(checkValidation()) return;
	startReportCall();
}
	
function startReportCall()
{
	 reportCall('gaDailyShiftReport','gaDailyShiftReport', "<%=user.getCompNo()%>", lang,maGaDailyReportForm.elements['maGaDailyReportCommonDTO.filterDate'].value,maGaDailyReportForm.elements['maGaDailyReportCommonDTO.filterTime'].value); 
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
	<html:form action="/maGaDailyReport.do">
	<html:hidden property="strutsAction"/>
		<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="MENU.GADAILYREPORT"/></div>
			</div>
			<div class="function_box list">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
				</div>
				<div class="b_line"></div> 
				<div class="fb_group1">
					 
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="form_box">
				<div class="field">
					<label class="check"><bean:message key="LABEL.date"/></label>
					<div class="input_read input_carendar">
						<html:text property="maGaDailyReportCommonDTO.filterDate" tabindex="10" readonly="true"/>
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 작업종료시간-->
				<div class="field">
					<label class="check"><bean:message key="LABEL.woFromTime"/></label>
						<div class="input_read input_carendar">
							<html:text property="maGaDailyReportCommonDTO.filterTime" tabindex="20" readonly="true"/>
							<p class="open_time"><span>날짜</span></p>
						</div>
				</div>
			</div>
		</div><!--article_box end-->
	 </div> <!--  End of section_wrap -->
	</html:form>
</BODY>
</html>