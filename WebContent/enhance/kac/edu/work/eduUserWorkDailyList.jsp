<%--===========================================================================
개인별근무표일정
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.work.action.EduUserWorkDailyListAction"%> 
<%@ page import="enhance.kac.edu.work.action.EduUserWorkDailyDetailAction"%>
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
<title><bean:message key="LABEL.eduWorkDate"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<script type="text/javascript">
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
    	if(eduUserWorkDailyListForm.elements['eduUserWorkCommonDTO.assignType'].value != 'C')
   		{
	        goOpen();
   		}
    });
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	eduUserWorkDailyListForm.elements['eduUserWorkDailyCommonDTO.workTableId'].value = "";
        return sortColumn("eduUserWorkDailyList", this, eduUserWorkDailyListForm, "WORKTABLEID", ind, direction);
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

function findGridList(sheetAction)
{
    var url = contextPath + "/eduUserWorkDailyList.do";
    eduUserWorkDailyListForm.elements['strutsAction'].value = '<%=EduUserWorkDailyListAction.EDU_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduUserWorkDailyListForm), "WORKTABLEID","Y");
}

function goSearch()
{
	eduUserWorkDailyListForm.elements['eduUserWorkDailyCommonDTO.workTableId'].value = "";
	findGridList('Search');
}

function findGridRow(workTableId, empId, workDate)
{
	eduUserWorkDailyListForm.elements['eduUserWorkCommonDTO.workTableId'].value = workTableId;
	eduUserWorkDailyListForm.elements['eduUserWorkCommonDTO.empId'].value = empId;
	eduUserWorkDailyListForm.elements['eduUserWorkCommonDTO.workDate'].value = workDate;

	findGridList('ReloadRow');
}

function goTabPage(pageId)
{
    tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
    eduUserWorkDailyListForm.elements['eduUserWorkDailyCommonDTO.workTableId'].value = getValueById(myGrid, selectedId, 'workTableId');
    eduUserWorkDailyListForm.elements['eduUserWorkDailyCommonDTO.empId'].value = getValueById(myGrid, selectedId, 'empId');
    eduUserWorkDailyListForm.elements['eduUserWorkDailyCommonDTO.workDate'].value = getValueById(myGrid, selectedId, 'workDate');
    eduUserWorkDailyListForm.elements['eduUserWorkCommonDTO.workTableId'].value = getValueById(myGrid, selectedId, 'workTableId');
    eduUserWorkDailyListForm.elements['eduUserWorkCommonDTO.empId'].value = getValueById(myGrid, selectedId, 'empId');
    eduUserWorkDailyListForm.elements['eduUserWorkCommonDTO.workDate'].value = getValueById(myGrid, selectedId, 'workDate');
    goCommonTabPage(eduUserWorkDailyListForm, <%=EduUserWorkDailyDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduUserWorkDailyListForm.elements['eduUserWorkDailyCommonDTO.workTableId'].value = '';
	eduUserWorkDailyListForm.elements['eduUserWorkDailyCommonDTO.empId'].value = "";
	eduUserWorkDailyListForm.elements['eduUserWorkDailyCommonDTO.workDate'].value = "";
}

function goOpen()
{
	goTabPage('eduUserWorkDailyDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduUserWorkDailyListForm.elements['eduUserWorkDailyCommonDTO.workTableId'].value = getValueById(myGrid, selectedId, 'workTableId');
    eduUserWorkDailyListForm.elements['eduUserWorkDailyCommonDTO.empId'].value = getValueById(myGrid, selectedId, 'empId');
    eduUserWorkDailyListForm.elements['eduUserWorkDailyCommonDTO.workDate'].value = getValueById(myGrid, selectedId, 'workDate');
    eduUserWorkDailyListForm.elements['strutsAction'].value = '<%=EduUserWorkDailyDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduUserWorkDailyListForm), "eduUserWorkDailyDetail"); 
} 

function goExcel()
{
    //excelAction(myGrid);
   	eduUserWorkDailyListForm.elements['eduUserWorkDailyCommonDTO.workTableId'].value = "";
    excelServerAction("eduUserWorkDailyList", eduUserWorkDailyListForm );
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduUserWorkDailyList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduUserWorkCommonDTO.workTableId"/><!--개인별훈련계획Id  -->
<html:hidden property="eduUserWorkCommonDTO.workDate"/>
<html:hidden property="eduUserWorkCommonDTO.empId"/>
<html:hidden property="eduUserWorkCommonDTO.assignType"/>
<html:hidden property="eduUserWorkDailyCommonDTO.workTableId"/>
<html:hidden property="eduUserWorkDailyCommonDTO.empId"/>
<html:hidden property="eduUserWorkDailyCommonDTO.workDate"/>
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