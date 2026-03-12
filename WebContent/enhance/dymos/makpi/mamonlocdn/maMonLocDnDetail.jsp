<%--===========================================================================
월간보전지표 - 상세
author  kim21017
version $Id: maMonLocDnDetail.jsp,v 1.5 2014/07/02 04:13:54 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="enhance.dymos.makpi.mamonlocdn.action.MaMonLocDnDetailAction"%>
<html:html>
<head>
<!-- 월간보전지표 -->
<title><bean:message key='MENU.MONLOCDN' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">// 저장 시 수행되는 action
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();
	else goUpdate();
	
	setTitle("maMonLocDnDetailDTO.yyyymm","maMonLocDnDetailDTO.classification");
	//For Save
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


function runSave(){
	//strutsAction 셋팅.
	maMonLocDnDetailForm.strutsAction.value="<%=MaMonLocDnDetailAction.DETAIL_UPDATE%>";
	
	var actionUrl = contextPath + "/maMonLocDnDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maMonLocDnDetailForm), 'afterSave');
}

/**
 * 저장
 */ 
function goSave()
{
	runSave();
}

/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
   
    if (parent.findGridRow)	parent.findGridRow();
    goUpdate();
    
    getTopPage().afterSaveAll(currentPageId);
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/maMonLocDnDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maMonLocDnChartDTO.compNo" />
	<html:hidden property="maMonLocDnChartDTO.yyyymm" /> 
	<html:hidden property="maMonLocDnChartDTO.plant" />
	<html:hidden property="maMonLocDnChartDTO.kpiMpoint" />
	<html:hidden property="maMonLocDnDetailDTO.compNo" />
	<html:hidden property="maMonLocDnDetailDTO.yyyymm" />
	<html:hidden property="maMonLocDnDetailDTO.plant" />
	<html:hidden property="maMonLocDnDetailDTO.kpiMpoint" />
	<html:hidden property="maMonLocDnDetailDTO.classification" />
         <div class="article_box" id="detailBox">
             <div class="form_box">
             	 <div class="field">
             	 	<label ><bean:message key="LABEL.planPer"/></label>
             	 	<div class="input_read">
             	 		<html:text property="maMonLocDnDetailDTO.plan" tabindex="10" readonly="true" styleClass="num"/>
             	 	</div>
             	 </div>
             	 <div class="field">
             	 	<label><bean:message key="LABEL.actualPer"/></label>
             	 	<div class="input_read">
             	 		<html:text property="maMonLocDnDetailDTO.actual" tabindex="20" readonly="true" styleClass="num"/>
             	 	</div>
             	 </div>
             	 <div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
					<div class="input_box">
						<html:textarea property="maMonLocDnDetailDTO.remark" styleClass="ta50" tabindex="30" />
					</div>
				</div>
             </div> <!-- End of Form_box -->
         </div> <!-- End of Article_box -->
	</html:form>
</body>
</html:html>
