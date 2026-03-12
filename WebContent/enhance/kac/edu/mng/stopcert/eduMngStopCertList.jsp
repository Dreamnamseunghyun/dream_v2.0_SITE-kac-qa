<%--===========================================================================
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.stopcert.action.EduMngStopCertListAction" %>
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
<title><bean:message key='MENU.EDUMNGSTOPCERT'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;
var deptAc;
var empAc;
var eduCertAc;

function loadPage() 
{
    initGrid();
    
  	//부서
	eduMngStopCertListForm.elements['eduMngStopCertCommonDTO.filterDeptId'].value    = loginUser.deptId;
	eduMngStopCertListForm.elements['eduMngStopCertCommonDTO.filterDeptDesc'].value  = loginUser.deptDesc;
	eduMngStopCertListForm.elements['eduMngStopCertCommonDTO.filterEmpId'].value     = loginUser.empId;
	eduMngStopCertListForm.elements['eduMngStopCertCommonDTO.filterEmpName'].value   = loginUser.empName;
	eduMngStopCertListForm.elements['eduMngStopCertCommonDTO.filterMonthCheckDesc'].value   = "11";
	eduMngStopCertListForm.elements['eduMngStopCertCommonDTO.filterMonthCheck'].value   = "11";
    
  	//----------------------------------------------------------------//
    deptAc = new autoC({"eduMngStopCertCommonDTO.filterDeptDesc":"description"});
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "eduMngStopCertCommonDTO.filterDeptId":"dept_id",
    });
    deptAc.setAcConditionMap({
		"comp_no":loginUser.compNo
	}); 
    deptAc.init();
    
    empAc = new autoC({"eduMngStopCertCommonDTO.filterEmpName":"emp_name"});
    empAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "eduMngStopCertCommonDTO.filterEmpId":"emp_id"
    });
    empAc.init();
    
    //자격증
    eduCertAc = new autoC({"eduMngStopCertCommonDTO.filterEduCertDesc":"eduCertDesc"});
    eduCertAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCertAc.setTable("TAEDUCERT");
    eduCertAc.setKeyName("eduMngStopCertCommonDTO.filterEduCertId");
    eduCertAc.setAcResultMap({
        "eduMngStopCertCommonDTO.filterEduCertId":"eduCertId"
    });
    eduCertAc.init();
    
    //근무그룹
    acSysDesc("eduMngStopCertCommonDTO.filterMonthCheckDesc","eduMngStopCertCommonDTO.filterMonthCheck","CAL_MONTH_BEFORE", true);
    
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

function findGridList(sheetAction)
{
    var url = contextPath + "/eduMngStopCertList.do";
    eduMngStopCertListForm.elements['strutsAction'].value = '<%=EduMngStopCertListAction.EDU_MNG_CERT_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduMngStopCertListForm), "EDUUSRCERTID", "Y");
}

function goSearch()
{
	eduMngStopCertListForm.elements['eduMngStopCertCommonDTO.eduUsrCertId'].value = "";	// 검색시 Tab 이동Key Clear
    findGridList('Search');   
}

function goExcel()
{
    excelAction(myGrid);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/eduMngStopCertList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngStopCertCommonDTO.eduUsrCertId"/><!-- Key -->
<html:hidden property="eduMngStopCertCommonDTO.filterEmpId"/><!-- Key -->
<html:hidden property="eduMngStopCertCommonDTO.filterDeptId"/><!-- Key -->
<html:hidden property="eduMngStopCertCommonDTO.filterEduCertId"/><!-- Key -->
<html:hidden property="eduMngStopCertCommonDTO.filterMonthCheck"/><!-- Key -->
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
						<html:text property="eduMngStopCertCommonDTO.filterEmpName" tabindex="10"/>
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
				<!-- 부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="eduMngStopCertCommonDTO.filterDeptDesc" tabindex="15"/>
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
				<!-- 자격증 -->
				<div class="field">
					<label><bean:message key="LABEL.certifi"/></label>
					<div class="input_box">
						<html:text property="eduMngStopCertCommonDTO.filterEduCertDesc" tabindex="20"/>
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
				<!-- 정지대상개월 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.calMonthBefore"/></label>
					<div class="input_box">
						<html:text property="eduMngStopCertCommonDTO.filterMonthCheckDesc" tabindex="23"/>
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
				<!-- 취득일자 -->
				<div class="field">
					<label><bean:message key="LABEL.acqDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="eduMngStopCertCommonDTO.filterIssueStartDate" tabindex="25" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="eduMngStopCertCommonDTO.filterIssueEndDate" tabindex="30" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 만료예정일자 -->
				<div class="field">
					<label><bean:message key="LABEL.expDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="eduMngStopCertCommonDTO.filterExpStartDate" tabindex="35" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="eduMngStopCertCommonDTO.filterExpEndDate" tabindex="40" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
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