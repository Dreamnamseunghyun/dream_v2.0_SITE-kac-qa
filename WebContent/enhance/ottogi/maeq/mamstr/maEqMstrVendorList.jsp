<%--===========================================================================
설비거래처
author  kim21017
version $Id: maEqMstrVendorList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.ottogi.maeq.mamstr.action.MaEqMstrVendorListAction" %>
<%@ page import="enhance.ottogi.maeq.mamstr.action.MaEqMstrVendorDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 설비거래처 -->
<title><bean:message key='TAB.maEqMstrVendorList'/></title>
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
		goTabPage("maEqMstrVendorDetail");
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
	if (maEqMstrVendorListForm.elements['maEqMstrCommonDTO.equipId'].value == '') return;
	
	var form = document.maEqMstrVendorListForm;	
	form.strutsAction.value = '<%=MaEqMstrVendorListAction.EQ_MSTR_VENDOR_LIST_FIND %>';
	
	var url = contextPath + "/maEqMstrVendorList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maEqMstrVendorListForm), "EQVENDORID");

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
	var form = document.maEqMstrVendorListForm;
	 
	form.elements['maEqMstrVendorListDTO.eqVendorId'].value = getValueById(myGrid, selectedId,'EQVENDORID');
	goCommonTabPage(form, <%= MaEqMstrVendorDetailAction.EQ_MSTR_VENDOR_DETAIL_INIT %>, pageId);
}


/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('maEqMstrVendorDetail');
}

 /**
  * 엑셀 다운.
  */
  function goExcel()
  {
  	excelAction(myGrid);
  }
  /** 
   * 수정된 그리드 1건을 다시 조회한다.
   */
  function findGridRow(_eqVendorId)
  {
	maEqMstrVendorListForm.elements['maEqMstrVendorListDTO.eqVendorId'].value = _eqVendorId;
  	findGridList('ReloadRow');
  	maEqMstrVendorListForm.elements['maEqMstrVendorListDTO.eqVendorId'].value= "";
  }
  /**
   * 생성
   */
 function goCreate()
 {
  	createValidationCheck(myGrid, "maEqMstrVendorDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	maEqMstrVendorListForm.elements['maEqMstrVendorListDTO.eqVendorId'].value = "";
	goCommonTabPage(maEqMstrVendorListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'EQVENDORID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	maEqMstrVendorListForm.strutsAction.value = '<%=MaEqMstrVendorListAction.EQ_MSTR_VENDOR_LIST_DELETE%>';
	var url = contextPath + "/maEqMstrVendorList.do";
	
	$.post(url,FormQueryString(maEqMstrVendorListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('maEqMstrVendorDetail',this);
   	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maEqMstrVendorList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maEqMstrCommonDTO.equipId"/><!-- Key -->
<html:hidden property="maEqMstrVendorListDTO.eqVendorId"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>