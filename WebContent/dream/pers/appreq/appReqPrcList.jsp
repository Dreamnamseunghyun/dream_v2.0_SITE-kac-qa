<%--===========================================================================
결제요청내역 목록
author  kim21017
version $Id: appReqPrcList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.pers.appreq.action.AppReqPrcListAction" %>
<%@ page import="dream.pers.appreq.action.AppReqPrcDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 제목-->
<title><bean:message key="MENU.APPRSLTPRCLIST"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;
var apprByAc;
var deptAc;
var eqLocDescAc;

function loadPage() 
{
	appReqPrcListForm.elements['appReqPrcCommonDTO.filterStartDate'].value = getYear()+"-"+"01-01";
	appReqPrcListForm.elements['appReqPrcCommonDTO.filterEndDate'].value   = getToday();
	
	//부서
	appReqPrcListForm.elements['appReqPrcCommonDTO.filterDeptId'].value    = loginUser.deptId;
	appReqPrcListForm.elements['appReqPrcCommonDTO.filterDeptDesc'].value  = loginUser.deptDesc;
    
    if(loginUser.eqLocId!='null'){
    	appReqPrcListForm.elements['appReqPrcCommonDTO.filterEqLocId'].value = loginUser.eqLocId;
    	appReqPrcListForm.elements['appReqPrcCommonDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
    }
	
    initGrid();
    
    /**요청자  */
    apprByAc = new autoC({"appReqPrcCommonDTO.filterApprReqByDesc":"emp_name"});
    apprByAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    apprByAc.setTable("TAEMP");
    apprByAc.setAcResultMap({
        "appReqPrcCommonDTO.filterApprReqBy":"emp_id"
    });
    apprByAc.init();
    
    /** 부서명  */
    deptAc = new autoC({"appReqPrcCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "appReqPrcCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    //설비위치
    eqLocDescAc = new autoC({"appReqPrcCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "appReqPrcCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    acSysDesc("appReqPrcCommonDTO.filterApprTypeDesc","appReqPrcCommonDTO.filterApprType","APPR_TYPE");
    acSysDesc("appReqPrcCommonDTO.filterApprStatusDesc","appReqPrcCommonDTO.filterApprStatus","APPR_STATUS");
}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,20);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goOpen();
	});

	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();
	
	// setHeader(myGrid, "gridbox", "goSearch"); // grid, grid id
	setHeader(myGrid, "gridbox", "afterSetGridHeader"); // grid, grid id
	}

	function afterSetGridHeader()
	{
		enableAllColumnSorting();
		goSearch();
	}

	function enableAllColumnSorting()
	{
		var colSorting = [];
		for(var i = 0; i < myGrid.getColumnsNum(); i++)
		{
			colSorting.push("str");
		}

		myGrid.setColSorting(colSorting.join(","));
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/appReqPrcList.do";
    appReqPrcListForm.elements['strutsAction'].value = '<%=AppReqPrcListAction.APP_REQ_PRC_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(appReqPrcListForm), "APPRLISTID","Y");

}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	appReqPrcListForm.elements['appReqPrcCommonDTO.apprlistId'].value = "";	// 검색시 Tab 이동Key Clear
    findGridList('Search', '<%=AppReqPrcListAction.APP_REQ_PRC_LIST_FIND%>');   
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
	appReqPrcListForm.elements['appReqPrcCommonDTO.apprlistId'].value = getValueById(myGrid, selectedId,'APPRLISTID');
	
	goCommonTabPage(appReqPrcListForm, <%= AppReqPrcDetailAction.APP_REQ_PRC_DETAIL_INIT %>, pageId);
}

/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('appReqPrcDetail');	
}

/**
 * 문서보기
 */
function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
	
 	if(selectedId == null) return;

 	var pageId = getValueById(myGrid, selectedId,'PARAM1');
 	var strutsAction = getValueById(myGrid, selectedId,'PARAM2');
 	var objectId =  getValueById(myGrid, selectedId,'OBJECTID');
 	
 	var param = strutsAction + "=" + objectId;
 	
 	openQuickTabPage(param, pageId);
}		

/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	appReqPrcListForm.elements['appReqPrcCommonDTO.apprlistId'].value = "";
    excelServerAction("appReqPrcList", appReqPrcListForm );
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/appReqPrcList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="appReqPrcCommonDTO.apprlistId"/>
<html:hidden property="appReqPrcCommonDTO.filterApprType"/>
<html:hidden property="appReqPrcCommonDTO.filterApprStatus"/>
<html:hidden property="appReqPrcCommonDTO.filterApprReqBy"/>
<html:hidden property="appReqPrcCommonDTO.filterDeptId"/>
<html:hidden property="appReqPrcCommonDTO.filterEqLocId"/>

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
				<!-- 제목 -->
				<div class="field">
					<label><bean:message key="LABEL.title"/></label>
					<div class="input_box">
						<html:text property="appReqPrcCommonDTO.title" tabindex="10"/>
					</div>
				</div>
				<!--  요청타입  -->
				<div class="field">
					<label><bean:message key="LABEL.apprusrAction"/></label>
					<div class="input_box">
						<html:text property="appReqPrcCommonDTO.filterApprTypeDesc" tabindex="20"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 일자 -->
				<div class="field">
					<label><bean:message key="LABEL.date"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="appReqPrcCommonDTO.filterStartDate" tabindex="30" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="appReqPrcCommonDTO.filterEndDate" tabindex="40" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!--  요청상태  -->
				<div class="field">
					<label><bean:message key="LABEL.apprStatus"/></label>
					<div class="input_box">
						<html:text property="appReqPrcCommonDTO.filterApprStatusDesc" tabindex="50"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 내용 -->
				<div class="field">
					<label><bean:message key="LABEL.contents"/></label>
					<div class="input_box">
						<html:text property="appReqPrcCommonDTO.remark" tabindex="60"/>
					</div>
				</div>
				<!-- 결재번호 -->
				<div class="field">
					<label><bean:message key="LABEL.apprNo"/></label>
					<div class="input_box">
						<html:text property="appReqPrcCommonDTO.filterApprNo" tabindex="80"/>
					</div>
				</div>
                <!-- 결재요청번호 -->
                <div class="field">
                    <label><bean:message key="LABEL.appReqNo"/></label>
                    <div class="input_box">
                        <html:text property="appReqPrcCommonDTO.filterAppReqNo" tabindex="80"/>
                    </div>
                </div>
				<!--  요청자  -->
				<div class="field">
					<label><bean:message key="LABEL.regiDate"/></label>
					<div class="input_box">
						<html:text property="appReqPrcCommonDTO.filterApprReqByDesc" tabindex="70"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!--  부서명  -->
				<div class="field">
					<label><bean:message key="LABEL.deptDesc"/></label>
					<div class="input_box">
						<html:text property="appReqPrcCommonDTO.filterDeptDesc" tabindex="90"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!--  현장명  -->
				<div class="field">
					<label><bean:message key="LABEL.mngFieldDesc"/></label>
					<div class="input_box">
						<html:text property="appReqPrcCommonDTO.filterEqLocDesc" tabindex="100"/>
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
		<div class="article_box" >
			<div class="grid_area">
				<div id="gridbox" style="height:270px; background-color:white;"></div>		
			</div>			
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>

