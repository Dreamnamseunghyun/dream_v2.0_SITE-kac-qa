<%--===========================================================================
초기교육훈련 상세
author  hyosung
version $Id: eduTrplanBasicDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.trplan.basic.action.EduTrplanBasicDetailAction" %>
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
<title><bean:message key="LABEL.name"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//


//자동완성변수
var nameAc;
var eduDeptAc;
function loadPage() 
{
	if(ckCreate(currentPageId))
    {
    	goInput();
    }
    setForUpdate();
    setTitle("eduTrplanBasicDetailDTO.description");

}
 
 
 
/**
 * 입력
 */
function goInput()
{
	sequenceNextVal('SQAEDUUSRPLAN_ID');
	
}

function setSequenceVal(sequenceVal)
{
    eduTrplanBasicDetailForm.elements['eduTrplanBasicDetailDTO.eduUsrPlanId'].value = sequenceVal;
    eduTrplanBasicDetailForm.elements['eduTrplanBasicCommonDTO.eduUsrPlanId'].value = sequenceVal;
    
}


/*
 * tab페이지로 이동
 */
function goTabPage(pageId) 
{
	var form = document.eduTrplanBasicDetailForm;

    if(pageId == "maDocLibList" || pageId == "eduTrplanBasicDocList")
    {   
        eduTrplanBasicDetailForm.elements['maDocLibCommonDTO.objectId'].value = eduTrplanBasicDetailForm.elements['eduTrplanBasicCommonDTO.eduUsrPlanId'].value;
        eduTrplanBasicDetailForm.elements['maDocLibCommonDTO.objectType'].value = "TRBASIC";
        eduTrplanBasicDetailForm.elements['maDocLibCommonDTO.description'].value = eduTrplanBasicDetailForm.elements['eduTrplanBasicDetailDTO.description'].value;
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
    var struts=eduTrplanBasicDetailForm.strutsAction.value;
    
    eduTrplanBasicDetailForm.strutsAction.value = '<%=EduTrplanBasicDetailAction.EDU_DETAIL_UPDATE%>';
  
    var actionUrl = contextPath + "/eduTrplanBasicDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduTrplanBasicDetailForm), 'afterSave');
}

/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	
   //=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    
    if (parent.findGridRow) parent.findGridRow(eduTrplanBasicDetailForm.elements['eduTrplanBasicCommonDTO.eduUsrPlanId'].value);
    getTopPage().afterSaveAll(currentPageId);

  
    setTitle("eduTrplanBasicDetailDTO.description");
}


//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduTrplanBasicDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduTrplanBasicCommonDTO.eduUsrPlanId"/>
<html:hidden property="eduTrplanBasicDetailDTO.eduUsrPlanId"/>
<html:hidden property="eduTrplanBasicDetailDTO.empId"/>
<html:hidden property="eduTrplanBasicDetailDTO.deptId"/>
<html:hidden property="eduTrplanBasicDetailDTO.eduCrsLstType"/>
<html:hidden property="eduTrplanBasicDetailDTO.eduPlanStatus"/>

<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
<html:hidden property="maDocLibCommonDTO.objectType" />
<html:hidden property="maDocLibCommonDTO.description" />

<div class="article_box" id="detailBox">
        <div class="form_box">
          <!-- 성명 -->
           <div class="field">
             <label><bean:message key="LABEL.name"/></label>
                <div class="input_read">
                  <html:text property="eduTrplanBasicDetailDTO.empName" tabindex="100" readonly="true"/>
               </div>
          </div>
     
            <!--부서 -->
           <div class="field">
             <label><bean:message key="LABEL.dept"/></label>
                <div class="input_read">
                  <html:text property="eduTrplanBasicDetailDTO.deptDesc" tabindex="110" readonly="true" />
                </div>
          </div>
           
           <!--교육훈련과정 -->
           <div class="field">
             <label><bean:message key="MENU.TREDULIST"/></label>
                <div class="input_read">
                  <html:text property="eduTrplanBasicDetailDTO.description" tabindex="120" readonly="true"/>
                </div>
          </div>
          
          <!-- 과정종류  -->
           <div class="field">
                <label><bean:message key="LABEL.crsType"/></label>
                <div class="input_read">
                  <html:text property="eduTrplanBasicDetailDTO.eduCrsLstTypeDesc" tabindex="130" readonly="true" />
                </div>
            </div>
             <div class="field_blank"></div>
              <div class="field_blank"></div>
           <!-- 초기교육일정 -->
           <div class="field">
                <label><bean:message key="LABEL.basicEduCrs"/></label>
                <div class="input_read">
                  <html:text property="eduTrplanBasicDetailDTO.eduPlanStatusDesc" tabindex="140"   readonly="true" />
                </div>
            </div>
           <!-- 수료여부-->
           <div class="field">
             <label><bean:message key="LABEL.eduCompCheck"/></label>
                <div class="input_read">
                  <html:text property="eduTrplanBasicDetailDTO.eduCompCheck" tabindex="150" readonly="true"/>
                </div>
          </div>
          <!-- 입교일자 -->
           <div class="field">
             <label><bean:message key="LABEL.eduEnterDate"/></label>
                <div class="input_read">
                  <html:text property="eduTrplanBasicDetailDTO.eduEnterDate" tabindex="160" readonly="true"/>
                </div>
          </div>
          <!-- 수료일자 -->
           <div class="field">
             <label><bean:message key="LABEL.eduCompDate"/></label>
                <div class="input_read">
                  <html:text property="eduTrplanBasicDetailDTO.eduCompDate" tabindex="170" readonly="true"/>
                </div>
          </div>
           <!-- 비고 -->
           <div class="field_long">
             <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                  <html:textarea property="eduTrplanBasicDetailDTO.remark" tabindex="180" styleClass="ta50" />
                </div>
          </div>
         
       

        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->

</html:form> 
</body>
</html>

