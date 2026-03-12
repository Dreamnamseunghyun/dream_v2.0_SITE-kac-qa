<%--===========================================================================
라인고장분석
author  kim21017
version $Id: maBmLnChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.rpt.mabmlnchart.action.MaBmLnChartAction" %>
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
<!-- 라인고장분석 -->
<title><bean:message key='MENU.BMLNCHART'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var bmGrid;			//라인고장분석 그리드
var bmChart;		//라인고장분석 차트
var isChartLoading = false;
var selectedId, selectedInd;

var deptAc;
var equipDescAc;
var eqLocDescAc;
var eqCtgTypeAc;
var mainMngAc;
var subMngAc;

function loadPage() 
{
	//년도 세팅
	maBmLnChartForm.elements['maBmLnChartDTO.filterYyyy'].value = dateToData(getToday()).substr(0, 4);

	//부서정보 세팅
	maBmLnChartForm.elements['maBmLnChartDTO.filterDeptId'].value    = "<%=user.getDeptId()%>";
	maBmLnChartForm.elements['maBmLnChartDTO.filterDeptDesc'].value  = "<%=user.getDeptDesc()%>";
	if(loginUser.eqLocId!='null'){
		maBmLnChartForm.elements['maBmLnChartDTO.filterEqLocId'].value = loginUser.eqLocId;
		maBmLnChartForm.elements['maBmLnChartDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
	}
	//그리드 초기화
	initGrid();
	//차트 초기화
	initChart();
	
	goSearch();
	
    deptAc = new autoC({"maBmLnChartDTO.filterDeptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "maBmLnChartDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    equipDescAc = new autoC({"maBmLnChartDTO.filterEquipDesc":"description"});
    equipDescAc.setAcDisplay("DESCRIPTION");
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
        "maBmLnChartDTO.filterEquipId":"equip_id"
    });
    equipDescAc.init();
    
    eqLocDescAc = new autoC({"maBmLnChartDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "maBmLnChartDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    eqCtgTypeAc = new autoC({"maBmLnChartDTO.filterEqCtgDesc":"full_desc"});
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "maBmLnChartDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();

    //법정설비여부 AC
    acSysDesc("maBmLnChartDTO.filterIsLawEq","maBmLnChartDTO.filterIsLawEq","IS_USE",true);
    
    mainMngAc = new autoC({"maBmLnChartDTO.filterMainMngName":"emp_name"});
    mainMngAc.setAcDisplay("EMP_NAME");
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "maBmLnChartDTO.filterMainMngId":"emp_id"
    });
    mainMngAc.init();
    
    subMngAc = new autoC({"maBmLnChartDTO.filterSubMngName":"emp_name"});
    subMngAc.setAcDisplay("EMP_NAME");
    subMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    subMngAc.setTable("TAEMP");
    subMngAc.setAcResultMap({
        "maBmLnChartDTO.filterSubMngId":"emp_id"
    });
    subMngAc.init();
}
/**
 * 그리드 초기화
 */
function initGrid()
{
    bmGrid = new dhtmlXGridObject('gridbox');
    bmGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	bmGrid.setHeader("<bean:message key='LABEL.dept'/>,EQLOCID,<bean:message key='LABEL.line'/>,<bean:message key='LABEL.month1'/>,#cspan"
																	+",<bean:message key='LABEL.month2'/>,#cspan"
																	+",<bean:message key='LABEL.month3'/>,#cspan"
																	+",<bean:message key='LABEL.month4'/>,#cspan"
																	+",<bean:message key='LABEL.month5'/>,#cspan"
																	+",<bean:message key='LABEL.month6'/>,#cspan"
																	+",<bean:message key='LABEL.month7'/>,#cspan"
																	+",<bean:message key='LABEL.month8'/>,#cspan"
																	+",<bean:message key='LABEL.month9'/>,#cspan"
																	+",<bean:message key='LABEL.month10'/>,#cspan"
																	+",<bean:message key='LABEL.month11'/>,#cspan"
																	+",<bean:message key='LABEL.month12'/>,#cspan"
																	+",<bean:message key='LABEL.total2'/>,#cspan"
					);
	bmGrid.attachHeader(["#rspan","EQLOCID","#rspan","<bean:message key='LABEL.cnt2'/>","<bean:message key='LABEL.time'/>"
					                              ,"<bean:message key='LABEL.cnt2'/>","<bean:message key='LABEL.time'/>"
					                              ,"<bean:message key='LABEL.cnt2'/>","<bean:message key='LABEL.time'/>"
					                              ,"<bean:message key='LABEL.cnt2'/>","<bean:message key='LABEL.time'/>"
					                              ,"<bean:message key='LABEL.cnt2'/>","<bean:message key='LABEL.time'/>"
					                              ,"<bean:message key='LABEL.cnt2'/>","<bean:message key='LABEL.time'/>"
					                              ,"<bean:message key='LABEL.cnt2'/>","<bean:message key='LABEL.time'/>"
					                              ,"<bean:message key='LABEL.cnt2'/>","<bean:message key='LABEL.time'/>"
					                              ,"<bean:message key='LABEL.cnt2'/>","<bean:message key='LABEL.time'/>"
					                              ,"<bean:message key='LABEL.cnt2'/>","<bean:message key='LABEL.time'/>"
					                              ,"<bean:message key='LABEL.cnt2'/>","<bean:message key='LABEL.time'/>"
					                              ,"<bean:message key='LABEL.cnt2'/>","<bean:message key='LABEL.time'/>"
					                              ,"<bean:message key='LABEL.cnt2'/>","<bean:message key='LABEL.time'/>"
			            ]);
	bmGrid.setColumnIds("DEPTDESC,EQLOCID,EQLOCDESC,CNT01,TIME01"
									  +",CNT02,TIME02"
									  +",CNT03,TIME03"
									  +",CNT04,TIME04"
									  +",CNT05,TIME05"
									  +",CNT06,TIME06"
									  +",CNT07,TIME07"
									  +",CNT08,TIME08"
									  +",CNT09,TIME09"
									  +",CNT10,TIME10"
									  +",CNT11,TIME11"
									  +",CNT12,TIME12"
									  +",CNT,TIME"
						);
	bmGrid.setInitWidths("150,100,110"+getWords(26,"43"));
	bmGrid.setColAlign("left,left,left"+getWords(26,"center"));
	bmGrid.setColTypes("ro,ro,ro"+getWords(26,"ro"));
	bmGrid.setColumnHidden(1,true);
	bmGrid.attachEvent("onXLE",function(grdObj,count){setCounter(grdObj,"gridbox")});
	bmGrid.attachEvent("onRowSelect", function(id,ind){
		if(!isChartLoading){
			isChartLoading = true;
			drawChart(id,ind);
			selectedId = id;
			selectedInd = ind;
		}
	});
	bmGrid.attachEvent("onRowDblClicked", function(id,ind){
		goWoList(id,ind);
	});
	bmGrid.init();
}

function initChart(){
	bmChart =  new dhtmlXChart({
		view:"line",
		container:"chartbox",
		value:"#CNT#",
		tooltip:{
			template:"#CNT#"
		},
		item:{
			borderColor: "#FF7171",
			color: "#ffffff"
		},
		line:{
			color:"#FF7171",
			width:2
		},
		xAxis:{
			template:"'#MONTH#"
		},
		offset:0,
		yAxis:{
			start:0,
			step:1
		}
	});
}

function goWo(){
	goWoList(selectedId, selectedInd);
}

function goWoList(id, ind){
	if(typeof id=="undefined"||typeof ind=="undefined") return ;
	
	//클릭한 컬럼의 일자.
	var yyyy = maBmLnChartForm.elements['maBmLnChartDTO.yyyy'].value;
	var mm = bmGrid.getColumnId(ind).substring(bmGrid.getColumnId(ind).length-2,bmGrid.getColumnId(ind).length);
	var fromYyyyMmDd = yyyy+mm+"01";
	var toYyyyMmDd = yyyy+mm+"31";
	//부서정보
	var deptId = maBmLnChartForm.elements['maBmLnChartDTO.filterDeptId'].value;
	var deptDesc = maBmLnChartForm.elements['maBmLnChartDTO.filterDeptDesc'].value;
	//위치정보
	var eqLocId = bmGrid.cells(id, bmGrid.getColIndexById("EQLOCID")).getValue();
	var eqLocDesc = bmGrid.cells(id, bmGrid.getColIndexById("EQLOCDESC")).getValue();
	
	if(eqLocId == ""){
		eqLocDesc = "";
	}
	
	//25이상의 컬럼은 합계 컬럼.
	if(ind>25||ind<3){
		fromYyyyMmDd = yyyy+"0101";
		toYyyyMmDd = yyyy+"1231";
	}
	var url   = contextPath + "/maWoResultMstrList.do";
	//팝업사이즈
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
				"&maWoResultMstrCommonDTO.filterStartDate="+fromYyyyMmDd+
				"&maWoResultMstrCommonDTO.filterEndDate="+toYyyyMmDd+
				"&maWoResultMstrCommonDTO.filterWoTypeId=BM"+
				"&maWoResultMstrCommonDTO.filterWoStatus=C"+
				"&maWoResultMstrCommonDTO.filterDeptId="+deptId+
				"&maWoResultMstrCommonDTO.filterDeptDesc="+deptDesc+
				"&maWoResultMstrCommonDTO.filterEqLocId="+eqLocId+
				"&maWoResultMstrCommonDTO.filterEqLocDesc="+eqLocDesc;
	//post 전송
	openWindowWithPost(url, "CHART_WO_LIST_POPUP", param, pos);
}
function drawChart(id, ind){
	//차트 title설정
	document.getElementById("chartDiv").innerText = 
		bmGrid.cells(id, bmGrid.getColIndexById("EQLOCDESC")).getValue()+" (<bean:message key='LABEL.cnt2'/>)";
	maBmLnChartForm.elements['maBmLnChartDTO.eqlocId'].value = bmGrid.cells(id, bmGrid.getColIndexById("EQLOCID")).getValue();
	
	findBmChart();
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 라인고장분석 그리드에 셋팅한다.
 */
function findBmGridList()
{
    var url = contextPath + "/maBmLnChart.do";
    maBmLnChartForm.elements['strutsAction'].value = '<%=MaBmLnChartAction.BM_LIST_FIND%>';

    bmGrid.clearAll(); 
    setLoading("gridbox");
    
    $.post(url,FormQueryString(maBmLnChartForm), function(_data){
    	bmGrid.parse(_data,findBmChart,"js");
    });
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 라인고장분석 차트에 셋팅한다.
 */
function findBmChart()
{
    var url = contextPath + "/maBmLnChart.do";
    maBmLnChartForm.elements['strutsAction'].value = '<%=MaBmLnChartAction.BM_CHART_FIND%>';

    bmChart.clearAll();
    
    $.post(url,FormQueryString(maBmLnChartForm), function(_data){
    	bmChart.parse(_data,"json");
    	isChartLoading = false;
    });
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	//validation
	if(checkRequireValue("maBmLnChartDTO.filterYyyy","<bean:message key='LABEL.year'/>")) return;
	//차트 title 변경
	document.getElementById("chartDiv").innerText = "<bean:message key='LABEL.total2'/> ( <bean:message key='LABEL.cnt2'/> )";
	maBmLnChartForm.elements['maBmLnChartDTO.yyyy'].value = maBmLnChartForm.elements['maBmLnChartDTO.filterYyyy'].value;
	findBmGridList();
}

/**
 *  엑셀 다운
 */
 function goExcel()
 {
 	excelAction(bmGrid);
 } 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maBmLnChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maBmLnChartDTO.filterDeptId"/>
<html:hidden property="maBmLnChartDTO.yyyy"/>
<html:hidden property="maBmLnChartDTO.eqlocId"/>
<html:hidden property="maBmLnChartDTO.filterMainMngId"/>
<html:hidden property="maBmLnChartDTO.filterSubMngId"/>
<html:hidden property="maBmLnChartDTO.filterEqLocId"/>
<html:hidden property="maBmLnChartDTO.filterEqCtgId"/>
<html:hidden property="maBmLnChartDTO.filterEquipId"/>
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
				<!-- 년 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.year"/></label>
					<div class="input_read">
						<html:text property="maBmLnChartDTO.filterYyyy" tabindex="10" readonly="true"/>
						<p class="open_year_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="maBmLnChartDTO.filterDeptDesc" tabindex="20" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 위치 -->
				<div class="field">
					<label><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="maBmLnChartDTO.filterEqLocDesc" tabindex="30"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 종류 -->
				<div class="field">
					<label><bean:message key="LABEL.type"/></label>
					<div class="input_box">
						<html:text property="maBmLnChartDTO.filterEqCtgDesc" tabindex="40"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 설비-->
				<div class="field">
					<label><bean:message key="LABEL.equipDesc"/></label>
					<div class="input_box">
						<html:text property="maBmLnChartDTO.filterEquipDesc" tabindex="50" />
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
						<html:text property="maBmLnChartDTO.filterMainMngName" tabindex="60" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 관리자(부) -->
				<div class="field">
					<label><bean:message key="LABEL.subManager"/></label>
					<div class="input_box">
						<html:text property="maBmLnChartDTO.filterSubMngName" tabindex="70" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 법정설비여부 -->
				<div class="field">
					<label><bean:message key="LABEL.isLawEq"/></label>
					<div class="input_box">
						<html:text property="maBmLnChartDTO.filterIsLawEq" tabindex="80" />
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
				<div class="b_line"></div> 
				<div class="fb_group1">
					 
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