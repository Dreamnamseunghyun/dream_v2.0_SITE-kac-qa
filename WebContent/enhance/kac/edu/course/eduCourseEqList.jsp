<%--===========================================================================
교육훈련과정
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.course.action.EduCourseEqListAction"%> 
<%@ page import="enhance.kac.edu.course.action.EduCourseEqDetailAction"%>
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
<title><bean:message key="LABEL.eqCtg2"/></title>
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
    	eduCourseEqListForm.elements['eduCourseEqCommonDTO.eduCrsEqId'].value = "";
           return sortColumn("eduCourseEqList", this, eduCourseEqListForm, "eduCrsEqId)", ind, direction);
       });
    
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id

    
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/eduCourseEqList.do";

    eduCourseEqListForm.elements['strutsAction'].value = '<%=EduCourseEqListAction.EDU_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduCourseEqListForm), "eduCrsEqId","Y");
    
}

/**
 * Filter에서 Sheet 검색을 하는 경우이다.
 */
function goSearch()
{
	eduCourseEqListForm.elements['eduCourseEqCommonDTO.eduCrsEqId'].value = "";     // 검색시 Tab 이동Key Clear
	findGridList('Search');
}
function findGridRow(eduCrsEqId)
{
	eduCourseEqListForm.elements['eduCourseEqCommonDTO.eduCrsEqId'].value 	= eduCrsEqId;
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
    eduCourseEqListForm.elements['eduCourseEqCommonDTO.eduCrsEqId'].value = getValueById(myGrid, selectedId, 'eduCrsEqId');
    eduCourseEqListForm.elements['eduCourseEqCommonDTO.eduCrsLstId'].value = getValueById(myGrid, selectedId, 'eduCrsLstId');
    goCommonTabPage(eduCourseEqListForm, <%=EduCourseEqDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduCourseEqListForm.elements['eduCourseEqCommonDTO.eduCrsEqId'].value = '';
    
}

/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('eduCourseEqDetail');
}
function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduCourseEqListForm.elements['eduCourseEqCommonDTO.eduCrsEqId'].value = getValueById(myGrid, selectedId, 'eduCrsEqId');
    eduCourseEqListForm.elements['strutsAction'].value = '<%=EduCourseEqDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduCourseEqListForm), "eduCourseEqDetail"); 
} 



/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "eduCourseEqDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduCourseEqListForm.elements['eduCourseEqCommonDTO.eduCrsEqId'].value = "";
	
    goCommonTabPage(eduCourseEqListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'eduCrsEqId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    eduCourseEqListForm.strutsAction.value = '<%=EduCourseEqListAction.EDU_LIST_DELETE%>';
    var url = contextPath + "/eduCourseEqList.do";

    $.post(url,FormQueryString(eduCourseEqListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('eduCourseEqDetail',this);
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}
/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	eduCourseEqListForm.elements['eduCourseEqCommonDTO.eduCrsEqId'].value = "";
    excelServerAction("eduCourseEqList", eduCourseEqListForm );
}


//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduCourseEqList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduCourseCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseCommonDTO.cEduCrsLstId"/>
<html:hidden property="eduCourseCommonDTO.trType"/>
<html:hidden property="eduCourseCommonDTO.eduCrsLstType"/>
<html:hidden property="eduCourseCommonDTO.eqCtgId"/>
<html:hidden property="eduCourseCommonDTO.certificateId"/>
<html:hidden property="eduCourseEqCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseEqCommonDTO.eduCrsEqId"/>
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

