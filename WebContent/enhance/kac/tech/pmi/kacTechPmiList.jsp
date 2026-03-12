<%--===========================================================================
성능점검일지 - 목록
author nhkim8548
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.tech.pmi.action.KacTechPmiAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<title><bean:message key="PAGE.kacTechPmiList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">

var myGrid;

/** 자동완성 변수 */
//var equipAc;

function loadPage() 
{
	equipAc = new autoC({"kacTechPmiDTO.filterEquipDesc":"full_desc"});
	equipAc.setTable("TAEQUIPMENT");
	equipAc.setAcConditionMap({
  	   "comp_no":loginUser.compNo
  	   });
	equipAc.setAcResultMap({
        "kacTechPmiDTO.filterEquipId":"equip_id"
    });
	equipAc.init();
}
	
/*
 * 성능점검일지 보기(상세)
 */
function goFuncRinsDayList()
{
    if(checkValidation()) return;
	
	var _equipId = kacTechPmiForm.elements['kacTechPmiDTO.filterEquipId'].value;
	var _equipDesc = kacTechPmiForm.elements['kacTechPmiDTO.filterEquipDesc'].value;
	var _fromDate = dateToData(kacTechPmiForm.elements['kacTechPmiDTO.fromDate'].value);
	var _toDate = dateToData(kacTechPmiForm.elements['kacTechPmiDTO.toDate'].value);
	var _locDesc = dateToData(kacTechPmiForm.elements['kacTechPmiDTO.locDesc'].value);
	
	openUbiReport("funcRinsDayList"
					, "compNo="+loginUser.compNo
		    		+ "&equipId="+_equipId
		    		+ "&equipDesc="+_equipDesc
					+ "&fromDate="+_fromDate
					+ "&toDate="+_toDate
					+ "&locDesc="+_locDesc
				);
}

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/kacTechPmiList">
<html:hidden property="strutsAction"/>
<html:hidden property="kacTechPmiDTO.filterEquipId"/>
<html:hidden property="kacTechPmiDTO.equipId"/>
<html:hidden property="kacTechPmiDTO.fromDate"/>
<html:hidden property="kacTechPmiDTO.toDate"/>
<html:hidden property="kacTechPmiDTO.locDesc"/>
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
                   <!-- 시설물  -->   
                   <div class="field_long">
                        <label><bean:message key="LABEL.equipDesc"/></label>
                        <div class="input_box">
                           <html:text property="kacTechPmiDTO.filterEquipDesc" tabindex="10"/>
                            <p class="open_spop">
                                <a>
                                    <span>조회</span>
                                </a>
                            </p>
                      </div>
                   </div> 
				<!-- 년월 -->
				<div class="field">
				    <label><bean:message key="LABEL.yyyymm"/></label>
					<div class="calendar_wrap">
				    	<div class="input_box input_carendar">
				       		 <html:text property="kacTechPmiDTO.filterYyyymm" tabindex="20" />
				    		<p class="open_calendar"><span>날짜</span></p>
						</div>
				    </div>
				</div>
	           	</div>
	           	<div class="fbtn_area">
					<a href="javascript:goFuncRinsDayList()">성능점검일지 보기(상세)</a>
				</div>
   			</div><!--article_box end-->
    	</div> <!--  end section_wrap -->
</html:form> 
</body>
</html>