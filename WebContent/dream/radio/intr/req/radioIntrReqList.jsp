<%--===========================================================================
라디오-긴급점검
author  kim21017
version $Id: radioIntrReqList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.radio.intr.req.action.RadioIntrReqListAction" %>
<%@ page import="dream.req.work.action.ReqWorkDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 라디오-긴급점검 -->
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
		goTabPage("radioIntrReqDetail");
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
	if (radioIntrReqListForm.elements['radioIntrCommonDTO.radiointrmngId'].value == '') return;
	var form = document.radioIntrReqListForm;	
	form.strutsAction.value = '<%=RadioIntrReqListAction.INS_LIST_FIND %>';
	
	var url = contextPath + "/radioIntrReqList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(radioIntrReqListForm), "RADIOINTRREQID","Y");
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
	var form = document.radioIntrReqListForm;
	form.elements['radioIntrReqListDTO.woreqId'].value = getValueById(myGrid, selectedId,'WOREQID');
	goCommonTabPage(form, <%= ReqWorkDetailAction.DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_radiointrreqId)
{
	radioIntrReqListForm.elements['radioIntrReqListDTO.radiointrreqId'].value = _radiointrreqId;
	findGridList('ReloadRow');
	radioIntrReqListForm.elements['radioIntrReqListDTO.radiointrreqId'].value = "";
}

/**
 * 상세열기
 */	
function goOpen(){
	goTabPage('radioIntrReqDetail');
}

function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
 	if(selectedId == null) return;

 	var form = document.radioIntrReqListForm;	
	form.strutsAction.value = '<%=ReqWorkDetailAction.DETAIL_INIT %>';
 	openQuickTabPage(FormQueryString(radioIntrReqListForm), "radioIntrReqDetail"); 
}

 /**
  * 엑셀 다운.
  */
  function goExcel()
  {
	  radioIntrReqListForm.elements['radioIntrReqListDTO.radiointrreqId'].value = "";
	   excelServerAction("radioIntrReqList", radioIntrReqListForm );  
  }
 
  /**
   * 생성
   */
 function goCreate()
 {
  	createValidationCheck(myGrid, "radioIntrReqDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	radioIntrReqListForm.elements['radioIntrReqListDTO.radiointrreqId'].value = "";
	goCommonTabPage(radioIntrReqListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'RADIOINTRREQID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined") return;if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	radioIntrReqListForm.strutsAction.value = '<%=RadioIntrReqListAction.INS_LIST_DELETE%>';
	var url = contextPath + "/radioIntrReqList.do";
	
	$.post(url,FormQueryString(radioIntrReqListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('radioIntrReqDetail',this);
   	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/radioIntrReqList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="radioIntrCommonDTO.radiointrmngId"/><!-- Key -->
<html:hidden property="radioIntrReqListDTO.radiointrreqId"/>
<html:hidden property="radioIntrReqListDTO.woreqId"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>