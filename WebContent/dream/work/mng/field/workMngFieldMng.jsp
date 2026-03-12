<%--===========================================================================
WorkMng List
author  kim21017
version $Id: workMngFieldMng.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.mng.field.action.WorkMngFieldMngAction" %>
<%@ page import="dream.work.mng.field.action.WorkMngFieldMngDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 현장 가이드 -->
<title><bean:message key='MENU.MNGFIELDMNG'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="consultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
//그리드명
var myGrid;
var mnginsAc;
var apLocAc;
var fdLocAc;
function loadPage() 
{
    initGrid();
    
    //관리검사
    mnginsAc = new autoC({"workMngFieldMngCommonDTO.filterDescription":"description"});
    mnginsAc.setTable("TAMNGINSLST");
    mnginsAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       });
    mnginsAc.setAcResultMap({
        "workMngFieldMngCommonDTO.filterMnginslstId":"mnginslst_id"
    });
    mnginsAc.init();
    
    //공항명
    apLocAc = new autoC({"workMngFieldMngCommonDTO.filterAplocDesc":"full_desc"});
    apLocAc.setTable("TAEQLOC");
    apLocAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       ,"eqloc_lvl_type":"F"
       });
    apLocAc.setAcResultMap({
        "workMngFieldMngCommonDTO.filterAplocId":"eqloc_id"
    });
    apLocAc.init();
    
    //현장명
    fdLocAc = new autoC({"workMngFieldMngCommonDTO.filterFdlocDesc":"full_desc"});
    fdLocAc.setTable("TAEQLOC");
    fdLocAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       ,"eqloc_lvl_type":"L"
       });
    fdLocAc.setAcResultMap({
        "workMngFieldMngCommonDTO.filterFdlocId":"eqloc_id"
    });
    fdLocAc.init();
  
    //상태
    acSysDesc("workMngFieldMngCommonDTO.filterMnginsfieldStatusDesc","workMngFieldMngCommonDTO.filterMnginsfieldStatus","MNGINSFIELD_STATUS");
    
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
    	workMngFieldMngForm.elements['workMngFieldMngCommonDTO.mnginsfieldId'].value = "";
    	return sortColumn("workMngFieldMng", this, workMngFieldMngForm, "MNGINSFIELDID", ind, direction);
	}); */
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/workMngFieldMng.do";
    workMngFieldMngForm.elements['strutsAction'].value = '<%=WorkMngFieldMngAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workMngFieldMngForm), "MNGINSFIELDID","Y");

}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_mnginsfieldId)
{
	workMngFieldMngForm.elements['workMngFieldMngCommonDTO.mnginsfieldId'].value = _mnginsfieldId;
	findGridList('ReloadRow');
	workMngFieldMngForm.elements['workMngFieldMngCommonDTO.mnginsfieldId'].value = "";
}

function goSearch()
{
	workMngFieldMngForm.elements['workMngFieldMngCommonDTO.mnginsfieldId'].value = "";	// 검색시 Tab 이동Key Clear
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
	workMngFieldMngForm.elements['workMngFieldMngCommonDTO.mnginsfieldId'].value =  getValueById(myGrid, selectedId,'mnginsfieldId');  
	goCommonTabPage(workMngFieldMngForm, <%= WorkMngFieldMngDetailAction.DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('workMngFieldMngDetail');
}



/**
 * Excel Export
 */
function goExcel()
{
	workMngFieldMngForm.elements['workMngFieldMngCommonDTO.mnginsfieldId'].value = "";
	excelServerAction("workMngFieldMng", workMngFieldMngForm );  
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workMngFieldMng.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workMngFieldMngCommonDTO.mnginsfieldId"/><!-- Key -->
<html:hidden property="workMngFieldMngCommonDTO.filterMnginslstId"/>
<html:hidden property="workMngFieldMngCommonDTO.filterAplocId"/>
<html:hidden property="workMngFieldMngCommonDTO.filterFdlocId"/>
<html:hidden property="workMngFieldMngCommonDTO.filterMnginsfieldStatus"/>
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
						<html:text property="workMngFieldMngCommonDTO.filterDescription" tabindex="10"/>
						<p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
					</div>
				</div>
				<!-- 공항명 -->
				<div class="field">
					<label><bean:message key="LABEL.airportDesc"/></label>
					<div class="input_box">
						<html:text property="workMngFieldMngCommonDTO.filterAplocDesc" tabindex="30"/>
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
                            <html:text property="workMngFieldMngCommonDTO.filterStartDate" tabindex="20" />
                            <p class="open_calendar"><span>날짜</span></p>
                        </div>
                        <div class="input_box input_carendar">
                            <html:text property="workMngFieldMngCommonDTO.filterEndDate" tabindex="30" />
                            <p class="open_calendar"><span>날짜</span></p>
                        </div>
                    </div>
                </div>
				<!-- 현장명 -->
				<div class="field">
					<label><bean:message key="LABEL.mngFieldDesc"/></label>
					<div class="input_box">
						<html:text property="workMngFieldMngCommonDTO.filterFdlocDesc" tabindex="60"/>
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
						<html:text property="workMngFieldMngCommonDTO.filterMnginsfieldStatusDesc" tabindex="80" />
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