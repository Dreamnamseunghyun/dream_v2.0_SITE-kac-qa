<%--===========================================================================
글로벌 월간보전지표
author  kim21017
version $Id: maGlMonthlyMtChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.magkpi.mamt.action.MaGlMonthlyMtChartAction" %>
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
<!-- 글로벌 월간보전지표 -->
<title><bean:message key='MENU.GLMONMTCHART'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var myGrid;

var lang = loginUser.locale;

function loadPage() 
{
	//년월 세팅
	maGlMonthlyMtChartForm.elements['maGlMonthlyMtChartDTO.filterYyyymm'].value = 
		dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);

	initGrid();
}

/**
 * 그리드 초기화
 */
function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    myGrid.setHeader("<bean:message key='LABEL.plant'/>"
    				+",<bean:message key='LABEL.failureRate'/>,#cspan"
					+",<bean:message key='LABEL.MTBF'/>,#cspan"
					+",<bean:message key='LABEL.MTTR'/>,#cspan"
					+",<bean:message key='LABEL.pm'/>,#cspan,#cspan"
					+",<bean:message key='LABEL.pmWo'/>,#cspan,#cspan"
					+"");
	myGrid.attachHeader("#rspan"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.actual'/>"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.actual'/>"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.actual'/>"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.actual'/>"
					+",<bean:message key='LABEL.trate'/>"
					+",<bean:message key='LABEL.plan'/>"
					+",<bean:message key='LABEL.actual'/>"
					+",<bean:message key='LABEL.trate'/>"
			);
	myGrid.setColumnIds("PLANT,BDPLAN,BDACTUAL,MTBFPLAN,MTBFACTUAL,MTTRPLAN,MTTRACTUAL,PMIPLAN,PMIACTUAL,PMIRATE,PMWPLAN,PMWACTUAL,PMWRATE");
	myGrid.setInitWidths("140,70,70,70,70,70,70,70,70,70,70,70,70");
	myGrid.setColAlign("left,right,right,right,right,right,right,right,right,right,right,right,right");
	myGrid.setColTypes("ro,ron,ron,ron,ron,ron,ron,ron,ron,ron,ron,ron,ron");
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox"); });
	myGrid.attachEvent("onRowSelect", function(id,ind){
	});
	myGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	myGrid.init();
	
	for(var i = 0; myGrid.getColumnsNum() > i; i++)
	{
		if(myGrid.getColType(i) == "ron") myGrid.setNumberFormat("0,000",i,".",",");
	}
	
	acSysDesc("maGlMonthlyMtChartDTO.filterCompDesc","maGlMonthlyMtChartDTO.filterCompNo","COMP_NO");
}


/**
 * 현재 셋팅된 조건으로 값을 조회하여 라인별 그리드에 셋팅한다.
 */
function findGridList(sheetAction)
{
    <%--  var url = contextPath + "/maGlMonthlyMtChart.do";
    maGlMonthlyMtChartForm.elements['strutsAction'].value = '<%=MaGlMonthlyMtChartAction.LIST_FIND%>';

    myGrid.clearAll();
    setLoading("gridbox");
    //그리드 초기화
    initGrid();

    $.post(url,FormQueryString(maGlMonthlyMtChartForm), function(_data){
    	myGrid.parse(_data,"js");
    }); --%>
     

    var url = contextPath + "/maGlMonthlyMtChart.do";
    maGlMonthlyMtChartForm.elements['strutsAction'].value = '<%=MaGlMonthlyMtChartAction.LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maGlMonthlyMtChartForm)+"&isHeaderLoaded=Y"); 
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	//validation
	if(checkValidation()) return;
	
    findGridList();
}
/**
 *  엑셀 다운
 */
 function goExcel()
 {
 	excelAction(myGrid);
 } 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maGlMonthlyMtChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maGlMonthlyMtChartDTO.filterCompNo"/>
	<!-- searchbox 박스 Line -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
			</div>
			<div class="function_box filter not_fold">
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
				<!-- 회사  -->
				<div class="field">
					<label><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maGlMonthlyMtChartDTO.filterCompDesc" tabindex="10"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 일자 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.yyyymm"/></label>
					<div class="input_box">
						<html:text property="maGlMonthlyMtChartDTO.filterYyyymm" tabindex="10" />
						<p class="open_mon_calendar"><span>날짜</span></p>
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
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:420px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>