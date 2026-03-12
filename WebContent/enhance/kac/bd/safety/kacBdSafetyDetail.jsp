<%--===========================================================================
안전컨설팅 상세
author  hyosung
version $Id: kacBdSafetyDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.bd.safety.action.KacBdSafetyDetailAction" %>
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
<!-- 자재출고확정 -->
<title><bean:message key="LABEL.safeConsltNo"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//


//자동완성변수
var creByAc;
var deptAc;


function loadPage() 
{
	
	
    if(ckCreate(currentPageId))
    {
    	kacBdSafetyDetailForm.elements['kacBdSafetyDetailDTO.creBy'].value    = loginUser.empId;
    	kacBdSafetyDetailForm.elements['kacBdSafetyDetailDTO.creDesc'].value    = loginUser.empName;
    	kacBdSafetyDetailForm.elements['kacBdSafetyDetailDTO.deptId'].value  = loginUser.deptId;
    	kacBdSafetyDetailForm.elements['kacBdSafetyDetailDTO.deptName'].value  = loginUser.deptDesc;
    	
    	goInput();
     }
    else
    {
    	goTabPage("kacBdSafetyUsrList");
    	goUpdate();
    }
    setForUpdate();
    setTitle("kacBdSafetyDetailDTO.description");

    
 
   
   //부서명
    deptAc = new autoC({"kacBdSafetyDetailDTO.deptName":"description"});
    deptAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "kacBdSafetyDetailDTO.deptId":"dept_id"
    });
    deptAc.setKeyName("kacBdSafetyDetailDTO.deptId");
    deptAc.init();
   
    //생성자
    creByAc = new autoC({"kacBdSafetyDetailDTO.creDesc":"description"});
    creByAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    creByAc.setTable("TAEMP");
    creByAc.setAcResultMap({
        "kacBdSafetyDetailDTO.creBy":"emp_id"
        ,"kacBdSafetyDetailDTO.creDesc":"emp_name"
        ,"kacBdSafetyDetailDTO.deptId":"dept_id"
        ,"kacBdSafetyDetailDTO.deptName":"deptDesc"
    });
    creByAc.setKeyName("kacBdSafetyDetailDTO.creBy");
    creByAc.init();
   
}
 
 
 
/**
 * 입력
 */
function goInput()
{
	sequenceNextVal('SQASAFECONSLT_ID');
	
}

function setSequenceVal(sequenceVal)
{
    kacBdSafetyDetailForm.elements['kacBdSafetyDetailDTO.safeConsltId'].value = sequenceVal;
    kacBdSafetyDetailForm.elements['kacBdSafetyCommonDTO.safeConsltId'].value = sequenceVal;
    kacBdSafetyDetailForm.elements['kacBdSafetyDetailDTO.safeConsltNo'].value = sequenceVal;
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
    var form = document.kacBdSafetyDetailForm;

    if(pageId == "maDocLibList" || pageId == "kacBdSafetyDocList")
    {   
        kacBdSafetyDetailForm.elements['maDocLibCommonDTO.objectId'].value = kacBdSafetyDetailForm.elements['kacBdSafetyDetailDTO.safeConsltId'].value;
        kacBdSafetyDetailForm.elements['maDocLibCommonDTO.objectType'].value = "KACSAFETY";
        kacBdSafetyDetailForm.elements['maDocLibCommonDTO.description'].value = kacBdSafetyDetailForm.elements['kacBdSafetyDetailDTO.safeConsltNo'].value;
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
    var struts=kacBdSafetyDetailForm.strutsAction.value;
    
   if(ckCreate(currentPageId))kacBdSafetyDetailForm.strutsAction.value = "<%=KacBdSafetyDetailAction.BD_DETAIL_INPUT%>";
    else kacBdSafetyDetailForm.strutsAction.value = '<%=KacBdSafetyDetailAction.BD_DETAIL_UPDATE%>';
  
    var actionUrl = contextPath + "/kacBdSafetyDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(kacBdSafetyDetailForm), 'afterSave');
}



/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	
   //=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    
    if (parent.findGridRow) parent.findGridRow(kacBdSafetyDetailForm.elements['kacBdSafetyCommonDTO.safeConsltId'].value);
    getTopPage().afterSaveAll(currentPageId);

    
    goUpdate();
    setTitle("kacBdSafetyDetailDTO.description");
}


//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacBdSafetyDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="kacBdSafetyCommonDTO.safeConsltId"/>
<html:hidden property="kacBdSafetyDetailDTO.safeConsltId"/>
<html:hidden property="kacBdSafetyDetailDTO.creBy"/>
<html:hidden property="kacBdSafetyDetailDTO.deptId"/>


<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
<html:hidden property="maDocLibCommonDTO.objectType" />
<html:hidden property="maDocLibCommonDTO.description" />



<div class="article_box" id="detailBox">
        <div class="form_box">
              <!--컨설팅번호 -->
           <div class="field">
             <label><bean:message key="LABEL.consultNo"/></label>
                <div class="input_read">
                  <html:text property="kacBdSafetyDetailDTO.safeConsltNo" tabindex="100" readonly="true"/>
                </div>
          </div>
           
           <!--제목 -->
           <div class="field_long">
             <label><bean:message key="LABEL.title"/></label>
                <div class="input_box">
                  <html:text property="kacBdSafetyDetailDTO.description" tabindex="120" />
                </div>
          </div>
          
          <!-- 시작일시  -->
           <div class="field">
                <label><bean:message key="LABEL.startDate"/></label>
                <div class="datetime_wrap">
                    <div class="input_box input_carendar">
                        <html:text property="kacBdSafetyDetailDTO.startDate" tabindex="130" />
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                    <div class="input_box">
                        <html:text property="kacBdSafetyDetailDTO.startTime"   tabindex="140"/>
                        <p class="open_time"><span>시간</span></p>
                    </div>
                </div>
            </div>
           <!-- 종료일시 -->
           <div class="field">
                <label><bean:message key="LABEL.endDate"/></label>
                <div class="datetime_wrap">
                    <div class="input_box input_carendar">
                        <html:text property="kacBdSafetyDetailDTO.endDate" tabindex="150" />
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                    <div class="input_box">
                        <html:text property="kacBdSafetyDetailDTO.endTime"   tabindex="160"/>
                        <p class="open_time"><span>시간</span></p>
                    </div>
                </div>
            </div>
          
                    
           <!-- 주요내용 -->
           <div class="field_long">
             <label><bean:message key="LABEL.causeCts"/></label>
                <div class="input_box">
                  <html:textarea property="kacBdSafetyDetailDTO.cause" tabindex="170" styleClass="ta50"   />
                
                </div>
          </div>
          
          
           <!-- 결론(권고사항) -->
           <div class="field_long">
             <label><bean:message key="LABEL.resultRec"/></label>
                <div class="input_box">
                  <html:textarea property="kacBdSafetyDetailDTO.result" tabindex="180"  styleClass="ta50" />
                </div>
          </div>
          
           <!-- 생성자 -->
           <div class="field">
             <label><bean:message key="LABEL.creBy"/></label>
                <div class="input_box">
                  <html:text property="kacBdSafetyDetailDTO.creDesc" tabindex="190"  />
                  <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
         
          <!-- 부서 -->
           <div class="field">
             <label><bean:message key="LABEL.dept"/></label>
                <div class="input_box">
                  <html:text property="kacBdSafetyDetailDTO.deptName" tabindex="200" />
                  <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>

        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->

</html:form> 
</body>
</html>

