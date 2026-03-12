<%--===========================================================================
교육훈련기록부 상세
author  hyosung
version $Id: eduTrainRecordCrsDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.trainrecord.action.EduTrainRecordCrsDetailAction" %>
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
    setTitle("eduTrainRecordCrsDetailDTO.eduUserPlanDesc");
}
 
function goTabPage(pageId) 
{
    var form = document.eduTrainRecordCrsDetailForm;
    goCommonTabPage(form, '' , pageId);
}

//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduTrainRecordCrsDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduTrainRecordCommonDTO.empId"/>
<html:hidden property="eduTrainRecordCrsCommonDTO.eduUserPlanId"/>
<html:hidden property="eduTrainRecordCrsCommonDTO.empId"/>
<html:hidden property="eduTrainRecordCrsDetailDTO.eduCrslstId"/>
<html:hidden property="eduTrainRecordCrsDetailDTO.eduUserPlanId"/>
<html:hidden property="eduTrainRecordCrsDetailDTO.eduCrslstDesc"/>
<div class="article_box" id="detailBox">
	<div class="form_box">
		<!--교육과정 -->
		<div class="field">
			<label><bean:message key="LABEL.trainDesc"/></label>
			<div class="input_read">
				<html:text property="eduTrainRecordCrsDetailDTO.eduUserPlanDesc" tabindex="10" readonly="true"/>
			</div>
		</div>
		<!--교육종류 -->
		<div class="field">
        	<label><bean:message key="LABEL.eduType"/></label>
            <div class="input_read">
            	<html:text property="eduTrainRecordCrsDetailDTO.eduCrslstTypeDesc" tabindex="15" readonly="true"/>
            </div>
		</div>
		<!--교육기관 -->
		<div class="field">
        	<label><bean:message key="LABEL.trainAgency"/></label>
            <div class="input_read">
            	<html:text property="eduTrainRecordCrsDetailDTO.eduInst" tabindex="15" readonly="true"/>
            </div>
		</div>
		<!-- 입교일자 -->
        <div class="field">
           	<label><bean:message key="LABEL.eduEnterDate"/></label>
			<div class="input_read">
				<html:text property="eduTrainRecordCrsDetailDTO.resultStartDate" tabindex="20" readonly="true"/>
			</div>
        </div>
		<!-- 수료일자 -->
        <div class="field">
           	<label><bean:message key="LABEL.eduCompDate"/></label>
			<div class="input_read">
				<html:text property="eduTrainRecordCrsDetailDTO.resultEndDate" tabindex="25" readonly="true"/>
            </div> 
        </div>
    </div> <!-- End of Form_box -->
</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
