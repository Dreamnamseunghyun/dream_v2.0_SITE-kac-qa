
<%--===========================================================================
상세
author  kim21017
version $Id: invtPhaseDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ page import="common.bean.User"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@page import="dream.invt.list.action.InvtPhaseDetailAction"%>
<html>
<head>
<!--답변사항 -->
<title><bean:message key="LABEL.questionPoint"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var mainMngAc, crityRow;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else goUpdate();
	
	setTitle("invtPhaseDetailDTO.invtProcLtypeDesc","invtPhaseDetailDTO.invtProcStypeDesc");
	setForUpdate();
	
	acSysDesc("invtPhaseDetailDTO.invtphaseStatusDesc","invtPhaseDetailDTO.invtphaseStatus","INVTPHASE_STATUS", true);
}

function goUpdate()
{
	setReadOnly("invtPhaseDetailDTO.colName");
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAINVTPHASE_ID');
}

function setSequenceVal(sequenceVal)
{
	invtPhaseDetailForm.elements['invtPhaseDetailDTO.rcmcrityId'].value = sequenceVal;
}

function goSave(){
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	
	if(ckCreate(currentPageId)) invtPhaseDetailForm.strutsAction.value = '<%=InvtPhaseDetailAction.INVT_PHASE_DETAIL_INPUT%>';
	else invtPhaseDetailForm.strutsAction.value = '<%= InvtPhaseDetailAction.INVT_PHASE_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/invtPhaseDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(invtPhaseDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(invtPhaseDetailForm.elements['invtPhaseDetailDTO.invtphaseId'].value);

    getTopPage().afterSaveAll(currentPageId);
    
    goUpdate();
}


//-->
</script>

</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/invtPhaseDetail.do">
<html:hidden property="strutsAction"/>

<html:hidden property="invtCommonDTO.invtlistId"/>
<html:hidden property="invtCommonDTO.invtphaseId"/>

<html:hidden property="invtPhaseDetailDTO.invtlistId"/>
<html:hidden property="invtPhaseDetailDTO.invtphaseId"/>

<html:hidden property="invtPhaseDetailDTO.invtprcphId"/>
<html:hidden property="invtPhaseDetailDTO.invtProcLtype"/>
<html:hidden property="invtPhaseDetailDTO.invtProcStype"/>
<html:hidden property="invtPhaseDetailDTO.invtphaseStatus"/>

    <!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">

			<!-- 순서 -->
			<div class="field">
				<label><bean:message key="LABEL.seqNo"/></label>
				<div class="input_read">
					<html:text property="invtPhaseDetailDTO.ordNo" tabindex="10" readonly="true"/>
				</div>
			</div>
			<!-- 진행상태 -->
            <div class="field">
                <label><bean:message key="LABEL.proStatus"/></label>
                <div class="input_box">
                    <html:text property="invtPhaseDetailDTO.invtphaseStatusDesc" tabindex="20" />
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
                </div>
            </div>
            
            
			<!-- 대분류 -->
			<div class="field">
				<label><bean:message key="LABEL.lType"/></label>
				<div class="input_read">
					<html:text property="invtPhaseDetailDTO.invtProcLtypeDesc" tabindex="30" readonly="true"/>
				</div>
			</div>
			<!-- 소분류 -->
			<div class="field">
				<label><bean:message key="LABEL.sType"/></label>
				<div class="input_read">
					<html:text property="invtPhaseDetailDTO.invtProcStypeDesc" tabindex="40" readonly="true"/>
				</div>
			</div>
			
			
			<!-- 관련문서 -->
			<div class="field">
				<label><bean:message key="LABEL.refDoc"/></label>
				<div class="input_read">
					<html:text property="invtPhaseDetailDTO.refDoc" tabindex="50" readonly="true"/>
				</div>
			</div>
			<!-- 문서번호-->
			<div class="field">
				<label><bean:message key="LABEL.invtDocNo"/></label>
				<div class="input_read">
					<html:text property="invtPhaseDetailDTO.invtDocNo" tabindex="60" readonly="true"/>
				</div>
			</div>
			
			
			<!-- 시작일자 -->
			<div class="field">
				<label><bean:message key="LABEL.startDate"/></label>
				<div class="input_box">
					<html:text property="invtPhaseDetailDTO.startDate" tabindex="70" />
					<p class="open_calendar">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 종료일자 -->
			<div class="field">
				<label><bean:message key="LABEL.endDate"/></label>
				<div class="input_box">
					<html:text property="invtPhaseDetailDTO.endDate" tabindex="80" />
					<p class="open_calendar">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			
			
			<!-- 유관부서-->
            <div class="field">
                <label><bean:message key="LABEL.refDept"/></label>
                <div class="input_read">
                    <html:text property="invtPhaseDetailDTO.refDepart" tabindex="90" readonly="true"/>
                </div>
            </div>
			<!-- 투자금액-->
			<div class="field">
				<label><bean:message key="LABEL.invtAmt"/></label>
				<div class="input_box">
					<html:text property="invtPhaseDetailDTO.actualAmt" tabindex="100" styleClass="num"/>
				</div>
			</div>
			
			
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="invtPhaseDetailDTO.remark" styleClass="ta50" tabindex="110" />
				</div>
			</div>
			
			
		</div>
	</div><!--article_box end-->
</html:form> 
</body>
</html>