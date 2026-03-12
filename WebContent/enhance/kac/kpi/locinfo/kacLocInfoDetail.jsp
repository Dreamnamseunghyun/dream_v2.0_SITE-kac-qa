<%--===========================================================================

현장개요
author euna0207 
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.kpi.locinfo.action.KacLocInfoAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<head>
<!--  -->
<title>현장개요</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">

function loadPage() 
{
}


// 자격인증(Report)
function goEduCertRpt()
{
	var eqLocId = kacLocInfoForm.elements['kacLocInfoDTO.eqlocId'].value;
    
    openUbiReport("eduCert", "compNo="+loginUser.compNo+"&eqLocId="+eqLocId);
}

// 현장근무자(Report)
function goEduWorkRpt()
{
	var eqLocId = kacLocInfoForm.elements['kacLocInfoDTO.eqlocId'].value;
    openUbiReport("eduWork", "compNo="+loginUser.compNo+"&eqLocId="+eqLocId);
}
//현장개요(Report)
function goLocInfoRpt()
{
	var eqLocId = kacLocInfoForm.elements['kacLocInfoDTO.eqlocId'].value;
	var fromDate = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterFromDate'].value);
	var toDate = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterToDate'].value);
    
    openUbiReport("locInfo", "compNo="+loginUser.compNo+"&eqLocId="+eqLocId+"&dateFrom="+fromDate+"&dateTo="+toDate);
}

/*
 * 현장성능점검일지총괄(Report)
 */
function goFuncRinsList()
{
    if(checkValidation()) return;
	
	var _compNo = loginUser.compNo;
	var _eqLocId = kacLocInfoForm.elements['kacLocInfoDTO.eqlocId'].value;
	var _eqLocDesc = kacLocInfoForm.elements['kacLocInfoDTO.eqlocDesc'].value;
	var _startDate = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterFromDate'].value);
	var _endDate = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterToDate'].value);
	var _fromMonth = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterFromDate'].value).substr(0,6);
	var _fromDate = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterFromDate'].value);
	var _toDate = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterToDate'].value);
	
    openUbiReport("kacFuncRinsList"
		    		, "compNo="+_compNo
		    		+ "&eqlocId="+_eqLocId
		    		+ "&eqlocDesc="+_eqLocDesc
		    		+ "&fromMonth="+_fromMonth
		    		+ "&fromDate="+_fromDate
		    		+ "&toDate="+_toDate
		    		+ "&startDate="+_startDate
		    		+ "&endDate="+_endDate
    		     );
}

/*
 * 성능확인점검
 */
function goFuncPmiRinsList()
{
    if(checkValidation()) return;
	 
	var compNo = loginUser.compNo;
	var eqLocId =  kacLocInfoForm.elements['kacLocInfoDTO.eqlocId'].value;
	var eqLocDesc = kacLocInfoForm.elements['kacLocInfoDTO.eqlocDesc'].value;
	var fromDateYm = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterFromDate'].value).substr(0,6);
	var toDateYm = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterToDate'].value).substr(0,6);
	var fromDate = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterFromDate'].value);
	var toDate = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterToDate'].value);
 
	openUbiReport("kacFuncPmiRinsList"
		    		, "compNo="+compNo
		    		+ "&eqlocId="+eqLocId
		    		+ "&fromDate="+fromDate
		    		+ "&toDate="+toDate
		    		+ "&fromDateYm="+fromDateYm
		    		+ "&toDateYm="+toDateYm
		    		+ "&eqLocDesc="+eqLocDesc
    		     );
}

function goKacRunConditionReportA()
{
    if(checkValidation()) return;
	
	var compNo = loginUser.compNo;
	var eqLocId =  kacLocInfoForm.elements['kacLocInfoDTO.eqlocId'].value;
	var fromMonth = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterFromDate'].value).substr(0,6);
	var toMonth = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterToDate'].value).substr(0,6);
	
	openUbiReport("kacRunConditionReportA"
    		, "compNo="+compNo
    		+ "&eqlocId="+eqLocId
    		+ "&fromMonth="+fromMonth
    		+ "&toMonth="+toMonth
	     );
}

function goKacRunConditionReportB()
{
    if(checkValidation()) return;
	
	var compNo = loginUser.compNo;
	var eqLocId =  kacLocInfoForm.elements['kacLocInfoDTO.eqlocId'].value;
	var fromMonth = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterFromDate'].value).substr(0,6);
	var toMonth = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterToDate'].value).substr(0,6);
	
	openUbiReport("kacRunConditionReportB"
    		, "compNo="+compNo
    		+ "&eqlocId="+eqLocId
    		+ "&fromMonth="+fromMonth
    		+ "&toMonth="+toMonth
	     );
}

function goKacRunConditionReportC()
{
    if(checkValidation()) return;
	
	var compNo = loginUser.compNo;
	var eqLocId =  kacLocInfoForm.elements['kacLocInfoDTO.eqlocId'].value;
	var toMonth = dateToData(kacLocInfoForm.elements['kacLocInfoDTO.filterToDate'].value).substr(0,6);
	
	openUbiReport("kacRunConditionReportC"
    		, "compNo="+compNo
    		+ "&eqlocId="+eqLocId
    		+ "&toMonth="+toMonth
	     );
}

function goKacEqMachMstrList()
{
	var _eqLocId =  kacLocInfoForm.elements['kacLocInfoDTO.eqlocId'].value;
	var _eqLocDesc = kacLocInfoForm.elements['kacLocInfoDTO.eqlocDesc'].value;
	
	var url   = contextPath + "/maEqMachMstrList.do";
	var popWidth = 1010;
	var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	
	var param = "isDecoratorName=popupPage"
				+ "&kacTechPmiDTO.strutsAction="
				+ "&kacTechPmiDTO.filterEqLocId="+_eqLocId
				+ "&kacTechPmiDTO.filterEqLocDesc="+_eqLocDesc
				+ "&ACTION_FUNCTION=goSearch"
				+ "&isLinked=Y";

	//post 전송
	openWindowWithPost(url, "", param, pos);	
}

function goKacEqUtilityMstrList()
{
	var _eqLocId =  kacLocInfoForm.elements['kacLocInfoDTO.eqlocId'].value;
	var _eqLocDesc = kacLocInfoForm.elements['kacLocInfoDTO.eqlocDesc'].value;
	
	var url   = contextPath + "/maEqUtilityMstrList.do";
	var popWidth = 1010;
	var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	
	var param = "isDecoratorName=popupPage"
				+ "&maEqMstrCommonDTO.strutsAction="
				+ "&maEqMstrCommonDTO.filterEqLocId="+_eqLocId
				+ "&maEqMstrCommonDTO.filterEqLocDesc="+_eqLocDesc
				+ "&ACTION_FUNCTION=goSearch"
				+ "&isLinked=Y";

	//post 전송
	openWindowWithPost(url, "", param, pos);	
}

function goEqToolMstrList()
{
	var _eqLocId =  kacLocInfoForm.elements['kacLocInfoDTO.eqlocId'].value;
	var _eqLocDesc = kacLocInfoForm.elements['kacLocInfoDTO.eqlocDesc'].value;
	
	var url   = contextPath + "/maEqToolMstrList.do";
	var popWidth = 1010;
	var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	
	var param = "isDecoratorName=popupPage"
				+ "&maEqMstrCommonDTO.strutsAction="
				+ "&maEqMstrCommonDTO.filterEqLocId="+_eqLocId
				+ "&maEqMstrCommonDTO.filterEqLocDesc="+_eqLocDesc
				+ "&ACTION_FUNCTION=goSearch"
				+ "&isLinked=Y";

	//post 전송
	openWindowWithPost(url, "", param, pos);
}

function goPtStckList()
{
	var _eqLocId =  kacLocInfoForm.elements['kacLocInfoDTO.eqlocId'].value;
	var _eqLocDesc = kacLocInfoForm.elements['kacLocInfoDTO.eqlocDesc'].value;
	
	var url   = contextPath + "/maPtStckList.do";
	var popWidth = 1010;
	var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	
	var param = "isDecoratorName=popupPage"
				+ "&maPtStckCommonDTO.strutsAction="
				+ "&maPtStckCommonDTO.filterEqLocId="+_eqLocId
				+ "&maPtStckCommonDTO.filterEqLocDesc="+_eqLocDesc
				+ "&ACTION_FUNCTION=goSearch"
				+ "&isLinked=Y";

	//post 전송
	openWindowWithPost(url, "", param, pos);
}
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacLocInfoDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="kacLocInfoDTO.eqlocId"/><!-- Key -->
<html:hidden property="kacLocInfoDTO.filterFromDate"/>
<html:hidden property="kacLocInfoDTO.filterToDate"/>
 		<div class="article_box" id="detailBox">
			<div class="form_box">
					<div class="field">
						<label>현장명</label>
						<div class="input_read">
							<html:text property="kacLocInfoDTO.eqlocDesc" tabindex="10"/>
						</div>
					</div>
					<div class="field">
						<label>근무자</label>
						<div class="input_read">
							<html:text property="kacLocInfoDTO.workerDesc" tabindex="10"/>
						</div>
					</div>
					<div class="field">
						<label>자격인증서</label>
						<div class="input_read">
							<html:text property="kacLocInfoDTO.certifiDesc" tabindex="10"/>
						</div>
					</div>
					<div class="field" style="height:auto;">
						<label>관리시설</label>
						<div class="input_read">
							<html:text property="kacLocInfoDTO.manageFacDesc" tabindex="10"/>
						</div>
						<div class="input_txbox" >
							<span>항행안전시설 : </span><html:text property="kacLocInfoDTO.manageFacS" style="border:none;" tabindex="10"/><br>
							<span>부대시설 : </span><html:text property="kacLocInfoDTO.manageFacF" style="border:none;" tabindex="10"/><br>
						</div>
					</div>
					<div class="field" style="height:auto;">
						<label>운용율</label>
						<div class="input_read">
							<html:text property="kacLocInfoDTO.workRunRateDesc" tabindex="10"/>%
						</div>
						<div class="input_txbox" >
							<span>장애 : </span><html:text property="kacLocInfoDTO.workRunRateDis" style="border:none" tabindex="10"/><br>
							<span>점검 : </span><html:text property="kacLocInfoDTO.workRunRatePmi" style="border:none;" tabindex="10"/><br>
							<span>공사 : </span><html:text property="kacLocInfoDTO.workRunRateWor" style="border:none;" tabindex="10"/><br>
							<span>기타 : </span><html:text property="kacLocInfoDTO.workRunRateEtc" style="border:none;" tabindex="10"/><br>
						</div>
					</div>
					<div class="field" style="height:auto; margin-bottom:50px;">
						<label>예방점검 이행율</label>
						<div class="input_read">
							<html:text property="kacLocInfoDTO.pmInspectRateDesc" tabindex="10"/>%
						</div>
						<div class="input_txbox" >
							<b>성  능&nbsp;  점  검</b> : &nbsp;<span>계획 </span><html:text property="kacLocInfoDTO.perInspectPlan" style="border:none;" tabindex="10"/><br>
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<span>완료 </span><html:text property="kacLocInfoDTO.perInspectEnd" style="border:none;" tabindex="10"/><br>
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<span>이상 </span><html:text property="kacLocInfoDTO.perInspectNg" style="border:none;" tabindex="10"/><br>
							<b>성능확인점검</b> : <span>계획 </span><html:text property="kacLocInfoDTO.perCheckPlan" style="border:none;" tabindex="10"/><br>
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<span>완료 </span><html:text property="kacLocInfoDTO.perCheckEnd" style="border:none;" tabindex="10"/><br> 
							(합격 - <html:text property="kacLocInfoDTO.perCheckPass" style="border:none; width:33px;" tabindex="10"/> / 불합격 - <html:text property="kacLocInfoDTO.perCheckFail" style="border:none; width:25px;" tabindex="10"/>)
						</div>
					</div>
					<div class="equipmenu_area">
		            	<ul>
		            		<li><a href="javascript:goLocInfoRpt()">현장개요(Report)</a></li>
		            		<li><a href="javascript:goEduWorkRpt()">현장근무자(Report)</a></li>
		            		<li><a href="javascript:goEduCertRpt()">자격인증(Report)</a></li>
		            		<li><a href="javascript:goKacEqMachMstrList()">항행안전시설 현황</a></li>
		            		<li><a href="javascript:goKacEqUtilityMstrList()">부대시설 현황</a></li>
		            		<li><a href="javascript:goKacRunConditionReportA()">현장운용현황분석표(Report-A)</a></li>
		            		<li><a href="javascript:goKacRunConditionReportB()">현장운용현황분석표(Report-B)</a></li>
		            		<li><a href="javascript:goKacRunConditionReportC()">현장운용현황분석표(Report-C)</a></li>
		            		<li><a href="javascript:goFuncRinsList()">현장성능점검일지총괄(Report)</a></li>
		            		<li><a href="javascript:goFuncPmiRinsList()">현장성능확인점검일지총괄(Report)</a></li>
		            		<li><a href="javascript:goEqToolMstrList()">측정장비현황</a></li>
		            		<li><a href="javascript:goPtStckList()">예비품현황</a></li>
		            	</ul>
		            </div>
				</div> <!-- End of Form_box -->
			</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>