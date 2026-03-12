<%--===========================================================================
교과목관리 - 목록
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.course.action.EduMngCourseListAction" %>
<%@ page import="enhance.kac.edu.mng.course.action.EduMngCourseDetailAction" %>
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
<!-- System분석 -->
<title><bean:message key='MENU.EDUMNGCOURSE'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;
var eduCertAc;

function loadPage() 
{	
    initGrid();
    
    eduCertAc = new autoC({"eduMngCourseCommonDTO.filterEduCertDesc":"eduCertDesc"});
    eduCertAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCertAc.setTable("TAEDUCERT");
    eduCertAc.setKeyName("eduMngCourseCommonDTO.filterEduCertId");
    eduCertAc.setAcResultMap({
        "eduMngCourseCommonDTO.filterEduCertId":"eduCertId"
    });
    eduCertAc.init();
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
    var url = contextPath + "/eduMngCourseList.do";
    eduMngCourseListForm.elements['strutsAction'].value = '<%=EduMngCourseListAction.EDU_MNG_COURSE_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduMngCourseListForm), "COURSELISTID");
}

function findGridRow(_courseListId)
{
	// 검색 요청번호와 Tab이동시 요청번호가 다르면 상세에서 입력한것이므로 조회 하지 않는다.
	eduMngCourseListForm.elements['eduMngCourseCommonDTO.courseListId'].value = _courseListId;
	findGridList('ReloadRow');
	eduMngCourseListForm.elements['eduMngCourseCommonDTO.courseListId'].value = "";
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	eduMngCourseListForm.elements['eduMngCourseCommonDTO.courseListId'].value = "";	// 검색시 Tab 이동Key Clear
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
   	eduMngCourseListForm.elements['eduMngCourseCommonDTO.courseListId'].value  = getValueById(myGrid, selectedId, 'COURSELISTID');

	goCommonTabPage(eduMngCourseListForm, <%= EduMngCourseDetailAction.EDU_MNG_COURSE_DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('eduMngCourseDetail');
}

/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	eduMngCourseListForm.elements['eduMngCourseCommonDTO.courseListId'].value = "";
    excelServerAction("eduMngCourseList", eduMngCourseListForm );
}

function goCreate()
{
	createValidationCheck(myGrid, "eduMngCourseDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduMngCourseListForm.elements['eduMngCourseCommonDTO.courseListId'].value = "";
    goCommonTabPage(eduMngCourseListForm, '', pageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/eduMngCourseList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngCourseCommonDTO.filterEduCertId"/>
<html:hidden property="eduMngCourseCommonDTO.courseListId"/>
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
            	<!-- 교과목명 -->
				<div class="field">
					<label><bean:message key="LABEL.courseDesc"/></label>
					<div class="input_box">
						<html:text property="eduMngCourseCommonDTO.filterCourseListDesc" tabindex="10"/>
					</div>
				</div>
				<!-- 자격증 -->
				<div class="field">
					<label><bean:message key="LABEL.certifi"/></label>
					<div class="input_box">
						<html:text property="eduMngCourseCommonDTO.filterEduCertDesc" tabindex="20"/>
						<p class="open_spop">
							<a><span>조회</span></a>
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