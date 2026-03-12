<%--===========================================================================
author  youngjoo38
version $Id:$ 
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.pm.list.action.MaPmMstrListAction" %>
<%@ page import="dream.work.pm.list.action.WorkPmListDInsPointListAction" %>
<%@ page import="dream.work.pm.list.action.WorkPmListDInsPointDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>

<!-- 점검 -->
<title><bean:message key='LABEL.pm'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">



//그리드명
var myGrid;
var pointDescAc;
function loadPage() 
{
	hideBtn("EDITCNCL");
	hideBtn("SAVE");
	initGrid();
	
// 	pointDescAc = new autoC({"maPmMstrCommonDTO.multiDesc":"description"});
// 	pointDescAc.setAcConditionMap({
//  	   "comp_no":loginUser.compNo,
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
 	  	,"pm_id":workPmListDInsPointListForm.elements['maPmMstrCommonDTO.pmId'].value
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
/**
 * 그리드 초기화
 */
function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	workPmListDInsPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = "";
        return sortColumn("workPmListDInsPointList", this, workPmListDInsPointListForm, "PMPOINTID", ind, direction);
    });
    setDragAndDrop(myGrid, "gridbox");
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); 
    myGrid.init();
    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/workPmListDInsPointList.do";
    workPmListDInsPointListForm.elements['strutsAction'].value = '<%=WorkPmListDInsPointListAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workPmListDInsPointListForm), "PMPOINTID", "Y");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_pmPointId)
{
    workPmListDInsPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = _pmPointId;
    findGridList('ReloadRow');
    workPmListDInsPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = "";
}

function getGridData() {
    const gridData = [];
    const grdObj = window.myGrid; // 전역으로 선언된 myGrid 객체 참조
    if (!grdObj) {
        console.error("그리드 객체를 찾을 수 없습니다.");
        return gridData;
    }

    // ZISMORNING, ZISDAY, ZISNIGHT 컬럼의 인덱스 가져오기
    const morningColIndex = grdObj.getColIndexById("ZISMORNING");
    const dayColIndex = grdObj.getColIndexById("ZISDAY");
    const nightColIndex = grdObj.getColIndexById("ZISNIGHT");

    if (morningColIndex === undefined || dayColIndex === undefined || nightColIndex === undefined) {
        console.error("컬럼 인덱스를 찾을 수 없습니다.");
        return gridData;
    }

    // 모든 행 데이터 가져오기
    for (let i = 0; i < grdObj.getRowsNum(); i++) {
        const rowId = grdObj.getRowId(i);
        const morningValue = grdObj.cells(rowId, morningColIndex).getValue(); // ZISMORNING 값 가져오기
        const dayValue = grdObj.cells(rowId, dayColIndex).getValue(); // ZISDAY 값 가져오기
        const nightValue = grdObj.cells(rowId, nightColIndex).getValue(); // ZISNIGHT 값 가져오기

        gridData.push({
            ZISMORNING: morningValue,
            ZISDAY: dayValue,
            ZISNIGHT: nightValue,
        });
    }

    return gridData;
}


function goSearch()
{
    if(checkValidation()) return;
    workPmListDInsPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = "";  // 검색시 Tab 이동Key Clear
    findGridList('Search');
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
    workPmListDInsPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value =  getValueById(myGrid, selectedId,'PMPOINTID');  
    
    goCommonTabPage(workPmListDInsPointListForm, <%= WorkPmListDInsPointDetailAction.DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('workPmListDInsPointDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    var pageId  = getValueById(myGrid, selectedId,'PARAM');
    openQuickTabPage(FormQueryString(workPmListDInsPointListForm), 'workPmListDInsPointDetail'); 
} 

/**
 * 생성
 */
function goCreate()
{
    createValidationCheck(myGrid, "workPmListDInsPointDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
    workPmListDInsPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = "";
    goCommonTabPage(workPmListDInsPointListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'PMPOINTID'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }

    workPmListDInsPointListForm.strutsAction.value = '<%=WorkPmListDInsPointListAction.LIST_DELETE%>';
    var url = contextPath + "/workPmListDInsPointList.do";
    
    $.post(url,FormQueryString(workPmListDInsPointListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('workPmListDInsPointDetail');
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
	
	goClose("workPmListDInsPointDetail", this);

    //set for update mark.
    setForUpdate();
    showBtn("SAVE");
    showBtn("EDITCNCL");
    hideBtn("CHANGEORDER");
    
    //Set Grid as updatable
	var url = contextPath + "/workPmListDInsPointList.do";
	var stAct = "<%=WorkPmListDInsPointListAction.EDIT_ROW %>";
	

	//URL, StrutsAction, Grid Obj, Call Back Function, Validation Rule (not_empty)
//	proGrid = setGridUpdateForColMove(url, stAct, myGrid, "afterSave");
	proGrid = setGridUpdate(url, stAct, myGrid, "afterSave");
	
	//console.log(proGrid);

	setColumnType(myGrid,"stepNum","ed"); //EDIT
}

function goSave()
{	
	//Send All Data ONce
	//console.log(proGrid);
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
	
	workPmListDInsPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = "";
	
	//Clear Update Mark for this page 
	clearUpdate(currentPageId);
	
	//Make Page as Normal
	setForNormal();
}


/**
 * Excel Export
 */
function goExcel()
{
   // excelAction(myGrid);
    workPmListDInsPointListForm.elements['maPmMstrCommonDTO.pmPointId'].value = "";
    excelServerAction("workPmListDInsPointList", workPmListDInsPointListForm);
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
	workPmListDInsPointListForm.strutsAction.value = '<%=WorkPmListDInsPointListAction.LIST_INPUT%>';
 	var url = contextPath + "/workPmListDInsPointList.do";
 	
    $.post(url,FormQueryString(workPmListDInsPointListForm), function(_data){
     	goSearch();
    });
}



</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workPmListDInsPointList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maPmMstrCommonDTO.pmPointId"/><!-- Key -->
<html:hidden property="maPmMstrCommonDTO.pmId"/>
<html:hidden property="maPmMstrCommonDTO.workNumber"/>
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

