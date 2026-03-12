<%--===========================================================================
사용자 - 목록
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="common.tree.action.TreeAction" %>
<%@ page import="dream.mgr.user.action.MaUserListAction" %>
<%@ page import="dream.mgr.user.action.MaUserDetailAction" %>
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
<!-- 사용자 -->
<title><bean:message key='MENU.USER'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;

/** 자동완성 변수 */
var usrGrpAc;
var eqTypeAc;
var mainMngAc;
function loadPage() 
{
	maUserListForm.elements['maUserCommonDTO.filterDeptId'].value   = loginUser.filterDeptId;
	maUserListForm.elements['maUserCommonDTO.filterDeptDesc'].value = loginUser.filterDeptDesc;
	
	initGrid();
	usrGrpAc = new autoC({"maUserCommonDTO.filterUsrGrpName":"group_name"});
	usrGrpAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
  	   });
	usrGrpAc.setTable("TAUSRGRP");
	usrGrpAc.setAcResultMap({
        "maUserCommonDTO.filterUsrGrpId":"usrgrp_id"
    });
	usrGrpAc.init();
	
	deptAc = new autoC({"maUserCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "maUserCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    eqTypeAc = new autoC({"maUserCommonDTO.filterEqCtgTypeDesc":"description"});
    eqTypeAc.setAcConditionMap({
        	"list_type":"EQCTG_TYPE",
        	"is_use":"Y"
  	   });
    eqTypeAc.setTable("TACDSYSD");
    eqTypeAc.setAcResultMap({
        "maUserCommonDTO.filterEqCtgTypeId":"cdsysd_no"
    });
    eqTypeAc.init();
    
    mainMngAc = new autoC({"maUserCommonDTO.filterUserName":"emp_name"});
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.init();
    
 	// 기술등급
    acSysDesc("maUserCommonDTO.filterFacilGradeDesc","maUserCommonDTO.filterFacilGradeId","FACIL_GRADE", true);
 	// 성능검사 책임자
    acSysDesc("maUserCommonDTO.filterIsFunc","maUserCommonDTO.filterIsFunc","IS_USE");
 	// 유지보수일지 검토책임자
    acSysDesc("maUserCommonDTO.filterIsWoRpt","maUserCommonDTO.filterIsWoRpt","IS_USE");
 	// 성능점검일지 검토책임자
    acSysDesc("maUserCommonDTO.filterIsFnInsRpt","maUserCommonDTO.filterIsFnInsRpt","IS_USE");

}
//onRowSelect  onRowSelect

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
//     myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
        maUserListForm.elements['maUserCommonDTO.userId'].value = "";
        return sortColumn("maUserList", this, maUserListForm, "userId", ind, direction);
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/maUserList.do";
    maUserListForm.elements['strutsAction'].value = '<%=MaUserListAction.USER_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maUserListForm), "USERID", "Y");

}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	maUserListForm.elements['maUserCommonDTO.userId'].value = "";	// 검색시 Tab 이동Key Clear
    findGridList('Search', '<%=MaUserListAction.USER_LIST_FIND%>');   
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
   	maUserListForm.elements['maUserCommonDTO.compNo'].value = getValueById(myGrid, selectedId, 'compNo');
    maUserListForm.elements['maUserCommonDTO.userId'].value = getValueById(myGrid, selectedId, 'userId');

    goCommonTabPage(maUserListForm, <%=MaUserDetailAction.USER_DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_userId)
{
	maUserListForm.elements['maUserCommonDTO.userId'].value = _userId;
	findGridList('ReloadRow');
	maUserListForm.elements['maUserCommonDTO.userId'].value = "";
}
/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('maUserDetail');
}

/**
 * 생성
 */
function goCreate()
{
    createValidationCheck(myGrid, "maUserDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
    maUserListForm.elements['maUserCommonDTO.userId'].value = "";
    goCommonTabPage(maUserListForm, '', pageId);
}

/**
 * Excel Export
 */
function goExcel()
{
    maUserListForm.elements['maUserCommonDTO.userId'].value = "";
    excelServerAction("maUserList",maUserListForm);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'userId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

    maUserListForm.strutsAction.value = '<%=MaUserListAction.USER_LIST_DELETE%>';
    var url = contextPath + "/maUserList.do";
    
    $.post(url,FormQueryString(maUserListForm)+delArray , function(_data){
        afterDelete();
    }); 
}

function afterDelete()
{
    goClose('maUserDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maUserList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maUserCommonDTO.compNo"/><!-- Key -->
<html:hidden property="maUserCommonDTO.userId"/><!-- Key -->
<html:hidden property="maUserCommonDTO.filterUsrGrpId"/>
<html:hidden property="maUserCommonDTO.filterDeptId"/>
<html:hidden property="maUserCommonDTO.filterEqCtgTypeId"/>
<html:hidden property="maUserCommonDTO.filterFacilGradeId"/>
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
                <div class="field">
	                <label><bean:message key="LABEL.userGroup"/></label>
		               <div class="input_box"">
		                    <html:text property="maUserCommonDTO.filterUsrGrpName" tabindex="10"/>
		                    <p class="open_spop"><a><span>조회</span></a></p>
		               </div>
                   </div> 
	               <div class="field">
		               <label><bean:message key="LABEL.userName1"/></label>
	               	   <div class="input_box">
	               	   		<html:text property="maUserCommonDTO.filterUserName" tabindex="20"/>
	               	   </div>
               	   </div>
	               <div class="field">
		               <label><bean:message key="LABEL.dept"/></label>
                       <div class="input_box"">
                            <html:text property="maUserCommonDTO.filterDeptDesc" tabindex="30"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                       </div>
               	   </div> 
                   <div class="field">
                       <label><bean:message key="LABEL.userId"/></label>
                       <div class="input_box">
                            <html:text property="maUserCommonDTO.filterUserNo" tabindex="40"/>
                       </div>
                   </div>
					<!-- 관리 설비유형  -->
					<div class="field">
						<label><bean:message key="LABEL.mngEqCtgType"/></label>
						<div class="input_box">
							<html:text property="maUserCommonDTO.filterEqCtgTypeDesc" tabindex="40"/>
							<p class="open_spop"><a><span>조회</span></a></p>
						</div>
					</div>
					<!-- 성능확인점검 책임자  -->
					<div class="field">
						<label><bean:message key="LABEL.funcInsManager"/></label>
						<div class="input_box">
							<html:text property="maUserCommonDTO.filterIsFunc" tabindex="40"/>
							<p class="open_spop"><a><span>조회</span></a></p>
						</div>
					</div>
					<!-- 유지보수일지 검토책임자  -->
					<div class="field">
						<label><bean:message key="LABEL.woRptManager"/></label>
						<div class="input_box">
							<html:text property="maUserCommonDTO.filterIsWoRpt" tabindex="40"/>
							<p class="open_spop"><a><span>조회</span></a></p>
						</div>
					</div>
					<!-- 성능점검일지 검토책임자  -->
					<div class="field">
						<label><bean:message key="LABEL.fnInsRptManager"/></label>
						<div class="input_box">
							<html:text property="maUserCommonDTO.filterIsFnInsRpt" tabindex="40"/>
							<p class="open_spop"><a><span>조회</span></a></p>
						</div>
					</div>
					<!-- 기술등급  -->
					<div class="field">
						<label><bean:message key="LABEL.facilGrade"/></label>
						<div class="input_box">
							<html:text property="maUserCommonDTO.filterFacilGradeDesc" tabindex="40"/>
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