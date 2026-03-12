<%--===========================================================================
재고지표
author  kim21017
version $Id: maStckChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.mastck.action.MaStckChartAction" %>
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
<!-- 재고지표 -->
<title><bean:message key='MENU.STCKKPI'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var myGrid;			
var isChartLoading = false;

var lang = loginUser.locale;

/** 자동완성 변수 */
var plantTypeAc;
var wareHouseAc;
function loadPage() 
{
	//일자 세팅
	maStckChartForm.elements['maStckChartDTO.filterWrkDate'].value = 
		dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);

	initGrid();
	initChart();
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maStckChartForm.elements['maStckChartDTO.filterPlantId'].value = loginUser.plant;
		maStckChartForm.elements['maStckChartDTO.filterPlantDesc'].value = loginUser.plantDesc;
		goSearch();
	}
	
	plantTypeAc = new autoC({"maStckChartDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setKeyName("maStckChartDTO.filterPlantId");
	plantTypeAc.setAcResultMap({
        "maStckChartDTO.filterPlantId":"plant"
    });
	plantTypeAc.init();
	
	wareHouseAc = new autoC({"maStckChartDTO.filterWcodeDesc":"wname"});
    wareHouseAc.setAcDisplay("WNAME");
    wareHouseAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"wh_categ":"PART"
  	   });
    wareHouseAc.setTable("TAWAREHOUSE");
    wareHouseAc.setAcResultMap({
        "maStckChartDTO.filterWcodeId":"wcode_id"
    });
    wareHouseAc.init();
}

/**
 * 목록 그리드 초기화
 */
function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	myGrid.setHeader("<bean:message key='LABEL.type'/>"
					+",<bean:message key='LABEL.month1'/>"
					+",<bean:message key='LABEL.month2'/>"
					+",<bean:message key='LABEL.month3'/>"
					+",<bean:message key='LABEL.month4'/>"
					+",<bean:message key='LABEL.month5'/>"
					+",<bean:message key='LABEL.month6'/>"
					+",<bean:message key='LABEL.month7'/>"
					+",<bean:message key='LABEL.month8'/>"
					+",<bean:message key='LABEL.month9'/>"
					+",<bean:message key='LABEL.month10'/>"
					+",<bean:message key='LABEL.month11'/>"
					+",<bean:message key='LABEL.month12'/>"
					+"");
	myGrid.setColumnIds("TYPE,MON1,MON2,MON3,MON4,MON5,MON6,MON7,MON8,MON9,MON10,MON11,MON12");
	myGrid.setInitWidths("120,75,75,75,75,75,75,75,75,75,75,75,75");
	myGrid.setColAlign("left,right,right,right,right,right,right,right,right,right,right,right,right");
	myGrid.setColTypes("ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro");
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox");});
	myGrid.attachEvent("onRowSelect", function(id,ind){
	});
	myGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	myGrid.init();
}

/**
 * 차트
 */
function initChart(){
	 myChart =  new dhtmlXChart({
			view:"line",
			container:"chartbox",
			value:"#PLANAMT#",
			item:{
				borderColor: "#58dccd",
				color: "#ffffff"
			},
			line:{
				color: "#58dccd",
				width:3
			},
			tooltip:{
				template:"#PLANAMT#"
			},
			offset:0,
			width:40,
			xAxis:{
				template:"#YYYYMM#"
			},
			yAxis:{
				start:0,
				step:1
			},
			padding:{
				left:35,
				bottom: 50
			},
			origin:0,
			legend:{
				values:[{text:"<bean:message key='LABEL.goalValue'/>",color:"#58dccd"},{text:"<bean:message key='LABEL.amt'/>",color:"#a7ee70"},{text:"<bean:message key='LABEL.total'/>",color:"#ff3636"}],
				valign:"bottom",
				align:"center",
				width:120,
				toggle:false,
				layout:"x",
				margin:10
			}
		});
		myChart.addSeries({
			value:"#STOCKAMT#",
			item:{
				borderColor: "#a7ee70",
				color: "#ffffff"
			},
			line:{
				color:"#a7ee70",
				width:3
			},
			tooltip:{
				template:"#STOCKAMT#"
			}
		});
		myChart.addSeries({
			value:"#TOTALAMT#",
			item:{
				borderColor: "#ff3636",
				color: "#ffffff"
			},
			line:{
				color:"#ff3636",
				width:3
			},
			tooltip:{
				template:"#TOTALAMT#"
			}
		});

}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 목록 그리드에 셋팅한다.
 */
function findGridList()
{
    var url = contextPath + "/maStckChart.do";
    maStckChartForm.elements['strutsAction'].value = '<%=MaStckChartAction.LIST_FIND%>';

    myGrid.clearAll();
    setLoading("gridbox");
    
    $.post(url,FormQueryString(maStckChartForm), function(_data){
    	//조회 후 findDetailGridList 메서드 실행
    	myGrid.parse(_data,"js");
    	if(!isChartLoading){
			isChartLoading = true;
			findChart();
		}
    });
}



function findChart(idx,plant,line){
	var url = contextPath + "/maStckChart.do";
	maStckChartForm.elements['strutsAction'].value = '<%=MaStckChartAction.CHART_FIND%>';
 
    myChart.clearAll(); 
    
    $.post(url,FormQueryString(maStckChartForm), function(_data){
    	myChart.parse(_data,"json");
    	isChartLoading = false;
    });
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	//validation
	if(checkValidation()) return;
    findGridList();
}

/**
 * 엑셀 다운
 */
 function goExcel()
 {
 	excelAction(myGrid);
 } 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maStckChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maStckChartDTO.filterPlantId"/>
<html:hidden property="maStckChartDTO.filterWcodeId"/>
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
					<label class="check"><bean:message key="LABEL.yyyymm"/></label>
					<div class="input_box">
						<html:text property="maStckChartDTO.filterWrkDate" tabindex="10" />
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maStckChartDTO.filterPlantDesc" tabindex="20" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<div class="field">
	        	 	<label><bean:message key="LABEL.wname"/></label>
	        	 	<div class="input_box">
	        	 		<html:text property="maStckChartDTO.filterWcodeDesc" tabindex="30"
	                        onkeydown="validationKeyDown('maStckChartDTO.filterWcodeDesc', 'maStckChartDTO.filterWcodeId');"/>
	                    <p id="wnameSchBtn" class="open_spop">
	                        <a href="javascript:lovWh('maStckChartDTO.filterWcodeId', 'maStckChartDTO.filterWcodeDesc');">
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
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:283px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.stockTrend"/></div>
			</div>
			<div class="function_box list not_fold">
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
				<div id="chartbox" style="width:100%;height:240px;background-color:white;"></div>
			</div>
		</div> 
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>