<%--===========================================================================
월간작업일정 - 목록
author  kim21017
version $Id: workCalPmPastDInsMonthList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.pm.past.action.WorkCalPmPastDInsMonthListAction" %>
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
		workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterYyyymm'].value = dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);
		goSearch();
	}else{
		//부서
		workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterDeptId'].value    = loginUser.filterDeptId;
		workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterDeptDesc'].value  = loginUser.filterDeptDesc;
		//년월
	    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterYyyymm'].value = dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);

		if(loginUser.eqLocId!='null'){
			workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterEqLocId'].value = loginUser.eqLocId;
			workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
		}
	    if(loginUser.wkctrId!='null'){
	    	workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterWkCtrId'].value = loginUser.wkctrId;
	    	workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterWkCtrDesc'].value = loginUser.wkctrDesc;
		}
	    if(loginUser.eqCtgTypeId!='null'){
	    	workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterEqCtgTypeId'].value = loginUser.eqCtgTypeId;
	    	workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterEqCtgTypeDesc'].value = loginUser.eqCtgTypeDesc;
		}
	}
	
    initGrid();

    deptAc = new autoC({"workCalPmPastDInsMonthCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "workCalPmPastDInsMonthCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();

    equipDescAc = new autoC({"workCalPmPastDInsMonthCommonDTO.filterEquipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
           "workCalPmPastDInsMonthCommonDTO.filterEquipId":"equip_id"
       });
    equipDescAc.init();

    eqLocDescAc = new autoC({"workCalPmPastDInsMonthCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "workCalPmPastDInsMonthCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();

    eqCtgTypeAc = new autoC({"workCalPmPastDInsMonthCommonDTO.filterEqCtgDesc":"full_desc"});
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "workCalPmPastDInsMonthCommonDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();

	//법정설비여부 AC
    acSysDesc("workCalPmPastDInsMonthCommonDTO.filterIsLawEq","workCalPmPastDInsMonthCommonDTO.filterIsLawEq","IS_USE",true);
	//설비유형 AC
    acSysDesc("workCalPmPastDInsMonthCommonDTO.filterEqCtgTypeDesc","workCalPmPastDInsMonthCommonDTO.filterEqCtgTypeId","EQCTG_TYPE");

    mainMngAc = new autoC({"workCalPmPastDInsMonthCommonDTO.filterMainMngName":"emp_name"});
    mainMngAc.setAcDisplay("EMP_NAME");
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "workCalPmPastDInsMonthCommonDTO.filterMainMngId":"emp_id"
    });
    mainMngAc.init();

    wkCtrDescAc = new autoC({"workCalPmPastDInsMonthCommonDTO.filterWkCtrDesc":"description"});
    wkCtrDescAc.setAcDisplay("DESCRIPTION");
    wkCtrDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    wkCtrDescAc.setTable("TAWKCTR");
    wkCtrDescAc.setAcResultMap({
        "workCalPmPastDInsMonthCommonDTO.filterWkCtrId":"wkctr_id"
    });
    wkCtrDescAc.init();

    subMngAc = new autoC({"workCalPmPastDInsMonthCommonDTO.filterSubMngName":"emp_name"});
    subMngAc.setAcDisplay("EMP_NAME");
    subMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    subMngAc.setTable("TAEMP");
    subMngAc.setAcResultMap({
        "workCalPmPastDInsMonthCommonDTO.filterSubMngId":"emp_id"
    });
    subMngAc.init();

     /**작업종류*/
     acSysDesc("workCalPmPastDInsMonthCommonDTO.filterWoTypeDesc","workCalPmPastDInsMonthCommonDTO.filterWoTypeId","WO_TYPE");
     /** 작업분류*/
     acSysDesc("workCalPmPastDInsMonthCommonDTO.filterWorkKindDesc","workCalPmPastDInsMonthCommonDTO.filterWorkKindId","WORK_KIND");

}


/*작업종류 선택후 실행*/
function afterAutoCmpt(code)
{
    if(code=="workCalPmPastDInsMonthCommonDTO.filterWoTypeDesc")
    {
        var listType2 = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("workCalPmPastDInsMonthCommonDTO.filterPmTypeDesc","workCalPmPastDInsMonthCommonDTO.filterPmTypeId",listType2);
    }
}


/*작업종류 선택후 실행*/
function afterSetValue(lovType)
{
    if(lovType=="WO_TYPE")
    {
        var listType2 = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("workCalPmPastDInsMonthCommonDTO.filterPmTypeDesc","workCalPmPastDInsMonthCommonDTO.filterPmTypeId",listType2);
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
    var url = contextPath + "/workCalPmPastDInsMonthList.do";
    workCalPmPastDInsMonthListForm.elements['strutsAction'].value = '<%=WorkCalPmPastDInsMonthListAction.MONTH_SCHED_LIST_FIND%>';
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.yyyymmdd'].value     = yyyymmdd;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.schedType'].value    = type;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.deptId'].value       = deptId;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.deptDesc'].value     = deptDesc;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.eqLocId'].value      = eqLocId;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.eqLocDesc'].value    = eqLocDesc;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.eqCtgId'].value      = eqCtgId;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.eqCtgDesc'].value    = eqCtgDesc;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.eqCtgTypeId'].value      = eqCtgTypeId;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.eqCtgTypeDesc'].value    = eqCtgTypeDesc;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.mainMngId'].value    = mainMngId;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.mainMngName'].value  = mainMngName;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.subMngId'].value     = subMngId;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.subMngName'].value   = subMngName;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.plfTypeId'].value    = plfTypeId;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.plfTypeDesc'].value  = plfTypeDesc;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.wkCtrId'].value     = wkCtrId;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.wkCtrDesc'].value   = wkCtrDesc;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.equipId'].value     = equipId;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.equipDesc'].value   = equipDesc;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.isLawEq'].value      = isLawEq;
    workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.pmNo'].value         = pmNo;

   /*  myGrid.clearAll(); setLoading("gridbox");
    $.post(url,FormQueryString(workCalPmPastDInsMonthListForm), function(_data){
    	myGrid.parse(_data,"js");
    }); */

    doGridAction("Search", myGrid, "gridbox", url, FormQueryString(workCalPmPastDInsMonthListForm),"PMINSDSCHEDID","Y");
}

/**
 * 저장후 리스트만 재조회
 */
 function searchList(){
	var url = contextPath + "/workCalPmPastDInsMonthList.do";
    workCalPmPastDInsMonthListForm.elements['strutsAction'].value = '<%=WorkCalPmPastDInsMonthListAction.MONTH_SCHED_LIST_FIND%>';

    myGrid.clearAll(); setLoading("gridbox");
    $.post(url,FormQueryString(workCalPmPastDInsMonthListForm), function(_data){
    	myGrid.parse(_data,"js");
    });
}
/**
 * 월간작업일정 조회
 */
function findSchedList(){
	var url = contextPath + "/workCalPmPastDInsMonthList.do";
	workCalPmPastDInsMonthListForm.elements['strutsAction'].value = '<%=WorkCalPmPastDInsMonthListAction.MONTH_SCHED_FIND%>';
	//myGrid.clearAll(); setLoading("gridbox");
	setModal();
	$.post(url,FormQueryString(workCalPmPastDInsMonthListForm), function(_data){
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

	var deptId      = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterDeptId'].value;
	var deptDesc    = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterDeptDesc'].value;
	var eqLocId     = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterEqLocId'].value;
	var eqLocDesc   = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterEqLocDesc'].value;
	var eqCtgId     = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterEqCtgId'].value;
	var eqCtgDesc   = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterEqCtgDesc'].value;
	var eqCtgTypeId     = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterEqCtgTypeId'].value;
	var eqCtgTypeDesc   = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterEqCtgTypeDesc'].value;
	var mainMngId   = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterMainMngId'].value;
	var mainMngName = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterMainMngName'].value;
	var subMngId    = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterSubMngId'].value;
	var subMngName  = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterSubMngName'].value;
	var plfTypeId   = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterPlfTypeId'].value;
	var plfTypeDesc = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterPlfTypeDesc'].value;
	var wkCtrId     = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterWkCtrId'].value;
	var wkCtrDesc   = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterWkCtrDesc'].value;
	var equipId     = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterEquipId'].value;
	var equipDesc   = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterEquipDesc'].value;
	var isLawEq     = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterIsLawEq'].value;
	var pmNo        = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterPmNo'].value;

	document.getElementById("month_title").innerText = workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.filterYyyymm'].value;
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
	workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.pmInsDSchedId'].value = "";	// 검색시 Tab 이동Key Clear
	workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.yyyymmdd'].value = "";	// 검색시 Tab 이동Key Clear
	findSchedList();

}

function goPmstd()
{
	if(selectedId == "undefined" || selectedId == "") return;

	//strutsAction[0]=1001
	//workCalPmPastDInsMonthCommonDTO.pmId[0]=4522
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

    //var param = "strutsAction=1001&workCalPmPastDInsMonthCommonDTO.pmId="+ pmId;
    var param = "strutsAction=1001&maPmMstrCommonDTO.pmId="+ pmId;

    openWindowWithPost(url, "PM_DETAIL", param, pos);
}

/**
 * 엑셀 다운.
 */
 function goExcel()
 {
 	//excelAction(myGrid);
	 workCalPmPastDInsMonthListForm.elements['workCalPmPastDInsMonthCommonDTO.pmInsDSchedId'].value = "";
	    excelServerAction("workCalPmPastDInsMonthList", workCalPmPastDInsMonthListForm );
 }

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/workCalPmPastDInsMonthList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.pmInsDSchedId"/><!-- Key -->
<html:hidden property="workCalPmPastDInsMonthCommonDTO.filterDeptId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.yyyymmdd"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.schedType"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.deptId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.deptDesc"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.eqLocId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.eqLocDesc"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.eqCtgId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.eqCtgDesc"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.eqCtgTypeId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.eqCtgTypeDesc"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.mainMngId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.mainMngName"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.subMngId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.subMngName"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.plfTypeId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.plfTypeDesc"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.isLawEq"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.wkCtrId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.wkCtrDesc"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.equipId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.equipDesc"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.pmNo"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.filterEqLocId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.filterEqCtgId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.filterEqCtgTypeId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.filterPlfTypeId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.filterPlfTypeDesc"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.filterWkCtrId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.filterMainMngId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.filterSubMngId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.filterEquipId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.filterWoTypeId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.filterPmTypeId"/>
<html:hidden property="workCalPmPastDInsMonthCommonDTO.filterWorkKindId"/>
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
						<html:text property="workCalPmPastDInsMonthCommonDTO.filterYyyymm" readonly="true"/>
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.pmNo"/></label>
					<div class="input_box">
						<html:text property="workCalPmPastDInsMonthCommonDTO.filterPmNo" tabindex="10"/>
					</div>
				</div>
				<!-- 관리부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="workCalPmPastDInsMonthCommonDTO.filterDeptDesc" tabindex="20" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 설비 -->
				<div class="field">
					<label><bean:message key="LABEL.equipDesc"/></label>
					<div class="input_box">
						<html:text property="workCalPmPastDInsMonthCommonDTO.filterEquipDesc" tabindex="25" />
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
						<html:text property="workCalPmPastDInsMonthCommonDTO.filterEqLocDesc" tabindex="30" />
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
						<html:text property="workCalPmPastDInsMonthCommonDTO.filterEqCtgDesc" tabindex="35" />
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
						<html:text property="workCalPmPastDInsMonthCommonDTO.filterIsLawEq" tabindex="60" />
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
						<html:text property="workCalPmPastDInsMonthCommonDTO.filterMainMngName" tabindex="70" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 관리자(부) -->
				<div class="field">
					<label><bean:message key="LABEL.subManager"/></label>
					<div class="input_box">
						<html:text property="workCalPmPastDInsMonthCommonDTO.filterSubMngName" tabindex="90" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				
				<!-- 작업그룹 -->
                <div class="field">
                     <label><bean:message key="LABEL.wkCtr"/></label>
                     <div class="input_box">
                        <html:text property="workCalPmPastDInsMonthCommonDTO.filterWkCtrDesc" tabindex="140" />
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
						<html:text property="workCalPmPastDInsMonthCommonDTO.filterEqCtgTypeDesc" tabindex="170" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 작업종류  -->
                <div class="field">
                    <label><bean:message key="LABEL.woType"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmPastDInsMonthCommonDTO.filterWoTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                 <!-- 작업형태  -->
                <div class="field">
                    <label><bean:message key="LABEL.pmType"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmPastDInsMonthCommonDTO.filterPmTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 작업분류  -->
                <div class="field">
                    <label><bean:message key="LABEL.workKind"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmPastDInsMonthCommonDTO.filterWorkKindDesc" tabindex="35"/>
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
				</div>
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