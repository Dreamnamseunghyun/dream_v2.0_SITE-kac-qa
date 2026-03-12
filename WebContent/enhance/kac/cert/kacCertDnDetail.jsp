<%--===========================================================================

자격인증훈련고시
author youngjoo38 
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.cert.action.KacCertDnAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<head>
<!--  -->
<title>자격인증훈련고시</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
<script language="javascript">

function loadPage() 
{
    if(ckCreate(currentPageId)) goInput();
    else goUpdate();

    setTitle("kacCertDnDTO.certDnNo");
    
 	//For Save
    setForUpdate();
}

/**
 * 입력
 */
function goInput()
{
    sequenceNextVal('SQACERTDNLIST_ID');
}

function setSequenceVal(sequenceVal)
{
    kacCertDnForm.elements['kacCertDnDTO.certDnId'].value = sequenceVal;
//     kacCertDnForm.elements['kacCertDnDTO.assDate'].value = getToday()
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
	if(checkValidation()) return;
	validCheck();
}

function validCheck()
{
	if(kacCertDnForm.elements['kacCertDnDTO.revisionDate'].value == '')
	{
		alertMessage1('개정일자를 입력하세요.');
		return;
	}
	if(kacCertDnForm.elements['kacCertDnDTO.expireDate'].value == '')
	{
		alertMessage1('만료일자를 입력하세요.');
		return;
	}
	
   	if(checkTwoDate(kacCertDnForm.elements['kacCertDnDTO.expireDate'], kacCertDnForm.elements['kacCertDnDTO.revisionDate'])
   			|| kacCertDnForm.elements['kacCertDnDTO.expireDate'].value == kacCertDnForm.elements['kacCertDnDTO.revisionDate'].value
	   )
   	{
   		alertMessage1('만료일자는 개정일자보다 크거나 같을 수 없습니다.'); 
   		closeModal();
   		return;
   	}	

   	
    var actionUrl = contextPath + "/kacCertDnDetail.do";
    var param =  "&strutsAction=" + '<%= KacCertDnAction.DETAIL_CHECK %>'
              +  "&" + FormQueryString(kacCertDnForm);
    XMLHttpPostVal(actionUrl, param, 'setValidCheck');
}

function setValidCheck(ajaxXmlDoc) 
{
	rtnMsg = parseXmlDoc(ajaxXmlDoc, 'DESC');

	if("-1"!=rtnMsg)
	{
	   	closeModal();
	    alertMessage1(rtnMsg);
    } 
	else 
    {
		goSaveAfterValid();
    }
}

function goSaveAfterValid()
{
	//strutsAction 셋팅.
    if(ckCreate(currentPageId)) kacCertDnForm.strutsAction.value = "<%=KacCertDnAction.DETAIL_INPUT%>";
    else kacCertDnForm.strutsAction.value = "<%=KacCertDnAction.DETAIL_UPDATE%>";
    var actionUrl = contextPath + "/kacCertDnDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(kacCertDnForm),'afterSave');
}


/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc) {
    //=====================================
    if (!checkHttpXml(ajaxXmlDoc))
        return;
    //=====================================
    if (parent.findGridRow)
        parent.findGridRow(kacCertDnForm.elements['kacCertDnDTO.certDnId'].value);

    kacCertDnForm.elements['kacCertDnDTO.certDnId'].value = kacCertDnForm.elements['kacCertDnDTO.certDnId'].value;
    getTopPage().afterSaveAll(currentPageId);
    setTitle("kacCertDnDTO.certDnNo");

}

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacCertDnDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="kacCertDnDTO.certDnId"/><!-- Key -->
 		<div class="article_box">
			<div class="form_box">
				<div class="field">
					<label>고지번호</label>
					<div class="input_box">
						<html:text property="kacCertDnDTO.certDnNo" tabindex="100"/>
					</div>
				</div>
				<div class="field">
					<label>고지명</label>
					<div class="input_box">
						<html:text property="kacCertDnDTO.certDnDesc" tabindex="110"/>
					</div>
				</div>
				<div class="field">
					<label>개정일자</label>
					<div class="input_box">
						<html:text property="kacCertDnDTO.revisionDate" tabindex="120"/>
						<p class="open_calendar"><a><span>조회</span></a></p>
					</div>
				</div>
				<div class="field">
					<label>만료일자</label>
					<div class="input_box">
						<html:text property="kacCertDnDTO.expireDate" tabindex="130"/>
						<p class="open_calendar"><a><span>조회</span></a></p>
					</div>
				</div>
				<div class="field">
					<label>조항</label>
					<div class="input_box">
						<html:text property="kacCertDnDTO.clauses" tabindex="140"/>
					</div>
				</div>
				<div class="field_long">
					<label>비고</label>
					<div class="input_box">
						<html:textarea property="kacCertDnDTO.remark" styleClass="ta50" tabindex="150" />
					</div>
				</div>
			</div> <!-- End of Form_box -->
		</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>