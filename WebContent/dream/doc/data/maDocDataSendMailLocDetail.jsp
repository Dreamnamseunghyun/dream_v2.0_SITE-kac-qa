<%--===========================================================================
고장Library - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.doc.data.action.MaDocDataSendMailLocDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="common.bean.User"%>
<%
    User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html:html> 
<head>
<!-- 메일발송현장 -->
<title><bean:message key='LABEL.sendMailLoc' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">// 저장 시 수행되는 action

// 자동완성
var eqLocDescAc;;

function loadPage() 
{
    if(ckCreate(currentPageId)) goInput();
    else goUpdate();

    setTitle("maDocDataSendMailLocDetailDTO.eqLocDesc");
    
  //설비위치
    eqLocDescAc = new autoC({"maDocDataSendMailLocDetailDTO.eqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
  	   "comp_no":loginUser.compNo
  	   ,"eqloc_lvl_type":"L"
  	   });
    eqLocDescAc.setAcResultMap({
        "maDocDataSendMailLocDetailDTO.eqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    setForUpdate();
}

/**
 * 입력
 */
function goInput()
{
    sequenceNextVal('SQADOCCNTRMAIL_ID');
}

function setSequenceVal(sequenceVal)
{
	maDocDataSendMailLocDetailForm.elements['maDocDataSendMailLocDetailDTO.docCntrMailId'].value = sequenceVal;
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
    if(checkValidation()) return;
  	//================================
    
    //strutsAction 셋팅.
    if(ckCreate(currentPageId)) maDocDataSendMailLocDetailForm.strutsAction.value = "<%=MaDocDataSendMailLocDetailAction.SENDMAIL_LOC_DETAIL_INPUT%>";
    else maDocDataSendMailLocDetailForm.strutsAction.value = '<%=MaDocDataSendMailLocDetailAction.SENDMAIL_LOC_DETAIL_UPDATE%>';
    
    var actionUrl = contextPath + "/maDocDataSendMailLocDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(maDocDataSendMailLocDetailForm), 'afterSave');
}

/**
 * 저장후 호출
 */
 function afterSave(ajaxXmlDoc)
 {
     //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     maDocDataSendMailLocDetailForm.elements['maDocDataSendMailLocListDTO.docCntrMailId'].value = maDocDataSendMailLocDetailForm.elements['maDocDataSendMailLocDetailDTO.docCntrMailId'].value;
	
     if (parent.findGridRow) parent.findGridRow(maDocDataSendMailLocDetailForm.elements['maDocDataSendMailLocListDTO.docCntrMailId'].value);
     getTopPage().afterSaveAll(currentPageId);
     
     setTitle("maDocDataSendMailLocDetailDTO.eqLocDesc");
     goUpdate();
 }

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/maDocDataSendMailLocDetail" >
<html:hidden property="strutsAction"/>
<html:hidden property="maDocCntrCdCommonDTO.docCntrId"/>
<html:hidden property="maDocDataSendMailLocListDTO.docCntrMailId"/>
<html:hidden property="maDocDataSendMailLocDetailDTO.docCntrId"/>
<html:hidden property="maDocDataSendMailLocDetailDTO.docCntrMailId"/>
<html:hidden property="maDocDataSendMailLocDetailDTO.eqLocId"/>
	<div class="article_box" id="detailBox">
    	<div class="form_box">
        	<!-- 설비종류 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.type"/></label>
				<div class="input_box">
					<html:text property="maDocDataSendMailLocDetailDTO.eqLocDesc" tabindex="10"/>
					<p class="open_spop">
						<a>
						 <span>조회</span>
						</a>
					</p>
				</div>
			</div>	
        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>