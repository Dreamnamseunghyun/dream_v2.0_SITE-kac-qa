<%--===========================================================================
author  youngjoo38
version $Id:$ 
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ page import="dream.work.pm.past.action.WorkPmiPastDInsPointListAction" %>
<%@ page import="dream.work.pm.past.action.WorkPmiPastDInsPointDetailAction" %>

<html:html>
<head>
<!-- 점검 디테일 -->
<title><bean:message key='LABEL.pm' /></title>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
<!-- //

function loadPage() 
{	
	if(ckCreate(currentPageId)) goInput();
    else goUpdate();

	setTitle("workPmiPastDInsPointDetailDTO.checkPoint");
    
    //For Save
    setForUpdate();
    
    // 점검결과 자동완성
    acSysDesc("workPmiPastDInsPointDetailDTO.pmPointRsltStatus","workPmiPastDInsPointDetailDTO.pmPointRsltStatusId","PM_POINT_RSLT_STATUS", true);
    
    setDisableAll();
}

function goUpdate()
{
}

function goInput()
{
}
	
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

    <html:form action="/workPmiPastDInsPointDetail">
        <html:hidden property="strutsAction" />
        <html:hidden property="workPmiPastDInsCommonDTO.pmInsDPointId" />          <!-- Key -->
        <html:hidden property="workPmiPastDInsCommonDTO.pmInsDListId" />          
        <html:hidden property="workPmiPastDInsPointDetailDTO.pmInsDPointId" />    
        <html:hidden property="workPmiPastDInsPointDetailDTO.pmInsDListId" />    
        <html:hidden property="workPmiPastDInsPointDetailDTO.checkPointId" />    
        <html:hidden property="workPmiPastDInsPointDetailDTO.pmId" />    
        <html:hidden property="workPmiPastDInsPointDetailDTO.eqAsmbId" />    
        <html:hidden property="workPmiPastDInsPointDetailDTO.checkMethodId" />    
        <html:hidden property="workPmiPastDInsPointDetailDTO.checkTypeId" />    
        <html:hidden property="workPmiPastDInsPointDetailDTO.stwrkPointId" />    
        <html:hidden property="workPmiPastDInsPointDetailDTO.isActiveId" />    
        <html:hidden property="workPmiPastDInsPointDetailDTO.pmPointRsltStatusId" />    
        <html:hidden property="workPmiPastDInsPointDetailDTO.stwrkPointId" />    
        <html:hidden property="workPmiPastDInsPointDetailDTO.pmPointId" />    
        <html:hidden property="workPmiPastDInsPointDetailDTO.resultValue2" />
        <html:hidden property="workPmiPastDInsPointDetailDTO.resultValue3" />
        
        <div class="article_box">
            <div class="form_box">
                <!-- 점검순서 -->
                <div class="field" id="disableDiv">
                    <label><bean:message key="LABEL.pmStepNum"/></label>
                    <div class="input_read">
                        <html:text property="workPmiPastDInsPointDetailDTO.stepNum" tabindex="10" styleClass="num" readonly="true"/>
                    </div>
                </div>
                <!-- 점검부위 -->
                <div class="field">
                    <label><bean:message key="LABEL.pmAsmb"/></label>
                    <div class="input_read">
                        <html:text property="workPmiPastDInsPointDetailDTO.eqAsmbDesc" tabindex="20" readonly="true"/>
                    </div>
                </div>
                <!-- 점검항목 -->
                <div class="field">
                    <label><bean:message key="LABEL.checkPoint"/></label>
                    <div class="input_read">
                        <html:text property="workPmiPastDInsPointDetailDTO.checkPoint" tabindex="30" readonly="true"/>
                    </div>
                </div>
                <!-- 점검방법 -->
                <div class="field">
                    <label><bean:message key="LABEL.checkMethod"/></label>
                    <div class="input_read">
                        <html:text property="workPmiPastDInsPointDetailDTO.checkMethod" tabindex="40" readonly="true"/>
                    </div>
                </div>
                <!-- 적정기준 -->
                <div class="field">
                    <label><bean:message key="LABEL.fitBasis"/></label>
                    <div class="input_read">
                        <html:text property="workPmiPastDInsPointDetailDTO.fitBasis" tabindex="50" readonly="true"/>
                    </div>
                </div>
                <!-- 수치/판정 구분 -->
                <div class="field">
                    <label><bean:message key="LABEL.checkType"/></label>
                    <div class="input_read">
                        <html:text property="workPmiPastDInsPointDetailDTO.checkTypeDesc" tabindex="60" readonly="true"/>
                    </div>
                </div>
                <!-- 설정값/단위 -->
                <div class="field">
                    <label><bean:message key="LABEL.checkValUom"/></label>
                    <div class="input_read">
                        <html:text property="workPmiPastDInsPointDetailDTO.checkValUom" tabindex="60" readonly="true"/>
                    </div>
                </div>
                <!-- 시행여부 -->
                <div class="field">
                    <label><bean:message key="LABEL.isActive"/></label>
                    <div class="input_read">
                        <html:text property="workPmiPastDInsPointDetailDTO.isActive" tabindex="70" readonly="true"/>
                    </div>
                </div>
                <!-- 비고 -->
                <div class="field_long">
                    <label><bean:message key="LABEL.remark"/></label>
                    <div class="input_read">
                        <html:textarea property="workPmiPastDInsPointDetailDTO.remark" styleClass="ta50" tabindex="80"  readonly="true"/>
                    </div>
                </div>
                <!-- 표준점검항목 -->
	            <div class="field">
	                <label><bean:message key="LABEL.stdPmCheckPoint"/></label>
	                <div class="input_read">
	                    <html:text property="workPmiPastDInsPointDetailDTO.stwrkPointDesc" readonly="true" />
	                </div>
	            </div>
                <!-- 점검결과 -->
                <div class="field">
                    <label><bean:message key="LABEL.rsltStatusDesc"/></label>
                    <div class="input_box">
                        <html:text property="workPmiPastDInsPointDetailDTO.pmPointRsltStatus" tabindex="90"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
                <!-- 점검값 -->
                <div class="field_long ty3">
                    <label><bean:message key="LABEL.resultVal"/></label>
                    <div class="multi_wrap">
	                    <div class="input_box">
	                        <html:text property="workPmiPastDInsPointDetailDTO.resultValue" tabindex="92" styleClass="num"/>
	                    </div>
	                    <!--  
	                    <div class="input_box">
	                        <html:text property="workPmiPastDInsPointDetailDTO.resultValue2" tabindex="94" styleClass="num"/>
	                    </div>
	                    <div class="input_box">
	                        <html:text property="workPmiPastDInsPointDetailDTO.resultValue3" tabindex="96" styleClass="num"/>
	                    </div>
	                    -->
                    </div>
                </div>
                <!-- 검사세부내용 -->
                <div class="field_long">
                    <label><bean:message key="LABEL.checkDetailRemark"/></label>
                    <div class="input_box">
                        <html:textarea property="workPmiPastDInsPointDetailDTO.insDetail" styleClass="ta50" tabindex="100" />
                    </div>
                </div>
            </div>
            <!-- End of Form_box -->
        </div>
        <!-- End of Article_box -->
    </html:form>
</body>
</html:html>
