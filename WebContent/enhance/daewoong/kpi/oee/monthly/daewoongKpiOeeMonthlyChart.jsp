<%--===========================================================================
설비효율 차트(월별)
author  ghlee
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.daewoong.kpi.oee.monthly.action.DaewoongKpiOeeMonthlyDetailListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 설비효율 차트(월별) -->
<title><bean:message key='MENU.monthlyOEE'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	var plantnm = $("input[name='daewoongKpiOeeMonthlyDetailListDTO.plantnm']").val();
	var deptnm = $("input[name='daewoongKpiOeeMonthlyDetailListDTO.deptnm']").val();
	var partnm = $("input[name='daewoongKpiOeeMonthlyDetailListDTO.partnm']").val();
	var eqpnm = $("input[name='daewoongKpiOeeMonthlyDetailListDTO.eqpnm']").val();
	if(eqpnm == "") {
		if(partnm == "") {
			if(deptnm == "") {
				setTitle("daewoongKpiOeeMonthlyDetailListDTO.plantnm");
			}
			else {
				setTitle("daewoongKpiOeeMonthlyDetailListDTO.deptnm");
			}
		}
		else {
			setTitle("daewoongKpiOeeMonthlyDetailListDTO.partnm");
		}
	}
	else {
		setTitle("daewoongKpiOeeMonthlyDetailListDTO.eqpnm");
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
			template:"#MONTH#"
		},
		offset:0,
		xAxis:{
			template:"'#MONTH#"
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
			template:"#MONTH#"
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
			template:"#MONTH#"
		}
	});
	
	findChart();

}

function findChart(idx,plant,line){
	var url = contextPath + "/daewoongKpiOeeMonthlyChart.do";
	var form = document.daewoongKpiOeeMonthlyDetailListForm;	
	form.strutsAction.value = '<%=DaewoongKpiOeeMonthlyDetailListAction.OEE_MONTHLY_DETAIL_LIST_FIND %>';
 	
    $.post(url,FormQueryString(daewoongKpiOeeMonthlyDetailListForm), function(_data){
    	myLineChart.parse(_data,"json");
    });
}


</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/daewoongKpiOeeMonthlyChart.do">
<html:hidden property="strutsAction"/>

<html:hidden property="daewoongKpiOeeMonthlyCommonDTO.filterStartDate"/>
<html:hidden property="daewoongKpiOeeMonthlyCommonDTO.filterEndDate"/>

<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.plantnm"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.deptnm"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.partnm"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.eqpnm"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.plantcd"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.deptcd"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.partcd"/>
<html:hidden property="daewoongKpiOeeMonthlyDetailListDTO.eqpcd"/>
    <!-- searchbox 박스 Line -->

    <div class="article_box">
		<div class="grid_area">
			<div id="chartbox" style="width:100%;height:240px;background-color:white;"></div>
		</div>
	</div> 

</html:form> 
</body>
</html>