<%--===========================================================================
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.report.action.MaReportListAction"%> 
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 리포트출력  -->
<title><bean:message key="MENU.REPORTLIST"/></title>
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
        setReportInfo();
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

function findGridList(sheetAction)
{
    var url = contextPath + "/maReportList.do";
    maReportListForm.elements['strutsAction'].value = '<%=MaReportListAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maReportListForm), "REPORTID","Y");
}

function goSearch()
{
	findGridList('Search');
}

function goExcel()
{
	maReportListForm.elements['maReportListDTO.reportId'].value = "";
    excelServerAction("maReportList", maReportListForm );
}

function goReportprint()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    var reportFile = getValueById(myGrid, selectedId, 'REPORTFILE');
    var param1 = getValueById(myGrid, selectedId, 'PARAM1');
    var param2 = getValueById(myGrid, selectedId, 'PARAM2');
    var param3 = getValueById(myGrid, selectedId, 'PARAM3');
    
    var reportParam = "compNo="+loginUser.compNo;
    
    if(param1 != '' && param1 != 'undefined' && param1 != null)
   	{
    	reportParam = reportParam + "&param1=" + param1;
   	}
    if(param2 != '' && param2 != 'undefined' && param2 != null)
   	{
    	reportParam = reportParam + "&param2=" + param2;
   	}
    if(param3 != '' && param3 != 'undefined' && param3 != null)
   	{
    	reportParam = reportParam + "&param3=" + param3;
   	}
	
	openUbiReport(reportFile, reportParam);
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/maReportList.do">
<html:hidden property="strutsAction"/>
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
	             <!-- 교관 -->
	             <div class="field">
	                 <label><bean:message key="LABEL.reportId"/></label>
	                 <div class="input_box">
	                     <html:text property="maReportListDTO.filterReportId" tabindex="35"/>
	                     <p class="open_spop"><a><span>조회</span></a></p>
	                 </div> 
	             </div>
	             <!-- 부서 -->
	             <div class="field">
	                 <label><bean:message key="LABEL.reportName"/></label>
	                 <div class="input_box">
	                     <html:text property="maReportListDTO.filterReportDesc" tabindex="40"/>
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