<%--===========================================================================
월간작업일정 - 목록
author  kim21017
version $Id: maMonitoring.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.mamonitoring.action.MaMonitoringAction" %>
<%@page import="common.bean.MwareConfig"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 월간작업일정 -->
<title><bean:message key='MENU.MONTHWOSCHED'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- 공통메뉴 -->
 <style type="text/css">
.grid_box table th { background-color:#336699; color:#eee; font-size:20px; padding:0.1%; font-weight:bold; border:1px solid #043f61; vertical-align:middle; text-shadow:1px 1px 1px #003366; }

.grid_box table td { color:#000; font-size:20px; text-align:center; border:1px solid #336699;  font-weight:bold; }
</style>
<script language="javascript">
<!--//
//클릭한 날짜
var tempDay;
//클릭한 타입
var tempType;
var beforePageId = '';
function loadPage() 
{
    goSearch();
    
    setTimeout("ozit_timer_test()", 30000);
}

function ozit_timer_test(){
	maMonitoringForm.elements['strutsAction'].value = '<%=MaMonitoringAction.PMTREND_DETAIL_POPUP%>';


	
	formSubmit(maMonitoringForm);
}

/**
 * 월간작업일정 조회
 */
function findSchedList(){
	var url = contextPath + "/maMonitoring.do";
	maMonitoringForm.elements['strutsAction'].value = '<%=MaMonitoringAction.MONTH_WO_FIND%>';
	setModal();
	$.post(url,FormQueryString(maMonitoringForm), function(_data){
		afterFindSched(_data);
    }).done(function(e){
		closeModal();
	});
	
}
/**
 * 월간일정 세팅
 */
 function afterFindSched(data){
	var day    = parseXmlDoc(data, 'ARR0');
	var week   = parseXmlDoc(data, 'ARR1');
	var dow    = parseXmlDoc(data, 'ARR2');
	var tCnt   = parseXmlDoc(data, 'ARR3');
	var cCnt   = parseXmlDoc(data, 'ARR4');
	var pCnt   = parseXmlDoc(data, 'ARR5');

	
	document.getElementById("month_title").innerText = getYear()+"-"+getMonth();
	/**
	*달력초기화
	*/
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
		if(Number(cCnt[i])<Number(tCnt[i])&&Number(day[i]) < Number(getToday().replace(/\-/gi, ""))) backWoStyleStr = "psc_box psc_unc";
		
		var str = "<div class='"+todayStyleStr+"'>"+dd+"</div>"
				+"<div class='"+backWoStyleStr+"'><span class='p'>"+tCnt[i]+"</a></span> / "
				+ "<span class='c'>"+cCnt[i]+"</a></span> / "
				+ "<span class='s'>"+pCnt[i]+"</a></span>"
				+ "</div>";
				document.getElementById("TD"+week[i]+"_"+dow[i]).innerHTML = str;
	}
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	//maMonitoringForm.elements['maWoMonthWoCommonDTO.wkOrId'].value = "";	// 검색시 Tab 이동Key Clear
	findSchedList();
}



//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maMonitoring.do">
<html:hidden property="strutsAction"/>
	<!-- searchbox 박스 Line -->
	<!--월간일정 start-->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx" id="month_title"></div>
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
		</div>
		<div class="article_box">
						<div class="grid_box tb_month">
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
					<!--article_box-->
				</div>
</html:form> 
</body>
</html>