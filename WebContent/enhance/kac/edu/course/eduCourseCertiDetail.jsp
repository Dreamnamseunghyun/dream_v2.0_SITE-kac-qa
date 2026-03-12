<%--===========================================================================
교육훈련과정 상세
author  hyosung
version $Id: eduCourseCertiDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.course.action.EduCourseCertiDetailAction" %>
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
<title><bean:message key="LABEL.certifiDesc"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//


//자동완성변수


function loadPage() 
{
	
	
    if(ckCreate(currentPageId))
    {
    	goInput();
     }
    else
    {
    	goUpdate();
    }
    setForUpdate();
    setTitle("eduCourseCertiDetailDTO.description");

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
	sequenceNextVal('SQAEDUCRSCERT_ID');
	
}

function setSequenceVal(sequenceVal)
{
    eduCourseCertiDetailForm.elements['eduCourseCertiDetailDTO.eduCrsCertId'].value = sequenceVal;
    eduCourseCertiDetailForm.elements['eduCourseCertiCommonDTO.eduCrsCertId'].value = sequenceVal;
 
}

/**
 * 수정
 */
function goUpdate()
{   
	//document.getElementById("viewByDiv").className = "input_read"; 
}




/*
 * tab페이지로 이동
 */
function goTabPage(pageId) 
{
    var form = document.eduCourseCertiDetailForm;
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
    var struts=eduCourseCertiDetailForm.strutsAction.value;
    
   if(ckCreate(currentPageId))eduCourseCertiDetailForm.strutsAction.value = "<%=EduCourseCertiDetailAction.EDU_DETAIL_INPUT%>";
    else eduCourseCertiDetailForm.strutsAction.value = '<%=EduCourseCertiDetailAction.EDU_DETAIL_UPDATE%>';
  
    var actionUrl = contextPath + "/eduCourseCertiDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduCourseCertiDetailForm), 'afterSave');
}



/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	
   //=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    
    if (parent.findGridRow) parent.findGridRow(eduCourseCertiDetailForm.elements['eduCourseCertiCommonDTO.eduCrsCertId'].value);
    getTopPage().afterSaveAll(currentPageId);

    
    goUpdate();
    setTitle("eduCourseCertiDetailDTO.description");
}


//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduCourseCertiDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduCourseCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseCertiCommonDTO.eduCrsCertId"/>
<html:hidden property="eduCourseCertiCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseCertiDetailDTO.eduCrsLstId"/>
<html:hidden property="eduCourseCertiDetailDTO.eduCrsCertId"/>

<div class="article_box" id="detailBox">
        <div class="form_box">
              <!--자격증명 -->
           <div class="field">
             <label><bean:message key="LABEL.certifiDesc"/></label>
                <div class="input_box">
                  <html:text property="eduCourseCertiDetailDTO.description" tabindex="100"/>
                </div>
          </div>
         <!-- 비고 -->
           <div class="field_long">
             <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                  <html:textarea property="eduCourseCertiDetailDTO.remark" tabindex="170" styleClass="ta50" />
                </div>
          </div>
         
       

        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->

</html:form> 
</body>
</html>

