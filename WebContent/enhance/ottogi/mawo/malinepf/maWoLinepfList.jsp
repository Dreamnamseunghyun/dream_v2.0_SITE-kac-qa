<%--===========================================================================
라인가동내역 - 목록
author  kim21017
version $Id: maWoLinepfList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.ottogi.mawo.malinepf.action.MaWoLinepfListAction" %>
<%@ page import="enhance.ottogi.mawo.malinepf.action.MaWoLinepfDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 라인가동내역 -->
<title><bean:message key='MENU.WOLINEPF'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;
function loadPage() 
{

	
	maWoLinepfListForm.elements['maWoLinepfCommonDTO.workDateFrom'].value   = getMinusDay(7);
	maWoLinepfListForm.elements['maWoLinepfCommonDTO.workDateTo'].value   = getToday();

	//부서
	maWoLinepfListForm.elements['maWoLinepfCommonDTO.popDeptNo'].value    = loginUser.deptId;
	maWoLinepfListForm.elements['maWoLinepfCommonDTO.popDeptDesc'].value  = loginUser.deptDesc;
	
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maWoLinepfListForm.elements['maWoLinepfCommonDTO.popPlant'].value = loginUser.plant;
		maWoLinepfListForm.elements['maWoLinepfCommonDTO.popPlantDesc'].value = loginUser.plantDesc;
	}

    initGrid();

	plantTypeAc = new autoC({"maWoLinepfCommonDTO.popPlantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setKeyName("maWoLinepfCommonDTO.popPlant");
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setAcResultMap({
        "maWoLinepfCommonDTO.popPlant":"plant"
    });
	plantTypeAc.init();
	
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
    var url = contextPath + "/maWoLinepfList.do";

    maWoLinepfListForm.elements['strutsAction'].value = '<%=MaWoLinepfListAction.WO_LINEPF_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maWoLinepfListForm), "poplnrunlistId");
}

/**
 * 엑셀 다운.
 */
 function goExcel()
 {
 	excelAction(myGrid);
 }
 
/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	maWoLinepfListForm.elements['maWoLinepfCommonDTO.poplnrunlistId'].value = "";	// 검색시 Tab 이동Key Clear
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
	var form = document.maWoLinepfListForm;
	 
	form.elements['maWoLinepfCommonDTO.poplnrunlistId'].value = getValueById(myGrid, selectedId,'poplnrunlistId');
	goCommonTabPage(form, <%= MaWoLinepfDetailAction.WO_LINEPF_DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(poplnrunlistId)
{
	maWoLinepfListForm.elements['maWoLinepfCommonDTO.poplnrunlistId'].value = poplnrunlistId;
	findGridList('ReloadRow');
	maWoLinepfListForm.elements['maWoLinepfCommonDTO.poplnrunlistId'].value = "";
}

/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('maWoLinepfDetail');	
}

	
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maWoLinepfList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maWoLinepfCommonDTO.poplnrunlistId"/><!-- Key -->
<html:hidden property="maWoLinepfCommonDTO.popDeptNo"/>
<html:hidden property="maWoLinepfCommonDTO.popPlant"/>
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
				<!-- 일자 -->
				<div class="field">
					<label><bean:message key="LABEL.workDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="maWoLinepfCommonDTO.workDateFrom" tabindex="10" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="maWoLinepfCommonDTO.workDateTo" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maWoLinepfCommonDTO.popPlantDesc" tabindex="30"  />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 과 -->
				<div class="field">
					<label><bean:message key="LABEL.deptOg"/></label>
					<div class="input_box">
						<html:text property="maWoLinepfCommonDTO.popDeptDesc" tabindex="40"
									onkeydown="validationKeyDown('maWoLinepfCommonDTO.popDeptDesc', 'maWoLinepfCommonDTO.popDeptNo');"/>
						<p class="open_spop"><a href="javascript:lovDept('maWoLinepfCommonDTO.popDeptNo', '', 'maWoLinepfCommonDTO.popDeptDesc');"><span>조회</span></a></p>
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