<%--===========================================================================
교과목관리 - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.course.action.EduMngCourseDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="common.bean.User"%>
<%
    User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<title><bean:message key='MENU.EDUMNGCOURSE' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">// 저장 시 수행되는 action

<!--//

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

    setTitle("eduMngCourseDetailDTO.courseListDesc");
    
    setForUpdate();
    
    //자격증
    eduCertAc = new autoC({"eduMngCourseDetailDTO.eduCertDesc":"eduCertDesc"});
    eduCertAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCertAc.setTable("TAEDUCERT");
    eduCertAc.setKeyName("eduMngCourseDetailDTO.eduCertId");
    eduCertAc.setAcResultMap({
        "eduMngCourseDetailDTO.eduCertId":"eduCertId"
        ,"eduMngCourseDetailDTO.eduCertNo":"eduCertNo"
        ,"eduMngCourseDetailDTO.certEqDesc":"certEqDesc"
    });
    eduCertAc.init();
    
    acSysDesc("eduMngCourseDetailDTO.isUse","eduMngCourseDetailDTO.isUse","IS_USE",true);
}

function goInput()
{
	sequenceNextVal('SQAEDUCOURSELIST_ID');
	
    eduMngCourseDetailForm.elements['eduMngCourseDetailDTO.isUse'].value = 'Y';
    valSysDir('eduMngCourseDetailDTO.isUse', 'eduMngCourseDetailDTO.isUse', 'IS_USE', true);
}

function setSequenceVal(sequenceVal)
{
    eduMngCourseDetailForm.elements['eduMngCourseDetailDTO.courseListId'].value = sequenceVal;
    eduMngCourseDetailForm.elements['eduMngCourseCommonDTO.courseListId'].value = sequenceVal;
}

function goUpdate()
{
}

function goSave()
{
    if(checkValidation()) return;
    
    if(ckCreate(currentPageId)) eduMngCourseDetailForm.strutsAction.value = "<%=EduMngCourseDetailAction.EDU_MNG_COURSE_DETAIL_INPUT%>";
    else eduMngCourseDetailForm.strutsAction.value = '<%=EduMngCourseDetailAction.EDU_MNG_COURSE_DETAIL_UPDATE%>';
    
    var actionUrl = contextPath + "/eduMngCourseDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduMngCourseDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
     if (!checkHttpXml(ajaxXmlDoc)) return;
     eduMngCourseDetailForm.elements['eduMngCourseCommonDTO.courseListId'].value = eduMngCourseDetailForm.elements['eduMngCourseDetailDTO.courseListId'].value;

     if (parent.findGridRow)parent.findGridRow(eduMngCourseDetailForm.elements['eduMngCourseCommonDTO.courseListId'].value);
     
     setTitle("eduMngCourseDetailDTO.courseListDesc");
     getTopPage().afterSaveAll(currentPageId);
}

function goTabPage(pageId)
{
	var form = document.eduMngCourseDetailForm;
    goCommonTabPage(form, '' , pageId);
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/eduMngCourseDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="eduMngCourseCommonDTO.courseListId" />
	<html:hidden property="eduMngCourseDetailDTO.eduCertNo" />
	<html:hidden property="eduMngCourseDetailDTO.eduCertId" />
	<html:hidden property="eduMngCourseDetailDTO.courseListId" />
    <div class="article_box">
        <div class="form_box">
        	<!-- 교과목명  -->
            <div class="field_long">
				<label class="check"><bean:message key="LABEL.courseDesc"/></label>
				<div class="input_box">
					<html:text property="eduMngCourseDetailDTO.courseListDesc"  tabindex="10" />
				</div>
			</div>
			<!-- 자격증 -->
            <div class="field">
				<label class="check"><bean:message key="LABEL.certifi"/></label>
				<div class="input_box">
					<html:text property="eduMngCourseDetailDTO.eduCertDesc"  tabindex="15" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 시설명칭 -->
            <div class="field">
				<label><bean:message key="LABEL.certEqDesc"/></label>
				<div class="input_read">
					<html:text property="eduMngCourseDetailDTO.certEqDesc"  tabindex="17" readonly="true"/>
				</div>
			</div>
			<!-- 교육시간 -->
			<div class="field">
				<label><bean:message key="LABEL.eduTotalTime"/></label>
				<div class="input_box">
		            <html:text property="eduMngCourseDetailDTO.courseTime" tabindex="20"/>
				</div>
			</div>
			<!-- 정렬 -->
			<div class="field">
				<label><bean:message key="LABEL.align"/></label>
				<div class="input_box">
		            <html:text property="eduMngCourseDetailDTO.ordNo" tabindex="25"/>
				</div>
			</div>
			<!-- 사용여부 -->
            <div class="field">
				<label class="check"><bean:message key="LABEL.isUse"/></label>
				<div class="input_box">
					<html:text property="eduMngCourseDetailDTO.isUse"  tabindex="30" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
		    <!-- 비고 -->
	    	<div class="field_long">
	        	<label><bean:message key="LABEL.remark"/></label>
	        	<div class="input_box">
	            	<html:textarea property="eduMngCourseDetailDTO.remark" tabindex="70" styleClass="ta50" />
	            </div>
	      	</div>    
		    <!-- 비고 -->
	    	<div class="field_long">
	        	<label><bean:message key="LABEL.courseComment"/></label>
	        	<div class="input_box">
	            	<html:textarea property="eduMngCourseDetailDTO.courseComment" tabindex="80" styleClass="ta50" />
	            </div>
	      	</div>    
	    </div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>             
</body>
</html>
