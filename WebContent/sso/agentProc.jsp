<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.Enumeration" %>
<%@ page import="dream.login.login.action.LoginAction" %>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c" %>
<%@ taglib uri="/WEB-INF/tld/c-rt.tld" prefix="c-rt" %>
<%@ page import="dream.login.login.action.LoginAction" %>
<%@ page import="common.bean.MwareConfig"%>
<%@ page import="java.util.Map"%>
<%@ page import="java.util.List"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	</head>
		
	<script type="text/javascript">
	var userId = '<%=session.getAttribute("ID")==null ? "" : session.getAttribute("ID").toString()%>';
	var successCode = '<%=session.getAttribute("SUCCESS_CODE")==null ? "" : session.getAttribute("SUCCESS_CODE").toString()%>';
			function login(){
				var form = document.loginForm;
				 if(successCode=='1')
			     {

/* 					 [BaseAction System Log : parameter!]
					 strutsAction[0]=2001
					 loginDTO.locale[0]=ko
					 loginDTO.vUserNo[0]=
					 loginDTO.valid[0]=
					 loginDTO.compNo[0]=100
					 loginDTO.localeDesc[0]=Korean
					 loginDTO.userNo[0]=DEVELOPER
					 loginDTO.pWord[0]=emaintec! */
					 

						//userID.value = trim(userID.value);
						//userID.value = userID.value.toUpperCase();
						//password.value = trim(password.value);

						form.elements["strutsAction"].value = '<%=LoginAction.NOT_LOGIN_USER%>';
// 						form.elements["loginDTO.userNo"].value = 'DEVELOPER';
						form.elements["loginDTO.userNo"].value = userId;
						form.elements["loginDTO.compNo"].value = '100';
						form.elements["loginDTO.valid"].value = 'valid';

						//ID 와 PW 암호화
						//ID 에 새로운 변수를 설정한 이유 : 로그인 실행시 암호화된 값을 보여주지 않기 위함.
						//form.elements['loginDTO.vUserNo'].value = AES_Encode(userID.value);
						//password.value = AES_Encode(password.value);

						//id 저장--변경된 디자인에는 id저장이없어서 주석처리해둠 2015-12-23 김정우
					 	//goSaveId(form);
					 	//$("#login_form").jCryption();

						//form.elements['loginDTO.userNo'].value='';

						form.submit();
			     }
				 
			 }
	</script>
	<body onload="login();">
	<html:form action="/index">
		<html:hidden property="strutsAction"/>
		<html:hidden property="loginDTO.userNo"/>
		<html:hidden property="loginDTO.compNo"/>
		<html:hidden property="loginDTO.valid"/>
<%
	// SUCCESS_CODE => 1(인증 성공), 2(인증 실패), 3(권한)
	String SUCCESS_CODE = session.getAttribute("SUCCESS_CODE")==null ? "" : session.getAttribute("SUCCESS_CODE").toString();
	String SERVICE_LOGIN_PAGE = session.getAttribute("SERVICE_LOGIN_PAGE")==null ? "" : session.getAttribute("SERVICE_LOGIN_PAGE").toString();
	String SERVICE_LOGOUT_PAGE = session.getAttribute("SERVICE_LOGOUT_PAGE")==null ? "" : session.getAttribute("SERVICE_LOGOUT_PAGE").toString();
	String AUTHORIZATION_SSL_URL = session.getAttribute("AUTHORIZATION_SSL_URL")==null ? "" : session.getAttribute("AUTHORIZATION_SSL_URL").toString();
	String SSID = session.getAttribute("SSID")==null ? "" : session.getAttribute("SSID").toString();
 	String returnURL = session.getAttribute("returnURL")==null ? "" : session.getAttribute("returnURL").toString();

	String checkServer = session.getAttribute("checkServer")==null ? "" : session.getAttribute("checkServer").toString();
	String recID = session.getAttribute("ID")==null ? "" : session.getAttribute("ID").toString();

	
	if (checkServer.isEmpty()) {
		session.setAttribute("checkServer", "Y");
	}
 	
	if (SUCCESS_CODE.equals("1")) {
		if (!returnURL.equals("")) {
			session.setAttribute("returnURL", "");
			response.sendRedirect(returnURL);
			return;
		}
	// 인증에 성공하고 권한이 있을 때 agentProc.jsp로 들어왔을 때 메시지가 출력된다.
// 	response.sendRedirect("/main/loginProc.jsp");
%>
	<!-- 내부에 작성된 내용을 삭제하고 인증 완료 후 작업으로 변경하세요. -->
	<!-- 내부에 작성된 내용을 삭제하고 인증 완료 후 작업으로 변경하세요. -->
<%
	} else if(SUCCESS_CODE.equals("3")) {
	// 인증이 성공하고 권한이 없는 상태에서 agentProc.jsp로 들어왔을 때 메시지가 출력된다.
%>
	<h1><%=session.getAttribute("errMsg") == null ? "" : session.getAttribute("errMsg").toString()%></h1>
<%
	}else{
	// 인증되지 않은 상태에서 agentProc.jsp로 들어왔을 때 로그인 버튼이 보여진다.
%>
<!-- 	<input type="button" onclick="javascript:location.href='/sso/login.jsp'" style="cursor:hand" value="로그인" />
	<input type="button" onclick="login()" style="cursor:hand" value="로그아웃" /> -->
<%
	}
%>
	<!-------------------------------------------------
	 # 세션 목록 리스팅
	  ------------------------------------------------->
	<div id="sessionlist" align="left">
		<table width="80%" border="0">
<!-- 			<tr>
				<td height="30" colspan="2" bgcolor="#6f7789"><font color="#ffffff">Session List</font></td>
			</tr> -->
<%-- 			<%
				Enumeration e = session.getAttributeNames();
				while (e.hasMoreElements()) {
					String name = e.nextElement().toString();
					String attrName = (String)session.getAttribute(name);
					if (!(attrName == null || attrName.equals("null"))) {
// 						System.out.println(name + " : " + attrName);
			%>
			<tr>
				<td bgcolor="#ffffff" width="30%"><%=name%></td>
				<td bgcolor="#dddddd"><%=attrName%></td>
			</tr> 
			<% }} %> --%>
		</table>
	</div>
	</html:form>
	<form name="bottomForm" method="post" action="" style="border:0;" >
<c:import charEncoding="UTF-8" url="/common/ajax/ajaxValidation.jsp"></c:import>
</form>
	<!------------------------------------------------->
	</body>
</html>
