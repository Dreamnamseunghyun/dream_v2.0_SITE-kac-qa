<%--===========================================================================
메일수신자설정 - 상세
author  kim21017
version $Id: maMailDetail.jsp,v 1.0 2015/12/04 04:13:54 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="dream.mgr.mail.action.MaMailDetailAction"%>
<html:html>
<head>
<!-- 제목 -->
<title><bean:message key='LABEL.title' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">

function loadPage() 
{
	// 사용여부
    acSysDesc("maMailDetailDTO.isActive","maMailDetailDTO.isActive","IS_USE", true);
	
	// 전송방법
	acSysDesc("maMailDetailDTO.methodTypeDesc","maMailDetailDTO.methodType","METHOD_TYPE", true);
	
	// 전송주기
	acSysDesc("maMailDetailDTO.timeTypeDesc","maMailDetailDTO.timeType","TIME_TYPE", true);
	
	if(ckCreate(currentPageId)) goInput();
	else 
	{
		goTabPage("maMailUsrList");
	}
	
	setTitle("maMailDetailDTO.mailDesc");
	
	setForUpdate();
}

function goInput()
{
	sequenceNextVal('SQAMAIL_LIST_ID');
}

function setSequenceVal(sequenceVal)
{
	maMailDetailForm.elements['maMailDetailDTO.mailListId'].value = sequenceVal;
	maMailDetailForm.elements['maMailCommonDTO.mailListId'].value = sequenceVal;
	
	goTabPage("maMailUsrList");
}

function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.maMailDetailForm;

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
	//strutsAction 셋팅.
	if(ckCreate(currentPageId)) maMailDetailForm.strutsAction.value = "<%=MaMailDetailAction.MAIL_DETAIL_INPUT%>";
	else maMailDetailForm.strutsAction.value = '<%=MaMailDetailAction.MAIL_DETAIL_UPDATE%>';
	
	var actionUrl = contextPath + "/maMailDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maMailDetailForm), 'afterSave');
}

/**
 * 메일발송
 */ 
function goSendmail()
{
	maMailDetailForm.strutsAction.value = '<%=MaMailDetailAction.MAIL_DETAIL_SEND%>';
	
	var actionUrl = contextPath + "/maMailDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maMailDetailForm), 'afterSendmail');
}

function afterSendmail(ajaxXmlDoc)
{
	if (!checkHttpXml(ajaxXmlDoc)) return;
	
	alertMessage1("메일 발송하였습니다.");
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
 	//=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     maMailDetailForm.elements['maMailCommonDTO.mailListId'].value = maMailDetailForm.elements['maMailDetailDTO.mailListId'].value;
     if (parent.findGridRow)	parent.findGridRow(maMailDetailForm.elements['maMailCommonDTO.mailListId'].value);
 	
     
     getTopPage().afterSaveAll(currentPageId);
 }
 
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maMailDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maMailCommonDTO.mailListId" />
	<html:hidden property="maMailDetailDTO.mailListId" />
	<html:hidden property="maMailDetailDTO.timeType" />
	<html:hidden property="maMailDetailDTO.methodType" />
	<div class="article_box" id="detailBox">
		<div class="form_box">
			<div class="field">
				<!-- 작업No -->
				<label class="check"><bean:message key="LABEL.workNum"/></label>
				<div class="input_box">
					<html:text property="maMailDetailDTO.mailListNo" tabindex="10"/>
				</div>
			</div>
			<div class="field">
				<!-- 제목 -->
				<label class="check"><bean:message key="LABEL.title"/></label>
				<div class="input_box">
					<html:text property="maMailDetailDTO.mailDesc" tabindex="20"/>
				</div>
			</div>
			<div class="field_long">
				<!-- 내용 -->
				<label><bean:message key="LABEL.contents"/></label>
				<div class="input_box">
					<html:text property="maMailDetailDTO.remark" tabindex="30" />
				</div>
			</div>
			<div class="field">
                <label class="check"><bean:message key="LABEL.transCycle"/></label>
                <div class="datetime_wrap">
                    <div class="input_box">
                        <html:text property="maMailDetailDTO.cycle" tabindex="40" styleClass="num"/>
                    </div>
                    <div class="input_box">
                        <html:text property="maMailDetailDTO.timeTypeDesc" tabindex="50" />
                        <p class="open_spop">
                            <a>
                            <span>조회</span></a>
                        </p>
                    </div>
                </div>
            </div>
			<div class="field">
				<!-- 전송방법 -->
				<label class="check"><bean:message key="LABEL.methodType"/></label>
				<div class="input_box">
					<html:text property="maMailDetailDTO.methodTypeDesc" tabindex="60" />
					<p class="open_spop">
						<a>
						<span>조회</span></a>
					</p>
				</div>
			</div>
			<div class="field">
				<!-- 사용여부 -->
				<label class="check"><bean:message key="LABEL.isActive"/></label>
				<div class="input_box">
					<html:text property="maMailDetailDTO.isActive" tabindex="70"/>
	                   <p class="open_spop">
	                       <a>
	                           <span>조회</span>
	                       </a>
	                   </p>
				</div>
			</div>
			<div class="field_long">
				<!-- 비고 -->
				<label><bean:message key="LABEL.transScript"/></label>
				<div class="input_box">
					<html:textarea property="maMailDetailDTO.script" styleClass="ta150" tabindex="80" />
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
	</html:form>
</body>
</html:html>