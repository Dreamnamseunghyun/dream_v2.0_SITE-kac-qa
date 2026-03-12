<%--===========================================================================
교육훈련과정 상세
author  hyosung
version $Id: eduMngProfDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.prof.action.EduMngProfDetailAction" %>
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
    setTitle("eduMngProfDetailDTO.empName");

    //성명
    nameAc = new autoC({"eduMngProfDetailDTO.empName":"emp_name"});
    nameAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    nameAc.setTable("TAEMP");
    nameAc.setKeyName("eduMngProfDetailDTO.empId");
    nameAc.setAcResultMap({
        "eduMngProfDetailDTO.empId":"emp_id"
        ,"eduMngProfDetailDTO.deptId":"dept_id"
        ,"eduMngProfDetailDTO.deptDesc":"deptDesc"
        ,"eduMngProfDetailDTO.position":"position"
        ,"eduMngProfDetailDTO.occAffil":"occ_affil"
        ,"eduMngProfDetailDTO.occGroup":"occ_group"
   });
    nameAc.init();
    
  //교육부서
    eduDeptAc = new autoC({"eduMngProfDetailDTO.eduDeptDesc":"description"});
    eduDeptAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduDeptAc.setTable("TAEDUDEPT");
    eduDeptAc.setKeyName("eduMngProfDetailDTO.eduDeptId");
    eduDeptAc.setAcResultMap({
        "eduMngProfDetailDTO.eduDeptId":"eduDeptId"
   });
    eduDeptAc.init();
    
    acSysDesc("eduMngProfDetailDTO.isChargeDesc","eduMngProfDetailDTO.isCharge","IS_USE",true);
    acSysDesc("eduMngProfDetailDTO.eduFieldDesc","eduMngProfDetailDTO.eduField","EDU_FIELD",true);
}
 
/**
 * 입력
 */
function goInput()
{
	sequenceNextVal('SQAEDUPROF_ID');
	
}

function setSequenceVal(sequenceVal)
{
    eduMngProfDetailForm.elements['eduMngProfDetailDTO.eduProfId'].value = sequenceVal;
    eduMngProfDetailForm.elements['eduMngProfCommonDTO.eduProfId'].value = sequenceVal;
}


/*
 * tab페이지로 이동
 */
function goTabPage(pageId) 
{
    var form = document.eduMngProfDetailForm;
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
    var struts=eduMngProfDetailForm.strutsAction.value;
    
   if(ckCreate(currentPageId))eduMngProfDetailForm.strutsAction.value = "<%=EduMngProfDetailAction.EDU_DETAIL_INPUT%>";
   else eduMngProfDetailForm.strutsAction.value = '<%=EduMngProfDetailAction.EDU_DETAIL_UPDATE%>';
  
    var actionUrl = contextPath + "/eduMngProfDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduMngProfDetailForm), 'afterSave');
}

/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
    if (!checkHttpXml(ajaxXmlDoc)) return;
    
    if (parent.findGridRow) parent.findGridRow(eduMngProfDetailForm.elements['eduMngProfDetailDTO.eduProfId'].value);
    //if (parent.findGridRow) parent.goSearch();
    getTopPage().afterSaveAll(currentPageId);

    setTitle("eduMngProfDetailDTO.empName");
}

//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduMngProfDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngProfCommonDTO.eduProfId"/>
<html:hidden property="eduMngProfDetailDTO.eduProfId"/>
<html:hidden property="eduMngProfDetailDTO.empId"/>
<html:hidden property="eduMngProfDetailDTO.deptId"/>
<html:hidden property="eduMngProfDetailDTO.eduDeptId"/>
<html:hidden property="eduMngProfDetailDTO.isCharge"/>
<html:hidden property="eduMngProfDetailDTO.eduField"/>

<div class="article_box" id="detailBox">
        <div class="form_box">
          <!-- 성명 -->
           <div class="field">
             <label><bean:message key="LABEL.name"/></label>
                <div class="input_box">
                  <html:text property="eduMngProfDetailDTO.empName" tabindex="100"/>
                  <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
            <!--부서 -->
           <div class="field">
             <label><bean:message key="LABEL.dept"/></label>
                <div class="input_read">
                  <html:text property="eduMngProfDetailDTO.deptDesc" tabindex="110" readonly="true" />
                </div>
          </div>
           <!--직렬 -->
           <div class="field">
             <label><bean:message key="LABEL.occAffil"/></label>
                <div class="input_read">
                  <html:text property="eduMngProfDetailDTO.occAffil" tabindex="120" readonly="true"/>
                </div>
          </div>
          <!-- 직군  -->
           <div class="field">
                <label><bean:message key="LABEL.occGroup"/></label>
                <div class="input_read">
                  <html:text property="eduMngProfDetailDTO.occGroup" tabindex="130" readonly="true" />
                </div>
            </div>
           <!-- 직급 -->
           <div class="field">
                <label><bean:message key="LABEL.position"/></label>
                <div class="input_read">
                  <html:text property="eduMngProfDetailDTO.position" tabindex="140" readonly="true" />
                </div>
            </div>
           <!-- 교육부서 -->
           <div class="field">
             <label><bean:message key="LABEL.eduDept"/></label>
                <div class="input_box">
                  <html:text property="eduMngProfDetailDTO.eduDeptDesc" tabindex="180"/>
                   <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
          <!-- 등록일 -->
           <div class="field">
             <label><bean:message key="LABEL.regDate"/></label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="eduMngProfDetailDTO.insertDate" tabindex="160" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
          </div>
          <!-- 임용일자 -->
           <div class="field">
             <label><bean:message key="LABEL.hireDate"/></label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="eduMngProfDetailDTO.recruitDate" tabindex="170" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
          </div>
           <!-- 교육분야 -->
           <div class="field">
             <label><bean:message key="LABEL.eduField"/></label>
                <div class="input_box">
                  <html:text property="eduMngProfDetailDTO.eduFieldDesc" tabindex="184"/>
                   <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
           <!-- 담당교수 -->
           <div class="field">
             <label><bean:message key="LABEL.chargeProf"/></label>
                <div class="input_box">
                  <html:text property="eduMngProfDetailDTO.isChargeDesc" tabindex="185"/>
                   <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
           <!-- 담당업무-->
           <div class="field_long">
             <label><bean:message key="LABEL.respWork"/></label>
                <div class="input_box">
                  <html:textarea property="eduMngProfDetailDTO.respWork" tabindex="190" styleClass="ta50" />
                </div>
          </div>
           <!-- 비고 -->
           <div class="field_long">
             <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                  <html:textarea property="eduMngProfDetailDTO.remark" tabindex="200" styleClass="ta50" />
                </div>
          </div>
        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
