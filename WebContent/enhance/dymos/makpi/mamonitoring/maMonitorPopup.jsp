<%--===========================================================================
월간BD지표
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
int nextTime = Integer.parseInt(MwareConfig.getPopupNextTime())*1000;
System.out.println(nextTime+"yes");
%>
<html>
<head>
<!-- 월간BD지표 -->
<title><bean:message key='MENU.BMMONTH'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명submit
var myGrid;			//월간BD지표 그리드
var detailGrid;			//월간BD지표 그리드
var bmChart;		//월간BD지표 차트
var yearChart;		//연간BD지표 차트
var detailChart;		//연간BD지표 차트
var isChartLoading = false;


function loadPage() 
{	 
	//그리드 초기화
	initGrid();
	//차트 초기화
	initChart();
	initDetailGrid();
	//차트 초기화
	initYearChart();
	initDetailChart();
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		
	}
	
	setTimeout("ozit_timer_test()", <%=nextTime%>);
}

function ozit_timer_test(){
	maMonitoringForm.elements['strutsAction'].value = '<%=MaMonitoringAction.PMTREND_DETAIL_POPUP2%>';

	
	maMonitoringForm.elements['maMonitoringCommonDTO.compNo'].value="<%=user.getCompNo()%>";
	maMonitoringForm.elements['maMonitoringCommonDTO.userLang'].value="<%=user.getLang()%>";
	maMonitoringForm.elements['maMonitoringCommonDTO.filterPlantId'].value="<%=user.getPlant()%>";

	formSubmit(maMonitoringForm);
}
/**
 * 그리드 초기화
 */
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    var arr1 = maMonitoringForm.elements['maMonitoringCommonDTO.filterWrkDate'].value.split('-');
    myGrid.setHeader("<bean:message key='LABEL.type'/>"
    				+","+getYear()+",#cspan"
					+","+getMonth()+"<bean:message key='LABEL.mon'/>"+",#cspan"+",#cspan"
					+", <bean:message key='LABEL.agg'/>"+",#cspan"+",#cspan"
					+"");
	myGrid.attachHeader("#rspan"
					+",<bean:message key='LABEL.result'/>"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.result'/>"
					+",<bean:message key='LABEL.diff'/>"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.result'/>"
					+",<bean:message key='LABEL.diff'/>"
			);
	myGrid.setColumnIds("TYPE,YEARRESULT,YEARPLAN,MONTHPLAN,MONTHRESULT,MONTHGAP,SUMPLAN,SUMRESULT,SUMGAP");
	myGrid.setInitWidths("100,100,100,100,100,100,100,100,100");
	myGrid.setColAlign("left,right,right,right,right,right,right,right,right");
	myGrid.setColTypes("ro,ro,ro,ro,ro,ro,ro,ro,ro");
	myGrid.setStyle("font-weight:bold; font-size:15px;","font-weight:bold; font-size:15px;");

	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox"); });
	myGrid.attachEvent("onRowSelect", function(id,ind){
		goOpen();
	});
	myGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	myGrid.init();
}

function initChart(){
	bmChart =  new dhtmlXChart({
		view:"line",
		container:"chartbox",
		value:"#TARGET#",
		color: "#FF7171",
		gradient:"rising",
		tooltip:{
			template:"#TARGET#"
		},
		width:40,
		xAxis:{
			template:"#MONTH#",
			template: function(obj) {
                return "<span style='font-size:14px;font-weight:bold;'>"+obj.MONTH+"</span>";
            }
		},
		offset:0,
		yAxis:{
			start:0,
			step:1
		},
		legend:{
			layout:"x",
			width: 55,
			align:"right",
			toggle:false,
			valign:"middle",			
			values:[
				{text:"<bean:message key='LABEL.result'/>",color:"#FF7171"},
				{text:"<bean:message key='LABEL.target'/>",color:"#99ccff"}
			],
			margin: 5
		}
	});
	bmChart.addSeries({
		view:"bar",
		value:"#RESULT#",
		tooltip:{
			template:"#RESULT#"
		},item:{
			borderColor: "#99ccff",
			color: "#ffffff"
		},
		line:{
			color:"#99ccff",
			width:1
		}
	});
}

function initYearChart(){
	yearChart =  new dhtmlXChart({
		view:"bar",
		container:"yearchartbox",
		value:"#RESULT#",
		color: "#58dccd",
		gradient:"rising",		
		tooltip:{
			template:"#RESULT#"
		},
		width:40,
		xAxis:{
			template:"#MONTH#",
			template: function(obj) {
                return "<span style='font-size:14px;font-weight:bold;'>"+obj.MONTH+"</span>";
            }
		},
		yAxis:{
			start:0,
			step:1
		},
	});


}
function drawChart(id, ind){
	//차트 title설정
//차트 title설정
/* 	document.getElementById("chartDiv").innerText = 
		"<bean:message key='LABEL.checkPoint'/>"; */
	
	findBmChart();
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 월간BD지표 그리드에 셋팅한다.
 */
function findBmGridList()
{
    var url = contextPath + "/maMonitoring.do";
    maMonitoringForm.elements['strutsAction'].value = '<%=MaMonitoringAction.PMTREND_LIST_FIND%>';

    myGrid.clearAll(); setLoading("gridbox");
  //그리드 초기화
    initGrid();
    $.post(url,FormQueryString(maMonitoringForm), function(_data){
    	myGrid.parse(_data,"js");
    });
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 월간BD지표 차트에 셋팅한다.
 */
function findBmChart()
{
    var url = contextPath + "/maMonitoring.do";
    maMonitoringForm.elements['strutsAction'].value = '<%=MaMonitoringAction.PMTREND_CHART_FIND%>';

    bmChart.clearAll(); 
    
    $.post(url,FormQueryString(maMonitoringForm), function(_data){
    	//alert(_data);
    	bmChart.parse(_data,"json");
    	findYearChart();
    });
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 월간BD지표 차트에 셋팅한다.
 */
function findYearChart()
{
    var url = contextPath + "/maMonitoring.do";
    maMonitoringForm.elements['strutsAction'].value = '<%=MaMonitoringAction.PMTREND_YEARCHART_FIND%>';

    yearChart.clearAll(); 
    
    $.post(url,FormQueryString(maMonitoringForm), function(_data){
    	//alert(_data);
    	yearChart.parse(_data,"json");
    	isChartLoading = false;
    });
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	//validation
	if(checkValidation()) return;
	//차트 title 변경

	if(bmChart!=null)
		bmChart.clearAll(); 
	
	if(yearChart!=null)
		yearChart.clearAll(); 
	
	findBmGridList();
	findDetailGridList();
	drawChart();

}

/**
 *  엑셀 다운
 */
 function goExcel()
 {
 	excelAction(myGrid);
 } 

 function initDetailChart(){
	 detailChart =  new dhtmlXChart({
			view:"pie",
			container:"detailchartbox",
			value:"#BDRATE#",
			color:function(obj){
				return colArr[colorIndex2++];
			},
			labelLines: true,
			label:"#LINE#: #BDRATE#",
		    tooltip:"#LINE#: #BDRATE#",
			shadow:1 
		});
}
 
 function initDetailGrid()
 {
 	detailGrid = new dhtmlXGridObject('detailgridbox');
 	detailGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
 	
 	detailGrid.enableSmartRendering(true,500);
 	detailGrid.attachEvent("onRowSelect",function(rowId, columnId){
 		//goOpen();
 	});
 	detailGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"detailgridbox")}); detailGrid.init();
 	detailGrid.setStyle("font-weight:bold; font-size:15px;","font-weight:bold; font-size:15px;");
 	setHeader(detailGrid, "detailgridbox", "goSearch"); // grid, grid id

 }
 var colArr = new Array();
 var colorIndex1 = 0;//작업 횟수용 차트색상인덱스
 var colorIndex2 = 0;//작업 시간용 차트색상인덱스
 var colorIndex3 = 0;//작업 횟수용 차트색상인덱스
 var colorIndex4 = 0;//작업 시간용 차트색상인덱스
 
 function getRandomColor() {
	  var length = 6;
	  var chars = '0123456789ABCDEF';
	  var hex = '#';
	  while(length--) hex += chars[(Math.random() * 16) | 0];
	  return hex;
	}
 
 /**
  * 현재 셋팅된 조건으로 값을 조회하여 월간BD지표 그리드에 셋팅한다.
  */
  
 function findDetailGridList()
 {     
     var url = contextPath + "/maMonitoring.do";
     maMonitoringForm.elements['strutsAction'].value = '<%=MaMonitoringAction.PMTREND_DETAIL_FIND%>';


     detailGrid.clearAll(); setLoading("detailgridbox");
     //그리드 초기화
       //initDetailGrid();
     $.post(url,FormQueryString(maMonitoringForm), function(_data){
    	 //console.log(_data);
    	 //alert(_data);
    	 //_data={"data":[{"SEQNO":"","LINE":"Autostorage","BDTIME":3,"BDRATE":3}],"total_count":""};
     	//myGrid.parse(_data,findLineBdCntChart,"js");
     	 detailGrid.parse(_data,"js");
     	 
      	 for(var i = 0; i <= detailGrid.getRowsNum(); i++ )
     	 {
     		 colArr.push(getRandomColor());
     	 }
     	 
     	 detailChart.clearAll();
     	 detailChart.parse(_data,"json"); 
     });
     
     
     <%-- doGridAction( <%=MaMonitoringAction.PMTREND_DETAIL_FIND%>, detailGrid, "detailgridbox", url, FormQueryString(maMonitoringForm), "apprlineId"); --%>

 }
 
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maMonitoring.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maMonitoringCommonDTO.filterWrkDate"/>
<html:hidden property="maMonitoringCommonDTO.compNo"/>
<html:hidden property="maMonitoringCommonDTO.userLang"/>
<html:hidden property="maMonitoringCommonDTO.filterPlantId"/>
	<!-- searchbox 박스 Line -->

		
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.List"/></div>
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
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:110px; background-color:white;"></div>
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
		<div class="article_box chbox" style="width: 350px; height: 230px;">
			
			<div class="grid_area">
				<div id="yearchartbox" style="width:;height:200px;background-color:white;"></div>
			</div>
		</div>
		<div class="article_box chbox" style="width: 1150px;height: 230px;">
			
			<div class="grid_area">
				<div id="chartbox" style="width:100%;height:200px;background-color:white;"></div>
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
		<div class="article_box chbox" style="width: 450px; height: 250px;">
			<div class="grid_area">
				<div id="detailgridbox" style="width:100%; height:113px; background-color:white;"></div>
			</div>
		</div>                                                                                                                              
		<div class="article_box chbox" style="width: 650px; height: 250px;">
			<div class="grid_area">
				<div id="detailchartbox" style="width:100%;height:240px;background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	
</html:form> 
</body>
</html>