<%--===========================================================================
예방점검경향분석
author  kim21017
version $Id: maPmTrendChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.rpt.mapmtrend.action.MaPmTrendChartAction" %>
<%@ page import="dream.work.pmi.list.action.WorkPmiRsltHistListAction" %>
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
<!-- 예방점검경향분석 -->
<title><bean:message key='MENU.PMTREND'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var pmGrid;			//예방점검경향분석 그리드
var pmChart;		//예방점검경향분석 차트
var isChartLoading = false;

var beforePageId;

/** 자동완성 변수 */
var eqLocDescAc;
var eqCtgTypeAc;
var deptAc;
var mainMngAc;
var equipDescAc;
var subMngAc;
var pointDescAc;

function loadPage() 
{
	//차트 일자 세팅
	maPmTrendChartForm.elements['maPmTrendChartDTO.filterStartDate'].value = getMinusDay(30);
	maPmTrendChartForm.elements['maPmTrendChartDTO.filterEndDate'].value = getToday();
	
	//부서정보 세팅
// 	maPmTrendChartForm.elements['maPmTrendChartDTO.filterDeptId'].value    = loginUser.filterDeptId;
// 	maPmTrendChartForm.elements['maPmTrendChartDTO.filterDeptDesc'].value  = loginUser.filterDeptDesc;

	if(loginUser.eqLocId!='null'){
		maPmTrendChartForm.elements['maPmTrendChartDTO.filterEqLocId'].value = loginUser.eqLocId;
		maPmTrendChartForm.elements['maPmTrendChartDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
	}
	
	//그리드 초기화
	initGrid();
	//차트 초기화
	initChart();
	
	equipDescAc = new autoC({"maPmTrendChartDTO.filterEquipDesc":"description"});
 	equipDescAc.setAcConditionMap({
	 	 "comp_no":loginUser.compNo
	 });
	equipDescAc.setTable("TAEQUIPMENT");
	equipDescAc.setAcResultMap({
        "maPmTrendChartDTO.filterEquipId":"equip_id"
    });
	equipDescAc.init();
	    

	eqLocDescAc = new autoC({"maPmTrendChartDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setAcDisplay("DESCRIPTION");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "maPmTrendChartDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    eqCtgTypeAc = new autoC({"maPmTrendChartDTO.filterEqCtgDesc":"full_desc"});
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "maPmTrendChartDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();
    
    deptAc = new autoC({"maPmTrendChartDTO.filterDeptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "maPmTrendChartDTO.filterDeptId":"dept_id"
    });
    deptAc.init();

    //법정설비 여부 AC
    acSysDesc("maPmTrendChartDTO.filterIsLawEq","maPmTrendChartDTO.filterIsLawEq","IS_USE",true);
    
    mainMngAc = new autoC({"maPmTrendChartDTO.filterMainMngName":"emp_name"});
    mainMngAc.setAcDisplay("EMP_NAME");
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "maPmTrendChartDTO.filterMainMngId":"emp_id"
    });
    mainMngAc.init();
    
    subMngAc = new autoC({"maPmTrendChartDTO.filterSubMngName":"emp_name"});
    subMngAc.setAcDisplay("EMP_NAME");
    subMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    subMngAc.setTable("TAEMP");
    subMngAc.setAcResultMap({
        "maPmTrendChartDTO.filterSubMngId":"emp_id"
    });
    subMngAc.init();
   
    pointDescAc = new autoC({"maPmTrendChartDTO.filterStwrkPointDesc":"check_point"});
	pointDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo,
//  	  "pm_id":maPmMstrPointListForm.elements['maPmMstrCommonDTO.pmId'].value
/*  	  "eqctg_type":"MC",
 	  "eqloc_id":workFinsEquipListForm.elements['maPmMstrCommonDTO.eqlocId'].value */
 	   });
	pointDescAc.setTable("TASTWRKPOINT");
	pointDescAc.setAcResultMap({
        "maPmTrendChartDTO.pmPointNo":"stdCheckPointNo"
    });
	pointDescAc.init();
    
	/**주기타입*/
    acSysDesc("maPmTrendChartDTO.filterPeriodTypeDesc","maPmTrendChartDTO.filterPeriodType","PERIOD_TYPE");
    /**작업종류*/
    acSysDesc("maPmTrendChartDTO.filterWoTypeDesc","maPmTrendChartDTO.filterWoTypeId","WO_TYPE");
    /** 작업분류*/
    acSysDesc("maPmTrendChartDTO.filterWorkKindDesc","maPmTrendChartDTO.filterWorkKindId","WORK_KIND");
}


/*작업종류 선택후 실행*/
function afterAutoCmpt(code)
{
    if(code=="maPmTrendChartDTO.filterWoTypeDesc")
    {
        var listType2 = maPmTrendChartForm.elements['maPmTrendChartDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("maPmTrendChartDTO.filterPmTypeDesc","maPmTrendChartDTO.filterPmTypeId",listType2);
    }
}


/*작업종류 선택후 실행*/
function afterSetValue(lovType)
{
    if(lovType=="WO_TYPE")
    {
        var listType2 = maPmTrendChartForm.elements['maPmTrendChartDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("maPmTrendChartDTO.filterPmTypeDesc","maPmTrendChartDTO.filterPmTypeId",listType2);
    }
}

/**
 * 그리드 초기화
 */
function initGrid()
{
	pmGrid = new dhtmlXGridObject('gridbox');
	pmGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	pmGrid.enableSmartRendering(true,500); 
	pmGrid.attachEvent("onRowSelect",function(id, ind){
		if(!isChartLoading){
			isChartLoading = true;
			//console.log(id);
			//console.log(ind);
			drawChart(id,ind);
		}
		
		goTabPage("workPmiRsltHistList");
	});
	pmGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
		maPmTrendChartForm.elements['maPmTrendChartDTO.pmPointId'].value = "";
    	return sortColumn("maPmTrendChart", this, maPmTrendChartForm, "PMPOINTID)", ind, direction);
	});
	pmGrid.attachEvent("onXLE",function(grdObj,count){setCounter(grdObj,"gridbox")}); pmGrid.init();
	setHeader(pmGrid, "gridbox"); // grid, grid id
}

function initChart(){
	pmChart =  new dhtmlXChart({
		view:"line",
		container:"chartbox",
		value:"#CNT#",
		tooltip:{
			template:"#CNT#"
		},
		item:{
			borderColor: "#FF6633",
			color: "#ffffff"
		},
		line:{
			color:"#FF6633",
			width:2
		},
		xAxis:{
			template:"#DAYS#"
		},
		offset:0,
		yAxis:{
			start:0,
			step:1
		},
		origin:0,
		legend:{
			layout:"x",
			width: 55,
			align:"right",
			toggle:false,
			valign:"bottom",
			values:[
				{text:"<bean:message key='LABEL.resultVal'/>",color:"#FF7171"},
				{text:"<bean:message key='LABEL.checkMin'/>",color:"#99ccff"},
				{text:"<bean:message key='LABEL.checkMax'/>",color:"#99ccff"}
			],
			margin: 5
		}
	});
	pmChart.addSeries({
		value:"#MINVAL#",
		tooltip:{
			template:"#MINVAL#"
		},item:{
			borderColor: "#99ccff",
			color: "#ffffff"
		},
		line:{
			color:"#99ccff",
			width:1
		}
	});
	pmChart.addSeries({
		value:"#MAXVAL#",
		tooltip:{
			template:"#MAXVAL#"
		},item:{
			borderColor: "#99ccff",
			color: "#ffffff"
		},
		line:{
			color:"#99ccff",
			width:1
		}
	});
}

function drawChart(id, ind){
	//console.log(pmGrid.getColIndexById("ASMBPOINT"));
	//console.log(pmGrid.cells(id, pmGrid.getColIndexById("ASMBPOINT")).getValue());
	
	//차트 title설정
	document.getElementById("chartDiv").innerText = 
// 		"<bean:message key='LABEL.checkPoint'/>"+": "+pmGrid.cells(id, pmGrid.getColIndexById("EQUIPDESC")).getValue()
		"<bean:message key='LABEL.checkPoint'/>"+": "+getValueById(pmGrid, id, 'EQUIPDESC')
// 		+", "+pmGrid.cells(id, pmGrid.getColIndexById("ASMBPOINT")).getValue()
		+", "+getValueById(pmGrid, id, 'ASMBPOINT')
		+" "+ "<bean:message key='LABEL.period'/>"+": "
		+maPmTrendChartForm.elements['maPmTrendChartDTO.filterStartDate'].value+" ~ "
		+maPmTrendChartForm.elements['maPmTrendChartDTO.filterEndDate'].value;
	
// 		maPmTrendChartForm.elements['maPmTrendChartDTO.pmPointId'].value = pmGrid.cells(id, pmGrid.getColIndexById("PMPOINTID")).getValue();
// 		maPmTrendChartForm.elements['maPmTrendChartDTO.equipId'].value = pmGrid.cells(id, pmGrid.getColIndexById("EQUIPID")).getValue();
		
		maPmTrendChartForm.elements['maPmTrendChartDTO.pmPointId'].value = getValueById(pmGrid, id, 'PMPOINTID');
		maPmTrendChartForm.elements['maPmTrendChartDTO.equipId'].value = getValueById(pmGrid, id, 'EQUIPID');
		maPmTrendChartForm.elements['maPmTrendChartDTO.filterPmTypeId'].value = getValueById(pmGrid, id, 'PMTYPE');
		maPmTrendChartForm.elements['maPmTrendChartDTO.pmPointNo'].value = getValueById(pmGrid, id, 'PMPOINTNO');
		maPmTrendChartForm.elements['maPmTrendChartDTO.pmNo'].value = getValueById(pmGrid, id, 'PMNO');
		
	findBmChart();
}
$(window).resize(function(){
    pmChart.resize();
});
/**
 * 현재 셋팅된 조건으로 값을 조회하여 예방점검경향분석 그리드에 셋팅한다.
 */
function findBmGridList(sheetAction)
{
    var url = contextPath + "/maPmTrendChart.do";

    maPmTrendChartForm.elements['strutsAction'].value = '<%=MaPmTrendChartAction.PMTREND_LIST_FIND%>';
    
    maPmTrendChartForm.elements['maPmTrendChartDTO.pmPointId'].value = "";
    maPmTrendChartForm.elements['maPmTrendChartDTO.filterPmTypeId'].value = "";
    maPmTrendChartForm.elements['maPmTrendChartDTO.pmPointNo'].value = "";
    maPmTrendChartForm.elements['maPmTrendChartDTO.pmNo'].value = ""
    
    doGridAction(sheetAction, pmGrid, "gridbox", url, FormQueryString(maPmTrendChartForm), "PMPOINTID","Y");
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 예방점검경향분석 차트에 셋팅한다.
 */
function findBmChart()
{
    var url = contextPath + "/maPmTrendChart.do";
    maPmTrendChartForm.elements['strutsAction'].value = '<%=MaPmTrendChartAction.PMTREND_CHART_FIND%>';

    pmChart.clearAll(); 
    
    $.post(url,FormQueryString(maPmTrendChartForm), function(_data){
    	pmChart.parse(_data,"json");
    	isChartLoading = false;
    });
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	if(checkValidation()) return;
	
	//차트 title 변경
	document.getElementById("chartDiv").innerText = "Chart";
	if(pmChart!=null)
		pmChart.clearAll(); 
	
	findBmGridList("Search");
}

/**
* Tab 이동시 호출
*/
function goTabPage(pageId)
{
   tabValidationCheck(pmGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
	var form = document.maPmTrendChartForm;

	form.elements['workPmiRsltHistListDTO.pmPointId'].value = getValueById(pmGrid, selectedId,'PMPOINTID');
	form.elements['workPmiRsltHistListDTO.filterStartDate'].value = maPmTrendChartForm.elements['maPmTrendChartDTO.filterStartDate'].value;
	form.elements['workPmiRsltHistListDTO.filterEndDate'].value = maPmTrendChartForm.elements['maPmTrendChartDTO.filterEndDate'].value;
	form.elements['workPmiRsltHistListDTO.equipId'].value = getValueById(pmGrid, selectedId,'EQUIPID');
	form.elements['workPmiRsltHistListDTO.pmPointNo'].value = maPmTrendChartForm.elements['maPmTrendChartDTO.pmPointNo'].value
	form.elements['workPmiRsltHistListDTO.pmNo'].value = maPmTrendChartForm.elements['maPmTrendChartDTO.pmNo'].value;
	
	goCommonTabPage(maPmTrendChartForm, '<%=WorkPmiRsltHistListAction.WORK_PMI_RSLT_HIST_LIST_INIT%>', pageId);
}


/**
 *  엑셀 다운
 */
 function goExcel()
 {
 	excelAction(pmGrid);
 } 


 /**
  * goBdreport
  */
  function goBdreport(){
      
      var pmPointId=maPmTrendChartForm.elements['maPmTrendChartDTO.pmPointId'].value;
      var pmPointNo=maPmTrendChartForm.elements['maPmTrendChartDTO.pmPointNo'].value;
      if(pmPointId == null||pmPointId =="")
      {
    	  alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
    	  return;
      }
      
      var startDate=dateToData(maPmTrendChartForm.elements['maPmTrendChartDTO.filterStartDate'].value);
      var endDate=dateToData(maPmTrendChartForm.elements['maPmTrendChartDTO.filterEndDate'].value);
      var year=endDate.substring(0,4);
      
      openUbiReport("pmPointChart", "compNo="+loginUser.compNo+"&pmPointId="+pmPointId+"&startDate="+startDate+"&endDate="+endDate+"&year="+year+"&pmPointNo="+pmPointNo);
  }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maPmTrendChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maPmTrendChartDTO.pmPointId"/>
<html:hidden property="maPmTrendChartDTO.filterEquipId"/>
<html:hidden property="maPmTrendChartDTO.filterEqLocId"/>
<html:hidden property="maPmTrendChartDTO.filterEqCtgId"/>
<html:hidden property="maPmTrendChartDTO.filterPlfTypeId"/>
<html:hidden property="maPmTrendChartDTO.filterPlfTypeDesc"/>
<html:hidden property="maPmTrendChartDTO.filterDeptId"/>
<html:hidden property="maPmTrendChartDTO.filterMainMngId"/>
<html:hidden property="maPmTrendChartDTO.filterSubMngId"/>
<html:hidden property="maPmTrendChartDTO.filterWoTypeId"/>
<html:hidden property="maPmTrendChartDTO.filterPmTypeId"/>
<html:hidden property="maPmTrendChartDTO.filterWorkKindId"/>
<html:hidden property="maPmTrendChartDTO.filterStwrkPointId"/>
<html:hidden property="maPmTrendChartDTO.filterPeriodType"/>

<html:hidden property="maPmTrendChartDTO.equipId"/>
<html:hidden property="maPmTrendChartDTO.pmPointNo"/>
<html:hidden property="maPmTrendChartDTO.pmNo"/>

<html:hidden property="workPmiRsltHistListDTO.pmPointId"/>
<html:hidden property="workPmiRsltHistListDTO.pmPointNo"/>
<html:hidden property="workPmiRsltHistListDTO.pmNo"/>
<html:hidden property="workPmiRsltHistListDTO.filterStartDate"/>
<html:hidden property="workPmiRsltHistListDTO.filterEndDate"/>
<html:hidden property="workPmiRsltHistListDTO.equipId"/>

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
				<!-- 설비명 -->
				<div class="field">
					<label><bean:message key="LABEL.equipName"/></label>
					<div class="input_box">
						<html:text property="maPmTrendChartDTO.filterEquipDesc" tabindex="10"/>
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
				<!-- 위치 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="maPmTrendChartDTO.filterEqLocDesc" tabindex="20" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 종류 -->
				<div class="field">
					<label><bean:message key="MENU.EQCTG"/></label>
					<div class="input_box">
						<html:text property="maPmTrendChartDTO.filterEqCtgDesc" tabindex="30" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 관리부서 -->
				<div class="field">
					<label><bean:message key="LABEL.mngDept"/></label>
					<div class="input_box">
						<html:text property="maPmTrendChartDTO.filterDeptDesc" tabindex="50" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 법정설비여부 -->
				<div class="field">
					<label><bean:message key="LABEL.isLawEq"/></label>
					<div class="input_box">
						<html:text property="maPmTrendChartDTO.filterIsLawEq" tabindex="60" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 관리자(정) -->
				<div class="field">
					<label><bean:message key="LABEL.mainManager"/></label>
					<div class="input_box">
						<html:text property="maPmTrendChartDTO.filterMainMngName" tabindex="70" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 제작사 -->
				<div class="field">
					<label><bean:message key="LABEL.maker"/></label>
					<div class="input_box">
						<html:text property="maPmTrendChartDTO.filterMaker" tabindex="80"/>
					</div>
				</div>
				<!-- 관리자(부) -->
				<div class="field">
					<label><bean:message key="LABEL.subManager"/></label>
					<div class="input_box">
						<html:text property="maPmTrendChartDTO.filterSubMngName" tabindex="90" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 모델 -->
				<div class="field">
					<label><bean:message key="LABEL.model"/></label>
					<div class="input_box">
						<html:text property="maPmTrendChartDTO.filterModelNo" tabindex="100"/>
					</div>
				</div>
				<!-- 점검일자 -->
				<div class="field">
					<label><bean:message key="LABEL.inspectDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="maPmTrendChartDTO.filterStartDate" tabindex="110" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="maPmTrendChartDTO.filterEndDate" tabindex="120" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				
				  <!-- 작업종류  -->
                <div class="field">
                    <label><bean:message key="LABEL.woType"/></label>
                    <div class="input_box">
                        <html:text property="maPmTrendChartDTO.filterWoTypeDesc" tabindex="130"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                 <!-- 작업형태  -->
                <div class="field">
                    <label><bean:message key="LABEL.pmType"/></label>
                    <div class="input_box">
                        <html:text property="maPmTrendChartDTO.filterPmTypeDesc" tabindex="140"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                    <!-- 작업분류  -->
                <div class="field">
                    <label><bean:message key="LABEL.workKind"/></label>
                    <div class="input_box">
                        <html:text property="maPmTrendChartDTO.filterWorkKindDesc" tabindex="150"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 표준점검항목  -->
                <div class="field">
                    <label><bean:message key="LABEL.stdPoint2"/></label>
                    <div class="input_box">
                        <html:text property="maPmTrendChartDTO.filterStwrkPointDesc" tabindex="155"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 점검항목명 -->
				<div class="field">
					<label><bean:message key="LABEL.checkPoint"/></label>
					<div class="input_box">
						<html:text property="maPmTrendChartDTO.filterCheckPoint" tabindex="160"/>
					</div>
				</div>
				<!-- 주기  -->
                <div class="field">
                    <label><bean:message key="LABEL.cycleDesc"/></label>
                    <div class="datetime_wrap">
	                    <div class="input_box">
	                    		<html:text property="maPmTrendChartDTO.filterCycle" tabindex="35"/>
	                    </div>
	                    <div class="input_box">
	                        <html:text property="maPmTrendChartDTO.filterPeriodTypeDesc" tabindex="35"/>
	                        <p class="open_spop"><a><span>조회</span></a></p>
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
		<div class="article_box">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:270px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx" id="chartDiv"><bean:message key="LABEL.chart"/></div>
			</div>
			<div class="function_box">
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
				<div id="chartbox" style="width:100%;height:270px;background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>