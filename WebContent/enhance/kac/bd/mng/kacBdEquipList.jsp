<%--===========================================================================
설비Notam 설비 목록
author  kim21017
version $Id: kacBdEquipList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.bd.mng.action.KacBdEquipListAction" %>
<%@ page import="enhance.kac.bd.mng.action.KacBdEquipDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 청소설비 -->
<title><bean:message key='TAB.kacBdEquipList'/></title>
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
		goTabPage("kacBdEquipDetail");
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
	if (kacBdEquipListForm.elements['kacBdCommonDTO.bdlstId'].value == '') return;
	
	var form = document.kacBdEquipListForm;	
	form.strutsAction.value = '<%=KacBdEquipListAction.BD_EQ_LIST_FIND %>';
	
	var url = contextPath + "/kacBdEquipList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(kacBdEquipListForm), "BDEQUIPID");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_bdEquipId)
{
	if(isNull(kacBdEquipListForm.elements['kacBdCommonDTO.bdlstId'].value))
		kacBdEquipListForm.elements['kacBdCommonDTO.bdlstId'].value = kacBdEquipListForm.elements['kacBdDetailDTO.bdlstId'].value;
	kacBdEquipListForm.elements['kacBdCommonDTO.bdEquipId'].value = _bdEquipId;
	findGridList('ReloadRow');
	kacBdEquipListForm.elements['kacBdCommonDTO.bdEquipId'].value = "";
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
	var form = document.kacBdEquipListForm;
	 
	form.elements['kacBdCommonDTO.bdEquipId'].value = getValueById(myGrid, selectedId,'BDEQUIPID');
	goCommonTabPage(form, <%= KacBdEquipDetailAction.BD_EQ_DETAIL_INIT %>, pageId);
}


/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('kacBdEquipDetail');
}

 
  /**
   * 생성
   */
 function goCreate()
 {
  	createValidationCheck(myGrid, "kacBdEquipDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	kacBdEquipListForm.elements['kacBdCommonDTO.bdEquipId'].value = "";
	goCommonTabPage(kacBdEquipListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'isDelCheck', 'BDEQUIPID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	kacBdEquipListForm.strutsAction.value = '<%=KacBdEquipListAction.BD_EQ_LIST_DELETE%>';
	var url = contextPath + "/kacBdEquipList.do";
	
	$.post(url,FormQueryString(kacBdEquipListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('kacBdEquipDetail',this);
   	//goSearch();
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
<html:form action="/kacBdEquipList">
<html:hidden property="strutsAction"/>
<html:hidden property="kacBdCommonDTO.bdlstId"/><!-- Key -->
<html:hidden property="kacBdCommonDTO.bdEquipId"/>
<html:hidden property="kacBdDetailDTO.bdlstId"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>