<%--===========================================================================
대시보드 - 항행안전시설 운용율
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.dashboard.work.run.rate.chart.action.DbWorkRunRateChartAction" %>
<%@ page import="enhance.kac.bd.mng.action.KacBdListAction"%> 
<%@ page import="dream.work.cal.pmrinsmonth.action.WorkCalPmRInsMonthListAction" %>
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
<title>항행안전시설 운용율</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="dashboardChildPage">
<!-- 공통메뉴 -->
<!-- Fusion Charts --> 
<script type="text/javascript" src="common/js/fusioncharts.js"></script>
<script type="text/javascript" src="common/js/themes/fusioncharts.theme.fusion.js"></script>
<script language="javascript">
<!--//
var barData;
var lineData;
function loadPage() 
{
	initBarChart();
	//initChart();
}

function initBarChart()
{
	var url = contextPath + "/dbWorkRunRateChart.do";
	dbWorkRunRateChartForm.elements['strutsAction'].value = '<%=DbWorkRunRateChartAction.BD_BAR_CHART%>';
    
	$.post(url,FormQueryString(dbWorkRunRateChartForm), function(_data){
		afterInitBarChart(_data);
    });
}

function afterInitBarChart(_data)
{
	var barDataArr = JSON.parse(_data).data;
	barData = "[";
	for (var i = 0; i < barDataArr.length; i++) {
		barData += "{\"dataset\":[{";
		barData += "\"seriesname\":\""+barDataArr[i].BDTYPEDESC+"\",";
		barData += "\"data\":[";
		barData += "{\"value\":\""+barDataArr[i].MONTH01+"\",\"link\":\"javascript:goBdPopup();\"},";
		barData += "{\"value\":\""+barDataArr[i].MONTH02+"\",\"link\":\"javascript:goBdPopup();\"},";
		barData += "{\"value\":\""+barDataArr[i].MONTH03+"\",\"link\":\"javascript:goBdPopup();\"},";
		barData += "{\"value\":\""+barDataArr[i].MONTH04+"\",\"link\":\"javascript:goBdPopup();\"},";
		barData += "{\"value\":\""+barDataArr[i].MONTH05+"\",\"link\":\"javascript:goBdPopup();\"},";
		barData += "{\"value\":\""+barDataArr[i].MONTH06+"\",\"link\":\"javascript:goBdPopup();\"},";
		barData += "{\"value\":\""+barDataArr[i].MONTH07+"\",\"link\":\"javascript:goBdPopup();\"},";
		barData += "{\"value\":\""+barDataArr[i].MONTH08+"\",\"link\":\"javascript:goBdPopup();\"},";
		barData += "{\"value\":\""+barDataArr[i].MONTH09+"\",\"link\":\"javascript:goBdPopup();\"},";
		barData += "{\"value\":\""+barDataArr[i].MONTH10+"\",\"link\":\"javascript:goBdPopup();\"},";
		barData += "{\"value\":\""+barDataArr[i].MONTH11+"\",\"link\":\"javascript:goBdPopup();\"},";
		barData += "{\"value\":\""+barDataArr[i].MONTH12+"\",\"link\":\"javascript:goBdPopup();\"}";
		barData += "]";
		barData += "}] }";
		
		if (i != barDataArr.length-1) 
			barData += ",";
			
	}
	barData += "]";
	
	initLineChart();
}

function initLineChart()
{
	var url = contextPath + "/dbWorkRunRateChart.do";
	dbWorkRunRateChartForm.elements['strutsAction'].value = '<%=DbWorkRunRateChartAction.RATE_LINE_CHART%>';
    
	$.post(url,FormQueryString(dbWorkRunRateChartForm), function(_data){
		afterInitLineChart(_data);
    });
}

function afterInitLineChart(_data)
{
	var lineDataArr = JSON.parse(_data).data;
	lineData = "[{";
	for (var i = 0; i < lineDataArr.length; i++) {
		lineData += "\"seriesname\":\"운용율\",";
		lineData += "\"showValues\":\"0\",";
		lineData += "\"data\":[";
		lineData += "{\"value\":\""+lineDataArr[i].MON01+"\",\"link\":\"javascript:goRatePopup('01');\"},";
		lineData += "{\"value\":\""+lineDataArr[i].MON02+"\",\"link\":\"javascript:goRatePopup('02');\"},";
		lineData += "{\"value\":\""+lineDataArr[i].MON03+"\",\"link\":\"javascript:goRatePopup('03');\"},";
		lineData += "{\"value\":\""+lineDataArr[i].MON04+"\",\"link\":\"javascript:goRatePopup('04');\"},";
		lineData += "{\"value\":\""+lineDataArr[i].MON05+"\",\"link\":\"javascript:goRatePopup('05');\"},";
		lineData += "{\"value\":\""+lineDataArr[i].MON06+"\",\"link\":\"javascript:goRatePopup('06');\"},";
		lineData += "{\"value\":\""+lineDataArr[i].MON07+"\",\"link\":\"javascript:goRatePopup('07');\"},";
		lineData += "{\"value\":\""+lineDataArr[i].MON08+"\",\"link\":\"javascript:goRatePopup('08');\"},";
		lineData += "{\"value\":\""+lineDataArr[i].MON09+"\",\"link\":\"javascript:goRatePopup('09');\"},";
		lineData += "{\"value\":\""+lineDataArr[i].MON10+"\",\"link\":\"javascript:goRatePopup('10');\"},";
		lineData += "{\"value\":\""+lineDataArr[i].MON11+"\",\"link\":\"javascript:goRatePopup('11');\"},";
		lineData += "{\"value\":\""+lineDataArr[i].MON12+"\",\"link\":\"javascript:goRatePopup('12');\"}";
		lineData += "]";
		
		if (i != lineDataArr.length-1) 
			lineData += ",";
			
	}
	lineData += "}]";
	
	initChart();
}

function initChart()
{
	var satisfactionChart = new FusionCharts({
	    type: 'msstackedcolumn2dlinedy',
	    renderAt: 'chart-container',
	    width: '800',
	    height: '300',
	    dataFormat: 'json',
	    dataSource: {
	      "chart": {
	        "caption": "항행안전시설 운용율",
	        "xAxisName": "월",
	        "pYAxisName": "시간",
	        "sYAxisName": "운용율",
	        "divlineAlpha": "100",
	        //"divlineColor": "#999999",
	        "divlineColor": "#99BDF1",
	        "divlineThickness": "1",
	        "divLineDashed": "1",
	        "divLineDashLen": "1",
	        "theme": "fusion"
	      },
	      "categories": [{
	        "category": [{
	            "label": "1월"
	          },
	          {
	            "label": "2월"
	          },
	          {
	            "label": "3월"
	          },
	          {
	            "label": "4월"
	          },
	          {
	            "label": "5월"
	          },
	          {
	            "label": "6월"
	          },
	          {
	            "label": "7월"
	          },
	          {
	            "label": "8월"
	          },
	          {
	            "label": "9월"
	          },
	          {
	            "label": "10월"
	          },
	          {
	            "label": "11월"
	          },
	          {
	            "label": "12월"
	          }
	        ]
	      }],
	      "dataset": JSON.parse(barData)
	      ,
	      "lineset": JSON.parse(lineData)
	    }
	  });

	  satisfactionChart.render();
	
}
function goBdPopup()
{
	var url =  contextPath + "/kacBdList.do";
	var eqLocId = loginUser.eqLocId;
	var eqLocDesc = loginUser.eqLocDesc;
	var startDate = getYear() +'0101';
	var endDate = getYear() +'1231';
	
	var popWidth = 1010;
	var popHeight = 640;
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
    
    var param = "strutsAction=" + '<%=DbWorkRunRateChartAction.BASE_QUICK_SEARCH%>'
                +"&kacBdCommonDTO.filterEqLocId="+eqLocId
                +"&kacBdCommonDTO.filterEqLocDesc="+eqLocDesc
                +"&kacBdCommonDTO.filterEqStopSDate="+startDate
                +"&kacBdCommonDTO.filterEqStopEDate="+endDate
                +"&ACTION_FUNCTION=goSearch"
                +"&isDecoratorName=popupPage";
    
    openWindowWithPost(url, "DASHBOARD_POPUP", param, pos);
}
function goRatePopup(_month)
{
	if (typeof _month == 'undefined' || null == _month || '' == _month) return;
	
	var url =  contextPath + "/workCalPmRInsMonthList.do";
	var eqLocId = loginUser.eqLocId;
	var eqLocDesc = loginUser.eqLocDesc;
	var yyyymm = getYear() +'-'+_month;
	
	var popWidth = 1010;
	var popHeight = 640;
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
    
    var param = "strutsAction=" + '<%=WorkCalPmRInsMonthListAction.BASE_QUICK_SEARCH%>'
                +"&workCalPmRInsMonthCommonDTO.filterEqLocId="+eqLocId
                +"&workCalPmRInsMonthCommonDTO.filterEqLocDesc="+eqLocDesc
                +"&workCalPmRInsMonthCommonDTO.filterYyyymm="+yyyymm
                +"&ACTION_FUNCTION=goSearch"
                +"&isDecoratorName=popupPage";
    
    openWindowWithPost(url, "DASHBOARD_POPUP", param, pos);
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px;" marginheight="0" marginwidth="0">
<html:form action="/dbWorkRunRateChart">
<html:hidden property="strutsAction"/>

		<div class="kdb_box kdb_sf" style="height:315px;">
			<!-- <h3>항행안전시설 운용율</h3> -->
			<!-- 
			<div class="chart3_box"></div>
			 -->
			 <div id="chart-container" style="width:100%;height:350px;background-color:white;"></div>
		</div>

</html:form> 
</body>
</html>