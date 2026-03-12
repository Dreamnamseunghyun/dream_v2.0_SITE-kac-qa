<%--===========================================================================
일정
author  kim21017
version $Id: invtSchedList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.invt.list.action.InvtSchedListAction" %>
<%@ page import="dream.invt.list.action.InvtSchedDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 일정 -->
<title><bean:message key='TAB.invtSchedList'/></title>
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
		goTabPage("invtSchedDetail");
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
	if (invtSchedListForm.elements['invtCommonDTO.invtlistId'].value == '') return;
	var form = document.invtSchedListForm;	
	form.strutsAction.value = '<%=InvtSchedListAction.INVTSCHED_LIST_FIND %>';
	
	var url = contextPath + "/invtSchedList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(invtSchedListForm), "invtschedId");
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
	var form = document.invtSchedListForm;
	form.elements['invtSchedListDTO.invtschedId'].value = getValueById(myGrid, selectedId,'invtschedId');
	goCommonTabPage(form, <%= InvtSchedDetailAction.INVTSCHED_DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_invtschedId)
{
	invtSchedListForm.elements['invtSchedListDTO.invtschedId'].value = _invtschedId;
	findGridList('ReloadRow');
	invtSchedListForm.elements['invtSchedListDTO.invtschedId'].value = "";
}

/**
 * 상세열기
 */
function goOpen(){
	goTabPage('invtSchedDetail');
}

function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
 	if(selectedId == null) return;

 	var form = document.invtSchedListForm;	
	form.strutsAction.value = '<%=InvtSchedDetailAction.INVTSCHED_DETAIL_INIT %>';
 	openQuickTabPage(FormQueryString(invtSchedListForm), "invtSchedDetail"); 
}

 /**
  * 엑셀 다운.
  */
  function goExcel()
  {
  	excelAction(myGrid);
  }
 
  /**
   * 생성
   */
 function goCreate()
 {
  	createValidationCheck(myGrid, "invtSchedDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	invtSchedListForm.elements['invtSchedListDTO.invtschedId'].value = "";
	goCommonTabPage(invtSchedListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'invtschedId'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined") return;if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	invtSchedListForm.strutsAction.value = '<%=InvtSchedListAction.INVTSCHED_LIST_DELETE%>';
	var url = contextPath + "/invtSchedList.do";
	
	$.post(url,FormQueryString(invtSchedListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('invtSchedDetail',this);
   	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/invtSchedList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="invtCommonDTO.invtlistId"/><!-- Key -->

<html:hidden property="invtSchedListDTO.invtschedId"/><!-- Key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>