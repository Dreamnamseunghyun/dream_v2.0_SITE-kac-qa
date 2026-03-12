<%--===========================================================================
author  hyosung
version $Id: eduMngPastDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.past.action.EduMngPastDetailAction" %>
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
var eqCtgAc;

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
    setTitle("eduMngPastDetailDTO.empName");

    //성명
    nameAc = new autoC({"eduMngPastDetailDTO.empName":"emp_name"});
    nameAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    nameAc.setTable("TAEMP");
    nameAc.setKeyName("eduMngPastDetailDTO.empId");
    nameAc.setAcResultMap({
        "eduMngPastDetailDTO.empId":"emp_id"
        ,"eduMngPastDetailDTO.deptDesc":"deptDesc"
    });
    nameAc.init();
    
    //설비종류
    eqCtgAc = new autoC({"eduMngPastDetailDTO.eqCtgFullDesc":"full_desc"});
    eqCtgAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eqCtgAc.setTable("TAEQCTG");
    eqCtgAc.setKeyName("eduMngPastDetailDTO.eqCtgId");
    eqCtgAc.setAcResultMap({
        "eduMngPastDetailDTO.eqCtgId":"eqctg_id"
        ,"eduMngPastDetailDTO.eqCtgDesc":"description"
    });
    eqCtgAc.init();
}

function goInput()
{
    sequenceNextVal('SQAWORKHISTTIME_ID');
}

function goUpdate()
{
}

function setSequenceVal(sequenceVal)
{
	eduMngPastDetailForm.elements['eduMngPastDetailDTO.workHistTimeId'].value = sequenceVal;
	eduMngPastDetailForm.elements['eduMngPastCommonDTO.workHistTimeId'].value = sequenceVal;
}

function goTabPage(pageId) 
{
    var form = document.eduMngPastDetailForm;
    goCommonTabPage(form, '' , pageId);
}

function goSave()
{
    //================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;
    
    //strutsAction 셋팅.
    if(ckCreate(currentPageId)) eduMngPastDetailForm.strutsAction.value = "<%=EduMngPastDetailAction.EDU_DETAIL_INPUT%>";
    else eduMngPastDetailForm.strutsAction.value = '<%=EduMngPastDetailAction.EDU_DETAIL_UPDATE%>';
    
    var actionUrl = contextPath + "/eduMngPastDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduMngPastDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     eduMngPastDetailForm.elements['eduMngPastCommonDTO.workHistTimeId'].value = eduMngPastDetailForm.elements['eduMngPastDetailDTO.workHistTimeId'].value;

     if (parent.findGridRow)parent.findGridRow(eduMngPastDetailForm.elements['eduMngPastDetailDTO.workHistTimeId'].value);
     
     setTitle("eduMngPastDetailDTO.empName");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
}

function goTabPage(pageId)
{
 	var form = document.eduMngPastDetailForm;
	goCommonTabPage(form, '' , pageId);	
}

function afterSetDate(_name)
{
	setWorkDate();
}

function setWorkDate()
{
	if(eduMngPastDetailForm.elements['eduMngPastDetailDTO.workStartDate'].value == '' 
			|| eduMngPastDetailForm.elements['eduMngPastDetailDTO.workEndDate'].value == '')
	{
		eduMngPastDetailForm.elements['eduMngPastDetailDTO.workDate'].value = '';
	}
	else
	{
		eduMngPastDetailForm.elements['eduMngPastDetailDTO.workDate'].value =
			getDayInterval(eduMngPastDetailForm.elements['eduMngPastDetailDTO.workStartDate'].value,eduMngPastDetailForm.elements['eduMngPastDetailDTO.workEndDate'].value);
	}
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduMngPastDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngPastCommonDTO.workHistTimeId"/>
<html:hidden property="eduMngPastDetailDTO.eqCtgDesc"/>
<html:hidden property="eduMngPastDetailDTO.empId"/>
<html:hidden property="eduMngPastDetailDTO.eqCtgId"/>
<html:hidden property="eduMngPastDetailDTO.workHistTimeId"/>
<div class="article_box" id="detailBox">
	<div class="form_box">
		<!--과거이력 -->
		<div class="field">
        	<label><bean:message key="LABEL.pastHist"/></label>
            <div class="input_box">
            	<html:text property="eduMngPastDetailDTO.description" tabindex="1"/>
            </div>
		</div>
        <!--설비종류 -->
        <div class="field">
        	<label><bean:message key="LABEL.eqCtg2"/></label>
            <div class="input_box">
              	<html:text property="eduMngPastDetailDTO.eqCtgFullDesc" tabindex="5"/>
            	<p class="open_spop"><a><span>조회</span> </a>
            </div>
      	</div>
       	<!-- 성명 -->
        <div class="field">
         	<label><bean:message key="LABEL.name"/></label>
            <div class="input_box">
            	<html:text property="eduMngPastDetailDTO.empName" tabindex="10"/>
               	<p class="open_spop"><a><span>조회</span></a></p>
            </div>
       	</div>
		<!--근무일 -->
		<div class="field">
        	<label><bean:message key="LABEL.dept"/></label>
            <div class="input_read">
            	<html:text property="eduMngPastDetailDTO.deptDesc" tabindex="11" readonly="true"/>
            </div>
		</div>
		<!-- 근무시작일 -->
        <div class="field">
           	<label><bean:message key="LABEL.workStartDate"/></label>
			<div class="calendar_wrap">
				<div class="input_box input_carendar">
					<html:text property="eduMngPastDetailDTO.workStartDate" tabindex="15" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
            </div> 
        </div>
		<!-- 근무종료일 -->
        <div class="field">
           	<label><bean:message key="LABEL.workEndDate"/></label>
			<div class="calendar_wrap">
				<div class="input_box input_carendar">
					<html:text property="eduMngPastDetailDTO.workEndDate" tabindex="20" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
            </div> 
        </div>
		<!--근무일 -->
		<div class="field">
        	<label><bean:message key="LABEL.workStartEndDate"/></label>
            <div class="input_read">
            	<html:text property="eduMngPastDetailDTO.workDate" tabindex="25" readonly="true"/>
            </div>
		</div>
		<!--근무시간-->
		<div class="field">
        	<label><bean:message key="LABEL.eduWorkTime"/></label>
            <div class="input_box">
            	<html:text property="eduMngPastDetailDTO.workTime" tabindex="30"/>
            </div>
		</div>
        <!-- 비고 -->
        <div class="field_long">
        	<label><bean:message key="LABEL.remark"/></label>
            <div class="input_box">
          		<html:textarea property="eduMngPastDetailDTO.remark" tabindex="20" styleClass="ta50" />
			</div>
		</div>
    </div> <!-- End of Form_box -->
</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
