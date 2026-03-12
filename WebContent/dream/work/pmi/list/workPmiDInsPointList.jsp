<%--===========================================================================
author  youngjoo38
version $Id:$ 
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.pm.list.action.MaPmMstrListAction" %>
<%@ page import="dream.work.pm.list.action.WorkPmiDInsDetailAction" %>
<%@ page import="dream.work.pm.list.action.WorkPmiDInsPointListAction" %>
<%@ page import="dream.work.pm.list.action.WorkPmiDInsPointDetailAction" %>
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
    	workPmiDInsPointListForm.elements['workPmiDInsCommonDTO.pmInsDPointId'].value = "";
        return sortColumn("workPmiDInsPointList", this, workPmiDInsPointListForm, "PMINSDPOINTID", ind, direction);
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
    var url = contextPath + "/workPmiDInsPointList.do";
    workPmiDInsPointListForm.elements['strutsAction'].value = '<%=WorkPmiDInsPointListAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workPmiDInsPointListForm), "PMINSDPOINTID", "Y");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_pmInsDPointId)
{
    workPmiDInsPointListForm.elements['workPmiDInsCommonDTO.pmInsDPointId'].value = _pmInsDPointId;
    findGridList('ReloadRow');
    workPmiDInsPointListForm.elements['workPmiDInsCommonDTO.pmInsDPointId'].value = "";
}

function goSearch()
{
    if(checkValidation()) return;
    workPmiDInsPointListForm.elements['workPmiDInsCommonDTO.pmInsDPointId'].value = "";  // 검색시 Tab 이동Key Clear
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
    workPmiDInsPointListForm.elements['workPmiDInsCommonDTO.pmInsDPointId'].value =  getValueById(myGrid, selectedId,'PMINSDPOINTID');  
    
    goCommonTabPage(workPmiDInsPointListForm, <%= WorkPmiDInsPointDetailAction.DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('workPmiDInsPointDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    var pageId  = getValueById(myGrid, selectedId,'PARAM');
    openQuickTabPage(FormQueryString(workPmiDInsPointListForm), 'workPmiDInsPointDetail'); 
} 

/**
 * 생성
 */
function goCreate()
{
    createValidationCheck(myGrid, "workPmiDInsPointDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
    workPmiDInsPointListForm.elements['workPmiDInsCommonDTO.pmInsDPointId'].value = "";
    goCommonTabPage(workPmiDInsPointListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'PMINSDPOINTID'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }

    workPmiDInsPointListForm.strutsAction.value = '<%=WorkPmiDInsPointListAction.LIST_DELETE%>';
    var url = contextPath + "/workPmiDInsPointList.do";
    
    $.post(url,FormQueryString(workPmiDInsPointListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('workPmiDInsPointDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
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
<html:form action="/workPmiDInsPointList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workPmiDInsCommonDTO.pmInsDPointId"/><!-- Key -->
<html:hidden property="workPmiDInsCommonDTO.pmInsDListId"/>

    <!-- searchbox 박스 Line -->
    <div class="article_box" id="listBox">
        <div class="grid_area">
            <div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
        </div>
    </div>
    
</html:form> 
</body>
</html>

