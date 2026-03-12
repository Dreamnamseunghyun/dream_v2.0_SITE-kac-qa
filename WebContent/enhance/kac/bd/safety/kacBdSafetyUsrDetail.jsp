<%--===========================================================================
수행자
author  hyosung
version $Id: kacBdSafetyUsrDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.bd.safety.action.KacBdSafetyUsrDetailAction" %>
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
<!-- 수행자 -->
<title><bean:message key="LABEL.name"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//


var attempAc;
var deptAc;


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
    setTitle("kacBdSafetyUsrDetailDTO.attempDesc");

    
 
    attempAc = new autoC({"kacBdSafetyUsrDetailDTO.attempDesc":"description"});
    attempAc.setAcConditionMap({
       "comp_no":loginUser.compNo
      });
    attempAc.setTable("TAEMP");
    attempAc.setAcResultMap({
       "kacBdSafetyUsrDetailDTO.attempId":"emp_id"
       ,"kacBdSafetyUsrDetailDTO.attempDesc":"emp_name"
       ,"kacBdSafetyUsrDetailDTO.deptId":"dept_id"
       ,"kacBdSafetyUsrDetailDTO.deptName":"deptDesc"
       
   });
    attempAc.setKeyName("kacBdSafetyUsrDetailDTO.attempId");
    attempAc.init();   
 
}
 
 
 
/**
 * 입력
 */
function goInput()
{
	
	sequenceNextVal('SQASAFECONSLTUSR_ID');
	kacBdSafetyUsrDetailForm.elements['kacBdSafetyUsrDetailDTO.safeConsltId'].value = kacBdSafetyUsrDetailForm.elements['kacBdSafetyCommonDTO.safeConsltId'].value;
}

function setSequenceVal(sequenceVal)
{
    kacBdSafetyUsrDetailForm.elements['kacBdSafetyUsrDetailDTO.safeConsltUsrId'].value = sequenceVal;
    kacBdSafetyUsrDetailForm.elements['kacBdSafetyUsrCommonDTO.safeConsltUsrId'].value = sequenceVal;
    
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
    var form = document.kacBdSafetyUsrDetailForm;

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
    var struts=kacBdSafetyUsrDetailForm.strutsAction.value;
    
    if(ckCreate(currentPageId))kacBdSafetyUsrDetailForm.strutsAction.value = "<%=KacBdSafetyUsrDetailAction.BD_DETAIL_INPUT%>";
    else kacBdSafetyUsrDetailForm.strutsAction.value = '<%=KacBdSafetyUsrDetailAction.BD_DETAIL_UPDATE%>';
    
   
    var actionUrl = contextPath + "/kacBdSafetyUsrDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(kacBdSafetyUsrDetailForm), 'afterSave');
}



/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	
   //=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    
    if (parent.findGridRow) parent.findGridRow(kacBdSafetyUsrDetailForm.elements['kacBdSafetyUsrCommonDTO.safeConsltUsrId'].value);
    //if (parent.goTabPage)parent.goTabPage(currentPageId);
    getTopPage().afterSaveAll(currentPageId);

    
    goUpdate();
    setTitle("kacBdSafetyUsrDetailDTO.attempDesc");
    
}


//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacBdSafetyUsrDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="kacBdSafetyCommonDTO.safeConsltId"/>
<html:hidden property="kacBdSafetyUsrCommonDTO.safeConsltId"/>
<html:hidden property="kacBdSafetyUsrCommonDTO.safeConsltUsrId"/>
<html:hidden property="kacBdSafetyUsrDetailDTO.safeConsltUsrId"/>
<html:hidden property="kacBdSafetyUsrDetailDTO.safeConsltId"/>
<html:hidden property="kacBdSafetyUsrDetailDTO.attempId"/>
<html:hidden property="kacBdSafetyUsrDetailDTO.deptId"/>


<div class="article_box" id="detailBox">
        <div class="form_box">
              <!--성명 -->
           <div class="field">
             <label><bean:message key="LABEL.name"/></label>
                <div class="input_box">
                  <html:text property="kacBdSafetyUsrDetailDTO.attempDesc" tabindex="100"/>
                  <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
           <!--부서 -->
           <div class="field">
             <label><bean:message key="LABEL.dept"/></label>
                <div class="input_read">
                  <html:text property="kacBdSafetyUsrDetailDTO.deptName" tabindex="120" readonly="true"/>
                </div>
          </div>
          <!-- 비고 -->
           <div class="field_long">
             <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                  <html:textarea property="kacBdSafetyUsrDetailDTO.remark" tabindex="180"  styleClass="ta50" />
                </div>
          </div>
          
           

        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->

</html:form> 
</body>
</html>

