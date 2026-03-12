<%--===========================================================================
직무교육훈련 교과목
author  kim21017
version $Id: eduTrplanJobSchedPlanDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="enhance.kac.edu.trplan.job.action.EduTrplanJobSchedPlanDetailAction"%>
<html>
<head>
<!-- 직무교육훈련 교과목-->
<title><bean:message key="TAB.eduTrplanJobSchedPlanList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var eduTchAc;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else goUpdate();
	
	setTitle("eduTrplanJobSchedPlanDetailDTO.eduSpecialDetailId");
	setForUpdate();
	
    //교관
    eduTchAc = new autoC({"eduTrplanJobSchedPlanDetailDTO.eduTchDesc":"eduTchDesc"});
    eduTchAc.setAcConditionMap({
        "comp_no":loginUser.compNo
        ,"eduspecial_id":eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value
        ,"educert_id":""
       });
    eduTchAc.setTable("TAEDUTCH");
    eduTchAc.setKeyName("eduTrplanJobSchedPlanDetailDTO.eduTchId");
    eduTchAc.setAcResultMap({
        "eduTrplanJobSchedPlanDetailDTO.eduTchId":"eduTchId"
    });
    eduTchAc.init();
}

function goInput()
{
	sequenceNextVal('SQAEDUSPECIALDETAIL_ID');

	eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.eduSpecialId'].value = eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value;
	eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.eduSpecialListId'].value = eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedListDTO.eduSpecialListId'].value;
}

function goUpdate()
{
}

function setSequenceVal(sequenceVal)
{
	eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.eduSpecialDetailId'].value = sequenceVal;
}

function goSave()
{
   	if(checkTwoDate(eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailStartDate'],
   			eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailEndDate'],
   			eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailStartTime'],
   			eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailEndTime']
   			)) return;
	
	if(checkValidation()) return;
	
	if(ckCreate(currentPageId)) eduTrplanJobSchedPlanDetailForm.strutsAction.value = '<%=EduTrplanJobSchedPlanDetailAction.EDU_TRPLAN_JOB_SCHED_PLANDETAIL_INPUT%>';
	else eduTrplanJobSchedPlanDetailForm.strutsAction.value = '<%= EduTrplanJobSchedPlanDetailAction.EDU_TRPLAN_JOB_SCHED_PLANDETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/eduTrplanJobSchedPlanDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(eduTrplanJobSchedPlanDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    //parent.goSearch(); 
	if (parent.findGridRow)	parent.findGridRow(eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.eduSpecialDetailId'].value);
	setTitle("eduTrplanJobSchedPlanDetailDTO.eduSpecialDetailId");
    getTopPage().afterSaveAll(currentPageId);
}

function goTabPage(pageId)
{
	var form = document.eduTrplanJobSchedPlanDetailForm;
	goCommonTabPage(form, '' , pageId);
}

function afterSetTime(_name)
{
	sumTotalTime();
}

function afterSetDate(_name)
{
	sumTotalTime();
}

function sumTotalTime()
{
	if(eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailStartDate'].value == ''
			|| eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailEndDate'].value == ''
			|| eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailStartTime'].value == ''
			|| eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailEndTime'].value == '')
	{
		return;
	}
	
   	if(checkTwoDate(eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailStartDate'],
   			eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailEndDate'],
   			eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailStartTime'],
   			eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailEndTime']
   			)) return;
	
   	var startDate = dateToData(eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailStartDate'].value);
   	var endDate = dateToData(eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailEndDate'].value);
   	var startTime = timeToData(eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailStartTime'].value);
   	var endTime = timeToData(eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailEndTime'].value);
   	
   	var startDateTime = new Date(Number(startDate.substring(0, 4)), Number(startDate.substring(4, 6))-1, Number(startDate.substring(6, 8)), Number(startTime.substring(0, 2)), Number(startDate.substring(2, 4)), 0);
   	var endDateTime = new Date(Number(endDate.substring(0, 4)), Number(endDate.substring(4, 6))-1, Number(endDate.substring(6, 8)), Number(endTime.substring(0, 2)), Number(endDate.substring(2, 4)), 0);
   	
   	var minTime = endDateTime.getTime() - startDateTime.getTime();
   	var resultTime = Math.floor((minTime/1000/60/60)*10)/10;
   	
   	eduTrplanJobSchedPlanDetailForm.elements['eduTrplanJobSchedPlanDetailDTO.detailEduTime'].value = resultTime;
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/eduTrplanJobSchedPlanDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="eduTrplanJobCommonDTO.eduSpecialId"/>
	<html:hidden property="eduTrplanJobSchedListDTO.eduSpecialId"/>
	<html:hidden property="eduTrplanJobSchedListDTO.eduSpecialListId"/>
	<html:hidden property="eduTrplanJobSchedPlanListDTO.eduSpecialId"/>
	<html:hidden property="eduTrplanJobSchedPlanListDTO.eduSpecialListId"/>
	<html:hidden property="eduTrplanJobSchedPlanDetailDTO.eduSpecialId"/>
	<html:hidden property="eduTrplanJobSchedPlanDetailDTO.eduSpecialListId"/>
	<html:hidden property="eduTrplanJobSchedPlanDetailDTO.eduSpecialDetailId"/>
	<html:hidden property="eduTrplanJobSchedPlanDetailDTO.eduTchId"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 교육시작일 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.trainStartDate"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="eduTrplanJobSchedPlanDetailDTO.detailStartDate" tabindex="10" onchange="sumTotalTime();"/>
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="eduTrplanJobSchedPlanDetailDTO.detailStartTime"  tabindex="20" onchange="sumTotalTime();"/>
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 교육종료일 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.trainEndDate"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="eduTrplanJobSchedPlanDetailDTO.detailEndDate" tabindex="30" onchange="sumTotalTime();"/>
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="eduTrplanJobSchedPlanDetailDTO.detailEndTime" tabindex="40" onchange="sumTotalTime();"/>
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 교과목 교육시간 -->
			<div class="field">
				<label><bean:message key="LABEL.eduTotalTime"/></label>
				<div class="input_read">
					<html:text property="eduTrplanJobSchedPlanDetailDTO.detailEduTime" tabindex="50" readonly="true"/>
				</div>
			</div>
			<!-- 교관명 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.eduTch"/></label>
				<div class="input_box">
					<html:text property="eduTrplanJobSchedPlanDetailDTO.eduTchDesc" tabindex="10"/>
					<p class="open_spop"><a><span>조회</span></a></p>	
				</div>
			</div>
			<!-- 교육내용 -->
			<div class="field_long">
				<label><bean:message key="LABEL.trainContents"/></label>
				<div class="input_box">
					<html:textarea property="eduTrplanJobSchedPlanDetailDTO.detailContents" styleClass="ta50" tabindex="60"/>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="eduTrplanJobSchedPlanDetailDTO.remark" styleClass="ta50" tabindex="70"/>
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>