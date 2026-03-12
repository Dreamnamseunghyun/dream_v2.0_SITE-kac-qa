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
<%@ page import="enhance.kac.rcm.pmtask.action.RcmPmtaskPointDetailAction"%>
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
    goUpdate();
    
    setTitle("rcmPmtaskPointDetailDTO.stwrkNo", "rcmPmtaskPointDetailDTO.checkPoint");
    
    setForUpdate();

	asmbDescAc = new autoC({"rcmPmtaskPointDetailDTO.eqAsmbDesc":"description"});
	asmbDescAc.setAcConditionMap({
 	   "equip_id":""
 	   });
	asmbDescAc.setTable("TAEQASMB");
	asmbDescAc.setAcResultMap({
        "rcmPmtaskPointDetailDTO.eqAsmbId":"eqasmb_id"
    });
	asmbDescAc.setKeyName("rcmPmtaskPointDetailDTO.eqAsmbId");
	asmbDescAc.init();
    
    checkScheduleType($("input[name='rcmPmtaskPointDetailDTO.scheduleType']").val());
    //수치/판정 AC
    acSysDesc("rcmPmtaskPointDetailDTO.checkTypeDesc","rcmPmtaskPointDetailDTO.checkType","CHECK_TYPE",true);
    //사용여부
    acSysDesc("rcmPmtaskPointDetailDTO.isActive","rcmPmtaskPointDetailDTO.isActive","IS_USE",true);
	//    
    acSysDesc("rcmPmtaskPointDetailDTO.isForce","rcmPmtaskPointDetailDTO.isForce","IS_USE",true);
  	//운영중지항목
    acSysDesc("rcmPmtaskPointDetailDTO.isStopEq","rcmPmtaskPointDetailDTO.isStopEq","IS_USE",true);
    //성능확인점검
    acSysDesc("rcmPmtaskPointDetailDTO.isFuncins","rcmPmtaskPointDetailDTO.isFuncins","IS_USE",true);
    //주기타입
    acSysDesc("rcmPmtaskPointDetailDTO.periodTypeDesc","rcmPmtaskPointDetailDTO.periodType","PERIOD_TYPE",true);
  	//비행검사종류
    acSysDesc("rcmPmtaskPointDetailDTO.finsTypeDesc","rcmPmtaskPointDetailDTO.finsType","FINS_TYPE",true);
  	//사용량/시간 AC
    acSysDesc("rcmPmtaskPointDetailDTO.scheduleTypeDesc","rcmPmtaskPointDetailDTO.scheduleType","SCHEDULE_TYPE",true);
}

function checkScheduleType(scheduleType)
{
	var cycleObj 		=  $("input[name='rcmPmtaskPointDetailDTO.cycle']");
	var periodTypeObj	= $("input[name='rcmPmtaskPointDetailDTO.periodTypeDesc']");
	var usageObj 		= $("input[name='rcmPmtaskPointDetailDTO.usage']");
	var schedultType	= $("input[name='rcmPmtaskPointDetailDTO.scheduleType']");
	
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
 * 수정
 */
function goUpdate()
{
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
    rcmPmtaskPointDetailForm.strutsAction.value = '<%=RcmPmtaskPointDetailAction.RCM_PMTASK_POINT_DETAIL_UPDATE%>'; 
    
    var actionUrl = contextPath + "/rcmPmtaskPointDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(rcmPmtaskPointDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     if (parent.findGridRow)	parent.findGridRow(rcmPmtaskPointDetailForm.elements['rcmPmtaskPointDetailDTO.rcmpmtaskPointId'].value);
     setTitle("rcmPmtaskPointDetailDTO.stwrkNo","rcmPmtaskPointDetailDTO.checkPoint");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
 }
 
//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/rcmPmtaskPointDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="rcmPmtaskPointDetailDTO.rcmpmtaskPointId"/>
	<html:hidden property="rcmPmtaskPointDetailDTO.stwrkPointId"/>
	<html:hidden property="rcmPmtaskPointDetailDTO.checkType"/>
	<html:hidden property="rcmPmtaskPointDetailDTO.eqAsmbId"/>
	<html:hidden property="rcmPmtaskPointDetailDTO.periodType"/>
	<html:hidden property="rcmPmtaskPointDetailDTO.scheduleType"/>
	<html:hidden property="rcmPmtaskPointDetailDTO.stwrkNo"/>
	<html:hidden property="rcmPmtaskPointDetailDTO.finsType"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 점검항목번호 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.stdCheckPointNo"/></label>
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.stwrkPointNo" tabindex="10" styleClass="num" readonly="true"/>
				</div>
			</div>
			<!-- 표준작업번호 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.stWrkDesc"/></label>
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.stwrkDesc" tabindex="20" styleClass="num" readonly="true"/>
				</div>
			</div>
			<!-- 점검방법 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.checkMethod"/></label>
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.checkMethod" tabindex="30" readonly="true"/>
				</div>
			</div>
			<!-- 점검부위 -->
			<div class="field">
				<label><bean:message key="LABEL.workPart"/></label>
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.eqAsmbDesc" tabindex="40" readonly="true"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 점검항목 -->
			<div class="field_long">
				<label class="check"><bean:message key="LABEL.checkPoint"/></label>
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.checkPoint" tabindex="50" readonly="true"/>
				</div>
			</div>
			
			<!-- 적정기준 -->
			<div class="field">
				<label><bean:message key="LABEL.fitBasis"/></label>
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.fitBasis" tabindex="60" readonly="true"/>
				</div>
			</div>
			<!-- 수치판정구분 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.checkType"/></label>
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.checkTypeDesc" tabindex="70" readonly="true"/>
					<p class="open_spop">
						<a>
						<span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 하한값 -->
			<div class="field">
				<label><bean:message key="LABEL.checkMin"/></label>
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.checkMin" tabindex="80" styleClass="num" readonly="true"/>
				</div>
			</div>			
			<!-- 단위 -->
			<div class="field">
				<label><bean:message key="LABEL.uom"/></label>
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.uom" tabindex="90" readonly="true"/>
				</div>
			</div>
			<!-- 기준값 -->
			<div class="field">
				<label><bean:message key="LABEL.checkBasisVal"/></label>
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.checkBasisVal" tabindex="100" styleClass="num" readonly="true"/>
				</div>
			</div>
			<!-- 사용여부 -->
			<div class="field">
				<label><bean:message key="LABEL.isActive"/></label>
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.isActive" tabindex="110" readonly="true"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
				</div>
			</div>
			<!-- 상한값 -->
			<div class="field">
				<label><bean:message key="LABEL.checkMax"/></label>
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.checkMax" tabindex="120" styleClass="num" readonly="true"/>
				</div>
			</div>
			
			
			<div class="field">
				<!-- 사용량/시간 구분-->
				<label class="check"><bean:message key="LABEL.scheduleTypeDesc"/></label>
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.scheduleTypeDesc" tabindex="130" readonly="true"/>
					<p class="open_spop">
						<a>
						<span>조회</span></a>
					</p>
				</div>
			</div>
			<div class="field">
                <label><bean:message key="LABEL.cycleDesc"/></label>
                <div class="datetime_wrap">
                    <div class="input_read">
                        <html:text property="rcmPmtaskPointDetailDTO.cycle" tabindex="90" styleClass="num" readonly="true"/>
                    </div>
                    <div class="input_box">
                        <html:text property="rcmPmtaskPointDetailDTO.periodTypeDesc" tabindex="140" />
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
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.usage" tabindex="150" styleClass="num" readonly="true"/>
				</div>
			</div>
			<!-- 필수검사항목 -->
			<div class="field">
				<label><bean:message key="LABEL.isForcePm"/></label>
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.isForce" tabindex="160" readonly="true"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
				</div>
			</div>
			<!-- 운영중지항목 -->
			<div class="field">
				<label><bean:message key="LABEL.isStopEq"/></label>
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.isStopEq" tabindex="170" readonly="true"/>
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
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.finsTypeDesc" tabindex="180" readonly="true"/>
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
				<div class="input_read">
					<html:text property="rcmPmtaskPointDetailDTO.isFuncins" tabindex="190" readonly="true"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
				</div>
			</div>
			<!-- 비고 -->
				<div class="field_long">
					<label><bean:message key="LABEL.remark" /></label>
					<div class="input_box">
						<html:textarea styleClass="ta50" property="rcmPmtaskPointDetailDTO.remark"
							tabindex="200" />
					</div>
				</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>

