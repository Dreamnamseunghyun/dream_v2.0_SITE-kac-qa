<%--===========================================================================
 - 목록
author  kim21017
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.mawo.madaily.action.MaWoDailyListAction" %>
<%@ page import="enhance.dymos.mawo.madaily.action.MaWoDailyDetailAction" %>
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
<!--  -->
<title><bean:message key='MENU.WODAILY'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;

var deptAc;
var eqLocDescAc;
var eqCtgTypeAc;
function loadPage() 
{
	/* maWoDailyListForm.elements['maWoDailyCommonDTO.filterDeptId'].value   = loginUser.filterDeptId;
	maWoDailyListForm.elements['maWoDailyCommonDTO.filterDeptDesc'].value = loginUser.filterDeptDesc;
	
	maWoDailyListForm.elements['maWoDailyCommonDTO.filterStartDate'].value = getMinusMonth2(new Date(), -1); 
    maWoDailyListForm.elements['maWoDailyCommonDTO.filterEndDate'].value   = getToday(); */
    
    initGrid();
    
    deptAc = new autoC({"maWoDailyCommonDTO.deptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "maWoDailyCommonDTO.deptId":"dept_id"
    });
    deptAc.init();
    
    
    /** 시설위치*/
    eqLocDescAc = new autoC({"maWoDailyCommonDTO.filterEqLocDesc":"full_desc"});
      eqLocDescAc.setTable("TAEQLOC");
      eqLocDescAc.setAcConditionMap({
         "comp_no":loginUser.compNo
         });
      eqLocDescAc.setAcResultMap({
          "maWoDailyCommonDTO.filterEqLocId":"eqloc_id"
      });
      eqLocDescAc.init();
  /** 계층체계관리(종류)*/
      eqCtgTypeAc = new autoC({"maWoDailyCommonDTO.filterEqCtgDesc":"full_desc"});
      eqCtgTypeAc.setAcConditionMap({
         "comp_no":loginUser.compNo
         });
      eqCtgTypeAc.setTable("TAEQCTG");
      eqCtgTypeAc.setAcResultMap({
          "maWoDailyCommonDTO.filterEqCtgId":"eqctg_id"
      });
      eqCtgTypeAc.init();
      
      /**작업종류*/
      acSysDesc("maWoDailyCommonDTO.filterWoTypeDesc","maWoDailyCommonDTO.filterWoTypeId","WO_TYPE");
      /** 작업분류*/
      acSysDesc("maWoDailyCommonDTO.filterWorkKindDesc","maWoDailyCommonDTO.filterWorkKindId","WORK_KIND");
    
}

/*작업종류 선택후 실행*/
function afterAutoCmpt(code)
{
    if(code=="maWoDailyCommonDTO.filterWoTypeDesc")
    {
        var listType2 = maWoDailyListForm.elements['maWoDailyCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("maWoDailyCommonDTO.filterPmTypeDesc","maWoDailyCommonDTO.filterPmTypeId",listType2);
    }
}


/*작업종류 선택후 실행*/
function afterSetValue(lovType)
{
    if(lovType=="WO_TYPE")
    {
        var listType2 = maWoDailyListForm.elements['maWoDailyCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("maWoDailyCommonDTO.filterPmTypeDesc","maWoDailyCommonDTO.filterPmTypeId",listType2);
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
    var url = contextPath + "/maWoDailyList.do";

    maWoDailyListForm.elements['strutsAction'].value = '<%=MaWoDailyListAction.WO_DAILY_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maWoDailyListForm), "wodaylistId","Y");
    
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_wodaylistId)
{
	maWoDailyListForm.elements['maWoDailyCommonDTO.wodaylistId'].value = _wodaylistId;
	findGridList('ReloadRow');
	maWoDailyListForm.elements['maWoDailyCommonDTO.wodaylistId'].value = "";
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	maWoDailyListForm.elements['maWoDailyCommonDTO.wodaylistId'].value = "";	// 검색시 Tab 이동Key Clear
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
	var form = document.maWoDailyListForm;
	 
	form.elements['maWoDailyCommonDTO.wodaylistId'].value = getValueById(myGrid, selectedId, 'wodaylistId');
	goCommonTabPage(form, <%= MaWoDailyDetailAction.WO_DAILY_DETAIL_INIT %>, pageId);
}

/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('maWoDailyDetail');	
}
 
/**
 * 생성
 */
function goCreate()
{
	var param = "strutsAction="+'<%=MaWoDailyListAction.WO_DAILY_POPUP_SELECT%>';
	openLayerPopup("maWoDailyList", param);
	//createValidationCheck(myGrid, "maWoDailyDetail" , "goCreateAction");
}

function execValidation(deptId, workDate)
{
	var form = document.maWoDailyListForm;
	
    form.elements['maWoDailyCommonDTO.popupDeptId'].value = deptId;
    form.elements['maWoDailyCommonDTO.popupWorkDate'].value = workDate;
	 
	form.elements['maWoDailyCommonDTO.wodaylistId'].value = "";
	goCommonTabPage(form, <%= MaWoDailyDetailAction.WO_DAILY_DETAIL_INIT %>, "maWoDailyDetail");
}

function goCreateAction(pageId)
{
	maWoDailyListForm.elements['maWoDailyCommonDTO.wodaylistId'].value = "";
	goCommonTabPage(maWoDailyListForm, '', pageId);
}

/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	maWoDailyListForm.elements['maWoDailyCommonDTO.wodaylistId'].value = "";
    excelServerAction("maWoDailyList", maWoDailyListForm );
}

/**
 * 삭제
 */
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'wodaylistId'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	
	maWoDailyListForm.strutsAction.value = '<%=MaWoDailyListAction.WO_DAILY_LIST_DELETE%>';
	var url = contextPath + "/maWoDailyList.do";
	$.post(url,FormQueryString(maWoDailyListForm)+delArray , function(_data){
    	afterDelete();
    });
}

function afterDelete(){
	goClose('maWoDailyDetail');
 	//goSearch();
 	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
 }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maWoDailyList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maWoDailyCommonDTO.wodaylistId"/><!-- Key -->
<html:hidden property="maWoDailyCommonDTO.deptId"/>
<html:hidden property="maWoDailyCommonDTO.popupDeptId"/>
<html:hidden property="maWoDailyCommonDTO.popupWorkDate"/>
<html:hidden property="maWoDailyCommonDTO.filterEqLocId"/>
<html:hidden property="maWoDailyCommonDTO.filterEqCtgId"/>
<html:hidden property="maWoDailyCommonDTO.filterWoTypeId"/>
<html:hidden property="maWoDailyCommonDTO.filterPmTypeId"/>
<html:hidden property="maWoDailyCommonDTO.filterWorkKindId"/>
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
					<label><bean:message key="LABEL.woDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="maWoDailyCommonDTO.startDate" tabindex="10" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="maWoDailyCommonDTO.endDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
                <!-- 부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="maWoDailyCommonDTO.deptDesc" tabindex="40"
							onkeydown="validationKeyDown('maWoDailyCommonDTO.deptDesc', 'maWoDailyCommonDTO.deptId');"/>
						<p class="open_spop"><a href="javascript:lovDept('maWoDailyCommonDTO.deptId', '', 'maWoDailyCommonDTO.deptDesc');"><span>조회</span></a></p>
					</div>
				</div>
				<!-- 작업분류  -->
                <div class="field">
                    <label><bean:message key="LABEL.workKind"/></label>
                    <div class="input_box">
                        <html:text property="maWoDailyCommonDTO.filterWorkKindDesc" tabindex="35"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 시설위치  -->
                <div class="field">
                    <label><bean:message key="LABEL.location"/></label>
                    <div class="input_box">
                        <html:text property="maWoDailyCommonDTO.filterEqLocDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                  <!-- 계층체계관리(종류)  -->
                <div class="field">
                    <label><bean:message key="MENU.EQCTG"/></label>
                    <div class="input_box">
                        <html:text property="maWoDailyCommonDTO.filterEqCtgDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                 <!-- 작업종류  -->
                <div class="field">
                    <label><bean:message key="LABEL.woType"/></label>
                    <div class="input_box">
                        <html:text property="maWoDailyCommonDTO.filterWoTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                 <!-- 작업형태  -->
                <div class="field">
                    <label><bean:message key="LABEL.pmType"/></label>
                    <div class="input_box">
                        <html:text property="maWoDailyCommonDTO.filterPmTypeDesc" tabindex="45"/>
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