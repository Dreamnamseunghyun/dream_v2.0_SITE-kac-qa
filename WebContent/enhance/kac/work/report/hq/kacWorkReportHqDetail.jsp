<%--===========================================================================
근무보고(본사) - 상세
author  js.lee
version $Id$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.work.report.hq.action.KacWorkReportHqAction" %>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html>
<head>
<!-- 근무보고(본사) -->
<title><bean:message key="PAGE.kacWorkReportHqDetail"/>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">

var empAc;
function loadPage() 
{
	setForUpdate();
	
	setFunction();
	
	if(ckCreate(currentPageId)) goInput();
	else 
	{
		goUpdate();
	}
	
	setTitle("kacWorkReportHqDTO.workDate","kacWorkReportHqDTO.workTypeDesc");
}

function setFunction()
{
	// 근무형태
    acSysDesc("kacWorkReportHqDTO.workTypeDesc","kacWorkReportHqDTO.workType","WRKTIME_TYPE" ,true);
	
	// 본사담당자
    empAc = new autoC({"kacWorkReportHqDTO.empName":"emp_name"});
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "kacWorkReportHqDTO.empId":"emp_id"
    });
    empAc.setKeyName("kacWorkReportHqDTO.empId");
    empAc.init();
	
}

function goInput()
{
	sequenceNextVal('SQAWRKRPTHQ_ID');
	
	// 근무일자
	kacWorkReportHqForm.elements['kacWorkReportHqDTO.workDate'].value = getToday();
	
	// 본사담당자
	if(!isNull(loginUser.empId) && !isNull(loginUser.empName))
	{
		kacWorkReportHqForm.elements['kacWorkReportHqDTO.empId'].value     = loginUser.empId;
		kacWorkReportHqForm.elements['kacWorkReportHqDTO.empName'].value   = loginUser.empName; 
	}
}

function setSequenceVal(sequenceVal)
{
	kacWorkReportHqForm.elements['kacWorkReportHqDTO.wrkRptHqId'].value = sequenceVal;
}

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
	
	validCheck();
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	
   	 parent.findGridRow(kacWorkReportHqForm.elements['kacWorkReportHqDTO.wrkRptHqId'].value);

	getTopPage().afterSaveAll(currentPageId);
 	setTitle("kacWorkReportHqDTO.workDate","kacWorkReportHqDTO.workTypeDesc");
    goUpdate();
 }
 
 /**
  * 중복체크
  */
 function validCheck()
 {
     var actionUrl = contextPath + "/kacWorkReportHqDetail.do";
     var param =  "&strutsAction=" + '<%= KacWorkReportHqAction.VALID_CHECK %>'
               +  "&" + FormQueryString(kacWorkReportHqForm);
     XMLHttpPostVal(actionUrl, param, 'afterValidCheck');
 }
 
 function afterValidCheck(ajaxXmlDoc)
 {
     var isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
     
     if(isValid != '0')
     {        
    	 closeModal();
         alertMessage1("<bean:message key='MESSAGE.MSG0009' />");
     }
     else
    	 goSaveAction();
 }
 
 function goSaveAction()
 {
	//strutsAction 셋팅.
	if(ckCreate(currentPageId)) kacWorkReportHqForm.strutsAction.value = "<%=KacWorkReportHqAction.DETAIL_INPUT%>";
	else kacWorkReportHqForm.strutsAction.value = '<%=KacWorkReportHqAction.DETAIL_UPDATE%>';
	
	var actionUrl = contextPath + "/kacWorkReportHqDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(kacWorkReportHqForm), 'afterSave');
 }

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/kacWorkReportHqDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="kacWorkReportHqDTO.wrkRptHqId" />
	<html:hidden property="kacWorkReportHqDTO.workType" />
	<html:hidden property="kacWorkReportHqDTO.empId" />
	<div class="article_box">
		<div class="form_box">
			<div class="field">
				<label class="check">일자</label>
				<div class="input_box">
					<html:text property="kacWorkReportHqDTO.workDate" tabindex="110" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>			
			<div class="field">
				<label class="check">근무형태</label>
				<div class="input_box">
					<html:text property="kacWorkReportHqDTO.workTypeDesc"  tabindex="120" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<div class="field">
				<label class="check">본사담당자</label>
				<div class="input_box">
					<html:text property="kacWorkReportHqDTO.empName" tabindex="130"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<div class="field_long">
				<label>공지사항</label>
				<div class="input_box">
					<html:textarea property="kacWorkReportHqDTO.remark" styleClass="ta50" tabindex="140" />
				</div>
			</div>	
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>