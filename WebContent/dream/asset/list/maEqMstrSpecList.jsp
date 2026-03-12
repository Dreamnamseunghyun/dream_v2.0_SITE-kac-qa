<%--===========================================================================
설비제원(스펙)
author  kim21017
version $Id: maEqMstrSpecList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.asset.list.action.MaEqMstrSpecListAction" %>
<%@ page import="dream.asset.list.action.MaEqMstrSpecDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 설비제원 -->
<title><bean:message key='TAB.maEqMstrSpecList'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	initGrid();
	
	showBtn("open");
	showBtn("excel");
	showBtn("setting");
}

function afterDisable()
{
// 	showBtn("open");
// 	showBtn("excel");
// 	showBtn("setting");
}

var myGrid;
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goTabPage("maEqMstrSpecDetail");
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
	if (maEqMstrSpecListForm.elements['maEqMstrCommonDTO.equipId'].value == '') return;
	var form = document.maEqMstrSpecListForm;	
	form.strutsAction.value = '<%=MaEqMstrSpecListAction.EQ_MSTR_SPEC_LIST_FIND %>';
	
	var url = contextPath + "/maEqMstrSpecList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maEqMstrSpecListForm), "EQSPECID");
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
	var form = document.maEqMstrSpecListForm;
	 
	form.elements['maEqMstrSpecListDTO.eqSpecId'].value = getValueById(myGrid, selectedId,'EQSPECID');
	goCommonTabPage(form, <%= MaEqMstrSpecDetailAction.EQ_MSTR_SPEC_DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_eqSpecId)
{
	maEqMstrSpecListForm.elements['maEqMstrSpecListDTO.eqSpecId'].value = _eqSpecId;
	findGridList('ReloadRow');
	maEqMstrSpecListForm.elements['maEqMstrSpecListDTO.eqSpecId'].value = "";
}

/**
 * 상세열기
 */
function goOpen(){
	goTabPage('maEqMstrSpecDetail');
}

function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
 	if(selectedId == null) return;

 	var form = document.maEqMstrSpecListForm;	
	form.strutsAction.value = '<%=MaEqMstrSpecDetailAction.EQ_MSTR_SPEC_DETAIL_INIT %>';
 	openQuickTabPage(FormQueryString(maEqMstrSpecListForm), "maEqMstrSpecDetail"); 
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
  	createValidationCheck(myGrid, "maEqMstrSpecDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	maEqMstrSpecListForm.elements['maEqMstrSpecListDTO.eqSpecId'].value = "";
	goCommonTabPage(maEqMstrSpecListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'EQSPECID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined") return;if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	maEqMstrSpecListForm.strutsAction.value = '<%=MaEqMstrSpecListAction.EQ_MSTR_SPEC_LIST_DELETE%>';
	var url = contextPath + "/maEqMstrSpecList.do";
	
	$.post(url,FormQueryString(maEqMstrSpecListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('maEqMstrSpecDetail',this);
   	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maEqMstrSpecList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maEqMstrCommonDTO.equipId"/><!-- Key -->
<html:hidden property="maEqMstrSpecListDTO.eqSpecId"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>