<%--===========================================================================
자재마스터 - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.part.list.action.MaPtMstrDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>
<%
	List list = (List)request.getAttribute("slideFileList");
%>
<html:html> 
<head>
<!-- 자재마스터 -->
<title><bean:message key='LABEL.partNo' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">// 저장 시 수행되는 action
<!--//

/** 자동완성 변성 */
var partNoAc;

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
        //goTabPage("maPtMstrVendorList");
        //goTabPage("maPtMstrEqPartList");
        //goTabPage("maPtMstrUsedDeptList");
    }
    
    setTitle("maPtMstrDetailDTO.partNo", "maPtMstrDetailDTO.description");
    
    setForUpdate();
    
    setSlideImage();

    partNoAc = new autoC({"maPtMstrDetailDTO.parentPartDesc":"description"});
    partNoAc.setTable("TAPARTS");
    partNoAc.setAcResultMap({
        "maPtMstrDetailDTO.parentPartId":"part_id"
    });
    partNoAc.setKeyName("maPtMstrDetailDTO.parentPartId");
    partNoAc.init();
    
    acSysDesc("maPtMstrDetailDTO.mroTypeDesc","maPtMstrDetailDTO.mroType","MRO_TYPE", true);
    acSysDesc("maPtMstrDetailDTO.isUse","maPtMstrDetailDTO.isUse","IS_USE", true);
    acSysDesc("maPtMstrDetailDTO.partGroupDesc","maPtMstrDetailDTO.partGroup","PART_GROUP", true);
    acSysDesc("maPtMstrDetailDTO.partCategDesc","maPtMstrDetailDTO.partCateg","PART_CATEG", true);
    acSysDesc("maPtMstrDetailDTO.ptAbcClassDesc","maPtMstrDetailDTO.ptAbcClass","PT_ABC_CLASS", true);
    acSysDesc("maPtMstrDetailDTO.periodTypeDesc","maPtMstrDetailDTO.periodType","PERIOD_TYPE", true);
    
    acSysDesc("maPtMstrDetailDTO.isStockControl","maPtMstrDetailDTO.isStockControl","IS_USE", true);
    acSysDesc("maPtMstrDetailDTO.isSerialPart","maPtMstrDetailDTO.isSerialPart","IS_USE", true);
}

function loadSlideImages()
{
	var url = contextPath + "/maPtMstrDetail.do";

    var oldSAction = maPtMstrDetailForm.elements['strutsAction'].value;
    maPtMstrDetailForm.elements['strutsAction'].value = '<%=MaPtMstrDetailAction.PTMSTR_DETAIL_PHOTO%>'

    $.post(url,FormQueryString(maPtMstrDetailForm), function(_data){

    	var jsonObj = JSON.parse(_data);  
		slideImage = new Array()
    	for(var i = 0; jsonObj.length >i ; i++)
    	{
    		slideImage.push(jsonObj[i].FILE_NAME);
    	}
		
		setSlideImage();
    });
    
    maPtMstrDetailForm.elements['strutsAction'].value = oldSAction;
}

function setSlideImage()
{
	 var change_img_time 	= 5000;	
	 var transition_speed	= 300;
	    
	 $('.img_box').find('img').remove();
	 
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
				listItems.eq(i).fadeIn(transition_speed, function(){
					$('.img_prev,.img_next').show();
				});
			});

        };
		
    listItems.not(':first').hide();
    
    //var go = setInterval(changeList, change_img_time);
	 
	$('.img_prev').on("click",function(e){
		//clearInterval(go)

		changeList(-1);
	});
	
	$('.img_next').on("click",function(e){
		//clearInterval(go)

		changeList(1);
	});
}

/**
 * 입력
 */
function goInput()
{
	sequenceNextVal('SQAPART_ID');
    maPtMstrDetailForm.elements['maPtMstrDetailDTO.isUse'].value = 'Y';
    maPtMstrDetailForm.elements['maPtMstrDetailDTO.partCateg'].value = 'SPPT';
    maPtMstrDetailForm.elements['maPtMstrDetailDTO.partCategDesc'].value = 'SPPT';
    
    maPtMstrDetailForm.elements['maPtMstrDetailDTO.isSerialPart'].value = 'N';
    maPtMstrDetailForm.elements['maPtMstrDetailDTO.isStockControl'].value = 'Y';
    
	valSysDir('maPtMstrDetailDTO.partCateg', 'maPtMstrDetailDTO.partCategDesc', 'PART_CATEG', true);
}

/**
 * 수정
 */
function goUpdate()
{
    //수정시 등록유형과 등록id readonly설정 
    maPtMstrDetailForm.elements['maPtMstrDetailDTO.partNo'].readOnly = true;
    document.getElementById("partNoDiv").className = "input_read"; 
}

function setSequenceVal(sequenceVal)
{
	maPtMstrDetailForm.elements['maPtMstrDetailDTO.partId'].value = sequenceVal;
    maPtMstrDetailForm.elements['maPtMstrCommonDTO.partId'].value = sequenceVal;
	maPtMstrDetailForm.elements['maPtMstrDetailDTO.partNo'].value = sequenceVal;
    
    //goTabPage("maPtMstrVendorList");
    //goTabPage("maPtMstrEqPartList");
    //goTabPage("maPtMstrUsedDeptList");
}

/**
 * partNo 세팅
 */
function setNoVal(nextNo){
	 maPtMstrDetailForm.elements['maPtMstrDetailDTO.partNo'].value = nextNo;
}

function goOpen(pageId)
{
    goTabPage(pageId);
}

function goTabPage(pageId)
{
    var form = document.maPtMstrDetailForm;
    
    if(pageId == "maDocLibList" || pageId == "maPtDocLibList")
    {   
    	maPtMstrDetailForm.elements['maDocLibCommonDTO.objectId'].value = maPtMstrDetailForm.elements['maPtMstrCommonDTO.partId'].value;
    	maPtMstrDetailForm.elements['maDocLibCommonDTO.objectType'].value = "PTMSTR";  //PTMSTR
    	maPtMstrDetailForm.elements['maDocLibCommonDTO.securGrade'].value = "3";  // 3등급 기본세팅 
    	maPtMstrDetailForm.elements['maDocLibCommonDTO.description'].value = maPtMstrDetailForm.elements['maPtMstrDetailDTO.description'].value;  
        goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
    }
    else
    goCommonTabPage(form, '' , pageId);
}

/**
 * Attach Images
 */
function goPhoto()
{
	var url =  contextPath + "/maDocImgPopList.do";
    
    var param = "strutsAction=" + '<%=MaPtMstrDetailAction.BASE_QUICK_SEARCH%>' +
                "&" + "maDocImgCommonDTO.objectId=" +maPtMstrDetailForm.elements['maPtMstrCommonDTO.partId'].value +
                "&" + "maDocImgCommonDTO.objectType=PTMSTR"+
                "&" + "maDocImgCommonDTO.description="+ maPtMstrDetailForm.elements['maPtMstrDetailDTO.description'].value +
                "&" + "isDecoratorName=popupPage";
    
    openLayerPopup("maDocImgList", param);	
}

/**
 * partNo 중복 체크
 */
function varPartNo()
{
	isValid = 0;
	if(maPtMstrDetailForm.strutsAction.value == '0')
	{
		var actionUrl = contextPath + "/maPtMstrDetail.do";
		var param =  "&strutsAction=" + '<%= MaPtMstrDetailAction.PTMSTR_DETAIL_CHECK %>'
				  +  "&" + FormQueryString(maPtMstrDetailForm);
		XMLHttpPostVal(actionUrl, param, 'setValidDirType');
	}
}

/**
 * varPartNo()실행 후 호출
 */
var isValid = 0;
function setValidDirType(ajaxXmlDoc)
{
    isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
    
    if(isValid != '0')
    {
        maPtMstrDetailForm.elements['maPtMstrDetailDTO.partNo'].value = '';
        maPtMstrDetailForm.elements['maPtMstrDetailDTO.partNo'].focus();
        
        // 중복되었습니다.
        alertMessage1("<bean:message key='MESSAGE.MSG0009' />");
    }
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
    
    //fullDesc set
    maPtMstrDetailForm.elements['maPtMstrDetailDTO.fullDesc'].value = maPtMstrDetailForm.elements['maPtMstrDetailDTO.partNo'].value
																     + "," 
																     + maPtMstrDetailForm.elements['maPtMstrDetailDTO.description'].value
                                                                     + ","
                                                                     + maPtMstrDetailForm.elements['maPtMstrDetailDTO.ptSize'].value
                                                                     + ","
                                                                     + maPtMstrDetailForm.elements['maPtMstrDetailDTO.maker'].value
                                                                     + ","
                                                                     + maPtMstrDetailForm.elements['maPtMstrDetailDTO.vendorPtCode'].value;
    
    //strutsAction 셋팅.
    if(ckCreate(currentPageId)) maPtMstrDetailForm.strutsAction.value = "<%=MaPtMstrDetailAction.PTMSTR_DETAIL_INPUT%>";
    else maPtMstrDetailForm.strutsAction.value = '<%=MaPtMstrDetailAction.PTMSTR_DETAIL_UPDATE%>';
    
    var actionUrl = contextPath + "/maPtMstrDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(maPtMstrDetailForm), 'afterSave');
}

/**
 * 저장후 호출
 */
 function afterSave(ajaxXmlDoc)
 {
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     maPtMstrDetailForm.elements['maPtMstrCommonDTO.partId'].value = maPtMstrDetailForm.elements['maPtMstrDetailDTO.partId'].value;
     if (parent.findGridRow)	parent.findGridRow(maPtMstrDetailForm.elements['maPtMstrCommonDTO.partId'].value);
     getTopPage().afterSaveAll(currentPageId);
     
     goUpdate();
     setTitle("maPtMstrDetailDTO.partNo", "maPtMstrDetailDTO.description");
     
 }

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

	<html:form action="/maPtMstrDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maPtMstrCommonDTO.compNo" />
	<html:hidden property="maPtMstrCommonDTO.partId" />
    <html:hidden property="maPtMstrDetailDTO.partId" />
    <html:hidden property="maPtMstrDetailDTO.plfType" />
    <html:hidden property="maPtMstrDetailDTO.plfTypeDesc" />
    <html:hidden property="maPtMstrDetailDTO.mroType" />
    <html:hidden property="maPtMstrDetailDTO.fullDesc" />
    <html:hidden property="maPtMstrDetailDTO.ptAbcClass" />
    <html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
    <html:hidden property="maDocLibCommonDTO.objectType" />
    <html:hidden property="maDocLibCommonDTO.securGrade" />
    <html:hidden property="maDocLibCommonDTO.description" />
    <html:hidden property="maPtMstrDetailDTO.partGroup" />
    <html:hidden property="maPtMstrDetailDTO.partCateg" />
    <html:hidden property="maPtMstrDetailDTO.partCategDesc" />
    <html:hidden property="maPtMstrDetailDTO.periodType" />
    <html:hidden property="maPtMstrDetailDTO.parentPartId" />
    
    <div class="article_box" id="detailBox">
        <div class="form_box">
        	 <div class="field">
        	 	<label class="check"><bean:message key="LABEL.partNo"/></label>
        	 	<div id="partNoDiv" class="input_read">
        	 		<html:text property="maPtMstrDetailDTO.partNo" tabindex="10" readonly="true"/>
        	 	</div>
        	 </div>
        	 <!-- 사진 -->
             <div class="field_img" >
				<label><bean:message key="LABEL.photo"/></label>
				<div class="img_box"  name="maPtMstrDetailDTO.imgslide">
					<div class="function_box manual"><div class="fb_group1"><a class="b_photo"></a></div> </div>
					<div class="img_prev">
						<a></a>
					</div>
					<div class="img_next">
						<a></a>
					</div>
					
				</div>
             </div>
             <!-- 대표부품 -->
             <div class="field">
        	 	<label><bean:message key="LABEL.parentPart"/></label>
        	 	<div class="input_box">
 					<html:text property="maPtMstrDetailDTO.parentPartDesc" tabindex="15"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
        	 	</div>
        	 </div>
        	 <div class="field">
        	 	<label class="check"><bean:message key="LABEL.partDesc"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtMstrDetailDTO.description" tabindex="20"/>
        	 	</div>
        	 </div>
        	 <div class="field">
        	 	<label><bean:message key="LABEL.ptSize"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtMstrDetailDTO.ptSize" tabindex="30"/>
        	 	</div>
        	 </div>
        	 <div class="field">
        	 	<label><bean:message key="LABEL.maker"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtMstrDetailDTO.maker" tabindex="40"/>
        	 	</div>
        	 </div>
        	 <div class="field">
        	 	<label><bean:message key="LABEL.model"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtMstrDetailDTO.model" tabindex="50"/>
        	 	</div>
        	 </div>
        	 <div class="field">
        	 	<label><bean:message key="LABEL.seller"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtMstrDetailDTO.seller" tabindex="60"/>
        	 	</div>
        	 </div>
        	 <div class="field">
        	 	<label><bean:message key="LABEL.lastPrice"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtMstrDetailDTO.lastPrice" tabindex="70"  styleClass="num"/>
        	 	</div>
        	 </div>
        	 <div class="field">
        	 	<label><bean:message key="LABEL.leadTime"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtMstrDetailDTO.leadTime" tabindex="90"/>
        	 	</div>
        	 </div>
        	 <div class="field">
        	 	<label><bean:message key="LABEL.ptUsage"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtMstrDetailDTO.usage" tabindex="100"/>
        	 	</div>
        	 </div>
        	 <div class="field">
                <label><bean:message key="LABEL.isUse"/></label>
                <div class="input_box">
                    <html:text property="maPtMstrDetailDTO.isUse" tabindex="110"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
                </div>
             </div>
             <div class="field">
        	 	<label><bean:message key="LABEL.mroType"/></label>
        	 	<div class="input_box">
 					<html:text property="maPtMstrDetailDTO.mroTypeDesc" tabindex="120"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
        	 	</div>
        	 </div>
        	 <div class="field">
        	 	<label><bean:message key="LABEL.isSerialPart"/></label>
        	 	<div class="input_box">
 					<html:text property="maPtMstrDetailDTO.isSerialPart" tabindex="120"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
        	 	</div>
        	 </div>
        	 <div class="field">
        	 	<label><bean:message key="LABEL.isStockControl"/></label>
        	 	<div class="input_box">
 					<html:text property="maPtMstrDetailDTO.isStockControl" tabindex="120"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
        	 	</div>
        	 </div>
        	 
        	 <div class="field">
                <label><bean:message key="LABEL.replaceCycle"/></label>
                <div class="datetime_wrap">
                    <div class="input_box">
                        <html:text property="maPtMstrDetailDTO.cycle" tabindex="125" styleClass="num"/>
                    </div>
                    <div class="input_box">
                        <html:text property="maPtMstrDetailDTO.periodTypeDesc" tabindex="126" />
                        <p class="open_spop">
                            <a>
                            <span>조회</span></a>
                        </p>
                    </div>
                </div>
            </div>
        	 <div class="field">
        	 	<label><bean:message key="LABEL.kind"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtMstrDetailDTO.kind" tabindex="130"/>
        	 	</div>
        	 </div>
        	 <div class="field">
        	 	<label><bean:message key="LABEL.varClass"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtMstrDetailDTO.varClass" tabindex="140"/>
        	 	</div>
        	 </div>
        	 <div class="field">
        	 	<label><bean:message key="LABEL.partGroup"/></label>
        	 	<div class="input_box">
 					<html:text property="maPtMstrDetailDTO.partGroupDesc" tabindex="150"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
        	 	</div>
        	 </div>
        	 <div class="field">
        	 	<label><bean:message key="LABEL.vendorPtCode"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtMstrDetailDTO.vendorPtCode" tabindex="160"/>
        	 	</div>
        	 </div>
        	 
        	 <div class="field">
        	 	<label><bean:message key="LABEL.ptAbcClass"/></label>
        	 	<div class="input_box">
 					<html:text property="maPtMstrDetailDTO.ptAbcClassDesc" tabindex="175"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
        	 	</div>
        	 </div>
        	 <div class="field">
        	 	<label><bean:message key="LABEL.lastGrDate"/></label>
        	 	<div  class="input_read">
        	 		<html:text property="maPtMstrDetailDTO.lastGrDate" tabindex="180" readonly="true"/>
        	 	</div>
        	 </div>
        	 <div class="field">
        	 	<label><bean:message key="LABEL.lastIssDate"/></label>
        	 	<div  class="input_read">
        	 		<html:text property="maPtMstrDetailDTO.lastIssDate" tabindex="190" readonly="true"/>
        	 	</div>
        	 </div>
        	 <!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maPtMstrDetailDTO.remark" styleClass="ta50" tabindex="200" />
				</div>
			</div>
        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->
</html:form>
            
</body>
</html:html>