<%--===========================================================================
개인별훈련교과목 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.user.action.EduUserPlanContDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%
    User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<title><bean:message key="LABEL.course"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<script language="javascript">
<!--//

//자동완성변수
var nameAc;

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
    setForUpdate();
    setTitle("eduUserPlanContDetailDTO.description");

    //성명
    nameAc = new autoC({"eduUserPlanContDetailDTO.instEmpName":"emp_name"});
    nameAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    nameAc.setTable("TAEMP");
    nameAc.setKeyName("eduUserPlanContDetailDTO.instEmpId");
    nameAc.setAcResultMap({
        "eduUserPlanContDetailDTO.instEmpId":"emp_id"
    });
    nameAc.init();
}
 
function goInput()
{
	eduUserPlanContDetailForm.elements['eduUserPlanContDetailDTO.evalResultDesc'].value = 'A';
	valSysDir('eduUserPlanContDetailDTO.evalResult', 'eduUserPlanContDetailDTO.evalResultDesc', 'EDU_EVAL_RESULT', true);
	sequenceNextVal('SQAEDUUSERPLANCONT_ID');
}

function setSequenceVal(sequenceVal)
{
    eduUserPlanContDetailForm.elements['eduUserPlanContDetailDTO.eduUserPlanContId'].value = sequenceVal;
    eduUserPlanContDetailForm.elements['eduUserPlanContCommonDTO.eduUserPlanContId'].value = sequenceVal;
}

function goUpdate()
{   
	//document.getElementById("viewByDiv").className = "input_read"; 
}

function goTabPage(pageId) 
{
    var form = document.eduUserPlanContDetailForm;
    goCommonTabPage(form, '' , pageId);
}

function goSave()
{
    if(checkValidation()) return;
    var struts=eduUserPlanContDetailForm.strutsAction.value;
    
    if(ckCreate(currentPageId))eduUserPlanContDetailForm.strutsAction.value = "<%=EduUserPlanContDetailAction.EDU_DETAIL_INPUT%>";
    else eduUserPlanContDetailForm.strutsAction.value = '<%=EduUserPlanContDetailAction.EDU_DETAIL_UPDATE%>';
  
    var actionUrl = contextPath + "/eduUserPlanContDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduUserPlanContDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
    if (!checkHttpXml(ajaxXmlDoc)) return;
    
    if (parent.findGridRow) parent.findGridRow(eduUserPlanContDetailForm.elements['eduUserPlanCommonDTO.eduUserPlanId'].value);
    getTopPage().afterSaveAll(currentPageId);

    setTitle("eduUserPlanContDetailDTO.description");
}

function resetEduResult()
{
    var passScore = eduUserPlanContDetailForm.elements['eduUserPlanContDetailDTO.passScore'].value;
    var userScore = eduUserPlanContDetailForm.elements['eduUserPlanContDetailDTO.userScore'].value;
    
    if(userScore < passScore)
   	{
		eduUserPlanContDetailForm.elements['eduUserPlanContDetailDTO.evalResultDesc'].value = 'B';
   	}
    else
   	{
		eduUserPlanContDetailForm.elements['eduUserPlanContDetailDTO.evalResultDesc'].value = 'C';
   	}
    
	valSysDir('eduUserPlanContDetailDTO.evalResult', 'eduUserPlanContDetailDTO.evalResultDesc', 'EDU_EVAL_RESULT', true);
}

//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduUserPlanContDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduUserPlanCommonDTO.eduUserPlanId"/>
<html:hidden property="eduUserPlanContDetailDTO.eduUserPlanId"/>
<html:hidden property="eduUserPlanContDetailDTO.eduUserPlanContId"/>
<html:hidden property="eduUserPlanContDetailDTO.instEmpId"/>
<html:hidden property="eduUserPlanContDetailDTO.evalResult"/>
	<div class="article_box" id="detailBox">
    	<div class="form_box">
        	<!-- 교과목명 -->
        	<div class="field">
            	<label><bean:message key="LABEL.courseDesc"/></label>
                <div class="input_box">
                	<html:text property="eduUserPlanContDetailDTO.description" tabindex="5"/>
                </div>
          	</div>
        	<!-- 교육장소 -->
        	<div class="field">
            	<label><bean:message key="LABEL.place"/></label>
                <div class="input_box">
                	<html:text property="eduUserPlanContDetailDTO.eduPlace" tabindex="10"/>
                </div>
          	</div>
        	<!-- 교관 -->
           	<div class="field">
            	<label><bean:message key="LABEL.eduTch"/></label>
                <div class="input_box">
                	<html:text property="eduUserPlanContDetailDTO.instEmpName" tabindex="15"/>
                  	<p class="open_spop"><a><span>조회</span></a></p>
                </div>
          	</div>
			<!-- 평가결과 -->
           	<div class="field">
               	<label><bean:message key="LABEL.evalResult"/></label>
                <div class="input_read">
                   	<html:text property="eduUserPlanContDetailDTO.evalResultDesc" tabindex="20" readonly="true"/>
                </div> 
            </div>
			<!-- 교육시작일자 -->
			<div class="field">
				<label><bean:message key="LABEL.eduStartDate"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="eduUserPlanContDetailDTO.eduStartDate" tabindex="25" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="eduUserPlanContDetailDTO.eduStartTime" tabindex="30" />
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 교육종료일자 -->
			<div class="field">
				<label><bean:message key="LABEL.eduEndDate"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="eduUserPlanContDetailDTO.eduEndDate" tabindex="35" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="eduUserPlanContDetailDTO.eduEndTime" tabindex="40" />
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
           	<!-- 교육내용 -->
           	<div class="field_long">
            	<label><bean:message key="LABEL.trainContents"/></label>
                <div class="input_box">
                	<html:textarea property="eduUserPlanContDetailDTO.eduContents" tabindex="50" styleClass="ta50" />
                </div>
          	</div>
        	<!-- 총점 -->
        	<div class="field">
            	<label><bean:message key="LABEL.totalScore"/></label>
                <div class="input_box">
                	<html:text property="eduUserPlanContDetailDTO.totalScore" tabindex="55" styleClass="num" onchange="resetEduResult();"/>
                </div>
          	</div>
        	<!-- 합격점수 -->
        	<div class="field">
            	<label><bean:message key="LABEL.passScore"/></label>
                <div class="input_box">
                	<html:text property="eduUserPlanContDetailDTO.passScore" tabindex="60" styleClass="num" onchange="resetEduResult();"/>
                </div>
          	</div>
        	<!-- 획득점수 -->
        	<div class="field">
            	<label><bean:message key="LABEL.userScore"/></label>
                <div class="input_box">
                	<html:text property="eduUserPlanContDetailDTO.userScore" tabindex="65" styleClass="num" onchange="resetEduResult();"/>
                </div>
          	</div>
           	<!-- 비고 -->
           	<div class="field_long">
            	<label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                	<html:textarea property="eduUserPlanContDetailDTO.remark" tabindex="70" styleClass="ta50" />
                </div>
          	</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
