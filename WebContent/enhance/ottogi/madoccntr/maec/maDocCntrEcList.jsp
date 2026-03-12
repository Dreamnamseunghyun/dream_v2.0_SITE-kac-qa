<%--===========================================================================
동종기계정보
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.ottogi.madoccntr.maec.action.MaDocCntrEcListAction" %>
<%@ page import="enhance.ottogi.madoccntr.maec.action.MaDocCntrEcDetailAction" %>
<%@ page import="common.bean.User"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%
    User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>

<html>
<head>
<!-- 동종기계정보 -->
<title><bean:message key="MENU.DOCCNTR_EC"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;
var eqCtgTypeAc;
var deptAc;
var mainMngAc;
function loadPage() 
{    
    //maDocCntrEcListForm.elements['maDocCntrEcCommonDTO.filterFromDate'].value  = getMinusMonth2(new Date(), -6);
    //maDocCntrEcListForm.elements['maDocCntrEcCommonDTO.filterToDate'].value    = getToday();
       
    
	initGrid();
	
	eqCtgTypeAc = new autoC({"maDocCntrEcCommonDTO.filterEqCtgDesc":"description"});
    eqCtgTypeAc.setAcDisplay("DESCRIPTION");
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "maDocCntrEcCommonDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();
    
    deptAc = new autoC({"maDocCntrEcCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "maDocCntrEcCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    mainMngAc = new autoC({"maDocCntrEcCommonDTO.filterUserName":"emp_name"});
    mainMngAc.setAcDisplay("EMP_NAME");
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "maDocCntrEcCommonDTO.filterUserId":"emp_id"
    });
    mainMngAc.init();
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
    var url = contextPath + "/maDocCntrEcList.do";

    maDocCntrEcListForm.elements['strutsAction'].value = '<%=MaDocCntrEcListAction.DOCCNTR_EC_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maDocCntrEcListForm), "DOCCNTRID");

}

/**
 * Filter에서 Sheet 검색을 하는 경우이다.
 */
function goSearch()
{
	maDocCntrEcListForm.elements['maDocCntrEcCommonDTO.docCntrId'].value = "";    // 검색시 Tab 이동Key Clear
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
	maDocCntrEcListForm.elements['maDocCntrEcCommonDTO.compNo'].value = getValueById(myGrid, selectedId, 'compNo');
    maDocCntrEcListForm.elements['maDocCntrEcCommonDTO.docCntrId'].value = getValueById(myGrid, selectedId, 'docCntrId');

    goCommonTabPage(maDocCntrEcListForm, <%=MaDocCntrEcDetailAction.DOCCNTR_EC_DETAIL_INIT%>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_docCntrId)
{
	maDocCntrEcListForm.elements['maDocCntrEcCommonDTO.docCntrId'].value = _docCntrId;
	findGridList('ReloadRow');
	maDocCntrEcListForm.elements['maDocCntrEcCommonDTO.docCntrId'].value = "";
}
/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('maDocCntrEcDetail');
}

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "maDocCntrEcDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	maDocCntrEcListForm.elements['maDocCntrEcCommonDTO.docCntrId'].value = "";
    goCommonTabPage(maDocCntrEcListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'docCntrId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    maDocCntrEcListForm.strutsAction.value = '<%=MaDocCntrEcListAction.DOCCNTR_EC_LIST_DELETE%>';
    var url = contextPath + "/maDocCntrEcList.do";

    $.post(url,FormQueryString(maDocCntrEcListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('maDocCntrEcDetail');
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
<html:form action="/maDocCntrEcList">
<html:hidden property="strutsAction"/>
<html:hidden property="maDocCntrEcCommonDTO.compNo"/><!-- Key -->
<html:hidden property="maDocCntrEcCommonDTO.docCntrId"/><!-- Key -->
<html:hidden property="maDocCntrEcCommonDTO.filterEqCtgId"/>
<html:hidden property="maDocCntrEcCommonDTO.filterDeptId"/>
<html:hidden property="maDocCntrEcCommonDTO.filterUserId"/>

<html:hidden property="maDocCntrEcCommonDTO.docCntrType"/>
<html:hidden property="maDocCntrEcCommonDTO.objectType"/>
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
				    <label><bean:message key="LABEL.docCntrDesc"/></label>
				    <div class="input_box">
				         <html:text property="maDocCntrEcCommonDTO.filterDescription" tabindex="10"/>
				    </div>
				</div>
		        <div class="field">
		            <label><bean:message key="LABEL.regDate"/></label>
		            <div class="calendar_wrap">
			            <div class="input_box input_carendar">
			                <html:text property="maDocCntrEcCommonDTO.filterFromDate" tabindex="20" />
			                <p class="open_calendar"><span>날짜</span></p>
			            </div>
			            <div class="input_box input_carendar">
			                <html:text property="maDocCntrEcCommonDTO.filterToDate" tabindex="30" />
			                <p class="open_calendar"><span>날짜</span></p>
			            </div>
			        </div>
		        </div> 
		        <div class="field">
		            <label><bean:message key="LABEL.docCntrNo"/></label>
		            <div class="input_box">
		                 <html:text property="maDocCntrEcCommonDTO.filterDocCntrNo" tabindex="40"/>
		            </div>
		        </div>  
				<div class="field">
				    <label><bean:message key="LABEL.eqCtg2"/></label>
				    <div class="input_box">
				           <html:text property="maDocCntrEcCommonDTO.filterEqCtgDesc" tabindex="20" 
				               onkeydown="validationKeyDown('maDocCntrEcCommonDTO.filterEqCtgDesc', 'maDocCntrEcCommonDTO.filterEqCtgId');"/>
				           <p class="open_spop"><a href="javascript:lovEqCtg('maDocCntrEcCommonDTO.filterEqCtgId', 'maDocCntrEcCommonDTO.filterEqCtgDesc');"><span>조회</span></a></p>
				    </div>
				</div>                
				<div class="field">
				    <label><bean:message key="LABEL.manageDept"/></label>
				    <div class="input_box">
				        <html:text property="maDocCntrEcCommonDTO.filterDeptDesc" tabindex="60"
				            onkeydown="validationKeyDown('maDocCntrEcCommonDTO.filterDeptDesc', 'maDocCntrEcCommonDTO.filterDeptId');"/>
				        <p class="open_spop"><a href="javascript:lovDept('maDocCntrEcCommonDTO.filterDeptId', '', 'maDocCntrEcCommonDTO.filterDeptDesc');"><span>조회</span></a></p>
				    </div>
				</div>
				<div class="field">
				    <label><bean:message key="LABEL.regId"/></label>
				    <div class="input_box">
				        <html:text property="maDocCntrEcCommonDTO.filterUserName" tabindex="70"
				            onkeydown="validationKeyDown('maDocCntrEcCommonDTO.filterUserName', 'maDocCntrEcCommonDTO.filterUserId');"/>
				        <p class="open_spop"><a href="javascript:lovEmp('maDocCntrEcCommonDTO.filterUserId', '', 'maDocCntrEcCommonDTO.filterUserName');"><span>조회</span></a></p>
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