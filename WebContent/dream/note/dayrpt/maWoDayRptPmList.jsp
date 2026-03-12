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
function loadPage() 
{
	initGrid();
	
	pmiRstAc = new autoC({"maWoDayRptPmListDTO.multiDesc":"description"});
	pmiRstAc.setAcConditionMap({
		"comp_no":loginUser.compNo
//  	  	,"dept_id":parent.M$('maWoDayRptDetailDTO.deptId').value
//  	  	,"dept_desc":parent.M$('maWoDayRptDetailDTO.deptDesc').value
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
//  	  	,"dept_id":parent.M$('maWoDayRptDetailDTO.deptId').value
//  	  	,"dept_desc":parent.M$('maWoDayRptDetailDTO.deptDesc').value
 	  	,"eqloc_id":loginUser.eqLocId
		,"eqloc_desc":loginUser.eqLocDesc
 	 	,"start_date":parent.M$('maWoDayRptDetailDTO.startDate').value
 	 	,"end_date":parent.M$('maWoDayRptDetailDTO.endDate').value
 	 	,"wrkDayRptId":M$('maWoDayRptCommonDTO.wrkDayRptId').value 
 	 	,"param1":"RINS"
 	});
	pmiSchedAc.setTable("PMISCHED");
	pmiSchedAc.setAcResultMap({
        "maWoDayRptPmListDTO.multiSchedKey":"PMINSID"
    });
	pmiSchedAc.setMultiSelect(true);   // <<------Enable Multi Select Function (Must not enable in Detail Page)
	pmiSchedAc.init();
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
		goOpen(rowId);
	});
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
        maWoDayRptPmListForm.elements['maWoDayRptPmListDTO.wrkDayRptPmId'].value = "";
        return sortColumn("maWoDayRptRInsPmList", this, maWoDayRptPmListForm, "WRKDAYRPTPMID", ind, direction);
    });
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox") }); 
	myGrid.init();
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		selectedId = rowId;
	});
	setHeader(myGrid, "gridbox"); // grid, grid id, callBack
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
	form.elements['workPmiCommonDTO.pminslistId'].value = getValueById(myGrid, selectedId,'PMINSID');
	form.elements['workCalPmRInsPeriodCommonDTO.pmInsSchedId'].value = getValueById(myGrid, selectedId,'PMINSID');
	
	goCommonTabPage(form, <%= WorkPmiDetailAction.WORK_PMI_DETAIL_INIT %>, pageId,beforePageId);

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
  	var pageId = getValueById(myGrid, selectedId, "PARAM");
  	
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
function goAddpmrslt()
{
	//Open LOV for AC
    pmiRstAc.openLov();
}

function goAddpmsched()
{
	//Open LOV for AC
    pmiSchedAc.openLov();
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

    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>