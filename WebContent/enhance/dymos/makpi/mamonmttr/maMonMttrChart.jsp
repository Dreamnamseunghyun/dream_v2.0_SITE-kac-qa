<%--===========================================================================
월간Mttr,Mtbf지표
author  kim21017
version $Id: maMonMttrChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.mamonmttr.action.MaMonMttrChartAction" %>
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
<title><bean:message key='MENU.MONMTTRMTBF'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var myGrid;
//mttr차트
var mttrChart;
//mtbf차트
var mtbfChart;
var isChartLoading = false;

var lang = loginUser.locale;

/** 자동완성 변수 */
var plantTypeAc;


function loadPage() 
{
	//년월 세팅
	maMonMttrChartForm.elements['maMonMttrChartDTO.filterWrkDate'].value = 
		dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);

	initGrid();
	initMttrChart();
	initMtbfChart();

	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maMonMttrChartForm.elements['maMonMttrChartDTO.filterPlantId'].value = loginUser.plant;
		maMonMttrChartForm.elements['maMonMttrChartDTO.filterPlantDesc'].value = loginUser.plantDesc;
		goSearch();
	}
	
	plantTypeAc = new autoC({"maMonMttrChartDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setKeyName("maMonMttrChartDTO.filterPlantId");
	plantTypeAc.setAcResultMap({
        "maMonMttrChartDTO.filterPlantId":"plant"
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
    myGrid.setHeader(",,,,<bean:message key='LABEL.line'/>"
    				+",<bean:message key='LABEL.workhours'/>"
					+",<bean:message key='LABEL.bdTimeFreq'/>"+",#cspan"
					+",<bean:message key='LABEL.bdTimeMin'/>"+",#cspan"
					+",<bean:message key='LABEL.mainIndexMin'/>"+",#cspan"+",#cspan"
					+"");
	myGrid.attachHeader(",,,,#rspan,#rspan"
					+",<bean:message key='LABEL.repairFreq'/>"
					+",<bean:message key='LABEL.stopFreq'/>"
					+",<bean:message key='LABEL.repairTime'/>"
					+",<bean:message key='LABEL.stopTime'/>"
					+",<bean:message key='LABEL.MTBF'/>"
					+",<bean:message key='LABEL.MTTR'/>"
					+",<bean:message key='LABEL.MTBA'/>"
			);
	myGrid.setColumnIds("COMPNO,PLANT,YYYYMM,EQLOCID,EQLOCDESC,WORKHOUR,BDFREQTOTAL,BDFREQSTOP,BDTIMETOTAL,BDTIMESTOP,MTBF,MTTR,MTBA");
	myGrid.setInitWidths("100,100,100,100,100,100,100,100,100,100,100,100,100");
	myGrid.setColAlign("left,left,left,left,left,right,right,right,right,right,right,right,right");
	myGrid.setColTypes("ro,ro,ro,ro,ro,ron,ron,ron,ron,ron,ron,ron,ron");
	myGrid.setColumnHidden(0,true);
	myGrid.setColumnHidden(1,true);
	myGrid.setColumnHidden(2,true);
	myGrid.setColumnHidden(3,true);
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox"); });
	myGrid.attachEvent("onRowSelect", function(id,ind){
	});
	myGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	myGrid.init();
	
	for(var i = 0; myGrid.getColumnsNum() > i; i++)
	{
		if(myGrid.getColType(i) == "ron") myGrid.setNumberFormat("0,000",i,".",",");
	}
}
/**
 * Mttr 차트 초기화
 */
 function initMttrChart(){
	 mttrChart =  new dhtmlXChart({
 			view:"bar",
 			container:"mttrchartbox",
 			value:"#CNT#",
 			tooltip:{
				template:"#CNT#"
			},
 			color:"#66ccff",
 			gradient:"rising",
 			xAxis:{
				template:"#EQLOC#"
			},
			yAxis:{
				start:0,
				step:5
			},
 			padding:{
 				left:30
 			}
 		});
}
 /**
  * Mtbf 차트 초기화
  */
  function initMtbfChart(){
 	 mtbfChart =  new dhtmlXChart({
 			view:"bar",
 			container:"mtbfchartbox",
 			value:"#CNT#",
 			tooltip:{
				template:"#CNT#"
			},
 			color:"#66ccff",
 			gradient:"rising",
 			xAxis:{
				template:"#EQLOC#"
			},
			yAxis:{
				start:0,
				step:10
			},
 			padding:{
 				left:30
 			}
 		});
 }

/**
 * 현재 셋팅된 조건으로 값을 조회하여 라인별 그리드에 셋팅한다.
 */
function findGridList()
{
    var url = contextPath + "/maMonMttrChart.do";
    maMonMttrChartForm.elements['strutsAction'].value = '<%=MaMonMttrChartAction.LIST_FIND%>';

    myGrid.clearAll();
    setLoading("gridbox");

    $.post(url,FormQueryString(maMonMttrChartForm), function(_data){
    	myGrid.parse(_data,findMttrChart,"js");
    });
}

function findMttrChart(){
	var url = contextPath + "/maMonMttrChart.do";
	maMonMttrChartForm.elements['strutsAction'].value = '<%=MaMonMttrChartAction.MTTR_CHART_FIND%>';
 
    mttrChart.clearAll();
    
    $.post(url,FormQueryString(maMonMttrChartForm), function(_data){
    	mttrChart.parse(_data,"json");
    	findMtbfChart();
    });
}

function findMtbfChart(){
	var url = contextPath + "/maMonMttrChart.do";
	maMonMttrChartForm.elements['strutsAction'].value = '<%=MaMonMttrChartAction.MTBF_CHART_FIND%>';

    mtbfChart.clearAll();
    
    $.post(url,FormQueryString(maMonMttrChartForm), function(_data){
    	mtbfChart.parse(_data,"json");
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
	if(!isChartLoading){
		isChartLoading = true;
		findGridList();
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
<html:form action="/maMonMttrChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maMonMttrChartDTO.filterPlantId"/>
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
				<!-- 일자 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.yyyymm"/></label>
					<div class="input_box">
						<html:text property="maMonMttrChartDTO.filterWrkDate" tabindex="10" />
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maMonMttrChartDTO.filterPlantDesc" tabindex="20" />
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
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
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
		<div class="article_box chbox">
			<div class="ch_title"><bean:message key='LABEL.MTTR'/></div>
			<div class="grid_area">
				<div id="mttrchartbox" style="width:100%;height:270px;background-color:white;"></div>
			</div>
		</div>
		<div class="article_box chbox">
			<div class="ch_title"><bean:message key='LABEL.MTBF'/></div>
			<div class="grid_area">
				<div id="mtbfchartbox" style="width:100%;height:270px;background-color:white;"></div>
			</div>
		</div> 
	</div>
</html:form> 
</body>
</html>