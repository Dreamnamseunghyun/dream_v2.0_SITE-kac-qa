<%--===========================================================================
author  nhkim8548
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.pmi.trend.action.KacPmiTrendAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<title><bean:message key="PAGE.kacPmiTrendList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->

<!-- Fusion Charts --> 
<script type="text/javascript" src="common/js/fusioncharts.js"></script>
<script type="text/javascript" src="common/js/themes/fusioncharts.theme.fusion.js"></script>

<script language="javascript">
var lineXAxisData;

function loadPage() 
{
 	setFuncAc();
 	
 	setLineXAxisData();
}

function setFuncAc() {
	equipAc = new autoC({"kacPmiTrendDTO.filterEquipDesc":"description"});
	equipAc.setTable("TAEQUIPMENT");
	equipAc.setAcConditionMap({
  	   "comp_no":loginUser.compNo
  	   });
	equipAc.setAcResultMap({
        "kacPmiTrendDTO.filterEquipId":"equip_id"
    });
	equipAc.init();
}

function goSearch()
{
	setLineXAxisData();
}	

function setLineXAxisData()
{
	var url = contextPath + "/kacPmiTrendList.do";
	kacPmiTrendForm.strutsAction.value = '<%=KacPmiTrendAction.PMI_TREND_LINEXAXIS_FIND %>';
 	
    $.post(url,FormQueryString(kacPmiTrendForm), function(_data){
    	var obj = JSON.parse(_data);
    	var cnt = obj.data.length;
    	
    	lineXAxisData = "";
    	
    	for(var i=0; i<cnt; i++){
    		if(i!=0)
    			lineXAxisData += ",";
    		lineXAxisData += "{\"label\" : \""+ obj.data[i].WKORDATE +"\" }"
    	}
    	lineXAxisData = "{\"data\":["+ lineXAxisData +"] }";
    	findLineChart();
    });
}

function findLineChart(idx,plant,line){
	var url = contextPath + "/kacPmiTrendList.do";
	kacPmiTrendForm.strutsAction.value = '<%=KacPmiTrendAction.PMI_TREND_CHART_FIND %>';
 	
    $.post(url,FormQueryString(kacPmiTrendForm), function(_data){
 	 	 initLineFusionChart(_data);
    });
}

function getObjCode(obj,cnt)
{
	var rsltObj = [];
	$.each(obj, function(i, el){
		if($.inArray(el, rsltObj) === -1) rsltObj.push(el);
	});
	
	return rsltObj;
}

function setChartData(obj,causeObj,cnt)
{
	var rsltData = {};
	var innerData = '';
	var innerDataName = '';
	var innerDataArr = new Array();
	var outerDataArr = new Array();
	var pmPointId = '';
	
	var a = 0;

	// 갯수만큼 ojbect 생성하기
	while(a<causeObj.length)
	{
		innerData = '';
		pmPointId = obj.data[a].PMPOINTID;
		
		for( i = 0; i<cnt; i++)
		{
			if(causeObj[a]==obj.data[i].CHECKPOINT)
			{
				innerData = '{"value" : "'+obj.data[i].RESULTVALUE+'" }'; 
				
				innerDataArr.push(JSON.parse('{"value" : "'+obj.data[i].RESULTVALUE+'" }'));
				innerDataName = obj.data[i].CHECKPOINT
			} // end of if 
		} // end of for

		a++;

		outerDataArr.push(JSON.parse(' { "seriesname" : "'+ innerDataName +'",  "data" : ' + JSON.stringify(innerDataArr) + ', "initiallyHidden":"1"  }'));
		innerDataArr = [];
	} // end of while
	
	return outerDataArr;
}

function initLineFusionChart(_data) 
{
	var myObj = JSON.parse(_data);
	
	var dateObj = JSON.parse(lineXAxisData);	//x축 데이터 (월)
	
	var CHECKPOINT = [];
	
	var contentsCnt = myObj.data.length;
	
	for( i = 0; i<contentsCnt; i++)
	{
		CHECKPOINT.push(myObj.data[i].CHECKPOINT);
	}
	
	var causeObj = getObjCode(CHECKPOINT,contentsCnt);
	
	//차트 데이터 만들기
	var rsltChartData = setChartData(myObj, causeObj, contentsCnt);

	//차트 그리기
	var revenueChart = new FusionCharts
	({
        type: 'msline', // The chart type
        renderAt: 'line-chart-container', // Container of the chart
        width: '100%', // Width of the chart
        height: '100%', // Height of the chart
        dataFormat: 'json', // Data type
        dataSource: 
        {
            // Chart Configuration
            "chart": 
            {
                  "xAxisName": ""
                , "baseFontSize" : "14"
                , "baseFont" : "Malgun Gothic"
                , "showToolTip" : "1"
                , "theme": "fusion"
                
   		        //Background color and alpha
   		        , "bgColor": "#ffffff"
   		        , "bgAlpha": "100"
   	        	, "showLegend" : "1"			// 범례보기 (0/1)
   	            , "legendPosition" : "bottom"	// 범례위치 (right/bottom)
   	            , "legendShadow" : "1"			// 범례그림자 (0/1)
   	            , "legendAllowDrag": "0"		// 범례 Drag-able (0/1)
            }, // end of "chart"
            
	    	// Stacked Chart
	     	"categories":
	     		[
			        {
			            "category" : dateObj.data
			        }
	    		],
	    	"dataset": 
	        		rsltChartData
	  	    } // end of dataSource
    });
    
    revenueChart.render();
    
}
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacPmiTrendList">
<html:hidden property="kacPmiTrendDTO.filterEquipId"/>
<html:hidden property="strutsAction"/>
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
					<div class="sfb_wrap" style="display:none;"></div>
				</div>
			<div class="fb_group2"></div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="form_box">
				<!-- 시설물  -->   
				<div class="field_long">
					<label><bean:message key="LABEL.equipDesc"/></label>
					<div class="input_box">
						<html:text property="kacPmiTrendDTO.filterEquipDesc" tabindex="10"/>
							<p class="open_spop">
								<a><span>조회</span></a>
							</p>
					</div>
				</div> 
				<!-- 기간 -->
				<div class="field">
				    <label><bean:message key="LABEL.period"/></label>
					<div class="calendar_wrap">
				    	<div class="input_box input_carendar">
				       		 <html:text property="kacPmiTrendDTO.filterFromDate" tabindex="20" />
				    		<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
				    		<html:text property="kacPmiTrendDTO.filterToDate" tabindex="30" />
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
            <div class="trend_area">
            	<div id="line-chart-container" style="width:100%;height:850px;background-color:white;"></div>
            </div>
        </div>
     </div> <!--  End of section_wrap -->

</html:form> 
</body>
</html>