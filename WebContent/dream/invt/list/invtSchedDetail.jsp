<%--===========================================================================
일정
author  kim21017
version $Id: invtSchedDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.invt.list.action.InvtSchedDetailAction"%>
<html>
<head>
<!-- 일정 -->
<title><bean:message key="TAB.invtSchedList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("invtSchedDetailDTO.description");
	setForUpdate();
	
	acSysDesc("invtSchedDetailDTO.invtschedStatusDesc","invtSchedDetailDTO.invtschedStatus","INVTSCHED_STATUS");
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAINVTSCHED_ID');
}

function setSequenceVal(sequenceVal)
{
	invtSchedDetailForm.elements['invtSchedDetailDTO.invtschedId'].value = sequenceVal;
	invtSchedDetailForm.elements['invtSchedListDTO.invtschedId'].value = sequenceVal;
}

function goSave(){
	if(ckCreate(currentPageId)) invtSchedDetailForm.strutsAction.value = '<%=InvtSchedDetailAction.INVTSCHED_DETAIL_INPUT%>';
	else invtSchedDetailForm.strutsAction.value = '<%= InvtSchedDetailAction.INVTSCHED_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/invtSchedDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(invtSchedDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(invtSchedDetailForm.elements['invtSchedListDTO.invtschedId'].value);
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/invtSchedDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="invtCommonDTO.invtlistId"/>
	<html:hidden property="invtSchedListDTO.invtschedId"/>
	<html:hidden property="invtSchedDetailDTO.invtschedId"/>

	<html:hidden property="invtSchedDetailDTO.invtschedStatus"/>
	
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 절차명 -->
            <div class="field_long">
                <label><bean:message key="LABEL.invtDescL"/></label>
                <div class="input_box">
                    <html:text property="invtSchedDetailDTO.description" tabindex="10"/>
                </div>
            </div>
		    <!-- 순번 -->
			<div class="field">
				<label><bean:message key="LABEL.stepNum"/></label>
				<div class="input_box">
					<html:text property="invtSchedDetailDTO.ordNo" tabindex="20"/>
				</div>
			</div>
			<!-- 진행상태 -->
            <div class="field">
                <label><bean:message key="LABEL.invtStatus"/></label>
                <div class="input_box">
                    <html:text property="invtSchedDetailDTO.invtschedStatusDesc" tabindex="50"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
			<!--시작일 -->
			<div class="field">
				<label><bean:message key="LABEL.startDate"/></label>
				<div class="input_box">
					<html:text property="invtSchedDetailDTO.startDate" tabindex="30"/>
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 종료일 -->
			<div class="field">
				<label><bean:message key="LABEL.endDate"/></label>
				<div class="input_box">
					<html:text property="invtSchedDetailDTO.endDate" tabindex="40"/>
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 비고 -->
            <div class="field_long">
                <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                    <html:textarea property="invtSchedDetailDTO.remark" styleClass="ta50" tabindex="60" />
                </div>
            </div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>