<%--===========================================================================
체코 레포트
author  kim21017
version $Id: maMonitoring.jsp,v 1.5 2014/07/02 04:13:54 kim21017 Exp $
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
<%@ page import="enhance.dymos.makpi.mamonitoring.action.MaMonitoringAction"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 체코 레포트 -->
<title><bean:message key='MENU.CZMONITORING' /></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">

<script language="javascript">
<!--//
var lang = loginUser.locale;
function loadPage() 
{
	//년월 세팅
	maMonitoringForm.elements['maMonitoringCommonDTO.filterWrkDate'].value = 
		dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);
}


	
function startReportCall()
{
	 //국내설비 바코드
	 reportCall('czechReport','czechReport', "<%=user.getCompNo()%>", "<%=user.getUserId()%>"); 
}

function goSearch()
{
			var url   = contextPath + "/maMonitorPopup.do";

			var popWidth = 1710;
			var popHeight = 1010;

		    // pop up이 중앙에 위치하게 한다.
		    var TopPosition  = (screen.height/2 - popHeight/2);
		    var LeftPosition = (screen.width/2 - popWidth/2);

		    /* var pos = "width=" + popWidth + ",height=" + popHeight + "" +
		              ",top=" + TopPosition + "px,left=" + LeftPosition + "px"; */
		              var pos = 
		            	  "width=" + popWidth+"top=" + TopPosition + "px,left=" + LeftPosition + "px";
		    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
		    
		   /*  var param = "?" + "strutsAction=1001&maMonitoringCommonDTO.filterWrkDate="+
		    maMonitoringForm.elements['maMonitoringCommonDTO.filterWrkDate'].value; */
		    var param = "?" + "maMonitoringCommonDTO.filterWrkDate="+
		    maMonitoringForm.elements['maMonitoringCommonDTO.filterWrkDate'].value;
		    window.open(url + param, "WO_DETAIL", pos);

	
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
	<html:form action="/maMonitoring.do">
	<html:hidden property="strutsAction"/>
		<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
			</div>
			<div class="function_box list">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>
				<div class="fb_group2">
				</div>
			</div>
		</div><!--sheader_box end-->
				<div class="article_box">
			<div class="form_box">
				<!-- 일자 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.yyyymm"/></label>
						<div class="input_box">
							<html:text property="maMonitoringCommonDTO.filterWrkDate" tabindex="10" />
							<p class="open_mon_calendar"><span>날짜</span></p>
						</div>
				</div>
			</div>
		</div><!--article_box end-->
	 </div> <!--  End of section_wrap -->
	</html:form>
</BODY>
</html>