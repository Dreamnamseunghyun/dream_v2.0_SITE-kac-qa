<%--===========================================================================
근무보고(현장) - 상세
author  youngjoo38
version $Id$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.work.report.field.action.KacWorkReportFieldAction" %>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html>
<head>
<title><bean:message key="PAGE.kacWorkReportFieldDetail"/>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
var eqLocDescAc, empAc;

function loadPage() 
{
	setForUpdate();
	
	setFunction();
	
	if(ckCreate(currentPageId)) goInput();
	else 
	{
		goUpdate();
	}
	
	setTitle("kacWorkReportFieldDTO.eqLocDesc");
}

function setFunction()
{
	//현장명
    eqLocDescAc = new autoC({"kacWorkReportFieldDTO.eqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setKeyName("kacWorkReportFieldDTO.eqLocId");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	  ,"eqloc_lvl_type":"L"
 	});
    eqLocDescAc.setAcResultMap({
        "kacWorkReportFieldDTO.eqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
	
	//근무형태
    acSysDesc("kacWorkReportFieldDTO.workTypeDesc","kacWorkReportFieldDTO.workType","WRKTIME_TYPE",true);
	
	//보고자
    empAc = new autoC({"kacWorkReportFieldDTO.empName":"emp_name"});
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "kacWorkReportFieldDTO.empId":"emp_id"
    });
    empAc.setKeyName("kacWorkReportFieldDTO.empId");
    empAc.init();
	
}

function goInput()
{
	sequenceNextVal('SQAWRKRPTFIELD_ID');

	//현장명
	if(loginUser.eqLocId!='null'){
		kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.eqLocId'].value     = loginUser.eqLocId;
		kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.eqLocDesc'].value   = loginUser.eqLocDesc; 
	}
	
	//근무일자
	kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.workDate'].value = getToday();
	
	//보고자
	if(loginUser.empId!='null'){
		kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.empId'].value     = loginUser.empId;
		kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.empName'].value   = loginUser.empName; 
	}
}

function setSequenceVal(sequenceVal)
{
	kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.wrkRptFieldId'].value = sequenceVal;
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

/*
 * 중복체크
 * 현장명, 근무일자, 근무형태는 중복 저장할 수 없음.
 */
function validCheck()
{
    var actionUrl = contextPath + "/kacWorkReportFieldDetail.do";
    var param =  "&strutsAction=" + '<%= KacWorkReportFieldAction.VALID_CHECK %>'
              +  "&" + FormQueryString(kacWorkReportFieldForm);
    XMLHttpPostVal(actionUrl, param, 'afterValidCheck');
}

function afterValidCheck(ajaxXmlDoc)
{
    var isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
    
    if(isValid != '0')
    {        
   	 closeModal();
        alertMessage1("<bean:message key='MESSAGE.MSG0009'/>");
    }
    else
   	 goSaveAction();
}

function goSaveAction()
{
	//strutsAction 셋팅.
	if(ckCreate(currentPageId)) kacWorkReportFieldForm.strutsAction.value = '<%=KacWorkReportFieldAction.DETAIL_INPUT%>';
	else kacWorkReportFieldForm.strutsAction.value = '<%=KacWorkReportFieldAction.DETAIL_UPDATE%>';
	
	var actionUrl = contextPath + "/kacWorkReportFieldDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(kacWorkReportFieldForm), 'afterSave');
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
    	 parent.findGridRow(kacWorkReportFieldForm.elements['kacWorkReportFieldDTO.wrkRptFieldId'].value);

     getTopPage().afterSaveAll(currentPageId);
     setTitle("kacWorkReportFieldDTO.eqLocDesc");
 }

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/kacWorkReportFieldDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="kacWorkReportFieldDTO.wrkRptFieldId" />
	<html:hidden property="kacWorkReportFieldDTO.eqLocId" />
	<html:hidden property="kacWorkReportFieldDTO.workType" />
	<html:hidden property="kacWorkReportFieldDTO.empId" />
	<div class="article_box">
		<div class="form_box">
			<div class="field">
				<label class="check">현장명</label>
				<div class="input_box">
					<html:text property="kacWorkReportFieldDTO.eqLocDesc"  tabindex="100" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<div class="field">
				<label class="check">근무일자</label>
				<div class="input_box">
					<html:text property="kacWorkReportFieldDTO.workDate" tabindex="200" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>			
			<div class="field">
				<label class="check">근무형태</label>
				<div class="input_box">
					<html:text property="kacWorkReportFieldDTO.workTypeDesc"  tabindex="300" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<div class="field">
				<label class="check">보고자</label>
				<div class="input_box">
					<html:text property="kacWorkReportFieldDTO.empName" tabindex="400"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<div class="field">
				<label class="check">근무인원(명)</label>
				<div class="input_box">
					<html:text property="kacWorkReportFieldDTO.empCnt" tabindex="500" styleClass="num"/>
				</div>
			</div>
			<div class="field">
				<label>최종수정일자</label>
				<div class="input_read">
					<html:text property="kacWorkReportFieldDTO.updDateTime" tabindex="600" readonly="true" />
				</div>
			</div>		
			<div class="field_long">
				<label>비고</label>
				<div class="input_box">
					<html:textarea property="kacWorkReportFieldDTO.remark" styleClass="ta50" tabindex="700" />
				</div>
			</div>	
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>