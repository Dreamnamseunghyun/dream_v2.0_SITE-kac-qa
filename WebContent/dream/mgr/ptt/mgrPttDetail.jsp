<%--===========================================================================
파티션관리 - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.mgr.ptt.action.MgrPttDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html>
<head>
<!-- 파티션관리 -->
<title><bean:message key='MENU.MGRPTT' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">// 저장 시 수행되는 action
<!-- //

function loadPage() 
{
	if(""==M$("mgrPttCommonDTO.tablePttId").value)
	{
		$('#mgrPttSubList_tabList').hide();
	}
	
    goUpdate();
    
    setTitle("mgrPttDetailDTO.tableName");
    
    setForUpdate();
    
    acSysDesc("mgrPttDetailDTO.tablePttTypeDesc","mgrPttDetailDTO.tablePttType","TABLEPTT_TYPE");
}

/**
 * 입력
 */
function goInput()
{
}

/**
 * 수정
 */
function goUpdate()
{
}

function goSave()
{
	if(checkValidation()) return;
	
	if("" == mgrPttDetailForm.elements['mgrPttCommonDTO.tablePttId'].value)
	{
		// 시퀀스를 조회한다.
		sequenceNextVal('SQATABLEPTT_ID');	
	}
	else
	{
		mgrPttDetailForm.strutsAction.value = '<%= MgrPttDetailAction.MGR_PTT_DETAIL_UPDATE %>';
		
		var actionUrl = contextPath + "/mgrPttDetail.do";
		XMLHttpPost(actionUrl, FormQueryString(mgrPttDetailForm), 'afterSave');
	}
}

function setSequenceVal(sequenceVal)
{
	mgrPttDetailForm.elements['mgrPttDetailDTO.tablePttId'].value = sequenceVal;
	
	mgrPttDetailForm.strutsAction.value = '<%= MgrPttDetailAction.MGR_PTT_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/mgrPttDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(mgrPttDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
     
	if (parent.findGridRow)	parent.findGridRow(mgrPttDetailForm.elements['mgrPttDetailDTO.tableId'].value);
	setTitle("mgrPttDetailDTO.tableName");
    getTopPage().afterSaveAll(currentPageId);
    
	$('#mgrPttSubList_tabList').show();
	goTabPage("mgrPttSubList");
}

function goTabPage(pageId)
{
 	var form = document.mgrPttDetailForm;
 	
	goCommonTabPage(form, '' , pageId);	
}
 
function goApply()
{
	mgrPttDetailForm.strutsAction.value = '<%= MgrPttDetailAction.MGR_PTT_DETAIL_APPLY %>';
	
	var actionUrl = contextPath + "/mgrPttDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(mgrPttDetailForm), 'afterApply');
}

function afterApply()
{
	alertMessage1("<bean:message key='MESSAGE.MSG0038'/>");
	
	if (parent.findGridRow)	parent.findGridRow(mgrPttDetailForm.elements['mgrPttDetailDTO.tableId'].value);
	getParentIframe("mgrPttSubList").goSearch();
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/mgrPttDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="mgrPttCommonDTO.tableId" />
	<html:hidden property="mgrPttCommonDTO.tablePttId" />
	<html:hidden property="mgrPttDetailDTO.tableId" />
	<html:hidden property="mgrPttDetailDTO.tablePttId" />
	<html:hidden property="mgrPttDetailDTO.tablePttType" />
    <div class="article_box">
        <div class="form_box">
        	<!-- 테이블명  -->
            <div class="field">
				<label><bean:message key="LABEL.tableDesc"/></label>
				<div class="input_read">
					<html:text property="mgrPttDetailDTO.tableName"  tabindex="10" readonly="true"/>
				</div>
			</div>
			<!-- 테이블설명 -->
			<div class="field">
				<label><bean:message key="LABEL.tableName"/></label>
				<div class="input_read">
		            <html:text property="mgrPttDetailDTO.description" tabindex="20" readonly="true"/>
				</div>
			</div>
			<!-- 파티션종류 -->
            <div class="field">
				<label class="check"><bean:message key="LABEL.pttType"/></label>
				<div class="input_box">
					<html:text property="mgrPttDetailDTO.tablePttTypeDesc"  tabindex="30" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 전체수량 -->
			<div class="field">
				<label><bean:message key="LABEL.rowCount"/></label>
				<div class="input_box">
		            <html:text property="mgrPttDetailDTO.rowCount" tabindex="40"/>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
		            <html:textarea property="mgrPttDetailDTO.remark" styleClass="ta50" tabindex="50"/>
				</div>
			</div>
    </div> <!-- End of Form_box -->
</div> <!-- End of Article_box -->
</html:form>             
</body>
</html:html>
