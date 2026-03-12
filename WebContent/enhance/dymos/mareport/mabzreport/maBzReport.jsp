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
<%@ page import="enhance.dymos.mareport.mabzreport.action.MaBzReportAction"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 몬테레이 레포트 -->
<title><bean:message key='MENU.CZECHREPORT' /></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">

<script language="javascript">
<!--//
var lang = loginUser.locale;

/** 자동완성 변수 */
var plantTypeAc;

function loadPage() 
{
	maBzReportForm.elements['maBzReportCommonDTO.filterYear'].value = getToday().substring(0,7);
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maBzReportForm.elements['maBzReportCommonDTO.filterPlantId'].value = loginUser.plant;
		maBzReportForm.elements['maBzReportCommonDTO.filterPlantDesc'].value = loginUser.plantDesc;
	}

	plantTypeAc = new autoC({"maBzReportCommonDTO.filterPlantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setKeyName("maBzReportCommonDTO.filterPlantId");
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setAcResultMap({
        "maBzReportCommonDTO.filterPlantId":"plant"
    });
	plantTypeAc.init();
}

function goReportprint()
{
	if(checkValidation()) return;
	startReportCall();
}
	
function startReportCall()
{
	 //국내설비 바코드
	 reportCall('bzReport','bzReport', "<%=user.getCompNo()%>", "<%=user.getUserId()%>",maBzReportForm.elements['maBzReportCommonDTO.filterYear'].value,lang,maBzReportForm.elements['maBzReportCommonDTO.filterPlantId'].value); 
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
	<html:form action="/maBzReport.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maBzReportCommonDTO.filterPlantId"/>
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
				<div class="field">
					<label class="check"><bean:message key="LABEL.year"/></label>
					<div class="input_read input_carendar">
						<html:text property="maBzReportCommonDTO.filterYear" tabindex="10" readonly="true"/>
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공장 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.plant"/></label>
					<div class="input_read">
						<html:text property="maBzReportCommonDTO.filterPlantDesc" tabindex="20" readonly="true" />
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