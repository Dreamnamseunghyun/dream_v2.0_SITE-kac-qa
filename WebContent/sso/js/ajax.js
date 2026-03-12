
/**
 * ISign+ 에서 사용하는 Ajax 객체
 */
function ISignAjax()
{
	//this.serverURL = null;
	this.obj_xmlHttpRequest = null;
	this.str_contentType = "text/xml; charset=UTF-8";
	this.b_Async = false;
}

/**
 * Post메소드
 * return String
 */
ISignAjax.prototype.post = function (strURL, strData) 
{
	var strServerURL = encodeURI(strURL);
	this.sendRequest("POST", strServerURL, strData);
	return this.getResponse();
	
}

/**
 * requset 전송
 */
ISignAjax.prototype.sendRequest = function (strMethod, strURL, strData) {
	this.newRequest();
	
	this.obj_xmlHttpRequest.open(strMethod, strURL, this.b_Async);
	this.obj_xmlHttpRequest.setRequestHeader("Content-Type", this.str_contentType);
	this.obj_xmlHttpRequest.send(strData);
}

/**
 * request 객체 생성
 */
ISignAjax.prototype.newRequest = function () {
	if (window.ActiveXObject) {
		try {
			this.obj_xmlHttpRequest = new ActiveXObject('Microsoft.XMLHTTP');
		} catch (e) {
			this.obj_xmlHttpRequest = new ActiveXObject('MSXML2.XMLHTTP');
		}
		
	} else {
		this.obj_xmlHttpRequest = new XMLHttpRequest();
	}
}

/**
 * 응답처리
 */
ISignAjax.prototype.getResponse = function () {
	if (4 == this.obj_xmlHttpRequest.readyState)
	{
		if (200 == this.obj_xmlHttpRequest.status)
		{			
			return this.obj_xmlHttpRequest.responseText;
		}
		else
		{
			return "";
		}
	}
}

function trim(value) {
	return value.replace(/(^\s*)|(\s*$)/gi, "");
}