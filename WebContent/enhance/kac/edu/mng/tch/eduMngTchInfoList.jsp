<%--===========================================================================
교관관리
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.tch.action.EduMngTchInfoListAction"%> 
<%@ page import="enhance.kac.edu.mng.tch.action.EduMngTchInfoDetailAction"%>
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
<!-- 교수목록  -->
<title><bean:message key="LABEL.eduTch"/></title>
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

function findGridList(sheetAction)
{
    var url = contextPath + "/eduMngTchInfoList.do";
    eduMngTchInfoListForm.elements['strutsAction'].value = '<%=EduMngTchInfoListAction.EDU_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduMngTchInfoListForm), "EDUTCHHISTID","Y");
}

function goSearch()
{
	//eduMngTchInfoListForm.elements['eduMngTchInfoCommonDTO.eduTchHistId'].value = "";     // 검색시 Tab 이동Key Clear
	findGridList('Search');
}

function findGridRow(eduTchHistId)
{
	//eduMngTchInfoListForm.elements['eduMngTchInfoCommonDTO.eduTchHistId'].value 	= eduTchHistId;
	findGridList('ReloadRow');
}

function goTabPage(pageId)
{
    tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
    //eduMngTchInfoListForm.elements['eduMngTchInfoCommonDTO.eduTchHistId'].value = getValueById(myGrid, selectedId, 'EDUTCHHISTID');
    goCommonTabPage(eduMngTchInfoListForm, <%=EduMngTchInfoDetailAction.EDU_DETAIL_INIT%>, pageId);
    //eduMngTchInfoListForm.elements['eduMngTchInfoCommonDTO.eduTchHistId'].value = '';
}

function goExcel()
{
    excelAction(myGrid);
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduMngTchInfoList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngTchCommonDTO.eduTchId"/>
<html:hidden property="eduMngTchCommonDTO.empId"/>
<html:hidden property="eduMngTchInfoCommonDTO.eduTchId"/>
<html:hidden property="eduMngTchInfoCommonDTO.eduTchHistId"/>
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