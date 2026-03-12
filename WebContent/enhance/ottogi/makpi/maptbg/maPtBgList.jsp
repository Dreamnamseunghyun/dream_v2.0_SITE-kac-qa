<%--===========================================================================
예산사용현황
author  jung7126
version $Id: maPtBgList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.ottogi.makpi.maptbg.action.MaPtBgListAction" %>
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
<!-- 과별고장분석 -->
<title><bean:message key='MENU.BMGWCHART'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var bmGrid;			//과별고장분석 그리드
var bmChart;		//과별고장분석 차트

function loadPage() 
{
	
	var dt = new Date();
	var fromMonth = dt.getMonth() < 10?"0"+dt.getMonth():dt.getMonth();
	var fromYear  = dt.getFullYear();
	dt.setMonth(dt.getMonth()+1);
	var toMonth = dt.getMonth() < 10?"0"+dt.getMonth():dt.getMonth();
	var toYear  = dt.getFullYear();
	
	//년도 세팅
	maPtBgListForm.elements['maPtBgListDTO.yyyymmFrom'].value = fromYear+"-"+fromMonth;
	maPtBgListForm.elements['maPtBgListDTO.yyyymmTo'].value = toYear+"-"+toMonth;
<%-- 
	//부서정보 세팅
	maPtBgListForm.elements['maPtBgListDTO.filterDeptId'].value    = loginUser.filterDeptId;
	maPtBgListForm.elements['maPtBgListDTO.filterDeptDesc'].value  = loginUser.filterDeptDesc;
	//그리드 초기화 --%>
	goSearch();
}

function setHeader()
{
	var startDate = maPtBgListForm.elements['maPtBgListDTO.yyyymmFrom'].value;
	var endDate   = maPtBgListForm.elements['maPtBgListDTO.yyyymmTo'].value;
	var monthInteval = getMonthInterval(startDate, endDate);
	var test1 = getWords( monthInteval, "\"<bean:message key='LABEL.planAmt'/>\",\"<bean:message key='LABEL.actAmt'/>\",\"<bean:message key='LABEL.glAmt'/>\"");
	$.globalEval('var test =["#rspan","#rspan","#rspan"'+test1+']');
	//alert(getMonths(startDate, endDate, "", "", "3" ));
	
	bmGrid.setHeader("<bean:message key='LABEL.seqNo'/>,<bean:message key='LABEL.accountNo'/>,<bean:message key='LABEL.dept'/>,"
				+getMonths(startDate, endDate, ",#cspan,#cspan", "-")
	);
	bmGrid.attachHeader(test);
	bmGrid.setColumnIds("SEQNO,ACCOUNTDESC,DEPTDESC,"
		+getMonths(startDate, endDate, "", "", "3")
	);
	bmGrid.setInitWidths("60,110,250"+getWords(monthInteval,"80,80,80"));
	bmGrid.setColAlign("center,left,left"+getWords(monthInteval,"right,right,right"));
	bmGrid.setColTypes("cntr,ro,tree"+getWords(monthInteval,"ron,ron,ron"));
	
	bmGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox"); });
	bmGrid.init();
}

/*
 * Get Months with year (2015-02, 2015-03)
 */
function getMonths(startDate,endDate, endStr, between, rptCnt){
	
	if(typeof endStr == "undefined") endStr = "";
	if(typeof between =="undefined") between = "";
	if(typeof rptCnt =="undefined") rptCnt = 0;
	
	if(startDate.indexOf("-") > -1) startDate = startDate.split("-").join("");
	if(endDate.indexOf("-") > -1) endDate = endDate.split("-").join("");

	if(parseInt(startDate) > parseInt(endDate))
	{
		alertMessage1(COMMON_CMSG009);
		return;
	}
	
	var endDateYear,endDateMonth, startDateYear, startDateMonth, endDateDate, startDateDate;

	endDateYear  = parseInt(endDate.substring(0,4), 10);
    endDateMonth = parseInt(endDate.substring(4,6), 10);
    endDateDate  = "01";

    startDateYear  = parseInt(startDate.substring(0,4), 10);
    startDateMonth = parseInt(startDate.substring(4,6), 10);
    startDateDate  = "01";

	var months ="";
	var endDate = new Date(endDateYear, endDateMonth, endDateDate);
    var startDate = new Date(startDateYear, startDateMonth-1, startDateDate);

    while(startDate.getFullYear()+""+startDate.getMonth() != endDate.getFullYear()+""+endDate.getMonth())
    {
    	var month =startDate.getMonth() + 1;
    	month =month >= 10?month:"0"+month;
    	
    	if(parseInt(rptCnt) > 0)
    	{
    		for(var i = 0; parseInt(rptCnt) > i; i++)
    		{
    			if(i == 0) months = months + i + startDate.getFullYear() + between + month + endStr;
    			else months = months +","+ i + startDate.getFullYear() + between + month + endStr;
    		}
    	}
    	else
    	{
    		months = months + startDate.getFullYear() + between + month + endStr;
    	}
    	
    	startDate.setMonth(startDate.getMonth()+1);
   		if(startDate.getFullYear()+""+startDate.getMonth() != endDate.getFullYear()+""+endDate.getMonth()) months = months + ",";
    	
    }
    
	return months;
}

/**
 * 그리드 초기화
 */
function initGrid()
{
    bmGrid = new dhtmlXGridObject('gridbox');
    bmGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    setHeader();
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 과별고장현황 그리드에 셋팅한다.
 */
function findBmGridList()
{
	for(var i = 0; bmGrid.getColumnsNum() > i; i++)
	{
		if(bmGrid.getColType(i) == "ron")bmGrid.setNumberFormat("0,000",i,".",",");
	}
	
    var url = contextPath + "/maPtBgList.do";
    maPtBgListForm.elements['strutsAction'].value = '<%=MaPtBgListAction.PTBG_LIST_FIND%>';

    bmGrid.clearAll(); 
    setLoading("gridbox");
    
    $.post(url,FormQueryString(maPtBgListForm), function(_data){
    	//console.log(_data);
    	bmGrid.parse(_data,"js");
    	bmGrid.expandAll();
    });
}


/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	if(checkValidation()) return;
	
	var startDate = maPtBgListForm.elements['maPtBgListDTO.yyyymmFrom'].value;
	var endDate   = maPtBgListForm.elements['maPtBgListDTO.yyyymmTo'].value;
	
	if(startDate.indexOf("-") > -1) startDate = startDate.split("-").join("");
	if(endDate.indexOf("-") > -1) endDate = endDate.split("-").join("");

	if(parseInt(startDate) > parseInt(endDate))
	{
		alertMessage1(COMMON_CMSG009);
		return;
	}
	
	initGrid();
	findBmGridList();
}

/**
 *  엑셀 다운
 */
 function goExcel()
 {
 	excelAction(bmGrid);
 } 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maPtBgList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maPtBgListDTO.deptId"/>
<html:hidden property="maPtBgListDTO.accountNo"/>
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
				<div class="b_line"></div> 
				<div class="fb_group1">
					 
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="form_box">
				<!-- 작업일자 -->
				<div class="field">
					<label  class="check"><bean:message key="LABEL.yyyymm"/></label>
					<div class="calendar_wrap">
						<div class="input_read input_carendar">
							<html:text property="maPtBgListDTO.yyyymmFrom" tabindex="10" readonly="true"/>
							<p class="open_mon_calendar"><span>날짜</span></p>
						</div>
						<div class="input_read input_carendar">
							<html:text property="maPtBgListDTO.yyyymmTo" tabindex="20" readonly="true"/>
							<p class="open_mon_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 예산계정 -->
				<div class="field">
                       <label><bean:message key="LABEL.accountNo"/></label>
                       <div class="input_box">
                           <html:text property="maPtBgListDTO.accountDesc" tabindex="30"
                                onkeydown="validationKeyDown('maPtBgListDTO.accountDesc', 'maPtBgListDTO.accountNo');"/>
                            <p class="open_spop">
                                <a href="javascript:lovSysDir('maPtBgListDTO.accountNo', 'maPtBgListDTO.accountDesc', 'ACCNT_NO');">
                                    <span>조회</span>
                                </a>
                            </p>
                      </div>
                   </div>
				<!-- 부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="maPtBgListDTO.deptDesc" tabindex="40"
									onkeydown="validationKeyDown('maPtBgListDTO.deptDesc', 'maPtBgListDTO.deptId');"/>
						<p class="open_spop"><a href="javascript:lovDept('maPtBgListDTO.deptId', '', 'maPtBgListDTO.deptDesc');"><span>조회</span></a></p>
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
		<div class="article_box">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:390px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>