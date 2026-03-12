<%--===========================================================================
관리검사 - 상세
author  kim21017
version $Id: workMnginsDetail.jsp,v 1.0 2015/12/04 04:13:54 kim21017 Exp $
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
<%@ page import="enhance.kac.mngins.action.WorkMnginsDetailAction"%>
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
		goTabPage("workMnginsEquipList");
	}
	
	setTitle("workMnginsDetailDTO.mngDesc");
	if(workMnginsDetailForm.elements['workMnginsDetailDTO.mngStatus'].value == "C"||workMnginsDetailForm.elements['workMnginsDetailDTO.mngStatus'].value == "P"){
	
		setDisableAll();
	}
	else
	{		
		setEnableAll();
	}
	setForUpdate();
	
    equipAc = new autoC({"workMnginsDetailDTO.equipDesc":"description"});
    equipAc.setTable("TAEQUIPMENT");
    equipAc.setKeyName("workMnginsDetailDTO.equipId");
    equipAc.setAcConditionMap({
    	"eqctg_type":"BD"
  	   });
    equipAc.setAcResultMap({
        "workMnginsDetailDTO.equipId":"equip_id",
        "workMnginsCommonDTO.eqLocId":"eqloc_id",
        "workMnginsDetailDTO.eqLocId":"eqloc_id",
        "workMnginsDetailDTO.eqLocDesc":"eqLocDesc"
    });
    equipAc.init();
    

	
    deptAc = new autoC({"workMnginsDetailDTO.deptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setKeyName("workMnginsDetailDTO.deptId");
    deptAc.setAcResultMap({
        "workMnginsDetailDTO.deptId":"dept_id"
    });
    deptAc.init();

	

    
    acSysDesc("workMnginsDetailDTO.mngInsStatusDesc","workMnginsDetailDTO.mngInsStatus","MNGINS_STATUS",true);
    
    acSysDesc("workMnginsDetailDTO.mngStatusDesc","workMnginsDetailDTO.mngStatus","MNGINSLST_STATUS",true);
    
    acSysDesc("workMnginsDetailDTO.mngInsGradeDesc","workMnginsDetailDTO.mngInsGrade","MNGINS_GRADE",true);
    
    checkEqLoc();
   
}

function afterAutoCmpt(code)
{
	checkEqLoc();
}

function checkEqLoc()
{
	var eqlocId = workMnginsDetailForm.elements['workMnginsDetailDTO.eqLocId'].value;
	 
	if(eqlocId != "") 
	{
		$('#workMnginsEquipList_tabList').show();
		
		var ifm = getParentIframe("workMnginsEquipList");
		
		if(typeof ifm.goSearch == "function") ifm.goSearch();
		//보이게 해주세요.
		
		resizeTabFrame();
	}
	else
	{
		//안 보이게 해주세요.
		$('#workMnginsEquipList_tabList').hide();
		
		resizeTabFrame();
	}
} 
/**
 * setDisableAll() Call Back 
 */
function afterDisable()
{
	if(workMnginsDetailForm.elements['workMnginsDetailDTO.mngStatus'].value == "C")
	{
		$('.b_createsched').hide();
		$('.b_completed').hide();
	}
	else if(workMnginsDetailForm.elements['workMnginsDetailDTO.mngStatus'].value == "P")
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
	workMnginsDetailForm.elements['workMnginsDetailDTO.mngStatus'].value = "W";
	//valSysDir('workMnginsDetailDTO.mngStatus', 'workMnginsDetailDTO.mngStatusDesc', 'FINSLST_STATUS', true);

	var sysCode = acSysCode("workMnginsDetailDTO.mngStatus","workMnginsDetailDTO.mngStatusDesc","MNGINSLST_STATUS");
	sysCode.exec();
	   
	
	//workMnginsDetailForm.elements['workMnginsDetailDTO.reqDate'].value = getToday();
/* 
	workMnginsDetailForm.elements['workMnginsDetailDTO.deptId'].value    = loginUser.deptId;
	workMnginsDetailForm.elements['workMnginsDetailDTO.deptDesc'].value  = loginUser.deptDesc;
	workMnginsDetailForm.elements['workMnginsDetailDTO.examBy'].value     =loginUser.userId;
	workMnginsDetailForm.elements['workMnginsDetailDTO.examByName'].value   =loginUser.userName; */
	
	workMnginsDetailForm.elements['workMnginsDetailDTO.writeBy'].value     =loginUser.userId;
	workMnginsDetailForm.elements['workMnginsDetailDTO.writeByDesc'].value   =loginUser.userName; 
	workMnginsDetailForm.elements['workMnginsDetailDTO.updDate'].value = getToday();
}

function setSequenceVal(sequenceVal)
{
	workMnginsDetailForm.elements['workMnginsDetailDTO.mngInsLstId'].value = sequenceVal;
	workMnginsDetailForm.elements['workMnginsCommonDTO.mngInsLstId'].value = sequenceVal;
	//workMnginsDetailForm.elements['workMnginsDetailDTO.ptPrListNo'].value = sequenceVal;
	
	goTabPage("workMnginsEquipList");
}

function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.workMnginsDetailForm;
	
	if(pageId == "maDocLibList" || pageId == "maMnginsDocLibList")
	{	
		workMnginsDetailForm.elements['maDocLibCommonDTO.objectId'].value = workMnginsDetailForm.elements['workMnginsCommonDTO.mngInsLstId'].value;
		workMnginsDetailForm.elements['maDocLibCommonDTO.objectType'].value = "MNGINS";  // docDesc
		workMnginsDetailForm.elements['maDocLibCommonDTO.description'].value = workMnginsDetailForm.elements['workMnginsDetailDTO.mngDesc'].value;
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
	if(ckCreate(currentPageId)) workMnginsDetailForm.strutsAction.value = "<%=WorkMnginsDetailAction.BUY_DETAIL_INPUT%>";
	else workMnginsDetailForm.strutsAction.value = '<%=WorkMnginsDetailAction.BUY_DETAIL_UPDATE%>';
	
	var actionUrl = contextPath + "/workMnginsDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(workMnginsDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
 	//=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     workMnginsDetailForm.elements['workMnginsCommonDTO.mngInsLstId'].value = workMnginsDetailForm.elements['workMnginsDetailDTO.mngInsLstId'].value;
     if (parent.findGridRow)	parent.findGridRow(workMnginsDetailForm.elements['workMnginsCommonDTO.mngInsLstId'].value);

     $('.b_createsched').show();
     setTitle("workMnginsDetailDTO.finsDesc");
     
     getTopPage().afterSaveAll(currentPageId);
 }
 
 //일정생성완료
 function goCreatesched(){
	 if(checkIsUpdate(document)){
		 alertMessage1("<bean:message key='MESSAGE.MSG0179'/>");
	 }else{
		 if(checkRequireValue('workMnginsDetailDTO.mngDesc','<bean:message key="LABEL.title"/>')) return;
		//================================
		// 필수 항목 체크한다.
		//================================
		if(checkValidation()) return;


		getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0042'/>", function(result){
			 if(result){
				workMnginsDetailForm.strutsAction.value = '<%=WorkMnginsDetailAction.BUY_DETAIL_CREATESCHED%>';
				 var actionUrl = contextPath + "/workMnginsDetail.do";
					XMLHttpPost(actionUrl, FormQueryString(workMnginsDetailForm), 'afterCreate');
			 }
			});
	 }
 }

 
 function afterCreate(){
	 alertMessage1("<bean:message key='MESSAGE.MSG034'/>");
	//작성상태 - W 신청완료
	workMnginsDetailForm.elements['workMnginsDetailDTO.mngStatusDesc'].value = "P";
	valSysDir('workMnginsDetailDTO.mngStatus', 'workMnginsDetailDTO.mngStatusDesc', 'MNGINSLST_STATUS', true);
	if (parent.findGridRow)	parent.findGridRow(workMnginsDetailForm.elements['workMnginsDetailDTO.mngInsLstId'].value);
	 setDisableAll();
	 $('.b_completed').show();	
 }

 
 
 //완료버튼 클릭
 function goCompleted(){
	 if(checkIsUpdate(document)){
		 alertMessage1("<bean:message key='MESSAGE.MSG0033'/>");
	 }else{
		 if(checkRequireValue('workMnginsDetailDTO.finsDesc','<bean:message key="LABEL.title"/>')) return;
		//================================
		// 필수 항목 체크한다.
		//================================
		if(checkValidation()) return;


		getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0042'/>", function(result){
			 if(result){
				workMnginsDetailForm.strutsAction.value = '<%=WorkMnginsDetailAction.BUY_DETAIL_CONFIRM%>';
				 var actionUrl = contextPath + "/workMnginsDetail.do";
					XMLHttpPost(actionUrl, FormQueryString(workMnginsDetailForm), 'afterConfirm');
			 }
			});
	 }
 }

 
 function afterConfirm(){
	 alertMessage1("<bean:message key='MESSAGE.MSG034'/>");
	//작성상태 - C 완료
	workMnginsDetailForm.elements['workMnginsDetailDTO.mngStatusDesc'].value = "C";
	valSysDir('workMnginsDetailDTO.mngStatus', 'workMnginsDetailDTO.mngStatusDesc', 'FINSLST_STATUS', true);
	if (parent.findGridRow)	parent.findGridRow(workMnginsDetailForm.elements['workMnginsDetailDTO.mngInsLstId'].value);
	 setDisableAll();
	 $('.b_createsched').hide();
	 $('.b_completed').hide();	
 }
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/workMnginsDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="workMnginsCommonDTO.mngInsLstId" />
	<html:hidden property="workMnginsDetailDTO.mngInsLstId" />
	<html:hidden property="workMnginsDetailDTO.mngStatus" />
	<html:hidden property="workMnginsDetailDTO.equipId" />
	<html:hidden property="workMnginsDetailDTO.mngInsStatus" />
	<html:hidden property="workMnginsDetailDTO.eqLocId" />
	<html:hidden property="workMnginsDetailDTO.mngInsGrade" />
	<html:hidden property="workMnginsDetailDTO.deptId" />
	<html:hidden property="workMnginsDetailDTO.writeBy" />
	<html:hidden property="workMnginsCommonDTO.eqlocId"/>

	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.description" />
 	
	<div class="article_box">
		<div class="form_box">
				<!-- 관리검사명 -->
				<div class="field">
					<label><bean:message key="LABEL.mngDesc"/></label>
					<div class="input_box">
						<html:text property="workMnginsDetailDTO.mngDesc"  tabindex="10" />
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.mngInslstStatus"/></label>
					<div class="input_read">
						<html:text property="workMnginsDetailDTO.mngStatusDesc" tabindex="20"  readonly="true"/>
					</div>
				</div>
				<!-- 시설명 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.fEquipDesc"/></label>
					<div class="input_box">
						<html:text property="workMnginsDetailDTO.equipDesc"  tabindex="30" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 종결여부 -->
				<div class="field">
					<label><bean:message key="LABEL.mngInsStatus"/></label>
					<div class="input_box">
						<html:text property="workMnginsDetailDTO.mngInsStatusDesc" tabindex="40"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 시설위치 -->
				<div class="field_long">
					<label><bean:message key="LABEL.fEqLocDesc"/></label>
					<div class="input_read">
						<html:text property="workMnginsDetailDTO.eqLocDesc" readonly="true" />
					</div>
				</div>
				<!-- 관리검사명 -->
				<div class="field">
					<label><bean:message key="LABEL.regulation"/></label>
					<div class="input_box">
						<html:text property="workMnginsDetailDTO.regulation"  tabindex="50" />
					</div>
				</div>
				<!-- 중요정도 -->
				<div class="field">
					<label><bean:message key="LABEL.mngInsGrade"/></label>
					<div class="input_box">
						<html:text property="workMnginsDetailDTO.mngInsGradeDesc" tabindex="60"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 팀장 -->
			    <div class="field">
			    	<label><bean:message key="LABEL.teamLeader"/></label>
			    	<div class="input_box">
			    		<html:text property="workMnginsDetailDTO.teamLeader" tabindex="70"/>
			    	</div>
			    </div>
				<!-- 부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="workMnginsDetailDTO.deptDesc" tabindex="80"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 검사관 -->
			    <div class="field">
			    	<label><bean:message key="LABEL.examiner"/></label>
			    	<div class="input_box">
			    		<html:text property="workMnginsDetailDTO.examiner" tabindex="90"/>
			    	</div>
			    </div>
				<!-- 관리검사일자 -->
				<div class="field">
					<label><bean:message key="LABEL.mnginsDate"/></label>
					<div class="input_box">
						<html:text property="workMnginsDetailDTO.mnginsDate" tabindex="100" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>				
				<!-- 부적합사항 -->
				<div class="field_long">
					<label><bean:message key="LABEL.modcdDesc"/></label>
					<div class="input_box">
						<html:textarea property="workMnginsDetailDTO.mocdDesc" styleClass="ta50" tabindex="110" />
					</div>
				</div>				
				<!-- 권고사항 -->
				<div class="field_long">
					<label><bean:message key="LABEL.sucdDesc"/></label>
					<div class="input_box">
						<html:textarea property="workMnginsDetailDTO.sucdDesc" styleClass="ta50" tabindex="120" />
					</div>
				</div>						
				<!-- 조치결과 -->
				<div class="field_long">
					<label><bean:message key="LABEL.reCdResult"/></label>
					<div class="input_box">
						<html:textarea property="workMnginsDetailDTO.recdDesc" styleClass="ta50" tabindex="130" />
					</div>
				</div>		
				<!-- 비고 -->
				<div class="field_long">
					<label><bean:message key="LABEL.remark"/></label>
					<div class="input_box">
						<html:textarea property="workMnginsDetailDTO.remark" styleClass="ta50" tabindex="140" />
					</div>
				</div>			
			    <!-- 작성자 -->
			    <div class="field">
			    	<label><bean:message key="LABEL.writeBy"/></label>
			    	<div class="input_read">
			    		<html:text property="workMnginsDetailDTO.writeByDesc" tabindex="150" readonly="true"/>
			    	</div>
			    </div>			
				<!-- 작성일자 -->
				<div class="field">				
					<label><bean:message key="LABEL.updDate"/></label>
					<div class="input_read">
						<html:text property="workMnginsDetailDTO.updDate" tabindex="160" readonly="true" />
					</div>
				</div>
			</div> <!-- End of Form_box -->
		</div> <!-- End of Article_box -->
	</html:form>
</body>
</html:html>