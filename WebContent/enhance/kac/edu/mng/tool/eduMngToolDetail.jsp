<%--===========================================================================
author  hyosung
version $Id: eduMngToolDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.tool.action.EduMngToolDetailAction" %>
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
<title><bean:message key="LABEL.EDUMNGTOOL"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

//자동완성변수
var nameAc;
var eqCtgAc;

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
    setTitle("eduMngToolDetailDTO.toolDesc");
    
    acSysDesc("eduMngToolDetailDTO.toolTypeDesc","eduMngToolDetailDTO.tToolType","EDU_TOOL");
}

function goInput()
{
    sequenceNextVal('SQAEDUTOOL_ID');
}

function goUpdate()
{
}

function setSequenceVal(sequenceVal)
{
	eduMngToolDetailForm.elements['eduMngToolDetailDTO.eduToolId'].value = sequenceVal;
	eduMngToolDetailForm.elements['eduMngToolCommonDTO.eduToolId'].value = sequenceVal;
}

function goTabPage(pageId) 
{
    var form = document.eduMngToolDetailForm;
    goCommonTabPage(form, '' , pageId);
}

function goSave()
{
    //================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;
    
    //strutsAction 셋팅.
    if(ckCreate(currentPageId)) eduMngToolDetailForm.strutsAction.value = "<%=EduMngToolDetailAction.EDU_DETAIL_INPUT%>";
    else eduMngToolDetailForm.strutsAction.value = '<%=EduMngToolDetailAction.EDU_DETAIL_UPDATE%>';
    
    var actionUrl = contextPath + "/eduMngToolDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduMngToolDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     eduMngToolDetailForm.elements['eduMngToolCommonDTO.eduToolId'].value = eduMngToolDetailForm.elements['eduMngToolDetailDTO.eduToolId'].value;

     if (parent.findGridRow)parent.findGridRow(eduMngToolDetailForm.elements['eduMngToolDetailDTO.eduToolId'].value);
     
     setTitle("eduMngToolDetailDTO.toolDesc");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
}

function goTabPage(pageId)
{
 	var form = document.eduMngToolDetailForm;
	goCommonTabPage(form, '' , pageId);	
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduMngToolDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngToolCommonDTO.eduToolId"/>
<html:hidden property="eduMngToolDetailDTO.toolType"/>
<html:hidden property="eduMngToolDetailDTO.eduToolId"/>
<div class="article_box" id="detailBox">
	<div class="form_box">
		<div class="field">
        	<label><bean:message key="LABEL.eduToolDesc"/></label>
            <div class="input_box">
            	<html:text property="eduMngToolDetailDTO.toolDesc" tabindex="1"/>
            </div>
		</div>
        <div class="field">
        	<label><bean:message key="LABEL.separation"/></label>
            <div class="input_box">
              	<html:text property="eduMngToolDetailDTO.toolTypeDesc" tabindex="5"/>
            	<p class="open_spop"><a><span>조회</span> </a>
            </div>
      	</div>
        <div class="field_long">
        	<label><bean:message key="LABEL.targetAirport"/></label>
            <div class="input_box">
          		<html:textarea property="eduMngToolDetailDTO.airport" tabindex="15" styleClass="ta50" />
			</div>
		</div>
        <!-- 비고 -->
        <div class="field_long">
        	<label><bean:message key="LABEL.remark"/></label>
            <div class="input_box">
          		<html:textarea property="eduMngToolDetailDTO.remark" tabindex="20" styleClass="ta50" />
			</div>
		</div>
    </div> <!-- End of Form_box -->
</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
