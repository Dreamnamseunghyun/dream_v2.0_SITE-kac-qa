<%--===========================================================================
교육훈련계획 - 목록
author  pochul2423
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.yearplan.action.EduYearPlanHdrListAction" %>
<%@ page import="enhance.kac.edu.yearplan.action.EduYearPlanHdrDetailAction" %>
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
<!-- 교육훈련계획 -->
<title><bean:message key="MENU.EDUYEAR"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;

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
    var url = contextPath + "/eduYearPlanHdrList.do";
    eduYearPlanHdrListForm.elements['strutsAction'].value = '<%=EduYearPlanHdrListAction.STD_HDR_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduYearPlanHdrListForm), "EDUID");
}

function goSearch()
{
	eduYearPlanHdrListForm.elements['eduYearPlanCommonDTO.eduId'].value = "";	// 검색시 Tab 이동Key Clear
    findGridList('Search');   
	eduYearPlanHdrListForm.elements['eduYearPlanCommonDTO.filterMainNotice'].value = "";
}

function goTabPage(pageId)
{
    tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
    eduYearPlanHdrListForm.elements['eduYearPlanCommonDTO.eduId'].value = getValueById(myGrid, selectedId, 'EDUID');
    goCommonTabPage(eduYearPlanHdrListForm, <%=EduYearPlanHdrDetailAction.STD_HDR_DETAIL_INIT %>, pageId);
}

function findGridRow(_eduId)
{
	eduYearPlanHdrListForm.elements['eduYearPlanCommonDTO.eduId'].value = _eduId;
	findGridList('ReloadRow');
	eduYearPlanHdrListForm.elements['eduYearPlanCommonDTO.eduId'].value = "";
}

function goOpen()
{
    goTabPage('eduYearPlanHdrDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduYearPlanHdrListForm.elements['eduYearPlanCommonDTO.eduId'].value = getValueById(myGrid, selectedId, 'EDUID');
    eduYearPlanHdrListForm.elements['strutsAction'].value = '<%=EduYearPlanHdrDetailAction.STD_HDR_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduYearPlanHdrListForm), "eduYearPlanHdrDetail"); 
} 

function goCreate()
{
    createValidationCheck(myGrid, "eduYearPlanHdrDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
    eduYearPlanHdrListForm.elements['eduYearPlanCommonDTO.eduId'].value = "";
    goCommonTabPage(eduYearPlanHdrListForm, '', pageId);
}

function goExcel()
{
    //excelAction(myGrid);
    eduYearPlanHdrListForm.elements['eduYearPlanCommonDTO.eduId'].value = "";
    excelServerAction("eduYearPlanHdrList", eduYearPlanHdrListForm );
}

function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'EDUID'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

    eduYearPlanHdrListForm.strutsAction.value = '<%=EduYearPlanHdrListAction.STD_HDR_LIST_DELETE%>';
    var url = contextPath + "/eduYearPlanHdrList.do";
    
    $.post(url,FormQueryString(eduYearPlanHdrListForm)+delArray , function(_data){
        afterDelete();
    }); 
}

function afterDelete()
{
    goClose('eduYearPlanHdrDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/eduYearPlanHdrList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduYearPlanCommonDTO.eduId"/>
<html:hidden property="eduYearPlanCommonDTO.revisionStatus"/>
<html:hidden property="eduYearPlanCommonDTO.filterEduType"/>
<html:hidden property="eduYearPlanCommonDTO.filterEduStatus"/>
<html:hidden property="eduYearPlanCommonDTO.filterEduTypeDesc"/>
<html:hidden property="eduYearPlanCommonDTO.filterEduStatusDesc"/>
<html:hidden property="eduYearPlanCommonDTO.isLastVersion"/>
<html:hidden property="eduYearPlanCommonDTO.revisionStatusDesc"/>
<html:hidden property="eduYearPlanCommonDTO.revNo"/>
<html:hidden property="eduYearPlanCommonDTO.filterMainNotice"/>
 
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
					<label><bean:message key="LABEL.year"/></label>
					<div class="input_read">
						<html:text property="eduYearPlanCommonDTO.filterYyyy" tabindex="10" readonly="true"/>
						<p class="open_year_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 제목  -->
				<div class="field">
	               <label><bean:message key="LABEL.title"/></label>
               	   <div class="input_box">
               	   		<html:text property="eduYearPlanCommonDTO.filterTitle" tabindex="30"/>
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