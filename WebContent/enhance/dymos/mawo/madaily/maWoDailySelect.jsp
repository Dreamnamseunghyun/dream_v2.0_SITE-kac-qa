<%--===========================================================================
author  jung7126
version $Id: maWoDailySelect.jsp,v 1.0 2015/12/04 07:26:18 jung7126 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!--일일작업일지 생성 -->
<title><bean:message key="LABEL.maWoDailySelect"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	setTitle("maGrdUsrDetailDTO.pageDesc","maGrdUsrDetailDTO.description");
//	setReadOnly();
//	setForUpdate();
//	goInput();
	$('.stitle_box').text('<bean:message key="LABEL.selectDateDept"/>'); //날짜와 부서을 선택하세요.
	//$('#detailTitle').html($('#detailTitle').html().replace(":",""));
}

function goSelect(pageName)
{
    //================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;

    var deptId = maWoDailyListForm.elements['maWoDailyCommonDTO.popupDeptId'].value;
    var workDate = maWoDailyListForm.elements['maWoDailyCommonDTO.popupWorkDate'].value;
    
	getIframeContent().execValidation(deptId, workDate);
	closeLayerPopup();
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 450px;" marginheight="0" marginwidth="0" > 
<html:form action="/maWoDailyList.do">
<html:hidden property="maWoDailyCommonDTO.popupDeptId"/>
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
				<div class="field_long">
					<label class="check"><bean:message key="LABEL.woDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="maWoDailyCommonDTO.popupWorkDate" tabindex="10" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
             	 <div class="field_long">
					<label class="check"><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="maWoDailyCommonDTO.popupDeptDesc" tabindex="40"
							onkeydown="validationKeyDown('maWoDailyCommonDTO.popupDeptDesc', 'maWoDailyCommonDTO.popupDeptId');"/>
						<p class="open_spop"><a href="javascript:lovDept('maWoDailyCommonDTO.popupDeptId', '', 'maWoDailyCommonDTO.popupDeptDesc');"><span>조회</span></a></p>
					</div>
				</div>
			</div>
		</div><!--article_box end-->
	</div>
</html:form> 
</body>
</html>