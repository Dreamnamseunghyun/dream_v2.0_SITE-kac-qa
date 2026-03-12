<%--===========================================================================
라인가동내역 일별
author  kim21017
version $Id: maWoLinepfDayDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="enhance.ottogi.mawo.malinepf.action.MaWoLinepfDayDetailAction"%>
<html>
<head>
<!-- 라인가동내역 일별 -->
<title><bean:message key="LABEL.bmStime"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	setTitle("maWoLinepfDayDetailDTO.bmStime","maWoLinepfDayDetailDTO.bmEtime");
	setForUpdate();
}

function goSave(){

	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	
	maWoLinepfDayDetailForm.strutsAction.value = '<%= MaWoLinepfDayDetailAction.WO_LINEPF_DAY_DETAIL_UPDATE %>';

	var actionUrl = contextPath + "/maWoLinepfDayDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maWoLinepfDayDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(maWoLinepfDayDetailForm.elements['maWoLinepfDayDetailDTO.poplnbmlistId'].value);
    
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maWoLinepfDayDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maWoLinepfCommonDTO.poplnrunlistId"/><!-- Key -->
	<html:hidden property="maWoLinepfCommonDTO.poplnbmlistId"/><!-- Key -->
	<html:hidden property="maWoLinepfCommonDTO.workDate" />
	<html:hidden property="maWoLinepfCommonDTO.plant" />
	<html:hidden property="maWoLinepfCommonDTO.deptNo" />
	<html:hidden property="maWoLinepfCommonDTO.popLine" />
	
	<html:hidden property="maWoLinepfDayDetailDTO.caCd" />
	<html:hidden property="maWoLinepfDayDetailDTO.reCd" />
	<html:hidden property="maWoLinepfDayDetailDTO.poplnbmlistId" />

	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
		
			<!-- 정지시작시간 -->
			<div class="field">
				<label><bean:message key="LABEL.bmStime"/></label>
				<div class="input_box">
					<html:text property="maWoLinepfDayDetailDTO.bmStime" tabindex="10" styleClass="time_format"/>
				</div>
			</div>
			<!-- 정지종료시간 -->
			<div class="field">
				<label><bean:message key="LABEL.bmEtime"/></label>
				<div class="input_box">
					<html:text property="maWoLinepfDayDetailDTO.bmEtime" tabindex="20" styleClass="time_format"/>
				</div>
			</div>
			<!-- 정지시간 -->
			<div class="field">
				<label><bean:message key="LABEL.bmTime"/></label>
				<div class="input_box">
					<html:text property="maWoLinepfDayDetailDTO.bmTime" tabindex="30" styleClass="time"/>
				</div>
			</div>
			<!-- 무정지포함여부 -->
			<div class="field">
				<label><bean:message key="LABEL.isLnbm"/></label>
				<div class="input_box">
					<html:text property="maWoLinepfDayDetailDTO.isLnbm" tabindex="40"
						onblur="valYn('maWoLinepfDayDetailDTO.isLnbm', true);"/>
					<p class="open_spop">
						<a href="javascript:lovTable('maWoLinepfDayDetailDTO.isLnbm', 'maWoLinepfDayDetailDTO.isLnbm','YN');">
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 원인 -->
			<div class="field">
        	 	<label><bean:message key="LABEL.caCd"/></label>
        	 	<div class="input_box">
					<html:text property="maWoLinepfDayDetailDTO.caCdDesc" tabindex="50"
						onblur="valFailDesc('maWoLinepfDayDetailDTO.caCd','maWoLinepfDayDetailDTO.caCdDesc', true,'CA');"/>
					<p class="open_spop">
						<a href="javascript:lovTable('maWoLinepfDayDetailDTO.caCd', 'maWoLinepfDayDetailDTO.caCdDesc','TAFAILURE','CA');">
							<span>조회</span>
						</a>
					</p>
        	 	</div>
        	 </div>
        	 <!-- 원인설명 -->
			 <div class="field">
				<label><bean:message key="LABEL.caCdRemark"/></label>
				<div class="input_box">
					<html:text property="maWoLinepfDayDetailDTO.caDesc" tabindex="60" />
				</div>
			 </div>
        	 <!-- 조치 -->
			 <div class="field">
        	 	<label><bean:message key="LABEL.reCd"/></label>
        	 	<div class="input_box">
					<html:text property="maWoLinepfDayDetailDTO.reCdDesc" tabindex="70"
						onblur="valFailDesc('maWoLinepfDayDetailDTO.reCd', 'maWoLinepfDayDetailDTO.reCdDesc', true,'RE');"/>
					<p class="open_spop">
						<a href="javascript:lovTable('maWoLinepfDayDetailDTO.reCd', 'maWoLinepfDayDetailDTO.reCdDesc','TAFAILURE','RE');">
							<span>조회</span>
						</a>
					</p>
				</div>
        	 </div>
        	 <!-- 조치설명 -->
			 <div class="field">
				<label><bean:message key="LABEL.reCdRemark"/></label>
				<div class="input_box">
					<html:text property="maWoLinepfDayDetailDTO.reDesc" tabindex="80" />
				</div>
			 </div>
			 <!-- 비고 -->
			 <div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maWoLinepfDayDetailDTO.remark" styleClass="ta50" tabindex="90" />
				</div>
			 </div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>