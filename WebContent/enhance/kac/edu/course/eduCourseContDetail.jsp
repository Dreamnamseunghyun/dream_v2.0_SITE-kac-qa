<%--===========================================================================
교육훈련과정 상세
author  hyosung
version $Id: eduCourseContDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.course.action.EduCourseContDetailAction" %>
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
<title><bean:message key="LABEL.courseDesc"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//


//자동완성변수
var cEduCrsAc;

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
    setTitle("eduCourseContDetailDTO.description");
 
    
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
	sequenceNextVal('SQAEDUCRSCONT_ID');
	
}

function setSequenceVal(sequenceVal)
{
    eduCourseContDetailForm.elements['eduCourseContDetailDTO.eduCrsContId'].value = sequenceVal;
    eduCourseContDetailForm.elements['eduCourseContCommonDTO.eduCrsContId'].value = sequenceVal;
 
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
    var form = document.eduCourseContDetailForm;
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
    var struts=eduCourseContDetailForm.strutsAction.value;
    
   if(ckCreate(currentPageId))eduCourseContDetailForm.strutsAction.value = "<%=EduCourseContDetailAction.EDU_DETAIL_INPUT%>";
    else eduCourseContDetailForm.strutsAction.value = '<%=EduCourseContDetailAction.EDU_DETAIL_UPDATE%>';
  
    var actionUrl = contextPath + "/eduCourseContDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduCourseContDetailForm), 'afterSave');
}



/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	
   //=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    
    if (parent.findGridRow) parent.findGridRow(eduCourseContDetailForm.elements['eduCourseContCommonDTO.eduCrsContId'].value);
    getTopPage().afterSaveAll(currentPageId);

    
    goUpdate();
    setTitle("eduCourseContDetailDTO.description");
}


//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduCourseContDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduCourseCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseContCommonDTO.eduCrsContId"/>
<html:hidden property="eduCourseContCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseContDetailDTO.eduCrsLstId"/>
<html:hidden property="eduCourseContDetailDTO.eduCrsContId"/>

<div class="article_box" id="detailBox">
        <div class="form_box">
              <!--순서 -->
           <div class="field">
             <label><bean:message key="LABEL.stepNum"/></label>
                <div class="input_box">
                  <html:text property="eduCourseContDetailDTO.stepNum" tabindex="100" styleClass="num"/>
                </div>
          </div>
           
           <!--교과목명 -->
           <div class="field">
             <label><bean:message key="LABEL.courseDesc"/></label>
                <div class="input_box">
                  <html:text property="eduCourseContDetailDTO.description" tabindex="120" />
                </div>
          </div>
          
          <!-- 배정시간  -->
           <div class="field">
                <label><bean:message key="LABEL.assignTime"/></label>
                <div class="input_box">
                  <html:text property="eduCourseContDetailDTO.assignTime" tabindex="130"  styleClass="num"/>
                </div>
            </div>
        
          <!-- 비고 -->
           <div class="field_long">
             <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                  <html:textarea property="eduCourseContDetailDTO.remark" tabindex="170" styleClass="ta50" />
                </div>
          </div>
         
       

        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->

</html:form> 
</body>
</html>

