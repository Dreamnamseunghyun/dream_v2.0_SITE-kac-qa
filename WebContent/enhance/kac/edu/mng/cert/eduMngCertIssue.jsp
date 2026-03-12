<%--===========================================================================
자격증관리 이력
author  kim21017
version $Id: eduMngCertIssue.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="enhance.kac.edu.mng.cert.action.EduMngCertHistDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<html>
<head>
<!-- 자격증관리 이력-->
<title><bean:message key="LABEL.certifi"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	goInput();

	setForUpdate();
	
	// 자격증 종류
    acSysDesc("eduMngCertHistDetailDTO.eduUsrcertTypeDesc","eduMngCertHistDetailDTO.eduUsrcertType","EDUUSRCERT_TYPE",true);
}

function afterAutoCmpt(name){
	if(name == "eduMngCertHistDetailDTO.eduUsrcertTypeDesc")
	{	
		var arr1 = M$("eduMngCertHistDetailDTO.issueDate").value.split('-');
		var issueDate = new Date(arr1[0],arr1[1]-1,arr1[2]);
		
		// 자격증 : 유효일자  = 취득일자(issue_date) + 5년(Y)
		if(M$("eduMngCertHistDetailDTO.eduUsrcertType").value == "A")
		{
			eduMngCertHistDetailForm.elements['eduMngCertHistDetailDTO.expDate'].value = getMinusDay2(getAddMonthsUTC(issueDate, 60),1);
		} 
		// 임시자격증 : 유효일자  = 취득일자(issue_date) + 6개월(M)
		else if(M$("eduMngCertHistDetailDTO.eduUsrcertType").value == "T")
		{
			eduMngCertHistDetailForm.elements['eduMngCertHistDetailDTO.expDate'].value = getMinusDay2(getAddMonthsUTC(issueDate, 6),1);
		}
	}
}


	

function goInput()
{
	sequenceNextVal('SQAEDUUSRCERTH_ID');
	//취득일자 세팅
	eduMngCertHistDetailForm.elements['eduMngCertHistDetailDTO.issueDate'].value = getToday();
	
	// 자격증 상태
	eduMngCertHistDetailForm.elements['eduMngCertHistDetailDTO.eduUsrcertHStatus'].value = "I";
	eduMngCertHistDetailForm.elements['eduMngCertHistDetailDTO.eduUsrcertHStatusDesc'].value = "I"; 
	valSysDir('eduMngCertHistDetailDTO.eduUsrcertHStatus', 'eduMngCertHistDetailDTO.eduUsrcertHStatusDesc', 'EDUUSRCERTH_STATUS', true);
}

function afterValSysDir()
{
	setTitle("eduMngCertHistDetailDTO.eduUsrcertHStatusDesc");
}

function setSequenceVal(sequenceVal)
{
	eduMngCertHistDetailForm.elements['eduMngCertHistDetailDTO.eduUsrcertHistId'].value = sequenceVal;
}

function goUpdate()
{
}

function goTabPage(pageId)
{
	var form = document.eduMngCertHistDetailForm;
	
	if(pageId == "maDocLibList" || pageId == "eduMngCertIssueDocLibList")
	{
		eduMngCertHistDetailForm.elements['maDocLibCommonDTO.objectId'].value = eduMngCertHistDetailForm.elements['eduMngCertCommonDTO.eduUsrcertHistId'].value;
		eduMngCertHistDetailForm.elements['maDocLibCommonDTO.objectType'].value = "EDUMNGCERTISSUE";  //=docDesc
		eduMngCertHistDetailForm.elements['maDocLibCommonDTO.description'].value = eduMngCertHistDetailForm.elements['eduMngCertDetailDTO.eduUsrcertTypeDesc'].value;
		goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
	}
	else
	{
		goCommonTabPage(form, '' , pageId);	
	}
}

function goCertissue()
{
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;

	//strutsAction 셋팅.
	eduMngCertHistDetailForm.strutsAction.value = '<%=EduMngCertHistDetailAction.EDU_MNG_CERT_HIST_ISSUE_INPUT%>'; 
	var actionUrl = contextPath + "/eduMngCertIssue.do";
	XMLHttpPost(actionUrl, FormQueryString(eduMngCertHistDetailForm), 'afterCertissue');
}

function afterCertissue(ajaxXmlDoc)
{
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	var eduUsrCertId=eduMngCertHistDetailForm.elements['eduMngCertCommonDTO.eduUsrcertId'].value;
	
	openUbiReport("certification", "compNo="+loginUser.compNo+"&eduUsrCertId="+eduUsrCertId);
	parent.parent.findGridRow(eduMngCertHistDetailForm.elements['eduMngCertCommonDTO.eduUsrcertId'].value);
	
	getTopPage().goOpen();
	goCloseLayer();
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/eduMngCertIssue.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="eduMngCertCommonDTO.eduUsrcertId"/>
	<html:hidden property="eduMngCertCommonDTO.empId"/>
	<html:hidden property="eduMngCertHistDetailDTO.eduUsrcertHistId"/>
	<html:hidden property="eduMngCertHistDetailDTO.eduUsrcertType"/>
	<html:hidden property="eduMngCertHistDetailDTO.eduUsrcertHStatus"/>
	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.description" />
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.certifi"/></div>
			</div>
			<div class="function_box detail">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>
				<div class="fb_group2">
				</div>
			</div>
		</div><!--sheader_box end-->
		
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 고시번호 -->
			<div class="field">
				<label><bean:message key="LABEL.noticeNo"/></label>
				<div class="input_box">
					<html:text property="eduMngCertHistDetailDTO.noticeNo" tabindex="10"/>
				</div>
			</div>
			<!-- 종류 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.certType"/></label>
				<div class="input_box">
					<html:text property="eduMngCertHistDetailDTO.eduUsrcertTypeDesc" tabindex="20"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 형태 -->
			<div class="field">
				<label><bean:message key="LABEL.empCertStatus"/></label>
				<div class="input_read">
					<html:text property="eduMngCertHistDetailDTO.eduUsrcertHStatusDesc" tabindex="30" readonly="true"/>
				</div>
			</div>
			<!-- 발급기관 -->
			<div class="field">
				<label><bean:message key="LABEL.issueOrg"/></label>
				<div class="input_box">
					<html:text property="eduMngCertHistDetailDTO.issueAuth" tabindex="40"/>
				</div>
			</div>
			<!-- 취득일자 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.acqDate"/></label>
				<div class="input_box">
					<html:text property="eduMngCertHistDetailDTO.issueDate" tabindex="50"/>
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 유효일자 -->
			<div class="field">
				<label><bean:message key="LABEL.validDate"/></label>
				<div class="input_box">
					<html:text property="eduMngCertHistDetailDTO.expDate" tabindex="60"/>
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 교육훈련과정 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.eduTrain"/></label>
				<div class="input_box">
					<html:text property="eduMngCertHistDetailDTO.eduTrain" tabindex="70"  />
				</div>
			</div>
			<!-- 시설 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.equipDesc"/></label>
				<div class="input_box">
					<html:text property="eduMngCertHistDetailDTO.eqDesc" tabindex="80" />
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="eduMngCertHistDetailDTO.remark" tabindex="90" styleClass="ta50"/>
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
	</div> <!--  end section_wrap -->
</html:form> 
</body>
</html>