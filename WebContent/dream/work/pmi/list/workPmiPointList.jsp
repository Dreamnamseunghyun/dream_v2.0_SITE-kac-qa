<%--===========================================================================
점검작업 점검
author  kim21017
version $Id: workPmiPointList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.pmi.list.action.WorkPmiPointListAction" %>
<%@ page import="dream.work.pmi.list.action.WorkPmiPointDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 검사항목 -->
<title><bean:message key='TAB.workPmiPointList'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	initGrid();
	
	selectApprType();
}

function selectApprType()
{
    var workKindGrp = isNull(parent.parent.M$("workPmiCommonDTO.workKindGrp")) ? "" : parent.parent.M$("workPmiCommonDTO.workKindGrp").value;
	// var workKindGrp = parent.parent.M$("workPmiCommonDTO.workKindGrp").value;
	
	if(workKindGrp == "FLYINS") 
		workPmiPointListForm.elements['workPmiPointListDTO.selectApprType'].value = "WRKFDAY";
	else if(workKindGrp == "FUNCINS") 
		workPmiPointListForm.elements['workPmiPointListDTO.selectApprType'].value = "WRKFUNCDAY";
	else if(workKindGrp == "RADIOINS") 
		workPmiPointListForm.elements['workPmiPointListDTO.selectApprType'].value = "WRKRDAY";
	else if(workKindGrp == "RINS") 
		workPmiPointListForm.elements['workPmiPointListDTO.selectApprType'].value = "WRKDAYRPT";
}

var myGrid;
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goTabPage("workPmiPointDetail");
	});
	myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	workPmiPointListForm.elements['workPmiPointListDTO.pmInsPointId'].value = "";
        workPmiPointListForm.elements['workPmiPointListDTO.pmPointId'].value = "";
    	return sortColumn("workPmiPointList", this, workPmiPointListForm, "PMINSPOINTID", ind, direction);
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id, callBack
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
    findGridList('Search', "PMINSPOINTID");   
}

function findGridList(sheetAction, keyCol)
{
	//id에 값이 없는경우 Grid 조회를 하지않기 위해 return 한다.
	if (workPmiPointListForm.elements['workPmiCommonDTO.pminslistId'].value == '') return;
	
	var form = document.workPmiPointListForm;	
	form.strutsAction.value = '<%=WorkPmiPointListAction.WORK_PMI_POINT_LIST_FIND %>';
	
	var url = contextPath + "/workPmiPointList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workPmiPointListForm), keyCol, "Y");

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
	var form = document.workPmiPointListForm;
	
	form.elements['workPmiPointListDTO.pmInsPointId'].value = getValueById(myGrid, selectedId,'PMINSPOINTID');
	form.elements['workPmiPointListDTO.pmPointId'].value = getValueById(myGrid, selectedId,'PMPOINTID');
	form.elements['workPmiPointListDTO.pmPointNo'].value = getValueById(myGrid, selectedId,'PMPOINTNO');
	form.elements['workPmiPointListDTO.pmNo'].value = getValueById(myGrid, selectedId,'PMNO');
	
	goCommonTabPage(form, <%= WorkPmiPointDetailAction.WORK_PMI_POINT_DETAIL_INIT %>, pageId);
}

/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('workPmiPointDetail');
}

 /**
  * 엑셀 다운.
  */
  function goExcel()
  {
	 	workPmiPointListForm.elements['workPmiPointListDTO.pmInsPointId'].value = "";	
	 	workPmiPointListForm.elements['workPmiPointListDTO.pmPointId'].value = "";
  		excelServerAction("workPmiPointList",workPmiPointListForm);
  } 

 /** 
  * 수정된 그리드 1건을 다시 조회한다.
  */
 function findGridRow(_pmInsPointId, _pmPointId)
 {
	workPmiPointListForm.elements['workPmiPointListDTO.pmInsPointId'].value = _pmInsPointId;
	workPmiPointListForm.elements['workPmiPointListDTO.pmPointId'].value = _pmPointId;
 	findGridList('ReloadRow', "PMPOINTID");
 	workPmiPointListForm.elements['workPmiPointListDTO.pmInsPointId'].value = "";	
 	workPmiPointListForm.elements['workPmiPointListDTO.pmPointId'].value = "";
 	
 	//goReloadTabPageAction("workPmiPointDetail", _pmInsPointId, _pmPointId)
 }
 
 function goReloadTabPageAction(pageId, _pmInsPointId, _pmPointId)
 {
 	var form = document.workPmiPointListForm;
 	
 	form.elements['workPmiPointListDTO.pmInsPointId'].value = _pmInsPointId;
 	form.elements['workPmiPointListDTO.pmPointId'].value = _pmPointId;
 	
 	goCommonTabPage(form, <%= WorkPmiPointDetailAction.WORK_PMI_POINT_DETAIL_INIT %>, pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'PMINSPOINTID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	workPmiPointListForm.strutsAction.value = '<%=WorkPmiPointListAction.WORK_PMI_POINT_LIST_DELETE%>';
	var url = contextPath + "/workPmiPointList.do";
	
	$.post(url,FormQueryString(workPmiPointListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('workPmiPointDetail',this);
	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
   
function goReportprint()
{
	workPmiPointListForm.elements['workPmiPointListDTO.equipId'].value = parent.M$("workPmiDetailDTO.equipId").value;
		
	var actionUrl = contextPath + "/workPmiPointList.do";
	var param =  "&strutsAction=" + '<%= WorkPmiPointListAction.WORK_PMI_POINT_FLY_CHECK %>'
	          +  "&" + FormQueryString(workPmiPointListForm);
	XMLHttpPostVal(actionUrl, param, 'afterRptprint');
}

function afterRptprint(ajaxXmlDoc)
{
	var isValid = '0';
	console.log(ajaxXmlDoc);
	isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
	
	if(isValid == '0' || isValid =="" || isValid==null || isValid=="undefined")
    {
		alertMessage1('비행검사 최종결과값이 없습니다');	
    }
	else
	{
		
		openUbiReport("planeCheck", "compNo="+loginUser.compNo+"&pmInsListId="+isValid);
	}
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workPmiPointList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workPmiCommonDTO.pminslistId"/><!-- Key -->
<html:hidden property="workPmiCommonDTO.workKindGrp"/>
<html:hidden property="workPmiPointListDTO.selectApprType"/>
<html:hidden property="workPmiPointListDTO.pmInsPointId"/>
<html:hidden property="workPmiPointListDTO.pmPointId"/>
<html:hidden property="workPmiPointListDTO.pmPointNo"/>
<html:hidden property="workPmiPointListDTO.pmNo"/>
<html:hidden property="workPmiPointListDTO.equipId"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>