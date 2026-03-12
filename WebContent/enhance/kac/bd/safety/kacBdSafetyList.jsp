<%--===========================================================================
안전컨설팅
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.bd.safety.action.KacBdSafetyListAction"%> 
<%@ page import="enhance.kac.bd.safety.action.KacBdSafetyDetailAction"%>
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
<!-- 안전컨설팅  -->
<title><bean:message key="MENU.SAFETYCONSULT"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;
/** 자동완성 변수 */
var deptAc;
var consltUsrAc;

function loadPage() 
{
	
    initGrid();	
	
	//부서명
	deptAc = new autoC({"kacBdSafetyCommonDTO.filterDeptName":"description"});
	deptAc.setAcConditionMap({
		"comp_no":loginUser.compNo
	   });
	deptAc.setTable("TADEPT");
	deptAc.setAcResultMap({
	    "kacBdSafetyCommonDTO.filterDeptId":"dept_id"
	});
	deptAc.init();
	//============================================================================
	//생성자
    consltUsrAc = new autoC({"kacBdSafetyCommonDTO.filterAttempName":"description"});
    consltUsrAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    consltUsrAc.setTable("TAEMP");
    consltUsrAc.setAcResultMap({
        "kacBdSafetyCommonDTO.filterAttempId":"emp_id"
        ,"kacBdSafetyCommonDTO.filterAttempName":"emp_name"
    });
    consltUsrAc.init();
		
    
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
    /* myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	kacBdSafetyListForm.elements['kacBdSafetyCommonDTO.safeConsltId'].value = "";
        return sortColumn("kacBdSafetyList", this, kacBdSafetyListForm, "safeConsltId)", ind, direction);
    }); */
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id

    
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/kacBdSafetyList.do";

    kacBdSafetyListForm.elements['strutsAction'].value = '<%=KacBdSafetyListAction.BD_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(kacBdSafetyListForm), "safeConsltId","Y");
    
}

/**
 * Filter에서 Sheet 검색을 하는 경우이다.
 */
function goSearch()
{
	kacBdSafetyListForm.elements['kacBdSafetyCommonDTO.safeConsltId'].value = "";     // 검색시 Tab 이동Key Clear
	findGridList('Search');
}
function findGridRow(safeConsltId)
{
	kacBdSafetyListForm.elements['kacBdSafetyCommonDTO.safeConsltId'].value 	= safeConsltId;
	findGridList('ReloadRow');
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
    kacBdSafetyListForm.elements['kacBdSafetyCommonDTO.safeConsltId'].value = getValueById(myGrid, selectedId, 'safeConsltId');
    goCommonTabPage(kacBdSafetyListForm, <%=KacBdSafetyDetailAction.BD_DETAIL_INIT%>, pageId);
    kacBdSafetyListForm.elements['kacBdSafetyCommonDTO.safeConsltId'].value = '';
    
}

/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('kacBdSafetyDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    kacBdSafetyListForm.elements['kacBdSafetyCommonDTO.safeConsltId'].value = getValueById(myGrid, selectedId, 'safeConsltId');
    kacBdSafetyListForm.elements['strutsAction'].value = '<%=KacBdSafetyDetailAction.BD_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(kacBdSafetyListForm), "kacBdSafetyDetail"); 
} 


/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "kacBdSafetyDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	kacBdSafetyListForm.elements['kacBdSafetyCommonDTO.safeConsltId'].value = "";
	
    goCommonTabPage(kacBdSafetyListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'safeConsltId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    kacBdSafetyListForm.strutsAction.value = '<%=KacBdSafetyListAction.BD_LIST_DELETE%>';
    var url = contextPath + "/kacBdSafetyList.do";

    $.post(url,FormQueryString(kacBdSafetyListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('kacBdSafetyDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}
/**
 * Excel Export
 */
function goExcel()
{
	kacBdSafetyListForm.elements['kacBdSafetyCommonDTO.safeConsltId'].value = "";
    excelServerAction("kacBdSafetyList", kacBdSafetyListForm );
}


//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacBdSafetyList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="kacBdSafetyCommonDTO.safeConsltId"/>
<html:hidden property="kacBdSafetyCommonDTO.filterDeptId"/>
<html:hidden property="kacBdSafetyCommonDTO.filterAttempId"/>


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
	                 <!--  제 목 -->
                    <div class="field">
                        <label><bean:message key="LABEL.title"/></label>
                        <div class="input_box">
                            <html:text property="kacBdSafetyCommonDTO.filterDescription" tabindex="10"/>
                        </div>
                    </div>
	                <!-- 부서  -->
                    <div class="field">
                        <label><bean:message key="LABEL.dept"/></label>
                        <div class="input_box">
                            <html:text property="kacBdSafetyCommonDTO.filterDeptName" tabindex="15"/>
                            <p class="open_spop">
                                <a>
                                    <span>조회</span>
                                </a>
                            </p>
                        </div>
                    </div>
	                <!-- 수행자 -->
                    <div class="field">
                        <label><bean:message key="LABEL.safeConsltUsr"/></label>
                        <div class="input_box">
                            <html:text property="kacBdSafetyCommonDTO.filterAttempName" tabindex="20"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div>
                    </div>
	 
					 <!-- 일자 -->
                    <div class="field">
                        <label><bean:message key="LABEL.date"/></label>
                        <div class="calendar_wrap">
                            <div class="input_box input_carendar">
                                <html:text property="kacBdSafetyCommonDTO.filterStartDate" tabindex="90" />
                                <p class="open_calendar"><span>날짜</span></p>
                            </div>
                            <div class="input_box input_carendar">
                                <html:text property="kacBdSafetyCommonDTO.filterEndDate" tabindex="95" />
                                <p class="open_calendar"><span>날짜</span></p>
                            </div>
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