<%--===========================================================================
작업결과 - 상세(예방작업-교체)
author  kim21017
version $Id: maWoResultPmRplMstrDetail.jsp,v 1.0 2015/12/04 04:13:54 kim21017 Exp $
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


/** 자동완성 변수  */
var equipDescAc;
var mainMngAc;
var deptAc;
var vendorDescAc;
var wkCtrAc;
var woAc;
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
		goTabPage("maWoResultPmRplCraftList");
		goTabPage("maWoResultPmRplPartList");
	}

	
	if(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value=="C"){
		//setDisableAll();
	}else{
		//setEnableAll();
	}
	setTitle("maWoResultMstrDetailDTO.woNo","maWoResultMstrDetailDTO.wkOrDesc");
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusDesc'].readOnly="true";
	setForUpdate();
	
	$("input[name='maWoResultMstrDetailDTO.endDate']").blur( function(){
		setWorkTime();
	});
	$("input[name='maWoResultMstrDetailDTO.endTime']").blur( function(){
		setWorkTime();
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

	woAc = new autoC({"maWoResultMstrDetailDTO.parentWoDesc":"woDesc"});
	woAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo,
 	   "wo_status":"C"
 	   });
	woAc.setTable("TAWORKORDER");
	woAc.setAcResultMap({
        "maWoResultMstrDetailDTO.parentWoId":"wkorId"
    });
	woAc.setKeyName("maWoResultMstrDetailDTO.parentWoId"); 
	woAc.init();
	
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
	sequenceNextVal('SQAWKOR_ID');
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
	
	if(pageId == "maDocLibList" || pageId == "maWoResultPmRplDocLibList")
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
 * 점검항목의 모든 결과값이 들어있는지 확인.
 */
var isValid = 0;

function checkPoint()
{
	isValid=0;
	
	var actionUrl = contextPath + "/maWoResultMstrDetail.do";
    var param =  "&strutsAction=" + '<%= MaWoResultMstrDetailAction.WO_RESULT_DETAIL_CHECKPOINT %>'
              +  "&" + FormQueryString(maWoResultMstrDetailForm);
    XMLHttpPostVal(actionUrl, param, 'setValidCheckPoint');
    
}
function setValidCheckPoint(ajaxXmlDoc)
{
	isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
	if(isValid == '0')
    {
		 maWoResultMstrDetailForm.strutsAction.value = '<%=MaWoResultMstrDetailAction.WO_RESULT_DETAIL_COMPLETE%>';
		 var actionUrl = contextPath + "/maWoResultMstrDetail.do";
			XMLHttpPost(actionUrl, FormQueryString(maWoResultMstrDetailForm), 'afterConfirm');
    }else{
    	alertMessage1("<bean:message key='MESSAGE.MSG0112' />");
    	return;
    }
	
}

/**
 * 작업완료
 */
 function goConfirm(){
	 if(checkIsUpdate(document)){
		 alertMessage1("<bean:message key='MESSAGE.MSG0033'/>");
		 
	 }else{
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
				
				
				<%-- var actionUrl = contextPath + "/maWoResultMstrDetail.do";
			    var param =  "&strutsAction=" + '<%= MaWoResultMstrDetailAction.WO_REC_CHECK_COUNT %>'
			              +  "&" + FormQueryString(maWoResultMstrDetailForm);
			    XMLHttpPostVal(actionUrl, param, 'afterCount'); --%>
			    
			    checkPoint();
		
			    maWoResultMstrDetailForm.strutsAction.value = '<%=MaWoResultMstrDetailAction.WO_RESULT_DETAIL_COMPLETE%>';
				//작업상태 = C - 작업완료
				maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value = "C";
				valSysDirCode('maWoResultMstrDetailDTO.woStatusId', 'maWoResultMstrDetailDTO.woStatusDesc', 'WO_STATUS', true);

			 }
			});
	 }
}

 function afterCount(ajaxXmlDoc)
 {
 	var isCount=0;
 	isCount = parseXmlDoc(ajaxXmlDoc, 'DESC');

 	if(isCount==0||isCount=="0"||isCount=='0')
 	{
 		alertMessage1("<bean:message key='MESSAGE.MSG053'/>");
 		return;	
 	}
 	//작업시간이 미래라면 완료 처리 안됨
	var todayStr = getToday().split("-").join("");
	var startDate = maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.startDate'].value;
	startDate = startDate.split("-").join("");
	
	if(todayStr < startDate)
	{
		alertMessage1("<bean:message key='MESSAGE.MSG0034'/>");
		return;
	}
	checkPoint();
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
// 	 setDisableAll();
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
	var actionUrl = contextPath + "/maWoResultMstrDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maWoResultMstrDetailForm), 'afterSave');
}

/**
 * Time 세팅되고 호출되는 Callback
 */
function afterSetTime(_name)
{
	setWorkTime();
}

/**
 * Date 세팅되고 호출되는 Callback
 */
function afterSetDate(_name)
{
	setWorkTime();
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
	//PDF 보이기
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
  
function goShowdoc()
{
	//maWoResultMstrDetailDTO.equipId
	var equipId = maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.equipId'].value;
	
	openEquipDocPopup(equipId);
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

function chkApprType(woStatus)
{
	var apprType = '';
	// P:계획  R:진행
	if(woStatus=="P"||woStatus=="PR"||woStatus=="PP"||woStatus=="PC"||woStatus=="PD")
	{
		apprType = 'WOPRPL';
	}
	else if(woStatus=="R"||woStatus=="RR"||woStatus=="RP"||woStatus=="RC"||woStatus=="RD")
	{
		apprType = 'WORRPL';
	}
	return apprType;
}

/*
 * 결재
 */
function goApproval()
{
    var manualId = maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value;

    appAction(manualId, chkApprType(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value));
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
   goClose('maWoResultPmRplMstrDetail');
}

/*
 * 회수
 */
function goWithdraw()
{
	var url = contextPath + "/appReqDetail.do"; 
	var param = "&strutsAction=" + '<%=AppReqDetailAction.APP_REQ_WITHDRAW%>' +
	"&" + "appReqDetailDTO.objectId=" + maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value +
	"&" + "appReqDetailDTO.apprType=" + chkApprType(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value);
	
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
	"&" + "appReqDetailDTO.apprType=" + chkApprType(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value);
	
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
	<html:hidden property="maWoResultMstrDetailDTO.empId" />
	<html:hidden property="maWoResultMstrDetailDTO.shiftTypeId" />
	<html:hidden property="maWoResultMstrDetailDTO.vendorId" />
	<html:hidden property="maWoResultMstrDetailDTO.selfVendorType" />
	<html:hidden property="maWoResultMstrDetailDTO.pWkOrId" />  <!-- 상위Work Order ID -->
 	<html:hidden property="maWoResultMstrDetailDTO.woGenType" />
 	<html:hidden property="maWoResultMstrDetailDTO.eqLocId" />
 	<html:hidden property="maWoResultMstrDetailDTO.wkCtrId" />
 	<html:hidden property="maWoResultMstrDetailDTO.parentWoId" />
 	<html:hidden property="maWoResultMstrDetailDTO.pmCalibStdTpId" />
 	
 	<html:hidden property="maWoResultMstrDetailDTO.bdlstId" /><!--NOTAM사용시 반드시 선언  -->
 	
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
			<div class="field_blank"></div>
			<!-- 작업일자 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.wkorDate"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.wkorDate" tabindex="80" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 담당부서 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.manageDept"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.deptDesc" tabindex="90"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.wkCtr"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.wkCtrDesc" tabindex="95"/>
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 교대조. -->
			<div class="field">
				<label><bean:message key="LABEL.shiftType"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.shiftTypeDesc" tabindex="100" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 담당자 -->
			<div class="field">
				<label class="lastcheck"><bean:message key="LABEL.manager"/></label>
				<div class="input_box" id="equipDiv">
					<html:text property="maWoResultMstrDetailDTO.empDesc" tabindex="110"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 자가/외주  -->
			<div class="field">
				<label><bean:message key="LABEL.selfVendorType"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.selfVendorTypeDesc" tabindex="120" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 거래처 -->
			<div class="field">
				<label><bean:message key="LABEL.vendor"/></label>
				<div class="input_box">
                    <html:text property="maWoResultMstrDetailDTO.vendorDesc" tabindex="130" />
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
                </div>
			</div>
			<div class="field_long_blank"></div>
			
			<!-- 작업시작시간 -->
			<div class="field">
				<label class="lastcheck"><bean:message key="LABEL.woFromTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="maWoResultMstrDetailDTO.startDate"  tabindex="140" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="maWoResultMstrDetailDTO.startTime"   tabindex="145"/>
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
        	 <!-- 원인 W/O # -->
        	 <div class="field">
        	 	<label><bean:message key="LABEL.parentWoNo"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maWoResultMstrDetailDTO.parentWoDesc" tabindex="148" />
                    <p id="wnameSchBtn" class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
        	 	</div>
        	 </div>
			<!-- 작업종료시간-->
			<div class="field">
				<label class="lastcheck"><bean:message key="LABEL.woToTime"/></label>
				<div class="datetime_wrap">
					<div class="input_box input_carendar">
						<html:text property="maWoResultMstrDetailDTO.endDate" tabindex="150" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box">
						<html:text property="maWoResultMstrDetailDTO.endTime" tabindex="155" />
						<p class="open_time"><span>시간</span></p>
					</div>
				</div>
			</div>
			<!-- 소요시간 -->
			<div class="field">
				<label><bean:message key="LABEL.woTimeMin"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.workTime" tabindex="160" styleClass="num"/>
				</div>
			</div>
			
			<!-- 금액 -->
			<div class="field" id="amtDiv">
				<label><bean:message key="LABEL.amt"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.totAmt" tabindex="165" styleClass="num"/>
				</div>
			</div>
			<!-- 확정자 -->
			<div class="field">
				<label><bean:message key="LABEL.closeBy"/></label>
				<div class="input_read" >
					<html:text property="maWoResultMstrDetailDTO.closeBy" tabindex="20" readonly="true"/>
				</div>
			</div>
			<!-- 작업상세내용 -->
			<div class="field_long">
				<label><bean:message key="LABEL.woPerform"/></label>
				<div class="input_box">
					<html:textarea property="maWoResultMstrDetailDTO.perform" styleClass="ta50" tabindex="170" />
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>