<%--===========================================================================
점검결과수정결재 - 목록
author  kane9529
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.work.rpt.rinseditrptsubcheck.action.KacRptRinsEditRptSubCheckAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 근무보고(본사) -->
<title><bean:message key="PAGE.kacRptRinsEditRptSubCheckList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<script language="javascript">
var myGrid;
function loadPage() 
{

	kacRptRinsEditRptSubCheckForm.elements['kacRptRinsEditRptSubCheckDTO.zpmlinslistId'].value = kacRptRinsEditRptSubCheckForm.elements['rptRinsEditDTO.zpminslistId'].value;
	
	initGrid();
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
    	kacRptRinsEditRptSubCheckForm.elements['kacRptRinsEditRptSubCheckDTO.pmPointId'].value = "";
        return sortColumn("kacRptRinsEditRptSubCheckList", this, kacRptRinsEditRptSubCheckForm, "PMPOINTID", ind, direction);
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
    var url = contextPath + "/kacRptRinsEditRptSubCheckList.do";
    kacRptRinsEditRptSubCheckForm.elements['strutsAction'].value = '<%=KacRptRinsEditRptSubCheckAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(kacRptRinsEditRptSubCheckForm), "zpmlinslistId" , "Y");

}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_pmPointId)
{
    kacRptRinsEditRptSubCheckForm.elements['kacRptRinsEditRptSubCheckDTO.pmPointId'].value = _pmPointId;
    findGridList('ReloadRow');
    kacRptRinsEditRptSubCheckForm.elements['kacRptRinsEditRptSubCheckDTO.pmPointId'].value = "";
}

function goSearch()
{
    if(checkValidation()) return;
    kacRptRinsEditRptSubCheckForm.elements['kacRptRinsEditRptSubCheckDTO.pmPointId'].value = "";  // 검색시 Tab 이동Key Clear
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
    kacRptRinsEditRptSubCheckForm.elements['kacRptRinsEditRptSubCheckDTO.pmPointId'].value =  getValueById(myGrid, selectedId,'pmPointId');  
    
    goCommonTabPage(kacRptRinsEditRptSubCheckForm, <%= KacRptRinsEditRptSubCheckAction.DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('kacRptRinsEditRptSubCheckDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    var pageId  = getValueById(myGrid, selectedId,'PARAM');
    openQuickTabPage(FormQueryString(kacRptRinsEditRptSubCheckForm), 'kacRptRinsEditRptSubCheckDetail'); 
} 

/**
 * Excel Export
 */
function goExcel()
{
    kacRptRinsEditRptSubCheckForm.elements['kacRptRinsEditRptSubCheckDTO.zpmlinslistId'].value = "";
 	excelServerAction("kacRptRinsEditRptSubCheckList", kacRptRinsEditRptSubCheckForm );  
}

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacRptRinsEditRptSubCheckList">
<html:hidden property="strutsAction"/>
<html:hidden property="kacRptRinsEditRptSubCheckDTO.zpmlinslistId"/>
<html:hidden property="kacRptRinsEditRptSubCheckDTO.pmPointId"/>
<html:hidden property="rptRinsEditDTO.zpminslistId"/>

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