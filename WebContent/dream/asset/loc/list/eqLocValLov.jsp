<%--===========================================================================
설비위치 Popup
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
<%@ page import="dream.asset.loc.list.action.LovEqLocListAction"%>
<html>
<head>
<!-- 위치분류 -->
<title><bean:message key="MENU.EQLOC"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- ########## page 상단 공통 : 모든 페이지 적용 ########## --> 

<script language="javascript">
<!--//

//그리드명
var myGrid;
var conditionFilterMap = {
			 "eqloc_lvl_type":"lovEqLocListDTO.eqLocLvlType"
			,"eqLocLvlTypeDesc":"lovEqLocListDTO.eqLocLvlTypeDesc"
	};

function loadPage() 
{
	convertCondition();
	
	setFunction();
	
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
	myGrid.enableTreeGridLines();
	myGrid.setImageSize(1,1);

	myGrid.enableMultiselect(chkFilter());
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();
	setHeader(myGrid, "gridbox", "goSearch"); // grid, grid id
}

function setFunction()
{
	acSysDesc("lovEqLocListDTO.eqLocLvlTypeDesc", "lovEqLocListDTO.eqLocLvlType", "EQLOC_LVL_TYPE");
}




function openNode(_grid, _id)
{	
	_grid.openItem(_id);
	if(_grid.getParentId(_id) != "0") openNode(_grid, _grid.getParentId(_id));
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
	var form = document.lovEqLocListForm;	
	form.strutsAction.value = '<%=LovEqLocListAction.LOV_EQLOC_AC_FIND%>';
	var url = contextPath + "/eqLocValLov.do";
	
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(form), "eqloc_id", "", "pEqlocId");
	

}

function afterSearch()
{
	myGrid.collapseAll();
}
	
function goSelect(){
	goConfirm();
}

/**
 * 확인
 */
function goConfirm()
{	
	setAcValue(myGrid, "eqloc_id");
}

/**
 * 검색
 */
function goSearch()
{
	findGridList("SearchTree");
}

function goClose()
{
	closeLayerPopup(this);
}

function convertCondition() 
{
	
    var paramObj = JSON.parse(M$('param').value);
    for (var key in paramObj) {
        if (typeof conditionFilterMap[key] != "undefined" && typeof M$(conditionFilterMap[key]) == "object") {
            M$(conditionFilterMap[key]).value = paramObj[key];
            paramObj[key] = '';
            M$('param').value = JSON.stringify(paramObj);
        }
    }
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<!-- searchbox 박스 Line -->
	<html:form action="/eqLocValLov" >
		<html:hidden property="currentPageId"/>
		<html:hidden property="keyCode" /><html:hidden property="chName" />
		<html:hidden property="resultCol" /><html:hidden property="multiSelect"/>
		<html:hidden property="codeType" />
		<html:hidden property="param" />
		<html:hidden property="label" />
		<html:hidden property="title" />
		<html:hidden property="lovEqLocListDTO.extCode1" />
		<html:hidden property="lovEqLocListDTO.extCode2" />
		<html:hidden property="lovEqLocListDTO.codeType" />
		<html:hidden property="lovEqLocListDTO.eqLocLvlType" />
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
					<!-- 위치명 -->
					<div class="field">
						<label><bean:message key="LABEL.eqLocName"/></label>
						<div class="input_box">
							<input type='text' name="lovEqLocListDTO.fullDesc" />
						</div>
					</div>
					<!-- 구분 -->
					<div class="field" id ="eqLocLvlTypeDiv">
						<label><bean:message key="LABEL.separation"/></label>
						<div class="input_box">
						<!-- 
							<html:text property="lovEqLocListDTO.eqLocLvlTypeDesc" 
								onkeydown="validationKeyDown('lovEqLocListDTO.eqLocLvlTypeDesc', 'lovEqLocListDTO.eqLocLvlType');"/>
							<p class="open_spop"><a href="javascript:lovSysDir('lovEqLocListDTO.eqLocLvlType', 'lovEqLocListDTO.eqLocLvlTypeDesc','EQLOC_LVL_TYPE');"><span>조회</span></a></p>
							 -->
							 <html:text property="lovEqLocListDTO.eqLocLvlTypeDesc" />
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