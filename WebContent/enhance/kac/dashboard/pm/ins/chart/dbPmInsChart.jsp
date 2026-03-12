<%--===========================================================================
대시보드 - 성능점검현황
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.dashboard.pm.ins.chart.action.DbPmInsChartAction" %>
<%@ page import="dream.work.cal.pmrinsyear.action.WorkCalPmRInsYearListAction" %>
<%@ page import="dream.work.rpt.mabdpoint.action.MaBdPointListAction" %>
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
<title>성능점검현황</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="dashboardChildPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
var woRateChart;
function loadPage() 
{
	initGraph();
	initWoRateChart();
}

function initGraph(){
	var url = contextPath + "/dbPmInsChart.do";
	dbPmInsChartForm.elements['strutsAction'].value = '<%=DbPmInsChartAction.GRAPH_FIND%>';
	setModal();
	$.post(url,FormQueryString(dbPmInsChartForm), function(_data){
		setGraphData(_data);
    }).done(function(e){
		closeModal();
	}); 
}

function setGraphData(data){
	var arr0      = parseXmlDoc(data, 'ARR0');				// 계획
	var arr1     = parseXmlDoc(data, 'ARR1');				// 완료
	var arr2     = parseXmlDoc(data, 'ARR2');				// 미결
	document.getElementById("plan").innerHTML = arr0; 
	document.getElementById("complete").innerHTML = arr1; 
	document.getElementById("incomplete").innerHTML = arr2; 
	
	findWoRateChart();
	
}

function findWoRateChart(){
	var url = contextPath + "/dbPmInsChart.do";
	dbPmInsChartForm.elements['strutsAction'].value = '<%=DbPmInsChartAction.WO_PIE_FIND%>';
    
	woRateChart.clearAll();
	
	$.post(url,FormQueryString(dbPmInsChartForm), function(_data){
		woRateChart.parse(_data,"json");
    });
}
function initWoRateChart(){
	 woRateChart =  new dhtmlXChart({
			view:"donut",
			container:"woratechartbox",
			value:"#RATE#",
			labelOffset:-5,
			color:"#COLOR#",
			label:function(obj){
				return "<div class='pieLabel' style='border:1px solid "+obj.COLOR+"'>"+obj.RATE+"</div>";
			},
			
// 			legend:{
// 				width: 75,
// 				align:"right",
// 				valign:"middle",
// 				template:"#TITLE#"
// 			},
// 			legend:{
// 		        align: "left",
// 		        valign: "top",
// 		    	template: "#TITLE#:#CNT#"
// 		    },
			shadow:0
// 			, pieInnerText:function(obj){
// 				return "<div class='pieLabel' style='border:1px solid "+obj.COLOR+"'>"+obj.RATE+"</div>";
// 			}
	 });
	 
	 woRateChart.attachEvent("onItemclick", function (id, ev, trg){
		 goPointPopup();
	});
}

function goInsPopup()
{
	var url =  contextPath + "/workCalPmRInsYearList.do";
	var eqLocId = loginUser.eqLocId;
	var eqLocDesc = loginUser.eqLocDesc;
    var year = dateToData(getToday()).substr(0, 4);
    
	var popWidth = 1010;
	var popHeight = 640;
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
    
    var param = "strutsAction=" + '<%=WorkCalPmRInsYearListAction.BASE_QUICK_SEARCH%>'
                +"&workCalPmRInsYearCommonDTO.filterEqLocId="+eqLocId
                +"&workCalPmRInsYearCommonDTO.filterEqLocDesc="+eqLocDesc
                +"&workCalPmRInsYearCommonDTO.filterYear="+year
                //+"&workCalPmRInsYearCommonDTO.isFromDashBoard=Y"
                +"&ACTION_FUNCTION=goSearch"
                +"&isDecoratorName=popupPage";
    
    openWindowWithPost(url, "DASHBOARD_POPUP", param, pos);
}

function goPointPopup()
{
	var url =  contextPath + "/maBdPointList.do";
	var eqLocId = loginUser.eqLocId;
	var eqLocDesc = loginUser.eqLocDesc;
    var startDate = dateToData(getToday()).substr(0, 4)+'-01-01';
    var endDate = getToday();
    
	var popWidth = 1010;
	var popHeight = 640;
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
    
    var param = "strutsAction=" + '<%=MaBdPointListAction.BASE_QUICK_SEARCH%>'
                +"&maBdPointCommonDTO.filterEqLocId="+eqLocId
                +"&maBdPointCommonDTO.filterEqLocDesc="+eqLocDesc
                +"&maBdPointCommonDTO.filterStartDate="+startDate
                +"&maBdPointCommonDTO.filterEndDate="+endDate
                //+"&workCalPmRInsPeriodCommonDTO.isFromDashBoard=Y"
                +"&ACTION_FUNCTION=goSearch"
                +"&isDecoratorName=popupPage";
    
    openWindowWithPost(url, "DASHBOARD_POPUP", param, pos);
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px;" marginheight="0" marginwidth="0">
<html:form action="/dbPmInsChart">
<html:hidden property="strutsAction"/>

		<div class="kdb_box kdb_ch" style="height:315px;">
			<h3>성능점검 현황</h3>
			<ul>
				<li>
					<div class="ch_num"><a id = 'plan' onclick="goInsPopup();" style="font-size: 20px;"></a></div>
					<p>계획</p>
				</li>
				<li>
					<div class="ch_num"><a id = 'complete' onclick="goInsPopup();" style="font-size: 20px;"></a></div>
					<p>완료</p>
				</li>
				<li>
					<div class="ch_num"><a id = 'incomplete' onclick="goInsPopup();" style="font-size: 20px;"></a></div>
					<p>미결</p>
				</li>
			</ul>
			<div id="woratechartbox" style="width:100%; height:200px; margin-left:-15px; background-color:white; text-align:center;"></div>
		</div>

</html:form> 
</body>
</html>