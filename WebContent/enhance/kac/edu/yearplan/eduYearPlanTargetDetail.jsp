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
<%@ page import="enhance.kac.edu.yearplan.action.EduYearPlanTargetDetailAction"%>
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
    if(ckCreate(currentPageId))
   	{
    	goInput();
   	}
    else 
    {
    	goUpdate();
    }
    
    setTitle("eduYearPlanTargetDetailDTO.eduCrslstDesc");
    
    setForUpdate();

    //교육명
    eduCrsAc = new autoC({"eduYearPlanTargetDetailDTO.eduCrslstDesc":"description"});
    eduCrsAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCrsAc.setTable("TAEDUCRSLST");
    eduCrsAc.setAcResultMap({
        "eduYearPlanTargetDetailDTO.eduCrslstId":"educrslstId"
        ,"eduYearPlanTargetDetailDTO.eduCrslstTypeDesc":"eduCrsTypeDesc"
   	});
    eduCrsAc.setKeyName("eduYearPlanTargetDetailDTO.eduCrslstId"); 
    eduCrsAc.init();
}

function goInput()
{
    sequenceNextVal('SQAEDUYEARPLANTARGET_ID');
}

function goUpdate()
{
	if(eduYearPlanTargetDetailForm.elements['eduYearPlanTargetDetailDTO.eduYearPlanId'].value == "" 
			|| eduYearPlanTargetDetailForm.elements['eduYearPlanTargetDetailDTO.eduYearPlanId'].value == null)
	{
		eduYearPlanTargetDetailForm.elements['eduYearPlanTargetDetailDTO.eduYearPlanId'].value = eduYearPlanTargetDetailForm.elements['eduYearPlanCommonDTO.eduId'].value;
	}
}

function setSequenceVal(sequenceVal)
{
	eduYearPlanTargetDetailForm.elements['eduYearPlanTargetDetailDTO.eduYearPlanTargetId'].value = sequenceVal;
	eduYearPlanTargetDetailForm.elements['eduYearPlanTargetDetailDTO.eduYearPlanId'].value = eduYearPlanTargetDetailForm.elements['eduYearPlanCommonDTO.eduId'].value;
}

function goSave()
{
    //================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;
    
    //strutsAction 셋팅.
    if(ckCreate(currentPageId)) eduYearPlanTargetDetailForm.strutsAction.value = "<%=EduYearPlanTargetDetailAction.TARGET_DETAIL_INPUT%>";
    else eduYearPlanTargetDetailForm.strutsAction.value = '<%=EduYearPlanTargetDetailAction.TARGET_DETAIL_UPDATE%>'; 
    
    var actionUrl = contextPath + "/eduYearPlanTargetDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduYearPlanTargetDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(eduYearPlanTargetDetailForm.elements['eduYearPlanTargetDetailDTO.eduYearPlanTargetId'].value);
    setTitle("eduYearPlanTargetDetailDTO.eduCrslstDesc");
    goUpdate();
     
    getTopPage().afterSaveAll(currentPageId);
}
 
//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/eduYearPlanTargetDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="eduYearPlanCommonDTO.eduId"/>
	<html:hidden property="eduYearPlanTargetDetailDTO.eduYearPlanId"/>
	<html:hidden property="eduYearPlanTargetDetailDTO.eduYearPlanTargetId"/>
	<html:hidden property="eduYearPlanTargetDetailDTO.eduCrslstId"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<div class="field">
				<label class="check"><bean:message key="LABEL.trainCourse"/></label>
				<div class="input_box">
					<html:text property="eduYearPlanTargetDetailDTO.eduCrslstDesc" tabindex="10" />
					<p class="open_spop"><a><span>조회</span></a>	</p>
				</div>
			</div>
			<!-- 교육종류 -->
			<div class="field">
				<label><bean:message key="LABEL.eduCrsType"/></label>
				<div class="input_read">
					<html:text property="eduYearPlanTargetDetailDTO.eduCrslstTypeDesc" tabindex="20"  readonly="true"/>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.eduTarget"/></label>
				<div class="input_box">
					<html:text property="eduYearPlanTargetDetailDTO.eduTarget" tabindex="30"/>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.eduNumPeople"/></label>
				<div class="input_box">
					<html:text property="eduYearPlanTargetDetailDTO.eduNumPeople" tabindex="40"/>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.eduNumTime"/></label>
				<div class="input_box">
					<html:text property="eduYearPlanTargetDetailDTO.eduNumTime" tabindex="50"/>
				</div>
			</div>
			<div class="field_long">
				<label><bean:message key="LABEL.remark" /></label>
				<div class="input_box">
					<html:textarea styleClass="ta50" property="eduYearPlanTargetDetailDTO.remark" tabindex="60" />
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>

