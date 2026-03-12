<%--===========================================================================
교육훈련기록부 업무이력 상세
author  hyosung
version $Id: eduTrainRecordWorkDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.trainrecord.action.EduTrainRecordWorkDetailAction" %>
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
    setTitle("eduTrainRecordWorkDetailDTO.workHistDesc");
}
 
function goTabPage(pageId) 
{
    var form = document.eduTrainRecordWorkDetailForm;
    goCommonTabPage(form, '' , pageId);
}

//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduTrainRecordWorkDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduTrainRecordCommonDTO.empId"/>
<html:hidden property="eduTrainRecordWorkCommonDTO.workTableId"/>
<html:hidden property="eduTrainRecordWorkCommonDTO.empId"/>
<html:hidden property="eduTrainRecordWorkDetailDTO.workTableId"/>
<div class="article_box" id="detailBox">
	<div class="form_box">
		<!--업무이력 -->
		<div class="field_long">
			<label><bean:message key="LABEL.wrkHist"/></label>
			<div class="input_read">
				<html:text property="eduTrainRecordWorkDetailDTO.workHistDesc" tabindex="10" readonly="true"/>
			</div>
		</div>
		<!--시작일 -->
		<div class="field">
        	<label><bean:message key="LABEL.startDate"/></label>
            <div class="input_read">
            	<html:text property="eduTrainRecordWorkDetailDTO.workStartDate" tabindex="15" readonly="true"/>
            </div>
		</div>
		<!--종료일 -->
		<div class="field">
        	<label><bean:message key="LABEL.endDate"/></label>
            <div class="input_read">
            	<html:text property="eduTrainRecordWorkDetailDTO.workEndDate" tabindex="15" readonly="true"/>
            </div>
		</div>
	    <!-- 비고 -->
    	<div class="field_long">
        	<label><bean:message key="LABEL.remark"/></label>
        	<div class="input_read">
            	<html:textarea property="eduTrainRecordWorkDetailDTO.remark" tabindex="20" styleClass="ta50" readonly="true" />
            </div>
      	</div>    
    </div> <!-- End of Form_box -->
</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
