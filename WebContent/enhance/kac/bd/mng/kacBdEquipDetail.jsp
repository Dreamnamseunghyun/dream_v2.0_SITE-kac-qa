<%--===========================================================================
Notam 설비 상세
author  kim21017
version $Id: kacBdEquipDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="enhance.kac.bd.mng.action.KacBdEquipDetailAction" %>
<html>
<head>
<!-- 자재-->
<title><bean:message key="TAB.kacBdEquipList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
var equipDescAc;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("kacBdEquipDetailDTO.equipDesc","kacBdEquipDetailDTO.eqLocDesc");
	setForUpdate();

	equipDescAc = new autoC({"kacBdEquipDetailDTO.equipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo,
 	   "eq_status":"R+S"
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setKeyName("kacBdEquipDetailDTO.equipId");
    equipDescAc.setAcResultMap({
        "kacBdEquipDetailDTO.equipId":"equip_id"
        ,"kacBdEquipDetailDTO.eqLocId":"eqloc_id"
        ,"kacBdEquipDetailDTO.eqLocDesc":"eqLocDesc"
        ,"kacBdEquipDetailDTO.eqCtgId":"eqctg_id"
        ,"kacBdEquipDetailDTO.eqCtgDesc":"eqCtgDesc"
        ,"kacBdEquipDetailDTO.model":"model"
        ,"kacBdEquipDetailDTO.setupDate":"setup_date"
        ,"kacBdEquipDetailDTO.runDate":"run_date"
    });
    equipDescAc.init();
}

function afterAutoCmpt(code)
{

}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQABDEQUIP_ID');
}

function setSequenceVal(sequenceVal)
{
	kacBdEquipDetailForm.elements['kacBdEquipDetailDTO.bdEquipId'].value = sequenceVal;
}

function goSave(){
	if(checkValidation()) return;
	
	if(ckCreate(currentPageId)) kacBdEquipDetailForm.strutsAction.value = '<%=KacBdEquipDetailAction.BD_EQ_DETAIL_INPUT%>';
	else kacBdEquipDetailForm.strutsAction.value = '<%= KacBdEquipDetailAction.BD_EQ_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/kacBdEquipDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(kacBdEquipDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    //parent.goSearch(); 
	if (parent.findGridRow)	parent.findGridRow(kacBdEquipDetailForm.elements['kacBdEquipDetailDTO.bdEquipId'].value);
	setTitle("kacBdEquipDetailDTO.equipDesc","kacBdEquipDetailDTO.eqLocDesc");
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/kacBdEquipDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="kacBdCommonDTO.bdlstId"/>
	<html:hidden property="kacBdDetailDTO.bdlstId"/>
	<html:hidden property="kacBdEquipDetailDTO.bdEquipId"/>
	<html:hidden property="kacBdEquipDetailDTO.equipId"/>
	<html:hidden property="kacBdEquipDetailDTO.eqLocId"/>
	<html:hidden property="kacBdEquipDetailDTO.eqCtgId"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 설비 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.equipment"/></label>
				<div class="input_box">
					<html:text property="kacBdEquipDetailDTO.equipDesc" tabindex="10"/>
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 위치 -->
			<div class="field_long">
				<label><bean:message key="LABEL.location"/></label>
				<div class="input_read">
					<html:text property="kacBdEquipDetailDTO.eqLocDesc" tabindex="30" readonly="true"/>
				</div>
			</div>
			<!-- 종류 -->
			<div class="field_long">
				<label><bean:message key="LABEL.type"/></label>
				<div class="input_read">
					<html:text property="kacBdEquipDetailDTO.eqCtgDesc" tabindex="30" readonly="true"/>
				</div>
			</div>
			<!--모델-->
            <div class="field">
            	<label><bean:message key="LABEL.model"/></label>
                <div class="input_read">
                	<html:text property="kacBdEquipDetailDTO.model" tabindex="130" readonly="true"/>
                </div>
          	</div>
          	<!-- 설치일자 -->
           	<div class="field">
            	<label><bean:message key="LABEL.setupDate"/></label>
                <div class="input_read">
                	<html:text property="kacBdEquipDetailDTO.setupDate" tabindex="150" readonly="true"/>
                </div>
          	</div>
          	<!-- 운용개시일자--> 
           <div class="field">
             <label><bean:message key="LABEL.runDate"/></label>
                <div class="input_read">
                  <html:text property="kacBdEquipDetailDTO.runDate" tabindex="160" readonly="true" />
                </div>
          </div>
          
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>