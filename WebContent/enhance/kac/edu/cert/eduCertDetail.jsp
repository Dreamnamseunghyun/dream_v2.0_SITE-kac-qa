<%--===========================================================================
자격증마스터 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.cert.action.EduCertDetailAction" %>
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
<title><bean:message key="LABEL.certifiDesc"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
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
    setTitle("eduCertDetailDTO.eduCertDesc");
}
 
function goInput()
{
	sequenceNextVal('SQAEDUCERT_ID');
}

function setSequenceVal(sequenceVal)
{
    eduCertDetailForm.elements['eduCertDetailDTO.eduCertId'].value = sequenceVal;
    eduCertDetailForm.elements['eduCertCommonDTO.eduCertId'].value = sequenceVal;
}

function goTabPage(pageId) 
{
    var form = document.eduCertDetailForm;
    goCommonTabPage(form, '' , pageId);
}

function goSave()
{
    if(checkValidation()) return;
    var struts=eduCertDetailForm.strutsAction.value;
    
    if(ckCreate(currentPageId))eduCertDetailForm.strutsAction.value = "<%=EduCertDetailAction.EDU_DETAIL_INPUT%>";
    else eduCertDetailForm.strutsAction.value = '<%=EduCertDetailAction.EDU_DETAIL_UPDATE%>';
  
    var actionUrl = contextPath + "/eduCertDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduCertDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
    if (!checkHttpXml(ajaxXmlDoc)) return;
    
    if (parent.findGridRow) parent.findGridRow(eduCertDetailForm.elements['eduCertDetailDTO.eduCertId'].value);
    getTopPage().afterSaveAll(currentPageId);

  
    setTitle("eduCertDetailDTO.eduCertDesc");
}

function makePrintDesc()
{
	var certEqDesc = eduCertDetailForm.elements['eduCertDetailDTO.certEqDesc'].value;
	var eduCertDesc = eduCertDetailForm.elements['eduCertDetailDTO.eduCertDesc'].value;
	
	if(certEqDesc != "" && certEqDesc != "undefined"
			&& eduCertDesc != "" && eduCertDesc != "undefined")
	{
		eduCertDetailForm.elements['eduCertDetailDTO.printDesc'].value = certEqDesc + " " + eduCertDesc;
	}
}

//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduCertDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduCertCommonDTO.eduCertId"/>
<html:hidden property="eduCertDetailDTO.eduCertId"/>
<html:hidden property="eduCertDetailDTO.certEqParent"/>
	<div class="article_box" id="detailBox">
    	<div class="form_box">
        	<!-- 자격증번호 -->
           	<div class="field">
            	<label><bean:message key="LABEL.cert_no"/></label>
                <div class="input_box">
                	<html:text property="eduCertDetailDTO.eduCertNo" tabindex="5"/>
                </div>
          	</div>
        	<!-- 자격증명 -->
           	<div class="field">
            	<label><bean:message key="LABEL.certifiDesc"/></label>
                <div class="input_box">
                	<html:text property="eduCertDetailDTO.eduCertDesc" tabindex="10" onchange="makePrintDesc();"/>
                </div>
          	</div>
      		<!--  발급기관 -->
      		<div class="field">
          		<label><bean:message key="LABEL.issueOrg"/></label>
          		<div class="input_box">
              		<html:text property="eduCertDetailDTO.issueAuth" tabindex="15"/>
          		</div>
      		</div>
      		<div class="field_blank">
      		</div>
      		<!--  상위시설명칭
      		<div class="field">
          		<label><bean:message key="LABEL.certEqParent"/></label>
          		<div class="input_box">
              		<html:text property="eduCertDetailDTO.certEqParent" tabindex="18"/>
          		</div>
      		</div>
      		 -->
      		<!--  시설코드 -->
      		<div class="field">
          		<label><bean:message key="LABEL.certEqNum"/></label>
          		<div class="input_box">
              		<html:text property="eduCertDetailDTO.certEqNum" tabindex="19"/>
          		</div>
      		</div>
      		<!--  시설명칭 -->
      		<div class="field">
          		<label><bean:message key="LABEL.certEqDesc"/></label>
          		<div class="input_box">
              		<html:text property="eduCertDetailDTO.certEqDesc" tabindex="20" onchange="makePrintDesc();"/>
          		</div>
      		</div>
      		<!--  유효기간 -->
      		<div class="field">
          		<label><bean:message key="LABEL.validityYear"/></label>
          		<div class="input_box">
              		<html:text property="eduCertDetailDTO.validityYear" tabindex="25" styleClass="num"/>
          		</div>
      		</div>
      		<!--  근무유효시간 -->
      		<div class="field">
          		<label><bean:message key="LABEL.validityTime"/></label>
          		<div class="input_box">
              		<html:text property="eduCertDetailDTO.validityTime" tabindex="30" styleClass="num"/>
          		</div>
      		</div>
      		<!--  자격증 출력명칭 -->
      		<div class="field">
          		<label><bean:message key="LABEL.printDesc"/></label>
          		<div class="input_box">
              		<html:text property="eduCertDetailDTO.printDesc" tabindex="35"/>
          		</div>
      		</div>
			<div class="field_blank">
			</div>
			<!-- 비고 -->
           	<div class="field_long">
               	<label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                   	<html:textarea property="eduCertDetailDTO.remark" tabindex="40" styleClass="ta50" />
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
