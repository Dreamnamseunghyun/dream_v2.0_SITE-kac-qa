<%--===========================================================================
비행검사 item  목록
author  kim21017
version $Id: workFinsExList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="common.tree.action.TreeAction" %>
<%@ page import="enhance.kac.fins.action.WorkFinsExListAction" %>
<%@ page import="enhance.kac.fins.action.WorkFinsExDetailAction" %>
<%@ page import="enhance.kac.fins.action.WorkFinsDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<title><bean:message key='LABEL.buyReq'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	initGrid();
}

var myGrid;
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goTabPage("workFinsExDetail");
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

/**
 * gird find
 */
function findGridList(sheetAction)
{
	if (workFinsExListForm.elements['workFinsCommonDTO.finslstId'].value == '') return;
	
	var form = document.workFinsExListForm;	
	form.strutsAction.value = '<%=WorkFinsExListAction.BUY_ITEM_LIST_FIND%>'; 

	var url = contextPath + "/workFinsExList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workFinsExListForm), "FINSEXERID");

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
	var form = document.workFinsExListForm;
	form.elements['workFinsExListDTO.finsExId'].value = getValueById(myGrid, selectedId,'FINSEXERID');
    
	goCommonTabPage(form, <%= WorkFinsExDetailAction.BUY_ITEM_DETAIL_INIT %>, "workFinsExDetail");
	
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_finsExId)
{
	workFinsExListForm.elements['workFinsExListDTO.finsExId'].value = _finsExId;
	findGridList('ReloadRow');
	workFinsExListForm.elements['workFinsExListDTO.finsExId'].value = "";
}
/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('workFinsExDetail');
}

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "workFinsExDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	workFinsExListForm.elements['workFinsExListDTO.finsExId'].value = "";
	goCommonTabPage(workFinsExListForm, '', pageId);
}
 

/**
 * Excel Export
 */
function goExcel()
{
    excelAction(myGrid);
}


/**
 * 삭제
 */
 function goDelete()
 {
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'FINSEXERID', 'FINSLSTID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	workFinsExListForm.strutsAction.value = '<%=WorkFinsExListAction.BUY_ITEM_LIST_DELETE%>';
	var url = contextPath + "/workFinsExList.do";
	
    $.post(url,FormQueryString(workFinsExListForm)+delArray , function(_data){
    	afterDelete();
    });
 }

function afterDelete(){
	goClose('workFinsExDetail');
	//goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workFinsExList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workFinsCommonDTO.finslstId"/><!-- Key -->
<html:hidden property="workFinsCommonDTO.eqlocId"/><!-- Key -->
<html:hidden property="workFinsExListDTO.finsExId"/><!-- Detail Key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" >
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>