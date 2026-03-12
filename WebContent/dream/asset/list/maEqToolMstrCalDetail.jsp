<%--===========================================================================
검교정 이력등록
author  euna0207
version $Id: maEqToolMstrCalDetail.jsp,v 1.0 2015/12/04 07:26:18 euna0207 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.asset.list.action.MaEqToolMstrCalDetailAction"%>
<html>
<head>
<!-- 검교정 이력등록-->
<title><bean:message key="TAB.caliRecord"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("maEqToolMstrCalDetailDTO.caliNo");
	setForUpdate();
	
	acSysDesc("maEqToolMstrCalDetailDTO.isPass","maEqToolMstrCalDetailDTO.isPass","IS_USE",true);
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAEQTOOLHIST_ID');
}

function setSequenceVal(sequenceVal)
{
	maEqToolMstrCalDetailForm.elements['maEqToolMstrCalDetailDTO.eqToolHistId'].value = sequenceVal;
}

function goSave(){
	if(ckCreate(currentPageId)) maEqToolMstrCalDetailForm.strutsAction.value = '<%=MaEqToolMstrCalDetailAction.EQ_MSTR_CAL_DETAIL_INPUT%>';
	else maEqToolMstrCalDetailForm.strutsAction.value = '<%= MaEqToolMstrCalDetailAction.EQ_MSTR_CAL_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/maEqToolMstrCalDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maEqToolMstrCalDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(maEqToolMstrCalDetailForm.elements['maEqToolMstrCalDetailDTO.eqToolHistId'].value);
    
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maEqToolMstrCalDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maEqMstrCommonDTO.equipId"/>
	<html:hidden property="maEqToolMstrCalListDTO.equipId"/>
	<html:hidden property="maEqToolMstrCalListDTO.eqToolHistId"/><!-- key -->
	<html:hidden property="maEqToolMstrCalDetailDTO.equipId"/>
	<html:hidden property="maEqToolMstrCalDetailDTO.eqToolHistId"/><!-- key -->
	
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 교정번호 -->
			<div class="field">
				<label><bean:message key="LABEL.caliNo"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrCalDetailDTO.caliNo" tabindex="10"/>
				</div>
			</div>
			<!-- 순번 -->
			<div class="field">
				<label><bean:message key="LABEL.seqNo"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrCalDetailDTO.stepNum" tabindex="15" styleClass="num"/>
				</div>
			</div>			
			<%-- <!-- 교정일자 -->
			<div class="field">
				<label><bean:message key="LABEL.planCalDate"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrCalDetailDTO.planCalDate" tabindex="20"/>
					<p class="open_calendar">
						<span>날짜</span>
					</p>
				</div>
			</div> --%>
			<!-- 설치일자 -->
			<div class="field">
				<label><bean:message key="LABEL.planCalDate"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrCalDetailDTO.planCalDate" tabindex="20" />
					<p class="open_calendar">
						<span>날짜</span>
					</p>
				</div>
			</div>
			<!-- 내용 -->
			<div class="field">
				<label><bean:message key="LABEL.contents"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrCalDetailDTO.contents" tabindex="30"/>
				</div>
			</div>
			<!-- 교정업체명 -->
			<div class="field">
				<label><bean:message key="LABEL.caliEnterprise"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrCalDetailDTO.caliEnterprise" tabindex="40"/>
				</div>
			</div>
			<!-- 합격여부 -->
			<div class="field">
				<label><bean:message key="LABEL.isPass"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrCalDetailDTO.isPass" tabindex="40"/>
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maEqToolMstrCalDetailDTO.remark" styleClass="ta150" tabindex="50"/>
				</div>
			</div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html>