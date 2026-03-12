<%--===========================================================================
자재검색 AC LOV Popup
author  kim21017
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
<%@ page import="dream.part.list.action.LovPartsListAction"%>
<html>
<head>
<!-- 부품검색 -->
<title><bean:message key="LABEL.partSearch"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- ########## page 상단 공통 : 모든 페이지 적용 ########## --> 

<script language="javascript">
<!--//

//그리드명
var myGrid;

/** 자동완성 변수 */
var partNameAc;
var deptAc;

function loadPage() 
{
	initGrid();
}

/**
 * 그리드 초기화
 */
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowDblClicked",function(rowId, columnId){
		goConfirm();
	});
	 myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
		 lovPartsListForm.elements['lovPartsListDTO.partNo'].value = "";
	        return sortColumn("partsValLov", this, lovPartsListForm, "PARTNO)", ind, direction);
	 });
	
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();
	setHeader(myGrid, "gridbox", "goSearch", "partsValLov"); // grid, grid id
	
	partNameAc = new autoC({"lovPartsListDTO.partDesc":"partDesc"});
	partNameAc.setAcConditionMap({
	   "part_categ":"SPPT",
	   "comp_no":loginUser.compNo
	   });
	partNameAc.setTable("TAPARTS");
	partNameAc.init();
	
	deptAc = new autoC({"lovPartsListDTO.deptDesc":"description"});
	deptAc.setAcConditionMap({
		"comp_no":loginUser.compNo
	   });
	deptAc.setTable("TADEPT");
	deptAc.setAcResultMap({
	    "lovPartsListDTO.deptId":"dept_id"
	});
	deptAc.init();

    //자재그룹 자동완성
    acSysDesc("lovPartsListDTO.filterPartGroupDesc","lovPartsListDTO.filterPartGroup","PART_GROUP");
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
	lovPartsListForm.elements['strutsAction'].value = '<%=LovPartsListAction.LOV_PARTS_AC_FIND%>';
	var url = contextPath + "/partsValLov.do";

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(lovPartsListForm), "PART_ID","Y");
}

function goSelect(){
	goConfirm();
}

/**
 * 확인
 */
function goConfirm()
{	
	setAcValue(myGrid, "PART_ID");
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
	<html:form action="/partsValLov" >
		<html:hidden property="currentPageId"/>
		<html:hidden property="keyCode" /><html:hidden property="chName" />
		<html:hidden property="resultCol" /><html:hidden property="multiSelect"/>
		<html:hidden property="codeType" />
		<html:hidden property="param" />
		<html:hidden property="label" />
		<html:hidden property="title" />
		<html:hidden property="lovPartsListDTO.deptId" />
		<html:hidden property="lovPartsListDTO.filterPartGroup" />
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
				</div>
			</div><!--sheader_box end-->
			<div class="article_box">
				<div class="form_box">
					<div class="field">
						<!-- 부품명/규격 -->
						<label><bean:message key="LABEL.partNameSize"/></label>
						<div class="input_box">
							<input type='text' name="lovPartsListDTO.partDesc" tabindex="10"/>
						</div>
					</div>
					<div class="field">
						<!-- 부품코드 -->
						<label><bean:message key="LABEL.partCode"/></label>
						<div class="input_box">
							<input type='text' name="lovPartsListDTO.partNo" tabindex="20"/>
						</div>
					</div>
					<!-- 부서 -->
					<div class="field">
						<label><bean:message key="LABEL.dept"/></label>
						<div class="input_box">
							<html:text property="lovPartsListDTO.deptDesc" tabindex="30" />
							<p class="open_spop"><a><span>조회</span></a></p>
						</div>
					</div>
					<div class="field">
                       <label><bean:message key="LABEL.model"/></label>
                       <div class="input_box">
                            <html:text property="lovPartsListDTO.filterModel" tabindex="40"/>
                       </div>
                   </div>
                   <div class="field">
                       <label><bean:message key="LABEL.maker"/></label>
                       <div class="input_box">
                            <html:text property="lovPartsListDTO.filterMaker" tabindex="50"/>
                       </div>
                   </div>
                    <div class="field">
                        <label><bean:message key="LABEL.partGroup"/></label>
                        <div class="input_box">
                           <html:text property="lovPartsListDTO.filterPartGroupDesc" tabindex="60" />
                            <p class="open_spop">
                                <a>
                                    <span>조회</span>
                                </a>
                            </p>
                      </div>
                   </div>
                   <div class="field">
                       <label><bean:message key="LABEL.vendorPtCode"/></label>
                       <div class="input_box">
                            <html:text property="lovPartsListDTO.filterVendorPtCode" tabindex="70"/>
                       </div>
                   </div>
                   <div class="field">
						<label><bean:message key="LABEL.remark"/></label>
						<div class="input_box">
							<input type='text' name="lovPartsListDTO.filterRemark" tabindex="80"/>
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