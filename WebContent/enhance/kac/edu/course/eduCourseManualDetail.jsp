<%--===========================================================================
교육훈련과정 상세
author  hyosung
version $Id: eduCourseManualDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.course.action.EduCourseManualDetailAction" %>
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
<!-- 교육훈련과정 -->
<title><bean:message key="LABEL.title"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//


//자동완성변수


function loadPage() 
{
	
	//결재보기에서 열었을때.
    if(parent.currentPageId == "appReadyList") setDisableAll();
	if(ckCreate(currentPageId))
    {
    	goInput();
     }
    else
    {
    	goUpdate();
    }
    setForUpdate();
    setTitle("eduCourseManualDetailDTO.description");
    chkStatus();
}

function afterDisable()
{
	$('.b_colsetting').show();
	$('.b_save').hide();
}
 
/**
 * 입력
 */
function goInput()
{
	sequenceNextVal('SQAEDUMANUAL_ID');
	//작성자 명이랑 작성일자 today
	 eduCourseManualDetailForm.elements['eduCourseManualDetailDTO.creBy'].value = loginUser.empId; 
	 eduCourseManualDetailForm.elements['eduCourseManualDetailDTO.creDesc'].value = loginUser.empName;
	 
	 eduCourseManualDetailForm.elements['eduCourseManualDetailDTO.creDate'].value   = getToday();
	 //W:작성중 , R:결재요청 , P:결재중 , C:결재완료,  D: 결재반려
	 eduCourseManualDetailForm.elements['eduCourseManualDetailDTO.eduManualStatus'].value ="W";
	 eduCourseManualDetailForm.elements['eduCourseManualDetailDTO.eduManualStatusDesc'].value ="W";
	 valSysDir('eduCourseManualDetailDTO.eduManualStatus', 'eduCourseManualDetailDTO.eduManualStatusDesc', 'WODAYLIST_STATUS', true);
	
}

function setSequenceVal(sequenceVal)
{
    eduCourseManualDetailForm.elements['eduCourseManualDetailDTO.eduManualId'].value = sequenceVal;
    eduCourseManualDetailForm.elements['eduCourseManualCommonDTO.eduManualId'].value = sequenceVal;
 
}

/**
 * 수정
 */
function goUpdate()
{   

}

/*
 * tab페이지로 이동
 */
function goTabPage(pageId) 
{

    var form = document.eduCourseManualDetailForm;

    
    //첨부파일
    if(pageId == "maDocLibList" || pageId == "eduCourseManualDocList")
    {   
    	
    	eduCourseManualDetailForm.elements['maDocLibCommonDTO.objectId'].value = eduCourseManualDetailForm.elements['eduCourseManualCommonDTO.eduManualId'].value;
    	eduCourseManualDetailForm.elements['maDocLibCommonDTO.objectType'].value = "EDUMANUAL";
    	eduCourseManualDetailForm.elements['maDocLibCommonDTO.description'].value = eduCourseManualDetailForm.elements['eduCourseManualCommonDTO.eduManualId'].value;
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
    var struts=eduCourseManualDetailForm.strutsAction.value;
    
   if(ckCreate(currentPageId))eduCourseManualDetailForm.strutsAction.value = "<%=EduCourseManualDetailAction.EDU_DETAIL_INPUT%>";
    else eduCourseManualDetailForm.strutsAction.value = '<%=EduCourseManualDetailAction.EDU_DETAIL_UPDATE%>';
  
    var actionUrl = contextPath + "/eduCourseManualDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduCourseManualDetailForm), 'afterSave');
}

/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
    
   //=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    
    if (parent.findGridRow) parent.findGridRow(eduCourseManualDetailForm.elements['eduCourseManualCommonDTO.eduManualId'].value);
    getTopPage().afterSaveAll(currentPageId);

    goUpdate();
    setTitle("eduCourseManualDetailDTO.description");
    chkStatus();
}
/*
 * 결제
 */
function goApproval()
{
    var manualId = eduCourseManualDetailForm.elements['eduCourseManualCommonDTO.eduManualId'].value;
    
    //APPR_TYPE:결재구분상태[예:일일작업:WODAY] , OBJECT_ID, 
    appAction(manualId, "EDUMANUAL");
}

function appAction(objectId, apprType)
{
    var param = "strutsAction="+strutsActionApproval + 
               "&appReqCommonDTO.objectId="+objectId +
               "&appReqCommonDTO.apprType=" + apprType +
               "&appReqCommonDTO.title="+M$("eduCourseManualDetailDTO.description").value +
               "&appReqCommonDTO.remark="+M$("eduCourseManualDetailDTO.remark").value
               ;
     
    openLayerPopup("appReqDetail",param);
}

function afterApproval()
{
   if (parent.findGridRow) parent.findGridRow(eduCourseManualDetailForm.elements['eduCourseManualCommonDTO.eduManualId'].value);
   goClose('appReqDetail');
   chkStatus();
}



/**
 * 결재이력 팝업
 */
function goApprhist()
{
	//결재
    var objectId = eduCourseManualDetailForm.elements['eduCourseManualCommonDTO.eduManualId'].value;
    var apprType = "EDUMANUAL";
     
    var param = "appReqCommonDTO.objectId="+objectId +
                "&appReqCommonDTO.apprType="+apprType;
    openLayerPopup("maAppPrcList", param);
}

/**
 * Check Status 
 */
function chkStatus()
{
    var manualStatus = eduCourseManualDetailForm.elements['eduCourseManualDetailDTO.eduManualStatus'].value;
     //W:작성중 , R:결재요청 , P:결재중 , C:결재완료,  D: 결재반려
    
    if(manualStatus=="W")
    {
        setEnableAll();
        hideBtn('apprhist');
    }
    else
    {
        setDisableAll();
        showBtn('apprhist');
    }
}
//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduCourseManualDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduCourseCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseManualCommonDTO.eduManualId"/>
<html:hidden property="eduCourseManualCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseManualDetailDTO.eduCrsLstId"/>
<html:hidden property="eduCourseManualDetailDTO.eduManualId"/>
<html:hidden property="eduCourseManualDetailDTO.eduManualStatus"/>
<html:hidden property="eduCourseManualDetailDTO.creBy"/>

<html:hidden property="appReqCommonDTO.objectId"/>
<html:hidden property="appReqCommonDTO.apprType"/>

<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
<html:hidden property="maDocLibCommonDTO.objectType" />
<html:hidden property="maDocLibCommonDTO.description" />

<div class="article_box" id="detailBox">
        <div class="form_box">
              <!--제목 -->
           <div class="field">
             <label><bean:message key="LABEL.title"/></label>
                <div class="input_box" id="titleDiv">
                  <html:text property="eduCourseManualDetailDTO.description" tabindex="100" />
                </div>
          </div>
           <!--상태 -->
           <div class="field">
             <label><bean:message key="LABEL.status"/></label>
                <div class="input_read">
                  <html:text property="eduCourseManualDetailDTO.eduManualStatusDesc" tabindex="110" readonly="true" />
                </div>
          </div>
          <!-- 변경사항 -->
           <div class="field_long">
             <label><bean:message key="LABEL.changes"/></label>
                <div class="input_box" id="changesDiv">
                  <html:textarea property="eduCourseManualDetailDTO.changes" tabindex="160" styleClass="ta50" />
                </div>
          </div>
         <!-- 비고 -->
           <div class="field_long">
             <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box" id="remarkDiv">
                  <html:textarea property="eduCourseManualDetailDTO.remark" tabindex="170" styleClass="ta50" />
                </div>
          </div>
            <!--작성자 -->
           <div class="field">
             <label><bean:message key="LABEL.updBy"/></label>
                <div class="input_read">
                  <html:text property="eduCourseManualDetailDTO.creDesc" tabindex="180"  readonly="true"/>
                </div>
          </div>
             <!--작성일자 -->
           <div class="field">
             <label><bean:message key="LABEL.updDate"/></label>
                <div class="input_read">
                  <html:text property="eduCourseManualDetailDTO.creDate" tabindex="200" readonly="true"/>
                </div>
          </div>
       

        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->

</html:form> 
</body>
</html>