<%--===========================================================================
질의 - 상세
author  kim21017
version $Id: invtDetail.jsp,v 1.0 2015/12/04 04:13:54 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="dream.invt.list.action.InvtDetailAction" %>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<html:html>
<head>
<title><bean:message key="LABEL.qnaAns"/>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">

var equipDescAc,eqLocDescAc,eqCtgAc, deptAc, empAc, invtPrc,contType,coworkType;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else 
	{
		goUpdate();
	}
	
	setTitle("invtDetailDTO.invtlistNo");
	
	setForUpdate();
	
	setFunction();

	//사업구분에 따라 항목 컨트롤
	dyTypeCheck();
	
	//생성자 채크
	chkCreBy();
}

/**
 * 생성자 확인 
 */
function chkCreBy()
{
	var creBy = invtDetailForm.elements['invtDetailDTO.creBy'].value;
	
	if(creBy == loginUser.empId)
		setEnableAll();
	else
		setDisableAll();
	
	
}

function setFunction()
{
	acSysDesc("invtDetailDTO.invtCategDesc","invtDetailDTO.invtCateg","INVT_CATEG", true);
	acSysDesc("invtDetailDTO.invtTypeDesc","invtDetailDTO.invtTypeId","INVT_TYPE", true);//isAirportdev
	acSysDesc("invtDetailDTO.businessTypeDesc","invtDetailDTO.businessType","BUSINESS_TYPE", true);
	acSysDesc("invtDetailDTO.isAirportdev","invtDetailDTO.isAirportdev","IS_USE", true);
	
	equipDescAc = new autoC({"invtDetailDTO.equipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo,
 	   "EQ_STATUS":"R+S"
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
        "invtDetailDTO.equipId":"equip_id"
    });
    equipDescAc.setKeyName("invtDetailDTO.equipId");
    equipDescAc.init();
    
    eqLocDescAc = new autoC({"invtDetailDTO.eqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setKeyName("invtDetailDTO.eqlocId");
    eqLocDescAc.setAcConditionMap({
  	   "comp_no":loginUser.compNo
  	   });
    eqLocDescAc.setAcResultMap({
        "invtDetailDTO.eqlocId":"eqloc_id"
    });
    eqLocDescAc.init();
   //-------------------------------------------------------------------//
	eqCtgAc = new autoC({"invtDetailDTO.eqctgDesc":"full_desc"});
	eqCtgAc.setTable("TAEQCTG");
	eqCtgAc.setAcConditionMap({
	 	   "comp_no":loginUser.compNo
	 	   });
	eqCtgAc.setAcResultMap({
        "invtDetailDTO.eqctgId":"eqctg_id"
    });
    eqCtgAc.setKeyName("invtDetailDTO.eqctgId");
	eqCtgAc.init();
	//-------------------------------------------------------------------//
	deptAc = new autoC({"invtDetailDTO.deptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "invtDetailDTO.deptId":"dept_id"
    });
    deptAc.setKeyName("invtDetailDTO.deptId");
    deptAc.init();
	//-------------------------------------------------------------------//
    empAc = new autoC({"invtDetailDTO.empDesc":"emp_name"});
    empAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"is_join":"Y"
  	   });
    empAc.setTable("TAEMP");
    empAc.setKeyName("invtDetailDTO.empId");
    empAc.setAcResultMap({
        "invtDetailDTO.empId":"emp_id"
    });
    empAc.init();
    
    //-------------------------------------------------------------------//
    invtPrc = new autoC({"invtDetailDTO.invtDesc":"description"});
    invtPrc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    invtPrc.setTable("TAINVTPRCTP");
    invtPrc.setAcResultMap({
        "invtDetailDTO.invtprctpId":"invtprctp_id"
    });
    invtPrc.setKeyName("invtDetailDTO.invtprctpId");
    invtPrc.init();
    
    
    contType = new autoC({"invtDetailDTO.contTypeDesc":"description"});
    contType.setAcConditionMap({
    	"is_use":"Y",
    	"list_type":"CONT_TYPE"
  	   });
    contType.setAcDConditionMap({
    	"param1":"invtDetailDTO.invtCateg"
  	   });
    contType.setTable("TACDSYSD");
    contType.setAcResultMap({
        "invtDetailDTO.contType":"cdsysd_no"
    });
    contType.setKeyName("invtDetailDTO.contType");
    contType.init();
    
    //coworkType
    coworkType = new autoC({"invtDetailDTO.coworkTypeDesc":"description"});
    coworkType.setAcConditionMap({
    	"is_use":"Y",
    	"list_type":"COWORK_TYPE"
  	   });
    coworkType.setAcDConditionMap({
    	"param1":"invtDetailDTO.invtCateg"
  	   });
    coworkType.setTable("TACDSYSD");
    coworkType.setAcResultMap({
        "invtDetailDTO.coworkType":"cdsysd_no"
    });
    coworkType.setKeyName("invtDetailDTO.coworkType");
    coworkType.init();
    //contworkType
    acSysDesc("invtDetailDTO.agreementTypeDesc","invtDetailDTO.agreementType","AGREEMENT_TYPE", true);
    acSysDesc("invtDetailDTO.contworkTypeDesc","invtDetailDTO.contworkType","CONTWORK_TYPE", true);
    acSysDesc("invtDetailDTO.delMethodDesc","invtDetailDTO.delMethod","DEL_METHOD", true);
    acSysDesc("invtDetailDTO.uomTypeDesc","invtDetailDTO.uomType","UOM_TYPE", true);
}

function goUpdate()
{

}

function goInput()
{
	sequenceNextVal('sqainvtlist_id');
	
	invtDetailForm.elements['invtDetailDTO.creBy'].value = loginUser.empId;
	invtDetailForm.elements['invtDetailDTO.invtlistStatus'].value = "W";
	var sysCode = acSysCode("invtDetailDTO.invtlistStatus","invtDetailDTO.invtlistStatusDesc","INVTLIST_STATUS");
	sysCode.exec(); 
}

function setSequenceVal(sequenceVal)
{
	invtDetailForm.elements['invtDetailDTO.invtlistId'].value = sequenceVal;
	invtDetailForm.elements['invtCommonDTO.invtlistId'].value = sequenceVal;
	invtDetailForm.elements['invtDetailDTO.invtlistNo'].value = sequenceVal;
}

function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.invtDetailForm;

	if(pageId == "maDocLibList" || pageId == "invtDocLibList")
	{	
		invtDetailForm.elements['maDocLibCommonDTO.objectId'].value = invtDetailForm.elements['invtCommonDTO.invtlistId'].value;
		invtDetailForm.elements['maDocLibCommonDTO.objectType'].value = "INVTLIST";
		invtDetailForm.elements['maDocLibCommonDTO.description'].value = invtDetailForm.elements['invtDetailDTO.description'].value;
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
	
	if(ckCreate(currentPageId)) invtDetailForm.strutsAction.value = '<%=InvtDetailAction.INVT_DETAIL_INPUT%>';
	else invtDetailForm.strutsAction.value = '<%=InvtDetailAction.INVT_DETAIL_UPDATE%>';
	
	
	var actionUrl = contextPath + "/invtDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(invtDetailForm), 'afterSave');
	
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
 	//=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================

     var invtlistId = invtDetailForm.elements['invtCommonDTO.invtlistId'].value;
	
   	 if (parent.findGridRow) parent.findGridRow(invtlistId);

     getTopPage().afterSaveAll(currentPageId);
     
     getParentIframe("invtPhaseList", document).goSearch();
     //$(getPIframe("invtPhaseList", document)).eq(0).goSearch();
 }



function dyTypeCheck()
{
	//투자구분 (PRD:물품,SVC:용역,LCNT:공사(장기),NCNT:공사(신규))
 	var invtCateg = invtDetailForm.elements['invtDetailDTO.invtCateg'].value;
 	
 	$('.PRD').show();
 	$('.SVC').show();
 	$('.LCNT').show();
 	$('.NCNT').show();

 	$('.NCNTSVC').hide();
 	
 	if("PRD" != invtCateg)
	{
 		$('.PRD').hide();
	}
 	else if("SVC" != invtCateg)
	{
 		$('.SVC').hide();
	}
 	else if("LCNT" != invtCateg)
	{
 		$('.LCNT').hide();
	}
 	else if("NCNT" != invtCateg)
	{
 		$('.NCNT').hide();
	}
 	
 	if("SVC" == invtCateg || "NCNT" == invtCateg)
	{
 		$('.NCNTSVC').show();
	}

 	resizeTabFrame();
}
 
function afterAutoCmpt(code)
{
	if(code=="invtDetailDTO.invtCategDesc")
	{
		dyTypeCheck();
		
		//사업구분이 바뀌면 계약방법과 공종
		invtDetailForm.elements["invtDetailDTO.contTypeDesc"].value = "";
		invtDetailForm.elements["invtDetailDTO.contType"].value = "";
		invtDetailForm.elements["invtDetailDTO.coworkTypeDesc"].value = "";
		invtDetailForm.elements["invtDetailDTO.coworkType"].value = "";
	}
}
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/invtDetail" >
	<html:hidden property="strutsAction"/>
	
	<html:hidden property="invtCommonDTO.invtlistId"/>
	<html:hidden property="invtDetailDTO.invtlistId"/>
	<html:hidden property="invtDetailDTO.invtlistStatus"/>
	<html:hidden property="invtDetailDTO.equipId"/>
	<html:hidden property="invtDetailDTO.eqlocId"/>
	<html:hidden property="invtDetailDTO.eqctgId"/>
	<html:hidden property="invtDetailDTO.deptId"/>
	<html:hidden property="invtDetailDTO.empId"/>
	<html:hidden property="invtDetailDTO.invtCateg"/>
	<html:hidden property="invtDetailDTO.invtprctpId"/>
	<html:hidden property="invtDetailDTO.invtTypeId"/>
	<html:hidden property="invtDetailDTO.businessType"/>
	<html:hidden property="invtDetailDTO.delMethod"/>
	<html:hidden property="invtDetailDTO.contType"/>
	<html:hidden property="invtDetailDTO.contworkType"/>
	<html:hidden property="invtDetailDTO.coworkType"/>
	<html:hidden property="invtDetailDTO.uomType"/>
	<html:hidden property="invtDetailDTO.agreementType"/>
	<html:hidden property="invtDetailDTO.creBy"/>
	
	
 	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.description" />
	<div class="article_box">
		<div class="form_box">
				<!-- 투자계획# -->
				<div class="field">
					<label><bean:message key="LABEL.invtlistNo"/></label>
					<div class="input_read">
						<html:text property="invtDetailDTO.invtlistNo" tabindex="10" readonly="true"/>
					</div>
				</div>
				<!-- 상태 -->
				<div class="field">
					<label><bean:message key="LABEL.invtStatus"/></label>
					<div class="input_read">
						<html:text property="invtDetailDTO.invtlistStatusDesc" tabindex="20"  readonly="true"/>
					</div>
				</div>
				<!-- 투자명 -->
				<div class="field_long">
					<label><bean:message key="LABEL.eqInvtDesc"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.description" tabindex="30"/>
					</div>
				</div>
				<!-- 사업개요 -->
				<div class="field_long">
					<label><bean:message key="LABEL.businessOverview"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.businessOverview" tabindex="35" />
					</div>
				</div>
				<!-- 사업내용 -->
				<div class="field_long">
					<label><bean:message key="LABEL.businessInfo"/></label>
					<div class="input_box">
						<html:textarea property="invtDetailDTO.businessInfo" styleClass="ta50" tabindex="37" />
					</div>
				</div>
				<!-- 추진일정 기록항목 -->
				<div class="field_long">
					<label><bean:message key="TAB.invtSchedule"/></label>
					<div class="input_box">
						<html:textarea property="invtDetailDTO.businessContent" styleClass="ta50" tabindex="38" />
					</div>
				</div>
				
				<!-- 투자구분 -->
                <div class="field">
                    <label class="check"><bean:message key="LABEL.invtCategDesc"/></label>
                    <div class="input_box">
                        <html:text property="invtDetailDTO.invtCategDesc" tabindex="40"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
                <!-- 사업분야 -->
                <div class="field">
                    <label><bean:message key="LABEL.businessType"/></label>
                    <div class="input_box">
                        <html:text property="invtDetailDTO.businessTypeDesc" tabindex="50" />
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
				<!-- 표준사업절차명 -->
                <div class="field">
                    <label class="check"><bean:message key="LABEL.standardInvtDesc"/></label>
                    <div class="input_box">
                        <html:text property="invtDetailDTO.invtDesc" tabindex="60" />
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
                
				
				<!-- 종류 -->
				<div class="field">
					<label><bean:message key="LABEL.eqCtg"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.eqctgDesc" tabindex="70" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 위치 -->
				<div class="field">
					<label><bean:message key="LABEL.eqLocDesc"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.eqLocDesc" tabindex="80" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 설비 -->
				<div class="field">
					<label><bean:message key="LABEL.equipDesc"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.equipDesc" tabindex="90" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 투자부서 -->
				<div class="field">
					<label><bean:message key="LABEL.deptDesc"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.deptDesc" tabindex="100" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 담당자 -->
				<div class="field">
					<label><bean:message key="LABEL.manager"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.empDesc" tabindex="110" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 예상비용 -->
				<div class="field">
					<label><bean:message key="LABEL.planAmt"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.planAmt" tabindex="120" styleClass="num"/>
					</div>
				</div>
				<!-- 투자금액 -->
				<div class="field">
					<label><bean:message key="LABEL.invtAmt"/></label>
					<div class="input_read">
						<html:text property="invtDetailDTO.invtAmt" tabindex="130" styleClass="num" readonly="true"/>
					</div>
				</div>
				<!-- 투자시기 -->
				<div class="field">
					<label><bean:message key="LABEL.invtSDate"/></label>
					
						<div class="input_box input_carendar">
							<html:text property="invtDetailDTO.planSdate" tabindex="140" />
							<p class="open_calendar">
								<a>
									<span>조회</span>
								</a>
							</p>
						</div>
					
				</div>
				<!-- 완료시기 -->
				<div class="field">
					<label><bean:message key="LABEL.invtEDate"/></label>
					
						<div class="input_box input_carendar">
							<html:text property="invtDetailDTO.planEdate" tabindex="150" />
							<p class="open_calendar">
								<a>
									<span>조회</span>
								</a>
							</p>
						</div>
					
				</div>
				<%-- <!-- 진행단계 -->
				<div class="field hidden">
					<label><bean:message key="LABEL.invtStatus"/></label>
					<div class="input_read">
						<html:text property="invtDetailDTO.invtphaseStatusDesc" tabindex="160" readonly="true"/>
					</div>
				</div> --%>
				<!-- 완료일자 -->
				<div class="field">
					<label><bean:message key="LABEL.cmptDate"/></label>
					
						<div class="input_box input_carendar">
							<html:text property="invtDetailDTO.endDate" tabindex="170" />
							<p class="open_calendar">
								<a>
									<span>조회</span>
								</a>
							</p>
						</div>
					
				</div>
				<!-- 사업기간(발주년월) -->
				<div class="field">
					<label><bean:message key="LABEL.invtOrderYearmon"/></label>
					<div class="input_read">
						<html:text property="invtDetailDTO.orderYearmon" tabindex="180" readonly="true"/>
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 사업기간(종료) -->
				<div class="field">
					<label><bean:message key="LABEL.invtOrderEndYearmon"/></label>
					<div class="input_read">
						<html:text property="invtDetailDTO.orderEndYearmon" tabindex="185" readonly="true"/>
						<p class="open_mon_calendar"><span>날짜</span></p>
					</div>
				</div>
				<!-- 공항개발사업대상여부 -->
                <div class="field">
                    <label><bean:message key="LABEL.isAirportdev"/></label>
                    <div class="input_box">
                        <html:text property="invtDetailDTO.isAirportdev" tabindex="190"/>
                        <p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
                    </div>
                </div>
                
                <!-- 조달방식 -->
				<div class="field">
					<label><bean:message key="LABEL.delMethod"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.delMethodDesc" tabindex="200" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				
				<!-- 공사지역 -->
				<div class="field NCNT">
					<label><bean:message key="LABEL.isKacloc"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.isKacloc" tabindex="210" />
					</div>
				</div>
				<!-- 계약방법 -->
				<div class="field">
					<label><bean:message key="LABEL.contType"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.contTypeDesc" tabindex="220" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>

				<!-- 업무유형 -->
				<div class="field SVC">
					<label><bean:message key="LABEL.contworkType"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.contworkTypeDesc" tabindex="230" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 공종 -->
				<div class="field NCNTSVC">
					<label><bean:message key="LABEL.coworkType"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.coworkTypeDesc" tabindex="240" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 품명 -->
				<div class="field_long PRD">
					<label><bean:message key="LABEL.eqdesc"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.eqdesc" tabindex="250" />
					</div>
				</div>
				<!-- 세부품명번호 -->
				<div class="field_long PRD">
					<label><bean:message key="LABEL.eqdescDetail"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.eqdescDetail" tabindex="260" />
					</div>
				</div>
				<!-- 주요규격 -->
				<div class="field_long PRD">
					<label><bean:message key="LABEL.mainSpec"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.mainSpec" tabindex="270" />
					</div>
				</div>
				<!-- 용도 -->
				<div class="field PRD">
					<label><bean:message key="LABEL.usaging"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.usage" tabindex="280" />
					</div>
				</div>
				<!-- 수량 -->
				<div class="field PRD">
					<label><bean:message key="LABEL.qty"/></label>
					<div class="datetime_wrap">
	                    <div class="input_box">
	                        <html:text property="invtDetailDTO.qty" tabindex="290" styleClass="num"/>
	                    </div>
	                    <div class="input_box">
	                        <html:text property="invtDetailDTO.uomTypeDesc" tabindex="300" />
	                        <p class="open_spop">
	                            <a><span>조회</span></a>
	                        </p>
	                    </div>
                	</div>
                </div>
				<!-- 도급액 -->
				<div class="field NCNT">
					<label><bean:message key="LABEL.contAmount"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.contAmount" tabindex="310" styleClass="num"/>
					</div>
				</div>
                <!-- 관급자재대 -->
				<div class="field NCNT">
					<label><bean:message key="LABEL.monetaryBase"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.monetaryBase" tabindex="320" />
					</div>
				</div>
				<!-- 기타 -->
				<div class="field_long NCNT">
					<label><bean:message key="LABEL.etc"/></label>
					<div class="input_box">
						<html:textarea property="invtDetailDTO.etc" styleClass="ta50" tabindex="330" />
					</div>
				</div>
				<!-- 집행잔액 -->
				<div class="field LCNT">
					<label><bean:message key="LABEL.execBalance"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.execBalance" tabindex="340" styleClass="num"/>
					</div>
				</div>
				<!-- 전년도집행금액 -->
				<div class="field LCNT">
					<label><bean:message key="LABEL.yearAmount"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.yearAmount" tabindex="350" styleClass="num"/>
					</div>
				</div>
				<!-- 총부기금액 -->
				<div class="field LCNT">
					<label><bean:message key="LABEL.totBookamount"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.totBookamount" tabindex="360" styleClass="num"/>
					</div>
				</div>
				<!-- 연락처 -->
				<div class="field">
					<label><bean:message key="LABEL.contactNum"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.contactNum" tabindex="370" />
					</div>
				</div>
				<!-- 협정유형 -->
				<div class="field">
					<label><bean:message key="LABEL.isAgreement"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.agreementTypeDesc" tabindex="380" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 예정가격 -->
				<div class="field">
					<label><bean:message key="LABEL.plannedPrice"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.plannedPrice" tabindex="390" styleClass="num"/>
					</div>
				</div>
				<!-- 사업금액(계약금액) -->
				<div class="field">
					<label><bean:message key="LABEL.businessAmount"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.businessAmount" tabindex="400" styleClass="num"/>
					</div>
				</div>
				<!-- 계약자회사명 -->
				<div class="field_long">
					<label><bean:message key="LABEL.contCompname"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.contCompname" tabindex="410" />
					</div>
				</div>
				<!-- 계약자주소 -->
				<div class="field_long">
					<label><bean:message key="LABEL.contAddr"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.contAddr" tabindex="420" />
					</div>
				</div>
				<!-- 계약자대표자명 -->
				<div class="field">
					<label><bean:message key="LABEL.contCeoname"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.contCeoname" tabindex="430" />
					</div>
				</div>
				<!-- 계약자대표인휴대폰번호 -->
				<div class="field">
					<label><bean:message key="LABEL.contCeophone"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.contCeophone" tabindex="440" />
					</div>
				</div>
				<!-- 계약자현장대리인 -->
				<div class="field">
					<label><bean:message key="LABEL.contFa"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.contFa" tabindex="450" />
					</div>
				</div>
				<!-- 계약자대리인휴대폰번호 -->
				<div class="field">
					<label><bean:message key="LABEL.contFaphone"/></label>
					<div class="input_box">
						<html:text property="invtDetailDTO.contFaphone" tabindex="460" />
					</div>
				</div>
				
				<!-- 비고 -->
				<div class="field_long">
					<label><bean:message key="LABEL.remark"/></label>
					<div class="input_box">
						<html:textarea property="invtDetailDTO.remark" styleClass="ta50" tabindex="470" />
					</div>
				</div>
			</div> <!-- End of Form_box -->
		</div> <!-- End of Article_box -->
	</html:form>
</body>
</html:html>