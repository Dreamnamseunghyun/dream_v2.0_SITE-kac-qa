<%--===========================================================================
 - 목록
author  kim21017
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.req.work.action.ReqWorkListAction" %>
<%@ page import="dream.req.work.action.ReqWorkDetailAction" %>
<%@ page import="common.util.CommonUtil"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%
    User loginUser = (User)request.getSession().getAttribute(request.getSession().getId());
%>
<html>
<head>
<!-- 작업요청 -->
<title><bean:message key='MENU.WOREQLIST'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->

<script language="javascript">
<!--//

var myGrid;

/** 자동완성 변수 */
var woStatusAc;
var equipDescAc;
var eqLocDescAc;
var mainMngAc;
var deptAc;
function loadPage()
{
	reqWorkListForm.elements['reqWorkCommonDTO.filterReqStartDate'].value = getMinusMonth2(new Date(), -1);
    reqWorkListForm.elements['reqWorkCommonDTO.filterReqEndDate'].value   = getToday();

    initGrid();

    /** 진행상태  */
    acSysDesc("reqWorkCommonDTO.filterWoReqStatusDesc","reqWorkCommonDTO.filterWoReqStatusId","WORES_STATUS");
    /** 우선순위  */
    acSysDesc("reqWorkCommonDTO.filterReqPriorityDesc","reqWorkCommonDTO.filterReqPriorityId","REQ_PRIORITY");
    
    /*설비  */
    equipDescAc = new autoC({"reqWorkCommonDTO.filterEquipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.init();

    /*설비위치 */
    eqLocDescAc = new autoC({"reqWorkCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "reqWorkCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();

    /** 요청자  */
    mainMngAc = new autoC({"reqWorkCommonDTO.filterReqEmpDesc":"emp_name"});
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "reqWorkCommonDTO.filterReqEmpId":"emp_id"
    });
    mainMngAc.init();

    /** 요청부서  */
    deptAc = new autoC({"reqWorkCommonDTO.filterReqDeptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "reqWorkCommonDTO.filterReqDeptId":"dept_id"
    });
    deptAc.init();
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
    var url = contextPath + "/reqWorkList.do";

    reqWorkListForm.elements['strutsAction'].value = '<%=ReqWorkListAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(reqWorkListForm), "woReqId","Y");

}

/**
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_woReqId)
{
	reqWorkListForm.elements['reqWorkCommonDTO.woReqId'].value = _woReqId;
	findGridList('ReloadRow');
	reqWorkListForm.elements['reqWorkCommonDTO.woReqId'].value = "";
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	reqWorkListForm.elements['reqWorkCommonDTO.woReqId'].value = "";	// 검색시 Tab 이동Key Clear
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
	var form = document.reqWorkListForm;

	form.elements['reqWorkCommonDTO.woReqId'].value = getValueById(myGrid, selectedId, 'WOREQID');
	goCommonTabPage(form, <%= ReqWorkDetailAction.DETAIL_INIT %>, pageId);
}

/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('reqWorkDetail');
}

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "reqWorkDetail" , "goCreateAction");
}


function goCreateAction(pageId)
{
	reqWorkListForm.elements['reqWorkCommonDTO.woReqId'].value = "";
	goCommonTabPage(reqWorkListForm, '', pageId);
}

/**
 * Excel Export
 */
function goExcel()
{
	//excelAction(myGrid);
    reqWorkListForm.elements['reqWorkCommonDTO.woReqId'].value = "";
    excelServerAction("reqWorkList", reqWorkListForm );
}

/**
 * 삭제
 */
function goDelete(){
	var chkedRowsId = getCheckedRows(myGrid, 'ISDELCHECK');
	for(var i = 0 ;i < chkedRowsId.length; i++)
	{
		if(getValueById(myGrid, chkedRowsId[i], "woReqStatus") != "WRT")
		{
			alertMessage1('<bean:message key="MESSAGE.MSG0153"/>');
			return;
		}
	}
	
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'WOREQID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	//체크한 상태값 찾아서 확인 후 삭제 방지

	reqWorkListForm.strutsAction.value = '<%=ReqWorkListAction.LIST_DELETE%>';
	var url = contextPath + "/reqWorkList.do";
	$.post(url,FormQueryString(reqWorkListForm)+delArray , function(_data){
    	afterDelete();
    });
}

function afterDelete(){
	goClose('reqWorkDetail');
 	//goSearch();
 	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
 }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/reqWorkList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="reqWorkCommonDTO.woReqId"/><!-- Key -->
<html:hidden property="reqWorkCommonDTO.filterWoReqStatusId"/>
<html:hidden property="reqWorkCommonDTO.filterEquipId"/>
<html:hidden property="reqWorkCommonDTO.filterEqLocId"/>
<html:hidden property="reqWorkCommonDTO.filterReqEmpId"/>
<html:hidden property="reqWorkCommonDTO.filterReqDeptId"/>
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
				<!-- 요청일자 -->
				<div class="field">
					<label><bean:message key="LABEL.appReqDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="reqWorkCommonDTO.filterReqStartDate" tabindex="10" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="reqWorkCommonDTO.filterReqEndDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 진행상태  -->
				<div class="field">
					<label><bean:message key="LABEL.proStatus"/></label>
					<div class="input_box">
						<html:text property="reqWorkCommonDTO.filterWoReqStatusDesc" tabindex="30"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 제목 -->
				<div class="field">
					<label><bean:message key="LABEL.title"/></label>
					<div class="input_box">
						<html:text property="reqWorkCommonDTO.filterWoReqDesc" tabindex="40"/>
					</div>
				</div>
				<!-- 요청내용 -->
				<div class="field">
					<label><bean:message key="LABEL.request"/></label>
					<div class="input_box">
						<html:text property="reqWorkCommonDTO.filterRequest" tabindex="50"/>
					</div>
				</div>
				<!--설비 -->
				<div class="field">
					<label><bean:message key="LABEL.equipDesc"/></label>
					<div class="input_box">
						<html:text property="reqWorkCommonDTO.filterEquipDesc" tabindex="60"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 위치 -->
				<div class="field">
					<label><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="reqWorkCommonDTO.filterEqLocDesc" tabindex="70"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 요청부서 -->
				<div class="field">
					<label><bean:message key="LABEL.woReqDept"/></label>
					<div class="input_box">
						<html:text property="reqWorkCommonDTO.filterReqDeptDesc" tabindex="80"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 요청자 -->
				<div class="field">
					<label><bean:message key="LABEL.appReqBy"/></label>
					<div class="input_box">
						<html:text property="reqWorkCommonDTO.filterReqEmpDesc" tabindex="90"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 우선순위 -->
				<div class="field">
					<label><bean:message key="LABEL.reqPriority"/></label>
					<div class="input_box">
						<html:text property="reqWorkCommonDTO.filterReqPriorityDesc" tabindex="100"/>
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