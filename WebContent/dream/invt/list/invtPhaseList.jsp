<%--===========================================================================
응답 목록
author  kim21017
version $Id: invtPhaseList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="common.tree.action.TreeAction" %>
<%@ page import="dream.invt.list.action.InvtPhaseListAction" %>
<%@ page import="dream.invt.list.action.InvtDetailAction" %>
<%@ page import="dream.invt.list.action.InvtPhaseDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<title><bean:message key='LABEL.questionPoint'/></title>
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
		goTabPage("invtPhaseDetail");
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
	if (invtPhaseListForm.elements['invtCommonDTO.invtlistId'].value == '') return;
	
	var form = document.invtPhaseListForm;	
	form.strutsAction.value = '<%=InvtPhaseListAction.INVT_PHASE_LIST_FIND%>'; 

	var url = contextPath + "/invtPhaseList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(invtPhaseListForm), "invtphaseId");

}
var idAry;
function afterSearch()
{
	
	/* var idArray = new Array();
	for(var i = 0 ; myGrid.getRowsNum() > i; i++)
	{
		var rowId= myGrid.getRowId(i);
		myGrid.setCellTextStyle(rowId,getCoumnIdx(myGrid, "colorDisplay"),"background-color:"+getValueById(myGrid, rowId, "critycolor"));
		idArray.push(getValueById(myGrid, rowId,'crityvalueId'));
	}
	
	idAry = idArray; */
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
	var form = document.invtPhaseListForm;
	form.elements['invtCommonDTO.invtphaseId'].value = getValueById(myGrid, selectedId,'invtphaseId');
    
	goCommonTabPage(form, <%= InvtPhaseDetailAction.INVT_PHASE_DETAIL_INIT %>, pageId);
	
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_answerId)
{
	invtPhaseListForm.elements['invtCommonDTO.invtphaseId'].value = _answerId;
	findGridList('ReloadRow');
	invtPhaseListForm.elements['invtCommonDTO.invtphaseId'].value = "";
}
/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('invtPhaseDetail');
}

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "invtPhaseDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	invtPhaseListForm.elements['invtCommonDTO.invtphaseId'].value = "";
	goCommonTabPage(invtPhaseListForm, '', pageId);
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
	var delArray = getDeletRows(myGrid, 'ISDELCHECK','rcmcrityId'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	invtPhaseListForm.strutsAction.value = '<%=InvtPhaseListAction.INVT_PHASE_LIST_DELETE%>';
	var url = contextPath + "/invtPhaseList.do";
	
    $.post(url,FormQueryString(invtPhaseListForm)+delArray , function(_data){
    	afterDelete();
    });
 }

function afterDelete(){
	goClose('invtPhaseDetail', this);
	//goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}


//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/invtPhaseList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="invtCommonDTO.invtlistId"/><!-- Key -->
<html:hidden property="invtCommonDTO.invtphaseId"/>

    <!-- searchbox 박스 Line -->

    <div class="article_box" >
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>