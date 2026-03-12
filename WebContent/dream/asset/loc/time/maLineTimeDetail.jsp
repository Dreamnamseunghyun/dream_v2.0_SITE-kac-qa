<%--===========================================================================
가동시간설정- 상세
author  kim21017
version $Id: maLineTimeDetail.jsp,v 1.5 2014/07/02 04:13:54 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="dream.asset.loc.time.action.MaLineTimeDetailAction"%>
<html:html>
<head>
<!--설비위치 -->
<title><bean:message key='LABEL.eqLocNo' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">

function loadPage() 
{
	goUpdate();
	goTabPage("maLineTimeDowList");
	setTitle("maLineTimeDetailDTO.eqLocNo","maLineTimeDetailDTO.eqLocDesc");
	//For Save
	setForUpdate();
	
	// 가동시간관리위치
    acSysDesc("maLineTimeDetailDTO.isOperation","maLineTimeDetailDTO.isOperation","IS_USE", true);
	
}

function goUpdate(){
}

function goInput()
{
}
/**
 * 저장
 */ 
function goSave()
{
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	//strutsAction 셋팅.
	maLineTimeDetailForm.strutsAction.value = "<%=MaLineTimeDetailAction.LINE_DETAIL_UPDATE%>";
	
	var actionUrl = contextPath + "/maLineTimeDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maLineTimeDetailForm), 'afterSave');

}

/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    maLineTimeDetailForm.elements['maLineTimeDetailDTO.eqLocId'].value = maLineTimeDetailForm.elements['maLineTimeCommonDTO.eqLocId'].value;
    //parent.goSearch();
    if (parent.findGridRow)	parent.findGridRow(maLineTimeDetailForm.elements['maLineTimeDetailDTO.eqLocId'].value);
    getTopPage().afterSaveAll(currentPageId);
}

function goTabPage(pageId)
{
	var form = document.maLineTimeDetailForm;

	goCommonTabPage(form, '' , pageId);
    
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maLineTimeDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maLineTimeCommonDTO.eqLocId" />
	<html:hidden property="maLineTimeDetailDTO.eqLocId" />
	<div class="article_box" id="detailBox">
		<div class="form_box">
			<div class="field">
				<label><bean:message key="LABEL.eqLocNo"/></label>
				<div class="input_read">
					<html:text property="maLineTimeDetailDTO.eqLocNo" readonly="true"/>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.eqLocName"/></label>
				<div class="input_read">
					<html:text property="maLineTimeDetailDTO.eqLocDesc" readonly="true"/>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.isOperation"/></label>
				<div class="input_box">
					<html:text property="maLineTimeDetailDTO.isOperation" tabindex="10"/>
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 낮 가동시간 -->
			<div class="field">
				<label><bean:message key="LABEL.dayRunTime"/></label>
				<div class="input_box">
					<html:text property="maLineTimeDetailDTO.dayRunTime" tabindex="20" styleClass="num"/>
				</div>
			</div>
			<!-- 저녁 가동시간 -->
			<div class="field">
				<label><bean:message key="LABEL.nightRunTime"/></label>
				<div class="input_box">
					<html:text property="maLineTimeDetailDTO.nightRunTime" tabindex="30" styleClass="num"/>
				</div>
			</div>
			<!-- 새벽 가동시간 -->
			<div class="field">
				<label><bean:message key="LABEL.extraRunTime"/></label>
				<div class="input_box">
					<html:text property="maLineTimeDetailDTO.extraRunTime" tabindex="40" styleClass="num"/>
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>
