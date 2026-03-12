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
<%@ page import="dream.work.pm.std.action.MaStdWoTypeDetailAction"%>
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
function loadPage() 
{
    if(ckCreate(currentPageId)) goInput();
    else 
    {
    	goUpdate();
    }
    
    setTitle("maStdWoTypeDetailDTO.woTypeDesc");
    
    setForUpdate();

    //수치/판정 AC
    //acSysDesc("maStdWoTypeDetailDTO.woTypeDesc","maStdWoTypeDetailDTO.woType","WO_TYPE",true);
  	//작업종류
	//maStdWoTypeDetailForm.elements['maStdWoTypeDetailDTO.woTypeDesc'].value = selectedWoType;
	//maStdWoTypeDetailForm.elements['maStdWoTypeDetailDTO.woType'].value = selectedWoType;
	//valSysDir('maStdWoTypeDetailDTO.woType', 'maStdWoTypeDetailDTO.woTypeDesc', 'WO_TYPE', true);
	
    	//교대조  AC
        acSysDesc("maStdWoTypeDetailDTO.woTypeDesc","maStdWoTypeDetailDTO.woType","WO_TYPE",true);
    	
    	

}

/**
 * 입력
 */
function goInput()
{
    sequenceNextVal('SQASTWRKWORK_ID');
}

/**
 * 수정
 */
function goUpdate()
{
}

function setSequenceVal(sequenceVal)
{

	maStdWoTypeDetailForm.elements['maStdWoTypeDetailDTO.stWrkWorkId'].value = sequenceVal;
     
}

function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.maStdWoTypeDetailForm;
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
    if(ckCreate(currentPageId)) maStdWoTypeDetailForm.strutsAction.value = "<%=MaStdWoTypeDetailAction.STD_DETAIL_INPUT%>";
    else maStdWoTypeDetailForm.strutsAction.value = '<%=MaStdWoTypeDetailAction.STD_DETAIL_UPDATE%>'; 
    
    var actionUrl = contextPath + "/maStdWoTypeDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(maStdWoTypeDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     if (parent.findGridRow)	parent.findGridRow(maStdWoTypeDetailForm.elements['maStdWoTypeDetailDTO.stWrkWorkId'].value);
     setTitle("maStdWoTypeDetailDTO.woTypeDesc");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
 }
 
//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maStdWoTypeDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maStdPointCommonDTO.stWrkId"/>
	<html:hidden property="maStdWoTypeDetailDTO.stWrkWorkId"/>
	<html:hidden property="maStdWoTypeDetailDTO.woType"/>

	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">

			<div class="field">
				<!-- 작업종류-->
				<label class="check"><bean:message key="LABEL.woType"/></label>
				<div class="input_box">
					<html:text property="maStdWoTypeDetailDTO.woTypeDesc" tabindex="10" />
					<p class="open_spop">
						<a>
						<span>조회</span></a>
					</p>
				</div>
			</div>   
			<div class="field" style="display: none">
				<!-- 작업종류-->
				<div class="input_box">
					<html:text property="maStdWoTypeDetailDTO.empty" tabindex="20" />
					<p class="open_spop">
						<a>
						<span>조회</span></a>
					</p>
				</div>
			</div>  
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maStdWoTypeDetailDTO.remark" styleClass="ta50"  tabindex="30"/>
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>

