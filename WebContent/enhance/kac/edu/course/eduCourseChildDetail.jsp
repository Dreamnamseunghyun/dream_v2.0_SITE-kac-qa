<%--===========================================================================
교육훈련과정 상세
author  hyosung
version $Id: eduCourseChildDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.course.action.EduCourseChildDetailAction" %>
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
<title><bean:message key="LABEL.trainDesc"/></title>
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
    setTitle("eduCourseChildDetailDTO.description");
    
    //교육명
    cEduCrsAc = new autoC({"eduCourseChildDetailDTO.description":"description"});
    cEduCrsAc.setAcConditionMap({
        "comp_no":loginUser.compNo
        ,"educrslst_type":eduCourseChildDetailForm.elements['eduCourseCommonDTO.eduCourseType'].value
       });
    cEduCrsAc.setTable("TAEDUCRSLST");
    cEduCrsAc.setKeyName("eduCourseChildDetailDTO.cEduCrsLstId");
    cEduCrsAc.setAcResultMap({
        "eduCourseChildDetailDTO.cEduCrsLstId":"educrslstId"
        ,"eduCourseChildDetailDTO.trTypeDesc":"trType"
        ,"eduCourseChildDetailDTO.eduCrsTypeDesc":"eduCrsType"
     	,"eduCourseChildDetailDTO.trTypeDesc":"trTypeDesc"
     	,"eduCourseChildDetailDTO.trainAgency":"trainAgency"
     	,"eduCourseChildDetailDTO.eduCrsTypeDesc":"eduCrsTypeDesc"
    });
    cEduCrsAc.init();
    
    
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
	sequenceNextVal('SQAEDUCRSMAP_ID');
	
}

function setSequenceVal(sequenceVal)
{
    eduCourseChildDetailForm.elements['eduCourseChildDetailDTO.eduCrsMapId'].value = sequenceVal;
    eduCourseChildDetailForm.elements['eduCourseChildCommonDTO.eduCrsMapId'].value = sequenceVal;
 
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
    var form = document.eduCourseChildDetailForm;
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
    var struts=eduCourseChildDetailForm.strutsAction.value;
    
   if(ckCreate(currentPageId))eduCourseChildDetailForm.strutsAction.value = "<%=EduCourseChildDetailAction.EDU_DETAIL_INPUT%>";
    else eduCourseChildDetailForm.strutsAction.value = '<%=EduCourseChildDetailAction.EDU_DETAIL_UPDATE%>';
  
    var actionUrl = contextPath + "/eduCourseChildDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduCourseChildDetailForm), 'afterSave');
}



/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	
   //=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    
    if (parent.findGridRow) parent.findGridRow(eduCourseChildDetailForm.elements['eduCourseChildCommonDTO.eduCrsMapId'].value);
    getTopPage().afterSaveAll(currentPageId);

    
    goUpdate();
    setTitle("eduCourseChildDetailDTO.description");
}


//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduCourseChildDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduCourseCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseCommonDTO.eduCourseType"/>
<html:hidden property="eduCourseChildCommonDTO.eduCrsMapId"/>
<html:hidden property="eduCourseChildCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseChildCommonDTO.cEduCrsLstId"/>
<html:hidden property="eduCourseChildDetailDTO.eduCrsLstId"/>
<html:hidden property="eduCourseChildDetailDTO.eduCrsMapId"/>
<html:hidden property="eduCourseChildDetailDTO.trType"/>
<html:hidden property="eduCourseChildDetailDTO.eduCrsLstType"/>
<html:hidden property="eduCourseChildDetailDTO.cEduCrsLstId"/>


<div class="article_box" id="detailBox">
        <div class="form_box">
              <!--교육과정명 -->
           <div class="field">
             <label><bean:message key="LABEL.trainDesc"/></label>
                <div class="input_box">
                  <html:text property="eduCourseChildDetailDTO.description" tabindex="100" />
                  <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
           
           <!--교육구분 -->
           <div class="field">
             <label><bean:message key="LABEL.trType"/></label>
                <div class="input_read">
                  <html:text property="eduCourseChildDetailDTO.trTypeDesc" tabindex="120" readonly="true"/>
                </div>
          </div>
          
          <!-- 교육기관  -->
           <div class="field">
                <label><bean:message key="LABEL.trainAgency"/></label>
                <div class="input_read">
                  <html:text property="eduCourseChildDetailDTO.trainAgency" tabindex="130"   readonly="true"/>
                </div>
            </div>
           <!-- 교육종류 -->
           <div class="field">
                <label><bean:message key="LABEL.eduCrsType"/></label>
                <div class="input_read">
                  <html:text property="eduCourseChildDetailDTO.eduCrsTypeDesc" tabindex="140"   readonly="true" />
                 </div>
            </div>
          <!-- 비고 -->
           <div class="field_long">
             <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                  <html:textarea property="eduCourseChildDetailDTO.remark" tabindex="170" styleClass="ta50" />
                </div>
          </div>
         
       

        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->

</html:form> 
</body>
</html>

