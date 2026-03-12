<%--===========================================================================
점검일지 수정이력
author  hankyul
version $Id$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.mgr.dtchange.action.MgrDtChangeListAction" %>
<%@ page import="dream.mgr.dtchange.action.MgrDtChangeDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ page import="common.bean.User"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- Audit Trail -->
<title><bean:message key='MENU.DTCHANGE'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;
var equipDescAc, eqLocDescAc;

var beforePageId = 'mgrDtChangeDetail';
function loadPage() 
{
    initGrid();
    
    if(loginUser.eqLocId != 'null')
    {
    	mgrDtChangeListForm.elements['mgrDtChangeCommonDTO.filterEqlocId'].value = loginUser.eqLocId;
    	mgrDtChangeListForm.elements['mgrDtChangeCommonDTO.filterEqlocDesc'].value = loginUser.eqLocDesc; 
	}
    
    equipDescAc = new autoC({"mgrDtChangeCommonDTO.filterEquipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    equipDescAc.setAcResultMap({
        "mgrDtChangeCommonDTO.filterEquipId":"equip_id"
    });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.init();
    
    eqLocDescAc = new autoC({"mgrDtChangeCommonDTO.filterEqlocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setAcResultMap({
        "mgrDtChangeCommonDTO.filterEqlocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    /** 점검종류 */
    acSysDesc("mgrDtChangeCommonDTO.filterProcSubTypeDesc","mgrDtChangeCommonDTO.filterProcSubTypeId","PROC_SUB_TYPE");

	if(mgrDtChangeListForm.elements['mgrDtChangeCommonDTO.filterFromDate'].value == "")
	{
// 		mgrDtChangeListForm.elements['mgrDtChangeCommonDTO.filterFromDate'].value   = getMinusDay(7);
		mgrDtChangeListForm.elements['mgrDtChangeCommonDTO.filterFromDate'].value   = getYear()+'-01-01';
		mgrDtChangeListForm.elements['mgrDtChangeCommonDTO.filterToDate'].value   = getToday();
	}
	
}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goOpen(rowId);
	});
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	mgrDtChangeListForm.elements['mgrDtChangeCommonDTO.datachangelogId'].value = "";
        return sortColumn("mgrDtChangeList", this, mgrDtChangeListForm, "DATACHANGELOGID", ind, direction);
    });
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox");}); 
	myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id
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
	var form = document.mgrDtChangeListForm;

// 	form.elements['mgrDtChangeCommonDTO.datachangelogDtlId'].value = getValueById(myGrid, selectedId,'DATACHANGELOGDTLID');
	form.elements['mgrDtChangeCommonDTO.datachangelogId'].value = getValueById(myGrid, selectedId,'DATACHANGELOGID');
	form.elements['mgrDtChangeCommonDTO.objectId'].value = getValueById(myGrid, selectedId,'OBJECTID');
	
	// 변경구분이 조회인 경우, 상세페이지로 이동 안함.
// 	if (""!=form.elements['mgrDtChangeCommonDTO.datachangelogDtlId'].value)
// 	{
		goCommonTabPage(mgrDtChangeListForm, '<%=MgrDtChangeDetailAction.DETAIL_FIND%>', pageId, beforePageId);
		beforePageId = pageId;
// 	}
}

/**
 * 상세열기
 */
 function goOpen(rowId){
	goTabPage("mgrDtChangeDetail");	
}

/**
 * Open 버튼 클릭
 */
function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
 	if(selectedId == null) return;

 	var form = document.mgrDtChangeListForm;

	form.elements['mgrDtChangeCommonDTO.datachangelogId'].value = getValueById(myGrid, selectedId,'DATACHANGELOGID');
	form.elements['strutsAction'].value = '<%=MgrDtChangeDetailAction.DETAIL_FIND%>';
 	var pageId = "mgrDtChangeDetail";
 	
 	openQuickTabPage(FormQueryString(form), pageId); 
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/mgrDtChangeList.do";

    mgrDtChangeListForm.elements['strutsAction'].value = '<%=MgrDtChangeListAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(mgrDtChangeListForm), "DATACHANGELOGID", "Y");
}

/**
 * 엑셀 다운.
 */
 function goExcel()
 {
     mgrDtChangeListForm.elements['mgrDtChangeCommonDTO.datachangelogId'].value = "";
	 excelServerAction("mgrDtChangeList", mgrDtChangeListForm );  
 }

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
    findGridList('Search');   
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/mgrDtChangeList.do">
<html:hidden property="strutsAction"/>

<html:hidden property="mgrDtChangeCommonDTO.datachangelogId"/>
<html:hidden property="mgrDtChangeCommonDTO.datachangelogDtlId"/>
<html:hidden property="mgrDtChangeCommonDTO.objectId"/>

<html:hidden property="mgrDtChangeCommonDTO.filterEquipId"/>
<html:hidden property="mgrDtChangeCommonDTO.filterEqlocId"/>
<html:hidden property="mgrDtChangeCommonDTO.filterProcSubTypeId"/>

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
            	<!-- 조회기간 -->
                <div class="field">
                    <label><bean:message key="LABEL.workDate"/></label>
                    <div class="calendar_wrap">
                        <div class="input_box input_carendar">
                            <html:text property="mgrDtChangeCommonDTO.filterFromDate" tabindex="10" />
                            <p class="open_calendar"><span>날짜</span></p>
                        </div>
                        <div class="input_box input_carendar">
                            <html:text property="mgrDtChangeCommonDTO.filterToDate" tabindex="20" />
                            <p class="open_calendar"><span>날짜</span></p>
                        </div>
                    </div>
                </div>
                <!-- 시설명 -->
                <div class="field">
                    <label><bean:message key="LABEL.equipDesc"/></label>
                    <div class="input_box">
                        <html:text property="mgrDtChangeCommonDTO.filterEquipDesc" tabindex="30"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
                <!-- 시설위치 -->
                <div class="field">
                    <label><bean:message key="LABEL.location"/></label>
                    <div class="input_box">
                        <html:text property="mgrDtChangeCommonDTO.filterEqlocDesc" tabindex="40"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
                <!-- 점검종류 -->
                <div class="field">
                    <label><bean:message key="LABEL.procSubType"/></label>
                    <div class="input_box">
                        <html:text property="mgrDtChangeCommonDTO.filterProcSubTypeDesc" tabindex="50"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
                <!-- 점검항목 -->
                <div class="field">
                    <label><bean:message key="LABEL.checkPoint"/></label>
                    <div class="input_box">
                        <html:text property="mgrDtChangeCommonDTO.filterPmDesc" tabindex="60" />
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
		<div class="article_box">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:210px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>