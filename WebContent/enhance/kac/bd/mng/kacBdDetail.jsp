<%--===========================================================================
장애보고상세
author  hyosung
version $Id: kacBdDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.bd.mng.action.KacBdDetailAction" %>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%
    User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 자재출고확정 -->
<title><bean:message key="LABEL.bdlstNo"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//serialCheck 유무
var isValid;
var equipDescAc;
var eqLocDescAc;
var notamByAc;
var creAc;
var deptAc;
var confirmAc;

function loadPage() 
{
	
	chkStatus();
    if(ckCreate(currentPageId))
    {
    	goInput();
        
    	kacBdDetailForm.elements['kacBdDetailDTO.deptId'].value = loginUser.deptId;
        kacBdDetailForm.elements['kacBdDetailDTO.deptName'].value = loginUser.deptDesc;
        kacBdDetailForm.elements['kacBdDetailDTO.creId'].value = loginUser.empId; 
        kacBdDetailForm.elements['kacBdDetailDTO.creBy'].value = loginUser.empName; 
    }
    else
    {
    	goUpdate();
    
    }
    
    
    setEqStopTime();    
    setForUpdate();
    setTitle("kacBdDetailDTO.bdlstNo");
   
    
    $("input[name='kacBdDetailDTO.eqStopEDate']").click( function(){
    	setEqStopTime();
    });
    $("input[name='kacBdDetailDTO.eqStopETime']").click( function(){
    	setEqStopTime();
    });
    
    
  //설비명
    equipDescAc = new autoC({"kacBdDetailDTO.equipDesc":"description"});
    equipDescAc.setAcConditionMap({
      "comp_no":loginUser.compNo
      });
    equipDescAc.setTable("TAEQUIPMENT");//kacBdCommonDTO.equipId
    equipDescAc.setAcResultMap({
        "kacBdDetailDTO.equipId":"equip_id"
        ,"kacBdDetailDTO.eqLocId":"eqloc_id"
        ,"kacBdDetailDTO.eqLocDesc":"eqLocDesc"
        ,"kacBdDetailDTO.model":"model_no"
        ,"kacBdDetailDTO.setupDate":"setup_date"
        ,"kacBdDetailDTO.runDate":"run_date"
    });
    equipDescAc.setKeyName("kacBdDetailDTO.equipId");
    equipDescAc.init();
   
    //============================================================================
    //설비위치
    eqLocDescAc = new autoC({"kacBdDetailDTO.eqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       });
    eqLocDescAc.setAcResultMap({
        "kacBdDetailDTO.eqLocId":"eqloc_id"
    });
    eqLocDescAc.setKeyName("kacBdDetailDTO.eqLocId");
    eqLocDescAc.init();
    
    
    //============================================================================
     //notamId== 항공고시보 요청자
    notamByAc = new autoC({"kacBdDetailDTO.notamBy":"description"});
    notamByAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    notamByAc.setTable("TAEMP");
    notamByAc.setAcResultMap({
        "kacBdDetailDTO.notamId":"emp_id"
        ,"kacBdDetailDTO.notamBy":"emp_name"
        
    });
    notamByAc.setKeyName("kacBdDetailDTO.notamId");
    notamByAc.init();
    //============================================================================
    //기록자
   creAc = new autoC({"kacBdDetailDTO.creBy":"description"});
   creAc.setAcConditionMap({
       "comp_no":loginUser.compNo
      });
   creAc.setTable("TAEMP");
   creAc.setAcResultMap({
       "kacBdDetailDTO.creId":"emp_id"
       ,"kacBdDetailDTO.creBy":"emp_name"
       
   });
   creAc.setKeyName("kacBdDetailDTO.creId");
   creAc.init();   
   
   //부서명
    deptAc = new autoC({"kacBdDetailDTO.deptName":"description"});
    deptAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "kacBdDetailDTO.deptId":"dept_id"
    });
    deptAc.setKeyName("kacBdDetailDTO.deptId");
    deptAc.init();
   

    acSysDesc("kacBdDetailDTO.bdlstTypeDesc","kacBdDetailDTO.bdlstType","BDLST_TYPE", true);
}
 
 
 
/**
 * 입력
 */
function goInput()
{
	setEqStopTime();
	
	sequenceNextVal('SQABDLST_ID');
	
}

function setSequenceVal(sequenceVal)
{
    kacBdDetailForm.elements['kacBdDetailDTO.bdlstId'].value = sequenceVal;
    kacBdDetailForm.elements['kacBdDetailDTO.bdlstNo'].value = sequenceVal;
}

/**
 * 수정
 */
function goUpdate()
{   //검토자 변경불가.
	//document.getElementById("viewByDiv").className = "input_read"; 
}

/*
 * tab페이지로 이동
 */
function goTabPage(pageId) 
{
    var form = document.kacBdDetailForm;

    if(pageId == "maDocLibList" || pageId == "kacBdDocList")
    {   
        kacBdDetailForm.elements['maDocLibCommonDTO.objectId'].value = kacBdDetailForm.elements['kacBdDetailDTO.bdlstId'].value;
        kacBdDetailForm.elements['maDocLibCommonDTO.objectType'].value = "KACBD";
        kacBdDetailForm.elements['maDocLibCommonDTO.description'].value = kacBdDetailForm.elements['kacBdDetailDTO.bdlstNo'].value;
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
    var struts=kacBdDetailForm.strutsAction.value;
    
   if(ckCreate(currentPageId))kacBdDetailForm.strutsAction.value = "<%=KacBdDetailAction.BD_DETAIL_INPUT%>";
    else kacBdDetailForm.strutsAction.value = '<%=KacBdDetailAction.BD_DETAIL_UPDATE%>';
    
    setEqStopTime();
    var actionUrl = contextPath + "/kacBdDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(kacBdDetailForm), 'afterSave');
}



/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	
   //=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    
    if (parent.findGridRow) parent.findGridRow(kacBdDetailForm.elements['kacBdDetailDTO.bdlstId'].value);
    /** NOTAM으로 열었을 때*/
    if(window.opener)
    {
        var bdlstId=kacBdDetailForm.elements['kacBdDetailDTO.bdlstId'].value;
        
        if(kacBdDetailForm.elements['kacBdDetailDTO.refType'].value=="PMI")
        {
        	window.opener.workPmiDetailForm.elements['workPmiDetailDTO.bdlstId'].value=bdlstId;
        }	
        else if(kacBdDetailForm.elements['kacBdDetailDTO.refType'].value=="WORKORDER")
        {
        	window.opener.maWoResultMstrDetailForm.elements['maWoResultMstrDetailDTO.bdlstId'].value=bdlstId;
        }
        window.close();
    }
    
    getTopPage().afterSaveAll(currentPageId);
    chkStatus();
    
    goUpdate();
    setTitle("kacBdDetailDTO.bdlstNo");
}

/**
 * Time 세팅되고 호출되는 Callback
 */
function afterSetTime(_name)
{
	
	setEqStopTime();
}

/**
 * Date 세팅되고 호출되는 Callback
 */
function afterSetDate(_name)
{
	setEqStopTime();
}

//장애발생상태 장애복구 일시가 today보다 크면 장애복구, 장애복구기간에 있으면 복구중, 그 외에는 장애발생
function setBdStatus()
{
    var todayStr = getToday().split("-").join("");
    var startDate = kacBdDetailForm.elements['kacBdDetailDTO.bdStartDate'].value;
    var startTime=kacBdDetailForm.elements['kacBdDetailDTO.bdStartTime'].value;
    var endDate = kacBdDetailForm.elements['kacBdDetailDTO.bdEndDate'].value;
    var endTime=kacBdDetailForm.elements['kacBdDetailDTO.bdEndTime'].value;
    startDate = startDate.split("-").join("");
    startTime = startTime.split(":").join("");
    endDate   = endDate.split("-").join("");
    endTime = endTime.split(":").join("");
    

}


/*
 * 운용중지시간 계산 
 */

function setEqStopTime(){
   var startDate = kacBdDetailForm.elements['kacBdDetailDTO.eqStopSDate'].value;
   var startTime = kacBdDetailForm.elements['kacBdDetailDTO.eqStopSTime'].value;
   var endDate = kacBdDetailForm.elements['kacBdDetailDTO.eqStopEDate'].value;
   var endTime = kacBdDetailForm.elements['kacBdDetailDTO.eqStopETime'].value;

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
       eDate.setMinutes(Number(endTime.substring(3,5)));
       var caleDate = new Date();
       caleDate.setFullYear(endDate.substring(0,4));
       caleDate.setMonth(Number(endDate.substring(5,7)) -1);
       caleDate.setDate(endDate.substring(8,10));
       caleDate.setHours(endTime.substring(0,2));
       caleDate.setMinutes(Number(endTime.substring(3,5)));
       
       //종료일자가 시작일자보다 큰경우 입력 불가
       if(sDate>caleDate)
       {
           kacBdDetailForm.elements['kacBdDetailDTO.eqStopETime'].value = "";
           alertMessage1("<bean:message key='MESSAGE.MSG0110' />");
           kacBdDetailForm.elements['kacBdDetailDTO.eqStopETime'].focus();
           return;
       }
       else
       {
           
           var tempTime = Math.floor((eDate.getTime() - sDate.getTime())/60000);
           
           kacBdDetailForm.elements['kacBdDetailDTO.eqStopTime'].value = setNumberFormat(tempTime);
       }
       
   }
}


/**
 * Check Status 
 */
function chkStatus()
{
    var bdlstStatus = kacBdDetailForm.elements['kacBdDetailDTO.bdlstStatus'].value;
     //완료!
    if(bdlstStatus!="C"||bdlstStatus=="")
    {
    	setEnableAll();
        //출고취소버튼 죽임
        $('.b_reccancel').hide();
    }
    else{
    	setDisableAll();
        //출고취소버튼 살리기
        setTimeout("$('.b_reccancel').show();",200);
     
    }
}
 

/*
 * 복구완료
 */
function goCompleted()
{
    if(checkIsUpdate(document)){
         alertMessage1("<bean:message key='MESSAGE.MSG0033'/>");
     }else{
         getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0175'/>", function(result){
             if(result){
                //================================
                // 필수 항목 체크한다.
                //================================
                if(checkValidation()) return;

                kacBdDetailForm.strutsAction.value = '<%=KacBdDetailAction.BD_STATUS_UPDATE%>';
                 var actionUrl = contextPath + "/kacBdDetail.do";
                    XMLHttpPost(actionUrl, FormQueryString(kacBdDetailForm), 'afterCompleted');
             }
            });
     }
}
function afterCompleted(ajaxXmlDoc)
{
	var isVal = parseXmlDoc(ajaxXmlDoc, 'DESC');
    
	if(isVal!=0)
	{
		alertMessage1("<bean:message key='MESSAGE.MSG0176'/>");
		if (parent.findGridRow)   
		{
			parent.findGridRow(kacBdDetailForm.elements['kacBdDetailDTO.bdlstId'].value);
			parent.goTabPage('kacBdDetail');  	
		}
		
	}
   
}


/*
 * 취소하기
 */
function goReccancel()
{
    if(checkIsUpdate(document)){
         alertMessage1("<bean:message key='MESSAGE.MSG0033'/>");
     }else{
         getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0177'/>", function(result){
             if(result){
                //================================
                // 필수 항목 체크한다.
                //================================
                if(checkValidation()) return;

                kacBdDetailForm.strutsAction.value = '<%=KacBdDetailAction.BD_STATUS_UPDATE%>';
                 var actionUrl = contextPath + "/kacBdDetail.do";
                    XMLHttpPost(actionUrl, FormQueryString(kacBdDetailForm), 'afterCancel');
             }
            });
     }
}
function afterCancel(ajaxXmlDoc)
{
    var isVal = parseXmlDoc(ajaxXmlDoc, 'DESC');
    
    if(isVal!=0)
    {
    	
        alertMessage1("<bean:message key='MESSAGE.MSG0178'/>");
        if (parent.findGridRow)   
        {
            parent.findGridRow(kacBdDetailForm.elements['kacBdDetailDTO.bdlstId'].value);
            parent.goTabPage('kacBdDetail');    
        }
    }
}

//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacBdDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="kacBdCommonDTO.bdlstId"/>
<html:hidden property="kacBdCommonDTO.bdlstNo"/>
<html:hidden property="kacBdDetailDTO.bdlstId"/>
<html:hidden property="kacBdDetailDTO.bdlstStatus"/>
<%-- <html:hidden property="kacBdDetailDTO.equipId"/> --%>
<%-- <html:hidden property="kacBdDetailDTO.eqLocId"/> --%>
<html:hidden property="kacBdDetailDTO.notamId"/>
<html:hidden property="kacBdDetailDTO.confirmId"/>
<html:hidden property="kacBdDetailDTO.creId"/>
<html:hidden property="kacBdDetailDTO.deptId"/>
<html:hidden property="kacBdDetailDTO.bdlstType"/>
<html:hidden property="kacBdDetailDTO.refId"/>
<html:hidden property="kacBdDetailDTO.refType"/>

<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
<html:hidden property="maDocLibCommonDTO.objectType" />
<html:hidden property="maDocLibCommonDTO.description" />



<div class="article_box" id="detailBox">
        <div class="form_box">
              <!--장애번호 -->
           <div class="field">
             <label><bean:message key="LABEL.bdlstNo"/></label>
                <div class="input_read">
                  <html:text property="kacBdDetailDTO.bdlstNo" tabindex="100" readonly="true"/>
                </div>
          </div>
           <!--장애발생상태 -->
           <div class="field">
             <label><bean:message key="LABEL.bdStatus"/></label>
                <div class="input_read">
                  <html:text property="kacBdDetailDTO.bdStatusDesc" tabindex="110" readonly="true" />
                  
                </div>
          </div>
           <!--장애설비명
           <div class="field">
             <label><bean:message key="LABEL.bdEquipmentDesc"/></label>
                <div class="input_box">
                  <html:text property="kacBdDetailDTO.equipDesc" tabindex="120" />
                      <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
           -->
          <!--장애발생종류 -->
           <div class="field">
             <label><bean:message key="LABEL.bdlstType"/></label>
                <div class="input_box">
                  <html:text property="kacBdDetailDTO.bdlstTypeDesc" tabindex="125"/>
                  <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
          <!--모델
           <div class="field">
             <label><bean:message key="LABEL.model"/></label>
                <div class="input_read">
                  <html:text property="kacBdDetailDTO.model" tabindex="130" readonly="true"/>
                </div>
          </div>
          -->
          <!--설비위치 
           <div class="field_long">
             <label class="check"><bean:message key="LABEL.eqLocDesc"/></label>
                <div class="input_box">
                  <html:text property="kacBdDetailDTO.eqLocDesc" tabindex="140"  />
                      <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
          -->
          <!-- 설치일자 
           <div class="field">
             <label><bean:message key="LABEL.setupDate"/></label>
                <div class="input_read">
                  <html:text property="kacBdDetailDTO.setupDate" tabindex="150" readonly="true"/>
                </div>
          </div>
          -->
          <!-- 운용개시일자 
           <div class="field">
             <label><bean:message key="LABEL.runDate"/></label>
                <div class="input_read">
                  <html:text property="kacBdDetailDTO.runDate" tabindex="160" readonly="true" />
                </div>
          </div>
          -->
          <!--장애장치명 -->
           <div class="field_long">
             <label><bean:message key="LABEL.obstaclesDesc"/></label>
                <div class="input_box">
                  <html:text property="kacBdDetailDTO.obstaclesDesc" tabindex="165" />
                </div>
          </div>
           <!-- 장애일시  -->
           <div class="field">
                <label><bean:message key="LABEL.bdDT"/></label>
                <div class="datetime_wrap">
                    <div class="input_box input_carendar">
                        <html:text property="kacBdDetailDTO.bdStartDate" tabindex="170" />
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                    <div class="input_box">
                        <html:text property="kacBdDetailDTO.bdStartTime"   tabindex="175"/>
                        <p class="open_time"><span>시간</span></p>
                    </div>
                </div>
            </div>
           <!-- 장애복구일시 -->
           <div class="field">
                <label><bean:message key="LABEL.bdRecDT"/></label>
                <div class="datetime_wrap">
                    <div class="input_box input_carendar">
                        <html:text property="kacBdDetailDTO.bdEndDate" tabindex="180" />
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                    <div class="input_box">
                        <html:text property="kacBdDetailDTO.bdEndTime"   tabindex="185"/>
                        <p class="open_time"><span>시간</span></p>
                    </div>
                </div>
            </div>
           <!-- 장애발견상황 -->
           <div class="field_long">
             <label><bean:message key="LABEL.bdSituation"/></label>
                <div class="input_box">
                  <html:textarea property="kacBdDetailDTO.situation" styleClass="ta50" tabindex="190" />
                </div>
          </div>
          <!-- 장애내용 및 원인-->
           <div class="field_long">
             <label><bean:message key="LABEL.bdCause"/></label>
                <div class="input_box">
                  <html:textarea property="kacBdDetailDTO.bdCause" styleClass="ta50"  tabindex="200" />
                </div>
          </div>
           <!-- 운용중지시작 -->
           <div class="field">
                <label><bean:message key="LABEL.bdEqStopSDate"/></label>
                <div class="datetime_wrap">
                    <div class="input_box input_carendar">
                        <html:text property="kacBdDetailDTO.eqStopSDate" tabindex="210" />
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                    <div class="input_box">
                        <html:text property="kacBdDetailDTO.eqStopSTime"   tabindex="215"/>
                        <p class="open_time"><span>시간</span></p>
                    </div>
                </div>
            </div>
           <!-- 운용중지종료 -->
           <div class="field">
                <label><bean:message key="LABEL.bdEqStopEND"/></label>
                <div class="datetime_wrap">
                    <div class="input_box input_carendar">
                        <html:text property="kacBdDetailDTO.eqStopEDate" tabindex="220" />
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                    <div class="input_box">
                        <html:text property="kacBdDetailDTO.eqStopETime"   tabindex="225"/>
                        <p class="open_time"><span>시간</span></p>
                    </div>
                </div>
            </div>
           <!-- 운용중지시간 -->
           <div class="field">
             <label><bean:message key="LABEL.bdEqStopTime"/></label>
                <div class="input_read">
                  <html:text property="kacBdDetailDTO.eqStopTime" tabindex="230" readonly="true" styleClass="num"/>
                </div>
          </div>
           <!-- 항공고시보 요청자 -->
           <div class="field">
             <label><bean:message key="LABEL.nToAirman"/></label>
                <div class="input_box">
                  <html:text property="kacBdDetailDTO.notamBy" tabindex="240" />
                      <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
          
           <!-- NATAM번호 -->
           <div class="field">
             <label><bean:message key="LABEL.natamNo"/></label>
                <div class="input_box">
                  <html:text property="kacBdDetailDTO.notamNo" tabindex="250" />
                </div>
          </div>
           <!-- 발행요청일시 -->
           <div class="field">
                <label><bean:message key="LABEL.requestDT"/></label>
                <div class="datetime_wrap">
                    <div class="input_box input_carendar">
                        <html:text property="kacBdDetailDTO.notamReqDate" tabindex="260" />
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                    <div class="input_box">
                        <html:text property="kacBdDetailDTO.notamReqTime"   tabindex="265"/>
                        <p class="open_time"><span>시간</span></p>
                    </div>
                </div>
            </div>
           <!-- 중지발행일시 -->
           <div class="field">
                <label><bean:message key="LABEL.stopDT"/></label>
                <div class="datetime_wrap">
                    <div class="input_box input_carendar">
                        <html:text property="kacBdDetailDTO.notamStopDate" tabindex="270" />
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                    <div class="input_box">
                        <html:text property="kacBdDetailDTO.notamStopTime"   tabindex="275"/>
                        <p class="open_time"><span>시간</span></p>
                    </div>
                </div>
            </div>
           <!-- 복구발행일시 -->
           <div class="field">
                <label><bean:message key="LABEL.recoveryDT"/></label>
                <div class="datetime_wrap">
                    <div class="input_box input_carendar">
                        <html:text property="kacBdDetailDTO.notamRunDate" tabindex="280" />
                        <p class="open_calendar"><span>날짜</span></p>
                    </div>
                    <div class="input_box">
                        <html:text property="kacBdDetailDTO.notamRunTime"   tabindex="285"/>
                        <p class="open_time"><span>시간</span></p>
                    </div>
                </div>
            </div>
           <!-- 장애기록자 -->
           <div class="field">
             <label><bean:message key="LABEL.creReport"/></label>
                <div class="input_box">
                  <html:text property="kacBdDetailDTO.creBy" tabindex="290" />
                      <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
           <!-- 부서 -->
           <div class="field">
             <label><bean:message key="LABEL.deptName"/></label>
                <div class="input_box">
                  <html:text property="kacBdDetailDTO.deptName" tabindex="300" />
                      <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
           <!-- 장애검토자 -->
           <div class="field">
             <label><bean:message key="LABEL.viewReport"/></label>
                <div class="input_read">
                  <html:text property="kacBdDetailDTO.confirmBy" tabindex="310" readonly="true" />
                </div>
          </div>
         

        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->

</html:form> 
</body>
</html>

