<%--===========================================================================
교육훈련기록부 상세
author  hyosung
version $Id: eduTrainRecordCertDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.trainrecord.action.EduTrainRecordCertDetailAction" %>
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
<!-- 교육훈련기록부 -->
<title><bean:message key="LABEL.name"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

function loadPage() 
{
    setForUpdate();
    setTitle("eduTrainRecordCertDetailDTO.eduUsrCertDesc");
}
 
function goTabPage(pageId) 
{
    var form = document.eduTrainRecordCertDetailForm;
    goCommonTabPage(form, '' , pageId);
}

//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduTrainRecordCertDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduTrainRecordCommonDTO.empId"/>
<html:hidden property="eduTrainRecordCertCommonDTO.eduUsrCertId"/>
<html:hidden property="eduTrainRecordCertCommonDTO.empId"/>
<html:hidden property="eduTrainRecordCertDetailDTO.eduUsrCertId"/>
<div class="article_box" id="detailBox">
	<div class="form_box">
		<!--자격증명 -->
		<div class="field">
			<label><bean:message key="LABEL.certifiDesc"/></label>
			<div class="input_read">
				<html:text property="eduTrainRecordCertDetailDTO.eduUsrCertDesc" tabindex="10" readonly="true"/>
			</div>
		</div>
		<!--발급기관 -->
		<div class="field">
        	<label><bean:message key="LABEL.issueOrg"/></label>
            <div class="input_read">
            	<html:text property="eduTrainRecordCertDetailDTO.issueAuth" tabindex="15" readonly="true"/>
            </div>
		</div>
		<!--자격증구분 -->
		<div class="field">
        	<label><bean:message key="LABEL.acqDate"/></label>
            <div class="input_read">
            	<html:text property="eduTrainRecordCertDetailDTO.eduUsrCertTypeDesc" tabindex="20" readonly="true"/>
            </div>
		</div>
		<!--자격증상태 -->
		<div class="field">
        	<label><bean:message key="LABEL.empCertStatus"/></label>
            <div class="input_read">
            	<html:text property="eduTrainRecordCertDetailDTO.eduUsrCertStatusDesc" tabindex="25" readonly="true"/>
            </div>
		</div>
		<!--취득일자 -->
		<div class="field">
        	<label><bean:message key="LABEL.acqDate"/></label>
            <div class="input_read">
            	<html:text property="eduTrainRecordCertDetailDTO.issueDate" tabindex="30" readonly="true"/>
            </div>
		</div>
		<!--만료일자 -->
		<div class="field">
        	<label><bean:message key="LABEL.expDate"/></label>
            <div class="input_read">
            	<html:text property="eduTrainRecordCertDetailDTO.expDate" tabindex="35" readonly="true"/>
            </div>
		</div>
	    <!-- 비고 -->
    	<div class="field_long">
        	<label><bean:message key="LABEL.remark"/></label>
        	<div class="input_read">
            	<html:textarea property="eduTrainRecordCertDetailDTO.remark" tabindex="40" styleClass="ta50" readonly="true" />
            </div>
      	</div>    
    </div> <!-- End of Form_box -->
</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
