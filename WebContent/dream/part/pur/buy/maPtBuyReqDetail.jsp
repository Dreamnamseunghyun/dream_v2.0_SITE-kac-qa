
<%--===========================================================================
구매신청 item 상세
author  kim21017
version $Id: maPtBuyReqDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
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
<%@page import="dream.part.pur.buy.action.MaPtBuyReqDetailAction"%>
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
	
	setTitle("maPtBuyReqDetailDTO.partDescSize");
	setForUpdate();
	

	
	partNoAc = new autoC({"maPtBuyReqDetailDTO.partNo":"part_no"});
    partNoAc.setTable("TAPARTS");
    partNoAc.setAcResultMap({
    	"maPtBuyReqDetailDTO.partDesc":"description",
        "maPtBuyReqDetailDTO.partId":"part_id",
		"maPtBuyReqDetailDTO.ptSize":"pt_size",
		"maPtBuyReqDetailDTO.unitPrice":"last_price",
		"maPtBuyReqDetailDTO.parentPart":"parentPart"
    });
    partNoAc.setKeyName("maPtBuyReqDetailDTO.partId");
    partNoAc.init();

}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAPTPRITEM_ID');
	
}

function setSequenceVal(sequenceVal)
{
	maPtBuyReqDetailForm.elements['maPtBuyReqDetailDTO.ptPrItemId'].value = sequenceVal;
}

function goSave(){
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	if(parseInt(maPtBuyReqDetailForm.elements['maPtBuyReqDetailDTO.recQty'].value) <= 0 )
    {
    	alertMessage1("<bean:message key='LABEL.useQty'/>"+"<bean:message key='MESSAGE.MSG0013' />");
    	return;
    }
	if(ckCreate(currentPageId)) maPtBuyReqDetailForm.strutsAction.value = '<%=MaPtBuyReqDetailAction.BUY_ITEM_DETAIL_INPUT%>';
	else maPtBuyReqDetailForm.strutsAction.value = '<%= MaPtBuyReqDetailAction.BUY_ITEM_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/maPtBuyReqDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maPtBuyReqDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(maPtBuyReqDetailForm.elements['maPtBuyReqDetailDTO.ptPrItemId'].value);

    setTitle("maPtBuyReqDetailDTO.partDescSize");
    getTopPage().afterSaveAll(currentPageId);
}

function goTabPage(pageId)
{
	var form = document.maPtBuyReqDetailForm;

	goCommonTabPage(form, '' , pageId);
}

//-->
</script>

</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/maPtBuyReqDetail.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maPtBuyReqHdrCommonDTO.ptPrListId"/>
<html:hidden property="maPtBuyReqDetailDTO.ptPrItemId"/>
<html:hidden property="maPtBuyReqDetailDTO.partId"/>
<html:hidden property="maPtBuyReqDetailDTO.curr"/>
<html:hidden property="maPtBuyReqDetailDTO.partDescSize"/>
    <!-- searchbox 박스 Line -->
	<div class="article_box">
			<div class="form_box">
				<!-- 부품번호 -->
				<div class="field">
					<label><bean:message key="LABEL.partNo"/></label>
					<div class="input_box">
						<html:text property="maPtBuyReqDetailDTO.partNo" tabindex="10"/>
						<p class="open_spop">
							<a href="javascript:lovReqParts('maPtBuyReqDetailDTO.partId','maPtBuyReqDetailDTO.partNo','maPtBuyReqDetailDTO.partDesc','','','','','','maPtBuyReqDetailDTO.ptSize');">
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.ptDesc"/></label>
					<div class="input_box">
						<html:text property="maPtBuyReqDetailDTO.partDesc" tabindex="20"/>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.parentPart"/></label>
					<div class="input_box">
						<html:text property="maPtBuyReqDetailDTO.parentPart" tabindex="20"/>
					</div>
				</div>
				
				<div class="field">
					<label class="check"><bean:message key="LABEL.qty"/></label>
					<div class="input_box">
						<html:text property="maPtBuyReqDetailDTO.recQty" tabindex="30" styleClass="num"/>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.ptSize"/></label>
					<div class="input_box">
						<html:text property="maPtBuyReqDetailDTO.ptSize" tabindex="40"/>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.price"/></label>
					<div class="input_box">
						<html:text property="maPtBuyReqDetailDTO.unitPrice" tabindex="50" styleClass="num"/>
					</div>
				</div>
				<div class="field_long">
					<label><bean:message key="LABEL.remark"/></label>
					<div class="input_box">
						<html:textarea property="maPtBuyReqDetailDTO.remark" styleClass="ta350" tabindex="70" />
					</div>
				</div>
			</div>
	</div><!--article_box end-->
</html:form> 
</body>
</html>