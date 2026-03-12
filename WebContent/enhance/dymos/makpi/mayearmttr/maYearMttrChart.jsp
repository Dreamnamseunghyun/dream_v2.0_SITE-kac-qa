<%--===========================================================================
연간Mttr,Mtbf지표
author  kim21017
version $Id: maYearMttrChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.mayearmttr.action.MaYearMttrChartAction" %>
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
<!-- 연간Mttr,Mtbf지표 -->
<title><bean:message key='MENU.YEARMTTRMTBF'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var lineGrid;
var mttrGrid;
var mtbfGrid;
//mttr차트
var mttrChart;
//mtbf차트
var mtbfChart;
var isChartLoading = false;

var lang = loginUser.locale;

var plantTypeAc;
function loadPage() 
{
	//년월 세팅
	maYearMttrChartForm.elements['maYearMttrChartDTO.filterWrkDate'].value = 
		dateToData(getToday()).substr(0, 4);
	

	initLineGrid();
	initMttrGrid();
	initMtbfGrid();
	initMttrChart();
	initMtbfChart();
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maYearMttrChartForm.elements['maYearMttrChartDTO.filterPlantId'].value = loginUser.plant;
		maYearMttrChartForm.elements['maYearMttrChartDTO.filterPlantDesc'].value = loginUser.plantDesc;
		
		goSearch();
	}
	
	plantTypeAc = new autoC({"maYearMttrChartDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setKeyName("maYearMttrChartDTO.filterPlantId");
	plantTypeAc.setAcResultMap({
        "maYearMttrChartDTO.filterPlantId":"plant"
    });
	plantTypeAc.init();
}


/**
 * 라인 그리드 초기화
 */
function initLineGrid()
{
    lineGrid = new dhtmlXGridObject('linegridbox');
    lineGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    lineGrid.setHeader("<bean:message key='LABEL.type'/>"+",#cspan"
    				+",<bean:message key='LABEL.month1'/>"
    				+",<bean:message key='LABEL.month2'/>"
    				+",<bean:message key='LABEL.month3'/>"
    				+",<bean:message key='LABEL.month4'/>"
    				+",<bean:message key='LABEL.month5'/>"
    				+",<bean:message key='LABEL.month6'/>"
    				+",<bean:message key='LABEL.month7'/>"
    				+",<bean:message key='LABEL.month8'/>"
    				+",<bean:message key='LABEL.month9'/>"
    				+",<bean:message key='LABEL.month10'/>"
    				+",<bean:message key='LABEL.month11'/>"
    				+",<bean:message key='LABEL.month12'/>"
					+"");
	lineGrid.setColumnIds("EQLOCDESC,TYPE,MON1,MON2,MON3,MON4,MON5,MON6,MON7,MON8,MON9,MON10,MON11,MON12");
	lineGrid.setInitWidths("100,100,80,80,80,80,80,80,80,80,80,80,80,80");
	lineGrid.setColAlign("left,left,right,right,right,right,right,right,right,right,right,right,right,right");
	lineGrid.setColTypes("ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro");
	lineGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"linegridbox"); setRowSpan(lineGrid,'EQLOCDESC');});
	lineGrid.attachEvent("onRowSelect", function(id,ind){
	});
	lineGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	lineGrid.init();
}

/**
 * MTTR(min)그리드 초기화
 */
function initMttrGrid()
{
    mttrGrid = new dhtmlXGridObject('mttrgridbox');
    mttrGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    mttrGrid.setHeader(",<bean:message key='LABEL.type'/>"
    				+",<bean:message key='LABEL.month1'/>"
    				+",<bean:message key='LABEL.month2'/>"
    				+",<bean:message key='LABEL.month3'/>"
    				+",<bean:message key='LABEL.month4'/>"
    				+",<bean:message key='LABEL.month5'/>"
    				+",<bean:message key='LABEL.month6'/>"
    				+",<bean:message key='LABEL.month7'/>"
    				+",<bean:message key='LABEL.month8'/>"
    				+",<bean:message key='LABEL.month9'/>"
    				+",<bean:message key='LABEL.month10'/>"
    				+",<bean:message key='LABEL.month11'/>"
    				+",<bean:message key='LABEL.month12'/>"
					+"");
	mttrGrid.setColumnIds("EQLOCID,EQLOCDESC,MON1,MON2,MON3,MON4,MON5,MON6,MON7,MON8,MON9,MON10,MON11,MON12");
	mttrGrid.setInitWidths("100,100,80,80,80,80,80,80,80,80,80,80,80,80");
	mttrGrid.setColAlign("left,left,right,right,right,right,right,right,right,right,right,right,right,right");
	mttrGrid.setColTypes("ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro");
	mttrGrid.setColumnHidden(0,true);
	mttrGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"mttrgridbox"); });
	mttrGrid.attachEvent("onRowSelect", function(id,ind){
		maYearMttrChartForm.elements['maYearMttrChartDTO.mttrEqLocId'].value = getValueById(mttrGrid, id, 'EQLOCID');
		findMttrChart();
	});
	mttrGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	mttrGrid.init();
}

/**
 * MTBF(min)그리드 초기화
 */
function initMtbfGrid()
{
    mtbfGrid = new dhtmlXGridObject('mtbfgridbox');
    mtbfGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    mtbfGrid.setHeader(",<bean:message key='LABEL.type'/>"
    				+",<bean:message key='LABEL.month1'/>"
    				+",<bean:message key='LABEL.month2'/>"
    				+",<bean:message key='LABEL.month3'/>"
    				+",<bean:message key='LABEL.month4'/>"
    				+",<bean:message key='LABEL.month5'/>"
    				+",<bean:message key='LABEL.month6'/>"
    				+",<bean:message key='LABEL.month7'/>"
    				+",<bean:message key='LABEL.month8'/>"
    				+",<bean:message key='LABEL.month9'/>"
    				+",<bean:message key='LABEL.month10'/>"
    				+",<bean:message key='LABEL.month11'/>"
    				+",<bean:message key='LABEL.month12'/>"
					+"");
	mtbfGrid.setColumnIds("EQLOCID,EQLOCDESC,MON1,MON2,MON3,MON4,MON5,MON6,MON7,MON8,MON9,MON10,MON11,MON12");
	mtbfGrid.setInitWidths("100,100,80,80,80,80,80,80,80,80,80,80,80,80");
	mtbfGrid.setColAlign("left,left,right,right,right,right,right,right,right,right,right,right,right,right");
	mtbfGrid.setColTypes("ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro");
	mtbfGrid.setColumnHidden(0,true);
	mtbfGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"mtbfgridbox"); });
	mtbfGrid.attachEvent("onRowSelect", function(id,ind){
		maYearMttrChartForm.elements['maYearMttrChartDTO.mtbfEqLocId'].value = getValueById(mtbfGrid, id,'EQLOCID');
		findMtbfChart();
	});
	mtbfGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	mtbfGrid.init();
}
/**
 * Mttr 차트 초기화
 */
 function initMttrChart(){
	 mttrChart =  new dhtmlXChart({
		 view:"line",
			container:"mttrchartbox",
			value:"#MTTR#",
			tooltip:{
				template:"#MTTR#"
			},
			item:{
				borderColor: "#FF7171",
				color: "#ffffff"
			},
			line:{
				color:"#FF7171",
				width:2
			},
			xAxis:{
				template:"#TMONTH#"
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
					{text:"<bean:message key='LABEL.MTTR'/>",color:"#FF7171"}
// 					,{text:"<bean:message key='LABEL.checkMin'/>",color:"#99ccff"}
// 					,{text:"<bean:message key='LABEL.checkMax'/>",color:"#99ccff"}
				],
				margin: 5
			}
		});
// 		pmChart.addSeries({
// 			value:"#MINVAL#",
// 			tooltip:{
// 				template:"#MINVAL#"
// 			},item:{
// 				borderColor: "#99ccff",
// 				color: "#ffffff"
// 			},
// 			line:{
// 				color:"#99ccff",
// 				width:1
// 			}
// 		});
// 		pmChart.addSeries({
// 			value:"#MAXVAL#",
// 			tooltip:{
// 				template:"#MAXVAL#"
// 			},item:{
// 				borderColor: "#99ccff",
// 				color: "#ffffff"
// 			},
// 			line:{
// 				color:"#99ccff",
// 				width:1
// 			}
// 		});
}
 /**
  * Mtbf 차트 초기화
  */
  function initMtbfChart(){
 	 mtbfChart =  new dhtmlXChart({
 		view:"line",
		container:"mtbfchartbox",
		value:"#MTBF#",
		tooltip:{
			template:"#MTBF#"
		},
		item:{
			borderColor: "#FF7171",
			color: "#ffffff"
		},
		line:{
			color:"#FF7171",
			width:2
		},
		xAxis:{
			template:"#TMONTH#"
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
				{text:"<bean:message key='LABEL.MTBF'/>",color:"#FF7171"}
//					,{text:"<bean:message key='LABEL.checkMin'/>",color:"#99ccff"}
//					,{text:"<bean:message key='LABEL.checkMax'/>",color:"#99ccff"}
			],
			margin: 5
		}
	});
//		pmChart.addSeries({
//			value:"#MINVAL#",
//			tooltip:{
//				template:"#MINVAL#"
//			},item:{
//				borderColor: "#99ccff",
//				color: "#ffffff"
//			},
//			line:{
//				color:"#99ccff",
//				width:1
//			}
//		});
//		pmChart.addSeries({
//			value:"#MAXVAL#",
//			tooltip:{
//				template:"#MAXVAL#"
//			},item:{
//				borderColor: "#99ccff",
//				color: "#ffffff"
//			},
//			line:{
//				color:"#99ccff",
//				width:1
//			}
//		});
 }

/**
 * 현재 셋팅된 조건으로 값을 조회하여 라인별 그리드에 셋팅한다.
 */
function findLineGridList()
{
    var url = contextPath + "/maYearMttrChart.do";
    maYearMttrChartForm.elements['strutsAction'].value = '<%=MaYearMttrChartAction.LINE_LIST_FIND%>'; 

    lineGrid.clearAll();
    setLoading("linegridbox");

    $.post(url,FormQueryString(maYearMttrChartForm), function(_data){
    	lineGrid.parse(_data,findMttrGridList,"js");
    });
}
function findMttrGridList()
{
    var url = contextPath + "/maYearMttrChart.do";
    maYearMttrChartForm.elements['strutsAction'].value = '<%=MaYearMttrChartAction.MTTR_LIST_FIND%>';

    mttrGrid.clearAll();
    setLoading("mttrgridbox");

    $.post(url,FormQueryString(maYearMttrChartForm), function(_data){
    	mttrGrid.parse(_data,findMtbfGridList,"js");
    });
}
function findMtbfGridList()
{
    var url = contextPath + "/maYearMttrChart.do";
    maYearMttrChartForm.elements['strutsAction'].value = '<%=MaYearMttrChartAction.MTBF_LIST_FIND%>';

    mtbfGrid.clearAll();
    setLoading("mtbfgridbox");

    $.post(url,FormQueryString(maYearMttrChartForm), function(_data){
    	mtbfGrid.parse(_data,"js");
    	isChartLoading = false;
    });
}

function findMttrChart(){
	var url = contextPath + "/maYearMttrChart.do";
	maYearMttrChartForm.elements['strutsAction'].value = '<%=MaYearMttrChartAction.MTTR_CHART_FIND%>';
 
    mttrChart.clearAll();
    
    $.post(url,FormQueryString(maYearMttrChartForm), function(_data){
    	mttrChart.parse(_data,"json");
    });
}

function findMtbfChart(){
	var url = contextPath + "/maYearMttrChart.do";
	maYearMttrChartForm.elements['strutsAction'].value = '<%=MaYearMttrChartAction.MTBF_CHART_FIND%>';

    mtbfChart.clearAll();
    
    $.post(url,FormQueryString(maYearMttrChartForm), function(_data){
    	mtbfChart.parse(_data,"json");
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
		findLineGridList();
	}
    
}
/**
 *  라인엑셀 다운
 */
function goLineExcel()
{
	excelAction(lineGrid);
} 
/**
*  MTTR엑셀 다운
*/
function goMttrExcel()
{
	excelAction(mttrGrid);
} 
/**
*  MTBF엑셀 다운
*/
function goMtbfExcel()
{
	excelAction(mtbfGrid);
} 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maYearMttrChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maYearMttrChartDTO.filterPlantId"/>
<html:hidden property="maYearMttrChartDTO.mttrEqLocId"/>
<html:hidden property="maYearMttrChartDTO.mtbfEqLocId"/>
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
				<div class="b_line"></div> 
				<div class="fb_group1">
					 
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="form_box">
				<!-- 일자 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.yyyymm"/></label>
					<div class="input_box">
						<html:text property="maYearMttrChartDTO.filterWrkDate" tabindex="10" />
						<p class="open_year_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maYearMttrChartDTO.filterPlantDesc" tabindex="20" />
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
				<div class="stitle_tx"><bean:message key="LABEL.lineMttrMtbf"/></div>
			</div>
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goLineExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="linegridbox" style="width:100%; height:250px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.mttrMin"/></div>
			</div>
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goMttrExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="mttrgridbox" style="width:100%; height:180px; background-color:white;"></div>
			</div>
		</div>
		<div class="article_box">
			<div class="grid_area">
				<div id="mttrchartbox" style="width:100%;height:180px;background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.mtbfMin"/></div>
			</div>
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goMtbfExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="mtbfgridbox" style="width:100%; height:180px; background-color:white;"></div>
			</div>
		</div>
		<div class="article_box">
			<div class="grid_area">
				<div id="mtbfchartbox" style="width:100%;height:180px;background-color:white;"></div>
			</div>
		</div> 
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>