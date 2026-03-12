<%--===========================================================================
비행검사결과입력 - 상세
author  gnhan
version $Id: kacFInsRsltInputDetail.jsp,v 1.0 2024/12/04 09:26:18 gnhan Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="enhance.kac.fins.rslt.action.KacFInsRsltInputDetailAction" %>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 비행검사결과입력-->
<title><bean:message key="PAGE.kacFInsRsltInputDetail"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else goUpdate();
	
	setTitle("kacFInsRsltInputDetailDTO.flyinsTypeDesc");
	setForUpdate();
	
	setFunction();
}

function setFunction()
{
    //검사구분
    flyinsTypeAc = new autoC({"kacFInsRsltInputDetailDTO.flyinsTypeDesc":"description"});
    flyinsTypeAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       ,"dir_type":"FLYINS_TYPE"
       });
    flyinsTypeAc.setTable("TACDUSRD");
    flyinsTypeAc.setKeyName("kacFInsRsltInputDetailDTO.flyinsTypeId");
    flyinsTypeAc.setAcResultMap({
        "kacFInsRsltInputDetailDTO.flyinsTypeId":"cdusrd_no"
    });
    flyinsTypeAc.init();
    
    /**설비  */
    equipDescAc = new autoC({"kacFInsRsltInputDetailDTO.itemNoDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   ,"CUSTOM":"EQ_STATUS IN('R','S')"
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
        "kacFInsRsltInputDetailDTO.equipId":"equip_id"
    });
    equipDescAc.init();
}

function goSave()
{
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	//================================

	if(ckCreate(currentPageId)) kacFInsRsltInputDetailForm.strutsAction.value = "<%=KacFInsRsltInputDetailAction.DETAIL_INPUT%>";
	else kacFInsRsltInputDetailForm.strutsAction.value = "<%=KacFInsRsltInputDetailAction.DETAIL_UPDATE%>";
	
	var actionUrl = contextPath + "/kacFInsRsltInputDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(kacFInsRsltInputDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    	
   	kacFInsRsltInputDetailForm.elements['kacFInsRsltCommonDTO.flyinshdrId'].value = kacFInsRsltInputDetailForm.elements['kacFInsRsltInputDetailDTO.flyinshdrId'].value;
    if (parent.findGridRow)	parent.findGridRow(kacFInsRsltInputDetailForm.elements['kacFInsRsltInputDetailDTO.flyinshdrId'].value);
    
    getTopPage().afterSaveAll(currentPageId);
    
	goUpdate();
}

function goInput()
{
	sequenceNextVal('SQAFLYINSHDR_ID');
	
	kacFInsRsltInputDetailForm.elements['kacFInsRsltInputDetailDTO.insDate'].value = getToday();
}

function setSequenceVal(sequenceVal)
{
	kacFInsRsltInputDetailForm.elements['kacFInsRsltInputDetailDTO.flyinshdrId'].value = sequenceVal;
	kacFInsRsltInputDetailForm.elements['kacFInsRsltCommonDTO.flyinshdrId'].value = sequenceVal;
}

function goOpen(_pageId)
{
    goTabPage(_pageId);
}

function goTabPage(_pageId)
{
    var form = document.kacFInsRsltInputDetailForm;
    goCommonTabPage(form, '' , _pageId);
}

function goUpdate()
{
	setReadOnly("kacFInsRsltInputDetailDTO.flyinsTypeDesc");
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/kacFInsRsltInputDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="kacFInsRsltCommonDTO.flyinshdrId"/>
	<html:hidden property="kacFInsRsltInputDetailDTO.flyinshdrId"/>
	<html:hidden property="kacFInsRsltInputDetailDTO.flyinsTypeId"/>
	<html:hidden property="kacFInsRsltInputDetailDTO.equipId"/>
	
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
		    <!-- 검사일자 -->
		    <div class="field">
				<label class="check"><bean:message key="LABEL.airportDesc"/></label>
				<div class="input_box">
					<html:text property="kacFInsRsltInputDetailDTO.insDate" tabindex="10"/>
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 검사구분 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.calType"/></label>
				<div class="input_box">
					<html:text property="kacFInsRsltInputDetailDTO.flyinsTypeDesc" tabindex="20"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 시설 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.equipment"/></label>
				<div class="input_box">
					<html:text property="kacFInsRsltInputDetailDTO.itemNoDesc" tabindex="30"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="kacFInsRsltInputDetailDTO.remark" styleClass="ta50" tabindex="40" />
				</div>
			</div>
			<!-- 입력자 -->
			<div class="field">
				<label><bean:message key="LABEL.Z180.1027"/></label>
				<div class="input_read">
					<html:text property="kacFInsRsltInputDetailDTO.crtBydesc" tabindex="50" readonly="true"/>
				</div>
			</div>
			<!-- 입력일 -->
			<div class="field">
				<label><bean:message key="LABEL.Z180.1026"/></label>
				<div class="input_read">
					<html:text property="kacFInsRsltInputDetailDTO.crtDate" tabindex="60" readonly="true"/>
				</div>
			</div>
			<!-- 수정자 -->
			<div class="field">
				<label><bean:message key="LABEL.Z180.1012"/></label>
				<div class="input_read">
					<html:text property="kacFInsRsltInputDetailDTO.updByDesc" tabindex="70" readonly="true"/>
				</div>
			</div>
			<!-- 수정일 -->
			<div class="field">
				<label><bean:message key="LABEL.Z180.1028"/></label>
				<div class="input_read">
					<html:text property="kacFInsRsltInputDetailDTO.updDate" tabindex="80" readonly="true"/>
				</div>
			</div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>