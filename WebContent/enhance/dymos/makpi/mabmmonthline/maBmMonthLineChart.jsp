<%--===========================================================================
월간BD지표
author  kim21017
version $Id: maBmMonthLineChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.mabmmonthline.action.MaBmMonthLineChartAction" %>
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
<title><bean:message key='MENU.BMMONTHLINE'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var myGrid;			//월간BD지표 그리드
var detailGrid;	    //월간BD지표 detail 그리드
var dailyGrid;	    //월간BD지표 detail 그리드
var bmChart;		//월간BD지표 차트
var detailChart;	//월간BD지표 detail 차트
var dailyChart;	    //월간BD지표 detail 차트
var isChartLoading = false;

/** 자동완성 변수 */
var plantTypeAc;

function loadPage() 
{	 
	//년월 세팅
		maBmMonthLineChartForm.elements['maBmMonthLineChartDTO.filterWrkDate'].value = 
			dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);
	


	//그리드 초기화
	initGrid();
	initDetailGrid();
	initDailyGrid();
	//차트 초기화
	initChart();
	initDetailChart();
	initDailyChart();
	
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maBmMonthLineChartForm.elements['maBmMonthLineChartDTO.filterPlantId'].value = loginUser.plant;
		maBmMonthLineChartForm.elements['maBmMonthLineChartDTO.filterPlantDesc'].value = loginUser.plantDesc;
		goSearch();
	}
	
	plantTypeAc = new autoC({"maBmMonthLineChartDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setKeyName("maBmMonthLineChartDTO.filterPlantId");
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setAcResultMap({
        "maBmMonthLineChartDTO.filterPlantId":"plant"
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
    //var arr1 = maBmMonthLineChartForm.elements['maBmMonthLineChartDTO.filterWrkDate'].value.split('-');
    myGrid.setHeader("<bean:message key='LABEL.line'/>"
    				+", <bean:message key='LABEL.workhours'/>"
					+",<bean:message key='LABEL.mbdTime'/>"+",#cspan"
					+",<bean:message key='LABEL.bdFreq'/>"+",#cspan,'','',''"
					+"");
	myGrid.attachHeader("#rspan"
					+",#rspan"
					+",<bean:message key='LABEL.repairTime'/>"
					+",<bean:message key='LABEL.stopTime'/>"
					+",<bean:message key='LABEL.repairFreq'/>"
					+",<bean:message key='LABEL.stopFreq'/>"+",#rspan,#rspan,#rspan"
			);
	myGrid.setColumnIds("DESCRIPTION,WORKTIME,REPAIRTIME,STOPTIME,REPAIRFREQTIME,STOPFREQTIME,COMPNO,PLANT,EQLOCID");
	myGrid.setInitWidths("100,100,100,100,100,100,100,100,100");
	myGrid.setColAlign("left,right,right,right,right,right,right,right,right");
	myGrid.setColTypes("ro,ron,ron,ron,ron,ron,ro,ro,ro");
	myGrid.setColumnHidden(6,true);
	myGrid.setColumnHidden(7,true);
	myGrid.setColumnHidden(8,true);

	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox"); });
	myGrid.attachEvent("onRowSelect", function(id,ind){
		findBmChart();
		findDailyChart();
		findDetailGridList();
		findDailyGridList();
	});
	
	myGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	myGrid.init();
	
	for(var i = 0; myGrid.getColumnsNum() > i; i++)
	{
		if(myGrid.getColType(i) == "ron") myGrid.setNumberFormat("0,000",i,".",",");
	}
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

	setHeader(detailGrid, "detailgridbox"); // grid, grid id

}

function initDailyGrid()
{
	dailyGrid = new dhtmlXGridObject('dailygridbox');
	dailyGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	dailyGrid.enableSmartRendering(true,500);
	dailyGrid.attachEvent("onRowSelect",function(rowId, columnId){
		//goOpen();
	});
	dailyGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"dailygridbox")}); dailyGrid.init();

	setHeader(dailyGrid, "dailygridbox"); // grid, grid id

}
function initChart(){
	bmChart =  new dhtmlXChart({
		view:"line",
		container:"chartbox",
		value:"#TARGET#",
		item:{
			borderColor: "#FF7171",
			color: "#ffffff"
		},
		line:{
			color: "#FF7171",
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
				{text:"<bean:message key='LABEL.stopLine'/>",color:"#FF7171"},
				{text:"<bean:message key='LABEL.bdRate'/>",color:"#99ccff"}
			],
			margin: 5
		} 
/* 		legend:{
			values:[{text:"<bean:message key='LABEL.stopLine'/>",color:"#FF7171"},{text:"<bean:message key='LABEL.bdRate'/>",color:"#99ccff"},{text:"<bean:message key='LABEL.total'/>",color:"#ff3636"}],
			valign:"bottom",
			align:"center",
			width:120,
			layout:"x",
			margin:10
		} */
	});
	bmChart.addSeries({
		value:"#RESULT#",
		tooltip:{
			template:"#RESULT#"
		},item:{
			borderColor: "#99ccff",
			color: "#ffffff"
		},
		line:{
			color:"#99ccff",
			width:3
		}
	});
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
			label:"#DESCRIPTION#: #BDRATE#",
		    tooltip:"#DESCRIPTION#: #BDRATE#",
			shadow:1 
		});
}

function initDailyChart(){
	dailyChart =  new dhtmlXChart({
		view:"bar",
		container:"dailychartbox",
		value:"#RESULT#",
		color: "#FF7171",
		gradient:"rising",
		tooltip:{
			template:"#RESULT#"
		},
		width:40,
		xAxis:{
			template:"#DAY#"
		},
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
				{text:"<bean:message key='LABEL.stopTime'/>",color:"#FF7171"}
			],
		} 
	});
}

function drawChart(id, ind){
	//차트 title설정
//차트 title설정
/* 	document.getElementById("chartDiv").innerText = 
		"<bean:message key='LABEL.checkPoint'/>"; */
	
	findBmChart();
	findDailyChart();
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 월간BD지표 그리드에 셋팅한다.
 */
function findBmGridList()
{
    var url = contextPath + "/maBmMonthLineChart.do";
    maBmMonthLineChartForm.elements['strutsAction'].value = '<%=MaBmMonthLineChartAction.PMTREND_LIST_FIND%>';

    myGrid.clearAll(); setLoading("gridbox");
  //그리드 초기화
    initGrid();
    $.post(url,FormQueryString(maBmMonthLineChartForm), function(_data){
    	myGrid.parse(_data,"js");
    });
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 월간BD지표 차트에 셋팅한다.
 */
function findBmChart()
{
	var selectedId=myGrid.getSelectedRowId();
    if(selectedId==null) return;
    
    maBmMonthLineChartForm.elements['maBmMonthLineChartDTO.compNo'].value= getValueById(myGrid, selectedId,"COMPNO");
    maBmMonthLineChartForm.elements['maBmMonthLineChartDTO.plantId'].value= getValueById(myGrid, selectedId,"PLANT");
    maBmMonthLineChartForm.elements['maBmMonthLineChartDTO.eqlocId'].value= getValueById(myGrid, selectedId,"EQLOCID");

    var url = contextPath + "/maBmMonthLineChart.do";
    maBmMonthLineChartForm.elements['strutsAction'].value = '<%=MaBmMonthLineChartAction.PMTREND_CHART_FIND%>';

    bmChart.clearAll(); 
    
    $.post(url,FormQueryString(maBmMonthLineChartForm), function(_data){
    	//alert(_data);
    	bmChart.parse(_data,"json");
    });
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 월간BD지표 차트에 셋팅한다.
 */
function findDailyChart()
{
	var selectedId=myGrid.getSelectedRowId();
    if(selectedId==null) return;
    
    maBmMonthLineChartForm.elements['maBmMonthLineChartDTO.compNo'].value= getValueById(myGrid, selectedId,"COMPNO");
    maBmMonthLineChartForm.elements['maBmMonthLineChartDTO.plantId'].value= getValueById(myGrid, selectedId,"PLANT");
    maBmMonthLineChartForm.elements['maBmMonthLineChartDTO.eqlocId'].value= getValueById(myGrid, selectedId,"EQLOCID");

    var url = contextPath + "/maBmMonthLineChart.do";
    maBmMonthLineChartForm.elements['strutsAction'].value = '<%=MaBmMonthLineChartAction.PMDAILY_CHART_FIND%>';

    dailyChart.clearAll(); 
    
    $.post(url,FormQueryString(maBmMonthLineChartForm), function(_data){
    	//alert(_data);
    	dailyChart.parse(_data,"json");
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
	
	
	findBmGridList();

	drawChart();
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
	var selectedId=myGrid.getSelectedRowId();
    if(selectedId==null) return;
    
    maBmMonthLineChartForm.elements['maBmMonthLineChartDTO.compNo'].value= getValueById(myGrid, selectedId,"COMPNO");
    maBmMonthLineChartForm.elements['maBmMonthLineChartDTO.plantId'].value= getValueById(myGrid, selectedId,"PLANT");
    maBmMonthLineChartForm.elements['maBmMonthLineChartDTO.eqlocId'].value= getValueById(myGrid, selectedId,"EQLOCID");
    
    var url = contextPath + "/maBmMonthLineChart.do";
    maBmMonthLineChartForm.elements['strutsAction'].value = '<%=MaBmMonthLineChartAction.PMTREND_DETAIL_FIND%>';


    detailGrid.clearAll();
    setLoading("detailgridbox");

    $.post(url,FormQueryString(maBmMonthLineChartForm), function(_data){
    	//myGrid.parse(_data,findLineBdCntChart,"js");
    	 detailGrid.parse(_data,"js");
    	 
    	 for(var i = 0; i <= detailGrid.getRowsNum(); i++ )
    	 {
    		 colArr.push(getRandomColor());
    	 }
    	 
    	 detailChart.clearAll();
    	 detailChart.parse(_data,"json");
    });
    
    
    <%-- doGridAction( <%=MaBmMonthLineChartAction.PMTREND_DETAIL_FIND%>, detailGrid, "detailgridbox", url, FormQueryString(maBmMonthLineChartForm), "apprlineId"); --%>

}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 월간BD지표 그리드에 셋팅한다.
 */
function findDailyGridList()
{		    
	var url = contextPath + "/maBmMonthLineChart.do";
    maBmMonthLineChartForm.elements['strutsAction'].value = '<%=MaBmMonthLineChartAction.PMTREND_DAILY_FIND%>';

    dailyGrid.clearAll(); 
    setLoading("dailygridbox");
  //그리드 초기화
    /* initDailyGrid();
    $.post(url,FormQueryString(maBmMonthLineChartForm), function(_data){
    	dailyGrid.parse(_data,"js");
    });   */
    doGridAction( <%=MaBmMonthLineChartAction.PMTREND_DAILY_FIND%>, dailyGrid, "dailygridbox", url, FormQueryString(maBmMonthLineChartForm), "");

}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 월간BD지표 그리드에 셋팅한다.
 */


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
<html:form action="/maBmMonthLineChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maBmMonthLineChartDTO.filterPlantId"/>
<html:hidden property="maBmMonthLineChartDTO.compNo"/>
<html:hidden property="maBmMonthLineChartDTO.plantId"/>
<html:hidden property="maBmMonthLineChartDTO.eqlocId"/>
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
						<html:text property="maBmMonthLineChartDTO.filterWrkDate" tabindex="10" />
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maBmMonthLineChartDTO.filterPlantDesc" tabindex="20" />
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
		<div class="article_box chbox" style="width: 1000px;">
			
			<div class="grid_area">
				<div id="chartbox" style="width:100%;height:270px;background-color:white;"></div>
			</div>
		</div> 
	</div> <!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.detail"/></div>
			</div>
			<div class="function_box">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box chbox" style="width: 50%; height: 400px;">
			<div class="grid_area">
				<div id="detailgridbox" style="width:100%; height:113px; background-color:white;"></div>
			</div>
		</div>                                                                                                                              
		<div class="article_box chbox" style="width: 40%; height: 400px;">
			<div class="grid_area">
				<div id="detailchartbox" style="width:100%;height:270px;background-color:white;"></div>
			</div>
		</div>
	</div><!--  End of section_wrap -->
		<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.dailystop"/></div>
			</div>
			<div class="function_box">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box" style="height: 400px;">
			<div class="grid_area">
				<div id="dailychartbox" style="width:100%;height:270px;background-color:white;"></div>
			</div>
		</div>                                                                                                                               
	</div><!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.dailystop"/></div>
			</div>
			<div class="function_box">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box" style="height: 400px;">
			<div class="grid_area">
				<div id="dailygridbox" style="width:100%;height:270px;background-color:white;"></div>
			</div>
		</div>                                                                                                                               
	</div><!--  End of section_wrap -->
</html:form> 
</body>
</html>