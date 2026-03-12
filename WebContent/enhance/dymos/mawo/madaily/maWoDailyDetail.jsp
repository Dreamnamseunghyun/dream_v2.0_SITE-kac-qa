<%--===========================================================================
 - 상세
author  kim21017
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="enhance.dymos.mawo.madaily.action.MaWoDailyDetailAction"%>
<%@ page import="common.bean.User"%>
<%
    User loginUser = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html:html>
<head>
<title><bean:message key='LABEL.woNo' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
function loadPage() 
{
	//결재보기에서 열었을때.
	if(parent.currentPageId == "appReadyList") setDisableAll();
	
	if(ckCreate(currentPageId)) goInput();
	else 
	{
		goUpdate(); 
	}
	
	setTitle("maWoDailyDetailDTO.woDate", "maWoDailyDetailDTO.woDept");
	
	setForUpdate();
	if("<%=loginUser.getCompNo()%>" == "140"&&loginUser.plant=='SLP'){
		
	}else if("<%=loginUser.getCompNo()%>" == "150"&&loginUser.plant=='GA'){
		
	}else{
		goTabPage("maAppPrcList");
	}
	
}
	
function goTabPage(pageId)
{
	var form = document.maWoDailyDetailForm;

	maWoDailyDetailForm.elements['appReqCommonDTO.objectId'].value = maWoDailyDetailForm.elements['maWoDailyDetailDTO.wodaylistId'].value;
	maWoDailyDetailForm.elements['appReqCommonDTO.apprType'].value = "WODAY";
	
	goCommonTabPage(form, '' , pageId);  
}

function goInput()
{}

function goUpdate()
{
	//setDisableAll();
	/* if(maWoDailyDetailForm.elements['maWoDailyDetailDTO.pmRepMethodType'].value=='WO'){
		setDisableAll();
	}else{
		setEnableAll();
	} */
		
	if (parent.findGridRow) parent.findGridRow(maWoDailyDetailForm.elements['maWoDailyDetailDTO.wodaylistId'].value);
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
	if(!ckCreate(currentPageId)) 
		maWoDailyDetailForm.strutsAction.value = '<%=MaWoDailyDetailAction.WO_DAILY_DETAIL_UPDATE%>';
	
	var actionUrl = contextPath + "/maWoDailyDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maWoDailyDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
function afterSave(ajaxXmlDoc)
{
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	//maWoDailyDetailForm.elements['maWoDailyDetailDTO.wodaylistId'].value = maWoDailyDetailForm.elements['maWoDailyCommonDTO.wodaylistId'].value;
	if (parent.findGridRow)	parent.findGridRow(maWoDailyDetailForm.elements['maWoDailyDetailDTO.wodaylistId'].value);
    
	getTopPage().afterSaveAll(currentPageId);
}

 
 function goApproval()
 {
	 var wodaylistId = maWoDailyDetailForm.elements['maWoDailyDetailDTO.wodaylistId'].value;
	 
	 //APPR_TYPE:결재구분상태[예:일일작업:WODAY] , OBJECT_ID, 
	 appAction(wodaylistId, "WODAY");
 }
 
 function appAction(objectId, apprType)
 {
	 var param = "strutsAction="+strutsActionApproval + 
		        "&appReqCommonDTO.objectId="+objectId +
	 			"&appReqCommonDTO.apprType=" + apprType;
	  
	 openLayerPopup("appReqDetail",param);
 }
 
 function afterApproval()
 {
	if (parent.findGridRow)	parent.findGridRow(maWoDailyDetailForm.elements['maWoDailyDetailDTO.wodaylistId'].value);
	goClose('maWoDailyDetail');
 }

 /**
  * Print 버튼 클릭
  */
 function goPrint()
 {
 	
 	var url   = contextPath + "/maWoDailyDetail.do";
 	var param = "maWoDailyDetailDTO.wodaylistId="+ maWoDailyDetailForm.elements['maWoDailyDetailDTO.wodaylistId'].value;
 	
 	openPrintView(url, param);
 }
 function goWodailypdf()
 {
	 if("<%=loginUser.getCompNo()%>" == "150"&&loginUser.plant=='GA'){
		 reportCall('gaDailyShiftReport','gaDailyShiftReport', "<%=loginUser.getCompNo()%>", "<%=loginUser.getUserId()%>",maWoDailyDetailForm.elements['maWoDailyDetailDTO.woDate'].value); 
	}else{
		goPrint();
	}
 }
 
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maWoDailyDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="appReqCommonDTO.objectId"/>
	<html:hidden property="appReqCommonDTO.apprType"/>

	<html:hidden property="maWoDailyCommonDTO.wodaylistId" />
	
	<html:hidden property="maWoDailyDetailDTO.wodaylistId" />
	<div class="article_box">
		<div class="form_box">
			<!-- 일자 -->
			<div class="field">
				<label><bean:message key="LABEL.woDate"/></label>
				<div class="input_read">
					<html:text property="maWoDailyDetailDTO.woDate" readonly="true"/>
				</div>
			</div>
			<!-- 부서 -->
			<div class="field">
				<label><bean:message key="LABEL.dept"/></label>
				<div class="input_read">
					<html:text property="maWoDailyDetailDTO.woDept" readonly="true"/>
				</div>
			</div>
			<!-- 전체(건수) -->
			<div class="field">
				<label><bean:message key="LABEL.totCnt"/></label>
				<div class="input_read">
					<html:text property="maWoDailyDetailDTO.totCnt" readonly="true" styleClass="num"/>
				</div>
			</div>
			<!-- 예방보전(건수) -->
			<div class="field">
				<label><bean:message key="LABEL.pmCnt"/></label>
				<div class="input_read">
					<html:text property="maWoDailyDetailDTO.pmCnt" readonly="true" styleClass="num"/>
				</div>
			</div>
			<!-- 고장조치(건수) -->
			<div class="field">
				<label><bean:message key="LABEL.bmCnt"/></label>
				<div class="input_read">
					<html:text property="maWoDailyDetailDTO.bmCnt" readonly="true" styleClass="num"/>
				</div>
			</div>
			<!-- 설비개선(건수) -->
			<div class="field">
				<label><bean:message key="LABEL.cmCnt"/></label>
				<div class="input_read">
					<html:text property="maWoDailyDetailDTO.cmCnt" readonly="true" styleClass="num"/>
				</div>
			</div>
			<!-- 작성자 -->
			<div class="field">
				<label><bean:message key="LABEL.updBy"/></label>
				<div class="input_read">
					<html:text property="maWoDailyDetailDTO.updBy" readonly="true"/>
				</div>
			</div>
			<!-- 진행상태 -->
			<div class="field">
				<label><bean:message key="LABEL.proStatus"/></label>
				<div class="input_read">
					<html:text property="maWoDailyDetailDTO.wodaylistStatusDesc" readonly="true"/>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maWoDailyDetailDTO.remark" styleClass="ta50" tabindex="190" />
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>