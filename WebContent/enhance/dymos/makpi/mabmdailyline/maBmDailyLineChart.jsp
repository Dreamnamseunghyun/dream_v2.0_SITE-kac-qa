<%--===========================================================================
일별BD지표(라인별)
author  kim21017
version $Id: maBmDailyLineChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.mabmdailyline.action.MaBmDailyLineChartAction" %>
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
<!-- 일별BD지표(라인별) -->
<title><bean:message key='MENU.BMDAILYLINE'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var lineGrid;
var typeGrid;
var topGrid;
//top3 차트
var topChart;

var isChartLoading = false;
var lang = loginUser.locale;

var plantTypeAc;
function loadPage() 
{
	//년월 세팅
	maBmDailyLineChartForm.elements['maBmDailyLineChartDTO.filterYyyymm'].value = 
		dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);
	

	initLineGrid();
	initTypeGrid();
	initTopGrid();
	initTopChart();
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maBmDailyLineChartForm.elements['maBmDailyLineChartDTO.filterPlantId'].value = loginUser.plant;
		maBmDailyLineChartForm.elements['maBmDailyLineChartDTO.filterPlantDesc'].value = loginUser.plantDesc;
		goSearch();
	}
	
	plantTypeAc = new autoC({"maBmDailyLineChartDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setKeyName("maBmDailyLineChartDTO.filterPlantId");
	plantTypeAc.setAcResultMap({
        "maBmDailyLineChartDTO.filterPlantId":"plant"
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
    lineGrid.setHeader(",<bean:message key='LABEL.line'/>"
    				+",<bean:message key='LABEL.dnTime'/>"
    				+",<bean:message key='LABEL.failureRate'/>"
    				+",<bean:message key='LABEL.MTTR'/>"
    				+",<bean:message key='LABEL.MTBF'/>"
					+"");
	lineGrid.setColumnIds("EQLOCID,EQLOCDESC,DNTIME,FAILURERATE,MTTR,MTBF");
	lineGrid.setInitWidths("100,250,150,150,150,150");
	lineGrid.setColAlign("left,left,right,right,right,right");
	lineGrid.setColTypes("ro,ro,ro,ro,ro,ro");
	lineGrid.setColumnHidden(0,true);
	lineGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"linegridbox");});
	lineGrid.attachEvent("onRowSelect", function(id,ind){
		if(!isChartLoading){
			isChartLoading = true;
		}
		setModal();
		document.getElementById("dailyDiv").innerText = 
			getValueById(lineGrid, id, 'EQLOCDESC') + "  <bean:message key='LABEL.daily'/>";
		maBmDailyLineChartForm.elements['maBmDailyLineChartDTO.eqLocId'].value = getValueById(lineGrid, id, 'EQLOCID');
		findTypeGridList();
	});
	lineGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	lineGrid.init();
}

/**
 * Type 그리드 초기화
 */
function initTypeGrid()
{
    typeGrid = new dhtmlXGridObject('typegridbox');
    typeGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    typeGrid.setHeader("<bean:message key='LABEL.type'/>"
    				+",<bean:message key='LABEL.total'/>"
    				+",1,2,3,4,5,6,7,8,9,10"
    				+",11,12,13,14,15,16,17,18,19,20"
    				+",21,22,23,24,25,26,27,28,29,30,31"
					+"");
	typeGrid.setColumnIds("TYPE,TOTAL,DAY01,DAY02,DAY03,DAY04,DAY05,DAY06,DAY07,DAY08,DAY09,DAY10,DAY11,DAY12,DAY13,DAY14,DAY15,DAY16,DAY17,DAY18,DAY19,DAY20,DAY21,DAY22,DAY23,DAY24,DAY25,DAY26,DAY27,DAY28,DAY29,DAY30,DAY31");
	typeGrid.setInitWidths("200,100,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50");
	typeGrid.setColAlign("left,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right");
	typeGrid.setColTypes("ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro");
	typeGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"typegridbox"); });
	typeGrid.init();
}

/**
 * TOP3 그리드 초기화
 */
function initTopGrid()
{
    topGrid = new dhtmlXGridObject('topgridbox');
    topGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    topGrid.setHeader("<bean:message key='LABEL.seqNo'/>"
    				+",<bean:message key='LABEL.CRE_DATE'/>"
    				+",<bean:message key='LABEL.equipment'/>"
    				+",<bean:message key='LABEL.dnTime'/>"
    				+",<bean:message key='LABEL.caCd'/>"
    				+",<bean:message key='LABEL.moCd'/>"
    				+",<bean:message key='LABEL.reCd'/>"
    				+",<bean:message key='LABEL.manageDept'/>"
					+"");
	topGrid.setColumnIds("SEQNO,CREDATE,EQUIPDESC,TIME,CACD,MOCD,RECD,MANAGEDEPT");
	topGrid.setInitWidths("80,100,200,100,200,200,200,100");
	topGrid.setColAlign("center,center,left,right,left,left,left,left");
	topGrid.setColTypes("cntr,ro,ro,ro,ro,ro,ro,ro");
	topGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"topgridbox"); });
	topGrid.init();
}

//빨주노초파남보회 
var colArr = new Array('#FF4848','#FF7012','#FFFF24','#2FED28');
var colorIndex = 0;// 차트색상인덱스

/**
 * top3 차트 초기화
 */
 function initTopChart(){
	 topChart =  new dhtmlXChart({
			view:"pie",
			container:"topchartbox",
			value:"#TIME#",
			color:function(obj){
				return colArr[colorIndex++];
			},
			labelLines: true,
			label:"#CACD#: #TIME#",
		    tooltip:"#CACD#: #TIME#",
			shadow:1 
	 });
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 라인별 그리드에 셋팅한다.
 */
function findLineGridList()
{
    var url = contextPath + "/maBmDailyLineChart.do";
    maBmDailyLineChartForm.elements['strutsAction'].value = '<%=MaBmDailyLineChartAction.LINE_LIST_FIND%>'; 

    lineGrid.clearAll();
    setLoading("linegridbox");

    $.post(url,FormQueryString(maBmDailyLineChartForm), function(_data){
    	lineGrid.parse(_data,"js");
    	closeModal();
    });
}
function findTypeGridList()
{
    var url = contextPath + "/maBmDailyLineChart.do";
    maBmDailyLineChartForm.elements['strutsAction'].value = '<%=MaBmDailyLineChartAction.TYPE_LIST_FIND%>';

    typeGrid.clearAll();
    setLoading("typegridbox");

    $.post(url,FormQueryString(maBmDailyLineChartForm), function(_data){
    	typeGrid.parse(_data,findTopGridList,"js");
    });
}
function findTopGridList()
{
    var url = contextPath + "/maBmDailyLineChart.do";
    maBmDailyLineChartForm.elements['strutsAction'].value = '<%=MaBmDailyLineChartAction.TOP_LIST_FIND%>';

    topGrid.clearAll();
    setLoading("topgridbox");

    $.post(url,FormQueryString(maBmDailyLineChartForm), function(_data){
    	topGrid.parse(_data,"js");
    	findTopChart();
    });
}

function findTopChart(){
	var url = contextPath + "/maBmDailyLineChart.do";
	maBmDailyLineChartForm.elements['strutsAction'].value = '<%=MaBmDailyLineChartAction.TOP_CHART_FIND%>';
 
    topChart.clearAll();
    closeModal();
    $.post(url,FormQueryString(maBmDailyLineChartForm), function(_data){
    	topChart.parse(_data,"json");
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
	
	setModal();
	findLineGridList();

}
/**
 *  라인엑셀 다운
 */
function goLineExcel()
{
	excelAction(lineGrid);
} 
/**
*  TYPE엑셀 다운
*/
function goTypeExcel()
{
	excelAction(typeGrid);
} 
/**
*  Top3엑셀 다운
*/
function goTopExcel()
{
	excelAction(topGrid);
} 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maBmDailyLineChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maBmDailyLineChartDTO.filterPlantId"/>
<html:hidden property="maBmDailyLineChartDTO.eqLocId"/>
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
						<html:text property="maBmDailyLineChartDTO.filterYyyymm" tabindex="10" />
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maBmDailyLineChartDTO.filterPlantDesc" tabindex="20" />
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
				<div class="stitle_tx"><bean:message key="LABEL.monthly"/></div>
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
				<div class="stitle_tx" id="dailyDiv"><bean:message key="LABEL.daily"/></div>
			</div>
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goTypeExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="typegridbox" style="width:100%; height:240px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.top3"/></div>
			</div>
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goTopExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="topgridbox" style="width:100%; height:160px; background-color:white;"></div>
			</div>
		</div>
		<div class="article_box">
			<div class="grid_area">
				<div id="topchartbox" style="width:100%;height:240px;background-color:white;"></div>
			</div>
		</div> 
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>