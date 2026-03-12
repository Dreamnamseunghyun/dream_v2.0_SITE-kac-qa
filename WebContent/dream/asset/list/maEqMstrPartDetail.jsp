<%--===========================================================================
구성자재
author  kim21017
version $Id: maEqMstrPartDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.asset.list.action.MaEqMstrPartDetailAction"%>
<html>
<head>
<!-- 구성자재-->
<title><bean:message key="TAB.maEqMstrPartList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

/** 자동완성 변성 */
var partNoAc;
var eqAsmbAc;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	setTitle("maEqMstrPartDetailDTO.partNo","maEqMstrPartDetailDTO.partDesc");
	setForUpdate();
	getParentEqId();
	
	/* $("input[name='maEqMstrPartDetailDTO.partNo']").on({
		"keyup":function(e){
			valPartNo('maEqMstrPartDetailDTO.partId','maEqMstrPartDetailDTO.partNo', 'maEqMstrPartDetailDTO.partDesc', true);
		}
	}); */
	

    
    partNoAc = new autoC({"maEqMstrPartDetailDTO.partNo":"part_no"});
    partNoAc.setTable("TAPARTS");
    partNoAc.setAcResultMap({
    	"maEqMstrPartDetailDTO.partDesc":"full_desc",
        "maEqMstrPartDetailDTO.partId":"part_id"
    });
    partNoAc.setKeyName("maEqMstrPartDetailDTO.partId");
    partNoAc.init();
    
    
    eqAsmbAc = new autoC({"maEqMstrPartDetailDTO.eqAsmbDesc":"description"});
    eqAsmbAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"equip_id":maEqMstrPartDetailForm.elements['maEqMstrPartDetailDTO.equipId'].value
  	   });
    eqAsmbAc.setTable("TAEQASMB");
    eqAsmbAc.setKeyName("maEqMstrPartDetailDTO.eqAsmbId");
    eqAsmbAc.setAcResultMap({
        "maEqMstrPartDetailDTO.eqAsmbId":"eqasmb_id"
    });
    eqAsmbAc.init();
}
//상세 설비번호 가져오기
function getParentEqId(){
	maEqMstrPartDetailForm.elements['maEqMstrPartDetailDTO.equipId'].value = parent.getEquipId();
}
function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAEQPART_ID');
}

function setSequenceVal(sequenceVal)
{
	maEqMstrPartDetailForm.elements['maEqMstrPartDetailDTO.eqPartId'].value = sequenceVal;
}

function goSave(){
	
	if(ckCreate(currentPageId)) maEqMstrPartDetailForm.strutsAction.value = '<%=MaEqMstrPartDetailAction.EQ_MSTR_PART_DETAIL_INPUT%>';
	else maEqMstrPartDetailForm.strutsAction.value = '<%= MaEqMstrPartDetailAction.EQ_MSTR_PART_DETAIL_UPDATE %>';
	var actionUrl = contextPath + "/maEqMstrPartDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maEqMstrPartDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(maEqMstrPartDetailForm.elements['maEqMstrPartDetailDTO.eqPartId'].value);
	if (parent.parent.goTotPriceReload)	parent.parent.goTotPriceReload(maEqMstrPartDetailForm.elements['maEqMstrPartDetailDTO.eqPartId'].value);	
	
	getTopPage().afterSaveAll(currentPageId);
}

//디테일에서 수정, 생성 저장 시 상위 디테일 reload

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maEqMstrPartDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maEqMstrCommonDTO.equipId"/>
	<html:hidden property="maEqMstrPartDetailDTO.eqPartId"/>
	<html:hidden property="maEqMstrPartDetailDTO.partId"/>
	<html:hidden property="maEqMstrPartDetailDTO.eqAsmbId"/>
	<html:hidden property="maEqMstrPartDetailDTO.equipId"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<div class="field">
				<label><bean:message key="LABEL.partNo"/></label>
				<div class="input_box">
					<html:text property="maEqMstrPartDetailDTO.partNo" tabindex="10"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 부품명/규격 -->
			<div class="field">
				<label><bean:message key="LABEL.partNameSize"/></label>
				<div class="input_read">
					<html:text property="maEqMstrPartDetailDTO.partDesc" readonly="true" />
				</div>
			</div>
			<!-- 구성수량 -->
			<div class="field">
				<label><bean:message key="LABEL.consistQty"/></label>
				<div class="input_box">
					<html:text property="maEqMstrPartDetailDTO.consistQty" tabindex="20" styleClass="num"/>
				</div>
			</div>
			<!-- 부위 -->
			<div class="field">
				<label><bean:message key="LABEL.asmb"/></label>
				<div class="input_box">
					<html:text property="maEqMstrPartDetailDTO.eqAsmbDesc" tabindex="30"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 최초출고일 -->
			<div class="field">
				<label><bean:message key="LABEL.issueFirstDate"/></label>
				<div class="input_read">
					<html:text property="maEqMstrPartDetailDTO.issueFirstDate" readonly="true"/>
				</div>
			</div>
			<!-- 총출고수량 -->
			<div class="field">
				<label><bean:message key="LABEL.totalUnstoringQty"/></label>
				<div class="input_read">
					<html:text property="maEqMstrPartDetailDTO.useQty" readonly="true" styleClass="num"/>
				</div>
			</div>
			<!-- 최종출고일 -->
			<div class="field">
				<label><bean:message key="LABEL.issueLastDate"/></label>
				<div class="input_read">
					<html:text property="maEqMstrPartDetailDTO.issueLastDate" readonly="true"/>
				</div>
			</div>
			<!-- 출고횟수 -->
			<div class="field">
				<label><bean:message key="LABEL.unstoringQty"/></label>
				<div class="input_read">
					<html:text property="maEqMstrPartDetailDTO.issueTime" readonly="true" styleClass="num"/>
				</div>
			</div>
			<!-- 총유지보수비용 -->
			<div class="field">
				<label><bean:message key="LABEL.totMaintPrice"/></label>
				<div class="input_box">
					<html:text property="maEqMstrPartDetailDTO.totMaintPrice" styleClass="num"/>
				</div>
			</div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>