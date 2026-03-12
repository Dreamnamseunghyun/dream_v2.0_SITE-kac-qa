<%--===========================================================================
author  youngjoo38
version $Id:$ 
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>

<%@ page import="dream.work.pm.list.action.MaPmMstrListAction" %>
<%@ page import="dream.work.pm.list.action.WorkPmiDInsPointListAction" %>
<%@ page import="dream.work.pm.list.action.WorkPmiDInsPointDetailAction" %>
<%@ page import="dream.work.pm.list.action.WorkPmiDInsDetailAction" %>

<html:html>
<head>
<!-- 점검 디테일 -->
<title><bean:message key='LABEL.pm' /></title>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
<!-- //

/** 자동완성 변수 */

var partAc, stdCheckPointAc;

function loadPage() 
{
    formatDecimal("checkMin");
    formatDecimal("checkMax");
    formatDecimal("resultValue");
    formatDecimal("resultValue2");
    formatDecimal("resultValue3");

	if(ckCreate(currentPageId)) goInput();
    else goUpdate();
    
    setDisable(document.getElementById("disableDiv"));
    
    setTitle("workPmiDInsPointDetailDTO.checkPoint");
    
    //For Save
    setForUpdate();
    
    // 점검결과 자동완성
    acSysDesc("workPmiDInsPointDetailDTO.pmPointRsltStatusDesc","workPmiDInsPointDetailDTO.pmPointRsltStatusId","PM_POINT_RSLT_STATUS", true);
    
    if(parent.parent.workPmiDInsDetailForm.strutsAction.value == "<%=WorkPmiDInsDetailAction.DETAIL_INIT_RPT%>")
	{
		$('div[rptCtrl="true"]').hide();
	}

    $("input[name='workPmiDInsPointDetailDTO.checkMin']").blur( function(){
        setDecimalPlaces("checkMin"); // 자릿수(Dp) 먼저 계산
        formatDecimal("checkMin");    // 계산된 Dp 기준으로 0 채우기
    });
    $("input[name='workPmiDInsPointDetailDTO.checkMax']").blur( function(){
        setDecimalPlaces("checkMax");
        formatDecimal("checkMax");
    });
    $("input[name='workPmiDInsPointDetailDTO.resultValue']").blur( function(){
        setDecimalPlaces("resultValue");
        formatDecimal("resultValue");
    });
    $("input[name='workPmiDInsPointDetailDTO.resultValue2']").blur( function(){
        setDecimalPlaces("resultValue2");
        formatDecimal("resultValue2");
    });
    $("input[name='workPmiDInsPointDetailDTO.resultValue3']").blur( function(){
        setDecimalPlaces("resultValue3");
        formatDecimal("resultValue3");
    });
}

function setDecimalPlaces(_objectName)
{
    // 1. checkMin 요소와 값 가져오기
    var sourceElement = workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.' + _objectName];
    var objValue = sourceElement.value.trim();

    // 2. 소수점 자릿수 계산 로직
    var match = objValue.match(/\.(.*)/);
    var decimalCount = match ? match[1].length : 0;

    // 3. _objectName+Dp 필드에 값 세팅
    var targetName = 'workPmiDInsPointDetailDTO.' + _objectName + 'Dp';
    if (workPmiDInsPointDetailForm.elements[targetName]) {
        workPmiDInsPointDetailForm.elements[targetName].value = decimalCount;
    }
}

function formatDecimal(_objectName)
{
    var form = workPmiDInsPointDetailForm;

    // 1. 값과 자릿수 가져오기
    var valElement = form.elements['workPmiDInsPointDetailDTO.' + _objectName];
    var dpElement = form.elements['workPmiDInsPointDetailDTO.' + _objectName + 'Dp'];

    if (!valElement || !dpElement) return;

    var originalValue = valElement.value.trim();
    var dpCount = parseInt(dpElement.value, 10);

    // 2. 값이 비어있거나 자릿수가 유효하지 않으면 실행 안 함
    if (originalValue === "" || isNaN(dpCount)) return;

    // 3. 소수점 채우기 로직
    if (dpCount > 0) {
        var num = parseFloat(originalValue);
        if (!isNaN(num)) {
            // toFixed를 사용하여 소수점 자릿수 고정 (문자열 반환)
            valElement.value = num.toFixed(dpCount);
        }
    } else {
        // 자릿수가 0이면 소수점 제거 후 정수만 표시
        var num = parseFloat(originalValue);
        if (!isNaN(num)) {
            valElement.value = Math.floor(num).toString();
        }
    }
}

/**
 * 수정
 */
function goUpdate()
{
    setEnableAll();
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
    if(ckCreate(currentPageId)) workPmiDInsPointDetailForm.strutsAction.value = "<%=WorkPmiDInsPointDetailAction.DETAIL_INPUT%>";
    else workPmiDInsPointDetailForm.strutsAction.value = "<%=WorkPmiDInsPointDetailAction.DETAIL_UPDATE%>";
    var actionUrl = contextPath + "/workPmiDInsPointDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(workPmiDInsPointDetailForm),'afterSave');
}

/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc) {
    //=====================================
    if (!checkHttpXml(ajaxXmlDoc))
        return;
    //=====================================
    if (parent.findGridRow) {
        parent.findGridRow(workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.pmInsDPointId'].value);
    }
    workPmiDInsPointDetailForm.elements['workPmiDInsCommonDTO.pmInsDPointId'].value = workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.pmInsDPointId'].value;
    getTopPage().afterSaveAll(currentPageId);
    
    setTitle("workPmiDInsPointDetailDTO.checkPoint");

}

/*
 * Audit Trail 보기
 */
function goAudtraillink()
{
	var objectId = workPmiDInsPointDetailForm.elements['workPmiDInsCommonDTO.pmInsDPointId'].value;
	var fileName = currentPageId;

	if(typeof objectId=="undefined") return;

	goAudTrailList(objectId, fileName);
}

function checkRsltValue()
{
	var checkType = workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.checkTypeId'].value;

	if(checkType == "VAL")
	{		
		var resultVal = Number(workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.resultValue'].value);
		var resultVal2 = Number(workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.resultValue2'].value);
		var resultVal3 = Number(workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.resultValue3'].value);
		
		var checkMin = Number(workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.checkMin'].value);
		var checkMax = Number(workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.checkMax'].value);
		
		var ispmPointRsltStatusGood = true;

		if( (!isNull(resultVal))
				&& (resultVal < checkMin || resultVal > checkMax) )
		{
            ispmPointRsltStatusGood = false;
			workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.pmPointRsltStatusId'].value = "BD";
			workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.pmPointRsltStatusDesc'].value = "이상";

			valSysDirCode("workPmiDInsPointDetailDTO.pmPointRsltStatusId","workPmiDInsPointDetailDTO.pmPointRsltStatusDesc","PM_POINT_RSLT_STATUS", "", true);
			
		}
        if( (!isNull(resultVal2))
            && (resultVal2 < checkMin || resultVal2 > checkMax) )
		{
            ispmPointRsltStatusGood = false;
			workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.pmPointRsltStatusId'].value = "BD";
			workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.pmPointRsltStatusDesc'].value = "이상";

			valSysDirCode("workPmiDInsPointDetailDTO.pmPointRsltStatusId","workPmiDInsPointDetailDTO.pmPointRsltStatusDesc","PM_POINT_RSLT_STATUS", "", true);
			
		}
        if( (!isNull(resultVal3))
            && (resultVal3 < checkMin || resultVal3 > checkMax) )
		{
            ispmPointRsltStatusGood = false;
			workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.pmPointRsltStatusId'].value = "BD";
			workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.pmPointRsltStatus'].value = "이상";

			valSysDirCode("workPmiDInsPointDetailDTO.pmPointRsltStatusId","workPmiDInsPointDetailDTO.pmPointRsltStatusDesc","PM_POINT_RSLT_STATUS", "", true);
			
		}
		if(ispmPointRsltStatusGood)
		{
			workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.pmPointRsltStatusId'].value = "GD";
			workPmiDInsPointDetailForm.elements['workPmiDInsPointDetailDTO.pmPointRsltStatusDesc'].value = "정상";

			valSysDirCode("workPmiDInsPointDetailDTO.pmPointRsltStatusId","workPmiDInsPointDetailDTO.pmPointRsltStatusDesc","PM_POINT_RSLT_STATUS", "", true);
		    
		}
	}
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

    <html:form action="/workPmiDInsPointDetail">
        <html:hidden property="strutsAction" />
        <html:hidden property="currentPageId"/>
        <html:hidden property="workPmiDInsCommonDTO.pmInsDPointId" />          <!-- Key -->
        <html:hidden property="workPmiDInsCommonDTO.pmInsDListId" />          
        <html:hidden property="workPmiDInsPointDetailDTO.pmInsDPointId" />    
        <html:hidden property="workPmiDInsPointDetailDTO.pmInsDListId" />    
        <html:hidden property="workPmiDInsPointDetailDTO.checkPointId" />    
        <html:hidden property="workPmiDInsPointDetailDTO.pmId" />    
        <html:hidden property="workPmiDInsPointDetailDTO.eqAsmbId" />    
        <html:hidden property="workPmiDInsPointDetailDTO.checkMethodId" />    
        <html:hidden property="workPmiDInsPointDetailDTO.checkTypeId" />    
        <html:hidden property="workPmiDInsPointDetailDTO.stwrkPointId" />    
        <html:hidden property="workPmiDInsPointDetailDTO.isActiveId" />    
        <html:hidden property="workPmiDInsPointDetailDTO.pmPointRsltStatusId" />    
        <html:hidden property="workPmiDInsPointDetailDTO.stwrkPointId" />    
        <html:hidden property="workPmiDInsPointDetailDTO.pmPointId" />    
        <html:hidden property="workPmiDInsPointDetailDTO.resultValue2" />
        <html:hidden property="workPmiDInsPointDetailDTO.resultValue3" />
        <html:hidden property="workPmiDInsPointDetailDTO.checkMin" />
        <html:hidden property="workPmiDInsPointDetailDTO.checkMax" />
        <html:hidden property="workPmiDInsPointDetailDTO.checkMinDp" />
        <html:hidden property="workPmiDInsPointDetailDTO.checkMaxDp" />
        <html:hidden property="workPmiDInsPointDetailDTO.resultValueDp" />
        <html:hidden property="workPmiDInsPointDetailDTO.resultValue2Dp" />
        <html:hidden property="workPmiDInsPointDetailDTO.resultValue3Dp" />

        <div class="article_box">
            <div class="form_box">
                <!-- 점검순서 -->
                <div class="field" id="disableDiv" rptCtrl="true">
                    <label><bean:message key="LABEL.pmStepNum"/></label>
                    <div class="input_read">
                        <html:text property="workPmiDInsPointDetailDTO.stepNum" tabindex="10" styleClass="num" readonly="true"/>
                    </div>
                </div>
                <!-- 점검부위 -->
                <div class="field" rptCtrl="true">
                    <label><bean:message key="LABEL.pmAsmb"/></label>
                    <div class="input_read">
                        <html:text property="workPmiDInsPointDetailDTO.eqAsmbDesc" tabindex="20" readonly="true"/>
                    </div>
                </div>
                <!-- 점검항목 -->
                <div class="field" rptCtrl="true">
                    <label><bean:message key="LABEL.checkPoint"/></label>
                    <div class="input_read">
                        <html:text property="workPmiDInsPointDetailDTO.checkPoint" tabindex="30" readonly="true"/>
                    </div>
                </div>
                <!-- 점검방법 -->
                <div class="field" rptCtrl="true">
                    <label><bean:message key="LABEL.checkMethod"/></label>
                    <div class="input_read">
                        <html:text property="workPmiDInsPointDetailDTO.checkMethod" tabindex="40" readonly="true"/>
                    </div>
                </div>
                <!-- 적정기준 -->
                <div class="field" rptCtrl="true">
                    <label><bean:message key="LABEL.fitBasis"/></label>
                    <div class="input_read">
                        <html:text property="workPmiDInsPointDetailDTO.fitBasis" tabindex="50" readonly="true"/>
                    </div>
                </div>
                <!-- 수치/판정 구분 -->
                <div class="field" rptCtrl="true">
                    <label><bean:message key="LABEL.checkType"/></label>
                    <div class="input_read">
                        <html:text property="workPmiDInsPointDetailDTO.checkTypeDesc" tabindex="60" readonly="true"/>
                    </div>
                </div>
                <!-- 설정값/단위 -->
                <div class="field" rptCtrl="true">
                    <label><bean:message key="LABEL.checkValUom"/></label>
                    <div class="input_read">
                        <html:text property="workPmiDInsPointDetailDTO.checkValUom" tabindex="60" readonly="true"/>
                    </div>
                </div>
                <!-- 시행여부 -->
                <div class="field" rptCtrl="true">
                    <label><bean:message key="LABEL.isActive"/></label>
                    <div class="input_read">
                        <html:text property="workPmiDInsPointDetailDTO.isActive" tabindex="70" readonly="true"/>
                    </div>
                </div>
                <!-- 비고 -->
                <div class="field_long" rptCtrl="true">
                    <label><bean:message key="LABEL.remark"/></label>
                    <div class="input_read">
                        <html:textarea property="workPmiDInsPointDetailDTO.remark" styleClass="ta50" tabindex="80"  readonly="true"/>
                    </div>
                </div>
                <!-- 표준점검항목 -->
	            <div class="field" rptCtrl="true">
	                <label><bean:message key="LABEL.stdPmCheckPoint"/></label>
	                <div class="input_read">
	                    <html:text property="workPmiDInsPointDetailDTO.stwrkPointDesc" readonly="true" />
	                </div>
	            </div>
                <!-- 점검결과 -->
                <div class="field">
                    <label><bean:message key="LABEL.rsltStatusDesc"/></label>
                    <div class="input_box">
                        <html:text property="workPmiDInsPointDetailDTO.pmPointRsltStatusDesc" tabindex="90"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
                <!-- 점검값 -->
                <div class="field">
                    <label><bean:message key="LABEL.resultVal"/></label>
<!--                     <div class="multi_wrap"> -->
	                    <div class="input_box">
	                        <html:text property="workPmiDInsPointDetailDTO.resultValue" tabindex="92" 
	                        	onblur="javascript:checkRsltValue();" styleClass="ty_num"/>
	                    </div>
	                    <!--  
	                    <div class="input_box">
	                        <html:text property="workPmiDInsPointDetailDTO.resultValue2" tabindex="94" styleClass="num"/>
	                    </div>
	                    <div class="input_box">
	                        <html:text property="workPmiDInsPointDetailDTO.resultValue3" tabindex="96" styleClass="num"/>
	                    </div>
	                    -->
<!--                     </div> -->
                </div>
                <!-- 검사세부내용 -->
                <div class="field_long">
                    <label><bean:message key="LABEL.remark"/></label>
                    <div class="input_box">
                        <html:textarea property="workPmiDInsPointDetailDTO.insDetail" styleClass="ta50" tabindex="100" />
                    </div>
                </div>
            </div>
            <!-- End of Form_box -->
        </div>
        <!-- End of Article_box -->
    </html:form>
</body>
</html:html>
