<%--===========================================================================
자격증관리 이력
author  kim21017
version $Id: eduMngCertHistDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="enhance.kac.edu.mng.cert.action.EduMngCertHistDetailAction"%>
<html>
<head>
<!-- 자격증관리 이력-->
<title><bean:message key="TAB.eduMngCertHistList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	goUpdate();
	
    setForUpdate();
    setTitle("eduMngCertHistDetailDTO.eduCertDesc", "eduMngCertHistDetailDTO.eduUsrCertStatusDesc");
    
    setFunction();
}
function setFunction()
{
    // 자격증 구분
    acSysDesc("eduMngCertHistDetailDTO.eduUsrCertTypeDesc", "eduMngCertHistDetailDTO.eduUsrCertType", "EDUUSRCERT_TYPE", true);
    // 자격증 상태
    acSysDesc("eduMngCertHistDetailDTO.eduUsrCertStatusDesc", "eduMngCertHistDetailDTO.eduUsrCertStatus", "EDUUSRCERT_H_STATUS", true); 
}

function goInput()
{
}
function goUpdate()
{
}

function goTabPage(pageId) 
{
    var form = document.eduMngCertHistDetailForm;
    goCommonTabPage(form, '' , pageId);
}

/**
 * 저장
 */ 
function goSave()
{
    //================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;

   _beforeStrutsAction =  eduMngCertHistDetailForm.strutsAction.value;
    //strutsAction 셋팅.
    eduMngCertHistDetailForm.strutsAction.value = '<%=EduMngCertHistDetailAction.DETAIL_UPDATE%>';
    
    var actionUrl = contextPath + "/eduMngCertHistDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduMngCertHistDetailForm), 'afterSave');
}

/*
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	if (!checkHttpXml(ajaxXmlDoc)) return; 
	
    if (parent.goSearch) parent.goSearch();
    
    setTitle("eduMngCertHistDetailDTO.eduCertDesc", "eduMngCertHistDetailDTO.eduUsrCertStatusDesc");
    getTopPage().afterSaveAll(currentPageId);
}

function afterAutoCmpt(code, rtnJsonArry)
{
	if(code=="eduMngCertHistDetailDTO.eduUsrCertStatusDesc"
			&& "C"==eduMngCertHistDetailForm.elements['eduMngCertHistDetailDTO.eduUsrCertStatus'].value)
    {
		// 취소인 경우 유효일자 데이터 없음.(기본값)
		eduMngCertHistDetailForm.elements['eduMngCertHistDetailDTO.expDate'].value = "";
    }
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/eduMngCertHistDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="eduMngCertCommonDTO.eduUsrCertId"/>
	<html:hidden property="eduMngCertHistDetailDTO.eduUsrCertHistId"/>
	<html:hidden property="eduMngCertHistDetailDTO.eduUsrCertId"/>
	<html:hidden property="eduMngCertHistDetailDTO.eduCertId"/>
	<html:hidden property="eduMngCertHistDetailDTO.eduUsrCertStatus"/>
	<html:hidden property="eduMngCertHistDetailDTO.eduUsrCertType"/>
	<html:hidden property="eduMngCertHistDetailDTO.issueAuth"/>
	<html:hidden property="eduMngCertHistDetailDTO.stopDate"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 자격증명 -->
			<div class="field">
				<label>자격증명</label>
				<div class="input_read">
					<html:text property="eduMngCertHistDetailDTO.eduCertDesc" tabindex="10" readonly="true"/>
				</div>
			</div>
			<!-- 자격증 구분 -->
			<div class="field">
				<label>자격증 구분 </label>
				<div class="input_box">
					<html:text property="eduMngCertHistDetailDTO.eduUsrCertTypeDesc" tabindex="10"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 자격증 상태 -->
			<div class="field">
				<label>자격증 상태</label>
				<div class="input_box">
					<html:text property="eduMngCertHistDetailDTO.eduUsrCertStatusDesc" tabindex="10"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 취득일자 -->
			<div class="field">
				<label>취득일자</label>
                <div class="calendar_wrap">
                    <div class="input_box input_carendar">
						<html:text property="eduMngCertHistDetailDTO.issueDate" tabindex="10"/>
	                    <p class="open_calendar"><span>날짜</span></p>
                    </div>
				</div>
			</div>
			<!-- 유효일자 -->
			<div class="field">
				<label>유효일자</label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="eduMngCertHistDetailDTO.expDate" tabindex="10"/>
						<p class="open_calendar"><span>날짜</span></p>
                    </div>
				</div>
			</div>
			<!-- 비고 -->
	    	<div class="field_long">
				<label>비고</label>
				<div class="input_box">
					<html:text property="eduMngCertHistDetailDTO.remark" tabindex="10" styleClass="ta50"/>
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>