<%--===========================================================================
예비품 입고일자
author euna0207
version $Id: maPtStckPutDateList.jsp $
since   1.0
======================================================t=====================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.part.stk.action.MaPtStckPutDateListAction" %>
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
<!-- 예비품 입고일자 -->
<title><bean:message key="TAB.ptPutDate"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;
/** 자동완성 변수 */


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
    	
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
    findGridList('Search');   
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/maPtStckPutDateList.do";

    maPtStckPutDateListForm.elements['strutsAction'].value = '<%=MaPtStckPutDateListAction.PtStkDate_LIST_FIND%>';
    
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maPtStckPutDateListForm), "partId","Y");
    
}

function findGridRow(partId)
{  
	maPtStckPutDateListForm.elements['maPtStckPutDateListDTO.partId'].value=partId;
	findGridList('ReloadRow');
}

/**
 * Excel Export
 */
function goExcel()
{
	maPtStckPutDateListForm.elements['maPtStckCommonDTO.partId'].value = "";
    excelServerAction("maPtStckPutDateList", maPtStckPutDateListForm );
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/maPtStckPutDateList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maPtStckCommonDTO.partId"/><!-- Key -->
<html:hidden property="maPtStckDetailDTO.partId"/><!-- Key -->
<html:hidden property="maPtStckDetailDTO.wcodeId"/><!-- Key -->
<html:hidden property="maPtStckDetailDTO.wcode"/><!-- Key -->
<html:hidden property="maPtStckDetailDTO.partNo"/><!-- Key -->
<html:hidden property="maPtStckPutDateListDTO.partId"/><!-- Key -->
<html:hidden property="maPtStckPutDateListDTO.wcodeId"/><!-- Key -->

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