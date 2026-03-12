<%--===========================================================================
목록
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="intf.enhance.dymos.erp.mapt.maiss.action.MaIfPtIssListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!--  -->
<title><bean:message key='MENU.PTISSINTFHIST'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;
function loadPage() 
{
	maIfPtIssListForm.elements['maIfPtIssCommonDTO.budatFrom'].value   = getMinusDay(7);
	maIfPtIssListForm.elements['maIfPtIssCommonDTO.budatTo'].value   = getToday();
	
    initGrid();
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        //goOpen();
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/maIfPtIssList.do";
    maIfPtIssListForm.elements['strutsAction'].value = '<%=MaIfPtIssListAction.EMP_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maIfPtIssListForm), "erpisssndId");
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	maIfPtIssListForm.elements['maIfPtIssCommonDTO.erpisssndId'].value = "";	// 검색시 Tab 이동Key Clear
    findGridList('Search');   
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
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maIfPtIssList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maIfPtIssCommonDTO.erpisssndId"/><!-- Key -->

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
        <div class="article_box" >
            <div class="form_box">
            	<!-- 전기일 -->
				<div class="field">
					<label><bean:message key="LABEL.budat"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="maIfPtIssCommonDTO.budatFrom" tabindex="10" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="maIfPtIssCommonDTO.budatTo" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
	               <%-- <div class="field">
		               <label><bean:message key="LABEL.empName"/></label>
	               	   <div class="input_box">
	               	   		<html:text property="maIfPtIssCommonDTO.filterEmpName" tabindex="10"/>
	               	   </div>
               	   </div>
                <div class="field">
		               <label><bean:message key="LABEL.empId"/></label>
	               	   <div class="input_box">
	               	   		<html:text property="maIfPtIssCommonDTO.filterEmpNo" tabindex="10"/>
	               	   </div>
               	   </div>
	               <div class="field">
		               <label><bean:message key="LABEL.dept"/></label>
	               	   <div class="input_box"">
	                        <html:text property="maIfPtIssCommonDTO.filterDeptDesc" tabindex="30" 
	                            onkeydown="validationKeyDown('maIfPtIssCommonDTO.filterDeptDesc', 'maIfPtIssCommonDTO.filterDeptId');"/>
	                        <p class="open_spop"><a href="javascript:lovDept('maIfPtIssCommonDTO.filterDeptId', '', 'maIfPtIssCommonDTO.filterDeptDesc');"><span>조회</span></a></p>
                       </div>
               	   </div>
                   <div class="field">
                        <label><bean:message key="LABEL.isJoin"/></label>
                        <div class="input_box">
                           <html:text property="maIfPtIssCommonDTO.filterIsJoinDesc" tabindex="30"
                                onkeydown="validationKeyDown('maIfPtIssCommonDTO.filterIsJoinDesc', 'maIfPtIssCommonDTO.filterIsJoin');"/>
                            <p class="open_spop">
                                <a href="javascript:lovTable('maIfPtIssCommonDTO.filterIsJoin', 'maIfPtIssCommonDTO.filterIsJoinDesc','YN');">
                                    <span>조회</span>
                                </a>
                            </p>
                      </div>
                   </div>               --%>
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