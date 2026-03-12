<%--===========================================================================
월간Mttr,Mtbf지표
author  kim21017
version $Id: maMonitoring.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.mamonitoring.action.MaMonitoringAction" %>
<%@page import="common.bean.MwareConfig"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ page import="common.bean.User"%> 
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 월간Mttr,Mtbf지표 -->
<title><bean:message key='MENU.PM'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var myGrid;
var pmwGrid;
//mttr차트
var myChart;
var pmwChart;

var isChartLoading = false;

var lang = loginUser.locale;

function loadPage() 
{
	initGrid();
	initDayChart();
	
	initPmwGrid();
	initPmwDayChart();
	
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		//goSearch();
	}
	goSearch();
	
	setTimeout("ozit_timer_test()", 10000);
}

function ozit_timer_test(){
	maMonitoringForm.elements['strutsAction'].value = '<%=MaMonitoringAction.PMTREND_DETAIL_POPUP4%>';


	formSubmit(maMonitoringForm);
}

/**
 * 그리드 초기화
 */
function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    myGrid.setHeader("<bean:message key='LABEL.separation'/>"
    				+","+"<bean:message key='LABEL.month'/>"+",#cspan"+",#cspan"
    				+","+"<bean:message key='LABEL.week'/>"+",#cspan"+",#cspan"
    				+",<bean:message key='LABEL.day'/>"+",#cspan"+",#cspan"
					+"");
	myGrid.attachHeader(""
			+","+getYear()+"-"+getMonth()+",#cspan"+",#cspan"
			+","+monOfThisWeek(getToday())+"~"+",#cspan"+",#cspan"
			+","+getToday()+",#cspan"+",#cspan"

	);
	myGrid.attachHeader(""
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.result'/>"
					+",<bean:message key='LABEL.ach'/>"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.result'/>"
					+",<bean:message key='LABEL.ach'/>"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.result'/>"
					+",<bean:message key='LABEL.ach'/>"
			);
	myGrid.setColumnIds("SEPARATION,MONTHPLAN,MONTHRESULT,MONTHACH,WEEKPLAN,WEEKRESULT,WEEKACH,DAYPLAN,DAYRESULT,DAYACH");
	myGrid.setInitWidths("100,100,100,100,100,100,100,100,100,100");
	myGrid.setColAlign("left,left,left,left,left,right,right,right,right,right");
	myGrid.setColTypes("ro,ro,ro,ro,ro,ro,ro,ro,ro,ro");
	myGrid.setStyle("font-weight:bold; font-size:15px;","font-weight:bold; font-size:15px;");
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox"); });
	myGrid.attachEvent("onRowSelect", function(id,ind){
	});
	myGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	myGrid.init();
}

/**
 * 그리드 초기화
 */
function initPmwGrid()
{ 
    pmwGrid = new dhtmlXGridObject('pmwgridbox');
    pmwGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    pmwGrid.setHeader("<bean:message key='LABEL.separation'/>"
    				+","+"<bean:message key='LABEL.year'/>"+",#cspan"+",#cspan"
    				+","+"<bean:message key='LABEL.month'/>"+",#cspan"+",#cspan"
    				+",<bean:message key='LABEL.week'/>"+",#cspan"+",#cspan"
					+"");
    pmwGrid.attachHeader(""
			+","+getYear()+",#cspan"+",#cspan"
			+","+getYear()+"-"+getMonth()+",#cspan"+",#cspan"
			+","+monOfThisWeek(getToday())+"~"+",#cspan"+",#cspan"

	);
    pmwGrid.attachHeader(""
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.result'/>"
					+",<bean:message key='LABEL.ach'/>"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.result'/>"
					+",<bean:message key='LABEL.ach'/>"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.result'/>"
					+",<bean:message key='LABEL.ach'/>"
			);
    pmwGrid.setColumnIds("SEPARATION,YEARPLAN,YEARRESULT,YEARACH,MONTHPLAN,MONTHRESULT,MONTHACH,WEEKPLAN,WEEKRESULT,WEEKACH");
    pmwGrid.setInitWidths("100,100,100,100,100,100,100,100,100,100");
    pmwGrid.setColAlign("left,left,left,left,left,right,right,right,right,right");
    pmwGrid.setColTypes("ro,ro,ro,ro,ro,ro,ro,ro,ro,ro");
    pmwGrid.setStyle("font-weight:bold; font-size:15px;","font-weight:bold; font-size:15px;");
    pmwGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox"); });
    pmwGrid.attachEvent("onRowSelect", function(id,ind){
	});
    pmwGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
    pmwGrid.init();
}

/**
 * Mttr 차트 초기화
 */
 function initDayChart(){
	 myChart =  new dhtmlXChart({
			view:"line",
			container:"chartbox",
			value:"#DAYPLAN#",
			item:{
				borderColor: "#58dccd",
				color: "#ffffff"
			},
			line:{
				color: "#58dccd",
				width:3
			},
			tooltip:{
				template:"#DAYPLAN#"
			},
			offset:0,
			width:400,
			xAxis:{
				template:"#YYYYMMDD#",
				template: function(obj) {
	                return "<span style='font-size:12px;font-weight:bold;'>"+obj.YYYYMMDD+"</span>";
	            }
			},
			yAxis:{
				start:0,
				step:1
			},
			padding:{
				left:35,
				bottom: 50
			},
			origin:0,
			legend:{
				values:[{text:"<bean:message key='LABEL.result'/>",color:"#a7ee70"},{text:"<bean:message key='LABEL.plan'/>",color:"#58dccd"}],
				valign:"bottom",
				align:"center",
				width:120,
				toggle:false,
				layout:"x",
				margin:10
			}
		});
		myChart.addSeries({
			value:"#DAYRESULT#",
			item:{
				borderColor: "#a7ee70",
				color: "#ffffff"
			},
			line:{
				color:"#a7ee70",
				width:3
			},
			tooltip:{
				template:"#DAYRESULT#"
			}
		});


}

 /**
  * Mttr 차트 초기화
  */
  function initPmwDayChart(){
 	 pmwChart =  new dhtmlXChart({
 			view:"line",
 			container:"pmwchartbox",
 			value:"#MONTHPLAN#",
 			item:{
 				borderColor: "#58dccd",
 				color: "#ffffff"
 			},
 			line:{
 				color: "#58dccd",
 				width:3
 			},
 			tooltip:{
 				template:"#MONTHPLAN#"
 			},
 			offset:0,
 			width:400,
 			xAxis:{
 				template:"#YYYYMM#",
 				template: function(obj) {
 	                return "<span style='font-size:14px;font-weight:bold;'>"+obj.YYYYMM+"</span>";
 	            }
 			},
 			yAxis:{
 				start:0,
 				step:1
 			},
 			padding:{
 				left:35,
 				bottom: 50
 			},
 			origin:0,
 			legend:{
 				values:[{text:"<bean:message key='LABEL.result'/>",color:"#a7ee70"},{text:"<bean:message key='LABEL.plan'/>",color:"#58dccd"}],
 				valign:"bottom",
 				align:"center",
 				width:120,
 				layout:"x",
 				toggle:false,
 				margin:10
 			}
 		});
 		pmwChart.addSeries({
 			value:"#MONTHRESULT#",
 			item:{
 				borderColor: "#a7ee70",
 				color: "#ffffff"
 			},
 			line:{
 				color:"#a7ee70",
 				width:3
 			},
 			tooltip:{
 				template:"#MONTHRESULT#"
 			}
 		});


 }


/**
 * 현재 셋팅된 조건으로 값을 조회하여 라인별 그리드에 셋팅한다.
 */
function findGridList()
{
    var url = contextPath + "/maMonitoring.do";
    maMonitoringForm.elements['strutsAction'].value = '<%=MaMonitoringAction.LIST_FIND3%>';

    myGrid.clearAll();
    setLoading("gridbox");

    $.post(url,FormQueryString(maMonitoringForm), function(_data){
    	myGrid.parse(_data,findDayChart,"js");
    });
}

function findDayChart(){
	var url = contextPath + "/maMonitoring.do";
	maMonitoringForm.elements['strutsAction'].value = '<%=MaMonitoringAction.DINSP_CHART_FIND%>';
 
    myChart.clearAll();
    
    $.post(url,FormQueryString(maMonitoringForm), function(_data){
    	myChart.parse(_data,"json");
    });
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 라인별 그리드에 셋팅한다.
 */
function findPmwGridList()
{
    var url = contextPath + "/maMonitoring.do";
    maMonitoringForm.elements['strutsAction'].value = '<%=MaMonitoringAction.PMW_FIND%>';

    pmwGrid.clearAll();
    setLoading("pmwgridbox");

    $.post(url,FormQueryString(maMonitoringForm), function(_data){
    	pmwGrid.parse(_data,findPmwDayChart,"js");
    });
}

function findPmwDayChart(){
	var url = contextPath + "/maMonitoring.do";
	maMonitoringForm.elements['strutsAction'].value = '<%=MaMonitoringAction.PMW_CHART_FIND%>';
 
    pmwChart.clearAll();
    
    $.post(url,FormQueryString(maMonitoringForm), function(_data){
    	pmwChart.parse(_data,"json");
    });
}


/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	//validation
	if(checkValidation()) return;
	if(!isChartLoading){
		isChartLoading = true;
		findGridList();
		findPmwGridList();
	}
    
}
/**
 *  엑셀 다운
 */
 function goExcel()
 {
 	excelAction(myGrid);
 } 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maMonitoring.do">
<html:hidden property="maMonitoringCommonDTO.filterWrkDate"/>
<html:hidden property="strutsAction"/>
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.List"/></div>
			</div>
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>
				<div class="b_line"></div> 
				<div class="fb_group1">
					 
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:150px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.chart"/></div>
			</div>
			<div class="function_box">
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
		</div>
		<div class="article_box">
			<div class="grid_area">
				<div id="chartbox" style="width:100%;height:180px;background-color:white;"></div>
			</div>
		</div> 
	</div>
	
		<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.List"/></div>
			</div>
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>
				<div class="b_line"></div> 
				<div class="fb_group1">
					 
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="pmwgridbox" style="width:100%; height:140px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.chart"/></div>
			</div>
			<div class="function_box">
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
		</div>
		<div class="article_box">
			<div class="grid_area">
				<div id="pmwchartbox" style="width:100%;height:180px;background-color:white;"></div>
			</div>
		</div> 
	</div>
</html:form> 
</body>
</html>