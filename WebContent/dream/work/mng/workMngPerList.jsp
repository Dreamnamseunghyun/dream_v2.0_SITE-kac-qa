<%--===========================================================================
성능검사
author  kim21017
version $Id: workMngPerList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.mng.action.WorkMngPerListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 성능검사 -->
<title><bean:message key='TAB.workMngPerList'/></title>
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
	/* myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goTabPage("workMngPerDetail");
	}); */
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
	if (workMngPerListForm.elements['workMngFieldDetailDTO.mnginslstId'].value == '') return;
	var form = document.workMngPerListForm;	
	form.strutsAction.value = '<%=WorkMngPerListAction.FIELD_LIST_FIND %>';
	
	var url = contextPath + "/workMngPerList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workMngPerListForm), "MNGINSEQUIPID");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_mnginsequipId)
{
	workMngPerListForm.elements['workMngPerListDTO.mnginsequipId'].value = _mnginsequipId;
	findGridList('ReloadRow');
	workMngPerListForm.elements['workMngPerListDTO.mnginsequipId'].value = "";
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
  	createValidationCheck(myGrid, "workMngPerDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	workMngPerListForm.elements['workMngPerListDTO.mnginsequipId'].value = "";
	goCommonTabPage(workMngPerListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'MNGINSEQUIPID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined") return;if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	workMngPerListForm.strutsAction.value = '<%=WorkMngPerListAction.FIELD_LIST_DELETE%>';
	var url = contextPath + "/workMngPerList.do";
	
	$.post(url,FormQueryString(workMngPerListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('workMngPerDetail',this);
   	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workMngPerList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workMngFieldDetailDTO.mnginslstId"/><!-- Key -->
<html:hidden property="workMngFieldDetailDTO.aplocId"/><!-- Key -->
<html:hidden property="workMngFieldDetailDTO.fdlocId"/><!-- Key -->
<html:hidden property="workMngPerListDTO.mnginslstId"/><!-- Key -->
<html:hidden property="workMngPerListDTO.mnginsequipId"/><!-- Key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>