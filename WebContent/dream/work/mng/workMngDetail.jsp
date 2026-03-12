<%--===========================================================================
Work Mng Detail
author  kim21017
version $Id: workMngDetail.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.mng.action.WorkMngDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<html:html>
<head>
<!-- 관리검사 -->
<title><bean:message key='MENU.MNGINSPLAN' /></title>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
<!-- //
var apLocAc;
var sysCode=acSysCode("workMngDetailDTO.mnginslstStatus","workMngDetailDTO.mnginslstStatusDesc","MNGINSLST_STATUS");

function loadPage() 
{
	//일정생성버튼
    checkCreatesched();
    
	if(ckCreate(currentPageId)){
		goInput();
	}
	else validCheck();
	
	setTitle("workMngDetailDTO.description");
    //For Save
    setForUpdate();
    
  //공항명
    apLocAc = new autoC({"workMngDetailDTO.aplocDesc":"full_desc"});
    apLocAc.setTable("TAEQLOC");
    apLocAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       ,"eqloc_lvl_type":"F"
       });
    apLocAc.setKeyName("workMngDetailDTO.aplocId");
    apLocAc.setAcResultMap({
        "workMngDetailDTO.aplocId":"eqloc_id"
    });
    apLocAc.init();
  
    //상태
    acSysDesc("workMngDetailDTO.mnginslstStatusDesc","workMngDetailDTO.mnginslstStatus","MNGINSLST_STATUS",true);
  
    //validCheck();
}

function checkCreatesched()
{
	if(workMngDetailForm.elements['workMngDetailDTO.mnginslstStatus'].value=='S')
    {
		//일정생성 일 때
         hideBtn('createsched');
         hideBtn('confirm');
        // setDisable();
    }
	else
	{
		 showBtn('createsched');
	}	
}


/**
 * 입력
 */
function goInput()
{
    sequenceNextVal('SQAMNGINSLST_ID');
    workMngDetailForm.elements['workMngDetailDTO.mnginslstStatus'].value = 'W';
    sysCode.exec();
   
    hideBtn('createsched');
    hideBtn('confirm');
}
function setSequenceVal(sequenceVal)
{
    workMngDetailForm.elements['workMngDetailDTO.mnginslstId'].value = sequenceVal;
    workMngDetailForm.elements['workMngDetailDTO.mnginslstNo'].value = sequenceVal;
    workMngDetailForm.elements['workMngCommonDTO.mnginslstId'].value = sequenceVal;
}
/**
 * 수정
 */
function goUpdate()
{
	
}

function goOpen(pageId)
{
    goTabPage(pageId);
}

function goTabPage(pageId)
{
    var form = document.workMngDetailForm;

    if(pageId == "maDocLibList" || pageId == "workMngDocLibList")
    {   
        workMngDetailForm.elements['maDocLibCommonDTO.objectId'].value = workMngDetailForm.elements['workMngCommonDTO.mnginslstId'].value;
        workMngDetailForm.elements['maDocLibCommonDTO.objectType'].value = "MNGPLAN";
        workMngDetailForm.elements['maDocLibCommonDTO.description'].value = workMngDetailForm.elements['workMngDetailDTO.description'].value;
        goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
    }
    else
        goCommonTabPage(form, '' , pageId);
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
    if(ckCreate(currentPageId))
    {
    	workMngDetailForm.strutsAction.value = "<%=WorkMngDetailAction.DETAIL_INPUT%>";
    	showBtn('confirm');
        hideBtn('createsched');
    }
    else workMngDetailForm.strutsAction.value = "<%=WorkMngDetailAction.DETAIL_UPDATE%>";
    

	var actionUrl = contextPath + "/workMngDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(workMngDetailForm),'afterSave');
}

	/**
	 * 저장후 호출
	 */
function afterSave(ajaxXmlDoc) {
		//=====================================
		if (!checkHttpXml(ajaxXmlDoc))return;
		//=====================================
		if (parent.findGridRow)parent.findGridRow(workMngDetailForm.elements['workMngDetailDTO.mnginslstId'].value);

		getTopPage().afterSaveAll(currentPageId);
		setTitle("workMngDetailDTO.description");
}

function goConfirm()
{
	workMngDetailForm.strutsAction.value = "<%=WorkMngDetailAction.INSERT_FIELD%>";
    var actionUrl = contextPath + "/workMngDetail.do";
    setModal("현장생성중입니다.");
    XMLHttpPost(actionUrl, FormQueryString(workMngDetailForm),'afterConfirm');
}

function afterConfirm(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc))return;
	//=====================================
	closeModal();
	
    var ifm = getParentIframe("workMngFieldList");
	if(typeof ifm.goSearch == "function"){
		ifm.goSearch();
	    resizeTabFrame(); 
	    alertMessage1('<bean:message key="MESSAGE.MSG003"/>');
	    validCheck();
	}
}

function goCreatesched()
{
    workMngDetailForm.strutsAction.value = "<%=WorkMngDetailAction.PLAN_CREATE%>";
    var actionUrl = contextPath + "/workMngDetail.do";
    setModal("일정생성중입니다.");
    XMLHttpPost(actionUrl, FormQueryString(workMngDetailForm),'afterCreatesched');
}

function afterCreatesched(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc))return;
    //=====================================
	closeModal();
    
    parent.findGridRow(workMngDetailForm.elements['workMngDetailDTO.mnginslstId'].value); 	
    workMngDetailForm.elements['workMngDetailDTO.mnginslstStatus'].value = 'S';
    sysCode.exec();
    hideBtn('createsched');
    //setDisable();
    
    alertMessage1('<bean:message key="MESSAGE.MSG0197"/>');
    
    var ifm = getParentIframe("workMngPerList");
	if(typeof ifm.goSearch == "function"){
		ifm.goSearch();
	    resizeTabFrame(); 
	}
}

/*
 * 현장생성이 되어있는지 확인 
 */
function validCheck()
{
	workMngDetailForm.strutsAction.value = "<%=WorkMngDetailAction.CHECK_VAL%>";
    var actionUrl = contextPath + "/workMngDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(workMngDetailForm),'afterVal');
}

function afterVal(ajaxXmlDoc)
{
	var isValid = '0';
    isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
    if(isValid!='0')
	{
		hideBtn('confirm');
		if(workMngDetailForm.elements['workMngDetailDTO.mnginslstStatus'].value=='W')
		{
			  	showBtn('createsched');
		}
		setDisable(document.getElementById("airportDescDiv"));
	}	
    else if(isValid=='0')
    {
    	hideBtn('createsched');
    }        	
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

	<html:form action="/workMngDetail">
    <html:hidden property="strutsAction" />
    <html:hidden property="workMngCommonDTO.mnginslstId" /> <!-- 관리검사 Key -->
    <html:hidden property="workMngDetailDTO.mnginslstId" />
    <html:hidden property="workMngDetailDTO.mnginslstNo" />
    <html:hidden property="workMngDetailDTO.mnginslstStatus" />
    <html:hidden property="workMngDetailDTO.aplocId" />  
    
    <html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
    <html:hidden property="maDocLibCommonDTO.objectType" />
    <html:hidden property="maDocLibCommonDTO.description" />
    
		<div class="article_box">
			<div class="form_box">
				<!-- 관리검사명-->
				<div class="field">
					<label><bean:message key="LABEL.mngDesc" /></label>
					<div class="input_box">
						<html:text property="workMngDetailDTO.description" tabindex="10" />
					</div>
				</div>
				<!-- 상태 -->
				<div class="field">
					<label><bean:message key="LABEL.status" /></label>
					<div class="input_read">
						<html:text property="workMngDetailDTO.mnginslstStatusDesc" tabindex="20" readonly="true"/>
					</div>
				</div>
				<!-- 공항명 -->
				<div class="field" id="airportDescDiv">
					<label class="check"><bean:message key="LABEL.airportDesc" /></label>
					<div class="input_box">
						<html:text property="workMngDetailDTO.aplocDesc" tabindex="30" />
						<p class="open_spop"><a> <span>조회</span></a></p>
					</div>
				</div>
				
				<div clsss="field_blank"></div>
				
				<!-- 수검시작일자 -->
				<div class="field">
					<label><bean:message key="LABEL.startDate" /></label>
					<div class="input_box">
						<html:text property="workMngDetailDTO.startDate" tabindex="50" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 수검종료일자 -->
				<div class="field">
					<label><bean:message key="LABEL.endDate" /></label>
					<div class="input_box">
						<html:text property="workMngDetailDTO.endDate" tabindex="60" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 비고 -->
				<div class="field_long">
					<label><bean:message key="LABEL.remark" /></label>
					<div class="input_box">
						<html:textarea property="workMngDetailDTO.remark" styleClass="ta50" tabindex="70" />
					</div>
				</div>
			</div>
			<!-- End of Form_box -->
		</div>
		<!-- End of Article_box -->
	</html:form>
</body>
</html:html>
