<%--===========================================================================
개인별근무표일정 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.work.action.EduUserWorkDailyDetailAction" %>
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
<title><bean:message key="LABEL.course"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<script language="javascript">
<!--//

//자동완성변수

function loadPage() 
{
	if(ckCreate(currentPageId))
    {
    }
    else
    {
    	goUpdate();
    }
    setForUpdate();
    setTitle("eduUserWorkDailyDetailDTO.workDate");
    
    //근무시간종류
    acSysDesc("eduUserWorkDailyDetailDTO.workTypeDesc","eduUserWorkDetailDTO.workType","WORK_TIME_TYPE");
}
 
function goUpdate()
{   
}

function goTabPage(pageId) 
{
    var form = document.eduUserWorkDailyDetailForm;
    goCommonTabPage(form, '' , pageId);
}

function goSave()
{
    if(checkValidation()) return;
    var struts=eduUserWorkDailyDetailForm.strutsAction.value;
    
    eduUserWorkDailyDetailForm.strutsAction.value = '<%=EduUserWorkDailyDetailAction.EDU_DETAIL_UPDATE%>';
  
    var actionUrl = contextPath + "/eduUserWorkDailyDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduUserWorkDailyDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
    if (!checkHttpXml(ajaxXmlDoc)) return;
    
    if (parent.findGridRow) parent.findGridRow(eduUserWorkDailyDetailForm.elements['eduUserWorkCommonDTO.workTableId'].value, eduUserWorkDailyDetailForm.elements['eduUserWorkDailyDetailDTO.empId'].value, eduUserWorkDailyDetailForm.elements['eduUserWorkDailyDetailDTO.workDate'].value);
    getTopPage().afterSaveAll(currentPageId);

    setTitle("eduUserWorkDailyDetailDTO.workDate");
}

//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduUserWorkDailyDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduUserWorkCommonDTO.workTableId"/>
<html:hidden property="eduUserWorkCommonDTO.empId"/>
<html:hidden property="eduUserWorkCommonDTO.workDate"/>
<html:hidden property="eduUserWorkCommonDTO.assignType"/>
<html:hidden property="eduUserWorkDailyDetailDTO.workTableId"/>
<html:hidden property="eduUserWorkDailyDetailDTO.empId"/>
<html:hidden property="eduUserWorkDailyDetailDTO.workType"/>
	<div class="article_box" id="detailBox">
    	<div class="form_box">
        	<!-- 근무일 -->
        	<div class="field">
            	<label><bean:message key="LABEL.workStartEndDate"/></label>
                <div class="input_read">
                	<html:text property="eduUserWorkDailyDetailDTO.workDate" tabindex="5" readonly="true"/>
                </div>
          	</div>
        	<!-- 근무시간종류 -->
           	<div class="field" id="workTypeDiv">
            	<label><bean:message key="LABEL.workTypeDesc"/></label>
                <div class="input_box">
                	<html:text property="eduUserWorkDailyDetailDTO.workTypeDesc" tabindex="10"/>
                  	<p class="open_spop"><a><span>조회</span></a></p>
                </div>
          	</div>
			<!-- 근무시간 -->
           	<div class="field" id="workTimeDesc">
               	<label><bean:message key="LABEL.eduWorkTime"/></label>
                <div class="input_box">
                   	<html:text property="eduUserWorkDailyDetailDTO.workTime" tabindex="15" styleClass="num"/>
                </div> 
            </div>
			<div class="field_blank">
			</div>
			<div class="field_blank">
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
