<%--===========================================================================
예방점검경향분석
author  kim21017
version $Id: maBmYearChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.mabmyear.action.MaBmYearChartAction" %>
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
<!-- 예방점검경향분석 -->
<title><bean:message key='MENU.BMYEAR'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var pmGrid;			//예방점검경향분석 그리드
var pmChart;		//예방점검경향분석 차트
var isChartLoading = false;

/** 자동완성 변수 */
var plantAc;

function loadPage() 
{
	//년도 세팅
	maBmYearChartForm.elements['maBmYearChartDTO.filterYyyy'].value = dateToData(getToday()).substr(0, 4);
	
	//그리드 초기화
	initGrid();
	//BD Rate 그리드 
	initRateGrid();
	//차트 초기화
	initChart();

	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maBmYearChartForm.elements['maBmYearChartDTO.filterPlantId'].value = loginUser.plant;
		maBmYearChartForm.elements['maBmYearChartDTO.filterPlantDesc'].value = loginUser.plantDesc;
		goSearch();
	}

    //공장 자동완성
    plantAc = new autoC({"maBmYearChartDTO.filterPlantDesc":"description"});
    plantAc.setTable("TAPLANT");
    plantAc.setKeyName("maBmYearChartDTO.filterPlantId");
    plantAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    plantAc.setAcResultMap({
        "maBmYearChartDTO.filterPlantId":"plant"
    });
    plantAc.init();
}
/**
 * 그리드 초기화
 */
function initGrid()
{
	pmGrid = new dhtmlXGridObject('gridbox');
	pmGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	pmGrid.enableSmartRendering(true,500); 
	pmGrid.attachEvent("onRowSelect",function(id, ind){
		if(!isChartLoading){
			isChartLoading = true;
			drawChart(id,ind);
		}
	});
	pmGrid.attachEvent("onXLE",function(grdObj,count){setCounter(grdObj,"gridbox")}); pmGrid.init();
	setHeader(pmGrid, "gridbox"); // grid, grid id
}

/**
 * 그리드 초기화
 */
function initRateGrid()
{
	rateGrid = new dhtmlXGridObject('rategridbox');
	rateGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	rateGrid.enableSmartRendering(true,500); 
	rateGrid.attachEvent("onRowSelect",function(id, ind){
		if(!isChartLoading){
			isChartLoading = true;
			drawChart(id,ind);
		}
	});
	rateGrid.attachEvent("onXLE",function(grdObj,count){setCounter(grdObj,"gridbox")}); rateGrid.init();
	setHeader(rateGrid, "gridbox"); // grid, grid id
}
function initChart(){
	pmChart =  new dhtmlXChart({
		view:"line",
		container:"chartbox",
		value:"#RESULT#",
		tooltip:{
			template:"#RESULT#"
		},
		item:{
			borderColor: "#FF6633",
			color: "#ffffff"
		},
		line:{
			color:"#FF6633",
			width:2
		},
		xAxis:{
			template:"#MONTH#"
		},
		offset:0,
		yAxis:{
			start:0,
			step:1
		},
		origin:0,
		legend:{
			layout:"x",
			width: 55,
			align:"right",
			toggle:false,
			valign:"bottom",
			values:[
				{text:"<bean:message key='LABEL.result'/>",color:"#FF7171"},
				{text:"<bean:message key='LABEL.target'/>",color:"#99ccff"},
			],
			margin: 5
		}
	});
	pmChart.addSeries({
		value:"#TARGET#",
		tooltip:{
			template:"#TARGET#"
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

function drawChart(id, ind){
	//차트 title설정
	document.getElementById("chartDiv").innerText = 
		"<bean:message key='LABEL.checkPoint'/>";
	
		//maBmYearChartForm.elements['maBmYearChartDTO.pmPointId'].value = pmGrid.cells(id, pmGrid.getColIndexById("PMPOINTID")).getValue();
	
	findBmChart();
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 목록 그리드에 셋팅한다.
 */
function findBmGridList()
{
    var url = contextPath + "/maBmYearChart.do";
    maBmYearChartForm.elements['strutsAction'].value = '<%=MaBmYearChartAction.PMTREND_LIST_FIND%>';

    pmGrid.clearAll(); setLoading("gridbox");
    
    $.post(url,FormQueryString(maBmYearChartForm), function(_data){
    	pmGrid.parse(_data,"js");
    });
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 목록 그리드에 셋팅한다.
 */
function findRateGridList()
{
    var url = contextPath + "/maBmYearChart.do";
    maBmYearChartForm.elements['strutsAction'].value = '<%=MaBmYearChartAction.BMRATE_LIST_FIND%>';

    rateGrid.clearAll(); setLoading("rategridbox");
    
    $.post(url,FormQueryString(maBmYearChartForm), function(_data){
    	rateGrid.parse(_data,"js");
    });
}
/**
 * 현재 셋팅된 조건으로 값을 조회하여 목록 차트에 셋팅한다.
 */
function findBmChart()
{
    var url = contextPath + "/maBmYearChart.do";
    maBmYearChartForm.elements['strutsAction'].value = '<%=MaBmYearChartAction.PMTREND_CHART_FIND%>';

    pmChart.clearAll(); 
    
    $.post(url,FormQueryString(maBmYearChartForm), function(_data){
    	//alert(_data);
    	pmChart.parse(_data,"json");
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
	document.getElementById("chartDiv").innerText = "Chart";
	if(pmChart!=null)
		pmChart.clearAll(); 
	
	findBmGridList();
	
	findRateGridList();
	drawChart();
}

/**
 *  엑셀 다운
 */
 function goExcel()
 {
 	excelAction(pmGrid);
 } 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maBmYearChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maBmYearChartDTO.filterPlantId" />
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
				<!-- 년 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.year"/></label>
					<div class="input_read">
						<html:text property="maBmYearChartDTO.filterYyyy" tabindex="10" readonly="true"/>
						<p class="open_year_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maBmYearChartDTO.filterPlantDesc" tabindex="20" />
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
				<div class="stitle_tx"><bean:message key="LABEL.bdTime"/></div>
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
				<div id="gridbox" style="width:100%; height:200px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx" id="chartDiv"><bean:message key="LABEL.bdRate"/></div>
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
		<div class="article_box">
			<div class="grid_area">
				<div id="rategridbox" style="width:100%; height:200px; background-color:white;"></div>
				<div id="chartbox" style="width:100%;height:200px;background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>