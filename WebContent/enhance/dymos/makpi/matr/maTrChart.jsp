<%--===========================================================================
교육지표
author  kim21017
version $Id: maTrChart.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.matr.action.MaTrChartAction" %>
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
<!-- 교육지표 -->
<title><bean:message key='MENU.TRTYPEKPI'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var myGrid;			
var detailGrid;			

var lang = loginUser.locale;

/** 자동완성 변수 */
var plantTypeAc;

function loadPage() 
{
	//일자 세팅
	maTrChartForm.elements['maTrChartDTO.filterWrkDate'].value = 
		dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);

	initGrid();
	initDetailGrid();
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maTrChartForm.elements['maTrChartDTO.filterPlantId'].value = loginUser.plant;
		maTrChartForm.elements['maTrChartDTO.filterPlantDesc'].value = loginUser.plantDesc;
		
		goSearch();
	}
	
	plantTypeAc = new autoC({"maTrChartDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setKeyName("maTrChartDTO.filterPlantId");
	plantTypeAc.setAcResultMap({
        "maTrChartDTO.filterPlantId":"plant"
    });
	plantTypeAc.init();
}

/**
 * 목록 그리드 초기화
 */
function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	myGrid.setHeader("<bean:message key='LABEL.trType'/>"+",#cspan"
					+",<bean:message key='LABEL.month1'/>"
					+",<bean:message key='LABEL.month2'/>"
					+",<bean:message key='LABEL.month3'/>"
					+",<bean:message key='LABEL.month4'/>"
					+",<bean:message key='LABEL.month5'/>"
					+",<bean:message key='LABEL.month6'/>"
					+",<bean:message key='LABEL.month7'/>"
					+",<bean:message key='LABEL.month8'/>"
					+",<bean:message key='LABEL.month9'/>"
					+",<bean:message key='LABEL.month10'/>"
					+",<bean:message key='LABEL.month11'/>"
					+",<bean:message key='LABEL.month12'/>"
					+"");
	myGrid.setColumnIds("TRTYPE,GUBUN,MON1,MON2,MON3,MON4,MON5,MON6,MON7,MON8,MON9,MON10,MON11,MON12");
	myGrid.setInitWidths("160,100,60,60,60,60,60,60,60,60,60,60,60,60");
	myGrid.setColAlign("left,left,right,right,right,right,right,right,right,right,right,right,right,right");
	myGrid.setColTypes("ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro,ro");
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox"); setRowSpan(myGrid,"TRTYPE");});
	myGrid.attachEvent("onRowSelect", function(id,ind){
	});
	myGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	myGrid.init();
}

/**
 * 상세 그리드 초기화
 */
function initDetailGrid()
{
	detailGrid = new dhtmlXGridObject('detailgridbox');
    detailGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    detailGrid.setHeader("<bean:message key='LABEL.trType'/>"+",<bean:message key='LABEL.workDate'/>"
    			+",<bean:message key='LABEL.detail'/>"+",<bean:message key='LABEL.trCnt'/>"
				+",<bean:message key='LABEL.remark'/>"
				+"");
	detailGrid.setColumnIds("TRTYPE,WODATE,WODESC,WOCNT,REMARK");
	detailGrid.setInitWidths("100,100,300,100,200");
	detailGrid.setColAlign("left,center,left,right,left");
	detailGrid.setColTypes("ro,ro,ro,ro,ro");
	detailGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"detailgridbox");  });
	detailGrid.attachEvent("onRowSelect", function(id,ind){
	});
	detailGrid.attachEvent("onRowDblClicked", function(id,ind){
	});
	detailGrid.init();
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 목록 그리드에 셋팅한다.
 */
function findGridList()
{
    var url = contextPath + "/maTrChart.do";
    maTrChartForm.elements['strutsAction'].value = '<%=MaTrChartAction.LIST_FIND%>';

    myGrid.clearAll();
    setLoading("gridbox");
    
    $.post(url,FormQueryString(maTrChartForm), function(_data){
    	//조회 후 findDetailGridList 메서드 실행
    	myGrid.parse(_data,findDetailGridList,"js");
    });
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 상세 그리드에 셋팅한다.
 */
function findDetailGridList()
{
    var url = contextPath + "/maTrChart.do";
    maTrChartForm.elements['strutsAction'].value = '<%=MaTrChartAction.DETAIL_FIND%>';

    detailGrid.clearAll();
    setLoading("detailgridbox");
    
    $.post(url,FormQueryString(maTrChartForm), function(_data){
    	detailGrid.parse(_data,"js");
    });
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
 * 엑셀 다운
 */
 function goExcel()
 {
 	excelAction(myGrid);
 } 
/**
 * 상세 엑셀 다운
 */
 function goDetailExcel()
 {
 	excelAction(detailGrid);
 } 

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maTrChart.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maTrChartDTO.filterPlantId"/>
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
						<html:text property="maTrChartDTO.filterWrkDate" tabindex="10" />
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maTrChartDTO.filterPlantDesc" tabindex="20" />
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
					<a href="javascript:goExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:283px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.detail"/></div>
			</div>
			<div class="function_box list not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goDetailExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
					</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="detailgridbox" style="width:100%; height:283px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>