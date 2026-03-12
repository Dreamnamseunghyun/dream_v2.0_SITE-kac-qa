<%--===========================================================================
작업그룹 - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.org.wrkgrp.action.OrgWrkgrpDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html>
<head>
<!-- 작업그룹 -->
<title><bean:message key='LABEL.wkCtr' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">// 저장 시 수행되는 action
<!-- //
var empWrkspcNameAc;
function loadPage() 
{
	
	if(ckCreate(currentPageId)) goInput();
	else 
    {
        goUpdate();
    }
	setTitle("orgWrkgrpDetailDTO.wrkGroupDesc");
    //For Save
    setForUpdate();
   
    /** 대상자*/
    empWrkspcNameAc = new autoC({"orgWrkgrpDetailDTO.empwrkspcName":"empwrkspcName"});
    empWrkspcNameAc.setAcConditionMap({
        "comp_no":loginUser.compNo
    });
    empWrkspcNameAc.setAcDConditionMap({
        "wrkspc_type":"orgWrkgrpDetailDTO.wrkspcType"
    });
    empWrkspcNameAc.setTable("TAEMPWRKSPC");
    empWrkspcNameAc.setKeyName("orgWrkgrpDetailDTO.empwrkspcId");
    empWrkspcNameAc.setAcResultMap({
        "orgWrkgrpDetailDTO.empwrkspcId":"emp_id"
        ,"orgWrkgrpDetailDTO.wrkspcGrade":"wrkspc_grade"
        ,"orgWrkgrpDetailDTO.wrkspcGradeDesc":"wrkspcGradeDesc"
        ,"orgWrkgrpDetailDTO.wrkspcType":"wrkspc_type"
        ,"orgWrkgrpDetailDTO.wrkspcTypeDesc":"wrkspcTypeDesc"
    });
    empWrkspcNameAc.init();
    
    /**작업그룹 */
    acSysDesc("orgWrkgrpDetailDTO.wrkGroupDesc","orgWrkgrpDetailDTO.wrkGroup","WRK_GROUP",true);
    /** 전문분야*/
    acSysDesc("orgWrkgrpDetailDTO.wrkspcTypeDesc","orgWrkgrpDetailDTO.wrkspcType","WRKSPC_TYPE",true);
    
}

function afterAutoCmpt(code)
{
	   if(code=='orgWrkgrpDetailDTO.wrkspcTypeDesc')
	   {
		   orgWrkgrpDetailForm.elements['orgWrkgrpDetailDTO.empwrkspcId'].value="";
		   orgWrkgrpDetailForm.elements['orgWrkgrpDetailDTO.empwrkspcName'].value="";
		   orgWrkgrpDetailForm.elements['orgWrkgrpDetailDTO.wrkspcGrade'].value="";
		   orgWrkgrpDetailForm.elements['orgWrkgrpDetailDTO.wrkspcGradeDesc'].value="";
		}
}


/**
 * 입력
 */
function goInput()
{
    sequenceNextVal('SQAWRKGROUP_ID');
}


/**
 * set Id 
 */
function setSequenceVal(sequenceVal)
{
    orgWrkgrpDetailForm.elements['orgWrkgrpDetailDTO.wrkgroupId'].value = sequenceVal;
}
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
    if(ckCreate(currentPageId)) orgWrkgrpDetailForm.strutsAction.value = "<%=OrgWrkgrpDetailAction.WKCTR_DETAIL_INPUT%>";
    else orgWrkgrpDetailForm.strutsAction.value = "<%=OrgWrkgrpDetailAction.WKCTR_DETAIL_UPDATE%>";
    
	var actionUrl = contextPath + "/orgWrkgrpDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(orgWrkgrpDetailForm), 'afterSave');

}

/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
    //=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow) parent.findGridRow(orgWrkgrpDetailForm.elements['orgWrkgrpDetailDTO.wrkgroupId'].value);
    
    getTopPage().afterSaveAll(currentPageId);

    goUpdate();
    setTitle("orgWrkgrpDetailDTO.wrkGroupDesc");
    
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

<html:form action="/orgWrkgrpDetail" >
<html:hidden property="strutsAction"/>
<html:hidden property="orgWrkgrpCommonDTO.wrkgroupId" />
<html:hidden property="orgWrkgrpDetailDTO.wrkgroupId" /><!-- key -->
<html:hidden property="orgWrkgrpDetailDTO.wrkGroup" />
<html:hidden property="orgWrkgrpDetailDTO.wrkspcType" />
<html:hidden property="orgWrkgrpDetailDTO.empwrkspcId" />
<html:hidden property="orgWrkgrpDetailDTO.wrkspcGrade" />
	 <div class="article_box">
            <div class="form_box">
            <!--작업그룹 -->
            	 <div class="field">
            	 	<label class="check"><bean:message key="LABEL.wkCtr"/></label>
            	 	<div class="input_box">
            	 		<html:text property="orgWrkgrpDetailDTO.wrkGroupDesc"  tabindex="10"/> 
            	 		<p class="open_spop"><a><span>조회</span></a></p>
            	 	</div>
            	 </div>
            	 <!--전문분야  -->
            	 <div class="field">
            	 	<label class="check"><bean:message key="LABEL.wrkspcType"/></label>
                    <div class="input_box">
                        <html:text property="orgWrkgrpDetailDTO.wrkspcTypeDesc" tabindex="20"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                     </div>
            	 </div>
            	 <!--대상자  -->
            	 <div class="field">
            	 	<label  class="check"><bean:message key="LABEL.empwrkName"/></label>
            	 	<div class="input_box">
            	 		<html:text property="orgWrkgrpDetailDTO.empwrkspcName" tabindex="30"/>
            	 		<p class="open_spop"><a><span>조회</span></a></p>
            	 	</div>
            	 </div>
            	 <!--기술등급  -->
                <div class="field">
	                <label><bean:message key="LABEL.facilGrade"/></label>
	                <div class="input_read">
	                    <html:text property="orgWrkgrpDetailDTO.wrkspcGradeDesc" tabindex="40" readonly="true"/>
	                </div>
	             </div>
	              <!-- 비고 -->
				<div class="field_long">
					<label><bean:message key="LABEL.remark"/></label>
					<div class="input_box">
						<html:textarea property="orgWrkgrpDetailDTO.remark" styleClass="ta50" tabindex="50" />
					</div>
				</div>
            </div> <!-- End of Form_box -->
        </div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>
