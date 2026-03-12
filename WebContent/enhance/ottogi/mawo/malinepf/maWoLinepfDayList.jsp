<%--===========================================================================
라인가동내역 일별
author  kim21017
version $Id: maWoLinepfDayList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.ottogi.mawo.malinepf.action.MaWoLinepfDayListAction" %>
<%@ page import="enhance.ottogi.mawo.malinepf.action.MaWoLinepfDayDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 라인가동내역 일별-->
<title><bean:message key='TAB.maWoLinepfDayList'/></title>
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
		goTabPage("maWoLinepfDayDetail");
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
	var form = document.maWoLinepfDayListForm;	
	form.strutsAction.value = '<%=MaWoLinepfDayListAction.WO_LINEPF_DAY_LIST_FIND %>';
	
	var url = contextPath + "/maWoLinepfDayList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maWoLinepfDayListForm), "poplnbmlistId");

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
	var form = document.maWoLinepfDayListForm;
	 
	form.elements['maWoLinepfCommonDTO.poplnbmlistId'].value = getValueById(myGrid, selectedId,'poplnbmlistId');
	goCommonTabPage(form, <%= MaWoLinepfDayDetailAction.WO_LINEPF_DAY_DETAIL_INIT %>, pageId);
}


/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('maWoLinepfDayDetail');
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
 function findGridRow(poplnbmlistId)
 {
	 maWoLinepfDayListForm.elements['maWoLinepfCommonDTO.poplnbmlistId'].value = poplnbmlistId;
 	findGridList('ReloadRow');
 	maWoLinepfDayListForm.elements['maWoLinepfCommonDTO.poplnbmlistId'].value = "";
 }
 
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maWoLinepfDayList.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maWoLinepfCommonDTO.poplnrunlistId"/><!-- Key -->
	<html:hidden property="maWoLinepfCommonDTO.poplnbmlistId"/><!-- Key -->
	<html:hidden property="maWoLinepfCommonDTO.workDate" />
	<html:hidden property="maWoLinepfCommonDTO.plant" />
	<html:hidden property="maWoLinepfCommonDTO.deptNo" />
	<html:hidden property="maWoLinepfCommonDTO.popLine" />
	
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>