<%--===========================================================================
교육훈련과정 교육종류 LOV Popup
author  kyw
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ page import="enhance.kac.edu.course.action.LovEduCourseTypeListAction"%>
<html>
<head>
<!-- 교육종류 -->
<title><bean:message key="LABEL.eduCrsType"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- ########## page 상단 공통 : 모든 페이지 적용 ########## --> 

<script type="text/javascript">
<!--//

//설비유형
var myGrid;

var selectedEduCourseTypeId; // 설비유형 선택 id

function loadPage() 
{
	initGrid();
	
// 	findGridList();
}

/**
 * 그리드 초기화
 */
function initGrid()
{
 	myGrid = new dhtmlXGridObject('gridbox');
 	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
 	myGrid.enableSmartRendering(true,500);
 	myGrid.attachEvent("onRowSelect",function(id, ind){
 		selectedEduCourseTypeId = id;
 	});
 	myGrid.attachEvent("onRowDblClicked",function(rowId, columnId){
 		goConfirm();
 	});

 	myGrid.attachEvent("onXLE",function(grdObj,count){ }); 
 	myGrid.init();
 	setHeader(myGrid, "gridbox", "goSearch"); // grid, grid id
	
	/*
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowDblClicked",function(rowId, columnId){
		goConfirm();
	});
	
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); 
	myGrid.init();
	setHeader(myGrid, "gridbox", "goSearch", "lovEduCourseTypeList"); // grid, grid id
	*/
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList()
{
	var form = document.lovEduCourseTypeListForm;	
	form.strutsAction.value = '<%=LovEduCourseTypeListAction.LOV_EDU_TYPE_FIND%>';
	var url = contextPath + "/lovEduCourseTypeList.do";
	myGrid.clearAll();
	setLoading("gridbox");
    $.post(url,FormQueryString(form), function(_data){
    	myGrid.parse(_data,"js");
    	selectedEduCourseTypeId = 1;
    	myGrid.selectRow(selectedEduCourseTypeId-1);
    });
}

function goSelect()
{
	goConfirm();
}

/**
 * 확인
 */
function goConfirm()
{	
	if(typeof selectedEduCourseTypeId=="undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG037"/>');
		return ;
	}
	
	var returnArray = new Array();

	returnArray[0] = getValueById(myGrid, selectedEduCourseTypeId, 'CODE');

    getIframeContent().setAfterSelect(returnArray);
    closeLayerPopup();
}

/**
 * 검색
 */
function goSearch()
{
	findGridList();
}

function afterSelectClose()
{
	// 	goConfirm();
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<!-- searchbox 박스 Line -->
	<html:form action="/lovEduCourseTypeList" >
		<html:hidden property="strutsAction" />
		<html:hidden property="lovEduCourseTypeListDTO.selectedEduCourseType" />
		<div class="section_wrap">
	    <div class="sheader_box">
	        <div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.eduCrsType"/></div>
			</div>
			<div class="function_box list">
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
	    <div class="article_box" style="border-right:1px solid #eee;">
            <div class="grid_area">
            	<div id="gridbox" style="width:100%; height:270px; background-color:white;"></div>
            </div>
	 	</div>
	 </div>
	</html:form> 
</body>
</html>