<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.rpt.rins.edit.insreseditins.action.KacInsResEditInsListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<title><bean:message key='LABEL.kacRptRinsEditList'/></title>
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
		goTabPage("kacInsResEditInsDetail");
	});
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
        kacInsResEditInsListForm.elements['insResEditInsListDTO.zpminspointId'].value = "";
        return sortColumn("kacInsResEditInsList", this, kacInsResEditInsListForm, "ZPMINSPOINTID", ind, direction);
    });
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id, callBack
}

function goSearch()
{
    if(checkValidation()) return;
    kacInsResEditInsListForm.elements['insResEditInsListDTO.zpminslistId'].value = kacInsResEditInsListForm.elements['rptRinsEditDTO.zpminslistId'].value;  // 검색시 Tab 이동Key Clear
    findGridList('Search');
}



function findGridList(sheetAction)
{
	//id에 값이 없는경우 Grid 조회를 하지않기 위해 return 한다.
// 	if (kacInsResEditInsListForm.elements['insResEditInsListDTO.zpminspointId'].value == '') return;
	
	var form = document.kacInsResEditInsListForm;	
	form.strutsAction.value = '<%=KacInsResEditInsListAction.LIST_FIND %>';
	
	var url = contextPath + "/kacInsResEditInsList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(kacInsResEditInsListForm), "zpminspointId");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_zpminslistId)
{
	kacInsResEditInsListForm.elements['insResEditInsListDTO.zpminslistId'].value = _zpminslistId;
	findGridList('ReloadRow');
	kacInsResEditInsListForm.elements['insResEditInsListDTO.zpminslistId'].value = "";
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
	var form = document.kacInsResEditInsListForm;
	 
	form.elements['insResEditInsListDTO.zpminspointId'].value = getValueById(myGrid, selectedId,'zpminspointId');
	goCommonTabPage(form, <%= KacInsResEditInsListAction.DETAIL_INIT %>, pageId);
}


/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('kacInsResEditInsDetail');
}

 
/**
 * 엑셀 다운.
 */
function goExcel()
{
	excelAction(myGrid);
} 


//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/kacInsResEditInsList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="insResEditInsListDTO.zpminspointId"/><!-- Key -->
<html:hidden property="insResEditInsListDTO.zpminslistId"/><!-- Key -->
<html:hidden property="insResEditInsListDTO.pmId"/>
<html:hidden property="insResEditInsListDTO.pmpointId"/>
<html:hidden property="insResEditInsListDTO.checkPoint"/>
<html:hidden property="insResEditInsListDTO.checkType"/>
<html:hidden property="insResEditInsListDTO.insResultId"/>
<html:hidden property="insResEditInsListDTO.pminslistId"/>
<html:hidden property="rptRinsEditDTO.zpminslistId"/>

    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           		<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>