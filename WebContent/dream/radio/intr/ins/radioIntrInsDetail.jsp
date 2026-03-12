<%--===========================================================================
라디오-점검일자
author  kim21017
version $Id: radioIntrInsDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.radio.intr.ins.action.RadioIntrInsDetailAction"%>
<html>
<head>
<!-- 라디오-점검일자-->
<title><bean:message key="LABEL.inspectDate"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("radioIntrInsDetailDTO.insDate");
	setForUpdate();
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQARADIOINTRINS_ID');
}

function setSequenceVal(sequenceVal)
{
	radioIntrInsDetailForm.elements['radioIntrInsDetailDTO.radiointrinsId'].value = sequenceVal;
	radioIntrInsDetailForm.elements['radioIntrInsListDTO.radiointrinsId'].value = sequenceVal;
}

function goSave(){
	if(ckCreate(currentPageId)) radioIntrInsDetailForm.strutsAction.value = '<%=RadioIntrInsDetailAction.INS_DETAIL_INPUT%>';
	else radioIntrInsDetailForm.strutsAction.value = '<%= RadioIntrInsDetailAction.INS_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/radioIntrInsDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(radioIntrInsDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(radioIntrInsDetailForm.elements['radioIntrInsListDTO.radiointrinsId'].value);
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/radioIntrInsDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="radioIntrCommonDTO.radiointrmngId"/>
	<html:hidden property="radioIntrInsListDTO.radiointrinsId"/>
	<html:hidden property="radioIntrInsDetailDTO.radiointrinsId"/>
	
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
		   <!-- 점검일자 -->
			<div class="field">
				<label><bean:message key="LABEL.inspectDate"/></label>
				<div class="input_box input_carendar">
					<html:text property="radioIntrInsDetailDTO.insDate" tabindex="10"/>
					<p class="open_calendar"><a><span>조회</span></a></p>
				</div>
			</div>
		    <!-- 점검내용 -->
            <div class="field_long">
                <label><bean:message key="LABEL.pmContents"/></label>
                <div class="input_box">
                    <html:textarea property="radioIntrInsDetailDTO.insRemark" styleClass="ta50" tabindex="95" />
                </div>
            </div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>