
<%--===========================================================================
비행검사 item 상세
author  kim21017
version $Id: workFinsEquipDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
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
<%@page import="enhance.kac.fins.action.WorkFinsEquipDetailAction"%>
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
	
	setTitle("workFinsEquipDetailDTO.equipDesc");
	setForUpdate();
	

	//BD가 아닌것만 조회하는것으로 변경해야함...
    equipAc = new autoC({"workFinsEquipDetailDTO.equipDesc":"description"});
    equipAc.setTable("TAEQUIPMENT");
    equipAc.setKeyName("workFinsEquipDetailDTO.equipId");
    equipAc.setAcConditionMap({
    	"eqctg_type":"MC",
        "eqloc_id":workFinsEquipDetailForm.elements['workFinsCommonDTO.eqlocId'].value
  	   });
    equipAc.setAcResultMap({
        "workFinsEquipDetailDTO.equipId":"equip_id",        
        "workFinsEquipDetailDTO.eqLocDesc":"eqLocDesc",
        "workFinsEquipDetailDTO.eqTypeDesc":"eqCtgDesc",
    });
    equipAc.init();
    
    //불합격 여부
    acSysDesc("workFinsEquipDetailDTO.isFail","workFinsEquipDetailDTO.isFail","IS_USE");

}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAPTPRITEM_ID');
	
}

function setSequenceVal(sequenceVal)
{
	workFinsEquipDetailForm.elements['workFinsEquipDetailDTO.finsEqlstId'].value = sequenceVal;
}

function goSave(){
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	if(ckCreate(currentPageId)) workFinsEquipDetailForm.strutsAction.value = '<%=WorkFinsEquipDetailAction.BUY_ITEM_DETAIL_INPUT%>';
	else workFinsEquipDetailForm.strutsAction.value = '<%= WorkFinsEquipDetailAction.BUY_ITEM_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/workFinsEquipDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(workFinsEquipDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(workFinsEquipDetailForm.elements['workFinsEquipDetailDTO.finsEqlstId'].value);

    setTitle("workFinsEquipDetailDTO.equipDesc");
    getTopPage().afterSaveAll(currentPageId);
}

function goTabPage(pageId)
{
	var form = document.workFinsEquipDetailForm;

	goCommonTabPage(form, '' , pageId);
}

//-->
</script>

</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/workFinsEquipDetail.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workFinsCommonDTO.finslstId"/>
<html:hidden property="workFinsCommonDTO.eqlocId"/>
<html:hidden property="workFinsEquipDetailDTO.finsEqlstId"/>
<html:hidden property="workFinsEquipDetailDTO.equipId"/>

    <!-- searchbox 박스 Line -->
	<div class="article_box">
			<div class="form_box">
				<!-- 시설명 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.equipName"/></label>
					<div class="input_box">
						<html:text property="workFinsEquipDetailDTO.equipDesc"  tabindex="10" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 설비종류 -->
				<div class="field">
					<label><bean:message key="LABEL.type"/></label>
					<div class="input_read">
						<html:text property="workFinsEquipDetailDTO.eqTypeDesc"  tabindex="20" readonly="true"/>
					</div>
				</div>
				<!-- 위치 -->
				<div class="field">
					<label><bean:message key="LABEL.location"/></label>
					<div class="input_read">
						<html:text property="workFinsEquipDetailDTO.eqLocDesc" readonly="true" />
					</div>
				</div>
				<!-- 사전검사일자 -->
				<div class="field">
					<label><bean:message key="LABEL.preInsDate"/></label>
					<div class="input_box">
						<html:text property="workFinsEquipDetailDTO.preInsDate" tabindex="30" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 사후검사일자 -->
				<div class="field">
					<label><bean:message key="LABEL.posInsDate"/></label>
					<div class="input_box">
						<html:text property="workFinsEquipDetailDTO.posInsDate" tabindex="40" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 결과리포트일자 -->
				<div class="field">
					<label><bean:message key="LABEL.rsltInsDate"/></label>
					<div class="input_box">
						<html:text property="workFinsEquipDetailDTO.rsltInsDate" tabindex="50" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 불합격여부 -->
				<div class="field">
					<label><bean:message key="LABEL.isFail"/></label>
					<div class="input_box">
						<html:text property="workFinsEquipDetailDTO.isFail"  tabindex="60" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<div class="field_long">
					<label><bean:message key="LABEL.remark"/></label>
					<div class="input_box">
						<html:textarea property="workFinsEquipDetailDTO.remark" styleClass="ta100" tabindex="70" />
					</div>
				</div>
			</div>
	</div><!--article_box end-->
</html:form> 
</body>
</html>