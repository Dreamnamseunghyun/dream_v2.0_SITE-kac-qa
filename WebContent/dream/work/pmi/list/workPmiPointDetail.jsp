<%--===========================================================================
점검작업 점검
author  kim21017
version $Id: workPmiPointDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="dream.work.pmi.list.action.WorkPmiPointDetailAction"%>
<%@ page import="dream.work.pmi.list.action.WorkPmiDetailAction"%>
<%@ page import="dream.work.pmi.list.action.WorkPmiRsltHistListAction" %>
<html>
<head>
<!-- 점검항목-->
<title><bean:message key="LABEL.checkPoint"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	setTitle("workPmiPointDetailDTO.checkPoint");
	setForUpdate();

	// 점검결과 AC
    acSysDesc("workPmiPointDetailDTO.pmPointRsltStatusDesc","workPmiPointDetailDTO.pmPointRsltStatus","PM_POINT_RSLT_STATUS",true);
	
	$("[name='workPmiPointDetailDTO.resultValue']").on('keyup',function(e){
	});
	
	if(parent.parent.workPmiDetailForm.strutsAction.value == "<%=WorkPmiDetailAction.WORK_PMI_DETAIL_INIT_RPT%>")
	{
		$('div[rptCtrl="true"]').hide();
	}
}

function goSave(){
    //================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;

	workPmiPointDetailForm.strutsAction.value = '<%= WorkPmiPointDetailAction.WORK_PMI_POINT_DETAIL_UPDATE %>';

	var actionUrl = contextPath + "/workPmiPointDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(workPmiPointDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================

    if (parent.findGridRow)	parent.findGridRow(workPmiPointDetailForm.elements['workPmiPointDetailDTO.pmInsPointId'].value, workPmiPointDetailForm.elements['workPmiPointDetailDTO.pmPointId'].value);
	
    getTopPage().afterSaveAll(currentPageId);
    setTitle("workPmiPointDetailDTO.checkPoint");
}

/**
* Tab 이동시 호출
*/
function goTabPage(pageId)
{
	var form = document.workPmiPointDetailForm;

	form.elements['workPmiRsltHistListDTO.pmPointId'].value = workPmiPointDetailForm.elements['workPmiPointDetailDTO.pmPointId'].value
	form.elements['workPmiRsltHistListDTO.pmPointNo'].value = workPmiPointDetailForm.elements['workPmiPointListDTO.pmPointNo'].value
	form.elements['workPmiRsltHistListDTO.pmNo'].value = workPmiPointDetailForm.elements['workPmiPointListDTO.pmNo'].value
	
	goCommonTabPage(form, '<%=WorkPmiRsltHistListAction.WORK_PMI_RSLT_HIST_LIST_INIT%>', pageId);
}

function checkRsltValue()
{
	var checkType = workPmiPointDetailForm.elements['workPmiPointDetailDTO.checkTypeId'].value;
	
	if(checkType == "VAL")
	{
		var checkVal = workPmiPointDetailForm.elements['workPmiPointDetailDTO.checkValUom'].value.split(" / ");

		var checkMinRaw = checkVal.length > 0 ? checkVal[0].trim() : "";
		var checkStdRaw = checkVal.length > 1 ? checkVal[1].trim() : "";
		var checkMaxRaw = checkVal.length > 2 ? checkVal[2].split(" . ")[0].trim() : "";

		var min = checkMinRaw !== "" && !isNaN(checkMinRaw) ? Number(checkMinRaw) : null;
		var std = checkStdRaw !== "" && !isNaN(checkStdRaw) ? Number(checkStdRaw) : null;
		var max = checkMaxRaw !== "" && !isNaN(checkMaxRaw) ? Number(checkMaxRaw) : null;

		var resultVal = workPmiPointDetailForm.elements['workPmiPointDetailDTO.resultValue'].value;
		var result = Number(resultVal);

		if (resultVal !== null && resultVal !== "" && !isNaN(result)) {
		    let isBad = false;

		    if (min !== null && max !== null) {
		        // 하한 + 상한 + 기준 → 범위만으로 판단
		        if (result < min || result > max) isBad = true;
		    } else if (min !== null && std !== null) {
		        // 하한 + 기준 → 하한 기준
		        if (result < min) isBad = true;
		    } else if (max !== null && std !== null) {
		        // 상한 + 기준 → 상한 기준
		        if (result > max) isBad = true;
		    } else if (min !== null) {
		        // 하한만 있음
		        if (result < min) isBad = true;
		    } else if (max !== null) {
		        // 상한만 있음
		        if (result > max) isBad = true;
		    } else if (std !== null) {
		        // 기준만 있음 → 일치 여부
		        if (result !== std) isBad = true;
		    } else {
		        // 전부 없음 → 무조건 정상
		        isBad = false;
		    }

		    // 결과 설정
		    if (isBad) {
		        workPmiPointDetailForm.elements['workPmiPointDetailDTO.pmPointRsltStatus'].value = "BD";
		        workPmiPointDetailForm.elements['workPmiPointDetailDTO.pmPointRsltStatusDesc'].value = '<bean:message key="CODESET.PM_POINT_RSLT_STATUS.BD"/>';
		    } else {
		        workPmiPointDetailForm.elements['workPmiPointDetailDTO.pmPointRsltStatus'].value = "GD";
		        workPmiPointDetailForm.elements['workPmiPointDetailDTO.pmPointRsltStatusDesc'].value = '<bean:message key="CODESET.PM_POINT_RSLT_STATUS.GD"/>';
		    }

		    valSysDir(
		        'workPmiPointDetailDTO.pmPointRsltStatus',
		        'workPmiPointDetailDTO.pmPointRsltStatusDesc',
		        'PM_POINT_RSLT_STATUS',
		        true
		    );
		}
		
	}
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/workPmiPointDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="currentPageId"/>
	<html:hidden property="workPmiCommonDTO.pminslistId"/>
	<html:hidden property="workPmiPointDetailDTO.pmInsPointId"/>
	<html:hidden property="workPmiPointDetailDTO.pmPointId"/>
	<html:hidden property="workPmiPointDetailDTO.pmPointRsltStatus"/>
	<html:hidden property="workPmiPointDetailDTO.stwrkPointId"/>
	<html:hidden property="workPmiPointDetailDTO.checkTypeId"/>
	<html:hidden property="workPmiPointDetailDTO.pmschedStatus"/>
	
	<html:hidden property="workPmiPointListDTO.pmPointNo"/>
	<html:hidden property="workPmiPointListDTO.pmNo"/>
	
	<html:hidden property="workPmiRsltHistListDTO.pmPointId"/>
	<html:hidden property="workPmiRsltHistListDTO.pmPointNo"/>
	<html:hidden property="workPmiRsltHistListDTO.pmNo"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 점검순서 -->
			<div class="field" rptCtrl="true">
				<label><bean:message key="LABEL.pmStepNum"/></label>
				<div class="input_read">
					<html:text property="workPmiPointDetailDTO.stepNum" readonly="true" />
				</div>
			</div>
			<!-- 점검부위 -->
			<div class="field" rptCtrl="true">
				<label><bean:message key="LABEL.pmAsmb"/></label>
				<div class="input_read">
					<html:text property="workPmiPointDetailDTO.eqAsmbDesc" readonly="true" />
				</div>
			</div>
			<!-- 점검항목 -->
			<div class="field" rptCtrl="true">
				<label><bean:message key="LABEL.checkPoint"/></label>
				<div class="input_read">
					<html:text property="workPmiPointDetailDTO.checkPoint" readonly="true" />
				</div>
			</div>
			<!-- 점검방법 -->
			<div class="field" rptCtrl="true">
				<label><bean:message key="LABEL.checkMethod"/></label>
				<div class="input_read">
					<html:text property="workPmiPointDetailDTO.checkMethod" readonly="true" />
				</div>
			</div>
			<!-- 적정기준 -->
			<div class="field" rptCtrl="true">
				<label><bean:message key="LABEL.fitBasis"/></label>
				<div class="input_read">
					<html:text property="workPmiPointDetailDTO.fitBasis" readonly="true" />
				</div>
			</div>
			<!-- 수치판정구분 -->
			<div class="field" rptCtrl="true">
				<label><bean:message key="LABEL.checkType"/></label>
				<div class="input_read">
					<html:text property="workPmiPointDetailDTO.checkTypeDesc" readonly="true" />
				</div>
			</div>
			<!-- 설정값/단위 -->
			<div class="field_long" rptCtrl="true">
				<label><bean:message key="LABEL.checkValUom"/></label>
				<div class="input_read">
					<html:text property="workPmiPointDetailDTO.checkValUom" readonly="true" />
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long" rptCtrl="true">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_read">
					<html:text property="workPmiPointDetailDTO.remark" readonly="true" />
				</div>
			</div>
			<!-- 표준점검항목 -->
            <div class="field" rptCtrl="true">
                <label><bean:message key="LABEL.stdPmCheckPoint"/></label>
                <div class="input_read">
                    <html:text property="workPmiPointDetailDTO.stwrkPointDesc" readonly="true" />
                </div>
            </div>
			<!-- 점검결과  -->
			<div class="field">
				<label><bean:message key="LABEL.rsltStatusDesc"/></label>
				<div class="input_box">
					<html:text property="workPmiPointDetailDTO.pmPointRsltStatusDesc" tabindex="10" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 점검값 -->
			<div class="field">
				<label><bean:message key="LABEL.resultVal"/></label>
				<div class="input_box">
					<html:text property="workPmiPointDetailDTO.resultValue" tabindex="20" 
						onblur="javascript:checkRsltValue();" styleClass="ty_num" />
				</div>
			</div>
			<!-- 검사세부내용 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="workPmiPointDetailDTO.resultRemark" styleClass="ta50" tabindex="30" />
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>