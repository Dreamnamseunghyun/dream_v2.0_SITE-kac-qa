<%--===========================================================================
자재사용이력
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.part.rpt.mawopthist.action.MaWoPtHistListAction" %>
<%@ page import="dream.part.rpt.mawopthist.action.MaWoPtHistDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<head>
<!-- 자재사용이력 -->
<title><bean:message key="MENU.PTUSELIST"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;

/** 자동완성 변수 */
var equipDescAc;
var partAc;
function loadPage() 
{
	initGrid();
	if(window.name=="USE_PT_LIST_POPUP"){
	}else{
		maWoPtHistListForm.elements['maWoPtHistCommonDTO.filterStartDate'].value  = getMinusMonth2(new Date(), -1);
	    maWoPtHistListForm.elements['maWoPtHistCommonDTO.filterEndDate'].value    = getToday();    
	}
	
    equipDescAc = new autoC({"maWoPtHistCommonDTO.filterEquipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.init();
    
    partAc = new autoC({"maWoPtHistCommonDTO.filterPartDesc":"description"});
    partAc.setAcConditionMap({
 	   "part_categ":"SPPT",
 	   "comp_no":loginUser.compNo
 	   });
    partAc.setTable("TAPARTS");
    partAc.init();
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

function findGridList(sheetAction)
{
    var url = contextPath + "/maWoPtHistList.do";

    maWoPtHistListForm.elements['strutsAction'].value = '<%=MaWoPtHistListAction.WOPTHIST_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maWoPtHistListForm), "PARTID","Y");
}

function goSearch()
{
	maWoPtHistListForm.elements['maWoPtHistCommonDTO.partId'].value  = "";
	maWoPtHistListForm.elements['maWoPtHistCommonDTO.startDate'].value  = "";
	maWoPtHistListForm.elements['maWoPtHistCommonDTO.endDate'].value  = "";
	maWoPtHistListForm.elements['maWoPtHistCommonDTO.equipId'].value  = "";
	maWoPtHistListForm.elements['maWoPtHistCommonDTO.equipDesc'].value  = "";
	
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
	maWoPtHistListForm.elements['maWoPtHistCommonDTO.partId'].value  = getValueById(myGrid, selectedId, 'PARTID');
	maWoPtHistListForm.elements['maWoPtHistCommonDTO.startDate'].value  = maWoPtHistListForm.elements['maWoPtHistCommonDTO.filterStartDate'].value;
	maWoPtHistListForm.elements['maWoPtHistCommonDTO.endDate'].value  = maWoPtHistListForm.elements['maWoPtHistCommonDTO.filterEndDate'].value;
	maWoPtHistListForm.elements['maWoPtHistCommonDTO.equipId'].value  = maWoPtHistListForm.elements['maWoPtHistCommonDTO.filterEquipId'].value;
	maWoPtHistListForm.elements['maWoPtHistCommonDTO.equipDesc'].value  = maWoPtHistListForm.elements['maWoPtHistCommonDTO.filterEquipDesc'].value;

	goCommonTabPage(maWoPtHistListForm, <%= MaWoPtHistDetailAction.PTHIST_DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('maWoPtHistDetail');
}

function goExcel()
{
    //excelAction(myGrid);
	maWoPtHistListForm.elements['maWoPtHistCommonDTO.partId'].value = "";
    excelServerAction("maWoPtHistList", maWoPtHistListForm );
}

/**
 * 구매신청
 */
 var selectArray;
function goBuyreq()
{
	var selArray = getSelectedRows(myGrid, 'ISDELCHECK', 'PARTID', 'ISSUEQTY', 'TOTPRICE');
	if(typeof selArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	
	getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0062'/>", function(result){
		if(result)
		{
		 selectArray = selArray;
		 maWoPtHistListForm.strutsAction.value = '<%=MaWoPtHistListAction.WOPTHIST_LIST_BUYREQ%>';
			var url = contextPath + "/maWoPtHistList.do"; 
		   $.post(url,FormQueryString(maWoPtHistListForm)+selectArray , function(_data){
			   afterBuyreq();
		   });
	 	}
	}); 
}

/**
 * after구매신청
 */
function afterBuyreq()
{
	alertMessage1("<bean:message key='MESSAGE.MSG055'/>");
	myGrid.uncheckAll();
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/maWoPtHistList">
<html:hidden property="strutsAction"/>
<html:hidden property="maWoPtHistCommonDTO.filterEquipId"/>
<html:hidden property="maWoPtHistCommonDTO.filterPartId"/>
<html:hidden property="maWoPtHistCommonDTO.filterPartNo"/>
<html:hidden property="maWoPtHistCommonDTO.partId"/>
<html:hidden property="maWoPtHistCommonDTO.startDate"/>
<html:hidden property="maWoPtHistCommonDTO.endDate"/>
<html:hidden property="maWoPtHistCommonDTO.equipId"/>
<html:hidden property="maWoPtHistCommonDTO.equipDesc"/>
	<!-- searchbox 박스 Line -->
	<div class="section_wrap">
		<div class="sheader_box">
				<div class="sheader_wrap"><a></a></div>
				<div class="stitle_wrap">
					<div class="stitle_icon"><a></a></div>
					<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
				</div>
				<div class="function_box filter not_fold">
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
					<div class="field">
					    <label><bean:message key="LABEL.date"/></label>
						<div class="calendar_wrap">
						    <div class="input_box input_carendar">
						        <html:text property="maWoPtHistCommonDTO.filterStartDate" tabindex="10" />
						    <p class="open_calendar"><span>날짜</span></p>
							</div>
							<div class="input_box input_carendar">
							    <html:text property="maWoPtHistCommonDTO.filterEndDate" tabindex="20" />
							            <p class="open_calendar"><span>날짜</span></p>
							</div>
						</div>
					</div>
					<div class="field">
					    <label><bean:message key="LABEL.equipDesc"/></label>
					    <div class="input_box">
					        <html:text property="maWoPtHistCommonDTO.filterEquipDesc" tabindex="40"/>
					        <p class="open_spop">
					            <a>
					                <span>조회</span>
					            </a>
					        </p>
					    </div>
					</div>                        
					<!-- 부품코드 -->
					<div class="field">
					    <label><bean:message key="LABEL.parts"/></label>
					    <div class="input_box">
					        <html:text property="maWoPtHistCommonDTO.filterPartDesc" tabindex="40"/>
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