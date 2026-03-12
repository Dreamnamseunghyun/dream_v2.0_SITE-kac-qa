<%--===========================================================================
작업결과 - 상세(검교정-저울)
author  kim21017
version $Id: maWoResultPmSclMstrDetail.jsp,v 1.0 2015/12/04 04:13:54 kim21017 Exp $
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
var wkCtrDescAc;
var calCorpAc;

function loadPage() 
{	
	if(ckCreate(currentPageId)){
		goInput();
	}
	else 
	{
		goUpdate();
	}

	setTitle("maWoResultMstrDetailDTO.woNo","maWoResultMstrDetailDTO.wkOrDesc");
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusDesc'].readOnly="true";
	setForUpdate();
	 
	equipDescAc = new autoC({"maWoResultMstrDetailDTO.equipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo,
 	   "eq_status":"R+S",
 	   "eqctg_type":"TL"
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setKeyName("maWoResultMstrDetailDTO.equipId");
    equipDescAc.setAcResultMap({
        "maWoResultMstrDetailDTO.equipId":"equip_id"
        ,"maWoResultMstrDetailDTO.eqLocId":"eqloc_id"
        ,"maWoResultMstrDetailDTO.eqLocDesc":"eqLocDesc"
        ,"maWoResultMstrDetailDTO.pmCalibStdTpId":"pmcalibstdtp_id"
    });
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
    
    wkCtrDescAc = new autoC({"maWoResultMstrDetailDTO.wkCtrDesc":"description"});
    wkCtrDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    wkCtrDescAc.setTable("TAWKCTR");
    wkCtrDescAc.setAcResultMap({
        "maWoResultMstrDetailDTO.wkCtrId":"wkctr_id"
    });
    wkCtrDescAc.init();
    
    calCorpAc = new autoC({"maWoResultPmCalDTO.calCorpDesc":"description"});
    calCorpAc.setAcConditionMap({
          "comp_no":loginUser.compNo
       	, "dir_type":"CALIB_CORP"
  	   });
    calCorpAc.setTable("TACDUSRD");
    calCorpAc.setKeyName("maWoResultPmCalDTO.calCorpId");
    calCorpAc.setAcResultMap({
        "maWoResultPmCalDTO.calCorpId":"cdusrd_no"
    });
    calCorpAc.init();
    
    acSysDesc("maWoResultPmCalDTO.calRsltStatDesc","maWoResultPmCalDTO.calRsltStatId","CALIB_RSLT_STATUS", true);
    acSysDesc("maWoResultPmCalDTO.calTypeDesc","maWoResultPmCalDTO.calTypeId","CALIB_TYPE", true);
}

function afterBtnLoad()
{
	if(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value=="C")
	{
		hideBtn("CONFIRM");
		hideBtn("CHPART");
	}
	else if(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value=="P") //대기
	{
		hideBtn("CONFIRM");
	}
	else //진행
	{
		hideBtn("CHPART");
		showBtn("CONFIRM");
	}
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
		var _v = acSysCode("maWoResultMstrDetailDTO.woStatusId","maWoResultMstrDetailDTO.woStatusDesc","WO_STATUS");
    	_v.exec();
    	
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
	//완료버튼 감추기.
	$(".b_confirm").css("display","none");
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

	//작업일자 넣기
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkorDate'].value   = getToday();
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
	
	if(pageId == "maDocLibList" || pageId == "maWoResultSclCaDocLibList")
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
// 				if(checkRequireValue('maWoResultMstrDetailDTO.endDate','<bean:message key="LABEL.woDate"/>')) return;
				
				checkPoint();
			 }
			});
	 }
}
/**
 * 완료후 호출
 */
function afterConfirm(ajaxXmlDoc)
{
	 alertMessage1("<bean:message key='MESSAGE.MSG0015'/>");
	//작업상태 = C - 작업완료
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value = "C";
	valSysDirCode('maWoResultMstrDetailDTO.woStatusId', 'maWoResultMstrDetailDTO.woStatusDesc', 'WO_STATUS', true);
	//확정자명 = 로그인 유저
	maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.closeBy'].value = "<%=user.getEmpName()%>";
	if (parent.findGridRow)	parent.findGridRow(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value);
	// setDisableAll();
	if(maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.woStatusId'].value=="C")
	{
		$('.b_confirm').hide();	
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
	
	//strutsAction 셋팅.
	if(ckCreate(currentPageId)) maWoResultMstrDetailForm.strutsAction.value = '<%=MaWoResultMstrDetailAction.WO_RESULT_DETAIL_INPUT%>';
	else maWoResultMstrDetailForm.strutsAction.value = '<%=MaWoResultMstrDetailAction.WO_RESULT_DETAIL_UPDATE%>';
	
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
	//저장후 완료버튼 보이기
	$(".b_confirm").css("display","");
	//PDF 보이기.
	$(".b_pdf").css("display","");
	
	if(opener)
	{	//요처-처리사항(목록)에서 팝업창을 열었다면 저장시 요청-처리사항(목록) 조회 호출 
		if(opener.currentPageId == "maWoReqResList") opener.goSearch();
	}
 }
 
 /**
  * Print 버튼 클릭
  */
 function goPrint()
 {
 	
	 var url   = contextPath + "/maWoResultMstrDetail.do";
	 	var param = "maWoResultMstrDetailDTO.wkOrId="+ maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.wkOrId'].value;

	 	width  = 800;
		height = 500;
		sleft = (screen.width - width) / 2;
		stop = (screen.height - height) / 2;
		features = "left=" + sleft + ",top=" + stop;

		param = "strutsAction=" + <%=MaWoResultMstrDetailAction.WO_RESULT_PM_SCL_DETAIL_REPORT%> + "&" + param;
		
		var pos = "left=" + sleft + ",top=" + stop + "scrollbars=yes,status=no,toolbar=no" + 
			      ",resizable=yes,location=no,menu=no,width="+width+"px ,height="+height+"px";
		
		openWindowWithPost(url, "PRINT", param, pos);
 }
  
  function goPdf(){
 	 goPrint();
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
	<html:hidden property="maWoResultMstrDetailDTO.pWkOrId" />  <!-- 상위Work Order ID -->
 	<html:hidden property="maWoResultMstrDetailDTO.woGenType" />
 	<html:hidden property="maWoResultMstrDetailDTO.eqLocId" />
 	<html:hidden property="maWoResultMstrDetailDTO.wkCtrId" />
 	<html:hidden property="maWoResultMstrDetailDTO.parentWoId" />
 	<html:hidden property="maWoResultMstrDetailDTO.pmCalibStdTpId" />
 	<html:hidden property="maWoResultPmCalDTO.calCorpId" />
 	<html:hidden property="maWoResultPmCalDTO.calTypeId" />
 	<html:hidden property="maWoResultPmCalDTO.calRsltStatId" />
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
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 관련SOP# -->
			<div class="field">
				<label><bean:message key="LABEL.calibSopdocNo"/></label>
				<div class="input_box">
					<html:text property="maWoResultPmCalDTO.calibSopdocNo" tabindex="90"/>
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 검사일자 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.calDate"/></label>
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
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 작업그룹 -->
			<div class="field">
				<label><bean:message key="LABEL.wkCtr"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.wkCtrDesc" tabindex="95"/>
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 담당자 -->
			<div class="field">
				<label class="lastcheck"><bean:message key="LABEL.manager"/></label>
				<div class="input_box">
					<html:text property="maWoResultMstrDetailDTO.empDesc" tabindex="110"/>
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 검사기관 -->
			<div class="field">
				<label><bean:message key="LABEL.calCorp"/></label>
				<div class="input_box">
					<html:text property="maWoResultPmCalDTO.calCorpDesc" tabindex="40" />
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 검사환경  -->
			<div class="field">
				<label><bean:message key="LABEL.calEnv"/></label>
				<div class="input_box">
					<html:text property="maWoResultPmCalDTO.calEnv" tabindex="40" />
				</div>
			</div>
			<!-- 최종판정 -->
			<div class="field">
				<label><bean:message key="LABEL.calResStat"/></label>
				<div class="input_box">
					<html:text property="maWoResultPmCalDTO.calRsltStatDesc" tabindex="70" />
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 검사구분 -->
			<div class="field">
				<label><bean:message key="LABEL.calType"/></label>
				<div class="input_box">
					<html:text property="maWoResultPmCalDTO.calTypeDesc" tabindex="70" />
					<p class="open_spop">
						<a><span>조회</span></a>
					</p>
				</div>
			</div>
			<!-- 작업상세내용 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maWoResultMstrDetailDTO.perform" styleClass="ta50" tabindex="170" />
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>