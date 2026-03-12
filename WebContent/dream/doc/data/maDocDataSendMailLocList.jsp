<%--===========================================================================
메일발송현장 - 목록
author  nhkim8548
version $Id: maDocDataSendMailLocList.jsp, v1.1 2018/09/28 16:45:27 nhkim8548 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="common.tree.action.TreeAction" %>
<%@ page import="dream.doc.data.action.MaDocDataSendMailLocListAction" %>
<%@ page import="dream.doc.data.action.MaDocDataSendMailLocDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%
    User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 메일발송현장 -->
<title><bean:message key='MENU.SENDMAILLOC'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
 
<script language="javascript">
//그리드명
var myGrid;

function loadPage() 
{
    initGrid();
}

/**
 * 그리드 초기화
 */
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	myGrid.setDateFormat("%Y-%m-%d");

	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goOpen();
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();
 
	setHeader(myGrid, "gridbox"); // grid, grid id
}

function goSearch()
{
	findGridList('Search');
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/maDocDataSendMailLocList.do";
    maDocDataSendMailLocListForm.elements['strutsAction'].value = '<%=MaDocDataSendMailLocListAction.SENDMAIL_LOC_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maDocDataSendMailLocListForm), "DOCCNTRMAILID");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_docCntrMailId)
{
	maDocDataSendMailLocListForm.elements['maDocDataSendMailLocListDTO.docCntrMailId'].value = _docCntrMailId;
	findGridList('ReloadRow');
	maDocDataSendMailLocListForm.elements['maDocDataSendMailLocListDTO.docCntrMailId'].value = "";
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
	maDocDataSendMailLocListForm.elements['maDocDataSendMailLocListDTO.docCntrMailId'].value = getValueById(myGrid, selectedId,'DOCCNTRMAILID');
	goCommonTabPage(maDocDataSendMailLocListForm, <%=MaDocDataSendMailLocDetailAction.SENDMAIL_LOC_DETAIL_INIT%>, "maDocDataSendMailLocDetail");
}

/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('maDocDataSendMailLocDetail');
}

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "maDocDataSendMailLocDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	maDocDataSendMailLocListForm.elements['maDocDataSendMailLocListDTO.docCntrMailId'].value = "";
	goCommonTabPage(maDocDataSendMailLocListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'DOCCNTRMAILID'); //Grid, check box column seq, pk column seq
	// 체크가 없을 경우 return
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	 
	maDocDataSendMailLocListForm.strutsAction.value = '<%=MaDocDataSendMailLocListAction.SENDMAIL_LOC_LIST_DELETE%>';
	var url = contextPath + "/maDocDataSendMailLocList.do";
	
	$.post(url,FormQueryString(maDocDataSendMailLocListForm)+delArray , function(_data){
    	afterDelete();
    });
}
  

function afterDelete()
{
 	goClose('maDocDataSendMailLocDetail', this);
	//goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}
/**
 * Excel Export
 */
function goExcel()
{
	excelAction(myGrid);
}
</script>

</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maDocDataSendMailLocList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maDocCntrCdCommonDTO.docCntrId" />
<html:hidden property="maDocDataSendMailLocListDTO.docCntrId"/>
<html:hidden property="maDocDataSendMailLocListDTO.docCntrMailId"/>
    <!-- searchbox 박스 Line -->
    <div class="section_wrap">
		<div class="sheader_box hideFilter">
	    	<div class="stitle_box"><bean:message key="LABEL.List"/></div>
	        <div class="function_box list">
	        	<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;"></div>
				</div>
				<div class="fb_group2"></div>
				<div class="b_line"></div> 
				<div class="fb_group1"></div>
	        </div>
	    </div><!--sheader_box end-->
	    <div class="article_box" >
        	<div class="grid_area">
            	<div id="gridbox" style="width:100%; height:270px; background-color:white;"></div>
            </div>
	 	</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>