
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c" %>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ page import="java.util.*"%>

<!DOCTYPE html PUBLIC '-//W3C//DTD HTML 4.01 Transitional//EN' 'http://www.w3.org/TR/html4/loose.dtd'>
<%
	String commonContextPath = request.getContextPath();
	StringBuffer paramBuffer = new StringBuffer();
	String names = null;
	Enumeration params = request.getParameterNames();

	while(params.hasMoreElements()){
	
	 names = (String)params.nextElement();
	 paramBuffer.append(names+"#"+request.getParameter(names)+"#");
	}

	String param = paramBuffer.toString();
	String reportName = request.getParameter("reportName");
	System.out.println(param);

	boolean useHtml = true;
	useHtml = false;
%>

<html>
<head>
<title>UbiReport Preview</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<!-- 공통 페이지 -->
<c:import charEncoding="UTF-8" url="/common/jsp/commonInclude.jsp"></c:import>
<!--[if IE]><script src="/dream/ubireport/ajax/js4/excanvas.js"></script><![endif]-->
<% if (useHtml) { %>
<script src="<c:url value="/ubireport/ajax/js4/ubiajax.js" />" ></script> <!-- HTML Viewer -->
<% } else { %>
<script src="<c:url value="/ubireport/nonax/ubiws.js" />"></script> <!-- WS 뷰어 -->
<% } %>
<script language='javascript'>
<!--

/* 기본 정보 */
var host = self.location.host;							// ip:port
var app = "<%=commonContextPath%>";										// WebApplication 명.
var url = self.location.protocol + "//" + host + (app==""?"":(app));	// WebApplication URL.

/* 환경 설정 정보 */
var key = "key";													// 사용자 세션 유지용 값. 일반적으로 JSP에서 session.getId() 사용.
var jrf = "<%=reportName%>"+".jrf";
var arg = "<%=param%>";	// 아규먼트
var res_id = "UBIAJAX";												// ubidaemon.property에 등록된 리소스 아이디.
var viewer_id = "UbiAjaxViewer";									// 뷰어 DIV 아이디.
var scale = "120";													// 최초 미리보기 배율.
var timeout = "600000";												// 응답시간 타임아웃(1분).

var w_gap = 12; // 가로 크기 조정.
var h_gap = 12; // 세로 크기 조정.

/* WS Viewer set */
var useHtml = <%= useHtml %>;
var globalViewer = null;
// ubiws.js 내부 변수 override
var UbiWS_BaseUrl = url;
var UbiWS_SetupFilePath   = UbiWS_BaseUrl + "/ubireport/" + UbiWS_SetupFile;
var UbiWS_InstallPagePath = UbiWS_BaseUrl + "/ubireport/nonax/guide/ws_install.html";
var UbiWS_MessagePagePath = UbiWS_BaseUrl + "/ubireport/nonax/guide/ws_message.html";
var UbiWS_WarningPagePath = UbiWS_BaseUrl + "/ubireport/nonax/guide/ws_warning.html";

var ws_viewer_width = (screen.width * 0.8) - w_gap;			// 뷰어 너비
var ws_viewer_height = (screen.height * 0.8) - h_gap		// 뷰어 높이
var ws_viewer_left = (screen.width - ws_viewer_width)/2;	// 뷰어 좌측 위치
var ws_viewer_top = (screen.height - ws_viewer_height)/2;	// 뷰어 상단 위치

function Ubi_Resize() { // 브라우저 리사이즈 시 오브젝트 크기 조정.

	var w = ((self.innerWidth || (document.documentElement && document.documentElement.clientWidth) || document.body.clientWidth)) - w_gap;
	var h = ((self.innerHeight || (document.documentElement && document.documentElement.clientHeight) || document.body.clientHeight)) - h_gap;
	document.getElementById(viewer_id).style.width = w + 'px';
	document.getElementById(viewer_id).style.height = h + 'px';
}

function Ubi_LoadReport() {// 리포트 로드.

	Ubi_Resize();

	if(useHtml) {
		globalViewer = createHtmlViewer();
		applyToolbar();
	}else {
		createWsViewer();
	}

	//viewer.loadReport();
}

function createHtmlViewer() {
	var viewer = new UbiViewer( {

		key       : '<%= session.getId() %>',
		gatewayurl: url + '/UbiGateway',
		resource  : url + '/ubireport/ajax/js4',
		jrffile   : jrf,
		arg       : arg,
		resid     : res_id,
		divid     : viewer_id,
		scale     : scale,
		scrollpage : 'true',
		isStreaming : 'true',
		timeout   : timeout
	});

	viewer.showReport();
	return viewer;
}

function createWsViewer() {
	InitWebSocket(function(ws) {
		var viewer = new UbiViewer(ws);
		// 기본연결정보
		viewer.servletrooturl = url + "/";
		// url 사용하는 경우 servleturl1 값을 공백으로 ("") 처리 및 jrffiledir에 URL 작성 (http://~~~)
		viewer.servleturl1    = "";
		viewer.jrffiledir     = url + "/ubireport/work/";
//			viewer.servleturl1    = url + "/UbiForm";
//			viewer.jrffiledir     = "D:/Dream/8150/WebServer/webapps/dream/ubireport/work/";
		viewer.servleturl2    = url + "/UbiData";
		viewer.fileurl        = url + "/ubireport/work";
		viewer.resource       = url + "/ubireport/nonax";

		viewer.jrffilename	  = jrf;

		viewer.datasource	  = "com.emaintec.datasource";

		// 통신 옵션
		viewer.isdeflater     = "true";
		viewer.isbase64       = "true";
		viewer.isunicode      = "false";
		viewer.utfdata		  = "false";

		viewer.scale          = scale;
		viewer.toolbar		  = "true";
		viewer.margin		  = "true";
		viewer.progress		  = "true";

		viewer.fontrevision	  = "true";
		viewer.printmarginrevision = "true";

		// 아규먼트
		viewer.arg			  = arg;

		viewer.setResize(ws_viewer_left, ws_viewer_top, ws_viewer_width, ws_viewer_height);
		// 뷰어 안보임
		//viewer.setResize("hide");

		viewer.retrieve();
		globalViewer = viewer;
	});
}

function RetrieveEnd() {
	//viewer.print(); // 인쇄 창 없이 바로 출력
	//viewer.printset(); // 인쇄 설정 창 출력
	applyToolbar();
}

function applyToolbar() {
	if (!globalViewer || typeof globalViewer.setVisibleToolbar !== "function") {
		return; // WS viewer는 skip
	}

	if("rcm.jrf" == jrf)
	{
		// Save 파일종류 Setting
		viewer.setVisibleToolbar('SAVE_PDF', true);
		viewer.setVisibleToolbar('SAVE_EXCEL', false);
		viewer.setVisibleToolbar('SAVE_RTF', false);
		viewer.setVisibleToolbar('SAVE_DOCX', false);
		viewer.setVisibleToolbar('SAVE_PPTX', false);
		viewer.setVisibleToolbar('SAVE_HWP', false);
		viewer.setVisibleToolbar('SAVE_HML', true);
		viewer.setVisibleToolbar('SAVE_CELL', false);
		viewer.setVisibleToolbar('PRINT_HTML', false);
	}
	else
	{
		// Save 파일종류 Setting
		viewer.setVisibleToolbar('SAVE_PDF', true);
		viewer.setVisibleToolbar('SAVE_EXCEL', false);
		viewer.setVisibleToolbar('SAVE_RTF', false);
		viewer.setVisibleToolbar('SAVE_DOCX', false);
		viewer.setVisibleToolbar('SAVE_PPTX', false);
		viewer.setVisibleToolbar('SAVE_HWP', false);
		viewer.setVisibleToolbar('SAVE_HML', true); //ubi 2.5 의 한글파일은 hml 확장자만 디자인 적용이됨.
		viewer.setVisibleToolbar('SAVE_CELL', false);
		viewer.setVisibleToolbar('PRINT_HTML', false);
	}
}

//-->
</script>
</head>
<body style='margin:3px' onresize='Ubi_Resize()'>
<html:form action="/report">
	<div id="UbiAjaxViewer" style="border: solid 1px #aaa; position:relative;"></div>
	
</html:form>
<script>Ubi_LoadReport();</script> 
</body>
</html>
