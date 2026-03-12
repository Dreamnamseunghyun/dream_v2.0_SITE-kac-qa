<%--===========================================================================
비행검사 item  목록
author  kim21017
version $Id: workFinsEquipList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="common.tree.action.TreeAction" %>
<%@ page import="enhance.kac.fins.action.WorkFinsEquipListAction" %>
<%@ page import="enhance.kac.fins.action.WorkFinsEquipDetailAction" %>
<%@ page import="enhance.kac.fins.action.WorkFinsDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<title><bean:message key='LABEL.buyReq'/></title>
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
var equipDescAc;
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goTabPage("workFinsEquipDetail");
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	
	equipDescAc = new autoC({"workFinsEquipListDTO.multiDesc":"description"});
	equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo,
 	  "eqctg_type":"MC",
 	  "eqloc_id":workFinsEquipListForm.elements['workFinsCommonDTO.eqlocId'].value
 	   });
	equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
        "workFinsEquipListDTO.multiKey":"equip_id"
    });
    equipDescAc.setMultiSelect(true);   // <<------Enable Multi Select Function (Must not enable in Detail Page)
    equipDescAc.init();
    
	setHeader(myGrid, "gridbox"); // grid, grid id, callBack
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	findGridList('Search');
}

/**
 * gird find
 */
function findGridList(sheetAction)
{
	if (workFinsEquipListForm.elements['workFinsCommonDTO.finslstId'].value == '') return;
	
	var form = document.workFinsEquipListForm;	
	form.strutsAction.value = '<%=WorkFinsEquipListAction.BUY_ITEM_LIST_FIND%>'; 

	var url = contextPath + "/workFinsEquipList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workFinsEquipListForm), "FINSEQLSTID");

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
	var form = document.workFinsEquipListForm;
	form.elements['workFinsEquipListDTO.finsEqLstId'].value = getValueById(myGrid, selectedId,'FINSEQLSTID');
    
	goCommonTabPage(form, <%= WorkFinsEquipDetailAction.BUY_ITEM_DETAIL_INIT %>, "workFinsEquipDetail");
	
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_finsEqLstId)
{
	workFinsEquipListForm.elements['workFinsEquipListDTO.finsEqLstId'].value = _finsEqLstId;
	findGridList('ReloadRow');
	workFinsEquipListForm.elements['workFinsEquipListDTO.finsEqLstId'].value = "";
}
/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('workFinsEquipDetail');
}

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "workFinsEquipDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	workFinsEquipListForm.elements['workFinsEquipListDTO.finsEqLstId'].value = "";
	goCommonTabPage(workFinsEquipListForm, '', pageId);
}
 

/**
 * Excel Export
 */
function goExcel()
{
    excelAction(myGrid);
}

/**
 * 설비설정 추가 버튼 클릭 시
 */
function goSelectequip()
{
	//Open LOV for AC
    equipDescAc.openLov();
}


/**
 * Return Selected multi Keys as rtnValueArr[0]
 */
function setAcLovValue(rtnValueArr, acInputName)
{
	//Make Ajax Code..Here.
	$('[name="workFinsEquipListDTO.multiKey"]').val(rtnValueArr[0]); //Multi Selected Key Setting
	
	afterSetValue();
}

/**
 * 팝업 값 선택 후 DB INSERT
 */
function afterSetValue(lovType,rtnValue)
{
	workFinsEquipListForm.strutsAction.value = '<%=WorkFinsEquipListAction.BUY_ITEM_LIST_INPUT%>';
	var url = contextPath + "/workFinsEquipList.do";
	
    $.post(url,FormQueryString(workFinsEquipListForm), function(_data){
    	goSearch()
    });
}

/**
 * 삭제
 */
 function goDelete()
 {
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'FINSEQLSTID', 'FINSLSTID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	workFinsEquipListForm.strutsAction.value = '<%=WorkFinsEquipListAction.BUY_ITEM_LIST_DELETE%>';
	var url = contextPath + "/workFinsEquipList.do";
	
    $.post(url,FormQueryString(workFinsEquipListForm)+delArray , function(_data){
    	afterDelete();
    });
 }

function afterDelete(){
	goClose('workFinsEquipDetail');
	//goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workFinsEquipList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workFinsCommonDTO.finslstId"/><!-- Key -->
<html:hidden property="workFinsCommonDTO.eqlocId"/><!-- Key -->
<html:hidden property="workFinsEquipListDTO.finsEqLstId"/><!-- Detail Key -->
<html:hidden property="workFinsEquipListDTO.multiDesc"/><!-- MultiSelect Desc -->
<html:hidden property="workFinsEquipListDTO.multiKey"/><!-- MultiSelect Key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" >
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>