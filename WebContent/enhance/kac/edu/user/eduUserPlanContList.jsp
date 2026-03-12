<%--===========================================================================
개인별훈련교과목
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.user.action.EduUserPlanContListAction"%> 
<%@ page import="enhance.kac.edu.user.action.EduUserPlanContDetailAction"%>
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
<title><bean:message key="LABEL.course"/></title>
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
    	eduUserPlanContListForm.elements['eduUserPlanContCommonDTO.eduUserPlanContId'].value = "";
        return sortColumn("eduUserPlanContList", this, eduUserPlanContListForm, "EDUUSERPLANCONTID", ind, direction);
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

function findGridList(sheetAction)
{
	//console.log('start');
    var url = contextPath + "/eduUserPlanContList.do";
    eduUserPlanContListForm.elements['strutsAction'].value = '<%=EduUserPlanContListAction.EDU_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduUserPlanContListForm), "EDUUSERPLANCONTID","Y");
}

function goSearch()
{
	eduUserPlanContListForm.elements['eduUserPlanContCommonDTO.eduUserPlanContId'].value = "";
	findGridList('Search');
}

function findGridRow(eduUserPlanId)
{
	eduUserPlanContListForm.elements['eduUserPlanCommonDTO.eduUserPlanId'].value = eduUserPlanId;
	findGridList('ReloadRow');
}

function goTabPage(pageId)
{
    tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
    eduUserPlanContListForm.elements['eduUserPlanContCommonDTO.eduUserPlanContId'].value = getValueById(myGrid, selectedId, 'eduUserPlanContId');
    goCommonTabPage(eduUserPlanContListForm, <%=EduUserPlanContDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduUserPlanContListForm.elements['eduUserPlanContCommonDTO.eduUserPlanContId'].value = '';
}

function goOpen()
{
	goTabPage('eduUserPlanContDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduUserPlanContListForm.elements['eduUserPlanContCommonDTO.eduUserPlanContId'].value = getValueById(myGrid, selectedId, 'eduUserPlanContId');
    eduUserPlanContListForm.elements['strutsAction'].value = '<%=EduUserPlanContDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduUserPlanContListForm), "eduUserPlanContDetail"); 
} 

function goCreate()
{
	createValidationCheck(myGrid, "eduUserPlanContDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduUserPlanContListForm.elements['eduUserPlanContCommonDTO.eduUserPlanContId'].value = "";
    goCommonTabPage(eduUserPlanContListForm, '', pageId);
}

function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'eduUserPlanContId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined")
    {
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    eduUserPlanContListForm.strutsAction.value = '<%=EduUserPlanContListAction.EDU_LIST_DELETE%>';
    var url = contextPath + "/eduUserPlanContList.do";

    $.post(url,FormQueryString(eduUserPlanContListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('eduUserPlanContDetail');
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

function goExcel()
{
    //excelAction(myGrid);
	eduUserPlanContListForm.elements['eduUserPlanContCommonDTO.eduUserPlanContId'].value = "";
    excelServerAction("eduUserPlanContList", eduUserPlanContListForm );
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduUserPlanContList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduUserPlanCommonDTO.eduUserPlanId"/><!--개인별훈련계획Id  -->
<html:hidden property="eduUserPlanContCommonDTO.eduUserPlanId"/>
<html:hidden property="eduUserPlanContCommonDTO.eduUserPlanContId"/>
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