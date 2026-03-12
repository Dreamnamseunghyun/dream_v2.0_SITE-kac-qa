<%--===========================================================================
항공정보통신시설
author  kim21017
version $Id: assetAirportSerDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.asset.airport.action.AssetAirportSerDetailAction"%>
<html>
<head>
<!-- 항공정보통신시설-->
<title><bean:message key="TAB.assetAirportSerList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("assetAirportSerDetailDTO.serviceDesign");
	setForUpdate();
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAAIRPORTSERVICE_ID');
}

function setSequenceVal(sequenceVal)
{
	assetAirportSerDetailForm.elements['assetAirportSerDetailDTO.airportServiceId'].value = sequenceVal;
	assetAirportSerDetailForm.elements['assetAirportSerListDTO.airportServiceId'].value = sequenceVal;
}

function goSave(){
	if(ckCreate(currentPageId)) assetAirportSerDetailForm.strutsAction.value = '<%=AssetAirportSerDetailAction.AIRPORT_DETAIL_INPUT%>';
	else assetAirportSerDetailForm.strutsAction.value = '<%= AssetAirportSerDetailAction.AIRPORT_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/assetAirportSerDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(assetAirportSerDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(assetAirportSerDetailForm.elements['assetAirportSerListDTO.airportServiceId'].value);
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/assetAirportSerDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="assetAirportCommonDTO.airportId"/>
	<html:hidden property="assetAirportCommonDTO.airportCode"/>
	<html:hidden property="assetAirportSerListDTO.airportServiceId"/>
	<html:hidden property="assetAirportSerDetailDTO.airportServiceId"/>
	<html:hidden property="assetAirportSerDetailDTO.airportCode"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
		   <!-- serviceDesign -->
			<div class="field">
				<label><bean:message key="LABEL.serviceDesign"/></label>
				<div class="input_box">
					<html:text property="assetAirportSerDetailDTO.serviceDesign" tabindex="10"/>
				</div>
			</div>
		  <!-- callSign -->
			<div class="field">
				<label><bean:message key="LABEL.callSign"/></label>
				<div class="input_box">
					<html:text property="assetAirportSerDetailDTO.callSign" tabindex="20"/>
				</div>
			</div>
			<!--frequence -->
			<div class="field">
				<label><bean:message key="LABEL.frequence"/></label>
				<div class="input_box">
					<html:text property="assetAirportSerDetailDTO.frequence" tabindex="30"/>
				</div>
			</div>
			<!-- operHours -->
			<div class="field">
				<label><bean:message key="LABEL.operHours"/></label>
				<div class="input_box">
					<html:text property="assetAirportSerDetailDTO.operHours" tabindex="40"/>
				</div>
			</div>
			<!-- 비고 -->
            <div class="field_long">
                <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                    <html:textarea property="assetAirportSerDetailDTO.remark" styleClass="ta50" tabindex="95" />
                </div>
            </div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>