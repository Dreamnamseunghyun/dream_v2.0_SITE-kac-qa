<%--===========================================================================
자재출고확정 - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.part.iss.wo.action.MaPtIssDetailAction"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html> 
<head>
<!-- 자재출고확정 -->
<title><bean:message key='LABEL.partNo' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
<!--//
/** 자동완성 변성 */
var partNoAc;
var woNoAc;
var partGradeAc;
var wareHouseAc;
var partId,ptStock;
var bwartAc,eqLocDescAc;


function loadPage() 
{ 	
    if(ckCreate(currentPageId)) goInput();
    else{
    	//goTabPage("partIssWoItemList");
    	setPtIssTitle();
    	goUpdate();
    }
    
    setForUpdate();
    
    partNoAc = new autoC({"maPtIssDetailDTO.partNo":"part_no"});
    partNoAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo,
 	   "part_categ":"SPPT"
 	   });
    partNoAc.setTable("TAPARTS");
    partNoAc.setAcResultMap({
        "maPtIssDetailDTO.partId":"part_id"
        ,"maPtIssDetailDTO.partDesc":"full_desc"
        ,"maPtIssDetailDTO.isSerial":"is_serial_part"
        ,"maPtIssDetailDTO.parentPart":"parentPart"
    });
    partNoAc.setKeyName("maPtIssDetailDTO.partId");
    partNoAc.init();
   
    woNoAc = new autoC({"maPtIssDetailDTO.woNo":"woNo"});
    woNoAc.setTable("TAWORKORDER");
    woNoAc.setAcConditionMap({
 	   "wo_status":"C" 	   
 	   });
    woNoAc.setAcResultMap({
        "maPtIssDetailDTO.wkorId":"wkorId"
        ,"maPtIssDetailDTO.woDesc":"woDesc"
 		,"maPtIssDetailDTO.woStatusDesc":"woStatusDesc"  //결과 Map에 같은 input name이 존재하면 결과 Map의 column값으로 세팅
 		,"maPtIssDetailDTO.eqLocDesc":"eqLocDesc"
 		,"maPtIssDetailDTO.equipDesc" :"equipDesc"
    }); 
    woNoAc.setKeyName("maPtIssDetailDTO.wkorId"); 
    woNoAc.init();
    
    acSysDesc("maPtIssDetailDTO.partGradeDesc","maPtIssDetailDTO.partGrade","PART_GRADE",true);
    
    wareHouseAc = new autoC({"maPtIssDetailDTO.wname":"wname"});
    wareHouseAc.setTable("TAWAREHOUSE");
    wareHouseAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"wh_categ":"PART"
  	   });
    wareHouseAc.setKeyName("maPtIssDetailDTO.wcodeId");
    wareHouseAc.setAcResultMap({
        "maPtIssDetailDTO.wcodeId":"wcode_id"
    });
    wareHouseAc.init();

    ptStock = new autoC({"maPtIssDetailDTO.chargDesc":"chargDesc"});
    ptStock.setTable("TAPTSTOCK");
    ptStock.setAcDConditionMap({
    	"wcode_id":"maPtIssDetailDTO.wcodeId",
    	"part_id":"maPtIssDetailDTO.partId"
  	   });
    ptStock.setKeyName("maPtIssDetailDTO.charg");
    ptStock.setAcResultMap({
        "maPtIssDetailDTO.stockQty":"stockQty"
        ,"maPtIssDetailDTO.charg":"charg"
        ,"maPtIssDetailDTO.partNo":"partNo"
        ,"maPtIssDetailDTO.partDesc":"partDesc"
        ,"maPtIssDetailDTO.partGrade":"partGrade"
        ,"maPtIssDetailDTO.partGradeDesc":"partGradeDesc"
        ,"maPtIssDetailDTO.wcodeId":"wcode_id"
        ,"maPtIssDetailDTO.wname":"description"
        ,"maPtIssDetailDTO.partId":"part_id"
    }); 
    ptStock.init();//maPtIssDetailDTO.bwartCodeDesc

    eqLocDescAc = new autoC({"maPtIssDetailDTO.eqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setKeyName("maPtIssDetailDTO.eqlocId");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setAcResultMap({
        "maPtIssDetailDTO.eqlocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    bwartAc = acSysDesc("maPtIssDetailDTO.bwartCodeDesc","maPtIssDetailDTO.bwartCode","BWART_CODE",true);

    checkSerial();
    
    chkStatus();
    
    //checkPartGrade();
}

function checkGrade()
{
	var isSerialPart = maPtIssDetailForm.elements['maPtIssDetailDTO.isSerial'].value;
    
	if(maPtIssDetailForm.elements['maPtIssDetailDTO.partGrade'].value=="R")
	{
		$('.REC').find('label').removeClass("check");
		$('.REC').find('input').val('');
		$('.REC').hide();
		
		maPtIssDetailForm.elements['maPtIssDetailDTO.wcodeId'].value ="";
		maPtIssDetailForm.elements['maPtIssDetailDTO.charg'].value ="";
		maPtIssDetailForm.elements['maPtIssDetailDTO.bwartCode'].value ="";

		$('#partIssWoRecList_tabList').show();
	}
	else
	{
		$('.REC').find('label').addClass("check");
		$('.REC').show();
		
		$('#partIssWoRecList_tabList').hide();
	}
	
	if(isSerialPart == "Y")
	{
		$('#partIssWoRecList_tabList').show();
		resizeTabFrame();
	} 
}

function goOpen(pageId)
{
    goTabPage(pageId);
}

function goTabPage(pageId)
{	
	maPtIssDetailForm.elements['maPtIssCommonDTO.partId'].value = maPtIssDetailForm.elements['maPtIssDetailDTO.partId'].value;
	
    var form = document.maPtIssDetailForm;
    goCommonTabPage(form, '' , pageId);
    
}


/**
 * Check Status 
 */
function chkStatus()
{
	var ptissStatus = maPtIssDetailForm.elements['maPtIssDetailDTO.ptissStatus'].value;
	
	 //완료!
	if(ptissStatus=="C")
	{
		showBtn("CANCELISS");
		setDisableAll();
		
	    //출고취소버튼 살리기
		//setTimeout("$('.b_canceliss').show();",200);
	}
	else{
		
		setEnableAll();
		hideBtn("CANCELISS");
		
		//출고취소버튼 죽임
		//$('.b_canceliss').hide();
	}
}

function setPtIssTitle()
{
    setTitle("maPtIssDetailDTO.partNo");
}

/*
 * serial Check
 */
function checkSerial()
{
	checkGrade();
	 
    var isSerialPart = maPtIssDetailForm.elements['maPtIssDetailDTO.isSerial'].value;
    
    if(isSerialPart == "Y") 
    {
    	maPtIssDetailForm.elements['maPtIssDetailDTO.wcodeId'].value ="";
    	
    	$('.SERIAL').find('label').removeClass('check');
    	$('.SERIAL').hide();
    	
    	$('.SERIAL_S').find('label').addClass('check');
    	$('.SERIAL_S').show();
    	
        $('#partIssWoItemList_tabList').show();
        var ifm = getParentIframe("partIssWoItemList");
        if(typeof ifm.goSearch == "function"){
        	ifm.goSearch();
        }
        //보이게 해주세요.
        resizeTabFrame();
    }
    else
    {
    	$('.SERIAL').find('label').addClass('check');
    	$('.SERIAL').show();
    	
        //안 보이게 해주세요.
        $('#partIssWoItemList_tabList').hide();
        resizeTabFrame();
        
        checkGrade();
    }
 
}


/**
 * 입력
 */
function goInput()
{
	sequenceNextVal('SQAPTISSLIST_ID');
    //maPtIssDetailForm.elements['maPtIssDetailDTO.partGrade'].value = 'A';
}

function setSequenceVal(sequenceVal)
{
	maPtIssDetailForm.elements['maPtIssDetailDTO.ptisslistId'].value = sequenceVal;
	maPtIssDetailForm.elements['maPtIssCommonDTO.ptisslistId'].value = sequenceVal;
}

function afterAutoCmpt(code)
{
	//자재 lov 를 선택 했을때만 실행
	if(code=='maPtIssDetailDTO.partNo')
    { 
		checkSerial();
		//var partId = maPtIssDetailForm.elements['maPtIssDetailDTO.partId'].value;
		//getParentIframe("partIssWoRecList", this).find('[name="maPtIssCommonDTO.partId"]').val(partId);
	}
	else if(code== "maPtIssDetailDTO.partGradeDesc")
	{
		
		
		checkPartGrade();
		
		maPtIssDetailForm.elements['maPtIssDetailDTO.charg'].value = "";
		maPtIssDetailForm.elements['maPtIssDetailDTO.chargDesc'].value = "";
	}
    
	getStockQty();
	
	checkSerial();
}


function getStockQty()
{
	var partId = maPtIssDetailForm.elements['maPtIssDetailDTO.partId'].value;

	if(partId == "") return;

	var url = contextPath + "/maPtIssDetail.do";
	var oldStAct = maPtIssDetailForm.elements['strutsAction'].value;
	
	maPtIssDetailForm.elements['strutsAction'].value = '<%=MaPtIssDetailAction.PTISS_STOCK %>'

	$.post(url,FormQueryString(maPtIssDetailForm), function(_data){

    	var jsonObj = JSON.parse(_data);  
    	maPtIssDetailForm.elements['maPtIssDetailDTO.stockQty'].value = jsonObj.STOCKQTY;
    	
    	maPtIssDetailForm.elements['strutsAction'].value= oldStAct;
    });
}

function checkPartGrade()
{
	if(maPtIssDetailForm.elements['maPtIssDetailDTO.partGrade'].value == "C" || maPtIssDetailForm.elements['maPtIssDetailDTO.partGrade'].value == "B")
	{
		var sysCode = acSysCode("maPtIssDetailDTO.bwartCode","maPtIssDetailDTO.bwartCodeDesc","BWART_CODE");
		
		//부외예비품
		if("B" == maPtIssDetailForm.elements['maPtIssDetailDTO.partGrade'].value) 
		{
			maPtIssDetailForm.elements['maPtIssDetailDTO.bwartCode'].value = "981";
			sysCode.exec();
		}//비용재고는 이동유형이 정해져 있다. 
		else if("C" == maPtIssDetailForm.elements['maPtIssDetailDTO.partGrade'].value)
		{
			maPtIssDetailForm.elements['maPtIssDetailDTO.bwartCode'].value = "983";
			sysCode.exec();
		}
	}
	else
	{
		maPtIssDetailForm.elements['maPtIssDetailDTO.bwartCodeDesc'].value = "";
		maPtIssDetailForm.elements['maPtIssDetailDTO.bwartCode'].value = "";
	}
}

/**
 * 수정
 */
function goUpdate()
{
	//$('input[name="maPtIssDetailDTO.woNo"]').parents('.field').hide();
	setDisable($('input[name="maPtIssDetailDTO.woNo"]').parents('.field'));
	
	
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
    
    var issueQty = maPtIssDetailForm.elements['maPtIssDetailDTO.issueQty'].value;
    if(issueQty == "" || parseFloat(issueQty) == 0 )
    {
    	alertMessage1("<bean:message key='LABEL.useQty'/>"+"<bean:message key='MESSAGE.MSG0013' />");
    	return;
    }
    
    //strutsAction 셋팅.
    if(ckCreate(currentPageId)) maPtIssDetailForm.strutsAction.value = "<%=MaPtIssDetailAction.PTISS_DETAIL_INPUT%>";
    else maPtIssDetailForm.strutsAction.value = '<%=MaPtIssDetailAction.PTISS_DETAIL_UPDATE%>';
 
    var actionUrl = contextPath + "/maPtIssDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(maPtIssDetailForm), 'afterSave');
}

/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
    
   //=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================

    if (parent.findGridRow)	parent.findGridRow(maPtIssDetailForm.elements['maPtIssCommonDTO.ptisslistId'].value);
    getTopPage().afterSaveAll(currentPageId);
    
    goUpdate();
    setPtIssTitle();
    
    chkStatus();
}


/**
 * 출고처리
 */
function goConfirmiss()
{    
	var stockQty = maPtIssDetailForm.elements['maPtIssDetailDTO.stockQty'].value;
	var partGrade = maPtIssDetailForm.elements['maPtIssDetailDTO.partGrade'].value;
	
    /* if(partGrade == "A" && (stockQty == "" || parseFloat(stockQty) == 0) )
    {
    	alertMessage1("<bean:message key='MESSAGE.MSG0067' />");
    	return;
    } */
	//시리얼 중복체크
	<%-- if(maPtIssDetailForm.elements['maPtIssDetailDTO.isSerial'].value=='Y')
	{
		var actionUrl = contextPath + "/maPtIssDetail.do";
	     var param =  "&strutsAction=" + '<%= MaPtIssDetailAction.SERIAL_COUNT %>'
	               +  "&" + FormQueryString(maPtIssDetailForm);
	     XMLHttpPostVal(actionUrl, param, 'afterSetValidSerial');
	}
	else
	{ --%>
		goAfterConfirmiss();
	/* } */
		

}


/**
 * valFailureNo()실행 후 호출
 */
function afterSetValidSerial(ajaxXmlDoc)
{
    var serialCount;
    serialCount = parseXmlDoc(ajaxXmlDoc, 'DESC');
    if(maPtIssDetailForm.elements['maPtIssDetailDTO.issueQty'].value!=serialCount)
    {   
    // 입고수량과 시리얼의 수량은 같아야 합니다.
        alertMessage1("<bean:message key='MESSAGE.MSG0156' />");
        return;
    }
   
    goAfterConfirmiss();
}


function goAfterConfirmiss()
{
	if(checkIsUpdate(document)){
        alertMessage1("<bean:message key='MESSAGE.MSG0033'/>");
    }else{
        getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0053'/>", function(result){
            if(result){
               //================================
               // 필수 항목 체크한다.
               //================================
               if(checkValidation()) return;

                maPtIssDetailForm.strutsAction.value = '<%=MaPtIssDetailAction.PTISS_ISSUE%>';
                var actionUrl = contextPath + "/maPtIssDetail.do";

                $.post(actionUrl,FormQueryString(maPtIssDetailForm), function(_data){

                	var nPartJson;
                	var rtnType = "S";
                	var jsonObjOri = JSON.parse(_data);  
                	var jsonObj = jsonObjOri.data;  
                	
                	for(var i = 0; jsonObj.length >i ; i++)
                	{
                		var rtMsg = jsonObj[i].RTNTYPE=="S"?"성공 ":"실패 ";
                		
                		alertMessage3(rtMsg+" "+jsonObj[i].PARTNO+" "+jsonObj[i].RTNMSG);
                		
                		if(jsonObj[i].PARTGRADE == "N") nPartJson = jsonObj[i];
                		if(jsonObj[i].RTNTYPE != "S") rtnType = "F";
                	}
            		
                	afterConfirm(nPartJson, rtnType)
                });
                //XMLHttpPost(actionUrl, FormQueryString(maPtIssDetailForm), 'afterConfirm');
            }
           });
    }
}

function afterConfirm(jsonObj, rtnType)
{
	//var rtnValue = parseXmlDoc(ajaxXmlDoc, 'DESC');
	
	//0:성공여부 (S :성공), 1: ERP 문서번호 , 2:출고년도, 3:전기일  ,4: 리턴메세지, 5.재활용성공여부, 6 : 재활용리턴메세지
	if("S" == rtnType)
	{
		//완료!
		maPtIssDetailForm.elements['maPtIssDetailDTO.ptissStatus'].value = "C";
		valSysDirCode('maPtIssDetailDTO.ptissStatus', 'maPtIssDetailDTO.ptissStatusDesc', 'PTISS_STATUS', true);
		chkStatus();
        
		if(typeof jsonObj != "undefined")
		{			
			maPtIssDetailForm.elements['maPtIssDetailDTO.erpIssNo'].value = jsonObj.ERPISSNO;
			maPtIssDetailForm.elements['maPtIssDetailDTO.erpYyyy'].value = jsonObj.ERPYYYY;
			maPtIssDetailForm.elements['maPtIssDetailDTO.budat'].value = jsonObj.BUDAT;
		}

		if (parent.findGridRow)	parent.findGridRow(maPtIssDetailForm.elements['maPtIssCommonDTO.ptisslistId'].value);

		goClose('partIssWoItemDetail',this);
	}
}


/**
 * 출고취소
 */
function goCanceliss()
{
	if(checkIsUpdate(document)){
		 alertMessage1("<bean:message key='MESSAGE.MSG0033'/>");
	 }else{
		 getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0054'/>", function(result){
			 if(result){
				//================================
				// 필수 항목 체크한다.
				//================================
				if(checkValidation()) return;

				 maPtIssDetailForm.strutsAction.value = '<%=MaPtIssDetailAction.PTISS_CANCEL_ISSUE%>';
				 var actionUrl = contextPath + "/maPtIssDetail.do";

				 $.post(actionUrl,FormQueryString(maPtIssDetailForm), function(_data){

                	var nPartJson;
                	var rtnType = "S";
                	var jsonObjOri = JSON.parse(_data);  
                	var jsonObj = jsonObjOri.data;  
					
                	for(var i = 0; jsonObj.length >i ; i++)
                	{
                		var rtMsg = jsonObj[i].RTNTYPE=="S"?"성공 ":"실패 ";
                		
                		alertMessage3(rtMsg+" "+jsonObj[i].PARTNO+" "+jsonObj[i].RTNMSG);
                		
                		if(jsonObj[i].PARTGRADE == "N") nPartJson = jsonObj[i];
                		if(jsonObj[i].RTNTYPE != "S") rtnType = "F";
                	}
            		
                	afterCancel(nPartJson, rtnType)
                 });
				 
					//XMLHttpPost(actionUrl, FormQueryString(maPtIssDetailForm), 'afterCancel');
			 }
			});
	 }
}

function afterCancel(jsonObj, rtnType)
{
	//var rtnValue = parseXmlDoc(ajaxXmlDoc, 'DESC');
	
	//0:성공여부 (S :성공), 1: ERP 문서번호 , 2:출고년도
	if("S" == rtnType)
	{
		//출고 취소했습니다.
		//alertMessage1("<bean:message key='MESSAGE.MSG0064'/>");

		//취소!
		maPtIssDetailForm.elements['maPtIssDetailDTO.ptissStatus'].value = "W";
		valSysDirCode('maPtIssDetailDTO.ptissStatus', 'maPtIssDetailDTO.ptissStatusDesc', 'PTISS_STATUS', true);
		chkStatus();

		if(typeof jsonObj != "undefined")
		{			
			maPtIssDetailForm.elements['maPtIssDetailDTO.erpIssNo'].value = jsonObj.ERPISSNO;
			maPtIssDetailForm.elements['maPtIssDetailDTO.erpYyyy'].value = jsonObj.ERPYYYY;
			maPtIssDetailForm.elements['maPtIssDetailDTO.budat'].value = jsonObj.BUDAT;
		}
		
		if (parent.findGridRow)	parent.findGridRow(maPtIssDetailForm.elements['maPtIssCommonDTO.ptisslistId'].value);
	}
	else
	{
		//출고에 문제가 있습니다. 사이트 관리자에게 문의하세요.
		//alertMessage1("<bean:message key='MESSAGE.MSG0065'/>");
	}
	
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

	<html:form action="/maPtIssDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maPtIssCommonDTO.compNo" />
	<html:hidden property="maPtIssCommonDTO.ptisslistId" />
	<html:hidden property="maPtIssCommonDTO.partId" />
	
	<html:hidden property="maPtIssDetailDTO.wcodeId" />
    <html:hidden property="maPtIssDetailDTO.partId" />
    <html:hidden property="maPtIssDetailDTO.partGrade" />
    <html:hidden property="maPtIssDetailDTO.ptisslistId" />
    <html:hidden property="maPtIssDetailDTO.wkorId" />
    <html:hidden property="maPtIssDetailDTO.wopartId" />
    <html:hidden property="maPtIssDetailDTO.ptissStatus" />
    
    <html:hidden property="maPtIssDetailDTO.outWcode" />
    <html:hidden property="maPtIssDetailDTO.outPlant" />
    <html:hidden property="maPtIssDetailDTO.whType" />
    <html:hidden property="maPtIssDetailDTO.uom" />
    <html:hidden property="maPtIssDetailDTO.budat" />
    <html:hidden property="maPtIssDetailDTO.isSerial" />
    <html:hidden property="maPtIssDetailDTO.equipId" />

    <html:hidden property="maPtIssDetailDTO.bwartCode" />
    <html:hidden property="maPtIssDetailDTO.charg" />
    <html:hidden property="maPtIssDetailDTO.issStatus" />
    <html:hidden property="maPtIssDetailDTO.eqlocId" />
    
    <div class="article_box" id="detailBox">
        <div class="form_box">
        	 <!-- 작업일자 -->
        	 <div class="field">
        	 	<label><bean:message key="LABEL.woDate"/></label>
        	 	<div class="input_read">
        	 		<html:text property="maPtIssDetailDTO.startDate" tabindex="10" readonly="true"/>
        	 	</div>
        	 </div>
        	 <!-- 출고상태 -->
        	 <div class="field">
        	 	<label><bean:message key="LABEL.issStatus"/></label>
        	 	<div class="input_read">
        	 		<html:text property="maPtIssDetailDTO.ptissStatusDesc" tabindex="20" readonly="true"/>
        	 	</div>
        	 </div>
        	 <!-- 작업# -->
        	 <div class="field">
        	 	<label><bean:message key="LABEL.woNo"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtIssDetailDTO.woNo" tabindex="30"/>
                    <p id="wnameSchBtn" class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
        	 	</div>
        	 </div>
        	 <!-- 작업상태 -->
			 <div class="field">
				<label><bean:message key="LABEL.woStatus"/></label>
				<div class="input_read">
					<html:text property="maPtIssDetailDTO.woStatusDesc" tabindex="40" readonly="true"/>
				</div>
			 </div>
        	 <!-- 작업명 -->
			 <div class="field_long">
				<label><bean:message key="LABEL.woName"/></label>
				<div class="input_read">
					<html:text property="maPtIssDetailDTO.woDesc" tabindex="50" readonly="true" />
				</div>
			 </div>
			 <!-- 설비명 -->
			 <div class="field">
				<label><bean:message key="LABEL.equipment"/></label>
				<div class="input_read">
					<html:text property="maPtIssDetailDTO.equipDesc" tabindex="60" readonly="true"/>
				</div>
			 </div>
			 <!-- 위치 -->
			 <div class="field">
				<label><bean:message key="LABEL.location"/></label>
				<div class="input_read">
					<html:text property="maPtIssDetailDTO.eqLocDesc" tabindex="70" readonly="true"/>
					<p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
				</div>
			 </div>
			
        	 <!-- 부품번호 -->
        	 <div class="field">
        	 	<label class="check"><bean:message key="LABEL.partNo"/></label>
                <div class="input_box">
                    <html:text property="maPtIssDetailDTO.partNo" tabindex="80" />
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
                </div>
        	 </div>
        	 <!-- 부품명 -->
			 <div class="field">
				<label><bean:message key="LABEL.partNameSize"/></label>
        	 	<div class="input_read">
        	 		<html:text property="maPtIssDetailDTO.partDesc" readonly="true" tabindex="90"/>
        	 	</div>
			 </div>
        	 <!-- 대표부품 -->
			 <div class="field">
				<label><bean:message key="LABEL.parentPart"/></label>
        	 	<div class="input_read">
        	 		<html:text property="maPtIssDetailDTO.parentPart" readonly="true" tabindex="95"/>
        	 	</div>
			 </div>
        	 <!-- 자재등급 -->
			 <div class="field SERIAL">
				<label class="check"><bean:message key="LABEL.partGrade"/></label>
				<div class="input_box">
					<html:text property="maPtIssDetailDTO.partGradeDesc" tabindex="100" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			 </div>
        	 <!-- 창고 -->
        	 <div class="field SERIAL REC">
        	 	<label class="check"><bean:message key="LABEL.wname"/></label>
        	 	<div id="wnameDiv" class="input_box">
        	 		<html:text property="maPtIssDetailDTO.wname" tabindex="110"/>
                    <p id="wnameSchBtn" class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>    
                    </p>
        	 	</div>
        	 </div>
        	 <div class="field SERIAL REC">
        	    <!-- 배치번호 -->
        	 	<label class="check"><bean:message key="LABEL.charg"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtIssDetailDTO.chargDesc" tabindex="115"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>    
                    </p>
        	 	</div>
        	 </div>
        	  <div class="field REC SERIAL_S">
        	    <!-- 이동유형 -->
        	 	<label class="check"><bean:message key="LABEL.bwartCode"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtIssDetailDTO.bwartCodeDesc" tabindex="117"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>    
                    </p>
        	 	</div>
        	 </div>
			 <!-- 사용수량 -->
        	 <div class="field">
        	 	<label class="check"><bean:message key="LABEL.useQty"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtIssDetailDTO.issueQty" tabindex="120" styleClass="num"/>
        	 	</div>
        	 </div>
        	 <!-- 현재고수량 -->
        	 <div class="field" id="astockQtyDiv">
        	 	<label><bean:message key="LABEL.stockQty"/></label>
        	 	<div class="input_read" id="astockQtyBoxDiv">
        	 		<html:text property="maPtIssDetailDTO.stockQty" tabindex="60" styleClass="num" readonly="true"/>
        	 	</div>
        	 </div>
        	 <!-- 출고일자 -->
        	 <div class="field">
        	 	<label><bean:message key="LABEL.issDate"/></label>
        	 	<div class="input_read">
        	 		<html:text property="maPtIssDetailDTO.issueDate" readonly="true" tabindex="130"/>
        	 	</div>
        	 </div>
        	 <!-- 출고구분 -->
        	 <div class="field">
        	 	<label><bean:message key="LABEL.ptissType"/></label>
        	 	<div class="input_read">
        	 		<html:text property="maPtIssDetailDTO.ptissType" readonly="true" tabindex="140"/>
        	 	</div>
        	 </div>
        	 <!-- ERP 문서번호 -->
        	 <div class="field">
        	 	<label><bean:message key="LABEL.erpIssNo"/></label>
        	 	<div class="input_read">
        	 		<html:text property="maPtIssDetailDTO.erpIssNo" tabindex="150"  readonly="true"/>
        	 	</div>
        	 </div>
        	 <!-- ERP 출고년도 -->
        	 <div class="field">
        	 	<label><bean:message key="LABEL.erpYyyy"/></label>
        	 	<div class="input_read">
        	 		<html:text property="maPtIssDetailDTO.erpYyyy" tabindex="160"  readonly="true"/>
        	 	</div>
        	 </div>
        	 

        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->
</html:form>
            
</body>
</html:html>