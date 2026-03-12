<%--===========================================================================
직무교육훈련실기 상세
author  hyosung
version $Id: eduTrevalJobDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.treval.job.action.EduTrevalJobDetailAction" %>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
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
<!-- 초기교육과정 -->
<title><bean:message key="LABEL.crsDesc"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

//자동완성변수
var eduProfAc;
var eduSpAc;
var noteExamAc;
var workExamAc;
var raterAc;
var firstExamAc;

function loadPage() 
{
	if(ckCreate(currentPageId))
    {
    	goInput();
    }
	else
	{
		$('.b_bdreport').show();
		$('.b_eqpdf').show();

		goUpdate();
	}
    setTitle("eduTrevalJobDetailDTO.eduPracticalDesc");
    setForUpdate();

    eduProfAc = new autoC({"eduTrevalJobDetailDTO.eduProfName":"eduProfDesc"});
    eduProfAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduProfAc.setTable("TAEDUPROF");
    eduProfAc.setAcResultMap({
        "eduTrevalJobDetailDTO.eduProfId":"eduProfId"
    });
    eduProfAc.init();
    
    eduSpAc = new autoC({"eduTrevalJobDetailDTO.eduSpecialDesc":"eduSpecialDesc"});
    eduSpAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduSpAc.setTable("TAEDUSPECIAL");
    eduSpAc.setAcResultMap({
        "eduTrevalJobDetailDTO.eduFirstDesc":"eduUserPlanDesc"
        ,"eduTrevalJobDetailDTO.eduUserPlanId":"eduUserPlanId"
        ,"eduTrevalJobDetailDTO.eduUserPlanSpId":"eduUserPlanSpId"
        ,"eduTrevalJobDetailDTO.eduFirstStartDate":"ehrdStudyStartDate"
        ,"eduTrevalJobDetailDTO.eduFirstEndDate":"ehrdStudyEndDate"
        ,"eduTrevalJobDetailDTO.eduSpecialDesc":"eduSpecialDesc"
        ,"eduTrevalJobDetailDTO.eduSpecialId":"eduSpecialId"
        ,"eduTrevalJobDetailDTO.eduSpecialStartDate":"eduStartDate"
        ,"eduTrevalJobDetailDTO.eduSpecialEndDate":"eduEndDate"
        ,"eduTrevalJobDetailDTO.eduFirstResultScore":"ehrdTotalResult"
        ,"eduTrevalJobDetailDTO.eduFirstStatusDesc":"ehrdFirstComplete"
        ,"eduTrevalJobDetailDTO.eduFirstChargeDesc":"ehrdRaterName"
        ,"eduTrevalJobDetailDTO.empName":"empName"
        ,"eduTrevalJobDetailDTO.empId":"empId"
        ,"eduTrevalJobDetailDTO.deptDesc":"deptDesc"
    });
    eduSpAc.init();
    
    noteExamAc = new autoC({"eduTrevalJobDetailDTO.noteExamByName":"emp_name"});
    noteExamAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    noteExamAc.setTable("TAEMP");
    noteExamAc.setKeyName("eduTrevalJobDetailDTO.noteExamById");
    noteExamAc.setAcResultMap({
        "eduTrevalJobDetailDTO.noteExamById":"emp_id"
    });
    noteExamAc.init();

    workExamAc = new autoC({"eduTrevalJobDetailDTO.workExamByName":"emp_name"});
    workExamAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    workExamAc.setTable("TAEMP");
    workExamAc.setKeyName("eduTrevalJobDetailDTO.workExamById");
    workExamAc.setAcResultMap({
        "eduTrevalJobDetailDTO.workExamById":"emp_id"
    });
    workExamAc.init();

    raterAc = new autoC({"eduTrevalJobDetailDTO.raterName":"emp_name"});
    raterAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    raterAc.setTable("TAEMP");
    raterAc.setKeyName("eduTrevalJobDetailDTO.raterId");
    raterAc.setAcResultMap({
        "eduTrevalJobDetailDTO.raterId":"emp_id"
    });
    raterAc.init();
    
    firstExamAc = new autoC({"eduTrevalJobDetailDTO.firstExamByName":"emp_name"});
    firstExamAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    firstExamAc.setTable("TAEMP");
    firstExamAc.setKeyName("eduTrevalJobDetailDTO.firstExamById");
    firstExamAc.setAcResultMap({
        "eduTrevalJobDetailDTO.firstExamById":"emp_id"
    });
    firstExamAc.init();
    
    acSysDesc("eduTrevalJobDetailDTO.noteExamStatusDesc","eduTrevalJobDetailDTO.noteExamStatus","EXAM_STATUS",true);
    acSysDesc("eduTrevalJobDetailDTO.workExamStatusDesc","eduTrevalJobDetailDTO.workExamStatus","EXAM_STATUS",true);
    acSysDesc("eduTrevalJobDetailDTO.eduPracticalCertIssueDesc","eduTrevalJobDetailDTO.eduPracticalCertIssue","IS_USE",true);

    acSysDesc("eduTrevalJobDetailDTO.firstExamResultDesc","eduTrevalJobDetailDTO.firstExamResult","EXAM_STATUS",true);
}
 
function goInput()
{
    sequenceNextVal('SQAEDUPRACTICAL_ID');
}

function goUpdate()
{
	if(eduTrevalJobDetailForm.elements['eduTrevalJobDetailDTO.eduPracticalCompDate'].value != "")
	{
		pageDisable();
	}
}

function pageDisable()
{
	setDisableAll();
	$('.b_reexam').hide();
	$('.b_certconfirm').hide();
	$('.b_bdreport').show();
	$('.b_eqpdf').show();
}

function setSequenceVal(sequenceVal)
{
	eduTrevalJobDetailForm.elements['eduTrevalJobDetailDTO.eduPracticalId'].value = sequenceVal;
    eduTrevalJobDetailForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value = sequenceVal;
}

function goTabPage(pageId)
{
	var form = document.eduTrevalJobDetailForm;
	if(pageId == "maDocLibList" || pageId == "eduTrevalJobDocList")
	{	
		eduTrevalJobDetailForm.elements['maDocLibCommonDTO.objectId'].value = eduTrevalJobDetailForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value;
		eduTrevalJobDetailForm.elements['maDocLibCommonDTO.objectType'].value = "EDUPRACT";  //EDUPRACT docDesc
		eduTrevalJobDetailForm.elements['maDocLibCommonDTO.description'].value = eduTrevalJobDetailForm.elements['eduTrevalJobDetailDTO.eduPracticalDesc'].value;
		goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
	}
	else
		goCommonTabPage(form, '' , pageId);
}

function goSave()
{
    if(checkValidation()) return;
    var struts=eduTrevalJobDetailForm.strutsAction.value;
    
    if(ckCreate(currentPageId))
  	{
    	eduTrevalJobDetailForm.strutsAction.value = "<%=EduTrevalJobDetailAction.EDU_DETAIL_INPUT%>";
  	}
    else 
  	{
    	eduTrevalJobDetailForm.strutsAction.value = '<%=EduTrevalJobDetailAction.EDU_DETAIL_UPDATE%>';
  	}
  
    var actionUrl = contextPath + "/eduTrevalJobDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduTrevalJobDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
    if (!checkHttpXml(ajaxXmlDoc)) return;
    eduTrevalJobDetailForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value = eduTrevalJobDetailForm.elements['eduTrevalJobDetailDTO.eduPracticalId'].value;
    
    if (parent.findGridRow) parent.findGridRow(eduTrevalJobDetailForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value);
    getTopPage().afterSaveAll(currentPageId);

    setTitle("eduTrevalJobDetailDTO.eduPracticalDesc");
}

function goReexam()
{
	if(eduTrevalJobDetailForm.elements['eduTrevalJobDetailDTO.isReExam'].value == "Y")
	{
		alert("재시험은 한번만 가능하며 이미 재시험처리된 실기평가입니다.");
		return;
	}
    if(checkValidation()) return;
    var struts=eduTrevalJobDetailForm.strutsAction.value;
    
    eduTrevalJobDetailForm.elements['eduTrevalJobDetailDTO.isReExam'].value = 'Y';
    eduTrevalJobDetailForm.strutsAction.value = "<%=EduTrevalJobDetailAction.EDU_DETAIL_REEXAM%>";
  
    var actionUrl = contextPath + "/eduTrevalJobDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduTrevalJobDetailForm), 'afterReexam');	
}

function afterReexam(ajaxXmlDoc)
{
    if (!checkHttpXml(ajaxXmlDoc)) return;
    eduTrevalJobDetailForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value = eduTrevalJobDetailForm.elements['eduTrevalJobDetailDTO.eduPracticalId'].value;
    
    if (parent.findGridRow) parent.findGridRow(eduTrevalJobDetailForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value);
    getTopPage().afterSaveAll(currentPageId);

    //parent.goTabDetailPageAction(eduTrevalJobDetailForm.elements['eduTrevalJobDetailDTO.eduPracticalId'].value);
    eduTrevalJobDetailForm.elements['eduTrevalJobDetailDTO.isReExam'].value = 'Y';
    eduTrevalJobDetailForm.elements['eduTrevalJobDetailDTO.eduPracticalDesc'].value = "[재시험]" + eduTrevalJobDetailForm.elements['eduTrevalJobDetailDTO.eduPracticalDesc'].value;
    setTitle("eduTrevalJobDetailDTO.eduPracticalDesc");
    goInput();
}

function goCertconfirm()
{
    if(checkValidation()) return;
    var struts=eduTrevalJobDetailForm.strutsAction.value;
    
    eduTrevalJobDetailForm.elements['eduTrevalJobDetailDTO.isReExam'].value = 'Y';
    eduTrevalJobDetailForm.strutsAction.value = "<%=EduTrevalJobDetailAction.EDU_DETAIL_CERTCONFIRM%>";
  
    var actionUrl = contextPath + "/eduTrevalJobDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduTrevalJobDetailForm), 'afterCertconfirm');	
}

function afterCertconfirm(ajaxXmlDoc)
{
    if (!checkHttpXml(ajaxXmlDoc)) return;
    eduTrevalJobDetailForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value = eduTrevalJobDetailForm.elements['eduTrevalJobDetailDTO.eduPracticalId'].value;
    
    if (parent.findGridRow) parent.findGridRow(eduTrevalJobDetailForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value);
    getTopPage().afterSaveAll(currentPageId);

    setTitle("eduTrevalJobDetailDTO.eduPracticalDesc");
    pageDisable();
}

function goBdreport()
{
	var edupracticalId=eduTrevalJobDetailForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value;	
	openUbiReport("eduTrevalEvalReport", "compNo="+loginUser.compNo+"&edupracticalId="+edupracticalId);
}

function goEqpdf()
{
	var edupracticalId=eduTrevalJobDetailForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value;		 	
 	openUbiReport("eduTrevalJob", "compNo="+loginUser.compNo+"&edupracticalId="+edupracticalId);
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduTrevalJobDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduTrevalJobCommonDTO.eduPracticalId"/>
<html:hidden property="eduTrevalJobDetailDTO.empId"/>
<html:hidden property="eduTrevalJobDetailDTO.noteExamById"/>
<html:hidden property="eduTrevalJobDetailDTO.workExamById"/>
<html:hidden property="eduTrevalJobDetailDTO.raterId"/>
<html:hidden property="eduTrevalJobDetailDTO.eduPracticalCertIssue"/>
<html:hidden property="eduTrevalJobDetailDTO.noteExamStatus"/>
<html:hidden property="eduTrevalJobDetailDTO.workExamStatus"/>
<html:hidden property="eduTrevalJobDetailDTO.isReExam"/>
<html:hidden property="eduTrevalJobDetailDTO.eduProfId"/>
<html:hidden property="eduTrevalJobDetailDTO.eduSpecialId"/>
<html:hidden property="eduTrevalJobDetailDTO.eduPracticalId"/>
<html:hidden property="eduTrevalJobDetailDTO.eduUserPlanId"/>
<html:hidden property="eduTrevalJobDetailDTO.eduUserPlanSpId"/>

<html:hidden property="eduTrevalJobDetailDTO.eduFirstResultScore"/>
<html:hidden property="eduTrevalJobDetailDTO.eduFirstStatusDesc"/>
<html:hidden property="eduTrevalJobDetailDTO.eduFirstChargeDesc"/>

<html:hidden property="eduTrevalJobDetailDTO.firstExamResult"/>
<html:hidden property="eduTrevalJobDetailDTO.firstExamById"/>

<html:hidden property="maDocLibCommonDTO.objectId" />
<html:hidden property="maDocLibCommonDTO.objectType" />
<html:hidden property="maDocLibCommonDTO.description" />
	<div class="article_box" id="detailBox">
        <div class="form_box">
           	<div class="field">
            	<label class="check"><bean:message key="LABEL.eduPracticalDesc"/></label>
                <div class="input_box">
                	<html:text property="eduTrevalJobDetailDTO.eduPracticalDesc" tabindex="10" />
                </div>
          	</div>
			<div class="field">
             	<label class="check"><bean:message key="LABEL.eduProfName"/></label>
                <div class="input_box">
                	<html:text property="eduTrevalJobDetailDTO.eduProfName" tabindex="20"/>
                	<p class="open_spop"><a><span>조회</span></a></p>
                </div>
          	</div>
           	<div class="field">
            	<label><bean:message key="LABEL.name"/></label>
                <div class="input_read">
                	<html:text property="eduTrevalJobDetailDTO.empName" tabindex="100" readonly="true"/>
                </div>
          	</div>
			<div class="field">
             	<label><bean:message key="LABEL.dept"/></label>
                <div class="input_read">
                	<html:text property="eduTrevalJobDetailDTO.deptDesc" tabindex="110" readonly="true" />
                </div>
          	</div>
          	<!-- 초기훈련 -->
			<div class="field">
            	<label><bean:message key="MENU.BASICEDUTR"/></label>
                <div class="input_read">
                	<html:text property="eduTrevalJobDetailDTO.eduFirstDesc" tabindex="120" readonly="true"/>
                </div>
          	</div>
			<div class="field">
				<label><bean:message key="LABEL.eduFirstDate"/></label>
				<div class="calendar_wrap">
					<div class="input_read">
						<html:text property="eduTrevalJobDetailDTO.eduFirstStartDate" tabindex="130" readonly="true"/>
					</div>
					<div class="input_read">
						<html:text property="eduTrevalJobDetailDTO.eduFirstEndDate" tabindex="140" readonly="true"/>
					</div>
				</div>
			</div>
          	<!-- 직무훈련 -->
			<div class="field">
            	<label class="check"><bean:message key="LABEL.specialDesc"/></label>
                <div class="input_box">
                	<html:text property="eduTrevalJobDetailDTO.eduSpecialDesc" tabindex="150" />
                	<p class="open_spop"><a><span>조회</span></a></p>
                </div>
          	</div>
			<div class="field">
				<label><bean:message key="LABEL.eduSpecialDate"/></label>
				<div class="calendar_wrap">
					<div class="input_read">
						<html:text property="eduTrevalJobDetailDTO.eduSpecialStartDate" tabindex="160" readonly="true"/>
					</div>
					<div class="input_read">
						<html:text property="eduTrevalJobDetailDTO.eduSpecialEndDate" tabindex="170" readonly="true"/>
					</div>
				</div>
			</div>
			<!-- 초기훈련결과 
			<div class="field">
            	<label><bean:message key="LABEL.eduFristScore"/></label>
                <div class="input_read">
                	<html:text property="eduTrevalJobDetailDTO.eduFirstResultScore" tabindex="180" readonly="true"/>
                </div>
          	</div>
			<div class="field">
            	<label><bean:message key="LABEL.eduFristResult"/></label>
                <div class="input_read">
                	<html:text property="eduTrevalJobDetailDTO.eduFirstStatusDesc" tabindex="190" readonly="true"/>
                </div>
          	</div>
			<div class="field">
            	<label><bean:message key="LABEL.eduFristRater"/></label>
                <div class="input_read">
                	<html:text property="eduTrevalJobDetailDTO.eduFirstChargeDesc" tabindex="200" readonly="true"/>
                </div>
          	</div>
          	-->
          	
			<!-- 필기시험 -->
           	<div class="field">
            	<label><bean:message key="LABEL.firstExamScore"/></label>
                <div class="input_box">
                	<html:text property="eduTrevalJobDetailDTO.firstExamScore" tabindex="180" />
                </div>
          	</div>
      		<div class="field">
          		<label><bean:message key="LABEL.firstExamResult"/></label>
          		<div class="input_box">
              		<html:text property="eduTrevalJobDetailDTO.firstExamResultDesc" tabindex="190"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
      		<div class="field">
          		<label><bean:message key="LABEL.firstExamBy"/></label>
          		<div class="input_box">
              		<html:text property="eduTrevalJobDetailDTO.firstExamByName" tabindex="200"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
			
			<div class="field">
				<label class="check"><bean:message key="LABEL.eduPracticalDate"/></label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="eduTrevalJobDetailDTO.eduPracticalStartDate" tabindex="205"/>
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box input_carendar">
						<html:text property="eduTrevalJobDetailDTO.eduPracticalEndDate" tabindex="206"/>
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
			</div>
      		<!--  필답형 -->
      		<div class="field">
          		<label><bean:message key="LABEL.noteExam"/></label>
          		<div class="input_box">
              		<html:text property="eduTrevalJobDetailDTO.noteExamStatusDesc" tabindex="210"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
      		<div class="field">
          		<label><bean:message key="LABEL.noteExamRater"/></label>
          		<div class="input_box">
              		<html:text property="eduTrevalJobDetailDTO.noteExamByName" tabindex="220"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
      		<!--  작업형 -->
      		<div class="field">
          		<label><bean:message key="LABEL.workExam"/></label>
          		<div class="input_box">
              		<html:text property="eduTrevalJobDetailDTO.workExamStatusDesc" tabindex="230"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
      		<div class="field">
          		<label><bean:message key="LABEL.workExamRater"/></label>
          		<div class="input_box">
              		<html:text property="eduTrevalJobDetailDTO.workExamByName" tabindex="240"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
      		<!-- 자격인증여부 -->
      		<div class="field">
          		<label><bean:message key="LABEL.isCertIssue"/></label>
          		<div class="input_box">
              		<html:text property="eduTrevalJobDetailDTO.eduPracticalCertIssueDesc" tabindex="250"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
      		<!-- 판정관 -->
      		<div class="field">
          		<label><bean:message key="LABEL.rater"/></label>
          		<div class="input_box">
              		<html:text property="eduTrevalJobDetailDTO.raterName" tabindex="260"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
      		<!-- 확인일자 -->
      		<div class="field">
          		<label><bean:message key="LABEL.apprDate"/></label>
          		<div class="input_read">
              		<html:text property="eduTrevalJobDetailDTO.eduPracticalCompDate" tabindex="265" readonly="true"/>
          		</div>
      		</div>
			<!-- 비고 -->
           	<div class="field_long">
            	<label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                	<html:textarea property="eduTrevalJobDetailDTO.remark" tabindex="270" styleClass="ta50" />
                </div>
          	</div>
		</div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
