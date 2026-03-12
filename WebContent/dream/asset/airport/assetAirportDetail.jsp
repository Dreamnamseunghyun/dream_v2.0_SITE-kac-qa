<%--===========================================================================
공항현황 - 상세
author  kim21017
version $Id: assetAirportDetail.jsp,v 1.5 2014/07/02 04:13:54 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="dream.asset.airport.action.AssetAirportDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.Map"%>
<%
	List list = (List)request.getAttribute("slideFileList");
%>
<html:html>
<head>
<!--공항현황 -->
<title><bean:message key='MENU.ASSETAIRPORT' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
var slideImage = new Array();
var airPortDesc;

<%
if(list != null)
	for(int i= 0; list.size() > i ; i++)
	{
	    Map map = (Map)list.get(i);
%>
	slideImage.push('<%=(String)map.get("FILE_NAME")%>');
<% 
	}
%>	
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else goUpdate();
	
	setTitle("assetAirportDetailDTO.airportId","assetAirportDetailDTO.airportCodeDesc");
	//For Save
	setForUpdate();
	
	setSlideImage();
	
	
	 //공항명
    acSysDesc("assetAirportDetailDTO.airportCodeDesc","assetAirportDetailDTO.airportCode","AIRPORT_CODE",true);
	 
/* 	 airPortDesc = new autoC({"assetAirportDetailDTO.description":"description"});
    airPortDesc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    airPortDesc.setTable("TAPLANT");
    airPortDesc.setAcResultMap({
        "assetAirportDetailDTO.airportCode":"plant"
   });
    airPortDesc.init(); */
}

function afterAutoCmpt(code)
{
	
	if('assetAirportDetailDTO.airportCodeDesc'==code)
	{
		
        var ifm = getParentIframe("assetAirportSafetyList");
        ifm.assetAirportSafetyListForm.elements['assetAirportCommonDTO.airportCode'].value=assetAirportDetailForm.elements['assetAirportDetailDTO.airportCode'].value;
        if(typeof ifm.goSearch == "function"){
        	ifm.goSearch();
        }
        var ifm = getParentIframe("assetAirportSerList");
        ifm.assetAirportSerListForm.elements['assetAirportCommonDTO.airportCode'].value=assetAirportDetailForm.elements['assetAirportDetailDTO.airportCode'].value;
        if(typeof ifm.goSearch == "function"){
            ifm.goSearch();
        }
        var ifm = getParentIframe("assetAirportRwyList");
        ifm.assetAirportRwyListForm.elements['assetAirportCommonDTO.airportCode'].value=assetAirportDetailForm.elements['assetAirportDetailDTO.airportCode'].value;
        if(typeof ifm.goSearch == "function"){
            ifm.goSearch();
        }
	}
}

function loadSlideImages()
{
	var url = contextPath + "/assetAirportDetail.do";

    var oldSAction = assetAirportDetailForm.elements['strutsAction'].value;
    assetAirportDetailForm.elements['strutsAction'].value = '<%=AssetAirportDetailAction.ASSET_AIRPORT_DETAIL_PHOTO%>'

    $.post(url,FormQueryString(assetAirportDetailForm), function(_data){

    	var jsonObj = JSON.parse(_data);  
		slideImage = new Array()
    	for(var i = 0; jsonObj.length >i ; i++)
    	{
    		slideImage.push(jsonObj[i].FILE_NAME);
    	}
		
		setSlideImage();
    });
    
    assetAirportDetailForm.elements['strutsAction'].value = oldSAction;
}
/**
 * Attach Images
 */
function goPhoto()
{
	var url =  contextPath + "/maDocImgPopList.do";
    
    var param = "strutsAction=" + '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' +
                "&" + "maDocImgCommonDTO.objectId=" + assetAirportDetailForm.elements['assetAirportCommonDTO.airportId'].value +
                "&" + "maDocImgCommonDTO.objectType=ARP"+
                "&" + "maDocImgCommonDTO.description="+ assetAirportDetailForm.elements['assetAirportDetailDTO.airportCodeDesc'].value +
                "&" + "isDecoratorName=popupPage";
    
    openLayerPopup("maDocImgList", param);	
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
		
    listItems.not(':first').hide();
    
   // var go = setInterval(changeList, change_img_time);
	 
	$('.img_prev').on("click",function(e){
	//	clearInterval(go)

		changeList(-1);
	});
	
	$('.img_next').on("click",function(e){
	//	clearInterval(go)

		changeList(1);
	});
}


function goOpen(pageId)
{
    goTabPage(pageId);
}
    
function goTabPage(pageId)
{
    var form = document.assetAirportDetailForm;
   goCommonTabPage(form, '' , pageId);
    
}

function goUpdate(){
}

function goInput()
{
	sequenceNextVal('SQAAIRPORT_ID');
}
function setSequenceVal(sequenceVal)
{
	assetAirportDetailForm.elements['assetAirportDetailDTO.airportId'].value = sequenceVal;
	assetAirportDetailForm.elements['assetAirportCommonDTO.airportId'].value = sequenceVal;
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
	//================================

	if(ckCreate(currentPageId)) assetAirportDetailForm.strutsAction.value = "<%=AssetAirportDetailAction.ASSET_AIRPORT_DETAIL_INPUT%>";
	else assetAirportDetailForm.strutsAction.value = "<%=AssetAirportDetailAction.ASSET_AIRPORT_DETAIL_UPDATE%>";
	
	var actionUrl = contextPath + "/assetAirportDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(assetAirportDetailForm), 'afterSave');
}

/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    assetAirportDetailForm.elements['assetAirportDetailDTO.airportId'].value = assetAirportDetailForm.elements['assetAirportCommonDTO.airportId'].value;
    
    if (parent.findGridRow)	parent.findGridRow(assetAirportDetailForm.elements['assetAirportDetailDTO.airportId'].value);
    getTopPage().afterSaveAll(currentPageId);
}
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/assetAirportDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="assetAirportCommonDTO.airportId" />
	<html:hidden property="assetAirportCommonDTO.airportCode" />
	<html:hidden property="assetAirportDetailDTO.airportId" />
	<html:hidden property="assetAirportDetailDTO.airportCode" />
	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.description" />
	<div class="article_box" id="detailBox">
		<div class="form_box">
			<!-- 사진 -->
			<div class="field_img">
				<label><bean:message key="LABEL.photo"/></label>
				<div class="img_box" name="assetAirportDetailDTO.imgslide">
					<div class="function_box manual"><div class="fb_group1"><a class="b_photo"></a></div> </div>
					<div class="img_prev">
						<a></a>
					</div>
					<div class="img_next">
						<a></a>
					</div>
				</div>
			</div>
		    <!-- 공항명 -->
		    <div class="field">
				<label class="check"><bean:message key="LABEL.airportDesc"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.airportCodeDesc" tabindex="10"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 공항위치 -->
		    <div class="field">
				<label><bean:message key="LABEL.airportLoc"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.airportLoc" tabindex="20"/>
				</div>
			</div>
			<!-- 공항코드(ICAO 식별) -->
			<div class="field">
				<label><bean:message key="LABEL.airPortCode"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.icao" tabindex="30"/>
				</div>
			</div>
			<!-- ARP 위도 -->
			<div class="field">
				<label><bean:message key="LABEL.arpLati"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.arpLati" tabindex="40"/>
				</div>
			</div>
			<!-- ARP 경도 -->
			<div class="field">
				<label><bean:message key="LABEL.arpLong"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.arpLong" tabindex="50"/>
				</div>
			</div>
			<!-- ARP 거리 -->
			<div class="field">
				<label><bean:message key="LABEL.arpDist"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.arpDist" tabindex="60"/>
				</div>
			</div>
			<!-- 공항해발고도 -->
			<div class="field">
				<label><bean:message key="LABEL.elevation"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.elevation" tabindex="70"/>
				</div>
			</div>
			<!-- 지자기편차 -->
			<div class="field">
				<label><bean:message key="LABEL.magvar"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.magvar" tabindex="80"/>
				</div>
			</div>
			<!-- Annual Change -->
			<div class="field">
				<label><bean:message key="LABEL.annualChange"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.annualChange" tabindex="90"/>
				</div>
			</div>
			<!-- 활주로번호 -->
			<div class="field">
				<label><bean:message key="LABEL.runwayNo"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.runwayNo" tabindex="100" />
				</div>
			</div>
			<!-- Runway True Bearing -->
			<div class="field">
				<label><bean:message key="LABEL.runwayTb"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.runwayTb" tabindex="110"/>
				</div>
			</div>
			<!-- TH ELEV -->
			<div class="field">
				<label><bean:message key="LABEL.thElev"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.thElev" tabindex="120"/>
				</div>
			</div>
			<!-- TCH -->
			<div class="field">
				<label><bean:message key="LABEL.tch"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.tch" tabindex="130"/>
				</div>
			</div>
			<!-- 활주로길이 -->
			<div class="field">
				<label><bean:message key="LABEL.runwayLen"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.runwayLen" tabindex="140"/>
				</div>
			</div>
			<!-- THR Coordinates -->
			<div class="field">
				<label><bean:message key="LABEL.thrRwyThr"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.thrRwyThr" tabindex="150"/>
				</div>
			</div>
			<!-- THR elevation -->
			<div class="field">
				<label><bean:message key="LABEL.thrElevation"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.thrElevation" tabindex="160"/>
				</div>
			</div>
			<!-- Highest Elevation of TDZ -->
			<div class="field">
				<label><bean:message key="LABEL.tdzElevation"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.tdzElevation" tabindex="170"/>
				</div>
			</div>
			<!-- 용도 -->
			<div class="field">
				<label><bean:message key="LABEL.usaging"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.usage" tabindex="180"/>
				</div>
			</div>
			<!-- 종류/범주 -->
			<div class="field">
				<label><bean:message key="LABEL.categType"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.category" tabindex="190"/>
				</div>
			</div>
			<!-- 착륙시설 -->
			<div class="field">
				<label><bean:message key="LABEL.landFaci"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.landingFacility" tabindex="200"/>
				</div>
			</div>
			<!-- 주파수 -->
			<div class="field">
				<label><bean:message key="LABEL.frequence"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.frequence" tabindex="210"/>
				</div>
			</div>
			<!-- 채널 -->
			<div class="field">
				<label><bean:message key="LABEL.channel"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.channel" tabindex="220"/>
				</div>
			</div>
			<!-- 식별ID -->
			<div class="field">
				<label><bean:message key="LABEL.identity"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.identity" tabindex="230"/>
				</div>
			</div>
			<!-- 운용개시일 -->
			<div class="field">
				<label><bean:message key="LABEL.runDate"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.runDate" tabindex="240"/>
				</div>
			</div>
			<!-- 최저착륙운고 -->
			<div class="field">
				<label><bean:message key="LABEL.lowLandFt"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.lowLandFt" tabindex="250"/>
				</div>
			</div>
			<!-- 최저착륙시정 -->
			<div class="field">
				<label><bean:message key="LABEL.lowLandM"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.lowLandM" tabindex="260"/>
				</div>
			</div>
			<!-- 최저이륙운고 -->
			<div class="field">
				<label><bean:message key="LABEL.lowTakeoffFt"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.lowTakeoffFt" tabindex="270"/>
				</div>
			</div>
			<!-- 최저이륙시정 -->
			<div class="field">
				<label><bean:message key="LABEL.lowTakeoffM"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.lowTakeoffM" tabindex="280"/>
				</div>
			</div>
			<!-- 착륙항공기 등급 -->
			<div class="field">
				<label><bean:message key="LABEL.landedAircraftGd"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.landedAircraftGd" tabindex="290"/>
				</div>
			</div>
			<!-- ILS/PAR/VGSI -->
			<div class="field">
				<label><bean:message key="LABEL.coincidence"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.coincidence" tabindex="300"/>
				</div>
			</div>
			<!-- Restricted -->
			<div class="field">
				<label><bean:message key="LABEL.restricted"/></label>
				<div class="input_box">
					<html:text property="assetAirportDetailDTO.restricted" tabindex="310"/>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="assetAirportDetailDTO.remark" styleClass="ta50" tabindex="320" />
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>
