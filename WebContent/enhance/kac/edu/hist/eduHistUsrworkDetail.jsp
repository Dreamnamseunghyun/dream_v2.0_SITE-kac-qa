<%--===========================================================================
교육훈련기록 업무이력 - 상세
author  kim21017
version $Id: eduHistUsrworkDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="enhance.kac.edu.hist.action.EduHistUsrworkDetailAction"%>
<html>
<head>
<!-- 설비설정-->
<title><bean:message key="LABEL.dept"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
var equipDescAc;
var deptAc;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else goUpdate();
	
	setTitle("eduHistUsrworkDetailDTO.deptDesc");
	setForUpdate();
	
	equipDescAc = new autoC({"eduHistUsrworkDetailDTO.equipDesc":"description"});
	equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	  ,"eqctg_type":"BD"
 	});
	equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
        "eduHistUsrworkDetailDTO.equipId":"equip_id"
    });
    equipDescAc.setKeyName("eduHistUsrworkDetailDTO.equipId");
    equipDescAc.init();
    
    deptAc = new autoC({"eduHistUsrworkDetailDTO.deptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setKeyName("eduHistUsrworkDetailDTO.deptId");
    deptAc.setAcResultMap({
        "eduHistUsrworkDetailDTO.deptId":"dept_id"
    });
    deptAc.init();
}

function goInput()
{
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAEDUUSRWORK_ID');
}

function goUpdate()
{
}

function setSequenceVal(sequenceVal)
{
	eduHistUsrworkDetailForm.elements['eduHistUsrworkDetailDTO.eduUsrworkId'].value = sequenceVal;
}

function goSave(){
	if(checkValidation()) return;
	
	if(ckCreate(currentPageId)) eduHistUsrworkDetailForm.strutsAction.value = '<%=EduHistUsrworkDetailAction.EDU_HIST_USRWORK_DETAIL_INPUT%>';
	else eduHistUsrworkDetailForm.strutsAction.value = '<%= EduHistUsrworkDetailAction.EDU_HIST_USRWORK_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/eduHistUsrworkDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(eduHistUsrworkDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    //parent.goSearch(); 
	if (parent.findGridRow)	parent.findGridRow(eduHistUsrworkDetailForm.elements['eduHistUsrworkDetailDTO.eduUsrworkId'].value);
	setTitle("eduHistUsrworkDetailDTO.deptDesc");
    getTopPage().afterSaveAll(currentPageId);
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/eduHistUsrworkDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="eduHistCommonDTO.empId"/>
	<html:hidden property="eduHistUsrworkDetailDTO.eduUsrworkId"/>
	<html:hidden property="eduHistUsrworkDetailDTO.equipId"/>
	<html:hidden property="eduHistUsrworkDetailDTO.deptId"/>
	
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 부서 -->
			<div class="field">
				<label><bean:message key="LABEL.dept"/></label>
				<div class="input_box">
					<html:text property="eduHistUsrworkDetailDTO.deptDesc" tabindex="10"/>
						<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 시설명 -->
			<div class="field">
				<label><bean:message key="LABEL.equipName"/></label>
				<div class="input_box">
					<html:text property="eduHistUsrworkDetailDTO.equipDesc" tabindex="20"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 시작일 -->
			<div class="field">
				<label><bean:message key="LABEL.startDate"/></label>
				<div class="input_box">
					<html:text property="eduHistUsrworkDetailDTO.startDate" tabindex="30"/>
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 종료일 -->
			<div class="field">
				<label><bean:message key="LABEL.endDate"/></label>
				<div class="input_box">
					<html:text property="eduHistUsrworkDetailDTO.endDate" tabindex="40"/>
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="eduHistUsrworkDetailDTO.remark" styleClass="ta50" tabindex="50"/>
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>