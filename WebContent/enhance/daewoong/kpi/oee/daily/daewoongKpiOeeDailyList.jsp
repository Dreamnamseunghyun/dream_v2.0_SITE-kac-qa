<%--===========================================================================
설비효율(일별)
author  ghlee
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.daewoong.kpi.oee.daily.action.DaewoongKpiOeeDailyListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 설비효율(일별) -->
<title><bean:message key='MENU.dailyOEE'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	daewoongKpiOeeDailyListForm.elements['daewoongKpiOeeDailyCommonDTO.filterStartDate'].value = getMinusDay(30);
	daewoongKpiOeeDailyListForm.elements['daewoongKpiOeeDailyCommonDTO.filterEndDate'].value   = getToday();
	
	daewoongKpiOeeDailyListForm.elements['daewoongKpiOeeDailyCommonDTO.filterSeparation'].value   = "L4";
	daewoongKpiOeeDailyListForm.elements['daewoongKpiOeeDailyCommonDTO.filterSeparationDesc'].value   = "<bean:message key='CODESET.POP_LTYPE.L4'/>";
	valSysDir('daewoongKpiOeeDailyCommonDTO.filterSeparation', 'daewoongKpiOeeDailyCommonDTO.filterSeparationDesc', 'POP_LTYPE', true);
	
	initGrid();
	
	acSysDesc("daewoongKpiOeeDailyCommonDTO.filterSeparationDesc","daewoongKpiOeeDailyCommonDTO.filterSeparation","POP_LTYPE",true);
}

var myGrid;
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goOpen();
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id, callBack
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
    findGridList('Search');   
}

function findGridList(sheetAction)
{
	if(checkValidation()) return;
	
	var form = document.daewoongKpiOeeDailyListForm;	
	form.strutsAction.value = '<%=DaewoongKpiOeeDailyListAction.OEE_DAILY_LIST_FIND %>';
	
	var url = contextPath + "/daewoongKpiOeeDailyList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(daewoongKpiOeeDailyListForm), "RESULTID");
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
	var form = document.daewoongKpiOeeDailyListForm;
	
	form.elements['daewoongKpiOeeDailyDetailListDTO.plantcd'].value = getValueById(myGrid, selectedId,'PLANTCD');
	form.elements['daewoongKpiOeeDailyDetailListDTO.deptcd'].value = getValueById(myGrid, selectedId,'DEPTCD');
	form.elements['daewoongKpiOeeDailyDetailListDTO.partcd'].value = getValueById(myGrid, selectedId,'PARTCD');
	form.elements['daewoongKpiOeeDailyDetailListDTO.eqpcd'].value = getValueById(myGrid, selectedId,'EQPCD');
	form.elements['daewoongKpiOeeDailyDetailListDTO.plantnm'].value = getValueById(myGrid, selectedId,'PLANTNM');
	form.elements['daewoongKpiOeeDailyDetailListDTO.deptnm'].value = getValueById(myGrid, selectedId,'DEPTNM');
	form.elements['daewoongKpiOeeDailyDetailListDTO.partnm'].value = getValueById(myGrid, selectedId,'PARTNM');
	form.elements['daewoongKpiOeeDailyDetailListDTO.eqpnm'].value = getValueById(myGrid, selectedId,'EQPNM');
	goCommonTabPage(form, '' , pageId);
}

/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('daewoongKpiOeeDailyDetailList');
	//console.log(myGrid.getColumnId(columnId).toUpperCase())
	goTabPage('daewoongKpiOeeDailyChart');
}

 /**
  * 엑셀 다운.
  */
  function goExcel()
  {
  	excelAction(myGrid);
  }
 
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/daewoongKpiOeeDailyList.do">
<html:hidden property="strutsAction"/>

<html:hidden property="daewoongKpiOeeDailyCommonDTO.filterSeparation"/>

<html:hidden property="daewoongKpiOeeDailyDetailListDTO.plantcd"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.deptcd"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.partcd"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.eqpcd"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.plantnm"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.deptnm"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.partnm"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.eqpnm"/>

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
					<label><bean:message key="LABEL.date"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="daewoongKpiOeeDailyCommonDTO.filterStartDate" tabindex="10" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="daewoongKpiOeeDailyCommonDTO.filterEndDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 조회구분  -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.separation"/></label>
					<div class="input_box">
						<html:text property="daewoongKpiOeeDailyCommonDTO.filterSeparationDesc" tabindex="30"/>
						<p class="open_spop"><a><span>조회</span></a></p>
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
		<div class="article_box" id="listBox">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:270px; background-color:white;"></div>
			</div>
		</div>
	 </div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>