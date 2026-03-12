<%--===========================================================================
비행검사 - 상세
author  kim21017
version $Id: workFinsDetail.jsp,v 1.0 2015/12/04 04:13:54 kim21017 Exp $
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
<%@ page import="enhance.kac.fins.action.WorkFinsDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html:html>
<head>
<title><bean:message key="LABEL.buyReq"/>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">

var lang = loginUser.locale;

var equipAc;
var eqLocDescAc;
var deptAc;
var mainMngAc;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else 
	{
		goTabPage("workFinsEquipList");
	}
	
	setTitle("workFinsDetailDTO.finsDesc");
	if(workFinsDetailForm.elements['workFinsDetailDTO.finsStatus'].value == "C"||workFinsDetailForm.elements['workFinsDetailDTO.finsStatus'].value == "S"){
	
		setDisableAll();
	}
	else
	{		
		setEnableAll();
	}
	setForUpdate();
	
    equipAc = new autoC({"workFinsDetailDTO.equipDesc":"description"});
    equipAc.setTable("TAEQUIPMENT");
    equipAc.setKeyName("workFinsDetailDTO.equipId");
    equipAc.setAcConditionMap({
    	"eqctg_type":"BD"
  	   });
    equipAc.setAcResultMap({
        "workFinsDetailDTO.equipId":"equip_id",
        "workFinsCommonDTO.eqLocId":"eqloc_id",
        "workFinsDetailDTO.eqLocId":"eqloc_id",
        "workFinsDetailDTO.eqLocDesc":"eqLocDesc"
    });
    equipAc.init();
    

	
    deptAc = new autoC({"workFinsDetailDTO.deptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setKeyName("workFinsDetailDTO.deptId");
    deptAc.setAcResultMap({
        "workFinsDetailDTO.deptId":"dept_id"
    });
    deptAc.init();

    
    checkEqLoc();
    
    acSysDesc("workFinsDetailDTO.finsPassStatusDesc","workFinsDetailDTO.finsPassStatus","FINS_PASS_STATUS",true);
   
}

function afterAutoCmpt(code)
{
	checkEqLoc();
}

function checkEqLoc()
{
	var eqlocId = workFinsDetailForm.elements['workFinsDetailDTO.eqLocId'].value;
	 
	if(eqlocId != "") 
	{
		$('#workFinsEquipList_tabList').show();
		
		var ifm = getParentIframe("workFinsEquipList");
		
		if(typeof ifm.goSearch == "function") ifm.goSearch();
		//보이게 해주세요.
		
		resizeTabFrame();
	}
	else
	{
		//안 보이게 해주세요.
		$('#workFinsEquipList_tabList').hide();
		
		resizeTabFrame();
	}
}
/**
 * setDisableAll() Call Back 
 */
function afterDisable()
{
	if(workFinsDetailForm.elements['workFinsDetailDTO.finsStatus'].value == "C")
	{
		$('.b_createsched').hide();
		$('.b_completed').hide();
	}
	else if(workFinsDetailForm.elements['workFinsDetailDTO.finsStatus'].value == "S")
	{
		$('.b_createsched').hide();
		$('.b_completed').show();
	}
}


/**
 * setDisableAll() Call Back 
 */
function afterEnable()
{
	$('.b_completed').hide();
}
function goInput()
{
	$('.b_createsched').hide();
	$('.b_completed').hide();	
	
	sequenceNextVal('SQAFINSLST_ID');
	//작성상태 - C 작성중
	workFinsDetailForm.elements['workFinsDetailDTO.finsStatus'].value = "W";
	//valSysDir('workFinsDetailDTO.finsStatus', 'workFinsDetailDTO.finsStatusDesc', 'FINSLST_STATUS', true);

	var sysCode = acSysCode("workFinsDetailDTO.finsStatus","workFinsDetailDTO.finsStatusDesc","FINSLST_STATUS");
	sysCode.exec();
	   
	
	//workFinsDetailForm.elements['workFinsDetailDTO.reqDate'].value = getToday();
/* 
	workFinsDetailForm.elements['workFinsDetailDTO.deptId'].value    = loginUser.deptId;
	workFinsDetailForm.elements['workFinsDetailDTO.deptDesc'].value  = loginUser.deptDesc;
	workFinsDetailForm.elements['workFinsDetailDTO.examBy'].value     =loginUser.userId;
	workFinsDetailForm.elements['workFinsDetailDTO.examByName'].value   =loginUser.userName; */
}

function setSequenceVal(sequenceVal)
{
	workFinsDetailForm.elements['workFinsDetailDTO.finslstId'].value = sequenceVal;
	workFinsDetailForm.elements['workFinsCommonDTO.finslstId'].value = sequenceVal;
	//workFinsDetailForm.elements['workFinsDetailDTO.ptPrListNo'].value = sequenceVal;
	
	goTabPage("workFinsEquipList");
}

function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.workFinsDetailForm;
	
	if(pageId == "maDocLibList" || pageId == "maFinsDocLibList")
	{	
		workFinsDetailForm.elements['maDocLibCommonDTO.objectId'].value = workFinsDetailForm.elements['workFinsCommonDTO.finslstId'].value;
		workFinsDetailForm.elements['maDocLibCommonDTO.objectType'].value = "FINS";  // docDesc
		workFinsDetailForm.elements['maDocLibCommonDTO.description'].value = workFinsDetailForm.elements['workFinsDetailDTO.finsDesc'].value;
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
	if(ckCreate(currentPageId)) workFinsDetailForm.strutsAction.value = "<%=WorkFinsDetailAction.BUY_DETAIL_INPUT%>";
	else workFinsDetailForm.strutsAction.value = '<%=WorkFinsDetailAction.BUY_DETAIL_UPDATE%>';
	
	var actionUrl = contextPath + "/workFinsDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(workFinsDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
 	//=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     workFinsDetailForm.elements['workFinsCommonDTO.finslstId'].value = workFinsDetailForm.elements['workFinsDetailDTO.finslstId'].value;
     if (parent.findGridRow)	parent.findGridRow(workFinsDetailForm.elements['workFinsCommonDTO.finslstId'].value);

     $('.b_createsched').show();
     setTitle("workFinsDetailDTO.finsDesc");
     
     getTopPage().afterSaveAll(currentPageId);
 }
 
 //일정생성완료
 function goCreatesched(){
	 if(checkIsUpdate(document)){
		 alertMessage1("<bean:message key='MESSAGE.MSG0179'/>");
	 }else{
		 if(checkRequireValue('workFinsDetailDTO.finsDesc','<bean:message key="LABEL.title"/>')) return;
		//================================
		// 필수 항목 체크한다.
		//================================
		if(checkValidation()) return;


		getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0042'/>", function(result){
			 if(result){
				workFinsDetailForm.strutsAction.value = '<%=WorkFinsDetailAction.BUY_DETAIL_CREATESCHED%>';
				 var actionUrl = contextPath + "/workFinsDetail.do";
					XMLHttpPost(actionUrl, FormQueryString(workFinsDetailForm), 'afterCreate');
			 }
			});
	 }
 }

 
 function afterCreate(){
	 alertMessage1("<bean:message key='MESSAGE.MSG034'/>");
	//작성상태 - W 신청완료
	workFinsDetailForm.elements['workFinsDetailDTO.finsStatusDesc'].value = "S";
	valSysDir('workFinsDetailDTO.finsStatus', 'workFinsDetailDTO.finsStatusDesc', 'FINSLST_STATUS', true);
	if (parent.findGridRow)	parent.findGridRow(workFinsDetailForm.elements['workFinsDetailDTO.finslstId'].value);
	 setDisableAll();
	 $('.b_completed').show();	
 }

 
 
 //완료버튼 클릭
 function goCompleted(){
	 if(checkIsUpdate(document)){
		 alertMessage1("<bean:message key='MESSAGE.MSG0033'/>");
	 }else{
		 if(checkRequireValue('workFinsDetailDTO.finsDesc','<bean:message key="LABEL.title"/>')) return;
		//================================
		// 필수 항목 체크한다.
		//================================
		if(checkValidation()) return;


		getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0042'/>", function(result){
			 if(result){
				workFinsDetailForm.strutsAction.value = '<%=WorkFinsDetailAction.BUY_DETAIL_CONFIRM%>';
				 var actionUrl = contextPath + "/workFinsDetail.do";
					XMLHttpPost(actionUrl, FormQueryString(workFinsDetailForm), 'afterConfirm');
			 }
			});
	 }
 }

 
 function afterConfirm(){
	 alertMessage1("<bean:message key='MESSAGE.MSG034'/>");
	//작성상태 - C 완료
	workFinsDetailForm.elements['workFinsDetailDTO.finsStatusDesc'].value = "C";
	valSysDir('workFinsDetailDTO.finsStatus', 'workFinsDetailDTO.finsStatusDesc', 'FINSLST_STATUS', true);
	if (parent.findGridRow)	parent.findGridRow(workFinsDetailForm.elements['workFinsDetailDTO.finslstId'].value);
	 setDisableAll();
	 $('.b_createsched').hide();
	 $('.b_completed').hide();	
 }
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/workFinsDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="workFinsCommonDTO.finslstId" />
	<html:hidden property="workFinsCommonDTO.eqlocId" />
	<html:hidden property="workFinsDetailDTO.finslstId" />
	<html:hidden property="workFinsDetailDTO.finsStatus" />
	<html:hidden property="workFinsDetailDTO.equipId" />
    <html:hidden property="workFinsDetailDTO.eqLocId" />
    <html:hidden property="workFinsDetailDTO.deptId" />
    <html:hidden property="workFinsDetailDTO.examBy" />
    <html:hidden property="workFinsDetailDTO.finsPassStatus" />

	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.description" />
 	
	<div class="article_box">
		<div class="form_box">
				<!-- 비행검사명 -->
				<div class="field">
					<label><bean:message key="LABEL.finsDesc"/></label>
					<div class="input_box">
						<html:text property="workFinsDetailDTO.finsDesc"  tabindex="40" />
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.finsStatus"/></label>
					<div class="input_read">
						<html:text property="workFinsDetailDTO.finsStatusDesc" tabindex="20"  readonly="true"/>
					</div>
				</div>
				<!-- 시설명 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.fEquipDesc"/></label>
					<div class="input_box">
						<html:text property="workFinsDetailDTO.equipDesc"  tabindex="40" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 시설위치 -->
				<div class="field">
					<label><bean:message key="LABEL.fEqLocDesc"/></label>
					<div class="input_read">
						<html:text property="workFinsDetailDTO.eqLocDesc" readonly="true" />
					</div>
				</div>
				<!-- 항공기기종 -->
				<div class="field">
					<label><bean:message key="LABEL.finsType"/></label>
					<div class="input_box">
						<html:text property="workFinsDetailDTO.finsType"  tabindex="40" />
					</div>
				</div>
				<!-- 부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="workFinsDetailDTO.deptDesc" tabindex="50"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
			    <!-- 희망일자 -->
				<div class="field">
					<label><bean:message key="LABEL.mainPlanDate"/></label>
					<div class="input_box">
						<html:text property="workFinsDetailDTO.mainPlanDate" tabindex="80" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 예비희망일자 -->
				<div class="field">
					<label><bean:message key="LABEL.minPlanDate"/></label>
					<div class="input_box">
						<html:text property="workFinsDetailDTO.minPlanDate" tabindex="80" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 검사시작일시 -->
			    <div class="field">
			    	<label><bean:message key="LABEL.insStartDate"/></label>
			    	<div class="datetime_wrap">
			    		<div class="input_box input_carendar">
			    			<html:text property="workFinsDetailDTO.startDate"  tabindex="120" />
			    			<p class="open_calendar"><span>날짜</span></p>
			    		</div>
			    		<div class="input_box">
			    			<html:text property="workFinsDetailDTO.startTime"   tabindex="130"/>
			    			<p class="open_time"><span>시간</span></p>
			    		</div>
			    	</div>
			    </div>
				<!-- 검사종료일시 -->
			    <div class="field">
			    	<label><bean:message key="LABEL.insEndDate"/></label>
			    	<div class="datetime_wrap">
			    		<div class="input_box input_carendar">
			    			<html:text property="workFinsDetailDTO.endDate"  tabindex="120" />
			    			<p class="open_calendar"><span>날짜</span></p>
			    		</div>
			    		<div class="input_box">
			    			<html:text property="workFinsDetailDTO.endTime"   tabindex="130"/>
			    			<p class="open_time"><span>시간</span></p>
			    		</div>
			    	</div>
			    </div>
			    <!-- 중요정도 -->
				<div class="field">
					<label><bean:message key="LABEL.finsPassStatus"/></label>
					<div class="input_box">
						<html:text property="workFinsDetailDTO.finsPassStatusDesc" tabindex="140"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 검사예정일 -->
				<div class="field">
					<label><bean:message key="LABEL.insPlanDate"/></label>
					<div class="input_box">
						<html:text property="workFinsDetailDTO.insPlanDate" tabindex="145" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 특이사항 -->
				<div class="field_long">
					<label><bean:message key="LABEL.uniqRemark"/></label>
					<div class="input_box">
						<html:textarea property="workFinsDetailDTO.remark" styleClass="ta150" tabindex="150" />
					</div>
				</div>
			</div> <!-- End of Form_box -->
		</div> <!-- End of Article_box -->
	</html:form>
</body>
</html:html>