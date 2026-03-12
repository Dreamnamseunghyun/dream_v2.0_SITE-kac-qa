<%--===========================================================================
설비제원(스펙)
author  kim21017
version $Id: workPmStdSpecDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.work.pm.std.action.WorkPmStdSpecDetailAction"%>
<html>
<head>
<!-- 설비제원-->
<title><bean:message key="TAB.workPmStdSpecList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("workPmStdSpecDetailDTO.categ","workPmStdSpecDetailDTO.prompt");
	setForUpdate();
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQASTDEQSPEC_ID');
}

function setSequenceVal(sequenceVal)
{
	workPmStdSpecDetailForm.elements['workPmStdSpecDetailDTO.stdeqSpecId'].value = sequenceVal;
}

function goSave(){
	if(ckCreate(currentPageId)) workPmStdSpecDetailForm.strutsAction.value = '<%=WorkPmStdSpecDetailAction.EQ_MSTR_SPEC_DETAIL_INPUT%>';
	else workPmStdSpecDetailForm.strutsAction.value = '<%= WorkPmStdSpecDetailAction.EQ_MSTR_SPEC_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/workPmStdSpecDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(workPmStdSpecDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(workPmStdSpecDetailForm.elements['workPmStdSpecDetailDTO.stdeqSpecId'].value);
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/workPmStdSpecDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maStdPointCommonDTO.stWrkId"/>
	<html:hidden property="workPmStdSpecDetailDTO.stdeqSpecId"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 분류 -->
			<div class="field">
				<label><bean:message key="LABEL.category"/></label>
				<div class="input_box">
					<html:text property="workPmStdSpecDetailDTO.categ" tabindex="10"/>
				</div>
			</div>
			<div class="field">
			</div>
			<!-- 항목 -->
			<div class="field">
				<label><bean:message key="LABEL.prompt"/></label>
				<div class="input_box">
					<html:text property="workPmStdSpecDetailDTO.prompt" tabindex="20"/>
				</div>
			</div>
			<!-- 값 -->
			<div class="field">
				<label><bean:message key="LABEL.value"/></label>
				<div class="input_box">
					<html:text property="workPmStdSpecDetailDTO.response" tabindex="30"/>
				</div>
			</div>
			<!-- 단위 -->
			<div class="field">
				<label><bean:message key="LABEL.uom"/></label>
				<div class="input_box">
					<html:text property="workPmStdSpecDetailDTO.uom" tabindex="40"/>
				</div>
			</div>
			<!-- 조회순서 -->
			<div class="field">
				<label><bean:message key="LABEL.ordNo"/></label>
				<div class="input_box">
					<html:text property="workPmStdSpecDetailDTO.ordNo" tabindex="50"/>
				</div>
			</div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>