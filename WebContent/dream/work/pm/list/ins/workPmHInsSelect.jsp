<%--===========================================================================
author  jung7126
version $Id: workPmHInsSelect.jsp,v 1.0 2015/12/04 07:26:18 jung7126 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.pm.list.action.WorkPmListHInsResultMstrListAction" %>
<%@ page import="dream.work.pm.list.action.WorkPmListHInsResultMstrDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!--시간점검결과 생성 -->
<title><bean:message key="LABEL.workPmHInsSelect"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">

var workPointAc;

function loadPage() 
{
	//workPmListHInsResultMstrCommonDTO.popupWorkPointDesc
	
	// 점검기준 자동완성 (pop up)
    workPointAc = new autoC({"workPmListHInsResultMstrCommonDTO.popupWorkPointDesc":"description"});
    workPointAc.setTable("TAPMLST");
    workPointAc.setAcConditionMap({
        "comp_no" : loginUser.compNo
        , "is_use" : "Y"
        , "pm_type" : "HINS"
    })
    workPointAc.setKeyName("workPmListHInsResultMstrCommonDTO.popupWorkPointId");
    workPointAc.setAcResultMap({
        "workPmListHInsResultMstrCommonDTO.popupWorkPointId":"pmId"
      , "workPmListHInsResultMstrCommonDTO.popupPmId":"pmId"
      , "workPmListHInsResultMstrCommonDTO.popupWorkPointNo":"pmNo"
    });
    workPointAc.init();
	
//	setTitle("maGrdUsrDetailDTO.pageDesc","maGrdUsrDetailDTO.description");
	setTitle("","");
//	setReadOnly();
//	setForUpdate();
//	goInput();
	$('.stitle_box').text('<bean:message key="LABEL.selectWoDateInsPoint"/>'); // 작업일자와 점검기준을 선택하세요.
	//$('#detailTitle').html($('#detailTitle').html().replace(":",""));
}

function goSelect(pageName)
{
    //================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;

    var workDate = workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.popupWorkDate'].value;
    var workPointId = workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.popupWorkPointId'].value;
    var workPointDesc = workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.popupWorkPointDesc'].value;

    var workPointNo = workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.popupWorkPointNo'].value;
    var pmId = workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.popupPmId'].value;
    var pmNo = workPmListHInsResultMstrListForm.elements['workPmListHInsResultMstrCommonDTO.popupPmNo'].value;
    
	getIframeContent().execValidation(workDate, workPointId, workPointNo, pmId, pmNo);
	closeLayerPopup();
}

</script>

</head>
<BODY style="MARGIN: 0px; width: 450px;" marginheight="0" marginwidth="0" > 
<html:form action="/workPmListHInsResultMstrList.do">

<html:hidden property="workPmListHInsResultMstrCommonDTO.popupWorkPointId"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.popupWorkPointNo"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.popupPmId"/>
<html:hidden property="workPmListHInsResultMstrCommonDTO.popupPmNo"/>

	<div class="section_wrap" id="filterSection">
		<div class="sheader_box">
			<div class="stitle_box"></div>
			<div class="function_box list">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>	
				<div class="fb_group2">
				</div>
				<div class="b_line"></div> 
				<div class="fb_group1">
					 
				</div>
				
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="form_box">
			    <!-- 작업일자 -->
				<div class="field_long">
					<label class="check"><bean:message key="LABEL.woDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="workPmListHInsResultMstrCommonDTO.popupWorkDate" tabindex="10" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 점검기준 -->
                <div class="field_long">
					<label class="check"><bean:message key="LABEL.insBase"/></label>
					<div class="input_box">
						<html:text property="workPmListHInsResultMstrCommonDTO.popupWorkPointDesc" tabindex="50"/>
						<p class="open_spop">
						    <a><span>조회</span></a>
					    </p>
					</div>
				</div>
			</div>
		</div><!--article_box end-->
	</div>
</html:form> 
</body>
</html>