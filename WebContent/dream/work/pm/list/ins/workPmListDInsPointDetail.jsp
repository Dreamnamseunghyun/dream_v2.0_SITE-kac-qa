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
<%@ page import="dream.work.pm.list.action.WorkPmListDInsPointDetailAction" %>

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

var partAc, stdCheckPointAc, morningAc, dayAc, nightAc;

function loadPage() 
{
    formatDecimal("checkMin");
    formatDecimal("checkBasisVal");
    formatDecimal("checkMax");
    formatDecimal("lastResultValue");

	workPmListDInsPointDetailForm.elements['workPmListDInsPointDetailDTO.pmId'].value = workPmListDInsPointDetailForm.elements['maPmMstrCommonDTO.pmId'].value;
	
	if(ckCreate(currentPageId)) goInput();
    else goUpdate();
    
    setTitle("workPmListDInsPointDetailDTO.pmPointNo", "workPmListDInsPointDetailDTO.checkPoint");
    
    //For Save
    setForUpdate();
    
    // 시행여부 자동완성
    acSysDesc("workPmListDInsPointDetailDTO.isActive","workPmListDInsPointDetailDTO.isActiveId","IS_USE", true);
    
    // 수치/판정 구분
    acSysDesc("workPmListDInsPointDetailDTO.checkType","workPmListDInsPointDetailDTO.checkTypeId","CHECK_TYPE", true);
    
    // 부품코드 자동완성 
    partAc = new autoC({"workPmListDInsPointDetailDTO.partNo":"part_no"});
    partAc.setTable("TAPARTS");
    partAc.setKeyName("workPmListDInsPointDetailDTO.partNo");
    partAc.setAcResultMap({
        "workPmListDInsPointDetailDTO.partId":"part_id"
      , "workPmListDInsPointDetailDTO.partDesc":"description"
    });
    
    // 표준점검항목 자동완성 
    stdCheckPointAc = new autoC({"workPmListDInsPointDetailDTO.stwrkPointDesc":"check_point"});
    stdCheckPointAc.setTable("TASTDCHECKPOINT");
    stdCheckPointAc.setKeyName("workPmListDInsPointDetailDTO.stwrkPointId");
    stdCheckPointAc.setAcResultMap({
        "workPmListDInsPointDetailDTO.stwrkPointId":"std_check_point_id"
    });
    stdCheckPointAc.init();
    
 // 아침
    acSysDesc("workPmListDInsPointDetailDTO.zisMorning","workPmListDInsPointDetailDTO.zisMorningId","IS_USE", true);
    acSysDesc("workPmListDInsPointDetailDTO.zisDay","workPmListDInsPointDetailDTO.zisDayId","IS_USE", true);
    acSysDesc("workPmListDInsPointDetailDTO.zisNight","workPmListDInsPointDetailDTO.zisNightId","IS_USE", true);

    $("input[name='workPmListDInsPointDetailDTO.checkMin']").blur( function(){
        setDecimalPlaces("checkMin"); // 자릿수(Dp) 먼저 계산
        formatDecimal("checkMin");    // 계산된 Dp 기준으로 0 채우기
    });
    $("input[name='workPmListDInsPointDetailDTO.checkBasisVal']").blur( function(){
        setDecimalPlaces("checkBasisVal");
        formatDecimal("checkBasisVal");
    });
    $("input[name='workPmListDInsPointDetailDTO.checkMax']").blur( function(){
        setDecimalPlaces("checkMax");
        formatDecimal("checkMax");
    });
    $("input[name='workPmListDInsPointDetailDTO.lastResultValue']").blur( function(){
        setDecimalPlaces("lastResultValue");
        formatDecimal("lastResultValue");
    });
}

function setDecimalPlaces(_objectName)
{
    // 1. checkMin 요소와 값 가져오기
    var sourceElement = workPmListDInsPointDetailForm.elements['workPmListDInsPointDetailDTO.' + _objectName];
    var objValue = sourceElement.value.trim();

    // 2. 소수점 자릿수 계산 로직
    var match = objValue.match(/\.(.*)/);
    var decimalCount = match ? match[1].length : 0;

    // 3. _objectName+Dp 필드에 값 세팅
    var targetName = 'workPmListDInsPointDetailDTO.' + _objectName + 'Dp';
    if (workPmListDInsPointDetailForm.elements[targetName]) {
        workPmListDInsPointDetailForm.elements[targetName].value = decimalCount;
    }
}

function formatDecimal(_objectName)
{
    var form = workPmListDInsPointDetailForm;

    // 1. 값과 자릿수 가져오기
    var valElement = form.elements['workPmListDInsPointDetailDTO.' + _objectName];
    var dpElement = form.elements['workPmListDInsPointDetailDTO.' + _objectName + 'Dp'];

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
 * 입력
 */
function goInput()
{
	setEnableAll();
	
    sequenceNextVal('SQAPM_POINT_ID');

    // 시행여부 자동입력
    workPmListDInsPointDetailForm.elements['workPmListDInsPointDetailDTO.isActive'].value = "Y";
    valSysDir('workPmListDInsPointDetailDTO.isActive', 'workPmListDInsPointDetailDTO.isActive', 'IS_USE', true);
    
    // 수치/판정 자동입력
    workPmListDInsPointDetailForm.elements['workPmListDInsPointDetailDTO.checkTypeId'].value = "SEN";
//     workPmListDInsPointDetailForm.elements['workPmListDInsPointDetailDTO.checkType'].value = "SEN";
    valSysDir('workPmListDInsPointDetailDTO.checkTypeId', 'workPmListDInsPointDetailDTO.checkType', 'CHECK_TYPE', true);
}

function setSequenceVal(sequenceVal)
{
    //workPmListDInsPointDetailForm.elements['workPmListDInsPointDetailDTO.stepNum'].value = sequenceVal;
    workPmListDInsPointDetailForm.elements['workPmListDInsPointDetailDTO.pmPointId'].value = sequenceVal;
//    workPmListDInsPointDetailForm.elements['workPmListDInsPointDetailDTO.pmPointNo'].value = sequenceVal;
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
    
    var onedayZworkNumber = parseInt(document.forms['workPmListDInsPointDetailForm'].elements['maPmMstrCommonDTO.workNumber'].value);
    var zworkNumber = parseInt(document.forms['workPmListDInsPointDetailForm'].elements['workPmListDInsPointDetailDTO.zworkNumber'].value);
    if(onedayZworkNumber < zworkNumber )
   	{
	   	alertMessage1("<bean:message key='MESSAGE.MSG223'/>"); 
	   	return;
   	} else {
   	//strutsAction 셋팅.

   	    if(ckCreate(currentPageId)) {
   	    	//여기에 작업회차 입력값이 TAPMLIST.WORK_NUMBER의 값을 초과했는지 안했는지 확인하는 것이 들어가야 함
   	    	workPmListDInsPointDetailForm.strutsAction.value = "<%=WorkPmListDInsPointDetailAction.DETAIL_INPUT%>";
   	    }
   	    else {
   	    	//여기에 작업회차 입력값이 TAPMLIST.WORK_NUMBER의 값을 초과했는지 안했는지 확인하는 것이 들어가야 함
   	    	workPmListDInsPointDetailForm.strutsAction.value = "<%=WorkPmListDInsPointDetailAction.DETAIL_UPDATE%>";
   	    }
   	    var actionUrl = contextPath + "/workPmListDInsPointDetail.do";
   	    XMLHttpPost(actionUrl, FormQueryString(workPmListDInsPointDetailForm),'afterSave');
   	}
    
    getTopPage().afterSaveAll(currentPageId);
}

/**
 * 저장후 호출alertMessage1("<bean:message key='MESSAGE.MSG001'/>");
 */
function afterSave(ajaxXmlDoc) {
    //=====================================
    if (!checkHttpXml(ajaxXmlDoc))
        return;
    //=====================================
    if (parent.findGridRow) {
        parent.findGridRow(workPmListDInsPointDetailForm.elements['workPmListDInsPointDetailDTO.pmPointId'].value);
    }
    workPmListDInsPointDetailForm.elements['maPmMstrCommonDTO.pmPointId'].value = workPmListDInsPointDetailForm.elements['workPmListDInsPointDetailDTO.pmPointId'].value;
    getTopPage().afterSaveAll(currentPageId);
    
    setTitle("workPmListDInsPointDetailDTO.pmPointNo", "workPmListDInsPointDetailDTO.checkPoint");

}


//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

    <html:form action="/workPmListDInsPointDetail">
        <html:hidden property="strutsAction" />
        <html:hidden property="maPmMstrCommonDTO.pmPointId" />              <!-- Key -->
        <html:hidden property="workPmListDInsPointDetailDTO.pmPointId" />   <!-- Key -->

        <html:hidden property="maPmMstrCommonDTO.pmId" />             
        <html:hidden property="maPmMstrCommonDTO.workNumber"/>
        
        <html:hidden property="workPmListDInsPointDetailDTO.checkPointId" />    
        <html:hidden property="workPmListDInsPointDetailDTO.pmId" />    
        <html:hidden property="workPmListDInsPointDetailDTO.eqAsmbId" />    
        <html:hidden property="workPmListDInsPointDetailDTO.checkMethodId" />    
        <html:hidden property="workPmListDInsPointDetailDTO.checkTypeId" />    
        <html:hidden property="workPmListDInsPointDetailDTO.stwrkPointId" />

        <html:hidden property="workPmListDInsPointDetailDTO.checkMinDp" />
        <html:hidden property="workPmListDInsPointDetailDTO.checkBasisValDp" />
        <html:hidden property="workPmListDInsPointDetailDTO.checkMaxDp" />
        <html:hidden property="workPmListDInsPointDetailDTO.lastResultValueDp" />

        <div class="article_box">
            <div class="form_box">
                <!-- 점검순서 -->
                <div class="field">
                    <label><bean:message key="LABEL.pmStepNum"/></label>
                    <div class="input_box">
                        <html:text property="workPmListDInsPointDetailDTO.stepNum" tabindex="10" styleClass="num"/>
                    </div>
                </div>
                <!-- 점검항목 -->
                <div class="field">
                    <label class="check"><bean:message key="LABEL.checkPoint"/></label>
                    <div class="input_box">
                        <html:text property="workPmListDInsPointDetailDTO.checkPoint" tabindex="20"/>
                    </div>
                </div>
                <!-- 점검부위 -->
                <div class="field">
                    <label><bean:message key="LABEL.pmAsmb"/></label>
                    <div class="input_box">
                        <html:text property="workPmListDInsPointDetailDTO.eqAsmbDesc" tabindex="30"/>
                    </div>
                </div>
                <!-- 적정기준 -->
                <div class="field">
                    <label><bean:message key="LABEL.fitBasis"/></label>
                    <div class="input_box">
                        <html:text property="workPmListDInsPointDetailDTO.fitBasis" tabindex="40"/>
                    </div>
                </div>
                <!-- 점검방법 -->
                <div class="field">
                    <label><bean:message key="LABEL.checkMethod"/></label>
                    <div class="input_box">
                        <html:text property="workPmListDInsPointDetailDTO.checkMethod" tabindex="50"/>
                    </div>
                </div>
                <!-- 수치/판정 구분 -->
                <div class="field">
                    <label class="check"><bean:message key="LABEL.checkType"/></label>
                    <div class="input_box">
                        <html:text property="workPmListDInsPointDetailDTO.checkType" tabindex="60"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
                <!-- 시행여부 -->
                <div class="field">
                    <label class="check"><bean:message key="LABEL.isActive"/></label>
                    <div class="input_box">
                        <html:text property="workPmListDInsPointDetailDTO.isActive" tabindex="70"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
                <!-- 하한값 -->
                <div class="field">
                    <label><bean:message key="LABEL.checkMin"/></label>
                    <div class="input_box">
                        <html:text property="workPmListDInsPointDetailDTO.checkMin" tabindex="80" styleClass="ty_num"/>
                    </div>
                </div>
                <!-- 표준점검항목 -->
                <div class="field">
                    <label><bean:message key="MENU.StdPmCheckList"/></label>
                    <div class="input_box">
                        <html:text property="workPmListDInsPointDetailDTO.stwrkPointDesc" tabindex="90"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
                <!-- 기준값 -->
                <div class="field">
                    <label><bean:message key="LABEL.checkBasisVal"/></label>
                    <div class="input_box">
                        <html:text property="workPmListDInsPointDetailDTO.checkBasisVal" tabindex="100" styleClass="ty_num"/>
                    </div>
                </div>
                <!-- 단위 -->
                <div class="field">
                    <label><bean:message key="LABEL.uom"/></label>
                    <div class="input_box">
                        <html:text property="workPmListDInsPointDetailDTO.uom" tabindex="110"/>
                    </div>
                </div>                
                <!-- 상한값 -->
                <div class="field">
                    <label><bean:message key="LABEL.checkMax"/></label>
                    <div class="input_box">
                        <html:text property="workPmListDInsPointDetailDTO.checkMax" tabindex="120" styleClass="ty_num"/>
                    </div>
                </div>
                
				<!-- 작업회차 -->
				<div class="field">
					<label><bean:message key="LABEL.Z180.1007"/></label>
					<div class="input_box">
						<html:text property="workPmListDInsPointDetailDTO.zworkNumber" tabindex="125" styleClass="num"/>
					</div>
				</div>
				<!-- 조간작업여부 -->
                <div class="field">
                    <label><bean:message key="LABEL.Z180.1022"/></label>
                    <div class="input_box">
                        <html:text property="workPmListDInsPointDetailDTO.zisMorning" tabindex="70"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
                <!-- 주간작업여부 -->
                <div class="field">
                    <label><bean:message key="LABEL.Z180.1023"/></label>
                    <div class="input_box">
                        <html:text property="workPmListDInsPointDetailDTO.zisDay" tabindex="70"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
                <!-- 야간작업여부 -->
                <div class="field">
                    <label><bean:message key="LABEL.Z180.1024"/></label>
                    <div class="input_box">
                        <html:text property="workPmListDInsPointDetailDTO.zisNight" tabindex="70"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
				
                <!-- 비고 -->
                <div class="field_long">
                    <label><bean:message key="LABEL.remark"/></label>
                    <div class="input_box">
                        <html:textarea property="workPmListDInsPointDetailDTO.remark" styleClass="ta50" tabindex="130" />
                    </div>
                </div>
            </div>
            <!-- End of Form_box -->
        </div>
        <!-- End of Article_box -->
    </html:form>
</body>
</html:html>
