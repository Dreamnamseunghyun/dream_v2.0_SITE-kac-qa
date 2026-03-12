<%--===========================================================================
작업결과(고장작업-교체) 투입자재
author  kim21017
version $Id: maWoResultBmRplPartList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.list.action.MaWoResultPartListAction" %>
<%@ page import="dream.work.list.action.MaWoResultPartDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 투입자재 -->
<title><bean:message key='TAB.maWoResultPartList'/></title>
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
		goTabPage("maWoResultBmRplPartDetail");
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
	if (maWoResultPartListForm.elements['maWoResultMstrCommonDTO.wkOrId'].value == '') return;
	
	var form = document.maWoResultPartListForm;	
	form.strutsAction.value = '<%=MaWoResultPartListAction.WO_RESULT_PART_LIST_FIND %>';
	
	var url = contextPath + "/maWoResultPartList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maWoResultPartListForm), "WOPARTID");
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
	var form = document.maWoResultPartListForm;
	 
	form.elements['maWoResultPartListDTO.woPartId'].value = getValueById(myGrid, selectedId,'WOPARTID');
	goCommonTabPage(form, <%= MaWoResultPartDetailAction.WO_RESULT_PART_DETAIL_INIT %>, pageId);
	
	form.elements['maWoResultPartListDTO.woPartId'].value = "";
}


/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('maWoResultBmRplPartDetail');
}

function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
 	if(selectedId == null) return;

 	openQuickTabPage(FormQueryString(maWoResultPartListForm), 'maWoResultBmRplPartDetail'); 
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
  	createValidationCheck(myGrid, "maWoResultBmRplPartDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	maWoResultPartListForm.elements['maWoResultPartListDTO.woPartId'].value = "";
	goCommonTabPage(maWoResultPartListForm, '', pageId);
 }

 /** 
  * 수정된 그리드 1건을 다시 조회한다.
  */
 function findGridRow(_woPartId)
 {
	maWoResultPartListForm.elements['maWoResultPartListDTO.woPartId'].value = _woPartId;
 	findGridList('ReloadRow');
 	maWoResultPartListForm.elements['maWoResultPartListDTO.woPartId'].value = "";
 }
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'WOPARTID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	maWoResultPartListForm.strutsAction.value = '<%=MaWoResultPartListAction.WO_RESULT_PART_LIST_DELETE%>';
	var url = contextPath + "/maWoResultPartList.do";
	
	$.post(url,FormQueryString(maWoResultPartListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('maWoResultBmRplPartDetail',this);
	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
   
/**
 * 긴급출고자재 선택
 */
function goUseparts()
{
 	var param = "popupWidth=980&lovEmgPartListDTO.wkorId="+maWoResultPartListForm.elements['maWoResultMstrCommonDTO.wkOrId'].value; 
 	
    openLayerPopup("lovEmgPartList", param);
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maWoResultPartList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maWoResultMstrCommonDTO.wkOrId"/><!-- Key -->
<html:hidden property="maWoResultPartListDTO.woPartId"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>