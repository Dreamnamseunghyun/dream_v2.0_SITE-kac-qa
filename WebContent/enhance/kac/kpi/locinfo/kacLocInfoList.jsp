<%--===========================================================================
현장개요 - 목록
author euna0207
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.kpi.locinfo.action.KacLocInfoAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<title><bean:message key="PAGE.kacLocInfoList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">

var eqLocDescAc;
var myGrid;
var selectedId, selectedInd;
/** 자동완성 변수 */
function loadPage() 
{
	_fromDate = getYear()+"0101";
	kacLocInfoForm.elements['kacLocInfoDTO.filterEqLocId'].value = loginUser.eqLocId;
	kacLocInfoForm.elements['kacLocInfoDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
	kacLocInfoForm.elements['kacLocInfoDTO.filterFromDate'].value = dataToDate(_fromDate);
	kacLocInfoForm.elements['kacLocInfoDTO.filterToDate'].value = getToday();
	 
    eqLocDescAc = new autoC({"kacLocInfoDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
  	   "comp_no":loginUser.compNo
  	   });
    eqLocDescAc.setAcResultMap({
        "kacLocInfoDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.setKeyName("kacLocInfoDTO.filterEqLocId");
    eqLocDescAc.init();
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	if(checkValidation()) return;
    goOpen();
}

/**
 * Tab 이동시 호출
 */
 function goTabPage(pageId)
 {
	goCommonTabPage(kacLocInfoForm, <%= KacLocInfoAction.KPIEQUIP_DETAIL_INIT %>, pageId); 
}


/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('kacLocInfoDetail');
}

/**
 * 엑셀 다운.
 */
 function goExcel()
 {
	 kacLocInfoForm.elements['kacLocInfoDTO.filterEqLocId'].value = "";	
	 excelServerAction("kacLocInfoList", kacLocInfoForm );  
 }
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/kacLocInfoList">
<html:hidden property="strutsAction"/>
<html:hidden property="kacLocInfoDTO.filterEqLocId"/><!-- Key -->
<html:hidden property="kacLocInfoDTO.eqlocId"/><!-- Key -->
    <!-- searchbox 박스 Line -->
    <div class="section_wrap">
    	<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
			</div>
			<div class="function_box filter">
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
                   <!-- 시설위치  -->   
                   <div class="field">
                        <label><bean:message key="LABEL.location"/></label>
                        <div class="input_box">
                           <html:text property="kacLocInfoDTO.filterEqLocDesc" tabindex="30"/>
                            <p class="open_spop">
                                <a>
                                    <span>조회</span>
                                </a>
                            </p>
                      </div>
                   </div> 
				<!-- 조회조건 -->
				<div class="field">
				    <label><bean:message key="LABEL.searchOption"/></label>
					<div class="calendar_wrap">
				    	<div class="input_box input_carendar">
				       		 <html:text property="kacLocInfoDTO.filterFromDate" tabindex="30" />
				    		<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
				    		<html:text property="kacLocInfoDTO.filterToDate" tabindex="40" />
							<p class="open_calendar"><span>날짜</span></p>
				    	</div>
				    </div>
				</div>
	           	</div>
   			</div><!--article_box end-->
    	</div> <!--  end section_wrap -->
    	
</html:form> 
</body>
</html>