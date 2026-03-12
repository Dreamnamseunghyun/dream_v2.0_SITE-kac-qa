<%--===========================================================================
설비효율 상세(일별)
author  ghlee
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.daewoong.kpi.oee.daily.action.DaewoongKpiOeeDailyDetailListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 설비효율 상세(일별) -->
<title><bean:message key='MENU.dailyOEE'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	var plantnm = $("input[name='daewoongKpiOeeDailyDetailListDTO.plantnm']").val();
	var deptnm = $("input[name='daewoongKpiOeeDailyDetailListDTO.deptnm']").val();
	var partnm = $("input[name='daewoongKpiOeeDailyDetailListDTO.partnm']").val();
	var eqpnm = $("input[name='daewoongKpiOeeDailyDetailListDTO.eqpnm']").val();
	if(eqpnm == "") {
		if(partnm == "") {
			if(deptnm == "") {
				setTitle("daewoongKpiOeeDailyDetailListDTO.plantnm");
			}
			else {
				setTitle("daewoongKpiOeeDailyDetailListDTO.deptnm");
			}
		}
		else {
			setTitle("daewoongKpiOeeDailyDetailListDTO.partnm");
		}
	}
	else {
		setTitle("daewoongKpiOeeDailyDetailListDTO.eqpnm");
	}
	
	initGrid();
}

var myGrid;
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox","goSearch"); // grid, grid id, callBack
}


function goSearch()
{
	findGridList('Search');   
}

function findGridList(gridAction)
{
	
	var form = document.daewoongKpiOeeDailyDetailListForm;	
	form.strutsAction.value = '<%=DaewoongKpiOeeDailyDetailListAction.OEE_DAILY_DETAIL_LIST_FIND %>';

    var url = contextPath + "/daewoongKpiOeeDailyDetailList.do";
    
    doGridAction(gridAction, myGrid, "gridbox", url, FormQueryString(daewoongKpiOeeDailyDetailListForm),"RESULTID");
}

/**
 * 엑셀 다운.
 */
function goExcel()
{
	excelAction(myGrid);
}
 
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/daewoongKpiOeeDailyDetailList.do">
<html:hidden property="strutsAction"/>

<html:hidden property="daewoongKpiOeeDailyCommonDTO.filterStartDate"/>
<html:hidden property="daewoongKpiOeeDailyCommonDTO.filterEndDate"/>

<html:hidden property="daewoongKpiOeeDailyDetailListDTO.plantnm"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.deptnm"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.partnm"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.eqpnm"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.plantcd"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.deptcd"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.partcd"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.eqpcd"/>

		<div class="article_box" id="listBox">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:270px; background-color:white;"></div>
			</div>
		</div>
		
</html:form> 
</body>
</html>