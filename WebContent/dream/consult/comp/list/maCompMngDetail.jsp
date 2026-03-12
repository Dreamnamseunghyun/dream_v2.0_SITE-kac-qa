<%--===========================================================================
회사설정 - 상세
author  kim21017
version $Id: maCompMngDetail.jsp,v 1.5 2014/07/02 04:13:54 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="dream.consult.comp.list.action.MaCompMngDetailAction"%>
<html:html>
<head>
<!-- 회사설정 -->
<title>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else{
// 		수정시 readonly설정 
	    maCompMngDetailForm.elements['maCompMngDetailDTO.compNo'].readOnly="true";
	    document.getElementById("compNoDiv").className = "input_read";  
	}
	
	setTitle("maCompMngDetailDTO.compNo","maCompMngDetailDTO.compDesc");
	//For Save
	setForUpdate();
	
	acSysDesc("maCompMngDetailDTO.isUse","maCompMngDetailDTO.isUse","IS_USE", true);
	acSysDesc("maCompMngDetailDTO.initCtPathYn","maCompMngDetailDTO.initCtPathYn","IS_USE", true);
	acSysDesc("maCompMngDetailDTO.ctPathDesc","maCompMngDetailDTO.ctPath","CT_PATH", true);
}

function goInput()
{
	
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
	if(ckCreate(currentPageId)) maCompMngDetailForm.strutsAction.value = "<%=MaCompMngDetailAction.COMP_DETAIL_INPUT%>";
	else maCompMngDetailForm.strutsAction.value = "<%=MaCompMngDetailAction.COMP_DETAIL_UPDATE%>";
	
	var actionUrl = contextPath + "/maCompMngDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maCompMngDetailForm), 'afterSave');

}

function goReload()
{
	setModal('<bean:message key="LABEL.LOADING"/>');
	var url = contextPath + "/maCompMngDetail.do";

	maCompMngDetailForm.elements['strutsAction'].value = '<%=MaCompMngDetailAction.COMP_CONFIG_RELOAD%>';

   $.post(url,FormQueryString(maCompMngDetailForm), function(_data){
       closeModal();
       alertMessage1('<bean:message key="LABEL.LOADED"/>');
   }); 
}

/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
//     maCompMngDetailForm.elements['maCompMngDetailDTO.compNo'].value = maCompMngDetailForm.elements['maCompMngCommonDTO.compNo'].value;
    if (parent.findGridRow)	parent.findGridRow(maCompMngDetailForm.elements['maCompMngDetailDTO.compNo'].value);
	
    getTopPage().afterSaveAll(currentPageId);
}

/**
 * 전사원 비밀번호 리셋
 */
function goEmppwreset()
{
	setModal('<bean:message key="LABEL.PWRESET"/>');
	var url = contextPath + "/maCompMngDetail.do";

	maCompMngDetailForm.elements['strutsAction'].value = '<%=MaCompMngDetailAction.COMP_PWRESET_RELOAD%>';

   $.post(url,FormQueryString(maCompMngDetailForm), function(_data){
       closeModal();
       alertMessage1('<bean:message key="LABEL.PWRESETDONE"/>');
   }); 
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maCompMngDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maCompMngCommonDTO.compNo" />
	<html:hidden property="maCompMngDetailDTO.ctPath" />
         <div class="article_box" id="detailBox">
             <div class="form_box">
             	 <div class="field">
             	 	<label class="check"><bean:message key="LABEL.compNo"/></label>
             	 	<div id="compNoDiv" class="input_box">
             	 		<html:text property="maCompMngDetailDTO.compNo" tabindex="10"/>
             	 	</div>
             	 </div>
             	 <div class="field">
             	 	<label class="check"><bean:message key="LABEL.compDesc"/></label>
             	 	<div class="input_box">
             	 		<html:text property="maCompMngDetailDTO.compDesc" tabindex="20" />
             	 	</div>
             	 </div>
             	 <div class="field">
             	 	<label class="check"><bean:message key="LABEL.ctPath"/></label>
             	 	<div class="input_box">
             	 		<html:text property="maCompMngDetailDTO.ctPathDesc" tabindex="30" />
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
             	 	</div>
             	 </div>
             	 <!-- 로그인 화면 스킨색 적용여부 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.initCtPathYn"/></label>
					<div class="input_box">
						<html:text property="maCompMngDetailDTO.initCtPathYn" tabindex="40"/>
						<p class="open_spop">
							<a><span>조회</span></a>
						</p>
					</div>
				</div>
				<div class="field">
                    <label><bean:message key="LABEL.isUse"/></label>
                    <div class="input_box">
                        <html:text property="maCompMngDetailDTO.isUse" tabindex="50"/>
                        <p class="open_spop">
                            <a><span>조회</span></a>
                        </p>
                    </div>
                </div>
                <div class="field_blank"></div>
                <div class="field_blank"></div>
         </div> <!-- End of Article_box -->
         </div>
	</html:form>
</body>
</html:html>
