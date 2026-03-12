<%--===========================================================================
항공등화시설정보
author  kim21017
version $Id: assetAirportRwyDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.asset.airport.action.AssetAirportRwyDetailAction"%>
<html>
<head>
<!-- 항공등화시설정보-->
<title><bean:message key="TAB.assetAirportRwyList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("assetAirportRwyDetailDTO.rwy");
	setForUpdate();
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAAAIRPORTRWY_ID');
}

function setSequenceVal(sequenceVal)
{
	assetAirportRwyDetailForm.elements['assetAirportRwyDetailDTO.airportrwyId'].value = sequenceVal;
	assetAirportRwyDetailForm.elements['assetAirportRwyListDTO.airportrwyId'].value = sequenceVal;
}

function goSave(){
	if(ckCreate(currentPageId)) assetAirportRwyDetailForm.strutsAction.value = '<%=AssetAirportRwyDetailAction.AIRPORT_DETAIL_INPUT%>';
	else assetAirportRwyDetailForm.strutsAction.value = '<%= AssetAirportRwyDetailAction.AIRPORT_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/assetAirportRwyDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(assetAirportRwyDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(assetAirportRwyDetailForm.elements['assetAirportRwyListDTO.airportrwyId'].value);
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/assetAirportRwyDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="assetAirportCommonDTO.airportId"/>
	<html:hidden property="assetAirportCommonDTO.airportCode"/>
	<html:hidden property="assetAirportRwyListDTO.airportrwyId"/>
	<html:hidden property="assetAirportRwyDetailDTO.airportrwyId"/>
	<html:hidden property="assetAirportRwyDetailDTO.airportCode"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
		   <!-- RWY -->
			<div class="field">
				<label><bean:message key="LABEL.rwy"/></label>
				<div class="input_box">
					<html:text property="assetAirportRwyDetailDTO.rwy" tabindex="10"/>
				</div>
			</div>
		  <!-- apchLgtType -->
			<div class="field">
				<label><bean:message key="LABEL.apchLgtType"/></label>
				<div class="input_box">
					<html:text property="assetAirportRwyDetailDTO.apchlgtType" tabindex="20"/>
				</div>
			</div>
			<!--thrLgt -->
			<div class="field">
				<label><bean:message key="LABEL.thrLgt"/></label>
				<div class="input_box">
					<html:text property="assetAirportRwyDetailDTO.thrlgtColor" tabindex="30"/>
				</div>
			</div>
			<!-- vasis -->
			<div class="field">
				<label><bean:message key="LABEL.vasis"/></label>
				<div class="input_box">
					<html:text property="assetAirportRwyDetailDTO.vasisPapi" tabindex="40"/>
				</div>
			</div>
			<!-- TDZLGT LEN -->
			<div class="field">
				<label><bean:message key="LABEL.tdzLgtlen"/></label>
				<div class="input_box">
					<html:text property="assetAirportRwyDetailDTO.tdzlgtLen" tabindex="50"/>
				</div>
			</div>
			<!-- rwy center line lgt len spacing color , intst -->
            <div class="field">
                <label><bean:message key="LABEL.rwyCenter"/></label>
                <div class="input_box">
                    <html:text property="assetAirportRwyDetailDTO.centerSpec" tabindex="60"/>
                </div>
            </div>
            <!-- RWY EDGE LGT LEN SPACING COLOR INTST -->
            <div class="field">
                <label><bean:message key="LABEL.rwyEdge"/></label>
                <div class="input_box">
                    <html:text property="assetAirportRwyDetailDTO.edgeSpec" tabindex="70"/>
                </div>
            </div>
            <!-- RWY END LGT COLOR WBAR -->
            <div class="field">
                <label><bean:message key="LABEL.rwyEnd"/></label>
                <div class="input_box">
                    <html:text property="assetAirportRwyDetailDTO.endColor" tabindex="80"/>
                </div>
            </div>
            <!-- SWY LGT LEN Color -->
            <div class="field">
                <label><bean:message key="LABEL.swyLgt"/></label>
                <div class="input_box">
                    <html:text property="assetAirportRwyDetailDTO.lgtSpec" tabindex="90"/>
                </div>
            </div>
            <!-- 비고 -->
            <div class="field_long">
                <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                    <html:textarea property="assetAirportRwyDetailDTO.remark" styleClass="ta50" tabindex="95" />
                </div>
            </div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>