<%--===========================================================================
검사항목
author  jung7126
version $Id: workPmListFInfoPointDetail.jsp,v 1.0 2015/12/04 07:26:18 jung7126 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.work.pm.list.action.MaPmMstrPointDetailAction"%>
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
	formatDecimal("checkMin");
	formatDecimal("checkBasisVal");
	formatDecimal("checkMax");

 	if(ckCreate(currentPageId)) goInput();
	else goUpdate();

	setTitle("maPmMstrPointDetailDTO.pmPointNo","maPmMstrPointDetailDTO.checkPoint");

	setForUpdate();

	setFunction();
}

function setFunction()
{
	//수치판정구분  AC
	acSysDesc("maPmMstrPointDetailDTO.checkTypeDesc","maPmMstrPointDetailDTO.checkType","CHECK_TYPE",true);
	//사용여부  AC
	acSysDesc("maPmMstrPointDetailDTO.isActive","maPmMstrPointDetailDTO.isActive","IS_USE",true);
	//수정사유  AC
	acSysDesc("maPmMstrPointDetailDTO.modReasonDesc","maPmMstrPointDetailDTO.modReason","MOD_REASON",true);
	//출력여부
	acSysDesc("maPmMstrPointDetailDTO.isPrint","maPmMstrPointDetailDTO.isPrint","IS_USE",true);

	acSysDesc("workPmListFinfoDetailDTO.minArithTypeDesc","workPmListFinfoDetailDTO.minArithType","ARITH_TYPE",true);
	acSysDesc("workPmListFinfoDetailDTO.maxArithTypeDesc","workPmListFinfoDetailDTO.maxArithType","ARITH_TYPE",true);
	acSysDesc("workPmListFinfoDetailDTO.finsTypeDesc","workPmListFinfoDetailDTO.finsType","FINS_TYPE",true);
	acSysDesc("workPmListFinfoDetailDTO.isFuncins","workPmListFinfoDetailDTO.isFuncins","IS_USE",true);
    acSysDesc("workPmListFinfoDetailDTO.periodTypeDesc","workPmListFinfoDetailDTO.periodType","PERIOD_TYPE",true);
    acSysDesc("workPmListFinfoDetailDTO.isForce","workPmListFinfoDetailDTO.isForce","IS_USE",true);
    acSysDesc("workPmListFinfoDetailDTO.checkTypeDesc","workPmListFinfoDetailDTO.checkType","CHECK_TYPE",true);
    acSysDesc("workPmListFinfoDetailDTO.isStopeq","workPmListFinfoDetailDTO.isStopeq","IS_USE",true);
    acSysDesc("workPmListFinfoDetailDTO.scheduleTypeDesc","workPmListFinfoDetailDTO.scheduleType","SCHEDULE_TYPE",true);

    $("input[name='workPmListFinfoDetailDTO.minArith']").blur(function(){
    	validArith();
    });

    $("input[name='workPmListFinfoDetailDTO.maxArith']").blur(function(){
    	validArith();
    });

    $("input[name='workPmListFinfoDetailDTO.minArithTypeDesc']").blur(function(){
    	validArith();
    });

    $("input[name='workPmListFinfoDetailDTO.maxArithTypeDesc']").blur(function(){
    	validArith();
    });

    $("input[name='maPmMstrPointDetailDTO.checkBasisVal']").blur(function(){
    	validArith();
		setDecimalPlaces("checkBasisVal"); // 자릿수(Dp) 먼저 계산
		formatDecimal("checkBasisVal");    // 계산된 Dp 기준으로 0 채우기
    });

    $("input[name='maPmMstrPointDetailDTO.firstStdValue']").blur(function(){
        validArith();
    });

	$("input[name='maPmMstrPointDetailDTO.checkMin']").blur( function(){
		setDecimalPlaces("checkMin"); // 자릿수(Dp) 먼저 계산
		formatDecimal("checkMin");    // 계산된 Dp 기준으로 0 채우기
	});
	$("input[name='maPmMstrPointDetailDTO.checkMax']").blur( function(){
		setDecimalPlaces("checkMax");
		formatDecimal("checkMax");
	});

	// 개정중인 경우에 readOnly
	/* -- 기술성능기록부 데이터 안정화 이후에 기술 적용.
	if("W" != maPmMstrPointDetailForm.elements['maPmMstrCommonDTO.revisionStatus'].value) {
		setReadOnly("maPmMstrPointDetailDTO.firstFitBasis");
		setReadOnly("maPmMstrPointDetailDTO.checkMin");
		setReadOnly("maPmMstrPointDetailDTO.checkMax");
	}
	 */
}

function setDecimalPlaces(_objectName)
{
	// 1. checkMin 요소와 값 가져오기
	var sourceElement = maPmMstrPointDetailForm.elements['maPmMstrPointDetailDTO.' + _objectName];
	var objValue = sourceElement.value.trim();

	// 2. 소수점 자릿수 계산 로직
	var match = objValue.match(/\.(.*)/);
	var decimalCount = match ? match[1].length : 0;

	// 3. _objectName+Dp 필드에 값 세팅
	var targetName = 'maPmMstrPointDetailDTO.' + _objectName + 'Dp';
	if (maPmMstrPointDetailForm.elements[targetName]) {
		maPmMstrPointDetailForm.elements[targetName].value = decimalCount;
	}
}

function formatDecimal(_objectName)
{
	var form = maPmMstrPointDetailForm;

	// 1. 값과 자릿수 가져오기
	var valElement = form.elements['maPmMstrPointDetailDTO.' + _objectName];
	var dpElement = form.elements['maPmMstrPointDetailDTO.' + _objectName + 'Dp'];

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


function afterAutoCmpt(code)
{
	if(code == "workPmListFinfoDetailDTO.minArithTypeDesc"
		|| code == "workPmListFinfoDetailDTO.maxArithTypeDesc")
	{
		validArith();
	}
}

function validArith()
{
	var firstStdValue = maPmMstrPointDetailForm.elements['maPmMstrPointDetailDTO.firstStdValue'].value;
	var checkBasisVal = maPmMstrPointDetailForm.elements['maPmMstrPointDetailDTO.checkBasisVal'].value;

 	var minAirthType = maPmMstrPointDetailForm.elements['workPmListFinfoDetailDTO.minArithType'].value;
 	var minAirth = maPmMstrPointDetailForm.elements['workPmListFinfoDetailDTO.minArith'].value;

	var maxAirthType = maPmMstrPointDetailForm.elements['workPmListFinfoDetailDTO.maxArithType'].value;
 	var maxAirth = maPmMstrPointDetailForm.elements['workPmListFinfoDetailDTO.maxArith'].value;

	// 계산값 존재 여부
	var hasCalcValue = (minAirth !== "" || maxAirth !== "");
	// 계산식 존재 여부
	var hasCalcType  = (minAirthType !== "" || maxAirthType !== "");

	/* =========================
 	* 계산값이 없는 경우
	 * ========================= */
	if(minAirth == "") {maPmMstrPointDetailForm.elements['workPmListFinfoDetailDTO.minArithVal'].value = ""};
	if(maxAirth == "") {maPmMstrPointDetailForm.elements['workPmListFinfoDetailDTO.maxArithVal'].value = ""};


	/* =========================
 	* 계산값이 있는 경우
 	* ========================= */
	if (hasCalcValue) {
		// 최초표준값 필수
		if (!firstStdValue) {
			alertMessage1('<bean:message key="MESSAGE.MSG056"/>');
			maPmMstrPointDetailForm.elements['maPmMstrPointDetailDTO.firstStdValue'].focus();
			closeModal();
			return true;
		}

		// 하한 계산값만 있고 계산식 없음
		if("" != minAirth && "" == minAirthType) {
			alertMessage1('<bean:message key="MESSAGE.MSG057"/>')
			maPmMstrPointDetailForm.elements['workPmListFinfoDetailDTO.minArithTypeDesc'].focus();
			closeModal();
			return true;
		}

		// 상한 계산값만 있고 계산식 없음
		if("" != maxAirth && "" == maxAirthType) {
			alertMessage1('<bean:message key="MESSAGE.MSG058"/>');
			maPmMstrPointDetailForm.elements['workPmListFinfoDetailDTO.maxArithTypeDesc'].focus();
			closeModal();
			return true;
		}

		var url = contextPath + "/workPmListFInfoPointDetail.do";
		var param = "&strutsAction=" + '<%=MaPmMstrPointDetailAction.PM_MSTR_FINFO_POINT_DETAIL_VALID_ARITH%>'
				+  "&" + FormQueryString(maPmMstrPointDetailForm);

		XMLHttpPostVal(url, param, 'afterValidArith');
	}
}

function afterValidArith(ajaxXmlDoc)
{
	var checkMin = parseXmlDoc(ajaxXmlDoc, 'ID');
	var checkMax = parseXmlDoc(ajaxXmlDoc, 'DESC');

	maPmMstrPointDetailForm.elements['workPmListFinfoDetailDTO.minArithVal'].value = setNumberFormat(checkMin);
	maPmMstrPointDetailForm.elements['workPmListFinfoDetailDTO.maxArithVal'].value = setNumberFormat(checkMax);
}

//상세 설비번호 가져오기
function getParentEqId(){
	maPmMstrPointDetailForm.elements['maPmMstrPointDetailDTO.equipId'].value = parent.getEquipId();
}

function goInput(){
 	// 시퀀스를 조회한다.
 	sequenceNextVal('SQAPM_POINT_ID');
	setInitVal('maPmMstrPointDetailDTO.isActive', 'Y');
	setInitVal('maPmMstrPointDetailDTO.checkType', 'SEN');
	setInitVal('maPmMstrPointDetailDTO.checkTypeDesc', getSysCodeDesc('CHECK_TYPE', 'SEN'));
	setInitVal('workPmListFinfoDetailDTO.scheduleType', 'T');
	setInitVal('workPmListFinfoDetailDTO.scheduleTypeDesc', getSysCodeDesc('SCHEDULE_TYPE', 'T'));

}

function goUpdate()
{
	validArith();
}

function setSequenceVal(sequenceVal)
{
 	maPmMstrPointDetailForm.elements['maPmMstrPointDetailDTO.pmPointId'].value = sequenceVal;
 	maPmMstrPointDetailForm.elements['maPmMstrPointDetailDTO.pmPointNo'].value = "M"+sequenceVal;
}

function goSave()
{
	if(checkValidation()) return;
	
	if(ckCreate(currentPageId)) maPmMstrPointDetailForm.strutsAction.value = '<%=MaPmMstrPointDetailAction.PM_MSTR_FINFO_POINT_DETAIL_INPUT%>';
	else maPmMstrPointDetailForm.strutsAction.value = '<%= MaPmMstrPointDetailAction.PM_MSTR_FINFO_POINT_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/workPmListFInfoPointDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maPmMstrPointDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(maPmMstrPointDetailForm.elements['maPmMstrPointDetailDTO.pmPointId'].value);
	
    getTopPage().afterSaveAll(currentPageId);
}

function valPointAsmb(){
	getParentEqId();
	valEqAsmb('maPmMstrPointDetailDTO.eqAsmbId','maPmMstrPointDetailDTO.eqAsmbDesc', true, M$('maPmMstrPointDetailDTO.equipId').value);
	
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/workPmListFInfoPointDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maPmMstrCommonDTO.pmId"/>
	<html:hidden property="maPmMstrCommonDTO.pmPointId"/>
	<html:hidden property="maPmMstrCommonDTO.equipId"/>
	<html:hidden property="maPmMstrCommonDTO.revisionStatus"/>
	<html:hidden property="maPmMstrPointDetailDTO.pmPointId"/>
	<html:hidden property="maPmMstrPointDetailDTO.eqAsmbId"/>
	<html:hidden property="maPmMstrPointDetailDTO.checkType"/>
	<html:hidden property="maPmMstrPointDetailDTO.equipId"/>
	<html:hidden property="maPmMstrPointDetailDTO.modReason"/>
	
	<html:hidden property="workPmListFinfoDetailDTO.periodType"/>
	<html:hidden property="workPmListFinfoDetailDTO.scheduleType"/>
	<html:hidden property="workPmListFinfoDetailDTO.minArithType"/>
	<html:hidden property="workPmListFinfoDetailDTO.maxArithType"/>
	<html:hidden property="workPmListFinfoDetailDTO.finsType"/>

	<html:hidden property="maPmMstrPointDetailDTO.checkMinDp"/>
	<html:hidden property="maPmMstrPointDetailDTO.checkBasisValDp"/>
	<html:hidden property="maPmMstrPointDetailDTO.checkMaxDp"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 점검그룹번호 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.pmGroupNo"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.pmGroupNo" tabindex="110" styleClass="num"/>
				</div>
			</div>
			<!-- 점검번호 -->
			<div class="field">
				<label><bean:message key="LABEL.Z180.1009"/></label>
				<div class="input_read">
					<html:text property="maPmMstrPointDetailDTO.pmPointNo" tabindex="120" readonly="true" />
				</div>
			</div>
			<!-- 점검순서 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.pmStepNum"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.stepNum" tabindex="130" styleClass="num"/>
				</div>
			</div>
			<!-- 점검코드 -->
			<div class="field">
				<label><bean:message key="LABEL.pmAsmb"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.eqAsmbDesc" tabindex="140" />
				</div>
			</div>
			<!-- 점검항목 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.checkPoint"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.checkPoint" tabindex="150"/>
				</div>
			</div>
			<!-- 수치/판정 구분 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.checkType"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.checkTypeDesc" tabindex="160" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 최조 표준치-->
			<div class="field">
				<label><bean:message key="LABEL.Z180.1037"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.firstFitBasis" tabindex="170"/>
				</div>
			</div>
			<!-- 표준치(적정기준)-->
			<div class="field">
				<label><bean:message key="LABEL.checkBasisVal"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.fitBasis" tabindex="180"/>
				</div>
			</div>
			<!-- 최초 표준값 -->
			<div class="field">
				<label><bean:message key="LABEL.firstStdValue"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.firstStdValue" tabindex="190" styleClass="ty_num"/>
				</div>
			</div>
			<!-- 표준값(이전값) -->
			<div class="field">
				<label><bean:message key="LABEL.preVal"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.modVal" tabindex="200" styleClass="ty_num"/>
				</div>
			</div>
			<!-- 측정치 -->
			<div class="field">
				<label><bean:message key="LABEL.initBasisVal"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.initBasisVal" tabindex="210"/>
				</div>
			</div>
			<!-- 표준값(수정값 최종) -->
			<div class="field">
				<label><bean:message key="LABEL.modVal"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.checkBasisVal" tabindex="220" styleClass="ty_num"/>
				</div>
			</div>
			<!-- 하한값(최초) -->
			<div class="field">
				<label><bean:message key="LABEL.Z180.1035"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.checkMin" tabindex="230" styleClass="ty_num"/>
				</div>
			</div>
			<!-- 하한값(최종) -->
			<div class="field">
				<label><bean:message key="LABEL.Z180.1033"/></label>
				<div class="input_read">
					<html:text property="workPmListFinfoDetailDTO.minArithVal" tabindex="240" styleClass="ty_num" readonly="true" />
				</div>
			</div>
			<!-- 하한계산식 -->
			<div class="field">
				<label><bean:message key="LABEL.minArithType"/></label>
				<div class="datetime_wrap">
					<div class="input_box">
						<html:text property="workPmListFinfoDetailDTO.minArithTypeDesc" tabindex="250" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
					<div class="input_box">
						<html:text property="workPmListFinfoDetailDTO.minArith" tabindex="255" styleClass="ty_num"/>
					</div>
				</div>
			</div>
			<!-- 상한값(최초) -->
			<div class="field">
				<label><bean:message key="LABEL.Z180.1036"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.checkMax" tabindex="260" styleClass="ty_num"/>
				</div>
			</div>
			<!-- 상한값(최종) -->
			<div class="field">
				<label><bean:message key="LABEL.Z180.1034"/></label>
				<div class="input_read">
					<html:text property="workPmListFinfoDetailDTO.maxArithVal" tabindex="270" styleClass="ty_num" readonly="true" />
				</div>
			</div>
            <!-- 상한계산식 -->
            <div class="field">
                <label><bean:message key="LABEL.maxArithType"/></label>
                <div class="datetime_wrap">
                	<div class="input_box">
                        <html:text property="workPmListFinfoDetailDTO.maxArithTypeDesc" tabindex="280" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                    <div class="input_box">
                        <html:text property="workPmListFinfoDetailDTO.maxArith" tabindex="285" styleClass="ty_num"/>
                    </div>
                </div>
            </div>
			<!-- 단위 -->
			<div class="field">
				<label><bean:message key="LABEL.uom"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.uom" tabindex="290"/>
				</div>
			</div>
			<!-- 수정일자 -->
			<div class="field">
				<label><bean:message key="LABEL.modDate"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.modDate" tabindex="300" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 운영중지항목 -->
			<div class="field">
				<label><bean:message key="LABEL.isStopEq"/></label>
				<div class="input_box">
					<html:text property="workPmListFinfoDetailDTO.isStopeq" tabindex="310"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 수정사유 -->
			<div class="field">
				<label><bean:message key="LABEL.modReason"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.modReasonDesc" tabindex="320"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 주기 -->
			<div class="field">
                <label><bean:message key="LABEL.cycleDesc"/></label>
                <div class="datetime_wrap">
                    <div class="input_box">
                        <html:text property="workPmListFinfoDetailDTO.cycle" tabindex="330" styleClass="num"/>
                    </div>
                    <div class="input_box">
                        <html:text property="workPmListFinfoDetailDTO.periodTypeDesc" tabindex="335" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
            </div>
			<!-- 비행/무선국 검사 항목속성 -->
			<div class="field">
				<label><bean:message key="LABEL.finsTypeDesc"/></label>
				<div class="input_box">
					<html:text property="workPmListFinfoDetailDTO.finsTypeDesc" tabindex="340"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 성능확인점검항목 -->
			<div class="field">
				<label><bean:message key="LABEL.isFuncins"/></label>
				<div class="input_box">
					<html:text property="workPmListFinfoDetailDTO.isFuncins" tabindex="350"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- TBM/CBM/UBM 구분-->
			<div class="field">
				<label><bean:message key="LABEL.scheduleTypeDesc"/></label>
				<div class="input_box">
					<html:text property="workPmListFinfoDetailDTO.scheduleTypeDesc" tabindex="360" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 출력여부 -->
			<div class="field">
				<label><bean:message key="LABEL.isPrint"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.isPrint" tabindex="370"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>

			<!-- hidden -->
			<!-- 사용여부 -->
			<div class="field">
				<label><bean:message key="LABEL.isActive"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.isActive" tabindex="380"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maPmMstrPointDetailDTO.remark" styleClass="ta50" tabindex="390"/>
				</div>
			</div>
			<!-- 사용량 -->
			<div class="field">
				<label><bean:message key="LABEL.usage"/></label>
				<div class="input_box">
					<html:text property="workPmListFinfoDetailDTO.usage" tabindex="150" styleClass="num"/>
				</div>
			</div>
			<!-- 필수검사항목 -->
			<div class="field">
				<label><bean:message key="LABEL.isForcePm"/></label>
				<div class="input_box">
					<html:text property="workPmListFinfoDetailDTO.isForce" tabindex="160"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 점검방법 --> <!-- text항목의 무의미한 컬럼으로, maPmMstrPointDetailDTO.checkTypeDesc 수치/판정 구분 항목만 사용하기로함.-->
			<div class="field">
				<label><bean:message key="LABEL.checkMethod"/></label>
				<div class="input_box">
					<html:text property="maPmMstrPointDetailDTO.checkMethod" tabindex="60"/>
				</div>
			</div>

		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>