<%--===========================================================================
파티션관리 파티션테이블
author  kim21017
version $Id: mgrPttSubList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.mgr.ptt.action.MgrPttSubListAction" %>
<%@ page import="dream.mgr.ptt.action.MgrPttSubDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 파티션관리 파티션테이블 -->
<title><bean:message key='TAB.mgrPttSubList'/></title>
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
		goTabPage("mgrPttSubDetail");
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
	if (mgrPttSubListForm.elements['mgrPttCommonDTO.tablePttId'].value == '') return;
	
	var form = document.mgrPttSubListForm;	
	form.strutsAction.value = '<%=MgrPttSubListAction.MGR_PTT_SUB_LIST_FIND %>';
	
	var url = contextPath + "/mgrPttSubList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(mgrPttSubListForm), "TABLEPTTSUBID");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_tablePttSubId)
{
	mgrPttSubListForm.elements['mgrPttSubListDTO.tablePttSubId'].value = _tablePttSubId;
	findGridList('ReloadRow');
	mgrPttSubListForm.elements['mgrPttSubListDTO.tablePttSubId'].value = "";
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
	var form = document.mgrPttSubListForm;
	 
	form.elements['mgrPttSubListDTO.tablePttSubId'].value = getValueById(myGrid, selectedId,'TABLEPTTSUBID');
	goCommonTabPage(form, <%= MgrPttSubDetailAction.MGR_PTT_SUB_DETAIL_INIT %>, pageId);
}

/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('mgrPttSubDetail');
}

/**
 * 생성
 */
function goCreate()
{
 	createValidationCheck(myGrid, "mgrPttSubDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	mgrPttSubListForm.elements['mgrPttSubListDTO.tablePttSubId'].value = "";
	mgrPttSubListForm.elements['mgrPttCommonDTO.tablePttId'].value = parent.M$("mgrPttDetailDTO.tablePttId").value;
	
	goCommonTabPage(mgrPttSubListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
	var delCheck = getSelectedRows(myGrid, 'isDelCheck', 'ISPARTITONED'); //Grid, check box column seq, pk column seq
	
	var delArray = getDeletRows(myGrid, 'isDelCheck', 'TABLEPTTSUBID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	
	if(delCheck.indexOf("Y") != -1)
	{
		alertMessage1('<bean:message key="MESSAGE.MSG0192"/>');
	}
	else
	{
		alertMessage1('<bean:message key="MESSAGE.MSG021"/>');		
	}
	
	mgrPttSubListForm.strutsAction.value = '<%=MgrPttSubListAction.MGR_PTT_SUB_LIST_DELETE%>';
	var url = contextPath + "/mgrPttSubList.do";
	
	$.post(url,FormQueryString(mgrPttSubListForm)+delArray , function(_data){
		afterDelete();
	});
 }

function afterDelete()
{
	goSearch();
	goClose('mgrPttSubDetail',this);
}

function goExcel()
{
	excelAction(myGrid);
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/mgrPttSubList">
<html:hidden property="strutsAction"/>
<html:hidden property="mgrPttCommonDTO.tableId"/><!-- Key -->
<html:hidden property="mgrPttCommonDTO.tablePttId"/><!-- Key -->
<html:hidden property="mgrPttSubListDTO.tablePttSubId"/><!-- Key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>