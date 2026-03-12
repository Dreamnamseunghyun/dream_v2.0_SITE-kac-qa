<%--===========================================================================
직무교육훈련 교과목 - 상세
author  kim21017
version $Id: eduTrplanJobSchedDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="enhance.kac.edu.trplan.job.action.EduTrplanJobSchedDetailAction"%>
<html>
<head>
<!-- 설비설정-->
<title><bean:message key="TAB.eduTrplanJobSchedList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
var eduCertAc;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else goUpdate();
	
	setTitle("eduTrplanJobSchedDetailDTO.courseListDesc");
	setForUpdate();
	
    //교과목
    eduCertAc = new autoC({"eduTrplanJobSchedDetailDTO.courseListDesc":"courseListDesc"});
    eduCertAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCertAc.setTable("TAEDUCOURSE");
    eduCertAc.setKeyName("eduTrplanJobSchedDetailDTO.courseListId");
    eduCertAc.setAcResultMap({
        "eduTrplanJobSchedDetailDTO.courseListId":"courseListId"
    });
    eduCertAc.init();
    
    acSysDesc("eduTrplanJobSchedDetailDTO.specialListStatusDesc","eduTrplanJobSchedDetailDTO.specialListStatus","SPECIAL_STATUS");
}

function goInput()
{
	sequenceNextVal('SQAEDUSPECIALLIST_ID');
	
	eduTrplanJobSchedDetailForm.elements['eduTrplanJobSchedDetailDTO.eduSpecialId'].value = eduTrplanJobSchedDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value;
	eduTrplanJobSchedDetailForm.elements['eduTrplanJobSchedDetailDTO.specialListStatusDesc'].value = "A";
	valSysDir("eduTrplanJobSchedDetailDTO.specialListStatus","eduTrplanJobSchedDetailDTO.specialListStatusDesc","SPECIAL_STATUS",true);
	$('.b_completed').hide();
}

function goUpdate()
{
	if(eduTrplanJobSchedDetailForm.elements['eduTrplanJobSchedDetailDTO.specialListStatus'].value != "A")
	{
		setDisableAll();
	}
	else
	{
		$('.b_completed').show();
	}
}

function setSequenceVal(sequenceVal)
{
	eduTrplanJobSchedDetailForm.elements['eduTrplanJobSchedListDTO.eduSpecialListId'].value = sequenceVal;
	eduTrplanJobSchedDetailForm.elements['eduTrplanJobSchedDetailDTO.eduSpecialListId'].value = sequenceVal;
}

function goSave()
{
	if(checkValidation()) return;
	
	if(ckCreate(currentPageId)) eduTrplanJobSchedDetailForm.strutsAction.value = '<%=EduTrplanJobSchedDetailAction.EDU_TRPLAN_JOB_SCHED_DETAIL_INPUT%>';
	else eduTrplanJobSchedDetailForm.strutsAction.value = '<%= EduTrplanJobSchedDetailAction.EDU_TRPLAN_JOB_SCHED_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/eduTrplanJobSchedDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(eduTrplanJobSchedDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    //parent.goSearch(); 
	if (parent.findGridRow)	parent.findGridRow(eduTrplanJobSchedDetailForm.elements['eduTrplanJobSchedDetailDTO.eduSpecialListId'].value);
	setTitle("eduTrplanJobSchedDetailDTO.courseListDesc");
	$('.b_completed').show();
    getTopPage().afterSaveAll(currentPageId);
}

function goTabPage(pageId)
{
	var form = document.eduTrplanJobSchedDetailForm;

	goCommonTabPage(form, '' , pageId);
    
}

function goCompleted()
{
	if(checkIsUpdate(document))
	{
		 alertMessage1("<bean:message key='MESSAGE.MSG0033'/>");
	}
	else
	{
		if(checkRequireValue('eduTrplanJobSchedDetailDTO.courseListDesc','<bean:message key="LABEL.title"/>')) return;
		//================================
		// 필수 항목 체크한다.
		//================================
		if(checkValidation()) return;

		getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0042'/>", function(result){
			 if(result)
			 {
				 eduTrplanJobSchedDetailForm.strutsAction.value = '<%=EduTrplanJobSchedDetailAction.EDU_TRPLAN_JOB_SCHED_DETAIL_COMPLETED%>';
				 var actionUrl = contextPath + "/eduTrplanJobSchedDetail.do";
				 XMLHttpPost(actionUrl, FormQueryString(eduTrplanJobSchedDetailForm), 'afterConfirm');
			 }
		});
	}
}

function afterConfirm()
{
	alertMessage1("<bean:message key='MESSAGE.MSG034'/>");
	eduTrplanJobSchedDetailForm.elements['eduTrplanJobSchedDetailDTO.specialListStatusDesc'].value = "C";
	valSysDir("eduTrplanJobSchedDetailDTO.specialListStatus","eduTrplanJobSchedDetailDTO.specialListStatusDesc","SPECIAL_STATUS",true);
	parent.parent.goCloseAll();
	//parent.parent.goTabPage("eduTrplanJobDetail");
	parent.parent.parent.goSearch();
	parent.parent.parent.goDetailPageAction("eduTrplanJobDetail", eduTrplanJobSchedDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value);
	
	/*
	if (parent.findGridRow)	parent.findGridRow(eduTrplanJobSchedDetailForm.elements['eduTrplanJobSchedDetailDTO.eduSpecialListId'].value);
	setDisableAll();
	$('.b_save').hide();
	$('.b_completed').hide();
	*/
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/eduTrplanJobSchedDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="eduTrplanJobCommonDTO.eduSpecialId"/>
	<html:hidden property="eduTrplanJobCommonDTO.specialStatus"/>
	<html:hidden property="eduTrplanJobSchedListDTO.eduSpecialId"/>
	<html:hidden property="eduTrplanJobSchedListDTO.eduSpecialListId"/>
	<html:hidden property="eduTrplanJobSchedDetailDTO.specialListStatus"/>
	<html:hidden property="eduTrplanJobSchedDetailDTO.courseListId"/>
	<html:hidden property="eduTrplanJobSchedDetailDTO.eduSpecialId"/>
	<html:hidden property="eduTrplanJobSchedDetailDTO.eduSpecialListId"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 교과목명 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.courseDesc"/></label>
				<div class="input_box" id="courseListDescDiv">
					<html:text property="eduTrplanJobSchedDetailDTO.courseListDesc" tabindex="10"/>
					<p class="open_spop"><a><span>조회</span></a></p>	
				</div>
			</div>
			<!-- 교과목훈련상태 -->
			<div class="field">
				<label><bean:message key="LABEL.courseStatusDesc"/></label>
				<div class="input_read">
					<html:text property="eduTrplanJobSchedDetailDTO.specialListStatusDesc" tabindex="20" readonly="true"/>
				</div>
			</div>
			<!-- 훈련계획일 -->
			<div class="field">
				<label><bean:message key="LABEL.trainDate"/></label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="eduTrplanJobSchedDetailDTO.listStartDate" tabindex="30" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box input_carendar">
						<html:text property="eduTrplanJobSchedDetailDTO.listEndDate" tabindex="40" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
			</div>
			<!-- 교과목 총교육시간 -->
			<div class="field">
				<label><bean:message key="LABEL.eduTotalTime"/></label>
				<div class="input_box">
					<html:text property="eduTrplanJobSchedDetailDTO.eduTotalTime" tabindex="45"/>
				</div>
			</div>
			<!-- 교육장소 -->
			<div class="field">
				<label><bean:message key="LABEL.place"/></label>
				<div class="input_box">
					<html:text property="eduTrplanJobSchedDetailDTO.eduPlace" tabindex="50"/>
				</div>
			</div>
			<div class="field_blank"></div>
			<!-- 교육내용 -->
			<div class="field_long">
				<label><bean:message key="LABEL.trainContents"/></label>
				<div class="input_box">
					<html:textarea property="eduTrplanJobSchedDetailDTO.eduContents" styleClass="ta50" tabindex="50"/>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="eduTrplanJobSchedDetailDTO.remark" styleClass="ta50" tabindex="60"/>
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>