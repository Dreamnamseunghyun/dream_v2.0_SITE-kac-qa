<%--===========================================================================
월간Mttr,Mtbf지표
author  kim21017
version $Id: maEqBdChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.maeqbd.action.MaEqBdChartAction" %>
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
<title><bean:message key='MENU.MAEQBDCHART'/></title>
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

var lineBdCntChart;
var lineBdTimeChart, equipBdCntChart, equipBdTimeChart;
var isChartLoading = false;

var lang = loginUser.locale;

var plantTypeAc;
var eqLocDescAc;
var eqCtgTypeAc;

function loadPage() 
{
	//년월 세팅
	maEqBdChartForm.elements['maEqBdChartDTO.filterStartDate'].value =  getMinusDay(7);
	maEqBdChartForm.elements['maEqBdChartDTO.filterEndDate'].value = getToday();
	if(loginUser.eqLocId!='null'){
		maEqBdChartForm.elements['maEqBdChartDTO.filterEqLocId'].value = loginUser.eqLocId;
		maEqBdChartForm.elements['maEqBdChartDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
	}
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maEqBdChartForm.elements['maEqBdChartDTO.filterPlantId'].value = loginUser.plant;
		maEqBdChartForm.elements['maEqBdChartDTO.filterPlantDesc'].value = loginUser.plantDesc;
	}

	initGrid();
	initLineBdCntChart();
	initLineBdTimeChart();
	initEquipBdCntChart();
	initEquipBdTimeChart();
	
	plantTypeAc = new autoC({"maEqBdChartDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setKeyName("maEqBdChartDTO.filterPlantId");
	plantTypeAc.setAcResultMap({
        "maEqBdChartDTO.filterPlantId":"plant"
    });
	plantTypeAc.init();
	
	eqLocDescAc = new autoC({"maEqBdChartDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setAcResultMap({
        "maEqBdChartDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    eqCtgTypeAc = new autoC({"maEqBdChartDTO.filterEqCtgDesc":"description"});
    eqCtgTypeAc.setAcDisplay("DESCRIPTION");
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "maEqBdChartDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();
}


/**
 * 그리드 초기화
 */
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500); 
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		selectedEqId = rowId;
		//goOpen();
	});
	
	myGrid.attachEvent("onRowDblClicked", function(id,ind){
		goWoList(id,ind);
	});

	myGrid.attachEvent("onXLE",function(grdObj,count){setCounter(grdObj,"gridbox")}); myGrid.init();
	setHeader(myGrid, "gridbox"); // grid, grid id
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


 function initLineBdCntChart(){
	 lineBdCntChart =  new dhtmlXChart({
		 view:"pie",
			container:"lineBdCntBox",
			value:"#LNDNCOUNT#",
			color:function(obj){
				return colArr[colorIndex1++];
			},
			//labelOffset:-10,
			labelLines: true,
			label:"#EQUIPDESC#: #LNDNCOUNT#",
		    tooltip:"#EQUIPDESC#: #LNDNCOUNT#",
			shadow:1 
 		});
}

  function initLineBdTimeChart(){
 	 lineBdTimeChart =  new dhtmlXChart({
			view:"pie",
			container:"lineBdTimeBox",
			value:"#LNDNWORKTIME#",
			color:function(obj){
				return colArr[colorIndex2++];
			},
			labelLines: true,
			label:"#EQUIPDESC#: #LNDNWORKTIME#",
		    tooltip:"#EQUIPDESC#: #LNDNWORKTIME#",
			shadow:1 
 		});
 }
 
  function initEquipBdCntChart(){
		 equipBdCntChart =  new dhtmlXChart({
			 view:"pie",
				container:"equipBdCntBox",
				value:"#WORKCOUNT#",
				color:function(obj){
					return colArr[colorIndex3++];
				},
				//labelOffset:-10,
				labelLines: true,
				label:"#EQUIPDESC#: #WORKCOUNT#",
			    tooltip:"#EQUIPDESC#: #WORKCOUNT#",
				shadow:1 
	 		});
	}

  function initEquipBdTimeChart(){
	  equipBdTimeChart =  new dhtmlXChart({
			view:"pie",
			container:"equipBdTimeBox",
			value:"#WORKTIME#",
			color:function(obj){
				return colArr[colorIndex4++];
			},
			labelLines: true,
			label:"#EQUIPDESC#: #WORKTIME#",
		    tooltip:"#EQUIPDESC#: #WORKTIME#",
			shadow:1 
 		});
 }

/**
 * 현재 셋팅된 조건으로 값을 조회하여 라인별 그리드에 셋팅한다.
 */
function findGridList()
{
    var url = contextPath + "/maEqBdChart.do";
    maEqBdChartForm.elements['strutsAction'].value = '<%=MaEqBdChartAction.LIST_FIND%>';

    myGrid.clearAll();
    setLoading("gridbox");

    $.post(url,FormQueryString(maEqBdChartForm), function(_data){
    	//myGrid.parse(_data,findLineBdCntChart,"js");
    	 myGrid.parse(_data,"js");
    	 
    	 //alert(myGrid.getRowsNum());
    	 for(var i = 0; i <= myGrid.getRowsNum(); i++ )
    	 {
    		 colArr.push(getRandomColor());
    	 }
    	
    	 lineBdCntChart.clearAll();
    	 lineBdCntChart.parse(_data,"json");
    	 
    	 lineBdTimeChart.clearAll();
    	 lineBdTimeChart.parse(_data,"json");
    	 
    	 equipBdCntChart.clearAll();
    	 equipBdCntChart.parse(_data,"json");
    	 
    	 equipBdTimeChart.clearAll();
    	 equipBdTimeChart.parse(_data,"json");
    	 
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
 *  엑셀 다운
 */
 function goExcel()
 {
 	excelAction(myGrid);
 } 
 
 
 function goWoList(id, ind){
	 
	    
		if(typeof id=="undefined"||typeof ind=="undefined") return ;
		
		//클릭한 컬럼의 일자.
		var fromYyyyMmDd = maEqBdChartForm.elements['maEqBdChartDTO.filterStartDate'].value;
		var toYyyyMmDd = maEqBdChartForm.elements['maEqBdChartDTO.filterEndDate'].value;

		var equipNo = myGrid.cells(id, myGrid.getColIndexById("EQUIPNO")).getValue();
		var equipDesc = myGrid.cells(id, myGrid.getColIndexById("EQUIPDESC")).getValue();
		
		var url   = contextPath + "/maWoResultMstrList.do";
		//팝업사이즈
		var popWidth = 1010;
		var popHeight = 640;
	    // pop up이 중앙에 위치하게 한다.
	    var TopPosition  = (screen.height/2 - popHeight/2);
	    var LeftPosition = (screen.width/2 - popWidth/2);

	    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
	              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
	    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
		var param = "isDecoratorName=popupPage"+
					"&maWoResultMstrCommonDTO.strutsAction="+
					"&maWoResultMstrCommonDTO.filterStartDate="+fromYyyyMmDd+
					"&maWoResultMstrCommonDTO.filterEndDate="+toYyyyMmDd+
					"&maWoResultMstrCommonDTO.filterWoTypeId=BM"+
					"&maWoResultMstrCommonDTO.filterWoStatus=C"+
					"&maWoResultMstrCommonDTO.filterEquipNo="+equipNo+
					"&maWoResultMstrCommonDTO.filterEquipDesc="+equipDesc;
		//post 전송
		openWindowWithPost(url, "CHART_WO_LIST_POPUP", param, pos);
	}
 
 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maEqBdChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maEqBdChartDTO.filterPlantId"/>
<html:hidden property="maEqBdChartDTO.filterEqLocId"/>
<html:hidden property="maEqBdChartDTO.filterEqCtgId"/>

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
					<label class="check"><bean:message key="LABEL.woDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="maEqBdChartDTO.filterStartDate" tabindex="10" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="maEqBdChartDTO.filterEndDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maEqBdChartDTO.filterPlantDesc" tabindex="20" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div> 
				<!-- 위치 -->
				<div class="field">
					<label><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="maEqBdChartDTO.filterEqLocDesc" tabindex="40"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 종류 -->
				<div class="field">
					<label><bean:message key="LABEL.type"/></label>
					<div class="input_box">
						<html:text property="maEqBdChartDTO.filterEqCtgDesc" tabindex="50" />
						<p class="open_spop">
							<a href="javascript:lovEqCtg('maEqBdChartDTO.filterEqCtgId', 'maEqBdChartDTO.filterEqCtgDesc');">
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
			<div class="ch_title"><bean:message key='LABEL.lndnCount'/></div>
			<div class="grid_area">
				<div id="lineBdCntBox" style="width:100%;height:270px;background-color:white;"></div>
			</div>
		</div>
		<div class="article_box chbox">
			<div class="ch_title"><bean:message key='LABEL.lndnWorkTime'/></div>
			<div class="grid_area">
				<div id="lineBdTimeBox" style="width:100%;height:270px;background-color:white;"></div>
			</div>
		</div> 
		<div class="article_box chbox">
			<div class="ch_title"><bean:message key='LABEL.workCount'/></div>
			<div class="grid_area">
				<div id="equipBdCntBox" style="width:100%;height:270px;background-color:white;"></div>
			</div>
		</div>
		<div class="article_box chbox">
			<div class="ch_title"><bean:message key='LABEL.workTime'/></div>
			<div class="grid_area">
				<div id="equipBdTimeBox" style="width:100%;height:270px;background-color:white;"></div>
			</div>
		</div> 
	</div>
</html:form> 
</body>
</html>