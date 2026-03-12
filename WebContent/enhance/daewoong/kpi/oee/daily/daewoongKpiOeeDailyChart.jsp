<%--===========================================================================
설비효율 차트(일별)
author  ghlee
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.daewoong.kpi.oee.daily.action.DaewoongKpiOeeDailyDetailListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 설비효율 차트(일별) -->
<title><bean:message key='MENU.dailyOEE'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	var plantnm = $("input[name='daewoongKpiOeeDailyDetailListDTO.plantnm']").val();
	var deptnm = $("input[name='daewoongKpiOeeDailyDetailListDTO.deptnm']").val();
	var partnm = $("input[name='daewoongKpiOeeDailyDetailListDTO.partnm']").val();
	var eqpnm = $("input[name='daewoongKpiOeeDailyDetailListDTO.eqpnm']").val();
	if(eqpnm == "") {
		if(partnm == "") {
			if(deptnm == "") {
				setTitle("daewoongKpiOeeDailyDetailListDTO.plantnm");
			}
			else {
				setTitle("daewoongKpiOeeDailyDetailListDTO.deptnm");
			}
		}
		else {
			setTitle("daewoongKpiOeeDailyDetailListDTO.partnm");
		}
	}
	else {
		setTitle("daewoongKpiOeeDailyDetailListDTO.eqpnm");
	}
	
	initChart();
}

var myLineChart;
/**
 * 차트
 */
function initChart(){
	myLineChart =  new dhtmlXChart({
		view:"line",
		container:"chartbox",
		value:"#RATEOFLOADOP#",
		item:{
			borderColor: "#447900",
			color: "#69ba00"
		},
		line:{
			color:"#69ba00",
			width:2
		},
		tooltip:{
			template:"#DAY#"
		},
		offset:0,
		xAxis:{
			template:"'#DAY#"
		},
		yAxis:{
// 			start:0,
// 			step: 1000,
// 			end: 10000
		},
		padding:{
			left:35,
			bottom: 50
		},
		origin:0,
		legend:{
			values:[{text:"<bean:message key='LABEL.rateOfLoadOp'/>"},{text:"<bean:message key='LABEL.availability'/>"},{text:"<bean:message key='LABEL.productivity'/>"}],
			align:"right",
			valign:"middle",
			layout:"y",
			width: 100,
			margin: 8,
			toggle:true,
			marker:{
				type: "item"
			}
		}
	});
	myLineChart.addSeries({
		value:"#AVAILABILITY#",
		item:{
			borderColor: "#0a796a",
			color: "#4aa397",
			type:"s",
			radius: 4
		},
		line:{
			color:"#4aa397",
			width:2
		},
		tooltip:{
			template:"#DAY#"
		}
	});
	myLineChart.addSeries({
		value:"#PRODUCTIVITY#",
		item:{
			borderColor: "#b7286c",
			color: "#de619c",
			type:"t",
			radius: 4
		},
		line:{
			color:"#de619c",
			width:2
		},
		tooltip:{
			template:"#DAY#"
		}
	});
	
	findChart();

}

function findChart(idx,plant,line){
	var url = contextPath + "/daewoongKpiOeeDailyChart.do";
	var form = document.daewoongKpiOeeDailyDetailListForm;	
	form.strutsAction.value = '<%=DaewoongKpiOeeDailyDetailListAction.OEE_DAILY_DETAIL_LIST_FIND %>';
 	
    $.post(url,FormQueryString(daewoongKpiOeeDailyDetailListForm), function(_data){
    	myLineChart.parse(_data,"json");
    });
}


</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/daewoongKpiOeeDailyChart.do">
<html:hidden property="strutsAction"/>

<html:hidden property="daewoongKpiOeeDailyCommonDTO.filterStartDate"/>
<html:hidden property="daewoongKpiOeeDailyCommonDTO.filterEndDate"/>

<html:hidden property="daewoongKpiOeeDailyDetailListDTO.plantnm"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.deptnm"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.partnm"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.eqpnm"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.plantcd"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.deptcd"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.partcd"/>
<html:hidden property="daewoongKpiOeeDailyDetailListDTO.eqpcd"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box">
		<div class="grid_area">
			<div id="chartbox" style="width:100%;height:240px;background-color:white;"></div>
		</div>
	</div> 

</html:form> 
</body>
</html>