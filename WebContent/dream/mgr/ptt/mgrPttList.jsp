<%--===========================================================================
파티션관리 - 목록
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.mgr.ptt.action.MgrPttListAction" %>
<%@ page import="dream.mgr.ptt.action.MgrPttDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 파티션관리 -->
<title><bean:message key='MENU.MGRPTT'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;
var deptAc;
var empAc;

function loadPage() 
{
    initGrid();
    
    acSysDesc("mgrPttCommonDTO.filterPttApply","mgrPttCommonDTO.filterPttApply","IS_USE");
    acSysDesc("mgrPttCommonDTO.filterPttTypeDesc","mgrPttCommonDTO.filterPttType","TABLEPTT_TYPE");
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/mgrPttList.do";
    mgrPttListForm.elements['strutsAction'].value = '<%=MgrPttListAction.MGR_PTT_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(mgrPttListForm), "TABLEID");
}

function findGridRow(_tableId)
{
	// 검색 요청번호와 Tab이동시 요청번호가 다르면 상세에서 입력한것이므로 조회 하지 않는다.
	mgrPttListForm.elements['mgrPttCommonDTO.tableId'].value = _tableId;
	findGridList('ReloadRow');
	mgrPttListForm.elements['mgrPttCommonDTO.tableId'].value = "";
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	mgrPttListForm.elements['mgrPttCommonDTO.tableId'].value = "";	// 검색시 Tab 이동Key Clear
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
   	mgrPttListForm.elements['mgrPttCommonDTO.tableId'].value  = getValueById(myGrid, selectedId, 'TABLEID');
   	mgrPttListForm.elements['mgrPttCommonDTO.tablePttId'].value  = getValueById(myGrid, selectedId, 'TABLEPTTID');

	goCommonTabPage(mgrPttListForm, <%= MgrPttDetailAction.MGR_PTT_DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('mgrPttDetail');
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
<html:form action="/mgrPttList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="mgrPttCommonDTO.tableId"/><!-- Key -->
<html:hidden property="mgrPttCommonDTO.tablePttId"/><!-- Key -->
<html:hidden property="mgrPttCommonDTO.filterPttType"/><!-- Key -->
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
        <div class="article_box" >
            <div class="form_box">
            	<!-- 테이블명 -->
				<div class="field">
					<label><bean:message key="LABEL.tableDesc"/></label>
					<div class="input_box">
						<html:text property="mgrPttCommonDTO.filterTableName" tabindex="90"/>
					</div>
				</div>
				<!-- 테이블설명 -->
				<div class="field">
					<label><bean:message key="LABEL.tableName"/></label>
					<div class="input_box">
						<html:text property="mgrPttCommonDTO.filterDesc" tabindex="90"/>
					</div>
				</div>
				<!-- 파티션적용 -->
				<div class="field">
					<label><bean:message key="LABEL.pttApply"/></label>
					<div class="input_box">
						<html:text property="mgrPttCommonDTO.filterPttApply" tabindex="90"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 파티션종류 -->
				<div class="field">
					<label><bean:message key="LABEL.pttType"/></label>
					<div class="input_box">
						<html:text property="mgrPttCommonDTO.filterPttTypeDesc" tabindex="90"/>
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