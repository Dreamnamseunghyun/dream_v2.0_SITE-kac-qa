<%--===========================================================================
월간작업일정 - 목록
author  kim21017
version $Id: workCalPmDInsMonthList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.cal.pmdinsmonth.action.WorkCalPmDInsMonthListAction" %>
<%@ page import="dream.work.cal.pmdinsmonth.action.WorkCalPmDInsMonthDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId());
%>
<html>
<head>
<!-- 예방작업일정 -->
<title><bean:message key='MENU.WORKCALPMDINSMONTH'/></title>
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
var mainMngAc;
var wkCtrDescAc;
var subMngAc;
function loadPage()
{
	if(window.name=="PMSCHED_LIST_POPUP"){
		workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterYyyymm'].value = dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);
		goSearch();
	}else{
		//부서
		workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterDeptId'].value    = loginUser.filterDeptId;
		workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterDeptDesc'].value  = loginUser.filterDeptDesc;
		//년월
	    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterYyyymm'].value = dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);

		if(loginUser.eqLocId!='null'){
			workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEqLocId'].value = loginUser.eqLocId;
			workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
		}
	    if(loginUser.wkctrId!='null'){
	    	workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterWkCtrId'].value = loginUser.wkctrId;
	    	workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterWkCtrDesc'].value = loginUser.wkctrDesc;
		}
	    if(loginUser.eqCtgTypeId!='null'){
	    	workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEqCtgTypeId'].value = loginUser.eqCtgTypeId;
	    	workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEqCtgTypeDesc'].value = loginUser.eqCtgTypeDesc;
		}
	}
	
    initGrid();

    deptAc = new autoC({"workCalPmDInsMonthCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "workCalPmDInsMonthCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();

    equipDescAc = new autoC({"workCalPmDInsMonthCommonDTO.filterEquipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
           "workCalPmDInsMonthCommonDTO.filterEquipId":"equip_id"
       });
    equipDescAc.init();

    eqLocDescAc = new autoC({"workCalPmDInsMonthCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "workCalPmDInsMonthCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();

    eqCtgTypeAc = new autoC({"workCalPmDInsMonthCommonDTO.filterEqCtgDesc":"full_desc"});
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "workCalPmDInsMonthCommonDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();

	//법정설비여부 AC
    acSysDesc("workCalPmDInsMonthCommonDTO.filterIsLawEq","workCalPmDInsMonthCommonDTO.filterIsLawEq","IS_USE",true);
	//설비유형 AC
    acSysDesc("workCalPmDInsMonthCommonDTO.filterEqCtgTypeDesc","workCalPmDInsMonthCommonDTO.filterEqCtgTypeId","EQCTG_TYPE");

    mainMngAc = new autoC({"workCalPmDInsMonthCommonDTO.filterMainMngName":"emp_name"});
    mainMngAc.setAcDisplay("EMP_NAME");
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "workCalPmDInsMonthCommonDTO.filterMainMngId":"emp_id"
    });
    mainMngAc.init();

    wkCtrDescAc = new autoC({"workCalPmDInsMonthCommonDTO.filterWkCtrDesc":"description"});
    wkCtrDescAc.setAcDisplay("DESCRIPTION");
    wkCtrDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    wkCtrDescAc.setTable("TAWKCTR");
    wkCtrDescAc.setAcResultMap({
        "workCalPmDInsMonthCommonDTO.filterWkCtrId":"wkctr_id"
    });
    wkCtrDescAc.init();

    subMngAc = new autoC({"workCalPmDInsMonthCommonDTO.filterSubMngName":"emp_name"});
    subMngAc.setAcDisplay("EMP_NAME");
    subMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    subMngAc.setTable("TAEMP");
    subMngAc.setAcResultMap({
        "workCalPmDInsMonthCommonDTO.filterSubMngId":"emp_id"
    });
    subMngAc.init();

     /**작업종류*/
     acSysDesc("workCalPmDInsMonthCommonDTO.filterWoTypeDesc","workCalPmDInsMonthCommonDTO.filterWoTypeId","WO_TYPE");
     /** 작업분류*/
     acSysDesc("workCalPmDInsMonthCommonDTO.filterWorkKindDesc","workCalPmDInsMonthCommonDTO.filterWorkKindId","WORK_KIND");

}


/*작업종류 선택후 실행*/
function afterAutoCmpt(code)
{
    if(code=="workCalPmDInsMonthCommonDTO.filterWoTypeDesc")
    {
        var listType2 = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("workCalPmDInsMonthCommonDTO.filterPmTypeDesc","workCalPmDInsMonthCommonDTO.filterPmTypeId",listType2);
    }
}


/*작업종류 선택후 실행*/
function afterSetValue(lovType)
{
    if(lovType=="WO_TYPE")
    {
        var listType2 = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("workCalPmDInsMonthCommonDTO.filterPmTypeDesc","workCalPmDInsMonthCommonDTO.filterPmTypeId",listType2);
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
	myGrid.attachEvent("onBeforeSelect",function(rowId, state){

		selectedId = rowId;
		var status 		= getValueById(myGrid, rowId, "WOSTATUS");
		var pmStatus 	= getValueById(myGrid, rowId, "PMSTATUSCODE");
	    var index 		= getIndexById(myGrid, "SCHEDDATE");
		if(status == "C" || pmStatus == "S") //완료되거나 스케줄 확정되면 스케줄 변화안됨.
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
	myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
		workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.pmInsDSchedId'].value = "";
		return sortColumn("workCalPmDInsMonthList", this, workCalPmDInsMonthListForm, "PMINSDSCHEDID", ind, direction);
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();
	myGrid.setDateFormat("%Y-%m-%d");

	setHeader(myGrid, "gridbox"); // grid, grid id
}

function goSave()
{
	proGrid.sendData();
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(yyyymmdd,deptId,deptDesc,eqLocId,eqLocDesc,eqCtgId,eqCtgDesc,mainMngId,mainMngName,subMngId,subMngName,plfTypeId,plfTypeDesc,equipId,equipDesc,pmNo,isLawEq,type,wkCtrId,wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc)
{
    var url = contextPath + "/workCalPmDInsMonthList.do";
    workCalPmDInsMonthListForm.elements['strutsAction'].value = '<%=WorkCalPmDInsMonthListAction.MONTH_SCHED_LIST_FIND%>';
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.yyyymmdd'].value     = yyyymmdd;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.schedType'].value    = type;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.deptId'].value       = deptId;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.deptDesc'].value     = deptDesc;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.eqLocId'].value      = eqLocId;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.eqLocDesc'].value    = eqLocDesc;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.eqCtgId'].value      = eqCtgId;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.eqCtgDesc'].value    = eqCtgDesc;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.eqCtgTypeId'].value      = eqCtgTypeId;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.eqCtgTypeDesc'].value    = eqCtgTypeDesc;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.mainMngId'].value    = mainMngId;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.mainMngName'].value  = mainMngName;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.subMngId'].value     = subMngId;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.subMngName'].value   = subMngName;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.plfTypeId'].value    = plfTypeId;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.plfTypeDesc'].value  = plfTypeDesc;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.wkCtrId'].value     = wkCtrId;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.wkCtrDesc'].value   = wkCtrDesc;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.equipId'].value     = equipId;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.equipDesc'].value   = equipDesc;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.isLawEq'].value      = isLawEq;
    workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.pmNo'].value         = pmNo;

   /*  myGrid.clearAll(); setLoading("gridbox");
    $.post(url,FormQueryString(workCalPmDInsMonthListForm), function(_data){
    	myGrid.parse(_data,"js");
    }); */

    doGridAction("Search", myGrid, "gridbox", url, FormQueryString(workCalPmDInsMonthListForm),"PMINSDSCHEDID","Y");
}

/**
 * 저장후 리스트만 재조회
 */
 function searchList(){
	var url = contextPath + "/workCalPmDInsMonthList.do";
    workCalPmDInsMonthListForm.elements['strutsAction'].value = '<%=WorkCalPmDInsMonthListAction.MONTH_SCHED_LIST_FIND%>';

    myGrid.clearAll(); setLoading("gridbox");
    $.post(url,FormQueryString(workCalPmDInsMonthListForm), function(_data){
    	myGrid.parse(_data,"js");
    });
}
/**
 * 월간작업일정 조회
 */
function findSchedList(){
	var url = contextPath + "/workCalPmDInsMonthList.do";
	workCalPmDInsMonthListForm.elements['strutsAction'].value = '<%=WorkCalPmDInsMonthListAction.MONTH_SCHED_FIND%>';
	//myGrid.clearAll(); setLoading("gridbox");
	setModal();
	$.post(url,FormQueryString(workCalPmDInsMonthListForm), function(_data){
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

	var deptId      = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterDeptId'].value;
	var deptDesc    = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterDeptDesc'].value;
	var eqLocId     = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEqLocId'].value;
	var eqLocDesc   = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEqLocDesc'].value;
	var eqCtgId     = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEqCtgId'].value;
	var eqCtgDesc   = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEqCtgDesc'].value;
	var eqCtgTypeId     = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEqCtgTypeId'].value;
	var eqCtgTypeDesc   = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEqCtgTypeDesc'].value;
	var mainMngId   = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterMainMngId'].value;
	var mainMngName = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterMainMngName'].value;
	var subMngId    = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterSubMngId'].value;
	var subMngName  = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterSubMngName'].value;
	var plfTypeId   = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterPlfTypeId'].value;
	var plfTypeDesc = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterPlfTypeDesc'].value;
	var wkCtrId     = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterWkCtrId'].value;
	var wkCtrDesc   = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterWkCtrDesc'].value;
	var equipId     = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEquipId'].value;
	var equipDesc   = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEquipDesc'].value;
	var isLawEq     = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterIsLawEq'].value;
	var pmNo        = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterPmNo'].value;

	document.getElementById("month_title").innerText = workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterYyyymm'].value;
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
								+'"'+isLawEq+'"'+", "+'"P"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+");'>"+pCnt[i]+"</a></span> / "
				+ "<span class='s'><a href='javascript:findGridList("+'"'+day[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
								+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
								+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
								+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
								+'"'+isLawEq+'"'+", "+'"S"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+");'>"+sCnt[i]+"</a></span> / "
				+ "<span class='c'><a href='javascript:findGridList("+'"'+day[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
								+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
								+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
								+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
								+'"'+isLawEq+'"'+", "+'"C"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+");'>"+cCnt[i]+"</a></span>"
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
	workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.pmInsDSchedId'].value = "";	// 검색시 Tab 이동Key Clear
	workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.schedType'].value = "";	// 검색시 Tab 이동Key Clear
	workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.yyyymmdd'].value = "";	// 검색시 Tab 이동Key Clear
	findSchedList();

}

/**
 * 삭제
 */
 function goDelete()
 {
	var selSplit = paramSelSplit(getSelectRows(myGrid, 'ISDELCHECK', 'PMSTATUSCODE'));
 	
	for(var i=0; i<selSplit.length; i++){
		if(selSplit[i] == "C") alertMessage1("완료한 점검은 삭제되지 않습니다.");
	}
		
    //myGrid에 1(2번째)번에 체크가 되어있으면 2번 데이터 가져오기
    var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'PMINSDSCHEDID'); //Grid, check box column seq, pk column seq
    //체크된게 없으면 return
    if(typeof delArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
    	return;
    }
    
    workCalPmDInsMonthListForm.strutsAction.value = '<%=WorkCalPmDInsMonthListAction.MONTH_SCHED_LIST_DELETE%>';
    var url = contextPath + "/workCalPmDInsMonthList.do";

    $.post(url,FormQueryString(workCalPmDInsMonthListForm)+delArray , function(_data){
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
	if(workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.yyyymmdd'].value == '') {
		alertMessage1('<bean:message key="MESSAGE.MSG0246"/>');
		return;
	}
	
	dhtmlx.confirm('<bean:message key="MESSAGE.MSG045"/>', function(result){
		if(result){
			setModal('<bean:message key="MESSAGE.MSG0083"/>');
			workCalPmDInsMonthListForm.strutsAction.value = '<%=WorkCalPmDInsMonthListAction.MONTH_SCHED_MONTHLY_SCHEDULED%>';
		  	var url = contextPath + "/workCalPmDInsMonthList.do";

		  	$.post(url,FormQueryString(workCalPmDInsMonthListForm) , function(_data){
		  		afterFixMonthly();
		    });
		}
	});
}

function afterFixMonthly(){
	closeModal();
	goClose('workCalPmDInsMonthDetail');
	goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG044"/>');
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
	workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.pmInsDSchedId'].value =  getValueById(myGrid, selectedId,'PMINSDSCHEDID');
	goCommonTabPage(workCalPmDInsMonthListForm, <%= WorkCalPmDInsMonthDetailAction.MONTH_SCHED_DETAIL_INIT %>, pageId);
}


function goPmstd()
{
	if(selectedId == "undefined" || selectedId == "") return;

	//strutsAction[0]=1001
	//workCalPmDInsMonthCommonDTO.pmId[0]=4522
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

    //var param = "strutsAction=1001&workCalPmDInsMonthCommonDTO.pmId="+ pmId;
    var param = "strutsAction=1001&maPmMstrCommonDTO.pmId="+ pmId;

    openWindowWithPost(url, "PM_DETAIL", param, pos);
}

/**
 * 엑셀 다운.
 */
 function goExcel()
 {
 	//excelAction(myGrid);
	 workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.pmInsDSchedId'].value = "";
	    excelServerAction("workCalPmDInsMonthList", workCalPmDInsMonthListForm );
 }

 /**
  * 평상점검일정(월간)
  */
  function goBdreport()
 {
     var dayArray=workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterYyyymm'].value.split('-');
     var year=dayArray[0];
     var month=dayArray[1];
     var preYear=workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.yyyymmdd'].value;
     
     var deptId=workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterDeptId'].value;
     var pmNo=workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterPmNo'].value;
     var equipId=workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEquipId'].value;
     var eqLocId=workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEqLocId'].value;
     var eqCtgId=workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEqCtgId'].value;
     var isLawEq=workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterIsLawEqId'].value;
     var mainMngId=workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterMainMngId'].value;
     var subMngId=workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterSubMngId'].value;
     var eqCtgType=workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterEqCtgTypeId'].value;
     var wkctrId=workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterWkCtrId'].value;
     var woType=workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterWoTypeId'].value;
     var pmType=workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterPmTypeId'].value;
     var workKind=workCalPmDInsMonthListForm.elements['workCalPmDInsMonthCommonDTO.filterWorkKindId'].value;
     
     
     openUbiReport("pmDinsMonth", "month="+month+"&year="+year+"&compNo="+loginUser.compNo+"&preYear="+preYear+"&deptId="+deptId+"&pmNo="+pmNo+"&equipId="+equipId+"&eqLocId="+eqLocId+"&eqCtgId="+eqCtgId+"&isLawEq="+isLawEq+"&mainMngId="+mainMngId+"&subMngId="+subMngId+"&eqCtgType="+eqCtgType+"&wkctrId="+wkctrId+"&woType="+woType+"&pmType="+pmType+"&workKind="+workKind);
 } 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/workCalPmDInsMonthList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.pmInsDSchedId"/><!-- Key -->
<html:hidden property="workCalPmDInsMonthCommonDTO.filterDeptId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.yyyymmdd"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.schedType"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.deptId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.deptDesc"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.eqLocId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.eqLocDesc"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.eqCtgId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.eqCtgDesc"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.eqCtgTypeId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.eqCtgTypeDesc"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.mainMngId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.mainMngName"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.subMngId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.subMngName"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.plfTypeId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.plfTypeDesc"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.isLawEq"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.wkCtrId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.wkCtrDesc"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.equipId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.equipDesc"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.pmNo"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.filterEqLocId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.filterEqCtgId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.filterEqCtgTypeId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.filterPlfTypeId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.filterPlfTypeDesc"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.filterWkCtrId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.filterMainMngId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.filterSubMngId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.filterEquipId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.filterWoTypeId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.filterPmTypeId"/>
<html:hidden property="workCalPmDInsMonthCommonDTO.filterWorkKindId"/>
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
				<div class="b_line"></div>
				<div class="fb_group1">
					
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="form_box">
				<div class="field">
					<label><bean:message key="LABEL.yyyymm"/></label>
					<div class="input_read">
						<html:text property="workCalPmDInsMonthCommonDTO.filterYyyymm" readonly="true"/>
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.pmNo"/></label>
					<div class="input_box">
						<html:text property="workCalPmDInsMonthCommonDTO.filterPmNo" tabindex="10"/>
					</div>
				</div>
				<!-- 관리부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="workCalPmDInsMonthCommonDTO.filterDeptDesc" tabindex="20" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 설비 -->
				<div class="field">
					<label><bean:message key="LABEL.equipDesc"/></label>
					<div class="input_box">
						<html:text property="workCalPmDInsMonthCommonDTO.filterEquipDesc" tabindex="25" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 위치 -->
				<div class="field">
					<label><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="workCalPmDInsMonthCommonDTO.filterEqLocDesc" tabindex="30" />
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
						<html:text property="workCalPmDInsMonthCommonDTO.filterEqCtgDesc" tabindex="35" />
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
						<html:text property="workCalPmDInsMonthCommonDTO.filterIsLawEq" tabindex="60" />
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
						<html:text property="workCalPmDInsMonthCommonDTO.filterMainMngName" tabindex="70" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 관리자(부) -->
				<div class="field">
					<label><bean:message key="LABEL.subManager"/></label>
					<div class="input_box">
						<html:text property="workCalPmDInsMonthCommonDTO.filterSubMngName" tabindex="90" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				
				<!-- 작업그룹 -->
                <div class="field">
                     <label><bean:message key="LABEL.wkCtr"/></label>
                     <div class="input_box">
                        <html:text property="workCalPmDInsMonthCommonDTO.filterWkCtrDesc" tabindex="140" />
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
						<html:text property="workCalPmDInsMonthCommonDTO.filterEqCtgTypeDesc" tabindex="170" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 작업종류  -->
                <div class="field">
                    <label><bean:message key="LABEL.woType"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmDInsMonthCommonDTO.filterWoTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                 <!-- 작업형태  -->
                <div class="field">
                    <label><bean:message key="LABEL.pmType"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmDInsMonthCommonDTO.filterPmTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 작업분류  -->
                <div class="field">
                    <label><bean:message key="LABEL.workKind"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmDInsMonthCommonDTO.filterWorkKindDesc" tabindex="35"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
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
				<div class="b_line"></div>
				<div class="fb_group1">
					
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
				<div class="b_line"></div>
				<div class="fb_group1">
					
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