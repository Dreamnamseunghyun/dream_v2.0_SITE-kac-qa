<%--===========================================================================
설비종류별 부위
author  kim21017
version $Id: maEqCtgAsmbDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.asset.categ.list.action.MaEqCtgAsmbDetailAction"%>
<html>
<head>
<!-- 부위명-->
<title><bean:message key="LABEL.ctgAsmbName"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("maEqCtgAsmbDetailDTO.eqCtgAsmbDesc");
	setForUpdate();
	
	acSysDesc("maEqCtgAsmbDetailDTO.isUse","maEqCtgAsmbDetailDTO.isUse","IS_USE",true);
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAEQ_CTG_ASMB_ID');
	maEqCtgAsmbDetailForm.elements['maEqCtgAsmbDetailDTO.isUse'].value = 'Y';
}

function setSequenceVal(sequenceVal)
{
	maEqCtgAsmbDetailForm.elements['maEqCtgAsmbDetailDTO.eqCtgAsmbId'].value = sequenceVal;
}

function goSave(){
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	
	if(ckCreate(currentPageId)) maEqCtgAsmbDetailForm.strutsAction.value = '<%=MaEqCtgAsmbDetailAction.EQ_CTG_ASMB_DETAIL_INPUT%>';
	else maEqCtgAsmbDetailForm.strutsAction.value = '<%= MaEqCtgAsmbDetailAction.EQ_CTG_ASMB_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/maEqCtgAsmbDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maEqCtgAsmbDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
//     parent.goSearch();
    if (parent.findGridRow)	parent.findGridRow(maEqCtgAsmbDetailForm.elements['maEqCtgAsmbDetailDTO.eqCtgAsmbId'].value);
	
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maEqCtgAsmbDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maEqCatalogCommonDTO.eqCtgId"/>
	<html:hidden property="maEqCtgAsmbDetailDTO.eqCtgAsmbId"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 부위명 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.ctgAsmbName"/></label>
				<div class="input_box">
					<html:text property="maEqCtgAsmbDetailDTO.eqCtgAsmbDesc" tabindex="10"/>
				</div>
			</div>
			<!-- 조회순서 -->
			<div class="field">
				<label><bean:message key="LABEL.ordNo"/></label>
				<div class="input_box">
					<html:text property="maEqCtgAsmbDetailDTO.ordNo" tabindex="20"/>
				</div>
			</div>
			<!-- 부위설명 -->
			<div class="field_long">
				<label><bean:message key="LABEL.asmbRemark"/></label>
				<div class="input_box">
					<html:text property="maEqCtgAsmbDetailDTO.remark" tabindex="30" />
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.isUse"/></label>
				<div class="input_box">
					<html:text property="maEqCtgAsmbDetailDTO.isUse" tabindex="40"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>