<%--===========================================================================
author  hyosung
version $Id: eduMngEqTypeDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.eqtype.action.EduMngEqTypeDetailAction" %>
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
<!-- 교육훈련과정 -->
<title><bean:message key="MENU.EDUMNGEQTYPE"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId))
	{
		goInput();
	}
	else
	{
		goUpdate();
	}
	
    setForUpdate();
    setTitle("eduMngEqTypeDetailDTO.eduEqTypeDesc");
    
    acSysDesc("eduMngEqTypeDetailDTO.isUse","eduMngEqTypeDetailDTO.isUse","IS_USE",true);
}

function goInput()
{
    sequenceNextVal('SQAEDUEQTYPE_ID');
}

function goUpdate()
{
	$('#eqTypeNoLabel').removeClass("check");
	$('#eqTypeNoDiv').removeClass().addClass('input_read').find('input,textarea').attr("readonly",true).datepicker("option", "disabled", true );
	//$("[name='eduMngEqTypeDetailDTO.eduEqTypeNo']").attr("readonly", true);
}

function setSequenceVal(sequenceVal)
{
	eduMngEqTypeDetailForm.elements['eduMngEqTypeDetailDTO.eduEqTypeId'].value = sequenceVal;
	eduMngEqTypeDetailForm.elements['eduMngEqTypeCommonDTO.eduEqTypeId'].value = sequenceVal;
}

function goTabPage(pageId) 
{
    var form = document.eduMngEqTypeDetailForm;
    goCommonTabPage(form, '' , pageId);
}

function goSave()
{
    //================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;
    
    //strutsAction 셋팅.
    if(ckCreate(currentPageId)) eduMngEqTypeDetailForm.strutsAction.value = "<%=EduMngEqTypeDetailAction.EDU_DETAIL_INPUT%>";
    else eduMngEqTypeDetailForm.strutsAction.value = '<%=EduMngEqTypeDetailAction.EDU_DETAIL_UPDATE%>';
    
    var actionUrl = contextPath + "/eduMngEqTypeDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduMngEqTypeDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     eduMngEqTypeDetailForm.elements['eduMngEqTypeCommonDTO.eduEqTypeId'].value = eduMngEqTypeDetailForm.elements['eduMngEqTypeDetailDTO.eduEqTypeId'].value;

     if (parent.findGridRow)parent.findGridRow(eduMngEqTypeDetailForm.elements['eduMngEqTypeDetailDTO.eduEqTypeId'].value);
     
     setTitle("eduMngEqTypeDetailDTO.eduEqTypeDesc");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
}

function goTabPage(pageId)
{
 	var form = document.eduMngEqTypeDetailForm;
	goCommonTabPage(form, '' , pageId);	
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduMngEqTypeDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngEqTypeCommonDTO.eduEqTypeId"/>
<html:hidden property="eduMngEqTypeDetailDTO.eduEqTypeId"/>
<div class="article_box" id="detailBox">
	<div class="form_box">
		<div class="field">
        	<label id="eqTypeNoLabel" class="check"><bean:message key="LABEL.eduEqTypeNo"/></label>
            <div id="eqTypeNoDiv" class="input_box">
            	<html:text property="eduMngEqTypeDetailDTO.eduEqTypeNo" tabindex="1"/>
            </div>
		</div>
        <div class="field">
        	<label class="check"><bean:message key="LABEL.eduEqTypeDesc"/></label>
            <div class="input_box">
              	<html:text property="eduMngEqTypeDetailDTO.eduEqTypeDesc" tabindex="5"/>
            </div>
      	</div>
        <div class="field">
         	<label class="check"><bean:message key="LABEL.isUse"/></label>
            <div class="input_box">
            	<html:text property="eduMngEqTypeDetailDTO.isUse" tabindex="10"/>
               	<p class="open_spop"><a><span>조회</span></a></p>
            </div>
       	</div>
        <div class="field">
        	<label class="check"><bean:message key="LABEL.tchPrintDesc"/></label>
            <div class="input_box">
              	<html:text property="eduMngEqTypeDetailDTO.printDesc" tabindex="15"/>
            </div>
      	</div>
        <!-- 비고 -->
        <div class="field_long">
        	<label><bean:message key="LABEL.remark"/></label>
            <div class="input_box">
          		<html:textarea property="eduMngEqTypeDetailDTO.remark" tabindex="20" styleClass="ta50" />
			</div>
		</div>
    </div> <!-- End of Form_box -->
</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
