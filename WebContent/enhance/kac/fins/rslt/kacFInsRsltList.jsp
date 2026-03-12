<%--===========================================================================
비행검사결과 - 목록
author  gnhan
version $Id: kacFInsRsltList.jsp,v 1.1 2024/12/04 09:45:27 gnhan Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="enhance.kac.fins.rslt.action.KacFInsRsltListAction" %>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 비행검사결과 -->
<title><bean:message key='TAB.kacFInsRsltList'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;

function loadPage() 
{
	hideBtn("EDITCNCL");
	hideBtn("SAVE");
	initGrid();
}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox");}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(_sheetAction)
{
	var url = contextPath + "/kacFInsRsltList.do";
	kacFInsRsltListForm.elements['strutsAction'].value = '<%=KacFInsRsltListAction.LIST_FIND %>';
	doGridAction(_sheetAction, myGrid, "gridbox", url, FormQueryString(kacFInsRsltListForm), "FLYINSHDRID");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_flyinshdrId)
{
	kacFInsRsltListForm.elements['kacFInsRsltListDTO.flyinshdrId'].value = _flyinshdrId;
	findGridList('ReloadRow');
	kacFInsRsltListForm.elements['kacFInsRsltListDTO.flyinshdrId'].value = "";
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
    findGridList('Search');
}

/* Edit 기능 추가 */
/**
 * Make Editable Mode
 */
function goEdit()
{
	editRow(myGrid);
	
    //set for update mark.
    setForUpdate();
    
    showBtn("EDITCNCL");
    showBtn("SAVE");
    hideBtn("EDIT");
    
    //Set Grid as updatable
   	var url = contextPath + "/kacFInsRsltList.do";
	var stAct = "<%=KacFInsRsltListAction.LIST_SAVE %>";

	//URL, StrutsAction, Grid Obj, Call Back Function, Validation Rule (not_empty)
	proGrid = setGridUpdate(url, stAct, myGrid, "afterSave");

	//change column type (acedp (Auto complete, LOV), aced(Auto complete only), ednum(Auto complete and number only))
	setColumnType(myGrid,"TX1","ednum"); //EDIT,NUMBER
	setColumnType(myGrid,"TX2","ednum"); //EDIT,NUMBER
}

/**
 * 수정모드 취소 
 */
function goEditcncl()
{
	hideBtn("SAVE");
	
	editcnclRow(myGrid);
	
	afterSave();
}

function goSave()
{
	//Send All Data ONce
	proGrid.sendData();
	
}

function afterSave()
{
	hideBtn("EDITCNCL");
	showBtn("EDIT");
    
	afterEditRow(myGrid);
	
	goSearch();
	
	//Clear Update Mark for this page 
	clearUpdate(currentPageId);
	
	//Make Page as Normal
	setForNormal();
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/kacFInsRsltList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="kacFInsRsltListDTO.flyinshdrId"/>
<html:hidden property="kacFInsRsltCommonDTO.flyinshdrId"/>

		<div class="article_box" id="listBox">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:270px; background-color:white;"></div>
			</div>
		</div>
		
</html:form> 
</body>
</html>