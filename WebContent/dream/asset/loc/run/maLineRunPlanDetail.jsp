<%--===========================================================================
라인가동계획 - 상세
author kim21017
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.asset.loc.run.action.MaLineRunPlanDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html> 
<head>
<!-- 라인가동계획 -->
<title><bean:message key='MENU.LNRUNPLAN' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">// 저장 시 수행되는 action
<!--//
var plantTypeAc;
var eqLocDescAc;
function loadPage() 
{
    if(ckCreate(currentPageId)) goInput();
    else 
    {
    	goUpdate();
    }
    maLineRunPlanDetailForm.elements['maLineRunPlanDetailDTO.lnStr'].value = "";
    setTitle("maLineRunPlanDetailDTO.wrkDate", "maLineRunPlanDetailDTO.lineDesc");
    setForUpdate();
    
    plantTypeAc = new autoC({"maLineRunPlanDetailDTO.plantDesc":"description"});
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setKeyName("maLineRunPlanDetailDTO.plantId");
	plantTypeAc.setAcResultMap({
        "maLineRunPlanDetailDTO.plantId":"plant"
    });
	plantTypeAc.init();
	
	eqLocDescAc = new autoC({"maLineRunPlanDetailDTO.lineDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setKeyName("maLineRunPlanDetailDTO.lineId");
    eqLocDescAc.setAcResultMap({
        "maLineRunPlanDetailDTO.lineId":"eqloc_id"
    });
    eqLocDescAc.init();
}

/**
 * 입력
 */
function goInput()
{
    sequenceNextVal('SQALNWRKTIME_ID');
    if(loginUser.plant!='null'&&loginUser.plant!=''){
    	maLineRunPlanDetailForm.elements['maLineRunPlanDetailDTO.plantId'].value = loginUser.plant;
    	maLineRunPlanDetailForm.elements['maLineRunPlanDetailDTO.plantDesc'].value = loginUser.plantDesc;
	}
}

/**
 * 수정
 */
function goUpdate()
{
}

function setSequenceVal(sequenceVal)
{
	maLineRunPlanDetailForm.elements['maLineRunPlanDetailDTO.lnWrkTimeId'].value = sequenceVal;
    maLineRunPlanDetailForm.elements['maLineRunPlanCommonDTO.lnWrkTimeId'].value = sequenceVal;
}


/**
 * 공장 라인 일자 중복체크
 */
function valLineRunPlan()
{
    isValid = 0;
    var actionUrl = contextPath + "/maLineRunPlanDetail.do";
    var param =  "&strutsAction=" + '<%= MaLineRunPlanDetailAction.LINE_RUN_PLAN_DETAIL_CHECK %>'
                  +  "&" + FormQueryString(maLineRunPlanDetailForm);
    XMLHttpPostVal(actionUrl, param, 'setValidLineRunPlan');
}

/**
 * valLineRunPlanNo()실행 후 호출
 */
var isValid = 0;
function setValidLineRunPlan(ajaxXmlDoc)
{
    isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
    
    if(isValid != '0')
    {
        maLineRunPlanDetailForm.elements['maLineRunPlanDetailDTO.wrkDate'].value = '';
        maLineRunPlanDetailForm.elements['maLineRunPlanDetailDTO.wrkDate'].focus();
        closeModal();
        // 중복되었습니다.
        alertMessage1("<bean:message key='MESSAGE.MSG0046' />");
    }else{
    	maLineRunPlanDetailForm.strutsAction.value = "<%=MaLineRunPlanDetailAction.LINE_RUN_PLAN_DETAIL_INPUT%>";
    	var actionUrl = contextPath + "/maLineRunPlanDetail.do";
        XMLHttpPost(actionUrl, FormQueryString(maLineRunPlanDetailForm), 'afterSave');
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
    if(ckCreate(currentPageId)){
    	valLineRunPlan();
    }else{
    	maLineRunPlanDetailForm.strutsAction.value = '<%=MaLineRunPlanDetailAction.LINE_RUN_PLAN_DETAIL_UPDATE%>';
    	var actionUrl = contextPath + "/maLineRunPlanDetail.do";
        XMLHttpPost(actionUrl, FormQueryString(maLineRunPlanDetailForm), 'afterSave');
    }
}

/**
 * 저장후 호출
 */
 function afterSave(ajaxXmlDoc)
 {
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     maLineRunPlanDetailForm.elements['maLineRunPlanCommonDTO.lnWrkTimeId'].value = maLineRunPlanDetailForm.elements['maLineRunPlanDetailDTO.lnWrkTimeId'].value;

     if (parent.findGridRow) parent.findGridRow(maLineRunPlanDetailForm.elements['maLineRunPlanCommonDTO.lnWrkTimeId'].value);
     getTopPage().afterSaveAll(currentPageId);
     
     setTitle("maLineRunPlanDetailDTO.wrkDate", "maLineRunPlanDetailDTO.lineDesc");
     goUpdate();
 }

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

    <html:form action="/maLineRunPlanDetail" >
    <html:hidden property="strutsAction"/>
    <html:hidden property="maLineRunPlanCommonDTO.lnWrkTimeId" />
    <html:hidden property="maLineRunPlanDetailDTO.lnWrkTimeId" />
    <html:hidden property="maLineRunPlanDetailDTO.plantId" />
    <html:hidden property="maLineRunPlanDetailDTO.lineId" />
    <html:hidden property="maLineRunPlanDetailDTO.lnStr" />
    
    <div class="article_box" id="detailBox">
        <div class="form_box">
        
            <div class="field">
				<!-- 일자 -->
				<label class="check"><bean:message key="LABEL.workDate"/></label>
				<div class="input_box">
					<html:text property="maLineRunPlanDetailDTO.wrkDate" tabindex="10" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<div class="field">
				<label class="check"><bean:message key="LABEL.plant"/></label>
				<div class="input_box">
					<html:text property="maLineRunPlanDetailDTO.plantDesc" tabindex="20"/>
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<div class="field">
				<label class="check"><bean:message key="LABEL.line"/></label>
				<div class="input_box">
					<html:text property="maLineRunPlanDetailDTO.lineDesc" tabindex="30"/>
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 1교대 가동시간 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.dayRunTime"/></label>
				<div class="input_box">
					<html:text property="maLineRunPlanDetailDTO.dayRunTime" tabindex="40" styleClass="num"/>
				</div>
			</div>
			<!-- 2교대 가동시간 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.nightRunTime"/></label>
				<div class="input_box">
					<html:text property="maLineRunPlanDetailDTO.nightRunTime" tabindex="50" styleClass="num"/>
				</div>
			</div>
			<!-- 3교대 가동시간 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.extraRunTime"/></label>
				<div class="input_box">
					<html:text property="maLineRunPlanDetailDTO.evenRunTime" tabindex="60" styleClass="num"/>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maLineRunPlanDetailDTO.remark" styleClass="ta50" tabindex="70" />
				</div>
			</div>
			
        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->
</html:form>
            
</body>
</html:html>