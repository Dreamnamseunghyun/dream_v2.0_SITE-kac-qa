<%--===========================================================================
이상점검조치 - 상세
author  kim21017
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="dream.work.rpt.mabdpoint.action.MaBdPointDetailAction"%>
<%@ page import="common.bean.User"%>
<%
    User loginUser = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html:html>
<head>
<title><bean:message key='LABEL.woNo' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
/** 자동완성 변수  */
var repairNameAc;

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else 
	{
		goUpdate(); 
	}
	
	setTitle("maBdPointDetailDTO.inspectWoNo", "maBdPointDetailDTO.checkPoint");
	
	setForUpdate();

    repairNameAc = new autoC({"maBdPointDetailDTO.repairName":"emp_name"});
    repairNameAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"is_join":"Y"
  	   });
    repairNameAc.setTable("TAEMP");
    repairNameAc.setKeyName("maBdPointDetailDTO.repairBy");
    repairNameAc.setAcResultMap({
        "maBdPointDetailDTO.repairBy":"emp_id"
    });
    repairNameAc.init();

    //교대조  AC
    acSysDesc("maBdPointDetailDTO.pmPointRepStatusDesc","maBdPointDetailDTO.pmPointRepStatus","PM_POINT_REP_STATUS",true);
}
	
function goInput()
{}
function goUpdate()
{
	if(maBdPointDetailForm.elements['maBdPointDetailDTO.pmRepMethodType'].value=='WO'){
		setDisableAll();
	}else{
		setEnableAll();
	}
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
    
	//strutsAction 셋팅.
	if(!ckCreate(currentPageId)) 
		maBdPointDetailForm.strutsAction.value = '<%=MaBdPointDetailAction.BD_DETAIL_UPDATE%>';
	
	var actionUrl = contextPath + "/maBdPointDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maBdPointDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
function afterSave(ajaxXmlDoc)
{
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	maBdPointDetailForm.elements['maBdPointDetailDTO.woNgPointId'].value = maBdPointDetailForm.elements['maBdPointCommonDTO.woNgPointId'].value;
	if (parent.findGridRow)	parent.findGridRow(maBdPointDetailForm.elements['maBdPointDetailDTO.woNgPointId'].value);
    
	getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maBdPointDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maBdPointCommonDTO.woNgPointId" />
	
	<html:hidden property="maBdPointDetailDTO.woNgPointId" />
	<html:hidden property="maBdPointDetailDTO.pmRepMethodType" />
	<html:hidden property="maBdPointDetailDTO.repairBy" />
	<html:hidden property="maBdPointDetailDTO.pmPointRepStatus" />
	<div class="article_box">
		<div class="form_box">
			<!-- 점검일자 -->
			<div class="field">
				<label><bean:message key="LABEL.inspectDate"/></label>
				<div class="input_read">
					<html:text property="maBdPointDetailDTO.inspectDate" readonly="true"/>
				</div>
			</div>
			<!-- 담당부서 -->
			<div class="field">
				<label><bean:message key="LABEL.manageDept"/></label>
				<div class="input_read">
					<html:text property="maBdPointDetailDTO.deptDesc" readonly="true"/>
				</div>
			</div>
			<!-- 설비위치 -->
			<div class="field">
				<label><bean:message key="LABEL.eqLocDesc"/></label>
				<div class="input_read">
					<html:text property="maBdPointDetailDTO.eqLocDesc" readonly="true"/>
				</div>
			</div>
			<!-- 작업자 -->
			<div class="field">
				<label><bean:message key="LABEL.woCraft"/></label>
				<div class="input_read">
					<html:text property="maBdPointDetailDTO.woCraft" readonly="true"/>
				</div>
			</div>
			<!-- 설비 -->
			<div class="field">
				<label><bean:message key="LABEL.equipment"/></label>
				<div class="input_read">
					<html:text property="maBdPointDetailDTO.equipDesc" readonly="true"/>
				</div>
			</div>
			<!-- 점검부위 -->
			<div class="field">
				<label><bean:message key="LABEL.pmAsmb"/></label>
				<div class="input_read">
					<html:text property="maBdPointDetailDTO.asmbDesc" readonly="true"/>
				</div>
			</div>
			<!-- 점검항목 -->
			<div class="field">
				<label><bean:message key="LABEL.checkPoint"/></label>
				<div class="input_read">
					<html:text property="maBdPointDetailDTO.checkPoint" readonly="true"/>
				</div>
			</div>
			<!-- 점검방법 -->
			<div class="field">
				<label><bean:message key="LABEL.checkMethod"/></label>
				<div class="input_read">
					<html:text property="maBdPointDetailDTO.checkMethod" readonly="true"/>
				</div>
			</div>
			<!-- 적정기준 -->
			<div class="field">
				<label><bean:message key="LABEL.fitBasis"/></label>
				<div class="input_read">
					<html:text property="maBdPointDetailDTO.fitBasis" readonly="true"/>
				</div>
			</div>
			<!-- 수치/판정 구분 -->
			<div class="field">
				<label><bean:message key="LABEL.checkType"/></label>
				<div class="input_read">
					<html:text property="maBdPointDetailDTO.checkType" readonly="true"/>
				</div>
			</div>
			<!-- 설정값()/단위 -->
			<div class="field">
				<label><bean:message key="LABEL.checkValUom"/></label>
				<div class="input_read">
					<html:text property="maBdPointDetailDTO.checkUom" readonly="true"/>
				</div>
			</div>
			<!-- 점검값 -->
			<div class="field">
				<label><bean:message key="LABEL.resultVal"/></label>
				<div class="input_read">
					<html:text property="maBdPointDetailDTO.resultValue" readonly="true"/>
				</div>
			</div>
			<!-- 점검결과 -->
			<div class="field">
				<label><bean:message key="LABEL.rsltStatusDesc"/></label>
				<div class="input_read">
					<html:text property="maBdPointDetailDTO.pmPointRsltStatusDesc" readonly="true"/>
				</div>
			</div>
			<!-- 조치W/O# -->
			<div class="field">
				<label><bean:message key="LABEL.inspectWoNo"/></label>
				<div class="input_read">
					<html:text property="maBdPointDetailDTO.inspectWoNo" readonly="true"/>
				</div>
			</div>
			<!-- 점검세부내용 -->
			<div class="field_long">
				<label><bean:message key="LABEL.inspectRemark"/></label>
				<div class="input_read">
					<html:text property="maBdPointDetailDTO.inspectRemark" readonly="true"/>
				</div>
			</div>
			<!-- 조치결과  -->
			<div class="field">
				<label><bean:message key="LABEL.reCdResult"/></label>
				<div class="input_box">
					<html:text property="maBdPointDetailDTO.pmPointRepStatusDesc" tabindex="10" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 조치내용 -->
			<div class="field">
				<label><bean:message key="LABEL.repairDesc"/></label>
				<div class="input_box">
					<html:text property="maBdPointDetailDTO.repairDesc"  tabindex="20" />
				</div>
			</div>
			<!-- 조치일자 -->
			<div class="field">
				<label><bean:message key="LABEL.repDate"/></label>
				<div class="input_box">
					<html:text property="maBdPointDetailDTO.repairDate" tabindex="30" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 조치자 -->
			<div class="field">
				<label><bean:message key="LABEL.repairBy"/></label>
				<div class="input_box">
					<html:text property="maBdPointDetailDTO.repairName" tabindex="40" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 조치결과점검값 -->
			<div class="field">
				<label><bean:message key="LABEL.bdRsltVal"/></label>
				<div class="input_box">
					<html:text property="maBdPointDetailDTO.repairValue"  tabindex="50" styleClass="num"/>
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>