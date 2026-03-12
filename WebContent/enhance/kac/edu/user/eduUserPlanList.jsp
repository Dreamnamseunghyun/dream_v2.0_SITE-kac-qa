<%--===========================================================================
개인별훈련계획
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.user.action.EduUserPlanListAction"%> 
<%@ page import="enhance.kac.edu.user.action.EduUserPlanDetailAction"%>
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
<title><bean:message key="MENU.EDUUSERPLAN"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<script type="text/javascript">
<!--//

var myGrid;
/** 자동완성 변수 */
var nameAc;
var eduDeptAc;
var eduCrsAc;

function loadPage() 
{
	if(eduUserPlanListForm.elements['eduUserPlanCommonDTO.filterMainNotice'].value != "NOTICE"
			|| eduUserPlanListForm.elements['eduUserPlanCommonDTO.filterMainNotice'].value == null)
	{
		eduUserPlanListForm.elements['eduUserPlanCommonDTO.filterDeptId'].value    = loginUser.deptId;
		eduUserPlanListForm.elements['eduUserPlanCommonDTO.filterDeptDesc'].value  = loginUser.deptDesc;
		//eduUserPlanListForm.elements['eduUserPlanCommonDTO.filterPlanStartDate'].value   = getMinusDay(30);
		//eduUserPlanListForm.elements['eduUserPlanCommonDTO.filterPlanEndDate'].value   = getPlusDay(30);
	}
	
    initGrid();	
	//사원
    nameAc = new autoC({"eduUserPlanCommonDTO.filterEmpName":"emp_name"});
    nameAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    nameAc.setTable("TAEMP");
    nameAc.setAcResultMap({
        "eduUserPlanCommonDTO.filterEmpId":"emp_id"
    });
    nameAc.init();
    //부서
    eduDeptAc = new autoC({"eduUserPlanCommonDTO.filterDeptDesc":"description"});
    eduDeptAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduDeptAc.setTable("TADEPT");
    eduDeptAc.setAcResultMap({
        "eduUserPlanCommonDTO.filterDeptId":"dept_id"
    });
    eduDeptAc.init();
    //교육
    eduCrsAc = new autoC({"eduUserPlanCommonDTO.filterEduCrslstDesc":"description"});
    eduCrsAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCrsAc.setTable("TAEDUCRSLST");
    eduCrsAc.setAcResultMap({
        "eduUserPlanCommonDTO.filterEduCrslstId":"educrslstId"
    });
    eduCrsAc.init();
    
    //훈련계획상태
    acSysDesc("eduUserPlanCommonDTO.filterEduStatusDesc","eduUserPlanCommonDTO.filterEduStatus","EDU_PLAN_STATUS");
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
   /*  myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	eduUserPlanListForm.elements['eduUserPlanCommonDTO.eduUserPlanId'].value = "";
        return sortColumn("eduUserPlanList", this, eduUserPlanListForm, "EDUUSERPLANID", ind, direction);
    }); */
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

function findGridList(sheetAction)
{
    var url = contextPath + "/eduUserPlanList.do";
    eduUserPlanListForm.elements['strutsAction'].value = '<%=EduUserPlanListAction.EDU_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduUserPlanListForm), "EDUUSERPLANID","Y");
}

function goSearch()
{
	eduUserPlanListForm.elements['eduUserPlanCommonDTO.eduUserPlanId'].value = "";
	findGridList('Search');
	eduUserPlanListForm.elements['eduUserPlanCommonDTO.filterMainNotice'].value = "";
}

function findGridRow(eduUserPlanId)
{
	eduUserPlanListForm.elements['eduUserPlanCommonDTO.eduUserPlanId'].value = eduUserPlanId;
	findGridList('ReloadRow');
}

function goTabPage(pageId)
{
    tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
    eduUserPlanListForm.elements['eduUserPlanCommonDTO.eduUserPlanId'].value = getValueById(myGrid, selectedId, 'eduUserPlanId');
    goCommonTabPage(eduUserPlanListForm, <%=EduUserPlanDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduUserPlanListForm.elements['eduUserPlanCommonDTO.eduUserPlanId'].value = '';
}

function goOpen()
{
	goTabPage('eduUserPlanDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduUserPlanListForm.elements['eduUserPlanCommonDTO.eduUserPlanId'].value = getValueById(myGrid, selectedId, 'eduUserPlanId');
    eduUserPlanListForm.elements['strutsAction'].value = '<%=EduUserPlanDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduUserPlanListForm), "eduUserPlanDetail"); 
} 

function goCreate()
{
	createValidationCheck(myGrid, "eduUserPlanDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduUserPlanListForm.elements['eduUserPlanCommonDTO.eduUserPlanId'].value = "";
    goCommonTabPage(eduUserPlanListForm, '', pageId);
}

function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'eduUserPlanId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined")
    {
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    eduUserPlanListForm.strutsAction.value = '<%=EduUserPlanListAction.EDU_LIST_DELETE%>';
    var url = contextPath + "/eduUserPlanList.do";

    $.post(url,FormQueryString(eduUserPlanListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('eduUserPlanDetail');
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

function goExcel()
{
    //excelAction(myGrid);
	eduUserPlanListForm.elements['eduUserPlanCommonDTO.eduUserPlanId'].value = "";
    excelServerAction("eduUserPlanList", eduUserPlanListForm );
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduUserPlanList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduUserPlanCommonDTO.filterEmpId"/>
<html:hidden property="eduUserPlanCommonDTO.filterDeptId"/>
<html:hidden property="eduUserPlanCommonDTO.filterEduCrslstId"/>
<html:hidden property="eduUserPlanCommonDTO.filterEduStatus"/>
<html:hidden property="eduUserPlanCommonDTO.eduUserPlanId"/><!--개인별훈련계획Id  -->
<html:hidden property="eduUserPlanCommonDTO.filterMainNotice"/>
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
		    	<!--  부서 -->
		    	<div class="field">
	          		<label><bean:message key="LABEL.dept"/></label>
	          		<div class="input_box">
	              		<html:text property="eduUserPlanCommonDTO.filterDeptDesc" tabindex="10"/>
	              		<p class="open_spop"><a><span>조회</span></a></p>
	          		</div>
	      		</div>
	   			<!--  성명 -->
	  			<div class="field">
	          		<label><bean:message key="LABEL.name"/></label>
	          		<div class="input_box">
	              		<html:text property="eduUserPlanCommonDTO.filterEmpName" tabindex="15"/>
	              		<p class="open_spop"><a><span>조회</span></a></p>
	          		</div>
	      		</div>
	      		<!--  교육과정 -->
	      		<div class="field">
	          		<label><bean:message key="LABEL.trainDesc"/></label>
	          		<div class="input_box">
	              		<html:text property="eduUserPlanCommonDTO.filterEduCrslstDesc" tabindex="20"/>
	              		<p class="open_spop"><a><span>조회</span></a></p>
	          		</div>
	      		</div>
				<!-- 훈련계획상태 -->
               	<div class="field">
                   	<label><bean:message key="LABEL.eduPlanStatus"/></label>
                    <div class="input_box">
                       	<html:text property="eduUserPlanCommonDTO.filterEduStatusDesc" tabindex="25"/>
                       	<p class="open_spop"><a><span>조회</span></a></p>
                    </div> 
                </div>
				<!-- 훈련계획시작일 -->
				<div class="field">
					<label><bean:message key="LABEL.eduPlanStartDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="eduUserPlanCommonDTO.filterPlanStartDate" tabindex="30" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="eduUserPlanCommonDTO.filterPlanEndDate" tabindex="35" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 훈련계획종료일 -->
				<div class="field">
					<label><bean:message key="LABEL.eduPlanEndDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="eduUserPlanCommonDTO.filterPlanStartDate2" tabindex="36" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="eduUserPlanCommonDTO.filterPlanEndDate2" tabindex="37" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 훈련실행시작일 -->
				<div class="field">
					<label><bean:message key="LABEL.eduResultStartDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="eduUserPlanCommonDTO.filterResultStartDate" tabindex="40" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="eduUserPlanCommonDTO.filterResultEndDate" tabindex="45" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 훈련실행종료일 -->
				<div class="field">
					<label><bean:message key="LABEL.eduResultEndDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="eduUserPlanCommonDTO.filterResultStartDate2" tabindex="46" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="eduUserPlanCommonDTO.filterResultEndDate2" tabindex="47" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 훈련계획명 -->
               	<div class="field">
                   	<label><bean:message key="LABEL.eduUserPlanDesc"/></label>
                    <div class="input_box">
                       	<html:text property="eduUserPlanCommonDTO.filterEduUserPlanDesc" tabindex="50"/>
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