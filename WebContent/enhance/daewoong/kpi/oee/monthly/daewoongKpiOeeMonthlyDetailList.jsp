<%--===========================================================================
설비효율 상세(월별)
author  ghlee
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.daewoong.kpi.oee.monthly.action.DaewoongKpiOeeMonthlyDetailListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 설비효율 상세(월별) -->
<title><bean:message key='MENU.monthlyOEE'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	var plantnm = $("input[name='daewoongKpiOeeMonthlyDetailListDTO.plantnm']").val();
	var deptnm = $("input[name='daewoongKpiOeeMonthlyDetailListDTO.deptnm']").val();
	var partnm = $("input[name='daewoongKpiOeeMonthlyDetailListDTO.partnm']").val();
	var eqpnm = $("input[name='daewoongKpiOeeMonthlyDetailListDTO.eqpnm']").val();
	if(eqpnm == "") {
		if(partnm == "") {
			if(deptnm == "") {
				setTitle("daewoongKpiOeeMonthlyDetailListDTO.plantnm");
			}
			else {
				setTitle("daewoongKpiOeeMonthlyDetailListDTO.deptnm");
			}
		}
		else {
			setTitle("daewoongKpiOeeMonthlyDetailListDTO.partnm");
		}
	}
	else {
		setTitle("daewoongKpiOeeMonthlyDetailListDTO.eqpnm");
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
	
	var form = document.daewoongKpiOeeMonthlyDetailListForm;	
	form.strutsAction.value = '<%=DaewoongKpiOeeMonthlyDetailListAction.OEE_MONTHLY_DETAIL_LIST_FIND %>';

    var url = contextPath + "/daewoongKpiOeeMonthlyDetailList.do";
    
    doGridAction(gridAction, myGrid, "gridbox", url, FormQueryString(daewoongKpiOeeMonthlyDetailListForm),"RESULTID");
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
<html:form action="/daewoongKpiOeeMonthlyDetailList.do">
<html:hidden property="strutsAction"/>

<html:hidden property="daewoongKpiOeeMonthlyCommonDTO.filterStartDate"/>
<html:hidden property="daewoongKpiOeeMonthlyCommonDTO.filterEndDate"/>

<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.plantnm"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.deptnm"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.partnm"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.eqpnm"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.plantcd"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.deptcd"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.partcd"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.eqpcd"/>


		<div class="article_box" id="listBox">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:270px; background-color:white;"></div>
			</div>
		</div>
		
</html:form> 
</body>
</html>