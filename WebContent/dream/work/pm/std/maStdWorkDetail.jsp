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
<%@ page import="dream.work.pm.std.action.MaStdWorkDetailAction"%>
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
    
    setTitle("maStdWorkDetailDTO.woDesc");
    
    setForUpdate();
    
	woTypeDescAc = new autoC({"maStdWorkDetailDTO.woTypeDesc":"description"});
	woTypeDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo,
 	   "stwrk_id":maStdWorkDetailForm.elements['maStdPointCommonDTO.stWrkId'].value
 	   });
	woTypeDescAc.setTable("TASTWRKWORK");
	woTypeDescAc.setAcResultMap({
        "maStdWorkDetailDTO.stWrkWorkId":"stwrkwork_id"
        ,"maStdWorkDetailDTO.woTypeDesc":"wo_type"
    });
	woTypeDescAc.setKeyName("maStdWorkDetailDTO.stWrkWorkId"); 
	woTypeDescAc.init();

}

/**
 * 입력
 */
function goInput()
{
    sequenceNextVal('SQASTWRKWORKPRC_ID');

}

/**
 * 수정
 */
function goUpdate()
{
}

function setSequenceVal(sequenceVal)
{	
	maStdWorkDetailForm.elements['maStdWorkDetailDTO.stWrkWorkPrcId'].value = sequenceVal;
     
}
function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.maStdWorkDetailForm;

	if(pageId == "maDocLibList" ||pageId == "maStdWorkDocLibList")
	{	
		maStdWorkDetailForm.elements['maDocLibCommonDTO.objectId'].value = maStdWorkDetailForm.elements['maStdWorkDetailDTO.stWrkWorkPrcId'].value;
		maStdWorkDetailForm.elements['maDocLibCommonDTO.objectType'].value = "STDWORK";  //STDPOINT docDesc
		maStdWorkDetailForm.elements['maDocLibCommonDTO.description'].value = maStdWorkDetailForm.elements['maStdWorkDetailDTO.eqAsmbDesc'].value;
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
    if(ckCreate(currentPageId)) maStdWorkDetailForm.strutsAction.value = "<%=MaStdWorkDetailAction.STD_DETAIL_INPUT%>";
    else maStdWorkDetailForm.strutsAction.value = '<%=MaStdWorkDetailAction.STD_DETAIL_UPDATE%>'; 
    
    var actionUrl = contextPath + "/maStdWorkDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(maStdWorkDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     if (parent.findGridRow)	parent.findGridRow(maStdWorkDetailForm.elements['maStdWorkDetailDTO.stWrkWorkPrcId'].value);
     setTitle("maStdWorkDetailDTO.woDesc");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
 }
 
//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maStdWorkDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maStdPointCommonDTO.stWrkId"/>
	<html:hidden property="maStdWorkDetailDTO.stWrkWorkPrcId"/>
	<html:hidden property="maStdWorkDetailDTO.stWrkWorkId"/>
	<html:hidden property="maStdWoTypeDetailDTO.stWrkWorkId"/>
	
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
					<html:text property="maStdWorkDetailDTO.stepNum" tabindex="10"/>
				</div>
			</div>
			<!-- 구분  -->
			<div class="field">
				<label><bean:message key="LABEL.separation"/></label>
				<div class="input_box">
					<html:text property="maStdWorkDetailDTO.eqAsmbDesc" tabindex="40"/>
				</div>
			</div>
			<!-- 구분2  -->
			<div class="field">
				<label><bean:message key="LABEL.separation2"/></label>
				<div class="input_box">
					<html:text property="maStdWorkDetailDTO.eqAsmbDesc2" tabindex="40"/>
				</div>
			</div>
			<!-- 구분3  -->
			<div class="field">
				<label><bean:message key="LABEL.separation3"/></label>
				<div class="input_box">
					<html:text property="maStdWorkDetailDTO.eqAsmbDesc3" tabindex="45"/>
				</div>
			</div>
			<!-- 작업내용 -->
			<div class="field_long">
				<label><bean:message key="LABEL.woRemark"/></label>
				<div class="input_box">
					<html:textarea property="maStdWorkDetailDTO.woDesc" styleClass="ta50" tabindex="50"/>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maStdWorkDetailDTO.remark" styleClass="ta50"  tabindex="120"/>
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>

