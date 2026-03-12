<%--===========================================================================
언어 - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.mgr.lang.action.MaResDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html>
<head>
<!-- 표시명 -->
<title><bean:message key='LABEL.keyName' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">// 저장 시 수행되는 action
<!-- //

function loadPage() 
{
	goUpdate();
    setTitle("maResDetailDTO.keyNo", "maResDetailDTO.keyName");
    setForUpdate();
}

/**
 * 수정
 */
function goUpdate()
{
}

/**
 * 저장
 */ 
function goSave()
{
    //================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;
    
    //strutsAction 셋팅.
    maResDetailForm.strutsAction.value = '<%=MaResDetailAction.RES_DETAIL_UPDATE%>';
    
    var actionUrl = contextPath + "/maResDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(maResDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     maResDetailForm.elements['maResCommonDTO.keyTypeNo'].value = maResDetailForm.elements['maResDetailDTO.keyTypeNo'].value;
     maResDetailForm.elements['maResCommonDTO.langId'].value = maResDetailForm.elements['maResDetailDTO.langId'].value;

     if (parent.findGridRow)parent.findGridRow(maResDetailForm.elements['maResCommonDTO.keyTypeNo'].value);
     
     setTitle("maResDetailDTO.keyNo", "maResDetailDTO.keyName");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
 }
 

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maResDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maResCommonDTO.keyTypeNo" />
	<html:hidden property="maResCommonDTO.langId" />
	<html:hidden property="maResDetailDTO.keyTypeNo" />
	<html:hidden property="maResDetailDTO.langId" />
	<html:hidden property="maResDetailDTO.keyTypeId" />
	<html:hidden property="maResDetailDTO.keyNo" />
    <div class="article_box">
        <div class="form_box">
            <div class="field">
				<label><bean:message key="LABEL.separation"/></label>
				<div class="input_read">
					<html:text property="maResDetailDTO.keyTypeDesc" readonly = "true" tabindex="10" />
				</div>
			</div>
            <div class="field">
				<label><bean:message key="LABEL.language"/></label>
				<div class="input_read">
					<html:text property="maResDetailDTO.langDesc" readonly = "true" tabindex="20" />
				</div>
			</div>
            <div class="field_long">
				<label><bean:message key="LABEL.keyName"/></label>
				<div class="input_box">
					<html:text property="maResDetailDTO.keyName" tabindex="30" />
				</div>
			</div>
            <div class="field_long">
				<label><bean:message key="LABEL.keyNameEn"/></label>
				<div class="input_read">
					<html:text property="maResDetailDTO.keyNameEn" readonly = "true" tabindex="40" />
				</div>
			</div>
            <div class="field_long">
				<label><bean:message key="LABEL.keyNameKo"/></label>
				<div class="input_read">
					<html:text property="maResDetailDTO.keyNameKo" readonly = "true" tabindex="50" />
				</div>
			</div>
    </div> <!-- End of Form_box -->
</div> <!-- End of Article_box -->
</html:form>             
</body>
</html:html>
