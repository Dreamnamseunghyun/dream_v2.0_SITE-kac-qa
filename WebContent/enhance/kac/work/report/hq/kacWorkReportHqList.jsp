<%--===========================================================================
근무보고(본사) - 목록
author  js.lee
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.work.report.hq.action.KacWorkReportHqAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 근무보고(본사) -->
<title><bean:message key="PAGE.kacWorkReportHqList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<script language="javascript">
var myGrid;
function loadPage() 
{
	
	if(kacWorkReportHqForm.elements['kacWorkReportHqDTO.filterFromWorkDate'].value == "" && kacWorkReportHqForm.elements['kacWorkReportHqDTO.filterToWorkDate'].value == "")	
	{
		kacWorkReportHqForm.elements['kacWorkReportHqDTO.filterFromWorkDate'].value = getToday(); 		
		kacWorkReportHqForm.elements['kacWorkReportHqDTO.filterToWorkDate'].value   = getToday();
	}
	
	setFunction();

	initGrid();
}

function setFunction()
{
    //근무형태
    acSysDesc("kacWorkReportHqDTO.filterWorkTypeDesc","kacWorkReportHqDTO.filterWorkType","WRKTIME_TYPE");

}

/**
 * 그리드 초기화
 */
function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	kacWorkReportHqForm.elements['kacWorkReportHqDTO.wrkRptHqId'].value = "";
        return sortColumn("kacWorkReportHqList", this, kacWorkReportHqForm, "WRKRPTHQID", ind, direction);
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); 
    myGrid.init();
    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/kacWorkReportHqList.do";
    kacWorkReportHqForm.elements['strutsAction'].value = '<%=KacWorkReportHqAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(kacWorkReportHqForm), "WRKRPTHQID" , "Y");

}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_wrkRptHqId)
{
    kacWorkReportHqForm.elements['kacWorkReportHqDTO.wrkRptHqId'].value = _wrkRptHqId;
    findGridList('ReloadRow');
    kacWorkReportHqForm.elements['kacWorkReportHqDTO.wrkRptHqId'].value = "";
}

function goSearch()
{
    if(checkValidation()) return;
    kacWorkReportHqForm.elements['kacWorkReportHqDTO.wrkRptHqId'].value = "";  // 검색시 Tab 이동Key Clear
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
    kacWorkReportHqForm.elements['kacWorkReportHqDTO.wrkRptHqId'].value =  getValueById(myGrid, selectedId,'WRKRPTHQID');  
    
    goCommonTabPage(kacWorkReportHqForm, <%= KacWorkReportHqAction.DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('kacWorkReportHqDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    var pageId  = getValueById(myGrid, selectedId,'PARAM');
    openQuickTabPage(FormQueryString(kacWorkReportHqForm), 'kacWorkReportHqDetail'); 
} 

/**
 * 생성
 */
function goCreate()
{
    createValidationCheck(myGrid, "kacWorkReportHqDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
    kacWorkReportHqForm.elements['kacWorkReportHqDTO.wrkRptHqId'].value = "";
    goCommonTabPage(kacWorkReportHqForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'WRKRPTHQID'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }

    kacWorkReportHqForm.strutsAction.value = '<%=KacWorkReportHqAction.LIST_DELETE%>';
    var url = contextPath + "/kacWorkReportHqList.do";
    
    $.post(url,FormQueryString(kacWorkReportHqForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('kacWorkReportHqDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

/**
 * Excel Export
 */
function goExcel()
{
    kacWorkReportHqForm.elements['kacWorkReportHqDTO.wrkRptHqId'].value = "";
 	excelServerAction("kacWorkReportHqList", kacWorkReportHqForm );  
}

/**
 * 근무보고 총괄 출력
 */
function goWorkrptprint()
{
	var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'WRKRPTHQID'); //Grid, check box column seq, pk column seq
    if(typeof selArray == "undefined"){
    alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
    return;
    }

    var selectArray = selArray.substring(1,selArray.length).split("&");
    var selectStr='';
    for(var i=0; i<selectArray.length;i++){
         selectStr +=","+selectArray[i].split("=")[1];
    
         }
	
    // 남현씨 작업후 Report명 변경하기 *********************
    openUbiReport("Z180F122", "compNo="+loginUser.compNo+"&wrkRptHqId="+selectStr.substring(1));
}

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacWorkReportHqList">
<html:hidden property="strutsAction"/>
<html:hidden property="kacWorkReportHqDTO.wrkRptHqId"/>
<html:hidden property="kacWorkReportHqDTO.filterWorkType"/>

<!-- searchbox 박스 Line -->
 <div class="section_wrap">
     <div class="sheader_box">
        <div class="sheader_wrap"><a></a></div>
		<div class="stitle_wrap">
			<div class="stitle_icon"><a></a></div>
			<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
		</div>
		<div class="function_box filter not_fold">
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
				<label>일자</label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="kacWorkReportHqDTO.filterFromWorkDate" tabindex="110" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box input_carendar">
						<html:text property="kacWorkReportHqDTO.filterToWorkDate" tabindex="120" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
			</div>
			<div class="field">
				<label>근무형태</label>
				<div class="input_box">
					<html:text property="kacWorkReportHqDTO.filterWorkTypeDesc" tabindex="130"/>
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