<%--===========================================================================
자격증관리 이력
author  kim21017
version $Id: eduMngCertHistList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.cert.action.EduMngCertHistListAction" %>
<%@ page import="enhance.kac.edu.mng.cert.action.EduMngCertHistDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 자격증관리 이력 -->
<title><bean:message key='TAB.eduMngCertHistList'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	initGrid();
}

var myGrid;
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goTabPage("eduMngCertHistDetail");
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id, callBack
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{	
    findGridList('Search');   
}

function findGridList(sheetAction)
{
	//id에 값이 없는경우 Grid 조회를 하지않기 위해 return 한다.
	if (eduMngCertHistListForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value == '') return;
	
	var form = document.eduMngCertHistListForm;	
	form.strutsAction.value = '<%=EduMngCertHistListAction.EDU_MNG_CERT_HIST_LIST_FIND %>';
	
	var url = contextPath + "/eduMngCertHistList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduMngCertHistListForm), "EDUUSRCERTHISTID");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_eduUsrCertHistId)
{
	eduMngCertHistListForm.elements['eduMngCertHistListDTO.eduUsrCertHistId'].value = _eduUsrCertHistId;
	findGridList('ReloadRow');
	eduMngCertHistListForm.elements['eduMngCertHistListDTO.eduUsrCertHistId'].value = "";
}


/**
* Tab 이동시 호출
*/
function goTabPage(pageId)
{
   tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
	var form = document.eduMngCertHistListForm;
	 
	form.elements['eduMngCertHistListDTO.eduUsrCertHistId'].value = getValueById(myGrid, selectedId,'EDUUSRCERTHISTID');
	goCommonTabPage(form, <%= EduMngCertHistDetailAction.EDU_MNG_CERT_HIST_DETAIL_INIT %>, pageId);
}

/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('eduMngCertHistDetail');
}

function goExcel()
{
	excelAction(myGrid);
}

function goDelete()
{
    getTopPage().dhtmlx.confirm('<bean:message key="MESSAGE.MSG222"/>', function(result){
	    if(result)
	    {
	        var delArray = getDeletRows(myGrid, 'isDelCheck', 'EDUUSRCERTHISTID'); 
	        //console.log(delArray);
	        if(typeof delArray == "undefined"){
	            alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
	            return;
	        }

	        eduMngCertHistListForm.strutsAction.value = '<%=EduMngCertHistListAction.LIST_DELETE%>';
	        var url = contextPath + "/eduMngCertHistList.do";
	        
	        goClose('eduMngCertHistDetail',this);
	        $.post(url,FormQueryString(eduMngCertHistListForm)+delArray , function(_data){
	            afterDelete();
	        }); 
	    }
	});
}

function afterDelete()
{
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
    goSearch();
} 
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/eduMngCertHistList">
<html:hidden property="strutsAction"/>
<html:hidden property="eduMngCertCommonDTO.eduUsrCertId"/><!-- Key -->
<html:hidden property="eduMngCertHistListDTO.eduUsrCertHistId"/><!-- Key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>