<%--===========================================================================
라인가동내역 - 상세
author  kim21017
version $Id: maWoLinepfDetail.jsp,v 1.0 2015/12/04 04:13:54 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="common.bean.User"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@ page import="enhance.ottogi.mawo.malinepf.action.MaWoLinepfDetailAction"%>
<html:html>
<head>
<!-- 라인가동내역 -->
<title><bean:message key='LABEL.workDate' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
var saveStrutsAction;

function loadPage() 
{

	goUpdate();

	setTitle("maWoLinepfDetailDTO.workDateDesc","maWoLinepfDetailDTO.plant");
	addTitle(["maWoLinepfDetailDTO.popDeptNo","maWoLinepfDetailDTO.popLine"])

	setForUpdate();
	
	goTabPage("maWoLinepfDayList");
	
}

function goUpdate(){
}

function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.maWoLinepfDetailForm;

	maWoLinepfDetailForm.elements['maWoLinepfCommonDTO.workDate'].value = maWoLinepfDetailForm.elements['maWoLinepfDetailDTO.workDate'].value;
	maWoLinepfDetailForm.elements['maWoLinepfCommonDTO.plant'].value = maWoLinepfDetailForm.elements['maWoLinepfDetailDTO.plant'].value;
	maWoLinepfDetailForm.elements['maWoLinepfCommonDTO.deptNo'].value = maWoLinepfDetailForm.elements['maWoLinepfDetailDTO.deptNo'].value;
	maWoLinepfDetailForm.elements['maWoLinepfCommonDTO.popLine'].value = maWoLinepfDetailForm.elements['maWoLinepfDetailDTO.popLine'].value;
	
	
	goCommonTabPage(form, '' , pageId);
    
}

/**
 * 저장
 */ 
function goSave()
{
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	
	//strutsAction 셋팅.
	maWoLinepfDetailForm.strutsAction.value = '<%=MaWoLinepfDetailAction.WO_LINEPF_DETAIL_UPDATE%>';
	
	var actionUrl = contextPath + "/maWoLinepfDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maWoLinepfDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	maWoLinepfDetailForm.elements['maWoLinepfDetailDTO.poplnrunlistId'].value = maWoLinepfDetailForm.elements['maWoLinepfCommonDTO.poplnrunlistId'].value;
	if (parent.findGridRow)	parent.findGridRow(maWoLinepfDetailForm.elements['maWoLinepfDetailDTO.poplnrunlistId'].value);
	
	getTopPage().afterSaveAll(currentPageId);

 }
 
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maWoLinepfDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maWoLinepfCommonDTO.poplnrunlistId" /> <!-- Key -->
	<html:hidden property="maWoLinepfCommonDTO.workDate" />
	<html:hidden property="maWoLinepfCommonDTO.plant" />
	<html:hidden property="maWoLinepfCommonDTO.deptNo" />
	<html:hidden property="maWoLinepfCommonDTO.popLine" />
	
	<html:hidden property="maWoLinepfDetailDTO.workDate" />
	<html:hidden property="maWoLinepfDetailDTO.plant" />
	<html:hidden property="maWoLinepfDetailDTO.deptNo" />
	<html:hidden property="maWoLinepfDetailDTO.poplnrunlistId" />
 
	<div class="article_box">
		<div class="form_box">
			<!-- 일자 -->
			<div class="field">
				<label><bean:message key="LABEL.workDate"/></label>
				<div class="input_read">
					<html:text property="maWoLinepfDetailDTO.workDateDesc" tabindex="10" readonly="true"/>
				</div>
			</div>
			<!-- 공장 -->
			<div class="field">
				<label><bean:message key="LABEL.plant"/></label>
				<div class="input_read">
					<html:text property="maWoLinepfDetailDTO.plantDesc" tabindex="20" readonly="true"/>
				</div>
			</div>
			<!-- 과 -->
			<div class="field">
				<label><bean:message key="LABEL.deptOg"/></label>
				<div class="input_read">
					<html:text property="maWoLinepfDetailDTO.popDeptNo" tabindex="30" readonly="true"/>
				</div>
			</div>
			<!-- 라인 -->
			<div class="field">
				<label><bean:message key="LABEL.line"/></label>
				<div class="input_read">
					<html:text property="maWoLinepfDetailDTO.popLine" tabindex="40" readonly="true"/>
				</div>
			</div>
			<!-- 총계획시간 -->
			<div class="field">
				<label><bean:message key="LABEL.planTime"/></label>
				<div class="input_box">
					<html:text property="maWoLinepfDetailDTO.planTime" tabindex="140" styleClass="time"/>
				</div>
			</div>
			<!-- 총가동시간 -->
			<div class="field">
				<label><bean:message key="LABEL.runTime"/></label>
				<div class="input_box">
					<html:text property="maWoLinepfDetailDTO.runTime" tabindex="140" styleClass="time"/>
				</div>
			</div>
			<!-- 총정지시간 -->
			<div class="field">
				<label><bean:message key="LABEL.totBmTime"/></label>
				<div class="input_box">
					<html:text property="maWoLinepfDetailDTO.bmTime" tabindex="140" styleClass="time"/>
				</div>
			</div>
			<!-- 가동율(%) -->
			<div class="field">
				<label><bean:message key="LABEL.runRate"/></label>
				<div class="input_box">
					<html:text property="maWoLinepfDetailDTO.runRate" tabindex="140" styleClass="num"/>
				</div>
			</div>
			<!-- 총정지횟수 -->
			<div class="field">
				<label><bean:message key="LABEL.totBmCnt"/></label>
				<div class="input_box">
					<html:text property="maWoLinepfDetailDTO.bmCnt" tabindex="140" styleClass="num"/>
				</div>
			</div>
			<!-- 계획시작시간 -->
			<div class="field">
				<label><bean:message key="LABEL.planStime"/></label>
				<div class="input_box">
					<html:text property="maWoLinepfDetailDTO.planStime" tabindex="140" styleClass="time_format"/>
				</div>
			</div>
			<!-- 계획종료시간 -->
			<div class="field">
				<label><bean:message key="LABEL.planEtime"/></label>
				<div class="input_box">
					<html:text property="maWoLinepfDetailDTO.planEtime" tabindex="140" styleClass="time_format"/>
				</div>
			</div>
			<div class="field">
				<!-- 사용여부 -->
				<label><bean:message key="LABEL.isEnd"/></label>
				<div class="input_box">
					<html:text property="maWoLinepfDetailDTO.isClose" tabindex="110"
                        onblur="valYn('maWoLinepfDetailDTO.isClose', true);"/>
                    <p class="open_spop">
                        <a href="javascript:lovTable('maWoLinepfDetailDTO.isClose', 'maWoLinepfDetailDTO.isClose','YN');">
                            <span>조회</span>
                        </a>
                    </p>
				</div>
			</div>

		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>