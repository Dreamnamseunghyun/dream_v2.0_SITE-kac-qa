<%--===========================================================================
수범사례
author  kim21017
version $Id: workMngBestList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.mng.action.WorkMngBestListAction" %>
<%@ page import="dream.work.mng.action.WorkMngBestDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 수범사례 -->
<title><bean:message key='TAB.workMngBestList'/></title>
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
		goTabPage("workMngBestDetail");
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
	if (workMngBestListForm.elements['workMngCommonDTO.mnginslstId'].value == '') return;
	var form = document.workMngBestListForm;	
	form.strutsAction.value = '<%=WorkMngBestListAction.FIELD_LIST_FIND %>';
	
	var url = contextPath + "/workMngBestList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workMngBestListForm), "MNGINSBESTID");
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
	var form = document.workMngBestListForm;
	form.elements['workMngBestListDTO.mnginsbestId'].value = getValueById(myGrid, selectedId,'MNGINSBESTID');
	goCommonTabPage(form, <%= WorkMngBestDetailAction.FIELD_DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_mnginsbestId)
{
	workMngBestListForm.elements['workMngBestListDTO.mnginsbestId'].value = _mnginsbestId;
	findGridList('ReloadRow');
	workMngBestListForm.elements['workMngBestListDTO.mnginsbestId'].value = "";
}

/**
 * 상세열기
 */
function goOpen(){
	goTabPage('workMngBestDetail');
}

function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
 	if(selectedId == null) return;

 	var form = document.workMngBestListForm;	
	form.strutsAction.value = '<%=WorkMngBestDetailAction.FIELD_DETAIL_INIT %>';
 	openQuickTabPage(FormQueryString(workMngBestListForm), "workMngBestDetail"); 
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
  	createValidationCheck(myGrid, "workMngBestDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	workMngBestListForm.elements['workMngBestListDTO.mnginsbestId'].value = "";
	goCommonTabPage(workMngBestListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'MNGINSBESTID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined") return;if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	workMngBestListForm.strutsAction.value = '<%=WorkMngBestListAction.FIELD_LIST_DELETE%>';
	var url = contextPath + "/workMngBestList.do";
	
	$.post(url,FormQueryString(workMngBestListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('workMngBestDetail',this);
   	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workMngBestList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workMngCommonDTO.mnginslstId"/><!-- Key -->
<html:hidden property="workMngBestListDTO.mnginslstId"/><!-- Key -->
<html:hidden property="workMngBestListDTO.mnginsbestId"/><!-- Key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>