<%--===========================================================================
상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.mamt.magoal.action.MaMtGoalDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html> 
<head>
<!-- 월별보전목표 -->
<title><bean:message key='LABEL.accntNo' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">
/** 자동완성 변수 */
var plantTypeAc;
function loadPage() 
{
    if(ckCreate(currentPageId)) goInput();
    else 
    {
    	goUpdate();
    }
    
    setTitle("maMtGoalDetailDTO.yyyymm", "maMtGoalDetailDTO.plantDesc");
    
    setForUpdate();
    
	plantTypeAc = new autoC({"maMtGoalDetailDTO.plantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setKeyName("maMtGoalDetailDTO.plant");
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setAcResultMap({
        "maMtGoalDetailDTO.plant":"plant"
    });
	plantTypeAc.init();
}

/**
 * 입력
 */
function goInput()
{
	sequenceNextVal('SQAMTPOINT_ID');
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maMtGoalDetailForm.elements['maMtGoalDetailDTO.plant'].value = loginUser.plant;
		maMtGoalDetailForm.elements['maMtGoalDetailDTO.plantDesc'].value = loginUser.plantDesc;
	}
}

/**
 * 수정
 */
function goUpdate()
{
    setDisable(document.getElementById("yyyyMmDiv"));
    setDisable(document.getElementById("plantDiv"));
    setDisable(document.getElementById("mtPointDiv"));

}

function setSequenceVal(sequenceVal)
{
	maMtGoalDetailForm.elements['maMtGoalDetailDTO.mtpointId'].value = sequenceVal;
    maMtGoalDetailForm.elements['maMtGoalCommonDTO.mtpointId'].value = sequenceVal;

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
    if(ckCreate(currentPageId)) maMtGoalDetailForm.strutsAction.value = "<%=MaMtGoalDetailAction.MTGOAL_DETAIL_INPUT%>";
    else maMtGoalDetailForm.strutsAction.value = '<%=MaMtGoalDetailAction.MTGOAL_DETAIL_UPDATE%>';
    
    var actionUrl = contextPath + "/maMtGoalDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(maMtGoalDetailForm), 'afterSave');
}

/**
 * 저장후 호출
 */
 function afterSave(ajaxXmlDoc)
 {
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     maMtGoalDetailForm.elements['maMtGoalCommonDTO.mtpointId'].value = maMtGoalDetailForm.elements['maMtGoalDetailDTO.mtpointId'].value;
     if (parent.findGridRow)	parent.findGridRow(maMtGoalDetailForm.elements['maMtGoalCommonDTO.mtpointId'].value);
     getTopPage().afterSaveAll(currentPageId);
     
     goUpdate();
     setTitle("maMtGoalDetailDTO.yyyymm", "maMtGoalDetailDTO.plantDesc");
     
 }

function setTotalAmt(planAmtSum)
{
	maMtGoalDetailForm.elements['maMtGoalDetailDTO.assignAmt'].value = setNumberFormat(planAmtSum);
}
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

	<html:form action="/maMtGoalDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maMtGoalCommonDTO.mtpointId" />
    <html:hidden property="maMtGoalDetailDTO.mtpointId" />
    
    <html:hidden property="maMtGoalDetailDTO.plant" />
    <html:hidden property="maMtGoalDetailDTO.mtpoint" />
    
    <div class="article_box" id="detailBox">
        <div class="form_box">
        	 
        	 <div class="field" id="yyyyMmDiv">
        	 	<label class="check"><bean:message key="LABEL.yyyymm"/></label>
        	 	<div class="input_read">
        	 		<html:text property="maMtGoalDetailDTO.yyyymm" readonly="true" tabindex="10"/>
				    <p class="open_mon_calendar"><span>날짜</span></p>
        	 	</div>
        	 </div>
        	 <div class="field" id="plantDiv">
        	 	<label class="check"><bean:message key="LABEL.plant"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maMtGoalDetailDTO.plantDesc" tabindex="20" />
                    <p class="open_spop">
                        <a>
                            <span>조회</span>
                        </a>
                    </p>
        	 	</div>
        	 </div>
        	 <div class="field" id="mtPointDiv">
        	 	<label class="check"><bean:message key="LABEL.goalItem"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maMtGoalDetailDTO.mtpointDesc" tabindex="30"
                        onblur="valSysDir('maMtGoalDetailDTO.mtpoint', 'maMtGoalDetailDTO.mtpointDesc', 'MTPOINT', true);"/>
                    <p class="open_spop">
                        <a href="javascript:lovSysDir('maMtGoalDetailDTO.mtpoint', 'maMtGoalDetailDTO.mtpointDesc', 'MTPOINT');">
                            <span>조회</span>
                        </a>
                    </p>
        	 	</div>
        	 </div>
        	 <div class="field_blank"></div>
        	 <!-- 목표값 -->
        	 <div class="field">
				<label class="check"><bean:message key="LABEL.goalValue"/></label>
				<div class="input_box">
					<html:text property="maMtGoalDetailDTO.pvalue" tabindex="40" styleClass="num"/>
				</div>
			</div>
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maMtGoalDetailDTO.remark" styleClass="ta50" tabindex="50" />
				</div>
			</div>
        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->
</html:form>
            
</body>
</html:html>