<%--===========================================================================
교육훈련과정
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.course.action.EduCourseChildListAction"%> 
<%@ page import="enhance.kac.edu.course.action.EduCourseChildDetailAction"%>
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
<title><bean:message key="MENU.TREDULIST"/></title>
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
	
	if(eduCourseChildListForm.elements['eduCourseChildCommonDTO.eduCrsMapId'].value == 'M')
	{
		$('.b_create').show();
	}
	else
	{
		$('.b_create').hide();
	}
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
    	eduCourseChildListForm.elements['eduCourseChildCommonDTO.eduCrsMapId'].value = "";
        return sortColumn("eduCourseChildList", this, eduCourseChildListForm, "eduCrsMapId)", ind, direction);
    });
    
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

function afterDisable()
{
	showBtn("open");
	showBtn("excel");
	showBtn("setting");
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/eduCourseChildList.do";

    eduCourseChildListForm.elements['strutsAction'].value = '<%=EduCourseChildListAction.EDU_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduCourseChildListForm), "eduCrsMapId","Y");
    
}

/**
 * Filter에서 Sheet 검색을 하는 경우이다.
 */
function goSearch()
{
	eduCourseChildListForm.elements['eduCourseChildCommonDTO.eduCrsMapId'].value = "";     // 검색시 Tab 이동Key Clear
	findGridList('Search');
}
function findGridRow(eduCrsMapId)
{
	eduCourseChildListForm.elements['eduCourseChildCommonDTO.eduCrsMapId'].value 	= eduCrsMapId;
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
    eduCourseChildListForm.elements['eduCourseChildCommonDTO.eduCrsMapId'].value = getValueById(myGrid, selectedId, 'eduCrsMapId');
    eduCourseChildListForm.elements['eduCourseChildCommonDTO.eduCrsLstId'].value = getValueById(myGrid, selectedId, 'eduCrsLstId');
    goCommonTabPage(eduCourseChildListForm, <%=EduCourseChildDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduCourseChildListForm.elements['eduCourseChildCommonDTO.eduCrsMapId'].value = '';
    
}

/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('eduCourseChildDetail');
}
function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduCourseChildListForm.elements['eduCourseChildCommonDTO.eduCrsMapId'].value = getValueById(myGrid, selectedId, 'eduCrsMapId');
    eduCourseChildListForm.elements['strutsAction'].value = '<%=EduCourseChildDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduCourseChildListForm), "eduCourseChildDetail"); 
} 


/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "eduCourseChildDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduCourseChildListForm.elements['eduCourseChildCommonDTO.eduCrsMapId'].value = "";
	
    goCommonTabPage(eduCourseChildListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'eduCrsMapId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    eduCourseChildListForm.strutsAction.value = '<%=EduCourseChildListAction.EDU_LIST_DELETE%>';
    var url = contextPath + "/eduCourseChildList.do";

    $.post(url,FormQueryString(eduCourseChildListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('eduCourseChildDetail',this);
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}
/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	eduCourseChildListForm.elements['eduCourseChildCommonDTO.eduCrsMapId'].value = "";
    excelServerAction("eduCourseChildList", eduCourseChildListForm );
}


//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduCourseChildList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduCourseCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseCommonDTO.cEduCrsLstId"/>
<html:hidden property="eduCourseCommonDTO.trType"/>
<html:hidden property="eduCourseCommonDTO.eduCrsLstType"/>
<html:hidden property="eduCourseCommonDTO.eqCtgId"/>
<html:hidden property="eduCourseCommonDTO.certificateId"/>
<html:hidden property="eduCourseCommonDTO.eduCourseType"/>
<html:hidden property="eduCourseChildCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseChildCommonDTO.eduCrsMapId"/>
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

