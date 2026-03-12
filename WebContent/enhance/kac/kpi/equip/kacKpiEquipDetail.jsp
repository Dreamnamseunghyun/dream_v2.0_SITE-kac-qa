<%--===========================================================================

author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.kpi.equip.action.KacKpiEquipAction" %>
<%@ page import="dream.asset.list.action.MaEqMstrDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="java.util.List"%>
<%
	
	List list = (List)request.getAttribute("slideFileList");
%>

<html>
<head>
<!--  -->
<title>시설목록</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">

function loadPage() 
{
	kacKpiEquipForm.elements['maEqMstrCommonDTO.equipId'].value = kacKpiEquipForm.elements['kacKpiEquipDTO.equipId'].value;
	
	loadSlideImages();
}

/*
 * 성능점검일지
 */
function goKacTechPmiList() {
	var _equipId = kacKpiEquipForm.elements['kacKpiEquipDTO.equipId'].value;
	var _date = kacKpiEquipForm.elements['kacKpiEquipDTO.fromDate'].value.substr(0,7);
	var _fromDate = kacKpiEquipForm.elements['kacKpiEquipDTO.fromDate'].value;
	var _toDate = kacKpiEquipForm.elements['kacKpiEquipDTO.toDate'].value;
	var _equipDesc = kacKpiEquipForm.elements['kacKpiEquipDTO.equipDesc'].value;
	var _locDesc=kacKpiEquipForm.elements['kacKpiEquipDTO.eqLocDesc'].value;
	
	var url   = contextPath + "/kacTechPmiList.do";
	var popWidth = 1010;
	var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
	
	var param = "isDecoratorName=popupPage"
				+ "&kacTechPmiDTO.strutsAction="
				+ "&kacTechPmiDTO.filterEquipId="+_equipId
				+ "&kacTechPmiDTO.filterEquipDesc="+_equipDesc
				+ "&kacTechPmiDTO.filterYyyymm="+_date
				+ "&kacTechPmiDTO.fromDate="+_fromDate
				+ "&kacTechPmiDTO.toDate="+_toDate
				+ "&kacTechPmiDTO.locDesc="+_locDesc
				+ "&ACTION_FUNCTION=goSearch"
				+ "&isLinked=Y";

	//post 전송
	openWindowWithPost(url, "", param, pos);	
}

/*
 * 성능확인점검 최근 3개년 점검결과추이
 */
function goKacPmiTrendList() {
	var _equipId = kacKpiEquipForm.elements['kacKpiEquipDTO.equipId'].value;
	var _fromDate = kacKpiEquipForm.elements['kacKpiEquipDTO.fromDate'].value;
	var _toDate = kacKpiEquipForm.elements['kacKpiEquipDTO.toDate'].value;
	var _equipDesc = kacKpiEquipForm.elements['kacKpiEquipDTO.equipDesc'].value;
	
	var url   = contextPath + "/kacPmiTrendList.do";
	var popWidth = 1280;
	var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
    
    var filterYear = kacKpiEquipForm.elements['kacKpiEquipDTO.fromDate'].value.substring(0,4);
    var filterMonth = kacKpiEquipForm.elements['kacKpiEquipDTO.fromDate'].value.substring(5,7);
    var filterDay = kacKpiEquipForm.elements['kacKpiEquipDTO.fromDate'].value.substring(8,10);
    
    var param = "isDecoratorName=popupPage"
				+ "&kacPmiTrendDTO.strutsAction="
				+ "&kacPmiTrendDTO.filterEquipId="+_equipId
				+ "&kacPmiTrendDTO.filterEquipDesc="+_equipDesc
				+ "&kacPmiTrendDTO.filterFromDate="+((filterYear-3)+'-'+filterMonth+'-'+filterDay)
				+ "&kacPmiTrendDTO.filterToDate="+kacKpiEquipForm.elements['kacKpiEquipDTO.fromDate'].value
				+ "&ACTION_FUNCTION=goSearch"
				+ "&isLinked=Y";

	//post 전송
	openWindowWithPost(url, "", param, pos);
}

/*
 * 예방점검계획서(년간)
 */
function goPmiYearList()
{
	var planYear=kacKpiEquipForm.elements['kacKpiEquipDTO.fromDate'].value.substring(0,4);
	var eqlocId=kacKpiEquipForm.elements['kacKpiEquipDTO.eqLocId'].value;
	var locDesc=kacKpiEquipForm.elements['kacKpiEquipDTO.eqLocDesc'].value;
	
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
	var dayArray=kacKpiEquipForm.elements['kacKpiEquipDTO.fromDate'].value.split('-');
	var year	= dayArray[0];
	var month 	= dayArray[1];
	
	var deptId, pmNo, equipId, eqCtgId, isLawEq, mainMngId, subMngId 		= "";
	var eqCtgType, wkctrId, woType, pmType, workKind, periodType, cycle 	= "";
	var eqLocId 	= kacKpiEquipForm.elements['kacKpiEquipDTO.eqLocId'].value;
	var locDesc 	= kacKpiEquipForm.elements['kacKpiEquipDTO.eqLocDesc'].value;
    
    openUbiReport("planMonthFins", "MONTH="+month+"&YEAR="+year+"&locDesc="+locDesc+"&compNo="+loginUser.compNo+"&deptId="+deptId+"&pmNo="+pmNo+"&equipId="+equipId+"&eqLocId="+eqLocId+"&eqCtgId="+eqCtgId+"&isLawEq="+isLawEq+"&mainMngId="+mainMngId+"&subMngId="+subMngId+"&eqCtgType="+eqCtgType+"&wkctrId="+wkctrId+"&woType="+woType+"&pmType="+pmType+"&workKind="+workKind+"&periodType="+periodType+"&cycle="+cycle);
}

/*
 * 시설개요
 */
function goKacEquipInfo()
{
	kacKpiEquipForm.elements['maEqMstrCommonDTO.equipId'].value = kacKpiEquipForm.elements['kacKpiEquipDTO.equipId'].value;
	
	loadSlideImages();
	
	var _equipId = kacKpiEquipForm.elements['kacKpiEquipDTO.equipId'].value;
	var _fromDate = dateToData(kacKpiEquipForm.elements['kacKpiEquipDTO.fromDate'].value);
	var _toDate = dateToData(kacKpiEquipForm.elements['kacKpiEquipDTO.toDate'].value);
	
	openUbiReport("kacEquipInfo"
		    		, "compNo="+loginUser.compNo
		    		+ "&fromDate="+_fromDate
		    		+ "&toDate="+_toDate
		    		+ "&equipId="+_equipId
	    	     );
}

function loadSlideImages()
{
	var url = contextPath + "/maEqMstrDetail.do";

    var oldSAction = kacKpiEquipForm.elements['strutsAction'].value;
    kacKpiEquipForm.elements['strutsAction'].value = '<%=MaEqMstrDetailAction.EQ_MSTR_DETAIL_PHOTO%>'

    $.post(url,FormQueryString(kacKpiEquipForm), function(_data){

    	var jsonObj = JSON.parse(_data);  
		slideImage = new Array()
    	for(var i = 0; jsonObj.length >i ; i++)
    	{
    		slideImage.push(jsonObj[i].FILE_NAME);
    	}
		
		setSlideImage();
    });
    
    kacKpiEquipForm.elements['strutsAction'].value = oldSAction;
}

function setSlideImage()
{
	 var change_img_time 	= 5000;	
	 var transition_speed	= 500;
	 
	 $('.img_box').children('img').remove();
	 
	for(var i=0; slideImage.length > i ; i++)
	{
		var onError = "document.forms[0].photo"+i+".src='"+contextPath+"/common/images/ma/no_image.png'";
		$('.img_box').append("<img src='"+contextPath+"/dream/imgSlide/"+slideImage[i]+"' name='photo"+i+"' onerror="+onError+">");
	}
	
	var slideShow = $('.img_box'),
	    listItems = slideShow.children('img'),
	    listLen	  = listItems.length,
        i 		  = 0,
		changeList = function (e) {
			if(typeof e =="undefined") e = 1;
			$('.img_prev,.img_next').hide();
			listItems.eq(i).fadeOut(transition_speed, function () {
				i = i + e;
				if(i < 0) i = listLen - 1;
				if (i == listLen) {
					i = 0;
				}
				$('.img_prev,.img_next').hide();
				listItems.eq(i).fadeIn(transition_speed, function(){
					$('.img_prev,.img_next').show();
				});
			});

        };
}
/*
 * 성능확인점검표(Report)
 */
function goKacPmiTotalList()
{
	var _equipId = kacKpiEquipForm.elements['kacKpiEquipDTO.equipId'].value;
	var _fromDate = dateToData(kacKpiEquipForm.elements['kacKpiEquipDTO.fromDate'].value);
	var _toDate = dateToData(kacKpiEquipForm.elements['kacKpiEquipDTO.toDate'].value);

	openUbiReport("kacPmiFuncTotalList"
		    		, "compNo="+loginUser.compNo
		    		+ "&fromDate="+_fromDate
		    		+ "&toDate="+_toDate
		    		+ "&equipId="+_equipId
	    	     );
}


/*
 * 시설 성능점검일지 총괄(Report)
 */
function goKacPmiRinsTotalList()
{
	var _equipId = kacKpiEquipForm.elements['kacKpiEquipDTO.equipId'].value;
	var _fromMonth = dateToData(kacKpiEquipForm.elements['kacKpiEquipDTO.fromDate'].value).substr(0,6);
	var _toMonth = dateToData(kacKpiEquipForm.elements['kacKpiEquipDTO.toDate'].value).substring(0,6);
	
	openUbiReport("kacPmiRinsTotalList"
		    		, "compNo="+loginUser.compNo
		    		+ "&fromMonth="+_fromMonth
		    		+ "&toMonth="+_toMonth
		    		+ "&equipId="+_equipId
	    	     );
}
/*
 * 시설 성능확인점검일지 총괄(Report) 
 */
function gokacPmiFuncinsTotalList()
{
	var _equipId = kacKpiEquipForm.elements['kacKpiEquipDTO.equipId'].value;
	var _fromMonth = dateToData(kacKpiEquipForm.elements['kacKpiEquipDTO.fromDate'].value).substring(0,6);
	var _toMonth = dateToData(kacKpiEquipForm.elements['kacKpiEquipDTO.toDate'].value).substring(0,6);

	openUbiReport("kacPmiFuncinsTotalList"
		    		, "compNo="+loginUser.compNo
		    		+ "&fromMonth="+_fromMonth
		    		+ "&toMonth="+_toMonth
		    		+ "&equipId="+_equipId
	    	     );
	
}

function goKacEqMachMstrList()
{
	var _equipId = kacKpiEquipForm.elements['kacKpiEquipDTO.equipId'].value;
	var _equipDesc = kacKpiEquipForm.elements['kacKpiEquipDTO.equipDesc'].value;
	var _eqlocId = kacKpiEquipForm.elements['kacKpiEquipDTO.eqLocId'].value;
	var _eqlocDesc = kacKpiEquipForm.elements['kacKpiEquipDTO.eqLocDesc'].value;
	
	var url   = contextPath + "/maEqMachMstrList.do";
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
				+ "&maEqMstrCommonDTO.filterEquipId="+_equipId
				+ "&maEqMstrCommonDTO.filterEquipDesc="+_equipDesc
				+ "&maEqMstrCommonDTO.filterEqLocId="+_eqlocId
				+ "&maEqMstrCommonDTO.filterEqLocDesc="+_eqlocDesc
				+ "&ACTION_FUNCTION=goSearch"
				+ "&isLinked=Y";

	//post 전송
	openWindowWithPost(url, "", param, pos);	
}

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacKpiEquipDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="maEqMstrCommonDTO.equipId"/>
<html:hidden property="kacKpiEquipDTO.equipId"/>
<html:hidden property="kacKpiEquipDTO.eqLocId"/>
<html:hidden property="kacKpiEquipDTO.eqLocDesc"/>
<html:hidden property="kacKpiEquipDTO.filterEqLocId"/>
<html:hidden property="kacKpiEquipDTO.filterEqLocDesc"/>
<html:hidden property="kacKpiEquipDTO.fromDate"/>
<html:hidden property="kacKpiEquipDTO.toDate"/>
		<div class="article_box" id="detailBox">
			<div class="form_box">
					<div class="field">
						<label>시설명</label>
						<div class="input_read">
							<html:text property="kacKpiEquipDTO.equipDesc" tabindex="10"/>
						</div>
					</div>
					<div class="field">
						<label>제작사</label>
						<div class="input_read">
							<html:text property="kacKpiEquipDTO.makerDesc" tabindex="10"/>
						</div>
					</div>
					<div class="field">
						<label>모델명</label>
						<div class="input_read">
							<html:text property="kacKpiEquipDTO.modelDesc" tabindex="10"/>
						</div>
					</div>
					<div class="field">
						<label>설치일자</label>
						<div class="input_read">
							<html:text property="kacKpiEquipDTO.setupDateDesc" tabindex="10"/>
						</div>
					</div>
					<div class="field" style="height:auto;">
						<label>운용율</label>
						<div class="input_read">
							<html:text property="kacKpiEquipDTO.workRunRateDesc" tabindex="10"/>%
						</div>
						<div class="input_txbox" >
							<span>장애 : </span><html:text property="kacKpiEquipDTO.workRunRateDis" style="border:none" tabindex="10"/><br>
							<span>점검 : </span><html:text property="kacKpiEquipDTO.workRunRatePmi" style="border:none" tabindex="10"/><br>
							<span>공사 : </span><html:text property="kacKpiEquipDTO.workRunRateWor" style="border:none" tabindex="10"/><br>
							<span>기타 : </span><html:text property="kacKpiEquipDTO.workRunRateEtc" style="border:none" tabindex="10"/><br>
						</div>
					</div>
					<div class="field" style="height:auto; margin-bottom:50px;">
						<label>예방점검 이행율</label>
						<div class="input_read">
							<html:text property="kacKpiEquipDTO.pmInspectRateDesc" tabindex="10"/>%
						</div>
						<div class="input_txbox" >
							<b>성  능&nbsp; 점  검</b> : &nbsp;<span>계획 </span><html:text property="kacKpiEquipDTO.perInspectPlan" style="border:none" tabindex="10"/><br>
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<span>완료 </span><html:text property="kacKpiEquipDTO.perInspectEnd" style="border:none" tabindex="10"/><br>
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<span>이상 </span><html:text property="kacKpiEquipDTO.perInspectNg" style="border:none" tabindex="10"/><br>
							<b>성능확인점검</b> : <span>계획 </span><html:text property="kacKpiEquipDTO.perCheckPlan" style="border:none" tabindex="10"/><br>
							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<span> 완료 </span><html:text property="kacKpiEquipDTO.perCheckEnd" style="border:none" tabindex="10"/><br> 
							(합격 - <html:text property="kacKpiEquipDTO.perCheckPass" style="border:none; width:20px;" tabindex="10"/>/ 불합격 - <html:text property="kacKpiEquipDTO.perCheckFail" style="border:none; width:20px;" tabindex="10"/>)
						</div>
					</div>
					<div class="equipmenu_area">
		            	<ul>
		            		<li><a href="javascript:goKacEquipInfo()">시설개요(Report)</a></li>
		            		<div style="display:none;" class="img_box" name="kacKpiEquipDTO.imgslide"></div>
		            		<li><a href="javascript:goKacEqMachMstrList()">항행안전시설 현황</a></li>
		            		<li><a href="javascript:goKacPmiRinsTotalList()">시설 성능점검일지 총괄(Report)</a></li>
		            		<li><a href="javascript:gokacPmiFuncinsTotalList()">시설 성능확인점검일지 총괄(Report)</a></li>
		            		<li><a href="javascript:goKacTechPmiList()">성능점검일지</a></li>
		            		<li><a href="javascript:goKacPmiTrendList()">성능확인점검 최근 3개년 점검결과추이</a></li>
		            		<li><a href="javascript:goKacPmiTotalList()">성능확인점검표(Report)</a></li>
		            		<li><a href="javascript:goPmiYearList()">예방점검계획서(년간)</a></li>
		            		<li><a href="javascript:goPmiMonthList()">예방점검계획서(월간)</a></li>
		            	</ul>
		            </div>
				</div> <!-- End of Form_box -->
			</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>