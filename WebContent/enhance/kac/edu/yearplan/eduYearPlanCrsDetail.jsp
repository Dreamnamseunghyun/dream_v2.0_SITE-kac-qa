<%--===========================================================================
교육훈련계획 - 상세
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
<%@ page import="enhance.kac.edu.yearplan.action.EduYearPlanCrsDetailAction"%>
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
    
    setTitle("eduYearPlanCrsDetailDTO.crsDesc");
    
    setForUpdate();

    //교육명
    eduCrsAc = new autoC({"eduYearPlanCrsDetailDTO.crsDesc":"description"});
    eduCrsAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCrsAc.setTable("TAEDUCRSLST");
    eduCrsAc.setAcResultMap({
        "eduYearPlanCrsDetailDTO.crsId":"educrslstId"
        ,"eduYearPlanCrsDetailDTO.eduCrsTypeDesc":"eduCrsTypeDesc"
   	});
    eduCrsAc.setKeyName("eduYearPlanCrsDetailDTO.crsId"); 
    eduCrsAc.init();

    acSysDesc("eduYearPlanCrsDetailDTO.eduCrsTypeDesc","eduYearPlanCrsDetailDTO.eduCrsType","EDUCRSLST_TYPE", true);
}


function checkScheduleType(scheduleType)
{
	var cycleObj 		=  $("input[name='eduYearPlanCrsDetailDTO.cycle']");
	var periodTypeObj	= $("input[name='eduYearPlanCrsDetailDTO.periodTypeDesc']");
	var usageObj 		= $("input[name='eduYearPlanCrsDetailDTO.usage']");
	var schedultType	= $("input[name='eduYearPlanCrsDetailDTO.scheduleType']");
	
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
    sequenceNextVal('SQAEDUYEARPLANCRS_ID');

}

/**
 * 수정
 */
function goUpdate()
{
}

function setSequenceVal(sequenceVal)
{

		eduYearPlanCrsDetailForm.elements['eduYearPlanCrsDetailDTO.eduCrsId'].value = sequenceVal;
    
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
    if(ckCreate(currentPageId)) eduYearPlanCrsDetailForm.strutsAction.value = "<%=EduYearPlanCrsDetailAction.STD_DETAIL_INPUT%>";
    else eduYearPlanCrsDetailForm.strutsAction.value = '<%=EduYearPlanCrsDetailAction.STD_DETAIL_UPDATE%>'; 
    
    var actionUrl = contextPath + "/eduYearPlanCrsDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduYearPlanCrsDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     if (parent.findGridRow)	parent.findGridRow(eduYearPlanCrsDetailForm.elements['eduYearPlanCrsDetailDTO.eduCrsId'].value);
     setTitle("eduYearPlanCrsDetailDTO.stepNum","eduYearPlanCrsDetailDTO.checkPoint");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
 }
 
//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/eduYearPlanCrsDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="eduYearPlanCommonDTO.eduId"/>
	<html:hidden property="eduYearPlanCrsDetailDTO.eduCrsId"/>
	<html:hidden property="eduYearPlanCrsDetailDTO.crsId"/>
	<html:hidden property="eduYearPlanCrsDetailDTO.eduCrsType"/>
	<html:hidden property="eduYearPlanCrsDetailDTO.eduId"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 수치판정구분 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.trainCourse"/></label>
				<div class="input_box">
					<html:text property="eduYearPlanCrsDetailDTO.crsDesc" tabindex="10" />
					<p class="open_spop">
						<a>
						<span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 교육종류 -->
			<div class="field">
				<label><bean:message key="LABEL.eduCrsType"/></label>
				<div class="input_read">
					<html:text property="eduYearPlanCrsDetailDTO.eduCrsTypeDesc" tabindex="20"  readonly="true"/>
				</div>
			</div>
			<!-- 시작일자 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.startDate"/></label>
				<div class="input_box">
					<html:text property="eduYearPlanCrsDetailDTO.startDate" tabindex="30" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 종료일자 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.endDate"/></label>
				<div class="input_box">
					<html:text property="eduYearPlanCrsDetailDTO.endDate" tabindex="40" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 기간 -->
			<div class="field_long">
				<label class="check"><bean:message key="LABEL.period"/></label>
				<div class="input_box">
					<html:text property="eduYearPlanCrsDetailDTO.duration" tabindex="50"/>
				</div>
			</div>
			<!-- 비고 -->
				<div class="field_long">
					<label><bean:message key="LABEL.remark" /></label>
					<div class="input_box">
						<html:textarea styleClass="ta50" property="eduYearPlanCrsDetailDTO.remark"
							tabindex="60" />
					</div>
				</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>

