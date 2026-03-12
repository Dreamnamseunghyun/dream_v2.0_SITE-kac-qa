<%--===========================================================================
정기교육훈련
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.trplan.routine.action.EduTrplanRoutineListAction"%> 
<%@ page import="enhance.kac.edu.trplan.routine.action.EduTrplanRoutineDetailAction"%>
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
<!-- 교수목록  -->
<title><bean:message key="MENU.PROFLIST"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;
/** 자동완성 변수 */
var nameAc;
var eduDeptAc;
var eduTrAc;

function loadPage() 
{
	
    initGrid();	
    eduTrplanRoutineListForm.elements['eduTrplanRoutineCommonDTO.eduCompCheck'].value = "Y";
    //성명
    nameAc = new autoC({"eduTrplanRoutineCommonDTO.filterEmpName":"emp_name"});
    nameAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    nameAc.setTable("TAEMP");
    nameAc.setAcResultMap({
        "eduTrplanRoutineCommonDTO.filterEmpId":"emp_id"
   });
    nameAc.init();
    
    
    //부서
    eduDeptAc = new autoC({"eduTrplanRoutineCommonDTO.filterDeptDesc":"description"});
    eduDeptAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduDeptAc.setTable("TADEPT");
    eduDeptAc.setAcResultMap({
        "eduTrplanRoutineCommonDTO.filterDeptId":"eduDeptId"
   });
    eduDeptAc.init();
    
  //교육훈련과정
    eduTrAc = new autoC({"eduTrplanBasicCommonDTO.filterDescription":"description"});
    eduTrAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduTrAc.setTable("TAEDUCRSLST");
    eduTrAc.setAcResultMap({
        "eduTrplanBasicCommonDTO.filterEduCrsLstId":"eduCrsLstId"
   });
    eduTrAc.init();
   
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	eduTrplanRoutineListForm.elements['eduTrplanRoutineCommonDTO.eduUsrPlanId'].value = "";
        return sortColumn("eduTrplanRoutineList", this, eduTrplanRoutineListForm, "EDUUSRPLANID)", ind, direction);
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id

    
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/eduTrplanRoutineList.do";

    eduTrplanRoutineListForm.elements['strutsAction'].value = '<%=EduTrplanRoutineListAction.EDU_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduTrplanRoutineListForm), "EDUUSRPLANID","Y");
    
}

/**
 * Filter에서 Sheet 검색을 하는 경우이다.
 */
function goSearch()
{
	eduTrplanRoutineListForm.elements['eduTrplanRoutineCommonDTO.eduUsrPlanId'].value = "";     // 검색시 Tab 이동Key Clear
	findGridList('Search');
}
function findGridRow(eduUsrPlanId)
{
	eduTrplanRoutineListForm.elements['eduTrplanRoutineCommonDTO.eduUsrPlanId'].value 	= eduUsrPlanId;
	findGridList('ReloadRow');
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
    eduTrplanRoutineListForm.elements['eduTrplanRoutineCommonDTO.eduUsrPlanId'].value = getValueById(myGrid, selectedId, 'eduUsrPlanId');
    goCommonTabPage(eduTrplanRoutineListForm, <%=EduTrplanRoutineDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduTrplanRoutineListForm.elements['eduTrplanRoutineCommonDTO.eduUsrPlanId'].value = '';
    
}

/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('eduTrplanRoutineDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduTrplanRoutineListForm.elements['eduTrplanRoutineCommonDTO.eduUsrPlanId'].value = getValueById(myGrid, selectedId, 'eduUsrPlanId');
    eduTrplanRoutineListForm.elements['strutsAction'].value = '<%=EduTrplanRoutineDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduTrplanRoutineListForm), "eduTrplanRoutineDetail"); 
} 

/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
   	eduTrplanRoutineListForm.elements['eduTrplanRoutineCommonDTO.eduUsrPlanId'].value = "";
    excelServerAction("eduTrplanRoutineList", eduTrplanRoutineListForm );
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduTrplanRoutineList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduTrplanRoutineCommonDTO.eduUsrPlanId"/><!--교수목록Id  -->
<html:hidden property="eduTrplanRoutineCommonDTO.filterEmpId"/> <!-- 성명ID  -->
<html:hidden property="eduTrplanRoutineCommonDTO.filterDeptId"/> <!--부서Id  -->
<html:hidden property="eduTrplanRoutineCommonDTO.filterEduCrsLstId"/> <!--교육훈련Id  -->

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
	                 <!--  성명 -->
                    <div class="field">
                        <label><bean:message key="LABEL.name"/></label>
                        <div class="input_box">
                            <html:text property="eduTrplanRoutineCommonDTO.filterEmpName" tabindex="10"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div>
                    </div>
	              <!--  부서 -->
                    <div class="field">
                        <label><bean:message key="LABEL.dept"/></label>
                        <div class="input_box">
                            <html:text property="eduTrplanRoutineCommonDTO.filterDeptDesc" tabindex="20"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div>
                    </div>
                  <!--  교육훈련과정 -->
                    <div class="field">
                        <label><bean:message key="MENU.TREDULIST"/></label>
                        <div class="input_box">
                            <html:text property="eduTrplanRoutineCommonDTO.filterDescription" tabindex="30"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div>
                    </div>
                  <!--  수료여부 -->
                    <div class="field">
                        <label><bean:message key="LABEL.eduCompCheck"/></label>
                        <div class="input_box">
                            <html:text property="eduTrplanRoutineCommonDTO.eduCompCheck" tabindex="40"/>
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