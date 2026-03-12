<%--===========================================================================
radioIntrList
author  kim21017
version $Id: radioIntrList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.radio.intr.action.RadioIntrListAction" %>
<%@ page import="dream.radio.intr.action.RadioIntrDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 전파혼신보고 -->
<title><bean:message key='MENU.RADIOINTR'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
//그리드명
var myGrid;

/** 자동완성 변수 */

var eqLocAc;
var equipAc;


function loadPage() 
{
    if(loginUser.eqLocId!='null'){
    	radioIntrListForm.elements['radioIntrCommonDTO.filterEqlocId'].value = loginUser.eqLocId;
    	radioIntrListForm.elements['radioIntrCommonDTO.filterEqlocDesc'].value = loginUser.eqLocDesc;
	}
    
    initGrid();
   
    //위치 자동완성
    eqLocAc = new autoC({"radioIntrCommonDTO.filterEqlocDesc":"full_desc"});
    eqLocAc.setTable("TAEQLOC");
    eqLocAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
   eqLocAc.setAcResultMap({
        "radioIntrCommonDTO.filterEqlocId":"eqloc_id"
    });
   eqLocAc.init();
    //피혼신국 자동완성
    equipAc = new autoC({"radioIntrCommonDTO.filterEquipDesc":"description"});
    equipAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    equipAc.setTable("TAEQUIPMENT");
    equipAc.setAcResultMap({
        "radioIntrCommonDTO.filterEquipId":"equip_id"
    });
    equipAc.init();
   
  	//전파혼신상태
    acSysDesc("radioIntrCommonDTO.filterRadiointrmngStatusDesc","radioIntrCommonDTO.filterRadiointrmngStatus","RADIOINTRMNG_STATUS");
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
    var url = contextPath + "/radioIntrList.do";
    radioIntrListForm.elements['strutsAction'].value = '<%=RadioIntrListAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(radioIntrListForm), "RADIOINTRMNGID","Y");

}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_radiointrmngId)
{
	radioIntrListForm.elements['radioIntrCommonDTO.radiointrmngId'].value = _radiointrmngId;
	findGridList('ReloadRow');
	radioIntrListForm.elements['radioIntrCommonDTO.radiointrmngId'].value = "";
}

function goSearch()
{
	radioIntrListForm.elements['radioIntrCommonDTO.radiointrmngId'].value = "";	// 검색시 Tab 이동Key Clear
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
	radioIntrListForm.elements['radioIntrCommonDTO.radiointrmngId'].value =  getValueById(myGrid, selectedId,'RADIOINTRMNGID');  
	goCommonTabPage(radioIntrListForm, <%= RadioIntrDetailAction.DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('radioIntrDetail');
}

/**
 * 생성
 */
function goCreate()
{
    createValidationCheck(myGrid, "radioIntrDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	radioIntrListForm.elements['radioIntrCommonDTO.radiointrmngId'].value = "";
    goCommonTabPage(radioIntrListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'RADIOINTRMNGID'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

    radioIntrListForm.strutsAction.value = '<%=RadioIntrListAction.LIST_DELETE%>';
    var url = contextPath + "/radioIntrList.do";
    
    $.post(url,FormQueryString(radioIntrListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('radioIntrDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

/**
 * Excel Export
 */
function goExcel()
{
	radioIntrListForm.elements['radioIntrCommonDTO.radiointrmngId'].value = "";
	excelServerAction("radioIntrList", radioIntrListForm );  
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/radioIntrList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="radioIntrCommonDTO.radiointrmngId"/><!-- Key -->
<html:hidden property="radioIntrCommonDTO.filterRadiointrmngStatus"/>
<html:hidden property="radioIntrCommonDTO.filterEquipid"/>
<html:hidden property="radioIntrCommonDTO.filterEqlocId"/>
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
				<!-- 피혼신국명 -->
				<div class="field">
					<label><bean:message key="LABEL.radioEquipDesc"/></label>
					<div class="input_box">
						<html:text property="radioIntrCommonDTO.filterEquipDesc" tabindex="10"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 전파혼신상태 -->
				<div class="field">
					<label><bean:message key="LABEL.radiointrmngStatus"/></label>
					<div class="input_box">
						<html:text property="radioIntrCommonDTO.filterRadiointrmngStatusDesc" tabindex="15"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 주파수 -->
				<div class="field">
					<label><bean:message key="LABEL.frequency"/></label>
					<div class="input_box">
						<html:text property="radioIntrCommonDTO.filterFreq" tabindex="20"/>
					</div>
				</div>
				<!-- 위치 -->
				<div class="field">
					<label><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="radioIntrCommonDTO.filterEqlocDesc" tabindex="25"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 혼신발생일자 -->
				<div class="field">
						<label><bean:message key="LABEL.intrDate"/></label>
						<div class="calendar_wrap">
							<div class="input_box input_carendar">
								<html:text property="radioIntrCommonDTO.filterIntrStartDate" tabindex="30" />
								<p class="open_calendar"><span>날짜</span></p>
							</div>
							<div class="input_box input_carendar">
								<html:text property="radioIntrCommonDTO.filterIntrEndDate" tabindex="40" />
								<p class="open_calendar"><span>날짜</span></p>
							</div>
						</div>
					</div>
				<!-- 조사결과 -->
				<div class="field">
					<label><bean:message key="LABEL.insResult"/></label>
					<div class="input_box">
						<html:text property="radioIntrCommonDTO.filterInsResult" tabindex="50"/>
					</div>
				</div>
				<!-- 추진경위 -->
				<div class="field">
					<label><bean:message key="LABEL.insReason"/></label>
					<div class="input_box">
						<html:text property="radioIntrCommonDTO.filterInsReason" tabindex="60"/>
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