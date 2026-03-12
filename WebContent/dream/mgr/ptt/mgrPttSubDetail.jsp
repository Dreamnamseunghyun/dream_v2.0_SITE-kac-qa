<%--===========================================================================
파티션관리 파티션테이블
author  kim21017
version $Id: mgrPttSubDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.mgr.ptt.action.MgrPttSubDetailAction"%>
<html>
<head>
<!-- 파티션관리 파티션테이블-->
<title><bean:message key="TAB.mgrPttSubList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else goUpdate();
	
	setTitle("mgrPttSubDetailDTO.description");
	setForUpdate();
	
	acSysDesc("mgrPttSubDetailDTO.pttTypeDesc","mgrPttSubDetailDTO.pttType","PTT_TYPE",true);
	acSysDesc("mgrPttSubDetailDTO.isUse","mgrPttSubDetailDTO.isUse","IS_USE",true);
}

function goInput()
{
	// 시퀀스를 조회한다.
	sequenceNextVal('SQATABLEPTTSUB_ID');
	
	mgrPttSubDetailForm.elements['mgrPttSubDetailDTO.isPartitoned'].value = "N";
}

function setSequenceVal(sequenceVal)
{
	mgrPttSubDetailForm.elements['mgrPttSubDetailDTO.tablePttSubId'].value = sequenceVal;
}

function goUpdate()
{
}

function goSave(){
	if(checkValidation()) return;
	
	if(ckCreate(currentPageId)) mgrPttSubDetailForm.strutsAction.value = '<%=MgrPttSubDetailAction.MGR_PTT_SUB_DETAIL_INPUT%>';
	else mgrPttSubDetailForm.strutsAction.value = '<%= MgrPttSubDetailAction.MGR_PTT_SUB_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/mgrPttSubDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(mgrPttSubDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================

   	if (parent.findGridRow)	parent.findGridRow(mgrPttSubDetailForm.elements['mgrPttSubDetailDTO.tablePttSubId'].value);
	setTitle("mgrPttSubDetailDTO.description");
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/mgrPttSubDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="mgrPttCommonDTO.tablePttId"/>
	<html:hidden property="mgrPttCommonDTO.tableId"/>
	<html:hidden property="mgrPttSubDetailDTO.tablePttSubId"/>
	<html:hidden property="mgrPttSubDetailDTO.pttType"/>
	
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 테이블명 -->
			<div class="field">
				<label><bean:message key="LABEL.tableDesc"/></label>
				<div class="input_box">
					<html:text property="mgrPttSubDetailDTO.description" tabindex="10" />
				</div>
			</div>
			<!-- 조건 -->
			<div class="field">
				<label><bean:message key="LABEL.condition"/></label>
				<div class="input_box">
					<html:text property="mgrPttSubDetailDTO.pttTypeDesc" tabindex="20" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 숫자 -->
			<div class="field">
				<label><bean:message key="LABEL.num"/></label>
				<div class="input_box">
					<html:text property="mgrPttSubDetailDTO.pttNum" tabindex="30" />
				</div>
			</div>
			<!-- 날짜 -->
			<div class="field">
				<label><bean:message key="LABEL.date"/></label>
				<div class="input_box">
					<html:text property="mgrPttSubDetailDTO.pttDate" tabindex="40" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 사용여부 -->
			<div class="field">
				<label><bean:message key="LABEL.isUse"/></label>
				<div class="input_box">
					<html:text property="mgrPttSubDetailDTO.isUse" tabindex="50" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 파티션적용 -->
			<div class="field">
				<label><bean:message key="LABEL.pttApply"/></label>
				<div class="input_read">
					<html:text property="mgrPttSubDetailDTO.isPartitoned" tabindex="60" readonly="true"/>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="mgrPttSubDetailDTO.remark" styleClass="ta50" tabindex="70"/>
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>