<%--===========================================================================
교정주기 상세
author  kim21017
version $Id: assetListSerialDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="dream.asset.list.action.AssetListSerialDetailAction"%>
<%@ page import="common.bean.User"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId());
%>
<html>
<head>
<!-- 설비제원-->
<title><bean:message key="TAB.assetListSerialList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
var eqAsmbAc;

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
    setTitle("assetListSerialDetailDTO.inSerialNo","assetListSerialDetailDTO.partDesc");
	setForUpdate();
	/*
	wkCtrDescAc = new autoC({"assetListSerialDetailDTO.wkCtrDesc":"description"});
    wkCtrDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    wkCtrDescAc.setTable("TAWKCTR");
    wkCtrDescAc.setCustomLov("lovWkCtr('assetListSerialDetailDTO.wkCtrId', 'assetListSerialDetailDTO.wkCtrDesc')");
    wkCtrDescAc.setAcResultMap({
        "assetListSerialDetailDTO.wkCtrId":"wkctr_id"
    });
    wkCtrDescAc.init();
	 
	acSysDesc("assetListSerialDetailDTO.isActive","assetListSerialDetailDTO.isActive","IS_USE");
	acSysDesc("assetListSerialDetailDTO.periodTypeDesc","assetListSerialDetailDTO.periodType","PERIOD_TYPE"); */
	
	eqAsmbAc = new autoC({"assetListSerialDetailDTO.eqAsmbDesc":"description"});
    eqAsmbAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"equip_id":assetListSerialDetailForm.elements['maEqMstrCommonDTO.equipId'].value
  	   });
    eqAsmbAc.setTable("TAEQASMB");
    eqAsmbAc.setKeyName("assetListSerialDetailDTO.eqAsmb");
    eqAsmbAc.setAcResultMap({
        "assetListSerialDetailDTO.eqAsmb":"eqasmb_id"
    });
    eqAsmbAc.init();
    
    
    if(assetListSerialDetailForm.elements['assetListSerialDetailDTO.woSerialId'].value == "")//assetListSerialDetailDTO.woSerialId
    {
    	setReadOnly("assetListSerialDetailDTO.eqAsmbDesc");
    }
    else setReadable("assetListSerialDetailDTO.eqAsmbDesc");
}

function goInput(){
	// 시퀀스를 조회한다.
	<%-- sequenceNextVal('SQAEQPMCYCLE_ID');
	
	assetListSerialDetailForm.elements['assetListSerialDetailDTO.woResBef'].value = "7";
	assetListSerialDetailForm.elements['assetListSerialDetailDTO.isActive'].value = "Y";
	
	if("null" != "<%=user.getWkctrId()%>" && "undefined" != "<%=user.getWkctrId()%>")
	{
		assetListSerialDetailForm.elements['assetListSerialDetailDTO.wkCtrId'].value = "<%=user.getWkctrId()%>";
		assetListSerialDetailForm.elements['assetListSerialDetailDTO.wkCtrDesc'].value = "<%=user.getWkctrDesc()%>";	
	} --%>
}

function setSequenceVal(sequenceVal)
{
	//assetListSerialDetailForm.elements['assetListSerialDetailDTO.eqPmCycleId'].value = sequenceVal;
}

function goSave(){

	if(ckCreate(currentPageId)) assetListSerialDetailForm.strutsAction.value = '<%=AssetListSerialDetailAction.ASSET_LIST_TCYCLE_DETAIL_INPUT%>';
	else assetListSerialDetailForm.strutsAction.value = '<%= AssetListSerialDetailAction.ASSET_LIST_TCYCLE_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/assetListSerialDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(assetListSerialDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(assetListSerialDetailForm.elements['assetListSerialDetailDTO.inEquipId'].value);
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/assetListSerialDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maEqMstrCommonDTO.equipId"/>
	<html:hidden property="assetListSerialDetailDTO.inEquipId"/>
	<html:hidden property="assetListSerialDetailDTO.eqAsmb" />
	<html:hidden property="assetListSerialDetailDTO.woSerialId" />
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 장착품 -->
			<div class="field">
				<label><bean:message key="LABEL.attachedEquipDesc"/></label>
				<div class="input_read">
					<html:text property="assetListSerialDetailDTO.partDesc" tabindex="5" readonly="true"/>
				</div>
			</div>
			<!-- Serial# -->
			<div class="field">
				<label><bean:message key="LABEL.serialNo"/></label>
				<div class="input_box">
					<html:text property="assetListSerialDetailDTO.inSerialNo" tabindex="10" />
				</div>
			</div>
			<!-- 부위명 -->
			<div class="field">
				<label><bean:message key="LABEL.ctgAsmbName"/></label>
				<div class="input_box">
					<html:text property="assetListSerialDetailDTO.eqAsmbDesc" tabindex="15" />
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 장착일자 -->
			<div class="field">
				<label><bean:message key="LABEL.attachedDate"/></label>
				<div class="input_read">
					<html:text property="assetListSerialDetailDTO.workDate" tabindex="25" readonly="true"/>
				</div>
			</div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>