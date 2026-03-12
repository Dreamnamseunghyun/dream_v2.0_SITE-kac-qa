<%--===========================================================================
설비부위
author  kim21017
version $Id: maEqMstrAsmbDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.asset.list.action.MaEqMstrAsmbDetailAction"%>
<html>
<head>
<!-- 설비부위-->
<title><bean:message key="TAB.maEqMstrAsmbList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("maEqMstrAsmbDetailDTO.eqAsmbDesc");
	setForUpdate();
	
	acSysDesc("maEqMstrAsmbDetailDTO.isUse","maEqMstrAsmbDetailDTO.isUse","IS_USE",true);
	
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAEQASMB_ID');
}

function setSequenceVal(sequenceVal)
{
	maEqMstrAsmbDetailForm.elements['maEqMstrAsmbDetailDTO.eqAsmbId'].value = sequenceVal;
}

function goSave(){
	if(ckCreate(currentPageId)) maEqMstrAsmbDetailForm.strutsAction.value = '<%=MaEqMstrAsmbDetailAction.EQ_MSTR_ASMB_DETAIL_INPUT%>';
	else maEqMstrAsmbDetailForm.strutsAction.value = '<%= MaEqMstrAsmbDetailAction.EQ_MSTR_ASMB_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/maEqMstrAsmbDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maEqMstrAsmbDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(maEqMstrAsmbDetailForm.elements['maEqMstrAsmbDetailDTO.eqAsmbId'].value);
	
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maEqMstrAsmbDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maEqMstrCommonDTO.equipId"/>
	<html:hidden property="maEqMstrAsmbDetailDTO.eqAsmbId"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 부위 -->
			<div class="field">
				<label><bean:message key="LABEL.asmb"/></label>
				<div class="input_box">
					<html:text property="maEqMstrAsmbDetailDTO.eqAsmbDesc" tabindex="10"/>
				</div>
			</div>
			<!-- 유사설비 공통부위 -->
			<div class="field">
				<label><bean:message key="LABEL.isEqTypeAsmb"/></label>
				<div class="input_read">
					<html:text property="maEqMstrAsmbDetailDTO.isEqTypeAsmb" readonly="true" />
				</div>
			</div>
			<!-- 사용여부 -->
			<div class="field">
				<label><bean:message key="LABEL.isUse"/></label>
				<div class="input_box">
					<html:text property="maEqMstrAsmbDetailDTO.isUse" tabindex="20"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 조회순서 -->
			<div class="field">
				<label><bean:message key="LABEL.ordNo"/></label>
				<div class="input_box">
					<html:text property="maEqMstrAsmbDetailDTO.ordNo" tabindex="30"/>
				</div>
			</div>
			<div class="field_long">
			</div>
			<div class="field_long">
			</div>
			<div class="field_long">
			</div>
			<div class="field_long">
			</div>
			<div class="field_long">
			</div>
			<div class="field_long">
			</div>
			<div class="field_long">
			</div>
			<div class="field_long">
			</div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>