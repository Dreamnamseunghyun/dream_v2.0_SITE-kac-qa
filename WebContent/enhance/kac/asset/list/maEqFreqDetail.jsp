<%--===========================================================================
무선설비 - 상세
author  hyosung
version $Id: maEqFreqDetail.jsp,v 1.0 2015/12/04 04:13:54 hyosung Exp $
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
<%@ page import="enhance.kac.asset.list.action.KacMaEqMstrDetailAction"%>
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
var freqCtgAc;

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

    acSysDesc("maEqMstrDetailDTO.airSafetyDesc","maEqMstrDetailDTO.airSafety","AIR_SAFETY");
//     acSysDesc("maEqMstrDetailDTO.isLawEq","maEqMstrDetailDTO.isLawEq","IS_USE", true);
    acSysDesc("maEqMstrDetailDTO.eqGradeDesc","maEqMstrDetailDTO.eqGradeId","EQ_GRADE", true);
    acSysDesc("maEqMstrDetailDTO.emgGradeDesc","maEqMstrDetailDTO.emgGrade","EMG_GRADE", true);
    
    //무선국종
    freqCtgAc = new autoC({"kacMaEqFreqDetailDTO.freqTypeDesc":"description"});
    freqCtgAc.setAcConditionMap({
       "comp_no":loginUser.compNo,
       "dir_type":"FREQ_TYPE"
       });
    freqCtgAc.setTable("TACDUSRD");
    freqCtgAc.setKeyName("kacMaEqFreqDetailDTO.freqType");
    freqCtgAc.setAcResultMap({
        "kacMaEqFreqDetailDTO.freqType":"cdusrd_no"
    });
    freqCtgAc.init();
    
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

	if(kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.isLastVersion'].value == "Y")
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
	var url = contextPath + "/maEqFreqDetail.do";

    var oldSAction = kacMaEqMstrDetailForm.elements['strutsAction'].value;
    kacMaEqMstrDetailForm.elements['strutsAction'].value = '<%=KacMaEqMstrDetailAction.EQ_MSTR_DETAIL_PHOTO%>'

    $.post(url,FormQueryString(kacMaEqMstrDetailForm), function(_data){

    	var jsonObj = JSON.parse(_data);  
		slideImage = new Array()
    	for(var i = 0; jsonObj.length >i ; i++)
    	{
    		slideImage.push(jsonObj[i].FILE_NAME);
    	}
		
		setSlideImage();
    });
    
    kacMaEqMstrDetailForm.elements['strutsAction'].value = oldSAction;
}

/**
 * Attach Images
 */
function goPhoto()
{
	var url =  contextPath + "/maDocImgPopList.do";
    
    var param = "strutsAction=" + '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' +
                "&" + "maDocImgCommonDTO.objectId=" + kacMaEqMstrDetailForm.elements['maEqMstrCommonDTO.equipId'].value +
                "&" + "maDocImgCommonDTO.objectType=EQMSTR"+
                "&" + "maDocImgCommonDTO.description="+ kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.equipDesc'].value +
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
// 	var isLastVersion = kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.isLastVersion'].value;
// 	var revisionHistId = kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.revisionHistId'].value;
// 	var revisionStatusId = kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.revisionStatusId'].value;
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
				
<%-- 				kacMaEqMstrDetailForm.strutsAction.value = '<%=KacMaEqFreqDetailAction.EQ_FREQ_DETAIL_COMPLETE%>'; --%>
// 				var actionUrl = contextPath + "/maEqFreqDetail.do";
// 				XMLHttpPost(actionUrl, FormQueryString(kacMaEqMstrDetailForm), 'afterRevcompleted');
// 			 }
// 			});
// 	 }
// }

/**
 * 완료
 */ 
function goRevcompleted()
{
	var revStatus = kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.revisionStatusId'].value;
	var objId = kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value;
	var objNo = kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.itemNo'].value;
	var revhistId = kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.revisionhistId'].value;
 
	revCompleted(revStatus, objId, objNo, revhistId, "ASSET");
}

// function afterRevcompleted(ajaxXmlDoc)
// {
// 	alertMessage1("<bean:message key='MESSAGE.MSG034'/>");
// 	kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.isLastVersion'].value = 'Y';
// 	kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.revisionStatusId'].value = 'C';
// 	revisionButtonSet();
// }

function afterRevcompleted(ajaxXmlDoc)
{
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	
	//조회후 선택!
	if(parent.findGridRow) parent.findGridRow(kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value);
	if(parent.goTabPage) parent.goTabPage(currentPageId);
}

// function goRevision()
// {

<%--  	var param = "strutsAction="+'<%=AssetListRevisionAction.EQ_FREQ_REVISION_INIT%>'+ --%>
//  				"&maEqMstrCommonDTO.equipId="+kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value;
//  	openLayerPopup("assetListRevision", param);
// }

/**
 * 개정
 */ 
function goRevision()
{
	var revhistId = kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.revisionhistId'].value;
	var desc = kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.equipDesc'].value;
	
	openRev("assetListRevision", revhistId, desc, currentPageId);
}

function goRevisionhistory()
{
	openRevHistory(kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value, kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.itemNo'].value);
}


function goInput()
{
	sequenceNextVal('SQAEQUIP_ID');
	//설비이력출력 감추기
	$(".b_eqpdf").css("display","none");
	//PDF 감추기.
	$(".b_pdf").css("display","none");
	kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.isLawEq'].value = 'Y';
	//부서
	kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.deptId'].value    = "<%=user.getDeptId()%>";
	kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.deptDesc'].value  = "<%=user.getDeptDesc()%>";
	//설비상태 = RUN - 운영
	kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.eqStatusDesc'].value = "R"; 
	valSysDir('maEqMstrDetailDTO.eqStatusId', 'maEqMstrDetailDTO.eqStatusDesc', 'EQ_STATUS', true);

	var selectedEqCtgType = kacMaEqMstrDetailForm.elements['maEqMstrCommonDTO.selectedEqCtgTypeId'].value;

	kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.eqCtgTypeId'].value = selectedEqCtgType;
	kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.eqCtgTypeDesc'].value = selectedEqCtgType;

	valSysDir('maEqMstrDetailDTO.eqCtgTypeId', 'maEqMstrDetailDTO.eqCtgTypeDesc', 'EQCTG_TYPE', true);
}

function setSequenceVal(sequenceVal)
{
	kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value = sequenceVal;
	kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.itemNo'].value = sequenceVal;
	kacMaEqMstrDetailForm.elements['maEqMstrCommonDTO.equipId'].value = sequenceVal;

	//goTabPage("maEqMstrSpecList");
}

function afterAutoCmpt(code)
{
		if(code=="maEqMstrDetailDTO.eqLocDesc")
		{
			if("Y"!=kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.eqLocType'].value){
				alertMessage1("<bean:message key='MESSAGE.MSG0060'/>");
				kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.eqLocType'].value = "";
				kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.eqLocId'].value = "";
				kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.eqLocDesc'].value = "";
			}
		}
}
/**
 * eqLocNo 세팅
 */
 function setNoVal(nextNo){
	 kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.itemNo'].value = nextNo;
}

function goOpen(pageId)
{
	goTabPage(pageId);
}
	
function goTabPage(pageId)
{
	var form = document.kacMaEqMstrDetailForm;

	if(pageId == "maDocLibList" || pageId == "maEqFreqDocList")
	{	
		kacMaEqMstrDetailForm.elements['maDocLibCommonDTO.objectId'].value = kacMaEqMstrDetailForm.elements['maEqMstrCommonDTO.equipId'].value;
		kacMaEqMstrDetailForm.elements['maDocLibCommonDTO.objectType'].value = "EQFREQ";  //EQFREQ docDesc
		kacMaEqMstrDetailForm.elements['maDocLibCommonDTO.description'].value = kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.equipDesc'].value;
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
	if(ckCreate(currentPageId)) kacMaEqMstrDetailForm.strutsAction.value = '<%=KacMaEqMstrDetailAction.EQ_MSTR_DETAIL_INPUT%>';
	else kacMaEqMstrDetailForm.strutsAction.value = '<%=KacMaEqMstrDetailAction.EQ_MSTR_DETAIL_UPDATE%>';
	
	var actionUrl = contextPath + "/maEqFreqDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(kacMaEqMstrDetailForm), 'afterSave');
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
	kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value = kacMaEqMstrDetailForm.elements['maEqMstrCommonDTO.equipId'].value;
	//parent.goSearch();
	if (parent.findGridRow)	parent.findGridRow(kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value);
	
	getTopPage().afterSaveAll(currentPageId);
 }
 
 //변경이력팝업
 function goHistory()
 {

	var strutsVal= "1001";
    var param = "strutsAction="+strutsVal+"&maEqMstrHistListDTO.equipId="+kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value+
    				"&maEqMstrHistListDTO.equipDesc="+kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.itemNo'].value;
    openLayerPopup("maEqMstrHistList", param);

 }
 
 /**
 * Print 버튼 클릭
 */
function goPrint()
{
    
    var url   = contextPath + "/maEqFreqDetail.do";
    var param = "maEqMstrDetailDTO.equipId="+ kacMaEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value;
    
    openPrintView(url, param);
}
 
 function goEqpdf(){
     goPrint();
 }

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maEqFreqDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maEqMstrCommonDTO.equipId" />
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
	<html:hidden property="maEqMstrCommonDTO.selectedEqCtgTypeId" />
	<html:hidden property="maEqMstrDetailDTO.deptCateg" value="IS_LOWEST_LVL" />
	<html:hidden property="maEqMstrDetailDTO.eqLocType" />
	<html:hidden property="maEqMstrDetailDTO.revisionhistId" />
	<html:hidden property="maEqMstrDetailDTO.revisionStatusId" />
	<html:hidden property="maEqMstrDetailDTO.isLastVersion" />
	<html:hidden property="maEqMstrDetailDTO.airSafety" />
 	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.description" />
	<html:hidden property="kacMaEqFreqDetailDTO.freqType" />  <!--무선국종  -->
	
	<html:hidden property="maEqMstrDetailDTO.emgGrade" />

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
			<%-- <div class="field">
				<label><bean:message key="LABEL.utilCapa"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.utilCapa" tabindex="120" />
				</div>
			</div> --%>
			<!-- 구매금액 -->
			<!-- 관리부서 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.dept"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.deptDesc" tabindex="140"/>
					<p class="open_spop"><a><span>조회</span></a></p>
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
			<!-- AS담당자 -->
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
			<!-- 설비긴급도 -->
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
			<!-- 엑셀번호 -->
			<div class="field">
				<label><bean:message key="LABEL.excelNo"/></label>
				<div class="input_read">
					<html:text property="maEqMstrDetailDTO.excelNo" tabindex="241" readonly="true"/>
				</div>
			</div>
			<!-- 운용개시일자 -->
             <div class="field">
                <label><bean:message key="LABEL.runDate"/></label>
                <div class="input_box">
                    <html:text property="maEqMstrDetailDTO.runDate"  tabindex="255" />
                    <p class="open_calendar"><span>날짜</span></p>
                </div>
            </div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maEqMstrDetailDTO.remark" styleClass="ta50" tabindex="250" />
				</div>
			</div>
			<!-- 무선국허가번호 -->
            <div class="field">
                <label><bean:message key="LABEL.permitNo"/></label>
                <div class="input_box">
                    <html:text property="kacMaEqFreqDetailDTO.permitNo"  tabindex="260" />
                </div>
            </div>
            <!-- 허가일자 -->
            <div class="field">
                <label><bean:message key="LABEL.permitDate"/></label>
                <div class="input_box">
                    <html:text property="kacMaEqFreqDetailDTO.permitDate"  tabindex="270" />
                    <p class="open_calendar"><span>날짜</span></p>
                </div>
            </div>
            <!-- 무선국형식 -->
            <div class="field">
                <label><bean:message key="LABEL.freqForm"/></label>
                <div class="input_box">
                    <html:text property="kacMaEqFreqDetailDTO.freqForm"  tabindex="280" />
                </div>
            </div>
            <!-- 안테나형식 -->
            <div class="field">
                <label><bean:message key="LABEL.antenaForm"/></label>
                <div class="input_box">
                    <html:text property="kacMaEqFreqDetailDTO.antenaForm" tabindex="290" />
                </div>
            </div>
            <!-- 주파수 -->
            <div class="field">
                <label><bean:message key="LABEL.frequence"/></label>
                <div class="input_box">
                    <html:text property="kacMaEqFreqDetailDTO.frequence"  tabindex="300" />
                </div>
            </div>
            <!-- 출력(W) -->
            <div class="field">
                <label><bean:message key="LABEL.outPut"/></label>
                <div class="input_box">
                    <html:text property="kacMaEqFreqDetailDTO.outPut"  tabindex="310" />
                </div>
            </div>
            <!-- 무선국종 -->
            <div class="field">
                <label><bean:message key="LABEL.freqType"/></label>
                <div class="input_box">
                    <html:text property="kacMaEqFreqDetailDTO.freqTypeDesc"  tabindex="320" />
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
            <!-- 호출부호 -->
            <div class="field">
                <label><bean:message key="LABEL.callSign"/></label>
                <div class="input_box">
                    <html:text property="kacMaEqFreqDetailDTO.callSign" tabindex="330" />
                </div>
            </div>
            <!-- 연번 -->
            <div class="field">
                <label><bean:message key="LABEL.yearNo"/></label>
                <div class="input_box">
                    <html:text property="kacMaEqFreqDetailDTO.yearNo" tabindex="340" />
                </div>
            </div>
            <!-- 좌표(E) -->
            <div class="field">
                <label><bean:message key="LABEL.latitude"/></label>
                <div class="input_box">
                    <html:text property="kacMaEqFreqDetailDTO.latitude"  tabindex="350" />
                </div>
            </div>
            <!-- 좌표(N) -->
            <div class="field">
                <label><bean:message key="LABEL.longigude"/></label>
                <div class="input_box">
                    <html:text property="kacMaEqFreqDetailDTO.longigude"  tabindex="360" />
                </div>
            </div>
            <!-- 거리(TH) -->
            <div class="field">
                <label><bean:message key="LABEL.distanceTh"/></label>
                <div class="input_box">
                    <html:text property="kacMaEqFreqDetailDTO.distanceTh"  tabindex="370" />
                </div>
            </div>
            <!-- 거리(CL) -->
            <div class="field">
                <label><bean:message key="LABEL.distanceCl"/></label>
                <div class="input_box">
                    <html:text property="kacMaEqFreqDetailDTO.distanceCl" styleClass="ta50" tabindex="380" />
                </div>
            </div> 
          
			
			
			
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>