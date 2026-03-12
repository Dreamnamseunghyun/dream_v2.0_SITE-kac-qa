<%--===========================================================================
전파혼신상세
author  kim21017
version $Id: radioIntrDetail.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page
	import="dream.radio.intr.action.RadioIntrDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<html:html>
<head>
<!-- 전파혼신 -->
<title><bean:message key='MENU.RADIOINTR' /></title>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
<!-- //

/** 자동완성 변수 */
var eqLocAc;
var equipAc;
var sysCode=acSysDesc("radioIntrDetailDTO.radiointrmngStatusDesc","radioIntrDetailDTO.radiointrmngStatus","RADIOINTRMNG_STATUS");

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else goUpdate();
	
    setTitle("radioIntrDetailDTO.equipDesc");
    //For Save
    setForUpdate();
    
    eqLocAc = new autoC({"radioIntrDetailDTO.eqlocDesc":"full_desc"});
    eqLocAc.setTable("TAEQLOC");
    eqLocAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eqLocAc.setKeyName("radioIntrDetailDTO.eqlocId");
   eqLocAc.setAcResultMap({
        "radioIntrDetailDTO.eqlocId":"eqloc_id"
    });
   eqLocAc.init();
    //피혼신국 자동완성
    equipAc = new autoC({"radioIntrDetailDTO.equipDesc":"description"});
    equipAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    equipAc.setTable("TAEQUIPMENT");
  	equipAc.setKeyName("radioIntrDetailDTO.equipId");
    equipAc.setAcResultMap({
        "radioIntrDetailDTO.equipId":"equip_id"
        ,"radioIntrDetailDTO.eqlocId":"eqloc_id"
        ,"radioIntrDetailDTO.eqlocDesc":"eqLocDesc"
    });
    equipAc.init();
   
  	//전파혼신상태
    acSysDesc("radioIntrDetailDTO.radiointrmngStatusDesc","radioIntrDetailDTO.radiointrmngStatus","RADIOINTRMNG_STATUS",true);
    
    
}

/**
 * 입력
 */
function goInput()
{
    sequenceNextVal('SQARADIOINTRMNG_ID');
    radioIntrDetailForm.elements['radioIntrDetailDTO.radiointrmngStatus'].value = 'W';
    sysCode.exec();
}
function setSequenceVal(sequenceVal)
{
    radioIntrDetailForm.elements['radioIntrDetailDTO.radiointrmngId'].value = sequenceVal;
    radioIntrDetailForm.elements['radioIntrCommonDTO.radiointrmngId'].value = sequenceVal;
}
/**
 * 수정
 */
function goUpdate()
{
	
}


function goOpen(pageId)
{
    goTabPage(pageId);
}
    
function goTabPage(pageId)
{
	var form = document.radioIntrDetailForm;

	if(pageId == "maDocLibList" || pageId == "radioIntrDocLibList")
	{	
		radioIntrDetailForm.elements['maDocLibCommonDTO.objectId'].value = radioIntrDetailForm.elements['radioIntrCommonDTO.radiointrmngId'].value;
		radioIntrDetailForm.elements['maDocLibCommonDTO.objectType'].value = "RADIOINTR";
		radioIntrDetailForm.elements['maDocLibCommonDTO.description'].value = radioIntrDetailForm.elements['radioIntrDetailDTO.radiointrmngStatus'].value;
		goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
	}
	else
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
    if(ckCreate(currentPageId)) radioIntrDetailForm.strutsAction.value = "<%=RadioIntrDetailAction.DETAIL_INPUT%>";
    else radioIntrDetailForm.strutsAction.value = "<%=RadioIntrDetailAction.DETAIL_UPDATE%>";
		var actionUrl = contextPath + "/radioIntrDetail.do";
		XMLHttpPost(actionUrl, FormQueryString(radioIntrDetailForm),'afterSave');
	}

	/**
	 * 저장후 호출
	 */
	function afterSave(ajaxXmlDoc) {
		//=====================================
		if (!checkHttpXml(ajaxXmlDoc))
			return;
		//=====================================
		if (parent.findGridRow)parent.findGridRow(radioIntrDetailForm.elements['radioIntrDetailDTO.radiointrmngId'].value);

		radioIntrDetailForm.elements['radioIntrCommonDTO.radiointrmngId'].value = radioIntrDetailForm.elements['radioIntrDetailDTO.radiointrmngId'].value;
		getTopPage().afterSaveAll(currentPageId);
		setTitle("radioIntrDetailDTO.equipDesc");

	}
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

	<html:form action="/radioIntrDetail">
		<html:hidden property="strutsAction" />
		<html:hidden property="radioIntrCommonDTO.radiointrmngId" /><!-- Key -->
		<html:hidden property="radioIntrDetailDTO.radiointrmngId" />
		<html:hidden property="radioIntrDetailDTO.radiointrmngStatus" />
		<html:hidden property="radioIntrDetailDTO.equipId" />
		<html:hidden property="radioIntrDetailDTO.eqlocId" />

 	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.description" />

		<div class="article_box">
			<div class="form_box">
				<!-- 피혼신국명 -->
				<div class="field">
					<label><bean:message key="LABEL.radioEquipDesc" /></label>
					<div class="input_box">
						<html:text property="radioIntrDetailDTO.equipDesc" tabindex="10" />
						<p class="open_spop"><a> <span>조회</span></a></p>
					</div>
				</div>
				<!-- 전파혼신상태 -->
				<div class="field">
					<label><bean:message key="LABEL.radiointrmngStatus" /></label>
					<div class="input_box">
						<html:text property="radioIntrDetailDTO.radiointrmngStatusDesc" tabindex="15" />
						<p class="open_spop"><a> <span>조회</span></a></p>
					</div>
				</div>
				<!-- 위치 -->
				<div class="field_long">
					<label><bean:message key="LABEL.eqloc5" /></label>
					<div class="input_box">
						<html:text property="radioIntrDetailDTO.eqlocDesc" tabindex="20" />
						<p class="open_spop"><a> <span>조회</span></a></p>
					</div>
				</div>
				<!-- 주파수 -->
				<div class="field">
					<label><bean:message key="LABEL.frequency" /></label>
					<div class="input_box">
						<html:text property="radioIntrDetailDTO.freq" tabindex="25" />
					</div>
				</div>
				<!-- 혼신발생일자 -->
				<div class="field">
					<label><bean:message key="LABEL.intrDate" /></label>
					<div class="input_box input_carendar">
						<html:text property="radioIntrDetailDTO.intrDate" tabindex="30" />
						<p class="open_calendar"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 측정장비 -->
				<div class="field_long">
					<label><bean:message key="LABEL.insGear" /></label>
					<div class="input_box">
						<html:text property="radioIntrDetailDTO.insGear" tabindex="35" />
					</div>
				</div>
				<!-- 조사위치 -->
				<div class="field">
					<label><bean:message key="LABEL.insLoc" /></label>
					<div class="input_box">
						<html:text property="radioIntrDetailDTO.insLoc" tabindex="40" />
					</div>
				</div>
				<!-- 점검기관 -->
				<div class="field">
					<label><bean:message key="LABEL.insInsti" /></label>
					<div class="input_box">
						<html:text property="radioIntrDetailDTO.insInsti" tabindex="45" />
					</div>
				</div>
				<!-- 조사결과 -->
				<div class="field_long">
					<label><bean:message key="LABEL.insResult" /></label>
					<div class="input_box">
						<html:textarea property="radioIntrDetailDTO.insResult" styleClass="ta150" tabindex="100" />
					</div>
				</div>
				
				<!-- 추진경위 -->
				<div class="field_long">
					<label><bean:message key="LABEL.insReason" /></label>
					<div class="input_box">
						<html:textarea property="radioIntrDetailDTO.insReason" styleClass="ta150" tabindex="110" />
					</div>
				</div>
			</div>
			<!-- End of Form_box -->
		</div>
		<!-- End of Article_box -->
	</html:form>
</body>
</html:html>
