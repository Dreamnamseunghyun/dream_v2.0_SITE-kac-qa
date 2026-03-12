<%--===========================================================================
성능확인점검
author  euna0207
version $Id: maEqMachMstrFunCheckList.jsp,v 1.1 2015/12/03 01:45:27 euna0207 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.asset.list.action.MaEqMachMstrFunCheckListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 성능확인점검 -->
<title><bean:message key='LABEL.isFunc'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;

function loadPage() 
{
	initGrid();
}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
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
	var url = contextPath + "/maEqMachMstrFunCheckList.do";

    maEqMachMstrFunCheckListForm.elements['strutsAction'].value = '<%=MaEqMachMstrFunCheckListAction.FUNCHECK_LIST_FIND %>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maEqMachMstrFunCheckListForm), "equipId", "Y");
}
 
 /**
  * 엑셀 다운.
  */
  function goExcel()
  {
  	excelAction(myGrid);
  }
 
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maEqMachMstrFunCheckList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maEqMstrCommonDTO.equipId" />
<html:hidden property="maEqMstrDetailDTO.equipId" />
<html:hidden property="maEqMachMstrFunCheckListDTO.equipId"/>
<html:hidden property="maEqMachMstrFunCheckListDTO.pmId"/>
<html:hidden property="maEqMachMstrFunCheckListDTO.wcodeId"/>

    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
      <div class="grid_area">
      	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
      </div>
 	</div>

</html:form> 
</body>
</html>