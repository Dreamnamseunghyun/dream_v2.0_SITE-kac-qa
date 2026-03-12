<%--===========================================================================
author  youngjoo38
version $Id:$ 
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.pm.past.action.WorkPmiPastDInsListAction" %>
<%@ page import="dream.work.pm.past.action.WorkPmiPastDInsDetailAction" %>
<%@ page import="common.util.CommonUtil"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 일상점검목록 -->
<title><bean:message key='MENU.WORKPMIPASTDINSLIST'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
//그리드명
var myGrid;

/** 자동완성 변수 */
var eqLocAc, empAc, equipAc, deptAc;

var woType = "PMI";

var beforePageId = 'workPmiPastDInsDetail';
var eqLocDescAc;
var eqCtgAc;
function loadPage() 
{

	if(workPmiPastDInsListForm.elements['workPmiPastDInsCommonDTO.filterStartDate'].value == "")
	{
		workPmiPastDInsListForm.elements['workPmiPastDInsCommonDTO.filterStartDate'].value = getToday(); 
		workPmiPastDInsListForm.elements['workPmiPastDInsCommonDTO.filterEndDate'].value   = getToday();
	}
	
	if(workPmiPastDInsListForm.elements['workPmiPastDInsCommonDTO.filterEqLocDesc'].value == ""||workPmiPastDInsListForm.elements['workPmiPastDInsCommonDTO.filterEqLocId'].value == "")
	{
		workPmiPastDInsListForm.elements['workPmiPastDInsCommonDTO.filterEqLocDesc'].value =loginUser.eqLocDesc; 
		workPmiPastDInsListForm.elements['workPmiPastDInsCommonDTO.filterEqLocId'].value   = loginUser.eqLocId;
	}
	// 상태 자동완성
    acSysDesc("workPmiPastDInsCommonDTO.filterSchedStatusDesc","workPmiPastDInsCommonDTO.filterSchedStatusId","PMINSDLIST_STATUS");
	
    // 담당자 자동완성
    empAc = new autoC({"workPmiPastDInsCommonDTO.filterEmpDesc":"emp_name"});
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "workPmiPastDInsCommonDTO.filterEmpId":"emp_id"
      , "IS_USE":"Y"
    });
    empAc.init();
	
	// 작업형태 자동완성
	acSysDesc("workPmiPastDInsCommonDTO.filterPmTypeDesc","workPmiPastDInsCommonDTO.filterPmTypeId",'PMI_TYPE');
	
	// 설비 자동완성 
    equipAc = new autoC({"workPmiPastDInsCommonDTO.filterEquipDesc":"description"});
    equipAc.setTable("TAEQUIPMENT");
    equipAc.setAcResultMap({
        "workPmiPastDInsCommonDTO.filterEqLocId":"EQLOC_ID"
      , "IS_USE":"Y"
    });
    equipAc.init();
    
    // 부서 자동완성
    deptAc = new autoC({"workPmiPastDInsCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "workPmiPastDInsCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    // 관리자(정) 자동완성
    mainMngAc = new autoC({"workPmiPastDInsCommonDTO.filterMainMngName":"emp_name"});
    mainMngAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "workPmiPastDInsCommonDTO.filterMainMngId":"emp_id"
    });
    mainMngAc.init();
    
    // 관리자(부) 자동완성
    subMngAc = new autoC({"workPmiPastDInsCommonDTO.filterSubMngName":"emp_name"});
    subMngAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    subMngAc.setTable("TAEMP");
    subMngAc.setAcResultMap({
        "workPmiPastDInsCommonDTO.filterSubMngId":"emp_id"
    });
    subMngAc.init();
    
    
    // 설비유형 자동완성
    acSysDesc("workPmiPastDInsCommonDTO.filterEqCtgTypeDesc","workPmiPastDInsCommonDTO.filterEqCtgTypeId","EQCTG_TYPE");
    // 교대조 AC
    acSysDesc("workPmiPastDInsCommonDTO.filterShiftDesc","workPmiPastDInsCommonDTO.filterShiftId","SHIFT_TYPE");
    //법정설비여부 AC
    acSysDesc("workPmiPastDInsCommonDTO.filterIsLawEq","workPmiPastDInsCommonDTO.filterIsLawEqId","IS_USE",true);
   
    // 작업상태 AC
    //acSysDesc("workPmiPastDInsCommonDTO.filterSchedStatusDesc","workPmiPastDInsCommonDTO.filterSchedStatusId","PMINSDLIST_STATUS");
    /** 작업분류*/
    acSysDesc("workPmiPastDInsCommonDTO.workKindDesc","workPmiPastDInsCommonDTO.workKind","WORK_KIND");
    /** 작업종류*/
    acSysDesc("workPmiPastDInsCommonDTO.filterWoTypeDesc","workPmiPastDInsCommonDTO.filterWoTypeId","WO_TYPE");
    // 작업그룹 자동완성
    wkCtrDescAc = new autoC({"workPmiPastDInsCommonDTO.filterWkCtrDesc":"description"});
    wkCtrDescAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    wkCtrDescAc.setTable("TAWKCTR");
    wkCtrDescAc.setAcResultMap({
        "workPmiPastDInsCommonDTO.filterWkCtrId":"wkctr_id"
    });
    wkCtrDescAc.init();
    
    eqLocDescAc = new autoC({"workPmiPastDInsCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       });
    eqLocDescAc.setAcResultMap({
        "workPmiPastDInsCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    eqCtgTypeAc = new autoC({"workPmiPastDInsCommonDTO.filterEqCtgDesc":"full_desc"});
    eqCtgTypeAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "workPmiPastDInsCommonDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();    
    
    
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
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
   /*  myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	workPmiPastDInsListForm.elements['workPmiPastDInsCommonDTO.pmInsDListId'].value = "";
        return sortColumn("workPmiPastDInsList", this, workPmiPastDInsListForm, "PMINSDLISTID", ind, direction);
    }); */
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); 
    myGrid.init();
    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/workPmiPastDInsList.do";
    workPmiPastDInsListForm.elements['strutsAction'].value = '<%=WorkPmiPastDInsListAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workPmiPastDInsListForm), "PMINSDLISTID" , "Y");
}
/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_pmInsDListId)
{
    workPmiPastDInsListForm.elements['workPmiPastDInsCommonDTO.pmInsDListId'].value = _pmInsDListId;
    findGridList('ReloadRow');
    workPmiPastDInsListForm.elements['workPmiPastDInsCommonDTO.pmInsDListId'].value = "";
}

function goSearch()
{
    if(checkValidation()) return;
    workPmiPastDInsListForm.elements['workPmiPastDInsCommonDTO.pmInsDListId'].value = "";  // 검색시 Tab 이동Key Clear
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
    workPmiPastDInsListForm.elements['workPmiPastDInsCommonDTO.pmInsDListId'].value =  getValueById(myGrid, selectedId,'PMINSDLISTID');  
    
    goCommonTabPage(workPmiPastDInsListForm, <%= WorkPmiPastDInsDetailAction.DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('workPmiPastDInsDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    var pageId  = getValueById(myGrid, selectedId,'PARAM');
    openQuickTabPage(FormQueryString(workPmiPastDInsListForm), 'workPmiPastDInsDetail'); 
} 

function execValidation(workDate, workPointId, workPointNo, pmId, pmNo)
{
    var form = document.workPmiPastDInsListForm;
    
    form.elements['workPmiPastDInsCommonDTO.popupWorkDate'].value = workDate;
    form.elements['workPmiPastDInsCommonDTO.popupWorkPointId'].value = workPointId;
    
    form.elements['workPmiPastDInsCommonDTO.popupWorkPointNo'].value = workPointNo;
    form.elements['workPmiPastDInsCommonDTO.popupPmId'].value = pmId;
    form.elements['workPmiPastDInsCommonDTO.popupPmNo'].value = pmNo;
     
    form.elements['workPmiPastDInsCommonDTO.pmInsDListId'].value = "";
    goCommonTabPage(form, <%= WorkPmiPastDInsDetailAction.DETAIL_INIT%>, "workPmiPastDInsDetail");
}

/**
 * 작업종류& 작업형태 선택창 열기
 */
function openSelectType(){
    var param = "strutsAction=1001";
    param += "&"+"maPmMstrSelectDTO.selectedPmType="+woType+"_TYPE";
    var url =  contextPath + "/workPmListSelectPm.do";
    openLayerPopup("workPmListSelectPm", param);
}

function setAfterSelect(returnArray){

    var pmType = returnArray[0];
    var param = returnArray[1];
    
    workPmiPastDInsListForm.elements['workPmiPastDInsCommonDTO.selectedPmType'].value = pmType;
    workPmiPastDInsListForm.elements['workPmiPastDInsCommonDTO.selectedWoType'].value = woType;

    beforePageId = param;
    
    
//    goCommonTabPage(workPmiPastDInsListForm, '', pageId);
    goCommonTabPage(workPmiPastDInsListForm, '', param);
}

/**
 * Excel Export
 */
function goExcel()
{
   //excelAction(myGrid);
	 workPmiPastDInsListForm.elements['workPmiPastDInsCommonDTO.pmInsDListId'].value = "";
    excelServerAction("workPmiPastDInsList", workPmiPastDInsListForm );  
}

/**
 * Print 버튼 클릭
 */
function goPrint()
{
   var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'WKORID'); //Grid, check box column seq, pk column seq
   if(typeof selArray == "undefined"){
       alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
       return;
   }
   var selectArray = selArray.substring(1,selArray.length).split("&");
   var selectStr;
   for(var i=0; i<selectArray.length;i++){
       selectStr +=","+selectArray[i].split("=")[1];
   }
   
   var url   = contextPath + "/workListPmiList.do";
   openPrintView(url, "maWoResultMstrCommonDTO.selectedWkorId="+selectStr);
}

function goBdreport(){
    //goPrint();
    var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'PMINSDLISTID'); //Grid, check box column seq, pk column seq
    if(typeof selArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }
    
    var selectArray = selArray.substring(1,selArray.length).split("&");
    var selectStr='';
    for(var i=0; i<selectArray.length;i++){
        selectStr +=","+selectArray[i].split("=")[1];
   
    }
    
    openUbiReport("pmiDIns", "compNo="+loginUser.compNo+"&pmInsdListId="+selectStr);
}

function goWopdf(){
   goPrint();
}

//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workPmiPastDInsList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workPmiPastDInsCommonDTO.pmInsDListId"/>  <!-- Key -->
<html:hidden property="workPmiPastDInsCommonDTO.filterPmTypeId"/>
<html:hidden property="workPmiPastDInsCommonDTO.filterIsLawEqId"/>
<html:hidden property="workPmiPastDInsCommonDTO.filterDeptId"/>
<html:hidden property="workPmiPastDInsCommonDTO.filterMainMngId"/>
<html:hidden property="workPmiPastDInsCommonDTO.filterSubMngId"/>
<html:hidden property="workPmiPastDInsCommonDTO.filterEqCtgTypeId"/>
<html:hidden property="workPmiPastDInsCommonDTO.filterShiftId"/>
<html:hidden property="workPmiPastDInsCommonDTO.filterSchedStatusId"/>
<html:hidden property="workPmiPastDInsCommonDTO.filterWkCtrId"/>

<html:hidden property="workPmiPastDInsCommonDTO.popupWorkDate"/>
<html:hidden property="workPmiPastDInsCommonDTO.popupWorkPointId"/>
<html:hidden property="workPmiPastDInsCommonDTO.popupWorkPointNo"/>
<html:hidden property="workPmiPastDInsCommonDTO.popupPmId"/>
<html:hidden property="workPmiPastDInsCommonDTO.popupPmNo"/>
<html:hidden property="workPmiPastDInsCommonDTO.workKind"/>
<html:hidden property="workPmiPastDInsCommonDTO.filterWoTypeId"/>
<html:hidden property="workPmiPastDInsCommonDTO.filterEqCtgId"/>
<html:hidden property="workPmiPastDInsCommonDTO.filterEqLocId"/>


<html:hidden property="workPmiPastDInsCommonDTO.selectedPmType"/>
<html:hidden property="workPmiPastDInsCommonDTO.selectedWoType"/>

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
                <!-- 결과# -->
                <div class="field">
                    <label><bean:message key="LABEL.resultNo"/></label>
                    <div class="input_box">
                        <html:text property="workPmiPastDInsCommonDTO.pmInsDListNo" tabindex="1"/>
                    </div>
                </div>
                <!-- 작업명 -->
                <div class="field">
                    <label><bean:message key="LABEL.woName"/></label>
                    <div class="input_box">
                        <html:text property="workPmiPastDInsCommonDTO.filterWkOrDesc" tabindex="10"/>
                    </div>
                </div>
                <!-- 작업일자 -->
                <div class="field">
                    <label><bean:message key="LABEL.woDate"/></label>
                    <div class="calendar_wrap">
                        <div class="input_box input_carendar">
                            <html:text property="workPmiPastDInsCommonDTO.filterStartDate" tabindex="20" />
                            <p class="open_calendar"><span>날짜</span></p>
                        </div>
                        <div class="input_box input_carendar">
                            <html:text property="workPmiPastDInsCommonDTO.filterEndDate" tabindex="30" />
                            <p class="open_calendar"><span>날짜</span></p>
                        </div>
                    </div>
                </div>
                           <!-- 설비위치 -->
            <div class="field">
                <label class="check"><bean:message key="LABEL.location"/></label>
                <div class="input_box">
                    <html:text property="workPmiPastDInsCommonDTO.filterEqLocDesc" tabindex="185" />
                     <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
                <!-- 설비 -->
                <div class="field">
                    <label><bean:message key="LABEL.equipDesc"/></label>
                    <div class="input_box">
                        <html:text property="workPmiPastDInsCommonDTO.filterEquipDesc" tabindex="35" />
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
                <!-- 부서 -->
                <div class="field">
                    <label><bean:message key="LABEL.dept"/></label>
                    <div class="input_box">
                        <html:text property="workPmiPastDInsCommonDTO.filterDeptDesc" tabindex="40"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 담당자 -->
                <div class="field">
                    <label><bean:message key="LABEL.manager"/></label>
                    <div class="input_box">
                        <html:text property="workPmiPastDInsCommonDTO.filterEmpDesc" tabindex="50" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 법정설비여부 -->
                <div class="field">
                    <label><bean:message key="LABEL.isLawEq"/></label>
                    <div class="input_box">
                        <html:text property="workPmiPastDInsCommonDTO.filterIsLawEq" tabindex="90" />
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
                <!-- 관리자(정) -->
                <div class="field">
                    <label><bean:message key="LABEL.mainManager"/></label>
                    <div class="input_box">
                        <html:text property="workPmiPastDInsCommonDTO.filterMainMngName" tabindex="100" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 관리자(부) -->
                <div class="field">
                    <label><bean:message key="LABEL.subManager"/></label>
                    <div class="input_box">
                        <html:text property="workPmiPastDInsCommonDTO.filterSubMngName" tabindex="110" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 작업형태  -->
                <div class="field">
                    <label><bean:message key="LABEL.pmType"/></label>
                    <div class="input_box">
                        <html:text property="workPmiPastDInsCommonDTO.filterPmTypeDesc" tabindex="130" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 작업상태  -->
                <div class="field">
                    <label><bean:message key="LABEL.woStatus"/></label>
                    <div class="input_box">
                        <html:text property="workPmiPastDInsCommonDTO.filterSchedStatusDesc" tabindex="140" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 예방작업번호 -->
                <div class="field">
                    <label><bean:message key="LABEL.pmNo"/></label>
                    <div class="input_box">
                        <html:text property="workPmiPastDInsCommonDTO.filterPmNo" tabindex="160"/>
                    </div>
                </div>     
                <!-- 작업그룹 -->
                <div class="field">
                     <label><bean:message key="LABEL.wkCtr"/></label>
                     <div class="input_box">
                        <html:text property="workPmiPastDInsCommonDTO.filterWkCtrDesc" tabindex="170" />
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
                        <html:text property="workPmiPastDInsCommonDTO.filterEqCtgTypeDesc" tabindex="180" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- shift  -->
                <div class="field">
                    <label><bean:message key="LABEL.shiftType"/></label>
                    <div class="input_box">
                        <html:text property="workPmiPastDInsCommonDTO.filterShiftDesc" tabindex="190" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                    <!-- 작업분류 -->
            <div class="field">
                <label><bean:message key="LABEL.workKind"/></label>
                <div class="input_box">
                    <html:text property="workPmiPastDInsCommonDTO.workKindDesc" tabindex="25" />
                     <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
                    <!-- 작업종류 -->
            <div class="field">
                <label><bean:message key="LABEL.woType"/></label>
                <div class="input_box">
                    <html:text property="workPmiPastDInsCommonDTO.filterWoTypeDesc" tabindex="25" />
                     <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
                    <!-- 설비종류 -->
            <div class="field">
                <label><bean:message key="MENU.EQCTG"/></label>
                <div class="input_box">
                    <html:text property="workPmiPastDInsCommonDTO.filterEqCtgDesc" tabindex="25" />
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

