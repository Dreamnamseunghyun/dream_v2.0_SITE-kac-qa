<%--===========================================================================
교관관리 상세
author  hyosung
version $Id: eduMngTchInfoDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.tch.action.EduMngTchInfoDetailAction" %>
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
<!-- 교관관리 -->
<title><bean:message key="LABEL.name"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

//자동완성변수
var eqCtgAc;

function loadPage() 
{
	if(ckCreate(currentPageId))
    {
    	goInput();
    }
    setForUpdate();
    setTitle("eduMngTchInfoDetailDTO.eduTchHistDesc");
    
    //설비종류
    eqCtgAc = new autoC({"eduMngTchInfoDetailDTO.eqCtgDesc":"description"});
    eqCtgAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eqCtgAc.setTable("TAEQCTG");
    eqCtgAc.setKeyName("eduMngTchInfoDetailDTO.eqCtgId");
    eqCtgAc.setAcResultMap({
        "eduMngTchInfoDetailDTO.eqCtgId":"eqctg_id"
    });
    eqCtgAc.init();
}
 
function goInput()
{
	sequenceNextVal('SQAEDUTCHHIST_ID');
}

function setSequenceVal(sequenceVal)
{
    eduMngTchInfoDetailForm.elements['eduMngTchInfoDetailDTO.eduTchHistId'].value = sequenceVal;
    eduMngTchInfoDetailForm.elements['eduMngTchInfoCommonDTO.eduTchHistId'].value = sequenceVal;
}

function goTabPage(pageId) 
{
    var form = document.eduMngTchInfoDetailForm;
    goCommonTabPage(form, '' , pageId);
}

function goSave()
{
    //================================
    // 필수 항목 체크한다.
    //================================
   	if(checkTwoDate(eduMngTchInfoDetailForm.elements['eduMngTchInfoDetailDTO.startDate'],
   			eduMngTchInfoDetailForm.elements['eduMngTchInfoDetailDTO.endDate'])) return;
    	
    if(checkValidation()) return;
    var struts=eduMngTchInfoDetailForm.strutsAction.value;
    
   if(ckCreate(currentPageId))eduMngTchInfoDetailForm.strutsAction.value = "<%=EduMngTchInfoDetailAction.EDU_DETAIL_INPUT%>";
   else eduMngTchInfoDetailForm.strutsAction.value = '<%=EduMngTchInfoDetailAction.EDU_DETAIL_UPDATE%>';
  
    var actionUrl = contextPath + "/eduMngTchInfoDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduMngTchInfoDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	
   //=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    
    if (parent.findGridRow) parent.findGridRow(eduMngTchInfoDetailForm.elements['eduMngTchInfoCommonDTO.eduTchHistId'].value);
    getTopPage().afterSaveAll(currentPageId);

    setTitle("eduMngTchInfoDetailDTO.eduTchHistDesc");
}


//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduMngTchInfoDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngTchCommonDTO.eduTchId"/>
<html:hidden property="eduMngTchCommonDTO.empId"/>
<html:hidden property="eduMngTchInfoCommonDTO.eduTchId"/>
<html:hidden property="eduMngTchInfoCommonDTO.eduTchHistId"/>
<html:hidden property="eduMngTchInfoDetailDTO.eduTchHistId"/>
<html:hidden property="eduMngTchInfoDetailDTO.eqCtgId"/>
<div class="article_box" id="detailBox">
	<div class="form_box">
		<!--근무처 -->
		<div class="field">
			<label><bean:message key="LABEL.eduTchHistDesc"/></label>
			<div class="input_box">
				<html:text property="eduMngTchInfoDetailDTO.eduTchHistDesc" tabindex="10" />
			</div>
		</div>
		<!--설비종류 -->
		<div class="field">
        	<label><bean:message key="LABEL.eqCtg2"/></label>
            <div class="input_box">
            	<html:text property="eduMngTchInfoDetailDTO.eqCtgDesc" tabindex="20"/>
              	<p class="open_spop"><a><span>조회</span> </a>
            </div>
		</div>
		<!-- 근무시작일 -->
        <div class="field">
           	<label><bean:message key="LABEL.workStartDate"/></label>
			<div class="calendar_wrap">
				<div class="input_box input_carendar">
					<html:text property="eduMngTchInfoDetailDTO.startDate" tabindex="15" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
            </div> 
        </div>
		<!-- 근무종료일 -->
        <div class="field">
           	<label><bean:message key="LABEL.workEndDate"/></label>
			<div class="calendar_wrap">
				<div class="input_box input_carendar">
					<html:text property="eduMngTchInfoDetailDTO.endDate" tabindex="15" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
            </div> 
        </div>
    	<!-- 비고 -->
        <div class="field_long">
	        <label><bean:message key="LABEL.remark"/></label>
	        <div class="input_box">
	        	<html:textarea property="eduMngTchInfoDetailDTO.remark" tabindex="50" styleClass="ta50" />
			</div>
        </div>
		<div class="field_blank">
		</div>
		<div class="field_blank">
		</div>
    </div> <!-- End of Form_box -->
</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
