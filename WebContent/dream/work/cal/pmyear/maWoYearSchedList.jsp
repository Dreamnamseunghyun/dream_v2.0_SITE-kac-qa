<%--===========================================================================
연간작업일정 - 목록
author  kim21017
version $Id: maWoYearSchedList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.cal.pmyear.action.MaWoYearSchedListAction" %>
<%@ page import="dream.work.cal.pmyear.action.MaWoYearSchedDetailAction" %>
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
<title><bean:message key='MENU.YEARPMSCHED'/></title>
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
var pmTypeAc;
function loadPage() 
{
	//부서
	maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterDeptId'].value    = loginUser.filterDeptId;
	maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterDeptDesc'].value  = loginUser.filterDeptDesc;
	//년도	
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterYear'].value = dateToData(getToday()).substr(0, 4);
	if(loginUser.eqLocId!='null'){
		maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqLocId'].value = loginUser.eqLocId;
		maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
	}
    if(loginUser.wkctrId!='null'){
    	maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterWkCtrId'].value = loginUser.wkctrId;
    	maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterWkCtrDesc'].value = loginUser.wkctrDesc;
	}
    if(loginUser.eqCtgTypeId!='null'){
    	maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqCtgTypeId'].value = loginUser.eqCtgTypeId;
    	maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqCtgTypeDesc'].value = loginUser.eqCtgTypeDesc;
	}
    
    initGrid();
  
    deptAc = new autoC({"maWoYearSchedCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "maWoYearSchedCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    equipDescAc = new autoC({"maWoYearSchedCommonDTO.filterEquipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    equipDescAc.setAcResultMap({
        "maWoYearSchedCommonDTO.filterEquipId":"equip_id"
    });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.init();
    
    eqLocDescAc = new autoC({"maWoYearSchedCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "maWoYearSchedCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    eqCtgTypeAc = new autoC({"maWoYearSchedCommonDTO.filterEqCtgDesc":"full_desc"});
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "maWoYearSchedCommonDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();

	//법정설비유형  AC
    acSysDesc("maWoYearSchedCommonDTO.filterIsLawEq","maWoYearSchedCommonDTO.filterIsLawEq","IS_USE",true);
    
    mainMngAc = new autoC({"maWoYearSchedCommonDTO.filterMainMngName":"emp_name"});
    mainMngAc.setAcDisplay("EMP_NAME");
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "maWoYearSchedCommonDTO.filterMainMngId":"emp_id"
    });
    mainMngAc.init();
    
    woTypeAc = new autoC({"maWoYearSchedCommonDTO.filterWoTypeDesc":"description"});
    woTypeAc.setAcDisplay("DESCRIPTION");
    woTypeAc.setAcConditionMap({
        	"list_type":"WO_TYPE",
        	"param2":"PM",
        	"is_use":"Y"
  	   });
    woTypeAc.setTable("TACDSYSD");
    woTypeAc.setAcResultMap({
        "maWoYearSchedCommonDTO.filterWoTypeId":"cdsysd_no"
    });
    woTypeAc.init();
    
    wkCtrDescAc = new autoC({"maWoYearSchedCommonDTO.filterWkCtrDesc":"description"});
    wkCtrDescAc.setAcDisplay("DESCRIPTION");
    wkCtrDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    wkCtrDescAc.setTable("TAWKCTR");
    wkCtrDescAc.setAcResultMap({
        "maWoYearSchedCommonDTO.filterWkCtrId":"wkctr_id"
    });
    wkCtrDescAc.init();

	//설비유형  AC
    acSysDesc("maWoYearSchedCommonDTO.filterEqCtgTypeDesc","maWoYearSchedCommonDTO.filterEqCtgTypeId","EQCTG_TYPE");
    
    subMngAc = new autoC({"maWoYearSchedCommonDTO.filterSubMngName":"emp_name"});
    subMngAc.setAcDisplay("EMP_NAME");
    subMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    subMngAc.setTable("TAEMP");
    subMngAc.setAcResultMap({
        "maWoYearSchedCommonDTO.filterSubMngId":"emp_id"
    });
    subMngAc.init();
}

/*작업종류 선택후 실행*/
function afterAutoCmpt(code)
{
		if(code=="maWoYearSchedCommonDTO.filterWoTypeDesc")
		{
			if(pmTypeAc) pmTypeAc.destroy();
			
		 	var listType = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterWoTypeId'].value+"_TYPE";
			//작업형태  AC
		    acSysDesc("maWoYearSchedCommonDTO.filterPmTypeDesc","maWoYearSchedCommonDTO.filterPmTypeId",listType);
		}
}


/*작업종류 선택후 실행*/
function afterSetValue(lovType)
{
	if(lovType=="WO_TYPE")
	{
		if(pmTypeAc) pmTypeAc.destroy();
		
	 	var listType = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterWoTypeId'].value+"_TYPE";
		//작업형태  AC
	    acSysDesc("maWoYearSchedCommonDTO.filterPmTypeDesc","maWoYearSchedCommonDTO.filterPmTypeId",listType);
	}
}


/**
 * 그리드 초기화
 */
function initGrid()
{
	var selDate;
	
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.enableEditEvents(true,false,false);
	
	/* myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
		maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.pmSchedId'].value = "";
    	return sortColumn("maWoYearSchedList", this, maWoYearSchedListForm, "pmSchedId", ind, direction);
	}); */
	myGrid.attachEvent("onBeforeSelect",function(rowId, state){

		selectedId = rowId;
		var status 		= getValueById(myGrid, rowId, "WOSTATUS");
		var pmStatus 	= getValueById(myGrid, rowId, "PMSTATUSCODE");
	    var index 		= getIndexById(myGrid, "SCHEDDATE");

		if(status == "C"|| pmStatus == "S") //완료되거나 스케줄 확정되면 스케줄 변화안됨.
		{
			 //disable
			 myGrid.cells(rowId,index).setDisabled(true);
			 //return false;
		}
		else
		{
			myGrid.cells(rowId,index).setDisabled(false);
			//return true;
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
		selDate = getValueById(myGrid, rId, "SCHEDDATE");
		//Validation
		myGrid.cells(myGrid.getSelectedId(),getIndexById(myGrid, "SCHEDDATE")).setAttribute("validate","ValidDate");
	});
	//myGrid.enableValidation(true); 
	myGrid.attachEvent("onValidationError",function(id,ind,value){
		alertMessage1('날짜 형식이 맞지 않습니다. '+value);
		setValueById(myGrid, id, "SCHEDDATE", selDate);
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
function findGridList(yyyymm,deptId,deptDesc,eqLocId,eqLocDesc,eqCtgId,eqCtgDesc,mainMngId,mainMngName,subMngId,subMngName,plfTypeId,plfTypeDesc,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId,equipDesc,pmNo,isLawEq,type,wkCtrId, wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc)
{
    var url = contextPath + "/maWoYearSchedList.do";
    maWoYearSchedListForm.elements['strutsAction'].value = '<%=MaWoYearSchedListAction.YEAR_SCHED_LIST_FIND%>';
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.yyyymm'].value = yyyymm;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.schedType'].value   = type;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.deptId'].value      = deptId;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.deptDesc'].value    = deptDesc;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.eqLocId'].value     = eqLocId;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.eqLocDesc'].value   = eqLocDesc;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.eqCtgId'].value     = eqCtgId;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.eqCtgDesc'].value   = eqCtgDesc;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.eqCtgTypeId'].value     = eqCtgTypeId;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.eqCtgTypeDesc'].value   = eqCtgTypeDesc;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.mainMngId'].value   = mainMngId;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.mainMngName'].value = mainMngName;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.subMngId'].value    = subMngId;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.subMngName'].value  = subMngName;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.plfTypeId'].value   = plfTypeId;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.plfTypeDesc'].value = plfTypeDesc;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.woTypeId'].value    = woTypeId;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.woTypeDesc'].value  = woTypeDesc;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.pmTypeId'].value    = pmTypeId;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.pmTypeDesc'].value  = pmTypeDesc;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.wkCtrId'].value     = wkCtrId;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.wkCtrDesc'].value   = wkCtrDesc;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.equipId'].value     = equipId;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.equipDesc'].value   = equipDesc;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.isLawEq'].value     = isLawEq;
    maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.pmNo'].value        = pmNo;

    /* myGrid.clearAll(); setLoading("gridbox");
    $.post(url,FormQueryString(maWoYearSchedListForm), function(_data){
    	myGrid.parse(_data,"js");
    }); */
    
    doGridAction('Search', myGrid, "gridbox", url, FormQueryString(maWoYearSchedListForm), "pmSchedId", "Y");
}

/**
 * 저장후 리스트만 재조회
 */
 function searchList(){
	 selectedId = "";
	var url = contextPath + "/maWoYearSchedList.do";
    maWoYearSchedListForm.elements['strutsAction'].value = '<%=MaWoYearSchedListAction.YEAR_SCHED_LIST_FIND%>';
    
    myGrid.clearAll(); setLoading("gridbox");
    $.post(url,FormQueryString(maWoYearSchedListForm), function(_data){
    	myGrid.parse(_data,"js");
    });
}
/**
 * 연간작업일정 조회
 */
function findSchedList(){

	var url = contextPath + "/maWoYearSchedList.do";
	maWoYearSchedListForm.elements['strutsAction'].value = '<%=MaWoYearSchedListAction.YEAR_SCHED_FIND%>';
	//myGrid.clearAll(); 
	setModal();
	
	$.post(url,FormQueryString(maWoYearSchedListForm), function(_data){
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
		
		var _year = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterYear'].value;
		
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
	
	var deptId      = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterDeptId'].value;
	var deptDesc    = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterDeptDesc'].value;
	var eqLocId     = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqLocId'].value;
	var eqLocDesc   = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqLocDesc'].value;
	var eqCtgId     = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqCtgId'].value;
	var eqCtgDesc   = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqCtgDesc'].value;
	var eqCtgTypeId     = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqCtgTypeId'].value;
	var eqCtgTypeDesc   = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqCtgTypeDesc'].value;
	var mainMngId   = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterMainMngId'].value;
	var mainMngName = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterMainMngName'].value;
	var subMngId    = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterSubMngId'].value;
	var subMngName  = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterSubMngName'].value;
	var plfTypeId   = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterPlfTypeId'].value;
	var plfTypeDesc = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterPlfTypeDesc'].value;
	var woTypeId    = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterWoTypeId'].value;
	var woTypeDesc  = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterWoTypeDesc'].value;
	var pmTypeId    = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterPmTypeId'].value;
	var pmTypeDesc  = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterPmTypeDesc'].value;
	var wkCtrId     = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterWkCtrId'].value;
	var wkCtrDesc   = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterWkCtrDesc'].value;
	var isLawEq     = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterIsLawEq'].value;
	var equipId     = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEquipId'].value;
	var equipDesc   = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEquipDesc'].value;
	var pmNo        = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterPmNo'].value;

	document.getElementById("year_title").innerText = yyyymm[0].substr(0, 4)+"<bean:message key='LABEL.year'/>";
	
	for(var i=0;i<yyyymm.length;i++){
		var str = "<span class='p'><a href='javascript:findGridList("+'"'+yyyymm[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
							+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
							+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
							+'"'+woTypeId+'"'+", "+'"'+woTypeDesc+'"'+", "+'"'+pmTypeId+'"'+", "+'"'+pmTypeDesc+'"'+", "
							+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
							+'"'+isLawEq+'"'+", "+'"P"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+");'>"+pCnt[i]+"</a></span> /"+
				  "<span class='s'><a href='javascript:findGridList("+'"'+yyyymm[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
							+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
							+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
							+'"'+woTypeId+'"'+", "+'"'+woTypeDesc+'"'+", "+'"'+pmTypeId+'"'+", "+'"'+pmTypeDesc+'"'+", "
							+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
							+'"'+isLawEq+'"'+", "+'"S"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+");'>"+sCnt[i]+"</a></span> /"+
				  "<span class='c'><a href='javascript:findGridList("+'"'+yyyymm[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
							+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
							+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
							+'"'+woTypeId+'"'+", "+'"'+woTypeDesc+'"'+", "+'"'+pmTypeId+'"'+", "+'"'+pmTypeDesc+'"'+", "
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

	var deptId      = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterDeptId'].value;
	var deptDesc    = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterDeptDesc'].value;
	var eqLocId     = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqLocId'].value;
	var eqLocDesc   = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqLocDesc'].value;
	var eqCtgId     = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqCtgId'].value;
	var eqCtgDesc   = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqCtgDesc'].value;
	var eqCtgTypeId     = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqCtgTypeId'].value;
	var eqCtgTypeDesc   = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqCtgTypeDesc'].value;
	var mainMngId   = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterMainMngId'].value;
	var mainMngName = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterMainMngName'].value;
	var subMngId    = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterSubMngId'].value;
	var subMngName  = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterSubMngName'].value;
	var plfTypeId   = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterPlfTypeId'].value;
	var plfTypeDesc = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterPlfTypeDesc'].value;
	var woTypeId    = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterWoTypeId'].value;
	var woTypeDesc  = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterWoTypeDesc'].value;
	var pmTypeId    = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterPmTypeId'].value;
	var pmTypeDesc  = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterPmTypeDesc'].value;
	var wkCtrId     = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterWkCtrId'].value;
	var wkCtrDesc   = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterWkCtrDesc'].value;
	var isLawEq     = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterIsLawEq'].value;
	var equipId     = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEquipId'].value;
	var equipDesc   = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEquipDesc'].value;
	var pmNo        = maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterPmNo'].value;

	document.getElementById("year_title").innerText = yyyymm[0].substr(0, 4)+"<bean:message key='LABEL.year'/>";
	
	for(var i=0;i<yyyymm.length;i++){
		var str = "<span class='p'><a href='javascript:findGridList("+'"'+yyyymm[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
							+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
							+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
							+'"'+woTypeId+'"'+", "+'"'+woTypeDesc+'"'+", "+'"'+pmTypeId+'"'+", "+'"'+pmTypeDesc+'"'+", "
							+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
							+'"'+isLawEq+'"'+", "+'"P"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+");'>"+pCnt[i]+"</a></span> /"+
				  "<span class='s'><a href='javascript:findGridList("+'"'+yyyymm[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
							+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
							+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
							+'"'+woTypeId+'"'+", "+'"'+woTypeDesc+'"'+", "+'"'+pmTypeId+'"'+", "+'"'+pmTypeDesc+'"'+", "
							+'"'+equipId+'"'+", "+'"'+equipDesc+'"'+", "+'"'+pmNo+'"'+", "
							+'"'+isLawEq+'"'+", "+'"S"'+", "+'"'+wkCtrId+'"'+", "+'"'+wkCtrDesc+'"'+", "+'"'+eqCtgTypeId+'"'+", "+'"'+eqCtgTypeDesc+'"'+");'>"+sCnt[i]+"</a></span> /"+
				  "<span class='c'><a href='javascript:findGridList("+'"'+yyyymm[i]+'"'+", "+'"'+deptId+'"'+", "+'"'+deptDesc+'"'+", "
							+'"'+eqLocId+'"'+", "+'"'+eqLocDesc+'"'+", "+'"'+eqCtgId+'"'+", "+'"'+eqCtgDesc+'"'+", "+'"'+mainMngId+'"'+", "
							+'"'+mainMngName+'"'+", "+'"'+subMngId+'"'+", "+'"'+subMngName+'"'+", "+'"'+plfTypeId+'"'+", "+'"'+plfTypeDesc+'"'+", "
							+'"'+woTypeId+'"'+", "+'"'+woTypeDesc+'"'+", "+'"'+pmTypeId+'"'+", "+'"'+pmTypeDesc+'"'+", "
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
	maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.pmSchedId'].value = "";	// 검색시 Tab 이동Key Clear
	maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.yyyymm'].value = "";	// 검색시 Tab 이동Key Clear
	findSchedList();
	
	var url = contextPath + "/maWoYearSchedList.do"; 
	proGrid = setGridUpdate(url, '<%=MaWoYearSchedListAction.YEAR_SCHED_CHANGE%>', myGrid);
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
	maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.pmSchedId'].value =  getValueById(myGrid, selectedId,'PMSCHEDID'); 
	goCommonTabPage(maWoYearSchedListForm, <%= MaWoYearSchedDetailAction.YEAR_SCHED_DETAIL_INIT %>, pageId);
}


/**
 * 상세 열기
 */
/* function goOpen()
{
	goTabPage('maWoYearSchedDetail');
} */

function goWo(){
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
 	maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.pmSchedId'].value = "";	// 검색시 Tab 이동Key Clear
 	excelServerAction("maWoYearSchedList", maWoYearSchedListForm );  
 } 
 
/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "maWoYearSchedDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.pmSchedId'].value = "";
	goCommonTabPage(maWoYearSchedListForm, '', pageId);	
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
	
  	maWoYearSchedListForm.strutsAction.value = '<%=MaWoYearSchedListAction.YEAR_SCHED_LIST_DELETE%>';
  	var url = contextPath + "/maWoYearSchedList.do";
  	
  	$.post(url,FormQueryString(maWoYearSchedListForm)+delArray , function(_data){
    	afterDelete();
    });
  }

function afterDelete(){
	goClose('maWoYearSchedDetail');
	//goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
  }

/**
 * 예비작업일정(연간)
 */
 function goBdreport()
{
    
    var planYear=maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterYear'].value;
    var compNo=loginUser.compNo;
    var eqLocId=maWoYearSchedListForm.elements['maWoYearSchedCommonDTO.filterEqLocId'].value;
    
    openUbiReport("preWorkYear", "compNo="+compNo+"&eqLocId="+eqLocId+"&planYear="+planYear);
} 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maWoYearSchedList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maWoYearSchedCommonDTO.pmSchedId"/><!-- Key -->
<html:hidden property="maWoYearSchedCommonDTO.filterDeptId"/>
<html:hidden property="maWoYearSchedCommonDTO.yyyymm"/>
<html:hidden property="maWoYearSchedCommonDTO.schedType"/>
<html:hidden property="maWoYearSchedCommonDTO.deptId"/>
<html:hidden property="maWoYearSchedCommonDTO.deptDesc"/>
<html:hidden property="maWoYearSchedCommonDTO.eqLocId"/>
<html:hidden property="maWoYearSchedCommonDTO.eqLocDesc"/>
<html:hidden property="maWoYearSchedCommonDTO.eqCtgId"/>
<html:hidden property="maWoYearSchedCommonDTO.eqCtgDesc"/>
<html:hidden property="maWoYearSchedCommonDTO.eqCtgTypeId"/>
<html:hidden property="maWoYearSchedCommonDTO.eqCtgTypeDesc"/>
<html:hidden property="maWoYearSchedCommonDTO.mainMngId"/>
<html:hidden property="maWoYearSchedCommonDTO.mainMngName"/>
<html:hidden property="maWoYearSchedCommonDTO.subMngId"/>
<html:hidden property="maWoYearSchedCommonDTO.subMngName"/>
<html:hidden property="maWoYearSchedCommonDTO.plfTypeId"/>
<html:hidden property="maWoYearSchedCommonDTO.plfTypeDesc"/>
<html:hidden property="maWoYearSchedCommonDTO.woTypeId"/>
<html:hidden property="maWoYearSchedCommonDTO.woTypeDesc"/>
<html:hidden property="maWoYearSchedCommonDTO.pmTypeId"/>
<html:hidden property="maWoYearSchedCommonDTO.pmTypeDesc"/>
<html:hidden property="maWoYearSchedCommonDTO.wkCtrId"/>
<html:hidden property="maWoYearSchedCommonDTO.wkCtrDesc"/>
<html:hidden property="maWoYearSchedCommonDTO.isLawEq"/>
<html:hidden property="maWoYearSchedCommonDTO.equipId"/>
<html:hidden property="maWoYearSchedCommonDTO.equipDesc"/>
<html:hidden property="maWoYearSchedCommonDTO.pmNo"/>
<html:hidden property="maWoYearSchedCommonDTO.filterEqLocId"/>
<html:hidden property="maWoYearSchedCommonDTO.filterEqCtgId"/>
<html:hidden property="maWoYearSchedCommonDTO.filterEqCtgTypeId"/>
<html:hidden property="maWoYearSchedCommonDTO.filterPlfTypeId"/>
<html:hidden property="maWoYearSchedCommonDTO.filterPlfTypeDesc"/>
<html:hidden property="maWoYearSchedCommonDTO.filterWoTypeId"/>
<html:hidden property="maWoYearSchedCommonDTO.filterPmTypeId"/>
<html:hidden property="maWoYearSchedCommonDTO.filterWkCtrId"/>
<html:hidden property="maWoYearSchedCommonDTO.filterMainMngId"/>
<html:hidden property="maWoYearSchedCommonDTO.filterSubMngId"/>
<html:hidden property="maWoYearSchedCommonDTO.filterEquipId"/>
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
						<html:text property="maWoYearSchedCommonDTO.filterYear" readonly="true"/>
						<p class="open_year_calendar"><span>날짜</span></p>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.pmNo"/></label>
					<div class="input_box">
						<html:text property="maWoYearSchedCommonDTO.filterPmNo" tabindex="10"/>
					</div>
				</div>
				<!-- 관리부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="maWoYearSchedCommonDTO.filterDeptDesc" tabindex="20" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.equipDesc"/></label>
					<div class="input_box">
						<html:text property="maWoYearSchedCommonDTO.filterEquipDesc" tabindex="25" />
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
						<html:text property="maWoYearSchedCommonDTO.filterEqLocDesc" tabindex="30" />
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
						<html:text property="maWoYearSchedCommonDTO.filterEqCtgDesc" tabindex="35" />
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
						<html:text property="maWoYearSchedCommonDTO.filterIsLawEq" tabindex="60" />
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
						<html:text property="maWoYearSchedCommonDTO.filterMainMngName" tabindex="70" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 관리자(부) -->
				<div class="field">
					<label><bean:message key="LABEL.subManager"/></label>
					<div class="input_box">
						<html:text property="maWoYearSchedCommonDTO.filterSubMngName" tabindex="90" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 작업종류  -->
				<div class="field">
					<label><bean:message key="LABEL.woType"/></label>
					<div class="input_box">
						<html:text property="maWoYearSchedCommonDTO.filterWoTypeDesc" tabindex="120" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 작업형태  -->
				<div class="field">
					<label><bean:message key="LABEL.pmType"/></label>
					<div class="input_box">
						<html:text property="maWoYearSchedCommonDTO.filterPmTypeDesc" tabindex="130" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>  
				<!-- 작업그룹  -->
                <div class="field">
                     <label><bean:message key="LABEL.wkCtr"/></label>
                     <div class="input_box">
                        <html:text property="maWoYearSchedCommonDTO.filterWkCtrDesc" tabindex="140" />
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
						<html:text property="maWoYearSchedCommonDTO.filterEqCtgTypeDesc" tabindex="150" />
						<p class="open_spop"><a><span>조회</span></a></p>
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