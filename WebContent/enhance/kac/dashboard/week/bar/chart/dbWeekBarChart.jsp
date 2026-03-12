<%--===========================================================================
대시보드 - 금주작업현황
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.dashboard.week.bar.chart.action.DbWeekBarChartAction" %>
<%@ page import="dream.work.cal.pmrinsperiod.action.WorkCalPmRInsPeriodListAction" %>
<%@ page import="enhance.kac.bd.mng.action.KacBdListAction"%> 
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<style>
body
{
    background: none;
}
</style>
<head>
<title>금주작업현황</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="dashboardChildPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
var bdRateChart;
var pmRateChart;

function loadPage() 
{
	initBdRateChart();
	initPmRateChart();

	findBdRateChart();
 	
}

function findBdRateChart(){
	var url = contextPath + "/dbWeekBarChart.do";
	dbWeekBarChartForm.elements['strutsAction'].value = '<%=DbWeekBarChartAction.BD_BAR_FIND%>';
    
	bdRateChart.clearAll();
	
	$.post(url,FormQueryString(dbWeekBarChartForm), function(_data){
		bdRateChart.parse(_data,"json");
		findPmRateChart();
		
    });
}
function findPmRateChart(){
	var url = contextPath + "/dbWeekBarChart.do";
	dbWeekBarChartForm.elements['strutsAction'].value = '<%=DbWeekBarChartAction.PM_BAR_FIND%>';
    
	pmRateChart.clearAll();
	
	$.post(url,FormQueryString(dbWeekBarChartForm), function(_data){
		pmRateChart.parse(_data,"json");
    });
}

function initBdRateChart(){
	 bdRateChart =  new dhtmlXChart({
			view:"stackedBar",
			container:"bdratechartbox",
			value:"#STOPHOUR#",
			color: "#ff4b0c",   
			//gradient:"falling",
			tooltip:{
				template:"#STOPHOUR#"
			},
			xAxis:{
				template:"'#DAY#",
				step:1
			},
			yAxis:{},
			legend:{
				values:[{text:"장애시간",color:"#ff4b0c"}],
				valign:"middle",
				align:"right",
				width:90,
				layout:"y"
			}
		});
}

function initPmRateChart(){
	 pmRateChart =  new dhtmlXChart({
			view:"stackedBar",
			container:"pmratechartbox",
			value:"#COMPLETED#",
			color: "#6bd0e9",   
			//gradient:"falling",
			tooltip:{
				template:"#RATE#"
			},
			xAxis:{
				template:"'#DAY#",
				step:1
			},
			yAxis:{},
			legend:{
				values:[{text:"<bean:message key='LABEL.woTarget'/>",color:"#ff4b0c"},{text:"<bean:message key='LABEL.completed'/>",color:"#6bd0e9"}],
				valign:"middle",
				align:"right",
				width:90,
				layout:"y"
			}
		});
	 pmRateChart.addSeries({
			value:"#INCOMPLETED#",
			color:"#ff4b0c"
		});
}

function goBdPopup()
{
	var url =  contextPath + "/kacBdList.do";
	var eqLocId = loginUser.eqLocId;
	var eqLocDesc = loginUser.eqLocDesc;
    var startDate = getMinusDay(6);
    var endDate = getToday();
    
	var popWidth = 1010;
	var popHeight = 640;
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
    
    var param = "strutsAction=" + '<%=KacBdListAction.BASE_QUICK_SEARCH%>'
                +"&kacBdCommonDTO.filterEqLocId="+eqLocId
                +"&kacBdCommonDTO.filterEqLocDesc="+eqLocDesc
                +"&kacBdCommonDTO.filterBdSDate="+startDate
                +"&kacBdCommonDTO.filterBdEDate="+endDate
                //+"&kacBdCommonDTO.isFromDashBoard=Y"
                +"&ACTION_FUNCTION=goSearch"
                +"&isDecoratorName=popupPage";
    
    openWindowWithPost(url, "DASHBOARD_POPUP", param, pos);
}

function goPmPopup()
{
	var url =  contextPath + "/workCalPmRInsPeriodList.do";
	var eqLocId = loginUser.eqLocId;
	var eqLocDesc = loginUser.eqLocDesc;
    var startDate = getMinusDay(6);
    var endDate = getToday();
    
	var popWidth = 1010;
	var popHeight = 640;
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
    
    var param = "strutsAction=" + '<%=WorkCalPmRInsPeriodListAction.BASE_QUICK_SEARCH%>'
                +"&workCalPmRInsPeriodCommonDTO.filterEqLocId="+eqLocId
                +"&workCalPmRInsPeriodCommonDTO.filterEqLocDesc="+eqLocDesc
                +"&workCalPmRInsPeriodCommonDTO.filterStartDate="+startDate
                +"&workCalPmRInsPeriodCommonDTO.filterEndDate="+endDate
                +"&workCalPmRInsPeriodCommonDTO.isFromDashBoard=Y"
                +"&ACTION_FUNCTION=goSearch"
                +"&isDecoratorName=popupPage";
    
    openWindowWithPost(url, "DASHBOARD_POPUP", param, pos);
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px;" marginheight="0" marginwidth="0">
<html:form action="/dbWeekBarChart">
<html:hidden property="strutsAction"/>

		<div class="kdb_box kdb_time" style="float:left; margin:0 0 10px 0; width:100%; height:270px;">
			<h3>금주작업현황</h3>
			<ul>
				<li>
					<!-- <div class="chart1_box"></div> -->
					<div id="bdratechartbox" style="width:100%;height:200px;background-color:white;"></div>
					<p><a onclick="goBdPopup();">장애시간현황(주간)</a></p>
				</li>
				<li>
					<!-- <div class="chart1_box"></div> -->
					<div id="pmratechartbox" style="width:100%;height:200px;background-color:white;"></div>
					<p><a onclick="goPmPopup();">예방점검현황(주간)</a></p>
				</li>
			</ul>
		</div>

</html:form> 
</body>
</html>