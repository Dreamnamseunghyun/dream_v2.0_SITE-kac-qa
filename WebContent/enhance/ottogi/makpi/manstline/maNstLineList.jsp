<%--===========================================================================
무정지현황
author  kim21017
version $Id: maNstLineList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.ottogi.makpi.manstline.action.MaNstLineListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ page import="common.bean.User"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 무정지현황 -->
<title><bean:message key='MENU.EQWOCHART'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var goalGrid;			//무정지달성라인
var sumGrid;			//무정지현황(과별누계)
var dayGrid;			//일자별 가동현황 

function loadPage() 
{
    //수리일자 세팅
	maNstLineListForm.elements['maNstLineListDTO.filterStartDate'].value = getMinusDay(4);
	maNstLineListForm.elements['maNstLineListDTO.filterEndDate'].value   = getToday();
	<%--
	//부서정보 세팅
	maNstLineListForm.elements['maNstLineListDTO.filterDeptId'].value    = loginUser.filterDeptId;
	maNstLineListForm.elements['maNstLineListDTO.filterDeptDesc'].value  = loginUser.filterDeptDesc; --%>
	//무정지달성라인 그리드 초기화
	initGoalGrid(maNstLineListForm.elements['maNstLineListDTO.filterStartDate'].value,
			maNstLineListForm.elements['maNstLineListDTO.filterEndDate'].value);
 	//무정지현황(과별누계) 그리드 초기화
	initSumGrid(maNstLineListForm.elements['maNstLineListDTO.filterStartDate'].value,
			maNstLineListForm.elements['maNstLineListDTO.filterEndDate'].value);
 	
	//일자별 가동현황  그리드 초기화
	initDayGrid(maNstLineListForm.elements['maNstLineListDTO.filterStartDate'].value,
			maNstLineListForm.elements['maNstLineListDTO.filterEndDate'].value);
	
	goSearch(); 
}

//무정지달성라인 빼고 접기.
function foldList(){
	var filterObj = $(".list:not('.not_fold')");
	filterObj.find('.b_fold').removeClass('b_fold').addClass('b_unfold');

	filterObj.parents('.section_wrap').find('.article_box, .accordion_wrap').hide("fast", function(){
		if(typeof resizeTabFrame == "function") resizeTabFrame();
	 });
	
	filterObj.find('a').each(function(index){
		if(!$(this).is('.b_unfold,.b_fold,.b_close')) $(this).hide();
	});
}
/**
 * 무정지달성라인 그리드 초기화
 */
function initGoalGrid(fromDate,toDate)
{
	var days = getDayInterval(fromDate.replace(/\-/gi, ""),toDate.replace(/\-/gi, ""));
	var statusArr = ["P","C","R"];
	maNstLineListForm.elements['maNstLineListDTO.dateArrStr'].value = getDays(fromDate,toDate,days);
    goalGrid = new dhtmlXGridObject('goalgridbox');
    //goalGrid.enableTreeGridLines();
    //goalGrid.setImageSize(1,1);
    goalGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	goalGrid.setHeader("<bean:message key='LABEL.plant'/>,"+fromDate.substring(0,4)+" 목표"+getDaysName(fromDate,toDate,days, 3, 2));
	goalGrid.attachHeader("#rspan,#rspan"+get3Words(days,"가동라인"
																			  ,"무정지라인"
																			  ,"무정지율(%)"));
	goalGrid.setColumnIds("PLANT,PLANTRATE"+getDaysId(fromDate,toDate,days,statusArr));
	goalGrid.setInitWidths("200,70"+getWords(days,"70")+getWords(days,"70")+getWords(days,"70"));
	goalGrid.setColAlign("left,right"+getWords(days,"center")+getWords(days,"center")+getWords(days,"center"));
	goalGrid.setColTypes("ro,ro"+getWords(days,"ro")+getWords(days,"ro")+getWords(days,"ro"));
	//goalGrid.setColumnColor(getWeekendColor("DEPTDESC, GOAL,"+get3Days1(fromDate,toDate,days)));
	/* goalGrid.setColumnHidden(0,true);
	goalGrid.setColumnHidden(1,true);
	goalGrid.setColumnHidden(2,true);
	goalGrid.setColumnHidden(3,true);
	goalGrid.setColumnHidden(4,true); */
	goalGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(goalGrid,"goalgridbox"); });
	/* goalGrid.attachEvent("onRowDblClicked", function(id,ind){
		//수치면서 실행률이 아닌 값을 더블클릭 했을 때.
 		if(ind>5&&goalGrid.getColumnId(ind).substring(0,1)!='R'){
			var woDate = goalGrid.getColumnId(ind).replace(/\-/gi, "");
			woDate = woDate.substring(1,woDate.length);
			var status = goalGrid.getColumnId(ind).replace(/\-/gi, "");
			status = status.substring(0,1);
			if(status=="P") status = "";
			//값이 0 이상일 때
			if(getValueById(goalGrid,id,ind)>0){
				var popWidth = 1010;
				var popHeight = 640;
			    // pop up이 중앙에 위치하게 한다.
			    var TopPosition  = (screen.height/2 - popHeight/2);
			    var LeftPosition = (screen.width/2 - popWidth/2);

			    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
			              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
			    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
			    
				window.open('', "CHART_WO_LIST_POPUP", pos);
				
				var bottomForm = document.bottomForm;
				var param = "isDecoratorName=popupPage"+
							"&maWoResultMstrCommonDTO.strutsAction="+
							"&maWoResultMstrCommonDTO.filterStartDate="+woDate+
							"&maWoResultMstrCommonDTO.filterEndDate="+woDate+
							"&maWoResultMstrCommonDTO.filterWoStatus="+status+
							"&maWoResultMstrCommonDTO.filterDeptId="+getValueById(goalGrid,id,3)+
							"&maWoResultMstrCommonDTO.filterDeptDesc="+getValueById(goalGrid,id,5);
				
				//post 전송
				submitPost('maWoResultMstrList',param,'CHART_WO_LIST_POPUP');
// 				bottomForm.elements['isDecoratorName'].value = "";
			}else{
				alertMessage1('<bean:message key="MESSAGE.MSG0024"/>');
			}
		} 
	}); */
	goalGrid.init();
}

function get3Days(fromDate,toDate,days,statusArr){
	var str = "";
	var arr1 = toDate.split('-');

	toDate = arr1[0]+"-"+(arr1[1].substring(0,1)=="0"?arr1[1].substring(1,2):arr1[1])+"-"+(arr1[2].substring(0,1)=="0"?arr1[2].substring(1,2):arr1[2]);
	arr1 = toDate.split('-');

	var dat1 = new Date(arr1[0], arr1[1]-1, arr1[2]);
	for(var i=days; i>=0; i--){
		for(var j = 0; statusArr.length > j; j++)
		{
			str +=","+statusArr[j]+getMinusDay2(dat1,i);
		}	
		/* str +=","+statusArr[0]+getMinusDay2(dat1,i);
		str +=","+statusArr[1]+getMinusDay2(dat1,i);
		str +=","+statusArr[2]+getMinusDay2(dat1,i); */
	}
	return str;
}

/**
 * val1,val2,val3 문자열을 days수만큼 연속해서 반환
 */
function get3Words(days,val1,val2,val3){
	var str = "";
	for(var i=days; i>=0; i--){
		str +=","+val1;
		str +=","+val2;
		str +=","+val3;
	}
	return str;
}

function get2Words(days,val1,val2){
	var str = "";
	for(var i=days; i>=0; i--){
		str +=","+val1;
		str +=","+val2;
	}
	return str;
}

function get6Words(days,val1,val2,val3,val4,val5,val6){
	var str = "";
	for(var i=days; i>=0; i--){
		str +=","+val1;
		str +=","+val2;
		str +=","+val3;
		str +=","+val4;
		str +=","+val5;
		str +=","+val6;
	}
	return str;
}

/**
 *fromDate, toDate 사이 날짜를 3개씩 반환
 * 이페이지에서 만 사용...
 */
 function get3Days1(fromDate,toDate,days,statusArr){
		var str = "";
		var arr1 = toDate.split('-');

		toDate = arr1[0]+"-"+(arr1[1].substring(0,1)=="0"?arr1[1].substring(1,2):arr1[1])+"-"+(arr1[2].substring(0,1)=="0"?arr1[2].substring(1,2):arr1[2]);
		arr1 = toDate.split('-');

		var dat1 = new Date(arr1[0], arr1[1]-1, arr1[2]);
		for(var i=days; i>=0; i--){
			str +=","+getMinusDay2(dat1,i);
			str +=","+getMinusDay2(dat1,i);
			str +=","+getMinusDay2(dat1,i);
		}
		return str;
	}

function getDaysId(fromDate,toDate,days,statusArr){
	var str = "";
	var arr1 = toDate.split('-');

	toDate = arr1[0]+"-"+(arr1[1].substring(0,1)=="0"?arr1[1].substring(1,2):arr1[1])+"-"+(arr1[2].substring(0,1)=="0"?arr1[2].substring(1,2):arr1[2]);
	arr1 = toDate.split('-');

	var dat1 = new Date(arr1[0], arr1[1]-1, arr1[2]);
	for(var i=days; i>=0; i--){
		for(var j = 0; statusArr.length > j; j++)
		{
			str +=","+statusArr[j]+getMinusDay2(dat1,i);
		}	
		/* str +=","+statusArr[0]+getMinusDay2(dat1,i);
		str +=","+statusArr[1]+getMinusDay2(dat1,i);
		str +=","+statusArr[2]+getMinusDay2(dat1,i); */
	}
	return str;
}

function getDaysName(fromDate,toDate,days, rptCnt, colspanCnt)
{
	var str = "";
	var arr1 = toDate.split('-');

	toDate = arr1[0]+"-"+(arr1[1].substring(0,1)=="0"?arr1[1].substring(1,2):arr1[1])+"-"+(arr1[2].substring(0,1)=="0"?arr1[2].substring(1,2):arr1[2]);
	arr1 = toDate.split('-');

	var dat1 = new Date(arr1[0], arr1[1]-1, arr1[2]);
	if(typeof colspanCnt == "undefined") colspanCnt = 0;
	rptCnt = rptCnt - colspanCnt;
	
	for(var i=days; i>=0; i--){
		var dateArr = getMinusDay2(dat1,i).split("-");
		var dateStr = getMinusDay2(dat1,i).replace(/\-/gi, "");
		var month   = dateArr[1].substring(0,1)=="0"?dateArr[1].substring(1,2):dateArr[1];
		var day     = dateArr[2].substring(0,1)=="0"?dateArr[2].substring(1,2):dateArr[2];
		
		for(var k =0; rptCnt > k ; k++)
		{
			str +=","+month+"/"+day+"("+setComDay('"'+dateStr+'"')+")";	
			for(var j = 0; colspanCnt > j ;j++)
			{
				str +=",#cspan"; 
			}
		}
	}
	return str;
}

/**
 * fromDate와 toDate사이의 일자를 반환(format:,2/16(월),2/17(화))
 *  3개씩 반환
 * 이페이지에서만 사용..
 */
function get3Days2(fromDate,toDate,days,isColspan){
	var str = "";
	var arr1 = toDate.split('-');

	toDate = arr1[0]+"-"+(arr1[1].substring(0,1)=="0"?arr1[1].substring(1,2):arr1[1])+"-"+(arr1[2].substring(0,1)=="0"?arr1[2].substring(1,2):arr1[2]);
	arr1 = toDate.split('-');

	var dat1 = new Date(arr1[0], arr1[1]-1, arr1[2]);
	for(var i=days; i>=0; i--){
		var dateArr = getMinusDay2(dat1,i).split("-");
		var dateStr = getMinusDay2(dat1,i).replace(/\-/gi, "");
		var month   = dateArr[1].substring(0,1)=="0"?dateArr[1].substring(1,2):dateArr[1];
		var day     = dateArr[2].substring(0,1)=="0"?dateArr[2].substring(1,2):dateArr[2];
		
		str +=","+month+"/"+day+"("+setComDay('"'+dateStr+'"')+")";
		if(isColspan){
			str +=",#cspan"; 
	 		str +=",#cspan"; 
		}else{
			str +=","+month+"/"+day+"("+setComDay('"'+dateStr+'"')+")"; 
	 		str +=","+month+"/"+day+"("+setComDay('"'+dateStr+'"')+")"; 
		}
	}
	return str;
}

function get3Months(fromDate,toDate,statusArr)
{
	var str = "";
	var arr1 = fromDate.split('-');
	var arr2 = toDate.split('-');

	fromDate = arr1[0]+"-"+(arr1[1].substring(0,1)=="0"?arr1[1].substring(1,2):arr1[1])+"-"+(arr1[2].substring(0,1)=="0"?arr1[2].substring(1,2):arr1[2]);
	arr1 = fromDate.split('-');
	toDate = arr2[0]+"-"+(arr2[1].substring(0,1)=="0"?arr2[1].substring(1,2):arr2[1])+"-"+(arr2[2].substring(0,1)=="0"?arr2[2].substring(1,2):arr2[2]);
	arr2 = toDate.split('-');

	var fromDat = new Date(arr1[0], arr1[1], arr1[2]);
	var toDat = new Date(arr2[0], arr2[1], arr2[2]);
	
	//alert(fromDat.getFullYear()+"   "+fromDat.getDate()+ "    "+fromDat.getMonth());
	while(fromDat.getFullYear()+fromDat.getMonth() <= toDat.getFullYear()+toDat.getMonth())
	{
		for(var i = 0;statusArr.length > i; i++)
		{
			str +=","+statusArr[i]+fromDat.getFullYear()+"-"+(fromDat.getMonth() < 10? "0"+fromDat.getMonth(): fromDat.getMonth()); //전월무정지
		}
/* 		
		str +=","+statusArr[0]+fromDat.getFullYear()+"-"+(fromDat.getMonth() < 10? "0"+fromDat.getMonth(): fromDat.getMonth()); //전월무정지
		
		str +=","+statusArr[1]+fromDat.getFullYear()+"-"+(fromDat.getMonth() < 10? "0"+fromDat.getMonth(): fromDat.getMonth());
		str +=","+statusArr[2]+fromDat.getFullYear()+"-"+(fromDat.getMonth() < 10? "0"+fromDat.getMonth(): fromDat.getMonth());
		str +=","+statusArr[3]+fromDat.getFullYear()+"-"+(fromDat.getMonth() < 10? "0"+fromDat.getMonth(): fromDat.getMonth());
		
		str +=","+statusArr[4]+fromDat.getFullYear()+"-"+(fromDat.getMonth() < 10? "0"+fromDat.getMonth(): fromDat.getMonth()); //전월대비증감
		str +=","+statusArr[5]+fromDat.getFullYear()+"-"+(fromDat.getMonth() < 10? "0"+fromDat.getMonth(): fromDat.getMonth()); //목표대비증감
		 */
		fromDat.setMonth(fromDat.getMonth() + 1);
	}
	return str;
}

function getLastMonth(fromDate)
{
	var str = "";
	var arr1 = fromDate.split('-');

	fromDate = arr1[0]+"-"+(arr1[1].substring(0,1)=="0"?arr1[1].substring(1,2):arr1[1])+"-"+(arr1[2].substring(0,1)=="0"?arr1[2].substring(1,2):arr1[2]);
	arr1 = fromDate.split('-');

	var fromDat = new Date(arr1[0], arr1[1], arr1[2]);
	fromDat.setMonth(fromDat.getMonth() - 1);
	
	str = fromDat.getFullYear()+"-"+(fromDat.getMonth() < 10? "0"+fromDat.getMonth(): fromDat.getMonth()); //전월무정지
	//alert(fromDat.getFullYear()+"   "+fromDat.getDate()+ "    "+fromDat.getMonth());

	return str;
}

function get3MonthsName(fromDate,toDate,statusArr)
{
	var str = "";
	var arr1 = fromDate.split('-');
	var arr2 = toDate.split('-');

	fromDate = arr1[0]+"-"+(arr1[1].substring(0,1)=="0"?arr1[1].substring(1,2):arr1[1])+"-"+(arr1[2].substring(0,1)=="0"?arr1[2].substring(1,2):arr1[2]);
	arr1 = fromDate.split('-');
	toDate = arr2[0]+"-"+(arr2[1].substring(0,1)=="0"?arr2[1].substring(1,2):arr2[1])+"-"+(arr2[2].substring(0,1)=="0"?arr2[2].substring(1,2):arr2[2]);
	arr2 = toDate.split('-');

	var fromDat = new Date(arr1[0], arr1[1], arr1[2]);
	var toDat = new Date(arr2[0], arr2[1], arr2[2]);

	//alert(fromDat.getFullYear()+"   "+fromDat.getDate()+ "    "+fromDat.getMonth());
	while(fromDat.getFullYear()+fromDat.getMonth() <= toDat.getFullYear()+toDat.getMonth())
	{
		str +=","+fromDat.getFullYear()+"-"+(fromDat.getMonth()-1 < 10? "0"+(fromDat.getMonth()-1): fromDat.getMonth()-1);
		
		str +=","+fromDat.getFullYear()+"-"+(fromDat.getMonth() < 10? "0"+fromDat.getMonth(): fromDat.getMonth());
		str +=",#cspan"; 
 		str +=",#cspan"; 
		
 		str +=","+"전월대비증감";
 		str +=","+"목표대비증감";
 		
		fromDat.setMonth(fromDat.getMonth() + 1);
	}
	return str;
}

/**
 * 무정지현황(과별누계) 그리드 초기화
 */
function initSumGrid(fromDate,toDate)
{
	var days = getDayInterval(fromDate.replace(/\-/gi, ""),toDate.replace(/\-/gi, ""));
	var months = getMonthInterval(fromDate.replace(/\-/gi, ""),toDate.replace(/\-/gi, ""));

	var statusArr = ["L","P","C","R","MD","GD"];
	maNstLineListForm.elements['maNstLineListDTO.dateArrStr'].value = getMonths(fromDate,toDate);
    sumGrid = new dhtmlXGridObject('sumgridbox');
   // sumGrid.enableTreeGridLines();
   // sumGrid.setImageSize(1,1);
    sumGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	sumGrid.setHeader("공장명,과,구분,"+fromDate.substring(0,4)+" 목표"+get3MonthsName(fromDate,toDate,statusArr));
	sumGrid.attachHeader("#rspan,#rspan,#rspan,#rspan"+get6Words(months,"무정지율","가동라인"
																,"무정지라인","무정지율(%)"
																,"#rspan","#rspan"));
	sumGrid.setColumnIds("PLANT,DEPT,MPOPLINENO,GOAL"+get3Months(fromDate,toDate,statusArr));
	sumGrid.setInitWidths("100,150,150,80"+getWords(days,"70")+getWords(days,"70")+getWords(days,"70")+getWords(days,"70")+getWords(days,"70")+getWords(days,"70"));
	sumGrid.setColAlign("left,left,left,center"+getWords(days,"center")+getWords(days,"center")+getWords(days,"center")+getWords(days,"center")+getWords(days,"center")+getWords(days,"center"));
	sumGrid.setColTypes("ro,ro,ro,ro"+getWords(days,"ro")+getWords(days,"ro")+getWords(days,"ro")+getWords(days,"ro")+getWords(days,"ro")+getWords(days,"ro"));
	//sumGrid.setColumnColor(getWeekendColor("DEPTDESC, GOAL,"+get3Days1(fromDate,toDate,days)));
	/* sumGrid.setColumnHidden(0,true);
	sumGrid.setColumnHidden(1,true);
	sumGrid.setColumnHidden(2,true);
	sumGrid.setColumnHidden(3,true);
	sumGrid.setColumnHidden(4,true); */
	sumGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(sumGrid,"goalgridbox");setRowSpan(sumGrid,'PLANT');setRowSpan(sumGrid,'DEPT'); });
	sumGrid.attachEvent("onRowDblClicked", function(id,ind){
		//수치면서 실행률이 아닌 값을 더블클릭 했을 때.
/* 		if(ind>5&&sumGrid.getColumnId(ind).substring(0,1)!='R'){
			var woDate = sumGrid.getColumnId(ind).replace(/\-/gi, "");
			woDate = woDate.substring(1,woDate.length);
			var status = sumGrid.getColumnId(ind).replace(/\-/gi, "");
			status = status.substring(0,1);
			if(status=="P") status = "";
			//값이 0 이상일 때
			if(getValueById(sumGrid,id,ind)>0){
				var popWidth = 1010;
				var popHeight = 640;
			    // pop up이 중앙에 위치하게 한다.
			    var TopPosition  = (screen.height/2 - popHeight/2);
			    var LeftPosition = (screen.width/2 - popWidth/2);

			    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
			              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
			    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
			    
				window.open('', "CHART_WO_LIST_POPUP", pos);
				
				var bottomForm = document.bottomForm;
				var param = "isDecoratorName=popupPage"+
							"&maWoResultMstrCommonDTO.strutsAction="+
							"&maWoResultMstrCommonDTO.filterStartDate="+woDate+
							"&maWoResultMstrCommonDTO.filterEndDate="+woDate+
							"&maWoResultMstrCommonDTO.filterWoStatus="+status+
							"&maWoResultMstrCommonDTO.filterDeptId="+getValueById(sumGrid,id,3)+
							"&maWoResultMstrCommonDTO.filterDeptDesc="+getValueById(sumGrid,id,5);
				
				//post 전송
				submitPost('maWoResultMstrList',param,'CHART_WO_LIST_POPUP');
// 				bottomForm.elements['isDecoratorName'].value = "";
			}else{
				alertMessage1('<bean:message key="MESSAGE.MSG0024"/>');
			}
		} */
	});
	sumGrid.init();
}

function setNoRowColors(_grid, _columnId, _value, _color)
{
	if(typeof _color == "undefined") _color = "#dfdfdf";
	for(var i = 0; _grid.getRowsNum() > i; i++)
	{ 
		var rowValue = getValueById(_grid, _grid.getRowId(i), _columnId);
		if(rowValue != _value)
		{
			_grid.setRowColor(_grid.getRowId(i),_color);
		}
	}
}

/**
 * 일자별 가동현황  그리드 초기화
 */
function initDayGrid(fromDate,toDate)
{
	var days = getDayInterval(fromDate.replace(/\-/gi, ""),toDate.replace(/\-/gi, ""));
    maNstLineListForm.elements['maNstLineListDTO.dateArrStr'].value = getDays(fromDate,toDate,days);
    var statusArr = ["N","T"];
    
    dayGrid = new dhtmlXGridObject('daygridbox');
    dayGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    //goalGrid.setHeader("<bean:message key='LABEL.dept'/>,목표"+getDaysName(fromDate,toDate,days, 3, 2));
    
	//dayGrid.setHeader(",공장명,과,구분,목표,전달"+getDays2(fromDate,toDate,days));
	dayGrid.setHeader(",공장명,과,구분,"+fromDate.substring(0,4)+"목표,"+getLastMonth(fromDate)+getDaysName(fromDate,toDate,days, 2, 1));//getDaysId(fromDate,toDate,days,statusArr)
	//dayGrid.setColumnIds("GROUPID,PLANT,DEPT,POPLINENO,GOAL,LASTRATE"+getDays(fromDate,toDate,days));
	dayGrid.attachHeader("#rspan,#rspan,#rspan,#rspan,#rspan,무정지율"+get2Words(days,"가동","무정지"));
	dayGrid.setColumnIds("GROUPID,PLANT,DEPT,POPLINENO,GOAL,LASTRATE"+getDaysId(fromDate,toDate,days,statusArr));
	dayGrid.setInitWidths("100,100,150,150,80,80"+getWords(days,"50")+getWords(days,"50"));
	dayGrid.setColAlign("left,left,left,left,center,center"+getWords(days,"center")+getWords(days,"center"));
	dayGrid.setColTypes("ro,ro,ro,ro,ro,ro"+getWords(days,"ro")+getWords(days,"ro"));
	//dayGrid.setColumnColor(getWeekendColor("PMTYPEDESC,PMSTATUS,PMTYPE,PMSCHEDSTATUS"+getDays(fromDate,toDate,days)));
 	dayGrid.setColumnHidden(0,true);
 	/*	dayGrid.setColumnHidden(1,true);
	dayGrid.setColumnHidden(2,true);
	dayGrid.setColumnHidden(3,true);
	dayGrid.setColumnHidden(4,true); */
	dayGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"daygridbox"); setNoRowColors(grdObj, "GROUPID", "0000");setRowSpan(grdObj,'PLANT');setRowSpan(grdObj,'DEPT'); });
	//dayGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"daygridbox");});
	/* dayGrid.attachEvent("onRowDblClicked", function(id,ind){
		if(ind>3&&getValueById(dayGrid, dayGrid.getRowId(id-1), dayGrid.getColumnId(1))!='completeRate'){
			var woDate = dayGrid.getColumnId(ind).replace(/\-/gi, "");
			var pmType = getValueById(dayGrid, dayGrid.getRowId(id-1), dayGrid.getColumnId(0));
			//작업상태 코드 
			var status = "";
			if(getValueById(dayGrid, dayGrid.getRowId(id-1), dayGrid.getColumnId(1))=="result")status="C";
			
			//값이 0 이상일 때
			if(getValueById(dayGrid, dayGrid.getRowId(id-1), dayGrid.getColumnId(ind))>0){
				var popWidth = 1010;
				var popHeight = 640;
			    // pop up이 중앙에 위치하게 한다.
			    var TopPosition  = (screen.height/2 - popHeight/2);
			    var LeftPosition = (screen.width/2 - popWidth/2);

			    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
			              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
			    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
			    
				window.open('', "CHART_WO_LIST_POPUP", pos);
				
				var bottomForm = document.bottomForm;
				var param = "isDecoratorName=popupPage"+
							"&maWoResultMstrCommonDTO.strutsAction="+
							"&maWoResultMstrCommonDTO.filterStartDate="+woDate+
							"&maWoResultMstrCommonDTO.filterEndDate="+woDate+
							"&maWoResultMstrCommonDTO.filterPmTypeId="+pmType+
							"&maWoResultMstrCommonDTO.filterWoStatus="+status+
							"&maWoResultMstrCommonDTO.filterDeptId="+maNstLineListForm.elements['maNstLineListDTO.deptId'].value+
							"&maWoResultMstrCommonDTO.filterDeptDesc="+maNstLineListForm.elements['maNstLineListDTO.deptDesc'].value;
				//post 전송
				submitPost('maWoResultMstrList',param,'CHART_WO_LIST_POPUP');
// 				bottomForm.elements['isDecoratorName'].value = "";
			}else{
				alertMessage1('<bean:message key="MESSAGE.MSG0024"/>');
			}
		}
	}); */
	dayGrid.init();
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 무정지달성라인 그리드에 셋팅한다.
 */
function findWoGridList()
{
    var url = contextPath + "/maNstLineList.do";
    maNstLineListForm.elements['strutsAction'].value = '<%=MaNstLineListAction.LINE_GOAL_FIND%>';

    goalGrid.clearAll();
    setLoading("goalgridbox");
    //무정지달성라인 그리드 초기화
    initGoalGrid(maNstLineListForm.elements['maNstLineListDTO.filterStartDate'].value,maNstLineListForm.elements['maNstLineListDTO.filterEndDate'].value);
    
    $.post(url,FormQueryString(maNstLineListForm), function(_data){
    	//조회 후 findPmGridList 메서드 실행
    	goalGrid.parse(_data,findPmGridList,"js");
    	//goalGrid.parse(_data,"js");
    });
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 무정지현황(과별누계) 그리드에 셋팅한다.
 */
function findPmGridList()
{
    var url = contextPath + "/maNstLineList.do";
    maNstLineListForm.elements['strutsAction'].value = '<%=MaNstLineListAction.LINE_SUM_FIND%>';

    sumGrid.clearAll();
    setLoading("sumgridbox");
    //무정지현황(과별누계) 그리드 초기화
    initSumGrid(maNstLineListForm.elements['maNstLineListDTO.filterStartDate'].value,maNstLineListForm.elements['maNstLineListDTO.filterEndDate'].value);
    
    $.post(url,FormQueryString(maNstLineListForm), function(_data){
    	//조회 후 findPtGridList 메서드 실행
    	sumGrid.parse(_data,findPtGridList,"js");
    	//sumGrid.parse(_data,"js");
    });
}
/**
 * 현재 셋팅된 조건으로 값을 조회하여 일자별 가동현황  그리드에 셋팅한다.
 */
function findPtGridList()
{
    var url = contextPath + "/maNstLineList.do";
    maNstLineListForm.elements['strutsAction'].value = '<%=MaNstLineListAction.LINE_DAY_FIND%>';

    dayGrid.clearAll();
    setLoading("daygridbox");
    //일자별 가동현황  그리드 초기화
    initDayGrid(maNstLineListForm.elements['maNstLineListDTO.filterStartDate'].value,maNstLineListForm.elements['maNstLineListDTO.filterEndDate'].value);
    
    $.post(url,FormQueryString(maNstLineListForm), function(_data){
    	//조회 후 findUsePtGridList 메서드 실행
    	dayGrid.parse(_data,"js");
    });
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	//validation
	if(checkRequireValue("maNstLineListDTO.filterStartDate","<bean:message key='LABEL.overhaulDate'/>")) return;
	if(checkRequireValue("maNstLineListDTO.filterEndDate","<bean:message key='LABEL.overhaulDate'/>")) return;
	if(checkTwoDate(maNstLineListForm.elements['maNstLineListDTO.filterStartDate'],
			maNstLineListForm.elements['maNstLineListDTO.filterEndDate'])) return;
	//if(checkRequireValue("maNstLineListDTO.filterDeptDesc","<bean:message key='LABEL.manageDept'/>")) return;
	
	//검색 기간 제한 
	var days = getDayInterval(maNstLineListForm.elements['maNstLineListDTO.filterStartDate'].value.replace(/\-/gi, ""),
			maNstLineListForm.elements['maNstLineListDTO.filterEndDate'].value.replace(/\-/gi, ""));
	/* if(days>30){
		alertMessage1("<bean:message key='MESSAGE.MSG0011'/>");
		return;
	} */

	//maNstLineListForm.elements['maNstLineListDTO.deptId'].value = maNstLineListForm.elements['maNstLineListDTO.filterDeptId'].value;
	//maNstLineListForm.elements['maNstLineListDTO.deptDesc'].value = maNstLineListForm.elements['maNstLineListDTO.filterDeptDesc'].value;
	
    findWoGridList();
}
/**
 * 주말 row 색 변경.
 */
function getWeekendColor(str){
	var strArr = str.split(",");
	str = "";
	for(var i=0; i<strArr.length;i++){
		var day = strArr[i].replace(/\-/gi, "");
		//일요일
		if(new Date(day.substring(0, 4), day.substring(4, 6) - 1, day.substring(6)).getDay()==0){
			str +=",#f8f8f8";
		}
		//토요일
		else if(new Date(day.substring(0, 4), day.substring(4, 6) - 1, day.substring(6)).getDay()==6){
			str +=",#f8f8f8";
		}else{
			str +=",";
		}
	}
	
	str = str.substring(1,str.length);
	return str;
}

/**
 * 전체작업리스트 엑셀 다운
 */
 function goWoExcel()
 {
 	excelAction(goalGrid);
 } 
/**
 * 예방작업 엑셀 다운
 */
 function goPmExcel()
 {
 	excelAction(sumGrid);
 } 
/**
 * 일자별 가동현황  엑셀 다운
 */
 function goPtExcel()
 {
 	excelAction(dayGrid);
 } 
/**
 * 부품사용 엑셀 다운
 */
 function goUsePtExcel()
 {
 	excelAction(usePtGrid);
 } 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maNstLineList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maNstLineListDTO.filterDeptId"/>
<html:hidden property="maNstLineListDTO.deptId"/>
<html:hidden property="maNstLineListDTO.deptDesc"/>
<html:hidden property="maNstLineListDTO.dateArrStr"/>
	<!-- searchbox 박스 Line -->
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
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="form_box">
				<!-- 담당부서 -->
<%-- 				<div class="field">
					<label class="check"><bean:message key="LABEL.manageDept"/></label>
					<div class="input_box">
						<html:text property="maNstLineListDTO.filterDeptDesc" tabindex="10"
									onblur="valDeptDesc('maNstLineListDTO.filterDeptId','','maNstLineListDTO.filterDeptDesc', true);"/>
						<p class="open_spop"><a href="javascript:lovDept('maNstLineListDTO.filterDeptId', '', 'maNstLineListDTO.filterDeptDesc');"><span>조회</span></a></p>
					</div>
				</div> --%>
				<!-- 수리일자 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.date"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="maNstLineListDTO.filterStartDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="maNstLineListDTO.filterEndDate" tabindex="30" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
			</div>
		</div><!--article_box end-->
	</div> <!--  end section_wrap -->
		
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx">무정지달성라인</div>
			</div>
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goWoExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="goalgridbox" style="width:100%; height:200px; background-color:white;"></div>
			</div> 	
		</div>
	</div> <!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx">무정지현황(과별누계)</div>
			</div>
			<div class="function_box">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goPmExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>

			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="sumgridbox" style="width:100%; height:383px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx">일자별가동현황</div>
			</div>
			<div class="function_box">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goPmExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="daygridbox" style="width:100%; height:613px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>