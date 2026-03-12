<%--===========================================================================
라디오-점검일자
author  kim21017
version $Id: radioIntrInsList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.radio.intr.ins.action.RadioIntrInsListAction" %>
<%@ page import="dream.radio.intr.ins.action.RadioIntrInsDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 라디오-점검일자 -->
<title><bean:message key='LABEL.inspectDate'/></title>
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
		goTabPage("radioIntrInsDetail");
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
	if (radioIntrInsListForm.elements['radioIntrCommonDTO.radiointrmngId'].value == '') return;
	var form = document.radioIntrInsListForm;	
	form.strutsAction.value = '<%=RadioIntrInsListAction.INS_LIST_FIND %>';
	
	var url = contextPath + "/radioIntrInsList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(radioIntrInsListForm), "RADIOINTRINSID","Y");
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
	var form = document.radioIntrInsListForm;
	form.elements['radioIntrInsListDTO.radiointrinsId'].value = getValueById(myGrid, selectedId,'RADIOINTRINSID');
	goCommonTabPage(form, <%= RadioIntrInsDetailAction.INS_DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_radiointrinsId)
{
	radioIntrInsListForm.elements['radioIntrInsListDTO.radiointrinsId'].value = _radiointrinsId;
	findGridList('ReloadRow');
	radioIntrInsListForm.elements['radioIntrInsListDTO.radiointrinsId'].value = "";
}

/**
 * 상세열기
 */
function goOpen(){
	goTabPage('radioIntrInsDetail');
}

function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
 	if(selectedId == null) return;

 	var form = document.radioIntrInsListForm;	
	form.strutsAction.value = '<%=RadioIntrInsDetailAction.INS_DETAIL_INIT %>';
 	openQuickTabPage(FormQueryString(radioIntrInsListForm), "radioIntrInsDetail"); 
}

 /**
  * 엑셀 다운.
  */
  function goExcel()
  {
	  radioIntrInsListForm.elements['radioIntrInsListDTO.radiointrinsId'].value = "";
	   excelServerAction("radioIntrInsList", radioIntrInsListForm );  
  }
 
  /**
   * 생성
   */
 function goCreate()
 {
  	createValidationCheck(myGrid, "radioIntrInsDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	radioIntrInsListForm.elements['radioIntrInsListDTO.radiointrinsId'].value = "";
	goCommonTabPage(radioIntrInsListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'RADIOINTRINSID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined") return;if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	radioIntrInsListForm.strutsAction.value = '<%=RadioIntrInsListAction.INS_LIST_DELETE%>';
	var url = contextPath + "/radioIntrInsList.do";
	
	$.post(url,FormQueryString(radioIntrInsListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('radioIntrInsDetail',this);
   	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/radioIntrInsList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="radioIntrCommonDTO.radiointrmngId"/><!-- Key -->
<html:hidden property="radioIntrInsListDTO.radiointrinsId"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>