<%--===========================================================================
Dashboard - 목록
author  kim21017
version $Id: maDbList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.main.action.MaDbListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%
	session.setAttribute("noticeDiplayed","Y");
%>
<html>
<head>
<!-- Notice -->
<title><bean:message key='LABEL.notice'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

//그리드명
var myGrid;
var myGrid2;
var myGrid3;
var myGrid4;
var myGrid5;
var myGrid6;
var isAction = '';

function loadPage() 
{
    if(loginUser.eqLocId!='null' && loginUser.eqLocId!=null && ''!=loginUser.eqLocId){
    	isAction = 'goSearch';
	}
    initGrid();
	initGrid2();
	initGrid3();
	initGrid4();
	initGrid5();
	initGrid6();
}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	myGrid.attachEvent("onXLE",function(grdObj,count){setCounter(grdObj,"gridbox")});
	myGrid.attachEvent("onRowDblClicked",function(rowId, columnId){
		goOpen();
	});
	
	myGrid.init();
	setHeader(myGrid, "gridbox", "goSearch"); // grid, grid id
}

function initGrid2()
{
	myGrid2 = new dhtmlXGridObject('gridbox2');
	myGrid2.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	myGrid2.attachEvent("onXLE",function(grdObj,count){setCounter(grdObj,"gridbox2")});
	myGrid2.attachEvent("onRowDblClicked",function(rowId, columnId){
		goOpen2();
	});
	
	myGrid2.init();
	setHeader(myGrid2, "gridbox2", "goSearch2"); // grid, grid id
}

function initGrid3()
{
	myGrid3 = new dhtmlXGridObject('gridbox3');
	myGrid3.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	myGrid3.attachEvent("onXLE",function(grdObj,count){setCounter(grdObj,"gridbox3")});
	myGrid3.attachEvent("onRowDblClicked",function(rowId, columnId){
		goOpen3();
	});
	
	myGrid3.init();
	setHeader(myGrid3, "gridbox3", "goSearch3"); // grid, grid id
}

function initGrid4()
{
	myGrid4 = new dhtmlXGridObject('gridbox4');
	myGrid4.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	myGrid4.attachEvent("onXLE",function(grdObj,count){setCounter(grdObj,"gridbox4")});
	myGrid4.attachEvent("onRowDblClicked",function(rowId, columnId){
		goOpen4();
	});
	
	myGrid4.init();
	setHeader(myGrid4, "gridbox4", "goSearch4"); // grid, grid id
}

function initGrid5()
{
	myGrid5 = new dhtmlXGridObject('gridbox5');
	myGrid5.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	myGrid5.attachEvent("onXLE",function(grdObj,count){setCounter(grdObj,"gridbox5")});
	myGrid5.attachEvent("onRowDblClicked",function(rowId, columnId){
		goOpen5();
	});
	
	myGrid5.init();
	setHeader(myGrid5, "gridbox5", "goSearch5"); // grid, grid id
}

function initGrid6()
{
	myGrid6 = new dhtmlXGridObject('gridbox6');
	myGrid6.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	myGrid6.attachEvent("onXLE",function(grdObj,count){setCounter(grdObj,"gridbox6")});
	myGrid6.attachEvent("onRowDblClicked",function(rowId, columnId){
		goOpen6();
	});
	
	myGrid6.init();
	setHeader(myGrid6, "gridbox6", "goSearch6"); // grid, grid id
}

function goSearch()
{
    findGridList('Search');   
}

function goSearch2()
{
    findGridList2('Search');   
}

function goSearch3()
{
    findGridList3('Search');   
}

function goSearch4()
{
    findGridList4('Search');   
}

function goSearch5()
{
    findGridList5('Search');   
}

function goSearch6()
{
    findGridList6('Search');   
}

function findGridList(sheetAction)
{
    var url = contextPath + "/maDbList.do";
    maDbListForm.elements['strutsAction'].value = '<%=MaDbListAction.DASHBOARD_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maDbListForm), "TYPE");
}

function findGridList2(sheetAction)
{
    var url = contextPath + "/maDbList.do";
    maDbListForm.elements['strutsAction'].value = '<%=MaDbListAction.DASHBOARD_LIST_FIND2%>';

    doGridAction(sheetAction, myGrid2, "gridbox2", url, FormQueryString(maDbListForm), "TYPE");
}

function findGridList3(sheetAction)
{
    var url = contextPath + "/maDbList.do";
    maDbListForm.elements['strutsAction'].value = '<%=MaDbListAction.DASHBOARD_LIST_FIND3%>';

    doGridAction(sheetAction, myGrid3, "gridbox3", url, FormQueryString(maDbListForm), "TYPE");
}

function findGridList4(sheetAction)
{
    var url = contextPath + "/maDbList.do";
    maDbListForm.elements['strutsAction'].value = '<%=MaDbListAction.DASHBOARD_LIST_FIND4%>';

    doGridAction(sheetAction, myGrid4, "gridbox4", url, FormQueryString(maDbListForm), "TYPE");
}

function findGridList5(sheetAction)
{
    var url = contextPath + "/maDbList.do";
    maDbListForm.elements['strutsAction'].value = '<%=MaDbListAction.DASHBOARD_LIST_FIND5%>';

    doGridAction(sheetAction, myGrid5, "gridbox5", url, FormQueryString(maDbListForm), "TYPE");
}

function findGridList6(sheetAction)
{
    var url = contextPath + "/maDbList.do";
    maDbListForm.elements['strutsAction'].value = '<%=MaDbListAction.DASHBOARD_LIST_FIND6%>';

    doGridAction(sheetAction, myGrid6, "gridbox6", url, FormQueryString(maDbListForm), "TYPE");
}

function goOpen()
{
	var selectedId=myGrid.getSelectedRowId();
 	if(selectedId == null) return;
 	
 	var typeCode = getValueById(myGrid, selectedId, "TYPE");
 	var td = new Date();
 	
    //현황관리 - Notam 관리 - Notam 발행/현황 kacBdList A01
   	if(typeCode == "A01")
 	{
 		var param = "ACTION_FUNCTION="+isAction
 					+"&kacBdCommonDTO.filterEqStopSDate=" + dateToData(getPlusDay(-7))
 					+"&kacBdCommonDTO.filterEqStopEDate=" + dateToData(getPlusDay(7));
 		getIframeContent().goMenuPage("kacBdList?"+param);
 	}
    //현황관리 - 안전컨설팅 - 안전컨설팅 kacBdSafetyList A02
 	else if(typeCode == "A02")
 	{
 		var param = "ACTION_FUNCTION="+isAction
 					+"&kacBdSafetyCommonDTO.filterStartDate=" + dateToData(getPlusDay(-7))
					+"&kacBdSafetyCommonDTO.filterEndDate=" + dateToData(getPlusDay(7));
 		getIframeContent().goMenuPage("kacBdSafetyList?"+param);
 	}
    //현황관리 - 전파혼신관리 - 전파혼신보고 radioIntrList A03
    else if(typeCode == "A03")
 	{
 		var param = "ACTION_FUNCTION="+isAction
					+"&radioIntrCommonDTO.filterIntrStartDate=" + dateToData(getPlusDay(-7))
					+"&radioIntrCommonDTO.filterIntrEndDate=" + dateToData(getPlusDay(7));
 		getIframeContent().goMenuPage("radioIntrList?"+param);
 	}
    //현황관리 - 예비품관리 - 예비품현재고 maPtStckList A04
    else if(typeCode == "A04")
 	{
 		var param = "ACTION_FUNCTION="+isAction
					+"&maPtStckCommonDTO.filterWcodeId=" + loginUser.wcodeId
					+"&maPtStckCommonDTO.filterWname=" + loginUser.wname;
 		getIframeContent().goMenuPage("maPtStckList?"+param);
 	}
    //현황관리 - 예비품관리 - 구매 - 구매요청 maPtBuyReqHdrList A05
    else if(typeCode == "A05")
 	{
 		var param = "ACTION_FUNCTION="+isAction
					+"&maPtBuyReqHdrCommonDTO.filterStartReqDate=" + dateToData(getPlusDay(-7))
					+"&maPtBuyReqHdrCommonDTO.filterEndReqDate=" + dateToData(getPlusDay(7))
					+"&maPtBuyReqHdrCommonDTO.filterDeptId=" + loginUser.deptId
					+"&maPtBuyReqHdrCommonDTO.filterDeptDesc=" + loginUser.deptDesc;
 		getIframeContent().goMenuPage("maPtBuyReqHdrList?"+param);
 	}
    //예방점검관리 - 장애/작업 업무관리 - 작업관리(수리/교체) maWoPmwResultMstrList A06
    /*else if(typeCode == "A06")
 	{
 		var param = "ACTION_FUNCTION="+isAction
 				+"&maWoResultMstrCommonDTO.filterStartDate=" + dateToData(getToday())
				+"&maWoResultMstrCommonDTO.filterEndDate=" + dateToData(getPlusDate(new Date(), 1, -1));
 		getIframeContent().goMenuPage("maWoPmwResultMstrList?"+param);
 	}*/
}

function goOpen2()
{
	var selectedId=myGrid2.getSelectedRowId();
 	if(selectedId == null) return;
 	
 	var typeCode = getValueById(myGrid2, selectedId, "TYPE");
 	var td = new Date();
 	
 	if(typeCode == "B01")
 	{
 		var param = "ACTION_FUNCTION="+isAction
					+"&maWoReqCommonDTO.filterReqStartDate=" + dateToData(getPlusDay(-7))
					+"&maWoReqCommonDTO.filterReqEndDate=" + dateToData(getPlusDay(7));
 		getIframeContent().goMenuPage("maWoReqList?"+param);
 	}
    //예방점검관리 - 장애/작업 업무관리 - 장애/작업 관리 maWoResultBmMstrList B02
    else if(typeCode == "B02")
 	{
 		var param = "ACTION_FUNCTION="+isAction
					+"&maWoResultMstrCommonDTO.filterStartDate=" + dateToData(getPlusDay(-7))
					+"&maWoResultMstrCommonDTO.filterEndDate=" + dateToData(getPlusDay(7));
 		getIframeContent().goMenuPage("maWoResultBmMstrList?"+param);
 	}
    //예방점검관리 - 장애/작업 업무관리 - 작업 관리(수리/교체) maWoPmwResultMstrList B03
    else if(typeCode == "B03")
 	{
 		var param = "ACTION_FUNCTION="+isAction
					+"&maWoResultMstrCommonDTO.filterStartDate=" + dateToData(getPlusDay(-7))
					+"&maWoResultMstrCommonDTO.filterEndDate=" + dateToData(getPlusDay(7));
 		getIframeContent().goMenuPage("maWoPmwResultMstrList?"+param);
 	}
}

function goOpen3()
{
	var selectedId=myGrid3.getSelectedRowId();
 	if(selectedId == null) return;
 	
 	var typeCode = getValueById(myGrid3, selectedId, "TYPE");
 	var td = new Date();
 	
    //예방점검관리 - 성능점검 - 성능점검일지관리 workPmiRInsList C01
    if(typeCode == "C01")
 	{
 		var param = "ACTION_FUNCTION="+isAction
					+"&workPmiCommonDTO.filterStartDate=" + dateToData(getToday())
					+"&workPmiCommonDTO.filterEndDate=" + dateToData(getToday());
 		getIframeContent().goMenuPage("workPmiRInsList?"+param);
 	}
    //예방점검관리 - 성능확인점검 - 성능확인점검표관리 workPmiFuncInsList C02
    else if(typeCode == "C02")
 	{
 		var param = "ACTION_FUNCTION="+isAction
 				+"&workPmiCommonDTO.filterStartDate=" + dateToData(getToday())
				+"&workPmiCommonDTO.filterEndDate=" + dateToData(getToday());
 		getIframeContent().goMenuPage("workPmiFuncInsList?"+param);
 	}
    //예방점검관리 - 성능점검 - 성능점검일지관리 workPmiRInsList C04
    else if(typeCode == "C04")
 	{
 		var param = "ACTION_FUNCTION="+isAction
 				+"&workPmiCommonDTO.filterStartDate=" + dateToData(getToday())
				+"&workPmiCommonDTO.filterEndDate=" + dateToData(getToday())
				+"&workPmiCommonDTO.filterIsStopEq=Y";
 		getIframeContent().goMenuPage("workPmiRInsList?"+param);
 	}
  	//예방점검관리 - 일상점검 - 일상점검결과기록/확인 workPmiDInsList C05
    else if(typeCode == "C05")
 	{
 		var param = "ACTION_FUNCTION="+isAction
 				+"&workPmiCommonDTO.filterStartDate=" + dateToData(getToday())
				+"&workPmiCommonDTO.filterEndDate=" + dateToData(getToday())
// 				+"&workPmiCommonDTO.filterIsStopEq=Y"
				;
 		getIframeContent().goMenuPage("workPmiDInsList?"+param);
 	}
  	//예방점검관리 - 성능점검 - 성능점검일지관리 workPmiRInsList C06
  	//점검기간 초과예정 항목
    else if(typeCode == "C06")
 	{
 		var param = "ACTION_FUNCTION="+isAction
 				+"&workPmiCommonDTO.filterStartDate=" + "noDate"
				+"&workPmiCommonDTO.filterEndDate=" + "noDate"
 				+"&workPmiCommonDTO.filterExcSchedId=" + "EXCSCHED"
 		getIframeContent().goMenuPage("workPmiRInsList?"+param);
 	}
  	//예방점검관리 - 성능점검 - 성능점검일지관리 workPmiRInsList C07
  	//점검기간 초과 항목
    else if(typeCode == "C07")
 	{
 		var param = "ACTION_FUNCTION="+isAction
 				+"&workPmiCommonDTO.filterStartDate=" + "noDate"
				+"&workPmiCommonDTO.filterEndDate=" + "noDate"
 				+"&workPmiCommonDTO.filterExcSchedId=" + "EXCEED"
 		getIframeContent().goMenuPage("workPmiRInsList?"+param);
 	}
}

function goOpen4()
{
	var selectedId=myGrid4.getSelectedRowId();
 	if(selectedId == null) return;
 	
 	var typeCode = getValueById(myGrid4, selectedId, "TYPE");
 	var td = new Date();
 	
    //검사관리 - 비행검사 - 비행검사결과기록/확인 workPmiFInsList D01
    if(typeCode == "D01")
 	{
 		var param = "ACTION_FUNCTION="+isAction
 				+"&workPmiCommonDTO.filterStartDate=" + dateToData(getToday())
				+"&workPmiCommonDTO.filterEndDate=" + dateToData(getPlusDate(new Date(), 1, -1));
 		getIframeContent().goMenuPage("workPmiFInsList?"+param);
 	}
    //검사관리 - 비행검사 일정 게시판 - 연간비행검사 reqQnaYFinsList D02
    else if(typeCode == "D02")
 	{
 		var param = "ACTION_FUNCTION="+isAction
					+"&maQnaCommonDTO.filterStartRegDate=" + dateToData(getPlusDay(-7))
					+"&maQnaCommonDTO.filterEndRegDate=" + dateToData(getPlusDay(7));
 		getIframeContent().goMenuPage("reqQnaYFinsList?"+param);
 	}
    //검사관리 - 비행검사 일정 게시판 - 월간비행검사 reqQnaMFinsList D03
    else if(typeCode == "D03")
 	{
 		var param = "ACTION_FUNCTION="+isAction
					+"&maQnaCommonDTO.filterStartRegDate=" + dateToData(getPlusDay(-7))
					+"&maQnaCommonDTO.filterEndRegDate=" + dateToData(getPlusDay(7));
 		getIframeContent().goMenuPage("reqQnaMFinsList?"+param);
 	}
    //검사관리 - 비행검사 일정 게시판 - 주간비행검사 reqQnaWFinsList D04
    else if(typeCode == "D04")
 	{
    	var param = "ACTION_FUNCTION="+isAction
					+"&maQnaCommonDTO.filterStartRegDate=" + dateToData(getPlusDay(-7))
					+"&maQnaCommonDTO.filterEndRegDate=" + dateToData(getPlusDay(7));
		getIframeContent().goMenuPage("reqQnaWFinsList?"+param);
 	}
    //검사관리 - 무선국검사 - 무선국검사 점검 결과기록/확인 workPmiRadioInsList D05  
    else if(typeCode == "D05")
 	{
 		var param = "ACTION_FUNCTION="+isAction
					+"&workPmiCommonDTO.filterStartDate=" + dateToData(getToday())
					+"&workPmiCommonDTO.filterEndDate=" + dateToData(getPlusDay(60));
 		getIframeContent().goMenuPage("workPmiRadioInsList?"+param);
 	}
}

function goOpen5()
{
	var selectedId=myGrid5.getSelectedRowId();
 	if(selectedId == null) return;
 	
 	var typeCode = getValueById(myGrid5, selectedId, "TYPE");
 	var td = new Date();
 	
    //자격/교육관리 - 교육훈련계획 eduYearPlanHdrList E01
/*     if(typeCode == "E01")
 	{
 		var param = "ACTION_FUNCTION="+isAction
					+"&eduYearPlanCommonDTO.filterMainNotice=NOTICE";
 		getIframeContent().goMenuPage("eduYearPlanHdrList?"+param);
 	} */
    //자격/교육관리 - 직무교육훈련 eduTrplanJobList E02
    if(typeCode == "E02")
 	{
 		var param = "ACTION_FUNCTION="+isAction
					+"&eduTrplanJobCommonDTO.filterMainNotice=NOTICE"
					+"&eduTrplanJobCommonDTO.filterEmpId=" + loginUser.empId
					+"&eduTrplanJobCommonDTO.filterEmpName=" + loginUser.empName
					+"&eduTrplanJobCommonDTO.filterEduStartDate=" + dateToData(getToday())
					+"&eduTrplanJobCommonDTO.filterEduEndDate=" + dateToData(getToday());
 		getIframeContent().goMenuPage("eduTrplanJobList?"+param);
 	}
    //자격/교육관리 - 개인별훈련계획 eduUserPlanList E03
    else if(typeCode == "E03")
 	{
 		var param = "ACTION_FUNCTION="+isAction
 					+"&eduUserPlanCommonDTO.filterMainNotice=NOTICE"
					+"&eduUserPlanCommonDTO.filterEmpId=" + loginUser.empId
					+"&eduUserPlanCommonDTO.filterEmpName=" + loginUser.empName
					+"&eduUserPlanCommonDTO.filterPlanEndDate=" + dateToData(getToday())
					+"&eduUserPlanCommonDTO.filterPlanStartDate2=" + dateToData(getToday());
 		getIframeContent().goMenuPage("eduUserPlanList?"+param);
 	}
    //자격/교육관리 - 직무교육훈련실기신청 eduTrevalJobList E04
    //담당교수만 보이며 직무교육훈련에서 실기신청시 교수(eduprof_id)가 null
    //해당 null인 값의 건수를 보여주며 담당교수가 교수배정하도록 
    else if(typeCode == "E04")
 	{
 		var param = "ACTION_FUNCTION="+isAction;
 		getIframeContent().goMenuPage("eduTrevalJobList?"+param);
 	}
 	//자격/교육관리 - 자격증관리 자격증정지건 eduMngCertList E05
    else if(typeCode == "E05")
 	{
 		var param = "ACTION_FUNCTION="+isAction
 					+"&eduMngCertCommonDTO.filterMainNotice=NOTICE"
// 					+"&eduMngCertCommonDTO.filterEmpId=" + loginUser.empId
// 					+"&eduMngCertCommonDTO.filterEmpName=" + loginUser.empName
					+"&eduMngCertCommonDTO.filterExpStartDate=" + dateToData(getToday())
					+"&eduMngCertCommonDTO.filterExpEndDate=" + dateToData(getPlusDay(30))
					+"&eduMngCertCommonDTO.filterEduUsrCertStatus=" + "I"
 		getIframeContent().goMenuPage("eduMngCertList?"+param);
 	}
 	//자격/교육관리 - 자격증관리 자격증취소건 eduMngCertList E06
    else if(typeCode == "E06")
 	{
 		var param = "ACTION_FUNCTION="+isAction
 					+"&eduMngCertCommonDTO.filterMainNotice=NOTICE"
// 					+"&eduMngCertCommonDTO.filterEmpId=" + loginUser.empId
// 					+"&eduMngCertCommonDTO.filterEmpName=" + loginUser.empName
					+"&eduMngCertCommonDTO.filterEduUsrCertStatus=" + "C"
 		getIframeContent().goMenuPage("eduMngCertList?"+param);
 	}
 	//자격유효기간만료(개인) E07
    else if(typeCode == "E07")
 	{
 		var param = "ACTION_FUNCTION=goSearch"
					+"&eduMngCertCommonDTO.filterMainNotice=EXPNOTICE"
					+"&eduMngCertCommonDTO.filterEmpId=" + loginUser.empId
					+"&eduMngCertCommonDTO.filterEmpName=" + loginUser.empName
					+"&eduMngCertCommonDTO.filterExpStartDate=" + getMinusMonth2(new Date(),-1)
					+"&eduMngCertCommonDTO.filterExpEndDate=" + getToday();
 		getIframeContent().goMenuPage("eduMngCertList?"+param);
 	}
 	//자격유효기간만료(전체) E08
    else if(typeCode == "E08")
 	{
 		var param = "ACTION_FUNCTION=goSearch"
					+"&eduMngCertCommonDTO.filterMainNotice=EXPNOTICE"
					+"&eduMngCertCommonDTO.filterExpStartDate=" + getMinusMonth2(new Date(),-1)
					+"&eduMngCertCommonDTO.filterExpEndDate=" + getToday();
 		getIframeContent().goMenuPage("eduMngCertList?"+param);
 	}
}

function goOpen6()
{
	var selectedId=myGrid6.getSelectedRowId();
 	if(selectedId == null) return;
 	
 	var typeCode = getValueById(myGrid6, selectedId, "TYPE");
 	var td = new Date();
 	
    //게시판 - 공지사항 maDocCntrCdList F01
    if(typeCode == "F01")
 	{
 		var param = "ACTION_FUNCTION="+isAction
					+"&maDocCntrCdCommonDTO.filterFromDate=" + dateToData(getPlusDay(-7))
					+"&maDocCntrCdCommonDTO.filterToDate=" + dateToData(getPlusDay(7));
 		getIframeContent().goMenuPage("maDocCntrCdList?"+param);
 	}
    //게시판 - FAQ maQnaList F02
    else if(typeCode == "F02")
 	{
    	var param = "ACTION_FUNCTION="+isAction
					+"&maQnaCommonDTO.filterUserId=" + loginUser.empId
					+"&maQnaCommonDTO.filterUserDesc=" + loginUser.empName
					+"&maQnaCommonDTO.filterStartRegDate=" + dateToData(getPlusDay(-7))
					+"&maQnaCommonDTO.filterEndRegDate=" + dateToData(getPlusDay(7));
 		getIframeContent().goMenuPage("maQnaList?"+param);
 	}
    //개인설정 - 결재대기 appReadyList F03
    else if(typeCode == "F03")
 	{
 		var param = "ACTION_FUNCTION="+isAction;
 		getIframeContent().goMenuPage("appReadyList?"+param);
 	}
    //조직관리 - 근무보고 kacWorkReportHqList F04
    else if(typeCode == "F04")
 	{
    	var param = "ACTION_FUNCTION="+isAction
					+"&kacWorkReportHqDTO.filterFromWorkDate=" + dateToData(getPlusDay(-1))
					+"&kacWorkReportHqDTO.filterToWorkDate=" + dateToData(getPlusDay(1));
 		getIframeContent().goMenuPage("kacWorkReportHqList?"+param);
 	}
    /*
 	if(typeCode == "NWD") //미완료 작업 오늘
 	{
 		var param = "maWoResultMstrCommonDTO.filterStartDate="+td.format('yyyyMMdd')
 		            +"&maWoResultMstrCommonDTO.filterEndDate="+td.format('yyyyMMdd')
 		            +"&maWoResultMstrCommonDTO.notPmTypeId=INS"
 		            +"&maWoResultMstrCommonDTO.filterWoStatus=P"
 		            +"&ACTION_FUNCTION=goSearch";
 		getIframeContent().goMenuPage("maWoResultMstrList?"+param);
 	}
 	else if(typeCode == "NCD") //미완료 점검 오늘
 	{
 		var param = "maWoResultMstrCommonDTO.filterStartDate="+td.format('yyyyMMdd')
         			+"&maWoResultMstrCommonDTO.filterEndDate="+td.format('yyyyMMdd')
         			+"&maWoResultMstrCommonDTO.filterPmTypeId=INS"
         			+"&maWoResultMstrCommonDTO.filterWoStatus=P"
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("maWoResultMstrList?"+param);
 	}
 	else if(typeCode == "NWW") //미완료 작업 금주
 	{
 		var param = "maWoResultMstrCommonDTO.filterEndDate="+td.format('yyyyMMdd') 
 					+"&maWoResultMstrCommonDTO.filterStartDate="+td.getMonday().format('yyyyMMdd')
         			+"&maWoResultMstrCommonDTO.notPmTypeId=INS"
         			+"&maWoResultMstrCommonDTO.filterWoStatus=P"
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("maWoResultMstrList?"+param);
 	}
 	else if(typeCode == "NCW") //미완료 점검 금주
 	{
 		var param = "maWoResultMstrCommonDTO.filterEndDate="+td.format('yyyyMMdd')
 					+"&maWoResultMstrCommonDTO.filterStartDate="+td.getMonday().format('yyyyMMdd')
         			+"&maWoResultMstrCommonDTO.filterPmTypeId=INS"
         			+"&maWoResultMstrCommonDTO.filterWoStatus=P"
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("maWoResultMstrList?"+param);
 	}
 	else if(typeCode == "USQ") //안전재고미만건수
 	{
 		var param = "maPtStckCommonDTO.filterSaftyYN=Y"
 			        +"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("maPtStckList?"+param);
 	}
 	else if(typeCode == "SPMD") //New S/Parts in SAP(Today)
 	{
 		var param = "maPtMstrCommonDTO.sapParts=DAY"
 			        +"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("maPtMstrList?"+param);
 	}
 	else if(typeCode == "SPMW") //New S/Parts in SAP(This Week)
 	{
 		var param = "maPtMstrCommonDTO.sapParts=WEEK"
 			        +"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("maPtMstrList?"+param);
 	}
 	else if(typeCode == "SPRD") //GR today
 	{
 		var param = "maIfPtRecCommonDTO.budatFrom="+td.format('yyyyMMdd')
 					+ "&maIfPtRecCommonDTO.budatTo="+td.format('yyyyMMdd')
 			        +"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("maIfPtRecList?"+param);
 	}
 	else if(typeCode == "SPRW") //GR (This Week)
 	{
 		var param = "maIfPtRecCommonDTO.budatFrom="+td.getMonday().format('yyyy-MM-dd')
					+ "&maIfPtRecCommonDTO.budatTo="+td.getSunday().format('yyyy-MM-dd')
	        		+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("maIfPtRecList?"+param);
 	}
 	else if(typeCode == "FINS") //비행검사계획
 	{
 		var param = "ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workCalPmRInsYearList?"+param);
 	}
 	else if(typeCode == "MINS") //관리검사계획
 	{
 		var param = "ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workCalPmRInsMonthList?"+param);
 	}
 	else if(typeCode == "BDRPT") //장애보고현황
 	{
 		var param = "ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("kacBdList?"+param);
 	}
 	else if(typeCode == "BEDU") //초기교육
 	{
 		var param = "eduCourseCommonDTO.eduCrsLstType=B"
	        		+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("eduCourseList?"+param);
 	}
 	else if(typeCode == "JEDU") //직무교육
 	{
 		var param = "eduCourseCommonDTO.eduCrsLstType=M"
    		+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("eduCourseList?"+param);
 	}
 	else if(typeCode == "PEDU") //정기교육
 	{
 		var param = "eduCourseCommonDTO.eduCrsLstType=L"
    		+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("eduCourseList?"+param);
 	}
 	else if(typeCode == "NCINSW") //미완료정기점검(금주)
 	{
 		var param = "workPmiCommonDTO.filterEndDate="+td.format('yyyyMMdd') 
 		            +"&workPmiCommonDTO.pmschedStatus=P" 
 					+"&workPmiCommonDTO.filterStartDate="+td.getMonday().format('yyyyMMdd')
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiList?"+param);
 	}
 	else if(typeCode == "NCDINSW") //미완료평상점검(금주)
 	{
 		var param = "workPmiDInsCommonDTO.filterEndDate="+td.format('yyyyMMdd') 
 					+"&workPmiDInsCommonDTO.filterStartDate="+td.getMonday().format('yyyyMMdd')
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiDInsList?"+param);
 	}
 	else if(typeCode == "NCFPINS") //미완료비행사전점검
 	{
 		var param = "workPmiCommonDTO.workKind=FPREINS"
 					+"&workPmiCommonDTO.pmschedStatus=P" 
 					+"&workPmiCommonDTO.filterEndDate="+td.format('yyyyMMdd') 
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiList?"+param);
 	}
 	else if(typeCode == "NCFOINS") //미완료비행사후점검
 	{
 		var param = "workPmiCommonDTO.workKind=FPOSINS"
 					+"&workPmiCommonDTO.pmschedStatus=P" 
 					+"&workPmiCommonDTO.filterEndDate="+td.format('yyyyMMdd') 
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiList?"+param);
 	}
 	else if(typeCode == "NCMNGFINS") //미완료관리1차점검
 	{
 		var param = "workPmiCommonDTO.workKind=MNGFINS"
 					+"&workPmiCommonDTO.pmschedStatus=P" 
 					+"&workPmiCommonDTO.filterEndDate="+td.format('yyyyMMdd') 
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiList?"+param);
 	}
 	else if(typeCode == "NCMNGSINS") //미완료관리2차점검
 	{
 		var param = "workPmiCommonDTO.workKind=MNGSINS"
 					+"&workPmiCommonDTO.pmschedStatus=P" 
 					+"&workPmiCommonDTO.filterEndDate="+td.format('yyyyMMdd') 
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiList?"+param);
 	}
 	else if(typeCode == "NCFRPINS") //미완료무선국검사
 	{
 		var param = "workPmiCommonDTO.workKind=FREQINS"
 					+"&workPmiCommonDTO.pmschedStatus=P" 
 					+"&workPmiCommonDTO.filterEndDate="+td.format('yyyyMMdd') 
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiList?"+param);
 	}
 	else if(typeCode == "BDCNT") //장애보고현황
 	{
 		var param = "kacBdCommonDTO.bdStatus=W" 
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("kacBdList?"+param);
 	}
 	else if(typeCode == "RINSS") //정기점검(+7)
 	{
 		 var param = "workPmiCommonDTO.filterStartDate="+td.format('yyyyMMdd')
 		 	+"&workPmiCommonDTO.filterEndDate="+nextWeek()
         	+"&workPmiCommonDTO.pmschedStatus=P" 
			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiList?"+param);
 	}
 	else if(typeCode == "DINSS") //평상점검(+7)
 	{
 		var param = "workPmiDInsCommonDTO.filterStartDate="+td.format('yyyyMMdd')
 					+"&workPmiDInsCommonDTO.filterEndDate="+nextWeek() 
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiDInsList?"+param);
 	}
 	//
 	else if(typeCode == "FPINSS") //비행사전점검
 	{
 		var param = "workPmiCommonDTO.workKind=FPREINS"
 					+"&workPmiCommonDTO.pmschedStatus=P" 
 					+"&workPmiCommonDTO.filterStartDate="+td.format('yyyyMMdd') 
 					+"&workPmiCommonDTO.filterEndDate="+nextWeek() 
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiList?"+param);
 	}
 	else if(typeCode == "FOINSS") //비행사후점검
 	{
 		var param = "workPmiCommonDTO.workKind=FPOSINS"
 					+"&workPmiCommonDTO.pmschedStatus=P" 
 					+"&workPmiCommonDTO.filterStartDate="+td.format('yyyyMMdd') 
 					+"&workPmiCommonDTO.filterEndDate="+nextWeek() 
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiList?"+param);
 	}
 	else if(typeCode == "MNGFINSS") //관리1차점검
 	{
 		var param = "workPmiCommonDTO.workKind=MNGFINS"
 					+"&workPmiCommonDTO.pmschedStatus=P" 
 					+"&workPmiCommonDTO.filterStartDate="+td.format('yyyyMMdd') 
 					+"&workPmiCommonDTO.filterEndDate="+nextWeek() 
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiList?"+param);
 	}
 	else if(typeCode == "MNGSINSS") //관리2차점검
 	{
 		var param = "workPmiCommonDTO.workKind=MNGSINS"
 					+"&workPmiCommonDTO.pmschedStatus=P" 
 					+"&workPmiCommonDTO.filterStartDate="+td.format('yyyyMMdd') 
 					+"&workPmiCommonDTO.filterEndDate="+nextWeek() 
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiList?"+param);
 	}
 	else if(typeCode == "FRPINSS") //무선국검사
 	{
 		var param = "workPmiCommonDTO.workKind=FREQINS"
 					+"&workPmiCommonDTO.pmschedStatus=P" 
 					+"&workPmiCommonDTO.filterStartDate="+td.format('yyyyMMdd') 
 					+"&workPmiCommonDTO.filterEndDate="+nextWeek() 
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiList?"+param);
 	}
 	else if(typeCode == "BOARD") //일반게시판
 	{
 		var param = "maDocCntrCdCommonDTO.docCntrType=CD"
				    +"&menuId=153"  //차후 수정 필요함
 					+"&maDocCntrCdCommonDTO.filterFromDate="+lastWeek()
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("maDocCntrCdList?"+param);
 	}
 	else if(typeCode == "QABOARD") //질의응답
 	{
 		var param = "maQnaCommonDTO.filterStartRegDate="+lastWeek()
 		            +"&maQnaCommonDTO.isTop=Y"
         			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("maQnaList?"+param);
 	}
 	else if(typeCode == "APPQTY") //질의응답
 	{
 		var param = "ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("appReadyList?"+param);
 	}
 	else if(typeCode == "LIMITYEAR") //질의응답
 	{
 		var param = "maEqMstrCommonDTO.isNotice=Y"
 			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("maEqMstrList?"+param);
 	}
 	else if(typeCode == "BDSTINS") //운용중지작업
 	{
 		var param = "workPmiCommonDTO.workKind=BDSTINS"
 			+"&workPmiCommonDTO.pmschedStatus=P" 
 			+"&workPmiCommonDTO.filterStartDate="+td.format('yyyyMMdd') 
			+"&workPmiCommonDTO.filterEndDate="+nextWeek() 
 			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiList?"+param);
 	}
 	else if(typeCode == "FUNCINS") //성능확인점검
 	{
 		var param = "workPmiCommonDTO.workKind=FUNCINS"
 			+"&workPmiCommonDTO.pmschedStatus=P" 
 			+"&workPmiCommonDTO.filterStartDate="+td.format('yyyyMMdd') 
			+"&workPmiCommonDTO.filterEndDate="+nextWeek() 
 			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiList?"+param);
 	}
 	else if(typeCode == "RPL") //수리/교체작업(+7)
 	{
 		var param = "maWoResultMstrCommonDTO.filterPmTypeId=RPL"
 			+"&maWoResultMstrCommonDTO.filterWoStatus=P" 
 			+"&maWoResultMstrCommonDTO.filterStartDate="+td.format('yyyyMMdd') 
			+"&maWoResultMstrCommonDTO.filterEndDate="+nextWeek() 
 			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("maWoResultMstrList?"+param);
 	}
 	else if(typeCode == "FINSNOTICE") //비행검사예정일변경
 	{
 		var param = "workFinsCommonDTO.isPlanDateModified=Y"
 			+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workFinsList?"+param);
 	}

 	else if(typeCode == "FLYINSPERIOD") //비행검사예정일변경
    {
 		
        var param = "workCalPmRInsPeriodCommonDTO.filterStartDate="+td.format('yyyyMMdd')
            +"&workCalPmRInsPeriodCommonDTO.filterEndDate="+nextMonth()
        	+"&workCalPmRInsPeriodCommonDTO.filterWorkKindId=FREGINS"
            +"&ACTION_FUNCTION=goSearch";
    
        getIframeContent().goMenuPage("workCalPmFInsPeriodList?"+param);
    }
 	else if(typeCode == "YQNA") //연간비행점검
    {
        var param = "maQnaCommonDTO.filterStartRegDate="+lastWeek()
                    +"&maQnaCommonDTO.isTop=Y"
                    +"&ACTION_FUNCTION=goSearch";
        getIframeContent().goMenuPage("reqQnaYFinsList?"+param);
    }
 	else if(typeCode == "MQNA") //월간비행점검
    {
        var param = "maQnaCommonDTO.filterStartRegDate="+lastWeek()
                     +"&maQnaCommonDTO.isTop=Y"
                    +"&ACTION_FUNCTION=goSearch";
        getIframeContent().goMenuPage("reqQnaMFinsList?"+param);
    }
 	else if(typeCode == "WQNA") //주간비행점검
    {
        var param = "maQnaCommonDTO.filterStartRegDate="+lastWeek()
                    +"&maQnaCommonDTO.isTop=Y"
                    +"&ACTION_FUNCTION=goSearch";
        getIframeContent().goMenuPage("reqQnaWFinsList?"+param);
    }
 	else if(typeCode == "PMINS") //정기점검
    {
 		var param = "workPmiCommonDTO.filterStartDate="+td.format('yyyyMMdd')
					+"&workPmiCommonDTO.filterEndDate="+nextWeek() 
					+"&workPmiCommonDTO.filterEqLocId="+loginUser.workLocId
					+"&ACTION_FUNCTION=goSearch";
        getIframeContent().goMenuPage("workPmiRInsList?"+param);
    }
 	else if(typeCode == "FLYINS") //비행점검 
    {
 		var param = "workPmiCommonDTO.filterStartDate="+td.format('yyyyMMdd')
					+"&workPmiCommonDTO.filterEndDate="+nextWeek() 
					+"&workPmiCommonDTO.filterEqLocId="+loginUser.workLocId
					+"&ACTION_FUNCTION=goSearch";
        getIframeContent().goMenuPage("workPmiFInsList?"+param);
    }
 	else if(typeCode == "MNGINS") //관리점검 
    {
 		var param = "workPmiCommonDTO.filterStartDate="+td.format('yyyyMMdd')
					+"&workPmiCommonDTO.filterEndDate="+nextWeek() 
					+"&workPmiCommonDTO.filterEqLocId="+loginUser.workLocId
					+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiFuncInsList?"+param);
    }
 	else if(typeCode == "RADIOINS") //무선국검사
    {
 		var param = "workPmiCommonDTO.filterStartDate="+td.format('yyyyMMdd')
					+"&workPmiCommonDTO.filterEndDate="+nextWeek() 
					+"&workPmiCommonDTO.filterEqLocId="+loginUser.workLocId
					+"&ACTION_FUNCTION=goSearch";
		getIframeContent().goMenuPage("workPmiRadioInsList?"+param);
    }
 	*/
}

function getDateStr(myDate){
	
	var month = ((myDate.getMonth() + 1)+"").length == 1?"0"+(myDate.getMonth() + 1):(myDate.getMonth() + 1);
	var day = (myDate.getDate()+"").length ==1?"0"+myDate.getDate():myDate.getDate();
	
	return (myDate.getFullYear() +''+ month +''+ day);
}

/* 오늘로부터 1주일전 날짜 반환 */
function lastWeek() {
  var d = new Date();
  var dayOfMonth = d.getDate();
  d.setDate(dayOfMonth - 7);
  return getDateStr(d);
}

function nextWeek() {
	  var d = new Date();
	  var dayOfMonth = d.getDate();
	  d.setDate(dayOfMonth + 7);
	  return getDateStr(d);
	}


function nextMonth() {
      var d = new Date();
      var dayOfMonth = d.getDate();
      d.setDate(dayOfMonth + 30);
      return getDateStr(d);
    }
function goApprove()
{
	//1일동안 숨김
	//setCookie("dashboard", "HIDE", 0);

	goCloseLayer();
	
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_eqLocId)
{
	maDbListForm.elements['maDbListDTO.eqLocId'].value = _eqLocId;
	findGridList('ReloadTreeRow');
	maDbListForm.elements['maDbListDTO.eqLocId'].value = "";
}

function afterSelectClose()
{
	//var topPage = getTopPage();
	//topPage.noticeYn = true;
	//setCookie("dashboard", "HIDE", 0);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maDbList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maDbListDTO.compNo"/><!-- Key -->

    <div class="section_wrap" style="width: 32%; display: inline-block;">
        <div class="sheader_box">
            <div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="MENU.MSTRMNG"/></div>
			</div>
			<div class="function_box list">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>	
				<div class="fb_group2">
				</div>
			</div>
        </div><!--sheader_box end-->
        <div class="article_box" id="listBox">
            <div class="grid_area">
                <div id="gridbox" style="width:100%; height:200px; background-color:white;"></div>
            </div>
        </div>
	 </div> <!--  End of section_wrap -->
	 <div class="section_wrap" style="width: 32%; display: inline-block;">
        <div class="sheader_box">
            <div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.NOTICE_DESC02"/></div>
			</div>
			<div class="function_box list">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>	
				<div class="fb_group2">
				</div>
			</div>
        </div><!--sheader_box end-->
        <div class="article_box" id="listBox">
            <div class="grid_area">
                <div id="gridbox2" style="width:100%; height:200px; background-color:white;"></div>
            </div>
        </div>
	 </div> <!--  End of section_wrap -->
	 <div class="section_wrap" style="width: 32%; display: inline-block;">
        <div class="sheader_box">
            <div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="MENU.PMINSMNG"/></div>
			</div>
			<div class="function_box list">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>	
				<div class="fb_group2">
				</div>
			</div>
        </div><!--sheader_box end-->
        <div class="article_box" id="listBox">
            <div class="grid_area">
                <div id="gridbox3" style="width:100%; height:200px; background-color:white;"></div>
            </div>
        </div>
	 </div> <!--  End of section_wrap -->
	 <div class="section_wrap" style="width: 32%; display: inline-block;">
        <div class="sheader_box">
            <div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="MENU.EXAMMNG"/></div>
			</div>
			<div class="function_box list">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>	
				<div class="fb_group2">
				</div>
			</div>
        </div><!--sheader_box end-->
        <div class="article_box" id="listBox">
            <div class="grid_area">
                <div id="gridbox4" style="width:100%; height:200px; background-color:white;"></div>
            </div>
        </div>
	 </div> <!--  End of section_wrap -->
	 <div class="section_wrap" style="width: 32%; display: inline-block;">
        <div class="sheader_box">
            <div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.study"/></div>
			</div>
			<div class="function_box list">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>	
				<div class="fb_group2">
				</div>
			</div>
        </div><!--sheader_box end-->
        <div class="article_box" id="listBox">
            <div class="grid_area">
                <div id="gridbox5" style="width:100%; height:200px; background-color:white;"></div>
            </div>
        </div>
	 </div> <!--  End of section_wrap -->
	 <div class="section_wrap" style="width: 32%; display: inline-block;">
        <div class="sheader_box">
            <div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.NOTICE_DESC06"/></div>
			</div>
			<div class="function_box list">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>	
				<div class="fb_group2">
				</div>
			</div>
        </div><!--sheader_box end-->
        <div class="article_box" id="listBox">
            <div class="grid_area">
                <div id="gridbox6" style="width:100%; height:200px; background-color:white;"></div>
            </div>
        </div>
	 </div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>