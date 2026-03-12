<%--===========================================================================
월간보전지표
author  kim21017
version $Id: maMonLocDnChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.mamonlocdn.action.MaMonLocDnChartAction" %>
<%@ page import="enhance.dymos.makpi.mamonlocdn.action.MaMonLocDnDetailAction" %>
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
<!-- 월간보전지표 -->
<title><bean:message key='MENU.MONLOCDN'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var myGrid;

var lang = loginUser.locale;

/** 자동완성 변수 */
var plantTypeAc;

function loadPage() 
{
	//년월 세팅
	maMonLocDnChartForm.elements['maMonLocDnChartDTO.filterWrkDate'].value = 
		dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);

	initGrid();
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maMonLocDnChartForm.elements['maMonLocDnChartDTO.filterPlantId'].value = loginUser.plant;
		maMonLocDnChartForm.elements['maMonLocDnChartDTO.filterPlantDesc'].value = loginUser.plantDesc;
		goSearch();
	}
	
	plantTypeAc = new autoC({"maMonLocDnChartDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setKeyName("maMonLocDnChartDTO.filterPlantId");
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setAcResultMap({
        "maMonLocDnChartDTO.filterPlantId":"plant"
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
    var arr1 = maMonLocDnChartForm.elements['maMonLocDnChartDTO.filterWrkDate'].value.split('-');
    myGrid.setHeader(",,,,<bean:message key='LABEL.classification'/>"
    				+","+maMonLocDnChartForm.elements['maMonLocDnChartDTO.filterWrkDate'].value+" <bean:message key='LABEL.actual'/>"+",#cspan"+",#cspan"+",#cspan"
					+",<bean:message key='LABEL.accumulate'/>"+",#cspan"+",#cspan"+",#cspan"
					+","+getMinusMonth2(new Date(arr1[0], arr1[1], 1),0).substr(0, 7)+" <bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.remark'/>"
					+"");
	myGrid.attachHeader(",,,,#rspan"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.actual'/>"
					+",<bean:message key='LABEL.diff'/>"
					+",<bean:message key='LABEL.ach'/>"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.actualAvg'/>"
					+",<bean:message key='LABEL.diff'/>"
					+",<bean:message key='LABEL.ach'/>"
					+",#rspan"
					+",#rspan"
			);
	myGrid.setColumnIds("COMPNO,PLANT,YYYYMM,KPIMPOINT,KPIMPOINTDESC,ACTPLAN,ACTACTUAL,ACTDIFF,ACTACH,ACCPLAN,ACCACTUAL,ACCDIFF,ACCACH,NEXTPLAN,REMARK");
	myGrid.setInitWidths("100,100,100,100,100,100,100,100,100,100,100,100,100,100,100");
	myGrid.setColAlign("right,right,right,right,right,right,right,right,right,right,right,right,right,right,left");
	myGrid.setColTypes("ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro");
	myGrid.setColumnHidden(0,true);
	myGrid.setColumnHidden(1,true);
	myGrid.setColumnHidden(2,true);
	myGrid.setColumnHidden(3,true);
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox"); });
	myGrid.attachEvent("onRowSelect", function(id,ind){
		goOpen();
	});
	myGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	myGrid.init();
}


/**
 * 현재 셋팅된 조건으로 값을 조회하여 라인별 그리드에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/maMonLocDnChart.do";
    maMonLocDnChartForm.elements['strutsAction'].value = '<%=MaMonLocDnChartAction.LIST_FIND%>';

    myGrid.clearAll();
    setLoading("gridbox");
    //그리드 초기화
    initGrid();

    $.post(url,FormQueryString(maMonLocDnChartForm), function(_data){
    	myGrid.parse(_data,"js");
    });
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	//validation
	if(checkValidation()) return;
	maMonLocDnChartForm.elements['maMonLocDnChartDTO.compNo'].value = "";
	maMonLocDnChartForm.elements['maMonLocDnChartDTO.yyyymm'].value = "";
	maMonLocDnChartForm.elements['maMonLocDnChartDTO.plant'].value = "";
	maMonLocDnChartForm.elements['maMonLocDnChartDTO.kpiMpoint'].value = "";
    findGridList();
}
function findGridRow()
{
	goSearch();
}
/**
 * Tab 이동시 호출
 */
function goTabPage(pageId)
{
	tabValidationCheck(myGrid, pageId, "goTabPageAction");
}
function goTabPageAction(pageId, selectedId)
{
	maMonLocDnChartForm.elements['maMonLocDnChartDTO.compNo'].value = getValueById(myGrid, selectedId,'COMPNO');
	maMonLocDnChartForm.elements['maMonLocDnChartDTO.yyyymm'].value = getValueById(myGrid, selectedId,'YYYYMM');
	maMonLocDnChartForm.elements['maMonLocDnChartDTO.plant'].value = getValueById(myGrid, selectedId,'PLANT');
	maMonLocDnChartForm.elements['maMonLocDnChartDTO.kpiMpoint'].value = getValueById(myGrid, selectedId,'KPIMPOINT');
	
	goCommonTabPage(maMonLocDnChartForm, <%= MaMonLocDnDetailAction.DETAIL_INIT %>, pageId);
} 
/**
 * 상세 열기
 */
function goOpen(){
	goTabPage('maMonLocDnDetail');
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
<html:form action="/maMonLocDnChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maMonLocDnChartDTO.filterPlantId"/>
<html:hidden property="maMonLocDnChartDTO.compNo"/>
<html:hidden property="maMonLocDnChartDTO.yyyymm"/>
<html:hidden property="maMonLocDnChartDTO.plant"/>
<html:hidden property="maMonLocDnChartDTO.kpiMpoint"/>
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
						<html:text property="maMonLocDnChartDTO.filterWrkDate" tabindex="10" />
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maMonLocDnChartDTO.filterPlantDesc" tabindex="20" />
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
				<div id="gridbox" style="width:100%; height:405px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>