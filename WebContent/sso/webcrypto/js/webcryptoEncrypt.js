// 개발팀 서버 공개키
var pubkey1 = 'MIGIAoGAeBZCbkJVAE1oaUiBOC/ToeE5dCpK64E9jYS8+8+wQvXbSOdPkcJTuUxs/ypW9vaqkabE37c9RVRcbXIcqoQaQ1zvv946rgpF4cV57MfbA+gudGSK+bSkTgx9bAvY3qVrkbWWS1l1u2xYwBPsYl4SltsOROpq1t/hdCQbYKLGr+MCAwEAAQA=';
// 지원팀 서버 공개키
var pubkey2 = 'MIGIAoGAcLXicXHD1eDSIL3D3JLb4xsQ7ooPlbKfVQ8Dg2kyWw4sGkAxPXex29fpc/RSjzRwRmCWTMZwT+r6ArMb4YgIBTzBmy/lBYWsFozwJ/meTQojBNPM+bAdp2aYSwoxsmZ8B1PyAnPDtWGzckB01YB3ZeKGmUpvKdqSYRrLuti4Y50CAwEAAQ==';

var encrypt_header      = "encrypt_";
var double_header       = "double_";

var keyname1 = 'Sample1';
var keyname2 = 'Sample2';
var keyname3 = 'Sample3';
var keyname4 = 'Sample4';

function issacweb_escape(msg){
    var i;
    var ch;
    var encMsg = '';
    var tmp_msg = String(msg);

    for (i = 0; i < tmp_msg.length; i++) {
        ch = tmp_msg.charAt(i);

        if (ch == ' ')
            encMsg += '%20';
        else if (ch == '%')
            encMsg += '%25';
        else if (ch == '&')
            encMsg += '%26';
        else if (ch == '+')
            encMsg += '%2B';
        else if (ch == '=')
            encMsg += '%3D';
        else if (ch == '?')
            encMsg += '%3F';
        else if (ch == '|')
            encMsg += '%7C';
        else
            encMsg += ch;
    }
    return encMsg;
}

function encryptForm(form){
	var first = true;	
	var catMsg = "";
	var curMsg;

	for (var i=0; i< form.length; i++) {
		if (form.elements[i].type != "button" && form.elements[i].type != "reset" && form.elements[i].type != "submit") {
			if (form.elements[i].type == "checkbox" || form.elements[i].type == "radio") {
				if (form.elements[i].checked) {
					curMsg =  form.elements[i].value;
					form.elements[i].checked = false;
				} else {
					continue;
				}
			} else if(form.elements[i].type == "select-one") {
				var index = form.elements[i].selectedIndex;

				if(form.elements[i].options[index].value != "") {
					curMsg = form.elements[i].options[index].value;
				} else {
					curMsg = form.elements[i].options[index].text;
				}
				form.elements[i].selectedIndex = 0;
			} else {
				if(form.elements[i].name	== "issacweb_data") {
					continue;
				}
				curMsg =  form.elements[i].value;
				form.elements[i].value	= "";
			}
			if (first) {
				first = false;
			} else {
				catMsg	= catMsg + "&";
			}
			catMsg	+= issacweb_escape(form.elements[i].name) + "=" + issacweb_escape(curMsg);	
		}
	}

	try {
		var reqHybridEnc = webcrypto.e2e.hybridEncrypt(keyname1, catMsg, 'UTF-8', 'SEED', pubkey1, 'RSAES-OAEP', 'RSA-SHA1');
		reqHybridEnc.onerror = function(errMsg) { alert(errMsg); };
		reqHybridEnc.oncomplete = function(result) {
			form.elements["issacweb_data"].value = result;
			if(form.elements["issacweb_data"].value == "") {
				alert("issacweb_data is null");
				return;
			}
			form.submit();
		};
	} catch(e) {
		if (e.message) {
			alert(e.message);
		} else {
			alert(e);
		}
	}
}

function decryptMsg(encMsg) {
	  // NOTE : 암호화된 서버 메시지를 WebCrypto를 이용하여 복호화 합니다. 세션ID는 처음 하이브리드 암호화할 때 넣었던 값과 같아야 합니다.
	  var req = webcrypto.e2e.sessionDecrypt(sessionId, encMsg, charSet);
	  req.onerror = function(errMsg) {
	    alert('복호화 실패 : ' + errMsg);
	  };
	  req.oncomplete = function(result) {
	    alert('복호화 성공 : ' + result);
	  };
	}

function sessionFinalize() {
	var req = webcrypto.e2e.sessionFinalize(sessionId);
	req.onerror = function(errMsg) {
	  alert('세션 종료 실패 : ' + errMsg);
	};
	req.onsuccess = function() {
	  alert('세션 종료 성공');
	};
}