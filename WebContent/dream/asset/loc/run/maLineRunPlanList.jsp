<%--===========================================================================
라인가동계획- 목록
author kim21017
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.asset.loc.run.action.MaLineRunPlanListAction" %>
<%@ page import="dream.asset.loc.run.action.MaLineRunPlanDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<head>
<!-- 라인가동계획 -->
<title><bean:message key="MENU.LNRUNPLAN"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;

/** 자동완성 변수 */
var plantTypeAc;
var eqLocDescAc;

function loadPage() 
{
	maLineRunPlanListForm.elements['maLineRunPlanCommonDTO.filterStartWrkDate'].value = getMinusDay(6);
	maLineRunPlanListForm.elements['maLineRunPlanCommonDTO.filterEndWrkDate'].value   = getToday();
	if(loginUser.eqLocId!='null'){
		maLineRunPlanListForm.elements['maLineRunPlanCommonDTO.filterLineId'].value = loginUser.eqLocId;
		maLineRunPlanListForm.elements['maLineRunPlanCommonDTO.filterLineDesc'].value = loginUser.eqLocDesc;
	}
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maLineRunPlanListForm.elements['maLineRunPlanCommonDTO.filterPlantId'].value = loginUser.plant;
		maLineRunPlanListForm.elements['maLineRunPlanCommonDTO.filterPlantDesc'].value = loginUser.plantDesc;
	}
	initGrid();

	plantTypeAc = new autoC({"maLineRunPlanCommonDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setAcResultMap({
        "maLineRunPlanCommonDTO.filterPlantId":"plant"
    });
	plantTypeAc.init();
	
	eqLocDescAc = new autoC({"maLineRunPlanCommonDTO.filterLineDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setAcResultMap({
        "maLineRunPlanCommonDTO.filterLineId":"eqloc_id"
    });
    eqLocDescAc.init();
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    //myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox");setRowSpan(myGrid,"WRKDATE");}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/maLineRunPlanList.do";

    maLineRunPlanListForm.elements['strutsAction'].value = '<%=MaLineRunPlanListAction.LINE_RUN_PLAN_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maLineRunPlanListForm), "lnWrkTimeId");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_failureId)
{
	maLineRunPlanListForm.elements['maLineRunPlanCommonDTO.lnWrkTimeId'].value = _failureId;
	findGridList('ReloadRow');
	maLineRunPlanListForm.elements['maLineRunPlanCommonDTO.lnWrkTimeId'].value = "";
}

/**
 * Filter에서 Sheet 검색을 하는 경우이다.
 */
function goSearch()
{
	maLineRunPlanListForm.elements['maLineRunPlanCommonDTO.lnWrkTimeId'].value = "";    // 검색시 Tab 이동Key Clear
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
    maLineRunPlanListForm.elements['maLineRunPlanCommonDTO.lnWrkTimeId'].value = getValueById(myGrid, selectedId, 'LNWRKTIMEID');

    goCommonTabPage(maLineRunPlanListForm, <%=MaLineRunPlanDetailAction.LINE_RUN_PLAN_DETAIL_INIT%>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('maLineRunPlanDetail');
}

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "maLineRunPlanDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	maLineRunPlanListForm.elements['maLineRunPlanCommonDTO.lnWrkTimeId'].value = "";
    goCommonTabPage(maLineRunPlanListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'LNWRKTIMEID'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    maLineRunPlanListForm.strutsAction.value = '<%=MaLineRunPlanListAction.LINE_RUN_PLAN_LIST_DELETE%>';
    var url = contextPath + "/maLineRunPlanList.do";

    $.post(url,FormQueryString(maLineRunPlanListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('maLineRunPlanDetail', this);
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

/**
 * Excel Export
 */
function goExcel()
{
    excelAction(myGrid);
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/maLineRunPlanList">
<html:hidden property="strutsAction"/>
<html:hidden property="maLineRunPlanCommonDTO.lnWrkTimeId"/><!-- Key -->
<html:hidden property="maLineRunPlanCommonDTO.filterPlantId"/>
<html:hidden property="maLineRunPlanCommonDTO.filterLineId"/>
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
			<!--일자 -->
			<div class="field">
				<label><bean:message key="LABEL.workDate"/></label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="maLineRunPlanCommonDTO.filterStartWrkDate" tabindex="10" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box input_carendar">
						<html:text property="maLineRunPlanCommonDTO.filterEndWrkDate" tabindex="20" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.plant"/></label>
				<div class="input_box">
					<html:text property="maLineRunPlanCommonDTO.filterPlantDesc" tabindex="30" />
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.line"/></label>
				<div class="input_box">
					<html:text property="maLineRunPlanCommonDTO.filterLineDesc" tabindex="40" />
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
			<div class="fb_group2"></div>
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