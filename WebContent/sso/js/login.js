/**
 * 
 */

function idpwLogin(frm) {
	if (authMethod.indexOf("idpw") == -1 && authMethod.indexOf("ssl") == -1) {
		alert(msg);
		return false;
	}
	
	if (frm.id.value == "") {
		alert("아이디를 입력해주세요.");
		frm.id.focus();
		return false;
	}	

	if (frm.pw.value == "") {
		alert("비밀번호를 입력해주세요.");
		frm.pw.focus();
		return false;
	}
	
	if ( authMethod == "ssl" ) {
		frm.action = "<%=AUTHORIZATION_SSL_URL%>LoginServlet?method=idpwProcessEx&ssid=<%=SSID%>";
		frm.submit();
		return false;
		
	} else if ( authMethod == "sslotp") {
		frm.action = "<%=AUTHORIZATION_SSL_URL%>LoginServlet?method=idpwProcessExOTP&ssid=<%=SSID%>";
		frm.submit();
		return false;		
	} else {
		frm.action = "<%=AUTHORIZATION_URL%>LoginServlet?method=idpwProcess&ssid=<%=SSID%>";
		encryptForm(frm);
		return false;
	}
		
	return false;
}