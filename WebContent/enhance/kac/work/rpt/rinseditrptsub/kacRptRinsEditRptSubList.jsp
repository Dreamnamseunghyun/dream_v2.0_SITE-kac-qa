<%--===========================================================================
점검결과수정결재 - 목록
author  kane9529
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.work.rpt.rinseditrptsub.action.KacRptRinsEditRptSubAction" %>
<%@ page import="enhance.kac.rpt.rins.edit.kacrptrinsedit.action.KacRptRinsEditListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 근무보고(본사) -->
<title><bean:message key="PAGE.kacRptRinsEditRptSubList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<script language="javascript">
var myGrid;
var pminsResultRptAc;
function loadPage() 
{

	initGrid();
	
	 //실질적으로 리턴받는게 없음
    pminsResultRptAc = new autoC({"rptRinsEditDTO.zpminslistId":"zpminslistId"});
    pminsResultRptAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   ,"zinsupdrpt_id":kacRptRinsEditRptSubForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value
		,"emp_id":loginUser.empId
		,"emp_name":loginUser.empName
		,"pm_kind":kacRptRinsEditRptSubForm.elements['kacRptRinsEditRptDTO.pmKind'].value
 	   });
    pminsResultRptAc.setMultiSelect(true);
    pminsResultRptAc.setTable("TARPTRINSEDITRPT");
    pminsResultRptAc.init();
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
    	kacRptRinsEditRptSubForm.elements['kacRptRinsEditRptSubDTO.zinsupdrptpmId'].value = "";
        return sortColumn("kacRptRinsEditRptSubList", this, kacRptRinsEditRptSubForm, "ZINSUPDRPTPMID", ind, direction);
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
    var url = contextPath + "/kacRptRinsEditRptSubList.do";
    kacRptRinsEditRptSubForm.elements['strutsAction'].value = '<%=KacRptRinsEditRptSubAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(kacRptRinsEditRptSubForm), "zinsupdrptId" , "Y");

}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_zinsupdrptId)
{
    kacRptRinsEditRptSubForm.elements['kacRptRinsEditRptSubDTO.zinsupdrptId'].value = _zinsupdrptId;
    findGridList('ReloadRow');
    kacRptRinsEditRptSubForm.elements['kacRptRinsEditRptSubDTO.zinsupdrptId'].value = "";
}

function goSearch()
{
    if(checkValidation()) return;
    kacRptRinsEditRptSubForm.elements['kacRptRinsEditRptSubDTO.zinsupdrptId'].value = kacRptRinsEditRptSubForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value;  // 검색시 Tab 이동Key Clear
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
    kacRptRinsEditRptSubForm.elements['kacRptRinsEditRptSubDTO.zinsupdrptpmId'].value =  getValueById(myGrid, selectedId,'zinsupdrptpmId');  
    
    kacRptRinsEditRptSubForm.elements['rptRinsEditDTO.zpminslistId'].value = getValueById(myGrid, selectedId,'zpmlinslistId');  
	
	goCommonTabPage(kacRptRinsEditRptSubForm, '<%=KacRptRinsEditListAction.DETAIL_INIT%>', pageId);
    
<%--     goCommonTabPage(kacRptRinsEditRptSubForm, '<%=KacRptRinsEditRptSubAction.DETAIL_INIT%>', pageId); --%>
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('kacRptRinsEditRptSubDetail');
}

function goOpenAction()
{
	
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    var pageId  = getValueById(myGrid, selectedId,'PARAM');
    openQuickTabPage(FormQueryString(kacRptRinsEditRptSubForm), 'kacRptRinsEditRptSubDetail'); 
} 

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'zinsupdrptpmId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }

    kacRptRinsEditRptSubForm.strutsAction.value = '<%=KacRptRinsEditRptSubAction.LIST_DELETE%>';
    var url = contextPath + "/kacRptRinsEditRptSubList.do";
    
    $.post(url,FormQueryString(kacRptRinsEditRptSubForm)+delArray , function(_data){
        afterDelete();
    });
}

function goAddcheckresult()
{
	if(parent.checkIsUpdate(document)){
		// 저장후 사용하세요.
		alertMessage1("<bean:message key='MESSAGE.MSG0036'/>");
	}else{
		pminsResultRptAc.openLov();	
	}
}

function afterDelete()
{
    goClose('kacRptRinsEditRptSubDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

/**
 * Excel Export
 */
function goExcel()
{
    kacRptRinsEditRptSubForm.elements['kacRptRinsEditRptSubDTO.zinsupdrptpmId'].value = "";
 	excelServerAction("kacRptRinsEditRptSubList", kacRptRinsEditRptSubForm );  
}

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacRptRinsEditRptSubList">
<html:hidden property="strutsAction"/>
<html:hidden property="kacRptRinsEditRptDTO.zinsupdrptId" />
<html:hidden property="kacRptRinsEditRptSubDTO.zinsupdrptId"/>
<html:hidden property="kacRptRinsEditRptSubDTO.zinsupdrptpmId"/>
<html:hidden property="rptRinsEditDTO.zpminslistId"/>
<html:hidden property="kacRptRinsEditRptDTO.pmKind"/>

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
<!--         <div class="sheader_box"> -->
<!--             <div class="sheader_wrap"><a></a></div> -->
<!-- 			<div class="stitle_wrap"> -->
<!-- 				<div class="stitle_icon"><a></a></div> -->
<%-- 				<div class="stitle_tx"><bean:message key="LABEL.List"/></div> --%>
<!-- 			</div> -->
<!-- 			<div class="function_box list2"> -->
<!-- 				<div class="fb_group3"> -->
<!-- 					<div class="sfb_wrap" style="display:none;"> -->
<!-- 					</div> -->
<!-- 				</div>	 -->
<!-- 				<div class="fb_group2"> -->
<!-- 				</div> -->
<!-- 			</div> -->
<!-- 		</div> -->
<!--         <div class="article_box" id="listBox"> -->
<!--             <div class="grid_area"> -->
<!--                 <div id="gridbox2" style="width:100%; height:270px; background-color:white;"></div> -->
<!--             </div> -->
<!--         </div> -->
     </div> <!--  End of section_wrap -->

</html:form> 
</body>
</html>