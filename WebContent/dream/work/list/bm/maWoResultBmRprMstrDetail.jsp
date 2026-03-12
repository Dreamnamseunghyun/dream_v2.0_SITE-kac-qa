<%--===========================================================================
작업결과 - 상세(고장작업-수리)
author  kim21017
version $Id: maWoResultBmRprMstrDetail.jsp,v 1.0 2015/12/04 04:13:54 kim21017 Exp $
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
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@ page import="dream.work.list.action.MaWoResultMstrDetailAction"%>
<%@ page import="dream.pers.appreq.action.AppReqDetailAction"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html:html>
<head>
<!-- WO # -->
<title><bean:message key='LABEL.woNo' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
var saveStrutsAction;
var flag;
/** 자동완성 변수  */
var equipDescAc;
var mainMngAc;
var eqAsmbAc;
var deptAc;
var vendorDescAc;
var fsDescAc;
var moDescAc;
var caCdDesc;
var reCdDesc;
var wkCtrAc;

function loadPage() 
{	
// 	if(maWoResultMstrDetailForm.elements['maWoResultMstrCommonDTO.selectedWoType'].value=="IV"||
// 			maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woTypeId'].value=="IV"){
// 		document.getElementById("amtDiv").style.display="";
// 	}else{
// 		document.getElementById("amtDiv").style.display="none";
// 	}
	
	if(ckCreate(currentPageId)){
		goInput();
	}
	else 
	{
		goUpdate();
		goTabPage("maWoResultBmRprCraftList");
	}

	
	if(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value=="C"){
		//setDisableAll();
	}else{
		//setEnableAll();
	}
	setTitle("maWoResultMstrDetailDTO.woNo","maWoResultMstrDetailDTO.wkOrDesc");
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusDesc'].readOnly="true";
	setForUpdate();

	$("input[name='maWoResultFailDetailDTO.lnDnEndDate']").blur( function(){
		setBmWorkTime('lnDn');
    });
	$("input[name='maWoResultFailDetailDTO.lnDnEndTime']").blur( function(){
		setBmWorkTime('lnDn');
    });
	$("input[name='maWoResultFailDetailDTO.lnDnStartDate']").blur( function(){
		setBmWorkTime('lnDn');
    });
	$("input[name='maWoResultFailDetailDTO.lnDnStartTime']").blur( function(){
		setBmWorkTime('lnDn');
    });
	$("input[name='maWoResultFailDetailDTO.eqDnStartDate']").blur( function(){
		setBmWorkTime('eqDn');
	});
	$("input[name='maWoResultFailDetailDTO.eqDnStartTime']").blur( function(){
		setBmWorkTime('eqDn');
	});
	$("input[name='maWoResultMstrDetailDTO.endDate']").blur( function(){
		setWorkTime();
	});
	$("input[name='maWoResultMstrDetailDTO.endTime']").blur( function(){
		setWorkTime();
	});
	$("input[name='maWoResultMstrDetailDTO.startDate']").blur( function(){
		setWorkTime();
	});
	$("input[name='maWoResultMstrDetailDTO.startTime']").blur( function(){
		setWorkTime();
	});
	$("input[name='maWoResultFailDetailDTO.eqDnEndDate']").blur( function(){
		setBmWorkTime('eqDn');
	});
	$("input[name='maWoResultFailDetailDTO.eqDnEndTime']").blur( function(){
		setBmWorkTime('eqDn');
	});

	equipDescAc = new autoC({"maWoResultMstrDetailDTO.equipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo,
 	   "eq_status":"R+S"
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
        "maWoResultMstrDetailDTO.equipId":"equip_id"
        ,"maWoResultMstrDetailDTO.eqLocId":"eqloc_id"
        ,"maWoResultMstrDetailDTO.eqLocDesc":"eqLocDesc"
    });
    equipDescAc.setKeyName("maWoResultMstrDetailDTO.equipId"); 
    equipDescAc.init();
    
    mainMngAc = new autoC({"maWoResultMstrDetailDTO.empDesc":"emp_name"});
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"is_join":"Y"
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setKeyName("maWoResultMstrDetailDTO.empId");
    mainMngAc.setAcResultMap({
        "maWoResultMstrDetailDTO.empId":"emp_id"
    });
    mainMngAc.init();
    
    eqAsmbAc = new autoC({"maWoResultFailDetailDTO.eqAsmbDesc":"description"});
    eqAsmbAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    eqAsmbAc.setAcDConditionMap({
    	"equip_id":"maWoResultMstrDetailDTO.equipId"
  	   });
    eqAsmbAc.setTable("TAEQASMB");
    eqAsmbAc.setKeyName("maWoResultFailDetailDTO.eqAsmbId");
    eqAsmbAc.setAcResultMap({
        "maWoResultFailDetailDTO.eqAsmbId":"eqasmb_id"
    });
    eqAsmbAc.init();
    
    deptAc = new autoC({"maWoResultMstrDetailDTO.deptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setKeyName("maWoResultMstrDetailDTO.deptId");
    deptAc.setAcResultMap({
        "maWoResultMstrDetailDTO.deptId":"dept_id"
    });
    deptAc.init();

	//교대조  AC
    acSysDesc("maWoResultMstrDetailDTO.shiftTypeDesc","maWoResultMstrDetailDTO.shiftTypeId","SHIFT_TYPE",true);

	//자가/외주 구분  AC
    acSysDesc("maWoResultMstrDetailDTO.selfVendorTypeDesc","maWoResultMstrDetailDTO.selfVendorType","SELF_VENDOR_TYPE",true);
    
    vendorDescAc = new autoC({"maWoResultMstrDetailDTO.vendorDesc":"description"});
    vendorDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"is_use":"Y"
  	   });
    vendorDescAc.setTable("TAVENDOR");
    vendorDescAc.setKeyName("maWoResultMstrDetailDTO.vendorId");
    vendorDescAc.setAcResultMap({
        "maWoResultMstrDetailDTO.vendorId":"vendor_id"
    });
    vendorDescAc.init();

    fsDescAc = new autoC({"maWoResultFailDetailDTO.fsCdDesc":"failureDesc"});
    fsDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"fail_type":"FS",
  	   "is_use":"Y"
  	   });
    fsDescAc.setTable("TAFAILURE");
    fsDescAc.setKeyName("maWoResultFailDetailDTO.fsCd");
    fsDescAc.setAcResultMap({
        "maWoResultFailDetailDTO.fsCd":"failure_id"
       ,"maWoResultFailDetailDTO.fsDesc":"failureDesc"
    });
    fsDescAc.init();
    
    moDescAc = new autoC({"maWoResultFailDetailDTO.moCdDesc":"failureDesc"});
    moDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"fail_type":"MO",
 		"is_use":"Y"
  	   });
    moDescAc.setTable("TAFAILURE");
    moDescAc.setKeyName("maWoResultFailDetailDTO.moCd");
    moDescAc.setAcResultMap({
        "maWoResultFailDetailDTO.moCd":"failure_id"
       ,"maWoResultFailDetailDTO.moDesc":"failureDesc"
    });
    moDescAc.init();
	
    caCdDesc = new autoC({"maWoResultFailDetailDTO.caCdDesc":"failureDesc"});
    caCdDesc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"fail_type":"CA",
 		"is_use":"Y"
  	   });
    caCdDesc.setTable("TAFAILURE");
    caCdDesc.setKeyName("maWoResultFailDetailDTO.caCd");
    caCdDesc.setAcResultMap({
        "maWoResultFailDetailDTO.caCd":"failure_id"
       ,"maWoResultFailDetailDTO.caDesc":"failureDesc"
    });
    caCdDesc.init();
    
    reCdDesc = new autoC({"maWoResultFailDetailDTO.reCdDesc":"failureDesc"});
    reCdDesc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"fail_type":"RE",
  		"is_use":"Y"
  	   });
    reCdDesc.setTable("TAFAILURE");
    reCdDesc.setKeyName("maWoResultFailDetailDTO.reCd");
    reCdDesc.setAcResultMap({
        "maWoResultFailDetailDTO.reCd":"failure_id"
       ,"maWoResultFailDetailDTO.reDesc":"failureDesc"
    });
    reCdDesc.init();

    wkCtrAc = new autoC({"maWoResultMstrDetailDTO.wkCtrDesc":"description"});
    wkCtrAc.setAcDisplay("DESCRIPTION");
    wkCtrAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    wkCtrAc.setTable("TAWKCTR");
    wkCtrAc.setKeyName("maWoResultMstrDetailDTO.wkCtrId");
    wkCtrAc.setAcResultMap({
        "maWoResultMstrDetailDTO.wkCtrId":"wkctr_id"
    });
    wkCtrAc.init();
    
    afterBtnLoad();
}

function afterBtnLoad()
{
	/*
	woStatus : P(작업계획), R(작업진행), C(작업완료),
          	   PR(작업계획 결재요청), PP(작업계획 결재진행), PC(작업계획 결재완료), PD(작업계획 결재반려),
          	   RR(작업진행 결재요청), RP(작업진행 결재진행), RC(작업진행 결재완료), RD(작업진행 결재반려)
     */
	var woStatus = maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value;
	var boxEmpId = maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.empId'].value;
	var loginEmpId = loginUser.empId;
	
	if (woStatus == "P") {
		hideBtn("REAPPROVAL");
		hideBtn("WITHDRAW");
		hideBtn("CONFIRM");
		showBtn("SAVE");
		hideBtn("CANCONFIRM");
		showBtn("CHPART");
		showBtn("APPROVAL");
	} else if(woStatus == "PR") {
		hideBtn("REAPPROVAL");
		hideBtn("CANCONFIRM");
		if(boxEmpId == loginEmpId){
			showBtn("WITHDRAW");
		} else{
			hideBtn("WITHDRAW");
		}
		hideBtn("CONFIRM");
		showBtn("CHPART");
		hideBtn("APPROVAL");
	} else if(woStatus == "PP") {
		hideBtn("REAPPROVAL");
		hideBtn("CANCONFIRM");
		if(boxEmpId == loginEmpId){
			showBtn("WITHDRAW");
		} else{
			hideBtn("WITHDRAW");
		}
		hideBtn("CONFIRM");
		showBtn("CHPART");
		hideBtn("APPROVAL");
	} else if(woStatus == "PD") {
		showBtn("REAPPROVAL");
		hideBtn("WITHDRAW");
		hideBtn("CONFIRM");
		showBtn("SAVE");
		showBtn("CHPART");
		hideBtn("APPROVAL");
		hideBtn("CANCONFIRM");
	} else if(woStatus == "R") {
		hideBtn("REAPPROVAL");
		hideBtn("WITHDRAW");
		hideBtn("CHPART");
		hideBtn("CANCONFIRM");
		showBtn("CONFIRM");
		showBtn("SAVE");
	}  else if(woStatus == "RR") {
		hideBtn("REAPPROVAL");
		hideBtn("CANCONFIRM");
		if(boxEmpId == loginEmpId){
			showBtn("WITHDRAW");
		} else{
			hideBtn("WITHDRAW");
		}
		showBtn("CONFIRM");
		hideBtn("SAVE");
		hideBtn("CHPART");
		hideBtn("APPROVAL");
	} else if(woStatus == "RP") {
		hideBtn("REAPPROVAL");
		hideBtn("CANCONFIRM");
		if(boxEmpId == loginEmpId){
			showBtn("WITHDRAW");
		} else{
			hideBtn("WITHDRAW");
		}
		showBtn("CONFIRM");
		hideBtn("SAVE");
		hideBtn("CHPART");
		hideBtn("APPROVAL");
	} else if(woStatus == "RD") {
		showBtn("REAPPROVAL");
		showBtn("CONFIRM");
		showBtn("SAVE");
		hideBtn("WITHDRAW");
		hideBtn("CANCONFIRM");
		hideBtn("CHPART");
		hideBtn("APPROVAL"); 
	} else if(woStatus == "C") {
		setDisableAll();
		showBtn("COLSETTING");
		showBtn("CANCONFIRM");
		hideBtn("CONFIRM");
		hideBtn("SAVE");
	} else {
		hideBtn("REAPPROVAL");
		hideBtn("WITHDRAW");
		hideBtn("CONFIRM");
		hideBtn("CHPART");
		hideBtn("APPROVAL");
		hideBtn("CANCONFIRM");
	}
	showBtn("WOPDF");
}

/*
 * 진행으로 상태 바꾸기 
 */
function goChpart()
{
	var url = contextPath + "/maWoResultMstrDetail.do";
	var param = "strutsAction="+'<%=MaWoResultMstrDetailAction.WO_RESULT_STATUS_UPDATE%>'
	            +"&maWoResultMstrDetailDTO.wkOrId="+maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value
	            +"&maWoResultMstrDetailDTO.woStatusId=R";
	
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value = "R";

	$.post(url, param , function(_data){
    	valSysDirCode('maWoResultMstrDetailDTO.woStatusId', 'maWoResultMstrDetailDTO.woStatusDesc', 'WO_STATUS', true);
    	
    	afterBtnLoad();
    	
    	alertMessage1('<bean:message key="MESSAGE.MSG051"/>');
    	
    	if (parent.findGridRow)	parent.findGridRow(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value);
    	
	});
}


/**
 * 추가작업서 발행하기
 */
function goWoex()
{
	var wkorId = maWoResultMstrDetailForm.elements['maWoResultMstrCommonDTO.wkOrId'].value;
	var equipId = maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.equipId'].value;
	var equipDesc = maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.equipDesc'].value;
	var wkOrDesc = maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrDesc'].value;
	var eqLocDesc = maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.eqLocDesc'].value;
	clearAll();
	goInput();
	
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.pWkOrId'].value = wkorId;
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.equipId'].value = equipId;
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.equipDesc'].value = equipDesc;
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrDesc'].value = wkOrDesc;
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.eqLocDesc'].value = eqLocDesc;

	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.startTime'].value   = "";
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.endTime'].value   = "";
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.workTime'].value   = "";
	
	goCloseAll(currentPageId);
}

function goUpdate(){
	//예방점검기준서에 의해 생성된 작업결과는 설비를 변경하지못함.
	if(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woGenType'].value =="PMPLAN"){
		maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.equipDesc'].readOnly = true;
	    document.getElementById("equipDiv").className = "input_read"; 
	    document.getElementById("equipPopDiv").style.display = "none";
	}
}

function goInput()
{
	if("<%=user.getShiftType()%>"!='null'){
		//교대조 세팅
		maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.shiftTypeId'].value = "<%=user.getShiftType()%>";
		maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.shiftTypeDesc'].value = "<%=user.getShiftTypeDesc()%>";
	}
	//PDF 감추기.
	$(".b_pdf").css("display","none");
	
	var selectedWoType = maWoResultMstrDetailForm.elements['maWoResultMstrCommonDTO.selectedWoType'].value;
	var selectedPmType = maWoResultMstrDetailForm.elements['maWoResultMstrCommonDTO.selectedPmType'].value;
	//작업종류 
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woTypeDesc'].value = selectedWoType;
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woTypeId'].value = selectedWoType;
	valSysDir('maWoResultMstrDetailDTO.woTypeId', 'maWoResultMstrDetailDTO.woTypeDesc', 'WO_TYPE', true);
	
	//작업형태 
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.pmTypeDesc'].value = selectedPmType;
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.pmTypeId'].value = selectedPmType;
	valSysDir('maWoResultMstrDetailDTO.pmTypeId', 'maWoResultMstrDetailDTO.pmTypeDesc', selectedWoType+'_TYPE', true);
	
	
	//작업상태 = P - 작업대기
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusDesc'].value = "P";
	valSysDir('maWoResultMstrDetailDTO.woStatusId', 'maWoResultMstrDetailDTO.woStatusDesc', 'WO_STATUS', true);

	//자가/외주 설비종류가 투자인것은 외주로 셋팅, 나머지는 자가로 셋팅
	if(maWoResultMstrDetailForm.elements['maWoResultMstrCommonDTO.selectedWoType'].value=="IV"||
			maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woTypeId'].value=="IV"){
		maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.selfVendorType'].value = "VENDOR";
		maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.selfVendorTypeDesc'].value = "VENDOR";
		valSysDir('maWoResultMstrDetailDTO.selfVendorType', 'maWoResultMstrDetailDTO.selfVendorTypeDesc', 'SELF_VENDOR_TYPE', true);
	}else{
		maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.selfVendorType'].value = "SELF";
		maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.selfVendorTypeDesc'].value = "SELF";
		valSysDir('maWoResultMstrDetailDTO.selfVendorType', 'maWoResultMstrDetailDTO.selfVendorTypeDesc', 'SELF_VENDOR_TYPE', true);
	}
	
	//작업시작일자, 종료일자 넣기.
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.startDate'].value   = getToday();
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.endDate'].value   = getToday();
	//작업일자 넣기
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkorDate'].value   = getToday();
	//작업시작시간(1시간전), 종료시간(현재시간) 넣기.
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.startTime'].value   = getMinusTime(false,1);
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.endTime'].value   = getTime(false);
	//고장 작업시작일자, 종료일자 넣기.
	/* maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnStartDate'].value   = getToday();
	maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnEndDate'].value   = getToday();
	//고장 작업시작시간(1시간전), 종료시간(현재시간) 넣기.
	maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnStartTime'].value   = getMinusTime(false,1);
	maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnEndTime'].value   = getTime(false); */
	//부서
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.deptId'].value    = "<%=user.getDeptId()%>";
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.deptDesc'].value  = "<%=user.getDeptDesc()%>";
	//사원
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.empId'].value     = "<%=user.getEmpId()%>";
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.empDesc'].value   = "<%=user.getEmpName()%>";


	if(<%=user.getWkctrId()%>!=null)
	{
		//작업그룹
		maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkCtrId'].value     = "<%=user.getWkctrId()%>";
		maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkCtrDesc'].value   = "<%=user.getWkctrDesc()%>";
	}

	setWorkTime();
	setBmWorkTime('eqDn');
	sequenceNextVal('SQAWKOR_ID');
	maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnStartDate'].value="";
	maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnEndDate'].value="";
	maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnStartTime'].value="";
	maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnEndTime'].value="";
}

/**
 * 작업필수점검항목 데이터 생성
 */
function createPointData(){
	maWoResultMstrDetailForm.strutsAction.value = '<%=MaWoResultMstrDetailAction.CREATE_POINT_DATA%>'; 
	 var actionUrl = contextPath + "/maWoResultMstrDetail.do";
		XMLHttpPost(actionUrl, FormQueryString(maWoResultMstrDetailForm), 'afterCreatePoint');
}

function afterCreatePoint(){
	maWoResultMstrDetailForm.strutsAction.value ='0';
		
	//예방작업일 때
	if(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woTypeId'].value=="PMI"){
	}else if(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woTypeId'].value=="PMW"){
	}else{
	}
	
}

function setSequenceVal(sequenceVal)
{
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woNo'].value = sequenceVal;
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value = sequenceVal;
	maWoResultMstrDetailForm.elements['maWoResultMstrCommonDTO.wkOrId'].value = sequenceVal;

}

function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.maWoResultMstrDetailForm;
	
	if(pageId == "maDocLibList" || pageId == "maWoResultBmRprDocLibList")
	{	
		maWoResultMstrDetailForm.elements['maDocLibCommonDTO.objectId'].value = maWoResultMstrDetailForm.elements['maWoResultMstrCommonDTO.wkOrId'].value;
		maWoResultMstrDetailForm.elements['maDocLibCommonDTO.objectType'].value = "WORESULT";  //WORESULT
		maWoResultMstrDetailForm.elements['maDocLibCommonDTO.securGrade'].value = "3";  //보안등급-일반
		maWoResultMstrDetailForm.elements['maDocLibCommonDTO.docCateg'].value = "DOC";  //문서타입-일반
		maWoResultMstrDetailForm.elements['maDocLibCommonDTO.description'].value = 
			maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrDesc'].value;  //제목
		goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
	}
	else
		goCommonTabPage(form, '' , pageId);
    
}
/**
 * 작업완료
 */
 function goConfirm(){
	 if(checkIsUpdate(document)){
		 alertMessage1("<bean:message key='MESSAGE.MSG0033'/>");
	 }else{
		
		   setValidSerialCount(0);
	 }
}


 function setValidSerialCount(cnt)
 {
 	if(cnt != 0)
 	{
 		// 시리얼 자재의 사용수량과 시리얼 수량은 같아야 합니다.
         alertMessage1("<bean:message key='MESSAGE.MSG0171' />");
     	return;
 	}
 	
 	getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0017'/>", function(result){
 		 if(result){
 			//================================
 			// 필수 항목 체크한다.
 			//================================
 			if(checkValidation()) return;
 			//================================
 			// 필수 확정항목 체크한다.
 			//================================
 			if(checkConfirmValidation()) return;
 			if(checkRequireValue('maWoResultMstrDetailDTO.endDate','<bean:message key="LABEL.woDate"/>')) return;
 			
 			//작업시간이 미래라면 완료 처리 안됨
 			var todayStr = getToday().split("-").join("");
 			var startDate = maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.startDate'].value;
 			startDate = startDate.split("-").join("");
 			
 			if(todayStr < startDate)
 			{
 				alertMessage1("<bean:message key='MESSAGE.MSG0034'/>");
 				return;
 			}
 			
 			 maWoResultMstrDetailForm.strutsAction.value = '<%=MaWoResultMstrDetailAction.WO_RESULT_DETAIL_COMPLETE%>';
			//작업상태 = C - 작업완료
			maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value = "C";
			valSysDirCode('maWoResultMstrDetailDTO.woStatusId', 'maWoResultMstrDetailDTO.woStatusDesc', 'WO_STATUS', true);

			var actionUrl = contextPath + "/maWoResultMstrDetail.do";
 			XMLHttpPost(actionUrl, FormQueryString(maWoResultMstrDetailForm), 'afterConfirm');
 		 }
 		});

 }
 
 /**
  * 완료후 호출
  */
 function afterConfirm(ajaxXmlDoc)
 {
	alertMessage1("<bean:message key='MESSAGE.MSG0015'/>");
	//확정자명 = 로그인 유저
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.closeBy'].value = "<%=user.getEmpName()%>";
	if (parent.findGridRow)	parent.findGridRow(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value);
	//setDisableAll();
	afterBtnLoad();
 }
 

 /**
  *  확정 취소
  */
 function goCanconfirm() {
	maWoResultMstrDetailForm.strutsAction.value = '<%=MaWoResultMstrDetailAction.WO_RESULT_DETAIL_CANCEL%>';
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value = "R";
 	valSysDirCode('maWoResultMstrDetailDTO.woStatusId', 'maWoResultMstrDetailDTO.woStatusDesc', 'WO_STATUS', true);

 	var actionUrl = contextPath + "/maWoResultMstrDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maWoResultMstrDetailForm), 'afterCanConfirm')
}

 /**
  * 확정 취소 후 호출
  */
 function afterCanConfirm(ajaxXmlDoc)
 {
 	alertMessage1("<bean:message key='MESSAGE.MSG0241'/>"); // 메시지 출력(취소 처리 하였습니다.) 
 	//작업상태 = P - 작업대기
 	 	
 	if (parent.findGridRow)	parent.findGridRow(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value);
 	
 	afterBtnLoad();
 	setEnableAll();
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
	
	if(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.selfVendorType'].value == "VENDOR") //외주라면..
	{
		//거래처 필수 
		if(checkRequireValue('maWoResultMstrDetailDTO.vendorDesc','<bean:message key="LABEL.recVendor"/>')) return;
	}
	

	
	//strutsAction 셋팅.
	if(ckCreate(currentPageId)) maWoResultMstrDetailForm.strutsAction.value = '<%=MaWoResultMstrDetailAction.WO_RESULT_DETAIL_INPUT%>';
	else maWoResultMstrDetailForm.strutsAction.value = '<%=MaWoResultMstrDetailAction.WO_RESULT_DETAIL_UPDATE%>';
	
	setWorkTime();
	setBmWorkTime('eqDn');
	setBmWorkTime('lnDn');
	var actionUrl = contextPath + "/maWoResultMstrDetail.do"; 
	XMLHttpPost(actionUrl, FormQueryString(maWoResultMstrDetailForm), 'afterSave');
}

/**
 * Time 세팅되고 호출되는 Callback
 */
function afterSetTime(_name)
{
	setWorkTime();
	if(_name.indexOf("lnDnStartTime")>-1||_name.indexOf("lnDnEndTime")>-1){
		setBmWorkTime('lnDn');
	}
}

/**
 * Date 세팅되고 호출되는 Callback
 */
function afterSetDate(_name)
{
	setWorkTime();
	if(_name.indexOf("lnDnStartDate")>-1||_name.indexOf("lnDnEndDate")>-1){
		setBmWorkTime('lnDn');
	}
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value = maWoResultMstrDetailForm.elements['maWoResultMstrCommonDTO.wkOrId'].value;
	if (parent.findGridRow)	parent.findGridRow(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value);
	
	getTopPage().afterSaveAll(currentPageId);

	afterBtnLoad();
	//PDF 보이기.
	$(".b_pdf").css("display","");
	
	if(opener)
	{	//요처-처리사항(목록)에서 팝업창을 열었다면 저장시 요청-처리사항(목록) 조회 호출 
		if(opener.currentPageId == "maWoReqResList") opener.goSearch();
	}
 }
 
 function setWorkTime(){
	var startDate = maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.startDate'].value;
 	var startTime = maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.startTime'].value;
 	var endDate = maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.endDate'].value;
 	var endTime = maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.endTime'].value;

 	//작업시간 입력시 설비고장시간 데이터 없을 때 같게 넣어주기. 
 	var eqDnStartDate = maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnStartDate'].value;
 	var eqDnStartTime = maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnStartTime'].value;
 	var eqDnEndDate = maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnEndDate'].value;
 	var eqDnEndTime = maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnEndTime'].value;
 	 	
    if(maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnStartDate'].value=='')maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnStartDate'].value = startDate;        
    if(maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnStartTime'].value=='')maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnStartTime'].value = startTime;    	    	
    if(maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnEndDate'].value=='')maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnEndDate'].value = endDate;        	
    if(maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnEndTime'].value=='')maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.eqDnEndTime'].value = endTime;
 
 	setBmWorkTime('eqDn');
 	
 	if(startDate != "" && startTime != "" && endDate != "" && endTime != "")
 	{
		var sDate = new Date();
		sDate.setFullYear(startDate.substring(0,4));
		sDate.setMonth(Number(startDate.substring(5,7)) -1);
		sDate.setDate(startDate.substring(8,10));
		sDate.setHours(startTime.substring(0,2));
		sDate.setMinutes(startTime.substring(3,5));
		var eDate = new Date();
		eDate.setFullYear(endDate.substring(0,4));
		eDate.setMonth(Number(endDate.substring(5,7)) -1);
		eDate.setDate(endDate.substring(8,10));
		eDate.setHours(endTime.substring(0,2));
		eDate.setMinutes(Number(endTime.substring(3,5))+1);
		
		var caleDate = new Date();
		caleDate.setFullYear(endDate.substring(0,4));
		caleDate.setMonth(Number(endDate.substring(5,7)) -1);
		caleDate.setDate(endDate.substring(8,10));
		caleDate.setHours(endTime.substring(0,2));
		caleDate.setMinutes(Number(endTime.substring(3,5)));
		
		//종료일자가 시작일자보다 큰경우 입력 불가
		if(sDate>caleDate)
		{
			maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.endTime'].value = "";
    		alertMessage1("<bean:message key='MESSAGE.MSG0110' />");
    		maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.endTime'].focus();
    		return;
		}
		else
		{
			var tempTime = Math.floor((eDate.getTime() - sDate.getTime())/60000);
			
			maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.workTime'].value = setNumberFormat(tempTime);
		}
			

 	}
 }
 
 function setBmWorkTime(str){
		var startDate = maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.'+str+'StartDate'].value;
	 	var startTime = maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.'+str+'StartTime'].value;
	 	var endDate = maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.'+str+'EndDate'].value;
	 	var endTime = maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.'+str+'EndTime'].value;
	 		

	 	
	 	if(startDate != "" && startTime != "" && endDate != "" && endTime != "")
	 	{
	 	   	var sDate = new Date();
			sDate.setFullYear(startDate.substring(0,4));
			sDate.setMonth(Number(startDate.substring(5,7)) -1);
			sDate.setDate(startDate.substring(8,10));
			sDate.setHours(startTime.substring(0,2));
			sDate.setMinutes(startTime.substring(3,5));
			var eDate = new Date();
			eDate.setFullYear(endDate.substring(0,4));
			eDate.setMonth(Number(endDate.substring(5,7)) -1);
			eDate.setDate(endDate.substring(8,10));
			eDate.setHours(endTime.substring(0,2));
			eDate.setMinutes(Number(endTime.substring(3,5))+1);
			
			var caleDate = new Date();
			caleDate.setFullYear(endDate.substring(0,4));
			caleDate.setMonth(Number(endDate.substring(5,7)) -1);
			caleDate.setDate(endDate.substring(8,10));
			caleDate.setHours(endTime.substring(0,2));
			caleDate.setMinutes(Number(endTime.substring(3,5)));
			
			//종료일자가 시작일자보다 큰경우 입력 불가
			if(sDate>caleDate)
			{
				maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.'+str+'EndTime'].value = "";
	    		alertMessage1("<bean:message key='MESSAGE.MSG0110' />");
	    		maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.'+str+'EndTime'].focus();
	    		return;
			}
			else
			{
				var tempTime = Math.floor((eDate.getTime() - sDate.getTime())/60000);
				
				maWoResultMstrDetailForm.elements['maWoResultFailDetailDTO.'+str+'WorkTime'].value = setNumberFormat(tempTime);
			}

	 	}
	 }
 
 function validationWorkTime(str)
 {
	 var startTime = maWoResultMstrDetailForm.elements[str].value.split(':');

		 if(startTime[1]>60||startTime[0]>24)
	     {
			 maWoResultMstrDetailForm.elements[str].value='';
			 maWoResultMstrDetailForm.elements[str].focus();
			 //입력시간을 확인해주세요.
			 alertMessage1("<bean:message key='MESSAGE.MSG0113' />");
	     }

	 

	 return;
 }
 /**
  * Print 버튼 클릭
  */
 function goPrint()
 {
	 var wkorId=maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value;
	 	openUbiReport("woResult", "compNo="+loginUser.compNo+"&wkorId="+wkorId);
 }
  
  function goWopdf(){
 	 goPrint();
  }
  function afterAutoCmpt(code)
	{
	}
  
function afterSetValue(type)
{
}

function goNotam()
{
    //페이지만들기
    var fileName = "kacBdDetail";
    var url   = contextPath + "/"+fileName+".do";
    var popWidth = 1010;
    var popHeight = 640;
    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);
    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
    var param;
    var refId=maWoResultMstrDetailForm.elements['maWoResultMstrCommonDTO.wkOrId'].value;
    
    
    
    if(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.bdlstId'].value==null||maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.bdlstId'].value=="")
    { 
    	/** refType은 NOTAM을 통해서 등록 할 때 TABDLST에서 참조 할 TYPE 이고 KEY도 선언해주어야 한다.*/
     	var refType="WORKORDER";
    	var startDate=maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.startDate'].value.split("-").join("");
    	var endDate=maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.endDate'].value.split("-").join("");
    	var startTime=maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.startTime'].value.split(":").join("");
    	var endTime=maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.endTime'].value.split(":").join("");
    	var workTime=maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.workTime'].value;
    	var equipId=maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.equipId'].value;
    	var equipDesc=maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.equipDesc'].value;
    	//var model=maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.model'].value;
    
  	param = "strutsAction="+"&kacBdDetailDTO.refId="+refId+"&kacBdDetailDTO.refType="+refType+
    	"&kacBdDetailDTO.bdlstType=I"+"&kacBdDetailDTO.bdStartDate="+startDate+"&kacBdDetailDTO.bdStartTime="+startTime+
    	"&kacBdDetailDTO.bdEndDate="+endDate+"&kacBdDetailDTO.bdEndTime="+endTime+"&kacBdDetailDTO.eqStopSDate="+startDate+
    	"&kacBdDetailDTO.eqStopSTime="+startTime+"&kacBdDetailDTO.eqStopEDate="+endDate+"&kacBdDetailDTO.eqStopETime="+endTime+
    	"&kacBdDetailDTO.eqStopTime="+workTime+"&kacBdDetailDTO.equipId="+equipId+"&kacBdDetailDTO.equipDesc="+equipDesc;
    	//"&kacBdDetailDTO.model="+model;
    	
  	
    }
    else
    {
    	
    	param = "strutsAction=1001&kacBdCommonDTO.bdlstId="+maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.bdlstId'].value;
    }
    openWindowWithPost(url, "PM_DETAIL", param, pos);
}

function chkApprType(woStatus, pmType)
{
	var apprType = '';
	// P:계획  R:진행
	if(woStatus=="P"||woStatus=="PR"||woStatus=="PP"||woStatus=="PC"||woStatus=="PD")
	{
		if (pmType == "BSP") {
			apprType = 'WOPBSP';
		} else if (pmType == "ETC"){
			apprType = 'WOPETC';
		}
	}
	else if(woStatus=="R"||woStatus=="RR"||woStatus=="RP"||woStatus=="RC"||woStatus=="RD")
	{
		if (pmType == "BSP") {
			apprType = 'WORBSP';
		} else if (pmType == "ETC"){
			apprType = 'WORETC';
		}
	}
	return apprType;
}

/*
 * 결재
 */
function goApproval()
{
    var manualId = maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value;

    appAction(manualId, chkApprType(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value, maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.pmTypeId'].value));
}

function appAction(objectId, apprType)
{
    var param = "strutsAction="+strutsActionApproval + 
               "&appReqCommonDTO.objectId="+objectId +
               "&appReqCommonDTO.apprType=" + apprType +
               "&appReqCommonDTO.title="+M$("maWoResultMstrDetailDTO.wkOrDesc").value +
               "&appReqCommonDTO.remark="+M$("maWoResultMstrDetailDTO.perform").value 
               ;
     
    openLayerPopup("appReqDetail",param);
}

function afterApproval()
{
   if (parent.findGridRow) parent.findGridRow(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value);
   goClose('maWoResultBmRprMstrDetail');
}


/*
 * 회수
 */
function goWithdraw()
{
	var url = contextPath + "/appReqDetail.do"; 
	var param = "&strutsAction=" + '<%=AppReqDetailAction.APP_REQ_WITHDRAW%>' +
	"&" + "appReqDetailDTO.objectId=" + maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value +
	"&" + "appReqDetailDTO.apprType=" + chkApprType(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value, maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.pmTypeId'].value);
	
	XMLHttpPostVal(url, param, 'afterWithdraw');
}

function afterWithdraw(ajaxXmlDoc)
{
	alertMessage1("결재를 회수하였습니다.");
	window.location.reload(true);
}

/*
 * 재결재
 */
function goReapproval()
{
	var url = contextPath + "/appReqDetail.do"; 
	var param = "&strutsAction=" + '<%=AppReqDetailAction.APP_REQ_WITHDRAW%>' +
	"&" + "appReqDetailDTO.objectId=" + maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value +
	"&" + "appReqDetailDTO.apprType=" + chkApprType(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value, maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.pmTypeId'].value);
	
	XMLHttpPostVal(url, param, 'afterReapproval');
}

function afterReapproval()
{
	alertMessage1("결재를 재요청합니다.");
	goApproval();
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maWoResultMstrDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maWoResultMstrCommonDTO.wkOrId" />
	<html:hidden property="maWoResultMstrCommonDTO.selectedWoType" />
	<html:hidden property="maWoResultMstrCommonDTO.selectedPmType" />
	<html:hidden property="maWoResultMstrDetailDTO.wkOrId" />
	<html:hidden property="maWoResultMstrDetailDTO.equipId" />
	<html:hidden property="maWoResultMstrDetailDTO.woTypeId" />
	<html:hidden property="maWoResultMstrDetailDTO.woStatusId" />
	<html:hidden property="maWoResultMstrDetailDTO.pmTypeId" />
	<html:hidden property="maWoResultMstrDetailDTO.deptId" />
	<html:hidden property="maWoResultMstrDetailDTO.shiftTypeId" />
	<html:hidden property="maWoResultMstrDetailDTO.empId" />
	<html:hidden property="maWoResultMstrDetailDTO.vendorId" />
	<html:hidden property="maWoResultMstrDetailDTO.selfVendorType" />
	<html:hidden property="maWoResultMstrDetailDTO.pWkOrId" />  <!-- 상위Work Order ID -->
	<html:hidden property="maWoResultMstrDetailDTO.woGenType" />
	<html:hidden property="maWoResultMstrDetailDTO.eqLocId" />
	<html:hidden property="maWoResultMstrDetailDTO.wkCtrId" />
 	<html:hidden property="maWoResultMstrDetailDTO.parentWoId" />
 	<html:hidden property="maWoResultMstrDetailDTO.parentWoDesc" />
 	<html:hidden property="maWoResultMstrDetailDTO.pmCalibStdTpId" />
	<html:hidden property="maWoResultMstrDetailDTO.bdlstId"/><!--NOTAM KEY값  -->
	
 	<html:hidden property="maWoResultFailDetailDTO.eqAsmbId"/>
 	<html:hidden property="maWoResultFailDetailDTO.fsCd"/>
	<html:hidden property="maWoResultFailDetailDTO.moCd"/>
	<html:hidden property="maWoResultFailDetailDTO.caCd"/>
	<html:hidden property="maWoResultFailDetailDTO.reCd"/>
	<html:hidden property="maWoResultFailDetailDTO.remark"/>
	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.securGrade" />
 	<html:hidden property="maDocLibCommonDTO.docCateg" />
 	<html:hidden property="maDocLibCommonDTO.description" />
 <html:hidden property="maWoResultMstrCommonDTO.woReqId" />
 
	<div class="article_box">
		<div class="form_box">
			<!-- 작업No -->
			<div class="field">
				<label><bean:message key="LABEL.woNo"/></label>
				<div class="input_read" id="woNoDiv">
					<html:text property="maWoResultMstrDetailDTO.woNo" tabindex="10" readonly="true"/>
				</div>
			</div>
			<!-- WO상태 -->
			<div class="field">
				<label><bean:message key="LABEL.woStatus"/></label>
				<div class="input_read" id="woStatusDescDiv">
					<html:text property="maWoResultMstrDetailDTO.woStatusDesc" tabindex="20" readonly="true"/>
				</div>
			</div>
			<!-- 작업종류  -->
			<div class="field">
				<label><bean:message key="LABEL.woType"/></label>
				<div class="input_read">
					<html:text property="maWoResultMstrDetailDTO.woTypeDesc" tabindex="30" readonly="true" />
				</div>
			</div>
			<!-- 작업형태  -->
			<div class="field">
				<label><bean:message key="LABEL.pmType"/></label>
				<div class="input_read">
					<html:text property="maWoResultMstrDetailDTO.pmTypeDesc" tabindex="40" readonly="true" />
				</div>
			</div>
			<!-- 위치 -->
			<div class="field_long">
				<label><bean:message key="LABEL.location"/></label>
				<div class="input_read" id="eqLocDescDiv">
					<html:text property="maWoResultMstrDetailDTO.eqLocDesc" tabindex="50" readonly="true"/>
				</div>
			</div>
			
			<div class="field_divide"></div>
			
			<!-- 작업명 -->
			<div class="field_long">
				<label class="check"><bean:message key="LABEL.woName"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.wkOrDesc" tabindex="60" />
				</div>
			</div>
			
			<!-- 설비 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.equipment"/></label>
				<div class="input_box" id="equipDiv">
					<html:text property="maWoResultMstrDetailDTO.equipDesc" tabindex="70" />
					<p class="open_spop" id="equipPopDiv">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 부위 -->
			<div class="field">
				<label><bean:message key="LABEL.asmb"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.eqAsmbDesc" tabindex="80"/>
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 작업일자 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.wkorDate"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.wkorDate" tabindex="81" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 담당부서 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.manageDept"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.deptDesc" tabindex="82"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.wkCtr"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.wkCtrDesc" tabindex="83"/>
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 교대조. -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.shiftType"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.shiftTypeDesc" tabindex="84" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 담당자 -->
			<div class="field">
				<label class="lastcheck"><bean:message key="LABEL.manager"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.empDesc" tabindex="84"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 자가/외주  -->
			<div class="field">
				<label><bean:message key="LABEL.selfVendorType"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.selfVendorTypeDesc" tabindex="90" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			
			<!-- 거래처 -->
			<div class="field">
				<label><bean:message key="LABEL.vendor"/></label>
				<div class="input_box">
                    <html:text property="maWoResultMstrDetailDTO.vendorDesc" tabindex="100" />
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
                </div>
			</div>
			<!-- 금액 -->
			<div class="field" id="amtDiv">
				<label><bean:message key="LABEL.amt"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.totAmt" tabindex="105" styleClass="num"/>
				</div>
			</div>
			
			<!-- 작업상세내용 -->
			<div class="field_long">
				<label><bean:message key="LABEL.woPerform"/></label>
				<div class="input_box">
					<html:textarea property="maWoResultMstrDetailDTO.perform" styleClass="ta50" tabindex="110" />
				</div>
			</div>
			
			<!-- 향후개선대책 -->
			<div class="field_long">
				<label><bean:message key="LABEL.pmAction"/></label>
				<div class="input_box">
					<html:textarea property="maWoResultMstrDetailDTO.pmAction" styleClass="ta50" tabindex="115" />
				</div>
			</div>
			
			<div class="field_divide"></div>
			<!-- 고장계통 -->
			<div class="field">
				<label><bean:message key="LABEL.failFs"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.fsCdDesc" tabindex="120"/>
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 계통설명 -->
			<div class="field">
				<label><bean:message key="LABEL.failFsRemark"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.fsDesc" tabindex="125" />
				</div>
			</div>
			<!-- 고장현상 -->
			<div class="field">
				<label><bean:message key="LABEL.moCd"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.moCdDesc" tabindex="120"/>
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 현상설명 -->
			<div class="field">
				<label><bean:message key="LABEL.moCdRemark"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.moDesc" tabindex="125" />
				</div>
			</div>
			
			<!-- 고장원인 -->
			<div class="field">
				<label><bean:message key="LABEL.caCd"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.caCdDesc" tabindex="130"/>
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 원인설명 -->
			<div class="field">
				<label><bean:message key="LABEL.caCdRemark"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.caDesc" tabindex="135" />
				</div>
			</div>
			<!-- 고장조치 -->
			<div class="field">
				<label><bean:message key="LABEL.reCd"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.reCdDesc" tabindex="140"/>
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 조치설명 -->
			<div class="field">
				<label><bean:message key="LABEL.reCdRemark"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.reDesc" tabindex="145" />
				</div>
			</div>
			
			
			
			<div class="field_divide"></div>
			
			<!-- 작업시작시간 -->
			<div class="field">
				<label class="lastcheck"><bean:message key="LABEL.woFromTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="maWoResultMstrDetailDTO.startDate"  tabindex="150" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="maWoResultMstrDetailDTO.startTime" tabindex="152"/>
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 설비고장시작 -->
			<div class="field">
				<label><bean:message key="LABEL.eqFailStartTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="maWoResultFailDetailDTO.eqDnStartDate" tabindex="160" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="maWoResultFailDetailDTO.eqDnStartTime" tabindex="162"/>
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			
			<!-- 작업종료시간-->
			<div class="field">
				<label class="lastcheck"><bean:message key="LABEL.woToTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="maWoResultMstrDetailDTO.endDate" tabindex="165" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="maWoResultMstrDetailDTO.endTime" tabindex="166" />
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 설비종료시간 -->
			<div class="field">
				<label><bean:message key="LABEL.eqFailEndTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="maWoResultFailDetailDTO.eqDnEndDate" tabindex="175" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="maWoResultFailDetailDTO.eqDnEndTime" tabindex="176" />
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 작업시간(분) -->
			<div class="field">
				<label class="lastcheck"><bean:message key="LABEL.woTimeMin"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.workTime" tabindex="177" styleClass="num"/>
				</div>
			</div>
			
			<!-- 설비고장시간(분) -->
			<div class="field">
				<label><bean:message key="LABEL.failTimeMin"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.eqDnWorkTime" tabindex="180" styleClass="num"/>
				</div>
			</div>
			
			<div class="field_divide"></div>
			
			<!-- 라인정지시작시간-->
			<div class="field">
				<label><bean:message key="LABEL.lnDownStartTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="maWoResultFailDetailDTO.lnDnStartDate" tabindex="190" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="maWoResultFailDetailDTO.lnDnStartTime" tabindex="192"/>
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<div class="field"> </div>
			<!-- 라인정지종료시간-->
			<div class="field">
				<label><bean:message key="LABEL.lnDownEndTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="maWoResultFailDetailDTO.lnDnEndDate" tabindex="195" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="maWoResultFailDetailDTO.lnDnEndTime" tabindex="196" />
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<div class="field"> </div>
			<!-- 라인정지(분) -->
			<div class="field">
				<label><bean:message key="LABEL.dnTimeMin"/></label>
				<div class="input_box">
					<html:text property="maWoResultFailDetailDTO.lnDnWorkTime" tabindex="197" styleClass="num"/>
				</div>
			</div>
		    <!-- 확정자 -->
			<div class="field">
				<label><bean:message key="LABEL.closeBy"/></label>
				<div class="input_read">
					<html:text property="maWoResultMstrDetailDTO.closeBy" tabindex="20" readonly="true"/>
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>