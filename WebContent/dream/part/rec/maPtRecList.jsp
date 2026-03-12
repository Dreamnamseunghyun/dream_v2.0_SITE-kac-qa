<%--===========================================================================
구매입고 - 목록
author  ssong
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.part.rec.action.MaPtRecListAction" %>
<%@ page import="dream.part.rec.action.MaPtRecDetailAction" %>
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
<!-- 구매입고 -->
<title><bean:message key='MENU.PTREC'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;

/** 자동완성 변수 */
var deptAc;
var inspUserAc;
var vendorDescAc;
var recStatusAc;
var partNameAc;
function loadPage() 
{
	//설비작업현황 - 부품입고 팝업 시
	if(window.name=="CHART_PT_LIST_POPUP"){
		if(M$('maPtRecCommonDTO.prRecStatus').value!='')
		valSysDirCode('maPtRecCommonDTO.prRecStatus', 'maPtRecCommonDTO.prRecStatusDesc', 'PRRECLIST_STATUS','', true);
	}else{
		maPtRecListForm.elements['maPtRecCommonDTO.filterDeptId'].value   = loginUser.filterDeptId;
		maPtRecListForm.elements['maPtRecCommonDTO.filterDeptDesc'].value = loginUser.filterDeptDesc;
		
		maPtRecListForm.elements['maPtRecCommonDTO.filterRecStartDate'].value = getMinusMonth2(new Date(), -2); 
	    maPtRecListForm.elements['maPtRecCommonDTO.filterRecEndDate'].value   = getToday();
	}
    
    initGrid();
    
    deptAc = new autoC({"maPtRecCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "maPtRecCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    inspUserAc = new autoC({"maPtRecCommonDTO.filterInspectorName":"emp_name"});
    inspUserAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    inspUserAc.setTable("TAEMP");
    inspUserAc.setAcResultMap({
        "maPtRecCommonDTO.filterInspector":"emp_id"
    });
    inspUserAc.init();
    
    vendorDescAc = new autoC({"maPtRecCommonDTO.filterVendorDesc":"description"});
    vendorDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"is_use":"Y"
  	   });
    vendorDescAc.setTable("TAVENDOR");
    vendorDescAc.setAcResultMap({
        "maPtRecCommonDTO.filterVendorId":"vendor_id"
    });
    vendorDescAc.init();
    
    acSysDesc("maPtRecCommonDTO.prRecStatusDesc","maPtRecCommonDTO.prRecStatus","PRRECLIST_STATUS");
    
    partNameAc = new autoC({"maPtRecCommonDTO.filterPartNameSize":"full_desc"});
    partNameAc.setAcConditionMap({
	   "part_categ":"SPPT",
	   "comp_no":loginUser.compNo
	   });
    partNameAc.setTable("TAPARTS");
    partNameAc.init();
}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goOpen();
	});
	/* myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
		maPtRecListForm.elements['maPtRecCommonDTO.prRecListId'].value = "";
        return sortColumn("maPtRecList", this, maPtRecListForm, "PRRECLISTID)", ind, direction);
    }); */
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/maPtRecList.do";

    maPtRecListForm.elements['strutsAction'].value = '<%=MaPtRecListAction.PTREC_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maPtRecListForm), "PRRECLISTID","Y");
    
    for(var i = 0; myGrid.getColumnsNum() > i; i++)
	{
		//console.log(i+"    "+grdObj.getColType(i));
		if(myGrid.getColType(i) == "ron") myGrid.setNumberFormat("0,000.00",i,".",",");
	}
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_prRecListId)
{
	maPtRecListForm.elements['maPtRecCommonDTO.prRecListId'].value = _prRecListId;
	findGridList('ReloadRow');
	maPtRecListForm.elements['maPtRecCommonDTO.prRecListId'].value = "";
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	maPtRecListForm.elements['maPtRecCommonDTO.prRecListId'].value = "";	// 검색시 Tab 이동Key Clear
    findGridList('Search', '<%=MaPtRecListAction.PTREC_LIST_FIND%>');   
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
	var form = document.maPtRecListForm;
	 
	form.elements['maPtRecCommonDTO.prRecListId'].value = getValueById(myGrid, selectedId, 'prRecListId');
	goCommonTabPage(form, <%= MaPtRecDetailAction.PTREC_DETAIL_INIT %>, pageId);
}

function reloadTabPageAction(keyId)
{
	var form = document.maPtRecListForm;
	 
	form.elements['maPtRecCommonDTO.prRecListId'].value = keyId;
	goCommonTabPage(form, <%= MaPtRecDetailAction.PTREC_DETAIL_INIT %>, 'maPtRecDetail');
}


/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('maPtRecDetail');	
}
 
/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "maPtRecDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	maPtRecListForm.elements['maPtRecCommonDTO.prRecListId'].value = "";
	goCommonTabPage(maPtRecListForm, '', pageId);
}

/**
  * 삭제
  */
function goDelete()
{
	// 입고완료 여부 체크 
	var cnt = 0;
	var checkRows = myGrid.getCheckedRows(getIndexById(myGrid, 'isDelCheck')).split(",");
	for(var i=0; i < checkRows.length; i++)
	{
		 var prRecListStatus = getValueById(myGrid, checkRows[i], 'prRecListStatus');
		 if(prRecListStatus == "C")
         {
			 cnt++;
			 myGrid.cells(checkRows[i], getIndexById(myGrid, 'isDelCheck')).setValue(0);
         }
	}
	
	if(cnt > 0)
	{
		//alertMessage1("입고완료된 데이터는 삭제되지 않습니다.");
	}
	
	// 삭제 시작
	var delArray = getDeletRows(myGrid, 'isDelCheck', 'prRecListId'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	
	maPtRecListForm.strutsAction.value = '<%=MaPtRecListAction.PTREC_LIST_DELETE%>';
	var url = contextPath + "/maPtRecList.do";
	$.post(url,FormQueryString(maPtRecListForm)+delArray , function(_data){
    	afterDelete();
    });
}

function afterDelete()
{
	goClose('maPtRecDetail');
	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	maPtRecListForm.elements['maPtRecCommonDTO.prRecListId'].value = "";
    excelServerAction("maPtRecList", maPtRecListForm );
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maPtRecList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maPtRecCommonDTO.prRecListId"/><!-- Key -->
<html:hidden property="maPtRecCommonDTO.filterDeptId"/>
<html:hidden property="maPtRecCommonDTO.filterInspector"/>
<html:hidden property="maPtRecCommonDTO.filterVendorId"/>
<html:hidden property="maPtRecCommonDTO.prRecStatus"/>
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
                <div class="field">
                    <label><bean:message key="LABEL.manageDept"/></label>
                    <div class="input_box">
                        <html:text property="maPtRecCommonDTO.filterDeptDesc" tabindex="10"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
				<div class="field">
					<label><bean:message key="LABEL.recDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
	                        <html:text property="maPtRecCommonDTO.filterRecStartDate" tabindex="20" />
	                        <p class="open_calendar"><span>날짜</span></p>
	                    </div>
	                    <div class="input_box input_carendar">
	                        <html:text property="maPtRecCommonDTO.filterRecEndDate" tabindex="30" />
	                        <p class="open_calendar"><span>날짜</span></p>
	                    </div>
	                </div>
				</div>
                <!-- 관리자(정) -->
                <div class="field">
                    <label><bean:message key="LABEL.inspector"/></label>
                    <div class="input_box">
                        <html:text property="maPtRecCommonDTO.filterInspectorName" tabindex="40"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
				<div class="field">
					<label><bean:message key="LABEL.ptNameSize"/></label>
					<div class="input_box">
						<html:text property="maPtRecCommonDTO.filterPartNameSize" tabindex="50"/>
					</div>
				</div>
	            <div class="field">
	                <label><bean:message key="LABEL.recVendor"/></label>
	                <div class="input_box">
	                    <html:text property="maPtRecCommonDTO.filterVendorDesc" tabindex="60" />
	                    <p class="open_spop">
	                        <a>
	                            <span>조회</span>
	                        </a>
	                    </p>
	                </div>
	            </div>
				<!-- 입고상태  -->
				<div class="field">
					<label><bean:message key="LABEL.ptRecListStatus"/></label>
					<div class="input_box">
						<html:text property="maPtRecCommonDTO.prRecStatusDesc" tabindex="70"/>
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