<%--===========================================================================
비행검사 - 목록
author  kim21017
version $Id: workFinsList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.fins.action.WorkFinsListAction" %>
<%@ page import="enhance.kac.fins.action.WorkFinsDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 제목-->
<title><bean:message key="MENU.WORKFINS"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;
/** 자동완성 변수 */
var eqLocDescAc;
var deptAc;
var equipAc;
var examUserAc;
function loadPage() 
{
    initGrid();
    

    //workFinsListForm.elements['workFinsCommonDTO.filterStartDate'].value   = getMinusDay(30);
    //workFinsListForm.elements['workFinsCommonDTO.filterEndDate'].value   = getToday();
    workFinsListForm.elements['workFinsCommonDTO.filterDeptId'].value   = loginUser.filterDeptId;
    workFinsListForm.elements['workFinsCommonDTO.filterDeptDesc'].value   = loginUser.filterDeptDesc;

    
	eqLocDescAc = new autoC({"workFinsCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setAcResultMap({
        "workFinsCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    
    deptAc = new autoC({"workFinsCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "workFinsCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    // 설비 자동완성 
    equipAc = new autoC({"workFinsCommonDTO.filterEquipDesc":"description"});
    equipAc.setTable("TAEQUIPMENT");
    equipAc.setKeyName("workFinsCommonDTO.filterEquipId");
    equipAc.setAcResultMap({
        "workFinsCommonDTO.filterEquipId":"equip_id"
    });
    equipAc.init();
    
    
    //acSysDesc("workFinsCommonDTO.filterPtPrListStatusDesc","workFinsCommonDTO.filterPtPrListStatusId","PTPRLIST_STATUS");

    examUserAc = new autoC({"workFinsCommonDTO.filterExamByDesc":"emp_name"});
    examUserAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    examUserAc.setTable("TAUSER");
    examUserAc.setAcResultMap({
        "workFinsCommonDTO.filterExamBy":"user_id"
    });
    examUserAc.init();
    
    acSysDesc("workFinsCommonDTO.filterFinsStatusDesc","workFinsCommonDTO.filterFinsStatus","FINSLST_STATUS");
    acSysDesc("workFinsCommonDTO.isPlanDateModified","workFinsCommonDTO.isPlanDateModified","IS_USE");
    
}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,20);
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
    var url = contextPath + "/workFinsList.do";
    workFinsListForm.elements['strutsAction'].value = '<%=WorkFinsListAction.BUY_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workFinsListForm), "FINSLSTID","Y");

}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	workFinsListForm.elements['workFinsCommonDTO.finslstId'].value = "";	// 검색시 Tab 이동Key Clear
	
    findGridList('Search', '<%=WorkFinsListAction.BUY_LIST_FIND%>');   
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
	workFinsListForm.elements['workFinsCommonDTO.finslstId'].value = getValueById(myGrid, selectedId,'FINSLSTID');
	workFinsListForm.elements['workFinsCommonDTO.eqlocId'].value = getValueById(myGrid, selectedId,'EQLOCID');
	
	goCommonTabPage(workFinsListForm, <%= WorkFinsDetailAction.BUY_DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_finslstId)
{
	workFinsListForm.elements['workFinsCommonDTO.finslstId'].value = _finslstId;
	findGridList('ReloadRow');
	workFinsListForm.elements['workFinsCommonDTO.finslstId'].value = "";
}
/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('workFinsDetail');	
}

 /**
  * 생성
  */
function goCreate()
{
	createValidationCheck(myGrid, "workFinsDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	workFinsListForm.elements['workFinsCommonDTO.finslstId'].value = "";
	goCommonTabPage(workFinsListForm, '', pageId);
}


/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	workFinsListForm.elements['workFinsCommonDTO.finslstId'].value = "";
    excelServerAction("workFinsList", workFinsListForm );
}

/**
 * 삭제
 */
function goDelete(){
	
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'FINSLSTID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	workFinsListForm.strutsAction.value = '<%=WorkFinsListAction.BUY_LIST_DELETE%>';
	var url = contextPath + "/workFinsList.do";
	
    $.post(url,FormQueryString(workFinsListForm)+delArray , function(_data){
    	afterDelete();
    });
}

  
function afterDelete(){
	goClose('workFinsDetail');
	goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
 }
 
//비행검사보고
function goPdf(){
  
  var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'FINSLSTID'); //Grid, check box column seq, pk column seq
  if(typeof selArray == "undefined"){
      alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
      return;
  }
  
  var selectArray = selArray.substring(1,selArray.length).split("&");
  var selectStr='';
  for(var i=0; i<selectArray.length;i++){
      selectStr +=","+selectArray[i].split("=")[1];
  }
  
  openUbiReport("fIns", "compNo="+loginUser.compNo+"&finslstId="+selectStr);
}
 
 

//비행검사수검일지
function goWopdf(){

var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'FINSLSTID'); //Grid, check box column seq, pk column seq
if(typeof selArray == "undefined"){
    alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
    return;
}

var selectArray = selArray.substring(1,selArray.length).split("&");
var selectStr='';
for(var i=0; i<selectArray.length;i++){
    selectStr +=","+selectArray[i].split("=")[1];
}

openUbiReport("planeReport", "compNo="+loginUser.compNo+"&finslstId="+selectStr);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workFinsList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workFinsCommonDTO.filterDeptId"/>
<html:hidden property="workFinsCommonDTO.filterEquipId"/>
<html:hidden property="workFinsCommonDTO.filterEqLocId"/>
<html:hidden property="workFinsCommonDTO.filterExamBy"/>
<html:hidden property="workFinsCommonDTO.finslstId"/>
<html:hidden property="workFinsCommonDTO.eqlocId"/>
<html:hidden property="workFinsCommonDTO.filterFinsStatus"/>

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
		<div class="article_box" >
			<div class="form_box">
				<!-- 비행검사명 -->
				<div class="field">
					<label><bean:message key="LABEL.finsDesc"/></label>
					<div class="input_box">
						<html:text property="workFinsCommonDTO.filterFinsDesc" tabindex="40"/>
					</div>
				</div>
				<!-- 항공기기종 -->
				<div class="field">
					<label><bean:message key="LABEL.finsType"/></label>
					<div class="input_box">
						<html:text property="workFinsCommonDTO.filterFinsType" tabindex="40"/>
					</div>
				</div>
				<!-- 시설명 -->
                <div class="field">
                    <label><bean:message key="LABEL.fEquipDesc"/></label>
                    <div class="input_box">
                        <html:text property="workFinsCommonDTO.filterEquipDesc" tabindex="30"/>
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
						<html:text property="workFinsCommonDTO.filterDeptDesc" tabindex="10"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 시설위치 -->
                <div class="field">
                    <label><bean:message key="LABEL.fEqLocDesc"/></label>
                    <div class="input_box">
                        <html:text property="workFinsCommonDTO.filterEqLocDesc" tabindex="40"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
				<!-- 수검자 -->
				<div class="field">
					<label><bean:message key="LABEL.examBy"/></label>
					<div class="input_box">
						<html:text property="workFinsCommonDTO.filterExamByDesc" tabindex="90"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 수검일자 -->
				<div class="field">
					<label><bean:message key="LABEL.examDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="workFinsCommonDTO.filterStartDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="workFinsCommonDTO.filterEndDate" tabindex="30" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 비행검사상태 -->
                <div class="field">
                    <label><bean:message key="LABEL.finsStatus"/></label>
                    <div class="input_box">
                        <html:text property="workFinsCommonDTO.filterFinsStatusDesc" tabindex="95"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
				<!-- 검사예정일변경여부 -->
                <div class="field">
                    <label><bean:message key="LABEL.isPlanDateModified"/></label>
                    <div class="input_box">
                        <html:text property="workFinsCommonDTO.isPlanDateModified" tabindex="100"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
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
		<div class="article_box" >
			<div class="grid_area">
				<div id="gridbox" style="height:270px; background-color:white;"></div>		
			</div>			
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>


