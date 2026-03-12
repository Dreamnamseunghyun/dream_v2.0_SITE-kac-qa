<%--===========================================================================
개인별훈련계획 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.user.action.EduUserPlanDetailAction" %>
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
<title><bean:message key="LABEL.name"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<script language="javascript">
<!--//

//자동완성변수
var nameAc;
var eduCrsAc;
var ehrdEduUserAc;

function loadPage() 
{
	if(ckCreate(currentPageId))
    {
    	goInput();
    }
    setForUpdate();
    setTitle("eduUserPlanDetailDTO.empName");

    //성명
    nameAc = new autoC({"eduUserPlanDetailDTO.empName":"emp_name"});
    nameAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    nameAc.setTable("TAEMP");
    nameAc.setKeyName("eduUserPlanDetailDTO.empId");
    nameAc.setAcResultMap({
        "eduUserPlanDetailDTO.empId":"emp_id"
        ,"eduUserPlanDetailDTO.deptId":"dept_id"
        ,"eduUserPlanDetailDTO.deptDesc":"deptDesc"
    });
    nameAc.init();
    //교육
    eduCrsAc = new autoC({"eduUserPlanDetailDTO.eduCrslstDesc":"description"});
    eduCrsAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCrsAc.setTable("TAEDUCRSLST");
    eduCrsAc.setKeyName("eduUserPlanDetailDTO.eduCrslstId");
    eduCrsAc.setAcResultMap({
        "eduUserPlanDetailDTO.eduCrslstId":"educrslstId"
        ,"eduUserPlanDetailDTO.eduCrslstType":"eduCrsType"
        ,"eduUserPlanDetailDTO.eduCrslstTypeDesc":"eduCrsTypeDesc"
    });
    eduCrsAc.init();
    //EHRD EDU USER
    ehrdEduUserAc = new autoC({"eduUserPlanDetailDTO.ehrdSqCurmNm":"ehrdSqCurmNm"});
    ehrdEduUserAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    ehrdEduUserAc.setAcDConditionMap({
        "emp_id":"eduUserPlanDetailDTO.empId"
       });
    ehrdEduUserAc.setTable("EHRDEDUUSER");
    ehrdEduUserAc.setKeyName("eduUserPlanDetailDTO.ehrdCrsCode");
    ehrdEduUserAc.setAcResultMap({
        "eduUserPlanDetailDTO.ehrdCrsCode":"ehrdCrsCode"
        ,"eduUserPlanDetailDTO.ehrdSqYear":"ehrdSqYear"
        ,"eduUserPlanDetailDTO.ehrdSqNo":"ehrdSqNo"
        ,"eduUserPlanDetailDTO.ehrdCrsApplyCode":"ehrdCrsApplyCode"
        ,"eduUserPlanDetailDTO.resultStartDate":"ehrdStudyStartDate"
        ,"eduUserPlanDetailDTO.resultEndDate":"ehrdStudyEndDate"
       	,"eduUserPlanDetailDTO.eduStatusDesc":"studyCompleteDesc"
       	,"eduUserPlanDetailDTO.eduStatus":"studyComplete"
    });
    ehrdEduUserAc.init();
}
 
function goInput()
{
	eduUserPlanDetailForm.elements['eduUserPlanDetailDTO.eduStatusDesc'].value = 'A';
	valSysDir('eduUserPlanDetailDTO.eduStatus', 'eduUserPlanDetailDTO.eduStatusDesc', 'EDU_PLAN_STATUS', true);
	sequenceNextVal('SQAEDUUSERPLAN_ID');
}

function setSequenceVal(sequenceVal)
{
    eduUserPlanDetailForm.elements['eduUserPlanDetailDTO.eduUserPlanId'].value = sequenceVal;
    eduUserPlanDetailForm.elements['eduUserPlanCommonDTO.eduUserPlanId'].value = sequenceVal;
}

function goTabPage(pageId) 
{
    var form = document.eduUserPlanDetailForm;
    goCommonTabPage(form, '' , pageId);
}

function goSave()
{
   	if(checkTwoDate(eduUserPlanDetailForm.elements['eduUserPlanDetailDTO.resultStartDate'],
   			eduUserPlanDetailForm.elements['eduUserPlanDetailDTO.resultEndDate']))
   	{
   		//alert('훈련실행일의 시작일과 종료일자가 유효하지 않습니다.');
   		closeModal();
   		return;
   	}
   	if(checkTwoDate(eduUserPlanDetailForm.elements['eduUserPlanDetailDTO.planStartDate'],
   			eduUserPlanDetailForm.elements['eduUserPlanDetailDTO.planEndDate']))
   	{
   		//alert('훈련실행일의 시작일과 종료일자가 유효하지 않습니다.'); 
   		closeModal();
   		return;
   	}
	
    if(eduUserPlanDetailForm.elements['eduUserPlanDetailDTO.resultStartDate'].value != ''
		&& eduUserPlanDetailForm.elements['eduUserPlanDetailDTO.resultEndDate'].value != ''
		&& eduUserPlanDetailForm.elements['eduUserPlanDetailDTO.eduStatus'].value == 'A')
	{
		eduUserPlanDetailForm.elements['eduUserPlanDetailDTO.eduStatusDesc'].value = 'C';
		eduUserPlanDetailForm.elements['eduUserPlanDetailDTO.eduStatus'].value = 'C';
		valSysDir('eduUserPlanDetailDTO.eduStatus', 'eduUserPlanDetailDTO.eduStatusDesc', 'EDU_PLAN_STATUS', true);
	}
    else if(eduUserPlanDetailForm.elements['eduUserPlanDetailDTO.resultStartDate'].value == ''
		|| eduUserPlanDetailForm.elements['eduUserPlanDetailDTO.resultEndDate'].value == '')
   	{
		eduUserPlanDetailForm.elements['eduUserPlanDetailDTO.eduStatusDesc'].value = 'A';
		eduUserPlanDetailForm.elements['eduUserPlanDetailDTO.eduStatus'].value = 'A';
		valSysDir('eduUserPlanDetailDTO.eduStatus', 'eduUserPlanDetailDTO.eduStatusDesc', 'EDU_PLAN_STATUS', true);
   	}

    if(checkValidation()) return;
    var struts=eduUserPlanDetailForm.strutsAction.value;
    
    if(ckCreate(currentPageId))eduUserPlanDetailForm.strutsAction.value = "<%=EduUserPlanDetailAction.EDU_DETAIL_INPUT%>";
    else eduUserPlanDetailForm.strutsAction.value = '<%=EduUserPlanDetailAction.EDU_DETAIL_UPDATE%>';
  
    var actionUrl = contextPath + "/eduUserPlanDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduUserPlanDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
    if (!checkHttpXml(ajaxXmlDoc)) return;
    
    if (parent.findGridRow) parent.findGridRow(eduUserPlanDetailForm.elements['eduUserPlanCommonDTO.eduUserPlanId'].value);
    getTopPage().afterSaveAll(currentPageId);

    setTitle("eduUserPlanDetailDTO.empName");
}

//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduUserPlanDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduUserPlanCommonDTO.eduUserPlanId"/>
<html:hidden property="eduUserPlanDetailDTO.eduUserPlanId"/>
<html:hidden property="eduUserPlanDetailDTO.empId"/>
<html:hidden property="eduUserPlanDetailDTO.deptId"/>
<html:hidden property="eduUserPlanDetailDTO.eduCrslstId"/>
<html:hidden property="eduUserPlanDetailDTO.eduStatus"/>
<html:hidden property="eduUserPlanDetailDTO.ehrdCrsCode"/>
<html:hidden property="eduUserPlanDetailDTO.ehrdSqYear"/>
<html:hidden property="eduUserPlanDetailDTO.ehrdSqNo"/>
<html:hidden property="eduUserPlanDetailDTO.ehrdCrsApplyCode"/>
<html:hidden property="eduUserPlanDetailDTO.eduCrslstType"/>
	<div class="article_box" id="detailBox">
    	<div class="form_box">
        	<!-- 성명 -->
           	<div class="field">
            	<label class="check"><bean:message key="LABEL.name"/></label>
                <div class="input_box">
                	<html:text property="eduUserPlanDetailDTO.empName" tabindex="5"/>
                  	<p class="open_spop"><a><span>조회</span></a></p>
                </div>
          	</div>
            <!--부서 -->
           	<div class="field">
            	<label><bean:message key="LABEL.dept"/></label>
                <div class="input_read">
                	<html:text property="eduUserPlanDetailDTO.deptDesc" tabindex="10" readonly="true" />
                </div>
          	</div>
      		<!--  교육과정 -->
      		<div class="field">
          		<label class="check"><bean:message key="LABEL.trainDesc"/></label>
          		<div class="input_box">
              		<html:text property="eduUserPlanDetailDTO.eduCrslstDesc" tabindex="15"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
			<!-- 교육과정종류 -->
           	<div class="field">
               	<label><bean:message key="LABEL.eduCrsType"/></label>
                <div class="input_read">
                   	<html:text property="eduUserPlanDetailDTO.eduCrslstTypeDesc" tabindex="16" readonly="true"/>
                </div> 
            </div>
			<!-- 훈련계획명 -->
           	<div class="field">
               	<label><bean:message key="LABEL.eduUserPlanDesc"/></label>
                <div class="input_box">
                   	<html:text property="eduUserPlanDetailDTO.eduUserPlanDesc" tabindex="50"/>
                </div> 
            </div>
			<!-- 훈련계획상태 -->
           	<div class="field">
               	<label><bean:message key="LABEL.eduPlanStatus"/></label>
                <div class="input_read">
                   	<html:text property="eduUserPlanDetailDTO.eduStatusDesc" tabindex="20" readonly="true"/>
                </div> 
            </div>
			<!-- 훈련계획일 -->
			<div class="field">
				<label><bean:message key="LABEL.eduPlanDate"/></label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="eduUserPlanDetailDTO.planStartDate" tabindex="25" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box input_carendar">
						<html:text property="eduUserPlanDetailDTO.planEndDate" tabindex="30" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
			</div>
			<!-- 훈련실행일 -->
			<div class="field">
				<label><bean:message key="LABEL.eduResultDate"/></label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="eduUserPlanDetailDTO.resultStartDate" tabindex="35" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box input_carendar">
						<html:text property="eduUserPlanDetailDTO.resultEndDate" tabindex="40" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
			</div>
      		<!--  EHRD 교육 연계 -->
      		<div class="field">
          		<label><bean:message key="LABEL.ehrdSqCurmNm"/></label>
          		<div class="input_box">
              		<html:text property="eduUserPlanDetailDTO.ehrdSqCurmNm" tabindex="55"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
			<div class="field_blank">
			</div>
			<div class="field_blank">
			</div>
			<div class="field_blank">
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
