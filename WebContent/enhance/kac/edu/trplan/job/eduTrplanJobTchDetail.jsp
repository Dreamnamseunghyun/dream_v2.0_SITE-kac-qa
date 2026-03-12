<%--===========================================================================
직무교육훈련 교과목 - 상세
author  kim21017
version $Id: eduTrplanJobTchDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="enhance.kac.edu.trplan.job.action.EduTrplanJobTchDetailAction"%>
<html>
<head>
<!-- 설비설정-->
<title><bean:message key="LABEL.eduTch"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
var eduTchAc;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else goUpdate();
	
	setTitle("eduTrplanJobTchDetailDTO.eduTchDesc");
	setForUpdate();
	
    //교관
    eduTchAc = new autoC({"eduTrplanJobTchDetailDTO.eduTchDesc":"eduTchDesc"});
    eduTchAc.setAcConditionMap({
        "comp_no":loginUser.compNo
        ,"eduspecial_id":""
        ,"educert_id":eduTrplanJobTchDetailForm.elements['eduTrplanJobCommonDTO.eduCertId'].value
       });
    eduTchAc.setTable("TAEDUTCH");
    eduTchAc.setKeyName("eduTrplanJobTchDetailDTO.eduTchId");
    eduTchAc.setAcResultMap({
        "eduTrplanJobTchDetailDTO.eduTchId":"eduTchId"
        ,"eduTrplanJobTchDetailDTO.eduTchEmpId":"eduTchEmpId"
        ,"eduTrplanJobTchDetailDTO.eduTchDeptDesc":"eduTchDeptDesc"
    });
    eduTchAc.init();
}

function goInput()
{
	sequenceNextVal('SQAEDUSPECIALTCH_ID');
	
	eduTrplanJobTchDetailForm.elements['eduTrplanJobTchDetailDTO.eduSpecialId'].value = eduTrplanJobTchDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value;
}

function goUpdate()
{
}

function setSequenceVal(sequenceVal)
{
	eduTrplanJobTchDetailForm.elements['eduTrplanJobTchListDTO.eduSpecialTchId'].value = sequenceVal;
	eduTrplanJobTchDetailForm.elements['eduTrplanJobTchDetailDTO.eduSpecialTchId'].value = sequenceVal;
}

function goSave()
{
	if(checkValidation()) return;
	
	if(ckCreate(currentPageId)) eduTrplanJobTchDetailForm.strutsAction.value = '<%=EduTrplanJobTchDetailAction.EDU_TRPLAN_JOB_TCH_DETAIL_INPUT%>';
	else eduTrplanJobTchDetailForm.strutsAction.value = '<%= EduTrplanJobTchDetailAction.EDU_TRPLAN_JOB_TCH_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/eduTrplanJobTchDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(eduTrplanJobTchDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    //parent.goSearch(); 
	if (parent.findGridRow)	parent.findGridRow(eduTrplanJobTchDetailForm.elements['eduTrplanJobTchDetailDTO.eduSpecialTchId'].value);
	setTitle("eduTrplanJobTchDetailDTO.eduTchDesc");
	$('.b_completed').show();
    getTopPage().afterSaveAll(currentPageId);
}

function goTabPage(pageId)
{
	var form = document.eduTrplanJobTchDetailForm;

	goCommonTabPage(form, '' , pageId);
    
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/eduTrplanJobTchDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="eduTrplanJobCommonDTO.eduSpecialId"/>
	<html:hidden property="eduTrplanJobCommonDTO.eduCertId"/>
	<html:hidden property="eduTrplanJobTchListDTO.eduSpecialId"/>
	<html:hidden property="eduTrplanJobTchListDTO.eduSpecialTchId"/>
	<html:hidden property="eduTrplanJobTchDetailDTO.eduTchEmpId"/>
	<html:hidden property="eduTrplanJobTchDetailDTO.eduTchId"/>
	<html:hidden property="eduTrplanJobTchDetailDTO.eduSpecialId"/>
	<html:hidden property="eduTrplanJobTchDetailDTO.eduSpecialTchId"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 교관명 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.eduTch"/></label>
				<div class="input_box">
					<html:text property="eduTrplanJobTchDetailDTO.eduTchDesc" tabindex="10"/>
					<p class="open_spop"><a><span>조회</span></a></p>	
				</div>
			</div>
			<!-- 교관부서 -->
			<div class="field">
				<label><bean:message key="LABEL.dept"/></label>
				<div class="input_read">
					<html:text property="eduTrplanJobTchDetailDTO.eduTchDeptDesc" tabindex="20" readonly="true"/>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="eduTrplanJobTchDetailDTO.remark" styleClass="ta50" tabindex="30"/>
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>