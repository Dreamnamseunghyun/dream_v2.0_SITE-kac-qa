<%--===========================================================================
이상점검조치 - 목록
author  kim21017
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.rpt.mabdpoint.action.MaBdPointListAction" %>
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
<!-- 이상점검조치 -->
<title><bean:message key='MENU.SMSKPIINDICA'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;
/** 자동완성 변수 */
var deptAc;
var empNameAc;
var eqLocDescAc;
var EqTypeDescAc;
var wkCtrDescAc;

function loadPage() 
{
// 	kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterDeptId'].value   = loginUser.filterDeptId;
// 	kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterDeptDesc'].value = loginUser.filterDeptDesc;
	
	kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterStartDate'].value = getMinusMonth2(new Date(), -1); 
    kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEndDate'].value   = getToday();
   
   
	if(loginUser.eqLocId!='null'){
		kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqLocId'].value = loginUser.eqLocId;
		kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
	}
	if(loginUser.eqCtgTypeId!='null'){
		kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqCtgTypeId'].value = loginUser.eqCtgTypeId;
		kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqCtgTypeDesc'].value = loginUser.eqCtgTypeDesc;
	}
	if(loginUser.wkctrId!='null'){
		kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWkCtrId'].value = loginUser.wkctrId;
		kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWkCtrDesc'].value = loginUser.wkctrDesc;
	}
    
    initGrid();

    //조치결과 AC
    acSysDesc("kacPmkpiSmsCommonDTO.filterRepStatusDesc","kacPmkpiSmsCommonDTO.filterRepStatus","PM_POINT_REP_STATUS");
    
    deptAc = new autoC({"kacPmkpiSmsCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "kacPmkpiSmsCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    empNameAc = new autoC({"kacPmkpiSmsCommonDTO.filterEmpName":"emp_name"});
    empNameAc.setAcDisplay("EMP_NAME");
    empNameAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    empNameAc.setTable("TAEMP");
    empNameAc.setAcResultMap({
        "kacPmkpiSmsCommonDTO.filterEmpId":"emp_id"
    });
    empNameAc.init();
    
    eqLocDescAc = new autoC({"kacPmkpiSmsCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "kacPmkpiSmsCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    eqTypeAc = new autoC({"kacPmkpiSmsCommonDTO.filterEqCtgDesc":"full_desc"});
    eqTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqTypeAc.setTable("TAEQCTG");
    eqTypeAc.setAcResultMap({
        "kacPmkpiSmsCommonDTO.filterEqCtgId":"eqctg_id"
    });
    eqTypeAc.init();

    //설비유형 AC
    acSysDesc("kacPmkpiSmsCommonDTO.filterEqCtgTypeDesc","kacPmkpiSmsCommonDTO.filterEqCtgTypeId","EQCTG_TYPE");
    
    wkCtrDescAc = new autoC({"kacPmkpiSmsCommonDTO.filterWkCtrDesc":"description"});
    wkCtrDescAc.setAcDisplay("DESCRIPTION");
    wkCtrDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    wkCtrDescAc.setTable("TAWKCTR");
    wkCtrDescAc.setAcResultMap({
        "kacPmkpiSmsCommonDTO.filterWkCtrId":"wkctr_id"
    });
    wkCtrDescAc.init();
    
    /**작업종류*/
    acSysDesc("kacPmkpiSmsCommonDTO.filterWoTypeDesc","kacPmkpiSmsCommonDTO.filterWoTypeId","WO_TYPE");
    /** 작업분류*/
    acSysDesc("kacPmkpiSmsCommonDTO.filterWorkKindDesc","kacPmkpiSmsCommonDTO.filterWorkKindId","WORK_KIND");
    
}



/*작업종류 선택후 실행*/
function afterAutoCmpt(code)
{
    if(code=="kacPmkpiSmsCommonDTO.filterWoTypeDesc")
    {
        var listType2 = kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("kacPmkpiSmsCommonDTO.filterPmTypeDesc","kacPmkpiSmsCommonDTO.filterPmTypeId",listType2);
    }
}


/*작업종류 선택후 실행*/
function afterSetValue(lovType)
{
    if(lovType=="WO_TYPE")
    {
        var listType2 = kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("kacPmkpiSmsCommonDTO.filterPmTypeDesc","kacPmkpiSmsCommonDTO.filterPmTypeId",listType2);
    }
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
    var url = contextPath + "/kacPmkpiSmsList.do";

    kacPmkpiSmsListForm.elements['strutsAction'].value = '<%=MaBdPointListAction.BD_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(kacPmkpiSmsListForm), "WOPOINTID");
    
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_woPointId)
{
	kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.woPointId'].value = _woPointId;
	findGridList('ReloadRow');
	kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.woPointId'].value = "";
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	if(checkValidation()) return;
	
	kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.woPointId'].value = "";	// 검색시 Tab 이동Key Clear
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
	var form = document.kacPmkpiSmsListForm;
	 
	form.elements['kacPmkpiSmsCommonDTO.woPointId'].value = getValueById(myGrid, selectedId, 'WOPOINTID');
	
}

/**
 * 상세열기
 */
function goOpen()
{
	//goTabPage('kacPmkpiSmsDetail');	
}


/**
 * Excel Export
 */
function goExcel()
{
    excelAction(myGrid);
}



/**
 * SMSKPI
 */
 function goPdf()
{
    
    var start=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterStartDate'].value.split('-');
    var startDate=start[0]+start[1]+start[2];
    var end=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEndDate'].value.split('-');
    var endDate=end[0]+end[1]+end[2];
    var compNo=loginUser.compNo; 
    var pEqLocId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqLocId'].value;

    var deptId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterDeptId'].value;
    
    var eqCtgId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqCtgId'].value;
    var mainMngId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEmpId'].value;
    var eqCtgType=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqCtgTypeId'].value;
    var wkctrId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWkCtrId'].value;
    var woType=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWoTypeId'].value;
    var pmType=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterPmTypeId'].value;
    var workKind=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWorkKindId'].value;
    
    openUbiReport("smsKpi", "compNo="+compNo+"&startDate="+startDate+"&endDate="+endDate+"&pEqLocId="+pEqLocId+"&deptId="+deptId+"&eqCtgId="+eqCtgId+"&mainMngId="+mainMngId+"&eqCtgType="+eqCtgType+"&wkctrId="+wkctrId+"&woType="+woType+"&pmType="+pmType+"&workKind="+workKind); 

} 



/**
 * 예방점검이행
 */
 function goBdreport()
{
    
	var start=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterStartDate'].value.split('-');
	var startDate=start[0]+start[1]+start[2];
	var end=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEndDate'].value.split('-');
	var endDate=end[0]+end[1]+end[2];
    var compNo=loginUser.compNo; 
    var pEqLocId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqLocId'].value;

    var deptId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterDeptId'].value;
    
    var eqCtgId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqCtgId'].value;
    var mainMngId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEmpId'].value;
    var eqCtgType=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqCtgTypeId'].value;
    var wkctrId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWkCtrId'].value;
    var woType=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWoTypeId'].value;
    var pmType=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterPmTypeId'].value;
    var workKind=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWorkKindId'].value;
    
    openUbiReport("pmInsExe", "compNo="+compNo+"&startDate="+startDate+"&endDate="+endDate+"&pEqLocId="+pEqLocId+"&deptId="+deptId+"&eqCtgId="+eqCtgId+"&mainMngId="+mainMngId+"&eqCtgType="+eqCtgType+"&wkctrId="+wkctrId+"&woType="+woType+"&pmType="+pmType+"&workKind="+workKind); 

} 

 /**
  * 예방점검실적
  */
  function goEqpdf()
 {
	    var start=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterStartDate'].value.split('-');
	    var startDate=start[0]+start[1]+start[2];
	    var end=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEndDate'].value.split('-');
	    var endDate=end[0]+end[1]+end[2];
	    var compNo=loginUser.compNo; 
	    
	    var deptId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterDeptId'].value;
	   
	    var pEqLocId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqLocId'].value;
	    var eqCtgId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqCtgId'].value;
	    var mainMngId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEmpId'].value;
	    var eqCtgType=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqCtgTypeId'].value;
	    var wkctrId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWkCtrId'].value;
	    var woType=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWoTypeId'].value;
	    var pmType=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterPmTypeId'].value;
	    var workKind=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWorkKindId'].value;
	    
	    openUbiReport("pmInsPer", "compNo="+compNo+"&startDate="+startDate+"&endDate="+endDate+"&pEqLocId="+pEqLocId+"&deptId="+deptId+"&eqCtgId="+eqCtgId+"&mainMngId="+mainMngId+"&eqCtgType="+eqCtgType+"&wkctrId="+wkctrId+"&woType="+woType+"&pmType="+pmType+"&workKind="+workKind);
 } 
 
 
  /**
   * 비행검사불합격건수
   */
   function goWopdf()
  {
	   
	    var start=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterStartDate'].value.split('-');
	    var end=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEndDate'].value.split('-');
	    var endDate=start[0]+start[1]+start[2];
	    var startDate=end[0]+end[1]+end[2];
	    var compNo=loginUser.compNo; 
	    var pEqLocId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqLocId'].value;
	    
	    var deptId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterDeptId'].value;
	   
	    var eqCtgId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqCtgId'].value;
	    var mainMngId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEmpId'].value;
	    var eqCtgType=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqCtgTypeId'].value;
	    var wkctrId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWkCtrId'].value;
	    var woType=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWoTypeId'].value;
	    var pmType=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterPmTypeId'].value;
	    var workKind=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWorkKindId'].value;
	    
	    openUbiReport("planFail", "compNo="+compNo+"&startDate="+startDate+"&endDate="+endDate+"&pEqLocId="+pEqLocId+"&deptId="+deptId+"&eqCtgId="+eqCtgId+"&mainMngId="+mainMngId+"&eqCtgType="+eqCtgType+"&wkctrId="+wkctrId+"&woType="+woType+"&pmType="+pmType+"&workKind="+workKind);
  } 
  
  
   /**
    * 장애발생 및 조치
    */
    function goWodailypdf()
   {
       
    	 var start=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterStartDate'].value.split('-');
        var end=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEndDate'].value.split('-');
        var endDate=start[0]+start[1]+start[2];
        var startDate=end[0]+end[1]+end[2];        
        var compNo=loginUser.compNo; 
        var pEqLocId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqLocId'].value;
        
        var deptId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterDeptId'].value;
        
        var eqCtgId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqCtgId'].value;
        var mainMngId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEmpId'].value;
        var eqCtgType=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqCtgTypeId'].value;
        var wkctrId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWkCtrId'].value;
        var woType=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWoTypeId'].value;
        var pmType=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterPmTypeId'].value;
        var workKind=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterWorkKindId'].value;
        
        openUbiReport("bdRec", "compNo="+compNo+"&startDate="+startDate+"&endDate="+endDate+"&pEqLocId="+pEqLocId+"&deptId="+deptId+"&eqCtgId="+eqCtgId+"&mainMngId="+mainMngId+"&eqCtgType="+eqCtgType+"&wkctrId="+wkctrId+"&woType="+woType+"&pmType="+pmType+"&workKind="+workKind);
   } 
   
    /**
     * SMS예방점검실적
     */
     function goPtreqpdf()
    {
        
          var start=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterStartDate'].value.split('-');
         var end=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEndDate'].value.split('-');
         var startDate=start[0]+start[1]+start[2];
         var endDate=end[0]+end[1]+end[2];        
         var compNo=loginUser.compNo; 
         var pEqLocId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqLocId'].value;
         
         openUbiReport("smsPmPer", "compNo="+compNo+"&startDate="+startDate+"&endDate="+endDate+"&pEqLodId="+pEqLocId);
    } 
    
    
    
     /**
      * SMSKPI/EQUIP
      */
      function goStopnotam()
     {
         
           var start=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterStartDate'].value.split('-');
          var end=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEndDate'].value.split('-');
          var startDate=start[0]+start[1]+start[2];
          var endDate=end[0]+end[1]+end[2];        
          var compNo=loginUser.compNo; 
          var pEqLocId=kacPmkpiSmsListForm.elements['kacPmkpiSmsCommonDTO.filterEqLocId'].value;
          
          openUbiReport("smskpiEquip", "compNo="+compNo+"&startDate="+startDate+"&endDate="+endDate+"&pEqLocId="+pEqLocId);
     } 



//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/kacPmkpiSmsList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="kacPmkpiSmsCommonDTO.woPointId"/><!-- Key -->
<html:hidden property="kacPmkpiSmsCommonDTO.filterDeptId"/>
<html:hidden property="kacPmkpiSmsCommonDTO.filterEmpId"/>
<html:hidden property="kacPmkpiSmsCommonDTO.filterEqLocId"/>
<html:hidden property="kacPmkpiSmsCommonDTO.filterEqCtgId"/>
<html:hidden property="kacPmkpiSmsCommonDTO.filterWkCtrId"/>
<html:hidden property="kacPmkpiSmsCommonDTO.filterEqCtgTypeId"/>
<html:hidden property="kacPmkpiSmsCommonDTO.filterRepStatus"/>
<html:hidden property="kacPmkpiSmsCommonDTO.filterWoTypeId"/>
<html:hidden property="kacPmkpiSmsCommonDTO.filterPmTypeId"/>
<html:hidden property="kacPmkpiSmsCommonDTO.filterWorkKindId"/>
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
				<!-- 점검일자 -->
				<div class="field">
					<label><bean:message key="LABEL.inspectDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="kacPmkpiSmsCommonDTO.filterStartDate" tabindex="10" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="kacPmkpiSmsCommonDTO.filterEndDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="kacPmkpiSmsCommonDTO.filterDeptDesc" tabindex="40" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				
                <!-- 작업자 -->
                <div class="field">
                    <label><bean:message key="LABEL.woCraft"/></label>
                    <div class="input_box">
                        <html:text property="kacPmkpiSmsCommonDTO.filterEmpName" tabindex="50" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
				<!-- 위치 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="kacPmkpiSmsCommonDTO.filterEqLocDesc" tabindex="60"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 종류 -->
				<div class="field">
					<label><bean:message key="MENU.EQCTG"/></label>
					<div class="input_box">
						<html:text property="kacPmkpiSmsCommonDTO.filterEqCtgDesc" tabindex="70" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 설비유형  -->
				<div class="field">
					<label><bean:message key="LABEL.eqCtgType"/></label>
					<div class="input_box">
						<html:text property="kacPmkpiSmsCommonDTO.filterEqCtgTypeDesc" tabindex="80" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
                <div class="field">
                     <label><bean:message key="LABEL.wkCtr"/></label>
                     <div class="input_box">
                        <html:text property="kacPmkpiSmsCommonDTO.filterWkCtrDesc" tabindex="90"/>
                         <p class="open_spop">
                             <a>
                                 <span>조회</span>
                             </a>
                         </p>
                   </div>
                </div>
                  <!-- 작업종류  -->
                <div class="field">
                    <label><bean:message key="LABEL.woType"/></label>
                    <div class="input_box">
                        <html:text property="kacPmkpiSmsCommonDTO.filterWoTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                 <!-- 작업형태  -->
                <div class="field">
                    <label><bean:message key="LABEL.pmType"/></label>
                    <div class="input_box">
                        <html:text property="kacPmkpiSmsCommonDTO.filterPmTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                    <!-- 작업분류  -->
                <div class="field">
                    <label><bean:message key="LABEL.workKind"/></label>
                    <div class="input_box">
                        <html:text property="kacPmkpiSmsCommonDTO.filterWorkKindDesc" tabindex="35"/>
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