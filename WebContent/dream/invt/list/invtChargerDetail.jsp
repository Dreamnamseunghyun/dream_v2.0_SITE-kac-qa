<%--===========================================================================
감독관
author  kim21017
version $Id: invtChargerDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.invt.list.action.InvtChargerDetailAction"%>
<html>
<head>
<!-- 감독관-->
<title><bean:message key="TAB.invtChargerList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var empAc;
function loadPage() 
{
	empAc = new autoC({"invtChargerDetailDTO.empName":"emp_name"});
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "invtChargerDetailDTO.empId":"emp_id"
        ,"invtChargerDetailDTO.empNo":"emp_no"
        ,"invtChargerDetailDTO.mobilePhone":"m_phone"
        ,"invtChargerDetailDTO.position":"grade"
    });
    empAc.init();
    
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("invtChargerDetailDTO.empName");
	setForUpdate();
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAINVTCHARGER_ID');
}

function setSequenceVal(sequenceVal)
{
	invtChargerDetailForm.elements['invtChargerDetailDTO.invtchargerId'].value = sequenceVal;
	invtChargerDetailForm.elements['invtChargerListDTO.invtchargerId'].value = sequenceVal;
}

function goSave(){
	if(ckCreate(currentPageId)) invtChargerDetailForm.strutsAction.value = '<%=InvtChargerDetailAction.INVTCHARGER_DETAIL_INPUT%>';
	else invtChargerDetailForm.strutsAction.value = '<%= InvtChargerDetailAction.INVTCHARGER_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/invtChargerDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(invtChargerDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(invtChargerDetailForm.elements['invtChargerListDTO.invtchargerId'].value);
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/invtChargerDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="invtCommonDTO.invtlistId"/>
	<html:hidden property="invtChargerListDTO.invtchargerId"/>
	<html:hidden property="invtChargerDetailDTO.invtchargerId"/>

	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 성명 -->
            <div class="field">
                <label><bean:message key="LABEL.name"/></label>
                <div class="input_box">
                    <html:text property="invtChargerDetailDTO.empName" tabindex="10"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
		    <!-- Position -->
			<div class="field">
				<label><bean:message key="LABEL.empNo"/></label>
				<div class="input_read">
					<html:text property="invtChargerDetailDTO.empNo" tabindex="20" readonly="true"/>
				</div>
			</div>
			<!-- Position -->
			<div class="field">
				<label><bean:message key="LABEL.grade"/></label>
				<div class="input_read">
					<html:text property="invtChargerDetailDTO.position" tabindex="30" readonly="true"/>
				</div>
			</div>
			<!--phone -->
			<div class="field">
				<label><bean:message key="LABEL.phone"/></label>
				<div class="input_read">
					<html:text property="invtChargerDetailDTO.mobilePhone" tabindex="40" readonly="true"/>
				</div>
			</div>
			<!-- 비고 -->
            <div class="field_long">
                <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                    <html:textarea property="invtChargerDetailDTO.remark" styleClass="ta50" tabindex="50" />
                </div>
            </div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>