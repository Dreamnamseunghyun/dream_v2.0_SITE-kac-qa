<%--===========================================================================
항공안전무선시설
author  kim21017
version $Id: workMngErDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.work.mng.action.WorkMngErDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<html>
<head>
<!-- 항공안전무선시설-->
<title><bean:message key="TAB.workMngErList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var fdLocAc;

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("workMngErDetailDTO.description");
	setForUpdate();
	
	//현장명
    fdLocAc = new autoC({"workMngErDetailDTO.fdlocDesc":"full_desc"});
    fdLocAc.setTable("TAEQLOC");
    fdLocAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       ,"eqloc_lvl_type":"L"
       });
    fdLocAc.setKeyName("workMngErDetailDTO.fdlocId");
    fdLocAc.setAcResultMap({
        "workMngErDetailDTO.fdlocId":"eqloc_id"
    });
    fdLocAc.init();
	
	//중요정도
	acSysDesc("workMngErDetailDTO.imptGradeDesc","workMngErDetailDTO.imptGrade","IMPT_GRADE",true);
	//종결여부
	acSysDesc("workMngErDetailDTO.mnginserStatusDesc","workMngErDetailDTO.mnginserStatus","MNGINSER_STATUS",true);
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAMNGINSER_ID');
	// 공항명도 가지고 와야 함
	var ifm = getParentIframe("workMngDetail");
    workMngErDetailForm.elements['workMngErDetailDTO.aplocId'].value=ifm.workMngDetailForm.elements['workMngDetailDTO.aplocId'].value
    workMngErDetailForm.elements['workMngErDetailDTO.aplocDesc'].value=ifm.workMngDetailForm.elements['workMngDetailDTO.aplocDesc'].value
}

function setSequenceVal(sequenceVal)
{
	workMngErDetailForm.elements['workMngErDetailDTO.mnginserId'].value = sequenceVal;
	workMngErDetailForm.elements['workMngErListDTO.mnginserId'].value = sequenceVal;
}

function goSave(){
	if(ckCreate(currentPageId)) workMngErDetailForm.strutsAction.value = '<%=WorkMngErDetailAction.FIELD_DETAIL_INPUT%>';
	else workMngErDetailForm.strutsAction.value = '<%= WorkMngErDetailAction.FIELD_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/workMngErDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(workMngErDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(workMngErDetailForm.elements['workMngErListDTO.mnginserId'].value);
    getTopPage().afterSaveAll(currentPageId);
}




function goOpen(pageId)
{
    goTabPage(pageId);
}

function goTabPage(pageId)
{
    var form = document.workMngErDetailForm;

    if(pageId == "maDocLibList" || pageId == "workMngErDocLibList")
    {   
        workMngErDetailForm.elements['maDocLibCommonDTO.objectId'].value = workMngErDetailForm.elements['workMngErListDTO.mnginserId'].value;
        workMngErDetailForm.elements['maDocLibCommonDTO.objectType'].value = "MNGER";
        workMngErDetailForm.elements['maDocLibCommonDTO.description'].value = workMngErDetailForm.elements['workMngErDetailDTO.description'].value;
        goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
    }
    else
        goCommonTabPage(form, '' , pageId);
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/workMngErDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="workMngCommonDTO.mnginslstId"/>
	<html:hidden property="workMngErListDTO.mnginserId"/>
	<html:hidden property="workMngErListDTO.mnginslstId"/>
	<html:hidden property="workMngErDetailDTO.mnginserId"/>
	<html:hidden property="workMngErDetailDTO.mnginslstId"/>
	
	<html:hidden property="workMngErDetailDTO.aplocId"/>
	<html:hidden property="workMngErDetailDTO.fdlocId"/>
	<html:hidden property="workMngErDetailDTO.imptGrade"/>
	<html:hidden property="workMngErDetailDTO.mnginserStatus"/>
	
	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
    <html:hidden property="maDocLibCommonDTO.objectType" />
    <html:hidden property="maDocLibCommonDTO.description" />
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
		<!-- 공항명 -->
            <div class="field">
                <label><bean:message key="LABEL.airportDesc"/></label>
                <div class="input_read">
                    <html:text property="workMngErDetailDTO.aplocDesc" tabindex="10" readonly="true"/>
                </div>
            </div>
		    <!-- 현장명 -->
			<div class="field">
				<label><bean:message key="LABEL.mngFieldDesc"/></label>
				<div class="input_box">
					<html:text property="workMngErDetailDTO.fdlocDesc" tabindex="20"/>
					<p class="open_spop"><a><span>조회</span></a></p>
                </div>
			</div>
			<!--제목 -->
			<div class="field_long">
				<label><bean:message key="LABEL.title"/></label>
				<div class="input_box">
					<html:text property="workMngErDetailDTO.description" tabindex="30"/>
				</div>
			</div>
			<!-- 팀장 -->
			<div class="field">
				<label><bean:message key="LABEL.teamLeader"/></label>
				<div class="input_box">
					<html:text property="workMngErDetailDTO.tleader" tabindex="40"/>
				</div>
			</div>
			<!-- 검사관 -->
            <div class="field">
                <label><bean:message key="LABEL.examiner"/></label>
                <div class="input_box">
                    <html:text property="workMngErDetailDTO.examiner" tabindex="50"/>
                </div>
            </div>
            <!-- 중요정보 -->
            <div class="field">
                <label><bean:message key="LABEL.imptGrade"/></label>
                <div class="input_box">
                    <html:text property="workMngErDetailDTO.imptGradeDesc" tabindex="60"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
            <!-- 종결여부 -->
            <div class="field">
                <label><bean:message key="LABEL.mngInsStatus"/></label>
                <div class="input_box">
                    <html:text property="workMngErDetailDTO.mnginserStatusDesc" tabindex="70"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
            <!-- 부적합사항 -->
            <div class="field_long">
                <label><bean:message key="LABEL.modcdDesc"/></label>
                <div class="input_box">
                    <html:textarea property="workMngErDetailDTO.nonconformity" styleClass="ta50" tabindex="80" />
                </div>
            </div>
            <!-- 조치(권고)사항 -->
            <div class="field_long">
                <label><bean:message key="LABEL.recommend"/></label>
                <div class="input_box">
                    <html:textarea property="workMngErDetailDTO.recommend" styleClass="ta50" tabindex="90" />
                </div>
            </div>
			<!-- 조치결과 -->
            <div class="field_long">
                <label><bean:message key="LABEL.reCdResult"/></label>
                <div class="input_box">
                    <html:textarea property="workMngErDetailDTO.result" styleClass="ta50" tabindex="100" />
                </div>
            </div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>