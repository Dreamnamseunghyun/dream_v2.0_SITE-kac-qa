<%--===========================================================================
설비작업현황
author  kim21017
version $Id: maEqWoChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.rpt.maeqwochart.action.MaEqWoChartAction" %>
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
<!-- 설비작업현황 -->
<title><bean:message key='MENU.WORKCHART'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var woGrid;			//전체작업현황
var pmGrid;			//예방작업현황
var ptGrid;			//부품입고

var selectedWoId, selectedWoInd; //전체작업현황 클릭 id, ind
var selectedPmId, selectedPmInd; //예방작업현황 클릭 id, ind
var selectedPtId, selectedPtInd; //부품 id, ind
var selectedUseId, selectedUseInd; //자재사용이력 id, ind
var lang = loginUser.locale;

var deptAc;
function loadPage() 
{
	//수리일자 세팅
	maEqWoChartForm.elements['maEqWoChartDTO.filterStartDate'].value = getMinusDay(4);
	maEqWoChartForm.elements['maEqWoChartDTO.filterEndDate'].value   = getToday();

	//부서정보 세팅
	maEqWoChartForm.elements['maEqWoChartDTO.filterDeptId'].value    = "<%=user.getDeptId()%>";
	maEqWoChartForm.elements['maEqWoChartDTO.filterDeptDesc'].value  = "<%=user.getDeptDesc()%>";
	//전체작업현황 그리드 초기화
	initWoGrid(maEqWoChartForm.elements['maEqWoChartDTO.filterStartDate'].value,
			maEqWoChartForm.elements['maEqWoChartDTO.filterEndDate'].value);
	//예방작업현황 그리드 초기화
	initPmGrid(maEqWoChartForm.elements['maEqWoChartDTO.filterStartDate'].value,
			maEqWoChartForm.elements['maEqWoChartDTO.filterEndDate'].value);
	
	goSearch();
	
	deptAc = new autoC({"maEqWoChartDTO.filterDeptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "maEqWoChartDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
}
/**
 * 전체작업현황 그리드 초기화
 */
function initWoGrid(fromDate,toDate)
{
	var days = getDayInterval(fromDate.replace(/\-/gi, ""),toDate.replace(/\-/gi, ""));
    maEqWoChartForm.elements['maEqWoChartDTO.dateArrStr'].value = getDays(fromDate,toDate,days);
    woGrid = new dhtmlXGridObject('wogridbox');
    woGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	woGrid.setHeader(",,<bean:message key='LABEL.separation'/>,#cspan"+getDays2(fromDate,toDate,days,lang));
	woGrid.setColumnIds("PMTYPEDESC,PMSTATUS,PMTYPE,PMSCHEDSTATUS"+getDays(fromDate,toDate,days));
	woGrid.setInitWidths("100,100,100,100"+getWords(days,"100"));
	woGrid.setColAlign("left,left,left,left"+getWords(days,"center"));
	woGrid.setColTypes("ro,ro,ro,ro"+getWords(days,"ro"));
	woGrid.setColumnColor(getWeekendColor("PMTYPEDESC,PMSTATUS,PMTYPE,PMSCHEDSTATUS"+getDays(fromDate,toDate,days)));
	woGrid.setColumnHidden(0,true);
	woGrid.setColumnHidden(1,true);
	woGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"wogridbox"); setRowSpan(woGrid,'PMTYPE'); });
	woGrid.attachEvent("onRowSelect", function(id,ind){
		selectedWoId = id;
		selectedWoInd = ind;
	});
	woGrid.attachEvent("onRowDblClicked", function(id,ind){
		goAllWoList(id,ind);
	});
	woGrid.init();
}
function goWo(){
	goAllWoList(selectedWoId, selectedWoInd);
}
function goAllWoList(id,ind){
	if(typeof id=="undefined"||typeof ind=="undefined") return ;
	if(ind>3&&getValueById(woGrid, woGrid.getRowId(id-1), woGrid.getColumnId(1))!='completeRate'){
		var woDate = woGrid.getColumnId(ind).replace(/\-/gi, "");
		var woType = getValueById(woGrid, woGrid.getRowId(id-1), woGrid.getColumnId(0));
		//작업상태 코드 
		var status = "";
		if(getValueById(woGrid, woGrid.getRowId(id-1), woGrid.getColumnId(1))=="result")status="C";
		
		//값이 0 이상일 때
		if(getValueById(woGrid, woGrid.getRowId(id-1), woGrid.getColumnId(ind))>0){
			var url   = contextPath + "/maWoResultMstrList.do";
			var popWidth = 1010;
			var popHeight = 640;
		    // pop up이 중앙에 위치하게 한다.
		    var TopPosition  = (screen.height/2 - popHeight/2);
		    var LeftPosition = (screen.width/2 - popWidth/2);
	
		    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
		              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
		    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
		    
			var param = "isDecoratorName=popupPage"+
						"&maWoResultMstrCommonDTO.strutsAction="+
						"&maWoResultMstrCommonDTO.filterStartDate="+woDate+
						"&maWoResultMstrCommonDTO.filterEndDate="+woDate+
						"&maWoResultMstrCommonDTO.filterWoTypeId="+woType+
						"&maWoResultMstrCommonDTO.filterWoStatus="+status+
						"&maWoResultMstrCommonDTO.filterDeptId="+maEqWoChartForm.elements['maEqWoChartDTO.deptId'].value+
						"&maWoResultMstrCommonDTO.filterDeptDesc="+maEqWoChartForm.elements['maEqWoChartDTO.deptDesc'].value;
			//post 전송
			openWindowWithPost(url, "CHART_WO_LIST_POPUP", param, pos);
		}else{
			alertMessage1('<bean:message key="MESSAGE.MSG0024"/>');
		}
	}
}

/**
 * 예방작업현황 그리드 초기화
 */
function initPmGrid(fromDate,toDate)
{
	var days = getDayInterval(fromDate.replace(/\-/gi, ""),toDate.replace(/\-/gi, ""));
    maEqWoChartForm.elements['maEqWoChartDTO.dateArrStr'].value = getDays(fromDate,toDate,days);
    pmGrid = new dhtmlXGridObject('pmgridbox');
    pmGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	pmGrid.setHeader(",,<bean:message key='LABEL.separation'/>,#cspan"+getDays2(fromDate,toDate,days,lang));
	pmGrid.setColumnIds("PMTYPEDESC,PMSTATUS,PMTYPE,PMSCHEDSTATUS"+getDays(fromDate,toDate,days));
	pmGrid.setInitWidths("100,100,100,100"+getWords(days,"100"));
	pmGrid.setColAlign("left,left,left,left"+getWords(days,"center"));
	pmGrid.setColTypes("ro,ro,ro,ro"+getWords(days,"ro"));
	pmGrid.setColumnColor(getWeekendColor("PMTYPEDESC,PMSTATUS,PMTYPE,PMSCHEDSTATUS"+getDays(fromDate,toDate,days)));
	pmGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"pmgridbox");setRowSpan(pmGrid,'PMTYPE');});
	pmGrid.setColumnHidden(0,true);
	pmGrid.setColumnHidden(1,true);
	pmGrid.attachEvent("onRowSelect", function(id,ind){
		selectedPmId = id;
		selectedPmInd = ind;
	});
	pmGrid.attachEvent("onRowDblClicked", function(id,ind){
		goPmWoList(id,ind);
	});
	pmGrid.init();
}

function goPmWo(){
	goPmWoList(selectedPmId, selectedPmInd);
}

function goPmWoList(id, ind){
	if(typeof id=="undefined"||typeof ind=="undefined") return ;
	
	if(ind>3&&getValueById(pmGrid, pmGrid.getRowId(id-1), pmGrid.getColumnId(1))!='completeRate'){
		var woDate = pmGrid.getColumnId(ind).replace(/\-/gi, "");
		var pmType = getValueById(pmGrid, pmGrid.getRowId(id-1), pmGrid.getColumnId(0));
		var woType = "PMW";
		if(pmType == "INS") woType="PMI";
		//작업상태 코드 
		var status = "";
		if(getValueById(pmGrid, pmGrid.getRowId(id-1), pmGrid.getColumnId(1))=="result")status="C";
		
		//값이 0 이상일 때
		if(getValueById(pmGrid, pmGrid.getRowId(id-1), pmGrid.getColumnId(ind))>0){
			var url   = contextPath + "/maWoResultMstrList.do";
			var popWidth = 1010;
			var popHeight = 640;
		    // pop up이 중앙에 위치하게 한다.
		    var TopPosition  = (screen.height/2 - popHeight/2);
		    var LeftPosition = (screen.width/2 - popWidth/2);

		    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
		              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
		    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
			
			var param = "isDecoratorName=popupPage"+
						"&maWoResultMstrCommonDTO.strutsAction="+
						"&maWoResultMstrCommonDTO.filterStartDate="+woDate+
						"&maWoResultMstrCommonDTO.filterEndDate="+woDate+
						"&maWoResultMstrCommonDTO.filterPmTypeId="+pmType+
						"&maWoResultMstrCommonDTO.filterWoTypeId="+woType+
						"&maWoResultMstrCommonDTO.filterWoStatus="+status+
						"&maWoResultMstrCommonDTO.filterDeptId="+maEqWoChartForm.elements['maEqWoChartDTO.deptId'].value+
						"&maWoResultMstrCommonDTO.filterDeptDesc="+maEqWoChartForm.elements['maEqWoChartDTO.deptDesc'].value;
			//post 전송
			openWindowWithPost(url, "CHART_WO_LIST_POPUP", param, pos);
		}else{
			alertMessage1('<bean:message key="MESSAGE.MSG0024"/>');
		}
		
	}
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 전체작업현황 그리드에 셋팅한다.
 */
function findWoGridList()
{
    var url = contextPath + "/maEqWoChart.do";
    maEqWoChartForm.elements['strutsAction'].value = '<%=MaEqWoChartAction.WO_LIST_FIND%>';

    woGrid.clearAll();
    setLoading("wogridbox");
    //전체작업현황 그리드 초기화
    initWoGrid(maEqWoChartForm.elements['maEqWoChartDTO.filterStartDate'].value,maEqWoChartForm.elements['maEqWoChartDTO.filterEndDate'].value);
    
    $.post(url,FormQueryString(maEqWoChartForm), function(_data){
    	//조회 후 findPmGridList 메서드 실행
    	woGrid.parse(_data,findPmGridList,"js");
    });
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 예방작업현황 그리드에 셋팅한다.
 */
function findPmGridList()
{
    var url = contextPath + "/maEqWoChart.do";
    maEqWoChartForm.elements['strutsAction'].value = '<%=MaEqWoChartAction.PM_LIST_FIND%>';

    pmGrid.clearAll();
    setLoading("pmgridbox");
    //예방작업현황 그리드 초기화
    initPmGrid(maEqWoChartForm.elements['maEqWoChartDTO.filterStartDate'].value,maEqWoChartForm.elements['maEqWoChartDTO.filterEndDate'].value);
    
    $.post(url,FormQueryString(maEqWoChartForm), function(_data){
    	//조회 후 findPtGridList 메서드 실행
    	pmGrid.parse(_data,findPtGridList,"js");
    });
}
/**
 * 현재 셋팅된 조건으로 값을 조회하여 부품입고 그리드에 셋팅한다.
 */
function findPtGridList()
{
    var url = contextPath + "/maEqWoChart.do";
    maEqWoChartForm.elements['strutsAction'].value = '<%=MaEqWoChartAction.PT_LIST_FIND%>';
$.post(url,FormQueryString(maEqWoChartForm), function(_data){
    	//조회 후 findUsePtGridList 메서드 실행
    	//ptGrid.parse(_data,findUsePtGridList,"js");
    });
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	//validation
	if(checkRequireValue("maEqWoChartDTO.filterStartDate","<bean:message key='LABEL.overhaulDate'/>")) return;
	if(checkRequireValue("maEqWoChartDTO.filterEndDate","<bean:message key='LABEL.overhaulDate'/>")) return;
	if(checkTwoDate(maEqWoChartForm.elements['maEqWoChartDTO.filterStartDate'],
			maEqWoChartForm.elements['maEqWoChartDTO.filterEndDate'])) return;
	if(checkRequireValue("maEqWoChartDTO.filterDeptDesc","<bean:message key='LABEL.manageDept'/>")) return;
	
	//검색 기간 제한 
	var days = getDayInterval(maEqWoChartForm.elements['maEqWoChartDTO.filterStartDate'].value.replace(/\-/gi, ""),
			maEqWoChartForm.elements['maEqWoChartDTO.filterEndDate'].value.replace(/\-/gi, ""));
	if(days>30){
		alertMessage1("<bean:message key='MESSAGE.MSG0011'/>");
		return;
	}

	maEqWoChartForm.elements['maEqWoChartDTO.deptId'].value = maEqWoChartForm.elements['maEqWoChartDTO.filterDeptId'].value;
	maEqWoChartForm.elements['maEqWoChartDTO.deptDesc'].value = maEqWoChartForm.elements['maEqWoChartDTO.filterDeptDesc'].value;
	
    findWoGridList();
}
/**
 * 주말 row 색 변경.
 */
function getWeekendColor(str){
	var strArr = str.split(",");
	str = "";
	for(var i=0; i<strArr.length;i++){
		var day = strArr[i].replace(/\-/gi, "");
		//일요일
		if(new Date(day.substring(0, 4), day.substring(4, 6) - 1, day.substring(6)).getDay()==0){
			str +=",#f8f8f8";
		}
		//토요일
		else if(new Date(day.substring(0, 4), day.substring(4, 6) - 1, day.substring(6)).getDay()==6){
			str +=",#f8f8f8";
		}else{
			str +=",";
		}
	}
	
	str = str.substring(1,str.length);
	return str;
}

/**
 * 전체작업리스트 엑셀 다운
 */
 function goWoExcel()
 {
 	excelAction(woGrid);
 } 
/**
 * 예방작업 엑셀 다운
 */
 function goPmExcel()
 {
 	excelAction(pmGrid);
 } 


//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maEqWoChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maEqWoChartDTO.filterDeptId"/>
<html:hidden property="maEqWoChartDTO.deptId"/>
<html:hidden property="maEqWoChartDTO.deptDesc"/>
<html:hidden property="maEqWoChartDTO.dateArrStr"/>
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
				<!-- 담당부서 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.manageDept"/></label>
					<div class="input_box">
						<html:text property="maEqWoChartDTO.filterDeptDesc" tabindex="10" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 수리일자 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.overhaulDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="maEqWoChartDTO.filterStartDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="maEqWoChartDTO.filterEndDate" tabindex="30" />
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
				<div class="stitle_tx"><bean:message key="LABEL.allWorkChart"/></div>
			</div>
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goWo();" class="b_wo"><span><bean:message key="BUTTON.WORESULTVIEW"/></span></a>
					<a href="javascript:goWoExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="wogridbox" style="width:100%; height:483px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.pmWorkChart"/></div>
			</div>
			<div class="function_box list">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goPmWo();" class="b_wo"><span><bean:message key="BUTTON.WORESULTVIEW"/></span></a>
					<a href="javascript:goPmExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
					</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="pmgridbox" style="width:100%; height:483px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	
</html:form> 
</body>
</html>