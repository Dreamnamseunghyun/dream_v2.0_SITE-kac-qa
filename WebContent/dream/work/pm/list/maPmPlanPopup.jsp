<%--===========================================================================
예방작업기준 - 상세
author  jung7126
version $Id: maPmMstrDetail.jsp,v 1.0 2015/12/04 04:13:54 jung7126 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ page import="dream.work.pm.list.action.MaPmPlanPopupAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="common.bean.User"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html:html>
<head>
<!-- 예방작업기준 -->
<title><bean:message key='LABEL.eIns' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">

function loadPage() 
{
	setFunction();
	
	if(ckCreate(currentPageId)) goInput();
}
function setFunction()
{
//     acSysDesc("maPmPlanPopupDTO.pmTypeDesc", "maPmPlanPopupDTO.pmType", "PMI_TYPE", true); 

    pmTypeAc = new autoC({"maPmPlanPopupDTO.pmTypeDesc":"description"});
    pmTypeAc.setTable("TACDSYSD");
    pmTypeAc.setAcConditionMap({
        "list_type":"PMI_TYPE"
        ,"is_use":"Y"
        ,"param3":"PMI"
    });
    pmTypeAc.setAcResultMap({
        "maPmPlanPopupDTO.pmType":"cdsysd_no"
    });
    pmTypeAc.setKeyName("maPmPlanPopupDTO.pmType");
    pmTypeAc.init();

}
function goInput()
{
	
}
function goCreate()
{
	//================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;
    maPmPlanPopupForm.strutsAction.value = '<%=MaPmPlanPopupAction.PM_EVENT_INSERT%>';
    
    var actionUrl = contextPath + "/maPmPlanPopup.do";
    XMLHttpPost(actionUrl, FormQueryString(maPmPlanPopupForm), 'afterCreate');
}

function afterCreate(ajaxXmlDoc)
 {
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
	
   	/* 
   		특별점검일추가(특정페이지)
   		특별점검일추가button이 있는 페이지 >> maPmMstrPopup >> maPmPlanPopup 
   		objectType을 정해서 해당페이지에서 보냄>> mapmMstrPopup.objecType>>> mapmPlanPopup.objectType
   	*/
   	var reqIfm="";
     //objectType은 원하는 페이지에서 타입을 정해서 보내준다 
    if(maPmPlanPopupForm.elements['maPmPlanPopupDTO.objectType'].value=="REQRES")
	{
		reqIfm = getParentIframe("maWoReqResList");
	    reqIfm.maWoReqResListForm.elements['maWoReqResListDTO.eventDate'].value=maPmPlanPopupForm.elements['maPmPlanPopupDTO.pmDate'].value;
	    reqIfm.maWoReqResListForm.elements['maWoReqResListDTO.eventRemark'].value=maPmPlanPopupForm.elements['maPmPlanPopupDTO.remark'].value;
	    if(typeof reqIfm.eventAdd == "function"){
	    	reqIfm.eventAdd();
	    }
	}		 
    	
	
     getTopPage().goSearch();
     getTopPage().alertMessage1('<bean:message key="MESSAGE.MSG052"/>');
     
    //부모창 닫기
     var ifm=getIframeContent();
     ifm.closeLayerPopup();
     //현재창 닫기
     closeLayerPopup(currentPageId);
     
}
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maPmPlanPopup" >
	<html:hidden property="maPmPlanPopupDTO.pmId"/><!-- Key -->
	<html:hidden property="maPmPlanPopupDTO.objectType"/><!-- 요청접수-처리사항에서 들어왔을경우 -->
	<html:hidden property="maPmPlanPopupDTO.objectId"/><!-- 요청접수-처리사항에서 들어왔을경우 -->
	<html:hidden property="maPmPlanPopupDTO.pmType"/>
	<html:hidden property="strutsAction"/>
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.regislate"/></div>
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
	
	
	<div class="article_box" id="detailBox">
		<div class="form_box">
		<div class="field">
                    <label><bean:message key="LABEL.inspectDate"/></label>
                    <div class="input_read">
                        <html:text property="maPmPlanPopupDTO.pmDate" readonly="true"/>
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                </div>
	            <!-- 점검형태  -->
	            <div class="field">
	                <label class="check">점검형태</label>
	                <div class="input_box">
	                    <html:text property="maPmPlanPopupDTO.pmTypeDesc" tabindex="60" />
	                    <p class="open_spop"><a><span>조회</span></a></p>
	                </div>
	            </div>
			<div class="field_long">
				<!-- 비고 -->
				<label><bean:message key="LABEL.eRemark"/></label>
				<div class="input_box">
					<html:textarea property="maPmPlanPopupDTO.remark" tabindex="200" styleClass="ta50" />
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
	</div><!-- End of section_box -->
</html:form>
</body>
</html:html>