<%--===========================================================================
개인별근무표
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.work.action.EduUserWorkListAction"%> 
<%@ page import="enhance.kac.edu.work.action.EduUserWorkDetailAction"%>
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
<title><bean:message key="MENU.EDUUSERWORK"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<script type="text/javascript">
<!--//

var myGrid;
/** 자동완성 변수 */
var nameAc;
var eduDeptAc;
var eqLocDescAc;

function loadPage() 
{
	if (window.name != 'DASHBOARD_POPUP')
	{
		eduUserWorkListForm.elements['eduUserWorkCommonDTO.filterDeptId'].value    = loginUser.deptId;
		eduUserWorkListForm.elements['eduUserWorkCommonDTO.filterDeptDesc'].value  = loginUser.deptDesc;
		eduUserWorkListForm.elements['eduUserWorkCommonDTO.filterEmpId'].value    = loginUser.empId;
		eduUserWorkListForm.elements['eduUserWorkCommonDTO.filterEmpName'].value  = loginUser.empName;
		//eduUserWorkListForm.elements['eduUserWorkCommonDTO.filterWorkStartDate'].value  = getYear()+"-"+"01"+"-"+"01";
	} 
	
    initGrid();	
	//사원
    nameAc = new autoC({"eduUserWorkCommonDTO.filterEmpName":"emp_name"});
    nameAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    nameAc.setTable("TAEMP");
    nameAc.setAcResultMap({
        "eduUserWorkCommonDTO.filterEmpId":"emp_id"
    });
    nameAc.init();
    //부서
    eduDeptAc = new autoC({"eduUserWorkCommonDTO.filterDeptDesc":"description"});
    eduDeptAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduDeptAc.setTable("TADEPT");
    eduDeptAc.setAcResultMap({
        "eduUserWorkCommonDTO.filterDeptId":"dept_id"
    });
    eduDeptAc.init();
	//설비위치
    eqLocDescAc = new autoC({"eduUserWorkCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
  	   "comp_no":loginUser.compNo
  	   ,"eqloc_lvl_type":"L"
  	   ,"eqLocLvlTypeDesc":getSysCodeDesc('EQLOC_LVL_TYPE','L')
  	   });
    eqLocDescAc.setAcResultMap({
        "eduUserWorkCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
	
    //근무그룹
    acSysDesc("eduUserWorkCommonDTO.filterWorkGroupDesc","eduUserWorkCommonDTO.filterWorkGroup","WORK_GROUP");
    //근무조
    acSysDesc("eduUserWorkCommonDTO.filterWorkTeamDesc","eduUserWorkCommonDTO.filterWorkTeam","WORK_TEAM");
    
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
    	eduUserWorkListForm.elements['eduUserWorkCommonDTO.assignType'].value = "";
        goOpen();
    });
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	eduUserWorkListForm.elements['eduUserWorkCommonDTO.workTableId'].value = "";
        return sortColumn("eduUserWorkList", this, eduUserWorkListForm, "EDUUSERPLANID", ind, direction);
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

function findGridList(sheetAction)
{
    var url = contextPath + "/eduUserWorkList.do";
    eduUserWorkListForm.elements['strutsAction'].value = '<%=EduUserWorkListAction.EDU_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduUserWorkListForm), "EDUUSERPLANID","Y");
}

function goSearch()
{
	eduUserWorkListForm.elements['eduUserWorkCommonDTO.workTableId'].value = "";
	eduUserWorkListForm.elements['eduUserWorkCommonDTO.assignType'].value = "";
	findGridList('Search');
}

function findGridRow(workTableId)
{
	eduUserWorkListForm.elements['eduUserWorkCommonDTO.workTableId'].value = workTableId;
	findGridList('ReloadRow');
}

function goTabPage(pageId)
{
    tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
    eduUserWorkListForm.elements['eduUserWorkCommonDTO.workTableId'].value = getValueById(myGrid, selectedId, 'workTableId');
    goCommonTabPage(eduUserWorkListForm, <%=EduUserWorkDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduUserWorkListForm.elements['eduUserWorkCommonDTO.workTableId'].value = '';
}

function goOpen()
{
	goTabPage('eduUserWorkDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduUserWorkListForm.elements['eduUserWorkCommonDTO.workTableId'].value = getValueById(myGrid, selectedId, 'workTableId');
    eduUserWorkListForm.elements['strutsAction'].value = '<%=EduUserWorkDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduUserWorkListForm), "eduUserWorkDetail"); 
} 

function goCreate()
{
	createValidationCheck(myGrid, "eduUserWorkDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduUserWorkListForm.elements['eduUserWorkCommonDTO.workTableId'].value = "";
    goCommonTabPage(eduUserWorkListForm, '', pageId);
}

function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'workTableId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined")
    {
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    eduUserWorkListForm.strutsAction.value = '<%=EduUserWorkListAction.EDU_LIST_DELETE%>';
    var url = contextPath + "/eduUserWorkList.do";

    $.post(url,FormQueryString(eduUserWorkListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('eduUserWorkDetail');
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

function goExcel()
{
    //excelAction(myGrid);
	eduUserWorkListForm.elements['eduUserWorkCommonDTO.workTableId'].value = "";
    excelServerAction("eduUserWorkList", eduUserWorkListForm );
}

function goInsertwork()
{
	eduUserWorkListForm.elements['eduUserWorkCommonDTO.assignType'].value = 'A';
	goCreate();
}

function goMovework()
{
	eduUserWorkListForm.elements['eduUserWorkCommonDTO.assignType'].value = 'B';
	goCreate();	
}

function goChangework()
{
	eduUserWorkListForm.elements['eduUserWorkCommonDTO.assignType'].value = 'C';
	goOpen();
}

function goInsertworkpers()
{  
// 	var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'EQLOCID'); //Grid, check box column seq, pk column seq
// // 	alert(selArray);    
//  	if(typeof selArray == "undefined") {
//     	alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
//     	return;
//     }

//     var selectArray = selArray.substring(1,selArray.length).split("&");
//     var selectStr='';
    
//     for(var i=0; i<selectArray.length;i++){
// 		selectStr +=","+selectArray[i].split("=")[1];
//     }

	var eqlocId = eduUserWorkListForm.elements['eduUserWorkCommonDTO.filterEqLocId'].value;
	
	if("" == eqlocId || null ==  eqlocId || "undefined" == eqlocId)
	{
		alertMessage1("시설위치를 선택해야 합니다");
	}
	
    openUbiReport("eduCheckLocCertUser", "compNo="+loginUser.compNo+"&eqlocId="+eqlocId); 
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduUserWorkList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduUserWorkCommonDTO.filterEmpId"/>
<html:hidden property="eduUserWorkCommonDTO.filterDeptId"/>
<html:hidden property="eduUserWorkCommonDTO.filterEqLocId"/>
<html:hidden property="eduUserWorkCommonDTO.filterWorkGroup"/>
<html:hidden property="eduUserWorkCommonDTO.filterWorkTeam"/>
<html:hidden property="eduUserWorkCommonDTO.filterWorkEndDateNull"/>
<html:hidden property="eduUserWorkCommonDTO.workTableId"/>
<html:hidden property="eduUserWorkCommonDTO.eqLocId"/>
<html:hidden property="eduUserWorkCommonDTO.assignType"/>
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
	              		<html:text property="eduUserWorkCommonDTO.filterDeptDesc" tabindex="10"/>
	              		<p class="open_spop"><a><span>조회</span></a></p>
	          		</div>
	      		</div>
	   			<!--  성명 -->
	  			<div class="field">
	          		<label><bean:message key="LABEL.name"/></label>
	          		<div class="input_box">
	              		<html:text property="eduUserWorkCommonDTO.filterEmpName" tabindex="15"/>
	              		<p class="open_spop"><a><span>조회</span></a></p>
	          		</div>
	      		</div>
				<!-- 근무그룹 -->
               	<div class="field">
                   	<label><bean:message key="LABEL.workGroupDesc"/></label>
                    <div class="input_box">
                       	<html:text property="eduUserWorkCommonDTO.filterWorkGroupDesc" tabindex="20"/>
                       	<p class="open_spop"><a><span>조회</span></a></p>
                    </div> 
                </div>
				<!-- 근무팀 -->
               	<div class="field">
                   	<label><bean:message key="LABEL.workTeamDesc"/></label>
                    <div class="input_box">
                       	<html:text property="eduUserWorkCommonDTO.filterWorkTeamDesc" tabindex="25"/>
                       	<p class="open_spop"><a><span>조회</span></a></p>
                    </div> 
                </div>
				<!-- 근무일 -->
				<div class="field">
					<label><bean:message key="LABEL.workStartEndDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="eduUserWorkCommonDTO.filterWorkStartDate" tabindex="30" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="eduUserWorkCommonDTO.filterWorkEndDate" tabindex="35" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 최초배정일 -->
				<div class="field">
					<label><bean:message key="LABEL.firstAssignDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="eduUserWorkCommonDTO.filterFirstStartDate" tabindex="40" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="eduUserWorkCommonDTO.filterFirstEndDate" tabindex="45" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 위치 -->
				<div class="field">
					<label><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="eduUserWorkCommonDTO.filterEqLocDesc" tabindex="40"/>
						<p class="open_spop"><a><span>조회</span>	</a></p>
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