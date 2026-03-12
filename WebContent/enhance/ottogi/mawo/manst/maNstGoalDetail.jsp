<%--===========================================================================
무정지목표율 - 상세
author  kim21017
version $Id: maNstGoalDetail.jsp,v 1.5 2014/07/02 04:13:54 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="enhance.ottogi.mawo.manst.action.MaNstGoalDetailAction"%>
<html:html>
<head>
<title>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else goUpdate();
	
	setTitle("maNstGoalDetailDTO.popLineNo","maNstGoalDetailDTO.mainLineNo");
	//For Save
	setForUpdate();
}

function goUpdate(){
}

function goInput()
{
}
/**
 * 저장
 */ 
function goSave()
{
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	//strutsAction 셋팅.
	if(ckCreate(currentPageId)) maNstGoalDetailForm.strutsAction.value = "<%=MaNstGoalDetailAction.NST_GOAL_DETAIL_INPUT%>";
	else maNstGoalDetailForm.strutsAction.value = "<%=MaNstGoalDetailAction.NST_GOAL_DETAIL_UPDATE%>";
	
	var actionUrl = contextPath + "/maNstGoalDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maNstGoalDetailForm), 'afterSave');

}

/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    maNstGoalDetailForm.elements['maNstGoalDetailDTO.popPlantNo'].value = maNstGoalDetailForm.elements['maNstGoalCommonDTO.popPlantNo'].value;
    maNstGoalDetailForm.elements['maNstGoalDetailDTO.popDeptNo'].value = maNstGoalDetailForm.elements['maNstGoalCommonDTO.popDeptNo'].value;
    maNstGoalDetailForm.elements['maNstGoalDetailDTO.popLineNo'].value = maNstGoalDetailForm.elements['maNstGoalCommonDTO.popLineNo'].value;
    maNstGoalDetailForm.elements['maNstGoalDetailDTO.mainLineNo'].value = maNstGoalDetailForm.elements['maNstGoalCommonDTO.mainLineNo'].value;
    parent.goSearch();
//     if (parent.findGridRow)	parent.findGridRow(maNstGoalDetailForm.elements['maNstGoalDetailDTO.popPlantNo'].value
//     											,maNstGoalDetailForm.elements['maNstGoalDetailDTO.popDeptNo'].value
//     											,maNstGoalDetailForm.elements['maNstGoalDetailDTO.popLineNo'].value
//     											,maNstGoalDetailForm.elements['maNstGoalDetailDTO.mainLineNo'].value);
    getTopPage().afterSaveAll(currentPageId);
}
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maNstGoalDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maNstGoalCommonDTO.popPlantNo" />
	<html:hidden property="maNstGoalCommonDTO.popDeptNo" />
	<html:hidden property="maNstGoalCommonDTO.popLineNo" />
	<html:hidden property="maNstGoalCommonDTO.mainLineNo" />
	<html:hidden property="maNstGoalDetailDTO.popPlantNo" />
	<html:hidden property="maNstGoalDetailDTO.popDeptNo" />
	<div class="article_box">
		<div class="form_box">
			<!-- 공장 -->
		    <div class="field">
				<label><bean:message key="LABEL.plant"/></label>
				<div class="input_read">
					<html:text property="maNstGoalDetailDTO.popPlantDesc" tabindex="10" readonly="true"/>
				</div>
			</div>
			<!-- 과 -->
		    <div class="field">
				<label><bean:message key="LABEL.deptOg"/></label>
				<div class="input_read">
					<html:text property="maNstGoalDetailDTO.popDeptDesc" tabindex="20" readonly="true"/>
				</div>
			</div>
			<!-- 라인 -->
			<div class="field">
				<label><bean:message key="LABEL.line"/></label>
				<div class="input_read">
					<html:text property="maNstGoalDetailDTO.popLineNo" tabindex="30" readonly="true"/>
				</div>
			</div>
			<!-- 대표라인 -->
			<div class="field">
				<label><bean:message key="LABEL.mainLine"/></label>
				<div class="input_read">
					<html:text property="maNstGoalDetailDTO.mainLineNo" tabindex="40" readonly="true"/>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.year"/></label>
				<div class="input_read">
					<html:text property="maNstGoalDetailDTO.yyyy" tabindex="50" readonly="true"/>
				</div>
			</div>
			<div class="field">
			</div>
			<div class="field">
				<label><bean:message key="LABEL.plantGoalRate"/></label>
				<div class="input_box">
					<html:text property="maNstGoalDetailDTO.plantRate" tabindex="60" styleClass="num"/>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.deptGoalRate"/></label>
				<div class="input_box">
					<html:text property="maNstGoalDetailDTO.gwRate" tabindex="70" styleClass="num"/>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.lineGoalRate"/></label>
				<div class="input_box">
					<html:text property="maNstGoalDetailDTO.lineRate" tabindex="80" styleClass="num"/>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.mLineGoalRate"/></label>
				<div class="input_box">
					<html:text property="maNstGoalDetailDTO.mainLineRate" tabindex="90" styleClass="num"/>
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>
