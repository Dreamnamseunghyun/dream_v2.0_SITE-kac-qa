<%--===========================================================================
월별재고목표 - 상세
author kim21017
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.mapt.mastckgoal.action.MaMonthStockGoalDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%> 
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html> 
<head>
<!-- 월별재고목표 -->
<title><bean:message key='MENU.MONTHSTOCKGOAL' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">// 저장 시 수행되는 action
<!--//

/** 자동완성 변수 */
var plantTypeAc;

function loadPage() 
{
    if(ckCreate(currentPageId)) goInput();
    else 
    {
    	goUpdate();
    }
    setTitle("maMonthStockGoalDetailDTO.yyyymm", "maMonthStockGoalDetailDTO.wcodeDesc");
    setForUpdate();

	plantTypeAc = new autoC({"maMonthStockGoalDetailDTO.plantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setKeyName("maMonthStockGoalDetailDTO.plantId");
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setAcResultMap({
        "maMonthStockGoalDetailDTO.plantId":"plant"
    });
	plantTypeAc.init();
}

/**
 * 입력
 */
function goInput()
{
	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maMonthStockGoalDetailForm.elements['maMonthStockGoalDetailDTO.plantId'].value = loginUser.plant;
		maMonthStockGoalDetailForm.elements['maMonthStockGoalDetailDTO.plantDesc'].value = loginUser.plantDesc;
	}
}

/**
 * 수정
 */
function goUpdate()
{

	maMonthStockGoalDetailForm.elements['maMonthStockGoalDetailDTO.wcodeDesc'].readOnly = true;
    maMonthStockGoalDetailForm.elements['maMonthStockGoalDetailDTO.yyyymm'].readOnly = true;
    
    document.getElementById("wnameDiv").className = "input_read"; 
    document.getElementById("yyyymmDiv").className = "input_read"; 
    document.getElementById("wnameSchBtn").style.display = "none";
    document.getElementById("yyyymmSchBtn").style.display = "none";
}

function setSequenceVal(sequenceVal)
{
}


/**
 * 창고,월 중복체크
 */
function valMonthStockGoal()
{
    isValid = 0;
    var actionUrl = contextPath + "/maMonthStockGoalDetail.do";
    var param =  "&strutsAction=" + '<%= MaMonthStockGoalDetailAction.MONTH_STOCK_GOAL_DETAIL_CHECK %>'
                  +  "&" + FormQueryString(maMonthStockGoalDetailForm);
    XMLHttpPostVal(actionUrl, param, 'setValidMonthStockGoal');
}

/**
 * valMonthStockGoalNo()실행 후 호출
 */
var isValid = 0;
function setValidMonthStockGoal(ajaxXmlDoc)
{
    isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
    
    if(isValid != '0')
    {
        maMonthStockGoalDetailForm.elements['maMonthStockGoalDetailDTO.yyyymm'].value = '';
        maMonthStockGoalDetailForm.elements['maMonthStockGoalDetailDTO.yyyymm'].focus();
        closeModal();
        // 중복되었습니다.
        alertMessage1("<bean:message key='MESSAGE.MSG0009' />");
    }else{
    	maMonthStockGoalDetailForm.strutsAction.value = "<%=MaMonthStockGoalDetailAction.MONTH_STOCK_GOAL_DETAIL_INPUT%>";
    	var actionUrl = contextPath + "/maMonthStockGoalDetail.do";
        XMLHttpPost(actionUrl, FormQueryString(maMonthStockGoalDetailForm), 'afterSave');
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
    	valMonthStockGoal();
    }else{
    	maMonthStockGoalDetailForm.strutsAction.value = '<%=MaMonthStockGoalDetailAction.MONTH_STOCK_GOAL_DETAIL_UPDATE%>';
    	var actionUrl = contextPath + "/maMonthStockGoalDetail.do";
        XMLHttpPost(actionUrl, FormQueryString(maMonthStockGoalDetailForm), 'afterSave');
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
     maMonthStockGoalDetailForm.elements['maMonthStockGoalCommonDTO.wcodeId'].value = maMonthStockGoalDetailForm.elements['maMonthStockGoalDetailDTO.wcodeId'].value;
     maMonthStockGoalDetailForm.elements['maMonthStockGoalCommonDTO.yyyymm'].value = maMonthStockGoalDetailForm.elements['maMonthStockGoalDetailDTO.yyyymm'].value;

     if (parent.findGridRow) parent.findGridRow(maMonthStockGoalDetailForm.elements['maMonthStockGoalCommonDTO.wcodeId'].value,maMonthStockGoalDetailForm.elements['maMonthStockGoalCommonDTO.yyyymm'].value);
     getTopPage().afterSaveAll(currentPageId);

     setTitle("maMonthStockGoalDetailDTO.yyyymm", "maMonthStockGoalDetailDTO.wcodeDesc");
     goUpdate();
 }

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

    <html:form action="/maMonthStockGoalDetail" >
    <html:hidden property="strutsAction"/>
    <html:hidden property="maMonthStockGoalCommonDTO.wcodeId" />
    <html:hidden property="maMonthStockGoalCommonDTO.yyyymm" />
    <html:hidden property="maMonthStockGoalDetailDTO.wcodeId" />
    <html:hidden property="maMonthStockGoalDetailDTO.plantId" />
    
    <div class="article_box" id="detailBox">
        <div class="form_box">
        	 <div class="field">
        	 	<label class="check"><bean:message key="LABEL.wname"/></label>
        	 	<div class="input_box" id="wnameDiv">
        	 		<html:text property="maMonthStockGoalDetailDTO.wcodeDesc" tabindex="10"
                        onblur="valWhouseDesc('maMonthStockGoalDetailDTO.wcodeId', 'maMonthStockGoalDetailDTO.wcodeDesc', true);"/>
                    <p id="wnameSchBtn" class="open_spop">
                        <a href="javascript:lovWh('maMonthStockGoalDetailDTO.wcodeId', 'maMonthStockGoalDetailDTO.wcodeDesc');">
                            <span>조회</span>
                        </a>    
                    </p>
        	 	</div>
        	 </div>
        	<div class="field">
				<!-- 일자 -->
				<label class="check"><bean:message key="LABEL.yyyymm"/></label>
				<div class="input_read" id="yyyymmDiv">
					<html:text property="maMonthStockGoalDetailDTO.yyyymm" tabindex="20" readonly="true"/>
					<p id="yyyymmSchBtn" class="open_mon_calendar"><span>날짜</span></p>
				</div>
			</div>
		    <div class="field">
				<label class="check"><bean:message key="LABEL.plant"/></label>
				<div class="input_box">
					<html:text property="maMonthStockGoalDetailDTO.plantDesc" tabindex="30" />
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
        	 <div class="field">
        	 	<label class="check"><bean:message key="LABEL.goalAmt"/></label>
        	 	<div class="input_box">
        	 		<html:text property="maMonthStockGoalDetailDTO.planAmt" tabindex="40" styleClass="num"/>
        	 	</div>
        	 </div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maMonthStockGoalDetailDTO.remark" styleClass="ta100" tabindex="50" />
				</div>
			</div>
        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->
</html:form>
            
</body>
</html:html>