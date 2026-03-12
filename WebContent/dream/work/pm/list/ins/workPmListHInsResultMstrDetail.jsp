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
<%@ page import="dream.work.pm.list.action.WorkPmListHInsResultMstrDetailAction" %>
<%@ page import="dream.work.pm.list.action.MaPmMstrListAction" %>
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
    workPmListHInsResultMstrDetailForm.elements['maPmMstrCommonDTO.pmId'].value = workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.pmId'].value;
    
    if(ckCreate(currentPageId)) goInput();
    else goUpdate();
    
    
    //교대조 세팅
    acSysDesc("workPmListHInsResultMstrDetailDTO.shiftTypeDesc","workPmListHInsResultMstrDetailDTO.shiftTypeId","SHIFT_TYPE",true);
  
    setDisable(document.getElementsByName("disableDiv"));
    
    setTitle("workPmListHInsResultMstrDetailDTO.description");
    //For Save
    setForUpdate();
    
    if(""==workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.startTime'].value
    		&& ""==workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.endTime'].value)
    {
    	workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.startTime'].value   = getMinusTime(false,1);
        workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.endTime'].value   = getTime(false);
    }
    
    workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.pmTypeId'].value   = "HINS";
    
    // 사원 자동완성
    empAc = new autoC({"workPmListHInsResultMstrDetailDTO.empDesc":"emp_name"});
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "workPmListHInsResultMstrDetailDTO.empId":"emp_id"
    });
    empAc.setKeyName("workPmListHInsResultMstrDetailDTO.empId");
    empAc.init();

    // 담당부서 자동완성
    deptAc = new autoC({"workPmListHInsResultMstrDetailDTO.deptDesc":"description"});
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "workPmListHInsResultMstrDetailDTO.deptId":"dept_id"
    });
    deptAc.setKeyName("workPmListHInsResultMstrDetailDTO.deptId");
    deptAc.init();
    
    // 확정자명 자동완성
    closeByAc = new autoC({"workPmListHInsResultMstrDetailDTO.closeBy":"emp_name"});
    closeByAc.setTable("TAEMP");
    closeByAc.setAcResultMap({
        "workPmListHInsResultMstrDetailDTO.closeById":"emp_id"
    });
    closeByAc.setKeyName("workPmListHInsResultMstrDetailDTO.closeById");
    closeByAc.init();
    
    // 작업그룹 자동완성
    wkCtrAc = new autoC({"workPmListHInsResultMstrDetailDTO.wkCtrDesc":"description"});
    wkCtrAc.setTable("TAWKCTR");
    wkCtrAc.setAcResultMap({
        "workPmListHInsResultMstrDetailDTO.wkCtrId":"wkctr_id"
    });
    wkCtrAc.setKeyName("workPmListHInsResultMstrDetailDTO.wkCtrId");
    wkCtrAc.init();
    
    // 측정시간 자동완성
    acSysDesc("workPmListHInsResultMstrDetailDTO.measureTime","workPmListHInsResultMstrDetailDTO.measureTime","MEASURE_TIME",true);
 
    
    
    // 설비 자동완성 
    equipAc = new autoC({"workPmListHInsResultMstrDetailDTO.equipDesc":"description"});
    equipAc.setTable("TAEQUIPMENT");
    equipAc.setKeyName("workPmListHInsResultMstrDetailDTO.equipId");
    equipAc.setAcResultMap({
        "workPmListHInsResultMstrDetailDTO.eqLocDesc":"eqLocDesc",
        "workPmListHInsResultMstrDetailDTO.equipId":"equip_id"
    });
    equipAc.init();
    
    // maWoResultPmRplMstrDetail 참고해서 시간 및 날짜 세팅해야함.
    setWorkTime();
    
}

/**
 * 입력
 */
function goInput()
{
	setEnableAll();
    sequenceNextVal('SQAPMINSHLIST_ID');

    workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.woStatus'].value = "P";
    workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.woStatusDesc'].value = "P";
    valSysDir('workPmListHInsResultMstrDetailDTO.woStatus', 'workPmListHInsResultMstrDetailDTO.woStatusDesc', 'WO_STATUS', true);
    
    //출력버튼 감추기.
    $(".b_print").css("display","none");
  
    //교대조 세팅
    if(loginUser.shiftType!='null'){
        workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.shiftTypeId'].value = loginUser.shiftType;
        workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.shiftTypeDesc'].value = loginUser.shiftTypeDesc;
    }
 	//담당자 자동완성 (로그인 유저)
	workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.empId'].value = loginUser.empId;
	workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.empDesc'].value   = loginUser.empName;
 	
	//담당부서 자동완성 (로그인 유저)
	
	workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.deptId'].value = loginUser.deptId;
	workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.deptDesc'].value   = loginUser.deptDesc;
	
	//작업형태?
	//workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.pmTypeDesc'].value   = "HINS";
	//workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.woTypeDesc'].value = "PMI";
    //workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.woTypeId'].value = "PMI";
    //valSysDir('workPmListHInsResultMstrDetailDTO.woTypeId', 'workPmListHInsResultMstrDetailDTO.woTypeDesc', 'WO_TYPE', true);
    
    //작업시작일자, 종료일자 넣기.
    workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.startDate'].value   = getToday();
    workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.endDate'].value   = getToday();
    
    //작업시작시간(1시간전), 종료시간(현재시간) 넣기.
    workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.startTime'].value   = getMinusTime(false,1);
    workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.endTime'].value   = getTime(false);
    
    //작업그룹
    if(loginUser.wkctrId!='null')
    {
    	workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.wkCtrId'].value     = loginUser.wkctrId;
        workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.wkCtrDesc'].value   = loginUser.wkctrDesc;
    }
}

function setSequenceVal(sequenceVal)
{
    workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.pmInsHListId'].value = sequenceVal;
    workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrCommonDTO.pmInsHListId'].value = sequenceVal;
    
    workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.wkorDate'].value = getToday();
}

// 작업시간
function setWorkTime(){
    var startDate = workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.startDate'].value;
    var startTime = workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.startTime'].value;
    var endDate = workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.endDate'].value;
    var endTime = workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.endTime'].value;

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
            workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.endTime'].value = "";
            alertMessage1("<bean:message key='MESSAGE.MSG0110' />");
            workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.endTime'].focus();
            return;
        }
        else
        {
            
            var tempTime = Math.floor((eDate.getTime() - sDate.getTime())/60000);
            
            workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.workTime'].value = setNumberFormat(tempTime);
        }
        
    }
 }

/**
 * 수정
 */
function goUpdate()
{
	if("C"==workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.woStatus'].value){
		setDisableAll();
	}else{
		setEnableAll();
		
		//생성이 아닐 때 readonly설정 
	    setDisable(document.getElementById("equipDescDiv"));    
	    setDisable(document.getElementById("assBaseListDiv"));    
	    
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

    if(ckCreate(currentPageId)) workPmListHInsResultMstrDetailForm.strutsAction.value = "<%=WorkPmListHInsResultMstrDetailAction.DETAIL_INPUT%>";
    else workPmListHInsResultMstrDetailForm.strutsAction.value = "<%=WorkPmListHInsResultMstrDetailAction.DETAIL_UPDATE%>";
    
    // 작업시간 확인
    setWorkTime();
    var actionUrl = contextPath + "/workPmListHInsResultMstrDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(workPmListHInsResultMstrDetailForm),'afterSave');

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
        parent.findGridRow(workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.pmInsHListId'].value);

    workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrCommonDTO.pmInsHListId'].value = workPmListHInsResultMstrDetailForm.elements['workPmListHInsResultMstrDetailDTO.pmInsHListId'].value;
    getTopPage().afterSaveAll(currentPageId);
    setTitle("workPmListHInsResultMstrDetailDTO.description");

}

function goOpen(pageId)
{
    goTabPage(pageId);
}

function goTabPage(pageId) 
{
    var form = document.workPmListHInsResultMstrDetailForm;
    goCommonTabPage(form, '' , pageId);
       
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

    <html:form action="/workPmListHInsResultMstrDetail">
        <html:hidden property="strutsAction" />
        <html:hidden property="workPmListHInsResultMstrCommonDTO.popupPmId"/>
        <html:hidden property="workPmListHInsResultMstrCommonDTO.pmInsHListId"/>  <!-- Key -->
        <html:hidden property="workPmListHInsResultMstrDetailDTO.pmInsHListId"/>  <!-- Key -->
		<html:hidden property="maPmMstrCommonDTO.pmId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.pmId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.wkOrId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.deptId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.equipId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.empId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.eqLocId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.eqCtgId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.woTypeId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.pmTypeId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.isLawEqId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.mainMngId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.subMngId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.shiftTypeId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.wkCtrId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.selectedWkorId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.eqCtgTypeId"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.closeById"/>
		<html:hidden property="workPmListHInsResultMstrDetailDTO.woStatus"/>
        
        <div class="article_box">
            <div class="form_box">
            <!-- 결과No -->
            <div class="field">
                <label><bean:message key="LABEL.resultNo"/></label>
                <div class="input_read" name ="disableDiv">
                    <html:text property="workPmListHInsResultMstrDetailDTO.pmInsHListNo" tabindex="10" readonly="true"/>
                </div>
            </div>
            <!-- WO상태 -->
            <div class="field">
                <label><bean:message key="LABEL.woStatus"/></label>
                <div class="input_read">
                    <html:text property="workPmListHInsResultMstrDetailDTO.woStatusDesc" tabindex="20" readonly="true"/>
                </div>
            </div>
            <!-- 작업종류  -->
            <div class="field">
                <label><bean:message key="LABEL.woType"/></label>
                <div class="input_read">
                    <html:text property="workPmListHInsResultMstrDetailDTO.woTypeDesc" tabindex="30" readonly="true" />
                </div>
            </div>
            <!-- 작업형태  -->
            <div class="field">
                <label><bean:message key="LABEL.pmType"/></label>
                <div class="input_read">
                    <html:text property="workPmListHInsResultMstrDetailDTO.pmTypeDesc" tabindex="40" readonly="true" />
                </div>
            </div>
            
            <!-- <div class="field_divide"></div> -->
            
            <!-- 작업명 -->
            <div class="field_long">
                <label class="check"><bean:message key="LABEL.woName"/></label>
                <div class="input_box">
                    <html:text property="workPmListHInsResultMstrDetailDTO.description" tabindex="50" />
                </div>
            </div>
            <!-- 시설물 -->
            <div class="field">
                <label class="check"><bean:message key="CODESET.EQCTG_TYPE.BD"/></label>
                <div class="input_box" id="equipDiv">
                    <html:text property="workPmListHInsResultMstrDetailDTO.equipDesc" tabindex="60" />
                    <p class="open_spop" id="equipPopDiv">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
                </div>
            </div>
            
            <!-- <div class="field_blank"></div> -->
            
            <!-- 작업일자 -->
            <div class="field">
                <label class="check"><bean:message key="LABEL.wkorDate"/></label>
                <div class="input_box">
                    <html:text property="workPmListHInsResultMstrDetailDTO.wkorDate" tabindex="70" />
                    <p class="open_calendar"><span>날짜</span></p>
                </div>
            </div>
            <!-- 담당부서 -->
            <div class="field">
                <label class="check"><bean:message key="LABEL.manageDept"/></label>
                <div class="input_box">
                    <html:text property="workPmListHInsResultMstrDetailDTO.deptDesc" tabindex="80"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
            <!-- 작업그룹 -->
            <div class="field">
                <label><bean:message key="LABEL.wkCtr"/></label>
                <div class="input_box">
                    <html:text property="workPmListHInsResultMstrDetailDTO.wkCtrDesc" tabindex="90"/>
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
                    <html:text property="workPmListHInsResultMstrDetailDTO.shiftTypeDesc" tabindex="100" />
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
            <!-- 담당자 -->
            <div class="field">
                <label class="lastcheck"><bean:message key="LABEL.manager"/></label>
                <div class="input_box">
                    <html:text property="workPmListHInsResultMstrDetailDTO.empDesc" tabindex="110"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
            
            <!-- <div class="field_long_blank"></div> -->
            
            <!-- 운전시간 -->
            <div class="field">
               <label><bean:message key="LABEL.operatingTime"/></label>
               <div class="input_box">
                   <html:text property="workPmListHInsResultMstrDetailDTO.operatingTime" tabindex="120" />
               </div>
            </div>
             
            <!-- 측정시간 -->
            <div class="field">
               <label><bean:message key="LABEL.measureTime"/></label>
               <div class="input_box">
                   <html:text property="workPmListHInsResultMstrDetailDTO.measureTime" tabindex="130" />
                   <p class="open_spop"><a><span>조회</span></a></p>
               </div>
            </div>
            <!-- 작업시작시간 -->
            <div class="field">
                <label class="lastcheck"><bean:message key="LABEL.woFromTime"/></label>
                <div class="datetime_wrap">
                    <div class="input_box input_carendar">
                        <html:text property="workPmListHInsResultMstrDetailDTO.startDate"  tabindex="140" />
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                    <div class="input_box">
                        <html:text property="workPmListHInsResultMstrDetailDTO.startTime"   tabindex="150"/>
                        <p class="open_time"><span>시간</span></p>
                    </div>
                </div>
            </div>
            <!-- 확정자명 -->
            <div class="field">
                <label><bean:message key="LABEL.closeBy"/></label>
                <div class="input_box" >
                    <html:text property="workPmListHInsResultMstrDetailDTO.closeBy" tabindex="160" />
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
                        <html:text property="workPmListHInsResultMstrDetailDTO.endDate" tabindex="170" />
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                    <div class="input_box">
                        <html:text property="workPmListHInsResultMstrDetailDTO.endTime" tabindex="180" />
                        <p class="open_time"><span>시간</span></p>
                    </div>
                </div>
            </div>
            <!-- 작업시간(분) -->
            <div class="field">
                <label><bean:message key="LABEL.woTimeMin"/></label>
                <div class="input_box">
                    <html:text property="workPmListHInsResultMstrDetailDTO.workTime" tabindex="190" styleClass="num"/>
                </div>
            </div>
            <!-- 비고 -->
            <div class="field_long">
                <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                    <html:textarea property="workPmListHInsResultMstrDetailDTO.remark" styleClass="ta50" tabindex="200" />
                </div>
            </div>
            </div>
            <!-- End of Form_box -->
        </div>
        <!-- End of Article_box -->
    </html:form>
</body>
</html:html>
