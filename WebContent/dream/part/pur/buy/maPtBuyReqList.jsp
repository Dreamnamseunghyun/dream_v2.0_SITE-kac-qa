<%--===========================================================================
구매신청 item  목록
author  kim21017
version $Id: maPtBuyReqList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="common.tree.action.TreeAction" %>
<%@ page import="dream.part.pur.buy.action.MaPtBuyReqListAction" %>
<%@ page import="dream.part.pur.buy.action.MaPtBuyReqDetailAction" %>
<%@ page import="dream.part.pur.buy.action.MaPtBuyReqHdrDetailAction" %>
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
		goTabPage("maPtBuyReqDetail");
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id, callBack
}

function afterDisable()
{
	showBtn("open");
	showBtn("excel");
	showBtn("setting");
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
	if (maPtBuyReqListForm.elements['maPtBuyReqHdrCommonDTO.ptPrListId'].value == '') return;
	
	var form = document.maPtBuyReqListForm;	
	form.strutsAction.value = '<%=MaPtBuyReqListAction.BUY_ITEM_LIST_FIND%>'; 

	var url = contextPath + "/maPtBuyReqList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maPtBuyReqListForm), "PTPRITEMID");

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
	var form = document.maPtBuyReqListForm;
	form.elements['maPtBuyReqListDTO.ptPrItemId'].value = getValueById(myGrid, selectedId,'PTPRITEMID');
    
	goCommonTabPage(form, <%= MaPtBuyReqDetailAction.BUY_ITEM_DETAIL_INIT %>, "maPtBuyReqDetail");
	
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_ptPrItemId)
{
	maPtBuyReqListForm.elements['maPtBuyReqListDTO.ptPrItemId'].value = _ptPrItemId;
	findGridList('ReloadRow');
	maPtBuyReqListForm.elements['maPtBuyReqListDTO.ptPrItemId'].value = "";
}
/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('maPtBuyReqDetail');
}

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "maPtBuyReqDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	maPtBuyReqListForm.elements['maPtBuyReqListDTO.ptPrItemId'].value = "";
	goCommonTabPage(maPtBuyReqListForm, '', pageId);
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
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'PTPRLISTID', 'PTPRITEMID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	maPtBuyReqListForm.strutsAction.value = '<%=MaPtBuyReqListAction.BUY_ITEM_LIST_DELETE%>';
	var url = contextPath + "/maPtBuyReqList.do";
	
    $.post(url,FormQueryString(maPtBuyReqListForm)+delArray , function(_data){
    	afterDelete();
    });
 }

function afterDelete(){
	goClose('maPtBuyReqDetail');
	//goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maPtBuyReqList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maPtBuyReqHdrCommonDTO.ptPrListId"/><!-- Key -->
<html:hidden property="maPtBuyReqListDTO.ptPrItemId"/><!-- Detail Key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" >
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>