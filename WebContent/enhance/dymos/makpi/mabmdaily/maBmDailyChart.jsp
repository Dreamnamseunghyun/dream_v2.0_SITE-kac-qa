<%--===========================================================================
일별 BD 지표
author  kim21017
version $Id: maBmDailyChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.mabmdaily.action.MaBmDailyChartAction" %>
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
<!-- 일별 BD 지표 -->
<title><bean:message key='MENU.BMDAILY'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var typeGrid;

var lang = loginUser.locale;

var plantTypeAc;
function loadPage() 
{
	//년월 세팅
	maBmDailyChartForm.elements['maBmDailyChartDTO.filterYyyymm'].value = 
		dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);

	initTypeGrid();

	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maBmDailyChartForm.elements['maBmDailyChartDTO.filterPlantId'].value = loginUser.plant;
		maBmDailyChartForm.elements['maBmDailyChartDTO.filterPlantDesc'].value = loginUser.plantDesc;
		goSearch();
	}
	
	plantTypeAc = new autoC({"maBmDailyChartDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setKeyName("maBmDailyChartDTO.filterPlantId");
	plantTypeAc.setAcResultMap({
        "maBmDailyChartDTO.filterPlantId":"plant"
    });
	plantTypeAc.init();
}

/**
 * Type 그리드 초기화
 */
function initTypeGrid()
{
    typeGrid = new dhtmlXGridObject('typegridbox');
    typeGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    typeGrid.setHeader("<bean:message key='LABEL.type'/>,#cspan"
    				+",<bean:message key='LABEL.total'/>"
    				+",1,2,3,4,5,6,7,8,9,10"
    				+",11,12,13,14,15,16,17,18,19,20"
    				+",21,22,23,24,25,26,27,28,29,30,31"
					+"");
	typeGrid.setColumnIds("TYPE,TYPEDESC,TOTAL,DAY01,DAY02,DAY03,DAY04,DAY05,DAY06,DAY07,DAY08,DAY09,DAY10,DAY11,DAY12,DAY13,DAY14,DAY15,DAY16,DAY17,DAY18,DAY19,DAY20,DAY21,DAY22,DAY23,DAY24,DAY25,DAY26,DAY27,DAY28,DAY29,DAY30,DAY31");
	typeGrid.setInitWidths("100,100,100,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50,50");
	typeGrid.setColAlign("left,left,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right,right");
	typeGrid.setColTypes("ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro");
	typeGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"typegridbox"); setRowSpan(typeGrid,'TYPE'); });
	typeGrid.init();
}

function findTypeGridList()
{
    var url = contextPath + "/maBmDailyChart.do";
    maBmDailyChartForm.elements['strutsAction'].value = '<%=MaBmDailyChartAction.TYPE_LIST_FIND%>';

    typeGrid.clearAll();
    setLoading("typegridbox");

    $.post(url,FormQueryString(maBmDailyChartForm), function(_data){
    	typeGrid.parse(_data,"js");
    	closeModal();
    });
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	//validation
	if(checkValidation()) return;
	setModal();
	findTypeGridList();

}
/**
*  TYPE엑셀 다운
*/
function goTypeExcel()
{
	excelAction(typeGrid);
} 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maBmDailyChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maBmDailyChartDTO.filterPlantId"/>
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
				<!-- 일자 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.yyyymm"/></label>
					<div class="input_box">
						<html:text property="maBmDailyChartDTO.filterYyyymm" tabindex="10" />
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maBmDailyChartDTO.filterPlantDesc" tabindex="20" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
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
					<a href="javascript:goTypeExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="typegridbox" style="width:100%; height:420px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>