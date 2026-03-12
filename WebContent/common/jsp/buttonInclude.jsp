<%--===========================================================================
하단 버튼
author  javaworker
version $Id: buttonInclude.jsp,v 1.2 2013/12/23 06:35:27 pochul2423 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/c-rt.tld" prefix="c-rt"%>
<%@ page import="common.util.CommonUtil"%>
<%@page import="java.util.Hashtable"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.ArrayList"%>
<%@page import="common.bean.MwareConfig"%>

<%
String currentPageId = (String)request.getAttribute("currentPageId");
ArrayList buttonList = (ArrayList)request.getAttribute("pageButton");

%>
<script>
$(window).ready(function(){
<%  

	if(buttonList != null)
	{
		int btnLength = buttonList.size();
		for(int i = 0; btnLength > i; i++)
		{
		    Map button = (Map)buttonList.get(i);
		    
		    //String padeId = String.valueOf(button.get("FILENAME"));
		    String buttonId 	= String.valueOf(button.get("BUTTONID")).toLowerCase();
		    String buttonType 	= String.valueOf(button.get("BUTTONLOC")).toLowerCase();
		    String buttonDesc 	= String.valueOf(button.get("REMARK"));  //keyNo
		    String buttonImg 	= String.valueOf(button.get("BUTTONIMG"));
		    String isBasic   	= String.valueOf(button.get("ISBASIC"));
		    String isSetGroup 	= String.valueOf(button.get("ISSETGROUP"));
		    String isShow   	= String.valueOf(button.get("ISSHOW"));

		 %>
        	makeButtonHtml("<%=currentPageId%>","<%=buttonId%>", "<%=buttonType%>", "<bean:message key='<%=buttonDesc%>'/>", "<%=buttonImg%>","<%=isBasic%>","<%=isSetGroup%>","<%=isShow%>");
        <%

		}
	}

	%>
	
   	if(typeof afterBtnLoad == "function") afterBtnLoad(); 
   	
	if(typeof afterBtnLoadForSys == "function") afterBtnLoadForSys(); 
	
});

function makeButtonHtml(pageId, buttonId, btnType, buttonDesc, buttonImg, isBasic, isSetGroup, isShow)
{
	//console.log(pageId+"    "+buttonDesc);
	var fshow = isShow=="Y"?"fShow":"";
	
	var btnId = buttonId.substr(0,1).toUpperCase() + buttonId.substr(1,buttonId.length);
		
	var btnObj = $("<a></a>").addClass("b_"+buttonId+" "+pageId+"_btn "+fshow).bind("click",function(){
		//tabPageId = pageId.replace("TAB.","");
		//save인 경우 전역 함수 goSaveAll을 호출하게 함.
		if(btnId == "Save"){
			$.globalEval("goSaveAll();");
		}
		else if(btnId == "Delete"){
			$.globalEval("goDeleteAll();");
		}
		else if(btnId == "Open"){
			document.getElementsByName("strutsAction")[0].value = 1001;
			//alert("openQuickTabPage(FormQueryString("+pageId+"Form),'"+pageId.replace("List","Detail")+"');");
			if(typeof goOpenAction == "function") $.globalEval("goOpenAction('"+pageId+"');");
			else $.globalEval("openQuickTabPage(FormQueryString("+pageId+"Form),'"+pageId.replace("List","Detail")+"');");
		}
		else if(btnId == "Setting")
		{
			var gridId = $(this).parents('.section_wrap').find('.grid_area>div').prop("id");
			if(typeof gridId == "undefined") gridId = "gridbox";  //추후 수정 필요
			$.globalEval("go"+btnId+"('"+pageId+"','"+gridId+"');");
		}
		else $.globalEval("go"+btnId+"('"+pageId+"');");
	}).css("margin","2px");//.prop("title",buttonDesc=="null"?"":buttonDesc);

	//Excel과 Setting은 Disable에서도 보여야 한다.
	if(btnId == "Setting" || btnId == "Excel" || btnId == "Colsetting")
		btnObj.addClass("fShow");
	
	var wrap = "";
	if(isBasic == "Y")
	{
		wrap = "fb_group2";
		
		if(buttonId == "close")
		{
			wrap = "fb_group1";
		}
		else
		{
			btnObj.append("<span>"+buttonDesc+"</span>");
		}
	}
	else //드롭 다운 메뉴
	{
		wrap = "sfb_wrap";
		var showBtnObj = btnObj.clone().append("<span>"+buttonDesc+"</span><div class='fb_view'><span>더보기</span></div>");
		btnObj.append("<span>"+buttonDesc+"</span>");

		if($('.fb_group3 > a').length > 0) $('.fb_group3 > a').remove();

		showBtnObj.bind('click',function(){
			var selObj = $(this).parents('.fb_group3').find('.sfb_wrap');
			
			var clickObj = $(this).parent();
			var offset = clickObj.offset();
			var height = clickObj.outerHeight(true);
			//위치 설정 
			selObj.css({
				"left":offset.left,
				"top" :offset.top + height+3
			});

			if(selObj.is(':hidden')) selObj.show();
			else selObj.hide();

		});
		
		//$('.fb_group3').prepend(showBtnObj);
		
		if(btnType !="null")
			$('.function_box.'+btnType+":not('.manual')").find('.fb_group3').prepend(showBtnObj);	
		else
			$(".function_box:not('.manual')").find('.fb_group3').prepend(showBtnObj);	
		/* $('.fb_view').bind('click',function(){
			var selObj = $(this).parents('.fb_group3').find('.sfb_wrap');
			if(selObj.is(':hidden')) selObj.show();
			else selObj.hide();
		}); */
		
		if(!$('.fb_group3').next().is(".b_line")) $('.fb_group3').after("<div class='b_line'></div>");
	}

	if(btnType != "null")
	{
		if(buttonId == "close")
			$('.function_box.'+btnType+":not('.manual')").find('.'+wrap).append(btnObj);	
		else
			$('.function_box.'+btnType+":not('.manual')").find('.'+wrap).prepend(btnObj);	
	}
	else
	{		
		if(buttonId == "close")
			$(".function_box:not('.manual')").find('.'+wrap).append(btnObj);	
		else
			$(".function_box:not('.manual')").find('.'+wrap).prepend(btnObj);
	}
	
	//그룹 세팅(라인설정)
	if(isSetGroup == "Y" && isBasic != "Y") $(".b_"+buttonId).before( "<hr color='#eeeeee'>");

	//이미지 임의 세팅
	if(buttonImg != "null")
	{
		var imgUrl = $(".b_"+buttonId).css("background-image");	
		if(imgUrl == "none") imgUrl = 'url("http://'+serverName+':'+serverPort+contextPath+'/common/images/ma/usrbtn/b_save.png")';
		
		var imgUrlArr = imgUrl.split("/");
		$(".b_"+buttonId).css({
			"background-image":imgUrl.replace(imgUrlArr[imgUrlArr.length - 1], buttonImg+'")'),
			"background-size" : "21px",
			"opacity" : "0.77"
			}).hover(function(){
				$(this).css("background-position","21");
				$(this).animate({opacity:1});
			},function(){
				$(this).css("background-position","21");
				$(this).animate({opacity:0.77});
			});
		
	}

	if(typeof hideButton == "function") hideButton(buttonId);
}
</script>