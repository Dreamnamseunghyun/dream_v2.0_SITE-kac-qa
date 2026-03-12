<%--===========================================================================
WorkMng List
author  kim21017
version $Id: workMngList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.mng.action.WorkMngListAction" %>
<%@ page import="dream.work.mng.action.WorkMngDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 프로그램 가이드 -->
<title><bean:message key='MENU.MNGINSPLAN'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
//그리드명
var myGrid;
var apLocAc;
var fdLocAc;
function loadPage() 
{
	if(window.name=="DASHBOARD_POPUP")
	{
	}else{
	    if(workMngListForm.elements['workMngCommonDTO.filterStartDate'].value=='')
		{
		    workMngListForm.elements['workMngCommonDTO.filterStartDate'].value=getYear()+'-01-01';
		}
	    if(workMngListForm.elements['workMngCommonDTO.filterEndDate'].value=='')
	    {
	    	workMngListForm.elements['workMngCommonDTO.filterEndDate'].value=getYear()+'-12-31';
	    }
	}
    
    initGrid();
    
    //공항명
    apLocAc = new autoC({"workMngCommonDTO.filterAplocDesc":"full_desc"});
    apLocAc.setTable("TAEQLOC");
    apLocAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       ,"eqloc_lvl_type":"F"
       });
    apLocAc.setAcResultMap({
        "workMngCommonDTO.filterAplocId":"eqloc_id"
    });
    apLocAc.init();
    
    //현장명
    fdLocAc = new autoC({"workMngCommonDTO.filterFdlocDesc":"full_desc"});
    fdLocAc.setTable("TAEQLOC");
    fdLocAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       ,"eqloc_lvl_type":"L"
       });
    fdLocAc.setAcResultMap({
        "workMngCommonDTO.filterFdlocId":"eqloc_id"
    });
    fdLocAc.init();
  
    //상태
    acSysDesc("workMngCommonDTO.filterMnginslstStatusDesc","workMngCommonDTO.filterMnginslstStatus","MNGINSLST_STATUS");
    
}

function initGrid()
{ 
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goOpen();
	});
    /* myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	workMngListForm.elements['workMngCommonDTO.mnginslstId'].value = "";
    	return sortColumn("workMngList", this, workMngListForm, "MNGINSLSTID", ind, direction);
	}); */
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/workMngList.do";
    workMngListForm.elements['strutsAction'].value = '<%=WorkMngListAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workMngListForm), "MNGINSLSTID","Y");

}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_mnginslstId)
{
	workMngListForm.elements['workMngCommonDTO.mnginslstId'].value = _mnginslstId;
	findGridList('ReloadRow');
	workMngListForm.elements['workMngCommonDTO.mnginslstId'].value = "";
}

function goSearch()
{
	workMngListForm.elements['workMngCommonDTO.mnginslstId'].value = "";	// 검색시 Tab 이동Key Clear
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
	workMngListForm.elements['workMngCommonDTO.mnginslstId'].value =  getValueById(myGrid, selectedId,'mnginslstId');  
	goCommonTabPage(workMngListForm, <%= WorkMngDetailAction.DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('workMngDetail');
}

/**
 * 생성
 */
function goCreate()
{
    createValidationCheck(myGrid, "workMngDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	workMngListForm.elements['workMngCommonDTO.mnginslstId'].value = "";
    goCommonTabPage(workMngListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'MNGINSLSTID'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

    workMngListForm.strutsAction.value = '<%=WorkMngListAction.LIST_DELETE%>';
    var url = contextPath + "/workMngList.do";
    
    $.post(url,FormQueryString(workMngListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('workMngDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

/**
 * Excel Export
 */
function goExcel()
{
	workMngListForm.elements['workMngCommonDTO.mnginslstId'].value = "";
	excelServerAction("workMngList", workMngListForm );  
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workMngList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workMngCommonDTO.mnginslstId"/><!-- Key -->
<html:hidden property="workMngCommonDTO.filterAplocId"/>
<html:hidden property="workMngCommonDTO.filterFdlocId"/>
<html:hidden property="workMngCommonDTO.filterMnginslstStatus"/>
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
				<!-- 관리검사명 -->
				<div class="field">
					<label><bean:message key="LABEL.mngDesc"/></label>
					<div class="input_box">
						<html:text property="workMngCommonDTO.filterDescription" tabindex="10"/>
					</div>
				</div>
				<!-- 공항명 -->
				<div class="field">
					<label><bean:message key="LABEL.airportDesc"/></label>
					<div class="input_box">
						<html:text property="workMngCommonDTO.filterAplocDesc" tabindex="30"/>
						<p class="open_spop">
							<a>
							 <span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 시행기간 -->
				<div class="field">
                    <label><bean:message key="LABEL.excuteTime"/></label>
                    <div class="calendar_wrap">
                        <div class="input_box input_carendar">
                            <html:text property="workMngCommonDTO.filterStartDate" tabindex="20" />
                            <p class="open_calendar"><span>날짜</span></p>
                        </div>
                        <div class="input_box input_carendar">
                            <html:text property="workMngCommonDTO.filterEndDate" tabindex="30" />
                            <p class="open_calendar"><span>날짜</span></p>
                        </div>
                    </div>
                </div>
				<!-- 현장명 -->
				<div class="field">
					<label><bean:message key="LABEL.mngFieldDesc"/></label>
					<div class="input_box">
						<html:text property="workMngCommonDTO.filterFdlocDesc" tabindex="60"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 상태 -->
				<div class="field">
					<label><bean:message key="LABEL.status"/></label>
					<div class="input_box">
						<html:text property="workMngCommonDTO.filterMnginslstStatusDesc" tabindex="80" />
						<p class="open_spop">
							<a>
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