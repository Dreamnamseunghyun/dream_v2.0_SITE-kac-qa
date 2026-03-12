<%--===========================================================================
점검일지 수정이력 History
author  youngjoo38
version $Id$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.mgr.dtchange.action.MgrDtChangeHistListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 점검일지 수정이력 History -->
<title><bean:message key='LABEL.changedValue'/></title>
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
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
        mgrDtChangeHistListForm.elements['mgrDtChangeHistListDTO.datachangelogDtlId'].value = "";
        return sortColumn("mgrDtChangeHistList", this, mgrDtChangeHistListForm, "DATACHANGELOGDTLID", ind, direction);
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
	mgrDtChangeHistListForm.elements['mgrDtChangeHistListDTO.datachangelogDtlId'].value = "";

	var url = contextPath + "/mgrDtChangeHistList.do";
	
	mgrDtChangeHistListForm.elements['strutsAction'].value = '<%=MgrDtChangeHistListAction.LIST_FIND%>';
	
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(mgrDtChangeHistListForm), "DATACHANGELOGDTLID", "Y");

}

function goSearch()
{
    findGridList('Search');
}

/**
 * Excel Export
 */
function goExcel()
{
	mgrDtChangeHistListForm.elements['mgrDtChangeHistListDTO.datachangelogDtlId'].value = "";
    excelServerAction("mgrDtChangeHistList", mgrDtChangeHistListForm );  
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/mgrDtChangeHistList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="mgrDtChangeCommonDTO.datachangelogId"/><!-- Key -->
<html:hidden property="mgrDtChangeCommonDTO.datachangelogDtlId"/><!-- Key -->
<html:hidden property="mgrDtChangeCommonDTO.objectId"/><!-- Key -->
<html:hidden property="mgrDtChangeHistListDTO.datachangelogId"/><!-- Key -->
<html:hidden property="mgrDtChangeHistListDTO.datachangelogDtlId"/><!-- Key -->
<html:hidden property="mgrDtChangeHistListDTO.objectId" />
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>