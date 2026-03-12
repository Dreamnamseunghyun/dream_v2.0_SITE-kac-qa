<%--===========================================================================
청소설비
author  kim21017
version $Id: workPmListDInsEquipDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.work.pm.list.action.WorkPmListEquipDetailAction"%>
<html>
<head>
<!-- 자재-->
<title><bean:message key="TAB.workPmListEquipList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
var equipDescAc;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("workPmListEquipDetailDTO.equipDesc","workPmListEquipDetailDTO.eqLocDesc");
	setForUpdate();
	
	equipDescAc = new autoC({"workPmListEquipDetailDTO.equipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo,
 	   "eq_status":"R+S"
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setKeyName("workPmListEquipDetailDTO.equipId");
    equipDescAc.setAcResultMap({
        "workPmListEquipDetailDTO.equipId":"equip_id"
        ,"workPmListEquipDetailDTO.eqLocId":"eqloc_id"
        ,"workPmListEquipDetailDTO.eqLocDesc":"eqLocDesc"
    });
    equipDescAc.init();
}

function afterAutoCmpt(code)
{
	if(code == "workPmListEquipDetailDTO.equipDesc")
	{
		parent.parent.M$("maPmMstrDetailDTO.eqLocId").value = M$("workPmListEquipDetailDTO.eqLocId").value;
	}
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAPMEQUIP_ID');
}

function setSequenceVal(sequenceVal)
{
	workPmListEquipDetailForm.elements['workPmListEquipDetailDTO.pmEquipId'].value = sequenceVal;
}

function goSave(){
	if(checkValidation()) return;
	
	workPmListEquipDetailForm.elements['workPmListEquipDetailDTO.initWrkDate'].value =
		parent.parent.maPmMstrDetailForm.elements['maPmMstrDetailDTO.initWrkDate'].value;

	if(ckCreate(currentPageId)) workPmListEquipDetailForm.strutsAction.value = '<%=WorkPmListEquipDetailAction.WORK_PM_EQ_DETAIL_INPUT%>';
	else workPmListEquipDetailForm.strutsAction.value = '<%= WorkPmListEquipDetailAction.WORK_PM_EQ_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/workPmListDInsEquipDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(workPmListEquipDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    //parent.goSearch(); 
	if (parent.findGridRow)	parent.findGridRow(workPmListEquipDetailForm.elements['workPmListEquipDetailDTO.pmEquipId'].value);
	
    if (parent.parent.parent.findGridRow)
        parent.parent.parent.findGridRow(workPmListEquipDetailForm.elements['maPmMstrCommonDTO.pmId'].value);

	setTitle("workPmListEquipDetailDTO.equipDesc","workPmListEquipDetailDTO.eqLocDesc");
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/workPmListDInsEquipDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maPmMstrCommonDTO.pmId"/>
	<html:hidden property="workPmListEquipDetailDTO.pmEquipId"/>
	<html:hidden property="workPmListEquipDetailDTO.equipId"/>
	<html:hidden property="workPmListEquipDetailDTO.initWrkDate"/>
	<html:hidden property="workPmListEquipDetailDTO.eqLocId"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 설비 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.equipment"/></label>
				<div class="input_box">
					<html:text property="workPmListEquipDetailDTO.equipDesc" tabindex="10"/>
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 위치 -->
			<div class="field_long">
				<label><bean:message key="LABEL.location"/></label>
				<div class="input_read">
					<html:text property="workPmListEquipDetailDTO.eqLocDesc" tabindex="30" readonly="true"/>
				</div>
			</div>
			
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>