<%--===========================================================================
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.past.action.EduMngPastListAction"%> 
<%@ page import="enhance.kac.edu.mng.past.action.EduMngPastDetailAction"%>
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
<title><bean:message key="MENU.EDUMNGPAST"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;
/** 자동완성 변수 */

var empAc;

function loadPage() 
{
    initGrid();	
    
    eduMngPastListForm.elements['eduMngPastCommonDTO.filterEmpId'].value = loginUser.empId;
    eduMngPastListForm.elements['eduMngPastCommonDTO.filterEmpName'].value = loginUser.empName;
    
    empAc = new autoC({"eduMngPastCommonDTO.filterEmpName":"emp_name"});
    empAc.setAcConditionMap({
     "comp_no":loginUser.compNo
       });
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "eduMngPastCommonDTO.filterEmpId":"emp_id"
    });
    empAc.init();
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
    var url = contextPath + "/eduMngPastList.do";
    eduMngPastListForm.elements['strutsAction'].value = '<%=EduMngPastListAction.EDU_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduMngPastListForm), "WORKHISTTIMEID","Y");
    
}

function goSearch()
{
	eduMngPastListForm.elements['eduMngPastCommonDTO.workHistTimeId'].value = "";     // 검색시 Tab 이동Key Clear
	findGridList('Search');
}

function findGridRow(workHistTimeId)
{
	eduMngPastListForm.elements['eduMngPastCommonDTO.workHistTimeId'].value = workHistTimeId;
	findGridList('ReloadRow');
}

function goTabPage(pageId)
{
    tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
    eduMngPastListForm.elements['eduMngPastCommonDTO.workHistTimeId'].value = getValueById(myGrid, selectedId, 'WORKHISTTIMEID');
    goCommonTabPage(eduMngPastListForm, <%=EduMngPastDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduMngPastListForm.elements['eduMngPastCommonDTO.workHistTimeId'].value = '';
}

function goOpen()
{
	goTabPage('eduMngPastDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduMngPastListForm.elements['eduMngPastCommonDTO.workHistTimeId'].value = getValueById(myGrid, selectedId, 'WORKHISTTIMEID');
    eduMngPastListForm.elements['strutsAction'].value = '<%=EduMngPastDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduMngPastListForm), "eduMngPastDetail"); 
} 

function goExcel()
{
	eduMngPastListForm.elements['eduMngPastCommonDTO.workHistTimeId'].value = "";
    excelServerAction("eduMngPastList", eduMngPastListForm );
}

function goCreate()
{
	createValidationCheck(myGrid, "eduMngPastDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduMngPastListForm.elements['eduMngPastCommonDTO.workHistTimeId'].value = "";
    goCommonTabPage(eduMngPastListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
	var delArray = getDeletRows(myGrid, 'isDelCheck', 'workHistTimeId'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	
	eduMngPastListForm.strutsAction.value = '<%=EduMngPastListAction.EDU_LIST_DELETE%>';
	var url = contextPath + "/eduMngPastList.do";
	$.post(url,FormQueryString(eduMngPastListForm)+delArray , function(_data){
   		afterDelete();
   });
}

function afterDelete()
{
	goClose('eduMngPastDetail');
   //	goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduMngPastList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngPastCommonDTO.filterEmpId"/>
<html:hidden property="eduMngPastCommonDTO.workHistTimeId"/>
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
	                 <label><bean:message key="LABEL.empName"/></label>
	                 <div class="input_box">
	                     <html:text property="eduMngPastCommonDTO.filterEmpName" tabindex="35"/>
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