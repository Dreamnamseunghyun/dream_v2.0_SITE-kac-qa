<%--===========================================================================
자격증마스터
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.cert.action.EduCertListAction"%> 
<%@ page import="enhance.kac.edu.cert.action.EduCertDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<title><bean:message key="MENU.EDUCERT"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<script type="text/javascript">
<!--//

var myGrid;
/** 자동완성 변수 */

function loadPage() 
{
    initGrid();	
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	eduCertListForm.elements['eduCertCommonDTO.eduCertId'].value = "";
        return sortColumn("eduCertList", this, eduCertListForm, "EDUCERTID", ind, direction);
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

function findGridList(sheetAction)
{
    var url = contextPath + "/eduCertList.do";
    eduCertListForm.elements['strutsAction'].value = '<%=EduCertListAction.EDU_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduCertListForm), "EDUCERTID","Y");
}

function goSearch()
{
	eduCertListForm.elements['eduCertCommonDTO.eduCertId'].value = "";
	findGridList('Search');
}

function findGridRow(eduCertId)
{
	eduCertListForm.elements['eduCertCommonDTO.eduCertId'].value = eduCertId;
	findGridList('ReloadRow');
}

function goTabPage(pageId)
{
    tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
    eduCertListForm.elements['eduCertCommonDTO.eduCertId'].value = getValueById(myGrid, selectedId, 'eduCertId');
    goCommonTabPage(eduCertListForm, <%=EduCertDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduCertListForm.elements['eduCertCommonDTO.eduCertId'].value = '';
}

function goOpen()
{
	goTabPage('eduCertDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduCertListForm.elements['eduCertCommonDTO.eduCertId'].value = getValueById(myGrid, selectedId, 'eduCertId');
    eduCertListForm.elements['strutsAction'].value = '<%=EduCertDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduCertListForm), "eduCertDetail"); 
} 

function goCreate()
{
	createValidationCheck(myGrid, "eduCertDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduCertListForm.elements['eduCertCommonDTO.eduCertId'].value = "";
    goCommonTabPage(eduCertListForm, '', pageId);
}

function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'eduCertId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined")
    {
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    eduCertListForm.strutsAction.value = '<%=EduCertListAction.EDU_LIST_DELETE%>';
    var url = contextPath + "/eduCertList.do";

    $.post(url,FormQueryString(eduCertListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('eduCertDetail');
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

function goExcel()
{
    excelAction(myGrid);
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduCertList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduCertCommonDTO.eduCertId"/><!--자격증마스터Id  -->
    <!-- searchbox 박스 Line -->
	<div class="section_wrap">
    	<div class="sheader_box">
	        <div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
			</div>
			<div class="function_box filter">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>	
				<div class="fb_group2">
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="form_box">
		    	<!--  자격증명 -->
		    	<div class="field">
	          		<label><bean:message key="LABEL.certifiDesc"/></label>
	          		<div class="input_box">
	              		<html:text property="eduCertCommonDTO.filterEduCertDesc" tabindex="10"/>
	          		</div>
	      		</div>
	   			<!--  발급기관 -->
	  			<div class="field">
	          		<label><bean:message key="LABEL.issueOrg"/></label>
	          		<div class="input_box">
	              		<html:text property="eduCertCommonDTO.filterIssueAuth" tabindex="15"/>
	          		</div>
	      		</div>
	   			<!--  시설명칭 -->
	  			<div class="field">
	          		<label><bean:message key="LABEL.certEqDesc"/></label>
	          		<div class="input_box">
	              		<html:text property="eduCertCommonDTO.filterCertEqDesc" tabindex="20"/>
	          		</div>
	      		</div>
			</div>
		</div><!--article_box end-->
	</div> <!--  end section_wrap -->
  	<div class="section_wrap">
     	<div class="sheader_box">
         	<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.List"/></div>
			</div>
			<div class="function_box list">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>	
				<div class="fb_group2">
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box" id="listBox">
    		<div class="grid_area">
        		<div id="gridbox" style="width:100%; height:270px; background-color:white;"></div>
       		</div>
   		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>