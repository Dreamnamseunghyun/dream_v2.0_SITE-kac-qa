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
var deptAc;
var guaTypeAc;
var baseEqAc;
var parentEquipDescAc;
var calibStdTpAc;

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
        "maEqMstrDetailDTO.eqLocId":"eqloc_id"
        ,"maEqMstrDetailDTO.eqLocType":"isLowestLvl"
    });
    eqLocDescAc.init();
    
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
    
    guaTypeAc = new autoC({"maEqToolMstrDetailDTO.guaTypeDesc":"DESCRIPTION"});
    guaTypeAc.setAcConditionMap({
        	"comp_no":loginUser.compNo,
        	"dir_type":"GUAGE_TYPE"
  	   });
    guaTypeAc.setTable("TACDUSRD");
    guaTypeAc.setKeyName("maEqToolMstrDetailDTO.guaTypeId");
    guaTypeAc.setAcResultMap({
        "maEqToolMstrDetailDTO.guaTypeId":"cdusrd_no"
    });
    guaTypeAc.init();
    
    baseEqAc = new autoC({"maEqToolMstrDetailDTO.baseEquipDesc":"description"});
    baseEqAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo,
 	   "is_standard_eq":"Y"
 	   });
    baseEqAc.setTable("TAEQTOOL");
    baseEqAc.setKeyName("maEqToolMstrDetailDTO.baseEquipId");
    baseEqAc.setAcResultMap({
        "maEqToolMstrDetailDTO.baseEquipId":"equip_id"
    });
    baseEqAc.init();
    
    parentEquipDescAc = new autoC({"maEqMstrDetailDTO.parentEquipDesc":"description"});
    parentEquipDescAc.setAcConditionMap({
       "comp_no":loginUser.compNo,
       "EQ_STATUS":"R+S"
       });
    parentEquipDescAc.setTable("TAEQUIPMENT");
    parentEquipDescAc.setAcResultMap({
        "maEqMstrDetailDTO.parentEquipId":"equip_id"
    }); 
    parentEquipDescAc.setKeyName("maEqMstrDetailDTO.parentEquipId"); 
    parentEquipDescAc.init();
    
    calibStdTpAc = new autoC({"maEqToolMstrDetailDTO.pmCalibStdTpRange":"measureRange"});
    calibStdTpAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       });
    calibStdTpAc.setTable("TAPMCALIBSTDTP");
    calibStdTpAc.setAcResultMap({
        "maEqToolMstrDetailDTO.pmCalibStdTpId":"pmCalibStdTpId"
    }); 
    calibStdTpAc.setKeyName("maEqToolMstrDetailDTO.pmCalibStdTpId"); 
    calibStdTpAc.init();
    
    
    acSysDesc("maEqToolMstrDetailDTO.isStandardEq","maEqToolMstrDetailDTO.isStandardEq","IS_USE",true);
    acSysDesc("maEqMstrDetailDTO.eqGradeDesc","maEqMstrDetailDTO.eqGradeId","EQ_GRADE",true);
    acSysDesc("maEqMstrDetailDTO.eqStatusDesc","maEqMstrDetailDTO.eqStatusId","EQ_STATUS",true);
    acSysDesc("maEqToolMstrDetailDTO.pmcTypeDesc","maEqToolMstrDetailDTO.pmcTypeId","PMC_TYPE",true);
    acSysDesc("maEqMstrDetailDTO.emgGradeDesc","maEqMstrDetailDTO.emgGrade","EMG_GRADE", true);
    acSysDesc("maEqToolMstrDetailDTO.periodTypeDesc","maEqToolMstrDetailDTO.periodTypeId","PERIOD_TYPE", true);

    acSysDesc("maEqMstrDetailDTO.eqFamilyDesc","maEqMstrDetailDTO.eqFamily","EQ_FAMILY");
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
}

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
	//PDF 보이기.
	$(".b_pdf").css("display","none");
	//부서
	maEqMstrDetailForm.elements['maEqMstrDetailDTO.deptId'].value    = "<%=user.getDeptId()%>";
	maEqMstrDetailForm.elements['maEqMstrDetailDTO.deptDesc'].value  = "<%=user.getDeptDesc()%>";
	//법정설비여부
// 	maEqMstrDetailForm.elements['maEqMstrDetailDTO.isLawEq'].value = "Y";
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

	if(pageId == "maDocLibList" || pageId == "maEqToolDocLibList")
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
	if(ckCreate(currentPageId)) maEqMstrDetailForm.strutsAction.value = '<%=MaEqMstrDetailAction.EQ_MSTR_DETAIL_INPUT%>';
	else maEqMstrDetailForm.strutsAction.value = '<%=MaEqMstrDetailAction.EQ_MSTR_DETAIL_UPDATE%>';
	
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
 function goHistory(){
	var url = contextPath + "/maEqMstrHistList.do";

    var popWidth = 1210;
    var popHeight = 680;

    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=no, status=no";
    var strutsVal= "1001";
    var param = "strutsAction="+strutsVal+"&maEqMstrHistListDTO.equipId="+maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value+
    				"&maEqMstrHistListDTO.equipDesc="+maEqMstrDetailForm.elements['maEqMstrDetailDTO.itemNo'].value;
    openLayerPopup("maEqMstrHistList", param);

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
 
//비행검사 항행시설 제원
 function goEqtoolhist()
 {
     var equipId = maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value;
     
     openUbiReport("eqToolHistList", "compNo="+loginUser.compNo+"&equipId="+equipId);
 }
 
//측정기기 이력대장(을지)
 function goEqtoolwohist()
 {
     var equipId = maEqMstrDetailForm.elements['maEqMstrDetailDTO.equipId'].value;
     
     openUbiReport("eqToolWoHistList", "compNo="+loginUser.compNo+"&equipId="+equipId);
 }
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maEqMstrDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maEqMstrCommonDTO.equipId" />
	<html:hidden property="maEqMstrCommonDTO.equipDesc" />
	<html:hidden property="maEqMstrCommonDTO.deptId" />
	<html:hidden property="maEqMstrDetailDTO.equipId" />
	<html:hidden property="maEqMstrDetailDTO.eqLocId" />
	<html:hidden property="maEqToolMstrDetailDTO.guaTypeId" />
	<html:hidden property="maEqToolMstrDetailDTO.periodTypeId" />
	<html:hidden property="maEqMstrDetailDTO.eqStatusId" />
	<html:hidden property="maEqMstrDetailDTO.eqGradeId" />
	<html:hidden property="maEqMstrDetailDTO.plfTypeId" />
	<html:hidden property="maEqMstrDetailDTO.plfTypeDesc" />
	<html:hidden property="maEqMstrDetailDTO.deptId" />
	<html:hidden property="maEqMstrDetailDTO.utilCapa" />
	<html:hidden property="maEqMstrDetailDTO.mainMngId" />
	<html:hidden property="maEqMstrDetailDTO.subMngId" />
	<html:hidden property="maEqMstrDetailDTO.eqCtgTypeId" />
	<html:hidden property="maEqMstrDetailDTO.eqCtgId" />
	<html:hidden property="maEqMstrDetailDTO.eqCtgDesc" />
	<html:hidden property="maEqMstrCommonDTO.selectedEqCtgTypeId" />
	<html:hidden property="maEqMstrDetailDTO.deptCateg" value="IS_LOWEST_LVL" />
	<html:hidden property="maEqMstrDetailDTO.eqLocType" />
 	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.description" />
 	<html:hidden property="maEqToolMstrDetailDTO.baseEquipId" />
 	<html:hidden property="maEqMstrDetailDTO.isLawEq" />
 	<html:hidden property="maEqMstrDetailDTO.parentEquipId" />
 	<html:hidden property="maEqMstrDetailDTO.revisionhistId" />
	<html:hidden property="maEqMstrDetailDTO.revisionStatusId" />
	<html:hidden property="maEqMstrDetailDTO.isLastVersion" />
	<html:hidden property="maEqMstrDetailDTO.emgGrade" />
	<html:hidden property="maEqMstrDetailDTO.eqFamily" />
 	
 	<html:hidden property="maEqToolMstrDetailDTO.pmcTypeId" />
	<html:hidden property="maEqToolMstrDetailDTO.pmCalibStdTpId" />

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
				<label class="check"><bean:message key="LABEL.toolDesc"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.equipDesc" tabindex="20" />
				</div>
			</div>
			
			<!-- 설비 -->
            <div class="field">
                <label><bean:message key="LABEL.equipment"/></label>
                <div class="input_box" id="equipDiv">
                    <html:text property="maEqMstrDetailDTO.parentEquipDesc" tabindex="25" />
                    <p class="open_spop" id="equipPopDiv"><a><span>조회</span></a></p>
                </div>
            </div>
            
            
			<!-- 위치 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.location"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.eqLocDesc" tabindex="30"/>
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 게이지 종류 -->
			<div class="field">
				<label><bean:message key="LABEL.type"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrDetailDTO.guaTypeDesc" tabindex="40" />
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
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
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 설치일자 -->
			<div class="field">
				<label><bean:message key="LABEL.setupDate"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.setupDate" tabindex="90" />
					<p class="open_calendar">
						<span>날짜</span>
					</p>
				</div>
			</div>
			<!-- 구입일자 -->
			<div class="field">
				<label><bean:message key="LABEL.buyDate"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.buyDate" tabindex="90" />
					<p class="open_calendar">
						<span>날짜</span>
					</p>
				</div>
			</div>
			<!-- 구입금액 -->
			<div class="field">
				<label><bean:message key="LABEL.buyAmt"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.buyAmt" tabindex="190" styleClass="num"/>
				</div>
			</div>
			<!-- 사용Utility -->
			<!-- Old Eq# -->
			<!-- AS업체명 -->
			<!-- AS담당자 -->
			<!-- AS전화번호 -->
			<!-- 엑셀번호 -->
			<!-- 관리부서 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.dept"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.deptDesc" tabindex="140" />
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 관리자(정) -->
			<div class="field">
				<label><bean:message key="LABEL.mainManager"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.mainMngName" tabindex="150"/>
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			
			<!-- 검교정 작업타입 -->
            <div class="field">
                <label class="check"><bean:message key="LABEL.pmcType"/></label>
                <div class="input_box">
                    <html:text property="maEqToolMstrDetailDTO.pmcTypeDesc" tabindex="155" />
                    <p class="open_spop">
                        <a><span>조회</span></a>
                    </p>
                </div>
            </div>
            
			<!-- 기준측정기여부 -->
			<div class="field">
				<label><bean:message key="LABEL.isStandardEq"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrDetailDTO.isStandardEq" tabindex="160" />
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 관리자(부) -->
			<div class="field">
				<label><bean:message key="LABEL.subManager"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.subMngName" tabindex="170"/>
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- Serial# -->
			<div class="field">
				<label><bean:message key="LABEL.serialNo"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.serialNo" tabindex="190" />
				</div>
			</div>
			<!-- 설비중요도 -->
			<div class="field">
				<label><bean:message key="LABEL.eqGrade"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.eqGradeDesc" tabindex="230" />
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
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
			<!-- 기준측정기 -->
			<div class="field">
				<label><bean:message key="LABEL.baseEquipId"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrDetailDTO.baseEquipDesc" tabindex="40" />
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 측정단위 -->
			<div class="field">
				<label><bean:message key="LABEL.measureUnit"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrDetailDTO.measureUnit" tabindex="240" />
				</div>
			</div>
			<!-- 기계능력 -->
			<div class="field">
				<label><bean:message key="LABEL.capacity"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.capacity" tabindex="240" />
				</div>
			</div>
			<!-- 측정검사장비 -->
			<div class="field">
				<label><bean:message key="LABEL.measureTool"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrDetailDTO.measureTool" tabindex="240" />
				</div>
			</div>
			<!-- 측정형태 -->
			<div class="field">
				<label><bean:message key="LABEL.measureCateg"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrDetailDTO.measureCateg" tabindex="245" />
				</div>
			</div>
			<!-- 측정최소눈금 -->
			<div class="field">
				<label><bean:message key="LABEL.minUnitVal"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrDetailDTO.minUnitVal" tabindex="250" styleClass="num" />
				</div>
			</div>
			<!-- 측정가능 하한치 -->
			<div class="field">
				<label><bean:message key="LABEL.minVal"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrDetailDTO.minVal" tabindex="255" styleClass="num" />
				</div>
			</div>
			<!-- 측정가능 상한값 -->
			<div class="field">
				<label><bean:message key="LABEL.maxVal"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrDetailDTO.maxVal" tabindex="260" styleClass="num" />
				</div>
			</div>
			<!-- 범위 -->
			<div class="field">
				<label><bean:message key="LABEL.measureRange"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrDetailDTO.pmCalibStdTpRange" tabindex="261" />
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 물품분류번호 -->
			<div class="field">
				<label><bean:message key="LABEL.artClsNo"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrDetailDTO.artClsNo" tabindex="270" />
				</div>
			</div>
			<!-- 취득계정 -->
			<div class="field">
				<label><bean:message key="LABEL.acquAccount"/></label>
				<div class="input_box">
					<html:text property="maEqToolMstrDetailDTO.acquAccount" tabindex="280" />
				</div>
			</div>
			<!-- 주기 -->
			<div class="field">
                <label><bean:message key="LABEL.cycleDesc"/></label>
                <div class="datetime_wrap">
                    <div class="input_box">
                        <html:text property="maEqToolMstrDetailDTO.cycle" tabindex="270" styleClass="num"/>
                    </div>
                    <div class="input_box">
                        <html:text property="maEqToolMstrDetailDTO.periodTypeDesc" tabindex="280" />
                        <p class="open_spop">
                            <a>
                            <span>조회</span></a>
                        </p>
                    </div>
                </div>
            </div>
            <!-- 설비분류 -->
			<div class="field">
				<label><bean:message key="LABEL.eqFamily"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.eqFamilyDesc" tabindex="275"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maEqMstrDetailDTO.remark" styleClass="ta50" tabindex="265" />
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>