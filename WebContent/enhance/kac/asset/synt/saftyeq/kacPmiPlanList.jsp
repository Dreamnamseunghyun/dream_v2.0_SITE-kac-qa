<%--===========================================================================

author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.asset.synt.saftyeq.action.KacAssetSyntSaftyeqAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<head>
<!-- 예방점검계획서 -->
<title><bean:message key="PAGE.kacPmiPlanList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">

function loadPage() 
{
	
}

/*
 * 예방점검계획서(년간)
 */
function goPmiYearList()
{
	var locDesc=kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocDesc'].value;
	var planYear=kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterFromDate'].value.substring(0,4);
	var eqlocId=kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocId'].value;
	
	var equipId="";
	var compNo=loginUser.compNo;
	var year=getYear();
	var month=getMonth();
	var thisMonth=year+'.'+month;
	 
	 openUbiReport("pmiYearList", "compNo="+compNo+"&eqlocId="+eqlocId+"&planYear="+planYear+"&thisMonth="+thisMonth+"&locDesc="+locDesc+"&equipId="+equipId);
}

/*
 * 예방점검계획서(월간)
 */
function goPmiMonthList()
{
	var dayArray=kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterFromDate'].value.split('-');
	var year	= dayArray[0];
	var month 	= dayArray[1];
	
	var deptId, pmNo, equipId, eqCtgId, isLawEq, mainMngId, subMngId 		= "";
	var eqCtgType, wkctrId, woType, pmType, workKind, periodType, cycle 	= "";
	var eqLocId 	= kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocId'].value;
	var locDesc 	= kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocDesc'].value;
    
    openUbiReport("planMonthFins", "MONTH="+month+"&YEAR="+year+"&locDesc="+locDesc+"&compNo="+loginUser.compNo+"&deptId="+deptId+"&pmNo="+pmNo+"&equipId="+equipId+"&eqLocId="+eqLocId+"&eqCtgId="+eqCtgId+"&isLawEq="+isLawEq+"&mainMngId="+mainMngId+"&subMngId="+subMngId+"&eqCtgType="+eqCtgType+"&wkctrId="+wkctrId+"&woType="+woType+"&pmType="+pmType+"&workKind="+workKind+"&periodType="+periodType+"&cycle="+cycle);
}

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacPmiPlanList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="kacAssetSyntSaftyeqDTO.filterEqLocId"/>
    <!-- searchbox 박스 Line -->
    <div class="section_wrap">
        <div class="sheader_box">
            <div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
			</div>
			<div class="function_box filter not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>
				<div class="fb_group2">
				</div>
			</div>
           </div><!--sheader_box end-->
           <div class="article_box">
               <div class="form_box">

	                <!-- 년월 -->
					<div class="field">
						<label>년월</label>
						<div class="input_box">
							<html:text property="kacAssetSyntSaftyeqDTO.filterFromDate" />
							<p class="open_mon_calendar"><span>날짜</span></p>
						</div>
					</div>
	                <!-- 현장명 -->
	                <div class="field_long">
	                    <label>현장명</label>
	                    <div class="input_box">
	                        <html:text property="kacAssetSyntSaftyeqDTO.filterEqLocDesc" tabindex="30"/>
	                        <p class="open_spop"><a><span>조회</span></a></p>
	                    </div>
	                </div>
					
					<div class="fbtn_area">
						<a href="javascript:goPmiYearList()">연간Report</a> <a href="javascript:goPmiMonthList()">월간Report</a>
					</div>
                </div>
            </div><!--article_box end-->
    </div> <!--  end section_wrap -->
</html:form> 
</body>
</html>