<%--===========================================================================
작업결과 고장내역
author  kim21017
version $Id: maWoResultFailDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="enhance.ottogi.mawo.woresult.action.MaWoResultFailDetailAction"%>
<html>
<head>
<!-- 고장내역-->
<title><bean:message key="TAB.maWoResultFailDetail"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	setForUpdate();
}

function afterSetTime(_name)
{
	if(_name.indexOf("eqDn") >= 0 ) setWorkTime("eqDn");
	else  setWorkTime("lnDn");
}

function afterSetDate(_name)
{
	if(_name.indexOf("eqDn") >= 0 ) setWorkTime("eqDn");
	else  setWorkTime("lnDn");
}

function goSave(){
	maWoResultFailDetailForm.strutsAction.value = '<%= MaWoResultFailDetailAction.WO_RESULT_FAIL_DETAIL_UPDATE %>';

	setWorkTime('eqDn');
	setWorkTime('lnDn');
	
	//작업종류가 고장인 경우 아래 사항 필수 입력
	if(parent.M$('maWoResultMstrDetailDTO.woTypeId').value=='BM'){
		//설비고장시간
	    if (checkRequireValue('maWoResultFailDetailDTO.eqDnStartDate', '<bean:message key="LABEL.eqFailTime"/>')) return;
	    if (checkRequireValue('maWoResultFailDetailDTO.eqDnStartTime', '<bean:message key="LABEL.eqFailTime"/>')) return;
	    if (checkRequireValue('maWoResultFailDetailDTO.eqDnEndDate', '<bean:message key="LABEL.eqFailTime"/>')) return;
	    if (checkRequireValue('maWoResultFailDetailDTO.eqDnEndTime', '<bean:message key="LABEL.eqFailTime"/>')) return;
	    //고장시간(분)
	    if (checkRequireValue('maWoResultFailDetailDTO.eqDnWorkTime', '<bean:message key="LABEL.failTimeMin"/>')) return;
	    //고장원인
	    if (checkRequireValue('maWoResultFailDetailDTO.caCd', '<bean:message key="LABEL.caCd"/>')) return;
	    //고장조치
	    if (checkRequireValue('maWoResultFailDetailDTO.reCd', '<bean:message key="LABEL.reCd"/>')) return;
	}
	
	
	var actionUrl = contextPath + "/maWoResultFailDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maWoResultFailDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    getTopPage().afterSaveAll(currentPageId);
}

function setWorkTime(str){
	var startDate = maWoResultFailDetailForm.elements['maWoResultFailDetailDTO.'+str+'StartDate'].value;
 	var startTime = maWoResultFailDetailForm.elements['maWoResultFailDetailDTO.'+str+'StartTime'].value;
 	var endDate = maWoResultFailDetailForm.elements['maWoResultFailDetailDTO.'+str+'EndDate'].value;
 	var endTime = maWoResultFailDetailForm.elements['maWoResultFailDetailDTO.'+str+'EndTime'].value;
 	
 	if(startDate != "" && startTime != "" && endDate != "" && endTime != "")
 	{
 	   	var sDate = new Date();
		sDate.setFullYear(startDate.substring(0,4));
		sDate.setMonth(Number(startDate.substring(5,7)) -1);
		sDate.setDate(startDate.substring(8,10));
		sDate.setHours(startTime.substring(0,2));
		sDate.setMinutes(startTime.substring(3,5));
		var eDate = new Date();
		eDate.setFullYear(endDate.substring(0,4));
		eDate.setMonth(Number(endDate.substring(5,7)) -1);
		eDate.setDate(endDate.substring(8,10));
		eDate.setHours(endTime.substring(0,2));
		eDate.setMinutes(Number(endTime.substring(3,5))+1);
		//종료일자가 시작일자보다 큰경우 입력 불가
		if(sDate>caleDate)
		{
			maWoResultFailDetailForm.elements['maWoResultFailDetailDTO.'+str+'EndTime'].value = "";
    		alertMessage1("<bean:message key='MESSAGE.MSG0110' />");
    		maWoResultFailDetailForm.elements['maWoResultFailDetailDTO.'+str+'EndTime'].focus();
    		return;
		}
		else
		{
			var tempTime = Math.floor((eDate.getTime() - sDate.getTime())/60000);
			
			maWoResultFailDetailForm.elements['maWoResultFailDetailDTO.'+str+'WorkTime'].value = setNumberFormat(tempTime);
		}
		

 	}
 }
 

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0"> 
<html:form action="/maWoResultFailDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maWoResultMstrCommonDTO.wkOrId"/>
	<html:hidden property="maWoResultFailDetailDTO.eqAsmbId"/>
	<html:hidden property="maWoResultFailDetailDTO.caCd"/>
	<html:hidden property="maWoResultFailDetailDTO.reCd"/>
	<html:hidden property="maWoResultMstrDetailDTO.equipId"/>
	<html:hidden property="maWoResultFailDetailDTO.remark"/>
	<!-- searchbox 박스 Line -->
	<div class="inner" style="margin:0;">
	<div class="article_box">
		<div class="form_box">
			<!-- 고장 시작시간 -->
			<div class="field">
				<label><bean:message key="LABEL.eqFailStartTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="maWoResultFailDetailDTO.eqDnStartDate" onblur="javascript:setWorkTime('eqDn');" tabindex="10" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="maWoResultFailDetailDTO.eqDnStartTime" onblur="javascript:setWorkTime('eqDn');"  tabindex="20"/>
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 고장 종료시간 -->
			<div class="field">
				<label><bean:message key="LABEL.eqFailEndTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="maWoResultFailDetailDTO.eqDnEndDate" onblur="javascript:setWorkTime('eqDn');" tabindex="30" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="maWoResultFailDetailDTO.eqDnEndTime" onblur="javascript:setWorkTime('eqDn');"  tabindex="40" />
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 고장시간(분) -->
			<div class="field">
				<label><bean:message key="LABEL.failTimeMin"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.eqDnWorkTime" tabindex="50" styleClass="num"/>
				</div>
			</div>
			<!-- 부위 -->
			<div class="field">
				<label><bean:message key="LABEL.asmb"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.eqAsmbDesc" tabindex="60"
						onblur="valEqAsmb('maWoResultFailDetailDTO.eqAsmbId', 'maWoResultFailDetailDTO.eqAsmbDesc', true, parent.M$('maWoResultMstrDetailDTO.equipId').value);"/>
					<p class="open_spop">
						<a href="javascript:lovEqAsmb('maWoResultFailDetailDTO.eqAsmbId', 'maWoResultFailDetailDTO.eqAsmbDesc',parent.M$('maWoResultMstrDetailDTO.equipId').value);">
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 고장원인 -->
			<div class="field">
				<label><bean:message key="LABEL.caCd"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.caCdDesc" tabindex="70"
						onblur="valFailDesc('maWoResultFailDetailDTO.caCd','maWoResultFailDetailDTO.caCdDesc', true,'CA');"/>
					<p class="open_spop">
						<a href="javascript:lovTable('maWoResultFailDetailDTO.caCd', 'maWoResultFailDetailDTO.caCdDesc','TAFAILURE','CA');">
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 원인설명 -->
			<div class="field">
				<label><bean:message key="LABEL.caCdRemark"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.caDesc" tabindex="80" />
				</div>
			</div>
			<!-- 고장조치 -->
			<div class="field">
				<label><bean:message key="LABEL.reCd"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.reCdDesc" tabindex="90"
						onblur="valFailDesc('maWoResultFailDetailDTO.reCd', 'maWoResultFailDetailDTO.reCdDesc', true,'RE');"/>
					<p class="open_spop">
						<a href="javascript:lovTable('maWoResultFailDetailDTO.reCd', 'maWoResultFailDetailDTO.reCdDesc','TAFAILURE','RE');">
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 조치설명 -->
			<div class="field">
				<label><bean:message key="LABEL.reCdRemark"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.reDesc" tabindex="100" />
				</div>
			</div>
			<!-- 고장(무정지)시작시간-->
			<div class="field">
				<label><bean:message key="LABEL.lnDownStartTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="maWoResultFailDetailDTO.lnDnStartDate" onblur="javascript:setWorkTime('lnDn');" tabindex="110" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="maWoResultFailDetailDTO.lnDnStartTime" onblur="javascript:setWorkTime('lnDn');"  tabindex="120"/>
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 고장(무정지)종료시간-->
			<div class="field">
				<label><bean:message key="LABEL.lnDownEndTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="maWoResultFailDetailDTO.lnDnEndDate" onblur="javascript:setWorkTime('lnDn');" tabindex="130" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="maWoResultFailDetailDTO.lnDnEndTime" onblur="javascript:setWorkTime('lnDn');"  tabindex="140" />
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 정지시간(분) -->
			<div class="field">
				<label><bean:message key="LABEL.dnTimeMin"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.lnDnWorkTime" tabindex="150" styleClass="num"/>
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
	</div>
</html:form> 
</body>
</html>