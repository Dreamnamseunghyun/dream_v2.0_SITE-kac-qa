<%--===========================================================================
표준항목 - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="dream.work.pm.std.action.MaStWrkInsPrcDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<html>
<head>
<title>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript"> // 저장 시 수행되는 action
<!--//

var checkTypeAc;
var isActiveAc;
var woTypeDescAc;
function loadPage() 
{
    if(ckCreate(currentPageId)) goInput();
    else 
    {
    	goUpdate();
    }
    
    setTitle("maStWrkInsPrcDetailDTO.description");
    
    setForUpdate();
    
	/* woTypeDescAc = new autoC({"maStWrkInsPrcDetailDTO.woTypeDesc":"description"});
	woTypeDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo,
 	   "stwrk_id":maStWrkInsPrcDetailForm.elements['maStdPointCommonDTO.stWrkId'].value
 	   });
	woTypeDescAc.setTable("TASTWRKWORK");
	woTypeDescAc.setAcResultMap({
        "maStWrkInsPrcDetailDTO.stWrkWorkId":"stwrkwork_id"
        ,"maStWrkInsPrcDetailDTO.woTypeDesc":"wo_type"
    });
	woTypeDescAc.setKeyName("maStWrkInsPrcDetailDTO.stWrkWorkId"); 
	woTypeDescAc.init(); */

}

/**
 * 입력
 */
function goInput()
{
    sequenceNextVal('SQASTWRKINSPRC_ID');

}

/**
 * 수정
 */
function goUpdate()
{
}

function setSequenceVal(sequenceVal)
{	
	maStWrkInsPrcDetailForm.elements['maStWrkInsPrcDetailDTO.stwrkinsprcId'].value = sequenceVal;
	 
}
function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.maStWrkInsPrcDetailForm;

	if(pageId == "maDocLibList" ||pageId == "maStWrkInsPrcDocLibList")
	{	
		maStWrkInsPrcDetailForm.elements['maDocLibCommonDTO.objectId'].value = maStWrkInsPrcDetailForm.elements['maStWrkInsPrcDetailDTO.stwrkinsprcId'].value;
		maStWrkInsPrcDetailForm.elements['maDocLibCommonDTO.objectType'].value = "STWRKINS";  //STDPOINT docDesc
		maStWrkInsPrcDetailForm.elements['maDocLibCommonDTO.description'].value = maStWrkInsPrcDetailForm.elements['maStWrkInsPrcDetailDTO.eqAsmbDesc'].value;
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
    if(ckCreate(currentPageId)) maStWrkInsPrcDetailForm.strutsAction.value = "<%=MaStWrkInsPrcDetailAction.STD_DETAIL_INPUT%>";
    else maStWrkInsPrcDetailForm.strutsAction.value = '<%=MaStWrkInsPrcDetailAction.STD_DETAIL_UPDATE%>'; 
    
    var actionUrl = contextPath + "/maStWrkInsPrcDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(maStWrkInsPrcDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     if (parent.findGridRow)parent.findGridRow(maStWrkInsPrcDetailForm.elements['maStWrkInsPrcDetailDTO.stwrkinsprcId'].value);
     setTitle("maStWrkInsPrcDetailDTO.description");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
 }
 
//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maStWrkInsPrcDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maStdPointCommonDTO.stWrkId"/>
	<html:hidden property="maStdPointListDTO.stWrkPointId"/>
	<html:hidden property="maStdPointDetailDTO.stWrkPointId"/>
	
	<html:hidden property="maStWrkInsPrcDetailDTO.stwrkinsprcId"/>
	<html:hidden property="maStWrkInsPrcDetailDTO.stWrkPointId"/>
	
	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.description" />
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">

			<!-- 점검순서 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.woStep"/></label>
				<div class="input_box">
					<html:text property="maStWrkInsPrcDetailDTO.stepNum" tabindex="10"/>
				</div>
			</div>
			<!-- 구분  -->
			<div class="field">
				<label><bean:message key="LABEL.separation"/></label>
				<div class="input_box">
					<html:text property="maStWrkInsPrcDetailDTO.eqAsmbDesc" tabindex="40"/>
				</div>
			</div>
			<!-- 구분2  -->
			<div class="field">
				<label><bean:message key="LABEL.separation2"/></label>
				<div class="input_box">
					<html:text property="maStWrkInsPrcDetailDTO.eqAsmbDesc2" tabindex="40"/>
				</div>
			</div>
			<!-- 구분3  -->
			<div class="field">
				<label><bean:message key="LABEL.separation3"/></label>
				<div class="input_box">
					<html:text property="maStWrkInsPrcDetailDTO.eqAsmbDesc3" tabindex="45"/>
				</div>
			</div>
			<!-- 작업내용 -->
			<div class="field_long">
				<label><bean:message key="LABEL.woRemark"/></label>
				<div class="input_box">
					<html:textarea property="maStWrkInsPrcDetailDTO.description" styleClass="ta50" tabindex="50"/>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maStWrkInsPrcDetailDTO.remark" styleClass="ta50"  tabindex="120"/>
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>

