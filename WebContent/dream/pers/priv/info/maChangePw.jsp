<%--===========================================================================
비밀번호 변경 - 분류 
author  kim21017
version $Id: maChangePw.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@page import="common.bean.MwareConfig"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.pers.priv.info.action.MaChangePwAction"%>
<jsp:useBean id="maChangePwForm" class="dream.pers.priv.info.form.MaChangePwForm" scope="request" />
<%
	String safetyLength = MwareConfig.getIsPwSafetyLength();
%>
<html>
<head>
<!--비밀번호 -->
<title><bean:message key="MENU.CHANGEPASSWORD"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	document.getElementById("detailTitle").innerHTML = maChangePwForm.elements['maChangePwDTO.userNo'].value+"/"
													+maChangePwForm.elements['maChangePwDTO.userName'].value;
}

function goSave(){
	var oldPw = trim(maChangePwForm.elements['maChangePwDTO.oldPw'].value);
	var newPw = trim(maChangePwForm.elements['maChangePwDTO.newPw'].value);
	var confirmPw = trim(maChangePwForm.elements['maChangePwDTO.confirmPw'].value);

	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
		
	// 새 비밀번호와 확인용 새 비밀번호와 다름.
	if (newPw != confirmPw){
		alertMessage1("<bean:message key='MESSAGE.MSG0001' />");return;
	}
	
	//Safety Length 가 Y 인경우에만 해당 validation 체크한다.
	if("<%=safetyLength%>"=='Y')
	{
		if(maChangePwForm.elements['maChangePwDTO.newPw'].value.length < 8 | 
	    		maChangePwForm.elements['maChangePwDTO.newPw'].value.length > 12)
		{	
	    	//비밀번호는 8~12자만 사용 가능합니다.
	    	alertMessage1("<bean:message key='MESSAGE.MSG0081' />"); return;
		}
	    

		if(!maChangePwForm.elements['maChangePwDTO.newPw'].value.match(/([a-zA-Z0-9].*[!,@,#,$,%,^,&,*,?,_,~])|([!,@,#,$,%,^,&,*,?,_,~].*[a-zA-Z0-9])/)) {
	    	//비밀번호는 숫자와 영문 특수문자를 혼합해야 합니다.
	    	alertMessage1("<bean:message key='MESSAGE.MSG0082' />"); return;
		}
	
	}
	
	maChangePwForm.elements['strutsAction'].value = '<%= MaChangePwAction.CHG_PW_UPDATE %>';
	
	var actionUrl = contextPath + "/maChangePw.do";
	XMLHttpPost(actionUrl, FormQueryString(maChangePwForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	var isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
	
	if(isValid=="matchFalse")
	{
		// 사용자 비밀번호와 기존 비밀번호가 다릅니다.
		alertMessage1("<bean:message key='MESSAGE.MSG0002' />");return;
	} 
	else if(isValid=="confirmFalse")
	{
		// 확인 비밀번호가 새 비밀번호와 다릅니다.
		alertMessage1("<bean:message key='MESSAGE.MSG0001' />");return;
	} 
	else if(isValid=="regFalse")
	{
		// 비밀번호는 숫자,영문,특수문자를 포함한 8~12자만 사용 가능합니다.
		alertMessage1("<bean:message key='MESSAGE.MSG220' />");return;
	} 
	else if(isValid=="blankFalse")
	{
		// 비밀번호를 공백으로 지정하실 수 없습니다.
		alertMessage1("<bean:message key='MESSAGE.MSG221' />");return;
	}
// 	if(isValid=="false"){
// 		alertMessage1("<bean:message key='MESSAGE.MSG0002' />");return;
// 	}
	//console.log(ajaxXmlDoc);
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
	//저장되었습니다. 
    pageMessage = '<bean:message key="MESSAGE.MSG003"/>';
    alertMessage1(pageMessage);
//  	goClose();
}

function goClose()
{
	closeLayerPopup(this);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maChangePw.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maChangePwDTO.oldPwTemp"/>
<html:hidden property="maChangePwDTO.userId"/>
<html:hidden property="maChangePwDTO.userNo"/>
<html:hidden property="maChangePwDTO.userName"/>
	<!-- searchbox 박스 Line -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="stitle_box" id="detailTitle"></div>
			<div class="function_box">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>
				<div class="fb_group2">
					<a href="javascript:goSave();" class="b_save"><span><bean:message key="BUTTON.SAVE"/></span></a>
				</div>

				<div class="fb_group1">
					
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="form_box">
				<div class="field">
					<!-- 기존비밀번호 -->
					<label class="check"><bean:message key="LABEL.oldPassword"/></label>
					<div class="input_box">
						<html:password property="maChangePwDTO.oldPw" tabindex="10"/>
					</div>
				</div>
				<div class="field">
				</div>
				<div class="field">
					<!-- 신규비밀번호 -->
					<label class="check"><bean:message key="LABEL.newPassword"/></label>
					<div class="input_box">
						<html:password property="maChangePwDTO.newPw" tabindex="20"/>
					</div>
				</div>
				<div class="field">
					<!-- 확인비밀번호 -->
					<label class="check"><bean:message key="LABEL.confirmPassword"/></label>
					<div class="input_box" >
						<html:password property="maChangePwDTO.confirmPw" tabindex="30"/>
					</div>
				</div>
			</div>
		</div><!--article_box end-->
	</div> <!--  end section_wrap -->
</html:form> 
</body>
</html>