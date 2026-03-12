<%--===========================================================================
월간작업일정 - 목록
author  kim21017
version $Id: maWoMonthSchedList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.cal.pmmonth.action.MaWoMonthSchedListAction" %>
<%@ page import="dream.work.cal.pmmonth.action.MaWoMonthSchedDetailAction" %>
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
<title><bean:message key='MENU.MONTHPMSCHED'/></title>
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
var woTypeAc;
var wkCtrDescAc;
var subMngAc;
function loadPage() 
{
	//부서
	maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterDeptId'].value    = loginUser.filterDeptId;
	maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterDeptDesc'].value  = loginUser.filterDeptDesc;
	//년월
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterYyyymm'].value = dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);

	if(loginUser.eqLocId!='null'){
		maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterEqLocId'].value = loginUser.eqLocId;
		maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
	}
    if(loginUser.wkctrId!='null'){
    	maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterWkCtrId'].value = loginUser.wkctrId;
    	maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterWkCtrDesc'].value = loginUser.wkctrDesc;
	}
    if(loginUser.eqCtgTypeId!='null'){
    	maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterEqCtgTypeId'].value = loginUser.eqCtgTypeId;
    	maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterEqCtgTypeDesc'].value = loginUser.eqCtgTypeDesc;
	}
    initGrid();
    
    deptAc = new autoC({"maWoMonthSchedCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "maWoMonthSchedCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    equipDescAc = new autoC({"maWoMonthSchedCommonDTO.filterEquipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    equipDescAc.setAcResultMap({
 	        "maWoMonthSchedCommonDTO.filterEquipId":"equip_id"
 	    });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.init();
    
    eqLocDescAc = new autoC({"maWoMonthSchedCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "maWoMonthSchedCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    eqCtgTypeAc = new autoC({"maWoMonthSchedCommonDTO.filterEqCtgDesc":"full_desc"});
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "maWoMonthSchedCommonDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();

	//법정설비여부 AC
    acSysDesc("maWoMonthSchedCommonDTO.filterIsLawEq","maWoMonthSchedCommonDTO.filterIsLawEq","IS_USE",true);
    
    mainMngAc = new autoC({"maWoMonthSchedCommonDTO.filterMainMngName":"emp_name"});
    mainMngAc.setAcDisplay("EMP_NAME");
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "maWoMonthSchedCommonDTO.filterMainMngId":"emp_id"
    });
    mainMngAc.init();
    
    woTypeAc = new autoC({"maWoMonthSchedCommonDTO.filterWoTypeDesc":"description"});
    woTypeAc.setAcDisplay("DESCRIPTION");
    woTypeAc.setAcConditionMap({
        	"list_type":"WO_TYPE",
        	"param2":"PM",
        	"is_use":"Y",
  	   });
    woTypeAc.setTable("TACDSYSD");
    woTypeAc.setAcResultMap({
        "maWoMonthSchedCommonDTO.filterWoTypeId":"cdsysd_no"
    });
    woTypeAc.init();
    
    wkCtrDescAc = new autoC({"maWoMonthSchedCommonDTO.filterWkCtrDesc":"description"});
    wkCtrDescAc.setAcDisplay("DESCRIPTION");
    wkCtrDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    wkCtrDescAc.setTable("TAWKCTR");
    wkCtrDescAc.setAcResultMap({
        "maWoMonthSchedCommonDTO.filterWkCtrId":"wkctr_id"
    });
    wkCtrDescAc.init();

	//설비유형 AC
    acSysDesc("maWoMonthSchedCommonDTO.filterEqCtgTypeDesc","maWoMonthSchedCommonDTO.filterEqCtgTypeId","EQCTG_TYPE");
    
    subMngAc = new autoC({"maWoMonthSchedCommonDTO.filterSubMngName":"emp_name"});
    subMngAc.setAcDisplay("EMP_NAME");
    subMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    subMngAc.setTable("TAEMP");
    subMngAc.setAcResultMap({
        "maWoMonthSchedCommonDTO.filterSubMngId":"emp_id"
    });
    subMngAc.init();

	//주기구분 AC
    acSysDesc("maWoMonthSchedCommonDTO.periodTypeDesc","maWoMonthSchedCommonDTO.periodType","PERIOD_TYPE");
}

/*작업종류 선택후 실행*/
function afterAutoCmpt(code)
{
		if(code=="maWoMonthSchedCommonDTO.filterWoTypeDesc")
		{
		 	var listType = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterWoTypeId'].value+"_TYPE";
			//작업형태  AC
		    acSysDesc("maWoMonthSchedCommonDTO.filterPmTypeDesc","maWoMonthSchedCommonDTO.filterPmTypeId",listType);
		}
}


/*작업종류 선택후 실행*/
function afterSetValue(lovType)
{
	if(lovType=="WO_TYPE")
	{
	 	var listType = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterWoTypeId'].value+"_TYPE";
		//작업형태  AC
	    acSysDesc("maWoMonthSchedCommonDTO.filterPmTypeDesc","maWoMonthSchedCommonDTO.filterPmTypeId",listType);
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
function findGridList(yyyymmdd,deptId,deptDesc,eqLocId,eqLocDesc,eqCtgId,eqCtgDesc,mainMngId,mainMngName,subMngId,subMngName,plfTypeId,plfTypeDesc,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId,equipDesc,pmNo,isLawEq,type,wkCtrId,wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc)
{
    var url = contextPath + "/maWoMonthSchedList.do";
    maWoMonthSchedListForm.elements['strutsAction'].value = '<%=MaWoMonthSchedListAction.MONTH_SCHED_LIST_FIND%>';
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.yyyymmdd'].value     = yyyymmdd;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.schedType'].value    = type;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.deptId'].value       = deptId;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.deptDesc'].value     = deptDesc;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.eqLocId'].value      = eqLocId;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.eqLocDesc'].value    = eqLocDesc;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.eqCtgId'].value      = eqCtgId;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.eqCtgDesc'].value    = eqCtgDesc;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.eqCtgTypeId'].value      = eqCtgTypeId;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.eqCtgTypeDesc'].value    = eqCtgTypeDesc;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.mainMngId'].value    = mainMngId;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.mainMngName'].value  = mainMngName;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.subMngId'].value     = subMngId;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.subMngName'].value   = subMngName;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.plfTypeId'].value    = plfTypeId;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.plfTypeDesc'].value  = plfTypeDesc;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.woTypeId'].value    = woTypeId;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.woTypeDesc'].value  = woTypeDesc;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.pmTypeId'].value    = pmTypeId;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.pmTypeDesc'].value  = pmTypeDesc;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.wkCtrId'].value     = wkCtrId;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.wkCtrDesc'].value   = wkCtrDesc;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.equipId'].value     = equipId;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.equipDesc'].value   = equipDesc;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.isLawEq'].value      = isLawEq;
    maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.pmNo'].value         = pmNo;

   /*  myGrid.clearAll(); setLoading("gridbox");
    $.post(url,FormQueryString(maWoMonthSchedListForm), function(_data){
    	myGrid.parse(_data,"js");
    }); */
    
    doGridAction("Search", myGrid, "gridbox", url, FormQueryString(maWoMonthSchedListForm),"PMSCHEDID","Y");
}

/**
 * 저장후 리스트만 재조회
 */
 function searchList(){
	var url = contextPath + "/maWoMonthSchedList.do";
    maWoMonthSchedListForm.elements['strutsAction'].value = '<%=MaWoMonthSchedListAction.MONTH_SCHED_LIST_FIND%>';
    
    myGrid.clearAll(); setLoading("gridbox");
    $.post(url,FormQueryString(maWoMonthSchedListForm), function(_data){
    	myGrid.parse(_data,"js");
    });
}
/**
 * 월간작업일정 조회
 */
function findSchedList(){
	var url = contextPath + "/maWoMonthSchedList.do";
	maWoMonthSchedListForm.elements['strutsAction'].value = '<%=MaWoMonthSchedListAction.MONTH_SCHED_FIND%>';
	//myGrid.clearAll(); setLoading("gridbox");
	setModal();
	$.post(url,FormQueryString(maWoMonthSchedListForm), function(_data){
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
	
	var deptId      = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterDeptId'].value;
	var deptDesc    = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterDeptDesc'].value;
	var eqLocId     = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterEqLocId'].value;
	var eqLocDesc   = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterEqLocDesc'].value;
	var eqCtgId     = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterEqCtgId'].value;
	var eqCtgDesc   = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterEqCtgDesc'].value;
	var eqCtgTypeId     = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterEqCtgTypeId'].value;
	var eqCtgTypeDesc   = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterEqCtgTypeDesc'].value;
	var mainMngId   = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterMainMngId'].value;
	var mainMngName = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterMainMngName'].value;
	var subMngId    = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterSubMngId'].value;
	var subMngName  = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterSubMngName'].value;
	var plfTypeId   = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterPlfTypeId'].value;
	var plfTypeDesc = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterPlfTypeDesc'].value;
	var woTypeId    = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterWoTypeId'].value;
	var woTypeDesc  = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterWoTypeDesc'].value;
	var pmTypeId    = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterPmTypeId'].value;
	var pmTypeDesc  = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterPmTypeDesc'].value;
	var wkCtrId     = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterWkCtrId'].value;
	var wkCtrDesc   = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterWkCtrDesc'].value;
	var equipId     = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterEquipId'].value;
	var equipDesc   = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterEquipDesc'].value;
	var isLawEq     = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterIsLawEq'].value;
	var pmNo        = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterPmNo'].value;
	
	document.getElementById("month_title").innerText = maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterYyyymm'].value;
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
								+'"'+woTypeId+'"'+", "+'"'+woTypeDesc+'"'+", "+'"'+pmTypeId+'"'+", "+'"'+pmTypeDesc+'"'+", "
								+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
								+'"'+isLawEq+'"'+", "+'"P"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+");'>"+pCnt[i]+"</a></span> / "
				+ "<span class='s'><a href='javascript:findGridList("+'"'+day[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
								+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
								+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
								+'"'+woTypeId+'"'+", "+'"'+woTypeDesc+'"'+", "+'"'+pmTypeId+'"'+", "+'"'+pmTypeDesc+'"'+", "
								+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
								+'"'+isLawEq+'"'+", "+'"S"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+");'>"+sCnt[i]+"</a></span> / "
				+ "<span class='c'><a href='javascript:findGridList("+'"'+day[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
								+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
								+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
								+'"'+woTypeId+'"'+", "+'"'+woTypeDesc+'"'+", "+'"'+pmTypeId+'"'+", "+'"'+pmTypeDesc+'"'+", "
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
	maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.pmSchedId'].value = "";	// 검색시 Tab 이동Key Clear
	maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.yyyymmdd'].value = "";	// 검색시 Tab 이동Key Clear
	findSchedList();
	
    var url = contextPath + "/maWoMonthSchedList.do";
	proGrid = setGridUpdate(url, '<%=MaWoMonthSchedListAction.MONTH_SCHED_CHANGE%>', myGrid, "findSchedList");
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
	maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.pmSchedId'].value =  getValueById(myGrid, selectedId,'PMSCHEDID'); 
	goCommonTabPage(maWoMonthSchedListForm, <%= MaWoMonthSchedDetailAction.MONTH_SCHED_DETAIL_INIT %>, pageId);
}


/**
 * 상세 열기
 */
function goWo()
{ 
	if(selectedId == "undefined" || selectedId == "") return;
	
	var pmStatus = getValueById(myGrid, selectedId, "pmStatusCode");
	var wkOrId = getValueById(myGrid, selectedId, "wkorId");
	var pmType = getValueById(myGrid, selectedId, "PMTYPE");
	var woparam = getValueById(myGrid, selectedId, "WOPARAM");
	pmType = pmType.substring(0,1)+pmType.substring(1,pmType.length).toLowerCase();
	
	if(pmStatus != "P"){
		var url   = contextPath + "/"+woparam+".do";

		var popWidth = 1010;
		var popHeight = 640;

	    // pop up이 중앙에 위치하게 한다.
	    var TopPosition  = (screen.height/2 - popHeight/2);
	    var LeftPosition = (screen.width/2 - popWidth/2);

	    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
	              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
	    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	    
	    var param = "strutsAction=1001&maWoResultMstrCommonDTO.wkOrId="+ wkOrId;
	  
	    openWindowWithPost(url, "WO_DETAIL", param, pos);
	}else{
		alertMessage1('<bean:message key="MESSAGE.MSG0024"/>');
	}
}

function goPmstd()
{
	if(selectedId == "undefined" || selectedId == "") return;
	
	//strutsAction[0]=1001
	//maWoMonthSchedCommonDTO.pmId[0]=4522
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
    
    //var param = "strutsAction=1001&maWoMonthSchedCommonDTO.pmId="+ pmId;
    var param = "strutsAction=1001&maPmMstrCommonDTO.pmId="+ pmId;
    
    openWindowWithPost(url, "PM_DETAIL", param, pos);
}

/**
 * 엑셀 다운.
 */
 function goExcel()
 {
 	//excelAction(myGrid);
	 maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.pmSchedId'].value = "";
	 excelServerAction("maWoMonthSchedList", maWoMonthSchedListForm ); 
 } 
 
/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "maWoMonthSchedDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.pmSchedId'].value = "";
	goCommonTabPage(maWoMonthSchedListForm, '', pageId);	
}

/**
 * 삭제
 */
 function goDelete(){
	//myGrid에 1(2번째)번에 체크가 되어있으면 2번 데이터 가져오기
	 var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'PMSCHEDID'); //Grid, check box column seq, pk column seq
	//체크된게 없으면 return
	 if(typeof delArray == "undefined"){
			alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
			return;
		}
	
  	maWoMonthSchedListForm.strutsAction.value = '<%=MaWoMonthSchedListAction.MONTH_SCHED_LIST_DELETE%>';
  	var url = contextPath + "/maWoMonthSchedList.do";
  	
  	$.post(url,FormQueryString(maWoMonthSchedListForm)+delArray , function(_data){
    	afterDelete();
    });
  }

function afterDelete(){
	goClose('maWoMonthSchedDetail');
	//goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
  }
  
 /**
  * 월별 확정
  */
function goFixMonthly(){
	
	dhtmlx.confirm('<bean:message key="MESSAGE.MSG045"/>', function(result){
		if(result){
			setModal('<bean:message key="MESSAGE.MSG0083"/>');
			maWoMonthSchedListForm.strutsAction.value = '<%=MaWoMonthSchedListAction.MONTH_SCHED_MONTHLY_SCHEDULED%>';
		  	var url = contextPath + "/maWoMonthSchedList.do";
		  	
		  	$.post(url,FormQueryString(maWoMonthSchedListForm) , function(_data){
		  		afterFixMonthly();
		    });
		}
	});
}
function afterFixMonthly(){
	closeModal();
	goClose('maWoMonthSchedDetail');
	goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG044"/>');
}
/**
 * 일별 확정
 */
function goFix(){
	//myGrid에 1(2번째)번에 체크가 되어있으면 2번 데이터 가져오기
	 var fixArray = getSelectRows(myGrid, 'ISDELCHECK', 'PMSCHEDID'); //Grid, check box column seq, pk column seq
	//체크된게 없으면 return
	 if(typeof fixArray == "undefined"){
			alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
			return;
		}
	 
	dhtmlx.confirm('<bean:message key="MESSAGE.MSG045"/>', function(result){
		if(result){
			setModal('<bean:message key="MESSAGE.MSG0083"/>');
			maWoMonthSchedListForm.strutsAction.value = '<%=MaWoMonthSchedListAction.MONTH_SCHED_DAILY_SCHEDULED%>';
		 	var url = contextPath + "/maWoMonthSchedList.do";
		 	
		 	$.post(url,FormQueryString(maWoMonthSchedListForm)+fixArray , function(_data){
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
 * 정기점검일정(월간)
 */
 function goBdreport()
{
    var dayArray=maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterYyyymm'].value.split('-');
    var year=dayArray[0];
    var month=dayArray[1];
    var eqLocId=maWoMonthSchedListForm.elements['maWoMonthSchedCommonDTO.filterEqLocId'].value;
    
    openUbiReport("preWorkMonth", "month="+month+"&year="+year+"&compNo="+loginUser.compNo+"&eqLocId="+eqLocId);
} 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maWoMonthSchedList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maWoMonthSchedCommonDTO.pmSchedId"/><!-- Key -->
<html:hidden property="maWoMonthSchedCommonDTO.filterDeptId"/>
<html:hidden property="maWoMonthSchedCommonDTO.yyyymmdd"/>
<html:hidden property="maWoMonthSchedCommonDTO.schedType"/>
<html:hidden property="maWoMonthSchedCommonDTO.deptId"/>
<html:hidden property="maWoMonthSchedCommonDTO.deptDesc"/>
<html:hidden property="maWoMonthSchedCommonDTO.eqLocId"/>
<html:hidden property="maWoMonthSchedCommonDTO.eqLocDesc"/>
<html:hidden property="maWoMonthSchedCommonDTO.eqCtgId"/>
<html:hidden property="maWoMonthSchedCommonDTO.eqCtgDesc"/>
<html:hidden property="maWoMonthSchedCommonDTO.eqCtgTypeId"/>
<html:hidden property="maWoMonthSchedCommonDTO.eqCtgTypeDesc"/>
<html:hidden property="maWoMonthSchedCommonDTO.mainMngId"/>
<html:hidden property="maWoMonthSchedCommonDTO.mainMngName"/>
<html:hidden property="maWoMonthSchedCommonDTO.subMngId"/>
<html:hidden property="maWoMonthSchedCommonDTO.subMngName"/>
<html:hidden property="maWoMonthSchedCommonDTO.plfTypeId"/>
<html:hidden property="maWoMonthSchedCommonDTO.plfTypeDesc"/>
<html:hidden property="maWoMonthSchedCommonDTO.isLawEq"/>
<html:hidden property="maWoMonthSchedCommonDTO.woTypeId"/>
<html:hidden property="maWoMonthSchedCommonDTO.woTypeDesc"/>
<html:hidden property="maWoMonthSchedCommonDTO.pmTypeId"/>
<html:hidden property="maWoMonthSchedCommonDTO.pmTypeDesc"/>
<html:hidden property="maWoMonthSchedCommonDTO.wkCtrId"/>
<html:hidden property="maWoMonthSchedCommonDTO.wkCtrDesc"/>
<html:hidden property="maWoMonthSchedCommonDTO.equipId"/>
<html:hidden property="maWoMonthSchedCommonDTO.equipDesc"/>
<html:hidden property="maWoMonthSchedCommonDTO.pmNo"/>
<html:hidden property="maWoMonthSchedCommonDTO.filterEqLocId"/>
<html:hidden property="maWoMonthSchedCommonDTO.filterEqCtgId"/>
<html:hidden property="maWoMonthSchedCommonDTO.filterEqCtgTypeId"/>
<html:hidden property="maWoMonthSchedCommonDTO.filterPlfTypeId"/>
<html:hidden property="maWoMonthSchedCommonDTO.filterPlfTypeDesc"/>
<html:hidden property="maWoMonthSchedCommonDTO.filterWoTypeId"/>
<html:hidden property="maWoMonthSchedCommonDTO.filterPmTypeId"/>
<html:hidden property="maWoMonthSchedCommonDTO.filterWkCtrId"/>
<html:hidden property="maWoMonthSchedCommonDTO.filterMainMngId"/>
<html:hidden property="maWoMonthSchedCommonDTO.filterSubMngId"/>
<html:hidden property="maWoMonthSchedCommonDTO.filterEquipId"/>
<html:hidden property="maWoMonthSchedCommonDTO.periodType"/>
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
						<html:text property="maWoMonthSchedCommonDTO.filterYyyymm" readonly="true"/>
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.pmNo"/></label>
					<div class="input_box">
						<html:text property="maWoMonthSchedCommonDTO.filterPmNo" tabindex="10"/>
					</div>
				</div>
				<!-- 관리부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="maWoMonthSchedCommonDTO.filterDeptDesc" tabindex="20" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 설비 -->
				<div class="field">
					<label><bean:message key="LABEL.equipDesc"/></label>
					<div class="input_box">
						<html:text property="maWoMonthSchedCommonDTO.filterEquipDesc" tabindex="25" />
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
						<html:text property="maWoMonthSchedCommonDTO.filterEqLocDesc" tabindex="30" />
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
						<html:text property="maWoMonthSchedCommonDTO.filterEqCtgDesc" tabindex="35" />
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
						<html:text property="maWoMonthSchedCommonDTO.filterIsLawEq" tabindex="60" />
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
						<html:text property="maWoMonthSchedCommonDTO.filterMainMngName" tabindex="70" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 관리자(부) -->
				<div class="field">
					<label><bean:message key="LABEL.subManager"/></label>
					<div class="input_box">
						<html:text property="maWoMonthSchedCommonDTO.filterSubMngName" tabindex="90" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 작업종류  -->
				<div class="field">
					<label><bean:message key="LABEL.woType"/></label>
					<div class="input_box">
						<html:text property="maWoMonthSchedCommonDTO.filterWoTypeDesc" tabindex="120" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 작업형태  -->
				<div class="field">
					<label><bean:message key="LABEL.pmType"/></label>
					<div class="input_box">
						<html:text property="maWoMonthSchedCommonDTO.filterPmTypeDesc" tabindex="130" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>  
				<!-- 작업그룹 -->   
                <div class="field">
                     <label><bean:message key="LABEL.wkCtr"/></label>
                     <div class="input_box">
                        <html:text property="maWoMonthSchedCommonDTO.filterWkCtrDesc" tabindex="140"/>
                         <p class="open_spop">
                             <a>
                                 <span>조회</span>
                             </a>
                         </p>
                   </div>
                </div>
				<!-- 주기 -->
				<div class="field">
					<label><bean:message key="LABEL.cycleDesc"/></label>
					<div class="input_box">
							<html:text property="maWoMonthSchedCommonDTO.cycle" tabindex="150" styleClass="num"/>
					</div>
				</div>
				<!-- 주기구불 -->
				<div class="field">
					<label><bean:message key="LABEL.periodTypeDesc"/></label>
					<div class="input_box">
							<html:text property="maWoMonthSchedCommonDTO.periodTypeDesc" tabindex="160" />
							<p class="open_spop">
								<a><span>조회</span></a>
							</p>
					</div>
				</div>
				<!-- 설비유형  -->
				<div class="field">
					<label><bean:message key="LABEL.eqCtgType"/></label>
					<div class="input_box">
						<html:text property="maWoMonthSchedCommonDTO.filterEqCtgTypeDesc" tabindex="170" />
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
				<a href="javascript:goFixMonthly();" class="b_fix"><span><bean:message key="BUTTON.CONFIRM"/></span></a>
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