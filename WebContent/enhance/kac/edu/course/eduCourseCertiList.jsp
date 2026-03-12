<%--===========================================================================
교육훈련과정
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.course.action.EduCourseCertiListAction"%> 
<%@ page import="enhance.kac.edu.course.action.EduCourseCertiDetailAction"%>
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
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	eduCourseCertiListForm.elements['eduCourseCertiCommonDTO.eduCrsCertId'].value = "";
        return sortColumn("eduCourseCertiList", this, eduCourseCertiListForm, "eduCrsCertId)", ind, direction);
    });
    
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id

    
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/eduCourseCertiList.do";

    eduCourseCertiListForm.elements['strutsAction'].value = '<%=EduCourseCertiListAction.EDU_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduCourseCertiListForm), "eduCrsCertId","Y");
    
}

/**
 * Filter에서 Sheet 검색을 하는 경우이다.
 */
function goSearch()
{
	eduCourseCertiListForm.elements['eduCourseCertiCommonDTO.eduCrsCertId'].value = "";     // 검색시 Tab 이동Key Clear
	findGridList('Search');
}
function findGridRow(eduCrsCertId)
{
	eduCourseCertiListForm.elements['eduCourseCertiCommonDTO.eduCrsCertId'].value 	= eduCrsCertId;
	findGridList('ReloadRow');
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
    eduCourseCertiListForm.elements['eduCourseCertiCommonDTO.eduCrsCertId'].value = getValueById(myGrid, selectedId, 'eduCrsCertId');
    eduCourseCertiListForm.elements['eduCourseCertiCommonDTO.eduCrsLstId'].value = getValueById(myGrid, selectedId, 'eduCrsLstId');
    goCommonTabPage(eduCourseCertiListForm, <%=EduCourseCertiDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduCourseCertiListForm.elements['eduCourseCertiCommonDTO.eduCrsCertId'].value = '';
    
}

/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('eduCourseCertiDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduCourseCertiListForm.elements['eduCourseCertiCommonDTO.eduCrsCertId'].value = getValueById(myGrid, selectedId, 'eduCrsCertId');
    eduCourseCertiListForm.elements['strutsAction'].value = '<%=EduCourseCertiDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduCourseCertiListForm), "eduCourseCertiDetail"); 
} 


/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "eduCourseCertiDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduCourseCertiListForm.elements['eduCourseCertiCommonDTO.eduCrsCertId'].value = "";
	
    goCommonTabPage(eduCourseCertiListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'eduCrsCertId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    eduCourseCertiListForm.strutsAction.value = '<%=EduCourseCertiListAction.EDU_LIST_DELETE%>';
    var url = contextPath + "/eduCourseCertiList.do";

    $.post(url,FormQueryString(eduCourseCertiListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('eduCourseCertiDetail',this);
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}
/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	eduCourseCertiListForm.elements['eduCourseCertiCommonDTO.eduCrsCertId'].value = "";
    excelServerAction("eduCourseCertiList", eduCourseCertiListForm );
}


//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduCourseCertiList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduCourseCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseCommonDTO.cEduCrsLstId"/>
<html:hidden property="eduCourseCommonDTO.trType"/>
<html:hidden property="eduCourseCommonDTO.eduCrsLstType"/>
<html:hidden property="eduCourseCommonDTO.eqCtgId"/>
<html:hidden property="eduCourseCommonDTO.certificateId"/>
<html:hidden property="eduCourseCertiCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseCertiCommonDTO.eduCrsCertId"/>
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

