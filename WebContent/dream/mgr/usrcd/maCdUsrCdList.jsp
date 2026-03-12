<%--===========================================================================
사용자코드관리 - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="common.tree.action.TreeAction"%>
<%@ page import="dream.mgr.usrcd.action.MaCdUsrCdListAction"%>
<%@ page import="dream.mgr.usrcd.action.MaCdUsrCdDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html> 
<head>
<!-- 사용자코드 -->
<title><bean:message key='TAB.maCdUsrCdList' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="adminPage">

<script language="javascript">// 저장 시 수행되는 action
<!--//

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
        goTabPage("maCdUsrCdDetail");
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id, callBack
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	findGridList('Search');
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
 function findGridList(sheetAction)
 {
     //listType 값이 없는경우 Grid 조회를 하지않기 위해 return 한다.
     if (maCdUsrCdListForm.elements['maCdUsrCommonDTO.cdUsrmId'].value == '') return;
     
     var form = document.maCdUsrCdListForm;    
     form.strutsAction.value = '<%=MaCdUsrCdListAction.CDUSR_CD_FINDSHEET%>';
     
     var url = contextPath + "/maCdUsrCdList.do";
     doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maCdUsrCdListForm), "CDUSRDID");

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
	var form = document.maCdUsrCdListForm;
	 
	form.elements['maCdUsrCommonDTO.cdUsrdId'].value = getValueById(myGrid, selectedId, 'cdUsrdId');
	goCommonTabPage(form, <%= MaCdUsrCdDetailAction.CDUSR_CD_DETAIL_INIT %>, pageId);
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_cdUsrdId)
{
	maCdUsrCdListForm.elements['maCdUsrCommonDTO.cdUsrdId'].value = _cdUsrdId;
	findGridList('ReloadRow');
	maCdUsrCdListForm.elements['maCdUsrCommonDTO.cdUsrdId'].value = "";
}
/**
 * 상세열기
 */
function goOpen()
{
    goTabPage('maCdUsrCdDetail');
}

function goOpenAction()
{
    var tempStrutsAction = maCdUsrCdListForm.elements['strutsAction'].value;
    maCdUsrCdListForm.elements['strutsAction'].value = '<%= MaCdUsrCdDetailAction.CDUSR_CD_DETAIL_INIT %>';
    openQuickTabPage(FormQueryString(maCdUsrCdListForm),'maCdUsrCdDetail');
    maCdUsrCdListForm.elements['strutsAction'].value = tempStrutsAction;
}

/**
 * Popup 생성
 */
function goCreate()
{
    //수정중 확인
    if(checkIsUpdate(document)) return;

    //이미 신규생성 페이지가 열려 있다면... confirm
    if(!ckCreate('maCdUsrCdDetail', this))
    {
        myGrid.addRow("","",0);
    }
    
    maCdUsrCdListForm.elements['maCdUsrCommonDTO.cdUsrdId'].value = "";
    goCommonTabPage(maCdUsrCdListForm, '', "maCdUsrCdDetail");
}

/**
 * 삭제
 */
function goDelete()
{
	var delArray = getDeletRows(myGrid, 'isDelCheck', 'cdUsrdId'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    maCdUsrCdListForm.strutsAction.value = '<%=MaCdUsrCdListAction.CDUSR_CD_GRID_DELETE%>';
    var url = contextPath + "/maCdUsrCdList.do";
    
    $.post(url,FormQueryString(maCdUsrCdListForm)+delArray , function(_data){
        afterDelete();
    });
 }

function afterDelete()
{
    goClose('maCdUsrCdDetail');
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

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

<html:form action="/maCdUsrCdList" >
<html:hidden property="strutsAction"/>
<html:hidden property="maCdUsrCommonDTO.compNo" />
<html:hidden property="maCdUsrCommonDTO.cdUsrmId" />
<html:hidden property="maCdUsrCommonDTO.cdUsrdId" />

<!-- Start Detail Grid -->
    <div class="article_box" id="listBox">
       <div class="grid_area">
           <div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
       </div>
    </div> 
</html:form>
            
</body>
</html:html>
