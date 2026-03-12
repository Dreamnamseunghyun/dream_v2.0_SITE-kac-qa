<%--===========================================================================
author  youngjoo38
version $Id:$ 
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.pm.list.action.WorkPmListHInsResultMstrListAction" %>
<%@ page import="dream.work.pm.list.action.WorkPmListHInsResultMstrDetailAction" %>
<%@ page import="common.util.CommonUtil"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 시간점검목록 -->
<title><bean:message key='MENU.PmHourInsList'/></title>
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

var beforePageId = 'workPmListHInsResultMstrDetail';

function loadPage() 
{
	// 날짜 자동완성 (1달전~오늘)
	workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.filterStartDate'].value = getMinusMonth2(new Date(), -1); 
	workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.filterEndDate'].value   = getToday();
    
	// 상태 자동완성
    acSysDesc("workPmListHInsResultMstrCommonDTO.filterEqasslistStatusDesc","workPmListHInsResultMstrCommonDTO.filterEqasslistStatusId","EQASSLIST_STATUS");
	
    // 담당자 자동완성
    empAc = new autoC({"workPmListHInsResultMstrCommonDTO.filterEmpDesc":"emp_name"});
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "workPmListHInsResultMstrCommonDTO.filterEmpId":"emp_id"
    });
    empAc.init();
	
	// 작업형태 자동완성
	acSysDesc("workPmListHInsResultMstrCommonDTO.filterPmTypeDesc","workPmListHInsResultMstrCommonDTO.filterPmTypeId",'HINS');
	
	// 설비 자동완성 
    equipAc = new autoC({"workPmListHInsResultMstrCommonDTO.filterEquipDesc":"description"});
    equipAc.setTable("TAEQUIPMENT");
    equipAc.setAcResultMap({
        "workPmListHInsResultMstrCommonDTO.filterEqLocId":"EQLOC_ID"
    });
    equipAc.init();
    
    // 부서 자동완성
    deptAc = new autoC({"workPmListHInsResultMstrCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "workPmListHInsResultMstrCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    // 관리자(정) 자동완성
    mainMngAc = new autoC({"workPmListHInsResultMstrCommonDTO.filterMainMngName":"emp_name"});
    mainMngAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "workPmListHInsResultMstrCommonDTO.filterMainMngId":"emp_id"
    });
    mainMngAc.init();
    
    // 관리자(부) 자동완성
    subMngAc = new autoC({"workPmListHInsResultMstrCommonDTO.filterSubMngName":"emp_name"});
    subMngAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    subMngAc.setTable("TAEMP");
    subMngAc.setAcResultMap({
        "workPmListHInsResultMstrCommonDTO.filterSubMngId":"emp_id"
    });
    subMngAc.init();
    
    
    // 설비유형 자동완성
    acSysDesc("workPmListHInsResultMstrCommonDTO.filterEqCtgTypeDesc","workPmListHInsResultMstrCommonDTO.filterEqCtgTypeId","EQCTG_TYPE");
    // 교대조 AC
    acSysDesc("workPmListHInsResultMstrCommonDTO.filterShiftDesc","workPmListHInsResultMstrCommonDTO.filterShiftId","SHIFT_TYPE");
    //법정설비여부 AC
    acSysDesc("workPmListHInsResultMstrCommonDTO.filterIsLawEq","workPmListHInsResultMstrCommonDTO.filterIsLawEqId","IS_USE",true);
    // 작업상태 AC
    acSysDesc("workPmListHInsResultMstrCommonDTO.filterWoStatusDesc","workPmListHInsResultMstrCommonDTO.filterWoStatus","WO_STATUS");
    
    // 작업그룹 자동완성
    wkCtrDescAc = new autoC({"workPmListHInsResultMstrCommonDTO.filterWkCtrDesc":"description"});
    wkCtrDescAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    wkCtrDescAc.setTable("TAWKCTR");
    wkCtrDescAc.setAcResultMap({
        "workPmListHInsResultMstrCommonDTO.filterWkCtrId":"wkctr_id"
    });
    wkCtrDescAc.init();
    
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
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.pmInsHListId'].value = "";
        return sortColumn("workPmListHInsResultMstrList", this, workPmListHInsResultMstrListForm, "PMINSHLISTID", ind, direction);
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
    var url = contextPath + "/workPmListHInsResultMstrList.do";
    workPmListHInsResultMstrListForm.elements['strutsAction'].value = '<%=WorkPmListHInsResultMstrListAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workPmListHInsResultMstrListForm), "PMINSHLISTID" , "Y");
}
/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_pmInsHListId)
{
    workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.pmInsHListId'].value = _pmInsHListId;
    findGridList('ReloadRow');
    workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.pmInsHListId'].value = "";
}

function goSearch()
{
    if(checkValidation()) return;
    workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.pmInsHListId'].value = "";  // 검색시 Tab 이동Key Clear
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
    workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.pmInsHListId'].value =  getValueById(myGrid, selectedId,'PMINSHLISTID');  
    
    goCommonTabPage(workPmListHInsResultMstrListForm, <%= WorkPmListHInsResultMstrDetailAction.DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('workPmListHInsResultMstrDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    var pageId  = getValueById(myGrid, selectedId,'PARAM');
    openQuickTabPage(FormQueryString(workPmListHInsResultMstrListForm), 'workPmListHInsResultMstrDetail'); 
} 

/**
 * 생성
 */
function goCreate()
{
    // 생성 팝업 열기
    var param = "strutsAction="+'<%=WorkPmListHInsResultMstrListAction.PM_HINS_POPUP_SELECT%>';
    /* var param = "strutsAction=1003"; */
    openLayerPopup("workPmListHInsResultMstrList", param);
    
}

function execValidation(workDate, measureTime, workPointId, workPointNo, pmId, pmNo)
{
    var form = document.workPmListHInsResultMstrListForm;
    
    form.elements['workPmListHInsResultMstrCommonDTO.popupWorkDate'].value = workDate;
    form.elements['workPmListHInsResultMstrCommonDTO.popupMeasureTime'].value = measureTime;
    form.elements['workPmListHInsResultMstrCommonDTO.popupWorkPointId'].value = workPointId;
    
    form.elements['workPmListHInsResultMstrCommonDTO.popupWorkPointNo'].value = workPointNo;
    form.elements['workPmListHInsResultMstrCommonDTO.popupPmId'].value = pmId;
    form.elements['workPmListHInsResultMstrCommonDTO.popupPmNo'].value = pmNo;
     
    form.elements['workPmListHInsResultMstrCommonDTO.pmInsHListId'].value = "";
    goCommonTabPage(form, <%= WorkPmListHInsResultMstrDetailAction.DETAIL_INIT%>, "workPmListHInsResultMstrDetail");
}

function goCreateAction(pageId)
{
    workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.pmInsHListId'].value = "";
    goCommonTabPage(workPmListHInsResultMstrListForm, '', pageId);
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
    
    workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.selectedPmType'].value = pmType;
    workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.selectedWoType'].value = woType;

    beforePageId = param;
    
    
//    goCommonTabPage(workPmListHInsResultMstrListForm, '', pageId);
    goCommonTabPage(workPmListHInsResultMstrListForm, '', param);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'PMINSHLISTID'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }

    workPmListHInsResultMstrListForm.strutsAction.value = '<%=WorkPmListHInsResultMstrListAction.LIST_DELETE%>';
    var url = contextPath + "/workPmListHInsResultMstrList.do";
    
    $.post(url,FormQueryString(workPmListHInsResultMstrListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('workPmListHInsResultMstrDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

/**
 * Excel Export
 */
function goExcel()
{
   excelAction(myGrid);
}

//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workPmListHInsResultMstrList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.pmInsHListId"/>  <!-- Key -->
<html:hidden property="workPmListHInsResultMstrCommonDTO.filterPmTypeId"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.filterIsLawEqId"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.filterDeptId"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.filterMainMngId"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.filterSubMngId"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.filterEqCtgTypeId"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.filterShiftId"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.filterWoStatus"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.filterWkCtrId"/>

<html:hidden property="workPmListHInsResultMstrCommonDTO.popupWorkDate"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.popupMeasureTime"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.popupWorkPointId"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.popupWorkPointNo"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.popupPmId"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.popupPmNo"/>

<html:hidden property="workPmListHInsResultMstrCommonDTO.selectedPmType"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.selectedWoType"/>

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
                        <html:text property="workPmListHInsResultMstrCommonDTO.pmInsHListNo" tabindex="1"/>
                    </div>
                </div>
                <!-- 작업명 -->
                <div class="field">
                    <label><bean:message key="LABEL.woName"/></label>
                    <div class="input_box">
                        <html:text property="workPmListHInsResultMstrCommonDTO.filterWkOrDesc" tabindex="10"/>
                    </div>
                </div>
                <!-- 작업일자 -->
                <div class="field">
                    <label><bean:message key="LABEL.woDate"/></label>
                    <div class="calendar_wrap">
                        <div class="input_box input_carendar">
                            <html:text property="workPmListHInsResultMstrCommonDTO.filterStartDate" tabindex="20" />
                            <p class="open_calendar"><span>날짜</span></p>
                        </div>
                        <div class="input_box input_carendar">
                            <html:text property="workPmListHInsResultMstrCommonDTO.filterEndDate" tabindex="30" />
                            <p class="open_calendar"><span>날짜</span></p>
                        </div>
                    </div>
                </div>
                <!-- 설비 -->
                <div class="field">
                    <label><bean:message key="LABEL.equipDesc"/></label>
                    <div class="input_box">
                        <html:text property="workPmListHInsResultMstrCommonDTO.filterEquipDesc" tabindex="35" />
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
                        <html:text property="workPmListHInsResultMstrCommonDTO.filterDeptDesc" tabindex="40"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 담당자 -->
                <div class="field">
                    <label><bean:message key="LABEL.manager"/></label>
                    <div class="input_box">
                        <html:text property="workPmListHInsResultMstrCommonDTO.filterEmpDesc" tabindex="50" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 법정설비여부 -->
                <div class="field">
                    <label><bean:message key="LABEL.isLawEq"/></label>
                    <div class="input_box">
                        <html:text property="workPmListHInsResultMstrCommonDTO.filterIsLawEq" tabindex="90" />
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
                        <html:text property="workPmListHInsResultMstrCommonDTO.filterMainMngName" tabindex="100" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 관리자(부) -->
                <div class="field">
                    <label><bean:message key="LABEL.subManager"/></label>
                    <div class="input_box">
                        <html:text property="workPmListHInsResultMstrCommonDTO.filterSubMngName" tabindex="110" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 작업형태  -->
                <div class="field">
                    <label><bean:message key="LABEL.pmType"/></label>
                    <div class="input_box">
                        <html:text property="workPmListHInsResultMstrCommonDTO.filterPmTypeDesc" tabindex="130" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 작업상태  -->
                <div class="field">
                    <label><bean:message key="LABEL.woStatus"/></label>
                    <div class="input_box">
                        <html:text property="workPmListHInsResultMstrCommonDTO.filterWoStatusDesc" tabindex="140" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 예방작업번호 -->
                <div class="field">
                    <label><bean:message key="LABEL.pmNo"/></label>
                    <div class="input_box">
                        <html:text property="workPmListHInsResultMstrCommonDTO.filterPmNo" tabindex="160"/>
                    </div>
                </div>     
                <!-- 작업그룹 -->
                <div class="field">
                     <label><bean:message key="LABEL.wkCtr"/></label>
                     <div class="input_box">
                        <html:text property="workPmListHInsResultMstrCommonDTO.filterWkCtrDesc" tabindex="170" />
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
                        <html:text property="workPmListHInsResultMstrCommonDTO.filterEqCtgTypeDesc" tabindex="180" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- shift  -->
                <div class="field">
                    <label><bean:message key="LABEL.shiftType"/></label>
                    <div class="input_box">
                        <html:text property="workPmListHInsResultMstrCommonDTO.filterShiftDesc" tabindex="190" />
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

