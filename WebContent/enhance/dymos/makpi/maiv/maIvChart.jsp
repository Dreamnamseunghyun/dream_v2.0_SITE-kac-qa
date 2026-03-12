<%--===========================================================================
투자지표
author  kim21017
version $Id: maIvChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.maiv.action.MaIvChartAction" %>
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
<!-- 투자지표 -->
<title><bean:message key='MENU.IVTYPEKPI'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var myGrid;			
var detailGrid;			
var isChartLoading = false;

var lang = loginUser.locale;

var plantTypeAc;
function loadPage() 
{
	//일자 세팅
	maIvChartForm.elements['maIvChartDTO.filterWrkDate'].value = 
		dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);

	initGrid();
	initDetailGrid();
	initChart();
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maIvChartForm.elements['maIvChartDTO.filterPlantId'].value = loginUser.plant;
		maIvChartForm.elements['maIvChartDTO.filterPlantDesc'].value = loginUser.plantDesc;
		goSearch();
	}
	
	plantTypeAc = new autoC({"maIvChartDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setKeyName("maIvChartDTO.filterPlantId");
	plantTypeAc.setAcResultMap({
        "maIvChartDTO.filterPlantId":"plant"
    });
	plantTypeAc.init();
}

/**
 * 목록 그리드 초기화
 */
function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	myGrid.setHeader(",,<bean:message key='LABEL.line'/>"+",#cspan"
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
	myGrid.setColumnIds("LINEID,PLANT,LINE,GUBUN,MON1,MON2,MON3,MON4,MON5,MON6,MON7,MON8,MON9,MON10,MON11,MON12");
	myGrid.setInitWidths("100,100,160,100,60,60,60,60,60,60,60,60,60,60,60,60");
	myGrid.setColAlign("left,left,left,left,right,right,right,right,right,right,right,right,right,right,right,right");
	myGrid.setColTypes("ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro");
	myGrid.setColumnHidden(0,true);
	myGrid.setColumnHidden(1,true);
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox"); setRowSpan(myGrid,"LINE");});
	myGrid.attachEvent("onRowSelect", function(id,ind){
		if(!isChartLoading){
			isChartLoading = true;
			findChart(getValueById(myGrid, id, 'LINEID'),getValueById(myGrid, id, 'PLANT'),getValueById(myGrid, id, 'LINE'));
		}
	});
	myGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	myGrid.init();
}

/**
 * 상세 그리드 초기화
 */
function initDetailGrid()
{
	detailGrid = new dhtmlXGridObject('detailgridbox');
    detailGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    detailGrid.setHeader("<bean:message key='LABEL.line'/>"+",<bean:message key='LABEL.workDate'/>"
    			+",<bean:message key='LABEL.detail'/>"+",<bean:message key='LABEL.amount'/>"
				+",<bean:message key='LABEL.remark'/>"
				+"");
	detailGrid.setColumnIds("LINE,WODATE,WODESC,WOAMOUNT,REMARK");
	detailGrid.setInitWidths("100,100,300,100,200");
	detailGrid.setColAlign("left,center,left,right,left");
	detailGrid.setColTypes("ro,ro,ro,ro,ro");
	detailGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"detailgridbox");  });
	detailGrid.attachEvent("onRowSelect", function(id,ind){
	});
	detailGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	detailGrid.init();
}
/**
 * 차트
 */
function initChart(){
	 myChart =  new dhtmlXChart({
			view:"bar",
			container:"chartbox",
			value:"#PVALUE#",
			color: "#58dccd",
			gradient:"rising",
			tooltip:{
				template:"#PVALUE#"
			},
			width:40,
			xAxis:{
				template:"#YYYYMM#"
			},
			yAxis:{
				start:0,
				step:1
			},
			legend:{
				values:[{text:"<bean:message key='LABEL.target'/>",color:"#58dccd"},{text:"<bean:message key='LABEL.result'/>",color:"#a7ee70"}],
				valign:"middle",
				align:"right",
				toggle:false,
				width:100,
				layout:"y"
			}
		});
		myChart.addSeries({
			value:"#AVALUE#",
			color:"#a7ee70",
			tooltip:{
				template:"#AVALUE#"
			}
		});
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 목록 그리드에 셋팅한다.
 */
function findGridList()
{
    var url = contextPath + "/maIvChart.do";
    maIvChartForm.elements['strutsAction'].value = '<%=MaIvChartAction.LIST_FIND%>';

    myGrid.clearAll();
    setLoading("gridbox");
    
    $.post(url,FormQueryString(maIvChartForm), function(_data){
    	//조회 후 findDetailGridList 메서드 실행
    	myGrid.parse(_data,findDetailGridList,"js");
    });
}


/**
 * 현재 셋팅된 조건으로 값을 조회하여 상세 그리드에 셋팅한다.
 */
function findDetailGridList()
{
    var url = contextPath + "/maIvChart.do";
    maIvChartForm.elements['strutsAction'].value = '<%=MaIvChartAction.DETAIL_FIND%>';

    detailGrid.clearAll();
    setLoading("detailgridbox");
    
    $.post(url,FormQueryString(maIvChartForm), function(_data){
    	detailGrid.parse(_data,"js");
    });
}

function findChart(idx,plant,line){
	maIvChartForm.elements['maIvChartDTO.clickedLineId'].value = idx;
	maIvChartForm.elements['maIvChartDTO.clickedPlantId'].value = plant;
	document.getElementById("chartDiv").innerText = line;
	var url = contextPath + "/maIvChart.do";
	maIvChartForm.elements['strutsAction'].value = '<%=MaIvChartAction.CHART_FIND%>';
 
    myChart.clearAll(); 
    
    $.post(url,FormQueryString(maIvChartForm), function(_data){
    	myChart.parse(_data,"json");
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
	
	
    findGridList();
}

/**
 * 엑셀 다운
 */
 function goExcel()
 {
 	excelAction(myGrid);
 } 
/**
 * 상세 엑셀 다운
 */
 function goDetailExcel()
 {
 	excelAction(detailGrid);
 } 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maIvChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maIvChartDTO.filterPlantId"/>
<html:hidden property="maIvChartDTO.clickedLineId"/>
<html:hidden property="maIvChartDTO.clickedPlantId"/>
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
						<html:text property="maIvChartDTO.filterWrkDate" tabindex="10" />
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maIvChartDTO.filterPlantDesc" tabindex="20" />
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
				<div id="gridbox" style="width:100%; height:283px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx" id="chartDiv">Chart</div>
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
				<div id="chartbox" style="width:100%;height:180px;background-color:white;"></div>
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
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goDetailExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
					</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="detailgridbox" style="width:100%; height:283px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>