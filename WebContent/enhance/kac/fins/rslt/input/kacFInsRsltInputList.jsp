<%--===========================================================================
비행검사결과입력 - 목록
author  gnhan
version $Id: kacFInsRsltInputList.jsp,v 1.1 2024/12/04 09:45:27 gnhan Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="enhance.kac.fins.rslt.action.KacFInsRsltInputListAction" %>
<%@ page import="enhance.kac.fins.rslt.action.KacFInsRsltInputDetailAction" %>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 비행검사결과입력 -->
<title><bean:message key='PAGE.kacFInsRsltInputList'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;
/** 자동완성 변수 */
var equipDescAc;
var flyinsTypeAc;

function loadPage() 
{
	initGrid();
	
	setFunction();
}

function setFunction()
{
    equipDescAc = new autoC({"kacFInsRsltInputListDTO.filterEquipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   ,"CUSTOM":"EQ_STATUS IN('R','S')"
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
        "kacFInsRsltInputListDTO.filterEquipId":"equip_id"
    });
    equipDescAc.init();
    
    //검사구분
    flyinsTypeAc = new autoC({"kacFInsRsltInputListDTO.filterFlyinsTypeDesc":"description"});
    flyinsTypeAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       ,"dir_type":"FLYINS_TYPE"
       });
    flyinsTypeAc.setTable("TACDUSRD");
    flyinsTypeAc.setKeyName("kacFInsRsltInputListDTO.filterFlyinsTypeId");
    flyinsTypeAc.setAcResultMap({
        "kacFInsRsltInputListDTO.filterFlyinsTypeId":"cdusrd_no"
    });
    flyinsTypeAc.init();
}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goOpen(rowId);
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox");}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(_sheetAction)
{
    var url = contextPath + "/kacFInsRsltInputList.do";
    kacFInsRsltInputListForm.elements['strutsAction'].value = '<%=KacFInsRsltInputListAction.LIST_FIND%>';
    doGridAction(_sheetAction, myGrid, "gridbox", url, FormQueryString(kacFInsRsltInputListForm), "FLYINSHDRID","Y");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_flyinshdrId)
{
	kacFInsRsltInputListForm.elements['kacFInsRsltInputListDTO.flyinshdrId'].value = _flyinshdrId;
	findGridList('ReloadRow');
	kacFInsRsltInputListForm.elements['kacFInsRsltInputListDTO.flyinshdrId'].value = "";
	kacFInsRsltInputListForm.elements['kacFInsRsltCommonDTO.flyinshdrId'].value = "";
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	if(checkValidation()) return;
	
	kacFInsRsltInputListForm.elements['kacFInsRsltInputListDTO.flyinshdrId'].value = "";	// 검색시 Tab 이동Key Clear
    findGridList('Search');
}


/**
* Tab 이동시 호출
*/
function goTabPage(_pageId)
{
   tabValidationCheck(myGrid, _pageId, "goTabPageAction");
}

function goTabPageAction(_pageId, _selectedId)
{
	var form = document.kacFInsRsltInputListForm;

	form.elements['kacFInsRsltCommonDTO.flyinshdrId'].value = getValueById(myGrid, _selectedId,'FLYINSHDRID');
	goCommonTabPage(kacFInsRsltInputListForm, '<%=KacFInsRsltInputDetailAction.DETAIL_INIT%>', _pageId);
	
	kacFInsRsltInputListForm.elements['kacFInsRsltCommonDTO.flyinshdrId'].value = "";
}

/**
 * 상세열기
 */
 function goOpen(rowId){
	 goTabPage('kacFInsRsltInputDetail');
}

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "kacFInsRsltInputDetail" , "goCreateAction");
}
  
function goCreateAction(_pageId)
{
	kacFInsRsltInputListForm.elements['kacFInsRsltInputListDTO.flyinshdrId'].value = "";
	goCommonTabPage(kacFInsRsltInputListForm, '', _pageId);
}

/**
  * 삭제
*/
function goDelete()
{
	var delArray = getDeletRows(myGrid, 'isDelCheck', 'FLYINSHDRID'); //Grid, check box column seq, pk column seq
	
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	
	kacFInsRsltInputListForm.strutsAction.value = '<%=KacFInsRsltInputListAction.LIST_DELETE%>';
	
	var url = contextPath + "/kacFInsRsltInputList.do";
	
	$.post(url,FormQueryString(kacFInsRsltInputListForm)+delArray , function(_data){
    	afterDelete();
    });
}

function afterDelete()
{
	goClose('kacFInsRsltInputDetail');
	
	goSearch();
	
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/kacFInsRsltInputList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="kacFInsRsltCommonDTO.flyinshdrId"/>
<html:hidden property="kacFInsRsltInputListDTO.flyinshdrId"/>
<html:hidden property="kacFInsRsltInputListDTO.filterFlyinsTypeId"/>
<html:hidden property="kacFInsRsltInputListDTO.filterEquipId"/>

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
				<!-- 검사일자 -->
				<div class="field">
					<label><bean:message key="LABEL.calDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="kacFInsRsltInputListDTO.filterStartDate" tabindex="10" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="kacFInsRsltInputListDTO.filterEndDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 검사구분  -->
				<div class="field">
					<label><bean:message key="LABEL.calType"/></label>
					<div class="input_box">
						<html:text property="kacFInsRsltInputListDTO.filterFlyinsTypeDesc" tabindex="20"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 시설 -->
				<div class="field">
					<label><bean:message key="LABEL.equipment"/></label>
					<div class="input_box">
						<html:text property="kacFInsRsltInputListDTO.filterEquipDesc" tabindex="30"/>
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
		<div class="article_box" id="listBox">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:270px; background-color:white;"></div>
			</div>
		</div>
	 </div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>