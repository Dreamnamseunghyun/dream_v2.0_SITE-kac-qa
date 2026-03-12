<%--===========================================================================
항공안전무선시설
author  kim21017
version $Id: workMngErList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.mng.action.WorkMngErListAction" %>
<%@ page import="dream.work.mng.action.WorkMngErDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 항공안전무선시설 -->
<title><bean:message key='TAB.workMngErList'/></title>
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
		goTabPage("workMngErDetail");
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
	if (workMngErListForm.elements['workMngCommonDTO.mnginslstId'].value == '') return;
	var form = document.workMngErListForm;	
	form.strutsAction.value = '<%=WorkMngErListAction.FIELD_LIST_FIND %>';
	
	var url = contextPath + "/workMngErList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workMngErListForm), "MNGINSERID");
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
	var form = document.workMngErListForm;
	form.elements['workMngErListDTO.mnginserId'].value = getValueById(myGrid, selectedId,'MNGINSERID');
	goCommonTabPage(form, <%= WorkMngErDetailAction.FIELD_DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_mnginserId)
{
	workMngErListForm.elements['workMngErListDTO.mnginserId'].value = _mnginserId;
	findGridList('ReloadRow');
	workMngErListForm.elements['workMngErListDTO.mnginserId'].value = "";
}

/**
 * 상세열기
 */
function goOpen(){
	goTabPage('workMngErDetail');
}

function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
 	if(selectedId == null) return;

 	var form = document.workMngErListForm;	
	form.strutsAction.value = '<%=WorkMngErDetailAction.FIELD_DETAIL_INIT %>';
 	openQuickTabPage(FormQueryString(workMngErListForm), "workMngErDetail"); 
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
  	createValidationCheck(myGrid, "workMngErDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	workMngErListForm.elements['workMngErListDTO.mnginserId'].value = "";
	goCommonTabPage(workMngErListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'MNGINSERID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined") return;if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	workMngErListForm.strutsAction.value = '<%=WorkMngErListAction.FIELD_LIST_DELETE%>';
	var url = contextPath + "/workMngErList.do";
	
	$.post(url,FormQueryString(workMngErListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('workMngErDetail',this);
   	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workMngErList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workMngCommonDTO.mnginslstId"/><!-- Key -->
<html:hidden property="workMngErListDTO.mnginslstId"/><!-- Key -->
<html:hidden property="workMngErListDTO.mnginserId"/><!-- Key -->

<!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>