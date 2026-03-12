
<%--===========================================================================
상세
author  kim21017
version $Id: rcmPmtaskCdDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ page import="common.bean.User"%>
<%@page import="dream.rcm.fmea.action.RcmFmeaCdDetailAction"%>
<html>
<head>
<!--답변사항 -->
<title><bean:message key="LABEL.questionPoint"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var failureMo,failureCa,failureRe;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else goUpdate();
	
	setTitle("rcmFmeaCdDetailDTO.mofailDesc");
	setForUpdate();
	
	/** 모드  */ 
	failureMo = new autoC({"rcmFmeaCdDetailDTO.mofailDesc":"failName"});
    failureMo.setTable("TAFAILURE");
    failureMo.setAcResultMap({
        "rcmFmeaCdDetailDTO.mofailId":"failure_id",
        "rcmFmeaCdDetailDTO.mofcd":"failure_no"
    });
    failureMo.setAcConditionMap({
  	   "fail_type":"MO"
  	   });
    failureMo.setKeyName("rcmFmeaCdDetailDTO.mofailId");
    failureMo.init();
    
	/** 원인 */
    failureCa = new autoC({"rcmFmeaCdDetailDTO.cafailDesc":"failName"});
    failureCa.setTable("TAFAILURE");
    failureCa.setAcResultMap({
    	"rcmFmeaCdDetailDTO.cafailId":"failure_id",
        "rcmFmeaCdDetailDTO.cafcd":"failure_no"
    });
    failureCa.setAcConditionMap({
  	   "fail_type":"CA"
  	   });
    failureCa.setKeyName("rcmFmeaCdDetailDTO.cafailId");
    failureCa.init();
    
    
    /** 영향 */
    failureRe = new autoC({"rcmFmeaCdDetailDTO.effailDesc":"failName"});
    failureRe.setTable("TAFAILURE");
    failureRe.setAcResultMap({
    	"rcmFmeaCdDetailDTO.effailId":"failure_id",
        "rcmFmeaCdDetailDTO.effcd":"failure_no"
    });
    failureRe.setAcConditionMap({
  	   "fail_type":"EF"
  	   });
    failureRe.setKeyName("rcmFmeaCdDetailDTO.effailId");
    failureRe.init();
}

function goUpdate()
{
	setReadOnly("rcmFmeaCdDetailDTO.mofailDesc");
}

function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQARCMFMEACD_ID');
}

function setSequenceVal(sequenceVal)
{
	rcmFmeaCdDetailForm.elements['rcmFmeaCdDetailDTO.rcmfmeaCdId'].value = sequenceVal;
}

function goSave(){
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	
	if(ckCreate(currentPageId)) rcmFmeaCdDetailForm.strutsAction.value = '<%=RcmFmeaCdDetailAction.RCM_FMEA_CD_DETAIL_INPUT%>';
	else rcmFmeaCdDetailForm.strutsAction.value = '<%= RcmFmeaCdDetailAction.RCM_FMEA_CD_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/rcmPmtaskCdDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(rcmFmeaCdDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(rcmFmeaCdDetailForm.elements['rcmFmeaCdDetailDTO.rcmfmeaCdId'].value);

    getTopPage().afterSaveAll(currentPageId);
    
    goUpdate();
}

//-->
</script>

</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/rcmPmtaskCdDetail.do">
<html:hidden property="strutsAction"/>
<html:hidden property="rcmFmeaCommonDTO.rcmfmeaId"/>
<html:hidden property="rcmFmeaCdDetailDTO.rcmfmeaCdId"/>
<html:hidden property="rcmFmeaCdDetailDTO.mofcd" />
<html:hidden property="rcmFmeaCdDetailDTO.mofailId" />
<html:hidden property="rcmFmeaCdDetailDTO.cafcd" />
<html:hidden property="rcmFmeaCdDetailDTO.cafailId" />
<html:hidden property="rcmFmeaCdDetailDTO.effcd" />
<html:hidden property="rcmFmeaCdDetailDTO.effailId" />

    <!-- searchbox 박스 Line -->
	<div class="article_box">
			<div class="form_box">
				<!-- 고장모드 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.mofailDesc"/></label>
					<div class="input_read">
						<html:text property="rcmFmeaCdDetailDTO.mofailDesc" tabindex="10" readonly="true"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 고장원인 -->
				<div class="field">
					<label><bean:message key="LABEL.caCd"/></label>
					<div class="input_read">
						<html:text property="rcmFmeaCdDetailDTO.cafailDesc" tabindex="20" readonly="true" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 고장영향 -->
				<div class="field">
					<label><bean:message key="LABEL.effailDesc"/></label>
					<div class="input_read">
						<html:text property="rcmFmeaCdDetailDTO.effailDesc" tabindex="30" readonly="true" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 비고 -->
				<div class="field_long">
					<label><bean:message key="LABEL.remark"/></label>
					<div class="input_read">
						<html:textarea property="rcmFmeaCdDetailDTO.remark" styleClass="ta50" tabindex="50" readonly="true" />
					</div>
				</div>
			</div>
	</div><!--article_box end-->
</html:form> 
</body>
</html>