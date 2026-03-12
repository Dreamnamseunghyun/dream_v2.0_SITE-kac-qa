<%--===========================================================================
점검결과추가 Popup
author  youngjoo38
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ page import="dream.note.dayrpt.action.LovPmiRstListAction"%>
<html>
<head>
<!-- 표준점검항목 검색 -->
<title><bean:message key="LABEL.rsltStatusDesc"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- ########## page 상단 공통 : 모든 페이지 적용 ########## --> 

<script language="javascript">
<!--//

//그리드명
var myGrid;
var deptAc;
var workKindAc,eqLocDescAc;
function loadPage() 
{
	// 점검작업상태 "C"(완료).
	lovPmiRstListForm.elements['lovPmiRstListDTO.filterPmStatus'].value = "C";
	
	var param = JSON.parse(M$("param").value);
	if(typeof param.dept_id != "undefined") lovPmiRstListForm.elements['lovPmiRstListDTO.filterDeptId'].value = param.dept_id;
	if(typeof param.dept_desc != "undefined") lovPmiRstListForm.elements['lovPmiRstListDTO.filterDeptDesc'].value = param.dept_desc;
	if(typeof param.eqloc_id != "undefined") lovPmiRstListForm.elements['lovPmiRstListDTO.filterEqLocId'].value = param.eqloc_id;
	if(typeof param.eqloc_desc != "undefined")	lovPmiRstListForm.elements['lovPmiRstListDTO.filterEqLocDesc'].value = param.eqloc_desc;
	if(typeof param.start_date != "undefined")	lovPmiRstListForm.elements['lovPmiRstListDTO.filterStartDate'].value = param.start_date;
	if(typeof param.end_date != "undefined")	lovPmiRstListForm.elements['lovPmiRstListDTO.filterEndDate'].value = param.end_date;
	if(typeof param.param1 != "undefined")	lovPmiRstListForm.elements['lovPmiRstListDTO.filterParam1'].value = param.param1;
	
	initGrid();
	
    deptAc = new autoC({"lovPmiRstListDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	});
    deptAc.setTable("TADEPT");
    deptAc.setKeyName("lovPmiRstListDTO.filterDeptId");
    deptAc.setAcResultMap({
        "lovPmiRstListDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    workKindAc = new autoC({"lovPmiRstListDTO.filterWorkKindDesc":"description"});
    workKindAc.setAcConditionMap({
    	"is_use":"Y"
    	,"list_type":"WORK_KIND"
  	   });
    workKindAc.setAcDConditionMap({
	  	"param1":"lovPmiRstListDTO.filterParam1"
  	   });
    workKindAc.setTable("TACDSYSD");
    workKindAc.setAcResultMap({
        "lovPmiRstListDTO.filterWorkKindId":"cdsysd_no"
    });
    workKindAc.setKeyName("lovPmiRstListDTO.filterWorkKindId");
    workKindAc.init();
    
    eqLocDescAc = new autoC({"lovPmiRstListDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "lovPmiRstListDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    
//     acSysDesc("lovPmiRstListDTO.filterPmStatusDesc","lovPmiRstListDTO.filterPmStatus","PMSCHED_STATUS");
    
    acSysDesc("lovPmiRstListDTO.filterPmTypeDesc","lovPmiRstListDTO.filterPmTypeId","PMI_TYPE");
    acSysDesc("lovPmiRstListDTO.isEqStop","lovPmiRstListDTO.isEqStop","IS_USE");
    
//     acSysDesc("lovPmiRstListDTO.filterWorkKindDesc","lovPmiRstListDTO.filterWorkKindId","WORK_KIND");
}

/**
 * 그리드 초기화
 */
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableMultiselect(chkFilter());
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowDblClicked",function(rowId, columnId){
		goConfirm();
	});
	
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();
	setHeader(myGrid, "gridbox", "goSearch", "lovPmiRstList"); // grid, grid id
}


/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
	var form = document.lovPmiRstListForm;	
	form.strutsAction.value = '<%=LovPmiRstListAction.LOV_STD_CHECK_POINT_AC_FIND%>';
	var url = contextPath + "/lovPmiRstList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(lovPmiRstListForm),"PMINSID", "Y");
}

function goSelect(){
	goConfirm();
}

/**
 * 확인
 */
function goConfirm()
{	
	setAcValue(myGrid, "PMINSID");
}

function goSelectall()
{
	var url = contextPath + "/lovPmiRstList.do";

	var form = document.lovPmiRstListForm;	
	form.strutsAction.value = '<%=LovPmiRstListAction.LOV_CHECK_POINT_ALL_MERGE%>';

    $.post(url,FormQueryString(lovPmiRstListForm), function(_data){
    	
    	var ifm = getIframeContent();
    	if(typeof ifm.goSearch =="function")ifm.goSearch();
    	
    	closeLayerPopup(this);
    });
    
	//setAcValueAll(myGrid, "PMINSID");
}


/**
 * 검색
 */
function goSearch()
{
    findGridList('Search');
}

function goClose()
{
	closeLayerPopup(this);
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<!-- searchbox 박스 Line -->
<html:form action="/lovPmiRstList" >
	
<html:hidden property="currentPageId"/>
<html:hidden property="keyCode" />
<html:hidden property="chName" />
<html:hidden property="resultCol" />
<html:hidden property="multiSelect"/>
<html:hidden property="codeType" />
<html:hidden property="param" />
<html:hidden property="label" />
<html:hidden property="title" />
<html:hidden property="lovPmiRstListDTO.filterPmTypeId"/>
<html:hidden property="lovPmiRstListDTO.filterDeptId"/>
<html:hidden property="lovPmiRstListDTO.filterPmStatus"/>
<html:hidden property="lovPmiRstListDTO.filterWorkKindId"/>
<html:hidden property="lovPmiRstListDTO.filterParam1"/>
<html:hidden property="lovPmiRstListDTO.filterEqLocId"/>

		<html:hidden property="strutsAction" />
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
					<div class="b_line"></div> 
                    <div class="fb_group1">
                    </div>
				</div>
			</div><!--sheader_box end-->
			<div class="article_box">
				<div class="form_box">
                    <!-- 예방작업번호 -->
					<div class="field">
						<label><bean:message key="LABEL.pmNo"/></label>
						    <div class="input_box">
							<html:text property="lovPmiRstListDTO.filterPmNo" tabindex="10" />
						</div>
					</div>
					<!-- 일자 -->
					<div class="field">
						<label><bean:message key="LABEL.workDate"/></label>
						<div class="calendar_wrap">
							<div class="input_box input_carendar">
								<html:text property="lovPmiRstListDTO.filterStartDate" tabindex="20" />
								<p class="open_calendar"><span>날짜</span></p>
							</div>
							<div class="input_box input_carendar">
								<html:text property="lovPmiRstListDTO.filterEndDate" tabindex="30" />
								<p class="open_calendar"><span>날짜</span></p>
							</div>
						</div>
					</div>
					<!-- 부서 -->
					<div class="field">
						<label><bean:message key="LABEL.dept"/></label>
						<div class="input_box">
							<html:text property="lovPmiRstListDTO.filterDeptDesc" tabindex="40" />
							<p class="open_spop"><a><span>조회</span></a></p>
						</div>
					</div>
					<!-- 작업형태 -->
					<div class="field">
						<label><bean:message key="LABEL.pmType"/></label>
                        <div class="input_box">
    						<html:text property="lovPmiRstListDTO.filterPmTypeDesc" tabindex="50" />
    						<p class="open_spop"><a><span>조회</span></a></p>
   						</div>
					</div>
					<!-- 점검작업상태 
					<div class="field">
						<label><bean:message key="LABEL.pmschedStatus"/></label>
                        <div class="input_box">
    						<html:text property="lovPmiRstListDTO.filterPmStatusDesc" tabindex="60" />
    						<p class="open_spop"><a><span>조회</span></a></p>
   						</div>
					</div>
					-->
					<!-- 작업분류 -->
					<div class="field">
						<label><bean:message key="LABEL.workKind"/></label>
                        <div class="input_box">
    						<html:text property="lovPmiRstListDTO.filterWorkKindDesc" tabindex="70" />
    						<p class="open_spop"><a><span>조회</span></a></p>
   						</div>
					</div>
					<!-- 시설위치  -->
	                <div class="field">
	                    <label><bean:message key="LABEL.location"/></label>
	                    <div class="input_box">
	                        <html:text property="lovPmiRstListDTO.filterEqLocDesc" tabindex="80"/>
	                        <p class="open_spop"><a><span>조회</span></a></p>
	                    </div>
	                </div>
	                <!-- 운용중지작업  -->
	                <div class="field">
	                    <label><bean:message key="LABEL.runStop"/></label>
	                    <div class="input_box">
	                        <html:text property="lovPmiRstListDTO.isEqStop" tabindex="90"/>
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