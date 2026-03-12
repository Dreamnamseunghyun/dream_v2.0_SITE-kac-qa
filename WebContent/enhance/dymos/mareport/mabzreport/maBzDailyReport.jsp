<%--===========================================================================
몬테레이 레포트
author  kim21017
version $Id: maBzReport.jsp,v 1.5 2014/07/02 04:13:54 kim21017 Exp $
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
<%@ page import="enhance.dymos.mareport.mabzreport.action.MaBzDailyReportAction"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 몬테레이 레포트 -->
<title><bean:message key='MENU.BZDAILYREPORT' /></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">

<script language="javascript">
<!--//
var lang = loginUser.locale;

/** 자동완성 변수 */
var plantTypeAc;

function loadPage() 
{
	maBzDailyReportForm.elements['maBzDailyReportCommonDTO.filterYear'].value = getToday();
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maBzDailyReportForm.elements['maBzDailyReportCommonDTO.filterPlantId'].value = loginUser.plant;
		maBzDailyReportForm.elements['maBzDailyReportCommonDTO.filterPlantDesc'].value = loginUser.plantDesc;
	}
	

	plantTypeAc = new autoC({"maBzDailyReportCommonDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setKeyName("maBzDailyReportCommonDTO.filterPlantId");
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setAcResultMap({
        "maBzDailyReportCommonDTO.filterPlantId":"plant"
    });
	plantTypeAc.init();
}

function goReportprint()
{
	if(checkValidation()) return;
	startReportCall('report');
}
	
function startReportCall(form)
{
	var date = maBzDailyReportForm.elements['maBzDailyReportCommonDTO.filterYear'].value.replace(/-/gi,'');

	if(form=='report')
	{
		//브라질 일일 레포트
		 reportCall('bzDailyReport','bzDailyReport', "<%=user.getCompNo()%>", "<%=user.getUserId()%>",date,lang,maBzDailyReportForm.elements['maBzDailyReportCommonDTO.filterPlantId'].value); 
	}
	else
	{
		//브라질일일(교대별) 레포트
		 reportCall('bzShiftDailyReport','bzShiftDailyReport', "<%=user.getCompNo()%>", "<%=user.getUserId()%>",date,lang,maBzDailyReportForm.elements['maBzDailyReportCommonDTO.filterPlantId'].value);
	}
}

function goBzshiftprint()
{
	if(checkValidation()) return;
	startReportCall('shift');
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
	<html:form action="/maBzDailyReport.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maBzDailyReportCommonDTO.filterPlantId"/>
		<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="MENU.CZECHREPORT"/></div>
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
			<div class="form_box">
				<!-- 일자 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.woDate"/></label>
					<div class="input_box">
						<html:text property="maBzDailyReportCommonDTO.filterYear" tabindex="10" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.plant"/></label>
					<div class="input_read">
						<html:text property="maBzDailyReportCommonDTO.filterPlantDesc" tabindex="20" readonly="true" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
			</div>
		</div><!--article_box end-->
	 </div> <!--  End of section_wrap -->
	</html:form>
</BODY>
</html>