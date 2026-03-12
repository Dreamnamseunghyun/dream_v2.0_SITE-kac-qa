<%--===========================================================================
WorkMngErMng List
author  kim21017
version $Id: workMngErMng.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.mng.er.action.WorkMngErMngAction" %>
<%@ page import="dream.work.mng.er.action.WorkMngErMngDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 프로그램 가이드 -->
<title><bean:message key='MENU.MNGERMNG'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="consultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
//그리드명
var myGrid;
var apLocAc;
var fdLocAc;
var mnginsAc;
function loadPage() 
{
    initGrid();
    //관리검사
    mnginsAc = new autoC({"workMngErMngCommonDTO.filterMnginsDesc":"description"});
    mnginsAc.setTable("TAMNGINSLST");
    mnginsAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       });
    mnginsAc.setAcResultMap({
        "workMngErMngCommonDTO.filterMnginslstId":"mnginslst_id"
    });
    mnginsAc.init();
    //공항명
    apLocAc = new autoC({"workMngErMngCommonDTO.filterAplocDesc":"full_desc"});
    apLocAc.setTable("TAEQLOC");
    apLocAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       ,"eqloc_lvl_type":"F"
       });
    apLocAc.setAcResultMap({
        "workMngErMngCommonDTO.filterAplocId":"eqloc_id"
    });
    apLocAc.init();
    
    //현장명
    fdLocAc = new autoC({"workMngErMngCommonDTO.filterFdlocDesc":"full_desc"});
    fdLocAc.setTable("TAEQLOC");
    fdLocAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       ,"eqloc_lvl_type":"L"
       });
    fdLocAc.setAcResultMap({
        "workMngErMngCommonDTO.filterFdlocId":"eqloc_id"
    });
    fdLocAc.init();
  
    
  //중요정도
    acSysDesc("workMngErMngCommonDTO.filterImptGradeDesc","workMngErMngCommonDTO.filterImptGrade","IMPT_GRADE");
    //종결여부
    acSysDesc("workMngErMngCommonDTO.filterMnginserStatusDesc","workMngErMngCommonDTO.filterMngerStatus","MNGINSER_STATUS");
    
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
    	workMngErMngForm.elements['workMngErMngCommonDTO.mnginserId'].value = "";
    	return sortColumn("workMngErMng", this, workMngErMngForm, "MNGINSERID", ind, direction);
	}); */
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/workMngErMng.do";
    workMngErMngForm.elements['strutsAction'].value = '<%=WorkMngErMngAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workMngErMngForm), "MNGINSERID","Y");

}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_mnginserId)
{
	workMngErMngForm.elements['workMngErMngCommonDTO.mnginserId'].value = _mnginserId;
	findGridList('ReloadRow');
	workMngErMngForm.elements['workMngErMngCommonDTO.mnginserId'].value = "";
}

function goSearch()
{
	workMngErMngForm.elements['workMngErMngCommonDTO.mnginserId'].value = "";	// 검색시 Tab 이동Key Clear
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
	workMngErMngForm.elements['workMngErMngCommonDTO.mnginserId'].value =  getValueById(myGrid, selectedId,'mnginserId');  
	goCommonTabPage(workMngErMngForm, <%= WorkMngErMngDetailAction.FIELD_DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('workMngErMngDetail');
}

/**
 * Excel Export
 */
function goExcel()
{
	workMngErMngForm.elements['workMngErMngCommonDTO.mnginserId'].value = "";
	excelServerAction("workMngErMng", workMngErMngForm );  
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workMngErMng.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workMngErMngCommonDTO.mnginserId"/><!-- Key -->
<html:hidden property="workMngErMngCommonDTO.filterMnginslstId"/><!-- Key -->
<html:hidden property="workMngErMngCommonDTO.filterAplocId"/>
<html:hidden property="workMngErMngCommonDTO.filterFdlocId"/>
<html:hidden property="workMngErMngCommonDTO.filterMnginserStatus"/>
<html:hidden property="workMngErMngCommonDTO.filterImptGrade"/>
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
						<html:text property="workMngErMngCommonDTO.filterMnginsDesc" tabindex="10"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 공항명 -->
				<div class="field">
					<label><bean:message key="LABEL.airportDesc"/></label>
					<div class="input_box">
						<html:text property="workMngErMngCommonDTO.filterAplocDesc" tabindex="30"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 수검기간 -->
				<div class="field">
                    <label><bean:message key="LABEL.examterm"/></label>
                    <div class="calendar_wrap">
                        <div class="input_box input_carendar">
                            <html:text property="workMngErMngCommonDTO.filterStartDate" tabindex="20" />
                            <p class="open_calendar"><span>날짜</span></p>
                        </div>
                        <div class="input_box input_carendar">
                            <html:text property="workMngErMngCommonDTO.filterEndDate" tabindex="30" />
                            <p class="open_calendar"><span>날짜</span></p>
                        </div>
                    </div>
                </div>
				<!-- 현장명 -->
				<div class="field">
					<label><bean:message key="LABEL.mngFieldDesc"/></label>
					<div class="input_box">
						<html:text property="workMngErMngCommonDTO.filterFdlocDesc" tabindex="60"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 중요정도 -->
                <div class="field">
                    <label><bean:message key="LABEL.mngInsGrade"/></label>
                    <div class="input_box">
                        <html:text property="workMngErMngCommonDTO.filterImptGradeDesc" tabindex="70" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
				<!-- 종결여부 -->
				<div class="field">
					<label><bean:message key="LABEL.mngInsStatus"/></label>
					<div class="input_box">
						<html:text property="workMngErMngCommonDTO.filterMnginserStatusDesc" tabindex="80" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 지적사항제목 -->
                <div class="field">
                    <label><bean:message key="LABEL.erTitle"/></label>
                    <div class="input_box">
                        <html:text property="workMngErMngCommonDTO.filterDescription" tabindex="90" />
                    </div>
                </div>
                <!-- 팀장 -->
                <div class="field">
                    <label><bean:message key="LABEL.teamLeader"/></label>
                    <div class="input_box">
                        <html:text property="workMngErMngCommonDTO.filterTleader" tabindex="100" />
                    </div>
                </div>
                <!-- 검사관 -->
                <div class="field">
                    <label><bean:message key="LABEL.examiner"/></label>
                    <div class="input_box">
                        <html:text property="workMngErMngCommonDTO.filterExaminer" tabindex="110" />
                    </div>
                </div>
                <!-- 부적합사항 -->
                <div class="field">
                    <label><bean:message key="LABEL.modcdDesc"/></label>
                    <div class="input_box">
                        <html:text property="workMngErMngCommonDTO.filterNonconformity" tabindex="120" />
                    </div>
                </div>
                <!-- 조치사항 -->
                <div class="field">
                    <label><bean:message key="LABEL.recommend"/></label>
                    <div class="input_box">
                        <html:text property="workMngErMngCommonDTO.filterRecommend" tabindex="130" />
                    </div>
                </div>
                <!-- 조치결과 -->
                <div class="field">
                    <label><bean:message key="LABEL.reCdResult"/></label>
                    <div class="input_box">
                        <html:text property="workMngErMngCommonDTO.filterResult" tabindex="140" />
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