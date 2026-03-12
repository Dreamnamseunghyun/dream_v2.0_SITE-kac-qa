<%--===========================================================================
설비마스터 - 상세
author  kim21017
version $Id: maEqMstrMoldDetail.jsp,v 1.0 2015/12/04 04:13:54 kim21017 Exp $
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
<%@ page import="dream.asset.list.action.MaEqMstrMoldDetailAction"%>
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
/** 자동완성 변수  */
var eqLocDescAc;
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
	var url = contextPath + "/maEqMstrMoldDetail.do";

    var oldSAction = maEqMstrMoldDetailForm.elements['strutsAction'].value;
    maEqMstrMoldDetailForm.elements['strutsAction'].value = '<%=MaEqMstrMoldDetailAction.EQ_MSTR_DETAIL_PHOTO%>'

    $.post(url,FormQueryString(maEqMstrMoldDetailForm), function(_data){

    	var jsonObj = JSON.parse(_data);  
		slideImage = new Array()
    	for(var i = 0; jsonObj.length >i ; i++)
    	{
    		slideImage.push(jsonObj[i].FILE_NAME);
    	}
		
		setSlideImage();
    });
    
    maEqMstrMoldDetailForm.elements['strutsAction'].value = oldSAction;
}

/**
 * Attach Images
 */
function goPhoto()
{
	var url =  contextPath + "/maDocImgPopList.do";
    
    var param = "strutsAction=" + '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' +
                "&" + "maDocImgCommonDTO.objectId=" + maEqMstrMoldDetailForm.elements['maEqMstrCommonDTO.equipId'].value +
                "&" + "maDocImgCommonDTO.objectType=EQMSTR"+
                "&" + "maDocImgCommonDTO.description="+ maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.equipDesc'].value +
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
		$('.img_box').append("<img src='"+contextPath+"/imgSlide/"+slideImage[i]+"' name='photo"+i+"' onerror="+onError+">");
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
	var revStatus = maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.revisionStatusId'].value;
	var objId = maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.equipId'].value;
	var objNo = maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.itemNo'].value;
	var revhistId = maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.revisionhistId'].value;
 
	revCompleted(revStatus, objId, objNo, revhistId, "ASSET");
}

function afterRevcompleted(ajaxXmlDoc)
{
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	
	//조회후 선택!
	if(parent.findGridRow) parent.findGridRow(maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.equipId'].value);
	if(parent.goTabPage) parent.goTabPage(currentPageId);
}

/**
 * 개정
 */ 
function goRevision()
{
	var revhistId = maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.revisionhistId'].value;
	var desc = maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.equipDesc'].value;
	
	openRev("assetListRevision", revhistId, desc, currentPageId);
}

function goRevisionhistory()
{
	openRevHistory(maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.equipId'].value, maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.itemNo'].value);
}

function goInput()
{
	sequenceNextVal('SQAEQUIP_ID');
	//PDF 보이기.
	$(".b_pdf").css("display","none");
// 	maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.isLawEq'].value = 'Y';
	maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.deptId'].value    = "<%=user.getDeptId()%>";
	maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.deptDesc'].value  = "<%=user.getDeptDesc()%>";
	//설비상태 = RUN - 운영
	maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.eqStatusDesc'].value = "R"; 
	valSysDir('maEqMstrDetailDTO.eqStatusId', 'maEqMstrDetailDTO.eqStatusDesc', 'EQ_STATUS', true);

}

function setSequenceVal(sequenceVal)
{
	//TAEQUIPMENT테이블의 다음 item_no 번호를 가져온다.
	noNextVal('TAEQUIPMENT','item_no');
	maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.equipId'].value = sequenceVal;
	maEqMstrMoldDetailForm.elements['maEqMstrCommonDTO.equipId'].value = sequenceVal;

	//goTabPage("maEqMstrSpecList");
}
function afterAutoCmpt(code)
{
		if(code=="maEqMstrDetailDTO.eqLocDesc")
		{
			if("Y"!=maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.eqLocType'].value){
				alertMessage1("<bean:message key='MESSAGE.MSG0060'/>");
				maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.eqLocType'].value = "";
				maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.eqLocId'].value = "";
				maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.eqLocDesc'].value = "";
			}
		}
}
/**
 * eqLocNo 세팅
 */
 function setNoVal(nextNo){
	 maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.itemNo'].value = nextNo;
}

function goOpen(pageId)
{
	goTabPage(pageId);
}
	
function goTabPage(pageId)
{
	var form = document.maEqMstrMoldDetailForm;

	if(pageId == "maDocLibList" || pageId == "maEqDocLibList")
	{	
		maEqMstrMoldDetailForm.elements['maDocLibCommonDTO.objectId'].value = maEqMstrMoldDetailForm.elements['maEqMstrCommonDTO.equipId'].value;
		maEqMstrMoldDetailForm.elements['maDocLibCommonDTO.objectType'].value = "EQMSTR";  //EQMSTR docDesc
		maEqMstrMoldDetailForm.elements['maDocLibCommonDTO.description'].value = maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.equipDesc'].value;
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
	if(ckCreate(currentPageId)) maEqMstrMoldDetailForm.strutsAction.value = '<%=MaEqMstrMoldDetailAction.EQ_MSTR_DETAIL_INPUT%>';
	else maEqMstrMoldDetailForm.strutsAction.value = '<%=MaEqMstrMoldDetailAction.EQ_MSTR_DETAIL_UPDATE%>';
	
	var actionUrl = contextPath + "/maEqMstrMoldDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maEqMstrMoldDetailForm), 'afterSave');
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
	maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.equipId'].value = maEqMstrMoldDetailForm.elements['maEqMstrCommonDTO.equipId'].value;
	//parent.goSearch();
	if (parent.findGridRow)	parent.findGridRow(maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.equipId'].value);
	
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
    var param = "strutsAction="+strutsVal+"&maEqMstrHistListDTO.equipId="+maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.equipId'].value+
    				"&maEqMstrHistListDTO.equipDesc="+maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.itemNo'].value;
    openLayerPopup("maEqMstrHistList", param);

 }
 
 /**
 * Print 버튼 클릭
 */
function goPrint()
{
	
	var url   = contextPath + "/maEqMstrMoldDetail.do";
	var param = "maEqMstrDetailDTO.equipId="+ maEqMstrMoldDetailForm.elements['maEqMstrDetailDTO.equipId'].value;
	
	openPrintView(url, param);
}
 
 function goPdf(){
	 goPrint();
 }
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maEqMstrMoldDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maEqMstrCommonDTO.equipId" />
	<html:hidden property="maEqMstrDetailDTO.equipId" />
	<html:hidden property="maEqMstrDetailDTO.eqLocId" />
	<html:hidden property="maEqMstrDetailDTO.eqCtgId" />
	<html:hidden property="maEqMstrDetailDTO.eqStatusId" />
	<html:hidden property="maEqMstrDetailDTO.plfTypeId" />
	<html:hidden property="maEqMstrDetailDTO.deptId" />
	<html:hidden property="maEqMstrDetailDTO.mainMngId" />
	<html:hidden property="maEqMstrDetailDTO.subMngId" />
	<html:hidden property="maEqMstrDetailDTO.isLawEq" />
	<html:hidden property="maEqMstrDetailDTO.plfTypeDesc" />
	<html:hidden property="maEqMstrDetailDTO.utilCapa" />
	<html:hidden property="maEqMstrDetailDTO.capacity" />
	<html:hidden property="maEqMstrDetailDTO.deptCateg" value="OG" />
	<html:hidden property="maEqMstrDetailDTO.eqLocType" />
	<html:hidden property="maEqMstrDetailDTO.revisionhistId" />
	<html:hidden property="maEqMstrDetailDTO.revisionStatusId" />
	<html:hidden property="maEqMstrDetailDTO.isLastVersion" />
	
 	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.description" />
 	
	<div class="article_box">
		<div class="form_box">
			<!-- 사진 -->
			<div class="field_img">
				<label>사진</label>
				<div class="img_box">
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
			<!-- 기존금형번호 -->
			<div class="field">
				<label><bean:message key="LABEL.oldMoldNo"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.oldEqNo" tabindex="175" />
				</div>
			</div>
			<!-- 설비명 -->
			<div class="field">
				<label  class="check"><bean:message key="LABEL.equipName"/></label>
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
					<html:text property="maEqMstrDetailDTO.eqCtgDesc" tabindex="40" 
							onblur="valEqCtgFullDesc('maEqMstrDetailDTO.eqCtgId', 'maEqMstrDetailDTO.eqCtgDesc',true);"/>
					<p class="open_spop">
						<a href="javascript:lovEqCtg('maEqMstrDetailDTO.eqCtgId', 'maEqMstrDetailDTO.eqCtgDesc');">
							<span>조회</span>
						</a>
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
					<html:text property="maEqMstrDetailDTO.eqStatusDesc" tabindex="70" 
						onblur="valSysDir('maEqMstrDetailDTO.eqStatusId', 'maEqMstrDetailDTO.eqStatusDesc', 'EQ_STATUS', true);"/>
					<p class="open_spop"><a href="javascript:lovSysDir('maEqMstrDetailDTO.eqStatusId', 'maEqMstrDetailDTO.eqStatusDesc','EQ_STATUS');"><span>조회</span></a></p>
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
			<!-- 구매금액 -->
			<div class="field">
				<label><bean:message key="LABEL.buyAmt"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.buyAmt" tabindex="130" styleClass="num"/>
				</div>
			</div>
			<!-- 관리부서 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.dept"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.deptDesc" tabindex="140"
						onblur="valDeptDesc('maEqMstrDetailDTO.deptId','','maEqMstrDetailDTO.deptDesc', true,'maEqMstrDetailDTO.deptCateg');"/>
					<p class="open_spop"><a href="javascript:lovDept('maEqMstrDetailDTO.deptId', '', 'maEqMstrDetailDTO.deptDesc','','OG');"><span>조회</span></a></p>
				</div>
			</div>
			<!-- 관리자(정) -->
			<div class="field">
				<label><bean:message key="LABEL.mainManager"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.mainMngName" tabindex="150"
						onblur="valEmpName('maEqMstrDetailDTO.mainMngId', '', 'maEqMstrDetailDTO.mainMngName',true);"/>
					<p class="open_spop"><a href="javascript:lovEmp('maEqMstrDetailDTO.mainMngId', '', 'maEqMstrDetailDTO.mainMngName');"><span>조회</span></a></p>
				</div>
			</div>
			
			<!-- 관리자(부) -->
			<div class="field">
				<label><bean:message key="LABEL.subManager"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.subMngName" tabindex="170"
						onblur="valEmpName('maEqMstrDetailDTO.subMngId', '' ,'maEqMstrDetailDTO.subMngName', true);"/>
					<p class="open_spop"><a href="javascript:lovEmp('maEqMstrDetailDTO.subMngId', '', 'maEqMstrDetailDTO.subMngName');"><span>조회</span></a></p>
				</div>
			</div>
			<!-- Cavity -->
			<div class="field">
				<label><bean:message key="LABEL.cavity"/></label>
				<div class="input_box">
					<html:text property="maEqMstrMoldDetailDTO.cavity" tabindex="175" />
				</div>
			</div>
			<!-- 사용처 -->
			<div class="field">
				<label><bean:message key="LABEL.storage"/></label>
				<div class="input_box">
					<html:text property="maEqMstrMoldDetailDTO.storage" tabindex="180" />
				</div>
			</div>
			<!-- 금형벌수 -->
			<div class="field">
				<label><bean:message key="LABEL.setCnt"/></label>
				<div class="input_box">
					<html:text property="maEqMstrMoldDetailDTO.setCnt" tabindex="190" styleClass="num"/>
				</div>
			</div>
			<!-- 일생산량 -->
			<div class="field">
				<label><bean:message key="LABEL.dailyOutPut"/></label>
				<div class="input_box">
					<html:text property="maEqMstrMoldDetailDTO.outPut" tabindex="200" styleClass="num"/>
				</div>
			</div>
			<!-- 소유권 -->
			<div class="field">
				<label><bean:message key="LABEL.ownerShip"/></label>
				<div class="input_box">
					<html:text property="maEqMstrMoldDetailDTO.ownerShip" tabindex="210" />
				</div>
			</div>
			<!--매각/폐기유무 -->
			<div class="field">
				<label><bean:message key="LABEL.isDisUse"/></label>
				<div class="input_box">
					<html:text property="maEqMstrMoldDetailDTO.isDisUse" tabindex="220"
						onblur="valYn('maEqMstrMoldDetailDTO.isDisUse', true);"/>
					<p class="open_spop">
						<a href="javascript:lovTable('maEqMstrMoldDetailDTO.isDisUse', 'maEqMstrMoldDetailDTO.isDisUse','YN');">
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 매각/폐기일자 -->
			<div class="field">
				<label><bean:message key="LABEL.disUseDate"/></label>
				<div class="input_box">
					<html:text property="maEqMstrMoldDetailDTO.disUseDate" tabindex="230" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 매각금액 -->
			<div class="field">
				<label><bean:message key="LABEL.disUseAmt"/></label>
				<div class="input_box">
					<html:text property="maEqMstrMoldDetailDTO.disUseAmt" tabindex="240" styleClass="num"/>
				</div>
			</div>
			<!-- 매각업체 -->
			<div class="field">
				<label><bean:message key="LABEL.disUseVendor"/></label>
				<div class="input_box">
					<html:text property="maEqMstrMoldDetailDTO.disUseVendor" tabindex="250" />
				</div>
			</div>
			<!-- 사용기간 -->
			<div class="field">
				<label><bean:message key="LABEL.usePeriod"/></label>
				<div class="input_box">
					<html:text property="maEqMstrMoldDetailDTO.usePeriod" tabindex="260" styleClass="num"/>
				</div>
			</div>
			
			
			
			
			
			
			
			<!-- 정렬순서 -->
			<div class="field">
				<label><bean:message key="LABEL.ordNo"/></label>
				<div class="input_box">
					<html:text property="maEqMstrDetailDTO.ordNo" tabindex="270" />
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maEqMstrDetailDTO.remark" styleClass="ta50" tabindex="280" />
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>