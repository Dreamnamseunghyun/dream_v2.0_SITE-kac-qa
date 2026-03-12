<%--===========================================================================
점검일정 변경
author  kim21017
version $Id: workCalPmRInsChangeSched.jsp,v 1.0 2015/12/04 04:13:54 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="dream.work.cal.pmrinsyear.action.WorkCalPmRInsChangeSchedAction"%>
<html:html>
<head>
<!-- 제정 -->
<title><bean:message key='MENU.INSPDATE' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">

<script language="javascript">

var eqCtgAc;
function loadPage() 
{
	$(".stitle_tx").text('<bean:message key="LABEL.changeSched"/>');
	setForUpdate();
}

/**
 * 생성
 */
function goSave()
{
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	
	//strutsAction 셋팅.
	workCalPmRInsChangeSchedForm.strutsAction.value = '<%=WorkCalPmRInsChangeSchedAction.WORK_CAL_PM_RINS_CHANGE%>'; 
	
	var actionUrl = contextPath + "/workCalPmRInsChangeSched.do";
	XMLHttpPost(actionUrl, FormQueryString(workCalPmRInsChangeSchedForm), 'afterSave');
}

/**
  * 저장후 호출
  */
function afterSave(ajaxXmlDoc)
{
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	
	//저장 후 설비 리스트 조회
	if (parent.searchList)	parent.searchList();
	getTopPage().afterSaveAll(currentPageId);
	
	alertMessage1('<bean:message key="MESSAGE.MSG0196"/>');
	
	goCloseLayer();
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
	<html:form action="/workCalPmRInsChangeSched" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="workCalPmRInsChangeSchedDTO.pmInsSchedId" />
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.regislate"/></div>
			</div>
			<div class="function_box detail">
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
			<!-- 점검일자 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.date"/></label>
				<div class="input_box">
					<html:text property="workCalPmRInsChangeSchedDTO.changeDate" tabindex="10" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<div class="field_blank"></div>
			<div class="field_blank"></div>
			<div class="field_blank"></div>
			<div class="field_blank"></div>
			<div class="field_blank"></div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
	</div> <!--  end section_wrap -->
</html:form>
</body>
</html:html>