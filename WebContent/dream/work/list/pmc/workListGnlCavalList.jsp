<%--===========================================================================
검교정상세 측정값목록
author  kim21017
version $Id: workListGnlCavalList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.list.action.WorkListGnlCavalListAction" %>
<%@ page import="dream.work.list.action.WorkListGnlCavalDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 측정값 -->
<title><bean:message key='TAB.workListGnlCavalList'/></title>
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
	
	myGrid.setHeader("<bean:message key='LABEL.seqNo'/>,<bean:message key='LABEL.ISDELCHECK'/>,<bean:message key='LABEL.calibPointType'/>,<bean:message key='LABEL.calibPoint'/>,<bean:message key='LABEL.allowValue'/>,<bean:message key='LABEL.asFound'/>,#cspan,#cspan,<bean:message key='LABEL.asLeft'/>,#cspan,#cspan,ID");
	myGrid.attachHeader(["#rspan","#rspan","#rspan","#rspan","#rspan","<bean:message key='LABEL.asfStdValue'/>","<bean:message key='LABEL.asfCalValue'/>","<bean:message key='LABEL.asfDiffValue'/>","<bean:message key='LABEL.aslStdValue'/>","<bean:message key='LABEL.aslCalValue'/>","<bean:message key='LABEL.aslDiffValue'/>","#rspan"]);
	myGrid.setColumnIds("SEQNO,ISDELCHECK,CLIBPOINTTYPEDESC,CALIBPOINT,ALLOWVALUE,ASFSTDVALUE,ASFCALVALUE,ASFDIFFVALUE,ASLSTDVALUE,ASLCALVALUE,ASLDIFFVALUE,WOCALIBGNLVALUEID");
	myGrid.setInitWidths("60,60,120,80,80,80,80,80,80,80,80,80");
	myGrid.setColAlign("center,center,left,center,center,center,center,center,center,center,center,center");
	myGrid.setColTypes("cntr,ch,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro");

	myGrid.enableAutoHeight(true,100);
// 	myGrid.enableSmartRendering(true,500);
	myGrid.setColumnHidden(11,true);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goTabPage("workListGnlCavalDetail");
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){setCounter(myGrid,"gridbox", true)}); myGrid.init();

	//isHeaderLoaded = "Y";
	isHeaderLoaded[currentPageId+"."+"gridbox"] = "Y";
	setCounter(myGrid,"gridbox", true);
	
	goSearch();
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	workListGnlCavalListForm.elements['maWoResultMstrCommonDTO.wocalibgnlvalueId'].value = "";
    findGridList('Search');   
}

function findGridList(sheetAction)
{
	//id에 값이 없는경우 Grid 조회를 하지않기 위해 return 한다.
	if (workListGnlCavalListForm.elements['maWoResultMstrCommonDTO.wkOrId'].value == '') return;
	
	var form = document.workListGnlCavalListForm;	
	form.strutsAction.value = '<%=WorkListGnlCavalListAction.WORK_LIST_GNL_CAVAL_LIST_FIND %>';
	
	var url = contextPath + "/workListGnlCavalList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workListGnlCavalListForm), "WOCALIBGNLVALUEID");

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
	var form = document.workListGnlCavalListForm;

	form.elements['maWoResultMstrCommonDTO.wocalibgnlvalueId'].value = getValueById(myGrid, selectedId,'WOCALIBGNLVALUEID');
	goCommonTabPage(form, <%= WorkListGnlCavalDetailAction.WORK_LIST_GNL_CAVAL_DETAIL_INIT %>, pageId);
}
/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('workListGnlCavalDetail');
}
 /**
  * 엑셀 다운.
  */
  function goExcel()
  {
  	excelAction(myGrid);
  } 
  /**
   * 생성
   */
 function goCreate()
 {
  	createValidationCheck(myGrid, "workListGnlCavalDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	workListGnlCavalListForm.elements['maWoResultMstrCommonDTO.wocalibgnlvalueId'].value = "";
	goCommonTabPage(workListGnlCavalListForm, '', pageId);
 }
 
 /** 
  * 수정된 그리드 1건을 다시 조회한다.
  */
 function findGridRow(_wocalibgnlvalueId)
 {
	workListGnlCavalListForm.elements['maWoResultMstrCommonDTO.wocalibgnlvalueId'].value = _wocalibgnlvalueId;
 	findGridList('ReloadRow');
 	workListGnlCavalListForm.elements['maWoResultMstrCommonDTO.wocalibgnlvalueId'].value = "";
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'WOCALIBGNLVALUEID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	workListGnlCavalListForm.strutsAction.value = '<%=WorkListGnlCavalListAction.WORK_LIST_GNL_CAVAL_LIST_DELETE%>';
	var url = contextPath + "/workListGnlCavalList.do";
	
	$.post(url,FormQueryString(workListGnlCavalListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('workListGnlCavalDetail',this);
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

function goCopycalibstdvalue(){
	
	//선택된 설비값 체크
	workListGnlCavalListForm.elements['maWoResultMstrCommonDTO.pmCalibStdTpId'].value = 
		parent.maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.pmCalibStdTpId'].value;
	if(workListGnlCavalListForm.elements['maWoResultMstrCommonDTO.pmCalibStdTpId'].value==''){
		alertMessage1('<bean:message key="MESSAGE.MSG0049"/>');
		return;
	}
	//표준값 복사
	workListGnlCavalListForm.strutsAction.value = '<%=WorkListGnlCavalListAction.WORK_LIST_GNL_CAVAL_LIST_COPY%>';
	var actionUrl = contextPath + "/workListGnlCavalList.do";
	XMLHttpPost(actionUrl, FormQueryString(workListGnlCavalListForm), 'afterCopycalibstdvalue');
	
}
function afterCopycalibstdvalue(){
	alertMessage1('<bean:message key="MESSAGE.MSG033"/>');
	goSearch();
}
function goRegbatchcalibval(){
	//측정값 일괄등록
	var param = "popupWidth=980&maWoResultMstrCommonDTO.wkOrId="+workListGnlCavalListForm.elements['maWoResultMstrCommonDTO.wkOrId'].value; 
	openLayerPopup("workListGnlCavalPopup", param);
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workListGnlCavalList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maWoResultMstrCommonDTO.wkOrId"/><!-- Key -->
<html:hidden property="maWoResultMstrCommonDTO.pmCalibStdTpId"/>
<html:hidden property="maWoResultMstrCommonDTO.wocalibgnlvalueId"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:230px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>