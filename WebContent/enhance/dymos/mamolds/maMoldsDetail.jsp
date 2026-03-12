<%--===========================================================================
금형관리 - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.mamolds.action.MaMoldsDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html> 
<head>
<!-- 금형No -->
<title><bean:message key='LABEL.moldsNo' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">// 저장 시 수행되는 action
<!--//

var moldEqLocDescAc;
function loadPage() 
{
	// 금형 위치
    moldEqLocDescAc = new autoC({"maMoldsDetailDTO.moldsDesc":"description"});
    moldEqLocDescAc.setAcConditionMap({
       "comp_no":loginUser.compNo,
       "dir_type":"EQSTRLOC_NO"
       });
    moldEqLocDescAc.setTable("TACDUSRD");
    moldEqLocDescAc.setAcResultMap({
        "maMoldsDetailDTO.moldsNo":"cdusrd_id"
    });
    moldEqLocDescAc.init(); 	
	
    if(ckCreate(currentPageId)) goInput();
    else 
    {
    	goUpdate();
    }
    
    setTitle("maMoldsDetailDTO.itemNo", "maMoldsDetailDTO.equipDesc");
    
    setForUpdate();
}

/**
 * 입력
 */
function goInput()
{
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
    
    //strutsAction 셋팅.
    maMoldsDetailForm.strutsAction.value = '<%=MaMoldsDetailAction.MOLDS_DETAIL_UPDATE%>';
    
    var actionUrl = contextPath + "/maMoldsDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(maMoldsDetailForm), 'afterSave');
}

/**
 * 저장후 호출
 */
 function afterSave(ajaxXmlDoc)
 {
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     maMoldsDetailForm.elements['maMoldsCommonDTO.equipId'].value = maMoldsDetailForm.elements['maMoldsDetailDTO.equipId'].value;

     if (parent.findGridRow) parent.findGridRow(maMoldsDetailForm.elements['maMoldsCommonDTO.equipId'].value);
     getTopPage().afterSaveAll(currentPageId);
     
     setTitle("maMoldsDetailDTO.itemNo", "maMoldsDetailDTO.equipDesc");
     goUpdate();
 }

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

    <html:form action="/maMoldsDetail" >
    <html:hidden property="strutsAction"/>
    <html:hidden property="maMoldsCommonDTO.equipId" />
    <html:hidden property="maMoldsDetailDTO.equipId" />
    <html:hidden property="maMoldsDetailDTO.moldsNo" />
    
    <div class="article_box" id="detailBox">
        <div class="form_box">
        	
             <div class="field">
                <label><bean:message key="LABEL.moldsNo"/></label>
                <div class="input_read">
                    <html:text property="maMoldsDetailDTO.itemNo" tabindex="10" readonly="true"/>
                </div>
             </div>
             <div class="field">
                <label><bean:message key="LABEL.moldsDesc"/></label>
                <div class="input_read">
                    <html:text property="maMoldsDetailDTO.equipDesc" tabindex="20" readonly="true"/>
                </div>
             </div>
             <div class="field">
                <label class="check"><bean:message key="LABEL.moldsLoc"/></label>
                <div class="input_box">
                    <html:text property="maMoldsDetailDTO.moldsDesc" tabindex="30"/>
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