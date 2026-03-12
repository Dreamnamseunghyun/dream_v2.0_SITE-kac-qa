<%--===========================================================================

author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.asset.synt.saftyeq.action.KacAssetSyntSaftyeqAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<head>
<!--  -->
<title><bean:message key="PAGE.kacAssetSyntSaftyeqFuncInfoList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">

function loadPage() 
{
	// 설비위치 자동완성
    eqLocAc = new autoC({"kacAssetSyntSaftyeqDTO.filterEqLocDesc":"full_desc"});
    eqLocAc.setTable("TAEQLOC");
    eqLocAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
    })
    eqLocAc.setAcResultMap({
        "kacAssetSyntSaftyeqDTO.filterEqLocId":"EQLOC_ID"
    });
    eqLocAc.init();
    
    initGrid();
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
	    return sortColumn("kacAssetSyntSaftyeqFuncInfoList", this, kacAssetSyntSaftyeqForm, "", ind, direction);
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); 
	myGrid.init();
	setHeader(myGrid, "gridbox"); // grid, grid id
    
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/kacAssetSyntSaftyeqFuncInfoList.do";
    kacAssetSyntSaftyeqForm.elements['strutsAction'].value = '<%=KacAssetSyntSaftyeqAction.FUNCINFO_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(kacAssetSyntSaftyeqForm), "" , "Y");

}

function goSearch()
{
    if(checkValidation()) return;
    findGridList('Search');
}

/**
 * Excel Export
 */
function goExcel()
{
    // excelAction(myGrid);
 	excelServerAction("kacAssetSyntSaftyeqFuncInfoList", kacAssetSyntSaftyeqForm );  
}

// 기술성능기록부(개별)
function goPmPointListByOneRpt(pmId,eqLocId)
{
	openUbiReport("funcReport", "compNo="+loginUser.compNo+"&pmId="+pmId+"&eqlocId="+eqLocId);
}

//기술성능기록부(전체)
function goPmPointListTotalRpt(pmNo,equipId)
{
	openUbiReport("funcTotalReport", "compNo="+loginUser.compNo+"&pmNo="+pmNo+"&equipId="+equipId);
}

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacAssetSyntSaftyeqFuncInfoList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="currentPageId"/>
<html:hidden property="kacAssetSyntSaftyeqDTO.filterEqLocId"/>
    <!-- searchbox 박스 Line -->
    <div class="section_wrap">
        <div class="sheader_box">
            <div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
			</div>
			<div class="function_box filter not_fold">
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
                <!-- 현장명 -->
                <div class="field_long">
                    <label>현장명</label>
                    <div class="input_box">
                        <html:text property="kacAssetSyntSaftyeqDTO.filterEqLocDesc" tabindex="30"/>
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