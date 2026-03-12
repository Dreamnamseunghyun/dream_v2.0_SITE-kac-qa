<%--===========================================================================
교육훈련기록 교육
author  kim21017
version $Id: eduHistUsrplanList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.hist.action.EduHistUsrplanListAction" %>
<%@ page import="enhance.kac.edu.hist.action.EduHistUsrplanDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 교육훈련기록 교육 -->
<title><bean:message key='TAB.eduHistUsrplanList'/></title>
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
		goTabPage("eduHistUsrplanDetail");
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
	if (eduHistUsrplanListForm.elements['eduHistCommonDTO.empId'].value == '') return;
	
	var form = document.eduHistUsrplanListForm;	
	form.strutsAction.value = '<%=EduHistUsrplanListAction.EDU_HIST_USRPLAN_LIST_FIND %>';
	
	var url = contextPath + "/eduHistUsrplanList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduHistUsrplanListForm), "EDUUSRPLANID");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_eduUsrplanId)
{
	eduHistUsrplanListForm.elements['eduHistUsrplanListDTO.eduUsrplanId'].value = _eduUsrplanId;
	findGridList('ReloadRow');
	eduHistUsrplanListForm.elements['eduHistUsrplanListDTO.eduUsrplanId'].value = "";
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
	var form = document.eduHistUsrplanListForm;
	 
	form.elements['eduHistUsrplanListDTO.eduUsrplanId'].value = getValueById(myGrid, selectedId,'EDUUSRPLANID');
	goCommonTabPage(form, <%= EduHistUsrplanDetailAction.EDU_HIST_USRPLAN_DETAIL_INIT %>, pageId);
}


/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('eduHistUsrplanDetail');
}

function goExcel()
{
	excelAction(myGrid);
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/eduHistUsrplanList">
<html:hidden property="strutsAction"/>
<html:hidden property="eduHistCommonDTO.empId"/><!-- Key -->
<html:hidden property="eduHistUsrplanListDTO.eduUsrplanId"/><!-- Key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>