<%--===========================================================================
설비효율(월별)
author  ghlee
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.daewoong.kpi.oee.monthly.action.DaewoongKpiOeeMonthlyListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 설비효율(월별) -->
<title><bean:message key='MENU.monthlyOEE'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	
	daewoongKpiOeeMonthlyListForm.elements['daewoongKpiOeeMonthlyCommonDTO.filterStartDate'].value = getYear()+"-"+(getMonth()<10?"0"+getMonth():getMonth());
	daewoongKpiOeeMonthlyListForm.elements['daewoongKpiOeeMonthlyCommonDTO.filterEndDate'].value   = getYear()+"-"+(getMonth()<10?"0"+getMonth():getMonth());
	
	daewoongKpiOeeMonthlyListForm.elements['daewoongKpiOeeMonthlyCommonDTO.filterSeparation'].value   = "L4";
	daewoongKpiOeeMonthlyListForm.elements['daewoongKpiOeeMonthlyCommonDTO.filterSeparationDesc'].value   = "<bean:message key='CODESET.POP_LTYPE.L4'/>";
	valSysDir('daewoongKpiOeeMonthlyCommonDTO.filterSeparation', 'daewoongKpiOeeMonthlyCommonDTO.filterSeparationDesc', 'POP_LTYPE', true);
	
	initGrid();
	
	acSysDesc("daewoongKpiOeeMonthlyCommonDTO.filterSeparationDesc","daewoongKpiOeeMonthlyCommonDTO.filterSeparation","POP_LTYPE",true);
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
	
	var form = document.daewoongKpiOeeMonthlyListForm;	
	form.strutsAction.value = '<%=DaewoongKpiOeeMonthlyListAction.OEE_MONTHLY_LIST_FIND %>';
	
	var url = contextPath + "/daewoongKpiOeeMonthlyList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(daewoongKpiOeeMonthlyListForm), "RESULTID");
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
	var form = document.daewoongKpiOeeMonthlyListForm;
	
	form.elements['daewoongKpiOeeMonthlyDetailListDTO.plantcd'].value = getValueById(myGrid, selectedId,'PLANTCD');
	form.elements['daewoongKpiOeeMonthlyDetailListDTO.deptcd'].value = getValueById(myGrid, selectedId,'DEPTCD');
	form.elements['daewoongKpiOeeMonthlyDetailListDTO.partcd'].value = getValueById(myGrid, selectedId,'PARTCD');
	form.elements['daewoongKpiOeeMonthlyDetailListDTO.eqpcd'].value = getValueById(myGrid, selectedId,'EQPCD');
	form.elements['daewoongKpiOeeMonthlyDetailListDTO.plantnm'].value = getValueById(myGrid, selectedId,'PLANTNM');
	form.elements['daewoongKpiOeeMonthlyDetailListDTO.deptnm'].value = getValueById(myGrid, selectedId,'DEPTNM');
	form.elements['daewoongKpiOeeMonthlyDetailListDTO.partnm'].value = getValueById(myGrid, selectedId,'PARTNM');
	form.elements['daewoongKpiOeeMonthlyDetailListDTO.eqpnm'].value = getValueById(myGrid, selectedId,'EQPNM');
	goCommonTabPage(form, '' , pageId);
}

/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('daewoongKpiOeeMonthlyDetailList');
	//console.log(myGrid.getColumnId(columnId).toUpperCase())
	goTabPage('daewoongKpiOeeMonthlyChart');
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
<html:form action="/daewoongKpiOeeMonthlyList.do">
<html:hidden property="strutsAction"/>

<html:hidden property="daewoongKpiOeeMonthlyCommonDTO.filterSeparation"/>

<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.plantcd"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.deptcd"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.partcd"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.eqpcd"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.plantnm"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.deptnm"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.partnm"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.eqpnm"/>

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
				<!-- 월 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.month"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="daewoongKpiOeeMonthlyCommonDTO.filterStartDate" tabindex="10" />
							<p class="open_mon_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="daewoongKpiOeeMonthlyCommonDTO.filterEndDate" tabindex="20" />
							<p class="open_mon_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 조회구분  -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.separation"/></label>
					<div class="input_box">
						<html:text property="daewoongKpiOeeMonthlyCommonDTO.filterSeparationDesc" tabindex="30"/>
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