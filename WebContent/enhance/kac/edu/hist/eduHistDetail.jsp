<%--===========================================================================
교육훈련기록 - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.hist.action.EduHistDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html>
<head>
<!-- 교육훈련기록 -->
<title><bean:message key='MENU.EDUHIST' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">// 저장 시 수행되는 action
<!-- //

function loadPage() 
{
    if(ckCreate(currentPageId)) goInput();
    else 
    {
    }
    setTitle("eduHistDetailDTO.empName");
    
    setForUpdate();
}

/**
 * 입력
 */
function goInput()
{
}

/**
 * 수정
 */
function goUpdate()
{
}

 function goTabPage(pageId)
 {
 	var form = document.eduHistDetailForm;
 	
 	if(pageId == "maDocLibList" || pageId == "eduHistDocLibList")
	{
 		eduHistDetailForm.elements['maDocLibCommonDTO.objectId'].value = eduHistDetailForm.elements['eduHistCommonDTO.empId'].value;
 		eduHistDetailForm.elements['maDocLibCommonDTO.objectType'].value = "EDUHIST";  //=docDesc
 		eduHistDetailForm.elements['maDocLibCommonDTO.description'].value = eduHistDetailForm.elements['eduHistDetailDTO.empName'].value;
		goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
	}
 	else
 	{
 		goCommonTabPage(form, '' , pageId);	
 	}
 }
 
 function afterEduUsrwork()
 {
	 getParentIframe("eduHistUsrplanList").goSearch();
	 getParentIframe("eduHistUsrcertList").goSearch();
 }
 

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/eduHistDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="eduHistCommonDTO.compNo" />
	<html:hidden property="eduHistCommonDTO.empId" />
	<html:hidden property="eduHistDetailDTO.empId" />
	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.description" />
    <div class="article_box">
        <div class="form_box">
        	<!-- 성명  -->
            <div class="field">
				<label><bean:message key="LABEL.name"/></label>
				<div class="input_read">
					<html:text property="eduHistDetailDTO.empName"  tabindex="10" readonly="true"/>
				</div>
			</div>
			<!-- 부서 -->
			<div class="field">
				<label><bean:message key="LABEL.dept"/></label>
				<div class="input_read">
		            <html:text property="eduHistDetailDTO.deptDesc" tabindex="20" readonly="true"/>
				</div>
			</div>
			<!-- 직급 -->
            <div class="field">
				<label><bean:message key="LABEL.grade"/></label>
				<div class="input_read">
					<html:text property="eduHistDetailDTO.empPosiDesc"  tabindex="30" readonly="true"/>
				</div>
			</div>
			<!-- 직위 -->
			<div class="field">
				<label><bean:message key="LABEL.empGrade"/></label>
				<div class="input_read">
		            <html:text property="eduHistDetailDTO.empGradeDesc" tabindex="40" readonly="true"/>
				</div>
			</div>
			<!-- 임용일자 -->
			<div class="field">
				<label><bean:message key="LABEL.hireDate"/></label>
				<div class="input_read">
					<html:text property="eduHistDetailDTO.hireDate" tabindex="80" readonly="true"/>
				</div>
			</div>
			<!-- 재직여부 -->
			<div class="field">
				<label><bean:message key="LABEL.isJoin1"/></label>
				<div class="input_read">
		            <html:text property="eduHistDetailDTO.isJoin" tabindex="50" readonly="true"/>
				</div>
			</div>
    </div> <!-- End of Form_box -->
</div> <!-- End of Article_box -->
</html:form>             
</body>
</html:html>
