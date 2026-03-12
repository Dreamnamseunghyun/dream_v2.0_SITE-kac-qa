<%--===========================================================================
자격 발급이력 목록
author  kim21017
version $Id: eduHistUsrcertHistList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="common.tree.action.TreeAction" %>
<%@ page import="enhance.kac.edu.hist.action.EduHistUsrcertHistListAction" %>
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
	if (eduHistUsrcertHistListForm.elements['eduHistUsrcertDetailDTO.eduUsrcertId'].value == '') return;
	else eduHistUsrcertHistListForm.elements['eduHistUsrcertHistListDTO.eduUsrcertId'].value = eduHistUsrcertHistListForm.elements['eduHistUsrcertDetailDTO.eduUsrcertId'].value;
	
	var form = document.eduHistUsrcertHistListForm;
	form.strutsAction.value = '<%=EduHistUsrcertHistListAction.EDU_HIST_CERT_HIST_LIST_FIND%>'; 

	var url = contextPath + "/eduHistUsrcertHistList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(form), "EDUUSRCERTHISTID");

}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_eduUsrcertHistId)
{
	eduHistUsrcertHistListForm.elements['eduHistUsrcertHistListDTO.eduUsrcertHistId'].value = _eduUsrcertHistId;
	findGridList('ReloadRow');
	eduHistUsrcertHistListForm.elements['eduHistUsrcertHistListDTO.eduUsrcertHistId'].value = "";
}

/**
 * Excel Export
 */
function goExcel()
{
    excelAction(myGrid);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/eduHistUsrcertHistList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduHistCommonDTO.empId"/><!-- Key -->
<html:hidden property="eduHistUsrcertDetailDTO.eduUsrcertId"/><!-- Key -->
<html:hidden property="eduHistUsrcertHistListDTO.eduUsrcertId"/><!-- Key -->
<html:hidden property="eduHistUsrcertHistListDTO.eduUsrcertHistId"/><!-- Key -->

    <!-- searchbox 박스 Line -->
    <div class="article_box" >
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>