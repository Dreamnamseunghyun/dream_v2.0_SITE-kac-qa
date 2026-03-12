<%--===========================================================================
점검작업 - 목록
author  kim21017
version $Id: workPmiRInsList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.pmi.list.action.WorkPmiListAction" %>
<%@ page import="dream.work.pmi.list.action.WorkPmiDetailAction" %>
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
<!-- 작업결과 -->
<title><bean:message key='MENU.maPmInsList'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;
var beforePageId = '';
/** 자동완성 변수 */
var equipDescAc;
var deptAc;
var mainMngAc;
var subMngAc;
var eqLocDescAc;
var eqCtgTypeAc;
var pmTypeAc;
var wkCtrDescAc;
var workKindAc;

function loadPage() 
{
	workPmiListForm.elements['workPmiCommonDTO.workKindGrp'].value    = "RINS";
	
	//작업시작일자, 종료일자 넣기.
	if(workPmiListForm.elements['workPmiCommonDTO.filterStartDate'].value == "" && workPmiListForm.elements['workPmiCommonDTO.filterEndDate'].value == "")
	{
		workPmiListForm.elements['workPmiCommonDTO.filterStartDate'].value   = getMinusDay(1);
		workPmiListForm.elements['workPmiCommonDTO.filterEndDate'].value   = getToday();
	}
	else 
	{
		workPmiListForm.elements['workPmiCommonDTO.filterStartDate'].value   = "";
		workPmiListForm.elements['workPmiCommonDTO.filterEndDate'].value   = "";
	}
	
	if(workPmiListForm.elements['workPmiCommonDTO.filterExcSchedId'].value != "" && workPmiListForm.elements['workPmiCommonDTO.filterExcSchedId'].value != null)
	{
		valSysDirCode('workPmiCommonDTO.filterExcSchedId', 'workPmiCommonDTO.filterExcSchedDesc', 'EXCEED_TYPE','', true);
	}
	
    if(loginUser.eqLocId!='null'){
		workPmiListForm.elements['workPmiCommonDTO.filterEqLocId'].value = loginUser.eqLocId;
		workPmiListForm.elements['workPmiCommonDTO.filterEqLocDesc'].value = loginUser.eqLocDesc; 
	}
    if(loginUser.eqCtgTypeId!='null'){
		workPmiListForm.elements['workPmiCommonDTO.filterEqCtgTypeId'].value = loginUser.eqCtgTypeId;
		workPmiListForm.elements['workPmiCommonDTO.filterEqCtgTypeDesc'].value = loginUser.eqCtgTypeDesc;
	}
    if(loginUser.wkctrId!='null'){
       	workPmiListForm.elements['workPmiCommonDTO.filterWkCtrId'].value = loginUser.wkctrId;
       	workPmiListForm.elements['workPmiCommonDTO.filterWkCtrDesc'].value = loginUser.wkctrDesc;
	}
	
    initGrid();

    equipDescAc = new autoC({"workPmiCommonDTO.filterEquipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    equipDescAc.setAcResultMap({
        "maWoResultMstrCommonDTO.filterEquipId":"equip_id"
    });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.init();
    
    deptAc = new autoC({"workPmiCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "workPmiCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    eqLocDescAc = new autoC({"workPmiCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setAcResultMap({
        "workPmiCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    eqCtgTypeAc = new autoC({"workPmiCommonDTO.filterEqCtgDesc":"full_desc"});
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "workPmiCommonDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();
    
    wkCtrDescAc = new autoC({"workPmiCommonDTO.filterWkCtrDesc":"description"});
    wkCtrDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    wkCtrDescAc.setTable("TAWKCTR");
    wkCtrDescAc.setAcResultMap({
        "workPmiCommonDTO.filterWkCtrId":"wkctr_id"
    });
    wkCtrDescAc.init();
    
    workKindAc = new autoC({"workPmiCommonDTO.workKindDesc":"description"});
    workKindAc.setAcConditionMap({
    	"is_use":"Y",
    	"list_type":"WORK_KIND"
  	   });
    workKindAc.setAcDConditionMap({
    	"param1":"workPmiCommonDTO.workKindGrp"
  	   });
    workKindAc.setTable("TACDSYSD");
    workKindAc.setAcResultMap({
        "workPmiCommonDTO.workKind":"cdsysd_no"
    });
    workKindAc.setKeyName("workPmiCommonDTO.workKind");
    workKindAc.init();
    
    //점검형태
    pmTypeAc = new autoC({"workPmiCommonDTO.filterPmTypeDesc":"description"});
    pmTypeAc.setAcConditionMap({
    	"list_type" :"PMI_TYPE"
       , "comp_no":loginUser.compNo
       , "is_use" : "Y"
       });
    pmTypeAc.setTable("TACDSYSD");
    pmTypeAc.setAcResultMap({
        "workPmiCommonDTO.filterPmTypeId":"cdsysd_no"
    });
    pmTypeAc.init();
    
    /** 작업종류 */
    acSysDesc("workPmiCommonDTO.filterWoTypeDesc","workPmiCommonDTO.filterWoTypeId","WO_TYPE");
    /** 설비종류 */
    acSysDesc("workPmiCommonDTO.filterEqCtgTypeDesc","workPmiCommonDTO.filterEqCtgTypeId","EQCTG_TYPE");
    /** 점검상태 */
    acSysDesc("workPmiCommonDTO.pmschedStatusDesc","workPmiCommonDTO.pmschedStatus","PMSCHED_STATUS");
    /** 운용중지항목 */
    acSysDesc("workPmiCommonDTO.filterIsStopEq","workPmiCommonDTO.filterIsStopEq","IS_USE");
    /** 점검기한 초과예정 */
    acSysDesc("workPmiCommonDTO.filterExcSchedDesc","workPmiCommonDTO.filterExcSchedId","EXCEED_TYPE");
    /** 항목점검결과상태 */
    acSysDesc("workPmiCommonDTO.filterRsltStatusDesc","workPmiCommonDTO.filterRsltStatusId","PM_POINT_RSLT_STATUS");
    /** 주기타입 */
    acSysDesc("workPmiCommonDTO.filterPeriodTypeDesc","workPmiCommonDTO.filterPeriodType","PERIOD_TYPE");
    /** 데이터수정여부 */
    acSysDesc("workPmiCommonDTO.filterIsDataChanged","workPmiCommonDTO.filterIsDataChanged","IS_USE");

    if(workPmiListForm.elements['workPmiCommonDTO.workKind'].value != "")
    {
    	//workPmiListForm.elements['workPmiCommonDTO.filterStartDate'].value = "";
    		
    	var _v = acSysCode("workPmiCommonDTO.workKind","workPmiCommonDTO.workKindDesc","WORK_KIND");
    	_v.exec();
    	
    	var _d = acSysCode("workPmiCommonDTO.pmschedStatus","workPmiCommonDTO.pmschedStatusDesc","PMSCHED_STATUS");
        _d.exec();
    }
}

/*작업종류 선택후 실행*/
function afterAutoCmpt(code)
{
	if(code=="workPmiCommonDTO.filterWoTypeDesc")
	{
	 	var listType2 = workPmiListForm.elements['workPmiCommonDTO.filterWoTypeId'].value+"_TYPE";
	    acSysDesc("workPmiCommonDTO.filterPmTypeDesc","workPmiCommonDTO.filterPmTypeId",listType2);
	}
}


/*작업종류 선택후 실행*/
function afterSetValue(lovType)
{
	if(lovType=="WO_TYPE")
	{
	 	var listType2 = workPmiListForm.elements['workPmiCommonDTO.filterWoTypeId'].value+"_TYPE";
	    acSysDesc("workPmiCommonDTO.filter","workPmiCommonDTO.filterPmTypeId",listType2);
	}
}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goOpen(rowId);
	});
     myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	workPmiListForm.elements['workPmiCommonDTO.pminslistId'].value = "";
    	return sortColumn("workPmiList", this, workPmiListForm, "PMINSLISTID", ind, direction);
	});

	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox", "goSearch"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/workPmiRInsList.do";

    workPmiListForm.elements['strutsAction'].value = '<%=WorkPmiListAction.WORK_PMI_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workPmiListForm), "PMINSLISTID", "Y");
}

/**
 * 엑셀 다운.
 */
 function goExcel()
 {
	workPmiListForm.elements['workPmiCommonDTO.pminslistId'].value = "";
 	excelServerAction("workPmiRInsList", workPmiListForm );  
 }

 
/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	if(checkValidation()) return;
	
	workPmiListForm.elements['workPmiCommonDTO.pminslistId'].value = "";	// 검색시 Tab 이동Key Clear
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
	var form = document.workPmiListForm;
	
	form.elements['workPmiCommonDTO.pminslistId'].value = getValueById(myGrid, selectedId,'PMINSLISTID');
	form.elements['workPmiCommonDTO.refType'].value ="PMIFINS";
	
	goCommonTabPage(form, <%= WorkPmiDetailAction.WORK_PMI_DETAIL_INIT %>, pageId,beforePageId);

	beforePageId = pageId;
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_pminslistId)
{
	workPmiListForm.elements['workPmiCommonDTO.pminslistId'].value = _pminslistId;
	findGridList('ReloadRow');
	workPmiListForm.elements['workPmiCommonDTO.pminslistId'].value = "";
}

/**
 * 상세열기
 */
function goOpen(rowId)
{
	workPmiListForm.elements['workPmiCommonDTO.selectedWorkKindType'].value = getValueById(myGrid, rowId,'WORKKINDID');
	var param = getValueById(myGrid, rowId,'PARAM');
	
	if(param == "") param = 'workPmiRInsDetail';
		
	goTabPage(param);
}

/**
  * 삭제
  */
function goDelete()
{
	var chkedRowsId = getCheckedRows(myGrid, 'ISDELCHECK');
	for(var i = 0 ;i < chkedRowsId.length; i++)
	{
		if(getValueById(myGrid, chkedRowsId[i], "PMSCHEDSTATUS") == "C")
		{
			alertMessage1('<bean:message key="LABEL.delCompPmi"/>'); //완료된 점검 삭제여부
			return;
		}
	}

	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'PMINSLISTID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	
	workPmiListForm.strutsAction.value = '<%=WorkPmiListAction.WORK_PMI_LIST_DELETE%>';
	var url = contextPath + "/workPmiRInsList.do";
	$.post(url,FormQueryString(workPmiListForm)+delArray , function(_data){
    	afterDelete();
    }); 
}

function afterDelete()
{
	goClose(beforePageId);
  	alertMessage1('<bean:message key="MESSAGE.MSG0032"/>');
}

function goBdreport(){
    //goPrint();
    var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'PMINSLISTID'); //Grid, check box column seq, pk column seq
    if(typeof selArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }
    
    var selectArray = selArray.substring(1,selArray.length).split("&");
    var selectStr='';
    for(var i=0; i<selectArray.length;i++){
        selectStr +=","+selectArray[i].split("=")[1];
    }
    
    openUbiReport("pmi", "compNo="+loginUser.compNo+"&pmInsListId="+selectStr);
}

//성능확인
function goEqpdf(){
   
    var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'PMINSLISTID'); //Grid, check box column seq, pk column seq
    if(typeof selArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }
    
    var selectArray = selArray.substring(1,selArray.length).split("&");
    var selectStr='';
    for(var i=0; i<selectArray.length;i++){
        selectStr +=","+selectArray[i].split("=")[1];
    }
    
    openUbiReport("pmiReport", "compNo="+loginUser.compNo+"&pmInsListId="+selectStr);
}

/*
 * 성능확인 결과
 */
function goWopdf(){
    
    var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'PMINSLISTID'); //Grid, check box column seq, pk column seq
    if(typeof selArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }
    
    var selectArray = selArray.substring(1,selArray.length).split("&");
    var selectStr='';
    for(var i=0; i<selectArray.length;i++){
        selectStr +=","+selectArray[i].split("=")[1];
    }
    
    openUbiReport("pmIResult", "compNo="+loginUser.compNo+"&pmInsListId="+selectStr);
}

 /*
 * 성능점검일지
 */
 function goPtreqpdf()
 {
	var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'PMINSLISTID'); //Grid, check box column seq, pk column seq
	var startDate = workPmiListForm.elements['workPmiCommonDTO.filterStartDate'].value;
	var endDate = workPmiListForm.elements['workPmiCommonDTO.filterEndDate'].value;
	
	if(typeof selArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }
    
    var selectArray = selArray.substring(1,selArray.length).split("&");
    var selectStr='';
    for(var i=0; i<selectArray.length;i++){
        selectStr +=","+selectArray[i].split("=")[1];
    }
	 			 
	 openUbiReport("funcRins", "compNo="+loginUser.compNo+"&pmInsListId="+selectStr+"&startDate="+startDate+"&endDate="+endDate);
 }

function goApprpop()
{
//	var equipId = getValueById(myGrid, selectedEqId, "EQUIPID");
   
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


/**
 * 양식대로 점검목록 다운로드(계획)
 */
function goPmcklistexcel()
{
	var selectArray = getSelectedRows(myGrid, 'ISDELCHECK', 'PMINSLISTID'); //Grid, check box column seq, pk column seq
	if(typeof selectArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	var chkedRowsId = getCheckedRows(myGrid, 'ISDELCHECK');
	for(var i = 0; i < chkedRowsId.length; i++)
	{
		if(getValueById(myGrid, chkedRowsId[i], "PMSCHEDSTATUS") != "S")
		{
			//계획확정 상태인 건만 다운로드 가능합니다.
			alertMessage1('<bean:message key="MESSAGE.Z180.311"/>');
			return;
		}
	}
	
	
	var selectRowVal = concatenateSelectedRows(myGrid, 'ISDELCHECK', 'PMINSLISTID', "','");
	excelServerActionSelect("workPmiRInsList", workPmiListForm, 'ExcelList', '<%=WorkPmiListAction.PM_CKLIST_EXCEL_EXPORT%>', selectRowVal );

}

/**
 * 양식대로 점검목록 다운로드(결과)
 */
function goPmckresultexcel()
{

	workPmiListForm.elements['workPmiCommonDTO.pminslistId'].value = "";
	excelServerActionOth("workPmiRInsList", workPmiListForm, 'ExcelList', '<%=WorkPmiListAction.PM_CKRESULT_EXCEL_EXPORT%>');

}


//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workPmiRInsList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workPmiCommonDTO.pminslistId"/><!-- Key -->
<html:hidden property="workPmiCommonDTO.refType"/><!-- Key -->
<html:hidden property="workPmiCommonDTO.filterDeptId"/>
<html:hidden property="workPmiCommonDTO.filterEquipId"/>
<html:hidden property="workPmiCommonDTO.filterEqLocId"/>
<html:hidden property="workPmiCommonDTO.filterEqCtgId"/>
<html:hidden property="workPmiCommonDTO.filterPmTypeId"/>
<html:hidden property="workPmiCommonDTO.filterWoTypeId"/>
<html:hidden property="workPmiCommonDTO.filterEqCtgTypeId"/>
<html:hidden property="workPmiCommonDTO.filterWkCtrId"/>
<html:hidden property="workPmiCommonDTO.filterRsltStatusId"/>
<html:hidden property="workPmiCommonDTO.filterPeriodType"/>
<html:hidden property="workPmiCommonDTO.selectedWkorId"/>
<html:hidden property="workPmiCommonDTO.selectedPmType"/>
<html:hidden property="workPmiCommonDTO.selectedWoType"/>
<html:hidden property="workPmiCommonDTO.selectedWorkKindType"/>
<html:hidden property="workPmiCommonDTO.workKind"/>
<html:hidden property="workPmiCommonDTO.workKindGrp"/>
<html:hidden property="workPmiCommonDTO.pmschedStatus"/>
<html:hidden property="workPmiCommonDTO.filterExcSchedId"/>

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
				<!-- 일자 -->
				<div class="field">
					<label><bean:message key="LABEL.workDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="workPmiCommonDTO.filterStartDate" tabindex="10" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="workPmiCommonDTO.filterEndDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 예방작업번호 -->
				<div class="field">
					<label><bean:message key="LABEL.pmNo"/></label>
					<div class="input_box">
						<html:text property="workPmiCommonDTO.filterPmNo" tabindex="30"/>
					</div>
				</div> 
				<!-- 점검명 -->
				<div class="field">
					<label><bean:message key="LABEL.woName"/></label>
					<div class="input_box">
						<html:text property="workPmiCommonDTO.filterWkOrDesc" tabindex="30"/>
					</div>
				</div> 
				<!-- 관리부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="workPmiCommonDTO.filterDeptDesc" tabindex="40"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 설비 -->
				<div class="field">
					<label><bean:message key="LABEL.equipDesc"/></label>
					<div class="input_box">
						<html:text property="workPmiCommonDTO.filterEquipDesc" tabindex="50" />
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
				<!-- 설비위치 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="workPmiCommonDTO.filterEqLocDesc" tabindex="60"/>
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
				<!-- 설비종류 -->
				<div class="field">
					<label><bean:message key="LABEL.type"/></label>
					<div class="input_box">
						<html:text property="workPmiCommonDTO.filterEqCtgDesc" tabindex="70" />
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
				<!-- 작업종류  -->
				<div class="field">
					<label><bean:message key="LABEL.woType"/></label>
					<div class="input_box">
						<html:text property="workPmiCommonDTO.filterWoTypeDesc" tabindex="110" />
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
	            <!-- 점검형태 -->
				<div class="field">
					<label><bean:message key="LABEL.pmTypeDesc"/></label>
					<div class="input_box">
	    				<html:text property="workPmiCommonDTO.filterPmTypeDesc" tabindex="99" />
	         			<p class="open_spop"><a><span>조회</span></a></p>
	   				</div>
				</div>   
				<!-- 작업그룹  -->
				<div class="field">
                     <label><bean:message key="LABEL.wkCtr"/></label>
                     <div class="input_box">
                        <html:text property="workPmiCommonDTO.filterWkCtrDesc" tabindex="170" />
                         <p class="open_spop">
                             <a><span>조회</span></a>
                         </p>
                   </div>
                </div>
				<!-- 설비유형  -->
				<div class="field">
					<label><bean:message key="LABEL.eqCtgType"/></label>
					<div class="input_box">
						<html:text property="workPmiCommonDTO.filterEqCtgTypeDesc" tabindex="130" />
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
				<!-- 작업분류 -->
	            <div class="field">
	                <label><bean:message key="LABEL.workKind"/></label>
	                <div class="input_box">
	                    <html:text property="workPmiCommonDTO.workKindDesc" tabindex="25" />
	                     <p class="open_spop"><a><span>조회</span></a></p>
	                </div>
	            </div>
	            <!-- 점검작업상태 -->
	            <div class="field">
	                <label><bean:message key="LABEL.pmschedStatus"/></label>
	                <div class="input_box">
	                    <html:text property="workPmiCommonDTO.pmschedStatusDesc" tabindex="35" />
	                     <p class="open_spop"><a><span>조회</span></a></p>
	                </div>
	            </div>
	            <!-- 관리검사 -->
	            <div class="field">
	                <label><bean:message key="LABEL.mngIns"/></label>
	                <div class="input_box">
	                    <html:text property="workPmiCommonDTO.filterMngIns" tabindex="25" />
	                     <p class="open_spop"><a><span>조회</span></a></p>
	                </div>
	            </div>
				<!--  운용중지여부  -->
				<div class="field">
					<label><bean:message key="LABEL.runStop"/></label>
					<div class="input_box">
						<html:text property="workPmiCommonDTO.filterIsStopEq" tabindex="210"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 점검결과 -->
	            <div class="field">
	                <label><bean:message key="LABEL.rsltStatusDesc"/></label>
	                <div class="input_box">
	                    <html:text property="workPmiCommonDTO.filterRsltStatusDesc" tabindex="25" />
	                     <p class="open_spop"><a><span>조회</span></a></p>
	                </div>
	            </div>
	            <!-- 주기  -->
                <div class="field">
                    <label><bean:message key="LABEL.cycleDesc"/></label>
                    <div class="datetime_wrap">
	                    <div class="input_box">
	                    		<html:text property="workPmiCommonDTO.filterCycle" tabindex="35"/>
	                    </div>
	                    <div class="input_box">
	                        <html:text property="workPmiCommonDTO.filterPeriodTypeDesc" tabindex="35"/>
	                        <p class="open_spop"><a><span>조회</span></a></p>
	                    </div>
                    </div>
                </div> 
                <!-- 점검기한 초과예정  -->
				<div class="field">
					<label><bean:message key="LABEL.excSched"/></label>
					<div class="input_box">
						<html:text property="workPmiCommonDTO.filterExcSchedDesc" tabindex="210"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!--  데이터수정여부  -->
				<div class="field">
					<label><bean:message key="LABEL.dataChanged"/></label>
					<div class="input_box">
						<html:text property="workPmiCommonDTO.filterIsDataChanged" tabindex="210"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>            
			</div>
		</div><!--article_box end-->
	</div> <!--  end section_wrap -->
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
		<div class="article_box" id="listBox">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:270px; background-color:white;"></div>
			</div>
		</div>
	 </div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>