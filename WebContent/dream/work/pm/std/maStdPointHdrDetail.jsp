<%--===========================================================================
표준항목 - 상세
author  
version $Id: $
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
<%@ page import="dream.work.pm.std.action.MaStdPointHdrDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<title>
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript"> // 저장 시 수행되는 action
<!--//

var eqCtgTypeAc;

function loadPage() 
{
    if(ckCreate(currentPageId)) goInput();
    else 
    {
    	goUpdate();
    	//goTabPage("maStdPointList");
    }
    
    setTitle("maStdPointHdrDetailDTO.stWrkNo","maStdPointHdrDetailDTO.stWrkDesc");
    
    setForUpdate();


    
    eqCtgTypeAc = new autoC({"maStdPointHdrDetailDTO.eqCtgDesc":"full_desc"});
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setKeyName("maStdPointHdrDetailDTO.eqCtgId");
    eqCtgTypeAc.setAcResultMap({
        "maStdPointHdrDetailDTO.eqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init(); 

    acSysDesc("maStdPointHdrDetailDTO.workKindDesc","maStdPointHdrDetailDTO.workKind","WORK_KIND",true);
    
//     acSysDesc("maStdPointHdrDetailDTO.isForce","maStdPointHdrDetailDTO.isForce","IS_USE",true);
//     acSysDesc("maStdPointHdrDetailDTO.isActive","maStdPointHdrDetailDTO.isActive","IS_USE",true);  

 	// 제/개정 화면제어
	revDisplayCtrl(M$('maStdPointHdrDetailDTO.revisionStatusId').value, M$('maStdPointHdrDetailDTO.isLastVersion').value);
}

function afterDisable()
{
	$('.b_colsetting').show();
	$('.b_revisionhistory').show();

	if(M$('maStdPointHdrDetailDTO.isLastVersion').value == "Y"
		&& M$('maStdPointHdrDetailDTO.revisionStatusId').value == "C")
	{
		$('.b_revision').show();	
	}
}

function afterEnable()
{
	if(M$('maStdPointHdrDetailDTO.revisionStatusId').value == "W")
	{
		$('.b_revisionhistory').hide();
		$('.b_revision').hide();	
	} 
	else if(M$('maStdPointHdrDetailDTO.revisionStatusId').value == "P")
	{
		$('.b_revision').hide();	
	}
	
	if(M$('maStdPointHdrDetailDTO.isLastVersion').value == "Y")
	{
		//$('.b_save').hide();
		$('.b_revcompleted').hide();
		$('.b_revision').hide();
	}
}

/*작업종류 선택후 실행*/
function afterAutoCmpt(code)
{
		/* if(code=="maStdPointHdrDetailDTO.woTypeDesc")
		{
		 	var listType = maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.woTypeId'].value+"_TYPE";
		    //작업형태 AC
		    acSysDesc("maStdPointHdrDetailDTO.pmTypeDesc","maStdPointHdrDetailDTO.pmTypeId",listType,true);
		} */
}


/*작업종류 선택후 실행*/
function afterSetValue(lovType)
{
	/* if(lovType=="WO_TYPE")
	{
	 	var listType = maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.woTypeId'].value+"_TYPE";
	    //작업형태 AC
	    acSysDesc("maStdPointHdrDetailDTO.pmTypeDesc","maStdPointHdrDetailDTO.pmTypeId",listType,true);
	} */
}



/**
 * 입력
 */
function goInput()
{
	//적용버튼 감추기
	$(".b_confirm").css("display","none");
	
/* 	//작성상태 - 작성중
	maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.stWrkStatusDesc'].value = "W";
	valSysDir('maStdPointHdrDetailDTO.stWrkStatusId', 'maStdPointHdrDetailDTO.stWrkStatusDesc', 'STWRK_STATUS', true); */

	//maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.regDate'].value   = getToday();

	//maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.isActive'].value   = "Y";
	//maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.isForce'].value   = "N";
    sequenceNextVal('SQASTWRK_ID'); 
}

/**
 * 수정
 */
function goUpdate()
{
	//저장후 적용버튼 보이기
	$(".b_confirm").css("display","");
}

function setSequenceVal(sequenceVal)
{
    maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.stWrkId'].value = sequenceVal;
    maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.stWrkNo'].value = sequenceVal;
    maStdPointHdrDetailForm.elements['maStdPointCommonDTO.stWrkId'].value = sequenceVal;
    //goTabPage("maStdPointList");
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
    if(ckCreate(currentPageId)) maStdPointHdrDetailForm.strutsAction.value = "<%=MaStdPointHdrDetailAction.STD_HDR_DETAIL_INPUT%>";
    else maStdPointHdrDetailForm.strutsAction.value = '<%=MaStdPointHdrDetailAction.STD_HDR_DETAIL_UPDATE%>'; 
    
    var actionUrl = contextPath + "/maStdPointHdrDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(maStdPointHdrDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     maStdPointHdrDetailForm.elements['maStdPointCommonDTO.stWrkId'].value = maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.stWrkId'].value;

     if (parent.findGridRow)	parent.findGridRow(maStdPointHdrDetailForm.elements['maStdPointCommonDTO.stWrkId'].value);
     setTitle("maStdPointHdrDetailDTO.stWrkNo","maStdPointHdrDetailDTO.stWrkDesc");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
 }
 
function goOpen(pageId)
{
	goTabPage(pageId);
}

function goTabPage(pageId)
{
	var form = document.maStdPointHdrDetailForm;

	if(pageId == "maStdDocLibList")
	{	
		maStdPointHdrDetailForm.elements['maDocLibCommonDTO.objectId'].value = maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.stWrkId'].value;
		maStdPointHdrDetailForm.elements['maDocLibCommonDTO.objectType'].value = "STDPOINT";  //STDPOINT docDesc
		maStdPointHdrDetailForm.elements['maDocLibCommonDTO.description'].value = maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.stWrkDesc'].value;
		goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
	}
	else
		goCommonTabPage(form, '' , pageId);
    
}

/**
 * 적용
 */
function goConfirm(){
	if(checkIsUpdate(document)){
		 alertMessage1("<bean:message key='MESSAGE.MSG0036'/>");
	 }else{
		 getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0037'/>", function(result){
			 if(result){
				//================================
				// 필수 항목 체크한다.
				//================================
				if(checkValidation()) return;
				
				 maStdPointHdrDetailForm.strutsAction.value = '<%=MaStdPointHdrDetailAction.STD_HDR_DETAIL_CONFIRM%>';
				 var actionUrl = contextPath + "/maStdPointHdrDetail.do";
					XMLHttpPost(actionUrl, FormQueryString(maStdPointHdrDetailForm), 'afterConfirm');
			 }
			});
	 }
}
/**
 * 적용 후 호출
 */
function afterConfirm(ajaxXmlDoc)
{
	alertMessage1("<bean:message key='MESSAGE.MSG0038'/>");
	//작성상태 = C - 적용
		maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.stWrkStatusId'].value = "C";
		valSysDirCode('maStdPointHdrDetailDTO.stWrkStatusId', 'maStdPointHdrDetailDTO.stWrkStatusDesc', 'STWRK_STATUS', true);
	 if (parent.findGridRow)	parent.findGridRow(maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.stWrkId'].value);
}

/**
 * 완료
 */ 
function goRevcompleted()
{
	var revStatus = maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.revisionStatusId'].value;
	var objId = maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.stWrkId'].value;
	var objNo = maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.stWrkNo'].value;
	var revhistId = maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.revisionhistId'].value;
// 	var isActive = maPmMstrDetailForm.elements['maPmMstrDetailDTO.isActive'].value;
 
	revCompleted(revStatus, objId, objNo, revhistId, "STWRK");
}

function afterRevcompleted(ajaxXmlDoc)
{
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	alertMessage1("<bean:message key='MESSAGE.CMSG102'/>");
	//조회후 선택!
	if(parent.findGridRow) parent.findGridRow(maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.stWrkId'].value);
	if(parent.goTabPage) parent.goTabPage(currentPageId);
}

/**
 * 개정
 */ 
function goRevision()
{
	var revhistId = maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.revisionhistId'].value;
	var desc = maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.stWrkDesc'].value;
	
	openRev("commRevRevision", revhistId, desc, currentPageId);
}

function goRevisionhistory()
{
	openRevHistory(maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.stWrkId'].value, maStdPointHdrDetailForm.elements['maStdPointHdrDetailDTO.stWrkNo'].value);
}
//-->
</script>

</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maStdPointHdrDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maStdPointCommonDTO.stWrkId"/>
	<html:hidden property="maStdPointHdrDetailDTO.stWrkId"/>
	<html:hidden property="maStdPointHdrDetailDTO.eqCtgId"/>
	<html:hidden property="maStdPointHdrDetailDTO.updBy"/>
	<html:hidden property="maStdPointHdrDetailDTO.workKind"/>
	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
 	<html:hidden property="maDocLibCommonDTO.objectType" />
 	<html:hidden property="maDocLibCommonDTO.description" />
 	<html:hidden property="maStdPointHdrDetailDTO.revisionhistId" />
	<html:hidden property="maStdPointHdrDetailDTO.revisionStatusId" />
	<html:hidden property="maStdPointHdrDetailDTO.isLastVersion" />
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 표준번호 -->
			<div class="field">
				<label><bean:message key="LABEL.stWrkNo"/></label>
				<div class="input_read">
					<html:text property="maStdPointHdrDetailDTO.stWrkNo" tabindex="10" readonly="true"/>
				</div>
			</div>
			<!-- 작업분류 -->
			<div class="field">
				<label><bean:message key="LABEL.workKind"/></label>
				<div class="input_box">
					<html:text property="maStdPointHdrDetailDTO.workKindDesc" tabindex="15" />
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 표준명 -->
			<div class="field_long">
				<label class="check"><bean:message key="LABEL.stWrkDesc"/></label>
				<div class="input_box">
					<html:text property="maStdPointHdrDetailDTO.stWrkDesc" tabindex="20"/>
				</div>
			</div>

			
			<!-- 설비종류 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.eqCtg2"/></label>
				<div class="input_box">
					<html:text property="maStdPointHdrDetailDTO.eqCtgDesc" tabindex="30" />
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 최종수정자 -->
			<div class="field">
				<label><bean:message key="LABEL.lastUpdBy"/></label>
				<div class="input_read">
					<html:text property="maStdPointHdrDetailDTO.updName" tabindex="40" readonly="true"/>
				</div>
			</div>
			<!-- 유지보수교범제목 -->
			<div class="field">
				<label><bean:message key="LABEL.manualTitle"/></label>
				<div class="input_box">
					<html:text property="maStdPointHdrDetailDTO.manualTitle" tabindex="40"/>
				</div>
			</div>
			<!-- 유지보수교범 발간일자 -->
			<div class="field">
				<label><bean:message key="LABEL.manualInitDate"/></label>
				<div class="input_box">
					<html:text property="maStdPointHdrDetailDTO.manualInitDate" tabindex="120" />
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maStdPointHdrDetailDTO.remark" styleClass="ta50" tabindex="50" />
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
