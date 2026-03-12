<%--===========================================================================
항공안전무선시설
author  kim21017
version $Id: assetAirportSafetyDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.asset.airport.action.AssetAirportSafetyDetailAction"%>
<html>
<head>
<!-- 항공안전무선시설-->
<title><bean:message key="TAB.assetAirportSafetyList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("assetAirportSafetyDetailDTO.identification");
	setForUpdate();
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAAIRPORTLANDING_ID');
}

function setSequenceVal(sequenceVal)
{
	assetAirportSafetyDetailForm.elements['assetAirportSafetyDetailDTO.airportLandingId'].value = sequenceVal;
	assetAirportSafetyDetailForm.elements['assetAirportSafetyListDTO.airportLandingId'].value = sequenceVal;
}

function goSave(){
	if(ckCreate(currentPageId)) assetAirportSafetyDetailForm.strutsAction.value = '<%=AssetAirportSafetyDetailAction.AIRPORT_DETAIL_INPUT%>';
	else assetAirportSafetyDetailForm.strutsAction.value = '<%= AssetAirportSafetyDetailAction.AIRPORT_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/assetAirportSafetyDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(assetAirportSafetyDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(assetAirportSafetyDetailForm.elements['assetAirportSafetyListDTO.airportLandingId'].value);
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/assetAirportSafetyDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="assetAirportCommonDTO.airportId"/>
	<html:hidden property="assetAirportCommonDTO.airportCode"/>
	<html:hidden property="assetAirportSafetyListDTO.airportLandingId"/>
	<html:hidden property="assetAirportSafetyDetailDTO.airportLandingId"/>
	<html:hidden property="assetAirportSafetyDetailDTO.airportCode"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
		<!-- identification -->
            <div class="field">
                <label><bean:message key="LABEL.typeAid"/></label>
                <div class="input_box">
                    <html:text property="assetAirportSafetyDetailDTO.typeAid" tabindex="10"/>
                </div>
            </div>
		    <!-- identification -->
			<div class="field">
				<label><bean:message key="LABEL.id"/></label>
				<div class="input_box">
					<html:text property="assetAirportSafetyDetailDTO.identification" tabindex="20"/>
				</div>
			</div>
			<!--frequence -->
			<div class="field">
				<label><bean:message key="LABEL.frequence"/></label>
				<div class="input_box">
					<html:text property="assetAirportSafetyDetailDTO.frequence" tabindex="30"/>
				</div>
			</div>
			<!-- operHours -->
			<div class="field">
				<label><bean:message key="LABEL.operHours"/></label>
				<div class="input_box">
					<html:text property="assetAirportSafetyDetailDTO.operHours" tabindex="40"/>
				</div>
			</div>
			<!-- position -->
            <div class="field">
                <label><bean:message key="LABEL.position"/></label>
                <div class="input_box">
                    <html:text property="assetAirportSafetyDetailDTO.position" tabindex="50"/>
                </div>
            </div>
            <!-- elevation -->
            <div class="field">
                <label><bean:message key="LABEL.elevation"/></label>
                <div class="input_box">
                    <html:text property="assetAirportSafetyDetailDTO.elevation" tabindex="60"/>
                </div>
            </div>
			<!-- 비고 -->
            <div class="field_long">
                <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                    <html:textarea property="assetAirportSafetyDetailDTO.remark" styleClass="ta50" tabindex="95" />
                </div>
            </div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>