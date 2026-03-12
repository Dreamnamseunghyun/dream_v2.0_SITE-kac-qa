<%--===========================================================================
검사항목
author  jung7126
version $Id: maPmMstrPointDetail.jsp,v 1.0 2015/12/04 07:26:18 jung7126 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.work.pm.list.action.MaPmMstrPointDetailAction"%>
<html>
<head>
<!-- 점검항목-->
<title><bean:message key="LABEL.checkPoint"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
 	if(ckCreate(currentPageId)) goInput();
	setTitle("maPmMstrPointDetailDTO.pmPointNo","maPmMstrPointDetailDTO.checkPoint");
	setForUpdate();

	//수치판정구분  AC
    acSysDesc("maPmMstrPointDetailDTO.checkTypeDesc","maPmMstrPointDetailDTO.checkType","CHECK_TYPE",true);
	//사용여부  AC
    acSysDesc("maPmMstrPointDetailDTO.isActive","maPmMstrPointDetailDTO.isActive","IS_USE",true);
  	//성능확인점검결과여부  AC
    acSysDesc("maPmMstrPointDetailDTO.isFuncInsRslt","maPmMstrPointDetailDTO.isFuncInsRslt","IS_USE",true);
  	//수정사유  AC
    acSysDesc("maPmMstrPointDetailDTO.modReasonDesc","maPmMstrPointDetailDTO.modReason","MOD_REASON",true);
}
//상세 설비번호 가져오기
function getParentEqId()
{
	maPmMstrPointDetailForm.elements['maPmMstrPointDetailDTO.equipId'].value = parent.getEquipId();
}

function goInput(){
 	// 시퀀스를 조회한다.
 	sequenceNextVal('SQAPM_POINT_ID');
 	maPmMstrPointDetailForm.elements['maPmMstrPointDetailDTO.isActive'].value='Y';
 	maPmMstrPointDetailForm.elements['maPmMstrPointDetailDTO.checkType'].value = 'SEN';
	valSysDirCode('maPmMstrPointDetailDTO.checkType', 'maPmMstrPointDetailDTO.checkTypeDesc', 'CHECK_TYPE','', true);
}

function setSequenceVal(sequenceVal)
{
 	maPmMstrPointDetailForm.elements['maPmMstrPointDetailDTO.pmPointId'].value = sequenceVal;
 	maPmMstrPointDetailForm.elements['maPmMstrPointDetailDTO.pmPointNo'].value = "M"+sequenceVal;
}

function goSave()
{
	if(checkValidation()) return;
	
	if(ckCreate(currentPageId)) maPmMstrPointDetailForm.strutsAction.value = '<%=MaPmMstrPointDetailAction.PM_MSTR_POINT_DETAIL_INPUT%>';
	else maPmMstrPointDetailForm.strutsAction.value = '<%= MaPmMstrPointDetailAction.PM_MSTR_POINT_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/maPmMstrPointDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maPmMstrPointDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(maPmMstrPointDetailForm.elements['maPmMstrPointDetailDTO.pmPointId'].value);
	
    getTopPage().afterSaveAll(currentPageId);
}

function valPointAsmb()
{
	getParentEqId();
	valEqAsmb('maPmMstrPointDetailDTO.eqAsmbId','maPmMstrPointDetailDTO.eqAsmbDesc', true, M$('maPmMstrPointDetailDTO.equipId').value);
	
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maPmMstrPointDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maPmMstrCommonDTO.pmId"/>
	<html:hidden property="maPmMstrCommonDTO.pmPointId"/>
	<html:hidden property="maPmMstrCommonDTO.equipId"/>
	<html:hidden property="maPmMstrPointDetailDTO.pmPointId"/>
	<html:hidden property="maPmMstrPointDetailDTO.eqAsmbId"/>
	<html:hidden property="maPmMstrPointDetailDTO.checkType"/>
	<html:hidden property="maPmMstrPointDetailDTO.equipId"/>
	<html:hidden property="maPmMstrPointDetailDTO.modReason"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 점검순서 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.pmStepNum"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.stepNum" tabindex="10" styleClass="num"/>
				</div>
			</div>
			<!-- 점검번호 -->
			<div class="field">
				<label><bean:message key="LABEL.Z180.1009"/></label>
				<div class="input_read">
					<html:text property="maPmMstrPointDetailDTO.pmPointNo" tabindex="15" readonly="true" />
				</div>
			</div>
			<!-- 점검코드 -->
			<div class="field">
				<label><bean:message key="LABEL.pmAsmb"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.eqAsmbDesc" tabindex="20" />
				</div>
			</div>
			<!-- 점검항목 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.checkPoint"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.checkPoint" tabindex="30"/>
				</div>
			</div>
			<!-- 수치판정구분 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.checkType"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.checkTypeDesc" tabindex="60" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 표준치(적정기준) -->
			<div class="field">
				<label><bean:message key="LABEL.fitBasis"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.fitBasis" tabindex="40"/>
				</div>
			</div>
			<!-- 시행여부 -->
			<div class="field">
				<label><bean:message key="LABEL.isActive"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.isActive" tabindex="70"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 하한값 -->
			<div class="field">
				<label><bean:message key="LABEL.checkMin"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.checkMin" tabindex="80" styleClass="num10"/>
				</div>
			</div>
			<!-- 표준값 -->
			<div class="field">
				<label><bean:message key="LABEL.checkBasisVal"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.checkBasisVal" tabindex="90" styleClass="num10"/>
				</div>
			</div>
			<!-- 상한값 -->
			<div class="field">
				<label><bean:message key="LABEL.checkMax"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.checkMax" tabindex="100" styleClass="num10"/>
				</div>
			</div>
			<!-- 단위 -->
			<div class="field">
				<label><bean:message key="LABEL.uom"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.uom" tabindex="110"/>
				</div>
			</div>
			<!-- 성능확인점검결과여부 -->
			<div class="field">
				<label><bean:message key="LABEL.isFuncInsRslt"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.isFuncInsRslt" tabindex="70"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			
			<!-- hidden -->
			<!-- 점검방법 -->
			<div class="field">
				<label><bean:message key="LABEL.checkMethod"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.checkMethod" tabindex="50"/>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maPmMstrPointDetailDTO.remark" styleClass="ta50" tabindex="120"/>
				</div>
			</div>
			<!-- 측정치 -->
			<div class="field">
				<label><bean:message key="LABEL.initBasisVal"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.initBasisVal" tabindex="110"/>
				</div>
			</div>
			<!-- 수정값 -->
			<div class="field">
				<label><bean:message key="LABEL.modVal"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.modVal" tabindex="100" styleClass="num10"/>
				</div>
			</div>
			<!-- 수정사유 -->
			<div class="field">
				<label><bean:message key="LABEL.modReason"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.modReasonDesc" tabindex="70"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 수정일자 -->
			<div class="field">
				<label><bean:message key="LABEL.modDate"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.modDate" tabindex="100" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>

			
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>