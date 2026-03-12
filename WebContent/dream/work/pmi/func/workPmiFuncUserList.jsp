<%--===========================================================================
WorkPmiFuncUser List
author  kim21017
version $Id: workPmiFuncUserList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.pmi.func.action.WorkPmiFuncUserListAction" %>
<%@ page import="dream.work.pmi.func.action.WorkPmiFuncUserDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 프로그램 가이드 -->
<title><bean:message key='MENU.PMIFUNCUSER'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
//그리드명
var myGrid;
var fdLocAc;
var empAc;
var eqCtgAc;
function loadPage() 
{
	if(loginUser.eqLocId!='null'){
		workPmiFuncUserListForm.elements['workPmiFuncUserCommonDTO.filterEqlocId'].value = loginUser.eqLocId;
		workPmiFuncUserListForm.elements['workPmiFuncUserCommonDTO.filterEqlocDesc'].value = loginUser.eqLocDesc;
	}
	
    initGrid();
    
    //현장명
    fdLocAc = new autoC({"workPmiFuncUserCommonDTO.filterEqlocDesc":"full_desc"});
    fdLocAc.setTable("TAEQLOC");
    fdLocAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       ,"eqloc_lvl_type":"L"
       });
    fdLocAc.setAcResultMap({
        "workPmiFuncUserCommonDTO.filterEqlocId":"eqloc_id"
    });
    fdLocAc.init();
    
  //설비종류
    eqCtgAc = new autoC({"workPmiFuncUserCommonDTO.filterEqctgDesc":"full_desc"});
    eqCtgAc.setTable("TAEQCTG");
    eqCtgAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       });
    eqCtgAc.setAcDConditionMap({
        "p_eqloc_id" : "workPmiFuncUserCommonDTO.filterEqlocId"
    });
    eqCtgAc.setAcResultMap({
        "workPmiFuncUserCommonDTO.filterEqctgId":"eqctg_id"
    });
    eqCtgAc.init();
  
    //담당자
    empAc = new autoC({"workPmiFuncUserCommonDTO.filterEmpName":"emp_name"});
    empAc.setTable("TAEMP");
    empAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       ,"is_join":"Y"
       });
    empAc.setAcResultMap({
        "workPmiFuncUserCommonDTO.filterEmpId":"emp_id"
    });
    empAc.init();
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
		workPmiFuncUserListForm.elements['workPmiFuncUserCommonDTO.pmifuncuserId'].value = "";
		return sortColumn("workPmiFuncUserList", this, workPmiFuncUserListForm, "PMIFUNCUSERID", ind, direction);
	});
   myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/workPmiFuncUserList.do";
    workPmiFuncUserListForm.elements['strutsAction'].value = '<%=WorkPmiFuncUserListAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workPmiFuncUserListForm), "PMIFUNCUSERID","Y");

}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_pmifuncuserId)
{
	workPmiFuncUserListForm.elements['workPmiFuncUserCommonDTO.pmifuncuserId'].value = _pmifuncuserId;
	findGridList('ReloadRow');
	workPmiFuncUserListForm.elements['workPmiFuncUserCommonDTO.pmifuncuserId'].value = "";
}

function goSearch()
{
	if(checkValidation()) return;
	
	workPmiFuncUserListForm.elements['workPmiFuncUserCommonDTO.pmifuncuserId'].value = "";	// 검색시 Tab 이동Key Clear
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
	workPmiFuncUserListForm.elements['workPmiFuncUserCommonDTO.pmifuncuserId'].value =  getValueById(myGrid, selectedId,'pmifuncuserId');  
	goCommonTabPage(workPmiFuncUserListForm, <%= WorkPmiFuncUserDetailAction.DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('workPmiFuncUserDetail');
}

/**
 * 생성
 */
function goCreate()
{
    createValidationCheck(myGrid, "workPmiFuncUserDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	workPmiFuncUserListForm.elements['workPmiFuncUserCommonDTO.pmifuncuserId'].value = "";
    goCommonTabPage(workPmiFuncUserListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'PMIFUNCUSERID'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

    workPmiFuncUserListForm.strutsAction.value = '<%=WorkPmiFuncUserListAction.LIST_DELETE%>';
    var url = contextPath + "/workPmiFuncUserList.do";
    
    $.post(url,FormQueryString(workPmiFuncUserListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('workPmiFuncUserDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

/**
 * Excel Export
 */
function goExcel()
{
	workPmiFuncUserListForm.elements['workPmiFuncUserCommonDTO.pmifuncuserId'].value = "";
	excelServerAction("workPmiFuncUserList", workPmiFuncUserListForm );  
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workPmiFuncUserList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workPmiFuncUserCommonDTO.pmifuncuserId"/><!-- Key -->
<html:hidden property="workPmiFuncUserCommonDTO.filterEqlocId"/>
<html:hidden property="workPmiFuncUserCommonDTO.filterEqctgId"/>
<html:hidden property="workPmiFuncUserCommonDTO.filterEmpId"/>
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
				<!-- 현장명 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.mngFieldDesc"/></label>
					<div class="input_box">
						<html:text property="workPmiFuncUserCommonDTO.filterEqlocDesc" tabindex="10"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 설비종류 -->
				<div class="field">
					<label><bean:message key="LABEL.eqctgType"/></label>
					<div class="input_box">
						<html:text property="workPmiFuncUserCommonDTO.filterEqctgDesc" tabindex="20"/>
						<p class="open_spop">
							<a>
							 <span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 담당자 -->
				<div class="field">
					<label><bean:message key="LABEL.manager"/></label>
					<div class="input_box">
						<html:text property="workPmiFuncUserCommonDTO.filterEmpName" tabindex="30" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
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