<%--===========================================================================
교육훈련과정
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.trainrecord.action.EduTrainRecordListAction"%> 
<%@ page import="enhance.kac.edu.trainrecord.action.EduTrainRecordDetailAction"%>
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
<title><bean:message key="MENU.EDUTRAINRECORD"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;
/** 자동완성 변수 */

var deptAc;
var empAc;

function loadPage() 
{
	
    initGrid();	
    
    //부서세팅
    //eduTrainRecordListForm.elements['eduTrainRecordCommonDTO.filterDeptId'].value = loginUser.deptId;
    //eduTrainRecordListForm.elements['eduTrainRecordCommonDTO.filterDeptDesc'].value = loginUser.deptDesc;
    
    //교관
    empAc = new autoC({"eduTrainRecordCommonDTO.filterEmpName":"emp_name"});
    empAc.setAcConditionMap({
     "comp_no":loginUser.compNo
       });
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "eduTrainRecordCommonDTO.filterEmpId":"emp_id"
    });
    empAc.init();
    
    //부서
    deptAc = new autoC({"eduTrainRecordCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
     "comp_no":loginUser.compNo
       });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "eduTrainRecordCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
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
    var url = contextPath + "/eduTrainRecordList.do";
    eduTrainRecordListForm.elements['strutsAction'].value = '<%=EduTrainRecordListAction.EDU_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduTrainRecordListForm), "EMPID","Y");
    
}

function goSearch()
{
	eduTrainRecordListForm.elements['eduTrainRecordCommonDTO.empId'].value = "";     // 검색시 Tab 이동Key Clear
	findGridList('Search');
}

function findGridRow(empId)
{
	eduTrainRecordListForm.elements['eduTrainRecordCommonDTO.empId'].value = empId;
	findGridList('ReloadRow');
}

function goTabPage(pageId)
{
    tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
    eduTrainRecordListForm.elements['eduTrainRecordCommonDTO.empId'].value = getValueById(myGrid, selectedId, 'EMPID');
    goCommonTabPage(eduTrainRecordListForm, <%=EduTrainRecordDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduTrainRecordListForm.elements['eduTrainRecordCommonDTO.empId'].value = '';
}

function goOpen()
{
	goTabPage('eduTrainRecordDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduTrainRecordListForm.elements['eduTrainRecordCommonDTO.empId'].value = getValueById(myGrid, selectedId, 'EMPID');
    eduTrainRecordListForm.elements['strutsAction'].value = '<%=EduTrainRecordDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduTrainRecordListForm), "eduTrainRecordDetail"); 
} 

function goExcel()
{
	eduTrainRecordListForm.elements['eduTrainRecordCommonDTO.empId'].value = "";
    excelServerAction("eduTrainRecordList", eduTrainRecordListForm );
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduTrainRecordList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduTrainRecordCommonDTO.empId"/>
<html:hidden property="eduTrainRecordCommonDTO.filterEmpId"/>
<html:hidden property="eduTrainRecordCommonDTO.filterDeptId"/>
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
	                     <html:text property="eduTrainRecordCommonDTO.filterEmpName" tabindex="35"/>
	                     <p class="open_spop"><a><span>조회</span></a></p>
	                 </div> 
	             </div>
	             <!-- 부서 -->
	             <div class="field">
	                 <label><bean:message key="LABEL.dept"/></label>
	                 <div class="input_box">
	                     <html:text property="eduTrainRecordCommonDTO.filterDeptDesc" tabindex="40"/>
	                     <p class="open_spop"><a><span>조회</span></a></p>
	                 </div> 
	             </div>
	             <div class="field">
	                 <label><bean:message key="LABEL.grade"/></label>
	                 <div class="input_box">
	                     <html:text property="eduTrainRecordCommonDTO.filterGrade" tabindex="50"/>
	                 </div> 
	             </div>
	             <div class="field">
	                 <label><bean:message key="LABEL.position"/></label>
	                 <div class="input_box">
	                     <html:text property="eduTrainRecordCommonDTO.filterPosition" tabindex="60"/>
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