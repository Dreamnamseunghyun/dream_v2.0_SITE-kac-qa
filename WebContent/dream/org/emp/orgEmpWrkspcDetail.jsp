<%--===========================================================================
사원별전문분야  상세
author  kim21017
version $Id: orgEmpWrkspcDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ page import="common.bean.User"%>
<%@page import="dream.org.emp.action.OrgEmpWrkspcDetailAction"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!--전문분야 -->
<title><bean:message key="LABEL.wrkspcType"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var certNoAc;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("orgEmpWrkspcDetailDTO.wrkspcTypeDesc");
	setForUpdate();

    //기술등급
   acSysDesc("orgEmpWrkspcDetailDTO.wrkspcGradeDesc","orgEmpWrkspcDetailDTO.wrkspcGrade","WRKSPC_GRADE", true);


}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAEMPWRKSPC_ID');
	
}

function setSequenceVal(sequenceVal)
{
	orgEmpWrkspcDetailForm.elements['orgEmpWrkspcDetailDTO.empWrkspcId'].value = sequenceVal;
}

function goSave(){
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
    orgEmpWrkspcDetailForm.strutsAction.value = '<%= OrgEmpWrkspcDetailAction.WRKSPC_DETAIL_UPDATE %>';
	var actionUrl = contextPath + "/orgEmpWrkspcDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(orgEmpWrkspcDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(orgEmpWrkspcDetailForm.elements['orgEmpWrkspcDetailDTO.empWrkspcId'].value);

    getTopPage().afterSaveAll(currentPageId);
    setTitle("orgEmpWrkspcDetailDTO.wrkspcTypeDesc");
}
function goOpen(pageId)
{
	goTabPage(pageId);
}
function goTabPage(pageId)
{
	var form = document.orgEmpWrkspcDetailForm;
    goCommonTabPage(form, '' , pageId);
}

//-->
</script>

</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/orgEmpWrkspcDetail.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maEmpCommonDTO.empId"/>
<html:hidden property="orgEmpWrkspcListDTO.empWrkspcId"/>
<html:hidden property="orgEmpWrkspcDetailDTO.empWrkspcId"/>
<html:hidden property="orgEmpWrkspcDetailDTO.wrkspcType"/>
<html:hidden property="orgEmpWrkspcDetailDTO.wrkspcGrade"/>
    <!-- searchbox 박스 Line -->
	<div class="article_box">
			<div class="form_box">
				<!-- 전문분야 -->
				<div class="field">
					<label><bean:message key="LABEL.wrkspcType"/></label>
					<div class="input_read">
						<html:text property="orgEmpWrkspcDetailDTO.wrkspcTypeDesc" tabindex="10" readonly="true"/>
						
					</div>
				</div>
				<!-- 경력 -->
			    <div class="field">
			   	    <label><bean:message key="LABEL.careerNum"/></label>
			   	    <div class="input_read">
			   	    	<html:text property="orgEmpWrkspcDetailDTO.careerNum" tabindex="20" readonly="true"/>
			   	    </div>
			    </div>
			    <!-- 기술등급 -->
			    <div class="field">
			    	<label><bean:message key="LABEL.facilGrade"/></label>
			    	<div class="input_box">
			    		<html:text property="orgEmpWrkspcDetailDTO.wrkspcGradeDesc"  tabindex="30" />
			    		<p class="open_spop"> <a><span>조회</span></a></p>
			    	</div>
			    </div>
			</div>
	</div><!--article_box end-->
</html:form> 
</body>
</html>