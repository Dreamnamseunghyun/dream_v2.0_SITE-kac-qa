<%--===========================================================================
설비기안
author  kim21017
version $Id: maEqNotesAppDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="enhance.ottogi.maeq.mamstr.action.MaEqNotesAppDetailAction"%>
<html>
<head>
<!-- 설비기안-->
<title><bean:message key="TAB.maEqNotesAppList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else setTitle("maEqNotesAppDetailDTO.eqAppId");
	
	setForUpdate();
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAEQAPPLIST_ID');
}

function setSequenceVal(sequenceVal)
{
	maEqNotesAppDetailForm.elements['maEqNotesAppDetailDTO.eqAppListId'].value = sequenceVal;
}

function goSave(){
	if(ckCreate(currentPageId)) maEqNotesAppDetailForm.strutsAction.value = '<%=MaEqNotesAppDetailAction.EQ_MSTR_APP_DETAIL_INPUT%>';
	else maEqNotesAppDetailForm.strutsAction.value = '<%= MaEqNotesAppDetailAction.EQ_MSTR_APP_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/maEqNotesAppDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maEqNotesAppDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
	if (parent.findGridRow)	parent.findGridRow(maEqNotesAppDetailForm.elements['maEqNotesAppDetailDTO.eqAppListId'].value);
	
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maEqNotesAppDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maEqMstrCommonDTO.equipId"/>
	<html:hidden property="maEqNotesAppDetailDTO.eqAppListId"/>
	<html:hidden property="maEqNotesAppDetailDTO.eqAppId"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 품의번호 -->
			<div class="field">
				<label><bean:message key="LABEL.eqAppId"/></label>
				<div class="input_box">
					<html:text property="maEqNotesAppDetailDTO.eqAppNo" tabindex="10"
						onblur="valEqApp('maEqNotesAppDetailDTO.eqAppNo','maEqNotesAppDetailDTO.eqAppId','maEqNotesAppDetailDTO.title','maEqNotesAppDetailDTO.contents','maEqNotesAppDetailDTO.receiver'
						,'maEqNotesAppDetailDTO.reqDate','maEqNotesAppDetailDTO.appDate','true');"/>
					<p class="open_spop">
						<a href="javascript:lovEqApp('maEqNotesAppDetailDTO.eqAppNo','maEqNotesAppDetailDTO.eqAppId','maEqNotesAppDetailDTO.title','maEqNotesAppDetailDTO.contents','maEqNotesAppDetailDTO.receiver'
						,'maEqNotesAppDetailDTO.reqDate','maEqNotesAppDetailDTO.appDate');">
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 기안일자 -->
			<div class="field">
				<label><bean:message key="LABEL.reqDate"/></label>
				<div class="input_read">
					<html:text property="maEqNotesAppDetailDTO.reqDate" readonly="true"/>
				</div>
			</div>
			<!-- 결재일자 -->
			<div class="field">
				<label><bean:message key="LABEL.appDate"/></label>
				<div class="input_read">
					<html:text property="maEqNotesAppDetailDTO.appDate" readonly="true" />
				</div>
			</div>
			<!-- 수신 -->
			<div class="field">
				<label><bean:message key="LABEL.receiver"/></label>
				<div class="input_read">
					<html:text property="maEqNotesAppDetailDTO.receiver" readonly="true" />
				</div>
			</div>
			<!-- 제목 -->
			<div class="field_long">
				<label><bean:message key="LABEL.title"/></label>
				<div class="input_read">
					<html:text property="maEqNotesAppDetailDTO.title" readonly="true" />
				</div>
			</div>
			<!-- 내용 -->
			<div class="field_long">
				<label><bean:message key="LABEL.contents"/></label>
				<div class="input_read">
					<html:textarea property="maEqNotesAppDetailDTO.contents" styleClass="ta50" readonly="true" />
				</div>
			</div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>