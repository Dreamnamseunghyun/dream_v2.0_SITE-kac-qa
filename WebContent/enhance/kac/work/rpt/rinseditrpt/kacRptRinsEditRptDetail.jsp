<%--===========================================================================
점검결과수정결재 - 상세
author  kane9529
version $Id$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.work.rpt.rinseditrpt.action.KacRptRinsEditRptAction" %>
<%@ page import="enhance.kac.work.rpt.rinseditrptsub.action.KacRptRinsEditRptSubAction" %>
<%@ page import="dream.pers.appreq.action.AppReqDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html>
<head>
<!-- 근무보고(본사) -->
<title><bean:message key="PAGE.kacRptRinsEditRptDetail"/>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">

var empAc;
function loadPage() 
{
	setPageButton();
	
	setForUpdate();
	
	if(ckCreate(currentPageId)) goInput();
	else 
	{
		if(kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.apprStatus'].value == 'W' )
		{
			goUpdate();
		}
		else
		{
			setDisableAll();
			setPageButton();
		}
	}
	
	setTitle("kacRptRinsEditRptDTO.zinsupdrptId","kacRptRinsEditRptDTO.title");
}

function setPageButton()
{
	var status = $('input[name="kacRptRinsEditRptDTO.apprStatus"]').val();
	if(status == 'W' )// 작성중, 반려
	{
		$(".b_apprecall").hide();
		$(".b_app").show();
	}
	else if(status == 'R') //결재요청중
	{
		$(".b_apprecall").show();
		$(".b_app").hide();
	}
	else
	{
		$(".b_apprecall").hide();
		$(".b_app").hide();
	}
	if(parent.currentPageId == "appReadyList") setDisableAll();
}

function goInput()
{
	sequenceNextVal('SQAZINSUPDRPT_ID');
	
	kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.empId'].value     = loginUser.empId;
	kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.empName'].value   = loginUser.empName; 
	kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.deptId'].value     = loginUser.deptId;
	kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.deptDesc'].value   = loginUser.deptDesc; 
	kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.apprStatus'].value   = 'W'; 
	kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.apprStatusDesc'].value   = '작성중'; 
}

function setSequenceVal(sequenceVal)
{
	kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value = sequenceVal;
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
	
	goSaveAction();
		
// 	if(checkValidation()) return;
	
// 	validCheck();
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
   	 parent.findGridRow(kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value);

	getTopPage().afterSaveAll(currentPageId);
	setTitle("kacRptRinsEditRptDTO.zinsupdrptId","kacRptRinsEditRptDTO.title");
	
	parent.goOpen();
//     goUpdate();
 }
 
 function goApp()
 {
 	var manualId = kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value;

     appAction(manualId, 'INSUPDRPT');
 }

 function appAction(objectId, apprType)
 {
 	 var param = "strutsAction="+strutsActionApproval + 
 		        "&appReqCommonDTO.objectId="+objectId +
 	 			"&appReqCommonDTO.apprType=" + apprType +
 	            "&appReqCommonDTO.title="+M$("kacRptRinsEditRptDTO.title").value 
 	            ;
 	  
 	 openLayerPopup("appReqDetail",param);
 }

 function afterApproval()
 {
 	if (parent.findGridRow)	parent.findGridRow(kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value);
 	parent.goOpen();
 }
 
function goApprecall()
{
	var url = contextPath + "/appReqDetail.do"; 
	var param = "&strutsAction=" + '<%=AppReqDetailAction.APP_REQ_WITHDRAW%>' +
	"&" + "appReqDetailDTO.objectId=" + kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value +
	"&" + "appReqDetailDTO.apprType=INSUPDRPT";
		
	XMLHttpPostVal(url, param, 'afterWithdraw');
}
 
function afterWithdraw(ajaxXmlDoc)
{
	alertMessage1("결재를 회수하였습니다.");
	
	if (parent.findGridRow)	parent.findGridRow(kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value);
	
	parent.goOpen();
} 

 function goSaveAction()
 {
	//strutsAction 셋팅.
	if(ckCreate(currentPageId)) kacRptRinsEditRptForm.strutsAction.value = "<%=KacRptRinsEditRptAction.DETAIL_INPUT%>";
	else kacRptRinsEditRptForm.strutsAction.value = '<%=KacRptRinsEditRptAction.DETAIL_UPDATE%>';
	
	var actionUrl = contextPath + "/kacRptRinsEditRptDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(kacRptRinsEditRptForm), 'afterSave');
 }

 function goTabPage(pageId)
 {
 	var form = document.kacRptRinsEditRptForm;
 	
	goCommonTabPage(form, '', pageId);
 }
 
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/kacRptRinsEditRptDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="kacRptRinsEditRptDTO.zinsupdrptId" />
	<html:hidden property="kacRptRinsEditRptDTO.apprStatus" />
	<html:hidden property="kacRptRinsEditRptDTO.empId" />
	<html:hidden property="kacRptRinsEditRptDTO.deptId" />
	<html:hidden property="kacRptRinsEditRptDTO.pmKind" />
	<div class="article_box">
		<div class="form_box">
		
			<div class="field_long">
				<label>제목</label>
				<div class="input_box">
					<html:text property="kacRptRinsEditRptDTO.title"  tabindex="110" />
				</div>
			</div>
			
			<div class="field_long">
				<label>내용</label>
				<div class="input_box">
					<html:textarea property="kacRptRinsEditRptDTO.contents" styleClass="ta50" tabindex="120" />
				</div>
			</div>
			
			<div class="field">
				<label>작성자</label>
				<div class="input_box">
					<html:text property="kacRptRinsEditRptDTO.empName" tabindex="130" readonly="true"/>
				</div>
			</div>			
			
			<div class="field">
				<label>작성부서</label>
				<div class="input_box">
					<html:text property="kacRptRinsEditRptDTO.deptDesc"  tabindex="140" readonly="true"/>
				</div>
			</div>
			
			<div class="field">
				<label>상태</label>
				<div class="input_box">
					<html:text property="kacRptRinsEditRptDTO.apprStatusDesc" tabindex="150" readonly="true"/>
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>