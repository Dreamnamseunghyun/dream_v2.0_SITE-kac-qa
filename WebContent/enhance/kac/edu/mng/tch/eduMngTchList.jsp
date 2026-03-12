<%--===========================================================================
교육훈련과정
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.tch.action.EduMngTchListAction"%> 
<%@ page import="enhance.kac.edu.mng.tch.action.EduMngTchDetailAction"%>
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
<title><bean:message key="MENU.EDUTCHMNG"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;
/** 자동완성 변수 */

var deptAc;
var empAc;
var eduCertAc;

function loadPage() 
{
	
    initGrid();	
    
    //부서세팅
    //eduMngTchListForm.elements['eduMngTchCommonDTO.filterDeptId'].value = loginUser.deptId;
    //eduMngTchListForm.elements['eduMngTchCommonDTO.filterDeptDesc'].value = loginUser.deptDesc;
    
    //교관
    empAc = new autoC({"eduMngTchCommonDTO.filterEmpName":"emp_name"});
    empAc.setAcConditionMap({
     "comp_no":loginUser.compNo
       });
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "eduMngTchCommonDTO.filterEmpId":"emp_id"
    });
    empAc.init();
    
    //부서
    deptAc = new autoC({"eduMngTchCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
     "comp_no":loginUser.compNo
       });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "eduMngTchCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    eduCertAc = new autoC({"eduMngTchCommonDTO.filterEduCertDesc":"eduCertDesc"});
    eduCertAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCertAc.setTable("TAEDUCERT");
    eduCertAc.setKeyName("eduMngTchCommonDTO.filterEduCertId");
    eduCertAc.setAcResultMap({
        "eduMngTchCommonDTO.filterEduCertId":"eduCertId"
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

function findGridList(sheetAction)
{
    var url = contextPath + "/eduMngTchList.do";
    eduMngTchListForm.elements['strutsAction'].value = '<%=EduMngTchListAction.EDU_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduMngTchListForm), "EDUTCHID","Y");
    
}

function goSearch()
{
	eduMngTchListForm.elements['eduMngTchCommonDTO.eduTchId'].value = "";     // 검색시 Tab 이동Key Clear
	eduMngTchListForm.elements['eduMngTchCommonDTO.empId'].value = "";     // 검색시 Tab 이동Key Clear
	findGridList('Search');
}

function findGridRow(eduTchId)
{
	eduMngTchListForm.elements['eduMngTchCommonDTO.eduTchId'].value = eduTchId;
	findGridList('ReloadRow');
}

function goTabPage(pageId)
{
    tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
    eduMngTchListForm.elements['eduMngTchCommonDTO.eduTchId'].value = getValueById(myGrid, selectedId, 'EDUTCHID');
    eduMngTchListForm.elements['eduMngTchCommonDTO.empId'].value = getValueById(myGrid, selectedId, 'EMPID');
    goCommonTabPage(eduMngTchListForm, <%=EduMngTchDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduMngTchListForm.elements['eduMngTchCommonDTO.eduTchId'].value = '';
    eduMngTchListForm.elements['eduMngTchCommonDTO.empId'].value = '';
}

function goOpen()
{
	goTabPage('eduMngTchDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduMngTchListForm.elements['eduMngTchCommonDTO.eduTchId'].value = getValueById(myGrid, selectedId, 'EDUTCHID');
    eduMngTchListForm.elements['eduMngTchCommonDTO.empId'].value = getValueById(myGrid, selectedId, 'EMPID');
    eduMngTchListForm.elements['strutsAction'].value = '<%=EduMngTchDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduMngTchListForm), "eduMngTchDetail"); 
} 

function goExcel()
{
	eduMngTchListForm.elements['eduMngTchCommonDTO.eduTchId'].value = "";
    excelServerAction("eduMngTchList", eduMngTchListForm );
}

function goCreate()
{
	createValidationCheck(myGrid, "eduMngTchDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduMngTchListForm.elements['eduMngTchCommonDTO.eduTchId'].value = "";
    goCommonTabPage(eduMngTchListForm, '', pageId);
}

function goEdutchlist()
{
    openUbiReport("eduTch", "compNo="+loginUser.compNo);
}

/**
 * 삭제
 */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'isDelCheck', 'EDUTCHID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	
	eduMngTchListForm.strutsAction.value = '<%=EduMngTchListAction.EDU_LIST_DELETE%>';
	var url = contextPath + "/eduMngTchList.do";
	$.post(url,FormQueryString(eduMngTchListForm)+delArray , function(_data){
   	afterDelete();
   });
}

function afterDelete(){
    goCloseAll();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduMngTchList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngTchCommonDTO.eduTchId"/>
<html:hidden property="eduMngTchCommonDTO.empId"/>
<html:hidden property="eduMngTchCommonDTO.filterEduCertId"/>
<html:hidden property="eduMngTchCommonDTO.filterEmpId"/>
<html:hidden property="eduMngTchCommonDTO.filterDeptId"/>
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
	                 <label><bean:message key="LABEL.eduTch"/></label>
	                 <div class="input_box">
	                     <html:text property="eduMngTchCommonDTO.filterEmpName" tabindex="10"/>
	                     <p class="open_spop"><a><span>조회</span></a></p>
	                 </div> 
	             </div>
	             <!-- 부서 -->
	             <div class="field">
	                 <label><bean:message key="LABEL.dept"/></label>
	                 <div class="input_box">
	                     <html:text property="eduMngTchCommonDTO.filterDeptDesc" tabindex="20"/>
	                     <p class="open_spop"><a><span>조회</span></a></p>
	                 </div> 
	             </div>
				<!-- 자격증 -->
				<div class="field">
					<label><bean:message key="LABEL.certifi"/></label>
					<div class="input_box">
						<html:text property="eduMngTchCommonDTO.filterEduCertDesc" tabindex="30"/>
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