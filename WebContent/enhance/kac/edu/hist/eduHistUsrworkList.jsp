<%--===========================================================================
교육훈련기록 업무이력 - 목록
author  kim21017
version $Id: eduHistUsrworkList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.hist.action.EduHistUsrworkListAction" %>
<%@ page import="enhance.kac.edu.hist.action.EduHistUsrworkDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 기능정의 -->
<title><bean:message key='TAB.eduHistUsrworkList'/></title>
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
		goTabPage("eduHistUsrworkDetail");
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
	//id에 값이 없는경우 Grid 조회를 하지않기 위해 return 한다.
	if (eduHistUsrworkListForm.elements['eduHistCommonDTO.empId'].value == '') return;
	
	var form = document.eduHistUsrworkListForm;	
	form.strutsAction.value = '<%=EduHistUsrworkListAction.EDU_HIST_USRWORK_LIST_FIND %>';
	
	var url = contextPath + "/eduHistUsrworkList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduHistUsrworkListForm), "EDUUSRWORKID");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_eduUsrworkId)
{
	eduHistUsrworkListForm.elements['eduHistUsrworkListDTO.eduUsrworkId'].value = _eduUsrworkId;
	findGridList('ReloadRow');
	eduHistUsrworkListForm.elements['eduHistUsrworkListDTO.eduUsrworkId'].value = "";
}

function afterRowSearch()
{
	parent.afterEduUsrwork();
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
	var form = document.eduHistUsrworkListForm;
	 
	form.elements['eduHistUsrworkListDTO.eduUsrworkId'].value = getValueById(myGrid, selectedId,'EDUUSRWORKID');
	goCommonTabPage(form, <%= EduHistUsrworkDetailAction.EDU_HIST_USRWORK_DETAIL_INIT %>, pageId);
}


/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('eduHistUsrworkDetail');
}

 
  /**
   * 생성
   */
 function goCreate()
 {
  	createValidationCheck(myGrid, "eduHistUsrworkDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	eduHistUsrworkListForm.elements['eduHistUsrworkListDTO.eduUsrworkId'].value = "";
	goCommonTabPage(eduHistUsrworkListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'isDelCheck', 'EDUUSRWORKID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	eduHistUsrworkListForm.strutsAction.value = '<%=EduHistUsrworkListAction.EDU_HIST_USRWORK_LIST_DELETE%>';
	var url = contextPath + "/eduHistUsrworkList.do";
	
	$.post(url,FormQueryString(eduHistUsrworkListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('eduHistUsrworkDetail',this);
	parent.afterEduUsrwork();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
   
function goExcel()
{
	excelAction(myGrid);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/eduHistUsrworkList">
<html:hidden property="strutsAction"/>
<html:hidden property="eduHistCommonDTO.empId"/><!-- Key -->
<html:hidden property="eduHistUsrworkListDTO.eduUsrworkId"/><!-- Key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>