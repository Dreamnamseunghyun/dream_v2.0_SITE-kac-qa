<%--===========================================================================
설비(악세사리)
author  kim21017
version $Id: maEqMstrItemsDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="enhance.dymos.maeq.mamstr.action.MaEqMstrItemsDetailAction"%>
<html>
<head>
<!-- 구성품-->
<title><bean:message key="TAB.maEqMstrItemsList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("maEqMstrItemsDetailDTO.itemName","maEqMstrItemsDetailDTO.itemQty");
	setForUpdate();
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAEQITEM_ID');
}

function setSequenceVal(sequenceVal)
{
	maEqMstrItemsDetailForm.elements['maEqMstrItemsDetailDTO.eqItemsId'].value = sequenceVal;
}

function goSave(){
	if(ckCreate(currentPageId)) maEqMstrItemsDetailForm.strutsAction.value = '<%=MaEqMstrItemsDetailAction.EQ_MSTR_ITEMS_DETAIL_INPUT%>';
	else maEqMstrItemsDetailForm.strutsAction.value = '<%= MaEqMstrItemsDetailAction.EQ_MSTR_ITEMS_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/maEqMstrItemsDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maEqMstrItemsDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(maEqMstrItemsDetailForm.elements['maEqMstrItemsDetailDTO.eqItemsId'].value);
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maEqMstrItemsDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maEqMstrCommonDTO.equipId"/>
	<html:hidden property="maEqMstrItemsDetailDTO.eqItemsId"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 구성품명 -->
			<div class="field">
				<label><bean:message key="LABEL.accessoryName"/></label>
				<div class="input_box">
					<html:text property="maEqMstrItemsDetailDTO.itemName" tabindex="10"/>
				</div>
			</div>
			<!-- 수량 -->
			<div class="field">
				<label><bean:message key="LABEL.qty"/></label>
				<div class="input_box">
					<html:text property="maEqMstrItemsDetailDTO.itemQty" tabindex="20" styleClass="num"/>
				</div>
			</div>
			
			<!-- 정렬값 -->
			<div class="field">
				<label><bean:message key="LABEL.ordNo"/></label>
				<div class="input_box">
					<html:text property="maEqMstrItemsDetailDTO.ordNo" tabindex="30"/>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:text property="maEqMstrItemsDetailDTO.remark" tabindex="40"/>
				</div>
			</div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>