<%--===========================================================================
대시보드
author js.lee 
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.dashboard.parent.action.DashboardAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<head>
<!--  -->
<title>대시보드</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="dashboardParentPage">
<!-- 공통메뉴 -->
<script language="javascript">

function loadPage() 
{
	document.getElementById("DASHBOARD_FRAME1").src = contextPath + "/dbEduWork.do";
	document.getElementById("DASHBOARD_FRAME2").src = contextPath + "/dbEquipment.do";
	document.getElementById("DASHBOARD_FRAME3").src = contextPath + "/dbWeekBarChart.do";
	document.getElementById("DASHBOARD_FRAME4").src = contextPath + "/dbPmInsChart.do";
	document.getElementById("DASHBOARD_FRAME5").src = contextPath + "/dbPmFuncInsChart.do";
	document.getElementById("DASHBOARD_FRAME6").src = contextPath + "/dbWorkRunRateChart.do";
	document.getElementById("DASHBOARD_FRAME7").src = contextPath + "/dbPmMonthlyCalendar.do";
}

</script>
</head>
<BODY style="MARGIN: 0px;" marginheight="0" marginwidth="0">
<html:form action="/dashboard">
<html:hidden property="strutsAction"/>

	<style>
	#pg_title {display:none;}
	#content { top:0;  background-color:#f3f3f3;}
	</style>
	
	<div class="kdb_wrap">
		<div style="float:left; margin-right:10px; width:calc(25% - 10px);">
			<div class="kdb_box kdb_st" style="margin:0 0 10px 0; width:100%; height:130px;">
				<iframe id="DASHBOARD_FRAME1" src = "" style="margin: 0px; padding: 0px; margin-left: 0px;" frameborder="0" height="98%" width="100%" scrolling="no" ></iframe>
			</div>
 			<div class="kdb_box kdb_st" style="margin:0 0 10px 0; width:100%; height:130px;">
				<iframe id="DASHBOARD_FRAME2" src = "" style="margin: 0px; padding: 0px; margin-left: 0px;" frameborder="0" height="98%" width="100%" scrolling="no" ></iframe>
			</div>
		</div>
		<div class="kdb_box kdb_time" style="float:left; margin:0 0 10px 0; width:75%; height:270px;">
			<iframe id="DASHBOARD_FRAME3" src = "" style="margin: 0px; padding: 0px; margin-left: 0px;" frameborder="0" height="98%" width="100%" scrolling="no" ></iframe>
		</div>
		<div class="kdb_box kdb_ch" style="float:left; margin:0 10px 10px 0;  width:calc(25% - 10px);height:315px;">
			<iframe id="DASHBOARD_FRAME4" src = "" style="margin: 0px; padding: 0px; margin-left: 0px;" frameborder="0" height="98%" width="100%" scrolling="no" ></iframe>
		</div>
		<div class="kdb_box kdb_ch" style="float:left; margin:0 0 10px 0;  width:calc(25% - 10px);height:315px;">
			<iframe id="DASHBOARD_FRAME5" src = "" style="margin: 0px; padding: 0px; margin-left: 0px;" frameborder="0" height="98%" width="100%" scrolling="no" ></iframe>
		</div>
		<div class="kdb_box kdb_sf" style="float:left; margin:0 0 10px 10px; width:calc(50% - 10px); height:315px;">
			<iframe id="DASHBOARD_FRAME6" src = "" style="margin: 0px; padding: 0px; margin-left: 0px;" frameborder="0" height="98%" width="100%" scrolling="no" ></iframe>
		</div>
		<div class="kdb_box kdb_sc" style="float:left; margin:0 0 20px 0; width:100%; height:550px;">
			<iframe id="DASHBOARD_FRAME7" src = "" style="margin: 0px; padding: 0px; margin-left: 0px;" frameborder="0" height="98%" width="100%" scrolling="no" ></iframe>
		</div>
	</div>	

</html:form> 
</body>
</html>