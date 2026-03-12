
<%--===========================================================================
비행검사 item 상세
author  kim21017
version $Id: workFinsExDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ page import="common.bean.User"%>
<%@page import="enhance.kac.fins.action.WorkFinsExDetailAction"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!--답변사항 -->
<title><bean:message key="LABEL.partDesc"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var partNoAc;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("workFinsExDetailDTO.empName");
	setForUpdate();
	
    mainMngAc = new autoC({"workFinsExDetailDTO.empName":"emp_name"});
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"is_join":"Y"
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setKeyName("workFinsExDetailDTO.empId");
    mainMngAc.setAcResultMap({
        "workFinsExDetailDTO.empId":"emp_id"
    });
    mainMngAc.init();

}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQATAFINSEXER_ID');
	
}

function setSequenceVal(sequenceVal)
{
	workFinsExDetailForm.elements['workFinsExDetailDTO.finsExId'].value = sequenceVal;
}

function goSave(){
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	if(ckCreate(currentPageId)) workFinsExDetailForm.strutsAction.value = '<%=WorkFinsExDetailAction.BUY_ITEM_DETAIL_INPUT%>';
	else workFinsExDetailForm.strutsAction.value = '<%= WorkFinsExDetailAction.BUY_ITEM_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/workFinsExDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(workFinsExDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(workFinsExDetailForm.elements['workFinsExDetailDTO.finsExId'].value);

    setTitle("workFinsExDetailDTO.empName");
    getTopPage().afterSaveAll(currentPageId);
}

function goTabPage(pageId)
{
	var form = document.workFinsExDetailForm;

	goCommonTabPage(form, '' , pageId);
}

//-->
</script>

</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/workFinsExDetail.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workFinsCommonDTO.finslstId"/>
<html:hidden property="workFinsExDetailDTO.finsExId"/>
<html:hidden property="workFinsExDetailDTO.empId"/>

    <!-- searchbox 박스 Line -->
	<div class="article_box">
			<div class="form_box">
					<!-- 성명 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.name"/></label>
					<div class="input_box">
						<html:text property="workFinsExDetailDTO.empName" tabindex="110"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>		
				<!-- 부서 -->
			<div class="field">
				<label><bean:message key="LABEL.dept"/></label>
				<div class="input_read">
					<html:text property="workFinsExDetailDTO.deptName" tabindex="90" readonly="true"/>
				</div>
			</div>	
				<div class="field_long">
					<label><bean:message key="LABEL.remark"/></label>
					<div class="input_box">
						<html:textarea property="workFinsExDetailDTO.remark" styleClass="ta100" tabindex="70" />
					</div>
				</div>
			</div>
	</div><!--article_box end-->
</html:form> 
</body>
</html>