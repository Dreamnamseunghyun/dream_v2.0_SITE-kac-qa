<%--===========================================================================
교육훈련계획 - 목록
author  pochul2423
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="common.tree.action.TreeAction" %>
<%@ page import="enhance.kac.edu.yearplan.action.EduYearPlanCrsListAction" %>
<%@ page import="enhance.kac.edu.yearplan.action.EduYearPlanCrsDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 교육훈련계획 -->
<title><bean:message key='MENU.STD'/></title>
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

function afterDisable()
{
	showBtn("open");
	showBtn("excel");
	showBtn("setting");
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        //goOpen();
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
	if (eduYearPlanCrsListForm.elements['eduYearPlanCommonDTO.eduId'].value == '') return;
	
    var url = contextPath + "/eduYearPlanCrsList.do";
    eduYearPlanCrsListForm.elements['strutsAction'].value = '<%=EduYearPlanCrsListAction.STD_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduYearPlanCrsListForm), "CRSID");

}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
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
    eduYearPlanCrsListForm.elements['eduYearPlanCrsListDTO.eduCrsId'].value = getValueById(myGrid, selectedId, 'CRSID');

    goCommonTabPage(eduYearPlanCrsListForm, <%=EduYearPlanCrsDetailAction.STD_DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_eduCrsId)
{
	eduYearPlanCrsListForm.elements['eduYearPlanCrsListDTO.eduCrsId'].value = _eduCrsId;
	findGridList('ReloadRow');
	eduYearPlanCrsListForm.elements['eduYearPlanCrsListDTO.eduCrsId'].value = "";
}
/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('eduYearPlanCrsDetail');
}

/**
 * 생성
 */
function goCreate()
{
    createValidationCheck(myGrid, "eduYearPlanCrsDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
    eduYearPlanCrsListForm.elements['eduYearPlanCrsListDTO.eduCrsId'].value = "";
    goCommonTabPage(eduYearPlanCrsListForm, '', pageId);
}

/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
    eduYearPlanCrsListForm.elements['eduYearPlanCrsListDTO.eduCrsId'].value = "";
    excelServerAction("eduYearPlanCrsList", eduYearPlanCrsListForm );
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'CRSID'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

    eduYearPlanCrsListForm.strutsAction.value = '<%=EduYearPlanCrsListAction.STD_LIST_DELETE%>';
    var url = contextPath + "/eduYearPlanCrsList.do";
    
    $.post(url,FormQueryString(eduYearPlanCrsListForm)+delArray , function(_data){
        afterDelete();
    }); 
}

function afterDelete()
{
    goClose('eduYearPlanCrsDetail',this);
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/eduYearPlanCrsList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduYearPlanCommonDTO.eduId"/><!-- Key -->
<html:hidden property="eduYearPlanCrsListDTO.eduCrsId"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>
</html:form> 
</body>
</html>