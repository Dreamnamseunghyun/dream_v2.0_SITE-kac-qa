<%--===========================================================================
금형 레이아웃
author  kim21017
version $Id: maMtlMoldLayout.jsp,v 1.5 2014/07/02 04:13:54 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%> 
<%@ page import="common.bean.User"%>
<%@ page import="enhance.dymos.malayout.mamtlmold.action.MaMtlMoldLayoutAction"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 금형 Layout -->
<title><bean:message key='MENU.MOLDLAYOUT' /></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<style type="text/css">
<!--
  body { background-color:#f2f2f2; background:url(common/images/dymos/background.png) repeat-x ; height:100%;  } 
/*  body, a, div {  font-family:Arial, Helvetica, sans-serif; text-decoration:none; color:#000000;}  */
.wrap { position:relative; left:0; top:0; width:100%; height:700px; background:url(common/images/dymos/circle.png) no-repeat  no-repeat center 50px; background-size:100% 532px; }
.cellbox { position:absolute; width:4%;  background-color:#fff; border-radius:10px;  }
.cellbox a { position:relative; display:block; height:100px; border:3px solid #004282; border-radius:10px;}
.cellbox a:hover { background-color:#eee;  border:3px solid #73c533; color:#000; top:-5px;}
.cell_num { display:block; position:relative; left:0; top:0; height:20px; padding-top:5px; line-height:120%; font-weight:bold;  font-size:90%; background-color:#73c533; color:#fff; text-align:center; overflow:hidden; border-radius:8px 8px 0 0;  }
.cell_name { padding:5% 2%; font-size:90%; width:100%; word-break:break-all; overflow:hidden; color:#333333; line-height:90%; }
.logo { position:absolute; left:75%; top:300px; width:20%; max-width:250px; height:100px; background:url(common/images/dymos/dymoslogo.png) no-repeat; background-size:80%; }

.c1 { left:10%; top:400px; }
.c2 { left:14.2%; top:400px; }
.c3 { left:18.4%; top:400px; }
.c4 { left:22.6%; top:400px; }
.c5 { left:26.8%; top:400px; }
.c6 { left:31%; top:400px; }
.c7 { left:35.2%; top:400px; }
.c8 { left:39.4%; top:400px; }
.c9 { left:43.6%; top:400px; }
.c10 { left:47.8%; top:400px; }
.c11 { left:52%; top:400px; }
.c12 { left:56.2%; top:400px; }
.c13 { left:60.4%; top:400px; }
.c14 { left:64.6%; top:400px; }
.c15 { left:68.8%; top:400px; }
.c16 { left:73%; top:400px; }
.c17 { left:77.2%; top:400px; }
.c18 { left:81.4%; top:400px; }
.c19 { left:85.6%; top:400px; }
.c20 { left:92.8%; top:245px; }/*right*/
.c40 { left:2.5%; top:245px; }/*left*/
.c39 { left:10%; top:65px; }
.c38 { left:14.2%; top:65px; }
.c37 { left:18.4%; top:65px; }
.c36 { left:22.6%; top:65px; }
.c35 { left:26.8%; top:65px; }
.c34 { left:31%; top:65px; }
.c33 { left:35.2%; top:65px; }
.c32 { left:39.4%; top:65px; }
.c31 { left:43.6%; top:65px; }
.c30 { left:47.8%; top:65px; }
.c29 { left:52%; top:65px; }
.c28 { left:56.2%; top:65px; }
.c27 { left:60.4%; top:65px; }
.c26 { left:64.6%; top:65px; }
.c25 { left:68.8%; top:65px; }
.c24 { left:73%; top:65px; }
.c23 { left:77.2%; top:65px; }
.c22 { left:81.4%; top:65px; }
.c21 { left:85.6%; top:65px; }

.stock { position:absolute; width:8%; height:100px;  border-radius:10px;}
.stock a { position:relative; display:block; height:100px; border:1px solid #004282; border-radius:10px;}
.stock a:hover { background-color:#eee;  border:1px solid #73c533; color:#000; }
.s1 { right:21%; top:550px; }
.s2 { right:12%; top:550px; }
.s3 { right:3%; top:550px; }
-->
</style>
<script language="javascript">
<!--//
var lang = loginUser.locale;

function loadPage() 
{
	goSearch();
}

function goSearch(){
	findMolds();
}

function findMolds(){
	var url = contextPath + "/maMtlMoldLayout.do";
	maMtlMoldLayoutForm.elements['strutsAction'].value = '<%=MaMtlMoldLayoutAction.MOLD_EQUIP_FIND%>';
	setModal();
	$.post(url,FormQueryString(maMtlMoldLayoutForm), function(_data){
		afterFindMolds(_data);
    }).done(function(e){
		closeModal();
	});
}

function afterFindMolds(data){
	var moldNo        = parseXmlDoc(data, 'ARR0');
	var equipDesc     = parseXmlDoc(data, 'ARR1');
	
	for (var i = 1; i <= 43; i++) {
		//초기화
		if(i!=43){
			document.getElementById("moldname_"+i).innerText = "";
		}else if(i>41){
			document.getElementById("moldname_"+i).innerHTML = "<strong>Total Count : </strong>";
		}
		for (var j = 0; j < moldNo.length; j++) {
			
			if(moldNo[j]==(i<10?'0'+i:i)){
				if(moldNo[j]<'41'){
					document.getElementById("moldname_"+i).innerText = equipDesc[j];
				}else if(moldNo[j]=='41'){
					document.getElementById("moldname_"+i).innerHTML = "<strong>Total Count : "+equipDesc[j]+"</strong>";
				}
				else if(moldNo[j]=='42'){
					document.getElementById("moldname_"+i).innerHTML = "<strong>Total Count : "+equipDesc[j]+"</strong>";
				}
				else if(moldNo[j]=='43'){
					document.getElementById("moldname_"+i).innerHTML = "<strong>Total Count : "+equipDesc[j]+"</strong>";
				}
			}
		}
	}
}
function updateLayout(){
	goSearch();
}
function goMoldPage(no){
	var url   = contextPath + "/maMoldsList.do";
	
	var popWidth = 1010;
	var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	
	var param = "isDecoratorName=popupPage"+
				"&maMoldsCommonDTO.strutsAction="+
				"&maMoldsCommonDTO.filterMoldsNo="+no;
	//post 전송
	openWindowWithPost(url, "MOLDS_MNG_POPUP", param, pos);
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
	<html:form action="/maMtlMoldLayout.do">
	<html:hidden property="strutsAction"/>
		<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
			</div>
			<div class="function_box filter">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
				</div>
				<div class="b_line"></div> 
				<div class="fb_group1">
					 
				</div>
			</div>
		</div><!--sheader_box end-->
	 </div> <!--  End of section_wrap -->
	 <div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.List"/></div>
			</div>
			<div class="function_box list">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>	
				<div class="fb_group2">
				</div>
				<div class="b_line"></div> 
				<div class="fb_group1">
					 
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box" id="listBox">
			<div class="wrap">
				<div class="logo"></div>
				<div class="cellbox c1"><a href="javascript:goMoldPage('01');"><div class="cell_num" id = "moldno_1">1</div><div class="cell_name" id = "moldname_1"></div></a></div>
				<div class="cellbox c2"><a href="javascript:goMoldPage('02');"><div class="cell_num" id = "moldno_2">2</div><div class="cell_name" id = "moldname_2"></div></a></div>
				<div class="cellbox c3"><a href="javascript:goMoldPage('03');"><div class="cell_num" id = "moldno_3">3</div><div class="cell_name" id = "moldname_3"></div></a></div>
				<div class="cellbox c4"><a href="javascript:goMoldPage('04');"><div class="cell_num" id = "moldno_4">4</div><div class="cell_name" id = "moldname_4"></div></a></div>
				<div class="cellbox c5"><a href="javascript:goMoldPage('05');"><div class="cell_num" id = "moldno_5">5</div><div class="cell_name" id = "moldname_5"></div></a></div>
				<div class="cellbox c6"><a href="javascript:goMoldPage('06');"><div class="cell_num" id = "moldno_6">6</div><div class="cell_name" id = "moldname_6"></div></a></div>
				<div class="cellbox c7"><a href="javascript:goMoldPage('07');"><div class="cell_num" id = "moldno_7">7</div><div class="cell_name" id = "moldname_7"></div></a></div>
				<div class="cellbox c8"><a href="javascript:goMoldPage('08');"><div class="cell_num" id = "moldno_8">8</div><div class="cell_name" id = "moldname_8"></div></a></div>
				<div class="cellbox c9"><a href="javascript:goMoldPage('09');"><div class="cell_num" id = "moldno_9">9</div><div class="cell_name" id = "moldname_9"></div></a></div>
				<div class="cellbox c10"><a href="javascript:goMoldPage('10');"><div class="cell_num" id = "moldno_10">10</div><div class="cell_name" id = "moldname_10"></div></a></div>
				<div class="cellbox c11"><a href="javascript:goMoldPage('11');"><div class="cell_num" id = "moldno_11">11</div><div class="cell_name" id = "moldname_11"></div></a></div>
				<div class="cellbox c12"><a href="javascript:goMoldPage('12');"><div class="cell_num" id = "moldno_12">12</div><div class="cell_name" id = "moldname_12"></div></a></div>
				<div class="cellbox c13"><a href="javascript:goMoldPage('13');"><div class="cell_num" id = "moldno_13">13</div><div class="cell_name" id = "moldname_13"></div></a></div>
				<div class="cellbox c14"><a href="javascript:goMoldPage('14');"><div class="cell_num" id = "moldno_14">14</div><div class="cell_name" id = "moldname_14"></div></a></div>
				<div class="cellbox c15"><a href="javascript:goMoldPage('15');"><div class="cell_num" id = "moldno_15">15</div><div class="cell_name" id = "moldname_15"></div></a></div>
				<div class="cellbox c16"><a href="javascript:goMoldPage('16');"><div class="cell_num" id = "moldno_16">16</div><div class="cell_name" id = "moldname_16"></div></a></div>
				<div class="cellbox c17"><a href="javascript:goMoldPage('17');"><div class="cell_num" id = "moldno_17">17</div><div class="cell_name" id = "moldname_17"></div></a></div>
				<div class="cellbox c18"><a href="javascript:goMoldPage('18');"><div class="cell_num" id = "moldno_18">18</div><div class="cell_name" id = "moldname_18"></div></a></div>
				<div class="cellbox c19"><a href="javascript:goMoldPage('19');"><div class="cell_num" id = "moldno_19">19</div><div class="cell_name" id = "moldname_19"></div></a></div>
				<div class="cellbox c20"><a href="javascript:goMoldPage('20');"><div class="cell_num" id = "moldno_20">20</div><div class="cell_name" id = "moldname_20"></div></a></div>
				<div class="cellbox c21"><a href="javascript:goMoldPage('21');"><div class="cell_num" id = "moldno_21">21</div><div class="cell_name" id = "moldname_21"></div></a></div>
				<div class="cellbox c22"><a href="javascript:goMoldPage('22');"><div class="cell_num" id = "moldno_22">22</div><div class="cell_name" id = "moldname_22"></div></a></div>
				<div class="cellbox c23"><a href="javascript:goMoldPage('23');"><div class="cell_num" id = "moldno_23">23</div><div class="cell_name" id = "moldname_23"></div></a></div>
				<div class="cellbox c24"><a href="javascript:goMoldPage('24');"><div class="cell_num" id = "moldno_24">24</div><div class="cell_name" id = "moldname_24"></div></a></div>
				<div class="cellbox c25"><a href="javascript:goMoldPage('25');"><div class="cell_num" id = "moldno_25">25</div><div class="cell_name" id = "moldname_25"></div></a></div>
				<div class="cellbox c26"><a href="javascript:goMoldPage('26');"><div class="cell_num" id = "moldno_26">26</div><div class="cell_name" id = "moldname_26"></div></a></div>
				<div class="cellbox c27"><a href="javascript:goMoldPage('27');"><div class="cell_num" id = "moldno_27">27</div><div class="cell_name" id = "moldname_27"></div></a></div>
				<div class="cellbox c28"><a href="javascript:goMoldPage('28');"><div class="cell_num" id = "moldno_28">28</div><div class="cell_name" id = "moldname_28"></div></a></div>
				<div class="cellbox c29"><a href="javascript:goMoldPage('29');"><div class="cell_num" id = "moldno_29">29</div><div class="cell_name" id = "moldname_29"></div></a></div>
				<div class="cellbox c30"><a href="javascript:goMoldPage('30');"><div class="cell_num" id = "moldno_30">30</div><div class="cell_name" id = "moldname_30"></div></a></div>
				<div class="cellbox c31"><a href="javascript:goMoldPage('31');"><div class="cell_num" id = "moldno_31">31</div><div class="cell_name" id = "moldname_31"></div></a></div>
				<div class="cellbox c32"><a href="javascript:goMoldPage('32');"><div class="cell_num" id = "moldno_32">32</div><div class="cell_name" id = "moldname_32"></div></a></div>
				<div class="cellbox c33"><a href="javascript:goMoldPage('33');"><div class="cell_num" id = "moldno_33">33</div><div class="cell_name" id = "moldname_33"></div></a></div>
				<div class="cellbox c34"><a href="javascript:goMoldPage('34');"><div class="cell_num" id = "moldno_34">34</div><div class="cell_name" id = "moldname_34"></div></a></div>
				<div class="cellbox c35"><a href="javascript:goMoldPage('35');"><div class="cell_num" id = "moldno_35">35</div><div class="cell_name" id = "moldname_35"></div></a></div>
				<div class="cellbox c36"><a href="javascript:goMoldPage('36');"><div class="cell_num" id = "moldno_36">36</div><div class="cell_name" id = "moldname_36"></div></a></div>
				<div class="cellbox c37"><a href="javascript:goMoldPage('37');"><div class="cell_num" id = "moldno_37">37</div><div class="cell_name" id = "moldname_37"></div></a></div>
				<div class="cellbox c38"><a href="javascript:goMoldPage('38');"><div class="cell_num" id = "moldno_38">38</div><div class="cell_name" id = "moldname_38"></div></a></div>
				<div class="cellbox c39"><a href="javascript:goMoldPage('39');"><div class="cell_num" id = "moldno_39">39</div><div class="cell_name" id = "moldname_39"></div></a></div>
				<div class="cellbox c40"><a href="javascript:goMoldPage('40');"><div class="cell_num" id = "moldno_40">40</div><div class="cell_name" id = "moldname_40"></div></a></div>
				<div class="stock s1"><a href="javascript:goMoldPage('STOCK');"><div class="cell_num">Mold Stock</div><div class="cell_name" id = "moldname_41"></div></a></div>
				<div class="stock s2"><a href="javascript:goMoldPage('IR');"><div class="cell_num">Internal Repair</div><div class="cell_name" id = "moldname_42"></div></a></div>
				<div class="stock s3"><a href="javascript:goMoldPage('ER');"><div class="cell_num">External Repair</div><div class="cell_name" id = "moldname_43"></div></a></div>
			</div>
		</div>
	 </div> <!--  End of section_wrap -->
	</html:form>
</BODY>
</html>