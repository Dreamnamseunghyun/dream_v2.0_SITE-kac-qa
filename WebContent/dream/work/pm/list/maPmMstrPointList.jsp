<%--===========================================================================
검사항목
author  jung7126
version $Id: maPmMstrPointList.jsp,v 1.1 2015/12/03 01:45:27 jung7126 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.pm.list.action.MaPmMstrPointListAction" %>
<%@ page import="dream.work.pm.list.action.MaPmMstrPointDetailAction" %>
<%@ page import="dream.work.pm.std.action.LovStdPointListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 검사항목 -->
<title><bean:message key='LABEL.maPmMstrPointList'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
var pointDescAc;
function loadPage() 
{
	hideBtn("EDITCNCL");
	hideBtn("SAVE");
	initGrid();
	
// 	pointDescAc = new autoC({"maPmMstrCommonDTO.multiDesc":"description"});
// 	pointDescAc.setAcConditionMap({
//  	   "comp_no":loginUser.compNo,
//  	  "pm_id":maPmMstrPointListForm.elements['maPmMstrCommonDTO.pmId'].value
/*  	  "eqctg_type":"MC",
 	  "eqloc_id":workFinsEquipListForm.elements['maPmMstrCommonDTO.eqlocId'].value */
//  	   });
// 	pointDescAc.setTable("TASTWRKPOINT");
// 	pointDescAc.setAcResultMap({
//         "maPmMstrCommonDTO.multiKey":"stwrk_point_id"
//     });
// 	pointDescAc.setMultiSelect(true);   // <<------Enable Multi Select Function (Must not enable in Detail Page)
// 	pointDescAc.init();

	pointDescAc = new autoC({"maPmMstrCommonDTO.multiDesc":"description"});
	pointDescAc.setAcConditionMap({
		"comp_no":loginUser.compNo
 	  	,"pm_id":maPmMstrPointListForm.elements['maPmMstrCommonDTO.pmId'].value
/*  	  "eqctg_type":"MC",
 	  "eqloc_id":workFinsEquipListForm.elements['maPmMstrCommonDTO.eqlocId'].value */
 	   });
	pointDescAc.setTable("TAPMPOINT");
	pointDescAc.setAcResultMap({
        "maPmMstrCommonDTO.multiKey":"stwrkpointid"
    });
	pointDescAc.setMultiSelect(true);   // <<------Enable Multi Select Function (Must not enable in Detail Page)
	pointDescAc.init();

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
		goTabPage("maPmMstrPointDetail");
	});
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
        maPmMstrPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = "";
        return sortColumn("maPmMstrPointList", this, maPmMstrPointListForm, "PMPOINTID", ind, direction);
    });
	setDragAndDrop(myGrid, "gridbox");
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id, callBack
}

/**
 * 표준항목선택
 */
function goCopy()
{
    var param = "strutsAction="+'<%=LovStdPointListAction.LOV_STDPOINT_DEFAULT%>'+
    "&lovStdPointListDTO.pmId="+maPmMstrPointListForm.elements['maPmMstrCommonDTO.pmId'].value;
    
    openLayerPopup("lovStdPointList", param);
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	maPmMstrPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = "";
    findGridList('Search');   
}

function findGridList(sheetAction)
{
	//id에 값이 없는경우 Grid 조회를 하지않기 위해 return 한다.
	if (maPmMstrPointListForm.elements['maPmMstrCommonDTO.pmId'].value == '') return;
	
	var form = document.maPmMstrPointListForm;	
	form.strutsAction.value = '<%=MaPmMstrPointListAction.PM_MSTR_POINT_LIST_FIND %>';
	
	var url = contextPath + "/maPmMstrPointList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maPmMstrPointListForm), "PMPOINTID", "Y");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_pmPointId)
{
	maPmMstrPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = _pmPointId;
	findGridList('ReloadRow');
	maPmMstrPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = "";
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
	var form = document.maPmMstrPointListForm;
	 
	form.elements['maPmMstrCommonDTO.pmPointId'].value = getValueById(myGrid, selectedId,'PMPOINTID');
	goCommonTabPage(form, <%= MaPmMstrPointDetailAction.PM_MSTR_POINT_DETAIL_INIT %>, pageId);
}


/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('maPmMstrPointDetail');
}

 /**
  * 생성
  */
  function goCreate(){
	//수정중 확인
	if(checkIsUpdate(document)) return;

	//이미 신규생성 페이지가 열려 있다면... confirm
	if(!ckCreate('maPmMstrPointDetail', this))
	{
		myGrid.addRow("","",0);
	}
		
 	maPmMstrPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = "";
 	goCommonTabPage(maPmMstrPointListForm, '', "maPmMstrPointDetail");
 }
 
  /**
   * 생성
   */
 function goCreate()
 {
  	createValidationCheck(myGrid, "maPmMstrPointDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	maPmMstrPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = "";
	goCommonTabPage(maPmMstrPointListForm, '', pageId);
 }
 
 /**
  * 삭제
  */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'isDelCheck', 'pmPointId'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	maPmMstrPointListForm.strutsAction.value = '<%=MaPmMstrPointListAction.PM_MSTR_POINT_LIST_DELETE%>';
	var url = contextPath + "/maPmMstrPointList.do";
	
	$.post(url,FormQueryString(maPmMstrPointListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('maPmMstrPointDetail',this);
   	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

/**
 * 순서변경
 */
function goChangeorder()
{	
	hideBtn("EXCEL");
	hideBtn("SETTING");
	
	editRow(myGrid);	
	goClose("maPmMstrPointDetail", this);

    //set for update mark.
    setForUpdate();
    showBtn("SAVE");
    showBtn("EDITCNCL");
    hideBtn("CHANGEORDER");
    
    //Set Grid as updatable
	var url = contextPath + "/maPmMstrPointList.do";
	
	var param = '<%=MaPmMstrPointListAction.EDIT_ROW %>'+
    "&maPmMstrCommonDTO.pmId="+maPmMstrPointListForm.elements['maPmMstrCommonDTO.pmId'].value;
	

	//URL, StrutsAction, Grid Obj, Call Back Function, Validation Rule (not_empty)
	proGrid = setGridUpdate(url, param, myGrid, "afterSave");
	
	setColumnType(myGrid,"stepNum","ed"); //EDIT
}

function goSave()
{	
	//Send All Data ONce
	proGrid.sendData();
}

/**
 * 수정모드 취소 
 */
function goEditcncl()
{
	editcnclRow(myGrid);
	
	afterSave();
}

/**
 * After Edit
 */
function afterSave()
{
	
	showBtn("EXCEL");
	showBtn("SETTING");
	hideBtn("EDITCNCL");
    showBtn("CHANGEORDER");
    hideBtn("SAVE");
	afterEditRow(myGrid);
	

	//Search
	goSearch();
	
	maPmMstrPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = "";
	
	//Clear Update Mark for this page 
	clearUpdate(currentPageId);
	
	//Make Page as Normal
	setForNormal();
}


//detail EquipId 가져오기
function getEquipId(){
	   return parent.M$('maPmMstrDetailDTO.equipId').value;
}
/**
 * 엑셀 다운.
 */
function goExcel()
{
	// excelAction(myGrid);
    maPmMstrPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = "";
    excelServerAction("maPmMstrPointList", maPmMstrPointListForm);

}
 
function goStdchselect()
{
	//Open LOV for AC
	pointDescAc.openLov();
}
 
/**
 * Return Selected multi Keys as rtnValueArr[0]
 */
function setAcLovValue(rtnValueArr, acInputName)
{
 	//Make Ajax Code..Here.
 	$('[name="maPmMstrCommonDTO.multiKey"]').val(rtnValueArr[0]); //Multi Selected Key Setting
 	
 	afterSetValue();
}

/**
 * 팝업 값 선택 후 DB INSERT
 */
function afterSetValue(lovType,rtnValue)
{
	maPmMstrPointListForm.strutsAction.value = '<%=MaPmMstrPointListAction.PM_MSTR_LIST_INPUT%>';
 	var url = contextPath + "/maPmMstrPointList.do";
 	
    $.post(url,FormQueryString(maPmMstrPointListForm), function(_data){
     	goSearch();
    });
}

function goUpdatecheck()
{
	maPmMstrPointListForm.strutsAction.value = '<%=MaPmMstrPointListAction.PM_MSTR_POINT_LIST_UPDATECHECK%>';
	var url = contextPath + "/maPmMstrPointList.do";
	
	$.post(url,FormQueryString(maPmMstrPointListForm) , function(_data){
		afterCheck();
	});
}

/**
 * 검색 클릭시 호출
 */
function afterCheck()
{
	alertMessage1('<bean:message key="MESSAGE.CMSG104"/>');
	
	maPmMstrPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = "";
    findGridList('Search');   
}

function afterUpdate()
{
	
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maPmMstrPointList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maPmMstrCommonDTO.pmId"/><!-- Key -->
<html:hidden property="maPmMstrCommonDTO.pmPointId"/>
<html:hidden property="maPmMstrCommonDTO.equipId"/>
<html:hidden property="maPmMstrCommonDTO.multiDesc"/><!-- MultiSelect Desc -->
<html:hidden property="maPmMstrCommonDTO.multiKey"/><!-- MultiSelect Key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>