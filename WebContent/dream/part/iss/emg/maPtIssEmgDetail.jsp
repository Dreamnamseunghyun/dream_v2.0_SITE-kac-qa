<%--===========================================================================
긴급출고 - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.part.iss.emg.action.MaPtIssEmgDetailAction"%> 
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html> 
<head>
<!-- 긴급출고 -->
<title><bean:message key='LABEL.partNo' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
<!--//

var partNoAc;
var mainMngAc;
var wareHouseAc;
var partGradeAc;
function loadPage() 
{
	chkStatus();
	
    if(ckCreate(currentPageId)) goInput();
    else 
    {
    	setPtIssEmgTitle();
    	goUpdate();
    }
    
    setForUpdate();
    

	partNoAc = new autoC({"maPtIssEmgDetailDTO.partNo":"part_no"});
	partNoAc.setAcConditionMap({
	   "comp_no":loginUser.compNo
	   ,"part_categ":"SPPT"
	   });
	partNoAc.setTable("TAPARTS");
	partNoAc.setAcResultMap({
	    "maPtIssEmgDetailDTO.partId":"part_id"
	    ,"maPtIssEmgDetailDTO.partDesc":"full_desc"    
	});
	partNoAc.setKeyName("maPtIssEmgDetailDTO.partId"); 
	partNoAc.init();
    
	mainMngAc = new autoC({"maPtIssEmgDetailDTO.recByName":"emp_name"});
	mainMngAc.setAcConditionMap({
		"comp_no":loginUser.compNo,
    	"is_join":"Y"
		   });
	mainMngAc.setTable("TAEMP");
	mainMngAc.setKeyName("maPtIssEmgDetailDTO.recBy");
	mainMngAc.setAcResultMap({
	    "maPtIssEmgDetailDTO.recBy":"emp_id"
	});
	mainMngAc.init();
	
	wareHouseAc = new autoC({"maPtIssEmgDetailDTO.wname":"wname"});
    wareHouseAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"wh_categ":"PART"
  	   });
    wareHouseAc.setTable("TAWAREHOUSE");
    wareHouseAc.setKeyName("maPtIssEmgDetailDTO.wcodeId");
    wareHouseAc.setAcResultMap({
        "maPtIssEmgDetailDTO.wcodeId":"wcode_id"
    });
    wareHouseAc.init();
    
    acSysDesc("maPtIssEmgDetailDTO.partGradeDesc","maPtIssEmgDetailDTO.partGrade","PART_GRADE",true);

	/* $("input[name='maPtIssEmgDetailDTO.partNo']").on({
		"keyup":function(e){
			valPartNo('maPtIssEmgDetailDTO.partId','maPtIssEmgDetailDTO.partNo','maPtIssEmgDetailDTO.partDesc', true);
		}
	}); */
}

/**
 * Check Status 
 */
function chkStatus()
{
	var ptemgissStatus = maPtIssEmgDetailForm.elements['maPtIssEmgDetailDTO.ptemgissStatus'].value;
	 //완료!
	if(ptemgissStatus=="C")
	{
		setDisableAll();
	}
	else{
		setEnableAll();
	}
}

function setPtIssEmgTitle()
{
    setTitle("maPtIssEmgDetailDTO.ptemgisslistId", "maPtIssEmgDetailDTO.partNo");
}

/**
 * 입력
 */
function goInput()
{
	sequenceNextVal('SQAPTEMGISSLIST_ID');

    maPtIssEmgDetailForm.elements['maPtIssEmgDetailDTO.ptemgissStatus'].value = "W";
    valSysDirCode('maPtIssEmgDetailDTO.ptemgissStatus', 'maPtIssEmgDetailDTO.ptemgissStatusDesc', 'PTEMGISS_STATUS', true);
    
    maPtIssEmgDetailForm.elements['maPtIssEmgDetailDTO.issueDept'].value = loginUser.deptId;
    maPtIssEmgDetailForm.elements['maPtIssEmgDetailDTO.issueDeptDesc'].value = loginUser.deptDesc;
    maPtIssEmgDetailForm.elements['maPtIssEmgDetailDTO.issueBy'].value = loginUser.empId;
    maPtIssEmgDetailForm.elements['maPtIssEmgDetailDTO.issueByName'].value = loginUser.empName;
}

function setSequenceVal(sequenceVal)
{
	maPtIssEmgDetailForm.elements['maPtIssEmgDetailDTO.ptemgisslistId'].value = sequenceVal;
	maPtIssEmgDetailForm.elements['maPtIssEmgCommonDTO.ptemgisslistId'].value = sequenceVal;
}

/**
 * 수정
 */
function goUpdate()
{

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
    
    var issueQty = maPtIssEmgDetailForm.elements['maPtIssEmgDetailDTO.issueQty'].value;
    if(issueQty == "" || parseFloat(issueQty) == 0 )
    {
    	alertMessage1("<bean:message key='LABEL.useQty'/>"+"<bean:message key='MESSAGE.MSG0013' />");
    	return;
    }
        
    //strutsAction 셋팅.
    if(ckCreate(currentPageId)) maPtIssEmgDetailForm.strutsAction.value = "<%=MaPtIssEmgDetailAction.PTISSEMG_DETAIL_INPUT%>";
    else maPtIssEmgDetailForm.strutsAction.value = '<%=MaPtIssEmgDetailAction.PTISSEMG_DETAIL_UPDATE%>';
    
    var actionUrl = contextPath + "/maPtIssEmgDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(maPtIssEmgDetailForm), 'afterSave');
}

/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
   //=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================

    if (parent.findGridRow)	parent.findGridRow(maPtIssEmgDetailForm.elements['maPtIssEmgCommonDTO.ptemgisslistId'].value);
    getTopPage().afterSaveAll(currentPageId);
    
    goUpdate();
    setPtIssEmgTitle();
    
    chkStatus();
}
/**
 * Popup에서 데이터 선택후 호출됨. 
 */
function afterSetValue()
{

}

/**
 * 출고처리
 */
function goConfirmiss()
{
	if(ckCreate(currentPageId)) return;
		
	if(checkIsUpdate(document)){
		 alertMessage1("<bean:message key='MESSAGE.MSG0033'/>");
	 }else{
		 getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0053'/>", function(result){
			 if(result){
				//================================
				// 필수 항목 체크한다.
				//================================
				if(checkValidation()) return;

				 maPtIssEmgDetailForm.strutsAction.value = '<%=MaPtIssEmgDetailAction.PTISSEMG_ISSUE%>';
				 var actionUrl = contextPath + "/maPtIssEmgDetail.do";
					XMLHttpPost(actionUrl, FormQueryString(maPtIssEmgDetailForm), 'afterConfirm');
			 }
			});
	 }
}

function afterConfirm(ajaxXmlDoc)
{
	//출고 처리했습니다.
	alertMessage1("<bean:message key='MESSAGE.MSG0066'/>");
		
	//완료!
	maPtIssEmgDetailForm.elements['maPtIssEmgDetailDTO.ptemgissStatus'].value = "C";
	valSysDirCode('maPtIssEmgDetailDTO.ptemgissStatus', 'maPtIssEmgDetailDTO.ptemgissStatusDesc', 'PTEMGISS_STATUS', true);
	chkStatus();
	
	 if (parent.findGridRow)	parent.findGridRow(maPtIssEmgDetailForm.elements['maPtIssEmgCommonDTO.ptemgisslistId'].value);
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

	<html:form action="/maPtIssEmgDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maPtIssEmgCommonDTO.compNo" />
	<html:hidden property="maPtIssEmgCommonDTO.ptemgisslistId" />
	
    <html:hidden property="maPtIssEmgDetailDTO.wcodeId" />
    <html:hidden property="maPtIssEmgDetailDTO.partId" />
    <html:hidden property="maPtIssEmgDetailDTO.partGrade" />
    <html:hidden property="maPtIssEmgDetailDTO.wkorId" />
    <html:hidden property="maPtIssEmgDetailDTO.wopartId" />
    <html:hidden property="maPtIssEmgDetailDTO.ptemgissStatus" />
    <html:hidden property="maPtIssEmgDetailDTO.ptemgTaskStatus" />
    <html:hidden property="maPtIssEmgDetailDTO.ptissType" />
    <html:hidden property="maPtIssEmgDetailDTO.issueBy" />
    <html:hidden property="maPtIssEmgDetailDTO.wcodeId" />
    <html:hidden property="maPtIssEmgDetailDTO.issueDept" />
    <html:hidden property="maPtIssEmgDetailDTO.recBy" />
    
    <div class="article_box" id="detailBox">
        <div class="form_box">
        	 <!-- 출고번호 -->
        	 <div class="field">
        	 	<label><bean:message key="LABEL.ptIssListId"/></label>
        	 	<div class="input_read">
        	 		<html:text property="maPtIssEmgDetailDTO.ptemgisslistId" tabindex="10" readonly="true"/>
        	 	</div>
        	 </div>
        	 <!-- 출고상태 -->
        	 <div class="field">
        	 	<label><bean:message key="LABEL.issStatus"/></label>
        	 	<div class="input_read">
        	 		<html:text property="maPtIssEmgDetailDTO.ptemgissStatusDesc" tabindex="20" readonly="true"/>
        	 	</div>
        	 </div>
        	 <!-- 출고일자 -->
        	 <div class="field">
        	 	<label class="check"><bean:message key="LABEL.issDate"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtIssEmgDetailDTO.issueDate" tabindex="30"/>
        	 		<p class="open_calendar"><span>날짜</span></p>
        	 	</div>
        	 </div>
        	 <!-- 창고 -->
        	 <div class="field">
        	 	<label class="check"><bean:message key="LABEL.wname"/></label>
        	 	<div id="wnameDiv" class="input_box">
        	 		<html:text property="maPtIssEmgDetailDTO.wname" tabindex="40"/>
                    <p id="wnameSchBtn" class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>    
                    </p>
        	 	</div>
        	 </div>
        	 <!-- 부품번호 -->
        	 <div class="field">
        	 	<label class="check"><bean:message key="LABEL.partNo"/></label>
                <div id="partNoDiv" class="input_box">
                    <html:text property="maPtIssEmgDetailDTO.partNo" tabindex="50"/>
                    <p id="partNoSchBtn" class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
                </div>
        	 </div>
        	 <!-- 자재등급 -->
			 <div class="field">
				<label class="check"><bean:message key="LABEL.partGrade"/></label>
				<div class="input_box">
					<html:text property="maPtIssEmgDetailDTO.partGradeDesc" tabindex="60" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			 </div>
        	 <!-- 부품명 -->
			 <div class="field_long">
				<label><bean:message key="LABEL.partNameSize"/></label>
        	 	<div class="input_read">
        	 		<html:text property="maPtIssEmgDetailDTO.partDesc" readonly="true" tabindex="70"/>
        	 	</div>
			 </div>
			 <!-- 사용수량 -->
        	 <div class="field">
        	 	<label class="check"><bean:message key="LABEL.useQty"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maPtIssEmgDetailDTO.issueQty" tabindex="80" styleClass="num"/>
        	 	</div>
        	 </div>
        	 <!-- 출고부서 -->
        	 <div class="field">
        	 	<label><bean:message key="LABEL.issDept"/></label>
        	 	<div class="input_read">
        	 		<html:text property="maPtIssEmgDetailDTO.issueDeptDesc" readonly="true" tabindex="90"/>
        	 	</div>
        	 </div>
			 <!-- 수령자 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.recBy"/></label>
				<div class="input_box">
					<html:text property="maPtIssEmgDetailDTO.recByName" tabindex="100"/>
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 출고담당자 -->
			<div class="field">
				<label><bean:message key="LABEL.issIncharge"/></label>
				<div class="input_read">
					<html:text property="maPtIssEmgDetailDTO.issueByName" tabindex="110" readonly="true"/>
				</div>
			</div>

        	 <!-- 작업명 -->
			 <div class="field_long">
				<label><bean:message key="LABEL.woName"/></label>
				<div class="input_read">
					<html:text property="maPtIssEmgDetailDTO.woDesc" tabindex="120" readonly="true" />
				</div>
			 </div>
			 <!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maPtIssEmgDetailDTO.remark" styleClass="ta50" tabindex="130" />
				</div>
			</div>
			

        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->
</html:form>
            
</body>
</html:html>