<%--===========================================================================
표준항목 - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="dream.work.pm.std.action.MaStdPointDetailAction"%>
<html>
<head>
<title>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript"> // 저장 시 수행되는 action
<!--//

var checkTypeAc;
var isActiveAc;
var asmbDescAc;
function loadPage() 
{
    if(ckCreate(currentPageId)) goInput();
    else 
    {
    	goUpdate();
    }
    
    setTitle("maStdPointDetailDTO.stepNum", "maStdPointDetailDTO.checkPoint");
    
    setForUpdate();

    

// 	asmbDescAc = new autoC({"maStdPointDetailDTO.eqAsmbDesc":"description"});
// 	asmbDescAc.setAcConditionMap({
//  	   "equip_id":""
//  	   });
// 	asmbDescAc.setTable("TAEQASMB");
// 	asmbDescAc.setAcResultMap({
//         "maStdPointDetailDTO.eqAsmbId":"eqasmb_id"
//     });
// 	asmbDescAc.setKeyName("maStdPointDetailDTO.eqAsmbId");
// 	asmbDescAc.init();
    
    checkScheduleType($("input[name='maStdPointDetailDTO.scheduleType']").val());
    //수치/판정 AC
    acSysDesc("maStdPointDetailDTO.checkTypeDesc","maStdPointDetailDTO.checkType","CHECK_TYPE",true);
    //사용여부
    acSysDesc("maStdPointDetailDTO.isActive","maStdPointDetailDTO.isActive","IS_USE",true);
    
    acSysDesc("maStdPointDetailDTO.isForce","maStdPointDetailDTO.isForce","IS_USE",true);
    
    acSysDesc("maStdPointDetailDTO.isStopEq","maStdPointDetailDTO.isStopEq","IS_USE",true);
    
    acSysDesc("maStdPointDetailDTO.isFins","maStdPointDetailDTO.isFins","IS_USE",true);
    acSysDesc("maStdPointDetailDTO.isFinsRslt","maStdPointDetailDTO.isFinsRslt","IS_USE",true);
    acSysDesc("maStdPointDetailDTO.isFinsMain","maStdPointDetailDTO.isFinsMain","IS_USE",true);
    
    acSysDesc("maStdPointDetailDTO.isFuncins","maStdPointDetailDTO.isFuncins","IS_USE",true);
    
    acSysDesc("maStdPointDetailDTO.periodTypeDesc","maStdPointDetailDTO.periodType","PERIOD_TYPE",true);
    
  //사용량/시간 AC
    acSysDesc("maStdPointDetailDTO.scheduleTypeDesc","maStdPointDetailDTO.scheduleType","SCHEDULE_TYPE",true);
    
    acSysDesc("maStdPointDetailDTO.isFinsAply","maStdPointDetailDTO.isFinsAply","IS_USE",true);
    acSysDesc("maStdPointDetailDTO.minArithTypeDesc","maStdPointDetailDTO.minArithType","ARITH_TYPE",true);
    acSysDesc("maStdPointDetailDTO.maxArithTypeDesc","maStdPointDetailDTO.maxArithType","ARITH_TYPE",true);
    acSysDesc("maStdPointDetailDTO.finsTypeDesc","maStdPointDetailDTO.finsType","FINS_TYPE",true);
    
    $("input[name='maStdPointDetailDTO.minArith']").blur(function(){
    	validArith();
    });
    
    $("input[name='maStdPointDetailDTO.maxArith']").blur(function(){
    	validArith();
    });
    
    $("input[name='maStdPointDetailDTO.minArithType']").blur(function(){
    	validArith();
    });
    
    $("input[name='maStdPointDetailDTO.maxArithType']").blur(function(){
    	validArith();
    });
    
    $("input[name='maStdPointDetailDTO.checkBasisVal']").blur(function(){
    	validArith();
    });
}

function afterAutoCmpt(code)
{
	if(code == "maStdPointDetailDTO.minArithTypeDesc")
	{
		validArith();
	}
	
	if(code == "maStdPointDetailDTO.maxArithTypeDesc")
	{
		validArith();
	}
}

function validArith()
{
	var checkBasisVal = maStdPointDetailForm.elements['maStdPointDetailDTO.checkBasisVal'].value;
 	var minAirthType = maStdPointDetailForm.elements['maStdPointDetailDTO.minArithType'].value;
 	var minAirth = maStdPointDetailForm.elements['maStdPointDetailDTO.minArith'].value;
 	var maxAirthType = maStdPointDetailForm.elements['maStdPointDetailDTO.maxArithType'].value;
 	var maxAirth = maStdPointDetailForm.elements['maStdPointDetailDTO.maxArith'].value;

 	// 표준치가 있는경우 상한, 하한 계산식 
 	if("" != checkBasisVal)
 	{
 		//상한, 하한 계산값이 모두 없으면 계산하지 않는다.
	 	if("" == minAirth && "" == maxAirth) return true;

 		// 하한계산값이 있으면서 계산식이 없으면 계산하지 않는다
	 	if("" != minAirth && "" == minAirthType) 
	 	{
// 			alertMessage1("하한 계산값이 있는 경우 하한계산 수식타입은 필수 입력입니다.");
		 	alertMessage1('<bean:message key="MESSAGE.MSG057"/>')
		 	maStdPointDetailForm.elements['maStdPointDetailDTO.minArithType'].focus();
		 	closeModal();
	 		return true;
	 	}
 		
	 	// 상한계산값이 있으면서 계산식이 없으면 계산하지 않는다
	 	if("" != maxAirth && "" == maxAirthType) 
	 	{
// 			alertMessage1("상한 계산값이 있는 경우 상한계산 수식타입은 필수 입력입니다.");
		 	alertMessage1('<bean:message key="MESSAGE.MSG058"/>');
		 	maStdPointDetailForm.elements['maStdPointDetailDTO.maxArithType'].focus();
		 	closeModal();
	 		return true;
	 	}
 	}
	
	// 상한,하한 계산값이 있는경우 표준치 필수입력 체크
 	if("" != minAirth  || "" != maxAirth)
 	{
	 	if("" == checkBasisVal || null == checkBasisVal) 
	 	{
// 		 	alertMessage1("상한,하한 계산값이 있는 경우 표준치는 필수 입력입니다.");
		 	alertMessage1('<bean:message key="MESSAGE.MSG056"/>');
		 	maStdPointDetailForm.elements['maStdPointDetailDTO.checkBasisVal'].focus();
		 	closeModal();
		 	return true;
	 	}
 	}
 
 	// 하한 계산값이 있는경우 수식타입 필수입력 체크
 	if("" != minAirth)
 	{
		if("" == minAirthType || null == minAirthType)
	 	{
// 			alertMessage1("하한 계산값이 있는 경우 하한계산 수식타입은 필수 입력입니다.");
		 	alertMessage1('<bean:message key="MESSAGE.MSG057"/>');
		 	maStdPointDetailForm.elements['maStdPointDetailDTO.minArithType'].focus();
		 	closeModal();
		 	return true;
	 	}
 	}
 
 	// 상한 계산값이 있는경우 수식타입 필수입력 체크
 	if("" != maxAirth)
 	{
		if("" == maxAirthType || null == maxAirthType)
	 	{
// 			alertMessage1("상한 계산값이 있는 경우 상한계산 수식타입은 필수 입력입니다.");
		 	alertMessage1('<bean:message key="MESSAGE.MSG058"/>');
		 	maStdPointDetailForm.elements['maStdPointDetailDTO.maxArithType'].focus();
		 	closeModal();
		 	return true;
	 	}
 	}
	 	
	var url = contextPath + "/maStdPointDetail.do";
	var param = "&strutsAction=" + '<%=MaStdPointDetailAction.STD_VALID_ARITH%>' 
	+  "&" + FormQueryString(maStdPointDetailForm);
	
	XMLHttpPostVal(url, param, 'afterValidArith');
}

function afterValidArith(ajaxXmlDoc)
{
	var checkMin = parseXmlDoc(ajaxXmlDoc, 'ID');
	var checkMax = parseXmlDoc(ajaxXmlDoc, 'DESC');
	
	maStdPointDetailForm.elements['maStdPointDetailDTO.checkMin'].value = setNumberFormat(checkMin);
	maStdPointDetailForm.elements['maStdPointDetailDTO.checkMax'].value = setNumberFormat(checkMax);
}


function checkScheduleType(scheduleType)
{
	var cycleObj 		=  $("input[name='maStdPointDetailDTO.cycle']");
	var periodTypeObj	= $("input[name='maStdPointDetailDTO.periodTypeDesc']");
	var usageObj 		= $("input[name='maStdPointDetailDTO.usage']");
	var schedultType	= $("input[name='maStdPointDetailDTO.scheduleType']");
	
	//사용량(U)일 경우 주기, 주기구분항목 Disable
	if("U" == scheduleType)
	{
		//setDisable(cycleObj);
		//setDisable(periodTypeObj);
		//setEnable(usageObj);
	}
	else if("T" == scheduleType)
	{
		setEnable(cycleObj);
		setEnable(periodTypeObj);
		//setDisable(usageObj);
	}
	
	schedultType.bind("change",function(e){
		checkScheduleType($(this).val());	
	});
}
/**
 * 입력
 */
function goInput()
{
    sequenceNextVal('SQASTWRK_POINT_ID',"WRK");
    
    sequenceNextVal('SQASTD_CHECK_POINT_ID',"CHECK");
    
  	//수치판정 구분  SEN - 판정
	maStdPointDetailForm.elements['maStdPointDetailDTO.checkTypeDesc'].value = "SEN";
	valSysDir('maStdPointDetailDTO.checkType', 'maStdPointDetailDTO.checkTypeDesc', 'CHECK_TYPE', true);
	
	// TBM/CBM 구분 - T:시간, U:사용량
	maStdPointDetailForm.elements['maStdPointDetailDTO.scheduleType'].value = 'T';
	valSysDirCode('maStdPointDetailDTO.scheduleType', 'maStdPointDetailDTO.scheduleTypeDesc', 'SCHEDULE_TYPE','', true);
	
    maStdPointDetailForm.elements['maStdPointDetailDTO.isActive'].value = "Y";
}

/**
 * 수정
 */
function goUpdate()
{
}

function setSequenceVal(sequenceVal,param)
{
	if(param =="SQASTWRK_POINT_ID")
	{
		maStdPointDetailForm.elements['maStdPointDetailDTO.stWrkPointId'].value = sequenceVal;
		maStdPointDetailForm.elements['maStdPointDetailDTO.stdCheckPointNo'].value = sequenceVal;
	}
	else if(param =="SQASTD_CHECK_POINT_ID")
	{
		maStdPointDetailForm.elements['maStdPointDetailDTO.stdCheckPointId'].value = sequenceVal;
	}
}

function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	
	var form = document.maStdPointDetailForm;
	goCommonTabPage(form, '' , pageId);
    
}
/**
 * 저장
 */ 
function goSave()
{
// 	minMaxValueCalc();
    //================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;
    
    //strutsAction 셋팅.
    if(ckCreate(currentPageId)) maStdPointDetailForm.strutsAction.value = "<%=MaStdPointDetailAction.STD_DETAIL_INPUT%>";
    else maStdPointDetailForm.strutsAction.value = '<%=MaStdPointDetailAction.STD_DETAIL_UPDATE%>'; 
    
    var actionUrl = contextPath + "/maStdPointDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(maStdPointDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     if (parent.findGridRow)	parent.findGridRow(maStdPointDetailForm.elements['maStdPointDetailDTO.stWrkPointId'].value);
     setTitle("maStdPointDetailDTO.stepNum","maStdPointDetailDTO.checkPoint");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
 }

function minMaxValueCalc()
{
	 var checkBasisVal = intToData(maStdPointDetailForm.elements['maStdPointDetailDTO.checkBasisVal'].value) * 1;
	 var minAirthType = maStdPointDetailForm.elements['maStdPointDetailDTO.minArithType'].value;
	 var minAirth = intToData(maStdPointDetailForm.elements['maStdPointDetailDTO.minArith'].value) * 1;
	 var maxAirthType = maStdPointDetailForm.elements['maStdPointDetailDTO.maxArithType'].value;
	 var maxAirth = intToData(maStdPointDetailForm.elements['maStdPointDetailDTO.maxArith'].value) * 1;
	 var result;
	 
	 // 상한,하한 계산값이 있는경우 표준치 필수입력 체크
	 if("" != minAirth  || "" != maxAirth)
	 {
		 if("" == checkBasisVal || null == checkBasisVal) 
		 {
// 			 alertMessage1("상한,하한 계산값이 있는 경우 표준치는 필수 입력입니다.");
			 alertMessage1('<bean:message key="MESSAGE.MSG056"/>');
			 maPmMstrPointDetailForm.elements['maPmMstrPointDetailDTO.checkBasisVal'].focus();
			 closeModal();
			 return true;
		 }
	 }
	 
	 // 하한 계산값이 있는경우 수식타입 필수입력 체크
	 if("" != minAirth)
	 {
		 if("" == minAirthType || null == minAirthType)
		 {
// 			 alertMessage1("하한 계산값이 있는 경우 하한계산 수식타입은 필수 입력입니다.");
			 alertMessage1('<bean:message key="MESSAGE.MSG057"/>');
			 maPmMstrPointDetailForm.elements['workPmListFinfoDetailDTO.minArithType'].focus();
			 closeModal();
			 return true;
		 }
	 }
	 
	 // 상한 계산값이 있는경우 수식타입 필수입력 체크
	 if("" != maxAirth)
	 {
		 if("" == maxAirthType || null == maxAirthType)
		 {
// 			 alertMessage1("상한 계산값이 있는 경우 상한계산 수식타입은 필수 입력입니다.");
			 alertMessage1('<bean:message key="MESSAGE.MSG058"/>');
			 maPmMstrPointDetailForm.elements['workPmListFinfoDetailDTO.maxArithType'].focus();
			 closeModal();
			 return true;
		 }
	 }
	 
	 if(minAirthType != "" && minAirth != "")
	 {
		 if(minAirthType == "P") result = checkBasisVal + minAirth;
		 else if(minAirthType == "M") result = checkBasisVal - minAirth;
		 else if(minAirthType == "T") result = checkBasisVal * minAirth;
		 else if(minAirthType == "D") result = checkBasisVal / minAirth;
		 
		 maStdPointDetailForm.elements['maStdPointDetailDTO.checkMin'].value = setNumberFormat(result);
	 }
	 
 	 if(maxAirthType != "" && maxAirth != "")
 	 {
 		 if(maxAirthType == "P") result = checkBasisVal + maxAirth;
		 else if(maxAirthType == "M") result = checkBasisVal - maxAirth;
		 else if(maxAirthType == "T") result = checkBasisVal * maxAirth;
		 else if(maxAirthType == "D") result = checkBasisVal / maxAirth;
 		
		 maStdPointDetailForm.elements['maStdPointDetailDTO.checkMax'].value = setNumberFormat(result);
	 } 
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maStdPointDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maStdPointCommonDTO.stWrkId"/>
	<html:hidden property="maStdPointDetailDTO.stWrkPointId"/>
	<html:hidden property="maStdPointDetailDTO.checkType"/>
	<html:hidden property="maStdPointDetailDTO.eqAsmbId"/>
	<html:hidden property="maStdPointDetailDTO.periodType"/>
	<html:hidden property="maStdPointDetailDTO.scheduleType"/>
	<html:hidden property="maStdPointDetailDTO.stdCheckPointId"/>
	<html:hidden property="maStdPointDetailDTO.minArithType"/>
	<html:hidden property="maStdPointDetailDTO.maxArithType"/>
	<html:hidden property="maStdPointDetailDTO.finsType"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 점검항목번호 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.stdCheckPointNo"/></label>
				<div class="input_read">
					<html:text property="maStdPointDetailDTO.stdCheckPointNo" tabindex="10" styleClass="num" readonly="true"/>
				</div>
			</div>
			<!-- 점검순서 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.pmStepNum"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.stepNum" tabindex="20" styleClass="num"/>
				</div>
			</div>
			<!-- 점검방법 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.checkMethod"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.checkMethod" tabindex="30"/>
				</div>
			</div>
			<!-- 점검부위 -->
			<div class="field">
				<label><bean:message key="LABEL.pmAsmb"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.eqAsmbDesc" tabindex="40"/>
				</div>
			</div>
			<!-- 점검항목 -->
			<div class="field_long">
				<label class="check"><bean:message key="LABEL.checkPoint"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.checkPoint" tabindex="50"/>
				</div>
			</div>
			<!-- 사용여부 -->
			<div class="field">
				<label><bean:message key="LABEL.isActive"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.isActive" tabindex="110"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
				</div>
			</div>
			<!-- 수치판정구분 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.checkType"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.checkTypeDesc" tabindex="70" />
					<p class="open_spop">
						<a>
						<span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 적정기준 -->
			<div class="field">
				<label><bean:message key="LABEL.fitBasis"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.fitBasis" tabindex="60"/>
				</div>
			</div>
			<!-- 하한값 -->
			<div class="field">
				<label><bean:message key="LABEL.checkMin"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.checkMin" tabindex="80" styleClass="num10"/>
				</div>
			</div>			
			<!-- 기준값 -->
			<div class="field">
				<label><bean:message key="LABEL.checkBasisVal"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.checkBasisVal" tabindex="100" styleClass="num"/>
				</div>
			</div>
			<!-- 상한값 -->
			<div class="field">
				<label><bean:message key="LABEL.checkMax"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.checkMax" tabindex="120" styleClass="num10"/>
				</div>
			</div>
			<!-- 단위 -->
			<div class="field">
				<label><bean:message key="LABEL.uom"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.uom" tabindex="90"/>
				</div>
			</div>
			<!-- 점검그룹번호 -->
			<div class="field">
				<label><bean:message key="LABEL.pmGroupNo"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.stwrkGroupNo" tabindex="90"/>
				</div>
			</div>
			
			<div class="field_divide"></div>
			<div class="field">
				<!-- 사용량/시간 구분-->
				<label class="check"><bean:message key="LABEL.scheduleTypeDesc"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.scheduleTypeDesc" tabindex="130" />
					<p class="open_spop">
						<a>
						<span>조회</span></a>
					</p>
				</div>
			</div>
			<div class="field">
                <label><bean:message key="LABEL.cycleDesc"/></label>
                <div class="datetime_wrap">
                    <div class="input_box">
                        <html:text property="maStdPointDetailDTO.cycle" tabindex="90" styleClass="num"/>
                    </div>
                    <div class="input_box">
                        <html:text property="maStdPointDetailDTO.periodTypeDesc" tabindex="140" />
                        <p class="open_spop">
                            <a>
                            <span>조회</span></a>
                        </p>
                    </div>
                </div>
            </div>

			<div class="field">
				<!-- 사용량 -->
				<label><bean:message key="LABEL.usage"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.usage" tabindex="150" styleClass="num"/>
				</div>
			</div>
			<!-- 운영중지항목 -->
			<div class="field">
				<label><bean:message key="LABEL.isStopEq"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.isStopEq" tabindex="170"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
				</div>
			</div>
			<div class="field_divide"></div>
			
			
			<!-- 필수검사항목 -->
			<div class="field">
				<label><bean:message key="LABEL.isForcePm"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.isForce" tabindex="160"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
				</div>
			</div>
			<!-- 성능확인항목 -->
			<div class="field">
				<label><bean:message key="LABEL.isFuncins"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.isFuncins" tabindex="190"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
				</div>
			</div>
		
			<!-- 비행검사종류 -->
			<div class="field">
				<label><bean:message key="LABEL.finsTypeDesc"/></label>
				<div class="input_box">
					<html:text property="maStdPointDetailDTO.finsTypeDesc" tabindex="180"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
				</div>
			</div>
			
			<div class="field_blank"></div>
			<div class="field">
                <label><bean:message key="LABEL.minArithType"/></label>
                <div class="datetime_wrap">
                	<div class="input_box">
                        <html:text property="maStdPointDetailDTO.minArithTypeDesc" tabindex="140" />
                        <p class="open_spop">
                            <a>
                            <span>조회</span></a>
                        </p>
                    </div>
                    <div class="input_box">
                        <html:text property="maStdPointDetailDTO.minArith" tabindex="90" styleClass="num6"/>
                    </div>
                </div>
            </div>
            <div class="field">
                <label><bean:message key="LABEL.maxArithType"/></label>
                <div class="datetime_wrap">
                	<div class="input_box">
                        <html:text property="maStdPointDetailDTO.maxArithTypeDesc" tabindex="140" />
                        <p class="open_spop">
                            <a>
                            <span>조회</span></a>
                        </p>
                    </div>
                    <div class="input_box">
                        <html:text property="maStdPointDetailDTO.maxArith" tabindex="90" styleClass="num6"/>
                    </div>
                </div>
            </div>
			<!-- 비고 -->
				<div class="field_long">
					<label><bean:message key="LABEL.remark" /></label>
					<div class="input_box">
						<html:textarea styleClass="ta50" property="maStdPointDetailDTO.remark"
							tabindex="200" />
					</div>
				</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>

