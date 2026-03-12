<%--===========================================================================
직무교육훈련 - 목록
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.trplan.job.action.EduTrplanJobListAction" %>
<%@ page import="enhance.kac.edu.trplan.job.action.EduTrplanJobDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 직무교육훈련 -->
<title><bean:message key='MENU.EDUJOBTRAIN'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;
var deptAc;
var empAc;
var eduCrslstAc;
function loadPage() 
{
	if(eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.filterMainNotice'].value != "NOTICE"
		|| eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.filterMainNotice'].value == null)
	{
		eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.filterDeptId'].value    = loginUser.deptId;
		eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.filterDeptDesc'].value  = loginUser.deptDesc;
	}
	
    initGrid();
    
  	//----------------------------------------------------------------//
    deptAc = new autoC({"eduTrplanJobCommonDTO.filterDeptDesc":"description"});
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "eduTrplanJobCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.setAcConditionMap({
		"comp_no":loginUser.compNo
	}); 
    deptAc.init();
    
    empAc = new autoC({"eduTrplanJobCommonDTO.filterEmpName":"emp_name"});
    empAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "eduTrplanJobCommonDTO.filterEmpId":"emp_id"
    });
    empAc.init();
    
    eduCrslstAc = new autoC({"eduTrplanJobCommonDTO.filterEduCrslstDesc":"description"});
    eduCrslstAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
    	,"educrslst_type":"BL"
  	   });
    eduCrslstAc.setTable("TAEDUCRSLST");
    eduCrslstAc.setAcResultMap({
        "eduTrplanJobCommonDTO.filterEduCrslstId":"eduCrslstId"
    });
    eduCrslstAc.init();
    
    acSysDesc("eduTrplanJobCommonDTO.filterSpecialStatusDesc","eduTrplanJobCommonDTO.filterSpecialStatus","SPECIAL_STATUS");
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
    var url = contextPath + "/eduTrplanJobList.do";
    eduTrplanJobListForm.elements['strutsAction'].value = '<%=EduTrplanJobListAction.EDU_TRPLAN_JOB_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduTrplanJobListForm), "EDUSPECIALID");
}

function findGridRow(_eduSpecialId)
{
	// 검색 요청번호와 Tab이동시 요청번호가 다르면 상세에서 입력한것이므로 조회 하지 않는다.
	eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value = _eduSpecialId;
	findGridList('ReloadRow');
	eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value = "";
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value = "";	// 검색시 Tab 이동Key Clear
    findGridList('Search', '<%=EduTrplanJobListAction.EDU_TRPLAN_JOB_LIST_FIND%>');   
    eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.filterMainNotice'].value = "";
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
   	eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value  = getValueById(myGrid, selectedId, 'EDUSPECIALID');
   	eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.specialStatus'].value = getValueById(myGrid, selectedId, 'SPECIALSTATUS');
   	eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.eduCertId'].value = getValueById(myGrid, selectedId, 'EDUCERTID');
	goCommonTabPage(eduTrplanJobListForm, <%= EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_INIT %>, pageId);
}

function goDetailPageAction(pageId, keyId)
{
   	eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value  = keyId
   	eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.specialStatus'].value = getValueById(myGrid, selectedId, 'SPECIALSTATUS');
   	eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.eduCertId'].value = getValueById(myGrid, selectedId, 'EDUCERTID');
	goCommonTabPage(eduTrplanJobListForm, <%= EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_INIT %>, pageId);
}

function goOpen()
{
    goTabPage('eduTrplanJobDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value = getValueById(myGrid, selectedId, 'EDUSPECIALID');
    eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.specialStatus'].value = getValueById(myGrid, selectedId, 'SPECIALSTATUS');
    eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.eduCertId'].value = getValueById(myGrid, selectedId, 'EDUCERTID');
    eduTrplanJobListForm.elements['strutsAction'].value = '<%=EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduTrplanJobListForm), "eduTrplanJobDetail"); 
} 

function goExcel()
{
    //excelAction(myGrid);
	eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value = "";
    excelServerAction("eduTrplanJobList", eduTrplanJobListForm );
}

function goCreate()
{
	createValidationCheck(myGrid, "eduTrplanJobDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduTrplanJobListForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value = "";
    goCommonTabPage(eduTrplanJobListForm, '', pageId);
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/eduTrplanJobList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduTrplanJobCommonDTO.eduSpecialId"/>
<html:hidden property="eduTrplanJobCommonDTO.specialStatus"/>
<html:hidden property="eduTrplanJobCommonDTO.eduCertId"/>
<html:hidden property="eduTrplanJobCommonDTO.filterEmpId"/>
<html:hidden property="eduTrplanJobCommonDTO.filterDeptId"/>
<html:hidden property="eduTrplanJobCommonDTO.filterEduCrslstId"/>
<html:hidden property="eduTrplanJobCommonDTO.filterSpecialStatus"/>
<html:hidden property="eduTrplanJobCommonDTO.filterMainNotice"/>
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
               	   		<html:text property="eduTrplanJobCommonDTO.filterEmpName" tabindex="10"/>
               	   		<p class="open_spop"><a><span>조회</span>	</a></p>
               	   	</div>
              	</div>
              	<!-- 부서 -->
				<div class="field">
	            	<label><bean:message key="LABEL.dept"/></label>
               	   	<div class="input_box">
               	   		<html:text property="eduTrplanJobCommonDTO.filterDeptDesc" tabindex="20"/>
               	   		<p class="open_spop"><a><span>조회</span>	</a></p>
               	   	</div>
              	</div>
              	<!-- 교육훈련과정 -->
				<div class="field">
	            	<label><bean:message key="LABEL.eduTrain"/></label>
               	   	<div class="input_box">
               	   		<html:text property="eduTrplanJobCommonDTO.filterEduCrslstDesc" tabindex="30"/>
               	   		<p class="open_spop"><a><span>조회</span>	</a></p>
               	   	</div>
              	</div>
              	<!-- 일정상태 -->
				<div class="field">
	            	<label><bean:message key="LABEL.planStatus"/></label>
               	   	<div class="input_box">
               	   		<html:text property="eduTrplanJobCommonDTO.filterSpecialStatusDesc" tabindex="40"/>
               	   		<p class="open_spop"><a><span>조회</span>	</a></p>
               	   	</div>
              	</div>
				<!-- 교육일정 -->
				<div class="field">
					<label><bean:message key="LABEL.eduSched"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="eduTrplanJobCommonDTO.filterEduStartDate" tabindex="50" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="eduTrplanJobCommonDTO.filterEduEndDate" tabindex="60" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 수료일자 -->
				<div class="field">
					<label><bean:message key="LABEL.eduCompDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="eduTrplanJobCommonDTO.filterCompStartDate" tabindex="70" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="eduTrplanJobCommonDTO.filterCompEndDate" tabindex="80" />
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