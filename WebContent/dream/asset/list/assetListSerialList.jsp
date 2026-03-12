<%--===========================================================================
설비제원(스펙)
author  kim21017
version $Id: assetListSerialList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.asset.list.action.AssetListSerialListAction" %>
<%@ page import="dream.asset.list.action.AssetListSerialDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 설비제원 -->
<title><bean:message key='TAB.assetListSerialList'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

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

var myGrid;
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goTabPage("assetListSerialDetail");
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
	if (assetListSerialListForm.elements['maEqMstrCommonDTO.equipId'].value == '') return;
	var form = document.assetListSerialListForm;	
	form.strutsAction.value = '<%=AssetListSerialListAction.ASSET_LIST_TCYCLE_LIST_FIND %>';
	
	var url = contextPath + "/assetListSerialList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(assetListSerialListForm), "inEquipId");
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
	var form = document.assetListSerialListForm;
	 
	form.elements['assetListSerialListDTO.equipId'].value = getValueById(myGrid, selectedId,'inEquipId');
	goCommonTabPage(form, <%= AssetListSerialDetailAction.ASSET_LIST_TCYCLE_DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_equipId)
{
	assetListSerialListForm.elements['assetListSerialListDTO.inEquipId'].value = _equipId;
	findGridList('ReloadRow');
	assetListSerialListForm.elements['assetListSerialListDTO.inEquipId'].value = "";
}

/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('assetListSerialDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    assetListSerialListForm.elements['assetListSerialListDTO.equipId'].value = getValueById(myGrid, selectedId, 'inEquipId');
    assetListSerialListForm.elements['strutsAction'].value = '<%=AssetListSerialDetailAction.ASSET_LIST_TCYCLE_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(assetListSerialListForm), "assetListSerialDetail"); 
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
  	createValidationCheck(myGrid, "assetListSerialDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	assetListSerialListForm.elements['assetListSerialListDTO.equipId'].value = "";
	goCommonTabPage(assetListSerialListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'EQPMCYCLEID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined") return;if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	assetListSerialListForm.strutsAction.value = '<%=AssetListSerialListAction.ASSET_LIST_TCYCLE_LIST_DELETE%>';
	var url = contextPath + "/assetListSerialList.do";
	
	$.post(url,FormQueryString(assetListSerialListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('assetListSerialDetail',this);
   	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/assetListSerialList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maEqMstrCommonDTO.equipId"/><!-- Key -->
<html:hidden property="maEqMstrCommonDTO.equipDesc"/>
<html:hidden property="maEqMstrCommonDTO.deptId" />
<html:hidden property="assetListSerialListDTO.equipId"/>
<html:hidden property="assetListSerialListDTO.inEquipId"/>
<html:hidden property="assetListSerialListDTO.wopartSerialId"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>