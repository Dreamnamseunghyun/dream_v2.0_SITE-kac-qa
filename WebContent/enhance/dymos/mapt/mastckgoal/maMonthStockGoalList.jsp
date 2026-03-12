<%--===========================================================================
월별재고목표- 목록
author kim21017
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.mapt.mastckgoal.action.MaMonthStockGoalListAction" %>
<%@ page import="enhance.dymos.mapt.mastckgoal.action.MaMonthStockGoalDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %> 
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<head>
<!-- 월별재고목표 -->
<title><bean:message key="MENU.MONTHSTOCKGOAL"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;

/** 자동완성 변수 */
var plantTypeAc;
var wareHouseAc;

function loadPage() 
{
	initGrid();

	maMonthStockGoalListForm.elements['maMonthStockGoalCommonDTO.filterStartDate'].value = dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);
	maMonthStockGoalListForm.elements['maMonthStockGoalCommonDTO.filterEndDate'].value   = dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);

	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maMonthStockGoalListForm.elements['maMonthStockGoalCommonDTO.filterPlantId'].value = loginUser.plant;
		maMonthStockGoalListForm.elements['maMonthStockGoalCommonDTO.filterPlantDesc'].value = loginUser.plantDesc;
	}
	
	plantTypeAc = new autoC({"maMonthStockGoalCommonDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setKeyName("maMonthStockGoalCommonDTO.filterPlantId");
	plantTypeAc.setAcResultMap({
        "maMonthStockGoalCommonDTO.filterPlantId":"plant"
    });
	plantTypeAc.init();
	
	wareHouseAc = new autoC({"maMonthStockGoalCommonDTO.filterWcodeDesc":"wname"});
    wareHouseAc.setAcDisplay("WNAME");
    wareHouseAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"wh_categ":"PART"
  	   });
    wareHouseAc.setTable("TAWAREHOUSE");
    wareHouseAc.setAcResultMap({
        "maMonthStockGoalCommonDTO.filterWcodeId":"wcode_id"
    });
    wareHouseAc.init();
	
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    //myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox");}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/maMonthStockGoalList.do";

    maMonthStockGoalListForm.elements['strutsAction'].value = '<%=MaMonthStockGoalListAction.MONTH_STOCK_GOAL_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maMonthStockGoalListForm), ["WCODEID","YYYYMM"]);

    myGrid.setNumberFormat("0,000",getCoumnIdx(myGrid,"plantamt"),".",",");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(wcodeId, yyyymm)
{
	maMonthStockGoalListForm.elements['maMonthStockGoalCommonDTO.wcodeId'].value = wcodeId;
	maMonthStockGoalListForm.elements['maMonthStockGoalCommonDTO.yyyymm'].value = yyyymm;
	findGridList('ReloadRow');
	maMonthStockGoalListForm.elements['maMonthStockGoalCommonDTO.wcodeId'].value = "";
	maMonthStockGoalListForm.elements['maMonthStockGoalCommonDTO.yyyymm'].value = "";
}

/**
 * Filter에서 Sheet 검색을 하는 경우이다.
 */
function goSearch()
{
	maMonthStockGoalListForm.elements['maMonthStockGoalCommonDTO.wcodeId'].value = "";    // 검색시 Tab 이동Key Clear
	maMonthStockGoalListForm.elements['maMonthStockGoalCommonDTO.yyyymm'].value = "";    // 검색시 Tab 이동Key Clear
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
    maMonthStockGoalListForm.elements['maMonthStockGoalCommonDTO.wcodeId'].value = getValueById(myGrid, selectedId, 'WCODEID');
    maMonthStockGoalListForm.elements['maMonthStockGoalCommonDTO.yyyymm'].value = getValueById(myGrid, selectedId, 'YYYYMM');

    goCommonTabPage(maMonthStockGoalListForm, <%=MaMonthStockGoalDetailAction.MONTH_STOCK_GOAL_DETAIL_INIT%>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('maMonthStockGoalDetail');
}

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "maMonthStockGoalDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	maMonthStockGoalListForm.elements['maMonthStockGoalCommonDTO.wcodeId'].value = "";
	maMonthStockGoalListForm.elements['maMonthStockGoalCommonDTO.yyyymm'].value = "";
    goCommonTabPage(maMonthStockGoalListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'WCODEID','YYYYMM'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    maMonthStockGoalListForm.strutsAction.value = '<%=MaMonthStockGoalListAction.MONTH_STOCK_GOAL_LIST_DELETE%>';
    var url = contextPath + "/maMonthStockGoalList.do";

    $.post(url,FormQueryString(maMonthStockGoalListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('maMonthStockGoalDetail', this);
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
<html:form action="/maMonthStockGoalList">
<html:hidden property="strutsAction"/>
<html:hidden property="maMonthStockGoalCommonDTO.wcodeId"/><!-- Key1 -->
<html:hidden property="maMonthStockGoalCommonDTO.yyyymm"/><!-- Key2 -->
<html:hidden property="maMonthStockGoalCommonDTO.filterWcodeId"/>
<html:hidden property="maMonthStockGoalCommonDTO.filterPlantId"/>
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
				<label><bean:message key="LABEL.yyyymm"/></label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="maMonthStockGoalCommonDTO.filterStartDate" tabindex="10" />
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box input_carendar">
						<html:text property="maMonthStockGoalCommonDTO.filterEndDate" tabindex="20" />
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.plant"/></label>
				<div class="input_box">
					<html:text property="maMonthStockGoalCommonDTO.filterPlantDesc" tabindex="30" />
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
            <div class="field">
                <label><bean:message key="LABEL.wname"/></label>
                <div class="input_box">
                     <html:text property="maMonthStockGoalCommonDTO.filterWcodeDesc" tabindex="40" 
                     onblur="valWhouseDesc('maMonthStockGoalCommonDTO.filterWcodeId','maMonthStockGoalCommonDTO.filterWcodeDesc', true);"/>
               <p class="open_spop">
                   <a href="javascript:lovWh('maMonthStockGoalCommonDTO.filterWcodeId', 'maMonthStockGoalCommonDTO.filterWcodeDesc');">
                       <span>조회</span>
                   </a>
               </p>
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