<%--===========================================================================
업무일지 - PM 리스트
author  kim21017
version $Id: maWoDayRptPmList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.note.dayrpt.action.MaWoDayRptPmListAction" %> 
<%@ page import="dream.work.pmi.list.action.WorkPmiDetailAction" %>
<%@ page import="dream.work.pm.list.action.WorkPmiDInsDetailAction" %>  
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- PM 리스트 -->
<title><bean:message key='TAB.maWoDayRptPmList'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var pmiRstAc, pmiSchedAc;
var beforePageId,selectedEqId;
var totalHeaderCount = 0 ;
function loadPage() 
{
	//hideBtn('ADDPMRSLT');
	initGrid();
	
	pmiRstAc = new autoC({"maWoDayRptPmListDTO.multiDesc":"description"});
	pmiRstAc.setAcConditionMap({
		"comp_no":loginUser.compNo
 	  	//,"dept_id":parent.M$('maWoDayRptDetailDTO.deptId').value
 	  	//,"dept_desc":parent.M$('maWoDayRptDetailDTO.deptDesc').value
 	  	,"eqloc_id":loginUser.eqLocId
		,"eqloc_desc":loginUser.eqLocDesc
 	 	,"start_date":parent.M$('maWoDayRptDetailDTO.startDate').value
 	 	,"end_date":parent.M$('maWoDayRptDetailDTO.endDate').value
 	 	,"wrkDayRptId":M$('maWoDayRptCommonDTO.wrkDayRptId').value
 	 	,"param1":parent.parent.M$('maWoDayRptCommonDTO.workKindGrp').value
 	});
	pmiRstAc.setTable("PMIRESULT");
	pmiRstAc.setAcResultMap({
        "maWoDayRptPmListDTO.multiKey":"PMINSID"
    });
	pmiRstAc.setMultiSelect(true);   // <<------Enable Multi Select Function (Must not enable in Detail Page)
	pmiRstAc.init();
	
	pmiSchedAc = new autoC({"maWoDayRptPmListDTO.multiSchedDesc":"description"});
	pmiSchedAc.setAcConditionMap({
		"comp_no":loginUser.compNo
 	  	//,"dept_id":parent.M$('maWoDayRptDetailDTO.deptId').value
 	  	//,"dept_desc":parent.M$('maWoDayRptDetailDTO.deptDesc').value
 	  	,"eqloc_id":loginUser.eqLocId
		,"eqloc_desc":loginUser.eqLocDesc
 	 	,"start_date":parent.M$('maWoDayRptDetailDTO.startDate').value
 	 	,"end_date":parent.M$('maWoDayRptDetailDTO.endDate').value
 	 	,"wrkDayRptId":M$('maWoDayRptCommonDTO.wrkDayRptId').value
 	 	,"param1":parent.parent.M$('maWoDayRptCommonDTO.workKindGrp').value
 	});
	pmiSchedAc.setTable("PMISCHED");
	pmiSchedAc.setAcResultMap({
        "maWoDayRptPmListDTO.multiSchedKey":"PMINSID"
    });
	pmiSchedAc.setMultiSelect(true);   // <<------Enable Multi Select Function (Must not enable in Detail Page)
	pmiSchedAc.init();
}

function setCounter(grdObj, gridId, _custom){
	grdObj.setAwaitedRowHeight(30); //Important For Smart Rendering ..to apply custom Css, it must be changed.
	var totCnt = $('#'+gridId).val();
	
	if(totCnt < grdObj.getRowsNum() && totCnt == 0) totCnt = grdObj.getRowsNum();
	
	if($('#'+gridId).next().is('.grid_footer'))
  	{  		
  		$('#'+gridId).next().html("");
  		$('#'+gridId).next().append("Total : <strong>"+setNumberFormat(grdObj.getRowsNum())+"/"+setNumberFormat(totCnt)+"</strong>");
  		
  		//Title Sublist Count
  		if(parent.$('#'+currentPageId+'_tabList > .ac_menu'))
  		{
  			var titleObj = parent.$('#'+currentPageId+'_tabList > .ac_menu');
  			var titleHtml = titleObj.html();

  			if(titleHtml && titleHtml.indexOf(" (") != "-1") titleHtml = titleHtml.substring(0,titleHtml.indexOf(" ("));

  			titleObj.html(titleHtml+" ("+setNumberFormat(totalHeaderCount)+")");
  		}
  		
  		var msgTop = 0;
  		var offset;
  		var _curHeight = _gridHeightArray[currentPageId+"."+gridId]+30;
  		var _rowHeight = (grdObj.getRowsNum() + 1)*30 + 30;

  		if(typeof _curHeight == "undefined") _curHeight = 4*30 + 30;

  		if(DECORATOR_NAME == "innerTabPage" && _curHeight >= _rowHeight && !_custom)
  		{  			
  			//console.log("gridHeight:"+gridHeight);
  			$('#'+gridId).css("height",_rowHeight+"px");
  			grdObj.setSizes();

  			if(typeof resizeTabFrame == "function") resizeTabFrame(0);
  		}
  		else if(DECORATOR_NAME == "innerTabPage" && grdObj.getRowsNum() < 3 && _custom) //?
  		{
  			//Math.round(Integer.parseInt(height)) * 30 + 50;
  			var gridHeight = (grdObj.getRowsNum() + 1)*30 + 60;
  			
  			//console.log("gridHeight:"+gridHeight);
  			$('#'+gridId).css("height",gridHeight+"px");
  			grdObj.setSizes();

  			if(typeof resizeTabFrame == "function") resizeTabFrame(20);
  		}
  		else
        {
           $('#'+gridId).css("height",_curHeight+"px");
           grdObj.setSizes();

           if(typeof resizeTabFrame == "function") 
              setTimeout(function() {
               resizeTabFrame();
            }, 150);
        }
  	}
  	else
  	{
  		$('#'+gridId).parent().append("<div class='grid_footer'>Total : <strong>"+setNumberFormat(grdObj.getRowsNum())+"</strong></div>");

  		for(var i = 0; grdObj.getColumnsNum() > i; i++)
  		{
  			//console.log(i+"    "+grdObj.getColType(i));
  			if(grdObj.getColType(i) == "ron") grdObj.setNumberFormat("0,000",i,".",",");
  			else if(grdObj.getColType(i) == "dhxCalendar")
  			{

  				myGrid.setDateFormat("%Y%m%d","%Y%m%d");
  				if(currentPageId != "maWoMonthSchedList" && currentPageId != "maWoYearSchedList"
					 && currentPageId != "workCalPmcMonthList" && currentPageId != "workCalPmcYearList"&& currentPageId != "workCalPmInsApprWorkList"
 	  					 && currentPageId != "workCalPmRInsMonthList" && currentPageId != "workCalPmRInsYearList"
 	  						&& currentPageId != "workCalPmFuncInsYearList" && currentPageId != "workCalPmFuncInsMonthList"
 	  							&& currentPageId != "workCalPmFInsYearList" && currentPageId != "workCalPmFInsMonthList")
  				{	
  					myGrid.enableEditEvents(false,false,false);
  				}
  			}
  		}

  	}
}

function setHeaderCount(total_header_count)
{
	totalHeaderCount = total_header_count;
}

function afterDisable()
{
	showBtn("ADDPMRSLT");
	showBtn("pdf");
	showBtn("pmwo");
	showBtn("excel");
	showBtn("setting");
}

var myGrid;
var selectedId;
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		selectedEqId = rowId;
        selectedId = rowId;
		goOpen(rowId);
	});
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
        maWoDayRptPmListForm.elements['maWoDayRptPmListDTO.wrkDayRptPmId'].value = "";
        return sortColumn("maWoDayRptRInsPmList", this, maWoDayRptPmListForm, "WRKDAYRPTPMID", ind, direction);
    });
	myGrid.attachEvent("onXLE",function(grdObj,count){ 
		setCounter(grdObj,"gridbox");
		
		const bdColIndex = grdObj.getColIndexById("POINTRSLTSTATUSDESC"); // pointRsltStatusDesc의 인덱스
		const checkTypeColIndex  = grdObj.getColIndexById("CHECKTYPE"); 
		const resultValColIndex = grdObj.getColIndexById("RESULTVAL"); 
		
    	if (bdColIndex !== undefined ) {
        	for (let i = 0; i < grdObj.getRowsNum(); i++) {
            	
        		const rowId = grdObj.getRowId(i); // 현재 행의 ID
            	
        		const isBd = grdObj.cells(rowId, bdColIndex).getValue(); // 해당 셀 값 가져오기

	            // 값이 "이상"이면 스타일 적용
	            if (isBd === "이상[NoGood]") {
	                grdObj.setCellTextStyle(rowId, bdColIndex, "color: red; font-weight: bold;");
	            }
        	}
    	}
		
    	if (bdColIndex !== undefined && checkTypeColIndex !== undefined) {
        	for (let i = 0; i < grdObj.getRowsNum(); i++) {
        		const rowId = grdObj.getRowId(i); // 현재 행의 ID
            	const isBd = grdObj.cells(rowId, bdColIndex).getValue(); // 상단에서 정의된 PM_POINT_RSLT_STATUS
	            const isVal = grdObj.cells(rowId, checkTypeColIndex).getValue(); // checkType 값	            

	            if (isBd === "이상[NoGood]" && isVal === "수치[Numeric]") {
	            	grdObj.setCellTextStyle(rowId, resultValColIndex, "color: red; font-weight: bold;"); // resultVal 컬럼의 셀 스타일 변경
	            }
        	}
    	} 
    	
    	// 그룹화 기능 추가
        groupAndHideRows(grdObj, [
            'ISDELCHECK',
            'WKORDATE',
            'WORKNUMBER',
            'EQUIPDESC',
            'DESCRIPTION',
            'PMSCHEDSTATUS',        
            'RSLTSTATUS',
            'EMPDESC'
        ]);

	}); 

	myGrid.init();
	setHeader(myGrid, "gridbox"); // grid, grid id, callBack
}


//그룹화 및 숨김 처리 함수
function groupAndHideRows(grid, columnIds) {
    let previousKey = null; // 이전 행의 키 저장
    var groupCount = grid.getRowsNum();

    for (let i = 0; i < grid.getRowsNum(); i++) {
        const rowId = grid.getRowId(i);
        let currentKey = ""; // 현재 행의 키 생성

        // 현재 행의 모든 컬럼 값을 키로 결합
        columnIds.forEach(function(columnId) {
            const colIndex = grid.getColIndexById(columnId);
            if (colIndex !== undefined) {
                currentKey += grid.cells(rowId, colIndex).getValue() + "|";
            }
        });

        // 이전 키와 현재 키 비교
        if (currentKey === previousKey) {
            // 키가 동일하면 숨김 처리
            columnIds.forEach(function(columnId) {
                const colIndex = grid.getColIndexById(columnId);
                if (colIndex !== undefined) {
                    const cell = grid.cells(rowId, colIndex);
                    //cell.setValue('&nbsp;'); // 빈 값으로 설정 (레이아웃 유지)
                    //cell.cell.style.visibility = "hidden"; // 숨김 처리
                    cell.cell.style.opacity = "0"; // 셀 내용을 투명하게 처리
                }
            });
            groupCount--;
        } else {
            // 키가 다르면 현재 키를 이전 키로 업데이트
            previousKey = currentKey;
        }
    }
  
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
	var form = document.maWoDayRptPmListForm;
	
	if(pageId == "workPmiRInsDetail")
	{
		form.elements['workPmiCommonDTO.pminslistId'].value = getValueById(myGrid, selectedId,'PMINSID');
		form.elements['workCalPmRInsPeriodCommonDTO.pmInsSchedId'].value = getValueById(myGrid, selectedId,'PMINSID');
		
		goCommonTabPage(form, <%= WorkPmiDetailAction.WORK_PMI_DETAIL_INIT_RPT %>, pageId,beforePageId);	
	} 
	else if(pageId == "workPmiDInsDetail")
	{
		form.elements['workPmiDInsCommonDTO.pmInsDListId'].value = getValueById(myGrid, selectedId,'PMINSID');
// 		form.elements['workCalPmRInsPeriodCommonDTO.pmInsSchedId'].value = getValueById(myGrid, selectedId,'PMINSID');
		
		goCommonTabPage(form, <%= WorkPmiDInsDetailAction.DETAIL_INIT_RPT %>, pageId,beforePageId);
	}

	beforePageId = pageId;
}

/**
 * 상세열기
 */
function goOpen(rowId)
{
	var param  = getValueById(myGrid, rowId,'PARAM2');
	goTabPage(param);
}

/**
 * 상세열기 버튼
 */
function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
	if(selectedId == null) return;

	var pageId  = getValueById(myGrid, selectedId,'PARAM2');
	openQuickTabPage(FormQueryString(maWoDayRptPmListForm), pageId); 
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
	if (maWoDayRptPmListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value == '') return;
	
	var form = document.maWoDayRptPmListForm;	
	form.strutsAction.value = '<%=MaWoDayRptPmListAction.LIST_FIND %>';
	
	var url = contextPath + "/maWoDayRptPmList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maWoDayRptPmListForm), "PMINSID", "Y");

}

/**
 * 엑셀 다운.
 */
function goExcel()
{
 	excelAction(myGrid);
}

/**
 * Pm 상세 열기
 */
function goPmwo()
{ 
  	if(selectedId == "undefined" || selectedId == "") return;
  	
  	var pmInsId = getValueById(myGrid, selectedId, "PMINSID");
    // var pageId = getValueById(myGrid, selectedId, "PARAM");
    var pageId = getValueById(myGrid, selectedId, "PARAM2");

    openPmwo2(pmInsId, pageId);

    /* pagdId 가 kac와 맞지 않아 openPmwo2에서 재정의.

    var url   = contextPath + "/"+pageId+".do";

	var popWidth = 1010;
	var popHeight = 640;

    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";

    var param;
    if(pageId == "workPmiDetail")
    {
    	param = "strutsAction=1001&workPmiCommonDTO.pminslistId=" + pmInsId;
    }
    else if(pageId == "workPmiDInsDetail")
    {
    	param = "strutsAction=1001&workPmiDInsCommonDTO.pmInsDListId=" + pmInsId;
    }
    else if(pageId == "workListPtrlResultMstrDetail")
    {
    	param = "strutsAction=1001&workListPtrlResultCommonDTO.pmPtrlRsltListId=" + pmInsId;
    }

    openWindowWithPost(url, "PMINS_DETAIL", param, pos);

    */
}

function openPmwo2(_pmInsId, _pageId)
{
    switch(_pageId){
        case "workPmiDInsDetail":
            var _param = "strutsAction=8001&workPmiDInsCommonDTO.pmInsDListId="+_pmInsId;
            openQuickTabPage(_param, _pageId);
            break;
        case "workPmiRInsDetail":
            var _param = "strutsAction=8001&workPmiCommonDTO.pminslistId="+_pmInsId;
            openQuickTabPage(_param, _pageId);
            break;
        case "workPmiFuncInsDetail":
            var _param = "strutsAction=8001&workPmiCommonDTO.pminslistId="+_pmInsId;
            openQuickTabPage(_param, _pageId);
            break;
        default: // do nothing
            break;
    }
}

/**
 * 삭제
 */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'isDelCheck', 'WRKDAYRPTPMID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	
	maWoDayRptPmListForm.strutsAction.value = '<%=MaWoDayRptPmListAction.LIST_DELETE%>';
	var url = contextPath + "/maWoDayRptPmList.do";
	$.post(url,FormQueryString(maWoDayRptPmListForm)+delArray , function(_data){
   		afterDelete();
   	});
}

function afterDelete(){
	goSearch();
  	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

/**
 *  pm추가 버튼 클릭 시
 */
/* 
 * 
 */
 function goAddpmrslt()
{
	if(parent.checkIsUpdate(document)){
		// 저장후 사용하세요.
		alertMessage1("<bean:message key='MESSAGE.MSG0036'/>");
	}else{
		//Open LOV for AC
	    pmiRstAc.openLov();
	}
}

function goAddpmsched()
{
	if(parent.checkIsUpdate(document)){
		// 저장후 사용하세요.
		alertMessage1("<bean:message key='MESSAGE.MSG0036'/>");
	}else{
		//Open LOV for AC
	    //pmiSchedAc.openLov();
		testAc.openLov();
	}
}

/**
 * Return Selected multi Keys as rtnValueArr[0]
 */
function setAcLovValue(rtnValueArr, acInputName)
{
	if("maWoDayRptPmListDTO.multiDesc" == acInputName)
	{
		//Make Ajax Code..Here.
		$('[name="maWoDayRptPmListDTO.multiKey"]').val(rtnValueArr[0]); //Multi Selected Key Setting
	}
	else if("maWoDayRptPmListDTO.multiSchedDesc" == acInputName)
	{
		//Make Ajax Code..Here.
		$('[name="maWoDayRptPmListDTO.multiKey"]').val(rtnValueArr[0]); //Multi Selected Key Setting
	}

	afterSetValue(acInputName);
}

/**
 * 팝업 값 선택 후 DB INSERT
 */
function afterSetValue(acInputName)
{
	maWoDayRptPmListForm.strutsAction.value = '<%=MaWoDayRptPmListAction.LIST_INPUT%>';
	var url = contextPath + "/maWoDayRptPmList.do";
	
    $.post(url,FormQueryString(maWoDayRptPmListForm), function(_data){
    	goSearch()
    });
    <%-- 
	if("maWoDayRptPmListDTO.multiDesc" == acInputName)
	{		
		maWoDayRptPmListForm.strutsAction.value = '<%=MaWoDayRptPmListAction.LIST_INPUT%>';
		var url = contextPath + "/maWoDayRptPmList.do";
		
	    $.post(url,FormQueryString(maWoDayRptPmListForm), function(_data){
	    	goSearch()
	    });
	}
	else if("maWoDayRptPmListDTO.multiSchedDesc" == acInputName)
	{
		//Input Schedule Values 
		alert("스케줄이닷!!!");
	} --%>
}



function goPdf()
{
	var ifm = getParentIframe("maWoDayRptRInsDetail");
    var wrkdayrptType=parent.maWoDayRptDetailForm.elements['maWoDayRptDetailDTO.wrkdayrptType'].value;
    if(wrkdayrptType!='STOPEQ'||wrkdayrptType==''||wrkdayrptType==null)
    {
    	alertMessage1('<bean:message key="MESSAGE.MSG0541"/>');
    	return;
    }
 
	
   var wrkdayrptId=maWoDayRptPmListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value;
   openUbiReport("eqStopReport", "compNo="+loginUser.compNo+"&wrkdayrptId="+wrkdayrptId); 
} 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maWoDayRptPmList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maWoDayRptCommonDTO.wrkDayRptId" />
<html:hidden property="maWoDayRptPmListDTO.wrkDayRptPmId" />
<html:hidden property="maWoDayRptPmListDTO.pmType" />
<html:hidden property="maWoDayRptPmListDTO.multiDesc"/><!-- MultiSelect Desc -->
<html:hidden property="maWoDayRptPmListDTO.multiKey"/><!-- MultiSelect Key -->

<html:hidden property="maWoDayRptPmListDTO.multiSchedDesc"/>
<html:hidden property="maWoDayRptPmListDTO.multiSchedKey"/>

<html:hidden property="workPmiCommonDTO.pminslistId" />
<html:hidden property="workCalPmRInsPeriodCommonDTO.pmInsSchedId" />

<html:hidden property="workPmiDInsCommonDTO.pmInsDListId" />


    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>