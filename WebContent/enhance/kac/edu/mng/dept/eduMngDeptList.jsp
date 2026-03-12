<%--===========================================================================
교육조직관리
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.dept.action.EduMngDeptListAction"%> 
<%@ page import="enhance.kac.edu.mng.dept.action.EduMngDeptDetailAction"%>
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
<!-- 교육조직관리  -->
<title><bean:message key="MENU.EDUOGMNG"/></title>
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
    eduMngDeptListForm.elements['eduMngDeptCommonDTO.isUse'].value = "Y";
  
    
    //조직명
    pDeptAc = new autoC({"eduMngDeptCommonDTO.filterDescription":"description"});
    pDeptAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    pDeptAc.setTable("TAEDUDEPT");
    pDeptAc.setAcResultMap({
        "eduMngDeptCommonDTO.filterEduDeptId":"eduDeptId"
    });
    pDeptAc.init();
    
    //상위부서
    pDeptAc = new autoC({"eduMngDeptCommonDTO.filterPeduDeptDesc":"description"});
    pDeptAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    pDeptAc.setTable("TAEDUDEPT");
    pDeptAc.setAcResultMap({
        "eduMngDeptCommonDTO.filterPeduDeptId":"eduDeptId"
    });
    pDeptAc.init();
    
    
    acSysDesc("eduMngDeptCommonDTO.isUse","eduMngDeptCommonDTO.isUse","IS_USE"); 
}

function initGrid()
{ 
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
        selectedId = rowId;
        selectedInd = columnId;
    });
    myGrid.enableTreeGridLines();
    myGrid.setImageSize(1,1);
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); 
    myGrid.init();
    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/eduMngDeptList.do";

    eduMngDeptListForm.elements['strutsAction'].value = '<%=EduMngDeptListAction.DEPT_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduMngDeptListForm), "EDUDEPTID","","PEDUDEPTID");
 

}

/**
 * Filter에서 Sheet 검색을 하는 경우이다.
 */
function goSearch()
{
	eduMngDeptListForm.elements['eduMngDeptCommonDTO.eduDeptId'].value = "";     // 검색시 Tab 이동Key Clear
	//findGridList('Search');
	findGridList('SearchTree');   
}


 function afterSearch()
{

    myGrid.expandAll(); //펼치기
    //setTimeout("myGrid.collapseAll();", 100);
}
  

function findGridRow(eduDeptId)
{
	eduMngDeptListForm.elements['eduMngDeptCommonDTO.eduDeptId'].value 	= eduDeptId;
    //findGridList('ReloadRow');
	findGridList('ReloadTreeRow');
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
	
	 
    
    eduMngDeptListForm.elements['eduMngDeptCommonDTO.eduDeptId'].value = getValueById(myGrid, selectedId, 'eduDeptId');
    goCommonTabPage(eduMngDeptListForm, <%=EduMngDeptDetailAction.DEPT_DETAIL_INIT%>, pageId);
    eduMngDeptListForm.elements['eduMngDeptCommonDTO.eduDeptId'].value = '';
    
}

/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('eduMngDeptDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduMngDeptListForm.elements['eduMngDeptCommonDTO.eduDeptId'].value = getValueById(myGrid, selectedId, 'eduDeptId');
    eduMngDeptListForm.elements['strutsAction'].value = '<%=EduMngDeptDetailAction.DEPT_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduMngDeptListForm), "eduMngDeptDetail"); 
} 




/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "eduMngDeptDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduMngDeptListForm.elements['eduMngDeptCommonDTO.eduDeptId'].value = "";
	
    goCommonTabPage(eduMngDeptListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'eduDeptId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    eduMngDeptListForm.strutsAction.value = '<%=EduMngDeptListAction.DEPT_LIST_DELETE%>';
    var url = contextPath + "/eduMngDeptList.do";

    $.post(url,FormQueryString(eduMngDeptListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('eduMngDeptDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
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
<html:form action="/eduMngDeptList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngDeptCommonDTO.eduDeptId"/><!--교육조직관리Id  -->
<html:hidden property="eduMngDeptCommonDTO.filterEduDeptId"/><!--교육조직관리Id  -->
<html:hidden property="eduMngDeptCommonDTO.filterPeduDeptId"/><!--상위조직Id  -->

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
	                 <!--  조직명 -->
                    <div class="field">
                        <label><bean:message key="LABEL.eduDeptDesc"/></label>
                        <div class="input_box">
                            <html:text property="eduMngDeptCommonDTO.filterDescription" tabindex="10"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div>
                    </div>
	              <!--  조직코드 -->
                    <div class="field">
                        <label><bean:message key="LABEL.eduDeptNo"/></label>
                        <div class="input_box">
                            <html:text property="eduMngDeptCommonDTO.filterEduDeptNo" tabindex="20"/>
                        </div>
                    </div>
                  <!--  상위조직 -->
                    <div class="field">
                        <label><bean:message key="LABEL.pEduDept"/></label>
                        <div class="input_box">
                            <html:text property="eduMngDeptCommonDTO.filterPeduDeptDesc" tabindex="30"/>
                             <p class="open_spop"><a><span>조회</span></a></p>
                        </div>
                    </div>
                   <!--  사용여부 -->
                    <div class="field">
                        <label><bean:message key="LABEL.isUse"/></label>
                        <div class="input_box">
                            <html:text property="eduMngDeptCommonDTO.isUse" tabindex="40"/>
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