<%--===========================================================================
연간작업일정 - 목록
author  kim21017
version $Id: workCalPmRInsYearList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.cal.pmrinsyear.action.WorkCalPmRInsYearListAction" %>
<%@ page import="common.report.action.ReportAction" %>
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
<title><bean:message key='MENU.WORKCALPMRINSYEAR'/></title>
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
	workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.workKindGrp'].value = "RINS";
	
	if(window.name=="DASHBOARD_POPUP")
	{

	}else{
		//부서
	// 	workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterDeptId'].value    = loginUser.filterDeptId;
	// 	workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterDeptDesc'].value  = loginUser.filterDeptDesc;
		//년도
	    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterYear'].value = dateToData(getToday()).substr(0, 4);
		if(loginUser.eqLocId!='null'){
			workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocId'].value = loginUser.eqLocId;
			workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
		}
	    if(loginUser.wkctrId!='null'){
	    	workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterWkCtrId'].value = loginUser.wkctrId;
	    	workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterWkCtrDesc'].value = loginUser.wkctrDesc;
		}
	    if(loginUser.eqCtgTypeId!='null'){
	    	workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqCtgTypeId'].value = loginUser.eqCtgTypeId;
	    	workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqCtgTypeDesc'].value = loginUser.eqCtgTypeDesc;
		}
	}

    initGrid();

    deptAc = new autoC({"workCalPmRInsYearCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "workCalPmRInsYearCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();

    equipDescAc = new autoC({"workCalPmRInsYearCommonDTO.filterEquipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
        "workCalPmRInsYearCommonDTO.filterEquipId":"equip_id"
    });
    equipDescAc.init();

    eqLocDescAc = new autoC({"workCalPmRInsYearCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "workCalPmRInsYearCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();

    eqCtgTypeAc = new autoC({"workCalPmRInsYearCommonDTO.filterEqCtgDesc":"full_desc"});
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "workCalPmRInsYearCommonDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();

	//법정설비여부  AC
    acSysDesc("workCalPmRInsYearCommonDTO.filterIsLawEq","workCalPmRInsYearCommonDTO.filterIsLawEq","IS_USE",true);

    mainMngAc = new autoC({"workCalPmRInsYearCommonDTO.filterMainMngName":"emp_name"});
    mainMngAc.setAcDisplay("EMP_NAME");
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "workCalPmRInsYearCommonDTO.filterMainMngId":"emp_id"
    });
    mainMngAc.init();

    wkCtrDescAc = new autoC({"workCalPmRInsYearCommonDTO.filterWkCtrDesc":"description"});
    wkCtrDescAc.setAcDisplay("DESCRIPTION");
    wkCtrDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    wkCtrDescAc.setTable("TAWKCTR");
    wkCtrDescAc.setAcResultMap({
        "workCalPmRInsYearCommonDTO.filterWkCtrId":"wkctr_id"
    });
    wkCtrDescAc.init();

	//설비유형  AC
    acSysDesc("workCalPmRInsYearCommonDTO.filterEqCtgTypeDesc","workCalPmRInsYearCommonDTO.filterEqCtgTypeId","EQCTG_TYPE");

    subMngAc = new autoC({"workCalPmRInsYearCommonDTO.filterSubMngName":"emp_name"});
    subMngAc.setAcDisplay("EMP_NAME");
    subMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    subMngAc.setTable("TAEMP");
    subMngAc.setAcResultMap({
        "workCalPmRInsYearCommonDTO.filterSubMngId":"emp_id"
    });
    subMngAc.init();
    
    /**작업종류*/
    acSysDesc("workCalPmRInsYearCommonDTO.filterWoTypeDesc","workCalPmRInsYearCommonDTO.filterWoTypeId","WO_TYPE");
    /**작업분류*/
    acSysDesc("workCalPmRInsYearCommonDTO.filterWorkKindDesc","workCalPmRInsYearCommonDTO.filterWorkKindId","WORK_KIND");

    acSysDesc("workCalPmRInsYearCommonDTO.filterIsStopEq","workCalPmRInsYearCommonDTO.filterIsStopEq","IS_USE");
    /**주기타입*/
    acSysDesc("workCalPmRInsYearCommonDTO.filterPeriodTypeDesc","workCalPmRInsYearCommonDTO.filterPeriodType","PERIOD_TYPE");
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

/*작업종류 선택후 실행*/
function afterAutoCmpt(code)
{
    if(code=="workCalPmRInsYearCommonDTO.filterWoTypeDesc")
    {
        var listType2 = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("workCalPmRInsYearCommonDTO.filterPmTypeDesc","workCalPmRInsYearCommonDTO.filterPmTypeId",listType2);
    }
}


/*작업종류 선택후 실행*/
function afterSetValue(lovType)
{
    if(lovType=="WO_TYPE")
    {
        var listType2 = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("workCalPmRInsYearCommonDTO.filterPmTypeDesc","workCalPmRInsYearCommonDTO.filterPmTypeId",listType2);
    }
}


/**
 * 그리드 초기화
 */
function initGrid()
{
	var selPlanDate;
	var selWkorDate;

	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');

	myGrid.enableSmartRendering(true,500);
	myGrid.enableEditEvents(true,false,false);

	 myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
		workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.pmInsSchedId'].value = "";
    	return sortColumn("workCalPmRInsYearList", this, workCalPmRInsYearListForm, "pmInsSchedId", ind, direction);
	});
	myGrid.attachEvent("onBeforeSelect",function(rowId, state){

		selectedId = rowId;
		var pmStatus 	= getValueById(myGrid, rowId, "PMSTATUSCODE");
	    var indexPlan 	= getIndexById(myGrid, "SCHEDDATE");
	    var indexWkor	= getIndexById(myGrid, "WKORDATE");

		if(pmStatus == "C") //완료되거나 스케줄 확정되면 스케줄 변화안됨.
		{
			 //disable
			 myGrid.cells(rowId,indexPlan).setDisabled(true);
		}
		else
		{
			if(pmStatus == "S")
			{
				myGrid.cells(rowId,indexPlan).setDisabled(true);
				myGrid.cells(rowId,indexWkor).setDisabled(false);
			}
			else if(pmStatus == "P")
			{
				myGrid.cells(rowId,indexPlan).setDisabled(false);
				myGrid.cells(rowId,indexWkor).setDisabled(true);
			}
		} 

		return true;
	});

	/* myGrid.attachEvent("onCellChanged", function(rId,cInd,nValue){
	    //alert(myGrid.getColType(cInd));
	    if(myGrid.getColType(cInd) == "dhxCalendar")
	    {
	    	myGrid.cells(rId, cInd).setValue(nValue + "<img src=\"http://www.ddanzi.com/layouts/_common/images/icon-coin.png\" style=\"width:10px;display:inline;vertical-align:middle;\">");
	    }
	}); */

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

	myGrid.attachEvent("onCalendarShow", function(myCal,rId,colInd){
		myCal.hideTime();
		//setCalendar(myCal, rId, colInd);
		selPlanDate = getValueById(myGrid, rId, "SCHEDDATE");
		selWkorDate = getValueById(myGrid, rId, "WKORDATE");
		//Validation
// 		myGrid.cells(myGrid.getSelectedId(),getIndexById(myGrid, "SCHEDDATE")).setAttribute("validate","ValidDate");
		if(colInd == "SCHEDDATE")
		{
			myGrid.cells(rId,selPlanDate).setAttribute("validate","ValidDate");	
		} 
		else if(colInd == "WKORDATE")
		{
			myGrid.cells(rId,selWkorDate).setAttribute("validate","ValidDate");	
		}
		
	});
	//myGrid.enableValidation(true);
	myGrid.attachEvent("onValidationError",function(id,ind,value){
		alertMessage1('날짜 형식이 맞지 않습니다. '+value);
		setValueById(myGrid, id, "SCHEDDATE", selPlanDate);
		//myGrid.setCellTextStyle(id,ind,"font-weight:bold;");
		return false;
	});

	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();
	myGrid.setDateFormat("%Y-%m-%d");

	setHeader(myGrid, "gridbox"); // grid, grid id
}
/*
var calObj,eid;
function setCalendar(myCal, rId, colInd)
{
	myCal.detachEvent(eid);
	eid = myCal.attachEvent("onClick", function(date){
		var chedVal = myGrid.cells(rId, colInd).getValue();
		//alert(myCal.getFormatedDate("%Y-%m-%d", date));
		//src='"+contextPath+"/dream/imgSlide/"+slideImage[i]+"'
		myGrid.cells(rId, colInd).setValue(myCal.getFormatedDate("%Y-%m-%d", date)+ "<img src=\"http://www.ddanzi.com/layouts/_common/images/icon-coin.png\" style=\"width:10px;display:inline;vertical-align:middle;\">");
	});

} */

function goSave()
{
	proGrid.sendData();
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(yyyymm,deptId,deptDesc,eqLocId,eqLocDesc,eqCtgId,eqCtgDesc,mainMngId,mainMngName,subMngId,subMngName,plfTypeId,plfTypeDesc,equipId,equipDesc,pmNo,isLawEq,type,wkCtrId, wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc)
{
    var url = contextPath + "/workCalPmRInsYearList.do";
    workCalPmRInsYearListForm.elements['strutsAction'].value = '<%=WorkCalPmRInsYearListAction.YEAR_SCHED_LIST_FIND%>';
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.yyyymm'].value = yyyymm;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.schedType'].value   = type;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.deptId'].value      = deptId;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.deptDesc'].value    = deptDesc;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.eqLocId'].value     = eqLocId;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.eqLocDesc'].value   = eqLocDesc;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.eqCtgId'].value     = eqCtgId;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.eqCtgDesc'].value   = eqCtgDesc;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.eqCtgTypeId'].value     = eqCtgTypeId;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.eqCtgTypeDesc'].value   = eqCtgTypeDesc;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.mainMngId'].value   = mainMngId;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.mainMngName'].value = mainMngName;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.subMngId'].value    = subMngId;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.subMngName'].value  = subMngName;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.plfTypeId'].value   = plfTypeId;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.plfTypeDesc'].value = plfTypeDesc;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.wkCtrId'].value     = wkCtrId;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.wkCtrDesc'].value   = wkCtrDesc;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.equipId'].value     = equipId;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.equipDesc'].value   = equipDesc;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.isLawEq'].value     = isLawEq;
    workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.pmNo'].value        = pmNo;

    /* myGrid.clearAll(); setLoading("gridbox");
    $.post(url,FormQueryString(workCalPmRInsYearListForm), function(_data){
    	myGrid.parse(_data,"js");
    }); */

    doGridAction('Search', myGrid, "gridbox", url, FormQueryString(workCalPmRInsYearListForm), "pmInsSchedId", "Y");
}

/**
 * 저장후 리스트만 재조회
 */
function searchList(){
	selectedId = "";
	var url = contextPath + "/workCalPmRInsYearList.do";
    workCalPmRInsYearListForm.elements['strutsAction'].value = '<%=WorkCalPmRInsYearListAction.YEAR_SCHED_LIST_FIND%>';

    myGrid.clearAll(); setLoading("gridbox");
    $.post(url,FormQueryString(workCalPmRInsYearListForm), function(_data){
    	myGrid.parse(_data,"js");
    });
}
/**
 * 연간작업일정 조회
 */
function findSchedList(){

	var url = contextPath + "/workCalPmRInsYearList.do";
	workCalPmRInsYearListForm.elements['strutsAction'].value = '<%=WorkCalPmRInsYearListAction.YEAR_SCHED_FIND%>';
	//myGrid.clearAll();
	setModal();

	$.post(url,FormQueryString(workCalPmRInsYearListForm), function(_data){
		var jsonObj = JSON.parse(_data);
		var modRow = jsonObj.data;

		var pCnt = new Array();
		var sCnt = new Array();
		var cCnt = new Array();
		var yyyymm = new Array();

		for(var i=0;i<modRow.length;i++)
		{
			if(modRow[i].CODE == "P")
			{
				for(var j=1;j<14;j++)
				{
					var k = j<10?"0"+j:j;
					var m = "M"+k
					pCnt.push(eval("modRow["+i+"]."+m));
				}
			}

			if(modRow[i].CODE == "S")
			{
				for(var j=1;j<14;j++)
				{
					var k = j<10?"0"+j:j;
					var m = "M"+k
					sCnt.push(eval("modRow["+i+"]."+m));
				}
			}

			if(modRow[i].CODE == "C")
			{
				for(var j=1;j<14;j++)
				{
					var k = j<10?"0"+j:j;
					var m = "M"+k
					cCnt.push(eval("modRow["+i+"]."+m));
				}
			}
		}

		var _year = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterYear'].value;

		for(var j=1;j<14;j++)
		{
			var k = j<10?"0"+j:j;
			yyyymm.push(_year+k);
		}

		afterFindSched2(yyyymm, pCnt, sCnt, cCnt);
		//afterFindSched(_data);
    });

}

function afterFindSched2(yyyymm, pCnt, sCnt, cCnt){

	closeModal();

	var deptId      = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterDeptId'].value;
	var deptDesc    = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterDeptDesc'].value;
	var eqLocId     = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocId'].value;
	var eqLocDesc   = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocDesc'].value;
	var eqCtgId     = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqCtgId'].value;
	var eqCtgDesc   = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqCtgDesc'].value;
	var eqCtgTypeId     = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqCtgTypeId'].value;
	var eqCtgTypeDesc   = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqCtgTypeDesc'].value;
	var mainMngId   = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterMainMngId'].value;
	var mainMngName = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterMainMngName'].value;
	var subMngId    = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterSubMngId'].value;
	var subMngName  = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterSubMngName'].value;
	var plfTypeId   = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterPlfTypeId'].value;
	var plfTypeDesc = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterPlfTypeDesc'].value;
	var wkCtrId     = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterWkCtrId'].value;
	var wkCtrDesc   = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterWkCtrDesc'].value;
	var isLawEq     = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterIsLawEq'].value;
	var equipId     = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEquipId'].value;
	var equipDesc   = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEquipDesc'].value;
	var pmNo        = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterPmNo'].value;

	document.getElementById("year_title").innerText = yyyymm[0].substr(0, 4)+"<bean:message key='LABEL.year'/>";

	for(var i=0;i<yyyymm.length;i++){
		var str = "<span class='p'><a href='javascript:findGridList("+'"'+yyyymm[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
							+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
							+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
							+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
							+'"'+isLawEq+'"'+", "+'"P"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+");'>"+pCnt[i]+"</a></span> /"+
				  "<span class='s'><a href='javascript:findGridList("+'"'+yyyymm[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
							+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
							+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
							+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
							+'"'+isLawEq+'"'+", "+'"S"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+");'>"+sCnt[i]+"</a></span> /"+
				  "<span class='c'><a href='javascript:findGridList("+'"'+yyyymm[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
							+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
							+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
							+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
							+'"'+isLawEq+'"'+", "+'"C"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+");'>"+cCnt[i]+"</a></span>";
		document.getElementById("td_id"+i).innerHTML = str;
	}

}

/**
 * 연간일정 세팅
 */
 function afterFindSched(data){
	
	var yyyymm = parseXmlDoc(data, 'ARR0');
	var pCnt   = parseXmlDoc(data, 'ARR1');
	var sCnt   = parseXmlDoc(data, 'ARR2');
	var cCnt   = parseXmlDoc(data, 'ARR3');

	var deptId      = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterDeptId'].value;
	var deptDesc    = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterDeptDesc'].value;
	var eqLocId     = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocId'].value;
	var eqLocDesc   = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocDesc'].value;
	var eqCtgId     = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqCtgId'].value;
	var eqCtgDesc   = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqCtgDesc'].value;
	var eqCtgTypeId     = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqCtgTypeId'].value;
	var eqCtgTypeDesc   = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqCtgTypeDesc'].value;
	var mainMngId   = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterMainMngId'].value;
	var mainMngName = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterMainMngName'].value;
	var subMngId    = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterSubMngId'].value;
	var subMngName  = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterSubMngName'].value;
	var plfTypeId   = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterPlfTypeId'].value;
	var plfTypeDesc = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterPlfTypeDesc'].value;
	var wkCtrId     = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterWkCtrId'].value;
	var wkCtrDesc   = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterWkCtrDesc'].value;
	var isLawEq     = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterIsLawEq'].value;
	var equipId     = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEquipId'].value;
	var equipDesc   = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEquipDesc'].value;
	var pmNo        = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterPmNo'].value;

	document.getElementById("year_title").innerText = yyyymm[0].substr(0, 4)+"<bean:message key='LABEL.year'/>";

	for(var i=0;i<yyyymm.length;i++){
		var str = "<span class='p'><a href='javascript:findGridList("+'"'+yyyymm[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
							+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
							+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
							+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
							+'"'+isLawEq+'"'+", "+'"P"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+");'>"+pCnt[i]+"</a></span> /"+
				  "<span class='s'><a href='javascript:findGridList("+'"'+yyyymm[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
							+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
							+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
							+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
							+'"'+isLawEq+'"'+", "+'"S"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+");'>"+sCnt[i]+"</a></span> /"+
				  "<span class='c'><a href='javascript:findGridList("+'"'+yyyymm[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
							+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
							+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
							+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
							+'"'+isLawEq+'"'+", "+'"C"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+");'>"+cCnt[i]+"</a></span>";
		document.getElementById("td_id"+i).innerHTML = str;
	}

}


/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	if(checkValidation()) return;
	
	workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.pmInsSchedId'].value = "";	// 검색시 Tab 이동Key Clear
	workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.yyyymm'].value = "";
	findSchedList();

	var url = contextPath + "/workCalPmRInsYearList.do";
	proGrid = setGridUpdate(url, '<%=WorkCalPmRInsYearListAction.YEAR_SCHED_CHANGE%>', myGrid);
}



function goPmstd()
{
	if(selectedId == "undefined" || selectedId == "") return;

	//strutsAction[0]=1001
	//maPmMstrCommonDTO.pmId[0]=4522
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

    var param = "strutsAction=1001&maPmMstrCommonDTO.pmId="+ pmId;

    openWindowWithPost(url, "PM_DETAIL", param, pos);
}

/**
 * 엑셀 다운.
 */
 function goExcel()
 {
 	//excelAction(myGrid);
 	workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.pmInsSchedId'].value = "";	// 검색시 Tab 이동Key Clear
 	excelServerAction("workCalPmRInsYearList", workCalPmRInsYearListForm );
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
	
  	workCalPmRInsYearListForm.strutsAction.value = '<%=WorkCalPmRInsYearListAction.YEAR_SCHED_LIST_DELETE%>';
  	var url = contextPath + "/workCalPmRInsYearList.do";

  	$.post(url,FormQueryString(workCalPmRInsYearListForm)+delArray , function(_data){
    	afterDelete();
    });
  }

function afterDelete()
{
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}
  
/**
 * 정기점검계획(연간)
 */
 function goBdreport()
{
/* 	
var planYear=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterYear'].value;
var planDate=planYear+'%';
	var compNo=loginUser.compNo; 
	var deptId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterDeptId'].value;
	var pmNo=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterPmNo'].value;
	var equipId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEquipId'].value;
	var eqLocId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocId'].value;
	var eqCtgId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqCtgId'].value;
	var isLawEq=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterIsLawEqId'].value;
	var mainMngId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterMainMngId'].value;
	var subMngId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterSubMngId'].value;
	var eqCtgType=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqCtgTypeId'].value;
	var wkctrId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterWkCtrId'].value;
	var woType=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterWoTypeId'].value;
	var pmType=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterPmTypeId'].value;
	var workKind=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterWorkKindId'].value;
	openUbiReport("periodYear", "compNo="+compNo+"&planDate="+planDate+"&planYear="+planYear+"&deptId="+deptId+"&pmNo="+pmNo+"&equipId="+equipId+"&eqLocId="+eqLocId+"&eqCtgId="+eqCtgId+"&isLawEq="+isLawEq+"&mainMngId="+mainMngId+"&subMngId="+subMngId+"&eqCtgType="+eqCtgType+"&wkctrId="+wkctrId+"&woType="+woType+"&pmType="+pmType+"&workKind="+workKind); */ 
	
	var locDesc=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocDesc'].value;
	
	var planYear=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterYear'].value;
	var eqlocId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocId'].value;
	var equipId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEquipId'].value;
	var compNo=loginUser.compNo;
	var year=getYear();
	var month=getMonth();
	var thisMonth=year+'.'+month;
	 
	 openUbiReport("planFins", "compNo="+compNo+"&eqlocId="+eqlocId+"&planYear="+planYear+"&thisMonth="+thisMonth+"&locDesc="+locDesc+"&equipId="+equipId);
}

 /**
  * 정기점검실적(연간)
  */
  function goCompreport()
 {
 /* 	
 var planYear=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterYear'].value;
 var planDate=planYear+'%';
 	var compNo=loginUser.compNo; 
 	var deptId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterDeptId'].value;
 	var pmNo=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterPmNo'].value;
 	var equipId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEquipId'].value;
 	var eqLocId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocId'].value;
 	var eqCtgId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqCtgId'].value;
 	var isLawEq=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterIsLawEqId'].value;
 	var mainMngId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterMainMngId'].value;
 	var subMngId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterSubMngId'].value;
 	var eqCtgType=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqCtgTypeId'].value;
 	var wkctrId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterWkCtrId'].value;
 	var woType=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterWoTypeId'].value;
 	var pmType=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterPmTypeId'].value;
 	var workKind=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterWorkKindId'].value;
 	openUbiReport("periodYear", "compNo="+compNo+"&planDate="+planDate+"&planYear="+planYear+"&deptId="+deptId+"&pmNo="+pmNo+"&equipId="+equipId+"&eqLocId="+eqLocId+"&eqCtgId="+eqCtgId+"&isLawEq="+isLawEq+"&mainMngId="+mainMngId+"&subMngId="+subMngId+"&eqCtgType="+eqCtgType+"&wkctrId="+wkctrId+"&woType="+woType+"&pmType="+pmType+"&workKind="+workKind); */ 
 	
 	var locDesc=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocDesc'].value;
 	
 	var planYear=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterYear'].value;
 	var eqlocId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocId'].value;
 	var equipId=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEquipId'].value;
 	var compNo=loginUser.compNo;
 	var year=getYear();
 	var month=getMonth();
 	var thisMonth=year+'.'+month;
 	 
 	 openUbiReport("compFins", "compNo="+compNo+"&eqlocId="+eqlocId+"&planYear="+planYear+"&thisMonth="+thisMonth+"&locDesc="+locDesc+"&equipId="+equipId);
 }

/*
 * 정기점검(월간) 
 */
function goWopdf()
{
	var compNo=loginUser.compNo;
	var planYear=workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.yyyymm'].value;
	var year=planYear.substr(0,4);
	var month=planYear.substr(4);
	if(planYear==null||planYear==""){
		alertMessage1('<bean:message key="MESSAGE.MSG054"/>');
		return;
	}

	openUbiReport("planMonthFins", "compNo="+compNo+"&YEAR="+year+"&MONTH="+month);
}

/**
 * 일정 확정
 */
function goConfirm()
{
	/* //myGrid에 1(2번째)번에 체크가 되어있으면 2번 데이터 가져오기
	var delArray = getSelectRows(myGrid, 'ISDELCHECK', 'PMINSSCHEDID'); //Grid, check box column seq, pk column seq
	//체크된게 없으면 return
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	} */

 	workCalPmRInsYearListForm.strutsAction.value = '<%=WorkCalPmRInsYearListAction.YEAR_SCHED_LIST_CONFIRM%>';
 	var url = contextPath + "/workCalPmRInsYearList.do";
 	
 	setModal('<bean:message key="MESSAGE.YEARSCHED"/>');
 	
 	$.post(url,FormQueryString(workCalPmRInsYearListForm) , function(_data){
   		afterConfirm();
  	});
}

 function afterConfirm(){
 	closeModal();
 	goSearch();
 	alertMessage1('<bean:message key="MESSAGE.MSG044"/>');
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
	
	var eqloc = workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocDesc'].value;
	var arr = eqloc.split('>');
	var subject = arr[arr.length-1].trim()+' 예방점검계획서(년간)';
	var documentId = "CalYear"+getToday()+" "+getTime()+"_"+workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocId'].value+"_"+arr[arr.length-1].trim();
	
 	workCalPmRInsYearListForm.strutsAction.value = '<%=IntfAppAction.INTF_APP_REQ%>';
  	var url = contextPath + "/intfApp.do";
  	
    var param ="strutsAction=" + '<%=IntfAppAction.INTF_APP_REQ%>' +
    "&" + "intfAppDTO.subject=" + subject +
    "&" + "intfAppDTO.creator=" + loginUser.empName +
    "&" + "intfAppDTO.documentType=" + "workCalPmRInsYearList" +
    "&" + "intfAppDTO.documentID=" + documentId + 
    "&" + "intfAppDTO.reportNameArr=planFins" +
    "&" + "intfAppDTO.arg=" + "strutsAction#0#compNo#"+loginUser.compNo
    	+ "#eqlocId#" + workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocId'].value
   		+ "#planYear#" + workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterYear'].value
   		+ "#thisMonth#" + getYear()+'.'+getMonth()
   		+ "#locDesc#" + workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEqLocDesc'].value
   		+ "#equipId#" + workCalPmRInsYearListForm.elements['workCalPmRInsYearCommonDTO.filterEquipId'].value;
    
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
<html:form action="/workCalPmRInsYearList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workCalPmRInsYearCommonDTO.filterDeptId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.filterEqLocId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.filterEqCtgId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.filterEqCtgTypeId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.filterPlfTypeId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.filterPlfTypeDesc"/>
<html:hidden property="workCalPmRInsYearCommonDTO.filterWkCtrId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.filterMainMngId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.filterSubMngId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.filterEquipId"/>

<html:hidden property="workCalPmRInsYearCommonDTO.pmInsSchedId"/><!-- Key -->
<html:hidden property="workCalPmRInsYearCommonDTO.yyyymm"/>
<html:hidden property="workCalPmRInsYearCommonDTO.schedType"/>
<html:hidden property="workCalPmRInsYearCommonDTO.deptId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.deptDesc"/>
<html:hidden property="workCalPmRInsYearCommonDTO.eqLocId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.eqLocDesc"/>
<html:hidden property="workCalPmRInsYearCommonDTO.eqCtgId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.eqCtgDesc"/>
<html:hidden property="workCalPmRInsYearCommonDTO.eqCtgTypeId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.eqCtgTypeDesc"/>
<html:hidden property="workCalPmRInsYearCommonDTO.mainMngId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.mainMngName"/>
<html:hidden property="workCalPmRInsYearCommonDTO.subMngId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.subMngName"/>
<html:hidden property="workCalPmRInsYearCommonDTO.plfTypeId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.plfTypeDesc"/>
<html:hidden property="workCalPmRInsYearCommonDTO.wkCtrId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.wkCtrDesc"/>
<html:hidden property="workCalPmRInsYearCommonDTO.isLawEq"/>
<html:hidden property="workCalPmRInsYearCommonDTO.equipId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.equipDesc"/>
<html:hidden property="workCalPmRInsYearCommonDTO.pmNo"/>
<html:hidden property="workCalPmRInsYearCommonDTO.filterWoTypeId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.filterPmTypeId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.filterWorkKindId"/>
<html:hidden property="workCalPmRInsYearCommonDTO.filterPeriodType"/>

<html:hidden property="workCalPmRInsYearCommonDTO.workKindGrp"/>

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
					<label><bean:message key="LABEL.year"/></label>
					<div class="input_read">
						<html:text property="workCalPmRInsYearCommonDTO.filterYear" readonly="true"/>
						<p class="open_year_calendar"><span>날짜</span></p>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.pmNo"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsYearCommonDTO.filterPmNo" tabindex="10"/>
					</div>
				</div>
				<!-- 관리부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsYearCommonDTO.filterDeptDesc" tabindex="20" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.equipDesc"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsYearCommonDTO.filterEquipDesc" tabindex="25" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 위치 -->
				<div class="field" id="eqLoc">
					<label class="check"><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsYearCommonDTO.filterEqLocDesc" tabindex="30" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 종류 -->
				<div class="field">
					<label><bean:message key="LABEL.type"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsYearCommonDTO.filterEqCtgDesc" tabindex="35" />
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
						<html:text property="workCalPmRInsYearCommonDTO.filterIsLawEq" tabindex="60" />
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
						<html:text property="workCalPmRInsYearCommonDTO.filterMainMngName" tabindex="70" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 관리자(부) -->
				<div class="field">
					<label><bean:message key="LABEL.subManager"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsYearCommonDTO.filterSubMngName" tabindex="90" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				
				<!-- 작업그룹  -->
                <div class="field">
                     <label><bean:message key="LABEL.wkCtr"/></label>
                     <div class="input_box">
                        <html:text property="workCalPmRInsYearCommonDTO.filterWkCtrDesc" tabindex="140" />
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
						<html:text property="workCalPmRInsYearCommonDTO.filterEqCtgTypeDesc" tabindex="150" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				   <!-- 작업종류  -->
                <div class="field">
                    <label><bean:message key="LABEL.woType"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmRInsYearCommonDTO.filterWoTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                 <!-- 작업형태  -->
                <div class="field">
                    <label><bean:message key="LABEL.pmType"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmRInsYearCommonDTO.filterPmTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 작업분류  -->
                <div class="field">
                    <label><bean:message key="LABEL.workKind"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmRInsYearCommonDTO.filterWorkKindDesc" tabindex="35"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
				<!--  운용중지여부  -->
				<div class="field">
					<label><bean:message key="LABEL.runStop"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsYearCommonDTO.filterIsStopEq" tabindex="210"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 주기  -->
                <div class="field">
                    <label><bean:message key="LABEL.cycleDesc"/></label>
                    <div class="datetime_wrap">
	                    <div class="input_box">
	                    		<html:text property="workCalPmRInsYearCommonDTO.filterCycle" tabindex="35"/>
	                    </div>
	                    <div class="input_box">
	                        <html:text property="workCalPmRInsYearCommonDTO.filterPeriodTypeDesc" tabindex="35"/>
	                        <p class="open_spop"><a><span>조회</span></a></p>
	                    </div>
                    </div>
                </div>
			</div>
		</div><!--article_box end-->
	</div> <!--  end section_wrap -->
	<!--연간일정 start-->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx" id="year_title"></div>
			</div>
			<div class="function_box">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>
				<div class="fb_group2">
				</div>
			</div>
		</div>
		<!--sheader_box end-->
		<div class="article_box">
			<div class="tb_year">
				<table width="100%" border="0" cellpadding="0" cellspacing="0;" >
					<tr>
						<th scope="col"><bean:message key="LABEL.month1"/></th>
						<th scope="col"><bean:message key="LABEL.month2"/></th>
						<th scope="col"><bean:message key="LABEL.month3"/></th>
						<th scope="col"><bean:message key="LABEL.month4"/></th>
						<th scope="col"><bean:message key="LABEL.month5"/></th>
						<th scope="col"><bean:message key="LABEL.month6"/></th>
						<th scope="col"><bean:message key="LABEL.month7"/></th>
						<th scope="col"><bean:message key="LABEL.month8"/></th>
						<th scope="col"><bean:message key="LABEL.month9"/></th>
						<th scope="col"><bean:message key="LABEL.month10"/></th>
						<th scope="col"><bean:message key="LABEL.month11"/></th>
						<th scope="col"><bean:message key="LABEL.month12"/></th>
						<th scope="col"><bean:message key="LABEL.total2"/></th>
					</tr>

					<tr>
						<td id="td_id0"></td>
						<td id="td_id1"></td>
						<td id="td_id2"></td>
						<td id="td_id3"></td>
						<td id="td_id4"></td>
						<td id="td_id5"></td>
						<td id="td_id6"></td>
						<td id="td_id7"></td>
						<td id="td_id8"></td>
						<td id="td_id9"></td>
						<td id="td_id10"></td>
						<td id="td_id11"></td>
						<td id="td_id12"></td>
					</tr>
				</table>
				<div class="legend_tx"><span class="p"><strong>P</strong></span> : Planed &nbsp;&nbsp;&nbsp;<span class="s"><strong>S</strong></span> : Scheduled &nbsp;&nbsp;&nbsp;<span class="c"><strong>C</strong></span> : Completed</div>
			</div>
		</div>
	<!--article_box-->
	</div><!--연간일정 end-->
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