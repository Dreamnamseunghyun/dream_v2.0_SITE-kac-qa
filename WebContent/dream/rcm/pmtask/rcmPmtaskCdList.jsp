<%--===========================================================================
고장모드 목록
author  kim21017
version $Id: rcmFmeaCdList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="common.tree.action.TreeAction" %>
<%@ page import="dream.rcm.fmea.action.RcmFmeaCdListAction" %>
<%@ page import="dream.rcm.fmea.action.RcmFmeaDetailAction" %>
<%@ page import="dream.rcm.fmea.action.RcmFmeaCdDetailAction" %>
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
		goTabPage("rcmPmtaskCdDetail");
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
	if (rcmFmeaCdListForm.elements['rcmFmeaCommonDTO.rcmfmeaId'].value == '') return;
	
	var form = document.rcmFmeaCdListForm;	
	form.strutsAction.value = '<%=RcmFmeaCdListAction.FMEA_CD_LIST_FIND%>'; 

	var url = contextPath + "/rcmPmtaskCdList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(rcmFmeaCdListForm), "RCMFMEACDID");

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
	var form = document.rcmFmeaCdListForm;
	form.elements['rcmFmeaCdListDTO.rcmfmeaCdId'].value = getValueById(myGrid, selectedId,'RCMFMEACDID');
    
	goCommonTabPage(form, <%= RcmFmeaCdDetailAction.RCM_FMEA_CD_DETAIL_INIT %>, pageId);
	
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_answerId)
{
	rcmFmeaCdListForm.elements['rcmFmeaCdListDTO.rcmfmeaCdId'].value = _answerId;
	findGridList('ReloadRow');
	rcmFmeaCdListForm.elements['rcmFmeaCdListDTO.rcmfmeaCdId'].value = "";
}
/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('rcmPmtaskCdDetail');
}

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "rcmPmtaskCdDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	rcmFmeaCdListForm.elements['rcmFmeaCdListDTO.rcmfmeaCdId'].value = "";
	goCommonTabPage(rcmFmeaCdListForm, '', pageId);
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
	var delArray = getDeletRows(myGrid, 'ISDELCHECK','RCMFMEACDID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	rcmFmeaCdListForm.strutsAction.value = '<%=RcmFmeaCdListAction.FMEA_CD_LIST_DELETE%>';
	var url = contextPath + "/rcmPmtaskCdList.do";
	
    $.post(url,FormQueryString(rcmFmeaCdListForm)+delArray , function(_data){
    	afterDelete();
    });
 }

function afterDelete(){
	goClose('rcmPmtaskCdDetail', this);
	//goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/rcmPmtaskCdList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="rcmFmeaCommonDTO.rcmfmeaId"/><!-- Key -->
<html:hidden property="rcmFmeaCommonDTO.rcmlistId"/>
<html:hidden property="rcmFmeaCdListDTO.rcmfmeaCdId"/><!-- Detail Key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" >
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>