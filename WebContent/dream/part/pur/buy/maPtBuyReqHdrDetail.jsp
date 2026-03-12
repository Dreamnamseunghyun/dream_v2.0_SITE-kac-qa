<%--===========================================================================
구매신청 - 상세
author  kim21017
version $Id: maPtBuyReqHdrDetail.jsp,v 1.0 2015/12/04 04:13:54 kim21017 Exp $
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
<%@ page import="dream.part.pur.buy.action.MaPtBuyReqHdrDetailAction"%>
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

var mainMngAc;
var deptAc;
var vendorDescAc;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else 
	{
		goTabPage("maPtBuyReqList");
	}
	
	setTitle("maPtBuyReqHdrDetailDTO.ptPrListNo","maPtBuyReqHdrDetailDTO.ptPrListDesc");
	if(maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.ptPrListStatusId'].value == "W"){
		setDisableAll();
	}else{
		setEnableAll();
	}
	setForUpdate();
	
	mainMngAc = new autoC({"maPtBuyReqHdrDetailDTO.userDesc":"emp_name"});
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"is_join":"Y"
  	   });
    mainMngAc.setTable("TAUSER");
    mainMngAc.setKeyName("maPtBuyReqHdrDetailDTO.userId");
    mainMngAc.setAcResultMap({
        "maPtBuyReqHdrDetailDTO.userId":"user_id"
    });
    mainMngAc.init();
    
    deptAc = new autoC({"maPtBuyReqHdrDetailDTO.deptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setKeyName("maPtBuyReqHdrDetailDTO.deptId");
    deptAc.setAcResultMap({
        "maPtBuyReqHdrDetailDTO.deptId":"dept_id"
    });
    deptAc.init();
    
    vendorDescAc = new autoC({"maPtBuyReqHdrDetailDTO.vendorDesc":"description"});
    vendorDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"is_use":"Y"
  	   });
    vendorDescAc.setTable("TAVENDOR");
    vendorDescAc.setKeyName("maPtBuyReqHdrDetailDTO.vendorId");
    vendorDescAc.setAcResultMap({
        "maPtBuyReqHdrDetailDTO.vendorId":"vendor_id"
    });
    vendorDescAc.init();
}

/**
 * setDisableAll() Call Back 
 */
function afterDisable()
{
	$('.b_ptreqpdf').show();
	$('.b_mtlprprint').show();
}

function goInput()
{
	sequenceNextVal('SQAPTPRLIST_ID');
	//작성상태 - C 작성중
	maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.ptPrListStatusId'].value = "C";
	//valSysDir('maPtBuyReqHdrDetailDTO.ptPrListStatusId', 'maPtBuyReqHdrDetailDTO.ptPrListStatusDesc', 'PTPRLIST_STATUS', true);

	var sysCode = acSysCode("maPtBuyReqHdrDetailDTO.ptPrListStatusId","maPtBuyReqHdrDetailDTO.ptPrListStatusDesc","PTPRLIST_STATUS");
	sysCode.exec();
	   
	
	maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.reqDate'].value = getToday();

	maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.deptId'].value    = loginUser.deptId;
	maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.deptDesc'].value  = loginUser.deptDesc;
	maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.userId'].value     =loginUser.userId;
	maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.userDesc'].value   =loginUser.userName;
}

function setSequenceVal(sequenceVal)
{
	maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.ptPrListId'].value = sequenceVal;
	maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrCommonDTO.ptPrListId'].value = sequenceVal;
	maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.ptPrListNo'].value = sequenceVal;
	
	goTabPage("maPtBuyReqList");
}

function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.maPtBuyReqHdrDetailForm;
	
	if(pageId == "maDocLibList" || pageId == "maPtBuyReqHdrDocLibList")
	{	
		maPtBuyReqHdrDetailForm.elements['maDocLibCommonDTO.objectId'].value = maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrCommonDTO.ptPrListId'].value;
		maPtBuyReqHdrDetailForm.elements['maDocLibCommonDTO.objectType'].value = "PR";  // docDesc
		maPtBuyReqHdrDetailForm.elements['maDocLibCommonDTO.description'].value = maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.ptPrListDesc'].value;
		goCommonTabPage(form, '<%=MaPtBuyReqHdrDetailAction.BASE_QUICK_SEARCH%>' , pageId);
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
	if(ckCreate(currentPageId)) maPtBuyReqHdrDetailForm.strutsAction.value = "<%=MaPtBuyReqHdrDetailAction.BUY_DETAIL_INPUT%>";
	else maPtBuyReqHdrDetailForm.strutsAction.value = '<%=MaPtBuyReqHdrDetailAction.BUY_DETAIL_UPDATE%>';
	
	var actionUrl = contextPath + "/maPtBuyReqHdrDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maPtBuyReqHdrDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
 	//=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrCommonDTO.ptPrListId'].value = maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.ptPrListId'].value;
     if (parent.findGridRow)	parent.findGridRow(maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrCommonDTO.ptPrListId'].value);

 	setTitle("maPtBuyReqHdrDetailDTO.ptPrListNo","maPtBuyReqHdrDetailDTO.ptPrListDesc");
     
     getTopPage().afterSaveAll(currentPageId);
 }
 
 //신청완료
 function goConfirm(){
	 if(checkIsUpdate(document)){
		 alertMessage1("<bean:message key='MESSAGE.MSG0033'/>");
	 }else{
		 if(checkRequireValue('maPtBuyReqHdrDetailDTO.ptPrListDesc','<bean:message key="LABEL.title"/>')) return;
		//================================
		// 필수 항목 체크한다.
		//================================
		if(checkValidation()) return;
		 valQty();
	 }
 }
 /**
 * 확정 전 품목의 수량중 0인 것이 있는 지 확인.
 */
 function valQty(){
	var actionUrl = contextPath + "/maPtBuyReqHdrDetail.do";
	var param =  "&strutsAction=" + '<%= MaPtBuyReqHdrDetailAction.BUY_DETAIL_CHECK %>'
			  +  "&" + FormQueryString(maPtBuyReqHdrDetailForm); 
	XMLHttpPostVal(actionUrl, param, 'setValQty');
 }
 /**
  * valKeyId()실행 후 호출
  */
  var isValid = 0;
 function setValQty(ajaxXmlDoc)
 {
	 isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
		if(isValid != '0')
		{
			alertMessage1('<bean:message key="MESSAGE.MSG0055"/>');
			return;
		}else{
			getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0042'/>", function(result){
				 if(result){
					maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.reqDate'].value = getToday();
					maPtBuyReqHdrDetailForm.strutsAction.value = '<%=MaPtBuyReqHdrDetailAction.BUY_DETAIL_CONFIRM%>';
					 var actionUrl = contextPath + "/maPtBuyReqHdrDetail.do";
						XMLHttpPost(actionUrl, FormQueryString(maPtBuyReqHdrDetailForm), 'afterConfirm');
				 }
				});
		}
 }
 
 function afterConfirm(){
	 alertMessage1("<bean:message key='MESSAGE.MSG0030'/>");
	//작성상태 - W 신청완료
	maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.ptPrListStatusDesc'].value = "W";
	valSysDir('maPtBuyReqHdrDetailDTO.ptPrListStatusId', 'maPtBuyReqHdrDetailDTO.ptPrListStatusDesc', 'PTPRLIST_STATUS', true);
	if (parent.findGridRow)	parent.findGridRow(maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.ptPrListId'].value);
	 setDisableAll();
 }
 /**
  * Print 버튼 클릭
  */
 function goPrint()
 {
 	
 	var url   = contextPath + "/maPtBuyReqHdrDetail.do";
 	var param = "maPtBuyReqHdrDetailDTO.ptPrListId="+ maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.ptPrListId'].value;
 	
 	openPrintView(url, param);
 }
 function goPtreqpdf()
 {
	 if("<%=user.getCompNo()%>" == "140"&&loginUser.plant=='SLP'){
		reportCall('slpPrReport','slpPrReport', "<%=user.getCompNo()%>", "<%=user.getUserId()%>",maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.ptPrListId'].value,lang); 
	}else{
		 goPrint();
	 }
	 
 }
 
 function goMtlprprint()
 {
		startReportCall();
 }
 
 function startReportCall()
 {
 	 reportCall('mtlPrReport','mtlPrReport', "<%=user.getCompNo()%>", "<%=user.getUserId()%>",maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.ptPrListId'].value); 
 }
 
 function goBzprprint()
 {
		startBzReportCall();
 }
 
 function startBzReportCall()
 {
 	 reportCall('bzPrReport','bzPrReport', "<%=user.getCompNo()%>", "<%=user.getUserId()%>",maPtBuyReqHdrDetailForm.elements['maPtBuyReqHdrDetailDTO.ptPrListId'].value); 
 }
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maPtBuyReqHdrDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maPtBuyReqHdrCommonDTO.ptPrListId" />
	<html:hidden property="maPtBuyReqHdrDetailDTO.ptPrListId" />
	<html:hidden property="maPtBuyReqHdrDetailDTO.deptId" />
	<html:hidden property="maPtBuyReqHdrDetailDTO.userId" />
	<html:hidden property="maPtBuyReqHdrDetailDTO.vendorId" />
	<html:hidden property="maPtBuyReqHdrDetailDTO.ptPrListStatusId" />
	
	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.description" />
 	
	<div class="article_box">
		<div class="form_box">
				<div class="field">
					<label><bean:message key="LABEL.reqNo"/></label>
					<div class="input_read">
						<html:text property="maPtBuyReqHdrDetailDTO.ptPrListNo" tabindex="10" readonly="true"/>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.stWrkStatus"/></label>
					<div class="input_read">
						<html:text property="maPtBuyReqHdrDetailDTO.ptPrListStatusDesc" tabindex="20"  readonly="true"/>
					</div>
				</div>
				<div class="field_long">
					<label><bean:message key="LABEL.title"/></label>
					<div class="input_box">
						<html:text property="maPtBuyReqHdrDetailDTO.ptPrListDesc" tabindex="30" />
					</div>
				</div>
				<!-- 거래처 -->
				<div class="field">
					<label><bean:message key="LABEL.vendor"/></label>
					<div class="input_box">
						<html:text property="maPtBuyReqHdrDetailDTO.vendorDesc"  tabindex="40" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 신청일자 -->
				<div class="field">
					<label><bean:message key="LABEL.requestDate"/></label>
					<div class="input_read">
						<html:text property="maPtBuyReqHdrDetailDTO.reqDate" readonly="true" />
					</div>
				</div>
				<!-- 신청부서 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.reqDept"/></label>
					<div class="input_box">
						<html:text property="maPtBuyReqHdrDetailDTO.deptDesc" tabindex="50"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 신청자-->
				<div class="field">
					<label class="check"><bean:message key="LABEL.reqBy"/></label>
					<div class="input_box">
						<html:text property="maPtBuyReqHdrDetailDTO.userDesc" tabindex="60"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>				
				<!-- 비고 -->
				<div class="field_long">
					<label><bean:message key="LABEL.remark"/></label>
					<div class="input_box">
						<html:textarea property="maPtBuyReqHdrDetailDTO.remark" styleClass="ta30" tabindex="70" />
					</div>
				</div>
			</div> <!-- End of Form_box -->
		</div> <!-- End of Article_box -->
	</html:form>
</body>
</html:html>