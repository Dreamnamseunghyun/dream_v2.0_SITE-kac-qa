<%--===========================================================================
측정기기이력 상세
author  hankyul
version $Id: maEqToolMstrWoDetail.jsp,v 1.0 2015/12/04 07:26:18 euna0207 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.asset.list.action.MaEqToolMstrWoDetailAction"%>
<html>
<head>
<!-- 측정기기이력 -->
<title><bean:message key="TAB.MAEQTOOLMSTRWO"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("maEqToolMstrWoDetailDTO.eqToolWoHistId");
	setForUpdate();
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAEQTOOLWOHIST_ID');
}

function setSequenceVal(sequenceVal)
{
	maEqToolMstrWoDetailForm.elements['maEqToolMstrWoDetailDTO.eqToolWoHistId'].value = sequenceVal;
}

function goSave(){
	if(ckCreate(currentPageId)) maEqToolMstrWoDetailForm.strutsAction.value = '<%=MaEqToolMstrWoDetailAction.EQ_MSTR_WO_DETAIL_INPUT%>';
	else maEqToolMstrWoDetailForm.strutsAction.value = '<%= MaEqToolMstrWoDetailAction.EQ_MSTR_WO_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/maEqToolMstrWoDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maEqToolMstrWoDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(maEqToolMstrWoDetailForm.elements['maEqToolMstrWoDetailDTO.eqToolWoHistId'].value);
    
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maEqToolMstrWoDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maEqMstrCommonDTO.equipId"/>
	<html:hidden property="maEqToolMstrWoListDTO.equipId"/>
	<html:hidden property="maEqToolMstrWoListDTO.eqToolWoHistId"/><!-- key -->
	<html:hidden property="maEqToolMstrWoDetailDTO.equipId"/>
	<html:hidden property="maEqToolMstrWoDetailDTO.eqToolWoHistId"/><!-- key -->
	
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 수리일자 -->
			<div class="field">
				<label><bean:message key="LABEL.overhaulDate"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrWoDetailDTO.repDate" tabindex="10"/>
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 증빙서번호 -->
			<div class="field">
				<label><bean:message key="LABEL.voucherNo"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrWoDetailDTO.voucherNo" tabindex="20"/>
				</div>
			</div>			
			<!-- 수리내역 -->
			<div class="field">
				<label><bean:message key="LABEL.rPrList"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrWoDetailDTO.repDetail" tabindex="30"/>
				</div>
			</div>			
			<!-- 수리 및 운용처 -->
			<div class="field">
				<label><bean:message key="LABEL.repVendor"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrWoDetailDTO.repVendor" tabindex="40"/>
				</div>
			</div>
			<!-- 금액-->
			<div class="field">
				<label><bean:message key="LABEL.amt"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrWoDetailDTO.repAmt" tabindex="50" styleClass="num"/>
				</div>
			</div>
			<!-- 계정과목 -->
			<div class="field">
				<label><bean:message key="LABEL.accountCode"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrWoDetailDTO.accountCode" tabindex="60"/>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maEqToolMstrWoDetailDTO.remark" styleClass="ta50" tabindex="70"/>
				</div>
			</div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>