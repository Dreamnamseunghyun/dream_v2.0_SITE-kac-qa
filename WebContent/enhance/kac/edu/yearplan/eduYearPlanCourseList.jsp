<%--===========================================================================
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.yearplan.action.EduYearPlanCourseListAction"%> 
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
<!-- 교육훈련과정  -->
<title><bean:message key="LABEL.certi"/></title>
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
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

function goSearch()
{
    findGridList('Search');   
}

function findGridList(sheetAction)
{
    var url = contextPath + "/eduYearPlanCourseList.do";
    eduYearPlanCourseListForm.elements['strutsAction'].value = '<%=EduYearPlanCourseListAction.EDU_MNG_COURSE_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduYearPlanCourseListForm), "eduCourseListId","Y");
    
}

function goExcel()
{
    //excelAction(myGrid);
	eduYearPlanCourseListForm.elements['eduYearPlanCourseCommonDTO.eduCourseListId'].value = "";
    excelServerAction("eduYearPlanCourseList", eduYearPlanCourseListForm );
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduYearPlanCourseList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduYearPlanCourseCommonDTO.eduId"/>
<html:hidden property="eduYearPlanCourseCommonDTO.eduCourseListId"/>
<html:hidden property="eduYearPlanCommonDTO.eduId"/>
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

