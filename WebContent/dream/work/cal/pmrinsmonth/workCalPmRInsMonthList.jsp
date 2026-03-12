<%--===========================================================================
월간작업일정 - 목록
author  kim21017
version $Id: workCalPmRInsMonthList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.cal.pmrinsmonth.action.WorkCalPmRInsMonthListAction" %>
<%@ page import="intf.kac.app.action.IntfAppAction"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%@ page import="common.bean.MwareConfig"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId());
	String appAsUrl = MwareConfig.getAppAsopenurl();
%>
<html>
<head>
<!-- 예방작업일정 -->
<title><bean:message key='MENU.WORKCALPMRINSMONTH'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->

<script language="javascript">
<!--//
//그리드명
var myGrid, proGrid, selectedId;
/** 자동완성 변수 */
var deptAc;
var equipDescAc;
var eqLocDescAc;
var eqCtgTypeAc;
var mainMngAc;
var wkCtrDescAc;
var subMngAc;
function loadPage()
{
	workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.workKindGrp'].value = "RINS";
	//부서
// 	workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterDeptId'].value    = loginUser.filterDeptId;
// 	workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterDeptDesc'].value  = loginUser.filterDeptDesc;
	//년월
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterYyyymm'].value = dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);

	if(loginUser.eqLocId!='null'){
		workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqLocId'].value = loginUser.eqLocId;
		workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
	}
    if(loginUser.wkctrId!='null'){
    	workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterWkCtrId'].value = loginUser.wkctrId;
    	workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterWkCtrDesc'].value = loginUser.wkctrDesc;
	}
    if(loginUser.eqCtgTypeId!='null'){
    	workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqCtgTypeId'].value = loginUser.eqCtgTypeId;
    	workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqCtgTypeDesc'].value = loginUser.eqCtgTypeDesc;
	}
    initGrid();

    deptAc = new autoC({"workCalPmRInsMonthCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "workCalPmRInsMonthCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();

    equipDescAc = new autoC({"workCalPmRInsMonthCommonDTO.filterEquipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
        "workCalPmRInsMonthCommonDTO.filterEquipId":"equip_id"
    });
    equipDescAc.init();

    eqLocDescAc = new autoC({"workCalPmRInsMonthCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "workCalPmRInsMonthCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();

    eqCtgTypeAc = new autoC({"workCalPmRInsMonthCommonDTO.filterEqCtgDesc":"full_desc"});
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "workCalPmRInsMonthCommonDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();

	//법정설비여부  AC
    acSysDesc("workCalPmRInsMonthCommonDTO.filterIsLawEq","workCalPmRInsMonthCommonDTO.filterIsLawEq","IS_USE",true);

    mainMngAc = new autoC({"workCalPmRInsMonthCommonDTO.filterMainMngName":"emp_name"});
    mainMngAc.setAcDisplay("EMP_NAME");
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "workCalPmRInsMonthCommonDTO.filterMainMngId":"emp_id"
    });
    mainMngAc.init();

    wkCtrDescAc = new autoC({"workCalPmRInsMonthCommonDTO.filterWkCtrDesc":"description"});
    wkCtrDescAc.setAcDisplay("DESCRIPTION");
    wkCtrDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    wkCtrDescAc.setTable("TAWKCTR");
    wkCtrDescAc.setAcResultMap({
        "workCalPmRInsMonthCommonDTO.filterWkCtrId":"wkctr_id"
    });
    wkCtrDescAc.init();

	//설비유형  AC
    acSysDesc("workCalPmRInsMonthCommonDTO.filterEqCtgTypeDesc","workCalPmRInsMonthCommonDTO.filterEqCtgTypeId","EQCTG_TYPE");

    subMngAc = new autoC({"workCalPmRInsMonthCommonDTO.filterSubMngName":"emp_name"});
    subMngAc.setAcDisplay("EMP_NAME");
    subMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    subMngAc.setTable("TAEMP");
    subMngAc.setAcResultMap({
        "workCalPmRInsMonthCommonDTO.filterSubMngId":"emp_id"
    });
    subMngAc.init();

	//주기구분  AC
    acSysDesc("workCalPmRInsMonthCommonDTO.filterPeriodTypeDesc","workCalPmRInsMonthCommonDTO.filterPeriodType","PERIOD_TYPE");
	
    /**작업종류*/
    acSysDesc("workCalPmRInsMonthCommonDTO.filterWoTypeDesc","workCalPmRInsMonthCommonDTO.filterWoTypeId","WO_TYPE");
    /** 작업분류*/
    acSysDesc("workCalPmRInsMonthCommonDTO.filterWorkKindDesc","workCalPmRInsMonthCommonDTO.filterWorkKindId","WORK_KIND");
    
    acSysDesc("workCalPmRInsMonthCommonDTO.filterIsStopEq","workCalPmRInsMonthCommonDTO.filterIsStopEq","IS_USE");
}


/*작업종류 선택후 실행*/
function afterAutoCmpt(code)
{
    if(code=="workCalPmRInsMonthCommonDTO.filterWoTypeDesc")
    {
        var listType2 = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("workCalPmRInsMonthCommonDTO.filterPmTypeDesc","workCalPmRInsMonthCommonDTO.filterPmTypeId",listType2);
    }
}


/*작업종류 선택후 실행*/
function afterSetValue(lovType)
{
    if(lovType=="WO_TYPE")
    {
        var listType2 = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("workCalPmRInsMonthCommonDTO.filterPmTypeDesc","workCalPmRInsMonthCommonDTO.filterPmTypeId",listType2);
    }
}

/**
 * 그리드 초기화
 */
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');

	myGrid.enableSmartRendering(true,500);
	myGrid.enableEditEvents(true,false,false);
	myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
		workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.pmInsSchedId'].value = "";
		return sortColumn("workCalPmRInsMonthList", this, workCalPmRInsMonthListForm, "pmInsSchedId", ind, direction);
	});
	myGrid.attachEvent("onBeforeSelect",function(rowId, state){

		selectedId = rowId;
		var status 		= getValueById(myGrid, rowId, "WOSTATUS");
		var pmStatus 	= getValueById(myGrid, rowId, "PMSTATUSCODE");
	    var index 		= getIndexById(myGrid, "SCHEDDATE");
		if(pmStatus == "C" || pmStatus == "S") //완료되거나 스케줄 확정되면 스케줄 변화안됨.
		{
			 //disable
			 myGrid.cells(rowId,index).setDisabled(true);
			// return false;
		}
		else
		{
			 myGrid.cells(rowId,index).setDisabled(false);
			// return true;
		}
		return true;
	});
	//수정시 icon유지...
	 /* myGrid.attachEvent("onEditCell", function(stage,rId,cInd,nValue,oValue){

		if(typeof oValue == "object")
		{
			var year   = oValue.getFullYear();
			var month = oValue.getMonth() + 1;
			var date = oValue.getDate();

			if (month < 10)
			{
				month = "0" + month;
			}
			if (date < 10)
			{
				date = "0" + date;
			}
			oValue = year+"-"+month+"-"+date;
		}

		if (stage==2 && myGrid.getColType(cInd) == "dhxCalendar" && nValue.substring(0,10) != oValue.substring(0,10))
		{//if cell editor is closed
			myGrid.cells(rId, cInd).setValue(nValue + "<img src=\"common/images/ma/b_calendar.png\" style=\"width:13px;display:inline;float:right;position:relative;\">");
			return true;//mandatory
		}

		return true;//mandatory
	});  */
	//시간 숨기기
	myGrid.attachEvent("onCalendarShow", function(myCal,rId,colInd){
		myCal.hideTime();
		//setCalendar(myCal, rId, colInd);
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();
	myGrid.setDateFormat("%Y-%m-%d");

	setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 일정일괄변경
 */
function goChangesched()
{
	var pmInsSchedId = getSelectedRowsVal(myGrid, 'ISDELCHECK', 'PMINSSCHEDID');
 	
	if(typeof pmInsSchedId == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	
	var param = "strutsAction=0";
	param += "&" + "workCalPmRInsChangeSchedDTO.pmInsSchedId="+pmInsSchedId;
	
	openLayerPopup("workCalPmRInsChangeSched", param);
}

function goSave()
{
	proGrid.sendData();
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(yyyymmdd,deptId,deptDesc,eqLocId,eqLocDesc,eqCtgId,eqCtgDesc,mainMngId,mainMngName,subMngId,subMngName,plfTypeId,plfTypeDesc,equipId,equipDesc,pmNo,isLawEq,type,wkCtrId,wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc
		,cycle, periodType, periodTypeDesc)
{
    var url = contextPath + "/workCalPmRInsMonthList.do";
    workCalPmRInsMonthListForm.elements['strutsAction'].value = '<%=WorkCalPmRInsMonthListAction.MONTH_SCHED_LIST_FIND%>';
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.yyyymmdd'].value     = yyyymmdd;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.schedType'].value    = type;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.deptId'].value       = deptId;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.deptDesc'].value     = deptDesc;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.eqLocId'].value      = eqLocId;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.eqLocDesc'].value    = eqLocDesc;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.eqCtgId'].value      = eqCtgId;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.eqCtgDesc'].value    = eqCtgDesc;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.eqCtgTypeId'].value  = eqCtgTypeId;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.eqCtgTypeDesc'].value= eqCtgTypeDesc;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.mainMngId'].value    = mainMngId;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.mainMngName'].value  = mainMngName;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.subMngId'].value     = subMngId;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.subMngName'].value   = subMngName;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.plfTypeId'].value    = plfTypeId;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.plfTypeDesc'].value  = plfTypeDesc;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.wkCtrId'].value      = wkCtrId;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.wkCtrDesc'].value    = wkCtrDesc;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.equipId'].value      = equipId;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.equipDesc'].value    = equipDesc;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.isLawEq'].value      = isLawEq;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.pmNo'].value         = pmNo;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.cycle'].value        = cycle;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.periodType'].value   = periodType;
    workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.periodTypeDesc'].value= periodTypeDesc;

   /*  myGrid.clearAll(); setLoading("gridbox");
    $.post(url,FormQueryString(workCalPmRInsMonthListForm), function(_data){
    	myGrid.parse(_data,"js");
    }); */

    doGridAction("Search", myGrid, "gridbox", url, FormQueryString(workCalPmRInsMonthListForm),"pmInsSchedId","Y");
}

/**
 * 저장후 리스트만 재조회
 */
 function searchList(){
	var url = contextPath + "/workCalPmRInsMonthList.do";
    workCalPmRInsMonthListForm.elements['strutsAction'].value = '<%=WorkCalPmRInsMonthListAction.MONTH_SCHED_LIST_FIND%>';

    myGrid.clearAll(); setLoading("gridbox");
    $.post(url,FormQueryString(workCalPmRInsMonthListForm), function(_data){
    	myGrid.parse(_data,"js");
    });
}
/**
 * 월간작업일정 조회
 */
function findSchedList(){
	var url = contextPath + "/workCalPmRInsMonthList.do";
	workCalPmRInsMonthListForm.elements['strutsAction'].value = '<%=WorkCalPmRInsMonthListAction.MONTH_SCHED_FIND%>';
	//myGrid.clearAll(); setLoading("gridbox");
	setModal();
	$.post(url,FormQueryString(workCalPmRInsMonthListForm), function(_data){
		afterFindSched(_data);
		closeModal();
    });

}
/**
 * 월간일정 세팅
 */
 function afterFindSched(data){
	var day    = parseXmlDoc(data, 'ARR0');
	var week   = parseXmlDoc(data, 'ARR1');
	var dow    = parseXmlDoc(data, 'ARR2');
	var pCnt   = parseXmlDoc(data, 'ARR3');
	var sCnt   = parseXmlDoc(data, 'ARR4');
	var cCnt   = parseXmlDoc(data, 'ARR5');

	var deptId      = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterDeptId'].value;
	var deptDesc    = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterDeptDesc'].value;
	var eqLocId     = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqLocId'].value;
	var eqLocDesc   = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqLocDesc'].value;
	var eqCtgId     = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqCtgId'].value;
	var eqCtgDesc   = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqCtgDesc'].value;
	var eqCtgTypeId = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqCtgTypeId'].value;
	var eqCtgTypeDesc= workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqCtgTypeDesc'].value;
	var mainMngId   = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterMainMngId'].value;
	var mainMngName = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterMainMngName'].value;
	var subMngId    = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterSubMngId'].value;
	var subMngName  = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterSubMngName'].value;
	var plfTypeId   = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterPlfTypeId'].value;
	var plfTypeDesc = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterPlfTypeDesc'].value;
	var wkCtrId     = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterWkCtrId'].value;
	var wkCtrDesc   = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterWkCtrDesc'].value;
	var equipId     = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEquipId'].value;
	var equipDesc   = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEquipDesc'].value;
	var isLawEq     = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterIsLawEq'].value;
	var pmNo        = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterPmNo'].value;
	var cycle       = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterCycle'].value;
	var periodType  = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterPeriodType'].value;
	var periodTypeDesc= workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterPeriodTypeDesc'].value;

	document.getElementById("month_title").innerText = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterYyyymm'].value;
	/**
	*달력초기화
	*/
	for(var i=1;i<=6;i++){
		for(var j=1;j<=7;j++){
			document.getElementById("TD"+i+"_"+j).innerHTML = "";
		}
	}

	for(var i=0;i<day.length;i++){
		var dd;
		if(day[i].substr(6, 1)=="0")dd = day[i].substr(7, 1);
		else dd = day[i].substr(6, 2);

		var todayStyleStr = "date_box";
		if(day[i]==getToday().replace(/\-/gi, ""))todayStyleStr = "date_box date_today";
		var backWoStyleStr = "psc_box";
		if(Number(cCnt[i])<Number(sCnt[i])&&Number(day[i]) < Number(getToday().replace(/\-/gi, ""))) backWoStyleStr = "psc_box psc_unc";

		var str = "<div class='"+todayStyleStr+"'>"+dd+"</div>"
				+"<div class='"+backWoStyleStr+"'><span class='p'><a href='javascript:findGridList("+'"'+day[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
								+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
								+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
								+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
								+'"'+isLawEq+'"'+", "+'"P"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+", "
								+'"'+cycle+'"'+", "+'"'+periodType+'"'+", "+'"'+periodTypeDesc+'"'+");'>"+pCnt[i]+"</a></span> / "
				+ "<span class='s'><a href='javascript:findGridList("+'"'+day[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
								+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
								+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
								+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
								+'"'+isLawEq+'"'+", "+'"S"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+", "
								+'"'+cycle+'"'+", "+'"'+periodType+'"'+", "+'"'+periodTypeDesc+'"'+");'>"+sCnt[i]+"</a></span> / "
				+ "<span class='c'><a href='javascript:findGridList("+'"'+day[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
								+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
								+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
								+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
								+'"'+isLawEq+'"'+", "+'"C"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+", "
								+'"'+cycle+'"'+", "+'"'+periodType+'"'+", "+'"'+periodTypeDesc+'"'+");'>"+cCnt[i]+"</a></span>"
				+ "</div>";
				document.getElementById("TD"+week[i]+"_"+dow[i]).innerHTML = str;
	}
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	if(checkValidation()) return;
	
	workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.pmInsSchedId'].value = "";	// 검색시 Tab 이동Key Clear
	workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.yyyymmdd'].value = "";	// 검색시 Tab 이동Key Clear
	findSchedList();

    var url = contextPath + "/workCalPmRInsMonthList.do";
	proGrid = setGridUpdate(url, '<%=WorkCalPmRInsMonthListAction.MONTH_SCHED_CHANGE%>', myGrid, "findSchedList");
}

function goPmstd()
{
	if(selectedId == "undefined" || selectedId == "") return;

	//strutsAction[0]=1001
	//workCalPmRInsMonthCommonDTO.pmId[0]=4522
	var fileName = getValueById(myGrid, selectedId, "PARAM");
	var pmId     = getValueById(myGrid, selectedId, "PMID");

	var url   = contextPath + "/"+fileName+".do";

	var popWidth = 1010;
	var popHeight = 640;

    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";

    //var param = "strutsAction=1001&workCalPmRInsMonthCommonDTO.pmId="+ pmId;
    var param = "strutsAction=1001&maPmMstrCommonDTO.pmId="+ pmId;

    openWindowWithPost(url, "PM_DETAIL", param, pos);
}

/**
 * 엑셀 다운.
 */
 function goExcel()
 {
 	//excelAction(myGrid);
	 workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.pmInsSchedId'].value = "";
	    excelServerAction("workCalPmRInsMonthList", workCalPmRInsMonthListForm );
 }

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "workCalPmRInsMonthDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.pmInsSchedId'].value = "";
	goCommonTabPage(workCalPmRInsMonthListForm, '', pageId);
}

/**
 * 삭제
 */
 function goDelete(){
	//myGrid에 1(2번째)번에 체크가 되어있으면 2번 데이터 가져오기
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'PMINSSCHEDID'); //Grid, check box column seq, pk column seq
	//체크된게 없으면 return
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	var selSplit = paramSelSplit(getSelectRows(myGrid, 'ISDELCHECK', 'PMSTATUSCODE'));
 	
	for(var i=0; i<selSplit.length; i++)
	{
		if(selSplit[i] == "C")
		{
			alertMessage1("완료한 점검은 삭제되지 않습니다.");
		}
	}
	
  	workCalPmRInsMonthListForm.strutsAction.value = '<%=WorkCalPmRInsMonthListAction.MONTH_SCHED_LIST_DELETE%>';
  	var url = contextPath + "/workCalPmRInsMonthList.do";

  	$.post(url,FormQueryString(workCalPmRInsMonthListForm)+delArray , function(_data){
    	afterDelete();
    });
  }

function afterDelete(){
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
  }

 /**
  * 월별 확정
  */
function goFixMonthly(){
	if(workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.yyyymmdd'].value == '') {
		alertMessage1('<bean:message key="MESSAGE.MSG0246"/>');
		return;
	}
	
	dhtmlx.confirm('<bean:message key="MESSAGE.MSG045"/>', function(result){
		if(result){
			setModal('<bean:message key="MESSAGE.MSG0083"/>');
			workCalPmRInsMonthListForm.strutsAction.value = '<%=WorkCalPmRInsMonthListAction.MONTH_SCHED_MONTHLY_SCHEDULED%>';
		  	var url = contextPath + "/workCalPmRInsMonthList.do";

		  	$.post(url,FormQueryString(workCalPmRInsMonthListForm) , function(_data){
		  		afterFixMonthly();
		    });
		}
	});
}
 
function afterFixMonthly(){
	closeModal();
	goClose('workCalPmRInsMonthDetail');
	goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG044"/>');
}
/**
 * 일별 확정
 */
function goFix(){
	//myGrid에 1(2번째)번에 체크가 되어있으면 2번 데이터 가져오기
	 var fixArray = getSelectRows(myGrid, 'ISDELCHECK', 'PMINSSCHEDID'); //Grid, check box column seq, pk column seq

	//체크된게 없으면 return
	 if(typeof fixArray == "undefined"){
			alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
			return;
		}

	dhtmlx.confirm('<bean:message key="MESSAGE.MSG045"/>', function(result){
		if(result){
			setModal('<bean:message key="MESSAGE.MSG0083"/>');
			workCalPmRInsMonthListForm.strutsAction.value = '<%=WorkCalPmRInsMonthListAction.MONTH_SCHED_DAILY_SCHEDULED%>';
		 	var url = contextPath + "/workCalPmRInsMonthList.do";

		 	$.post(url,FormQueryString(workCalPmRInsMonthListForm)+fixArray , function(_data){
		   	afterFix();
		   });
		}
	});
}

function afterFix(){
	closeModal();
	goSearch();
	searchList();
	alertMessage1('<bean:message key="MESSAGE.MSG044"/>');
}

/**
 * 정기점검계획(월간)
 */
 function goBdreport()
{
	var dayArray=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterYyyymm'].value.split('-');
	var year=dayArray[0];
	var month=dayArray[1];
	
	var deptId=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterDeptId'].value;
    var pmNo=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterPmNo'].value;
    var equipId=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEquipId'].value;
    var eqLocId=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqLocId'].value;
    var eqCtgId=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqCtgId'].value;
    var isLawEq=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterIsLawEqId'].value;
    var mainMngId=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterMainMngId'].value;
    var subMngId=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterSubMngId'].value;
    var eqCtgType=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqCtgTypeId'].value;
    var wkctrId=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterWkCtrId'].value;
    var woType=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterWoTypeId'].value;
    var pmType=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterPmTypeId'].value;
    var workKind=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterWorkKindId'].value;
    var periodType=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterPeriodType'].value;
    var cycle=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterCycle'].value;
    var locDesc=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqLocDesc'].value;
    
    //openUbiReport("periodMonth", "month="+month+"&year="+year+"&compNo="+loginUser.compNo+"&deptId="+deptId+"&pmNo="+pmNo+"&equipId="+equipId+"&eqLocId="+eqLocId+"&eqCtgId="+eqCtgId+"&isLawEq="+isLawEq+"&mainMngId="+mainMngId+"&subMngId="+subMngId+"&eqCtgType="+eqCtgType+"&wkctrId="+wkctrId+"&woType="+woType+"&pmType="+pmType+"&workKind="+workKind+"&periodType="+periodType+"&cycle="+cycle);
    openUbiReport("planMonthFins", "MONTH="+month+"&YEAR="+year+"&locDesc="+locDesc+"&compNo="+loginUser.compNo+"&deptId="+deptId+"&pmNo="+pmNo+"&equipId="+equipId+"&eqLocId="+eqLocId+"&eqCtgId="+eqCtgId+"&isLawEq="+isLawEq+"&mainMngId="+mainMngId+"&subMngId="+subMngId+"&eqCtgType="+eqCtgType+"&wkctrId="+wkctrId+"&woType="+woType+"&pmType="+pmType+"&workKind="+workKind+"&periodType="+periodType+"&cycle="+cycle);
} 

 /**
  * 정기점검실적(월간)
  */
  function goCompreport()
 {
 	var dayArray=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterYyyymm'].value.split('-');
 	var year=dayArray[0];
 	var month=dayArray[1];
 	
 	var deptId=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterDeptId'].value;
     var pmNo=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterPmNo'].value;
     var equipId=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEquipId'].value;
     var eqLocId=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqLocId'].value;
     var eqCtgId=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqCtgId'].value;
     var isLawEq=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterIsLawEqId'].value;
     var mainMngId=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterMainMngId'].value;
     var subMngId=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterSubMngId'].value;
     var eqCtgType=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqCtgTypeId'].value;
     var wkctrId=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterWkCtrId'].value;
     var woType=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterWoTypeId'].value;
     var pmType=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterPmTypeId'].value;
     var workKind=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterWorkKindId'].value;
     var periodType=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterPeriodType'].value;
     var cycle=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterCycle'].value;
     var locDesc=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqLocDesc'].value;
     
     //openUbiReport("periodMonth", "month="+month+"&year="+year+"&compNo="+loginUser.compNo+"&deptId="+deptId+"&pmNo="+pmNo+"&equipId="+equipId+"&eqLocId="+eqLocId+"&eqCtgId="+eqCtgId+"&isLawEq="+isLawEq+"&mainMngId="+mainMngId+"&subMngId="+subMngId+"&eqCtgType="+eqCtgType+"&wkctrId="+wkctrId+"&woType="+woType+"&pmType="+pmType+"&workKind="+workKind+"&periodType="+periodType+"&cycle="+cycle);
     openUbiReport("compMonthFins", "MONTH="+month+"&YEAR="+year+"&locDesc="+locDesc+"&compNo="+loginUser.compNo+"&deptId="+deptId+"&pmNo="+pmNo+"&equipId="+equipId+"&eqLocId="+eqLocId+"&eqCtgId="+eqCtgId+"&isLawEq="+isLawEq+"&mainMngId="+mainMngId+"&subMngId="+subMngId+"&eqCtgType="+eqCtgType+"&wkctrId="+wkctrId+"&woType="+woType+"&pmType="+pmType+"&workKind="+workKind+"&periodType="+periodType+"&cycle="+cycle);
 }

 function goApprpop()
 {
// 	var equipId = getValueById(myGrid, selectedEqId, "EQUIPID");
    
    var url   = contextPath + "/maWoDayRptRInsList.do";
    var popWidth = 1010;
    var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
    
    var param = "isDecoratorName=popupPage"+
                "&maWoDayRptCommonDTO.strutsAction=";
    //post 전송
    openWindowWithPost(url, "WODAY_RPT_LIST", param, pos);
 }

 /*
  *  특별점검일추가  
  */
function goCreate()
{
 	var param = "strutsAction=0&maPmMstrCommonDTO.workKindGrp=RINS&popupWidth=800";
 	openLayerPopup("maPmMstrPopup", param);
}
 
function goAppintf()
{	
	if(checkValidation()) return;
	
	var dayArray=workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterYyyymm'].value.split('-');
	var year=dayArray[0];
	var month=dayArray[1];
	var eqloc = workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqLocDesc'].value;
	var arr = eqloc.split('>');
	var subject = arr[arr.length-1].trim()+' 예방점검계획서(월간)';
	var documentId = "CalYear"+getToday()+" "+getTime()+"_"+workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqLocId'].value+"_"+arr[arr.length-1].trim();
	
	workCalPmRInsMonthListForm.strutsAction.value = '<%=IntfAppAction.INTF_APP_REQ%>';
  	var url = contextPath + "/intfApp.do";
  	
    var param ="strutsAction=" + '<%=IntfAppAction.INTF_APP_REQ%>' +
    "&" + "intfAppDTO.subject=" + subject +
    "&" + "intfAppDTO.creator=" + loginUser.empName +
    "&" + "intfAppDTO.documentType=" + "workCalPmRInsMonthList" +
    "&" + "intfAppDTO.documentID=" + documentId + 
    "&" + "intfAppDTO.reportNameArr=planMonthFins" +
    "&" + "intfAppDTO.arg=" + "strutsAction#0#compNo#"+loginUser.compNo
    	+ "#eqlocId#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqLocId'].value
   		+ "#YEAR#" + year
   		+ "#MONTH#" + month
   		+ "#deptId#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterDeptId'].value
   		+ "#locDesc#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqLocDesc'].value
   		+ "#equipId#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEquipId'].value
   		+ "#pmNo#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterPmNo'].value
   		+ "#eqCtgId#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqCtgId'].value
   		+ "#isLawEq#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterIsLawEqId'].value
   		+ "#mainMngId#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterMainMngId'].value
   		+ "#subMngId#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterSubMngId'].value
   		+ "#eqCtgType#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterEqCtgTypeId'].value
   		+ "#wkctrId#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterWkCtrId'].value
   		+ "#woType#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterWoTypeId'].value
   		+ "#pmType#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterPmTypeId'].value
   		+ "#workKind#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterWorkKindId'].value
   		+ "#periodType#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterPeriodType'].value
   		+ "#cycle#" + workCalPmRInsMonthListForm.elements['workCalPmRInsMonthCommonDTO.filterCycle'].value;
	
    XMLHttpPostVal(url, param, 'afterApp');
}

function afterApp(ajaxXmlDoc)
{
	code = parseXmlDoc(ajaxXmlDoc, 'DESC');
	//XML 결과값 1은 정상
	if(code[0]=="0")
	{
	    var url   = "<%=appAsUrl%>";

	    var popWidth = 650;
	    var popHeight = 600;

	    // pop up이 중앙에 위치하게 한다.
	    var TopPosition  = (screen.height/2 - popHeight/2);
	    var LeftPosition = (screen.width/2 - popWidth/2);

	    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
	              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
	    pos = pos + ",toolbar=no, scrollbars=no, status=no";
	    
	    var user ="<%=user.getUserNo()%>";
	    var param = "?" + "userID=" + user +
	                "&" + "docID=" + code[1]; 
   
	     //alert(url+param);
	    window.open(url + param, "", pos);
	}
	else
	{
		//인터페이스에 에러가 있습니다. 관리자에게 확인해주세요.
		alertMessage1('<bean:message key="MESSAGE.CMSG103"/>');
        return;
	}
}
 
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/workCalPmRInsMonthList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.pmInsSchedId"/><!-- Key -->
<html:hidden property="workCalPmRInsMonthCommonDTO.filterDeptId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.yyyymmdd"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.schedType"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.deptId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.deptDesc"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.eqLocId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.eqLocDesc"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.eqCtgId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.eqCtgDesc"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.eqCtgTypeId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.eqCtgTypeDesc"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.mainMngId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.mainMngName"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.subMngId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.subMngName"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.plfTypeId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.plfTypeDesc"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.isLawEq"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.wkCtrId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.wkCtrDesc"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.equipId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.equipDesc"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.pmNo"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.cycle"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.periodType"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.periodTypeDesc"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.filterEqLocId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.filterEqCtgId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.filterEqCtgTypeId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.filterPlfTypeId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.filterPlfTypeDesc"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.filterWkCtrId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.filterMainMngId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.filterSubMngId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.filterEquipId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.filterPeriodType"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.filterWoTypeId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.filterPmTypeId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.filterWorkKindId"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.filterPeriodType"/>
<html:hidden property="workCalPmRInsMonthCommonDTO.workKindGrp"/>
	<!-- searchbox 박스 Line -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
			</div>
			<div class="function_box filter">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>
				<div class="fb_group2">
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="form_box">
				<div class="field">
					<label><bean:message key="LABEL.yyyymm"/></label>
					<div class="input_read">
						<html:text property="workCalPmRInsMonthCommonDTO.filterYyyymm" readonly="true"/>
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.pmNo"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsMonthCommonDTO.filterPmNo" tabindex="10"/>
					</div>
				</div>
				<!-- 관리부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsMonthCommonDTO.filterDeptDesc" tabindex="20" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 설비 -->
				<div class="field">
					<label><bean:message key="LABEL.equipDesc"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsMonthCommonDTO.filterEquipDesc" tabindex="25" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 위치 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsMonthCommonDTO.filterEqLocDesc" tabindex="30" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 종류 -->
				<div class="field">
					<label><bean:message key="MENU.EQCTG"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsMonthCommonDTO.filterEqCtgDesc" tabindex="35" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 내/외자  -->
				<!-- 법정설비여부 -->
				<div class="field">
					<label><bean:message key="LABEL.isLawEq"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsMonthCommonDTO.filterIsLawEq" tabindex="60" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 관리자(정) -->
				<div class="field">
					<label><bean:message key="LABEL.mainManager"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsMonthCommonDTO.filterMainMngName" tabindex="70" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 관리자(부) -->
				<div class="field">
					<label><bean:message key="LABEL.subManager"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsMonthCommonDTO.filterSubMngName" tabindex="90"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 작업그룹 -->
                <div class="field">
                     <label><bean:message key="LABEL.wkCtr"/></label>
                     <div class="input_box">
                        <html:text property="workCalPmRInsMonthCommonDTO.filterWkCtrDesc" tabindex="140" />
                         <p class="open_spop">
                             <a>
                                 <span>조회</span>
                             </a>
                         </p>
                   </div>
                </div>
				<!-- 설비유형  -->
				<div class="field">
					<label><bean:message key="LABEL.eqCtgType"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsMonthCommonDTO.filterEqCtgTypeDesc" tabindex="170" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				 <!-- 작업종류  -->
                <div class="field">
                    <label><bean:message key="LABEL.woType"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmRInsMonthCommonDTO.filterWoTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                 <!-- 작업형태  -->
                <div class="field">
                    <label><bean:message key="LABEL.pmType"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmRInsMonthCommonDTO.filterPmTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 작업분류  -->
                <div class="field">
                    <label><bean:message key="LABEL.workKind"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmRInsMonthCommonDTO.filterWorkKindDesc" tabindex="35"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
				<!--  운용중지여부  -->
				<div class="field">
					<label><bean:message key="LABEL.runStop"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsMonthCommonDTO.filterIsStopEq" tabindex="210"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 주기  -->
                <div class="field">
                    <label><bean:message key="LABEL.cycleDesc"/></label>
                    <div class="datetime_wrap">
	                    <div class="input_box">
	                    		<html:text property="workCalPmRInsMonthCommonDTO.filterCycle" tabindex="35"/>
	                    </div>
	                    <div class="input_box">
	                        <html:text property="workCalPmRInsMonthCommonDTO.filterPeriodTypeDesc" tabindex="35"/>
	                        <p class="open_spop"><a><span>조회</span></a></p>
	                    </div>
                    </div>
                </div>
			</div>
		</div><!--article_box end-->
	</div> <!--  end section_wrap -->
	<!--월간일정 start-->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx" id="month_title"></div>
			</div>
			<div class="function_box">
					<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>
				<div class="fb_group2">
				<a href="javascript:goFixMonthly();" class="b_fix"><span><bean:message key="BUTTON.DAYCONFIRM"/></span></a>
				</div>
			</div>
		</div>
		<div class="article_box">
						<div class="tb_month">
							<table width="100%" border="0" cellpadding="0" cellspacing="0;" >
								<tr>
									<th scope="col"><bean:message key="LABEL.sun"/></th>
									<th scope="col"><bean:message key="LABEL.mon"/></th>
									<th scope="col"><bean:message key="LABEL.tue"/></th>
									<th scope="col"><bean:message key="LABEL.wed"/></th>
									<th scope="col"><bean:message key="LABEL.thu"/></th>
									<th scope="col"><bean:message key="LABEL.fri"/></th>
									<th scope="col"><bean:message key="LABEL.sat"/></th>
								</tr>
								<tr>
									<td id="TD1_1"></td>
									<td id="TD1_2"></td>
									<td id="TD1_3"></td>
									<td id="TD1_4"></td>
									<td id="TD1_5"></td>
									<td id="TD1_6"></td>
									<td id="TD1_7"></td>
								</tr>
								<tr>
									<td id="TD2_1"></td>
									<td id="TD2_2"></td>
									<td id="TD2_3"></td>
									<td id="TD2_4"></td>
									<td id="TD2_5"></td>
									<td id="TD2_6"></td>
									<td id="TD2_7"></td>
								</tr>
								<tr>
									<td id="TD3_1"></td>
									<td id="TD3_2"></td>
									<td id="TD3_3"></td>
									<td id="TD3_4"></td>
									<td id="TD3_5"></td>
									<td id="TD3_6"></td>
									<td id="TD3_7"></td>
								</tr>
								<tr>
									<td id="TD4_1"></td>
									<td id="TD4_2"></td>
									<td id="TD4_3"></td>
									<td id="TD4_4"></td>
									<td id="TD4_5"></td>
									<td id="TD4_6"></td>
									<td id="TD4_7"></td>
								</tr>
								<tr>
									<td id="TD5_1"></td>
									<td id="TD5_2"></td>
									<td id="TD5_3"></td>
									<td id="TD5_4"></td>
									<td id="TD5_5"></td>
									<td id="TD5_6"></td>
									<td id="TD5_7"></td>
								</tr>
								<tr>
									<td id="TD6_1"></td>
									<td id="TD6_2"></td>
									<td id="TD6_3"></td>
									<td id="TD6_4"></td>
									<td id="TD6_5"></td>
									<td id="TD6_6"></td>
									<td id="TD6_7"></td>
								</tr>
							</table>
							<div class="legend_tx"><span class="p"><strong>P</strong></span> : Planed &nbsp;&nbsp;&nbsp;<span class="s"><strong>S</strong></span> : Scheduled &nbsp;&nbsp;&nbsp;<span class="c"><strong>C</strong></span> : Completed</div>
						</div>
					</div>
					<!--article_box-->
				</div>
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.List"/></div>
			</div>
			<div class="function_box list">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>
				<div class="fb_group2">
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:270px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
</html:form>
</body>
</html>