<%--===========================================================================
점검결과이력 목록
author  kim21017
version $Id: workPmiRsltHistList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.pmi.list.action.WorkPmiRsltHistListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 검사항목 -->
<title><bean:message key='TAB.workPmiRsltHistList'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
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
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){});
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
        workPmiRsltHistListForm.elements['workPmiRsltHistListDTO.pmInsPointId'].value = "";
        return sortColumn("workPmiRsltHistList", this, workPmiRsltHistListForm, "PMINSPOINTID", ind, direction);
    });
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox", "goSearch"); // grid, grid id, callBack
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
	if (workPmiRsltHistListForm.elements['workPmiRsltHistListDTO.pmPointId'].value == '') return;
	
	var form = document.workPmiRsltHistListForm;
	form.strutsAction.value = '<%=WorkPmiRsltHistListAction.WORK_PMI_RSLT_HIST_LIST_FIND %>';
	
	workPmiRsltHistListForm.elements['workPmiRsltHistListDTO.selectApprType'].value == 'WRKDAYRPT';
	
	var url = contextPath + "/workPmiRsltHistList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workPmiRsltHistListForm));

}

 /**
  * 엑셀 다운.
  */
function goExcel()
{
	//excelAction(myGrid);
	
	workPmiRsltHistListForm.elements['workPmiRsltHistListDTO.pmInsPointId'].value = "";
    excelServerAction("workPmiRsltHistList", workPmiRsltHistListForm );
} 

 
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workPmiRsltHistList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workPmiCommonDTO.pminslistId"/><!-- Key -->

<html:hidden property="workPmiRsltHistListDTO.selectApprType"/>
<html:hidden property="workPmiRsltHistListDTO.pmInsPointId"/>
<html:hidden property="workPmiRsltHistListDTO.pmPointId"/>
<html:hidden property="workPmiRsltHistListDTO.pmPointNo"/>
<html:hidden property="workPmiRsltHistListDTO.pmNo"/>
<html:hidden property="workPmiRsltHistListDTO.filterStartDate"/>
<html:hidden property="workPmiRsltHistListDTO.filterEndDate"/>
<html:hidden property="workPmiRsltHistListDTO.equipId"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>