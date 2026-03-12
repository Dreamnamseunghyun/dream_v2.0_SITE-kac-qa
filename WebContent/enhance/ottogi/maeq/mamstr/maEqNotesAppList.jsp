<%--===========================================================================
설비기안
author  kim21017
version $Id: maEqNotesAppList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.ottogi.maeq.mamstr.action.MaEqNotesAppListAction" %>
<%@ page import="enhance.ottogi.maeq.mamstr.action.MaEqNotesAppDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 설비기안 -->
<title><bean:message key='TAB.maEqNotesAppList'/></title>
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
		goTabPage("maEqNotesAppDetail");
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
	if (maEqNotesAppListForm.elements['maEqMstrCommonDTO.equipId'].value == '') return;
	
	var form = document.maEqNotesAppListForm;	
	form.strutsAction.value = '<%=MaEqNotesAppListAction.EQ_MSTR_APP_LIST_FIND %>';
	
	var url = contextPath + "/maEqNotesAppList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maEqNotesAppListForm), "EQAPPLISTID");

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
	var form = document.maEqNotesAppListForm;
	 
	form.elements['maEqNotesAppListDTO.eqAppListId'].value = getValueById(myGrid, selectedId,'EQAPPLISTID');
	goCommonTabPage(form, <%= MaEqNotesAppDetailAction.EQ_MSTR_APP_DETAIL_INIT %>, pageId);
}


/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('maEqNotesAppDetail');
}

 /**
  * 엑셀 다운.
  */
  function goExcel()
  {
  	excelAction(myGrid);
  }
 
  /** 
   * 수정된 그리드 1건을 다시 조회한다.
   */
  function findGridRow(_eqAppListId)
  {
	maEqNotesAppListForm.elements['maEqNotesAppListDTO.eqAppListId'].value = _eqAppListId;
  	findGridList('ReloadRow');
  	maEqNotesAppListForm.elements['maEqNotesAppListDTO.eqAppListId'].value= "";
  }
 
  /**
   * 생성
   */
 function goCreate()
 {
  	createValidationCheck(myGrid, "maEqNotesAppDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	maEqNotesAppListForm.elements['maEqNotesAppListDTO.eqAppListId'].value = "";
	goCommonTabPage(maEqNotesAppListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'EQAPPLISTID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	maEqNotesAppListForm.strutsAction.value = '<%=MaEqNotesAppListAction.EQ_MSTR_APP_LIST_DELETE%>';
	var url = contextPath + "/maEqNotesAppList.do";
	
	$.post(url,FormQueryString(maEqNotesAppListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('maEqNotesAppDetail',this);
   	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maEqNotesAppList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maEqMstrCommonDTO.equipId"/><!-- Key -->
<html:hidden property="maEqNotesAppListDTO.eqAppListId"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>