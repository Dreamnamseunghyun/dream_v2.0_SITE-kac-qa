<%--===========================================================================
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.eqtype.action.EduMngEqTypeListAction"%> 
<%@ page import="enhance.kac.edu.mng.eqtype.action.EduMngEqTypeDetailAction"%>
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
<title><bean:message key="MENU.EDUMNGEQTYPE"/></title>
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
        goOpen();
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

function findGridList(sheetAction)
{
    var url = contextPath + "/eduMngEqTypeList.do";
    eduMngEqTypeListForm.elements['strutsAction'].value = '<%=EduMngEqTypeListAction.EDU_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduMngEqTypeListForm), "EDUEQTYPEID","Y");
    
}

function goSearch()
{
	eduMngEqTypeListForm.elements['eduMngEqTypeCommonDTO.eduEqTypeId'].value = "";     // 검색시 Tab 이동Key Clear
	findGridList('Search');
}

function findGridRow(eduEqTypeId)
{
	eduMngEqTypeListForm.elements['eduMngEqTypeCommonDTO.eduEqTypeId'].value = eduEqTypeId;
	findGridList('ReloadRow');
}

function goTabPage(pageId)
{
    tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
    eduMngEqTypeListForm.elements['eduMngEqTypeCommonDTO.eduEqTypeId'].value = getValueById(myGrid, selectedId, 'EDUEQTYPEID');
    goCommonTabPage(eduMngEqTypeListForm, <%=EduMngEqTypeDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduMngEqTypeListForm.elements['eduMngEqTypeCommonDTO.eduEqTypeId'].value = '';
}

function goOpen()
{
	goTabPage('eduMngEqTypeDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduMngEqTypeListForm.elements['eduMngEqTypeCommonDTO.eduEqTypeId'].value = getValueById(myGrid, selectedId, 'EDUEQTYPEID');
    eduMngEqTypeListForm.elements['strutsAction'].value = '<%=EduMngEqTypeDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduMngEqTypeListForm), "eduMngEqTypeDetail"); 
} 

function goExcel()
{
	eduMngEqTypeListForm.elements['eduMngEqTypeCommonDTO.eduEqTypeId'].value = "";
    excelServerAction("eduMngEqTypeList", eduMngEqTypeListForm );
}

function goCreate()
{
	createValidationCheck(myGrid, "eduMngEqTypeDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduMngEqTypeListForm.elements['eduMngEqTypeCommonDTO.eduEqTypeId'].value = "";
    goCommonTabPage(eduMngEqTypeListForm, '', pageId);
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduMngEqTypeList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngEqTypeCommonDTO.eduEqTypeId"/>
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
	             <div class="field">
	                 <label><bean:message key="LABEL.eduEqTypeNo"/></label>
	                 <div class="input_box">
	                     <html:text property="eduMngEqTypeCommonDTO.filterEduEqTypeNo" tabindex="35"/>
	                 </div> 
	             </div>
	             <div class="field">
	                 <label><bean:message key="LABEL.eduEqTypeDesc"/></label>
	                 <div class="input_box">
	                     <html:text property="eduMngEqTypeCommonDTO.filterEduEqTypeDesc" tabindex="35"/>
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