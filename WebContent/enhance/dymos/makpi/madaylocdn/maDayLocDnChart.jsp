<%--===========================================================================
일일보전지표
author  kim21017
version $Id: maDayLocDnChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.madaylocdn.action.MaDayLocDnChartAction" %>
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
<!-- 일일보전지표 -->
<title><bean:message key='MENU.DAYLOCDN'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var lnGrid;			//라인별
var eqGrid;			//설비종류별

/** 자동완성 변수 */
var plantTypeAc;

var lang = loginUser.locale;

function loadPage() 
{
	//수리일자 세팅
	maDayLocDnChartForm.elements['maDayLocDnChartDTO.filterWrkDate'].value = getMinusDay(1);

	//라인별 
	initLnGrid();
	//설비종류별 
	initEqGrid();
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maDayLocDnChartForm.elements['maDayLocDnChartDTO.filterPlantId'].value = loginUser.plant;
		maDayLocDnChartForm.elements['maDayLocDnChartDTO.filterPlantDesc'].value = loginUser.plantDesc;
		goSearch();
	}
	
	plantTypeAc = new autoC({"maDayLocDnChartDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setKeyName("maDayLocDnChartDTO.filterPlantId");
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setAcResultMap({
        "maDayLocDnChartDTO.filterPlantId":"plant"
    });
	plantTypeAc.init();
	
}

/**
 * 라인별 그리드 초기화
 */
function initLnGrid()
{
    lnGrid = new dhtmlXGridObject('lngridbox');
    lnGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	lnGrid.setHeader("<bean:message key='LABEL.line'/>"+",<bean:message key='LABEL.line'/>"
					+",<bean:message key='LABEL.dailyStatus'/>"+",#cspan"+",#cspan"
					+",<bean:message key='LABEL.dailyStatus'/>"+",#cspan"+",#cspan"+",#cspan"+",#cspan"
					+",<bean:message key='LABEL.monthlyStatus'/>"+",#cspan"+",#cspan"+",#cspan"+",#cspan"
					+",<bean:message key='LABEL.statMonthlyStatus'/>"+",#cspan"+",#cspan"+",#cspan"
					+"");
	lnGrid.attachHeader("#rspan"+",#rspan"
					+",<bean:message key='LABEL.dailyWorkTime'/>"+",#cspan"+",#cspan"
					+",<bean:message key='LABEL.workTime'/>"
					+",<bean:message key='LABEL.stopTime'/>"
					+",<bean:message key='LABEL.repairTime'/>"
					+",<bean:message key='LABEL.stopFreq'/>"
					+",<bean:message key='LABEL.repairFreq'/>"
					+",<bean:message key='LABEL.workTime'/>"
					+",<bean:message key='LABEL.stopTime'/>"
					+",<bean:message key='LABEL.repairTime'/>"
					+",<bean:message key='LABEL.stopFreq'/>"
					+",<bean:message key='LABEL.repairFreq'/>"
					+",<bean:message key='LABEL.MTBF'/>"
					+",<bean:message key='LABEL.MTTR'/>"
					+",<bean:message key='LABEL.MTBA'/>"
					+",<bean:message key='LABEL.ratio'/>"
			);
	lnGrid.attachHeader("#rspan"+",#rspan"
			+",<bean:message key='LABEL.morning'/>"
			+",<bean:message key='LABEL.evening'/>"
			+",<bean:message key='LABEL.night'/>"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
	);
	lnGrid.setColumnIds("EQLOCID,EQLOCDESC,WORKTIMEDS,WORKTIMEES,WORKTIMENS,DWORKTIME,DSTOPTIME,DREPAIRTIME,DSTOPFREQ,DREPAIRFREQ,MWORKTIME,MSTOPTIME,MREPAIRTIME,MSTOPFREQ,MREPAIRFREQ,MTBF,MTTR,MTBA,RATIO");
	lnGrid.setInitWidths("100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100");
	lnGrid.setColAlign("left,left,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right");
	lnGrid.setColTypes("ro,ro,ro,ro,ro,ro,ro,ro,ro,ron,ron,ron,ro,ro,ro,ro,ro,ro,ro");
	lnGrid.setColumnHidden(0,true);
	lnGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"lngridbox"); });
	lnGrid.attachEvent("onRowSelect", function(id,ind){
	});
	lnGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	lnGrid.init();
}

/**
 * 설비종류별 그리드 초기화
 */
function initEqGrid()
{
	eqGrid = new dhtmlXGridObject('eqgridbox');
    eqGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    eqGrid.setHeader("<bean:message key='LABEL.line'/>"+",<bean:message key='LABEL.line'/>"
    			+",<bean:message key='LABEL.content'/>"+",<bean:message key='LABEL.content'/>"
				+",<bean:message key='LABEL.dailyStatus'/>"+",#cspan"+",#cspan"+",#cspan"+",#cspan"+",#cspan"+",#cspan"+",#cspan"+",#cspan"+",#cspan"+",#cspan"+",#cspan"+",#cspan"+",#cspan"
				+",<bean:message key='LABEL.monthlyStatus'/>"+",#cspan"+",#cspan"+",#cspan"
				+",<bean:message key='LABEL.statMonthlyStatus'/>"+",#cspan"+",#cspan"+",#cspan"
				+"");
	eqGrid.attachHeader("#rspan"+",#rspan"
				+",#rspan"+",#rspan"
				+",<bean:message key='LABEL.stopTime'/>"+",#cspan"+",#cspan"+",#cspan"+",#cspan"+",#cspan"
				+",<bean:message key='LABEL.dailyStopTime'/>"
				+",<bean:message key='LABEL.repairTime'/>"+",#cspan"+",#cspan"+",#cspan"+",#cspan"+",#cspan"
				+",<bean:message key='LABEL.dailyRepairTime'/>"
				+",<bean:message key='LABEL.stopTime'/>"
				+",<bean:message key='LABEL.repairTime'/>"
				+",<bean:message key='LABEL.stopFreq'/>"
				+",<bean:message key='LABEL.repairFreq'/>"
				+",<bean:message key='LABEL.MTBF'/>"
				+",<bean:message key='LABEL.MTTR'/>"
				+",<bean:message key='LABEL.MTBA'/>"
				+",<bean:message key='LABEL.ratio'/>"
		);
	eqGrid.attachHeader("#rspan"+",#rspan"
		+",#rspan"+",#rspan"
		+",<bean:message key='LABEL.morning'/>"+",#cspan"
		+",<bean:message key='LABEL.evening'/>"+",#cspan"
		+",<bean:message key='LABEL.night'/>"+",#cspan"
		+",#rspan"
		+",<bean:message key='LABEL.morning'/>"+",#cspan"
		+",<bean:message key='LABEL.evening'/>"+",#cspan"
		+",<bean:message key='LABEL.night'/>"+",#cspan"
		+",#rspan"
		+",#rspan"
		+",#rspan"
		+",#rspan"
		+",#rspan"
		+",#rspan"
		+",#rspan"
		+",#rspan"
		+",#rspan"
	);
	eqGrid.attachHeader("#rspan"+",#rspan"
			+",#rspan"+",#rspan"
			+",<bean:message key='LABEL.time1'/>"
			+",<bean:message key='LABEL.freq'/>"
			+",<bean:message key='LABEL.time1'/>"
			+",<bean:message key='LABEL.freq'/>"
			+",<bean:message key='LABEL.time1'/>"
			+",<bean:message key='LABEL.freq'/>"
			+",#rspan"
			+",<bean:message key='LABEL.time1'/>"
			+",<bean:message key='LABEL.freq'/>"
			+",<bean:message key='LABEL.time1'/>"
			+",<bean:message key='LABEL.freq'/>"
			+",<bean:message key='LABEL.time1'/>"
			+",<bean:message key='LABEL.freq'/>"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
			+",#rspan"
		);
	eqGrid.setColumnIds("EQLOCID,EQLOCDESC,EQCTGID,EQCTGDESC,DSTOPTIMEDS,DSTOPFREQDS,DSTOPTIMENS,DSTOPFREQNS,DSTOPTIMEES,DSTOPFREQES,DSTOPTIME,DREPAIRTIMEDS,DREPAIRFREQDS,DREPAIRTIMENS,DREPAIRFREQNS,DREPAIRTIMEES,DREPAIRFREQES,DREPAIRTIME,MSTOPTIME,MREPAIRTIME,MSTOPFREQ,MREPAIRFREQ,MTBF,MTTR,MTBA,RATIO");
	eqGrid.setInitWidths("100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100");
	eqGrid.setColAlign("left,left,left,left,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right");
	eqGrid.setColTypes("ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro");
	eqGrid.setColumnHidden(0,true);
	eqGrid.setColumnHidden(2,true);
	eqGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"eqgridbox"); setRowSpan(eqGrid,"EQLOCDESC"); });
	eqGrid.attachEvent("onRowSelect", function(id,ind){
	});
	eqGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	eqGrid.init();
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 라인별 그리드에 셋팅한다.
 */
function findLnGridList()
{
    var url = contextPath + "/maDayLocDnChart.do";
    maDayLocDnChartForm.elements['strutsAction'].value = '<%=MaDayLocDnChartAction.LN_LIST_FIND%>';

    lnGrid.clearAll();
    setLoading("lngridbox");
    //라인별 그리드 초기화
//     initLnGrid();
    
    $.post(url,FormQueryString(maDayLocDnChartForm), function(_data){
    	//조회 후 findEqGridList 메서드 실행
    	lnGrid.setNumberFormat("0,000",getCoumnIdx(lnGrid,"MWORKTIME"),".",",");
    	lnGrid.parse(_data,findEqGridList,"js");
    });
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 설비종류별 그리드에 셋팅한다.
 */
function findEqGridList()
{
    var url = contextPath + "/maDayLocDnChart.do";
    maDayLocDnChartForm.elements['strutsAction'].value = '<%=MaDayLocDnChartAction.EQ_LIST_FIND%>';

    eqGrid.clearAll();
    setLoading("eqgridbox");
    //설비종류별 그리드 초기화
//     initEqGrid();
    
    $.post(url,FormQueryString(maDayLocDnChartForm), function(_data){
    	eqGrid.parse(_data,"js");
    });
}


/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	//validation
	if(checkValidation()) return;
	
	
    findLnGridList();
}

/**
 * 라인별  엑셀 다운
 */
 function goLnExcel()
 {
 	excelAction(lnGrid);
 } 
/**
 * 설비종류별  엑셀 다운
 */
 function goEqExcel()
 {
 	excelAction(eqGrid);
 } 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maDayLocDnChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maDayLocDnChartDTO.filterPlantId"/>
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
				<!-- 일자 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.woDate"/></label>
					<div class="input_box">
						<html:text property="maDayLocDnChartDTO.filterWrkDate" tabindex="10" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maDayLocDnChartDTO.filterPlantDesc" tabindex="20" />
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
				<div class="stitle_tx"><bean:message key="LABEL.lineStatus"/></div>
			</div>
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goLnExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="lngridbox" style="width:100%; height:483px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.equipmentStatus"/></div>
			</div>
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goEqExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
					</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="eqgridbox" style="width:100%; height:483px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>