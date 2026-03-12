<%--===========================================================================
설비종류별 부품
author  kim21017
version $Id: maEqCtgPartDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.asset.categ.list.action.MaEqCtgPartDetailAction"%>
<html>
<head>
<!-- 부품코드-->
<title><bean:message key="LABEL.partCode"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
var partNoAc;
var eqCtgAsmbAc;
var isUse;

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	if(maEqCtgPartDetailForm.elements['maEqCtgPartDetailDTO.useQty'].value=='')
	maEqCtgPartDetailForm.elements['maEqCtgPartDetailDTO.useQty'].value = '1';
	
	setTitle("maEqCtgPartDetailDTO.partDesc");
	setForUpdate();
	
	/* $("input[name='maEqCtgPartDetailDTO.partNo']").on({
		"keyup":function(e){
			valPartNo('maEqCtgPartDetailDTO.partId','maEqCtgPartDetailDTO.partNo','maEqCtgPartDetailDTO.partDesc', true);
		}
	}); */

    
    partNoAc = new autoC({"maEqCtgPartDetailDTO.partNo":"part_no"});
    partNoAc.setTable("TAPARTS");
    partNoAc.setAcResultMap({
        "maEqCtgPartDetailDTO.partId":"part_id"
        ,"maEqCtgPartDetailDTO.partDesc":"partNameSize"
    });
    partNoAc.setKeyName("maEqCtgPartDetailDTO.partId");
    partNoAc.init();
    
    
    eqCtgAsmbAc = new autoC({"maEqCtgPartDetailDTO.eqCtgAsmbDesc":"description"});
    eqCtgAsmbAc.setAcConditionMap({
		"comp_no":loginUser.compNo
  	   });
    eqCtgAsmbAc.setAcDConditionMap({
    	"eqctg_id":"maEqCatalogCommonDTO.eqCtgId"
    });
    eqCtgAsmbAc.setTable("TAEQCTGASMB");
    eqCtgAsmbAc.setKeyName("maEqCtgPartDetailDTO.eqCtgAsmbId");
    eqCtgAsmbAc.setAcResultMap({
        "maEqCtgPartDetailDTO.eqCtgAsmbId":"eq_ctg_asmb_id"
    });
    eqCtgAsmbAc.init();

    acSysDesc("maEqCtgPartDetailDTO.isUse","maEqCtgPartDetailDTO.isUse","IS_USE",true);
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAEQ_CTG_PART_ID');
	maEqCtgPartDetailForm.elements['maEqCtgPartDetailDTO.isUse'].value = 'Y';
}

function setSequenceVal(sequenceVal)
{
	maEqCtgPartDetailForm.elements['maEqCtgPartDetailDTO.eqCtgPartId'].value = sequenceVal;
}

function goSave(){
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	
	if(ckCreate(currentPageId)) maEqCtgPartDetailForm.strutsAction.value = '<%=MaEqCtgPartDetailAction.EQ_CTG_PART_DETAIL_INPUT%>';
	else maEqCtgPartDetailForm.strutsAction.value = '<%= MaEqCtgPartDetailAction.EQ_CTG_PART_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/maEqCtgPartDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maEqCtgPartDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    parent.goSearch();
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maEqCtgPartDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maEqCatalogCommonDTO.eqCtgId"/>
	<html:hidden property="maEqCtgPartDetailDTO.eqCtgPartId"/>
	<html:hidden property="maEqCtgPartDetailDTO.eqCtgAsmbId"/>
	<html:hidden property="maEqCtgPartDetailDTO.partId"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 부품코드 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.partCode"/></label>
				<div class="input_box">
					<html:text property="maEqCtgPartDetailDTO.partNo" tabindex="10"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 부품명/규격 -->
			<div class="field">
				<label><bean:message key="LABEL.partNameSize"/></label>
				<div class="input_read">
					<html:text property="maEqCtgPartDetailDTO.partDesc" readonly="true" />
				</div>
			</div>
			<!-- 사용수량 -->
			<div class="field">
				<label><bean:message key="LABEL.useQty"/></label>
				<div class="input_box">
					<html:text property="maEqCtgPartDetailDTO.useQty" tabindex="20" styleClass="num"/>
				</div>
			</div>
			<!-- 작업부위 -->
			<div class="field">
				<label><bean:message key="LABEL.workPart"/></label>
				<div class="input_box">
					<html:text property="maEqCtgPartDetailDTO.eqCtgAsmbDesc" tabindex="30"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.ordNo"/></label>
				<div class="input_box">
					<html:text property="maEqCtgPartDetailDTO.ordNo" tabindex="40"/>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.isUse"/></label>
				<div class="input_box">
					<html:text property="maEqCtgPartDetailDTO.isUse" tabindex="50"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>