<%--===========================================================================
대시보드 - 검사 일정
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.dashboard.pm.monthly.calendar.action.DbPmMonthlyCalendarAction" %>
<%@ page import="dream.work.cal.pmrinsmonth.action.WorkCalPmRInsMonthListAction" %>
<%@ page import="dream.work.mng.action.WorkMngListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<style>
body
{
    background: none;
}
</style>
<head>
<title>검사 일정</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="dashboardChildPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
function loadPage() 
{
	goSearch("MNG");
}

function goSearch(_type)
{
	var url = contextPath + "/dbPmMonthlyCalendar.do";
	dbPmMonthlyCalendarForm.elements['dbPmMonthlyCalendarDTO.searchType'].value = _type;
	dbPmMonthlyCalendarForm.elements['strutsAction'].value = '<%=DbPmMonthlyCalendarAction.MONTH_SCHED_FIND%>';
	setModal();
	$.post(url,FormQueryString(dbPmMonthlyCalendarForm), function(_data){
		afterFindSched(_data);
		changeCur(_type);
		closeModal();
    });
}

function afterFindSched(data)
{
	var day    = parseXmlDoc(data, 'ARR0');
	var week   = parseXmlDoc(data, 'ARR1');
	var dow    = parseXmlDoc(data, 'ARR2');
	var pCnt   = parseXmlDoc(data, 'ARR3');
	var sCnt   = parseXmlDoc(data, 'ARR4');
	var cCnt   = parseXmlDoc(data, 'ARR5');
	
	// 달력 초기화
	for(var i=1;i<=6;i++){
		for(var j=1;j<=7;j++){
			document.getElementById("TD"+i+"_"+j).innerHTML = "";
		}
	}
	
	for(var i=0;i<day.length;i++){
		var dd;
		if(day[i].substr(6, 1)=="0")dd = day[i].substr(7, 1);
		else dd = day[i].substr(6, 2);
		
		var todayStyleStr = "date_box";
		if(day[i]==getToday().replace(/\-/gi, ""))todayStyleStr = "date_box date_today";
		var backWoStyleStr = "psc_box";
		if(Number(cCnt[i])<Number(sCnt[i])&&Number(day[i]) < Number(getToday().replace(/\-/gi, ""))) backWoStyleStr = "psc_box psc_unc";

		var str = "<div class='"+todayStyleStr+"'>"+dd+"</div>"
				+"<div class='"+backWoStyleStr+"'><span class='p'><a onclick='goPopup();'>"+pCnt[i]+"</a></span> / "
				+ "<span class='s'><a onclick='goPopup();'>"+sCnt[i]+"</a></span> / "
				+ "<span class='c'><a onclick='goPopup();'>"+cCnt[i]+"</a></span>"
				+ "</div>";
				document.getElementById("TD"+week[i]+"_"+dow[i]).innerHTML = str;
	}
}

function changeCur(_type)
{
	if (typeof _type == "undefined" || null == _type || _type == '') return;
		
	if (_type == 'FINS')
	{
		document.getElementById('mng').className = '';
		document.getElementById('fins').className = 'current';
		document.getElementById('radio').className = '';
	}
	else if (_type == 'RADIO')
	{
		document.getElementById('mng').className = '';
		document.getElementById('fins').className = '';
		document.getElementById('radio').className = 'current';
	}
	else
	{
		document.getElementById('mng').className = 'current';
		document.getElementById('fins').className = '';
		document.getElementById('radio').className = '';
	}
	
}

function goPopup()
{
	var type = dbPmMonthlyCalendarForm.elements['dbPmMonthlyCalendarDTO.searchType'].value;
	
	if (typeof type == 'undefined' || null == type  || type == '') return;
	
	if (type == 'FINS') {
		var url =  contextPath + "/workCalPmFInsMonthList.do";
		var eqLocId = loginUser.eqLocId;
		var eqLocDesc = loginUser.eqLocDesc;
	    var yyyyMm = dateToData(getToday()).substr(0, 4)+dateToData(getToday()).substr(4, 2);
	    
		var popWidth = 1010;
		var popHeight = 640;
	    var TopPosition  = (screen.height/2 - popHeight/2);
	    var LeftPosition = (screen.width/2 - popWidth/2);

	    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
	              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
	    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	    
	    var param = "strutsAction=" + '<%=WorkCalPmRInsMonthListAction.BASE_QUICK_SEARCH%>'
	                +"&workCalPmRInsMonthCommonDTO.filterEqLocId="+eqLocId
	                +"&workCalPmRInsMonthCommonDTO.filterEqLocDesc="+eqLocDesc
	                +"&workCalPmRInsMonthCommonDTO.filterYyyymm="+yyyyMm
	                //+"&workCalPmRInsPeriodCommonDTO.isFromDashBoard=Y"
	                +"&ACTION_FUNCTION=goSearch"
	                +"&isDecoratorName=popupPage";
	    
	    openWindowWithPost(url, "DASHBOARD_POPUP", param, pos);
	}else if (type == 'RADIO'){
		var url =  contextPath + "/workCalPmRadioInsMonthList.do";
		var eqLocId = loginUser.eqLocId;
		var eqLocDesc = loginUser.eqLocDesc;
	    var yyyyMm = dateToData(getToday()).substr(0, 4)+dateToData(getToday()).substr(4, 2);
	    
		var popWidth = 1010;
		var popHeight = 640;
	    var TopPosition  = (screen.height/2 - popHeight/2);
	    var LeftPosition = (screen.width/2 - popWidth/2);

	    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
	              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
	    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	    
	    var param = "strutsAction=" + '<%=WorkCalPmRInsMonthListAction.BASE_QUICK_SEARCH%>'
	                +"&workCalPmRInsMonthCommonDTO.filterEqLocId="+eqLocId
	                +"&workCalPmRInsMonthCommonDTO.filterEqLocDesc="+eqLocDesc
	                +"&workCalPmRInsMonthCommonDTO.filterYyyymm="+yyyyMm
	                //+"&workCalPmRInsPeriodCommonDTO.isFromDashBoard=Y"
	                +"&ACTION_FUNCTION=goSearch"
	                +"&isDecoratorName=popupPage";
	    
	    openWindowWithPost(url, "DASHBOARD_POPUP", param, pos);
	}else {
		var url =  contextPath + "/workMngList.do";
		var eqLocId = loginUser.eqLocId;
		var eqLocDesc = loginUser.eqLocDesc;
	    var startDate = dateToData(getToday()).substr(0, 4)+dateToData(getToday()).substr(4, 2) + '01';
	    var endDate = dateToData(getToday()).substr(0, 4)+dateToData(getToday()).substr(4, 2) +getLastDayOfMonth(dateToData(getToday()).substr(0, 4), dateToData(getToday()).substr(4, 2));
	    
		var popWidth = 1010;
		var popHeight = 640;
	    var TopPosition  = (screen.height/2 - popHeight/2);
	    var LeftPosition = (screen.width/2 - popWidth/2);

	    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
	              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
	    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	    
	    var param = "strutsAction=" + '<%=WorkMngListAction.BASE_QUICK_SEARCH%>'
	                +"&workMngCommonDTO.filterFdlocId="+eqLocId
	                +"&workMngCommonDTO.filterFdlocDesc="+eqLocDesc
	                +"&workMngCommonDTO.filterStartDate="+startDate
	                +"&workMngCommonDTO.filterEndDate="+endDate
	                //+"&workCalPmRInsPeriodCommonDTO.isFromDashBoard=Y"
	                +"&ACTION_FUNCTION=goSearch"
	                +"&isDecoratorName=popupPage";
	    
	    openWindowWithPost(url, "DASHBOARD_POPUP", param, pos);
	}
	
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px;" marginheight="0" marginwidth="0">
<html:form action="/dbPmMonthlyCalendar">
<html:hidden property="strutsAction"/>
<html:hidden property="dbPmMonthlyCalendarDTO.searchType"/>

		<div class="kdb_box kdb_sc" style="width:100%;">
			<h3>일정 <span><a id="mng" class="current" onclick="goSearch('MNG');">관리검사</a>
			ㅣ
			<a id="fins" onclick="goSearch('FINS');">비행검사</a>
			ㅣ
			<a id="radio" onclick="goSearch('RADIO');">무선국검사</a></span>
			</h3>
			<div class="sc_box">
				<div class="article_box">
					<div class="tb_month">
						<table width="100%" border="0" cellpadding="0" cellspacing="0;" >
							<tr>
								<th scope="col"><bean:message key="LABEL.sun"/></th>
								<th scope="col"><bean:message key="LABEL.mon"/></th>
								<th scope="col"><bean:message key="LABEL.tue"/></th>
								<th scope="col"><bean:message key="LABEL.wed"/></th>
								<th scope="col"><bean:message key="LABEL.thu"/></th>
								<th scope="col"><bean:message key="LABEL.fri"/></th>
								<th scope="col"><bean:message key="LABEL.sat"/></th>
							</tr>
							<tr>
								<td id="TD1_1"></td>
								<td id="TD1_2"></td>
								<td id="TD1_3"></td>
								<td id="TD1_4"></td>
								<td id="TD1_5"></td>
								<td id="TD1_6"></td>
								<td id="TD1_7"></td>
							</tr>
							<tr>
								<td id="TD2_1"></td>
								<td id="TD2_2"></td>
								<td id="TD2_3"></td>
								<td id="TD2_4"></td>
								<td id="TD2_5"></td>
								<td id="TD2_6"></td>
								<td id="TD2_7"></td>
							</tr>
							<tr>
								<td id="TD3_1"></td>
								<td id="TD3_2"></td>
								<td id="TD3_3"></td>
								<td id="TD3_4"></td>
								<td id="TD3_5"></td>
								<td id="TD3_6"></td>
								<td id="TD3_7"></td>
							</tr>
							<tr>
								<td id="TD4_1"></td>
								<td id="TD4_2"></td>
								<td id="TD4_3"></td>
								<td id="TD4_4"></td>
								<td id="TD4_5"></td>
								<td id="TD4_6"></td>
								<td id="TD4_7"></td>
							</tr>
							<tr>
								<td id="TD5_1"></td>
								<td id="TD5_2"></td>
								<td id="TD5_3"></td>
								<td id="TD5_4"></td>
								<td id="TD5_5"></td>
								<td id="TD5_6"></td>
								<td id="TD5_7"></td>
							</tr>
							<tr>
								<td id="TD6_1"></td>
								<td id="TD6_2"></td>
								<td id="TD6_3"></td>
								<td id="TD6_4"></td>
								<td id="TD6_5"></td>
								<td id="TD6_6"></td>
								<td id="TD6_7"></td>
							</tr>
						</table>
						<div class="legend_tx"><span class="p"><strong>T</strong></span> : <bean:message key="LABEL.woTarget"/> &nbsp;&nbsp;&nbsp;<span class="c"><strong>C</strong></span> : <bean:message key="LABEL.woCompleted"/>&nbsp;&nbsp;&nbsp;<span class="s"><strong>P</strong></span> : <bean:message key="LABEL.woIncomplete"/></div>
					</div>
				</div>	
			</div>
		</div>

</html:form> 
</body>
</html>