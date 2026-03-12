<%--===========================================================================
교육조직관리 상세
author  hyosung
version $Id: eduMngDeptDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.dept.action.EduMngDeptDetailAction" %>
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
<!-- 교육조직관리 -->
<title><bean:message key="LABEL.eduDeptNo"/></title>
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
    setTitle("eduMngDeptDetailDTO.eduDeptNo");

    
    //교육부서
    eduDeptAc = new autoC({"eduMngDeptDetailDTO.peduDeptDesc":"description"});
    eduDeptAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduDeptAc.setTable("TAEDUDEPT");
    eduDeptAc.setKeyName("eduMngDeptDetailDTO.peduDeptId");
    eduDeptAc.setAcResultMap({
        "eduMngDeptDetailDTO.peduDeptId":"eduDeptId"
   });
    eduDeptAc.init();
    
    //사용여부
    acSysDesc("eduMngDeptDetailDTO.isUse","eduMngDeptDetailDTO.isUse","IS_USE",true); 
}
 
 
 
/**
 * 입력
 */
function goInput()
{
	sequenceNextVal('SQAEDUDEPT_ID');
	eduMngDeptDetailForm.elements['eduMngDeptDetailDTO.isUse'].value ="Y"
}

function setSequenceVal(sequenceVal)
{
    eduMngDeptDetailForm.elements['eduMngDeptDetailDTO.eduDeptId'].value = sequenceVal;
    eduMngDeptDetailForm.elements['eduMngDeptCommonDTO.eduDeptId'].value = sequenceVal;
    eduMngDeptDetailForm.elements['eduMngDeptDetailDTO.eduDeptNo'].value = sequenceVal;
}


/*
 * tab페이지로 이동
 */
function goTabPage(pageId) 
{
    var form = document.eduMngDeptDetailForm;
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
    var struts=eduMngDeptDetailForm.strutsAction.value;
    
   if(ckCreate(currentPageId))eduMngDeptDetailForm.strutsAction.value = "<%=EduMngDeptDetailAction.DEPT_DETAIL_INPUT%>";
   else eduMngDeptDetailForm.strutsAction.value = '<%=EduMngDeptDetailAction.DEPT_DETAIL_UPDATE%>';
  
   if(eduMngDeptDetailForm.elements['eduMngDeptDetailDTO.peduDeptId'].value == ""
	   || eduMngDeptDetailForm.elements['eduMngDeptDetailDTO.peduDeptId'].value == null)
   {
	   eduMngDeptDetailForm.elements['eduMngDeptDetailDTO.peduDeptId'].value = "0";
   }
    var actionUrl = contextPath + "/eduMngDeptDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduMngDeptDetailForm), 'afterSave');
}

/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	
   //=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    
    if (parent.findGridRow) parent.findGridRow(eduMngDeptDetailForm.elements['eduMngDeptCommonDTO.eduDeptId'].value);
    getTopPage().afterSaveAll(currentPageId);

  
    setTitle("eduMngDeptDetailDTO.eduDeptNo");
}


//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduMngDeptDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngDeptCommonDTO.eduDeptId"/>
<html:hidden property="eduMngDeptDetailDTO.eduDeptId"/>
<html:hidden property="eduMngDeptDetailDTO.peduDeptId"/>


<div class="article_box" id="detailBox">
        <div class="form_box">
          <!-- 조직코드 -->
           <div class="field">
             <label><bean:message key="LABEL.eduDeptNo"/></label>
                <div class="input_read">
                  <html:text property="eduMngDeptDetailDTO.eduDeptNo" tabindex="100" readonly="true" />
                </div>
          </div>
        <!--상위조직 -->
           <div class="field">
             <label><bean:message key="LABEL.pEduDept"/></label>
                <div class="input_box">
                  <html:text property="eduMngDeptDetailDTO.peduDeptDesc" tabindex="110" />
                  <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
            <!--조직명 -->
           <div class="field">
             <label><bean:message key="LABEL.eduDeptDesc"/></label>
                <div class="input_box">
                  <html:text property="eduMngDeptDetailDTO.description" tabindex="120"/>
                </div>
          </div>
          <!-- 사용여부  -->
           <div class="field">
                <label><bean:message key="LABEL.isUse"/></label>
                <div class="input_box">
                  <html:text property="eduMngDeptDetailDTO.isUse" tabindex="130" />
                  <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
           <!-- 비고 -->
           <div class="field_long">
             <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                  <html:textarea property="eduMngDeptDetailDTO.remark" tabindex="200" styleClass="ta50" />
                </div>
          </div>
        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->

</html:form> 
</body>
</html>

