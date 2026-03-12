<%--===========================================================================
월간Mttr,Mtbf지표
author  kim21017
version $Id: maWkBdChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.mawkbd.action.MaWkBdChartAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ page import="common.bean.User"%> 
<%@ page import="common.util.DateUtil"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 월간Mttr,Mtbf지표 -->
<title><bean:message key='MENU.MONMTTRMTBF'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<style>
		.chartLabel{
			background-color:#ffffff;
			-moz-border-radius:4px;
			-ms-border-radius:4px;
			-webkit-border-radius:4px;
			border-radius:4px;
			height:15px;
			line-height:15px;
			font-size: 9px;
			text-align:center;
		}
	</style>
<script language="javascript">
<!--//
//그리드명
var myGrid;

var pmChart;
var lineBdTimeChart, equipBdCntChart, equipBdTimeChart;
var isChartLoading = false;

var lang = loginUser.locale;

var plantTypeAc;
function loadPage() 
{
	var dt = new Date();
	dt.setMonth(new Date().getMonth()+1); 
	var curWkCnt = dt.getWeek();
	
	maWkBdChartForm.elements['maWkBdChartDTO.wkcntStart'].value = curWkCnt;
	maWkBdChartForm.elements['maWkBdChartDTO.wkcntEnd'].value  = curWkCnt;
	maWkBdChartForm.elements['maWkBdChartDTO.filterYyyy'].value = getYear();
	
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maWkBdChartForm.elements['maWkBdChartDTO.filterPlantId'].value = loginUser.plant;
		maWkBdChartForm.elements['maWkBdChartDTO.filterPlantDesc'].value = loginUser.plantDesc;
	}
	
	initGrid();
	initChart();
	
	plantTypeAc = new autoC({"maWkBdChartDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setKeyName("maWkBdChartDTO.filterPlantId");
	plantTypeAc.setAcResultMap({
        "maWkBdChartDTO.filterPlantId":"plant"
    });
	plantTypeAc.init();
	
}

/* var test = getDateOfWeek("38","2016");
var dt = new Date(test.format("yyyy"), test.format("MM"), test.format("dd")); 

alert(dt.getWeek());
alert(dt.getMonday().format("yyyyMMdd"));
alert(dt.getSunday().format("yyyyMMdd")); */


/**
 * 그리드 초기화
 */
function initGrid()
{
	var startWkCnt = maWkBdChartForm.elements['maWkBdChartDTO.wkcntStart'].value;
	var endWkCnt = maWkBdChartForm.elements['maWkBdChartDTO.wkcntEnd'].value;
	var thisYear = maWkBdChartForm.elements['maWkBdChartDTO.filterYyyy'].value;
	var days = endWkCnt - startWkCnt +1;
	
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');

	myGrid.setHeader("<bean:message key='LABEL.separation'/>"+getWeeksLabel(startWkCnt,endWkCnt, thisYear));
	myGrid.setColumnIds("KPIMPOINT"+getWeeks(startWkCnt,endWkCnt));
	myGrid.setInitWidths("100"+getWords(days,"100"));
	myGrid.setColAlign("left"+getWords(days,"center"));
	myGrid.setColTypes("ro"+getWords(days,"ro"));
/* 	myGrid.setColumnHidden(0,true);
	myGrid.setColumnHidden(1,true); */
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox");});
	myGrid.attachEvent("onRowSelect", function(id,ind){

	});

	myGrid.init();
}

function initChart(){
	pmChart =  new dhtmlXChart({
		view:"line",
		container:"chartbox",
		value:"#WPLAN#",
		label:"#WPLAN#",
		tooltip:{
			template:"#WPLAN#"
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
			template:"Week:#WEEK#"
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
			valign:"bottom",
			toggle:false,
			values:[
				{text:"Actual",color:"#99ccff"},
				{text:"Plan",color:"#FF7171"},
			],
			margin: 5
		}
	});
	pmChart.addSeries({
		value:"#WACTUAL#",
		label:"#WACTUAL#",
		tooltip:{
			template:"#WACTUAL#"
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

function findBmChart()
{
    var url = contextPath + "/maWkBdChart.do";
    maWkBdChartForm.elements['strutsAction'].value = '<%=MaWkBdChartAction.CHART_FIND%>';

    pmChart.clearAll(); 
    
    $.post(url,FormQueryString(maWkBdChartForm), function(_data){
    	pmChart.parse(_data,"json");
    });
}

function getWeeksLabel(fromWk,toWk, year){
	var str = "";
	for(var i=fromWk; i<=toWk; i++){
		str +=","+getDateOfWeek(i,year).format("yyyy-MM-dd")+"~"+getDateOfWeek(i,year).getSunday().format("yyyy-MM-dd");
	}
	return str;
}

function getWeeks(fromWk,toWk){
	var str = "";
	for(var i=fromWk; i<=toWk; i++){
		str +=","+i;
	}
	return str;
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 라인별 그리드에 셋팅한다.
 */
function findGridList()
{
    var url = contextPath + "/maWkBdChart.do";
    maWkBdChartForm.elements['strutsAction'].value = '<%=MaWkBdChartAction.LIST_FIND%>';

    myGrid.clearAll();
    setLoading("gridbox");

    $.post(url,FormQueryString(maWkBdChartForm), function(_data){
    	//myGrid.parse(_data,findLineBdCntChart,"js");
    	 myGrid.parse(_data,"js");
    	 
    	 findBmChart();
    	
    });
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	//validation
	if(checkValidation()) return;
	
	initGrid();
	
	findGridList();
    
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
<html:form action="/maWkBdChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maWkBdChartDTO.filterPlantId"/>
<html:hidden property="maWkBdChartDTO.filterEqLocId"/>
<html:hidden property="maWkBdChartDTO.filterEqCtgId"/>

	<!-- searchbox 박스 Line -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
			</div>
			<div class="function_box filter not_fold">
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
						<html:text property="maWkBdChartDTO.filterYyyy" tabindex="10" readonly="true"/>
						<p class="open_year_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maWkBdChartDTO.filterPlantDesc" tabindex="20" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 주차 -->
				<div class="field">
					<label><bean:message key="LABEL.wkcnt"/></label>
					<div class="calendar_wrap">
						<div class="input_box">
							<html:text property="maWkBdChartDTO.wkcntStart" tabindex="10" styleClass="num"/>
						</div>
						<div class="input_box">
							<html:text property="maWkBdChartDTO.wkcntEnd" tabindex="20" styleClass="num"/>
						</div>
						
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
			<div class="function_box list not_fold">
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
				<div id="chartbox" style="width:100%;height:280px;background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>