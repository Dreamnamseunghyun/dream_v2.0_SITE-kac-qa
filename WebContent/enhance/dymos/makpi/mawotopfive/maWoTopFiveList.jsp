<%--===========================================================================
Top 5
author  kim21017
version $Id: maTopFiveList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.mawotopfive.action.MaWoTopFiveListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 

%>
<html>
<head>
<!-- top5 -->
<title><bean:message key='MENU.WOTOP5'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;
var selectedId;
/** 자동완성 변수 */
var equipDescAc;
var eqLocDescAc;
var woTypeAc;
var pmTypeAc;
function loadPage() 
{
		//작업시작일자, 종료일자 넣기.
		if(maWoTopFiveListForm.elements['maWoTopFiveCommonDTO.filterStartDate'].value == "")
		{
			maWoTopFiveListForm.elements['maWoTopFiveCommonDTO.filterStartDate'].value   = getMinusDay(7);
			maWoTopFiveListForm.elements['maWoTopFiveCommonDTO.filterEndDate'].value   = getToday();
		}
        if(loginUser.eqLocId!='null'){
			maWoTopFiveListForm.elements['maWoTopFiveCommonDTO.filterEqLocId'].value = loginUser.eqLocId;
			maWoTopFiveListForm.elements['maWoTopFiveCommonDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
		}
	
    initGrid();

    equipDescAc = new autoC({"maWoTopFiveCommonDTO.filterEquipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.init();
    
    
    eqLocDescAc = new autoC({"maWoTopFiveCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setAcResultMap({
        "maWoTopFiveCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    woTypeAc = new autoC({"maWoTopFiveCommonDTO.filterWoTypeDesc":"description"});
    woTypeAc.setAcDisplay("DESCRIPTION");
    woTypeAc.setAcConditionMap({
        	"list_type":"WO_TYPE",
	    	"is_use":"Y"
  	   });
    woTypeAc.setTable("TACDSYSD");
    woTypeAc.setAcResultMap({
        "maWoTopFiveCommonDTO.filterWoTypeId":"cdsysd_no"
    });
    woTypeAc.init();
    
}

/*작업종류 선택후 실행*/
function afterAutoCmpt(code)
{
		if(code=="maWoTopFiveCommonDTO.filterWoTypeDesc")
		{
			if(pmTypeAc) pmTypeAc.destroy();
			
		 	var listType2 = maWoTopFiveListForm.elements['maWoTopFiveCommonDTO.filterWoTypeId'].value+"_TYPE";

		    pmTypeAc = new autoC({"maWoTopFiveCommonDTO.filterPmTypeDesc":"description"});
		    pmTypeAc.setAcDisplay("DESCRIPTION");
			pmTypeAc.setAcConditionMap({
		    	"list_type":listType2,
		    	"is_use":"Y"
			   });
		    pmTypeAc.setTable("TACDSYSD");
		    pmTypeAc.setAcResultMap({
		        "maWoTopFiveCommonDTO.filterPmTypeId":"cdsysd_no"
		    });
		    pmTypeAc.init();
		}
}


/*작업종류 선택후 실행*/
function afterSetValue(lovType)
{
	if(lovType=="WO_TYPE")
	{
		if(pmTypeAc) pmTypeAc.destroy();
		
	 	var listType2 = maWoTopFiveListForm.elements['maWoTopFiveCommonDTO.filterWoTypeId'].value+"_TYPE";

	    pmTypeAc = new autoC({"maWoTopFiveCommonDTO.filterPmTypeDesc":"description"});
	    pmTypeAc.setAcDisplay("DESCRIPTION");
		pmTypeAc.setAcConditionMap({
	    	"list_type":listType2,
	    	"is_use":"Y"
		   });
	    pmTypeAc.setTable("TACDSYSD");
	    pmTypeAc.setAcResultMap({
	        "maWoTopFiveCommonDTO.filterPmTypeId":"cdsysd_no"
	    });
	    pmTypeAc.init();
	}
}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		selectedId = rowId;
	});
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	maWoTopFiveListForm.elements['maWoTopFiveCommonDTO.wkOrId'].value = "";
    	return sortColumn("maWoTopFiveList", this, maWoTopFiveListForm, "WKORID", ind, direction);
	});

	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/maWoTopFiveList.do";

    maWoTopFiveListForm.elements['strutsAction'].value = '<%=MaWoTopFiveListAction.WO_RESULT_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maWoTopFiveListForm), "WKORID");
}

/**
 * 엑셀 다운.
 */
 function goExcel()
 {
 	excelAction(myGrid, "작업결과");
 }

 
/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	maWoTopFiveListForm.elements['maWoTopFiveCommonDTO.wkOrId'].value = "";	// 검색시 Tab 이동Key Clear
    findGridList('Search');
}


/**
* Tab 이동시 호출
*/
function goTabPage(pageId)
{
}

function goTabPageAction(pageId, selectedId)
{
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_wkOrId)
{
}

/**
 * 상세열기
 */
 function goOpen(rowId){

}

/**
 * 상세열기 버튼
 */
function goOpenAction()
{
} 
 
  /**
   * 생성
   */
 function goCreate()
 {
 }

 function addRow()
 {
 }
 
 function goCreateAction(pageId)
 {
 }
 
 function setAfterSelect(returnArray){
	}
 
 /**
  * 작업종류& 작업형태 선택창 열기
  */
 function openSelectType(){
 }

 /**
   * 삭제
   */
	function goDelete(){
	}
 
	function afterDelete(){
    }
	/**
	  * Print 버튼 클릭
	  */
	function goPrint()
	{
	}
	
	function goWopdf(){
	}

	/**
	 * 상세 열기
	 */
	function goWo()
	{ 
		if(selectedId == "undefined" || selectedId == "") return;
		
		var wkOrId = getValueById(myGrid, selectedId, "WKORID");
		var param = getValueById(myGrid, selectedId, "PARAM");
		
		var url   = contextPath + "/"+param+".do";

		var popWidth = 1010;
		var popHeight = 640;

	    // pop up이 중앙에 위치하게 한다.
	    var TopPosition  = (screen.height/2 - popHeight/2);
	    var LeftPosition = (screen.width/2 - popWidth/2);

	    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
	              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
	    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	    
	    var param = "strutsAction=1001&maWoResultMstrCommonDTO.wkOrId="+ wkOrId;
	  
	    openWindowWithPost(url, "WO_DETAIL", param, pos);
	}
	
//-->q
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maWoTopFiveList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maWoTopFiveCommonDTO.wkOrId"/><!-- Key -->
<html:hidden property="maWoTopFiveCommonDTO.filterEquipId"/>
<html:hidden property="maWoTopFiveCommonDTO.filterEqLocId"/>
<html:hidden property="maWoTopFiveCommonDTO.filterShiftId"/>
<html:hidden property="maWoTopFiveCommonDTO.filterPmTypeId"/>
<html:hidden property="maWoTopFiveCommonDTO.filterWoTypeId"/>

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
				<div class="b_line"></div> 
				<div class="fb_group1">
					 
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="form_box">
				<!-- 작업일자 -->
				<div class="field">
					<label><bean:message key="LABEL.woDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="maWoTopFiveCommonDTO.filterStartDate" tabindex="10" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="maWoTopFiveCommonDTO.filterEndDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- shift  -->
				<div class="field">
					<label><bean:message key="LABEL.shiftType"/></label>
					<div class="input_box">
						<html:text property="maWoTopFiveCommonDTO.filterShiftDesc" tabindex="30" 
							onkeydown="validationKeyDown('maWoTopFiveCommonDTO.filterShiftDesc', 'maWoTopFiveCommonDTO.filterShiftId');"/>
						<p class="open_spop"><a href="javascript:lovSysDir('maWoTopFiveCommonDTO.filterShiftId', 'maWoTopFiveCommonDTO.filterShiftDesc','SHIFT_TYPE');"><span>조회</span></a></p>
					</div>
				</div>
				<!-- 위치 -->
				<div class="field">
					<label><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="maWoTopFiveCommonDTO.filterEqLocDesc" tabindex="40"/>
						<p class="open_spop">
							<a >
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.equipDesc"/></label>
					<div class="input_box">
						<html:text property="maWoTopFiveCommonDTO.filterEquipDesc" tabindex="50"
								onkeydown="validationKeyDown('maWoTopFiveCommonDTO.filterEquipDesc', 'maWoTopFiveCommonDTO.filterEquipId');"/>
						<p class="open_spop">
							<a href="javascript:lovEquip('maWoTopFiveCommonDTO.filterEquipId','maWoTopFiveCommonDTO.filterEquipDesc');">
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 작업종류  -->
				<div class="field">
					<label><bean:message key="LABEL.woType"/></label>
					<div class="input_box">
						<html:text property="maWoTopFiveCommonDTO.filterWoTypeDesc" tabindex="60" 
									onkeydown="validationKeyDown('maWoTopFiveCommonDTO.filterWoTypeDesc', 'maWoTopFiveCommonDTO.filterWoTypeId');"/>
						<p class="open_spop"><a href="javascript:lovSysDir('maWoTopFiveCommonDTO.filterWoTypeId', 'maWoTopFiveCommonDTO.filterWoTypeDesc','WO_TYPE');"><span>조회</span></a></p>
					</div>
				</div>
				<!-- 작업형태  -->
				<div class="field">
					<label><bean:message key="LABEL.pmType"/></label>
					<div class="input_box">
						<html:text property="maWoTopFiveCommonDTO.filterPmTypeDesc" tabindex="70" 
									onkeydown="validationKeyDown('maWoTopFiveCommonDTO.filterPmTypeDesc', 'maWoTopFiveCommonDTO.filterPmTypeId');"/>
						<p class="open_spop"><a href="javascript:lovTable('maWoTopFiveCommonDTO.filterPmTypeId', 'maWoTopFiveCommonDTO.filterPmTypeDesc','PM_TYPE','','maWoTopFiveCommonDTO.filterWoTypeId');"><span>조회</span></a></p>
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
				<div class="b_line"></div> 
				<div class="fb_group1">
					 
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