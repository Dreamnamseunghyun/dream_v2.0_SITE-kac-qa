<%--===========================================================================
설비마스터 - 상세
author  kim21017
version $Id: maEqMstrDetail.jsp,v 1.0 2015/12/04 04:13:54 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="common.bean.User"%>
<%@ page import="dream.asset.list.action.MaEqMstrDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@page import="java.util.Hashtable"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>
<%
	
	List list = (List)request.getAttribute("slideFileList");
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html:html>
<head>
<!-- 설비 -->
<title><bean:message key='LABEL.equipment' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<style type="text/css">

.sub_group_title label { font-size:  15px;
						 border:  1px solid #ffd6bd;
					     border-radius:  15px;
					     text-align:  center;
						 padding: 4px; }

</style>
<script language="javascript">
var saveStrutsAction;
var slideImage = new Array();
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
/** 자동완성 변수  */
var mainMngAc;
var subMngAc;
var eqLocDescAc;
var eqCtgTypeAc;
var deptAc;

function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else 
	{
		goUpdate();
		//goTabPage("maEqMstrSpecList");
	}
	
	setTitle("maEqMstrDetailDTO.itemNo","maEqMstrDetailDTO.equipDesc");
	
	setForUpdate();
	
	setSlideImage();
	
	mainMngAc = new autoC({"maEqMstrDetailDTO.mainMngName":"emp_name"});
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"is_join":"Y"
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setKeyName("maEqMstrDetailDTO.mainMngId");
    mainMngAc.setAcResultMap({
        "maEqMstrDetailDTO.mainMngId":"emp_id"
    });
    mainMngAc.init();
    
    subMngAc = new autoC({"maEqMstrDetailDTO.subMngName":"emp_name"});
    subMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"is_join":"Y"
  	   });
    subMngAc.setTable("TAEMP");
    subMngAc.setKeyName("maEqMstrDetailDTO.subMngId");
    subMngAc.setAcResultMap({
        "maEqMstrDetailDTO.subMngId":"emp_id"
    });
    subMngAc.init();

    eqLocDescAc = new autoC({"maEqMstrDetailDTO.eqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setKeyName("maEqMstrDetailDTO.eqLocId");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setAcResultMap({
        "maEqMstrDetailDTO.eqLocId":"eqloc_id",
        "maEqMstrDetailDTO.eqLocType":"isLowestLvl"
    });
    eqLocDescAc.init();
    
    eqCtgTypeAc = new autoC({"maEqMstrDetailDTO.eqCtgDesc":"full_desc"});
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setKeyName("maEqMstrDetailDTO.eqCtgId");
    eqCtgTypeAc.setAcResultMap({
        "maEqMstrDetailDTO.eqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();
    
    acSysDesc("maEqMstrDetailDTO.eqStatusDesc","maEqMstrDetailDTO.eqStatusId","EQ_STATUS", true);
    
    deptAc = new autoC({"maEqMstrDetailDTO.deptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setKeyName("maEqMstrDetailDTO.deptId");
    deptAc.setAcResultMap({
        "maEqMstrDetailDTO.deptId":"dept_id"
    });
    deptAc.init();

//     acSysDesc("maEqMstrDetailDTO.isLawEq","maEqMstrDetailDTO.isLawEq","IS_USE", true);
    acSysDesc("maEqMstrDetailDTO.airSafetyDesc","maEqMstrDetailDTO.airSafety","AIR_SAFETY", true);
    acSysDesc("maEqMstrDetailDTO.eqGradeDesc","maEqMstrDetailDTO.eqGradeId","EQ_GRADE", true);
    acSysDesc("maEqMstrDetailDTO.emgGradeDesc","maEqMstrDetailDTO.emgGrade","EMG_GRADE", true);
    
    acSysDesc("maEqNaviMstrDetailDTO.isRadiost","maEqNaviMstrDetailDTO.isRadiost","IS_USE", true);
    acSysDesc("maEqNaviMstrDetailDTO.isFins","maEqNaviMstrDetailDTO.isFins","IS_USE", true);
    acSysDesc("maEqNaviMstrDetailDTO.isFunc","maEqNaviMstrDetailDTO.isFunc","IS_USE", true);
    
    acSysDesc("maEqNaviMstrDetailDTO.funcDowDesc","maEqNaviMstrDetailDTO.funcDow","DOW", true);
    
 	// 주기타입
    acSysDesc("maEqNaviMstrDetailDTO.periodTypeDesc","maEqNaviMstrDetailDTO.periodType","PERIOD_TYPE", true);
    acSysDesc("maEqNaviMstrDetailDTO.funcPeriodTypeDesc","maEqNaviMstrDetailDTO.funcPeriodType","PERIOD_TYPE", true);
    acSysDesc("maEqNaviMstrDetailDTO.radiostperiodTypeDesc","maEqNaviMstrDetailDTO.radiostperiodType","PERIOD_TYPE", true);
 	
	acSysDesc("maEqMstrDetailDTO.eqFamilyDesc","maEqMstrDetailDTO.eqFamily","EQ_FAMILY");
    
    checkEqType();
 	// 제/개정 화면제어
// 	revDisplayCtrl(M$('maEqMstrDetailDTO.revisionStatusId').value, M$('maEqMstrDetailDTO.isLastVersion').value);
}

function afterDisable()
{
	$('.b_save').show();
	$('.b_eqpdf').show();
	$('.b_history').show();
	$('.b_colsetting').show();
	$('.b_revisionhistory').show();

	if(maEqMstrDetailForm.elements['maEqMstrDetailDTO.isLastVersion'].value == "Y")
	{
		$('.b_revision').show();	
	}
}

function afterEnable()
{
	if(M$('maEqMstrDetailDTO.revisionStatusId').value == "W")
	{
		$('.b_revisionhistory').hide();
		$('.b_revision').hide();	
	} 
	else if(M$('maEqMstrDetailDTO.revisionStatusId').value == "P")
	{
		$('.b_revision').hide();	
	}
}

function loadSlideImages()
{
	var url = contextPath + "/maEqMstrDetail.do";

    var oldSAction = maEqMstrDetailForm.elements['strutsAction'].value;
    maEqMstrDetailForm.elements['strutsAction'].value = '<%=MaEqMstrDetailAction.EQ_MSTR_DETAIL_PHOTO%>'

    $.post(url,FormQueryString(maEqMstrDetailForm), function(_data){

    	var jsonObj = JSON.parse(_data);  
		slideImage = new Array()
    	for(var i = 0; jsonObj.length >i ; i++)
    	{
    		slideImage.push(jsonObj[i].FILE_NAME);
    	}
		
		setSlideImage();
    });
    
    maEqMstrDetailForm.elements['strutsAction'].value = oldSAction;
}

/**
 * Attach Images
 */
function goPhoto()
{
	var url =  contextPath + "/maDocImgPopList.do";
    
    var param = "strutsAction=" + '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' +
                "&" + "maDocImgCommonDTO.objectId=" + maEqMstrDetailForm.elements['maEqMstrCommonDTO.equipId'].value +
                "&" + "maDocImgCommonDTO.objectType=EQMSTR"+
                "&" + "maDocImgCommonDTO.description="+ maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipDesc'].value +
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
	
function goUpdate(){
// 	revisionButtonSet();//afterSave에도?
}

// function revisionButtonSet(){
// 	var isLastVersion = maEqMstrDetailForm.elements['maEqMstrDetailDTO.isLastVersion'].value;
// 	var revisionHistId = maEqMstrDetailForm.elements['maEqMstrDetailDTO.revisionHistId'].value;
// 	var revisionStatusId = maEqMstrDetailForm.elements['maEqMstrDetailDTO.revisionStatusId'].value;
// 	$(".b_revisionhistory").css("display","");
// 	$(".b_revcompleted").css("display","none");
// 	$(".b_revision").css("display","none");
// 	$(".b_save").css("display","none");
// 	if((revisionStatusId=='W'||revisionStatusId=='P')&&isLastVersion=='N'){
// 		$(".b_revcompleted").css("display","");
// 		$(".b_save").css("display","");
// 	}
// 	if(revisionStatusId=='C'&&isLastVersion=='Y'){
// 		$(".b_revision").css("display","");
// 	}
// }

// function goRevcompleted(){
// 	if(checkIsUpdate(document)){
// 		 alertMessage1("<bean:message key='MESSAGE.MSG0033'/>");
// 	 }else{
// 		 getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0018'/>", function(result){
// 			 if(result){
// 				//================================
// 				// 필수 항목 체크한다.
// 				//================================
// 				if(checkValidation()) return;
// 				//================================
// 				// 필수 확정항목 체크한다.
// 				//================================
// 				if(checkConfirmValidation()) return;
				
<%-- 				maEqMstrDetailForm.strutsAction.value = '<%=MaEqMstrDetailAction.EQ_MSTR_DETAIL_COMPLETE%>'; --%>
// 				var actionUrl = contextPath + "/maEqMstrDetail.do";
// 				XMLHttpPost(actionUrl, FormQueryString(maEqMstrDetailForm), 'afterRevcompleted');
// 			 }
// 			});
// 	 }
// }

/**
 * 완료
 */ 
function goRevcompleted()
{
	var revStatus = maEqMstrDetailForm.elements['maEqMstrDetailDTO.revisionStatusId'].value;
	var objId = maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value;
	var objNo = maEqMstrDetailForm.elements['maEqMstrDetailDTO.itemNo'].value;
	var revhistId = maEqMstrDetailForm.elements['maEqMstrDetailDTO.revisionhistId'].value;
 
	revCompleted(revStatus, objId, objNo, revhistId, "ASSET");
}

// function afterRevcompleted(ajaxXmlDoc)
// {
// 	alertMessage1("<bean:message key='MESSAGE.MSG034'/>");
// 	maEqMstrDetailForm.elements['maEqMstrDetailDTO.isLastVersion'].value = 'Y';
// 	maEqMstrDetailForm.elements['maEqMstrDetailDTO.revisionStatusId'].value = 'C';
// 	revisionButtonSet();
// }

function afterRevcompleted(ajaxXmlDoc)
{
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	alertMessage1("<bean:message key='MESSAGE.CMSG102'/>");
	//조회후 선택!
	if(parent.findGridRow) parent.findGridRow(maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value);
	if(parent.goTabPage) parent.goTabPage(currentPageId);
}

// function goRevision()
// {

<%--  	var param = "strutsAction="+'<%=AssetListRevisionAction.EQ_MSTR_REVISION_INIT%>'+ --%>
//  				"&maEqMstrCommonDTO.equipId="+maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value;
//  	openLayerPopup("commRevRevision", param);
// }

/**
 * 개정
 */ 
function goRevision()
{
	var revhistId = maEqMstrDetailForm.elements['maEqMstrDetailDTO.revisionhistId'].value;
	var desc = maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipDesc'].value;
	
	openRev("commRevRevision", revhistId, desc, currentPageId);
}

function goRevisionhistory()
{
	openRevHistory(maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value, maEqMstrDetailForm.elements['maEqMstrDetailDTO.itemNo'].value);
}


function goInput()
{
	sequenceNextVal('SQAEQUIP_ID');
	//설비이력출력 감추기
	$(".b_eqpdf").css("display","none");
	//PDF 감추기.
	$(".b_pdf").css("display","none");
	//부서
	maEqMstrDetailForm.elements['maEqMstrDetailDTO.deptId'].value    = "<%=user.getDeptId()%>";
	maEqMstrDetailForm.elements['maEqMstrDetailDTO.deptDesc'].value  = "<%=user.getDeptDesc()%>";
	//설비상태 = RUN - 운영
	maEqMstrDetailForm.elements['maEqMstrDetailDTO.eqStatusDesc'].value = "R"; 
	valSysDir('maEqMstrDetailDTO.eqStatusId', 'maEqMstrDetailDTO.eqStatusDesc', 'EQ_STATUS', true);

	var selectedEqCtgType = maEqMstrDetailForm.elements['maEqMstrCommonDTO.selectedEqCtgTypeId'].value;

	maEqMstrDetailForm.elements['maEqMstrDetailDTO.eqCtgTypeId'].value = selectedEqCtgType;
	maEqMstrDetailForm.elements['maEqMstrDetailDTO.eqCtgTypeDesc'].value = selectedEqCtgType;

	valSysDir('maEqMstrDetailDTO.eqCtgTypeId', 'maEqMstrDetailDTO.eqCtgTypeDesc', 'EQCTG_TYPE', true);
}

function setSequenceVal(sequenceVal)
{
	maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value = sequenceVal;
	maEqMstrDetailForm.elements['maEqMstrDetailDTO.itemNo'].value = sequenceVal;
	maEqMstrDetailForm.elements['maEqMstrCommonDTO.equipId'].value = sequenceVal;

	//goTabPage("maEqMstrSpecList");
}

function afterAutoCmpt(code)
{
		if(code=="maEqMstrDetailDTO.eqLocDesc")
		{
// 			if("Y"!=maEqMstrDetailForm.elements['maEqMstrDetailDTO.eqLocType'].value){
// 				alertMessage1("<bean:message key='MESSAGE.MSG0060'/>");
// 				maEqMstrDetailForm.elements['maEqMstrDetailDTO.eqLocType'].value = "";
// 				maEqMstrDetailForm.elements['maEqMstrDetailDTO.eqLocId'].value = "";
// 				maEqMstrDetailForm.elements['maEqMstrDetailDTO.eqLocDesc'].value = "";
// 			}
		}
		else if(code=="maEqNaviMstrDetailDTO.isFins" || code=="maEqNaviMstrDetailDTO.isRadiost"|| code=="maEqNaviMstrDetailDTO.isFunc")
		{
			checkEqType();
		}
}

function checkEqType()
{
	var isFins = maEqMstrDetailForm.elements['maEqNaviMstrDetailDTO.isFins'].value;
	var isRadiost = maEqMstrDetailForm.elements['maEqNaviMstrDetailDTO.isRadiost'].value;
	var isFunc = maEqMstrDetailForm.elements['maEqNaviMstrDetailDTO.isFunc'].value;
	
	
	if("Y" != isFins)$('.FINS').hide();
	else $('.FINS').show();
	
	if("Y" != isRadiost)$('.RADIOST').hide();
	else $('.RADIOST').show();
	
	if("Y" != isFunc)$('.FUNC').hide();
	else $('.FUNC').show();
	
	resizeTabFrame();
}

/**
 * eqLocNo 세팅
 */
 function setNoVal(nextNo){
	 maEqMstrDetailForm.elements['maEqMstrDetailDTO.itemNo'].value = nextNo;
}

function goOpen(pageId)
{
	goTabPage(pageId);
}
	
function goTabPage(pageId)
{
	var form = document.maEqMstrDetailForm;

	if(pageId == "maDocLibList" || pageId == "maEqDocLibList")
	{	
		maEqMstrDetailForm.elements['maDocLibCommonDTO.objectId'].value = maEqMstrDetailForm.elements['maEqMstrCommonDTO.equipId'].value;
		maEqMstrDetailForm.elements['maDocLibCommonDTO.objectType'].value = "EQMSTR";  //EQMSTR docDesc
		maEqMstrDetailForm.elements['maDocLibCommonDTO.description'].value = maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipDesc'].value;
		goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
	}
	else
		goCommonTabPage(form, '' , pageId);
    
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
	if(ckCreate(currentPageId)) {
		maEqMstrDetailForm.strutsAction.value = '<%=MaEqMstrDetailAction.EQ_MSTR_DETAIL_INPUT%>';
	} else {
		maEqMstrDetailForm.strutsAction.value = '<%=MaEqMstrDetailAction.EQ_MSTR_DETAIL_UPDATE%>';
	}	
	var actionUrl = contextPath + "/maEqMstrDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maEqMstrDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	//PDF 보이기.
	$(".b_pdf").css("display","");
	maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value = maEqMstrDetailForm.elements['maEqMstrCommonDTO.equipId'].value;
	//parent.goSearch();
	if (parent.findGridRow)	parent.findGridRow(maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value);
	
	getTopPage().afterSaveAll(currentPageId);
 }
 
 //변경이력팝업
 function goHistory()
 {

	var strutsVal= "1001";
    var param = "strutsAction="+strutsVal+"&maEqMstrHistListDTO.equipId="+maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value+
    				"&maEqMstrHistListDTO.equipDesc="+maEqMstrDetailForm.elements['maEqMstrDetailDTO.itemNo'].value;
    openLayerPopup("maEqMstrHistList", param);

 }

 /**
  * 예비품사용내역 저장, 생성, 삭제시 detail의 유지보수비용 field reload
  */
 function goTotPriceReload() {
	var url = contextPath + "/maEqMstrDetail.do";
	//sum select
	maEqMstrDetailForm.strutsAction.value = '<%=MaEqMstrDetailAction.EQ_MSTR_TOT_PRICE_UPDATE%>'; 
 
    $.post(url,FormQueryString(maEqMstrDetailForm), function(_data){
    	afterGoTotPriceReload(_data);
    });    
 }
 
 function afterGoTotPriceReload(_data)
 {
	 maEqMstrDetailForm.elements['maEqMstrDetailDTO.totMaintPrice'].value = parseXmlDoc(_data, 'DESC');

 }

 
 /**
 * Print 버튼 클릭
 */
function goPrint()
{
	var url   = contextPath + "/maEqMstrDetail.do";
	var param = "maEqMstrDetailDTO.equipId="+ maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value;
	
	openPrintView(url, param);
}
 
 function goEqpdf(){
	 goPrint();
 }
 
 
 //시설물대장을지 레포트
 function goLocmanagereg()
 {
     var equipId = maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value;
     openUbiReport("eqPartListReport", "compNo="+loginUser.compNo+"&equipId="+equipId);
 }
 
 // 비행검사 항행시설 제원
 function goFinsasequip()
 {
     var equipId = maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value;
     
     openUbiReport("finsAsEquip", "compNo="+loginUser.compNo+"&equipId="+equipId);
 }
 
 /*
  * Audit Trail 보기
  */
 function goAudtraillink()
 {
 	var objectId = maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value;
 	var fileName = currentPageId;

 	if(typeof objectId=="undefined") return;

 	goAudTrailList(objectId, fileName);
 }
 
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maEqMstrDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="currentPageId"/>
	<html:hidden property="maEqMstrCommonDTO.equipId" />
	<html:hidden property="maEqMstrCommonDTO.selectedEqCtgTypeId" />
	<html:hidden property="maEqMstrDetailDTO.equipId" />
	<html:hidden property="maEqMstrDetailDTO.eqLocId" />
	<html:hidden property="maEqMstrDetailDTO.eqCtgId" />
	<html:hidden property="maEqMstrDetailDTO.eqStatusId" />
	<html:hidden property="maEqMstrDetailDTO.eqGradeId" />
	<html:hidden property="maEqMstrDetailDTO.plfTypeId" />
	<html:hidden property="maEqMstrDetailDTO.plfTypeDesc" />
	<html:hidden property="maEqMstrDetailDTO.deptId" />
	<html:hidden property="maEqMstrDetailDTO.capacity" />
	<html:hidden property="maEqMstrDetailDTO.buyAmt" />
	<html:hidden property="maEqMstrDetailDTO.mainMngId" />
	<html:hidden property="maEqMstrDetailDTO.subMngId" />
	<html:hidden property="maEqMstrDetailDTO.eqCtgTypeId" />
	<html:hidden property="maEqMstrDetailDTO.deptCateg" value="IS_LOWEST_LVL" />
	<html:hidden property="maEqMstrDetailDTO.eqLocType" />
	<html:hidden property="maEqMstrDetailDTO.revisionhistId" />
	<html:hidden property="maEqMstrDetailDTO.revisionStatusId" />
	<html:hidden property="maEqMstrDetailDTO.isLastVersion" />
	<html:hidden property="maEqMstrDetailDTO.airSafety" />
	<html:hidden property="maEqMstrDetailDTO.emgGrade" />
	<html:hidden property="maEqMstrDetailDTO.eqGradeDesc" />
	<html:hidden property="maEqMstrDetailDTO.emgGradeDesc" />
	<html:hidden property="maEqMstrDetailDTO.excelNo" />
	<html:hidden property="maEqMstrDetailDTO.eqFamily" />
	
	<html:hidden property="maEqNaviMstrDetailDTO.periodType" />
	<html:hidden property="maEqNaviMstrDetailDTO.funcPeriodType" />
	<html:hidden property="maEqNaviMstrDetailDTO.radiostperiodType" />
	<html:hidden property="maEqNaviMstrDetailDTO.funcDow" />
	
 	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.description" />
 	
	<div class="article_box">
		<div class="form_box">
			<!-- 사진 -->
			<div class="field_img">
				<label><bean:message key="LABEL.photo"/></label>
				<div class="img_box" name="maEqMstrDetailDTO.imgslide">
					<div class="function_box manual"><div class="fb_group1"><a class="b_photo"></a></div> </div>
					<div class="img_prev">
						<a></a>
					</div>
					<div class="img_next">
						<a></a>
					</div>
				</div>
			</div>
			<!-- 설비번호 -->
			<div class="field">
				<label><bean:message key="LABEL.equipNo"/></label>
				<div class="input_read">
					<html:text property="maEqMstrDetailDTO.itemNo" tabindex="10" readonly="true"/>
				</div>
			</div>
			<!-- 설비유형  -->
			<div class="field">
				<label><bean:message key="LABEL.eqCtgType"/></label>
				<div class="input_read">
					<html:text property="maEqMstrDetailDTO.eqCtgTypeDesc" tabindex="11" readonly="true"/>
				</div>
			</div>
			<!-- 설비명 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.equipName"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.equipDesc" tabindex="20" />
				</div>
			</div>
			<!-- 위치 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.location"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.eqLocDesc" tabindex="30" />
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 종류 -->
			<div class="field">
				<label><bean:message key="LABEL.type"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.eqCtgDesc" tabindex="40" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 제작사 -->
			<div class="field">
				<label><bean:message key="LABEL.maker"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.maker" tabindex="50" />
				</div>
			</div>
			<!-- 모델 -->
			<div class="field">
				<label><bean:message key="LABEL.model"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.modelNo" tabindex="60" />
				</div>
			</div>
			<!-- 설비상태 -->
			<div class="field">
				<label><bean:message key="LABEL.equipStatus"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.eqStatusDesc" tabindex="70" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 설치일자 -->
			<div class="field">
				<label><bean:message key="LABEL.setupDate"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.setupDate" tabindex="90" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 기계능력 -->
			<!-- 사용Utility -->
			<div class="field">
				<label><bean:message key="LABEL.utilCapa"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.utilCapa" tabindex="120" />
				</div>
			</div>
			<!-- 구매금액 -->
			<div class="field">
				<label><bean:message key="LABEL.buyAmt"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.buyAmt" tabindex="120" styleClass="num"/>
				</div>
			</div>
			<!-- 유지보수비용 -->
			<div class="field">
				<label><bean:message key="LABEL.totMaintPrice"/></label>
				<div class="input_read">
					<html:text property="maEqMstrDetailDTO.totMaintPrice" tabindex="120" styleClass="num" readonly="true"/>
				</div>
			</div>
			<!-- 관리부서 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.dept"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.deptDesc" tabindex="140"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.manualTitle"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.manualTitle" tabindex="141" />
				</div>
			</div>
			<!-- 발간일자 -->
			<div class="field">
				<label><bean:message key="LABEL.manualInitDate"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.manualInitDate" tabindex="142" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 관리자(정) -->
			<div class="field">
				<label><bean:message key="LABEL.mainManager"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.mainMngName" tabindex="150"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 항행안전시설여부 -->
			<div class="field">
				<label><bean:message key="LABEL.isLawEq"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.airSafetyDesc" tabindex="160"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 관리자(부) -->
			<div class="field">
				<label><bean:message key="LABEL.subManager"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.subMngName" tabindex="170"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- Old Eq# -->
			<div class="field">
				<label><bean:message key="LABEL.OldEqNo"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.oldEqNo" tabindex="180" />
				</div>
			</div>
			<!-- Serial# -->
			<div class="field">
				<label><bean:message key="LABEL.serialNo"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.serialNo" tabindex="190" />
				</div>
			</div>
			<!-- AS업체명 -->
			<div class="field">
				<label><bean:message key="LABEL.asVendor"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.asVendor" tabindex="200" />
				</div>
			</div>
			<!-- 사업주체 -->
			<div class="field">
				<label><bean:message key="LABEL.asName"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.asName" tabindex="210" />
				</div>
			</div>
			<!-- AS전화번호 -->
			<div class="field">
				<label><bean:message key="LABEL.asPhone"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.asPhone" tabindex="220" />
				</div>
			</div>
			<!-- 설비중요도 -->
			<div class="field">
				<label><bean:message key="LABEL.eqGrade"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.eqGradeDesc" tabindex="230" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			
			<!-- 설비긴급도-->
			<div class="field">
				<label><bean:message key="LABEL.emgGrade"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.emgGradeDesc" tabindex="237" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			
			<!-- 정렬순서 -->
			<div class="field">
				<label><bean:message key="LABEL.ordNo"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.ordNo" tabindex="240" />
				</div>
			</div>
			<!-- 엑셀번호 
			<div class="field">
				<label><bean:message key="LABEL.excelNo"/></label>
				<div class="input_read">
					<html:text property="maEqMstrDetailDTO.excelNo" tabindex="241" readonly="true"/>
				</div>
			</div>
			-->
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maEqMstrDetailDTO.remark" styleClass="ta50" tabindex="250" />
				</div>
			</div>
			
			<div class="field_divide"></div>
			<!-- 무선국시설제원 (RADIOST)-->
			<!-- 무선국시설여부 -->
			<div class="field sub_group_title">
				<label><bean:message key="LABEL.isRadiost"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.isRadiost" tabindex="260" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<div class="field_blank"></div>
			<!-- 무선국검사주기(연) -->
			<div class="field RADIOST">
                <label><bean:message key="LABEL.radiostInspCycle"/></label>
                <div class="datetime_wrap">
                    <div class="input_box">
                        <html:text property="maEqNaviMstrDetailDTO.radiostInspCycle" tabindex="265" styleClass="num"/>
                    </div>
                    <div class="input_box">
                        <html:text property="maEqNaviMstrDetailDTO.radiostperiodTypeDesc" tabindex="268" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
            </div>
            
			<!-- 무선국종별 -->
			<div class="field RADIOST">
				<label><bean:message key="LABEL.radiostType"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.radiostType" tabindex="270" />
				</div>
			</div>
			<!-- 무선국허가번호 -->
			<div class="field RADIOST">
				<label><bean:message key="LABEL.radiostLicenseNo"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.radiostLicenseNo" tabindex="280" />
				</div>
			</div>
			<!-- 주파수 -->
			<div class="field RADIOST">
				<label><bean:message key="LABEL.frequency"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.frequency" tabindex="290" />
				</div>
			</div>
			<!-- 채널 -->
			<div class="field RADIOST">
				<label><bean:message key="LABEL.channel"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.channel" tabindex="300" />
				</div>
			</div>
			<!-- 내용연수 -->
			<div class="field RADIOST">
				<label><bean:message key="LABEL.useYear"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.useYear" tabindex="310" />
				</div>
			</div>
			<!-- 출력 -->
			<div class="field RADIOST">
				<label><bean:message key="LABEL.output"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.output" tabindex="320" />
				</div>
			</div>
			<!-- 호출부호 -->
			<div class="field RADIOST">
				<label><bean:message key="LABEL.callSign"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.callSign" tabindex="330" />
				</div>
			</div>
			<!-- 안테나형식 -->
			<div class="field RADIOST">
				<label><bean:message key="LABEL.antennaType"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.antennaType" tabindex="340" />
				</div>
			</div>
			<!-- 전파형식 -->
			<div class="field RADIOST">
				<label><bean:message key="LABEL.waveType"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.waveType" tabindex="350" />
				</div>
			</div>
			<!-- 무선국허가일자 -->
			<div class="field RADIOST">
				<label><bean:message key="LABEL.radiostPmDate"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.radiostPmDate" tabindex="360" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 무선국유효기간 -->
			<div class="field RADIOST">
				<label><bean:message key="LABEL.radiostValPeriod"/></label>
				<div class="input_read">
					<html:text property="maEqNaviMstrDetailDTO.radiostValPeriod" tabindex="380" readonly="true"/>
					<!-- <p class="open_calendar"><span>날짜</span></p> -->
				</div>
			</div>
			<!-- 무선국최종검사일 -->
			<div class="field RADIOST">
				<label><bean:message key="LABEL.radiostLastInspDate"/></label>
				<div class="input_read">
					<html:text property="maEqNaviMstrDetailDTO.radiostLastInspDate" tabindex="390"  readonly="true"/>
					<!-- <p class="open_calendar"><span>날짜</span></p> -->
				</div>
			</div>
			<!-- 무선국검사기관 -->
			<div class="field RADIOST">
				<label><bean:message key="LABEL.radiostInspAgency"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.radiostInspAgency" tabindex="400" />
				</div>
			</div>
			<!-- 기능 -->
			<div class="field RADIOST">
				<label><bean:message key="LABEL.radiostFunc"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.radiostFunc" tabindex="410" />
				</div>
			</div>
			
			
			<div class="field_divide"></div>
			<!-- 비행검사시설제원 (FINS)-->
			<!-- 비해검사대상여부 -->
			<div class="field sub_group_title">
				<label><bean:message key="LABEL.isFins"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.isFins" tabindex="420" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<div class="field_blank"></div>
			<!-- 주기 -->
			<div class="field FINS">
                <label><bean:message key="LABEL.cycleDesc"/></label>
                <div class="datetime_wrap">
                    <div class="input_box">
                        <html:text property="maEqNaviMstrDetailDTO.cycle" tabindex="400" styleClass="num"/>
                    </div>
                    <div class="input_box">
                        <html:text property="maEqNaviMstrDetailDTO.periodTypeDesc" tabindex="410" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
            </div>
			<!-- 공항명(무선표지소명) -->
			<div class="field FINS">
				<label><bean:message key="LABEL.finsAirportDesc"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.finsAirportDesc" tabindex="430" />
				</div>
			</div>
			<!-- 지역명설치위치) -->
			<div class="field FINS">
				<label><bean:message key="LABEL.finsAirportLoc"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.airportLoc" tabindex="440" />
				</div>
			</div>
			<!-- 항행시설명 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.finsEqDesc"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.eqDesc" tabindex="450" />
				</div>
			</div>
			<!-- 운용(신설/개량)일자 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.runDate"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.runDate" tabindex="460" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 조정시특이사항 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.firstAdjRemark"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.firstAdjRemark" tabindex="470" />
				</div>
			</div>
			<!-- 운영개시검사합격일자 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.operinspPassDate"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.operinspPassDate" tabindex="480" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 운영개시검사시 특이사항 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.operinspRemark"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.operinspRemark" tabindex="490" />
				</div>
			</div>
			<!-- 좌표(WGS-84)위도 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.finsLatitude"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.latitude" tabindex="500" />
				</div>
			</div>
			<!-- 좌표(WGS-84)경도 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.longitude"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.longitude" tabindex="510" />
				</div>
			</div>
			<!-- 표고 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.altitude"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.altitude" tabindex="520" />
				</div>
			</div>
			<!-- 활주로중심거리(m) -->
			<div class="field FINS">
				<label><bean:message key="LABEL.rwyCenterLen"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.rwyCenterLen" tabindex="530" styleClass="ty_num"/>
				</div>
			</div>
			<!-- 활주로말단거리(m) -->
			<div class="field FINS">
				<label><bean:message key="LABEL.rwyEndLen"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.rwyEndLen" tabindex="540" styleClass="ty_num"/>
				</div>
			</div>
			<!-- 공항으로부터 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.lenFromAirport"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.lenFromAirport" tabindex="550" styleClass="ty_num"/>
				</div>
			</div>
			<!-- 주요도시로부터 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.lenFromCity"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.lenFromCity" tabindex="560" styleClass="ty_num"/>
				</div>
			</div>
			<!-- 유지보수책임자 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.maintenanceManager"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.maintenanceManager" tabindex="570" />
				</div>
			</div>
			<!-- 유지보수소(연락처) -->
			<div class="field FINS">
				<label><bean:message key="LABEL.maintenancePhone"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.maintenancePhone" tabindex="580" />
				</div>
			</div>
			<!-- 무선국시설명 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.radiostDesc"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.radiostDesc" tabindex="590" />
				</div>
			</div>
			<!-- 무선국주파수 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.radiostFreq"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.radiostFreq" tabindex="600" />
				</div>
			</div>
			<!-- 제어시설위치 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.cntreqLoc"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.cntreqLoc" tabindex="610" />
				</div>
			</div>
			<!-- 신설후NOTAM내역 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.notam"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.notam" tabindex="620" />
				</div>
			</div>
			<!-- 시설소유주 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.eqOwner"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.eqOwner" tabindex="630" />
				</div>
			</div>
			<!-- 추가기록자료 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.addRemark"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.addRemark" tabindex="640" />
				</div>
			</div>
			<!-- 작성일자 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.creDate"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.creDate" tabindex="650" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 작성자성명 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.creBy"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.creBy" tabindex="660" />
				</div>
			</div>
			<!-- 작성자직책 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.creuserPosition"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.creuserPosition" tabindex="670" />
				</div>
			</div>
			<!-- 최종비행검사수검일조회 -->
			<div class="field FINS">
				<label><bean:message key="LABEL.finalFinsDate"/></label>
				<div class="input_read">
					<html:text property="maEqNaviMstrDetailDTO.finalFinsDate" tabindex="670" readonly="true" />
				</div>
			</div>
			<div class="field_blank"></div>
			
			<div class="field_divide"></div>
			<!-- 성능확인점검정보 (FUNC)-->
			<!-- 성능확인점검대상여부 -->
			<div class="field sub_group_title">
				<label><bean:message key="LABEL.isFunc"/></label>
				<div class="input_box">
					<html:text property="maEqNaviMstrDetailDTO.isFunc" tabindex="680" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<div class="field_blank"></div>
			<!-- 주기 -->
			<div class="field FUNC">
                <label><bean:message key="LABEL.cycleDesc"/></label>
                <div class="datetime_wrap">
                    <div class="input_box">
                        <html:text property="maEqNaviMstrDetailDTO.funcCycle" tabindex="690" styleClass="num"/>
                    </div>
                    <div class="input_box">
                        <html:text property="maEqNaviMstrDetailDTO.funcPeriodTypeDesc" tabindex="700" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
            </div>
            <div class="field FUNC">
                <label><bean:message key="LABEL.day2"/></label>
                <div class="datetime_wrap">
                    <div class="input_box">
                        <html:text property="maEqNaviMstrDetailDTO.funcWeekNd" tabindex="690" styleClass="num"/>
                    </div>
                    <div class="input_box">
                        <html:text property="maEqNaviMstrDetailDTO.funcDowDesc" tabindex="700" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
            </div>
			<!-- 설비분류 -->
			<div class="field">
				<label><bean:message key="LABEL.eqFamily"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.eqFamilyDesc" tabindex="710"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 일일운영예정시간(H/D) -->
			<div class="field">
				<label><bean:message key="LABEL.drunHour"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.drunHour" tabindex="720" styleClass="num"/>
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>