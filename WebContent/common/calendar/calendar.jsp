<%--===========================================================================
Calendar
author  ssong
version $Id: calendar.jsp,v 1.2 2013/11/01 02:08:36 hiimkkm Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<HEAD>
<!-- Calendar -->
<TITLE></TITLE> 
</head>
<script>
var gdCurDate = new Date();
var giYear = gdCurDate.getFullYear();
var giMonth = gdCurDate.getMonth()+1;
var giDay = gdCurDate.getDate();

//alert(gdCurDate.getHours());
//alert(gdCurDate.getMinutes());


var curYear,curMonth, clickObj;
function setCalYear(mYear)
{
	if(typeof mYear == "undefined")
	{
		curYear = giYear;
		curMonth = giMonth;
		mYear = 0;
	}
	curYear = curYear + mYear;
	var startYear = curYear - 5;
	var lastYear  = curYear + 5;
	
	$('#monthPicker').find(".ui-datepicker-year").text(curYear);
	$('#monthPicker').find('.ui-state-default').each(function(index){
		if(curYear+$(this).text() == giYear+""+giMonth) $(this).addClass("ui-state-highlight");
		else $(this).removeClass("ui-state-highlight");
	});

	$('#yearPicker').find(".ui-datepicker-year").text(startYear+" - "+lastYear);
	$('#yearPicker').find('.ui-state-default').each(function(index){

		$(this).text(startYear + index);

		if(startYear + index == giYear) $(this).addClass("ui-state-highlight");
		else $(this).removeClass("ui-state-highlight");
		
	});
}

function setAmpm(type)
{
	var sTime;
	
	if(type == "AM")
	{
		sTime = 0;
	}	
	else if(type == "PM")
	{
		sTime = 12;
	}
	
	$('.hours').find('a').each(function(e){
		var txtTime = e + sTime;
		
		if(txtTime == gdCurDate.getHours()) $(this).addClass("ui-state-highlight");
		else $(this).removeClass("ui-state-highlight");
			
		if(txtTime < 10) txtTime = "0"+txtTime;
		
		$(this).text(txtTime);
	});
}

function setTime()
{
	//var timePickerTitle = giYear+"년"+giMonth+"월"+giDay+"일";
	var timePickerTitle = "시간";
	var hours = gdCurDate.getHours() < 10?"0"+gdCurDate.getHours():gdCurDate.getHours();
	var mimutes = gdCurDate.getMinutes();
	
	$('.timePicker_title').text(timePickerTitle);
	
	if(gdCurDate.getHours() >= 12)
	{
		$('.pm').addClass("ui-state-highlight");
		$('.am').removeClass("ui-state-highlight");
		
		setAmpm("PM");
	}
	else
	{
		$('.am').addClass("ui-state-highlight");
		$('.pm').removeClass("ui-state-highlight");
		
		setAmpm("AM");
	}
	
	$('.hours').find('a').each(function(idx){
		if(hours == $(this).text())
		{
			$(this).addClass("ui-state-highlight");
		}
		else
		{
			$(this).removeClass("ui-state-highlight");
		}
	});
	
	$('.minutes').find('a').each(function(idx){
		if(mimutes == $(this).text())
		{
			$(this).addClass("ui-state-highlight");
		}
		else
		{
			$(this).removeClass("ui-state-highlight");
		}
	});
	
	
	if($('.minutes').find('.ui-state-highlight').length == 0)
	{
		var mimutes = gdCurDate.getMinutes();
		do
		{
			mimutes = mimutes - 1;
		}while(mimutes%5 != 0);

		$('.minutes').find('a').each(function(idx)
	    {
			if(mimutes == $(this).text()) $(this).addClass("ui-state-highlight");
		});
	}
	
	$('.ampm').find('a').on("click", function(e){
		$('.ampm').find('a').removeClass("ui-state-highlight");
		
		$(this).addClass("ui-state-highlight");
		
		var sTime;
		if($(this).is('.am'))
		{
			setAmpm("AM");
		}
		else
		{
			setAmpm("PM");
		}
	});
	
}

$( document ).ready(function() {

	setCalYear();

	$('.ui-datepicker-prev').on("click",function(e){

		if($(this).parents('#monthPicker').length == 1)
		{
			setCalYear(-1);
		}
		else
		{
			setCalYear(-12);
		}
	});
	
	$('.ui-datepicker-next').on("click",function(e){

		if($(this).parents('#monthPicker').length == 1)
		{
			setCalYear(1);
		}
		else
		{
			setCalYear(12);
		}
	});

	//year open 설정
	$('.open_year_calendar').on("click",function(e){
		
		setCalYear(); //달력리셋
		$('#monthPicker').hide();
		$('#timePicker').hide();
		$('#yearPicker').show();

		clickObj = $(this).prev();
		var offset = clickObj.offset();
		var height = clickObj.outerHeight(true);
		//위치 설정 
		$('#yearPicker').css({
			"left":offset.left,
			"top" :offset.top + height
		});
		
	});
	
	//month open 설정
	$('.open_mon_calendar').on("click",function(e){
		
		setCalYear(); //달력리셋
		$('#yearPicker').hide();
		$('#timePicker').hide();
		$('#monthPicker').show();

		clickObj = $(this).prev();
		var offset = clickObj.offset();
		var height = clickObj.outerHeight(true);
		//위치 설정 
		$('#monthPicker').css({
			"left":offset.left,
			"top" :offset.top + height
		});
		
	});
	
	$('.open_time').on("click",function(e){
		setTime();

		$('#monthPicker').hide();
		$('#yearPicker').hide();
		$('#timePicker').show();

		clickObj = $(this).prev();
		var offset = clickObj.offset();
		var height = clickObj.outerHeight(true);
		var left, top;
		//오른쪽 화면 밖으로 밀려나가는거 방지  
		if($( document ).width()- offset.left < 340)
		{
			left = $( document ).width() - 350;
		}
		else left = offset.left;
		top = offset.top + height;
		
		//alert($(document).height() + "   "+$(document).height() +"   "+ top+"     결론 탑:"+($(document).height() - 290)); //286


		var docHeight; //문서 높이 계산
		if(parent)
		{
			if(parent.$('#tabFrameTAB\\.'+currentPageId).length != 0)
			{
				docHeight = parent.$('#tabFrameTAB\\.'+currentPageId).height();
			}
		}
		else docHeight = $(document).height();

		if(docHeight - top < 100 ) //아래로 숨지 않도록...
		{
			top = docHeight - 130;
		} 
		
		//위치 설정 
		$('#timePicker').css({
			"left":left,
			"top" :top
		});
		
	}).prev().on("keyup",function(e){
		timeFormat(this, e);
	}).on("keydown",function(e){
		onlyNumberInput(e);
	}).on("blur",function(e){
		validTime(this);
	})
	
	//바탕화면 클릭하면 창 닫기
	$(document).on("click", function(e){
		//alert($(e.target).prop("class") +"   "+$(e.target).is('.open_year_calendar,.ui-icon'));
		if(!$(e.target).is('.open_year_calendar,.ui-icon,.open_mon_calendar,.open_time'))
		{
			if(!$('#yearPicker').is(':hidden')) $('#yearPicker').hide();
			
			if(!$('#monthPicker').is(':hidden')) $('#monthPicker').hide();
			
			if(!$('#timePicker').is(':hidden') && !$('#timePicker').is(':hover')){
				$('#timePicker').hide();
			}
		}
	});

	//월, 년 클릭하면 입력
	$('.ui-state-default').on({"click":function(e){
		if(clickObj)
		{
			if($(this).parents('#monthPicker').length == 1)
			{
				var mon = $(e.target).text().length == 1?"0"+$(e.target).text():$(e.target).text()
				clickObj.val(curYear+"-"+mon);	
				
				if(typeof afterSetMonth == "function") afterSetMonth(clickObj.attr("name"));
			}
			else if($(this).parents('#yearPicker').length == 1)
			{
				clickObj.val($(e.target).text());	
				
				if(typeof afterSetYear == "function") afterSetYear(clickObj.attr("name"));
			}
			else if($(this).parents('#timePicker').length == 1)
			{
/* 				var hours = $('.hours').find(".ui-state-highlight").text();
				var minutes = $('.minutes').find(".ui-state-highlight").text();
				
				clickObj.val(hours+":"+minutes);	
	
				if(typeof afterSetTime == "function") afterSetTime(clickObj.attr("name"));
				if($(this).parents('.minutes').length == 1) $('#timePicker').hide(); */
				
			}
		}
	}
/* 	"dblclick":function(e){
		if(clickObj)
		{
			if($(this).parents('#timePicker').length == 1)
			{
				var hours = $('.hours').find(".ui-state-highlight").text();
				var minutes = $('.minutes').find(".ui-state-highlight").text();
				
				clickObj.val(hours+":"+minutes);	
				
				$('#timePicker').hide();
			}
		}
	} */
	});
	
	$('.hours').find('a').on("click", function(e){
		$('.hours').find('a').removeClass("ui-state-highlight");
		
		$(this).addClass("ui-state-highlight");
		
		var hours = $('.hours').find(".ui-state-highlight").text();
		var minutes = $('.minutes').find(".ui-state-highlight").text();

		clickObj.val(hours+":"+minutes);	
		if(curPageUpdate) getTopPage().updateArray[currentPageId] = "TIME";
		if(typeof afterSetTime == "function") afterSetTime(clickObj.attr("name"));
	});
	
	$('.minutes').find('a').on("click", function(e){ //분을 선택하면 
		$('.minutes').find('a').removeClass("ui-state-highlight");  //다른 분들의 선택을 없애고..
		
		$(this).addClass("ui-state-highlight"); //선택한 분을 하이라이트 시킨다.
		
		var hours = $('.hours').find(".ui-state-highlight").text(); //하이라이트된 시간과
		var minutes = $('.minutes').find(".ui-state-highlight").text(); //분을 추출해서...

		clickObj.val(hours+":"+minutes);	//선택된 OBJ(input)에 넣는다.

		if(curPageUpdate) getTopPage().updateArray[currentPageId] = "DATE"; //update page이면 update sign을 넣는다.
		if(typeof afterSetTime == "function") afterSetTime(clickObj.attr("name")); // 입력후 afterSetTime을 호출한다. callback
		$('#timePicker').hide(); //분을 선택하면 닫는다.
	});
});

</script>
<body>

<div id="monthPicker" class="ui-datepicker ui-widget ui-widget-content ui-helper-clearfix ui-corner-all" style="left: 400px; top: 178px; width:240px; display:none; position: absolute; z-index: 5000;">
	<div class="ui-datepicker-group">
		<div class="ui-datepicker-header ui-widget-header ui-helper-clearfix ui-corner-left">
			<a title="Prev" class="ui-datepicker-prev ui-corner-all" data-event="click" data-handler="prev"><span class="ui-icon ui-icon-circle-triangle-w">Prev</span></a>
			<div class="ui-datepicker-title"><span class="ui-datepicker-year"></span></div>
			<a title="Next" class="ui-datepicker-next ui-corner-all" data-event="click" data-handler="next"><span class="ui-icon ui-icon-circle-triangle-e">Next</span></a>
		</div>
		<table class="ui-monthyearpicker-calendar">
			<tbody>
				<tr>
					<td class=" " data-event="click"><a class="ui-state-default" >1</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >2</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >3</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >4</a></td>
				</tr>
				<tr>
					<td class=" " data-event="click"><a class="ui-state-default" >5</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >6</a></td>
					<td class=" " data-event="click"><a class="ui-state-default ui-state-highlight" >7</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >8</a></td>
				</tr>
				<tr>
					<td class=" " data-event="click"><a class="ui-state-default" >9</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >10</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >11</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >12</a></td>
				</tr>
			</tbody>
		</table>
	</div>
</div>

<div id="yearPicker" class="ui-datepicker ui-widget ui-widget-content ui-helper-clearfix ui-corner-all" style="left: 700px; top: 178px; width:240px; display:none; position: absolute; z-index: 5000;">
	<div class="ui-datepicker-group">
		<div class="ui-datepicker-header ui-widget-header ui-helper-clearfix ui-corner-left">
			<a title="Prev" class="ui-datepicker-prev ui-corner-all" data-event="click" data-handler="prev"><span class="ui-icon ui-icon-circle-triangle-w">Prev</span></a>
			<div class="ui-datepicker-title"><span class="ui-datepicker-year">2011년-2022년</span></div>
			<a title="Next" class="ui-datepicker-next ui-corner-all" data-event="click" data-handler="next"><span class="ui-icon ui-icon-circle-triangle-e">Next</span></a>
		</div>
		<table class="ui-monthyearpicker-calendar">
			<tbody>
				<tr>
					<td class=" " data-event="click"><a class="ui-state-default" >2011</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >2012</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >2013</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >2014</a></td>
				</tr>
				<tr>
					<td class=" " data-event="click"><a class="ui-state-default" >2015</a></td>
					<td class=" " data-event="click"><a class="ui-state-default ui-state-highlight" >2016</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >2017</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >2018</a></td>
				</tr>
				<tr>
					<td class=" " data-event="click"><a class="ui-state-default" >2019</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >2020</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >2021</a></td>
					<td class=" " data-event="click"><a class="ui-state-default" >2022</a></td>
				</tr>
			</tbody>
		</table>
	</div>
</div>

<div id="timePicker" class="ui-datepicker ui-widget ui-widget-content ui-helper-clearfix ui-corner-all" id="ui-datepicker-div" style="left: 300px; top: 178px; width:330px; display: none; position: absolute; z-index: 5000;">
	<div class="ui-datepicker-group">
		<div class="tb_ampm">
			<table class="ui-timepicker-calendar ampm" cellspacing="0">
				<tbody>
					<tr>
						<td class=" " data-event="click"><a class="ui-state-default am" ><bean:message key="LABEL.morning"/></a></td>
						<td class=" " data-event="click"><a class="ui-state-default pm ui-state-highlight" ><bean:message key="LABEL.night"/></a></td>
					</tr>
				</tbody>
			</table>
		</div>
		<div class="tb_hours">
			<table class="ui-timepicker-calendar hours">
				<tbody>
					<tr>
						<td class=" " data-event="click"><a class="ui-state-default" >13</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >14</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >15</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >16</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >17</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >18</a></td>
						<td class=" " data-event="click"><a class="ui-state-default  ui-state-highlight" >19</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >20</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >21</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >22</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >23</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >24</a></td>
					</tr>
				</tbody>
			</table>
		</div>
		<div class="tb_minutes">
			<table class="ui-timepicker-calendar minutes">
				<tbody>
					<tr>
						<td class=" " data-event="click"><a class="ui-state-default" >00</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >05</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >10</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >15</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >20</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >25</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >30</a></td>
						<td class=" " data-event="click"><a class="ui-state-default  ui-state-highlight" >35</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >40</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >45</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >50</a></td>
						<td class=" " data-event="click"><a class="ui-state-default" >55</a></td>
					</tr>
				</tbody>
			</table>
		</div>
	</div>
</div>
</body> 
</html>
