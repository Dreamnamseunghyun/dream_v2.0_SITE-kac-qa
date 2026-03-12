<%--===========================================================================
설비거래처
author  kim21017
version $Id: maEqMstrVendorDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="enhance.ottogi.maeq.mamstr.action.MaEqMstrVendorDetailAction"%>
<html>
<head>
<!-- 설비거래처-->
<title><bean:message key="TAB.maEqMstrVendorList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	
	setTitle("maEqMstrVendorDetailDTO.vendorDesc","maEqMstrVendorDetailDTO.addressRep");
	setForUpdate();
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAEQVENDOR_ID');
}

function setSequenceVal(sequenceVal)
{
	maEqMstrVendorDetailForm.elements['maEqMstrVendorDetailDTO.eqVendorId'].value = sequenceVal;
}

function goSave(){
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	
	if(ckCreate(currentPageId)) maEqMstrVendorDetailForm.strutsAction.value = '<%=MaEqMstrVendorDetailAction.EQ_MSTR_VENDOR_DETAIL_INPUT%>';
	else maEqMstrVendorDetailForm.strutsAction.value = '<%= MaEqMstrVendorDetailAction.EQ_MSTR_VENDOR_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/maEqMstrVendorDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maEqMstrVendorDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
	if (parent.findGridRow)	parent.findGridRow(maEqMstrVendorDetailForm.elements['maEqMstrVendorDetailDTO.eqVendorId'].value);
	getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maEqMstrVendorDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maEqMstrCommonDTO.equipId"/>
	<html:hidden property="maEqMstrVendorDetailDTO.eqVendorId"/>
	<html:hidden property="maEqMstrVendorDetailDTO.vendorId"/>
	<html:hidden property="maEqMstrVendorDetailDTO.vendorNo"/>
	<html:hidden property="maEqMstrVendorDetailDTO.isUse" value="Y"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 거래처 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.vendor"/></label>
				<div class="input_box">
					<html:text property="maEqMstrVendorDetailDTO.vendorDesc" 
                            onblur="valVendorDesc('maEqMstrVendorDetailDTO.vendorId', 'maEqMstrVendorDetailDTO.vendorNo', 'maEqMstrVendorDetailDTO.vendorDesc'
                                                , 'maEqMstrVendorDetailDTO.addressRep', 'maEqMstrVendorDetailDTO.person', 'maEqMstrVendorDetailDTO.office', 'maEqMstrVendorDetailDTO.mobile'
                                                , 'maEqMstrVendorDetailDTO.email', true);"/>
					<p class="open_spop">
						<a href="javascript:lovVendor('maEqMstrVendorDetailDTO.vendorId'
                                                    , 'maEqMstrVendorDetailDTO.vendorNo'
                                                    , 'maEqMstrVendorDetailDTO.vendorDesc'
                                                    , 'maEqMstrVendorDetailDTO.addressRep'
                                                    , 'maEqMstrVendorDetailDTO.person'
                                                    , 'maEqMstrVendorDetailDTO.office'
                                                    , 'maEqMstrVendorDetailDTO.mobile'
                                                    , 'maEqMstrVendorDetailDTO.email'
                                                    , '','');">
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 주소/대표 -->
			<div class="field">
				<label><bean:message key="LABEL.address"/>/<bean:message key="LABEL.representative"/></label>
				<div class="input_read">
					<html:text property="maEqMstrVendorDetailDTO.addressRep" readonly="true"/>
				</div>
			</div>
			<!-- 담당자 -->
			<div class="field">
				<label><bean:message key="LABEL.person"/></label>
				<div class="input_box">
					<html:text property="maEqMstrVendorDetailDTO.person" />
				</div>
			</div>
			<!-- 전화 -->
			<div class="field">
				<label><bean:message key="LABEL.tel"/></label>
				<div class="input_box">
					<html:text property="maEqMstrVendorDetailDTO.office" />
				</div>
			</div>
			<!-- 핸드폰 -->
			<div class="field">
				<label><bean:message key="LABEL.mobile"/></label>
				<div class="input_box">
					<html:text property="maEqMstrVendorDetailDTO.mobile" />
				</div>
			</div>
			<!-- email -->
			<div class="field">
				<label><bean:message key="LABEL.email"/></label>
				<div class="input_box">
					<html:text property="maEqMstrVendorDetailDTO.email" />
				</div>
			</div>
		</div><!--article_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>