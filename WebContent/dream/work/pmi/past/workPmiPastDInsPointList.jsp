<%--===========================================================================
author  youngjoo38
version $Id:$ 
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.pm.past.action.WorkPmiPastDInsDetailAction" %>
<%@ page import="dream.work.pm.past.action.WorkPmiPastDInsPointListAction" %>
<%@ page import="dream.work.pm.past.action.WorkPmiPastDInsPointDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 점검 -->
<title><bean:message key='LABEL.pm'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
//그리드명
var myGrid;

function loadPage() 
{ 
	initGrid();
}
/**
 * 그리드 초기화
 */
function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	workPmiPastDInsPointListForm.elements['workPmiPastDInsCommonDTO.pmInsDPointId'].value = "";
        return sortColumn("workPmiPastDInsPointList", this, workPmiPastDInsPointListForm, "PMINSDPOINTID", ind, direction);
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); 
    myGrid.init();
    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/workPmiPastDInsPointList.do";
    workPmiPastDInsPointListForm.elements['strutsAction'].value = '<%=WorkPmiPastDInsPointListAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workPmiPastDInsPointListForm), "PMINSDPOINTID", "Y");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_pmInsDPointId)
{
    workPmiPastDInsPointListForm.elements['workPmiPastDInsCommonDTO.pmInsDPointId'].value = _pmInsDPointId;
    findGridList('ReloadRow');
    workPmiPastDInsPointListForm.elements['workPmiPastDInsCommonDTO.pmInsDPointId'].value = "";
}

function goSearch()
{
    if(checkValidation()) return;
    workPmiPastDInsPointListForm.elements['workPmiPastDInsCommonDTO.pmInsDPointId'].value = "";  // 검색시 Tab 이동Key Clear
    findGridList('Search');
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
    workPmiPastDInsPointListForm.elements['workPmiPastDInsCommonDTO.pmInsDPointId'].value =  getValueById(myGrid, selectedId,'PMINSDPOINTID');  
    
    goCommonTabPage(workPmiPastDInsPointListForm, <%= WorkPmiPastDInsPointDetailAction.DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('workPmiPastDInsPointDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    var pageId  = getValueById(myGrid, selectedId,'PARAM');
    openQuickTabPage(FormQueryString(workPmiPastDInsPointListForm), 'workPmiPastDInsPointDetail'); 
} 

/**
 * Excel Export
 */
function goExcel()
{
   excelAction(myGrid);
}

//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workPmiPastDInsPointList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workPmiPastDInsCommonDTO.pmInsDPointId"/><!-- Key -->
<html:hidden property="workPmiPastDInsCommonDTO.pmInsDListId"/>

    <!-- searchbox 박스 Line -->
    <div class="article_box" id="listBox">
        <div class="grid_area">
            <div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
        </div>
    </div>
    
</html:form> 
</body>
</html>

