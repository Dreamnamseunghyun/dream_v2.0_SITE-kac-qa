<%--===========================================================================
직무교육훈련 교과목
author  kim21017
version $Id: eduTrplanJobSchedPlanList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.trplan.job.action.EduTrplanJobSchedPlanListAction" %>
<%@ page import="enhance.kac.edu.trplan.job.action.EduTrplanJobSchedPlanDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 직무교육훈련 교과목 -->
<title><bean:message key='TAB.eduTrplanJobSchedPlanList'/></title>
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
		goTabPage("eduTrplanJobSchedPlanDetail");
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id, callBack
}

function goSearch()
{	
    findGridList('Search');   
}

function findGridList(sheetAction)
{
	//id에 값이 없는경우 Grid 조회를 하지않기 위해 return 한다.
	if (eduTrplanJobSchedPlanListForm.elements['eduTrplanJobSchedListDTO.eduSpecialListId'].value == '') return;
	
	var form = document.eduTrplanJobSchedPlanListForm;	
	form.strutsAction.value = '<%=EduTrplanJobSchedPlanListAction.EDU_TRPLAN_JOB_SCHED_PLANLIST_FIND %>';
	
	var url = contextPath + "/eduTrplanJobSchedPlanList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduTrplanJobSchedPlanListForm), "EDUSPECIALDETAILID");
}

function findGridRow(eduSpecialDetailId)
{
	eduTrplanJobSchedPlanListForm.elements['eduTrplanJobSchedPlanListDTO.eduSpecialDetailId'].value = eduSpecialDetailId;
	findGridList('ReloadRow');
	eduTrplanJobSchedPlanListForm.elements['eduTrplanJobSchedPlanListDTO.eduSpecialDetailId'].value = "";
}

function goTabPage(pageId)
{
   tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
	var form = document.eduTrplanJobSchedPlanListForm;
	 
	form.elements['eduTrplanJobSchedPlanListDTO.eduSpecialId'].value = getValueById(myGrid, selectedId,'EDUSPECIALID');
	form.elements['eduTrplanJobSchedPlanListDTO.eduSpecialListId'].value = getValueById(myGrid, selectedId,'EDUSPECIALLISTID');
	form.elements['eduTrplanJobSchedPlanListDTO.eduSpecialDetailId'].value = getValueById(myGrid, selectedId,'EDUSPECIALDETAILID');
	goCommonTabPage(form, <%= EduTrplanJobSchedPlanDetailAction.EDU_TRPLAN_JOB_SCHED_PLANDETAIL_INIT %>, pageId);
}

function goOpen()
{
	goTabPage('eduTrplanJobSchedPlanDetail');
}

function goCreate()
{
 	createValidationCheck(myGrid, "eduTrplanJobSchedPlanDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduTrplanJobSchedPlanListForm.elements['eduTrplanJobSchedPlanListDTO.eduSpecialDetailId'].value = "";
	goCommonTabPage(eduTrplanJobSchedPlanListForm, '', pageId);
}
 
function goDelete()
{
	var delArray = getDeletRows(myGrid, 'isDelCheck', 'EDUSPECIALDETAILID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined")
	{
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	eduTrplanJobSchedPlanListForm.strutsAction.value = '<%=EduTrplanJobSchedPlanListAction.EDU_TRPLAN_JOB_SCHED_PLANLIST_DELETE%>';
	var url = contextPath + "/eduTrplanJobSchedPlanList.do";
	
	$.post(url,FormQueryString(eduTrplanJobSchedPlanListForm)+delArray , function(_data){
		afterDelete();
	});
}
 
function afterDelete()
{
	goClose('eduTrplanJobSchedPlanDetail',this);
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}
   
function goExcel()
{
    //excelAction(myGrid);
	eduTrplanJobSchedPlanListForm.elements['eduTrplanJobSchedPlanListDTO.eduSpecialDetailId'].value = "";
    excelServerAction("eduTrplanJobSchedPlanList", eduTrplanJobSchedPlanListForm );
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/eduTrplanJobSchedPlanList">
<html:hidden property="strutsAction"/>
<html:hidden property="eduTrplanJobCommonDTO.eduSpecialId"/>
<html:hidden property="eduTrplanJobSchedListDTO.eduSpecialId"/>
<html:hidden property="eduTrplanJobSchedListDTO.eduSpecialListId"/>
<html:hidden property="eduTrplanJobSchedPlanListDTO.eduSpecialId"/>
<html:hidden property="eduTrplanJobSchedPlanListDTO.eduSpecialListId"/>
<html:hidden property="eduTrplanJobSchedPlanListDTO.eduSpecialDetailId"/>
    <!-- searchbox 박스 Line -->
    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>
</html:form> 
</body>
</html>