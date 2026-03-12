<%--===========================================================================
교수목록
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.prof.action.EduMngProfListAction"%> 
<%@ page import="enhance.kac.edu.mng.prof.action.EduMngProfDetailAction"%>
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


function loadPage() 
{
	
    initGrid();	
	
    //성명
    nameAc = new autoC({"eduMngProfCommonDTO.empName":"emp_name"});
    nameAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    nameAc.setTable("TAEMP");
    nameAc.setAcResultMap({
        "eduMngProfCommonDTO.empId":"emp_id"
   });
    nameAc.init();
    
    
  //교육부서
    eduDeptAc = new autoC({"eduMngProfCommonDTO.eduDeptDesc":"description"});
    eduDeptAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduDeptAc.setTable("TAEDUDEPT");
    eduDeptAc.setAcResultMap({
        "eduMngProfCommonDTO.eduDeptId":"eduDeptId"
   });
    eduDeptAc.init();
    
    acSysDesc("eduMngProfDetailDTO.filterIsChargeDesc","eduMngProfDetailDTO.filterIsCharge","IS_USE",true);
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    //myGrid.enableMultiline(true);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
    /* myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	eduMngProfListForm.elements['eduMngProfCommonDTO.eduProfId'].value = "";
        return sortColumn("eduMngProfList", this, eduMngProfListForm, "EDUPROFID)", ind, direction);
    }); */
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id

    
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/eduMngProfList.do";

    eduMngProfListForm.elements['strutsAction'].value = '<%=EduMngProfListAction.EDU_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduMngProfListForm), "EDUPROFID","Y");
    
}

/**
 * Filter에서 Sheet 검색을 하는 경우이다.
 */
function goSearch()
{
	eduMngProfListForm.elements['eduMngProfCommonDTO.eduProfId'].value = "";     // 검색시 Tab 이동Key Clear
	findGridList('Search');
}
function findGridRow(eduProfId)
{
	eduMngProfListForm.elements['eduMngProfCommonDTO.eduProfId'].value 	= eduProfId;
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
    eduMngProfListForm.elements['eduMngProfCommonDTO.eduProfId'].value = getValueById(myGrid, selectedId, 'eduProfId');
    goCommonTabPage(eduMngProfListForm, <%=EduMngProfDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduMngProfListForm.elements['eduMngProfCommonDTO.eduProfId'].value = '';
    
}

/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('eduMngProfDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduMngProfListForm.elements['eduMngProfCommonDTO.eduProfId'].value = getValueById(myGrid, selectedId, 'eduProfId');
    eduMngProfListForm.elements['strutsAction'].value = '<%=EduMngProfDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduMngProfListForm), "eduMngProfDetail"); 
} 




/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "eduMngProfDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduMngProfListForm.elements['eduMngProfCommonDTO.eduProfId'].value = "";
	
    goCommonTabPage(eduMngProfListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'eduProfId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    eduMngProfListForm.strutsAction.value = '<%=EduMngProfListAction.EDU_LIST_DELETE%>';
    var url = contextPath + "/eduMngProfList.do";

    $.post(url,FormQueryString(eduMngProfListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('eduMngProfDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}
/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	eduMngProfListForm.elements['eduMngProfCommonDTO.eduProfId'].value = "";
    excelServerAction("eduMngProfList", eduMngProfListForm );
}


//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduMngProfList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngProfCommonDTO.eduProfId"/><!--교수목록Id  -->
<html:hidden property="eduMngProfCommonDTO.empId"/> <!-- 성명ID  -->
<html:hidden property="eduMngProfCommonDTO.eduDeptId"/> <!--교육부서Id  -->
<html:hidden property="eduMngProfCommonDTO.filterIsCharge"/> <!--교육부서Id  -->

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
                            <html:text property="eduMngProfCommonDTO.empName" tabindex="10"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div>
                    </div>
	              <!--  교육부서 -->
                    <div class="field">
                        <label><bean:message key="LABEL.eduDept"/></label>
                        <div class="input_box">
                            <html:text property="eduMngProfCommonDTO.eduDeptDesc" tabindex="20"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div>
                    </div>
                  <!--  담당업무 -->
                    <div class="field">
                        <label><bean:message key="LABEL.respWork"/></label>
                        <div class="input_box">
                            <html:text property="eduMngProfCommonDTO.respWork" tabindex="30"/>
                        </div>
                    </div>
	              <!--  담당교수여부 -->
                    <div class="field">
                        <label><bean:message key="LABEL.chargeProf"/></label>
                        <div class="input_box">
                            <html:text property="eduMngProfCommonDTO.filterIsChargeDesc" tabindex="40"/>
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