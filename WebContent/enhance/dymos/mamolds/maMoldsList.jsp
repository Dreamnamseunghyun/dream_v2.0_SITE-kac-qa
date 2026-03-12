<%--===========================================================================
금형관리 - 목록
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.mamolds.action.MaMoldsListAction" %>
<%@ page import="enhance.dymos.mamolds.action.MaMoldsDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<head>
<!-- 금형관리 -->
<title><bean:message key="MENU.MOLDSMNG"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;

var moldEqLocDescAc;
var moldATypeAc;
var moldBTypeAc;
function loadPage() 
{
	//금형 layout에서 열때
	if(window.name=="MOLDS_MNG_POPUP"){
		if(M$('maMoldsCommonDTO.filterMoldsNo').value!=''){
			M$('maMoldsCommonDTO.filterMoldsDesc').value=M$('maMoldsCommonDTO.filterMoldsNo').value;
			valUsrDir('maMoldsCommonDTO.filterMoldsNo', 'maMoldsCommonDTO.filterMoldsDesc', 'EQSTRLOC_NO', true);
		}
	}
	initGrid();
	
	// 금형위치
 	moldEqLocDescAc = new autoC({"maMoldsCommonDTO.filterMoldsDesc":"description"});
	moldEqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo,
 	   "dir_type":"EQSTRLOC_NO"
 	   });
	moldEqLocDescAc.setTable("TACDUSRD");
	moldEqLocDescAc.setAcResultMap({
        "maMoldsCommonDTO.filterMoldsNo":"cdusrd_id"
    });
	moldEqLocDescAc.init(); 
	
	// 차종 구분
	moldATypeAc = new autoC({"maMoldsCommonDTO.filterEqMoldAtypeDesc":"description"});
	moldATypeAc.setAcConditionMap({
        	"list_type":"EQMOLD_ATYPE",
        	"is_use":"Y"
  	   });
	moldATypeAc.setTable("TACDSYSD");
	moldATypeAc.setAcResultMap({
        "maMoldsCommonDTO.filterEqMoldAtypeId":"cdsysd_no"
    });
	moldATypeAc.init();
	
	moldBTypeAc = new autoC({"maMoldsCommonDTO.filterEqMoldBtypeDesc":"description"});
	moldBTypeAc.setAcConditionMap({
        	"list_type":"EQMOLD_BTYPE",
        	"is_use":"Y"
  	   });
	moldBTypeAc.setTable("TACDSYSD");
	moldBTypeAc.setAcResultMap({
        "maMoldsCommonDTO.filterEqMoldBtypeId":"cdsysd_no"
    });
	moldBTypeAc.init();
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox");}); myGrid.init();

    setHeader(myGrid, "gridbox","goSearch"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/maMoldsList.do";

     maMoldsListForm.elements['strutsAction'].value = '<%=MaMoldsListAction.MOLDS_LIST_FIND%>';
     doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maMoldsListForm), "EQUIPID","Y");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_equipId)
{
	maMoldsListForm.elements['maMoldsCommonDTO.equipId'].value = _equipId;
	findGridList('ReloadRow');
	maMoldsListForm.elements['maMoldsCommonDTO.equipId'].value = "";
	
	if(window.name=="MOLDS_MNG_POPUP"){
		window.opener.updateLayout();
	}
}

/**
 * Filter에서 Sheet 검색을 하는 경우이다.
 */
function goSearch()
{
	maMoldsListForm.elements['maMoldsCommonDTO.equipId'].value = "";    // 검색시 Tab 이동Key Clear
	findGridList('Search');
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
    maMoldsListForm.elements['maMoldsCommonDTO.equipId'].value = getValueById(myGrid, selectedId, 'EQUIPID');

    goCommonTabPage(maMoldsListForm, <%=MaMoldsDetailAction.MOLDS_DETAIL_INIT%>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('maMoldsDetail');
}

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "maMoldsDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	maMoldsListForm.elements['maMoldsCommonDTO.equipId'].value = "";
    goCommonTabPage(maMoldsListForm, '', pageId);
}

/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	 maMoldsListForm.elements['maMoldsCommonDTO.equipId'].value = "";
	 excelServerAction("maMoldsList", maMoldsListForm );
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/maMoldsList">
<html:hidden property="strutsAction"/>
<html:hidden property="maMoldsCommonDTO.equipId"/><!-- Key -->
<html:hidden property="maMoldsCommonDTO.filterMoldsNo"/>
<html:hidden property="maMoldsCommonDTO.filterEqMoldAtype" />
<html:hidden property="maMoldsCommonDTO.filterEqMoldBtype" />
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
                       <label><bean:message key="LABEL.moldsNo"/></label>
                       <div class="input_box">
                            <html:text property="maMoldsCommonDTO.filterItemNo" tabindex="10"/>
                       </div>
                   </div>
                   <div class="field">
                       <label><bean:message key="LABEL.moldsLoc"/></label>
                       <div class="input_box">
                            <html:text property="maMoldsCommonDTO.filterMoldsDesc" tabindex="20"/>
							<p class="open_spop">
							    <a>
							        <span>조회</span>
							    </a>
							</p>
					   </div>
                   </div>
                   <div class="field">
                       <label><bean:message key="LABEL.moldsDesc"/></label>
                       <div class="input_box">
                            <html:text property="maMoldsCommonDTO.filterEquipDesc" tabindex="30"/>
                       </div>
                   </div>
					<!-- 차종 -->
					<div class="field">
						<label><bean:message key="LABEL.eqMoldAtype"/></label>
						<div class="input_box">
							<html:text property="maMoldsCommonDTO.filterEqMoldAtypeDesc" tabindex="40"/>
							<p class="open_spop"><a><span>조회</span></a></p>
						</div>
					</div>
					<!-- door  -->
					<div class="field">
						<label><bean:message key="LABEL.eqMoldBtype"/></label>
						<div class="input_box">
							<html:text property="maMoldsCommonDTO.filterEqMoldBtypeDesc" tabindex="50"/>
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