<%--===========================================================================
Work Mng Detail
author  kim21017
version $Id: workPmiFuncUserDetail.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.pmi.func.action.WorkPmiFuncUserDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<html:html>
<head>
<!-- 성능점검담장자 -->
<title><bean:message key='LABEL.mngFieldDesc' /></title>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
<!-- //
var apLocAc;
var empAc;
var eqCtgAc;
function loadPage() 
{
	//일정생성버튼
    
    
	if(ckCreate(currentPageId)){
		goInput();
	}
	
	setTitle("workPmiFuncUserDetailDTO.eqlocDesc");
    //For Save
    setForUpdate();
    
  	//현장명
    apLocAc = new autoC({"workPmiFuncUserDetailDTO.eqlocDesc":"full_desc"});
    apLocAc.setTable("TAEQLOC");
    apLocAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       ,"eqloc_lvl_type":"L"
       });
    apLocAc.setKeyName("workPmiFuncUserDetailDTO.eqlocId");
    apLocAc.setAcResultMap({
        "workPmiFuncUserDetailDTO.eqlocId":"eqloc_id"
    });
    apLocAc.init();
  
  	//설비종류
    eqCtgAc = new autoC({"workPmiFuncUserDetailDTO.eqctgDesc":"full_desc"});
    eqCtgAc.setTable("TAEQCTG");
    eqCtgAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       });
    eqCtgAc.setAcDConditionMap({
        "p_eqloc_id" : "workPmiFuncUserDetailDTO.eqlocId"
    });
    apLocAc.setKeyName("workPmiFuncUserDetailDTO.eqctgId");
    eqCtgAc.setAcResultMap({
        "workPmiFuncUserDetailDTO.eqctgId":"eqctg_id"
    });
    eqCtgAc.init();
    
  	//담당자
    empAc = new autoC({"workPmiFuncUserDetailDTO.empName":"empName"});
    empAc.setTable("TAEDUEMPHIST");
    empAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       });
    empAc.setKeyName("workPmiFuncUserDetailDTO.empId");
    empAc.setAcResultMap({
        "workPmiFuncUserDetailDTO.empId":"empId"
        ,"workPmiFuncUserDetailDTO.eqlocId":"eqlocId"
        ,"workPmiFuncUserDetailDTO.eqlocDesc":"eqlocDesc"
    });
    empAc.init();
}

// function afterAutoCmpt(code)
// {
// 	if("workPmiFuncUserDetailDTO.empName" == code)
// 	{
// 		var url = contextPath + "/workPmiFuncUserDetail.do";
<%-- 		var param = "&strutsAction=" + '<%=WorkPmiFuncUserDetailAction.VAL_EQLOC%>'  --%>
// 		+  "&" + FormQueryString(workPmiFuncUserDetailForm);
		
// 		XMLHttpPostVal(url, param, 'afterValidEqloc');
// 	}
// }

// function afterValidEqloc(ajaxXmlDoc){
	
// 	var code = '0';
// 	code = parseXmlDoc(ajaxXmlDoc, 'ID');
// 	desc = parseXmlDoc(ajaxXmlDoc, 'DESC');
	
// 	if(code != '0')
// 	{
// 		closeModal();
		
// 		workPmiFuncUserDetailForm.elements['workPmiFuncUserDetailDTO.eqlocId'].value = code;
// 		workPmiFuncUserDetailForm.elements['workPmiFuncUserDetailDTO.eqlocDesc'].value = desc;
// 	}
// }

/**
 * 입력
 */
function goInput()
{
    sequenceNextVal('SQAPMIFUNCUSER_ID');
   
}
function setSequenceVal(sequenceVal)
{
    workPmiFuncUserDetailForm.elements['workPmiFuncUserDetailDTO.pmifuncuserId'].value = sequenceVal;
    workPmiFuncUserDetailForm.elements['workPmiFuncUserCommonDTO.pmifuncuserId'].value = sequenceVal;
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
    var form = document.workPmiFuncUserDetailForm;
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
    if(ckCreate(currentPageId))	workPmiFuncUserDetailForm.strutsAction.value = "<%=WorkPmiFuncUserDetailAction.DETAIL_INPUT%>";
    else workPmiFuncUserDetailForm.strutsAction.value = "<%=WorkPmiFuncUserDetailAction.DETAIL_UPDATE%>";
    

	var actionUrl = contextPath + "/workPmiFuncUserDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(workPmiFuncUserDetailForm),'afterSave');
}

	/**
	 * 저장후 호출
	 */
function afterSave(ajaxXmlDoc) {
		//=====================================
		if (!checkHttpXml(ajaxXmlDoc))return;
		//=====================================
		if (parent.findGridRow)parent.findGridRow(workPmiFuncUserDetailForm.elements['workPmiFuncUserDetailDTO.pmifuncuserId'].value);

		getTopPage().afterSaveAll(currentPageId);
		setTitle("workPmiFuncUserDetailDTO.eqlocDesc");
}
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

	<html:form action="/workPmiFuncUserDetail">
    <html:hidden property="strutsAction" />
    <html:hidden property="workPmiFuncUserCommonDTO.pmifuncuserId" /> <!-- 성능점검담장자 Key -->
    <html:hidden property="workPmiFuncUserDetailDTO.pmifuncuserId" />
    <html:hidden property="workPmiFuncUserDetailDTO.eqlocId" />
    <html:hidden property="workPmiFuncUserDetailDTO.eqctgId" />
    <html:hidden property="workPmiFuncUserDetailDTO.empId" />  
    
		<div class="article_box">
			<div class="form_box">
				<!-- 현장명 -->
				<div class="field_long">
					<label><bean:message key="LABEL.mngFieldDesc" /></label>
					<div class="input_read">
						<html:text property="workPmiFuncUserDetailDTO.eqlocDesc" tabindex="10" readonly="true"/>
					</div>
				</div>
				<!-- 설비종류 -->
				<div class="field">
					<label><bean:message key="LABEL.eqCtg" /></label>
					<div class="input_box">
						<html:text property="workPmiFuncUserDetailDTO.eqctgDesc" tabindex="20" />
						<p class="open_spop"><a> <span>조회</span></a></p>
					</div>
				</div>
				<!-- 담장자 -->
				<div class="field">
					<label><bean:message key="LABEL.funcInsManager" /></label>
					<div class="input_box">
						<html:text property="workPmiFuncUserDetailDTO.empName" tabindex="30" />
						<p class="open_spop"><a> <span>조회</span></a></p>
					</div>
				</div>
				<div clsss="field_blank"></div>
				<!-- 비고 -->
				<div class="field_long">
					<label><bean:message key="LABEL.remark" /></label>
					<div class="input_box">
						<html:textarea property="workPmiFuncUserDetailDTO.remark" styleClass="ta50" tabindex="70" />
					</div>
				</div>
			</div>
			<!-- End of Form_box -->
		</div>
		<!-- End of Article_box -->
	</html:form>
</body>
</html:html>
