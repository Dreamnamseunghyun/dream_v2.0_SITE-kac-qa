<%--===========================================================================
 - 상세
author  kim21017
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@ page import="dream.req.work.action.ReqWorkDetailAction"%>
<%@ page import="common.bean.User"%>
<html:html>
<head>
<title><bean:message key='LABEL.woReqNo' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<script language="javascript">

var eqLocDescAc;
var equipDescAc;
function loadPage()
{
	if(ckCreate(currentPageId)) goInput();
	else
	{
		goUpdate();
	}
	setTitle("reqWorkDetailDTO.woReqNo", "reqWorkDetailDTO.reqDesc");
	setForUpdate();

	/*설비위치  */
	eqLocDescAc = new autoC({"reqWorkDetailDTO.reqEqLocDesc":"full_desc"});
    eqLocDescAc.setKeyName("reqWorkDetailDTO.reqEqLocId");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "reqWorkDetailDTO.reqEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();

    /**설비  */
    equipDescAc = new autoC({"reqWorkDetailDTO.reqEquipDesc":"description"});
    equipDescAc.setKeyName("reqWorkDetailDTO.reqEquipId");
    equipDescAc.setAcConditionMap({
 	   "a.comp_no":loginUser.compNo,
 	   "CUSTOM":"EQ_STATUS IN('R','S')"
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
        "reqWorkDetailDTO.reqEquipId":"equip_id"
    });
    equipDescAc.init();
    
    /**처리부서  */
    recDeptAc = new autoC({"reqWorkDetailDTO.recDeptDesc":"description"});
    recDeptAc.setAcConditionMap({
        "comp_no":loginUser.compNo,
        'IS_LOWEST_LVL':"Y"
       });
    recDeptAc.setTable("TADEPT");
    recDeptAc.setKeyName("reqWorkDetailDTO.recDeptId");
    recDeptAc.setAcResultMap({
        "reqWorkDetailDTO.recDeptId":"dept_id"
    });
    recDeptAc.init();
    
    
    /** 처리작업 그룹  */
    recWkCtrDescAc = new autoC({"reqWorkDetailDTO.recWkCtrDesc":"description"});
    recWkCtrDescAc.setKeyName("reqWorkDetailDTO.recWkCtrId");
    recWkCtrDescAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    recWkCtrDescAc.setTable("TAWKCTR");
    recWkCtrDescAc.setAcResultMap({
        "reqWorkDetailDTO.recWkCtrId":"wkctr_id"
    });
    recWkCtrDescAc.init();
    
    /**처리담당자  */
    recEmpAc = new autoC({"reqWorkDetailDTO.recEmpName":"emp_name"});
    recEmpAc.setAcConditionMap({
        "comp_no":loginUser.compNo,
        "is_join":"Y"
       });
    recEmpAc.setTable("TAEMP");
    recEmpAc.setKeyName("reqWorkDetailDTO.recEmpId");
    recEmpAc.setAcResultMap({
        "reqWorkDetailDTO.recEmpId":"emp_id"
    });
    recEmpAc.init();
    
	//우선순위
    acSysDesc("reqWorkDetailDTO.reqPriorityDesc","reqWorkDetailDTO.reqPriorityId","REQ_PRIORTY",true);
}

function goTabPage(pageId)
{
	var form = document.reqWorkDetailForm;

	if(pageId == "maDocLibList" || pageId == "maWoDocLibList"|| pageId == "reqWorkDocLibList")
	{
		reqWorkDetailForm.elements['maDocLibCommonDTO.objectId'].value = reqWorkDetailForm.elements['reqWorkCommonDTO.woReqId'].value;
		reqWorkDetailForm.elements['maDocLibCommonDTO.objectType'].value = "WOREQ";
		reqWorkDetailForm.elements['maDocLibCommonDTO.securGrade'].value = "3";  //보안등급-일반
		reqWorkDetailForm.elements['maDocLibCommonDTO.docCateg'].value = "DOC";  //문서타입-일반
		reqWorkDetailForm.elements['maDocLibCommonDTO.description'].value =
			reqWorkDetailForm.elements['reqWorkDetailDTO.reqDesc'].value;  //제목
		goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
	}
	else
	goCommonTabPage(form, '' , pageId);
}

function goInput()
{
	setEnableAll();
	sequenceNextVal('SQAWOREQ_ID');
	sequenceNextVal('SQARADIOINTRREQ_ID');
	
	reqWorkDetailForm.elements['reqWorkDetailDTO.objectType'].value   = 'RADIOREQ';
	
	var ifm = getParentIframe("radioIntrReqList");
    var radiointrmngId=ifm.radioIntrReqListForm.elements['radioIntrCommonDTO.radiointrmngId'].value;
	
    reqWorkDetailForm.elements['reqWorkDetailDTO.radiointrmngId'].value=radiointrmngId;
	
	reqWorkDetailForm.elements['reqWorkDetailDTO.woReqStatusId'].value   = 'WRT';
	reqWorkDetailForm.elements['reqWorkDetailDTO.woReqStatusDesc'].value = 'WRT';
	valSysDir('reqWorkDetailDTO.woReqStatusId', 'reqWorkDetailDTO.woReqStatusDesc', 'WOREQ_STATUS', true);

	reqWorkDetailForm.elements['reqWorkDetailDTO.reqDate'].value   = getToday();
	reqWorkDetailForm.elements['reqWorkDetailDTO.reqEmpId'].value   = loginUser.empId;
	reqWorkDetailForm.elements['reqWorkDetailDTO.reqDeptId'].value   = loginUser.deptId;
	reqWorkDetailForm.elements['reqWorkDetailDTO.reqEmpDesc'].value   = loginUser.empName+"/"+loginUser.deptDesc;
}

var count=0;
function setSequenceVal(sequenceVal)
{
	if(count==0||count=='0')
	{
		reqWorkDetailForm.elements['reqWorkCommonDTO.woReqId'].value = sequenceVal;
		reqWorkDetailForm.elements['reqWorkDetailDTO.woReqId'].value = sequenceVal;
		reqWorkDetailForm.elements['reqWorkDetailDTO.woReqNo'].value = sequenceVal;
		count++;
	}
	else
	{
		reqWorkDetailForm.elements['reqWorkDetailDTO.radiointrreqId'].value = sequenceVal;
	}
}

function goUpdate()
{
	if("WRT"==reqWorkDetailForm.elements['reqWorkDetailDTO.woReqStatusId'].value){
		setEnableAll();
	}
	else {
		setDisableAll();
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
	if(ckCreate(currentPageId)) reqWorkDetailForm.strutsAction.value = '<%=ReqWorkDetailAction.DETAIL_INSERT%>';
	else reqWorkDetailForm.strutsAction.value = '<%=ReqWorkDetailAction.DETAIL_UPDATE%>';

	var actionUrl = contextPath + "/reqWorkDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(reqWorkDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
function afterSave(ajaxXmlDoc)
{
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	//reqWorkDetailForm.elements['reqWorkDetailDTO.wodaylistId'].value = reqWorkDetailForm.elements['reqWorkCommonDTO.wodaylistId'].value;
	if (parent.findGridRow)	parent.findGridRow(reqWorkDetailForm.elements['reqWorkDetailDTO.radiointrreqId'].value);

	getTopPage().afterSaveAll(currentPageId);
}

 function changStatus(_resStatus){
		reqWorkDetailForm.elements['reqWorkDetailDTO.woReqStatusId'].value   = _resStatus;
		reqWorkDetailForm.elements['reqWorkDetailDTO.woReqStatusDesc'].value = _resStatus;
		valSysDir('reqWorkDetailDTO.woReqStatusId', 'reqWorkDetailDTO.woReqStatusDesc', 'WOREQ_STATUS', true);

		if (parent.findGridRow)	parent.findGridRow(reqWorkDetailForm.elements['reqWorkDetailDTO.woReqId'].value);
 }
 
 /**
  * 요청
  */
function goRequest()
{
	if(checkIsUpdate(document)){
        alertMessage1("<bean:message key='MESSAGE.MSG0036'/>");
    }
	else {
		reqWorkDetailForm.strutsAction.value = '<%=ReqWorkDetailAction.REQ_STATUS_UPDATE%>';

		var actionUrl = contextPath + "/reqWorkDetail.do";
		XMLHttpPost(actionUrl, FormQueryString(reqWorkDetailForm), 'afterRequest');
	}
}
 
/**
 * 요청후 호출
 */
function afterRequest(ajaxXmlDoc)
{
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	if (parent.findGridRow)	parent.findGridRow(reqWorkDetailForm.elements['reqWorkDetailDTO.radiointrreqId'].value);

	setDisableAll();
	reqWorkDetailForm.elements['reqWorkDetailDTO.woReqStatusId'].value = "REQ";
	valSysDirCode('reqWorkDetailDTO.woReqStatusId', 'reqWorkDetailDTO.woReqStatusDesc', 'WOREQ_STATUS', true);
	getTopPage().afterSaveAll(currentPageId);
}
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/reqWorkDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="reqWorkCommonDTO.woReqId" />
	<html:hidden property="reqWorkDetailDTO.woReqId" />
	<html:hidden property="reqWorkDetailDTO.woReqStatusId" />
	<html:hidden property="reqWorkDetailDTO.reqDeptId" />
	<html:hidden property="reqWorkDetailDTO.reqEmpId" />
	<html:hidden property="reqWorkDetailDTO.reqEqLocId" />
	<html:hidden property="reqWorkDetailDTO.reqEquipId" />
	<html:hidden property="reqWorkDetailDTO.recDeptId" />
	<html:hidden property="reqWorkDetailDTO.recWkCtrId" />
	<html:hidden property="reqWorkDetailDTO.recEmpId" />
	<html:hidden property="reqWorkDetailDTO.reqPriorityId" />
	<html:hidden property="reqWorkDetailDTO.objectType" />
	<html:hidden property="reqWorkDetailDTO.radiointrmngId" />
	<html:hidden property="reqWorkDetailDTO.radiointrreqId" />
	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.securGrade" />
 	<html:hidden property="maDocLibCommonDTO.docCateg" />
 	<html:hidden property="maDocLibCommonDTO.description" />
	<div class="article_box">
		<div class="form_box">
			<!-- 요청No -->
			<div class="field">
				<label><bean:message key="LABEL.woReqNo"/></label>
				<div class="input_read">
					<html:text property="reqWorkDetailDTO.woReqNo" readonly="true"/>
				</div>
			</div>
			<!-- 진행상태 -->
			<div class="field">
				<label><bean:message key="LABEL.proStatus"/></label>
				<div class="input_read">
					<html:text property="reqWorkDetailDTO.woReqStatusDesc" readonly="true"/>
				</div>
			</div>
			<!-- 요청일자 -->
			<div class="field">
				<label><bean:message key="LABEL.appReqDate"/></label>
				<div class="input_read">
					<html:text property="reqWorkDetailDTO.reqDate" readonly="true"/>
				</div>
			</div>
			<!-- 요청자 -->
			<div class="field">
				<label><bean:message key="LABEL.appReqBy"/></label>
				<div class="input_read">
					<html:text property="reqWorkDetailDTO.reqEmpDesc" readonly="true"/>
				</div>
			</div>
			<!-- 요청자 전화번호-->
			<div class="field">
				<label><bean:message key="LABEL.woReqPhone"/></label>
				<div class="input_box">
					<html:text property="reqWorkDetailDTO.reqPhone" tabindex="10"/>
				</div>
			</div>
			<!-- 요청자 이메일-->
			<div class="field">
				<label><bean:message key="LABEL.woReqEmail"/></label>
				<div class="input_box">
					<html:text property="reqWorkDetailDTO.reqEmail" tabindex="20"/>
				</div>
			</div>
			<!-- 위치 -->
			<div class="field">
				<label><bean:message key="LABEL.location"/></label>
				<div class="input_box">
					<html:text property="reqWorkDetailDTO.reqEqLocDesc" tabindex="30"/>
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 설비 -->
			<div class="field">
				<label><bean:message key="LABEL.equipment"/></label>
				<div class="input_box">
					<html:text property="reqWorkDetailDTO.reqEquipDesc" tabindex="40"/>
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 작업명 -->
			<div class="field_long">
				<label class="check"><bean:message key="LABEL.title"/></label>
				<div class="input_box">
					<html:text property="reqWorkDetailDTO.reqDesc" tabindex="50" />
				</div>
			</div>
			
			<!-- 처리부서 -->
			<div class="field">
                <label><bean:message key="LABEL.recReqDept"/></label>
                <div class="input_box">
                    <html:text property="reqWorkDetailDTO.recDeptDesc" tabindex="60" />
                    <p class="open_spop">
                        <a><span>조회</span></a>
                    </p>
                </div>
            </div>
            
            <!-- 작업그룹 -->
            <div class="field">
                <label><bean:message key="LABEL.recReqWkCtr"/></label>
                <div class="input_box">
                    <html:text property="reqWorkDetailDTO.recWkCtrDesc" tabindex="70"/>
                    <p class="open_spop">
                        <a><span>조회</span></a>
                    </p>
                </div>
            </div>
            
			<!-- 처리담당자 -->
            <div class="field">
                <label><bean:message key="LABEL.recReqEmp"/></label>
                <div class="input_box">
                    <html:text property="reqWorkDetailDTO.recEmpName" tabindex="80"/>
                    <p class="open_spop">
                        <a><span>조회</span></a>
                    </p>
                </div>
            </div>
			<!-- 처리요청일 -->
			<div class="field">
				<label><bean:message key="LABEL.reqComDate"/></label>
				<div class="input_box">
					<html:text property="reqWorkDetailDTO.reqComDate" tabindex="90" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
            <!-- 우선순위 -->
            <div class="field">
                <label><bean:message key="LABEL.reqPriority"/></label>
                <div class="input_box">
                    <html:text property="reqWorkDetailDTO.reqPriorityDesc" tabindex="100"/>
                    <p class="open_spop">
                        <a><span>조회</span></a>
                    </p>
                </div>
            </div>
			<!-- 요청내용 -->
			<div class="field_long">
				<label><bean:message key="LABEL.request"/></label>
				<div class="input_box">
					<html:textarea property="reqWorkDetailDTO.reqRequest" styleClass="ta150" tabindex="110" />
				</div>
			</div>
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>