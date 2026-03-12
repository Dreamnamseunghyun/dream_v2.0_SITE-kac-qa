<%--===========================================================================
교육훈련기록 - 목록
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.hist.action.EduHistListAction" %>
<%@ page import="enhance.kac.edu.hist.action.EduHistDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- System분석 -->
<title><bean:message key='MENU.EDUHIST'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;
var deptAc;
var empAc;

function loadPage() 
{
    initGrid();
    
  	//----------------------------------------------------------------//
    deptAc = new autoC({"eduHistCommonDTO.filterDeptDesc":"description"});
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "eduHistCommonDTO.filterDeptId":"dept_id",
    });
    deptAc.setAcConditionMap({
		"comp_no":loginUser.compNo
	}); 
    deptAc.init();
    
    empAc = new autoC({"eduHistCommonDTO.filterEmpName":"emp_name"});
    empAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "eduHistCommonDTO.filterEmpId":"emp_id"
    });
    empAc.init();
    //----------------------------------------------------------------//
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
    var url = contextPath + "/eduHistList.do";
    eduHistListForm.elements['strutsAction'].value = '<%=EduHistListAction.EDU_HIST_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduHistListForm), "EMPID");
}

function findGridRow(_empId)
{
	// 검색 요청번호와 Tab이동시 요청번호가 다르면 상세에서 입력한것이므로 조회 하지 않는다.
	eduHistListForm.elements['eduHistCommonDTO.empId'].value = _empId;
	findGridList('ReloadRow');
	eduHistListForm.elements['eduHistCommonDTO.empId'].value = "";
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	eduHistListForm.elements['eduHistCommonDTO.empId'].value = "";	// 검색시 Tab 이동Key Clear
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
   	eduHistListForm.elements['eduHistCommonDTO.empId'].value  = getValueById(myGrid, selectedId, 'EMPID');

	goCommonTabPage(eduHistListForm, <%= EduHistDetailAction.EDU_HIST_DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('eduHistDetail');
}

/**
 * Excel Export
 */
function goExcel()
{
    excelAction(myGrid);
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/eduHistList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduHistCommonDTO.compNo"/><!-- Key -->
<html:hidden property="eduHistCommonDTO.empId"/><!-- Key -->
<html:hidden property="eduHistCommonDTO.filterEmpId"/><!-- Key -->
<html:hidden property="eduHistCommonDTO.filterEmpGradeId"/><!-- Key -->
<html:hidden property="eduHistCommonDTO.filterDeptId"/><!-- Key -->
<html:hidden property="eduHistCommonDTO.filterEmpPosiId"/><!-- Key -->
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
            	<!-- 성명 -->
				<div class="field">
					<label><bean:message key="LABEL.name"/></label>
					<div class="input_box">
						<html:text property="eduHistCommonDTO.filterEmpName" tabindex="90"/>
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
				<!-- 직위 -->
				<div class="field">
					<label><bean:message key="LABEL.empGrade"/></label>
					<div class="input_box">
						<html:text property="eduHistCommonDTO.filterEmpGradeDesc" tabindex="90"/>
					</div>
				</div>
				<!-- 부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="eduHistCommonDTO.filterDeptDesc" tabindex="90"/>
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
				<!-- 직급 -->
				<div class="field">
					<label><bean:message key="LABEL.grade"/></label>
					<div class="input_box">
						<html:text property="eduHistCommonDTO.filterEmpPosiDesc" tabindex="90"/>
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