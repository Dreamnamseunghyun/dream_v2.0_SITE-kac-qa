<%--===========================================================================
교육훈련기록 자격
author  kim21017
version $Id: eduHistUsrcertList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.hist.action.EduHistUsrcertListAction" %>
<%@ page import="enhance.kac.edu.hist.action.EduHistUsrcertDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 교육훈련기록 자격 -->
<title><bean:message key='TAB.eduHistUsrcertList'/></title>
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
		goTabPage("eduHistUsrcertDetail");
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
	if (eduHistUsrcertListForm.elements['eduHistCommonDTO.empId'].value == '') return;
	
	var form = document.eduHistUsrcertListForm;	
	form.strutsAction.value = '<%=EduHistUsrcertListAction.EDU_HIST_USRCERT_LIST_FIND %>';
	
	var url = contextPath + "/eduHistUsrcertList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduHistUsrcertListForm), "EDUUSRCERTID");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_eduUsrcertId)
{
	eduHistUsrcertListForm.elements['eduHistUsrcertListDTO.eduUsrcertId'].value = _eduUsrcertId;
	findGridList('ReloadRow');
	eduHistUsrcertListForm.elements['eduHistUsrcertListDTO.eduUsrcertId'].value = "";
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
	var form = document.eduHistUsrcertListForm;
	 
	form.elements['eduHistUsrcertListDTO.eduUsrcertId'].value = getValueById(myGrid, selectedId,'EDUUSRCERTID');
	goCommonTabPage(form, <%= EduHistUsrcertDetailAction.EDU_HIST_USRCERT_DETAIL_INIT %>, pageId);
}

/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('eduHistUsrcertDetail');
}

function goExcel()
{
	excelAction(myGrid);
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/eduHistUsrcertList">
<html:hidden property="strutsAction"/>
<html:hidden property="eduHistCommonDTO.empId"/><!-- Key -->
<html:hidden property="eduHistUsrcertListDTO.eduUsrcertId"/><!-- Key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>