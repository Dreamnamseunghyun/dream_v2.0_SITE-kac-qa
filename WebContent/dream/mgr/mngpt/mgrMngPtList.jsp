<%--===========================================================================
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.mgr.mngpt.action.MgrMngPtListAction"%> 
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
<title><bean:message key="MENU.MGRMNGPT"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var oriGrid;
var copyGrid;
/** 자동완성 변수 */

function loadPage() 
{
    initOriGrid();	
    initCopyGrid();	
    
    acSysDesc("mgrMngPtCommonDTO.filterOriTableTypeDesc","mgrMngPtCommonDTO.filterOriTableType","TABLE_TYPE",true);
}
 
function initOriGrid()
{
	oriGrid = new dhtmlXGridObject('origridbox');
	oriGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	oriGrid.enableSmartRendering(true,500);
    oriGrid.attachEvent("onRowSelect",function(rowId, columnId){
    	var oriTableType = oriGrid.cells(rowId, oriGrid.getColIndexById("ORITABLETYPE")).getValue();
    	mgrMngPtListForm.elements['mgrMngPtCommonDTO.selectOriTableType'].value = oriTableType;
    	findCopyGridList('Search');
    });
	oriGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"origridbox")}); oriGrid.init();
    setHeader(oriGrid, "origridbox");

}

function initCopyGrid()
{
    copyGrid = new dhtmlXGridObject('copygridbox');
    copyGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    copyGrid.enableSmartRendering(true,500);
    copyGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"copygridbox")}); copyGrid.init();
    setHeader(copyGrid, "copygridbox"); // grid, grid id
}

function findOriGridList(sheetAction)
{
    var url = contextPath + "/mgrMngPtList.do";
    mgrMngPtListForm.elements['strutsAction'].value = '<%=MgrMngPtListAction.MNGPT_ORI_FIND%>';
    doGridAction(sheetAction, oriGrid, "origridbox", url, FormQueryString(mgrMngPtListForm), "ORITABLEID","Y");
}

function findCopyGridList(sheetAction)
{
    var url = contextPath + "/mgrMngPtList.do";
    mgrMngPtListForm.elements['strutsAction'].value = '<%=MgrMngPtListAction.MNGPT_COPY_FIND%>';
    doGridAction(sheetAction, copyGrid, "copygridbox", url, FormQueryString(mgrMngPtListForm), "COPYTABLEID","Y");
}

function goSearch()
{
	mgrMngPtListForm.elements['mgrMngPtCommonDTO.oriTableId'].value = "";
	mgrMngPtListForm.elements['mgrMngPtCommonDTO.copyTableId'].value = "";
	mgrMngPtListForm.elements['mgrMngPtCommonDTO.selectOriTableType'].value = "";
	mgrMngPtListForm.elements['mgrMngPtCommonDTO.checkOriTableType'].value = "";
	mgrMngPtListForm.elements['mgrMngPtCommonDTO.checkOriYyyy'].value = "";
	mgrMngPtListForm.elements['mgrMngPtCommonDTO.checkCopyTableVersion'].value = "";
	mgrMngPtListForm.elements['mgrMngPtCommonDTO.checkCopyTableType'].value = "";
	findOriGridList('Search');
	
	copyGrid.clearAll();
	
	//var oriTableType = oriGrid.cells(1, oriGrid.getColIndexById("ORITABLETYPE")).getValue();
	//mgrMngPtListForm.elements['mgrMngPtCommonDTO.selectOriTableType'].value = oriTableType;
	//findCopyGridList('Search');
}

function goCopymngpt()
{
	if(getCheckedRows(oriGrid, 'isDelCheck').length > 1)
	{
		alertMessage1('업무명을 1건만 선택하세요.');
		return;
	}
	else if(getCheckedRows(oriGrid, 'isDelCheck').length < 1)
	{
		alertMessage1('업무명을 1건 선택하세요.');
		return;
	}
	else if(getCheckedRows(copyGrid, 'isDelCheck').length > 1)
	{
		alertMessage1('이동 될 위치를 1건만 선택하세요.');
		return;
	}
	else if(getCheckedRows(copyGrid, 'isDelCheck').length < 1)
	{
		alertMessage1('이동 될 위치를 1건 선택하세요.');
		return;
	}
	else
	{
		/*
		var checkRows = getCheckedRows(oriGrid, 'isDelCheck');
		console.log('1');
		alert(getValueById(oriGrid, checkRows[0], 'ORITABLETYPE'));
		alert(getValueById(oriGrid, checkRows[0], 'YYYY'));
		console.log('2');
		
	    var delArray = getSelectedRows(oriGrid, 'isDelCheck', 'oriTableType', 'yyyy');
	    console.log(delArray);
		*/
		
	    var oriTableType = getSelectedRowsVal(oriGrid, 'ISDELCHECK', 'oriTableType');
	    var oriYyyy = getSelectedRowsVal(oriGrid, 'ISDELCHECK', 'yyyy');
	    var copyTableVersion = getSelectedRowsVal(copyGrid, 'ISDELCHECK', 'copyTableVersion');
	    var copyTableType = getSelectedRowsVal(copyGrid, 'ISDELCHECK', 'copyTableType');
	    
	    if(oriYyyy == getYear())
    	{
	    	alertMessage1('현재 연도의 데이터는 이동 할 수 없습니다.');
	    	return;
    	}
	    else
    	{
		    mgrMngPtListForm.elements['mgrMngPtCommonDTO.checkOriTableType'].value = oriTableType;
		    mgrMngPtListForm.elements['mgrMngPtCommonDTO.checkOriYyyy'].value = oriYyyy;
		    mgrMngPtListForm.elements['mgrMngPtCommonDTO.checkCopyTableVersion'].value = copyTableVersion;
		    mgrMngPtListForm.elements['mgrMngPtCommonDTO.checkCopyTableType'].value = copyTableType;
		    
		    /*
		    var moveData = 
					    	"&mgrMngPtCommonDTO.checkOriTableType=" + oriTableType
					    	+ "&mgrMngPtCommonDTO.checkOriYyyy=" + oriYyyy
					    	+ "&mgrMngPtCommonDTO.checkCopyTableVersion=" + copyTableVersion
					    	+ "&mgrMngPtCommonDTO.checkCopyTableType=" + copyTableType
					    	;
		    
		    console.log(moveData);
			*/
			
		    mgrMngPtListForm.elements['strutsAction'].value = '<%=MgrMngPtListAction.MNGPT_COPY_MOVE%>';
		    var url = contextPath + "/mgrMngPtList.do";
		    
		    setModal("데이터 이동 중입니다.");
	
		    $.post(url,FormQueryString(mgrMngPtListForm) , function(_data){
		        afterCopymngpt();
		    });
    	}
	}
}

function afterCopymngpt()
{
	closeModal();
	alertMessage1("파티션이동 완료");
	goSearch();
}

function goDelete()
{
	if(getCheckedRows(copyGrid, 'isDelCheck').length > 1)
	{
		alertMessage1('이동 될 위치를 1건만 선택하세요.');
		return;
	}
	else if(getCheckedRows(copyGrid, 'isDelCheck').length < 1)
	{
		alertMessage1('이동 될 위치를 1건 선택하세요.');
		return;
	}
	else
	{
	    var oriTableType = getSelectedRowsVal(oriGrid, 'ISDELCHECK', 'oriTableType');
	    var oriYyyy = getSelectedRowsVal(oriGrid, 'ISDELCHECK', 'yyyy');
	    var copyTableVersion = getSelectedRowsVal(copyGrid, 'ISDELCHECK', 'copyTableVersion');
	    var copyTableType = getSelectedRowsVal(copyGrid, 'ISDELCHECK', 'copyTableType');
	    
	    mgrMngPtListForm.elements['mgrMngPtCommonDTO.checkOriTableType'].value = oriTableType;
	    mgrMngPtListForm.elements['mgrMngPtCommonDTO.checkOriYyyy'].value = oriYyyy;
	    mgrMngPtListForm.elements['mgrMngPtCommonDTO.checkCopyTableVersion'].value = copyTableVersion;
	    mgrMngPtListForm.elements['mgrMngPtCommonDTO.checkCopyTableType'].value = copyTableType;
	    
	    mgrMngPtListForm.elements['strutsAction'].value = '<%=MgrMngPtListAction.MNGPT_COPY_DELETE%>';
	    var url = contextPath + "/mgrMngPtList.do";

	    setModal("데이터 삭제 중입니다.");
	    
	    $.post(url,FormQueryString(mgrMngPtListForm) , function(_data){
	        afterDelete();
	    });
	}
}

function afterDelete()
{
	closeModal();
	alertMessage1("데이터삭제 완료");
	goSearch();
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/mgrMngPtList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="mgrMngPtCommonDTO.filterOriTableDesc"/>
<html:hidden property="mgrMngPtCommonDTO.filterYear"/>
<html:hidden property="mgrMngPtCommonDTO.filterOriTableType"/>
<html:hidden property="mgrMngPtCommonDTO.oriTableId"/>
<html:hidden property="mgrMngPtCommonDTO.copyTableId"/>
<html:hidden property="mgrMngPtCommonDTO.selectOriTableType"/>
<html:hidden property="mgrMngPtCommonDTO.checkOriTableType"/>
<html:hidden property="mgrMngPtCommonDTO.checkOriYyyy"/>
<html:hidden property="mgrMngPtCommonDTO.checkCopyTableVersion"/>
<html:hidden property="mgrMngPtCommonDTO.checkCopyTableType"/>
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
	             <div class="field">
	                 <label><bean:message key="LABEL.practiceDesc"/></label>
	                 <div class="input_box">
	                     <html:text property="mgrMngPtCommonDTO.filterOriTableTypeDesc" tabindex="10"/>
	                 </div> 
	             </div>
	             <div class="field">
	                 <label><bean:message key="LABEL.dataCnt"/></label>
	                 <div class="input_box">
	                     <html:text property="mgrMngPtCommonDTO.filterDataCnt" tabindex="20"/>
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
			<div  style="width: 50%; float: left;">
				<div class="grid_area">
					<div id="origridbox" style="width:100%; height:270px; background-color:white;"></div>
	            </div>
            </div>
            <div  style="width: 50%; float: right;">
				<div class="grid_area">
					<div id="copygridbox" style="width:100%; height:270px; background-color:white;"></div>
	            </div>
	        </div>
        </div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>