<%--===========================================================================
교육훈련과정 상세
author  hyosung
version $Id: eduMngTchDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.tch.action.EduMngTchDetailAction" %>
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
var nameAc;
var eduCertAc;
var eduEqTypeAc;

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
    setTitle("eduMngTchDetailDTO.empName");

    //성명
    nameAc = new autoC({"eduMngTchDetailDTO.empName":"emp_name"});
    nameAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    nameAc.setTable("TAEMP");
    nameAc.setKeyName("eduMngTchDetailDTO.empId");
    nameAc.setAcResultMap({
        "eduMngTchDetailDTO.empId":"emp_id"
        ,"eduMngTchDetailDTO.deptId":"dept_id"
        ,"eduMngTchDetailDTO.deptDesc":"deptDesc"
        ,"eduMngTchDetailDTO.grade":"grade"
        ,"eduMngTchDetailDTO.position":"position"
        ,"eduMngTchDetailDTO.occAffil":"occ_affil"
        ,"eduMngTchDetailDTO.occGroup":"occ_group"
    });
    nameAc.init();
    
    //자격증
    eduCertAc = new autoC({"eduMngTchDetailDTO.eduCertDesc":"eduCertDesc"});
    eduCertAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCertAc.setTable("TAEDUCERT");
    eduCertAc.setKeyName("eduMngTchDetailDTO.eduCertId");
    eduCertAc.setAcResultMap({
        "eduMngTchDetailDTO.eduCertId":"eduCertId"
        ,"eduMngTchDetailDTO.eduCertNo":"eduCertNo"
    });
    eduCertAc.init();

    eduEqTypeAc = new autoC({"eduMngTchDetailDTO.eduEqTypeDesc":"eduEqTypeDesc"});
    eduEqTypeAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduEqTypeAc.setTable("TAEDUEQTYPE");
    eduEqTypeAc.setKeyName("eduMngTchDetailDTO.eduEqTypeId");
    eduEqTypeAc.setAcResultMap({
        "eduMngTchDetailDTO.eduEqTypeId":"eduEqTypeId"
        ,"eduMngTchDetailDTO.eduEqTypeNo":"eduEqTypeNo"
        ,"eduMngTchDetailDTO.eduEqTypePrintDesc":"eduPrintDesc"
    });
    eduEqTypeAc.init();
    
    //사용여부
    acSysDesc("eduMngTchDetailDTO.isUse","eduMngTchDetailDTO.isUse","IS_USE",true);
  	//교육구분
    acSysDesc("eduMngTchDetailDTO.tchTypeDesc","eduMngTchDetailDTO.tchType","TCH_TYPE",true);
}

function goInput()
{
    sequenceNextVal('SQAEDUTCH_ID');
}

function goUpdate()
{
	setDisable(document.getElementById("empIdDiv"));
}

function setSequenceVal(sequenceVal)
{
	eduMngTchDetailForm.elements['eduMngTchDetailDTO.eduTchId'].value = sequenceVal;
	eduMngTchDetailForm.elements['eduMngTchCommonDTO.eduTchId'].value = sequenceVal;
	eduMngTchDetailForm.elements['eduMngTchDetailDTO.isUse'].value = "Y";
}

function goTabPage(pageId) 
{
    var form = document.eduMngTchDetailForm;
    goCommonTabPage(form, '' , pageId);
}

function goSave()
{
    //================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;
    
    //strutsAction 셋팅.
    if(ckCreate(currentPageId)) eduMngTchDetailForm.strutsAction.value = "<%=EduMngTchDetailAction.EDU_DETAIL_INPUT%>";
    else eduMngTchDetailForm.strutsAction.value = '<%=EduMngTchDetailAction.EDU_DETAIL_UPDATE%>';
    
    var actionUrl = contextPath + "/eduMngTchDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduMngTchDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     eduMngTchDetailForm.elements['eduMngTchCommonDTO.eduTchId'].value = eduMngTchDetailForm.elements['eduMngTchDetailDTO.eduTchId'].value;
     eduMngTchDetailForm.elements['eduMngTchCommonDTO.empId'].value = eduMngTchDetailForm.elements['eduMngTchDetailDTO.empId'].value;

     //parent.goSearch();
     if (parent.findGridRow)parent.findGridRow(eduMngTchDetailForm.elements['eduMngTchCommonDTO.eduTchId'].value);
     
     setTitle("eduMngTchDetailDTO.empName");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
}

function goTabPage(pageId)
{
 	var form = document.eduMngTchDetailForm;
	goCommonTabPage(form, '' , pageId);	
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduMngTchDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngTchCommonDTO.eduTchId"/>
<html:hidden property="eduMngTchCommonDTO.empId"/>
<html:hidden property="eduMngTchDetailDTO.eduCertId"/>
<html:hidden property="eduMngTchDetailDTO.eduCertNo"/>
<html:hidden property="eduMngTchDetailDTO.tchType"/>
<html:hidden property="eduMngTchDetailDTO.eduTchId"/>
<html:hidden property="eduMngTchDetailDTO.empId"/>
<html:hidden property="eduMngTchDetailDTO.deptId"/>
<html:hidden property="eduMngTchDetailDTO.eduEqTypeNo"/>
<html:hidden property="eduMngTchDetailDTO.eduEqTypeId"/>
<div class="article_box" id="detailBox">
	<div class="form_box">
       	<!-- 성명 -->
        <div class="field" id="empIdDiv">
         	<label class="check"><bean:message key="LABEL.name"/></label>
            <div class="input_box">
            	<html:text property="eduMngTchDetailDTO.empName" tabindex="5"/>
               	<p class="open_spop"><a><span>조회</span></a></p>
            </div>
       	</div>
        <!--부서 -->
        <div class="field">
        	<label><bean:message key="LABEL.dept"/></label>
            <div class="input_read">
            	<html:text property="eduMngTchDetailDTO.deptDesc" tabindex="10" readonly="true" />
            </div>
       	</div>
        <!--직위 -->
        <div class="field">
        	<label><bean:message key="LABEL.empGrade"/></label>
            <div class="input_read">
            	<html:text property="eduMngTchDetailDTO.grade" tabindex="11" readonly="true" />
            </div>
       	</div>
        <!--직급 -->
        <div class="field">
        	<label><bean:message key="LABEL.grade"/></label>
            <div class="input_read">
            	<html:text property="eduMngTchDetailDTO.position" tabindex="12" readonly="true" />
            </div>
       	</div>
        <!--직렬 -->
        <div class="field">
        	<label><bean:message key="LABEL.occAffil"/></label>
            <div class="input_read">
            	<html:text property="eduMngTchDetailDTO.occAffil" tabindex="13" readonly="true" />
            </div>
       	</div>
        <!--직군 -->
        <div class="field">
        	<label><bean:message key="LABEL.occGroup"/></label>
            <div class="input_read">
            	<html:text property="eduMngTchDetailDTO.occGroup" tabindex="14" readonly="true" />
            </div>
       	</div>
        <div class="field">
			<label class="check"><bean:message key="LABEL.eduEqTypeDesc"/></label>
			<div class="input_box">
				<html:text property="eduMngTchDetailDTO.eduEqTypeDesc"  tabindex="19" />
				<p class="open_spop"><a><span>조회</span></a></p>
			</div>
		</div>
        <div class="field">
			<label><bean:message key="LABEL.tchPrintDesc"/></label>
			<div class="input_read">
				<html:text property="eduMngTchDetailDTO.eduEqTypePrintDesc"  tabindex="20"  readonly="true" />
			</div>
		</div>
		<!-- 자격증 -->
        <div class="field">
			<label><bean:message key="LABEL.certifi"/></label>
			<div class="input_box">
				<html:text property="eduMngTchDetailDTO.eduCertDesc"  tabindex="15" />
				<p class="open_spop"><a><span>조회</span></a></p>
			</div>
		</div>
		<!-- 경력 -->
		<div class="field">
			<label><bean:message key="LABEL.careerNum"/></label>
			<div class="input_box">
	            <html:text property="eduMngTchDetailDTO.career" tabindex="21"/>
			</div>
		</div>
		<!-- 교육이수 -->
		<div class="field">
			<label><bean:message key="LABEL.eduComp"/></label>
			<div class="input_box">
	            <html:text property="eduMngTchDetailDTO.eduComp" tabindex="22"/>
			</div>
		</div>
		<!-- 교관자격증 -->
		<div class="field">
			<label><bean:message key="LABEL.tchEduCert"/></label>
			<div class="input_box">
	            <html:text property="eduMngTchDetailDTO.tchEduCert" tabindex="23"/>
			</div>
		</div>
        <!-- 교관종류 -->
        <div class="field">
        	<label class="check"><bean:message key="LABEL.tchTypeDesc"/></label>
            <div class="input_box">
            	<html:text property="eduMngTchDetailDTO.tchTypeDesc" tabindex="24" />
                <p class="open_spop"><a><span>조회</span></a></p>
            </div>
		</div>
        <!-- 사용여부 -->
        <div class="field">
        	<label><bean:message key="LABEL.isUse"/></label>
            <div class="input_box">
            	<html:text property="eduMngTchDetailDTO.isUse" tabindex="25" />
                <p class="open_spop"><a><span>조회</span></a></p>
            </div>
		</div>
        <!-- 비고 -->
        <div class="field_long">
        	<label><bean:message key="LABEL.remark"/></label>
            <div class="input_box">
          		<html:textarea property="eduMngTchDetailDTO.remark" tabindex="30" styleClass="ta50" />
			</div>
		</div>
    </div> <!-- End of Form_box -->
</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
