<%--===========================================================================
화변별 필드 상세 
author  kim21017
version $Id: maPgMngFieldDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.consult.program.page.action.MaPgMngFieldDetailAction"%>
<html>
<head>
<!--화면 - 필드 -->
<title><bean:message key="TAB.maPgMngFieldDetail"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("maPgMngFieldDetailDTO.fieldId");
	setForUpdate();
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAPGFIELD_ID');
	maPgMngFieldDetailForm.elements['maPgMngFieldDetailDTO.hiddenYn'].value = 'N';
	maPgMngFieldDetailForm.elements['maPgMngFieldDetailDTO.displayYn'].value = 'Y';
}

function setSequenceVal(sequenceVal)
{
	maPgMngFieldDetailForm.elements['maPgMngFieldDetailDTO.pgFieldId'].value = sequenceVal;
}

function goSave()
{
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	
	if(ckCreate(currentPageId)) maPgMngFieldDetailForm.strutsAction.value = '<%=MaPgMngFieldDetailAction.PG_FIELD_DETAIL_INPUT%>';
	else maPgMngFieldDetailForm.strutsAction.value = '<%= MaPgMngFieldDetailAction.PG_FIELD_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/maPgMngFieldDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maPgMngFieldDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(maPgMngFieldDetailForm.elements['maPgMngFieldDetailDTO.pgFieldId'].value);
    
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maPgMngFieldDetail.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maPgMngCommonDTO.pageId"/>
<html:hidden property="maPgMngFieldDetailDTO.pgFieldId"/>
<html:hidden property="maPgMngFieldDetailDTO.keyNo"/>
<html:hidden property="maPgMngFieldDetailDTO.keyType"/>
    <!-- searchbox 박스 Line -->
	       <div class="article_box">
	           <div class="form_box">
				<!-- 필드id -->
               <div class="field">
	               <label class="check"><bean:message key="LABEL.fieldId"/></label>
               	   <div class="input_box">
               	   		<html:text property="maPgMngFieldDetailDTO.fieldId" tabindex="10" />
             	   </div>
           	   </div>
				<!-- 숨김여부 -->
				<div class="field">
					<label><bean:message key="LABEL.hiddenYn"/></label>
					<div class="input_box">
							<html:text property="maPgMngFieldDetailDTO.hiddenYn" tabindex="20"
								onblur="valYn('maPgMngFieldDetailDTO.hiddenYn', true);"/>
							<p class="open_spop">
								<a href="javascript:lovTable('maPgMngFieldDetailDTO.hiddenYn', 'maPgMngFieldDetailDTO.hiddenYn','YN');">
									<span>조회</span>
								</a>
							</p>
					</div>
				</div>
				<!-- 화면순서 -->
				<div class="field">
	               <label><bean:message key="LABEL.ordNo"/></label>
               	   <div class="input_box">
               	   		<html:text property="maPgMngFieldDetailDTO.ordNo" tabindex="30" />
               	   </div>
				</div>
				<!-- 화면Display여부 -->
				<div class="field">
					<label><bean:message key="LABEL.displayYn"/></label>
					<div class="input_box">
							<html:text property="maPgMngFieldDetailDTO.displayYn" tabindex="40"
								onblur="valYn('maPgMngFieldDetailDTO.displayYn', true);"/>
							<p class="open_spop">
								<a href="javascript:lovTable('maPgMngFieldDetailDTO.displayYn', 'maPgMngFieldDetailDTO.displayYn','YN');">
									<span>조회</span>
								</a>
							</p>
					</div>
				</div>
				
				<!-- Label 명 -->
				<div class="field">
					<label><bean:message key="LABEL.labelName"/></label>
					<div class="input_box">
						<html:text property="maPgMngFieldDetailDTO.keyName" tabindex="50" 
							onblur="valLang('maPgMngFieldDetailDTO.keyType','maPgMngFieldDetailDTO.keyNo','maPgMngFieldDetailDTO.keyName', true);"/>
						<p class="open_spop"><a href="javascript:lovLang('maPgMngFieldDetailDTO.keyType','maPgMngFieldDetailDTO.keyNo', 'maPgMngFieldDetailDTO.keyName');"><span>조회</span></a></p>
					</div>
				</div>
				<!-- check YN -->
				<div class="field">
					<label><bean:message key="LABEL.checkYn"/></label>
					<div class="input_box">
							<html:text property="maPgMngFieldDetailDTO.checkYn" tabindex="60"
								onblur="valYn('maPgMngFieldDetailDTO.checkYn', true);"/>
							<p class="open_spop">
								<a href="javascript:lovTable('maPgMngFieldDetailDTO.checkYn', 'maPgMngFieldDetailDTO.checkYn','YN');">
									<span>조회</span>
								</a>
							</p>
					</div>
				</div>
				<!-- 필드 옵션 -->
				<div class="field">
					<label><bean:message key="LABEL.fieldOption"/></label>
					<div class="input_box">
						<html:text property="maPgMngFieldDetailDTO.fieldOptionDesc" tabindex="70" 
						onblur="valSysDir('maPgMngFieldDetailDTO.fieldOption', 'maPgMngFieldDetailDTO.fieldOptionDesc', 'FIELD_OPTION', true);"/>
						<p class="open_spop"><a href="javascript:lovSysDir('maPgMngFieldDetailDTO.fieldOption', 'maPgMngFieldDetailDTO.fieldOptionDesc','FIELD_OPTION');"><span>조회</span></a></p>
					</div>
				</div>
				<!-- Read Only -->
				<div class="field">
					<label><bean:message key="LABEL.readonlyYn"/></label>
					<div class="input_box">
							<html:text property="maPgMngFieldDetailDTO.readonlyYn" tabindex="80"
								onblur="valYn('maPgMngFieldDetailDTO.readonlyYn', true);"/>
							<p class="open_spop">
								<a href="javascript:lovTable('maPgMngFieldDetailDTO.readonlyYn', 'maPgMngFieldDetailDTO.readonlyYn','YN');">
									<span>조회</span>
								</a>
							</p>
					</div>
				</div>
				
				<!-- 항목설명 -->
                <div class="field_long">
                   <label><bean:message key="LABEL.fieldDesc"/></label>
                   <div class="input_box">
                        <html:textarea property="maPgMngFieldDetailDTO.fieldDesc" styleClass="ta50" tabindex="90" />
                   </div>
                </div>
                
			</div>
		</div><!--article_box end-->
</html:form> 
</body>
</html>