
<%--===========================================================================
근무보고(현장) - 목록
author  youngjoo38
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.work.report.field.action.KacWorkReportFieldAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<head>
<!--  -->
<title><bean:message key="PAGE.kacWorkReportFieldList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">

function loadPage() 
{
	// 시설위치 Default 세팅
	if(loginUser.eqLocId!='null'){
		kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.filterEqLocId'].value = loginUser.eqLocId;
		kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
	}
	
	// 날짜 자동완성 (오늘~오늘)
	kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.filterFromWorkDate'].value = getToday(); 
	kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.filterToWorkDate'].value   = getToday();

	setFunction();

	initGrid();
}

function setFunction()
{
	//현장명
    eqLocAc = new autoC({"kacWorkReportFieldDTO.filterEqLocDesc":"full_desc"});
    eqLocAc.setTable("TAEQLOC");
    eqLocAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
    	,"eqloc_lvl_type":"L"
    })
    eqLocAc.setAcResultMap({
        "kacWorkReportFieldDTO.filterEqLocId":"EQLOC_ID"
    });
    eqLocAc.init();
    
    //근무형태
    acSysDesc("kacWorkReportFieldDTO.filterWorkTypeDesc","kacWorkReportFieldDTO.filterWorkType","WRKTIME_TYPE");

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
        goOpen();
    });
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.wrkRptFieldId'].value = "";
        return sortColumn("kacWorkReportFieldList", this, kacWorkReportFieldForm, "WRKRPTFIELDID", ind, direction);
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); 
    myGrid.init();
    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/kacWorkReportFieldList.do";
    kacWorkReportFieldForm.elements['strutsAction'].value = '<%=KacWorkReportFieldAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(kacWorkReportFieldForm), "WRKRPTFIELDID" , "Y");

}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_wrkRptFieldId)
{
    kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.wrkRptFieldId'].value = _wrkRptFieldId;
    findGridList('ReloadRow');
    kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.wrkRptFieldId'].value = "";
}

function goSearch()
{
    if(checkValidation()) return;
    kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.wrkRptFieldId'].value = "";  // 검색시 Tab 이동Key Clear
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
    kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.wrkRptFieldId'].value =  getValueById(myGrid, selectedId,'WRKRPTFIELDID');  
    
    goCommonTabPage(kacWorkReportFieldForm, <%= KacWorkReportFieldAction.DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('kacWorkReportFieldDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;

    kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.wrkRptFieldId'].value =  getValueById(myGrid, selectedId,'WRKRPTFIELDID');  
    kacWorkReportFieldForm.elements['strutsAction'].value = '<%=KacWorkReportFieldAction.DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(kacWorkReportFieldForm), 'kacWorkReportFieldDetail'); 
    kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.wrkRptFieldId'].value = "";
} 

/**
 * 생성
 */
function goCreate()
{
    createValidationCheck(myGrid, "kacWorkReportFieldDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
    kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.wrkRptFieldId'].value = "";
    goCommonTabPage(kacWorkReportFieldForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'wrkRptFieldId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }

    kacWorkReportFieldForm.strutsAction.value = '<%=KacWorkReportFieldAction.LIST_DELETE%>';
    var url = contextPath + "/kacWorkReportFieldList.do";
    
    $.post(url,FormQueryString(kacWorkReportFieldForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('kacWorkReportFieldDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

/**
 * Excel Export
 */
function goExcel()
{
    kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.wrkRptFieldId'].value = "";
 	excelServerAction("kacWorkReportFieldList", kacWorkReportFieldForm );  
}

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacWorkReportFieldList">
<html:hidden property="strutsAction"/>
<html:hidden property="kacWorkReportFieldDTO.wrkRptFieldId"/>
<html:hidden property="kacWorkReportFieldDTO.filterEqLocId"/>
<html:hidden property="kacWorkReportFieldDTO.filterWorkType"/>

<!-- searchbox 박스 Line -->
 <div class="section_wrap">
     <div class="sheader_box">
        <div class="sheader_wrap"><a></a></div>
		<div class="stitle_wrap">
			<div class="stitle_icon"><a></a></div>
			<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
		</div>
		<div class="function_box filter not_fold">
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
				<label>현장명</label>
				<div class="input_box">
					<html:text property="kacWorkReportFieldDTO.filterEqLocDesc" tabindex="100"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<div class="field">
				<label>조회조건</label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="kacWorkReportFieldDTO.filterFromWorkDate" tabindex="200" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box input_carendar">
						<html:text property="kacWorkReportFieldDTO.filterToWorkDate" tabindex="300" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
			</div>
			<div class="field">
				<label>근무형태</label>
				<div class="input_box">
					<html:text property="kacWorkReportFieldDTO.filterWorkTypeDesc" tabindex="400"/>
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