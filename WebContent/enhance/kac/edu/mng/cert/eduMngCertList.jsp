<%--===========================================================================
자격증관리 - 목록
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.cert.action.EduMngCertListAction" %>
<%@ page import="enhance.kac.edu.mng.cert.action.EduMngCertDetailAction" %>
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
<title><bean:message key='MENU.EDUCERTMNG'/></title>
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
    
    // notice에서 선택하여 열었을 때 자격증상태명 조회
    if(""!=M$('eduMngCertCommonDTO.filterEduUsrCertStatus').value)
    {
    	valSysDirCode('eduMngCertCommonDTO.filterEduUsrCertStatus', 'eduMngCertCommonDTO.filterEduUsrCertStatusDesc', 'EDUUSRCERT_STATUS','', true);
    }
    
    if("EXPNOTICE" == M$('eduMngCertCommonDTO.filterMainNotice').value)
    {
    	
    }
    else if("NOTICE" != M$('eduMngCertCommonDTO.filterMainNotice').value)
   	{
       	eduMngCertListForm.elements['eduMngCertCommonDTO.filterDeptId'].value    = loginUser.deptId;
       	eduMngCertListForm.elements['eduMngCertCommonDTO.filterDeptDesc'].value  = loginUser.deptDesc;
       	eduMngCertListForm.elements['eduMngCertCommonDTO.filterEmpId'].value     = loginUser.empId;
       	eduMngCertListForm.elements['eduMngCertCommonDTO.filterEmpName'].value   = loginUser.empName;
    }
    
  	//----------------------------------------------------------------//
    deptAc = new autoC({"eduMngCertCommonDTO.filterDeptDesc":"description"});
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "eduMngCertCommonDTO.filterDeptId":"dept_id",
    });
    deptAc.setAcConditionMap({
		"comp_no":loginUser.compNo
	}); 
    deptAc.init();
    
    empAc = new autoC({"eduMngCertCommonDTO.filterEmpName":"emp_name"});
    empAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "eduMngCertCommonDTO.filterEmpId":"emp_id"
    });
    empAc.init();
    
    //자격증
    eduCertAc = new autoC({"eduMngCertCommonDTO.filterEduCertDesc":"eduCertDesc"});
    eduCertAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCertAc.setTable("TAEDUCERT");
//     eduCertAc.setKeyName("eduMngCertCommonDTO.filterEduCertId");
    eduCertAc.setAcResultMap({
        "eduMngCertCommonDTO.filterEduCertId":"eduCertId"
    });
    eduCertAc.init();
    
    acSysDesc("eduMngCertCommonDTO.filterEduUsrCertStatusDesc","eduMngCertCommonDTO.filterEduUsrCertStatus","EDUUSRCERT_STATUS",true);
    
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
    var url = contextPath + "/eduMngCertList.do";
    eduMngCertListForm.elements['strutsAction'].value = '<%=EduMngCertListAction.EDU_MNG_CERT_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduMngCertListForm), "EDUUSRCERTID", "Y");
}

function findGridRow(_eduUsrCertId)
{
	// 검색 요청번호와 Tab이동시 요청번호가 다르면 상세에서 입력한것이므로 조회 하지 않는다.
	eduMngCertListForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value = _eduUsrCertId;
	findGridList('ReloadRow');
	eduMngCertListForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value = "";
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	eduMngCertListForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value = "";	// 검색시 Tab 이동Key Clear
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
   	eduMngCertListForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value  = getValueById(myGrid, selectedId, 'EDUUSRCERTID');

	goCommonTabPage(eduMngCertListForm, <%= EduMngCertDetailAction.EDU_MNG_CERT_DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('eduMngCertDetail');
}

/**
 * Excel Export
 */
function goExcel()
{
	eduMngCertListForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value = "";
    //excelAction(myGrid);
    excelServerAction("eduMngCertList", eduMngCertListForm );  
}

function goCreate()
{
	createValidationCheck(myGrid, "eduMngCertDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduMngCertListForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value = "";
    goCommonTabPage(eduMngCertListForm, '', pageId);
}

function goDeleteAll()
{
	getTopPage().dhtmlx.confirm('<bean:message key="MESSAGE.MSG222"/>', function(result)
	{
		if(result)
		{ goDelete(); }
	});
}

function goDelete()
{	
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'EDUUSRCERTID'); 
    //console.log(delArray);
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

    eduMngCertListForm.strutsAction.value = '<%=EduMngCertListAction.LIST_DELETE%>';
    var url = contextPath + "/eduMngCertList.do";
    
    $.post(url,FormQueryString(eduMngCertListForm)+delArray , function(_data){
        afterDelete();
    }); 
}

function afterDelete()
{
    goClose('eduMngCertDetail',this);
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
} 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/eduMngCertList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngCertCommonDTO.eduUsrCertId"/><!-- Key -->
<html:hidden property="eduMngCertCommonDTO.filterEmpId"/><!-- Key -->
<html:hidden property="eduMngCertCommonDTO.filterDeptId"/><!-- Key -->
<html:hidden property="eduMngCertCommonDTO.filterEduCertId"/><!-- Key -->
<html:hidden property="eduMngCertCommonDTO.filterEduUsrCertStatus"/><!-- Key -->
<html:hidden property="eduMngCertCommonDTO.filterMainNotice"/>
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
						<html:text property="eduMngCertCommonDTO.filterEmpName" tabindex="10"/>
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
				<!-- 부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="eduMngCertCommonDTO.filterDeptDesc" tabindex="15"/>
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
				<!-- 자격증 -->
				<div class="field">
					<label><bean:message key="LABEL.certifi"/></label>
					<div class="input_box">
						<html:text property="eduMngCertCommonDTO.filterEduCertDesc" tabindex="20"/>
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
				<!-- 자격증상태 -->
				<div class="field">
					<label><bean:message key="LABEL.empCertStatus"/></label>
					<div class="input_box">
			            <html:text property="eduMngCertCommonDTO.filterEduUsrCertStatusDesc" tabindex="22"/>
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
							<html:text property="eduMngCertCommonDTO.filterIssueStartDate" tabindex="25" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="eduMngCertCommonDTO.filterIssueEndDate" tabindex="30" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 만료예정일자 -->
				<div class="field">
					<label><bean:message key="LABEL.expDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="eduMngCertCommonDTO.filterExpStartDate" tabindex="35" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="eduMngCertCommonDTO.filterExpEndDate" tabindex="40" />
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