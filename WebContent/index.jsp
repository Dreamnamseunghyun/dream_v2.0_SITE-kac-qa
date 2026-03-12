<%--===========================================================================
Login Page
author  ssong
version $Id: index.jsp,v 1.8 2014/02/25 01:48:48 javaworker Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="false" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c" %>
<%@ taglib uri="/WEB-INF/tld/c-rt.tld" prefix="c-rt" %>
<%@ page import="dream.login.login.action.LoginAction" %>
<%@ page import="common.bean.MwareConfig"%>
<%@ page import="java.util.Map"%>
<%@ page import="java.util.List"%>
<%
String commonContextPath = request.getContextPath();
String initCtPath = MwareConfig.getInitCtPath();
String compNo = MwareConfig.getCompNo();

List<Map> compList = MwareConfig.getCompanies();
List<Map> langList = MwareConfig.getLanguages();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<script language="javascript">
</script>
<script src="<c:url value="/common/dhtmlxSuite/codebase/dhtmlx.js" />" ></script>

<head>
<!-- 설비관리시스템 -->
<title><bean:message key="MENU.INDEX"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<c:set var="initCtPath" value="<%=initCtPath %>" />
<link rel="shortcut icon" href="<c:url value="/common/images/${initCtPath}/favicon_dream.ico" />" type="image/x-icon" />
<link rel="icon" href="<c:url value="/common/images/${initCtPath}/favicon_dream.ico" />" type="image/x-icon" />

<link rel="stylesheet" href="<c:url value="/common/css/ma/style.css" />" type="text/css" />
<link rel="stylesheet" href="<c:url value="/common/css/ma/style_${initCtPath}.css" />" type="text/css" />
<!-- 공통 페이지 -->
<script src="<c:url value="/common/js/common.js" />" ></script>
<!--  jQuery -->
<script src="<c:url value="/common/jquery/jquery-1.11.1.js" />" ></script>
<script src="<c:url value="/common/jquery/jquery-ui.min.js" />" ></script>
<script src="<c:url value="/common/jquery/jquery.form.min.js" />" ></script>
<script src="<c:url value="/common/jquery/gibberish-aes.js" />" ></script>

<script language="javascript">
var lovSysDirDefaultAction = '<%=common.finder.valid.action.ListOfValAction.LOV_SYS_DIR_DEFAULT%>';
var contextPath = '<%=commonContextPath%>';
var userIdCookie = location.hostname + "_" +  location.port + "_" + "OTTOGI.userId";
var localeCookie = location.hostname + "_" +  location.port + "_" + "OTTOGI.locale";
var localeDescCookie = location.hostname + "_" +  location.port + "_" + "OTTOGI.localeDesc";
var compNoCookie = location.hostname + "_" +  location.port + "_" + "OTTOGI.compNo";

var popupDivId,DECORATOR_NAME,parentPopupDivId;

/**
 * 화면 loading 시 호출된다.
 */
function loadPage()
{
	var form = document.loginForm;

	form.elements["loginDTO.userNo"].value = getCookie(userIdCookie);
	var locale = getCookie(localeCookie);
	var localeDesc = getCookie(localeDescCookie);
	var compNo = getCookie(compNoCookie);
	var localeDescObj = form.elements["loginDTO.localeDesc"];
	
	if(form.elements["loginDTO.compNo"].value == "" && compNo != "")
	{
		form.elements["loginDTO.compNo"].value = compNo;
	}

	if (localeDescObj.value == "")
	{
		form.elements["loginDTO.locale"].value = locale;
		form.elements["loginDTO.localeDesc"].value = localeDesc;
	}
	
	if (form.elements["loginDTO.userNo"].value == "")
	{
		form.elements["loginDTO.userNo"].focus();
	}
	else
	{
		form.elements["loginDTO.pWord"].focus();
	}	

}

function goLogin()
{
	var form = document.loginForm;
	
	var userID = form.elements['loginDTO.userNo'];
	var password = form.elements['loginDTO.pWord'];
	var locale = form.elements['loginDTO.locale'];
	var localeDesc = form.elements["loginDTO.localeDesc"];
// 	var otpNum = form.elements["loginDTO.otpNum"];
	userID.value = trim(userID.value);
	userID.value = userID.value.toUpperCase();
	password.value = trim(password.value);
// 	otpNum.value = trim(otpNum.value);
	
	form.elements["strutsAction"].value = '<%=LoginAction.USER_FIND%>';

	if(userID.value == "")
	{
		// 아이디를 입력바랍니다.
		alert("<bean:message key='MESSAGE.MSG0006'/>");
		userID.focus();
		return;
	}
	
	if(password.value == "")
	{
		// PassWord를 입력바랍니다.
		alert("<bean:message key='MESSAGE.MSG0007'/>");
		password.focus();
		return;
	}

	if(locale.value == "")
	{
		// 언어를 선택바랍니다.
		alert("<bean:message key='MESSAGE.MSG0045'/>");
		locale.focus();
		return;
	}
	
// 	if(otpNum.value == "")
// 	{
// 		// OTP 번호 입력바랍니다.
// 		alert("<bean:message key='MESSAGE.MSG0217'/>");
// 		otpNum.focus();
// 		return;
// 	}
	

	//ID 와 PW 암호화
	//ID 에 새로운 변수를 설정한 이유 : 로그인 실행시 암호화된 값을 보여주지 않기 위함.
	//form.elements['loginDTO.vUserNo'].value = AES_Encode(userID.value);
	//password.value = AES_Encode(password.value);

	//id 저장--변경된 디자인에는 id저장이없어서 주석처리해둠 2015-12-23 김정우
 	goSaveId(form);
 	//$("#login_form").jCryption();

	//form.elements['loginDTO.userNo'].value='';

	form.submit();
}

function goSaveId(form)
{
	var expdate = new Date();

//	if(form.saveID.checked)
//	{
		expdate.setTime(expdate.getTime() + 1000 * 3600 * 24 * 30); // 30일
//	}
//	else
//	{
//		expdate.setTime(expdate.getTime() - 1);
//	}
	
	setCookie(userIdCookie, form.elements["loginDTO.userNo"].value, expdate);
	setCookie(localeCookie, form.elements["loginDTO.locale"].value, expdate);
	setCookie(localeDescCookie, form.elements["loginDTO.localeDesc"].value, expdate);
	setCookie(compNoCookie, form.elements["loginDTO.compNo"].value, expdate);
}

function setCookie (name, value, expires) 
{
	document.cookie = name + "=" + escape (value) + "; path=/; expires=" + expires.toGMTString();
}

function getCookie(Name) 
{
	var search = Name + "=";

	if (document.cookie.length > 0) 
	{ 
		// 쿠키가 설정되어 있다면
	  	offset = document.cookie.indexOf(search);

	  	if (offset != -1) 
	  	{ 
	  		// 쿠키가 존재하면
	    	offset += search.length;
	    	// set index of beginning of value
	    	end = document.cookie.indexOf(";", offset);
	    	// 쿠키 값의 마지막 위치 인덱스 번호 설정
	    	if (end == -1)
	      		end = document.cookie.length;
	    	return unescape(document.cookie.substring(offset, end));
	  	}
	}
	
	return "";
}

/**
 * 마우스 다운시 버튼의 누른 효과를 준다.
 */
var mouseDownObj;
function onLoginMouseDown(buttonObj)
{
    if (isIE) buttonObj.style.filter = "alpha(opacity=60)";
    else buttonObj.style.opacity = 0.6;
    
    mouseDownObj = buttonObj;
}
/**
 * 마우스 다운시 버튼의 누른 효과를 없애준다.
 */
function onLoginMouseUp()
{
    if (mouseDownObj)
    {
	    if (isIE) mouseDownObj.style.filter = "";
	    else mouseDownObj.style.opacity = 1;
	}
}

/**
 * 언어변경시
 */
function changeLang(){
	var lang = document.getElementById("langOptions").options[document.getElementById("langOptions").selectedIndex].value;
	var form = document.loginForm;
	form.elements["loginDTO.locale"].value = lang;
}

function lovSysDir2(_codeId, _descId, _codeType)
{
	var pValId = new Array();
    pValId[0] = _codeId;
    pValId[1] = _descId;
    
    lovValueId      = pValId;
    if(typeof extCode1 == "undefined") extCode1 = "";
    var param = "strutsAction=" + "2005" +
                "&" + "listOfValDTO.codeType=" + _codeType+
                "&" + "popupWidth="+300;

    openLayerPopup("listOfVal", param);
}

</script>
<script src="<c:url value="/common/js/listOfVal.js" />" ></script>
<link rel="stylesheet" href="<c:url value="/common/dhtmlxSuite/codebase/dhtmlx_ma.css" />" type="text/css">
</head>
<body onload="loadPage();" class="login_body" id="wrap">
<html:form action="/index">
	<html:hidden property="strutsAction"/>
	<html:hidden property="loginDTO.locale"/>
	<html:hidden property="loginDTO.vUserNo"/>
	<html:hidden property="loginDTO.valid"/>
	<div class="login_wrap">
		<div class="login_logo">
			<h1>Dream</h1>
		</div>
		<div class="login_box">
			<div class="login_form">
				<!-- <p class="login_txt"><bean:message key='LABEL.loginPgMsg02'/></p> -->
				<p class="login_txt"><img src="common/images/client/100_logo.png"></p>
				<!-- other plant(not mseat)
           		 -->
           		 <div class="lgf_box">
           			<html:text property="loginDTO.compNo" tabindex="10"></html:text>
           		</div>
           		<div class="lgf_box">
           			<html:text property="loginDTO.localeDesc" readonly="true" tabindex="20"></html:text>
           			<p class="open_spop" style="right:10px; top:10px;">
           				<a href="javascript:lovSysDir2('loginDTO.locale', 'loginDTO.localeDesc','LANG');">
           					<span>조회</span>
           				</a>
           			</p> 
           		</div>
           		
           		 <!-- meset	olny 
				 <html:hidden property="loginDTO.localeDesc" value="한글"/>
           		 -->
	
				<div class="lgf_box"><html:text property="loginDTO.userNo" tabindex="30"/></div>
				<div class="lgf_box"><html:password property="loginDTO.pWord" value="" onkeydown="javascript: if (event.keyCode == 13) {goLogin();}" tabindex="40"></html:password></div>
<%-- 				<div class="lgf_box"><html:text property="loginDTO.otpNum" value="" onkeydown="javascript: if (event.keyCode == 13) {goLogin();}" tabindex="50"/></div> --%>
				<div class="login_btn"><input name="" type="button" value="Login" onclick="javascript:goLogin();"></div>
			</div>
		</div>
		<div class="login_footer">
			<div class="foot_txt"><bean:message key='LABEL.loginPgMsg03'/></div>
		</div>
	</div>
</html:form> 
<form name="bottomForm" method="post" action="" style="border:0;" >
<c:import charEncoding="UTF-8" url="/common/ajax/ajaxValidation.jsp"></c:import>
</form>
<%
// 모든 변수는 이 페이지를 포함한 페이지에서 변수이름 충돌을 방지하기 위해서 
// 앞에 bottom 을 붙인다.

Object bottomMessageObject = request.getAttribute("MESSAGE");
String bottomMessage = "";
if (bottomMessageObject != null)
{
    bottomMessage = (String)bottomMessageObject;
}
%>
<script>

jQuery(function($){

	$('[name="loginDTO.compNo"]').attr("placeholder", "Company Number");
	$('[name="loginDTO.localeDesc"]').attr("placeholder", "Language");
	$('[name="loginDTO.userNo"]').attr("placeholder", "User No");
	$('[name="loginDTO.pWord"]').attr("placeholder", "Password");
// 	$('[name="loginDTO.otpNum"]').attr("placeholder", "OTP Num");
	
	if(<%=langList.size()%> == 1)
	{
		var langCode = '<%=((Map)langList.get(0)).get("CODE")%>';
		$('[name="loginDTO.localeDesc"]').parents('.lgf_box').hide();
		$('[name="loginDTO.locale"]').val(langCode);
		$('[name="loginDTO.localeDesc"]').val(langCode);
	}
	else if(<%=langList.size()%> == 0)
	{
		alert("<bean:message key='MESSAGE.CMSG0031'/>");
	}
		
	if(<%=compList.size()%> == 1)
	{
		var compCode = '<%=((Map)compList.get(0)).get("CODE")%>';
		$('[name="loginDTO.compNo"]').val(compCode).parents('.lgf_box').hide();
		$('.login_txt>img').prop("src","common/images/client/"+compCode+"_logo.png");
	}
	else if(<%=compList.size()%> == 0)
	{
		alert("<bean:message key='MESSAGE.CMSG0031'/>");
	}
	else $('.login_txt').text("<bean:message key='LABEL.loginPgMsg02'/>");

	var loginForm = document.loginForm;
	var bottomMessage = '<%=bottomMessage%>';
	if (bottomMessage != null && bottomMessage != '')
	{
		if (bottomMessage == "LOGINERROR")
		{
			// 이미 로그인을 하셨습니다. 강제로 로그아웃을 하신 다음 다시 로그인 하시겠습니까?
			if (confirm("<bean:message key='MESSAGE.MSG0005'/>"))
			{
				loginForm.strutsAction.value = '<%= LoginAction.USER_OK_LOGOUT%>';
				loginForm.elements["loginDTO.valid"].value="valid";
				//ID 와 PW 암호화
		//ID 에 새로운 변수를 설정한 이유 : 로그인 실행시 암호화된 값을 보여주지 않기 위함.
		var userID = loginForm.elements['loginDTO.userNo'];
		loginForm.elements['loginDTO.vUserNo'].value = AES_Encode(userID.value);
	
				loginForm.submit();
			}
			else
			{
				loginForm.elements["loginDTO.userNo"].value = "";
				loginForm.elements["loginDTO.pWord"].value = "";
				loginForm.elements["loginDTO.userNo"].focus();
			}
		}
		else
		{
			alert(bottomMessage);
			loginForm.elements["loginDTO.userNo"].focus();
		}
	}
});	

</script>
<c:import charEncoding="UTF-8" url="/common/jsp/licensePage.jsp"></c:import>

</body>
</html>