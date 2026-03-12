<%--===========================================================================
교육훈련과정 상세
author  hyosung
version $Id: eduTrainRecordDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.trainrecord.action.EduTrainRecordDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%
    User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<title><bean:message key="LABEL.trainDesc"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<script language="javascript">
<!--//

function loadPage() 
{
    setForUpdate();
    setTitle("eduTrainRecordDetailDTO.empName");
}

function goTabPage(pageId) 
{
    var form = document.eduTrainRecordDetailForm;
    goCommonTabPage(form, '' , pageId);
}

//-->

function goBdreport()
{
	
	var empId=eduTrainRecordDetailForm.elements['eduTrainRecordCommonDTO.empId'].value;	
	openUbiReport("eduTrainRecord", "compNo="+loginUser.compNo+"&empId="+empId);
}



function goWopdf()
{
	var url = contextPath + "/eduTrainRecordDetail.do";
	var param = "&strutsAction=" + '<%=EduTrainRecordDetailAction.EDU_DETAIL_PHOTO%>' 
	+  "&" + FormQueryString(eduTrainRecordDetailForm);
	
	XMLHttpPostVal(url, param, 'afterWopdf');
}

var isValid;
function afterWopdf(ajaxXmlDoc){
	isValid = '0';
	isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
	if(isValid != '0'){
		var imgFilePath=isValid[0];
		var empId=eduTrainRecordDetailForm.elements['eduTrainRecordCommonDTO.empId'].value;	
		openUbiReport("eduTrainHistoryReport", "compNo="+loginUser.compNo+"&empId="+empId+"&imgFilePath="+imgFilePath);
	}
}

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduTrainRecordDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduTrainRecordCommonDTO.empId"/>
<html:hidden property="eduTrainRecordDetailDTO.empId"/>
<div class="article_box" id="detailBox">
	<div class="form_box">
       	<!-- 성명 -->
        <div class="field" id="empIdDiv">
         	<label><bean:message key="LABEL.name"/></label>
            <div class="input_read">
            	<html:text property="eduTrainRecordDetailDTO.empName" tabindex="5" readonly="true" />
            </div>
       	</div>
        <!--부서 -->
        <div class="field">
        	<label><bean:message key="LABEL.dept"/></label>
            <div class="input_read">
            	<html:text property="eduTrainRecordDetailDTO.deptDesc" tabindex="10" readonly="true" />
            </div>
       	</div>
        <!-- 직급 -->
        <div class="field">
        	<label><bean:message key="LABEL.grade"/></label>
            <div class="input_read">
            	<html:text property="eduTrainRecordDetailDTO.grade" tabindex="10" readonly="true" />
            </div>
       	</div>
        <!-- 직위 -->
        <div class="field">
        	<label><bean:message key="LABEL.position"/></label>
            <div class="input_read">
            	<html:text property="eduTrainRecordDetailDTO.position" tabindex="10" readonly="true" />
            </div>
       	</div>
        <!-- 임용일자 -->
        <div class="field">
        	<label><bean:message key="LABEL.hireDate"/></label>
            <div class="input_read">
            	<html:text property="eduTrainRecordDetailDTO.hireDate" tabindex="10" readonly="true" />
            </div>
       	</div>
    </div> <!-- End of Form_box -->
</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
