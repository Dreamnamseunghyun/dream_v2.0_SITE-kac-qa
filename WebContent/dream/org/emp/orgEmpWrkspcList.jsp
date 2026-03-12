<%--===========================================================================
사원별전문분야 item  목록
author  kim21017
version $Id: orgEmpWrkspcList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.org.emp.action.OrgEmpWrkspcListAction" %>
<%@ page import="dream.org.emp.action.OrgEmpWrkspcDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<title><bean:message key='LABEL.wrkspcType'/></title>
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
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goTabPage("orgEmpWrkspcDetail");
	});
	myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
		orgEmpWrkspcListForm.elements['orgEmpWrkspcListDTO.empWrkspcId'].value = "";
        return sortColumn("orgEmpWrkspcList", this, orgEmpWrkspcListForm, "empWrkspcId)", ind, direction);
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

/**
 * gird find
 */
function findGridList(sheetAction)
{
	if (orgEmpWrkspcListForm.elements['maEmpCommonDTO.empId'].value == '') return;
	
	var form = document.orgEmpWrkspcListForm;	
	form.strutsAction.value = '<%=OrgEmpWrkspcListAction.WRKSPC_LIST_FIND%>'; 

	var url = contextPath + "/orgEmpWrkspcList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(orgEmpWrkspcListForm), "EMPWRKSPCID",'Y');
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
	var form = document.orgEmpWrkspcListForm;
	form.elements['maEmpCommonDTO.empId'].value = getValueById(myGrid, selectedId,'EMPID');
	form.elements['orgEmpWrkspcListDTO.empWrkspcId'].value = getValueById(myGrid, selectedId,'EMPWRKSPCID');
	goCommonTabPage(form, <%= OrgEmpWrkspcDetailAction.WRKSPC_DETAIL_INIT %>, "orgEmpWrkspcDetail");
	
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_empWrkspcId)
{
	orgEmpWrkspcListForm.elements['orgEmpWrkspcListDTO.empWrkspcId'].value = _empWrkspcId;
	findGridList('ReloadRow');
	orgEmpWrkspcListForm.elements['orgEmpWrkspcListDTO.empWrkspcId'].value = "";
}
/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('orgEmpWrkspcDetail');
}

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "orgEmpWrkspcDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	orgEmpWrkspcListForm.elements['orgEmpWrkspcListDTO.empWrkspcId'].value = "";
	goCommonTabPage(orgEmpWrkspcListForm, '', pageId);
}
 

/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	 orgEmpWrkspcListForm.elements['orgEmpWrkspcListDTO.empWrkspcId'].value = "";
	    excelServerAction("orgEmpWrkspcList", orgEmpWrkspcListForm ); 
}

/**
 * 삭제
 */
 function goDelete()
 {
	var delArray = getDeletRows(myGrid, 'ISDELCHECK','EMPWRKSPCID','COMPNO'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	orgEmpWrkspcListForm.strutsAction.value = '<%=OrgEmpWrkspcListAction.WRKSPC_LIST_DELETE%>';
	var url = contextPath + "/orgEmpWrkspcList.do";
	
    $.post(url,FormQueryString(orgEmpWrkspcListForm)+delArray , function(_data){
    	afterDelete();
    });
 }

function afterDelete(){
	goClose('orgEmpWrkspcDetail');
	//goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/orgEmpWrkspcList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maEmpCommonDTO.empId"/><!-- Key -->
<html:hidden property="orgEmpWrkspcListDTO.empWrkspcId"/><!-- Detail Key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" >
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>