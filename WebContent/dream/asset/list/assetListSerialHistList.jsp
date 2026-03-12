<%--===========================================================================
설비제원(스펙)
author  kim21017
version $Id: assetListSerialHistList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.asset.list.action.AssetListSerialHistListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 설비제원 -->
<title><bean:message key='TAB.assetListSerialHistList'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	initGrid();
}

function afterDisable()
{
	showBtn("open");
	showBtn("excel");
	showBtn("setting");
}

var myGrid;
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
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
	//id에 값이 없는경우 Grid 조회를 하지않기 위해 return 한다.
	if (assetListSerialHistListForm.elements['maEqMstrCommonDTO.equipId'].value == '') return;
	var form = document.assetListSerialHistListForm;	
	form.strutsAction.value = '<%=AssetListSerialHistListAction.ASSET_LIST_SERIAL_HIST_LIST_FIND %>';
	
	var url = contextPath + "/assetListSerialHistList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(assetListSerialHistListForm), "WOPARTSSERIALID");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_eqPmCycleId)
{
	assetListSerialHistListForm.elements['assetListSerialHistListDTO.eqPmCycleId'].value = _eqPmCycleId;
	findGridList('ReloadRow');
	assetListSerialHistListForm.elements['assetListSerialHistListDTO.eqPmCycleId'].value = "";
}

/**
 * 상세열기
 */
function goOpen(){}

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
<html:form action="/assetListSerialHistList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maEqMstrCommonDTO.equipId"/><!-- Key -->
<html:hidden property="maEqMstrCommonDTO.equipDesc"/>
<html:hidden property="maEqMstrCommonDTO.deptId" />
<html:hidden property="assetListSerialHistListDTO.eqPmCycleId"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>