<%--===========================================================================
author  youngjoo38
version $Id:$ 
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ page import="dream.work.pm.list.action.WorkPmiDInsDetailAction" %>
<%@ page import="dream.work.pm.list.action.MaPmMstrListAction" %>
<%@ page import="common.bean.User"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html:html>
<head>
<!-- 시간점검목록 -->
<title><bean:message key='LABEL.woNo' /></title>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
<!-- //

/** 자동완성 변수 */

var empAc, equipAc, closeByAc;

function loadPage() 
{	
	// 확정 취소 버튼 숨김
	$('.b_canconfirm').hide();
	
    workPmiDInsDetailForm.elements['maPmMstrCommonDTO.pmId'].value = workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.pmId'].value;
    
    if(ckCreate(currentPageId)) goInput();
    else goUpdate();

    $("input[name='workPmiDInsDetailDTO.startDate']").blur( function(){
       setWorkTime();
     });
    $("input[name='workPmiDInsDetailDTO.endDate']").blur( function(){
       setWorkTime();
     });
    $("input[name='workPmiDInsDetailDTO.startTime']").blur( function(){
 	      setWorkTime();
     });
    $("input[name='workPmiDInsDetailDTO.endTime']").blur( function(){
 	      setWorkTime();
     });
    
    //교대조 세팅
    acSysDesc("workPmiDInsDetailDTO.shiftTypeDesc","workPmiDInsDetailDTO.shiftTypeId","SHIFT_TYPE",true);
  
    setDisable(document.getElementsByName("disableDiv"));
    
    setTitle("workPmiDInsDetailDTO.pmInsDListNo", "workPmiDInsDetailDTO.description");
    //For Save
    setForUpdate();
    
    if(""==workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.startTime'].value
    		&& ""==workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.endTime'].value)
    {
    	workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.startTime'].value   = getMinusTime(false,1);
        workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.endTime'].value   = getTime(false);
    }
    
    workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.pmTypeId'].value   = "HINS";
    
    // 사원 자동완성
    empAc = new autoC({"workPmiDInsDetailDTO.empDesc":"emp_name"});
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "workPmiDInsDetailDTO.empId":"emp_id"
    });
    empAc.setKeyName("workPmiDInsDetailDTO.empId");
    empAc.init();

    // 담당부서 자동완성
    deptAc = new autoC({"workPmiDInsDetailDTO.deptDesc":"description"});
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "workPmiDInsDetailDTO.deptId":"dept_id"
    });
    deptAc.setKeyName("workPmiDInsDetailDTO.deptId");
    deptAc.init();
    
    // 확정자명 자동완성
    closeByAc = new autoC({"workPmiDInsDetailDTO.closeBy":"emp_name"});
    closeByAc.setTable("TAEMP");
    closeByAc.setAcResultMap({
        "workPmiDInsDetailDTO.closeById":"emp_id"
    });
    closeByAc.setKeyName("workPmiDInsDetailDTO.closeById");
    closeByAc.init();
    
    // 작업그룹 자동완성
    wkCtrAc = new autoC({"workPmiDInsDetailDTO.wkCtrDesc":"description"});
    wkCtrAc.setTable("TAWKCTR");
    wkCtrAc.setAcResultMap({
        "workPmiDInsDetailDTO.wkCtrId":"wkctr_id"
    });
    wkCtrAc.setKeyName("workPmiDInsDetailDTO.wkCtrId");
    wkCtrAc.init();
    
    // 측정시간 자동완성
    acSysDesc("workPmiDInsDetailDTO.measureTime","workPmiDInsDetailDTO.measureTime","MEASURE_TIME",true);
    /** 작업분류*/
    acSysDesc("workPmiDInsDetailDTO.workKindDesc","workPmiDInsDetailDTO.workKind","WORK_KIND",true);
    /** 회차 */
    acSysDesc("workPmiDInsDetailDTO.workNumberDesc","workPmiDInsDetailDTO.workNumberId","WORKNUM_LIST",true);
    
    // 설비 자동완성 
    equipAc = new autoC({"workPmiDInsDetailDTO.equipDesc":"description"});
    equipAc.setTable("TAEQUIPMENT");
    equipAc.setKeyName("workPmiDInsDetailDTO.equipId");
    equipAc.setAcResultMap({
        "workPmiDInsDetailDTO.eqLocDesc":"eqLocDesc",
        "workPmiDInsDetailDTO.equipId":"equip_id"
    });
    equipAc.init();

    if(workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.schedStatusId'].value=="C")
	{
    	setDisableAll();
    	$(".b_canconfirm").css("display","");
    	$(".b_audtraillink").css("display","");
    	$('.b_confirm').hide();
	}
    else
    {
    	setEnableAll();
    	$(".b_confirm").css("display","");
    	$('.b_canconfirm').hide();
    }
    
    setWorkTime();
    
    if(workPmiDInsDetailForm.strutsAction.value == '<%=WorkPmiDInsDetailAction.DETAIL_INIT_RPT%>')
    {
    	//$('#rptCtrl').hide();
    }
}

/**
 * 입력
 */
function goInput()
{
	setEnableAll();
    sequenceNextVal('SQAPMINSDLIST_ID');

    workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.schedStatusId'].value = "P";
    workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.schedStatusDesc'].value = "계획";
    valSysDir('workPmiDInsDetailDTO.schedStatusId', 'workPmiDInsDetailDTO.schedStatusDesc', 'PMINSDLIST_STATUS', true);
    
    //출력버튼 감추기.
    $(".b_print").css("display","none");
  
    //교대조 세팅
    if(loginUser.shiftType!='null'){
        workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.shiftTypeId'].value = loginUser.shiftType;
        workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.shiftTypeDesc'].value = loginUser.shiftTypeDesc;
    }
 	//담당자 자동완성 (로그인 유저)
	workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.empId'].value = loginUser.empId;
	workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.empDesc'].value   = loginUser.empName;
 	
	//담당부서 자동완성 (로그인 유저)
	workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.deptId'].value = loginUser.deptId;
	workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.deptDesc'].value   = loginUser.deptDesc;
	
    //작업시작일자, 종료일자 넣기.
    workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.startDate'].value   = getToday();
    workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.endDate'].value   = getToday();
    
    //작업시작시간(1시간전), 종료시간(현재시간) 넣기.
    workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.startTime'].value   = getMinusTime(false,1);
    workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.endTime'].value   = getTime(false);
    
    //작업그룹
    if(loginUser.wkctrId!='null')
    {
    	workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.wkCtrId'].value     = loginUser.wkctrId;
        workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.wkCtrDesc'].value   = loginUser.wkctrDesc;
    }
}

function setSequenceVal(sequenceVal)
{
    workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.pmInsDListId'].value = sequenceVal;
    workPmiDInsDetailForm.elements['workPmiDInsCommonDTO.pmInsDListId'].value = sequenceVal;
    
    workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.wkorDate'].value = getToday();
}

// 작업시간
function setWorkTime(){
    var startDate = workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.startDate'].value;
    var startTime = workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.startTime'].value;
    var endDate = workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.endDate'].value;
    var endTime = workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.endTime'].value;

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
            workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.endTime'].value = "";
            alertMessage1("<bean:message key='MESSAGE.MSG0110' />");
            workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.endTime'].focus();
            return;
        }
        else
        {
//             var tempTime = Math.floor((eDate.getTime() - sDate.getTime())/60000);
//             workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.workTime'].value = setNumberFormat(tempTime);
            
            workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.workTime'].value = setNumberFormat(getMinInterval(workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.startDate'], workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.startTime'], workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.endDate'],workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.endTime']));
        }
        
    }
 }

/**
 * 수정
 */
function goUpdate()
{
	if(workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.schedStatusId'].value=="C")
	{
    	$(".b_canconfirm").css("display","");
    	$('.b_confirm').hide();	
	}
    else
    {
    	$(".b_confirm").css("display","");
    	$('.b_canconfirm').hide();	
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

    if(ckCreate(currentPageId)) workPmiDInsDetailForm.strutsAction.value = "<%=WorkPmiDInsDetailAction.DETAIL_INPUT%>";
    else workPmiDInsDetailForm.strutsAction.value = "<%=WorkPmiDInsDetailAction.DETAIL_UPDATE%>";
    
//     workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.startTime'].value = workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.endTime'].value;
    
    // 작업시간 확인
    setWorkTime();
    var actionUrl = contextPath + "/workPmiDInsDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(workPmiDInsDetailForm),'afterSave');

}

/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc) {
    //=====================================
    if (!checkHttpXml(ajaxXmlDoc))
        return;
    //=====================================
    if (parent.findGridRow)
        parent.findGridRow(workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.pmInsDListId'].value);

    workPmiDInsDetailForm.elements['workPmiDInsCommonDTO.pmInsDListId'].value = workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.pmInsDListId'].value;
    getTopPage().afterSaveAll(currentPageId);
    setTitle("workPmiDInsDetailDTO.pmInsDListNo");
    
    //저장후 완료버튼 보이기
    $(".b_confirm").css("display","");
    $('.b_canconfirm').hide();
}
/**
 * 점검항목의 모든 결과값이 들어있는지 확인.
 */
var isValid = 0;

function checkPoint()
{
   isValid=0;
   
   var actionUrl = contextPath + "/workPmiDInsDetail.do";
    var param =  "&strutsAction=" + '<%= WorkPmiDInsDetailAction.WORK_PMI_DETAIL_CHECKPOINT %>'
              +  "&" + FormQueryString(workPmiDInsDetailForm);
    XMLHttpPostVal(actionUrl, param, 'setValidCheckPoint');
    
}
function setValidCheckPoint(ajaxXmlDoc)
{
   isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
   if(isValid == '0' || isValid == '1')
    {
        if (isValid == '1'){
            // 점검항목 결과에 '이상'이 존재합니다.
            // 유지보수일지 기입 必
            getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.Z180.320'/>", function(result){
                if(result){
                    goConfirmAction();
                }else{
                    return;
                }
            });
        } else {
            goConfirmAction();
        }
    }else{
       alertMessage1("<bean:message key='MESSAGE.MSG0112' />");
       return;
    }
}

function goConfirmAction(){
    workPmiDInsDetailForm.strutsAction.value = '<%=WorkPmiDInsDetailAction.WORK_PMI_DETAIL_COMPLETE%>';
    var actionUrl = contextPath + "/workPmiDInsDetail.do";

    setModal('<bean:message key="MESSAGE.MSG0083"/>');

    XMLHttpPost(actionUrl, FormQueryString(workPmiDInsDetailForm), 'afterConfirm');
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
               if(checkRequireValue('workPmiDInsDetailDTO.endDate','<bean:message key="LABEL.woDate"/>')) return;
               
               //작업시간이 미래라면 완료 처리 안됨
               var todayStr = getToday().split("-").join("");
               var startDate = workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.startDate'].value;
               startDate = startDate.split("-").join("");
               
               if(todayStr < startDate)
               {
                   alertMessage1("<bean:message key='MESSAGE.MSG0034'/>");
                   return;
               }
               checkEqLoc('confirm');
            }
       });
    }
}
 /**
  * 완료후 호출
  */
function afterConfirm(ajaxXmlDoc)
{
   //clear modal
   closeModal();
	
   alertMessage1("<bean:message key='MESSAGE.MSG0015'/>");
   //작업상태 = C - 작업완료
   workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.schedStatusId'].value = "C";
   valSysDirCode('workPmiDInsDetailDTO.schedStatusId', 'workPmiDInsDetailDTO.schedStatusDesc', 'PMSCHED_STATUS', true);
   //확정자명 = 로그인 유저
   if (parent.findGridRow) parent.findGridRow(workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.pmInsDListId'].value);
   
   	setDisableAll();
	$(".b_canconfirm").css("display","");
	$(".b_audtraillink").css("display","");
}
//시설 lvl, 로그인 사용자 lvl 비교 (0 = 사용자 lvl이 낮음 / 1 = 사용자 lvl이 높음)
function checkEqLoc(btnType) {
	isValid = 0;
	
	if(<%="".equals(user.getEqLocId()) || "null".equals(user.getEqLocId())%>) {
    	alertMessage1("<bean:message key='MESSAGE.MSG0242' />");
    	return
    } else {
    	var actionUrl = contextPath + "/workPmiDInsDetail.do";
        var param =  "&strutsAction=" + '<%= WorkPmiDInsDetailAction.EQ_LOC_CHECK %>'
                  +  "&" + FormQueryString(workPmiDInsDetailForm);
        
    	if (btnType == 'canConfirm') {
    		XMLHttpPostVal(actionUrl, param, 'beforeCanConfirm');
    	} else if(btnType == 'confirm') {
    		XMLHttpPostVal(actionUrl, param, 'beforeConfirm');
    	}	
    }
}

// lvl비교 후 확정 전
function beforeConfirm(ajaxXmlDoc) {
	isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
	
	if(isValid == '1') {
		checkPoint();
	} else {
		alertMessage1("<bean:message key='MESSAGE.MSG0242' />");
	    return;
	}
}
//lvl비교 후 확정취소 전
function beforeCanConfirm(ajaxXmlDoc) {
	isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
	if(isValid == '1') {
		getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0240'/>", function(result){
			if(result){
				workPmiDInsDetailForm.strutsAction.value = '<%=WorkPmiDInsDetailAction.WORK_PMI_DETAIL_CANCEL%>';
		 		
				var actionUrl = contextPath + "/workPmiDInsDetail.do";

				setModal('<bean:message key="MESSAGE.MSG0083"/>');
				  
				XMLHttpPost(actionUrl, FormQueryString(workPmiDInsDetailForm), 'afterCanConfirm');
			}
		});
	} else {
		alertMessage1("<bean:message key='MESSAGE.MSG0242' />");
	    return;
	}
}
  
/**
 *  확정 취소
 */
function goCanconfirm() {
	checkEqLoc('canConfirm');
}
/*
function isWorkResultApprStatusCheck()
{
	var actionUrl = contextPath + "/workPmiDInsDetail.do";
    var param =  "&strutsAction=" + '<%= WorkPmiDInsDetailAction.IS_WORK_RESULT_APPR_STATUS_CHECK %>'
              +  "&" + FormQueryString(workPmiDInsDetailForm);
    XMLHttpPostVal(actionUrl, param, 'setIsWorkResultApprStatusCheck');	
}

function setIsWorkResultApprStatusCheck(ajaxXmlDoc)
{	 	
 	rtnMsg = parseXmlDoc(ajaxXmlDoc, 'DESC');

 	if("-1"!=rtnMsg)
 	{
 	   	closeModal();
 	    alertMessage1(rtnMsg);
     } 
 	else
 	{
 		checkEqLoc('canConfirm');
 	}
}
*/
/**
 * 확정 취소 후 호출
 */
function afterCanConfirm(ajaxXmlDoc)
{
    //clear modal
    closeModal();
    
	alertMessage1("<bean:message key='MESSAGE.MSG0241'/>"); // 메시지 출력(취소 처리 하였습니다.) 
	//작업상태 = S - 계획확정
	workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.schedStatusId'].value = "S";
	valSysDirCode('workPmiDInsDetailDTO.schedStatusId', 'workPmiDInsDetailDTO.schedStatusDesc', 'PMSCHED_STATUS', true);
	
	if (parent.findGridRow)	parent.findGridRow(workPmiDInsDetailForm.elements['workPmiDInsDetailDTO.pmInsDListId'].value);
	
	setEnableAll();
	$('.b_canconfirm').hide();
}
function goOpen(pageId)
{
    goTabPage(pageId);
}

function goTabPage(pageId) 
{
    var form = document.workPmiDInsDetailForm;
    goCommonTabPage(form, '' , pageId);
       
}

/*
 * Audit Trail 보기
 */
function goAudtraillink()
{
	var objectId = workPmiDInsDetailForm.elements['workPmiDInsCommonDTO.pmInsDListId'].value;
	var fileName = currentPageId;

	if(typeof objectId=="undefined") return;

	goAudTrailList(objectId, fileName);
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

    <html:form action="/workPmiDInsDetail">
        <html:hidden property="strutsAction" />
        <html:hidden property="currentPageId"/>
        <html:hidden property="workPmiDInsCommonDTO.popupPmId"/>
        <html:hidden property="workPmiDInsCommonDTO.pmInsDListId"/>  <!-- Key -->
        <html:hidden property="workPmiDInsDetailDTO.pmInsDListId"/>  <!-- Key -->
		<html:hidden property="maPmMstrCommonDTO.pmId"/>
		<html:hidden property="workPmiDInsDetailDTO.pmId"/>
		<html:hidden property="workPmiDInsDetailDTO.wkOrId"/>
		<html:hidden property="workPmiDInsDetailDTO.deptId"/>
		<html:hidden property="workPmiDInsDetailDTO.equipId"/>
		<html:hidden property="workPmiDInsDetailDTO.empId"/>
		<html:hidden property="workPmiDInsDetailDTO.eqLocId"/>
		<html:hidden property="workPmiDInsDetailDTO.eqCtgId"/>
		<html:hidden property="workPmiDInsDetailDTO.woTypeId"/>
		<html:hidden property="workPmiDInsDetailDTO.pmTypeId"/>
		<html:hidden property="workPmiDInsDetailDTO.isLawEqId"/>
		<html:hidden property="workPmiDInsDetailDTO.mainMngId"/>
		<html:hidden property="workPmiDInsDetailDTO.subMngId"/>
		<html:hidden property="workPmiDInsDetailDTO.shiftTypeId"/>
		<html:hidden property="workPmiDInsDetailDTO.wkCtrId"/>
		<html:hidden property="workPmiDInsDetailDTO.selectedWkorId"/>
		<html:hidden property="workPmiDInsDetailDTO.eqCtgTypeId"/>
		<html:hidden property="workPmiDInsDetailDTO.closeById"/>
		<html:hidden property="workPmiDInsDetailDTO.schedStatusId"/>
		<html:hidden property="workPmiDInsDetailDTO.workKind"/>
		<html:hidden property="workPmiDInsDetailDTO.workNumberId"/>
		<html:hidden property="workPmiDInsDetailDTO.apprDate"/>
		<html:hidden property="workPmiDInsDetailDTO.apprBy"/>
		<html:hidden property="workPmiDInsDetailDTO.reviewDate"/>
		<html:hidden property="workPmiDInsDetailDTO.reviewBy"/>
        
        <div class="article_box" id="rptCtrl">
            <div class="form_box">
	        <!-- 결과No -->
            <div class="field">
                <label><bean:message key="LABEL.resultNo"/></label>
                <div class="input_read" name ="disableDiv">
                    <html:text property="workPmiDInsDetailDTO.pmInsDListNo" tabindex="10" readonly="true"/>
                </div>
            </div>
            <!-- WO상태 -->
            <div class="field">
                <label><bean:message key="LABEL.woStatus"/></label>
                <div class="input_read">
                    <html:text property="workPmiDInsDetailDTO.schedStatusDesc" tabindex="20" readonly="true"/>
                </div>
            </div>
            <!-- 작업종류  -->
            <div class="field">
                <label><bean:message key="LABEL.woType"/></label>
                <div class="input_read">
                    <html:text property="workPmiDInsDetailDTO.woTypeDesc" tabindex="30" readonly="true" />
                </div>
            </div>
            <!-- 작업형태  -->
            <div class="field">
                <label><bean:message key="LABEL.pmType"/></label>
                <div class="input_read">
                    <html:text property="workPmiDInsDetailDTO.pmTypeDesc" tabindex="40" readonly="true" />
                </div>
            </div>
            <!-- 작업분류  -->
            <div class="field">
                <label><bean:message key="LABEL.workKind"/></label>
                <div class="input_read">
                    <html:text property="workPmiDInsDetailDTO.workKindDesc" tabindex="45" readonly="true" />
                </div>
            </div>
            <!-- <div class="field_divide"></div> -->
            
            <!-- 작업명 -->
            <div class="field_long">
                <label><bean:message key="LABEL.woName"/></label>
                <div class="input_box">
                    <html:text property="workPmiDInsDetailDTO.description" tabindex="50" />
                </div>
            </div>
            <!-- 시설물 -->
            <div class="field">
                <label><bean:message key="CODESET.EQCTG_TYPE"/></label>
                <div class="input_box">
                    <html:text property="workPmiDInsDetailDTO.equipDesc" tabindex="60" />
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
                </div>
            </div>
            <!-- 회차 -->
            <div class="field">
                <label><bean:message key="LABEL.calibPointType"/></label>
                <div class="input_box">
                    <html:text property="workPmiDInsDetailDTO.workNumberDesc" tabindex="60"/>
                   <p class="open_spop">
                    <a>
                      <span>조회</span>
                    </a>
                </div>
            </div>
            <!-- <div class="field_blank"></div> -->
            <!-- 작업일자 -->
            <div class="field">
                <label class="check"><bean:message key="LABEL.inspectDate"/></label>
                <div class="input_box">
                    <html:text property="workPmiDInsDetailDTO.wkorDate" tabindex="70" />
                    <p class="open_calendar"><span>날짜</span></p>
                </div>
            </div>
            <!-- 담당부서 -->
            <div class="field">
                <label><bean:message key="LABEL.manageDept"/></label>
                <div class="input_box">
                    <html:text property="workPmiDInsDetailDTO.deptDesc" tabindex="80"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
            <!-- 작업그룹 -->
            <div class="field">
                <label><bean:message key="LABEL.wkCtr"/></label>
                <div class="input_box">
                    <html:text property="workPmiDInsDetailDTO.wkCtrDesc" tabindex="90"/>
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
                </div>
            </div>
            <!-- 교대조 -->
            <div class="field">
                <label><bean:message key="LABEL.shiftType"/></label>
                <div class="input_box">
                    <html:text property="workPmiDInsDetailDTO.shiftTypeDesc" tabindex="100" />
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
            <!-- 담당자 -->
            <div class="field">
                <label class="check"><bean:message key="LABEL.manager"/></label>
                <div class="input_box">
                    <html:text property="workPmiDInsDetailDTO.empDesc" tabindex="110"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
            
            <!-- <div class="field_long_blank"></div> -->
            
            <!-- 운전시간 -->
            <div class="field">
               <label><bean:message key="LABEL.operatingTime"/></label>
               <div class="input_box">
                   <html:text property="workPmiDInsDetailDTO.operatingTime" tabindex="120" />
               </div>
            </div>
             
            <!-- 측정시간 -->
            <div class="field">
               <label><bean:message key="LABEL.measureTime"/></label>
               <div class="input_box">
                   <html:text property="workPmiDInsDetailDTO.measureTime" tabindex="130" />
                   <p class="open_spop"><a><span>조회</span></a></p>
               </div>
            </div>
            <!-- 작업시작시간 -->
            <div class="field">
                <label class="lastcheck"><bean:message key="LABEL.woFromTime"/></label>
                <div class="datetime_wrap">
                    <div class="input_box input_carendar">
                        <html:text property="workPmiDInsDetailDTO.startDate"  tabindex="140" />
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                    <div class="input_box">
                        <html:text property="workPmiDInsDetailDTO.startTime"   tabindex="150"/>
                        <p class="open_time"><span>시간</span></p>
                    </div>
                </div>
            </div>
            <!-- 확정자명 -->
            <div class="field">
                <label><bean:message key="LABEL.closeBy"/></label>
                <div class="input_box" >
                    <html:text property="workPmiDInsDetailDTO.closeBy" tabindex="160" />
                    <p class="open_spop">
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
                        <html:text property="workPmiDInsDetailDTO.endDate" tabindex="170" />
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                    <div class="input_box">
                        <html:text property="workPmiDInsDetailDTO.endTime" tabindex="180" />
                        <p class="open_time"><span>시간</span></p>
                    </div>
                </div>
            </div>
            <!-- 작업시간(분) -->
            <div class="field">
                <label><bean:message key="LABEL.woTimeMin"/></label>
                <div class="input_box">
                    <html:text property="workPmiDInsDetailDTO.workTime" tabindex="190" styleClass="num"/>
                </div>
            </div>
            <!-- 변경사유 -->
			<div class="field">
				<label><bean:message key="LABEL.changeReason"/></label>
				<div class="input_box">
					<html:text property="workPmiDInsDetailDTO.changeReason" tabindex="210"/>
				</div>
			</div>
            <!-- 비고 -->
            <div class="field_long">
                <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                    <html:textarea property="workPmiDInsDetailDTO.remark" styleClass="ta50" tabindex="200" />
                </div>
            </div>
            </div>
            <!-- End of Form_box -->
        </div>
        <!-- End of Article_box -->
    </html:form>
</body>
</html:html>
