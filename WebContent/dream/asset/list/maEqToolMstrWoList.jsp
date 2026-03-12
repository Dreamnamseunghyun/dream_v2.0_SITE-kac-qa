<%--===========================================================================
측정기기이력 목록
author  euna0207
version $Id: maEqToolMstrWoList.jsp,v 1.1 2015/12/03 01:45:27 euna0207 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.asset.list.action.MaEqToolMstrWoListAction" %>
<%@ page import="dream.asset.list.action.MaEqToolMstrWoDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 측정기기이력 -->
<title><bean:message key='TAB.MAEQTOOLMSTRWO'/></title>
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
		goTabPage("maEqToolMstrWoDetail");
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
	if (maEqToolMstrWoListForm.elements['maEqMstrCommonDTO.equipId'].value == '') return;
	var form = document.maEqToolMstrWoListForm;	
	form.strutsAction.value = '<%=MaEqToolMstrWoListAction.EQ_MSTR_WO_LIST_FIND %>';
	
	var url = contextPath + "/maEqToolMstrWoList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maEqToolMstrWoListForm), "eqToolWoHistId");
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
	var form = document.maEqToolMstrWoListForm;
	 
	form.elements['maEqToolMstrWoListDTO.eqToolWoHistId'].value = getValueById(myGrid, selectedId,'eqToolWoHistId');
	goCommonTabPage(form, <%= MaEqToolMstrWoDetailAction.EQ_MSTR_WO_DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_eqToolWoHistId)
{
	maEqToolMstrWoListForm.elements['maEqToolMstrWoListDTO.eqToolWoHistId'].value = _eqToolWoHistId;
	findGridList('ReloadRow');
	maEqToolMstrWoListForm.elements['maEqToolMstrWoListDTO.eqToolWoHistId'].value = "";
}

/**
 * 상세열기
 */
function goOpen(){
	goTabPage('maEqToolMstrWoDetail');
}

function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
 	if(selectedId == null) return;

 	var form = document.maEqToolMstrWoListForm;	
	form.strutsAction.value = '<%=MaEqToolMstrWoDetailAction.EQ_MSTR_WO_DETAIL_INIT %>';
 	openQuickTabPage(FormQueryString(maEqToolMstrWoListForm), "maEqToolMstrWoDetail"); 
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
  	createValidationCheck(myGrid, "maEqToolMstrWoDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	maEqToolMstrWoListForm.elements['maEqToolMstrWoListDTO.eqToolWoHistId'].value = "";
	goCommonTabPage(maEqToolMstrWoListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'eqToolWoHistId'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined") return;if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	maEqToolMstrWoListForm.strutsAction.value = '<%=MaEqToolMstrWoListAction.EQ_MSTR_WO_LIST_DELETE%>';
	var url = contextPath + "/maEqToolMstrWoList.do";
	
	$.post(url,FormQueryString(maEqToolMstrWoListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('maEqToolMstrWoDetail',this);
   	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maEqToolMstrWoList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maEqMstrCommonDTO.equipId"/>
<html:hidden property="maEqToolMstrWoListDTO.equipId"/>
<html:hidden property="maEqToolMstrWoListDTO.eqToolWoHistId"/><!-- key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>