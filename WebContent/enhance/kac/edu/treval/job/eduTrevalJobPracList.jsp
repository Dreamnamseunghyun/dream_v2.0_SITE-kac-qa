<%--===========================================================================
직무교육훈련실기
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.treval.job.action.EduTrevalJobPracListAction"%> 
<%@ page import="enhance.kac.edu.treval.job.action.EduTrevalJobPracDetailAction"%>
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
<!-- 직무교육훈련실기  -->
<title><bean:message key="LABEL.eduPrac"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;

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
		goTabPage("eduTrevalJobPracDetail");
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id, callBack
}

function findGridList(sheetAction)
{
    var url = contextPath + "/eduTrevalJobPracList.do";
    eduTrevalJobPracListForm.elements['strutsAction'].value = '<%=EduTrevalJobPracListAction.EDU_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduTrevalJobPracListForm), "EDUPRACTICALLISTID","Y");
}

function goSearch()
{
	eduTrevalJobPracListForm.elements['eduTrevalJobPracCommonDTO.eduPracticalListId'].value = "";
	findGridList('Search');
}

function findGridRow(eduPracticalListId)
{
	eduTrevalJobPracListForm.elements['eduTrevalJobPracCommonDTO.eduPracticalListId'].value 	= eduPracticalListId;
	findGridList('ReloadRow');
}

function goTabPage(pageId)
{
    tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
    eduTrevalJobPracListForm.elements['eduTrevalJobPracCommonDTO.eduPracticalId'].value = getValueById(myGrid, selectedId, 'EDUPRACTICALID');
    eduTrevalJobPracListForm.elements['eduTrevalJobPracCommonDTO.eduPracticalListId'].value = getValueById(myGrid, selectedId, 'EDUPRACTICALLISTID');
    goCommonTabPage(eduTrevalJobPracListForm, <%=EduTrevalJobPracDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduTrevalJobPracListForm.elements['eduTrevalJobPracCommonDTO.eduPracticalListId'].value = '';
    
}

function goOpen()
{
	goTabPage('eduTrevalJobPracDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduTrevalJobPracListForm.elements['eduTrevalJobPracCommonDTO.eduPracticalId'].value = getValueById(myGrid, selectedId, 'EDUPRACTICALID');
    eduTrevalJobPracListForm.elements['eduTrevalJobPracCommonDTO.eduPracticalListId'].value = getValueById(myGrid, selectedId, 'EDUPRACTICALLISTID');
    eduTrevalJobPracListForm.elements['strutsAction'].value = '<%=EduTrevalJobPracDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduTrevalJobPracListForm), "eduTrevalJobPracDetail"); 
} 

function goCreate()
{
	createValidationCheck(myGrid, "eduTrevalJobPracDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduTrevalJobPracListForm.elements['eduTrevalJobPracCommonDTO.eduPracticalListId'].value = "";
    goCommonTabPage(eduTrevalJobPracListForm, '', pageId);
}

function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'EDUPRACTICALLISTID'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    eduTrevalJobPracListForm.strutsAction.value = '<%=EduTrevalJobPracListAction.EDU_LIST_DELETE%>';
    var url = contextPath + "/eduTrevalJobPracList.do";

    $.post(url,FormQueryString(eduTrevalJobPracListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('eduTrevalJobPracDetail');
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

function goExcel()
{
    //excelAction(myGrid);
	eduTrevalJobPracListForm.elements['eduTrevalJobPracCommonDTO.eduPracticalListId'].value = "";
    excelServerAction("eduTrevalJobPracList", eduTrevalJobPracListForm );
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduTrevalJobPracList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduTrevalJobCommonDTO.eduPracticalId"/>
<html:hidden property="eduTrevalJobPracCommonDTO.eduPracticalId"/>
<html:hidden property="eduTrevalJobPracCommonDTO.eduPracticalListId"/>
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