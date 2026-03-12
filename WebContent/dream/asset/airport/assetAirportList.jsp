<%--===========================================================================
공항현황 - 목록
author  kim21017
version $Id: assetAirportList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.asset.airport.action.AssetAirportListAction" %>
<%@ page import="dream.asset.airport.action.AssetAirportDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 설비위치 -->
<title><bean:message key='MENU.ASSETAIRPORT'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
//그리드명
var myGrid;
var airPortDesc;
function loadPage() 
{
    initGrid();
    
    //공항명
    /* airPortDesc = new autoC({"assetAirportCommonDTO.filterAirportDesc":"description"});
    airPortDesc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    airPortDesc.setTable("TAPLANT");
    airPortDesc.setAcResultMap({
        "assetAirportCommonDTO.filterPlant":"plant"
   });
    airPortDesc.init(); */
    acSysDesc("assetAirportCommonDTO.filterAirportDesc","assetAirportCommonDTO.filterPlant","AIRPORT_CODE");
	
    
}
/**
 * 그리드 초기화
 */
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goOpen();
	});
	/* myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
        assetAirportListForm.elements['assetAirportCommonDTO.airportId'].value = "";
        return sortColumn("assetAirportList", this, assetAirportListForm, "airportId)", ind, direction);
    }); */
	myGrid.attachEvent("onXLE",function(grdObj,count){setCounter(grdObj,"gridbox")});
	myGrid.init();
	
	setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/assetAirportList.do";
    assetAirportListForm.elements['strutsAction'].value = '<%=AssetAirportListAction.ASSET_AIRPORT_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(assetAirportListForm), "AIRPORTID","Y");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_airportId)
{
	assetAirportListForm.elements['assetAirportCommonDTO.airportId'].value = _airportId;
	findGridList('ReloadRow');
	assetAirportListForm.elements['assetAirportCommonDTO.airportId'].value = "";
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	assetAirportListForm.elements['assetAirportCommonDTO.airportId'].value = "";	// 검색시 Tab 이동Key Clear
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
	var form = document.assetAirportListForm;
	form.elements['assetAirportCommonDTO.airportId'].value =  getValueById(myGrid, selectedId,'AIRPORTID');
	form.elements['assetAirportCommonDTO.airportCode'].value =  getValueById(myGrid, selectedId,'PLANT');
	goCommonTabPage(form, <%= AssetAirportDetailAction.ASSET_AIRPORT_DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
 function goOpen(){
	 goTabPage('assetAirportDetail');
}
/**
 * 엑셀 다운.
 */
 function goExcel()
 {
	 //excelAction(myGrid);
	 assetAirportListForm.elements['assetAirportCommonDTO.airportId'].value = "";	// 검색시 Tab 이동Key Clear
	 excelServerAction("assetAirportList", assetAirportListForm );  
 }

 /**
  * 생성
  */
 function goCreate()
 {
 	createValidationCheck(myGrid, "assetAirportDetail" , "goCreateAction");
 }
 
 function goCreateAction(pageId)
 {
	 assetAirportListForm.elements['assetAirportCommonDTO.airportId'].value = "";
 	goCommonTabPage(assetAirportListForm, '', "assetAirportDetail");
 }

/**
 * 삭제
 */
 function goDelete(){
	//myGrid에 1(2번째)번에 체크가 되어있으면 2번 데이터 가져오기
	 var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'AIRPORTID'); //Grid, check box column seq, pk column seq
	//체크된게 없으면 return
	 if(typeof delArray == "undefined"){
			alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
			return;
		}
	
  	assetAirportListForm.strutsAction.value = '<%=AssetAirportListAction.ASSET_AIRPORT_LIST_DELETE%>';
  	var url = contextPath + "/assetAirportList.do";
  	
  	$.post(url,FormQueryString(assetAirportListForm)+delArray , function(_data){
    	afterDelete();
    });
  }

function afterDelete(){
	goClose('assetAirportDetail');
	//goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
  }

/**
 * goEqpdf
 */
 function goEqpdf(){
     //goPrint();
     var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'AIRPORTID'); //Grid, check box column seq, pk column seq
     if(typeof selArray == "undefined"){
         alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
         return;
     }
     
     var selectArray = selArray.substring(1,selArray.length).split("&");
     var selectStr='';
     for(var i=0; i<selectArray.length;i++){
         selectStr +=","+selectArray[i].split("=")[1];
     }
     
      
     openUbiReport("eqAirport", "compNo="+loginUser.compNo+"&airPortId="+selectStr);
 }
 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/assetAirportList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="assetAirportCommonDTO.airportId"/><!-- Key -->
<html:hidden property="assetAirportCommonDTO.airportCode"/><!-- Key -->
<html:hidden property="assetAirportCommonDTO.filterPlant"/><!-- Key -->
<html:hidden property="assetAirportCommonDTO.filterAirportId"/><!-- 상위위치 -->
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
				<!-- 공항명 -->			
				<div class="field">
					<label><bean:message key="LABEL.airportDesc"/></label>
					<div class="input_box">
						<html:text property="assetAirportCommonDTO.filterAirportDesc" tabindex="10"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 위치 -->
				<div class="field">
					<label><bean:message key="LABEL.airportLoc"/></label>
					<div class="input_box">
						<html:text property="assetAirportCommonDTO.filterAirportLoc" tabindex="11"/>
					</div>
				</div>
				<!-- 공항코드(ICAO 식별) -->
				<div class="field">
					<label><bean:message key="LABEL.airPortCode"/></label>
					<div class="input_box">
						<html:text property="assetAirportCommonDTO.filterIcao" tabindex="20"/>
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
			<!--<div class="stitle_box"><bean:message key="LABEL.Filter"/></div>  -->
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