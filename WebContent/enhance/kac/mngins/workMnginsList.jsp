<%--===========================================================================
관리검사 - 목록
author  kim21017
version $Id: workMnginsList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.mngins.action.WorkMnginsListAction" %>
<%@ page import="enhance.kac.mngins.action.WorkMnginsDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 제목-->
<title><bean:message key="MENU.WORKMNGINS"/></title>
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
    

/*     workMnginsListForm.elements['workMnginsCommonDTO.filterStartDate'].value   = getMinusDay(30);
    workMnginsListForm.elements['workMnginsCommonDTO.filterEndDate'].value   = getToday();
    workMnginsListForm.elements['workMnginsCommonDTO.filterDeptId'].value   = loginUser.filterDeptId;
    workMnginsListForm.elements['workMnginsCommonDTO.filterDeptDesc'].value   = loginUser.filterDeptDesc; */

    
	eqLocDescAc = new autoC({"workMnginsCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setAcResultMap({
        "workMnginsCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    
    deptAc = new autoC({"workMnginsCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "workMnginsCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    // 설비 자동완성 
    equipAc = new autoC({"workMnginsCommonDTO.filterEquipDesc":"description"});
    equipAc.setTable("TAEQUIPMENT");
    equipAc.setKeyName("workMnginsCommonDTO.filterEquipId");
    equipAc.setAcResultMap({
        "workMnginsCommonDTO.filterEquipId":"equip_id"
    });
    equipAc.init();
    
    
    //acSysDesc("workMnginsCommonDTO.filterPtPrListStatusDesc","workMnginsCommonDTO.filterPtPrListStatusId","PTPRLIST_STATUS");

    examUserAc = new autoC({"workMnginsCommonDTO.filterExamByDesc":"emp_name"});
    examUserAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    examUserAc.setTable("TAUSER");
    examUserAc.setAcResultMap({
        "workMnginsCommonDTO.filterExamBy":"user_id"
    });
    examUserAc.init();
    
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
    var url = contextPath + "/workMnginsList.do";
    workMnginsListForm.elements['strutsAction'].value = '<%=WorkMnginsListAction.BUY_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workMnginsListForm), "MNGINSLSTID","Y");

}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	workMnginsListForm.elements['workMnginsCommonDTO.mngInsLstId'].value = "";	// 검색시 Tab 이동Key Clear
    findGridList('Search', '<%=WorkMnginsListAction.BUY_LIST_FIND%>');   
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
	workMnginsListForm.elements['workMnginsCommonDTO.mngInsLstId'].value = getValueById(myGrid, selectedId,'MNGINSLSTID');
	workMnginsListForm.elements['workMnginsCommonDTO.eqlocId'].value = getValueById(myGrid, selectedId,'EQLOCID');

	goCommonTabPage(workMnginsListForm, <%= WorkMnginsDetailAction.BUY_DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_mngInsLstId)
{
	workMnginsListForm.elements['workMnginsCommonDTO.mngInsLstId'].value = _mngInsLstId;
	findGridList('ReloadRow');
	workMnginsListForm.elements['workMnginsCommonDTO.mngInsLstId'].value = "";
}
/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('workMnginsDetail');	
}

 /**
  * 생성
  */
function goCreate()
{
	createValidationCheck(myGrid, "workMnginsDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	workMnginsListForm.elements['workMnginsCommonDTO.mngInsLstId'].value = "";
	goCommonTabPage(workMnginsListForm, '', pageId);
}


/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	workMnginsListForm.elements['workMnginsCommonDTO.mngInsLstId'].value = "";
    excelServerAction("workMnginsListForm", workMnginsListForm );
}

/**
 * 삭제
 */
function goDelete(){
	
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'MNGINSLSTID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	workMnginsListForm.strutsAction.value = '<%=WorkMnginsListAction.BUY_LIST_DELETE%>';
	var url = contextPath + "/workMnginsList.do";
	
    $.post(url,FormQueryString(workMnginsListForm)+delArray , function(_data){
    	afterDelete();
    });
}

  
function afterDelete(){
	goClose('workMnginsDetail');
	goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
 }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workMnginsList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workMnginsCommonDTO.filterEquipId"/>
<html:hidden property="workMnginsCommonDTO.filterDeptId"/>
<html:hidden property="workMnginsCommonDTO.filterEqLocId"/>
<html:hidden property="workMnginsCommonDTO.filterMngInsStatusId"/>
<html:hidden property="workMnginsCommonDTO.filterMngInsLstStatusId"/>
<html:hidden property="workMnginsCommonDTO.mngInsLstId"/>
<html:hidden property="workMnginsCommonDTO.eqlocId"/>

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
				<!-- 검사명 -->
				<div class="field">
					<label><bean:message key="LABEL.mngDesc"/></label>
					<div class="input_box">
						<html:text property="workMnginsCommonDTO.filterMnginsDesc" tabindex="10"/>
					</div>
				</div>
				<!-- 관련규정 -->
				<div class="field">
					<label><bean:message key="LABEL.regulation"/></label>
					<div class="input_box">
						<html:text property="workMnginsCommonDTO.filterRegulation" tabindex="20"/>
					</div>
				</div>
				<!-- 시설명 -->
                <div class="field">
                    <label><bean:message key="LABEL.fEquipDesc"/></label>
                    <div class="input_box">
                        <html:text property="workMnginsCommonDTO.filterEquipDesc" tabindex="30"/>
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
						<html:text property="workMnginsCommonDTO.filterDeptDesc" tabindex="40"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 시설위치 -->
                <div class="field">
                    <label><bean:message key="LABEL.fEqLocDesc"/></label>
                    <div class="input_box">
                        <html:text property="workMnginsCommonDTO.filterEqLocDesc" tabindex="50"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
				<!-- 종결여부 -->
				<div class="field">
					<label><bean:message key="LABEL.mngInsStatus"/></label>
					<div class="input_box">
						<html:text property="workMnginsCommonDTO.filterMngInsStatus" tabindex="60" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 관리검사상태 -->
				<div class="field">
					<label><bean:message key="LABEL.mngInslstStatus"/></label>
					<div class="input_box">
						<html:text property="workMnginsCommonDTO.filterMngInsLstStatus" tabindex="70" />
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