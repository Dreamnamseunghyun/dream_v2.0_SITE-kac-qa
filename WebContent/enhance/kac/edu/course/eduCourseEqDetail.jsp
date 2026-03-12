<%--===========================================================================
교육훈련과정 상세
author  hyosung
version $Id: eduCourseEqDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.course.action.EduCourseEqDetailAction" %>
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
<title><bean:message key="LABEL.eqCtg2"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//


//자동완성변수
var eqCtgAc;
var eduCertAc;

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
    setTitle("eduCourseEqDetailDTO.eqCtgDesc");

    

    //설비종류
    eqCtgAc = new autoC({"eduCourseEqDetailDTO.eqCtgDesc":"description"});
    eqCtgAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eqCtgAc.setTable("TAEQCTG");
    eqCtgAc.setKeyName("eduCourseEqDetailDTO.eqCtgId");
    eqCtgAc.setAcResultMap({
        "eduCourseEqDetailDTO.eqCtgId":"eqctg_id"
    });
    eqCtgAc.init();
    
    //자격증
    /*
    eduCertAc = new autoC({"eduCourseEqDetailDTO.eduCrsCertDesc":"description"});
    eduCertAc.setAcConditionMap({
        "comp_no":loginUser.compNo
        ,"educrslst_id":eduCourseEqDetailForm.elements['eduCourseCommonDTO.eduCrsLstId'].value 
       });
    eduCertAc.setTable("TAEDUCRSCERT");
    eduCertAc.setKeyName("eduCourseEqDetailDTO.eduCrsCertId");
    eduCertAc.setAcResultMap({
        "eduCourseEqDetailDTO.eduCrsCertId":"eduCrsCertId"
    });
    eduCertAc.init();
    */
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
	sequenceNextVal('SQAEDUCRSEQ_ID');
	
}

function setSequenceVal(sequenceVal)
{
    eduCourseEqDetailForm.elements['eduCourseEqDetailDTO.eduCrsEqId'].value = sequenceVal;
    eduCourseEqDetailForm.elements['eduCourseEqCommonDTO.eduCrsEqId'].value = sequenceVal;
 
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
    var form = document.eduCourseEqDetailForm;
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
    var struts=eduCourseEqDetailForm.strutsAction.value;
    
   if(ckCreate(currentPageId))eduCourseEqDetailForm.strutsAction.value = "<%=EduCourseEqDetailAction.EDU_DETAIL_INPUT%>";
    else eduCourseEqDetailForm.strutsAction.value = '<%=EduCourseEqDetailAction.EDU_DETAIL_UPDATE%>';
  
    var actionUrl = contextPath + "/eduCourseEqDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduCourseEqDetailForm), 'afterSave');
}



/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	
   //=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    
    if (parent.findGridRow) parent.findGridRow(eduCourseEqDetailForm.elements['eduCourseEqCommonDTO.eduCrsEqId'].value);
    getTopPage().afterSaveAll(currentPageId);

    
    goUpdate();
    setTitle("eduCourseEqDetailDTO.eqCtgDesc");
}


//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduCourseEqDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduCourseCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseEqCommonDTO.eduCrsEqId"/>
<html:hidden property="eduCourseEqCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseEqDetailDTO.eduCrsLstId"/>
<html:hidden property="eduCourseEqDetailDTO.eduCrsEqId"/>
<html:hidden property="eduCourseEqDetailDTO.eqCtgId"/>
<html:hidden property="eduCourseEqDetailDTO.eduCrsCertId"/>
<html:hidden property="eduCourseEqDetailDTO.eduCrsCertDesc"/>

<div class="article_box" id="detailBox">
    <div class="form_box">
          <!--설비종류 -->
       <div class="field">
         <label><bean:message key="LABEL.eqCtg2"/></label>
            <div class="input_box">
              <html:text property="eduCourseEqDetailDTO.eqCtgDesc" tabindex="100"/>
              <p class="open_spop"><a><span>조회</span> </a>
            </div>
      </div>
          <!--자격증명
       <div class="field">
         <label><bean:message key="LABEL.certifiDesc"/></label>
            <div class="input_box">
              <html:text property="eduCourseEqDetailDTO.eduCrsCertDesc" tabindex="120"/>
               <p class="open_spop"><a><span>조회</span> </a>
            </div>
      </div>
          -->
     <!-- 비고 -->
       <div class="field_long">
         <label><bean:message key="LABEL.remark"/></label>
            <div class="input_box">
              <html:textarea property="eduCourseEqDetailDTO.remark" tabindex="170" styleClass="ta50" />
            </div>
      </div>    

    </div> <!-- End of Form_box -->
</div> <!-- End of Article_box -->

</html:form> 
</body>
</html>

