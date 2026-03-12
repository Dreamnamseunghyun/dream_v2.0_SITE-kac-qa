<%--===========================================================================
목록
author  jung7126
version $Id: appReadyList.jsp,v 1.1 2015/12/03 01:45:27 jung7126 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.pers.appstb.ready.action.AppReadyListAction" %>
<%@ page import="enhance.dymos.mawo.madaily.action.MaWoDailyDetailAction" %>
<%@ page import="enhance.kac.edu.course.action.EduCourseManualDetailAction" %>
<%@ page import="dream.invt.list.action.InvtPrcDetailAction" %>
<%@ page import="dream.note.dayrpt.action.MaWoDayRptDetailAction" %>
<%@ page import="enhance.kac.work.rpt.rinseditrpt.action.KacRptRinsEditRptAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 결재대기 -->
<title><bean:message key='MENU.APPREADY'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
var detailPage;
var myGrid;

function loadPage() 
{
	initGrid();
}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');

	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		if(!isPrStatus()) return;
		goOpen();
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")});

	myGrid.init();
	// setHeader(myGrid, "gridbox", "goSearch"); // grid, grid id, callBack
	setHeader(myGrid, "gridbox", "afterSetGridHeader"); // grid, grid id, callBack
	}

	function afterSetGridHeader()
	{
		enableAllColumnSorting();
		goSearch();
	}

	function enableAllColumnSorting()
	{
		var colSorting = [];
		for(var i = 0; i < myGrid.getColumnsNum(); i++)
		{
			colSorting.push("str");
		}

		myGrid.setColSorting(colSorting.join(","));
}

function isPrStatus(_rowId) {
	var selectedId=myGrid.getSelectedRowId();
	if(typeof selectedId == "undefined" || selectedId == null) return;

	var isPrStatus = false;
	var zapprProcStatus = getValueById(myGrid, selectedId, 'zapprProcStatusId');
	// null 혹은 대기(WT) 상태만 가능
	if (isNull(zapprProcStatus) || zapprProcStatus == "WT") {
		isPrStatus = true;
	}
	return isPrStatus;
}

function findGridList(gridAction)
{
    var url = contextPath + "/appReadyList.do";
	appReadyListForm.strutsAction.value = '<%=AppReadyListAction.APP_PRC_FIND %>';
    doGridAction(gridAction, myGrid, "gridbox", url, FormQueryString(appReadyListForm), "apprlistId","Y");
}

/**
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_keyId)
{
	setVal("appReadyCommonDTO.apprlistId", _keyId);
	findGridList('ReloadRow');
	setVal("appReadyCommonDTO.apprlistId", "");
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	setVal("appReadyCommonDTO.apprlistId", "");
	findGridList('Search');
}

/**
 * 상세열기
 */
function goOpen()
{
	var selectedId=myGrid.getSelectedRowId();
    if(typeof selectedId == "undefined" || selectedId == null) return;
    
	var objectId = getValueById(myGrid, selectedId,'objectId');
	var apprType = getValueById(myGrid, selectedId,'apprType');

	goClose(detailPage);

	if(apprType == "WODAY") //일일작업일지확인
	{
		detailPage = "maWoDailyDetail";
		appReadyListForm.elements['maWoDailyCommonDTO.wodaylistId'].value = objectId;
		goCommonTabPage(appReadyListForm, <%= MaWoDailyDetailAction.WO_DAILY_DETAIL_INIT %>, detailPage);
		appReadyListForm.elements['maWoDailyCommonDTO.wodaylistId'].value = "";
	}
	if(apprType == "INVTPRC") //투자진행확인
	{
		detailPage = "invtPrcDetail";
		appReadyListForm.elements['invtCommonDTO.invtphaseId'].value = objectId;
		goCommonTabPage(appReadyListForm, <%= InvtPrcDetailAction.INVT_PRC_DETAIL_INIT %>, detailPage);
		appReadyListForm.elements['invtCommonDTO.invtphaseId'].value = "";
	}
	if(apprType == "EDUMANUAL")
    {
        detailPage = "eduCourseManualDetail";
        appReadyListForm.elements['eduCourseManualCommonDTO.eduManualId'].value = objectId;
        goCommonTabPage(appReadyListForm, <%= EduCourseManualDetailAction.EDU_DETAIL_INIT %>, detailPage);
		appReadyListForm.elements['eduCourseManualCommonDTO.eduManualId'].value = "";
    }
	if(apprType == "WRKDAYRPT") //정기점검업무일지
    {
        detailPage = "maWoDayRptRInsDetail";
        appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = objectId;
        goCommonTabPage(appReadyListForm, <%= MaWoDayRptDetailAction.DETAIL_INIT %>, detailPage);
		appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = "";
    }
	if(apprType == "WRKRDAY") // 무선국점검업무일지
    {
        detailPage = "maWoDayRptRadioInsDetail";
        appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = objectId;
        goCommonTabPage(appReadyListForm, <%= MaWoDayRptDetailAction.DETAIL_INIT %>, detailPage);
		appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = "";
    }
	if(apprType == "WRKFDAY") //비행점검업무일지
    {
        detailPage = "maWoDayRptFInsDetail";
        appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = objectId;
        goCommonTabPage(appReadyListForm, <%= MaWoDayRptDetailAction.DETAIL_INIT %>, detailPage);
        appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = "";
    }
	if(apprType == "WRKFUNCDAY")//성능확인점검업무일지
    {
        detailPage = "maWoDayRptFuncInsDetail";
        appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = objectId;
        goCommonTabPage(appReadyListForm, <%= MaWoDayRptDetailAction.DETAIL_INIT %>, detailPage);
		appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = "";
    }
	if(apprType == "INSUPDRPT")//성능확인점검업무일지
    {
        detailPage = "kacRptRinsEditRptDetail";
        appReadyListForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value = objectId;
        goCommonTabPage(appReadyListForm, <%= KacRptRinsEditRptAction.DETAIL_INIT %>, detailPage);
		appReadyListForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value = "";
    }
}

/**
 * 상세열기 버튼
 */
function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
    if(typeof selectedId == "undefined" || selectedId == null) return
    
	var objectId = getValueById(myGrid, selectedId,'objectId');
	var apprType = getValueById(myGrid, selectedId,'apprType');
	
	if(apprType == "WODAY") //일일작업일지확인
	{
		detailPage = "maWoDailyDetail";
		appReadyListForm.elements['maWoDailyCommonDTO.wodaylistId'].value = objectId;
		openQuickTabPage(FormQueryString(appReadyListForm), detailPage);
		appReadyListForm.elements['maWoDailyCommonDTO.wodaylistId'].value = "";
	}
	if(apprType == "INVTPRC") //투자진행확인
	{
		detailPage = "invtPrcDetail";
		appReadyListForm.elements['invtCommonDTO.invtphaseId'].value = objectId;
		openQuickTabPage(FormQueryString(appReadyListForm), detailPage);
		appReadyListForm.elements['invtCommonDTO.invtphaseId'].value = "";
	}
	if(apprType == "EDUMANUAL")
    {
        detailPage = "eduCourseManualDetail";
        appReadyListForm.elements['eduCourseManualCommonDTO.eduManualId'].value = objectId;
        openQuickTabPage(FormQueryString(appReadyListForm), detailPage);
        appReadyListForm.elements['eduCourseManualCommonDTO.eduManualId'].value = "";
    }
	if(apprType == "WRKDAYRPT") //정기점검업무일지
    {
        detailPage = "maWoDayRptRInsDetail";
        appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = objectId;
        openQuickTabPage(FormQueryString(appReadyListForm), detailPage);
        appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = "";
    }
	if(apprType == "WRKRDAY") // 무선국점검업무일지
    {
        detailPage = "maWoDayRptRadioInsDetail";
        appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = objectId;
        openQuickTabPage(FormQueryString(appReadyListForm), detailPage);
        appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = "";
    }
	
	if(apprType == "WRKFDAY") //비행점검업무일지 
    {
        detailPage = "maWoDayRptFInsDetail";
        appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = objectId;
        openQuickTabPage(FormQueryString(appReadyListForm), detailPage);
        appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = "";
    }
	
	if(apprType == "WRKFUNCDAY")//성능확인점검업무일지
    {
        detailPage = "maWoDayRptFuncInsDetail";
        appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = objectId;
        openQuickTabPage(FormQueryString(appReadyListForm), detailPage);
        appReadyListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = "";
    }
	if(apprType == "INSUPDRPT")//성능확인점검업무일지
    {
        detailPage = "kacRptRinsEditRptDetail";
        appReadyListForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value = objectId;
        openQuickTabPage(FormQueryString(appReadyListForm), detailPage);
        appReadyListForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value = "";
    }
} 

function goApprline()
{
	//결재선 선택후 삭제 및 재조회
	var param = "maAppLineCommonDTO.apprlistId="+appReadyListForm.elements['appReadyCommonDTO.apprlistId'].value;
	openLayerPopup("maAppLinePopupList", param);  
}

function goAppraction()
{
	var delArray = "";
	delArray += "&deleteRows="+getValueById(myGrid, myGrid.getSelectedRowId(),'apprusrId');
	delArray += "&deleteRowsExt="+getValueById(myGrid, myGrid.getSelectedRowId(),'apprlistId');
	if(typeof delArray == "undefined") return;

	if(!isPrStatus()) return;

	openLayerPopup("appReadyPopup");
}

// 반려처리 before1 : 시스템 처리상태
function rejectAction(remark) {
	var delArray = "";
	delArray += "&deleteRows="+getValueById(myGrid, myGrid.getSelectedRowId(),'apprusrId');
	delArray += "&deleteRowsExt="+getValueById(myGrid, myGrid.getSelectedRowId(),'apprlistId');

	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	goClose(detailPage);
	updateProcStatus("PR", delArray).done(function(e){
		window.afterSearch = function (_gridId) {
			<%--setModal('<bean:message key="MESSAGE.Z180.322"/>');--%>
			doReject(delArray);
			// 다음 검색에서는 실행되지 않도록 제거
			window.afterSearch = null;
		};
		goSearch();
	});
}

// 반려처리
function doReject(delArray) {
	var url = contextPath + "/appReadyList.do";
	appReadyListForm.strutsAction.value = '<%=AppReadyListAction.APP_READY_REJECT%>';

	$.post(url,FormQueryString(appReadyListForm) + delArray , function(_data){
		alertMessage1("반려했습니다.");
	}).done(function(e){
		afterAppraction();
	});
}

// 승인처리 - before1 : 타입체크
function apprAction(remark)
{
	var apprType = getValueById(myGrid, myGrid.getSelectedRowId(),'apprType');
	appReadyListForm.elements['appReadyCommonDTO.remark'].value = remark;

	if("INSUPDRPT" == apprType
			|| "WRKFUNCDAY" == apprType
			|| "WRKDAYRPT" == apprType){
		checkBdPoint();
	}else {
		appReadyAction();
	}
}

// 승인처리 - before2 : 이상점검 체크
function checkBdPoint() {
	var objectId = getValueById(myGrid, myGrid.getSelectedRowId(),'objectId');
	var apprType = getValueById(myGrid, myGrid.getSelectedRowId(),'apprType');

	appReadyListForm.elements['appReadyCommonDTO.selectedObjId'].value = objectId;
	appReadyListForm.elements['appReadyCommonDTO.selectedApprType'].value = apprType;

	var url = contextPath + "/appReadyList.do";
	var param = "&strutsAction=" + '<%=AppReadyListAction.APP_CHECK_BDPOINT%>'
			+  "&" + FormQueryString(appReadyListForm);

	XMLHttpPostVal(url, param, 'afterCheckBdPoint');
}

// 승인처리 - before3 : 이상점검 체크
function afterCheckBdPoint(ajaxXmlDoc) {
	rtnMsg = parseXmlDoc(ajaxXmlDoc, 'DESC');

	if("-1"!=rtnMsg) {
		closeModal();
		getTopPage().dhtmlx.confirm(rtnMsg[0], function(result){
			if(result){
				appReadyAction();
			}
		});
	}else {
		if(checkIsUpdate(document)) {
			// 저장후 사용하세요.
			alertMessage1("<bean:message key='MESSAGE.MSG0036'/>");
		}else {
			appReadyAction();
		}
	}

}

// 승인처리 - before4 : 시스템 처리상태
function appReadyAction(){
	var delArray = "";
	delArray += "&deleteRows="+getValueById(myGrid, myGrid.getSelectedRowId(),'apprusrId');
	delArray += "&deleteRowsExt="+getValueById(myGrid, myGrid.getSelectedRowId(),'apprlistId');

	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	goClose(detailPage);
	updateProcStatus("PR", delArray).done(function(e){
		window.afterSearch = function (_gridId) {
			<%--setModal('<bean:message key="MESSAGE.Z180.322"/>');--%>
			doAppReady(delArray);
			// 다음 검색에서는 실행되지 않도록 제거
			window.afterSearch = null;
		};
		goSearch();
	});
}

// 승인처리
function doAppReady(delArray) {
	var url = contextPath + "/appReadyList.do";
	appReadyListForm.strutsAction.value = '<%=AppReadyListAction.APP_READY_ACTION%>';

	$.post(url,FormQueryString(appReadyListForm)+delArray , function(_data){
		alertMessage1("승인했습니다.");
	}).done(function(e){
		afterAppraction();
	});
}

// 시스템 상태처리
function updateProcStatus(_prStatus, delArray) {
	var url = contextPath + "/appReadyList.do";
	appReadyListForm.elements['appReadyCommonDTO.zapprProcStatusId'].value = _prStatus;
	appReadyListForm.strutsAction.value = '<%=AppReadyListAction.UPDATE_PROC_STATUS%>';

	return $.post(url,FormQueryString(appReadyListForm) + delArray);
}

function afterAppraction(_res)
{
	goSearch();
}

/**
 * 결재이력 팝업
 */
function goApprhist()
{
	var selectedId=myGrid.getSelectedRowId();
	if(typeof selectedId == "undefined" || selectedId == null) return
	    
	var objectId = getValueById(myGrid, selectedId,'objectId');
	var apprType = getValueById(myGrid, selectedId,'apprType');
	
    var param ="appReqCommonDTO.objectId="+objectId +
    			"&appReqCommonDTO.apprType="+apprType;
    
    openLayerPopup("maAppPrcList", param);
}

/**
 * 엑셀 다운.
 */
 function goExcel()
 {
 	//excelAction(myGrid);
	 appReadyListForm.elements['appReadyCommonDTO.apprlistId'].value = "";
	    excelServerAction("appReadyList", appReadyListForm );
 }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/appReadyList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maWoDailyCommonDTO.wodaylistId"/> <!--  일일작업확인 -->
<html:hidden property="invtCommonDTO.invtphaseId"/> <!--  투자진행 -->
<html:hidden property="eduCourseManualCommonDTO.eduManualId"/> <!--  교육교범 -->
<html:hidden property="maWoDayRptCommonDTO.wrkDayRptId"/>
<html:hidden property="kacRptRinsEditRptDTO.zinsupdrptId"/>

<html:hidden property="appReadyCommonDTO.apprusrId"/>
<html:hidden property="appReadyCommonDTO.apprlistId"/>
<html:hidden property="appReadyCommonDTO.zapprProcStatusId"/>
<html:hidden property="appReadyCommonDTO.remark"/>
<html:hidden property="appReadyCommonDTO.selectedObjId"/>
<html:hidden property="appReadyCommonDTO.selectedApprType"/>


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
				<!-- 요청일자 -->
				<div class="field">
					<label><bean:message key="LABEL.appReqDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="appReadyCommonDTO.startDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="appReadyCommonDTO.endDate" tabindex="30" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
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
				<div class="stitle_tx"><bean:message key="LABEL.appReadyList"/></div>
			</div>
			<!--<div class="stitle_box"><bean:message key="LABEL.Filter"/></div>  -->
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