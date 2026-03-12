<%--===========================================================================
점검결과추가 Popup
author  youngjoo38
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ page import="enhance.kac.rpt.rins.edit.rpt.action.LovKacRptRinsEditRptListAction"%>
<html>
<head>
<!-- 표준점검항목 검색 -->
<title><bean:message key="PAGE.lovKacRptRinsEditRptList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- ########## page 상단 공통 : 모든 페이지 적용 ########## --> 

<script language="javascript">
<!--//

//그리드명
var myGrid;
var equipAc;
function loadPage() 
{
	
	var param = JSON.parse(M$("param").value);
	if(typeof param.zinsupdrpt_id != "undefined") lovKacRptRinsEditRptListForm.elements['lovKacRptRinsEditRptListDTO.zinsUpdRptId'].value = param.zinsupdrpt_id;
	if(typeof param.emp_id != "undefined") lovKacRptRinsEditRptListForm.elements['lovKacRptRinsEditRptListDTO.filterUpdById'].value = param.emp_id;
	if(typeof param.emp_name != "undefined") lovKacRptRinsEditRptListForm.elements['lovKacRptRinsEditRptListDTO.filterUpdByDesc'].value = param.emp_name;
	if(typeof param.pm_kind != "undefined") {
		lovKacRptRinsEditRptListForm.elements['lovKacRptRinsEditRptListDTO.filterPmTypeId'].value = param.pm_kind;
		lovKacRptRinsEditRptListForm.elements['lovKacRptRinsEditRptListDTO.filterPmTypeDesc'].value = getSysCodeDesc("PM_KIND", param.pm_kind);
	}

	initGrid();
	
	// 설비 자동완성 
    equipAc = new autoC({"lovKacRptRinsEditRptListDTO.filterEquipDesc":"description"});
    equipAc.setTable("TAEQUIPMENT");
    equipAc.setKeyName("lovKacRptRinsEditRptListDTO.filterEquipId");
    equipAc.setAcResultMap({
        "lovKacRptRinsEditRptListDTO.filterEquipId":"equip_id"
    });
    equipAc.init();
    
  	//사원 자동완성
    empAc = new autoC({"lovKacRptRinsEditRptListDTO.filterUpdByDesc":"emp_name"});
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "lovKacRptRinsEditRptListDTO.filterUpdById":"emp_id"
    });
    empAc.setKeyName("lovKacRptRinsEditRptListDTO.filterUpdById");
    empAc.init();
    
    //점검구분 자동완성
    acSysDesc("lovKacRptRinsEditRptListDTO.filterPmTypeDesc","lovKacRptRinsEditRptListDTO.filterPmTypeId","PM_KIND");
}

/**
 * 그리드 초기화
 */
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
		
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowDblClicked",function(rowId, columnId){
		goConfirm();
	});

	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();
	setHeader(myGrid, "gridbox", "", "lovKacRptRinsEditRptList"); // grid, grid id
}


/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
	var form = document.lovKacRptRinsEditRptListForm;	
	form.strutsAction.value = '<%=LovKacRptRinsEditRptListAction.LOV_STD_CHECK_RESULT_RPT_AC_FIND%>';
	var url = contextPath + "/lovKacRptRinsEditRptList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(lovKacRptRinsEditRptListForm),"PMINSLISTID", "Y");
}

function goSelect(){
	goConfirm();
}

/**
 * 확인
 */
function goConfirm()
{	
	var selArray = getSelectRows(myGrid, 'ISDELCHECK','ZPMINSLISTID');

	var url = contextPath + "/lovKacRptRinsEditRptList.do";

	var form = document.lovKacRptRinsEditRptListForm;	
	form.strutsAction.value = '<%=LovKacRptRinsEditRptListAction.LOV_STD_CHECK_RESULT_RPT_INSERT%>';
    $.post(url,FormQueryString(lovKacRptRinsEditRptListForm)+selArray, function(_data){
    	var ifm = getIframeContent();
    	if(typeof ifm.goSearch =="function")ifm.goSearch();
    	
    	closeLayerPopup(this);
    });
}

/**
 * 검색
 */
function goSearch()
{
    findGridList('Search');
}

function goClose()
{
	closeLayerPopup(this);
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<!-- searchbox 박스 Line -->
<html:form action="/lovKacRptRinsEditRptList" >
	
<html:hidden property="currentPageId"/>
<html:hidden property="keyCode" />
<html:hidden property="chName" />
<html:hidden property="resultCol" />
<html:hidden property="multiSelect"/>
<html:hidden property="codeType" />
<html:hidden property="param" />
<html:hidden property="label" />
<html:hidden property="title" />
<html:hidden property="lovKacRptRinsEditRptListDTO.filterPmTypeId"/>
<html:hidden property="lovKacRptRinsEditRptListDTO.filterEquipId"/>
<html:hidden property="lovKacRptRinsEditRptListDTO.filterUpdById"/>
<html:hidden property="lovKacRptRinsEditRptListDTO.zinsUpdRptId"/>

		<html:hidden property="strutsAction" />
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
					<div class="b_line"></div> 
                    <div class="fb_group1">
                    </div>
				</div>
			</div><!--sheader_box end-->
			<div class="article_box">
				<div class="form_box">
					<!-- 작업형태 -->
					<div class="field">
						<label class="check"><bean:message key="LABEL.pmTypeDesc"/></label>
                        <div class="input_read">
    						<html:text property="lovKacRptRinsEditRptListDTO.filterPmTypeDesc" tabindex="50" readonly="true"/>
   						</div>
					</div>
					<!-- 점검일자 -->
					<div class="field">
						<label><bean:message key="LABEL.inspectDate"/></label>
						<div class="calendar_wrap">
							<div class="input_box input_carendar">
								<html:text property="lovKacRptRinsEditRptListDTO.filterFromInspectDate" tabindex="20" />
								<p class="open_calendar"><span>날짜</span></p>
							</div>
							<div class="input_box input_carendar">
								<html:text property="lovKacRptRinsEditRptListDTO.filterToInspectDate" tabindex="30" />
								<p class="open_calendar"><span>날짜</span></p>
							</div>
						</div>
					</div>
					<!-- 점검번호 -->
					<div class="field">
						<label><bean:message key="LABEL.Z180.1009"/></label>
						    <div class="input_box">
							<html:text property="lovKacRptRinsEditRptListDTO.filterPminslistId" tabindex="10" />
						</div>
					</div>
					<!-- 점검명 -->
					<div class="field">
						<label><bean:message key="LABEL.pmDesc"/></label>
						    <div class="input_box">
							<html:text property="lovKacRptRinsEditRptListDTO.filterPmDesc" tabindex="10" />
						</div>
					</div>
					<!-- 시설명 -->
					<div class="field">
						<label><bean:message key="LABEL.equipDesc"/></label>
						<div class="input_box">
							<html:text property="lovKacRptRinsEditRptListDTO.filterEquipDesc" tabindex="30"/>
							<p class="open_spop">
								<a>
									<span>조회</span>
								</a>
							</p>
						</div>
					</div>
					<!-- 수정자 -->
					<div class="field">
						<label class="check"><bean:message key="LABEL.Z180.1012"/></label>
						<div class="input_read">
							<html:text property="lovKacRptRinsEditRptListDTO.filterUpdByDesc" tabindex="30" readonly="true"/>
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