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
<%@ page import="dream.work.pm.past.action.WorkPmiPastDInsDetailAction" %>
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
    if(ckCreate(currentPageId)) goInput();
    else goUpdate();
    
    
    //교대조 세팅
    acSysDesc("workPmiPastDInsDetailDTO.shiftTypeDesc","workPmiPastDInsDetailDTO.shiftTypeId","SHIFT_TYPE",true);
  
    setDisable(document.getElementsByName("disableDiv"));
    
    setTitle("workPmiPastDInsDetailDTO.pmInsDListNo");
    //For Save
    setForUpdate();
    
    if(""==workPmiPastDInsDetailForm.elements['workPmiPastDInsDetailDTO.startTime'].value
    		&& ""==workPmiPastDInsDetailForm.elements['workPmiPastDInsDetailDTO.endTime'].value)
    {
    	workPmiPastDInsDetailForm.elements['workPmiPastDInsDetailDTO.startTime'].value   = getMinusTime(false,1);
        workPmiPastDInsDetailForm.elements['workPmiPastDInsDetailDTO.endTime'].value   = getTime(false);
    }
    
    workPmiPastDInsDetailForm.elements['workPmiPastDInsDetailDTO.pmTypeId'].value   = "HINS";
    
    // 사원 자동완성
    empAc = new autoC({"workPmiPastDInsDetailDTO.empDesc":"emp_name"});
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "workPmiPastDInsDetailDTO.empId":"emp_id"
    });
    empAc.setKeyName("workPmiPastDInsDetailDTO.empId");
    empAc.init();

    // 담당부서 자동완성
    deptAc = new autoC({"workPmiPastDInsDetailDTO.deptDesc":"description"});
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "workPmiPastDInsDetailDTO.deptId":"dept_id"
    });
    deptAc.setKeyName("workPmiPastDInsDetailDTO.deptId");
    deptAc.init();
    
    // 확정자명 자동완성
    closeByAc = new autoC({"workPmiPastDInsDetailDTO.closeBy":"emp_name"});
    closeByAc.setTable("TAEMP");
    closeByAc.setAcResultMap({
        "workPmiPastDInsDetailDTO.closeById":"emp_id"
    });
    closeByAc.setKeyName("workPmiPastDInsDetailDTO.closeById");
    closeByAc.init();
    
    // 작업그룹 자동완성
    wkCtrAc = new autoC({"workPmiPastDInsDetailDTO.wkCtrDesc":"description"});
    wkCtrAc.setTable("TAWKCTR");
    wkCtrAc.setAcResultMap({
        "workPmiPastDInsDetailDTO.wkCtrId":"wkctr_id"
    });
    wkCtrAc.setKeyName("workPmiPastDInsDetailDTO.wkCtrId");
    wkCtrAc.init();
    
    // 측정시간 자동완성
    acSysDesc("workPmiPastDInsDetailDTO.measureTime","workPmiPastDInsDetailDTO.measureTime","MEASURE_TIME",true);
    /** 작업분류*/
    acSysDesc("workPmiPastDInsDetailDTO.workKindDesc","workPmiPastDInsDetailDTO.workKind","WORK_KIND",true);
    
    
    // 설비 자동완성 
    equipAc = new autoC({"workPmiPastDInsDetailDTO.equipDesc":"description"});
    equipAc.setTable("TAEQUIPMENT");
    equipAc.setKeyName("workPmiPastDInsDetailDTO.equipId");
    equipAc.setAcResultMap({
        "workPmiPastDInsDetailDTO.eqLocDesc":"eqLocDesc",
        "workPmiPastDInsDetailDTO.equipId":"equip_id"
    });
    equipAc.init();

    setDisableAll();
    
    setWorkTime();
}

function goInput()
{
}

function setSequenceVal(sequenceVal)
{
}

function setWorkTime()
{
    var startDate = workPmiPastDInsDetailForm.elements['workPmiPastDInsDetailDTO.startDate'].value;
    var startTime = workPmiPastDInsDetailForm.elements['workPmiPastDInsDetailDTO.startTime'].value;
    var endDate = workPmiPastDInsDetailForm.elements['workPmiPastDInsDetailDTO.endDate'].value;
    var endTime = workPmiPastDInsDetailForm.elements['workPmiPastDInsDetailDTO.endTime'].value;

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
            workPmiPastDInsDetailForm.elements['workPmiPastDInsDetailDTO.endTime'].value = "";
            alertMessage1("<bean:message key='MESSAGE.MSG0110' />");
            workPmiPastDInsDetailForm.elements['workPmiPastDInsDetailDTO.endTime'].focus();
            return;
        }
        else
        {
            var tempTime = Math.floor((eDate.getTime() - sDate.getTime())/60000);
            workPmiPastDInsDetailForm.elements['workPmiPastDInsDetailDTO.workTime'].value = setNumberFormat(tempTime);
        }
        
    }
 }

function goUpdate()
{
}

function goOpen(pageId)
{
    goTabPage(pageId);
}

function goTabPage(pageId) 
{
    var form = document.workPmiPastDInsDetailForm;
    goCommonTabPage(form, '' , pageId);
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

    <html:form action="/workPmiPastDInsDetail">
        <html:hidden property="strutsAction" />
        <html:hidden property="workPmiPastDInsCommonDTO.popupPmId"/>
        <html:hidden property="workPmiPastDInsCommonDTO.pmInsDListId"/>  <!-- Key -->
        <html:hidden property="workPmiPastDInsDetailDTO.pmInsDListId"/>  <!-- Key -->
		<html:hidden property="workPmiPastDInsDetailDTO.pmId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.wkOrId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.deptId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.equipId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.empId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.eqLocId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.eqCtgId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.woTypeId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.pmTypeId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.isLawEqId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.mainMngId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.subMngId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.shiftTypeId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.wkCtrId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.selectedWkorId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.eqCtgTypeId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.closeById"/>
		<html:hidden property="workPmiPastDInsDetailDTO.schedStatusId"/>
		<html:hidden property="workPmiPastDInsDetailDTO.workKind"/>
        
        <div class="article_box">
            <div class="form_box">
	        <!-- 결과No -->
            <div class="field">
                <label><bean:message key="LABEL.resultNo"/></label>
                <div class="input_read" name ="disableDiv">
                    <html:text property="workPmiPastDInsDetailDTO.pmInsDListNo" tabindex="10" readonly="true"/>
                </div>
            </div>
            <!-- WO상태 -->
            <div class="field">
                <label><bean:message key="LABEL.woStatus"/></label>
                <div class="input_read">
                    <html:text property="workPmiPastDInsDetailDTO.schedStatusDesc" tabindex="20" readonly="true"/>
                </div>
            </div>
            <!-- 작업종류  -->
            <div class="field">
                <label><bean:message key="LABEL.woType"/></label>
                <div class="input_read">
                    <html:text property="workPmiPastDInsDetailDTO.woTypeDesc" tabindex="30" readonly="true" />
                </div>
            </div>
            <!-- 작업형태  -->
            <div class="field">
                <label><bean:message key="LABEL.pmType"/></label>
                <div class="input_read">
                    <html:text property="workPmiPastDInsDetailDTO.pmTypeDesc" tabindex="40" readonly="true" />
                </div>
            </div>
            <!-- 작업분류  -->
            <div class="field">
                <label><bean:message key="LABEL.workKind"/></label>
                <div class="input_read">
                    <html:text property="workPmiPastDInsDetailDTO.workKindDesc" tabindex="45" readonly="true" />
                </div>
            </div>
            <!-- <div class="field_divide"></div> -->
            
            <!-- 작업명 -->
            <div class="field_long">
                <label class="check"><bean:message key="LABEL.woName"/></label>
                <div class="input_box">
                    <html:text property="workPmiPastDInsDetailDTO.description" tabindex="50" />
                </div>
            </div>
            <!-- 시설물 -->
            <div class="field">
                <label class="check"><bean:message key="CODESET.EQCTG_TYPE"/></label>
                <div class="input_box">
                    <html:text property="workPmiPastDInsDetailDTO.equipDesc" tabindex="60" />
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
                </div>
            </div>
            <!-- 회차 -->
            <div class="field">
                <label class="check"><bean:message key="LABEL.calibPointType"/></label>
                <div class="input_box">
                    <html:text property="workPmiPastDInsDetailDTO.workNumber" tabindex="60" styleClass="num"/>
                </div>
            </div>
            
            <!-- <div class="field_blank"></div> -->
            
            <!-- 작업일자 -->
            <div class="field">
                <label class="check"><bean:message key="LABEL.wkorDate"/></label>
                <div class="input_box">
                    <html:text property="workPmiPastDInsDetailDTO.wkorDate" tabindex="70" />
                    <p class="open_calendar"><span>날짜</span></p>
                </div>
            </div>
            <!-- 담당부서 -->
            <div class="field">
                <label class="check"><bean:message key="LABEL.manageDept"/></label>
                <div class="input_box">
                    <html:text property="workPmiPastDInsDetailDTO.deptDesc" tabindex="80"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
            <!-- 작업그룹 -->
            <div class="field">
                <label><bean:message key="LABEL.wkCtr"/></label>
                <div class="input_box">
                    <html:text property="workPmiPastDInsDetailDTO.wkCtrDesc" tabindex="90"/>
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
                    <html:text property="workPmiPastDInsDetailDTO.shiftTypeDesc" tabindex="100" />
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
            <!-- 담당자 -->
            <div class="field">
                <label class="lastcheck"><bean:message key="LABEL.manager"/></label>
                <div class="input_box">
                    <html:text property="workPmiPastDInsDetailDTO.empDesc" tabindex="110"/>
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
            </div>
            
            <!-- <div class="field_long_blank"></div> -->
            
            <!-- 운전시간 -->
            <div class="field">
               <label><bean:message key="LABEL.operatingTime"/></label>
               <div class="input_box">
                   <html:text property="workPmiPastDInsDetailDTO.operatingTime" tabindex="120" />
               </div>
            </div>
             
            <!-- 측정시간 -->
            <div class="field">
               <label><bean:message key="LABEL.measureTime"/></label>
               <div class="input_box">
                   <html:text property="workPmiPastDInsDetailDTO.measureTime" tabindex="130" />
                   <p class="open_spop"><a><span>조회</span></a></p>
               </div>
            </div>
            <!-- 작업시작시간 -->
            <div class="field">
                <label class="lastcheck"><bean:message key="LABEL.woFromTime"/></label>
                <div class="datetime_wrap">
                    <div class="input_box input_carendar">
                        <html:text property="workPmiPastDInsDetailDTO.startDate"  tabindex="140" />
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                    <div class="input_box">
                        <html:text property="workPmiPastDInsDetailDTO.startTime"   tabindex="150"/>
                        <p class="open_time"><span>시간</span></p>
                    </div>
                </div>
            </div>
            <!-- 확정자명 -->
            <div class="field">
                <label><bean:message key="LABEL.closeBy"/></label>
                <div class="input_box" >
                    <html:text property="workPmiPastDInsDetailDTO.closeBy" tabindex="160" />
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
                        <html:text property="workPmiPastDInsDetailDTO.endDate" tabindex="170" />
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                    <div class="input_box">
                        <html:text property="workPmiPastDInsDetailDTO.endTime" tabindex="180" />
                        <p class="open_time"><span>시간</span></p>
                    </div>
                </div>
            </div>
            <!-- 작업시간(분) -->
            <div class="field">
                <label><bean:message key="LABEL.woTimeMin"/></label>
                <div class="input_box">
                    <html:text property="workPmiPastDInsDetailDTO.workTime" tabindex="190" styleClass="num"/>
                </div>
            </div>
            <!-- 비고 -->
            <div class="field_long">
                <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                    <html:textarea property="workPmiPastDInsDetailDTO.remark" styleClass="ta50" tabindex="200" />
                </div>
            </div>
            </div>
            <!-- End of Form_box -->
        </div>
        <!-- End of Article_box -->
    </html:form>
</body>
</html:html>
