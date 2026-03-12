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
<%@ page import="enhance.kac.edu.yearplan.action.EduYearPlanTargetListAction" %>
<%@ page import="enhance.kac.edu.yearplan.action.EduYearPlanTargetDetailAction" %>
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
<title><bean:message key='LABEL.eduTargetBL'/></title>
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
        goOpen();
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); 
    myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

function findGridList(sheetAction)
{
	if (eduYearPlanTargetListForm.elements['eduYearPlanCommonDTO.eduId'].value == '') return;
    var url = contextPath + "/eduYearPlanTargetList.do";
    eduYearPlanTargetListForm.elements['strutsAction'].value = '<%=EduYearPlanTargetListAction.TARGET_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduYearPlanTargetListForm), "EDUYEARPLANTARGETID");
}

function goSearch()
{
    findGridList('Search');   
}

function goTabPage(pageId)
{
    tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
    eduYearPlanTargetListForm.elements['eduYearPlanTargetListDTO.eduYearPlanTargetId'].value = getValueById(myGrid, selectedId, 'EDUYEARPLANTARGETID');

    goCommonTabPage(eduYearPlanTargetListForm, <%=EduYearPlanTargetDetailAction.TARGET_DETAIL_INIT %>, pageId);
}

function findGridRow(_eduYearPlanTargetId)
{
	eduYearPlanTargetListForm.elements['eduYearPlanTargetListDTO.eduYearPlanTargetId'].value = _eduYearPlanTargetId;
	findGridList('ReloadRow');
	eduYearPlanTargetListForm.elements['eduYearPlanTargetListDTO.eduYearPlanTargetId'].value = "";
}

function goOpen()
{
    goTabPage('eduYearPlanTargetDetail');
}

function goCreate()
{
    createValidationCheck(myGrid, "eduYearPlanTargetDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
    eduYearPlanTargetListForm.elements['eduYearPlanTargetListDTO.eduYearPlanTargetId'].value = "";
    goCommonTabPage(eduYearPlanTargetListForm, '', pageId);
}

function goExcel()
{
    //excelAction(myGrid);
    eduYearPlanTargetListForm.elements['eduYearPlanTargetListDTO.eduYearPlanTargetId'].value = "";
    excelServerAction("eduYearPlanTargetList", eduYearPlanTargetListForm );
}

function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'EDUYEARPLANTARGETID'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

    eduYearPlanTargetListForm.strutsAction.value = '<%=EduYearPlanTargetListAction.TARGET_LIST_DELETE%>';
    var url = contextPath + "/eduYearPlanTargetList.do";
    
    $.post(url,FormQueryString(eduYearPlanTargetListForm)+delArray , function(_data){
        afterDelete();
    }); 
}

function afterDelete()
{
    goClose('eduYearPlanTargetDetail',this);
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/eduYearPlanTargetList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduYearPlanCommonDTO.eduId"/><!-- Key -->
<html:hidden property="eduYearPlanTargetListDTO.eduYearPlanTargetId"/>
    <!-- searchbox 박스 Line -->
    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>
</html:form> 
</body>
</html>