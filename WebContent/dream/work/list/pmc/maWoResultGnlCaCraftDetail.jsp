<%--===========================================================================
작업결과 작업자
author  kim21017
version $Id: maWoResultCraftDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.work.list.action.MaWoResultCraftDetailAction"%>
<html>
<head>
<!-- 작업자-->
<title><bean:message key="TAB.maWoResultCraftList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var mainMngAc;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("maWoResultCraftDetailDTO.empNo","maWoResultCraftDetailDTO.empDesc");
	setForUpdate();
	
	$("input[name='maWoResultCraftDetailDTO.endDate']").blur( function(){
		setWorkTime();
    });
	$("input[name='maWoResultCraftDetailDTO.endTime']").blur( function(){
		setWorkTime();
    });
	
	 mainMngAc = new autoC({"maWoResultCraftDetailDTO.empDesc":"empName"});
	    mainMngAc.setTable("TAEDUEMPHIST");
	    mainMngAc.setAcConditionMap({
	       "comp_no":loginUser.compNo
	       });
	    mainMngAc.setKeyName("maWoResultCraftDetailDTO.empId");
	    mainMngAc.setAcResultMap({
	        "maWoResultCraftDetailDTO.empId":"empId"
	    });
	    mainMngAc.init();
    
    
    //담당자
  /*   mainMngAc = new autoC({"maWoResultCraftDetailDTO.empDesc":"empName"});
    mainMngAc.setTable("TAEDUEMPHIST");
    mainMngAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       });
    mainMngAc.setKeyName("maWoResultCraftDetailDTO.empId");
    mainMngAc.setAcResultMap({
        "maWoResultCraftDetailDTO.empId":"empId"
    });
    mainMngAc.init(); */
    
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAWOCRAFT_ID');
	//날짜,시간값이 비어있으면 작업상세의 값을 넣는다.
	/* var dateTimes = parent.getDateTime();
	dateTimes = dateTimes.split(",");
	if(maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.startDate'].value=='') 
		maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.startDate'].value = dateTimes[0];
	if(maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.startTime'].value=='') 
		maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.startTime'].value = dateTimes[1];
	if(maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.endDate'].value=='') 
		maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.endDate'].value = dateTimes[2];
	if(maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.endTime'].value=='') 
		maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.endTime'].value = dateTimes[3];
	
	setWorkTime(); */
	
	
}

function setSequenceVal(sequenceVal)
{
	maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.woCraftId'].value = sequenceVal;
}
function workTimeCheck(){
	/* var detailWorkTime = parent.getWorkTime();
	var craftWorkTime = maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.workTime'].value;
	
	if(Number(craftWorkTime)>Number(detailWorkTime)){
		return false;
	}else{
		return true;
	} */
	
	return true;
}

function goSave(){

	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	if(checkRequireValue('maWoResultCraftDetailDTO.endDate','<bean:message key="LABEL.woDate"/>')) return;
	if(ckCreate(currentPageId)){
		//중복 작업자 체크
		validEmp();
		if(isValid!='0') return;
	}
	if(!workTimeCheck()){
		closeModal();
		alertMessage1("<bean:message key='MESSAGE.MSG0111'/>");
		return;
	}
	if(ckCreate(currentPageId)) maWoResultCraftDetailForm.strutsAction.value = '<%=MaWoResultCraftDetailAction.WO_RESULT_CRAFT_DETAIL_INPUT%>';
	else maWoResultCraftDetailForm.strutsAction.value = '<%= MaWoResultCraftDetailAction.WO_RESULT_CRAFT_DETAIL_UPDATE %>';
	
	setWorkTime();
	
	var actionUrl = contextPath + "/maWoResultCraftDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maWoResultCraftDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.woCraftId'].value);
    getTopPage().afterSaveAll(currentPageId);
}

function validEmp(){
	var actionUrl = contextPath + "/maWoResultCraftDetail.do";
	var param =  "&strutsAction=" + '<%= MaWoResultCraftDetailAction.WO_RESULT_CRAFT_DETAIL_CHECK %>'
	          +  "&" + FormQueryString(maWoResultCraftDetailForm);
	XMLHttpPostVal(actionUrl, param, 'afterValidEmp');
}

var isValid;
function afterValidEmp(ajaxXmlDoc)
{
	isValid = '0';
	isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
	if(isValid != '0')
    {
    	closeModal();
		alertMessage1("<bean:message key='MESSAGE.MSG0035'/>");
		maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.empId'].value = '';
		maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.empDesc'].value = '';
    }
}

function setWorkTime(){
	var startDate = maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.startDate'].value;
 	var startTime = maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.startTime'].value;
 	var endDate = maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.endDate'].value;
 	var endTime = maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.endTime'].value;
 	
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
			var caleDate = new Date();
			caleDate.setFullYear(endDate.substring(0,4));
			caleDate.setMonth(Number(endDate.substring(5,7)) -1);
			caleDate.setDate(endDate.substring(8,10));
			caleDate.setHours(endTime.substring(0,2));
			caleDate.setMinutes(Number(endTime.substring(3,5)));
			
			//종료일자가 시작일자보다 큰경우 입력 불가
			if(sDate>caleDate)
			{
				maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.endTime'].value = "";
	    		alertMessage1("<bean:message key='MESSAGE.MSG0110' />");
	    		maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.endTime'].focus();
	    		return;
			}
			else
			{
				
				var tempTime = Math.floor((eDate.getTime() - sDate.getTime())/60000);
				
				/*if(tempTime < 0)
				{
					//alert("<bean-el:message key='' opt='script' default='계산된 시간이 0보다 작으므로 자동계산되지 않습니다.'/>");
		    	    CellValue(Row, "woResultMstrDetailCraftDTOList.rtHrs") = "";
					return;
				}*/
				
				maWoResultCraftDetailForm.elements['maWoResultCraftDetailDTO.workTime'].value = setNumberFormat(tempTime);
			}
			

 	}
 }

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maWoResultCraftDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maWoResultMstrCommonDTO.wkOrId"/>
	<html:hidden property="maWoResultCraftDetailDTO.woCraftId"/>
	<html:hidden property="maWoResultCraftDetailDTO.empNo"/>
	<html:hidden property="maWoResultCraftDetailDTO.empId"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 작업자 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.woCraft"/></label>
				<div class="input_box">
					<html:text property="maWoResultCraftDetailDTO.empDesc" tabindex="10"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 소요시간 -->
			<div class="field">
				<label><bean:message key="LABEL.woTimeMin"/></label>
				<div class="input_box">
					<html:text property="maWoResultCraftDetailDTO.workTime" tabindex="20" styleClass="num"/>
				</div>
			</div>
			<!-- 작업시작시간 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.woFromTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="maWoResultCraftDetailDTO.startDate"  tabindex="30" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="maWoResultCraftDetailDTO.startTime"   tabindex="40"/>
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 작업종료시간 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.woToTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="maWoResultCraftDetailDTO.endDate" tabindex="50" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="maWoResultCraftDetailDTO.endTime" tabindex="60" />
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maWoResultCraftDetailDTO.remark" styleClass="ta50" tabindex="70" />
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>