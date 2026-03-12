<%--===========================================================================
직무교육훈련실기 상세
author  hyosung
version $Id: eduTrevalJobPracDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.treval.job.action.EduTrevalJobPracDetailAction" %>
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
<!-- 초기교육과정 -->
<title><bean:message key="LABEL.stepNum"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

//자동완성변수

function loadPage() 
{
	if(ckCreate(currentPageId))
    {
    	goInput();
    }
    setForUpdate();
    setTitle("eduTrevalJobPracDetailDTO.eduPracticalListDesc");
}
 
function goInput()
{
   sequenceNextVal('SQAEDUPRACTICALLIST_ID');
   eduTrevalJobPracDetailForm.elements['eduTrevalJobPracDetailDTO.eduPracticalId'].value = eduTrevalJobPracDetailForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value;
}

function setSequenceVal(sequenceVal)
{
	eduTrevalJobPracDetailForm.elements['eduTrevalJobPracDetailDTO.eduPracticalListId'].value = sequenceVal;
    eduTrevalJobPracDetailForm.elements['eduTrevalJobPracCommonDTO.eduPracticalListId'].value = sequenceVal;
}

function goTabPage(pageId) 
{
	var form = document.eduTrevalJobPracDetailForm;
    goCommonTabPage(form, '' , pageId);
}

function goSave()
{
    if(checkValidation()) return;
    var struts=eduTrevalJobPracDetailForm.strutsAction.value;
    
    if(ckCreate(currentPageId))eduTrevalJobPracDetailForm.strutsAction.value = "<%=EduTrevalJobPracDetailAction.EDU_DETAIL_INPUT%>";
    else eduTrevalJobPracDetailForm.strutsAction.value = '<%=EduTrevalJobPracDetailAction.EDU_DETAIL_UPDATE%>';
  
    var actionUrl = contextPath + "/eduTrevalJobPracDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduTrevalJobPracDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
    if (!checkHttpXml(ajaxXmlDoc)) return;
    
    if (parent.findGridRow) parent.findGridRow(eduTrevalJobPracDetailForm.elements['eduTrevalJobPracCommonDTO.eduPracticalListId'].value);
    getTopPage().afterSaveAll(currentPageId);

    setTitle("eduTrevalJobPracDetailDTO.eduPracticalListDesc");
}

//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduTrevalJobPracDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduTrevalJobCommonDTO.eduPracticalId"/>
<html:hidden property="eduTrevalJobPracCommonDTO.eduPracticalId"/>
<html:hidden property="eduTrevalJobPracCommonDTO.eduPracticalListId"/>
<html:hidden property="eduTrevalJobPracDetailDTO.eduPracticalId"/>
<html:hidden property="eduTrevalJobPracDetailDTO.eduPracticalListId"/>
<div class="article_box" id="detailBox">
        <div class="form_box">
            <!--평가항목 -->
           <div class="field_long">
             <label><bean:message key="LABEL.trevalList"/></label>
                <div class="input_box">
                  <html:text property="eduTrevalJobPracDetailDTO.eduPracticalListDesc" tabindex="110" />
                </div>
          </div>
           
           <!--배점 -->
           <div class="field">
             <label><bean:message key="LABEL.points"/></label>
                <div class="input_box">
                  <html:text property="eduTrevalJobPracDetailDTO.listPoints" tabindex="120" />
                </div>
          </div>
           <!--평가점수 -->
           <div class="field">
             <label><bean:message key="LABEL.assScore"/></label>
                <div class="input_box">
                  <html:text property="eduTrevalJobPracDetailDTO.listScore" tabindex="130" />
                </div>
          </div>
          
           <!-- 비고 -->
           <div class="field_long">
             <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                  <html:textarea property="eduTrevalJobPracDetailDTO.remark" tabindex="200" styleClass="ta50" />
                </div>
          </div>
         
       

        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->

</html:form> 
</body>
</html>

