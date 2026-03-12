<%--===========================================================================
업로드데이타 - 목록
author  youngjoo38
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.consult.program.uploaddata.action.ConsultProgramUploadDataListAction" %>
<%@ page import="dream.consult.program.uploaddata.action.ConsultProgramUploadDataDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 업로드데이타 -->
<title><bean:message key='MENU.UPLOADDATA'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="consultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;
function loadPage() 
{
    initGrid();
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
		consultProgramUploadDataListForm.elements['consultProgramUploadDataCommonDTO.excelTabId'].value = "";
    	return sortColumn("consultProgramUploadDataList", this, consultProgramUploadDataListForm, "EXCELTABID", ind, direction);
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id
	
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/consultProgramUploadDataList.do";

    consultProgramUploadDataListForm.elements['strutsAction'].value = '<%=ConsultProgramUploadDataListAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(consultProgramUploadDataListForm), "EXCELTABID", "Y");

}


/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	consultProgramUploadDataListForm.elements['consultProgramUploadDataCommonDTO.excelTabId'].value = "";	// 검색시 Tab 이동Key Clear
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
    consultProgramUploadDataListForm.elements['consultProgramUploadDataCommonDTO.excelTabId'].value = getValueById(myGrid, selectedId,'EXCELTABID');
    goCommonTabPage(consultProgramUploadDataListForm, <%= ConsultProgramUploadDataDetailAction.DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_excelTabId)
{
	consultProgramUploadDataListForm.elements['consultProgramUploadDataCommonDTO.excelTabId'].value = _excelTabId;
	findGridList('ReloadRow');
	consultProgramUploadDataListForm.elements['consultProgramUploadDataCommonDTO.excelTabId'].value = "";
}
/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('consultProgramUploadDataDetail');	
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    consultProgramUploadDataListForm.elements['consultProgramUploadDataCommonDTO.excelTabId'].value = getValueById(myGrid, selectedId,'EXCELTABID');
    consultProgramUploadDataListForm.elements['strutsAction'].value = '<%=ConsultProgramUploadDataDetailAction.DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(consultProgramUploadDataListForm), 'consultProgramUploadDataDetail'); 
} 

 /**
  * 생성
  */
function goCreate()
{
	createValidationCheck(myGrid, "consultProgramUploadDataDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	consultProgramUploadDataListForm.elements['consultProgramUploadDataCommonDTO.excelTabId'].value = "";
	goCommonTabPage(consultProgramUploadDataListForm, '', pageId);
}

/**
 * Excel Export
 */
function goExcel()
{
    excelAction(myGrid);
}

 /**
   * 삭제
   */
function goDelete()
{
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'EXCELTABID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	
	consultProgramUploadDataListForm.strutsAction.value = '<%=ConsultProgramUploadDataListAction.LIST_DELETE%>';
	var url = contextPath + "/consultProgramUploadDataList.do";
	$.post(url,FormQueryString(consultProgramUploadDataListForm)+delArray , function(_data){
    	afterDelete();
    });
}
 
function afterDelete()
{
	goClose('consultProgramUploadDataDetail');
	// 	goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}
  
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/consultProgramUploadDataList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="consultProgramUploadDataCommonDTO.excelTabId"/><!-- Key -->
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
                <!-- 엑셀유형 No -->
                <div class="field">
	                <label><bean:message key="LABEL.excelTypeNo"/></label>
               	    <div class="input_box">
               	    	<html:text property="consultProgramUploadDataCommonDTO.filterExcelTabNo" tabindex="10"/>
               	    </div>
              	</div>
             	<!-- 엑셀유형명 -->
             	<div class="field">
					<label><bean:message key="LABEL.excelType"/></label>
					<div class="input_box">
						<html:text property="consultProgramUploadDataCommonDTO.filterExcelTabName" tabindex="30"/>
					</div>
			    </div>
			    <!-- 테이블명 -->
           	    <div class="field">
            	    <label><bean:message key="LABEL.tableDesc"/></label>
            	    <div class="input_box">
            	    	<html:text property="consultProgramUploadDataCommonDTO.filterTableName" tabindex="40"/>
            	    </div>
           	    </div>
           	    <!-- 프로그램명 -->
           	    <div class="field">
	                <label><bean:message key="LABEL.programName"/></label>
               	    <div class="input_box">
          	    		<html:text property="consultProgramUploadDataCommonDTO.filterUploadPgmName" tabindex="50"/>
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