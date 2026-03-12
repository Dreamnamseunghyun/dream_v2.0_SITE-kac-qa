<%--===========================================================================
항공안전무선시설
author  kim21017
version $Id: assetAirportSafetyList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.asset.airport.action.AssetAirportSafetyListAction" %>
<%@ page import="dream.asset.airport.action.AssetAirportSafetyDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 항공안전무선시설 -->
<title><bean:message key='TAB.assetAirportSafetyList'/></title>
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
		goTabPage("assetAirportSafetyDetail");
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
	if (assetAirportSafetyListForm.elements['assetAirportCommonDTO.airportId'].value == '') return;
	var form = document.assetAirportSafetyListForm;	
	form.strutsAction.value = '<%=AssetAirportSafetyListAction.AIRPORT_LIST_FIND %>';
	
	var url = contextPath + "/assetAirportSafetyList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(assetAirportSafetyListForm), "AIRPORTLANDINGID");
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
	var form = document.assetAirportSafetyListForm;
	form.elements['assetAirportSafetyListDTO.airportLandingId'].value = getValueById(myGrid, selectedId,'AIRPORTLANDINGID');
	goCommonTabPage(form, <%= AssetAirportSafetyDetailAction.AIRPORT_DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_airportLandingId)
{
	assetAirportSafetyListForm.elements['assetAirportSafetyListDTO.airportLandingId'].value = _airportLandingId;
	findGridList('ReloadRow');
	assetAirportSafetyListForm.elements['assetAirportSafetyListDTO.airportLandingId'].value = "";
}

/**
 * 상세열기
 */
function goOpen(){
	goTabPage('assetAirportSafetyDetail');
}

function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
 	if(selectedId == null) return;

 	var form = document.assetAirportSafetyListForm;	
	form.strutsAction.value = '<%=AssetAirportSafetyDetailAction.AIRPORT_DETAIL_INIT %>';
 	openQuickTabPage(FormQueryString(assetAirportSafetyListForm), "assetAirportSafetyDetail"); 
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
  	createValidationCheck(myGrid, "assetAirportSafetyDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	assetAirportSafetyListForm.elements['assetAirportSafetyListDTO.airportLandingId'].value = "";
	goCommonTabPage(assetAirportSafetyListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'AIRPORTLANDINGID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined") return;if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	assetAirportSafetyListForm.strutsAction.value = '<%=AssetAirportSafetyListAction.AIRPORT_LIST_DELETE%>';
	var url = contextPath + "/assetAirportSafetyList.do";
	
	$.post(url,FormQueryString(assetAirportSafetyListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('assetAirportSafetyDetail',this);
   	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/assetAirportSafetyList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="assetAirportCommonDTO.airportId"/><!-- Key -->
<html:hidden property="assetAirportCommonDTO.airportCode"/><!-- Key -->
<html:hidden property="assetAirportSafetyListDTO.airportLandingId"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>