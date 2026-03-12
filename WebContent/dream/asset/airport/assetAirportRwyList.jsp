<%--===========================================================================
항공등화시설정보
author  kim21017
version $Id: assetAirportRwyList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.asset.airport.action.AssetAirportRwyListAction" %>
<%@ page import="dream.asset.airport.action.AssetAirportRwyDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 항공등화시설정보 -->
<title><bean:message key='TAB.assetAirportRwyList'/></title>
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
		goTabPage("assetAirportRwyDetail");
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
	if (assetAirportRwyListForm.elements['assetAirportCommonDTO.airportId'].value == '') return;
	var form = document.assetAirportRwyListForm;	
	form.strutsAction.value = '<%=AssetAirportRwyListAction.AIRPORT_LIST_FIND %>';
	
	var url = contextPath + "/assetAirportRwyList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(assetAirportRwyListForm), "AIRPORTRWYID");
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
	var form = document.assetAirportRwyListForm;
	form.elements['assetAirportRwyListDTO.airportrwyId'].value = getValueById(myGrid, selectedId,'AIRPORTRWYID');
	goCommonTabPage(form, <%= AssetAirportRwyDetailAction.AIRPORT_DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_airportrwyId)
{
	assetAirportRwyListForm.elements['assetAirportRwyListDTO.airportrwyId'].value = _airportrwyId;
	findGridList('ReloadRow');
	assetAirportRwyListForm.elements['assetAirportRwyListDTO.airportrwyId'].value = "";
}

/**
 * 상세열기
 */
function goOpen(){
	goTabPage('assetAirportRwyDetail');
}

function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
 	if(selectedId == null) return;

 	var form = document.assetAirportRwyListForm;	
	form.strutsAction.value = '<%=AssetAirportRwyDetailAction.AIRPORT_DETAIL_INIT %>';
 	openQuickTabPage(FormQueryString(assetAirportRwyListForm), "assetAirportRwyDetail"); 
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
  	createValidationCheck(myGrid, "assetAirportRwyDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	assetAirportRwyListForm.elements['assetAirportRwyListDTO.airportrwyId'].value = "";
	goCommonTabPage(assetAirportRwyListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'AIRPORTRWYID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined") return;if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	assetAirportRwyListForm.strutsAction.value = '<%=AssetAirportRwyListAction.AIRPORT_LIST_DELETE%>';
	var url = contextPath + "/assetAirportRwyList.do";
	
	$.post(url,FormQueryString(assetAirportRwyListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('assetAirportRwyDetail',this);
   	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/assetAirportRwyList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="assetAirportCommonDTO.airportId"/><!-- Key -->
<html:hidden property="assetAirportCommonDTO.airportCode"/><!-- Key -->
<html:hidden property="assetAirportRwyListDTO.airportrwyId"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>