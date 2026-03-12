<%--===========================================================================
시설목록 - 목록
author euna0207
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.kpi.equip.action.KacKpiEquipAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<title><bean:message key="PAGE.kacKpiEquipList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">

var myGrid;
var selectedId, selectedInd;
var eqLocDescAc;
/** 자동완성 변수 */
function loadPage() 
{
	_fromDate = getYear()+"0101";
	kacKpiEquipForm.elements['kacKpiEquipDTO.filterEqLocId'].value = loginUser.eqLocId;
	kacKpiEquipForm.elements['kacKpiEquipDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
	kacKpiEquipForm.elements['kacKpiEquipDTO.filterFromDate'].value = dataToDate(_fromDate);
	kacKpiEquipForm.elements['kacKpiEquipDTO.filterToDate'].value = getToday();
	
	var _startDate = kacKpiEquipForm.elements['kacAssetSyntSaftyeqDTO.filterFromDate'].value;
	var _endDate = kacKpiEquipForm.elements['kacAssetSyntSaftyeqDTO.filterToDate'].value;
	var _eqLocId = kacKpiEquipForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocId'].value;
	var _eqLocDesc = kacKpiEquipForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocDesc'].value;
	
	if(_startDate != '')
	{
		_startDate = _startDate + "01";
		kacKpiEquipForm.elements['kacKpiEquipDTO.filterFromDate'].value = dataToDate(_startDate);
	}
	if(_startDate != '')
	{
		_endDate = _endDate + "31";
		kacKpiEquipForm.elements['kacKpiEquipDTO.filterToDate'].value = dataToDate(_endDate);
	}
	if(_eqLocId != '')
	{
		kacKpiEquipForm.elements['kacKpiEquipDTO.filterEqLocId'].value = _eqLocId;
		kacKpiEquipForm.elements['kacKpiEquipDTO.filterEqLocDesc'].value = _eqLocDesc;
	}
	
    eqLocDescAc = new autoC({"kacKpiEquipDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
  	   "comp_no":loginUser.compNo
  	   });
    eqLocDescAc.setKeyName("kacKpiEquipDTO.filterEqLocId");
    eqLocDescAc.setAcResultMap({
        "kacKpiEquipDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    initGrid();
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        selectedId = rowId;
		selectedInd = columnId;
    	goOpen();
    });
	myGrid.setImageSize(1,1);
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); 
    myGrid.init();
    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/kacKpiEquipList.do";
    kacKpiEquipForm.elements['strutsAction'].value = '<%=KacKpiEquipAction.KPIEQUIP_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(kacKpiEquipForm), "EQUIPID","Y");
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	kacKpiEquipForm.elements['kacKpiEquipDTO.equipId'].value = "";	// 검색시 Tab 이동Key Clear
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
	kacKpiEquipForm.elements['kacKpiEquipDTO.equipId'].value = getValueById(myGrid, selectedId, 'EQUIPID');
	kacKpiEquipForm.elements['kacKpiEquipDTO.eqLocId'].value = getValueById(myGrid, selectedId, 'EQLOCID');
	goCommonTabPage(kacKpiEquipForm, <%= KacKpiEquipAction.KPIEQUIP_DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('kacKpiEquipDetail');
}

/**
 * 엑셀 다운.
 */
 function goExcel()
 {
	 kacKpiEquipForm.elements['kacKpiEquipDTO.equipId'].value = "";	
	 excelServerAction("kacKpiEquipList", kacKpiEquipForm );  
 }
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/kacKpiEquipList">
<html:hidden property="strutsAction"/>
<html:hidden property="kacAssetSyntSaftyeqDTO.filterToDate"/>
<html:hidden property="kacAssetSyntSaftyeqDTO.filterFromDate"/>
<html:hidden property="kacAssetSyntSaftyeqDTO.filterEqLocId"/>
<html:hidden property="kacAssetSyntSaftyeqDTO.filterEqLocDesc"/>
<html:hidden property="kacKpiEquipDTO.filterEqLocId"/>
<html:hidden property="kacKpiEquipDTO.equipId"/>
<html:hidden property="kacKpiEquipDTO.eqLocId"/>
<html:hidden property="kacKpiEquipDTO.eqLocDesc"/>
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
                   <!-- 시설위치  -->   
                   <div class="field">
                        <label><bean:message key="LABEL.location"/></label>
                        <div class="input_box">
                           <html:text property="kacKpiEquipDTO.filterEqLocDesc" tabindex="30"/>
                            <p class="open_spop">
                                <a>
                                    <span>조회</span>
                                </a>
                            </p>
                      </div>
                   </div> 
				<!-- 조회조건 -->
				<div class="field">
				    <label><bean:message key="LABEL.searchOption"/></label>
					<div class="calendar_wrap">
				    	<div class="input_box input_carendar">
				       		 <html:text property="kacKpiEquipDTO.filterFromDate" tabindex="30" />
				    		<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
				    		<html:text property="kacKpiEquipDTO.filterToDate" tabindex="40" />
							<p class="open_calendar"><span>날짜</span></p>
				    	</div>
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