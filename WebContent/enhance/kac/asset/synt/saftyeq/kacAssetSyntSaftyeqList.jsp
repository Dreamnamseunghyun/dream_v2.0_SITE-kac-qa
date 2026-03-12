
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
<!--  -->
<title><bean:message key="PAGE.kacAssetSyntSaftyeqList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">

function loadPage() 
{
	// 시설위치 Default 세팅
	kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocId'].value = loginUser.eqLocId;
	kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
	
	// 날짜 자동완성 (1달전~오늘)
	kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterFromDate'].value = getYear() + "-01"; 
	kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterToDate'].value   = getYear() + "-" + getMonth();

	// 설비위치 자동완성
    eqLocAc = new autoC({"kacAssetSyntSaftyeqDTO.filterEqLocDesc":"full_desc"});
    eqLocAc.setTable("TAEQLOC");
    eqLocAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
    })
    eqLocAc.setAcResultMap({
        "kacAssetSyntSaftyeqDTO.filterEqLocId":"EQLOC_ID"
    });
    eqLocAc.init();
}


/*
 * 시설목록
 */
function goFunKpiEquipList()
{
	var _eqLocId = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocId'].value;
	var _eqLocDesc = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocDesc'].value;
	var _startDate = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterFromDate'].value;
	var _endDate = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterToDate'].value;
	
	var url   = contextPath + "/kacKpiEquipList.do";
	var popWidth = 1010;
	var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	
	var param = "isDecoratorName=popupPage"
				+ "&kacAssetSyntSaftyeqDTO.strutsAction="
				+ "&kacAssetSyntSaftyeqDTO.filterEqLocId="+_eqLocId
				+ "&kacAssetSyntSaftyeqDTO.filterEqLocDesc="+_eqLocDesc
				+ "&kacAssetSyntSaftyeqDTO.filterFromDate="+_startDate
				+ "&kacAssetSyntSaftyeqDTO.filterToDate="+_endDate
				+ "&ACTION_FUNCTION=goSearch"
				+ "&isLinked=Y";

	//post 전송
	openWindowWithPost(url, "", param, pos);
}
 
/*
 * 현장개요
 */
function goFunLocInfoList()
{
	var _eqLocId = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocId'].value;
	var _eqLocDesc = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocDesc'].value;
	var _startDate = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterFromDate'].value;
	var _endDate = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterToDate'].value;
	
	
	var url   = contextPath + "/kacLocInfoList.do";
	var popWidth = 1010;
	var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	
	var param = "isDecoratorName=popupPage"
				+ "&kacAssetSyntSaftyeqDTO.strutsAction="
				+ "&kacAssetSyntSaftyeqDTO.filterEqLocId="+_eqLocId
				+ "&kacAssetSyntSaftyeqDTO.filterEqLocDesc="+_eqLocDesc
				+ "&kacAssetSyntSaftyeqDTO.filterFromDate="+_startDate
				+ "&kacAssetSyntSaftyeqDTO.filterToDate="+_endDate
				+ "&ACTION_FUNCTION=goSearch"
				+ "&isLinked=Y";

	//post 전송
	openWindowWithPost(url, "", param, pos);
}

/*
 * 기술성능기록부
 */
function goFuncInfoList()
{
	var _eqLocId = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocId'].value;
	var _eqLocDesc = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocDesc'].value;
		
	var url   = contextPath + "/kacAssetSyntSaftyeqFuncInfoList.do";
	var popWidth = 1010;
	var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	
	var param = "isDecoratorName=popupPage"
				+ "&kacAssetSyntSaftyeqDTO.strutsAction="
				+ "&kacAssetSyntSaftyeqDTO.filterEqLocId="+_eqLocId
				+ "&kacAssetSyntSaftyeqDTO.filterEqLocDesc="+_eqLocDesc
				+ "&ACTION_FUNCTION=goSearch"
				+ "&isLinked=Y";

	//post 전송
	openWindowWithPost(url, "", param, pos);	
}

/*
 * 예방점검계획서
 */
function goPmiPlanList()
{
	var _eqLocId = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocId'].value;
	var _eqLocDesc = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocDesc'].value;
	var _date = dateToData(kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterFromDate'].value);
		
	var url   = contextPath + "/kacPmiPlanList.do";
	var popWidth = 1010;
	var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	
	var param = "isDecoratorName=popupPage"
				+ "&kacAssetSyntSaftyeqDTO.strutsAction="
				+ "&kacAssetSyntSaftyeqDTO.filterEqLocId="+_eqLocId
				+ "&kacAssetSyntSaftyeqDTO.filterEqLocDesc="+_eqLocDesc
				+ "&kacAssetSyntSaftyeqDTO.filterFromDate="+_date
				+ "&ACTION_FUNCTION=goSearch"
				+ "&isLinked=Y";

	//post 전송
	openWindowWithPost(url, "", param, pos);	
}

/*
 * 성능점검현황
 */
function goFuncRinsList()
{
    if(checkValidation()) return;
	
	var toArr = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterToDate'].value.split('-');
	var _compNo = loginUser.compNo;
	var _eqLocId = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocId'].value;
	var _eqLocDesc = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocDesc'].value;
	var _startDate = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterFromDate'].value;
	var _endDate = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterToDate'].value;
	var _fromMonth = dateToData(kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterFromDate'].value);
	var _fromDate = dateToData(kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterFromDate'].value)+"01";
	var _toDate = dateToData(kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterToDate'].value
			+ getLastDayOfMonth(toArr[0],toArr[1])  );
	
    openUbiReport("kacFuncRinsList"
		    		, "compNo="+_compNo
		    		+ "&eqlocId="+_eqLocId
		    		+ "&eqlocDesc="+_eqLocDesc
		    		+ "&fromMonth="+_fromMonth
		    		+ "&fromDate="+_fromDate
		    		+ "&toDate="+_toDate
		    		+ "&startDate="+_startDate
		    		+ "&endDate="+_endDate
    		     );
}


/*
 * 성능확인점검현황
 */
function goFuncPmiRinsList()
{
    if(checkValidation()) return;
	
// 	var compNo = loginUser.compNo;
// 	var eqLocId =  kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocId'].value;
// 	var eqLocDesc = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocDesc'].value;
// 	var fromDateYm = dateToData(kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterFromDate'].value);
// 	var toDateYm = dateToData(kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterToDate'].value);
// 	var fromDate = dateToData(kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterFromDate'].value)+"01";
// 	var toDate = dateToData(kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterToDate'].value)+"31";

	var toArr = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterToDate'].value.split('-');
	var compNo = loginUser.compNo;
	var eqLocId =  kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocId'].value;
	var eqLocDesc = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocDesc'].value;
	
	var fromDateYm = dateToData(kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterFromDate'].value);
	var toDateYm = dateToData(kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterToDate'].value);
	
	var fromDate = dateToData(kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterFromDate'].value)+"01";
	var toDate = dateToData(kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterToDate'].value
			+ getLastDayOfMonth(toArr[0],toArr[1])) ;
  
	openUbiReport("kacFuncPmiRinsList"
    		, "compNo="+compNo
    		+ "&eqlocId="+eqLocId
    		+ "&fromDate="+fromDate
    		+ "&toDate="+toDate
    		+ "&fromDateYm="+fromDateYm
    		+ "&toDateYm="+toDateYm
    		+ "&eqLocDesc="+eqLocDesc
	     );
}

/*
 * 예비품
 */
function goMaPtStckList()
{
	var url   = contextPath + "/maPtStckList.do";
	var popWidth = 1010;
	var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	
	var param = "isDecoratorName=popupPage"
				+ "&maPtStckCommonDTO.strutsAction="
				+ "&ACTION_FUNCTION=goSearch"
				+ "&isLinked=Y";

	//post 전송
	openWindowWithPost(url, "ASSET_STNT_POPUP", param, pos);	
}

/*
 * 측정장비
 */
function goMaEqToolMstrList()
{
	var _eqLocId = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocId'].value;
	var _eqLocDesc = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocDesc'].value;
		
	var url   = contextPath + "/maEqToolMstrList.do";
	var popWidth = 1010;
	var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	
	var param = "isDecoratorName=popupPage"
				+ "&maEqMstrCommonDTO.strutsAction="
				+ "&maEqMstrCommonDTO.filterEqLocId="+_eqLocId
				+ "&maEqMstrCommonDTO.filterEqLocDesc="+_eqLocDesc
				+ "&ACTION_FUNCTION=goSearch"
				+ "&isLinked=Y";

	//post 전송
	openWindowWithPost(url, "ASSET_STNT_POPUP", param, pos);	
}

/*
 * 부대시설현황
 */
function goMaEqUtilityMstrList()
{
	var _eqLocId = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocId'].value;
	var _eqLocDesc = kacAssetSyntSaftyeqForm.elements['kacAssetSyntSaftyeqDTO.filterEqLocDesc'].value;
		
	var url   = contextPath + "/maEqUtilityMstrList.do";
	var popWidth = 1010;
	var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	
	var param = "isDecoratorName=popupPage"
				+ "&maEqMstrCommonDTO.strutsAction="
				+ "&maEqMstrCommonDTO.filterEqLocId="+_eqLocId
				+ "&maEqMstrCommonDTO.filterEqLocDesc="+_eqLocDesc
				+ "&ACTION_FUNCTION=goSearch"
				+ "&isLinked=Y";

	//post 전송
	openWindowWithPost(url, "ASSET_STNT_POPUP", param, pos);	
}
 
 
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacAssetSyntSaftyeqList">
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
				<!-- 조회조건 -->
                <div class="field">
                    <label>조회조건</label>
                    <div class="calendar_wrap">
                        <div class="input_box input_carendar">
                            <html:text property="kacAssetSyntSaftyeqDTO.filterFromDate" tabindex="10" />
                            <p class="open_mon_calendar"><span>날짜</span></p>
                        </div>
                        <div class="input_box input_carendar">
                            <html:text property="kacAssetSyntSaftyeqDTO.filterToDate" tabindex="20" />
                            <p class="open_mon_calendar"><span>날짜</span></p>
                        </div>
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
                </div>
            </div><!--article_box end-->
    </div> <!--  end section_wrap -->
     <div class="section_wrap">
        <div class="sheader_box">
            <div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.List"/></div>
			</div>
			<div class="function_box list">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>	
				<div class="fb_group2">
				</div>
			</div>
        </div><!--sheader_box end-->
        <div class="article_box" id="listBox">
            <div class="safemenu_area">
            	<ul>
            		<li><a href="javascript:goFunKpiEquipList()">시설목록</a></li>
            		<li><a href="javascript:goFunLocInfoList()">현장개요</a></li>
            		<li><a href="javascript:goMaPtStckList()">예비품</a></li>
            		<li><a href="javascript:goMaEqToolMstrList()">측정장비</a></li>
            		<li><a href="javascript:goMaEqUtilityMstrList()">부대시설</a></li>
            		<li><a href="javascript:goFuncRinsList()">성능점검현황</a></li>
            		<li><a href="javascript:goFuncPmiRinsList()">성능확인점검현황</a></li>
            		<li><a href="javascript:goFuncInfoList()">기술성능기록부</a></li>
            		<li><a href="javascript:goPmiPlanList()">예방점검계획서</a></li>
            	</ul>
            </div>
        </div>
     </div> <!--  End of section_wrap -->

</html:form> 
</body>
</html>