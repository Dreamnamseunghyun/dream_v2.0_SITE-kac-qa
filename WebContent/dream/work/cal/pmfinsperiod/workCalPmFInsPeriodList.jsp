<%--===========================================================================
예방작업일정(기간) - 목록
author  kim21017
version $Id: workCalPmRInsPeriodList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.cal.pmrinsperiod.action.WorkCalPmRInsPeriodListAction" %>
<%@ page import="dream.work.cal.pmrinsperiod.action.WorkCalPmRInsPeriodDetailAction" %>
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
<!-- 예방작업일정(기간) -->
<title><bean:message key='MENU.FLYINSPERIOD'/></title>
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
var workKindAc;

function loadPage()
{
	if(window.name=="PMSCHED_LIST_POPUP"){

	}else{
		workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.workKindGrp'].value    = "FLYINS";
		//부서
// 		workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.filterDeptId'].value    = loginUser.filterDeptId;
// 		workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.filterDeptDesc'].value  = loginUser.filterDeptDesc;
		
		if(workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.filterStartDate'].value=="" && workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.filterEndDate'].value=="")
		{	
			  workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.filterStartDate'].value   = getMinusDay(7);
			  workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.filterEndDate'].value   = getToday();
		}
		//년월
	    //workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.filterYyyymm'].value = dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);

		if(loginUser.eqLocId!='null'){
			workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.filterEqLocId'].value = loginUser.eqLocId;
			workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
		}
	    if(loginUser.wkctrId!='null'){
	    	workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.filterWkCtrId'].value = loginUser.wkctrId;
	    	workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.filterWkCtrDesc'].value = loginUser.wkctrDesc;
		}
	    if(loginUser.eqCtgTypeId!='null'){
	    	workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.filterEqCtgTypeId'].value = loginUser.eqCtgTypeId;
	    	workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.filterEqCtgTypeDesc'].value = loginUser.eqCtgTypeDesc;
		}
	}

    initGrid();

    deptAc = new autoC({"workCalPmRInsPeriodCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "workCalPmRInsPeriodCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();

    equipDescAc = new autoC({"workCalPmRInsPeriodCommonDTO.filterEquipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
        "workCalPmRInsPeriodCommonDTO.filterEquipId":"equip_id"
    });
    equipDescAc.init();

    eqLocDescAc = new autoC({"workCalPmRInsPeriodCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "workCalPmRInsPeriodCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();

    eqCtgTypeAc = new autoC({"workCalPmRInsPeriodCommonDTO.filterEqCtgDesc":"full_desc"});
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "workCalPmRInsPeriodCommonDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();

    mainMngAc = new autoC({"workCalPmRInsPeriodCommonDTO.filterMainMngName":"emp_name"});
    mainMngAc.setAcDisplay("EMP_NAME");
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "workCalPmRInsPeriodCommonDTO.filterMainMngId":"emp_id"
    });
    mainMngAc.init();

    wkCtrDescAc = new autoC({"workCalPmRInsPeriodCommonDTO.filterWkCtrDesc":"description"});
    wkCtrDescAc.setAcDisplay("DESCRIPTION");
    wkCtrDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    wkCtrDescAc.setTable("TAWKCTR");
    wkCtrDescAc.setAcResultMap({
        "workCalPmRInsPeriodCommonDTO.filterWkCtrId":"wkctr_id"
    });
    wkCtrDescAc.init();

    subMngAc = new autoC({"workCalPmRInsPeriodCommonDTO.filterSubMngName":"emp_name"});
    subMngAc.setAcDisplay("EMP_NAME");
    subMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    subMngAc.setTable("TAEMP");
    subMngAc.setAcResultMap({
        "workCalPmRInsPeriodCommonDTO.filterSubMngId":"emp_id"
    });
    subMngAc.init();
    
    workKindAc = new autoC({"workCalPmRInsPeriodCommonDTO.filterWorkKindDesc":"description"});
    workKindAc.setAcConditionMap({
    	"is_use":"Y"
    	,"list_type":"WORK_KIND"
  	   });
    workKindAc.setAcDConditionMap({
	  	"param1":"workCalPmRInsPeriodCommonDTO.workKindGrp"
  	   });
    workKindAc.setTable("TACDSYSD");
    workKindAc.setAcResultMap({
        "workCalPmRInsPeriodCommonDTO.filterWorkKindId":"cdsysd_no"
    });
    workKindAc.setKeyName("workCalPmRInsPeriodCommonDTO.filterWorkKindId");
    workKindAc.init();
    
  	//법정설비여부  AC
    acSysDesc("workCalPmRInsPeriodCommonDTO.filterIsLawEq","workCalPmRInsPeriodCommonDTO.filterIsLawEq","IS_USE",true);
  	//설비유형  AC
    acSysDesc("workCalPmRInsPeriodCommonDTO.filterEqCtgTypeDesc","workCalPmRInsPeriodCommonDTO.filterEqCtgTypeId","EQCTG_TYPE");
    /**작업종류*/
    acSysDesc("workCalPmRInsPeriodCommonDTO.filterWoTypeDesc","workCalPmRInsPeriodCommonDTO.filterWoTypeId","WO_TYPE");
    /** 일정상태*/
    acSysDesc("workCalPmRInsPeriodCommonDTO.filterPmschedStatusDesc","workCalPmRInsPeriodCommonDTO.filterPmschedStatusId","PMSCHED_STATUS");
}


/*작업종류 선택후 실행*/
function afterAutoCmpt(code)
{
    if(code=="workCalPmRInsPeriodCommonDTO.filterWoTypeDesc")
    {
        var listType2 = workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("workCalPmRInsPeriodCommonDTO.filterPmTypeDesc","workCalPmRInsPeriodCommonDTO.filterPmTypeId",listType2);
    }
}

/*작업종류 선택후 실행*/
function afterSetValue(lovType)
{
    if(lovType=="WO_TYPE")
    {
        var listType2 = workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("workCalPmRInsPeriodCommonDTO.filterPmTypeDesc","workCalPmRInsPeriodCommonDTO.filterPmTypeId",listType2);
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
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		selectedId = rowId;

		goOpen();
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('workCalPmFInsPeriodDetail');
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
	workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.pmInsSchedId'].value =  getValueById(myGrid, selectedId,'PMINSSCHEDID');
	goCommonTabPage(workCalPmRInsPeriodListForm, <%= WorkCalPmRInsPeriodDetailAction.MONTH_SCHED_DETAIL_INIT %>, pageId);
}

function goSave()
{
	proGrid.sendData();
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/workCalPmFInsPeriodList.do";
    workCalPmRInsPeriodListForm.elements['strutsAction'].value = '<%=WorkCalPmRInsPeriodListAction.MONTH_SCHED_FLYINS_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workCalPmRInsPeriodListForm), "pmInsSchedId","Y");
}

/**
 * 저장후 리스트만 재조회
 */
 function searchList()
 {
	var url = contextPath + "/workCalPmFInsPeriodList.do";
    workCalPmRInsPeriodListForm.elements['strutsAction'].value = '<%=WorkCalPmRInsPeriodListAction.MONTH_SCHED_FLYINS_LIST_FIND%>';

    myGrid.clearAll(); setLoading("gridbox");
    $.post(url,FormQueryString(workCalPmRInsPeriodListForm), function(_data){
    	myGrid.parse(_data,"js");
    });
}




/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	if(checkValidation()) return;
	
	workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.pmInsSchedId'].value = "";	// 검색시 Tab 이동Key Clear
    findGridList('Search', '<%=WorkCalPmRInsPeriodListAction.MONTH_SCHED_LIST_FIND%>');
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
	 workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.pmInsSchedId'].value = "";
	    excelServerAction("workCalPmFInsPeriodList", workCalPmRInsPeriodListForm );  
 }

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "workCalPmFInsPeriodDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	workCalPmRInsPeriodListForm.elements['workCalPmRInsPeriodCommonDTO.pmInsSchedId'].value = "";
	goCommonTabPage(workCalPmRInsPeriodListForm, '', pageId);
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
		
  	workCalPmRInsPeriodListForm.strutsAction.value = '<%=WorkCalPmRInsPeriodListAction.MONTH_SCHED_LIST_DELETE%>';
  	var url = contextPath + "/workCalPmFInsPeriodList.do";

  	$.post(url,FormQueryString(workCalPmRInsPeriodListForm)+delArray , function(_data){
    	afterDelete();
    });
  }

function afterDelete(){
	goClose('workCalPmFInsPeriodDetail');
	//goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
  }

/**
 * 일정 확정
 */
function goConfirm()
{
	//myGrid에 1(2번째)번에 체크가 되어있으면 2번 데이터 가져오기
	var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'PMINSSCHEDID'); //Grid, check box column seq, pk column seq
	//체크된게 없으면 return
	if(typeof selArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	workCalPmRInsPeriodListForm.strutsAction.value = '<%=WorkCalPmRInsPeriodListAction.MONTH_SCHED_LIST_CONFIRM%>';
 	var url = contextPath + "/workCalPmFInsPeriodList.do";

 	$.post(url,FormQueryString(workCalPmRInsPeriodListForm)+selArray , function(_data){
   		afterConfirm();
  	});
}

function afterConfirm(){
	closeModal();
	goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG044"/>');
}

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

/*
 *  특별점검일추가  
 */
function goCreate()
{
	var param = "strutsAction=0";
	// 비행검사 수검만 조회
	param += "&" + "maPmMstrCommonDTO.workKind=FREGINS";
	
	openLayerPopup("maPmMstrPopup", param);	    
}

function openFInsCreatePop(workKind)
{
	var pmInsSchedId = getSelectedRowsVal(myGrid, 'ISDELCHECK', 'PMINSSCHEDID');
	var equipId = getSelectedRowsVal(myGrid, 'ISDELCHECK', 'EQUIPID');
	var workKindId = getSelectedRowsVal(myGrid, 'ISDELCHECK', 'WORKKINDID');
 	
	if(typeof pmInsSchedId == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	
	var param = "strutsAction=0";
	param += "&" + "workCalPmFInsCreateDTO.pmInsSchedId="+pmInsSchedId;
	param += "&" + "workCalPmFInsCreateDTO.equipId="+equipId;
	param += "&" + "workCalPmFInsCreateDTO.workKindArr="+workKindId;
	param += "&" + "workCalPmFInsCreateDTO.workKind="+workKind;
	
	openLayerPopup("workCalPmFInsCreate", param);
}

/**
 * 비행검사 사전일정 생성
 */
function goFpreinscreate()
{
	openFInsCreatePop("FPREINS");
}

/**
 * 비행검사 사후일정 생성
 */
function goFposinscreate()
{
	openFInsCreatePop("FPOSINS");
}

/**
 * 비행검사 결과리포트 생성
 */
function goFrstinscreate()
{
	openFInsCreatePop("FRSTINS");
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/workCalPmFInsPeriodList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.pmInsSchedId"/><!-- Key -->
<html:hidden property="workCalPmRInsPeriodCommonDTO.filterDeptId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.yyyymmdd"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.schedType"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.deptId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.deptDesc"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.eqLocId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.eqLocDesc"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.eqCtgId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.eqCtgDesc"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.mainMngId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.mainMngName"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.subMngId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.subMngName"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.plfTypeId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.plfTypeDesc"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.isLawEq"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.equipId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.equipDesc"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.pmNo"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.filterEqLocId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.filterEqCtgId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.filterEqCtgTypeId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.filterPlfTypeId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.filterPlfTypeDesc"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.filterMainMngId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.filterSubMngId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.filterEquipId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.filterWkCtrId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.filterWoTypeId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.filterPmTypeId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.filterWorkKindId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.filterPmschedStatusId"/>
<html:hidden property="workCalPmRInsPeriodCommonDTO.workKindGrp"/>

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
				<!-- 일자 -->
				<div class="field">
					<label><bean:message key="LABEL.date"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="workCalPmRInsPeriodCommonDTO.filterStartDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="workCalPmRInsPeriodCommonDTO.filterEndDate" tabindex="30" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.pmNo"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsPeriodCommonDTO.filterPmNo" tabindex="10"/>
					</div>
				</div>
				<!-- 관리부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsPeriodCommonDTO.filterDeptDesc" tabindex="20" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 설비 -->
				<div class="field">
					<label><bean:message key="LABEL.equipDesc"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsPeriodCommonDTO.filterEquipDesc" tabindex="25" />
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
						<html:text property="workCalPmRInsPeriodCommonDTO.filterEqLocDesc" tabindex="30" />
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
						<html:text property="workCalPmRInsPeriodCommonDTO.filterEqCtgDesc" tabindex="35" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 법정설비여부 -->
				<div class="field">
					<label><bean:message key="LABEL.isLawEq"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsPeriodCommonDTO.filterIsLawEq" tabindex="60" />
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
						<html:text property="workCalPmRInsPeriodCommonDTO.filterMainMngName" tabindex="70" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 관리자(부) -->
				<div class="field">
					<label><bean:message key="LABEL.subManager"/></label>
					<div class="input_box">
						<html:text property="workCalPmRInsPeriodCommonDTO.filterSubMngName" tabindex="90" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
                <div class="field">
                     <label><bean:message key="LABEL.wkCtr"/></label>
                     <div class="input_box">
                        <html:text property="workCalPmRInsPeriodCommonDTO.filterWkCtrDesc" tabindex="140" />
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
						<html:text property="workCalPmRInsPeriodCommonDTO.filterEqCtgTypeDesc" tabindex="150" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				   <!-- 작업종류  -->
                <div class="field">
                    <label><bean:message key="LABEL.woType"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmRInsPeriodCommonDTO.filterWoTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                 <!-- 작업형태  -->
                <div class="field">
                    <label><bean:message key="LABEL.pmType"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmRInsPeriodCommonDTO.filterPmTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 작업분류  -->
                <div class="field">
                    <label><bean:message key="LABEL.workKind"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmRInsPeriodCommonDTO.filterWorkKindDesc" tabindex="35"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 일정상태  -->
                <div class="field">
                    <label><bean:message key="LABEL.pmSchedStatus"/></label>
                    <div class="input_box">
                        <html:text property="workCalPmRInsPeriodCommonDTO.filterPmschedStatusDesc" tabindex="35"/>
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