<%--===========================================================================
월간BD지표
author  kim21017
version $Id: maBmMonthChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.mabmmonth.action.MaBmMonthChartAction" %>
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
<!-- 월간BD지표 -->
<title><bean:message key='MENU.BMMONTH'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var myGrid;			//월간BD지표 그리드
var bmChart;		//월간BD지표 차트
var yearChart;		//연간BD지표 차트
var isChartLoading = false;

/** 자동완성 변수 */
var plantTypeAc;

function loadPage() 
{	 
	//년월 세팅
		maBmMonthChartForm.elements['maBmMonthChartDTO.filterWrkDate'].value = 
			dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);

	//그리드 초기화
	initGrid();
	//차트 초기화
	initChart();
	//차트 초기화
	initYearChart();
	
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maBmMonthChartForm.elements['maBmMonthChartDTO.filterPlantId'].value = loginUser.plant;
		maBmMonthChartForm.elements['maBmMonthChartDTO.filterPlantDesc'].value = loginUser.plantDesc;
		goSearch();
	}
	
	plantTypeAc = new autoC({"maBmMonthChartDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setKeyName("maBmMonthChartDTO.filterPlantId");
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setAcResultMap({
        "maBmMonthChartDTO.filterPlantId":"plant"
    });
	plantTypeAc.init();
	
}
/**
 * 그리드 초기화
 */
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    //var arr1 = maBmMonthChartForm.elements['maBmMonthChartDTO.filterWrkDate'].value.split('-');
    myGrid.setHeader("<bean:message key='LABEL.type'/>"
    				+","+maBmMonthChartForm.elements['maBmMonthChartDTO.filterWrkDate'].value.substr(0,4)+",#cspan"
					+","+maBmMonthChartForm.elements['maBmMonthChartDTO.filterWrkDate'].value.substr(5,2)+"<bean:message key='LABEL.mon'/>"+",#cspan"+",#cspan"
					+", <bean:message key='LABEL.agg'/>"+",#cspan"+",#cspan"
					+"");
	myGrid.attachHeader("#rspan"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.result'/>"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.result'/>"
					+",<bean:message key='LABEL.diff'/>"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.result'/>"
					+",<bean:message key='LABEL.diff'/>"
			);
	myGrid.setColumnIds("TYPE,YEARPLAN,YEARRESULT,MONTHPLAN,MONTHRESULT,MONTHGAP,SUMPLAN,SUMRESULT,SUMGAP");
	myGrid.setInitWidths("100,100,100,100,100,100,100,100,100");
	myGrid.setColAlign("left,right,right,right,right,right,right,right,right");
	myGrid.setColTypes("ro,ro,ro,ro,ro,ro,ro,ro,ro");

	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox"); });
	myGrid.attachEvent("onRowSelect", function(id,ind){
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
		item:{
			borderColor: "#58dccd",
			color: "#ffffff"
		},
		line:{
			color: "#99ccff",
			width:3
		},
		tooltip:{
			template:"#TARGET#"
		},
		width:40,
		xAxis:{
			template:"#MONTH#"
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
				{text:"<bean:message key='LABEL.target'/>",color:"#99ccff"},
				{text:"<bean:message key='LABEL.result'/>",color:"#FF7171"}
			],
			margin: 5
		}
	});
	bmChart.addSeries({
		value:"#RESULT#",
		tooltip:{
			template:"#RESULT#"
		},item:{
			borderColor: "#FF7171",
			color: "#ffffff"
		},
		line:{
			color:"#FF7171",
			width:3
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
			template:"#MONTH#"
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
    var url = contextPath + "/maBmMonthChart.do";
    maBmMonthChartForm.elements['strutsAction'].value = '<%=MaBmMonthChartAction.PMTREND_LIST_FIND%>';

    myGrid.clearAll(); setLoading("gridbox");
  //그리드 초기화
    initGrid();
    $.post(url,FormQueryString(maBmMonthChartForm), function(_data){
    	myGrid.parse(_data,"js");
    });
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 월간BD지표 차트에 셋팅한다.
 */
function findBmChart()
{
    var url = contextPath + "/maBmMonthChart.do";
    maBmMonthChartForm.elements['strutsAction'].value = '<%=MaBmMonthChartAction.PMTREND_CHART_FIND%>';

    bmChart.clearAll(); 
    
    $.post(url,FormQueryString(maBmMonthChartForm), function(_data){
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
    var url = contextPath + "/maBmMonthChart.do";
    maBmMonthChartForm.elements['strutsAction'].value = '<%=MaBmMonthChartAction.PMTREND_YEARCHART_FIND%>';

    yearChart.clearAll(); 
    
    $.post(url,FormQueryString(maBmMonthChartForm), function(_data){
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
	drawChart();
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
<html:form action="/maBmMonthChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maBmMonthChartDTO.filterPlantId"/>
	<!-- searchbox 박스 Line -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
			</div>
			<div class="function_box filter">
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
						<html:text property="maBmMonthChartDTO.filterWrkDate" tabindex="10" />
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maBmMonthChartDTO.filterPlantDesc" tabindex="20"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>

			</div>
		</div><!--article_box end-->
	</div> <!--  end section_wrap -->
		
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
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:270px; background-color:white;"></div>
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
			</div>
		</div>
		<div class="article_box chbox" style="width: 400px;">
			
			<div class="grid_area">
				<div id="yearchartbox" style="width:;height:270px;background-color:white;"></div>
			</div>
		</div>
		<div class="article_box chbox" style="width: 1000px;">
			
			<div class="grid_area">
				<div id="chartbox" style="width:100%;height:270px;background-color:white;"></div>
			</div>
		</div> 
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>