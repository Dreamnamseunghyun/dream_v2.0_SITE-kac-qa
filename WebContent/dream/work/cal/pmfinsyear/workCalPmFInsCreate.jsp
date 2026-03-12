<%--===========================================================================
점검 일정생성
author  kim21017
version $Id: workCalPmFInsCreate.jsp,v 1.0 2015/12/04 04:13:54 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="dream.work.cal.pmrinsyear.action.WorkCalPmFInsCreateAction"%>
<html:html>
<head>
<!-- 제정 -->
<title><bean:message key='MENU.AIRPLANINSECTION' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">

<script language="javascript">

var eqCtgAc;
function loadPage() 
{
	selectTitle();
	
	setForUpdate();
}

function selectTitle()
{
	var workKind = workCalPmFInsCreateForm.elements['workCalPmFInsCreateDTO.workKind'].value;
	
	if(workKind == "FPREINS")
	{
		$(".stitle_tx").text('<bean:message key="LABEL.FPREINSCREATE"/>');
	} 
	else if(workKind == "FPOSINS")
	{
		$(".stitle_tx").text('<bean:message key="LABEL.FPOSINSCREATE"/>');
	}
	else if(workKind == "FRSTINS")
	{
		$(".stitle_tx").text('<bean:message key="LABEL.FRSTINSCREATE"/>');
	}
	else if(workKind == "RPREINS")
	{
		$(".stitle_tx").text('<bean:message key="LABEL.RPREINSCREATE"/>');
	}
}

function goUpdate()
{
}

function goInput()
{
}

/**
 * 생성
 */
function goCreate()
{
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	
	//strutsAction 셋팅.
	workCalPmFInsCreateForm.strutsAction.value = '<%=WorkCalPmFInsCreateAction.WORK_CAL_PM_FINS_CREATE%>'; 
	
	setModal("일정 생성중입니다.");
	
	var actionUrl = contextPath + "/workCalPmFInsCreate.do";
	XMLHttpPost(actionUrl, FormQueryString(workCalPmFInsCreateForm), 'afterCreate');
}

/**
  * 저장후 호출
  */
function afterCreate(ajaxXmlDoc)
{
	var rtnValue = parseXmlDoc(ajaxXmlDoc, 'DESC');
	 
	// rtnValue[0] : 특별점검 존재여부, rtnValue[1] : 본검사만 생성가능
	if("Y" == rtnValue[1]) alertMessage1('<bean:message key="MESSAGE.MSG0194"/>');
	else if("Y" == rtnValue[0]) alertMessage1('<bean:message key="MESSAGE.MSG0195"/>'); 
	
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	closeModal();
	
	//저장 후 설비 리스트 조회
	if (parent.searchList)	parent.searchList();
	getTopPage().afterSaveAll(currentPageId);
	
	goCloseLayer();
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
	<html:form action="/workCalPmFInsCreate" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="workCalPmFInsCreateDTO.pmInsSchedId" />
	<html:hidden property="workCalPmFInsCreateDTO.equipId" />
	<html:hidden property="workCalPmFInsCreateDTO.workKind" />
	<html:hidden property="workCalPmFInsCreateDTO.workKindArr" />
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
					<html:text property="workCalPmFInsCreateDTO.createDate" tabindex="10" />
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