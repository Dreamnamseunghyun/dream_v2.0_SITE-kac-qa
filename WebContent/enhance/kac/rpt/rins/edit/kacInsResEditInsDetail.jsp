<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="enhance.kac.rpt.rins.edit.insreseditins.action.KacInsResEditInsListAction" %>
<html>
<head>
<!-- 점검항목-->
<title><bean:message key="LABEL.kacInsResEditInsDetail"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	setTitle("insResEditInsListDTO.checkPoint");
	setForUpdate();
	
	acSysDesc("insResEditInsListDTO.insResult","insResEditInsListDTO.insResultId","PM_POINT_RSLT_STATUS",true);
}

function goSave()
{
	if(checkValidation()) return;
	
	kacInsResEditInsListForm.strutsAction.value = '<%= KacInsResEditInsListAction.DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/kacInsResEditInsDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(kacInsResEditInsListForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(kacInsResEditInsListForm.elements['insResEditInsListDTO.zpminslistId'].value);
	
    getTopPage().afterSaveAll(currentPageId);
}

function checkRsltValue()
{
	var checkType = kacInsResEditInsListForm.elements['insResEditInsListDTO.checkType'].value;
	
	if(checkType == "VAL")
	{
		var resultVal = kacInsResEditInsListForm.elements['insResEditInsListDTO.insValue'].value;
		var checkVal = kacInsResEditInsListForm.elements['insResEditInsListDTO.uom'].value.split(" / ");
		var checkMin = checkVal[0];
		var checkMax = checkVal[2].split(" . ");
		checkMax = checkMax[0]

		if (resultVal !== null && resultVal !== "" && Number(checkMin) != 0 && checkMin != null
				&& Number(resultVal) < Number(checkMin) ) {
			kacInsResEditInsListForm.elements['insResEditInsListDTO.insResultId'].value = "BD";
			kacInsResEditInsListForm.elements['insResEditInsListDTO.insResult'].value = '<bean:message key="CODESET.PM_POINT_RSLT_STATUS.BD"/>';

			valSysDir('insResEditInsListDTO.insResultId', 'insResEditInsListDTO.insResult', 'PM_POINT_RSLT_STATUS', true);
		}
		else if (resultVal !== null && resultVal !== "" && Number(checkMax) != 0 && checkMax != null
				&& Number(resultVal) > Number(checkMax) ) {
			kacInsResEditInsListForm.elements['insResEditInsListDTO.insResultId'].value = "BD";
			kacInsResEditInsListForm.elements['insResEditInsListDTO.insResult'].value = '<bean:message key="CODESET.PM_POINT_RSLT_STATUS.BD"/>';

			valSysDir('insResEditInsListDTO.insResultId', 'insResEditInsListDTO.insResult', 'PM_POINT_RSLT_STATUS', true);
		}
		else
		{
			kacInsResEditInsListForm.elements['insResEditInsListDTO.insResultId'].value = "GD";
			kacInsResEditInsListForm.elements['insResEditInsListDTO.insResult'].value = '<bean:message key="CODESET.PM_POINT_RSLT_STATUS.GD"/>';

			valSysDir('insResEditInsListDTO.insResultId', 'insResEditInsListDTO.insResult', 'PM_POINT_RSLT_STATUS', true);
		}
	}
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/kacInsResEditInsDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="insResEditInsListDTO.zpminslistId"/>
	<html:hidden property="insResEditInsListDTO.zpminspointId"/>
	<html:hidden property="insResEditInsListDTO.pmId"/>
	<html:hidden property="insResEditInsListDTO.pmpointId"/>
	<html:hidden property="insResEditInsListDTO.checkPoint"/>
	<html:hidden property="insResEditInsListDTO.insResultId"/>
	<html:hidden property="insResEditInsListDTO.uom"/>
	<html:hidden property="insResEditInsListDTO.checkType"/>

	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			
			<!-- 점검결과 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.rsltStatusDesc"/></label>
				<div class="input_box">
					<html:text property="insResEditInsListDTO.insResult" tabindex="60" />
					<p class="open_spop">
						<a>
						<span>조회</span></a>
					</p>
				</div>
			</div>		
			<!-- 점검값 -->
			<div class="field">
				<label><bean:message key="LABEL.resultVal"/></label>
				<div class="input_box">
					<html:text property="insResEditInsListDTO.insValue" onblur="javascript:checkRsltValue();" tabindex="110" styleClass="ty_num"/>
				</div>
			</div>
			<div class="field_long_blank"></div>
			<!-- 변경사유 -->
			<div class="field">
				<label><bean:message key="LABEL.changeReason"/></label>
				<div class="input_box">
					<html:text property="insResEditInsListDTO.insReason" tabindex="110"/>
				</div>
			</div>
			
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>