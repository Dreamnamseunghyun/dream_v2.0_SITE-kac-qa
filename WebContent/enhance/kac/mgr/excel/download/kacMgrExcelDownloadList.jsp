<%--===========================================================================

author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.mgr.excel.download.action.KacMgrExcelDownloadAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<head>
<!--  -->
<title><bean:message key="PAGE.kacMgrExcelDownloadList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
var deptAc;
function loadPage() 
{
	deptAc = new autoC({"kacMgrExcelDownloadDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "kacMgrExcelDownloadDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
	//다운로드 유형
    acSysDesc("kacMgrExcelDownloadDTO.filterDownloadType","kacMgrExcelDownloadDTO.filterDownloadTypeId","ZRCYXLS_DATA_TYPE", true);
	
	//공항
    acSysDesc("kacMgrExcelDownloadDTO.filterAirportDesc","kacMgrExcelDownloadDTO.filterAirportId","AIRPORT_CODE");
	
    kacMgrExcelDownloadForm.elements['kacMgrExcelDownloadDTO.filterFromDate'].value = getMinusMonth2(new Date(), -1);
    kacMgrExcelDownloadForm.elements['kacMgrExcelDownloadDTO.filterToDate'].value = getToday();
}

function goDownloadex()
{
	//modal 
	//기다려주세요...
//	setModal('<bean:message key="MESSAGE.MSG0083"/>');
	
	excelServerAction("kacMgrExcelDownloadList", kacMgrExcelDownloadForm )
	
	// 10초 후 modal 닫기
//	setTimeout("afterDownloadex();", 10000);
}

function afterDownloadex()
{
	closeModal();	
}

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacMgrExcelDownloadList">
<html:hidden property="strutsAction"/>
<html:hidden property="kacMgrExcelDownloadDTO.filterDownloadTypeId"/>
<html:hidden property="kacMgrExcelDownloadDTO.filterAirportId"/>
<html:hidden property="kacMgrExcelDownloadDTO.filterDeptId"/>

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
	                <!-- 다운로드 유형 -->
	                <div class="field_long">
	                    <label class="check">다운로드 유형</label>
	                    <div class="input_box">
	                        <html:text property="kacMgrExcelDownloadDTO.filterDownloadType" tabindex="10"/>
	                        <p class="open_spop"><a><span>조회</span></a></p>
	                    </div>
	                </div>
					<!-- 공항명 -->			
					<div class="field">
						<label>공항명</label>
						<div class="input_box">
							<html:text property="kacMgrExcelDownloadDTO.filterAirportDesc" tabindex="20"/>
							<p class="open_spop"><a><span>조회</span></a></p>
						</div>
					</div>
	                <!-- 일간 -->
	                <div class="field">
	                    <label>일간</label>
	                    <div class="calendar_wrap">
	                        <div class="input_box input_carendar">
	                            <html:text property="kacMgrExcelDownloadDTO.filterFromDate" tabindex="30" />
	                            <p class="open_calendar"><span>날짜</span></p>
	                        </div>
	                        <div class="input_box input_carendar">
	                            <html:text property="kacMgrExcelDownloadDTO.filterToDate" tabindex="40" />
	                            <p class="open_calendar"><span>날짜</span></p>
	                        </div>
	                    </div>
	                </div>
	                <!-- 부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="kacMgrExcelDownloadDTO.filterDeptDesc" tabindex="60"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
                </div>
            </div><!--article_box end-->
    </div> <!--  end section_wrap -->
</html:form> 
</body>
</html>