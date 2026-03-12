<%--===========================================================================
교육부서 Popup
author  hyosung
version $Id: lovEduMngTchList.jsp,v 1.1 2016/02/18 09:12:01 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ page import="enhance.kac.edu.mng.tch.action.LovEduMngTchListAction"%>
<html>
<head>
<!-- 교관LOV -->
<title><bean:message key="LABEL.eduTch"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- ########## page 상단 공통 : 모든 페이지 적용 ########## --> 

<script language="javascript">
<!--//

var eduDeptAc;
var myGrid;

function loadPage() 
{
    //부서
    eduDeptAc = new autoC({"lovEduMngTchListDTO.deptDesc":"description"});
    eduDeptAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduDeptAc.setTable("TADEPT");
    eduDeptAc.setAcResultMap({
        "lovEduMngTchListDTO.deptId":"dept_id"
    });
    eduDeptAc.init();
	
	initGrid();
}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowDblClicked",function(rowId, columnId){
		goConfirm();
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();
	setHeader(myGrid, "gridbox", "goSearch", "lovEduMngTchList"); // grid, grid id
}

function findGridList(sheetAction)
{
	var url = contextPath + "/lovEduMngTchList.do";
	lovEduMngTchListForm.elements['strutsAction'].value = '<%=LovEduMngTchListAction.LOV_EDU_AC_FIND%>';
	
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(lovEduMngTchListForm),"EDUTCHID");
}


function goSelect(){
	goConfirm();
}

function goConfirm()
{	
	setAcValue(myGrid, "EDUTCHID");
}

/**
 * 검색
 */
function goSearch()
{
	findGridList('Search');
}

function goClose()
{
	closeLayerPopup(this);
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<!-- searchbox 박스 Line -->
	<html:form action="/lovEduMngTchList" >
	<html:hidden property="lovEduMngTchListDTO.eduTchId"/>
	<html:hidden property="lovEduMngTchListDTO.deptId"/>
	<html:hidden property="currentPageId"/>
	<html:hidden property="keyCode" /><html:hidden property="chName" />
	<html:hidden property="resultCol" /><html:hidden property="multiSelect"/>
	<html:hidden property="codeType" />
	<html:hidden property="param" />
	<html:hidden property="label" />
	<html:hidden property="title" />
		
		<html:hidden property="strutsAction" />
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
					<div class="b_line"></div> 
					<div class="fb_group1">
						 
					</div>
				</div>
			</div><!--sheader_box end-->
			<div class="article_box">
				<div class="form_box">
					<!-- 교관 -->
					<div class="field">
						<label><bean:message key="LABEL.eduTch"/></label>
						<div class="input_box">
							<html:text property="lovEduMngTchListDTO.empName" tabindex="10"/>
						</div>
					</div>
			    	<!--  부서 -->
			    	<div class="field">
		          		<label><bean:message key="LABEL.dept"/></label>
		          		<div class="input_box">
		              		<html:text property="lovEduMngTchListDTO.deptDesc" tabindex="20"/>
		              		<p class="open_spop"><a><span>조회</span></a></p>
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
					<div class="b_line"></div> 
					<div class="fb_group1">
						 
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