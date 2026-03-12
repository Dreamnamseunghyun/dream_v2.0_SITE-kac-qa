<%--===========================================================================
점검결과수정결재 - 목록
author  kane9529
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.work.rpt.rinseditrpt.action.KacRptRinsEditRptAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 근무보고(본사) -->
<title><bean:message key="PAGE.kacRptRinsEditRptList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<script language="javascript">
var myGrid;
var deptAc;
var empAc;
function loadPage() 
{
	
	setFunction();

	initGrid();
}

function setFunction()
{
	
	deptAc = new autoC({"kacRptRinsEditRptDTO.filterDeptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "kacRptRinsEditRptDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
	
    empAc = new autoC({"kacRptRinsEditRptDTO.filterEmpName":"emp_name"});
    empAc.setAcDisplay("EMP_NAME");
    empAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "kacRptRinsEditRptDTO.filterEmpId":"emp_id"
    });
    empAc.init();
    
    //근무형태
    acSysDesc("kacRptRinsEditRptDTO.filterApprStatusDesc","kacRptRinsEditRptDTO.filterApprStatus","APPR_STATUS");

}

/**
 * 그리드 초기화
 */
function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
    myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value = "";
        return sortColumn("kacRptRinsEditRptList", this, kacRptRinsEditRptForm, "zinsupdrptId", ind, direction);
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
    var url = contextPath + "/kacRptRinsEditRptList.do";
    kacRptRinsEditRptForm.elements['strutsAction'].value = '<%=KacRptRinsEditRptAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(kacRptRinsEditRptForm), "zinsupdrptId" , "Y");

}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_zinsupdrptId)
{
    kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value = _zinsupdrptId;
    findGridList('ReloadRow');
    kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value = "";
}

function goSearch()
{
    if(checkValidation()) return;
    kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value = "";  // 검색시 Tab 이동Key Clear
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
    kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value =  getValueById(myGrid, selectedId,'zinsupdrptId');  
    
    goCommonTabPage(kacRptRinsEditRptForm, <%= KacRptRinsEditRptAction.DETAIL_INIT %>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('kacRptRinsEditRptDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    var pageId  = getValueById(myGrid, selectedId,'PARAM');
    openQuickTabPage(FormQueryString(kacRptRinsEditRptForm), 'kacRptRinsEditRptDetail'); 
} 

/**
 * 생성
 */
function goCreate()
{
    createValidationCheck(myGrid, "kacRptRinsEditRptDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
    kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value = "";
    goCommonTabPage(kacRptRinsEditRptForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
	var checkedRows = myGrid.getCheckedRows(getIndexById(myGrid, 'isDelCheck')).split(",");
	var pubYn = false;
	
	var failList = new Array();
	
	for(var i = 0; checkedRows.length > i; i++)
	{
		if(getValueById(myGrid, checkedRows[i],'apprStatus')!= "W" && getValueById(myGrid, checkedRows[i],'apprStatus')!= "D")
		{
			failList.push(getValueById(myGrid, checkedRows[i],'zinsupdrptId'));
			pubYn = true;
		}
	}
	
	if(pubYn)
	{
		
		alertMessage1('결재번호( '+failList.join(', ')+' ) <bean:message key="MESSAGE.MSG0142"/>');
		return;
	}
	
	
    var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'zinsupdrptId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }

    kacRptRinsEditRptForm.strutsAction.value = '<%=KacRptRinsEditRptAction.LIST_DELETE%>';
    var url = contextPath + "/kacRptRinsEditRptList.do";
    
    $.post(url,FormQueryString(kacRptRinsEditRptForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('kacRptRinsEditRptDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

/**
 * Excel Export
 */
function goExcel()
{
    kacRptRinsEditRptForm.elements['kacRptRinsEditRptDTO.zinsupdrptId'].value = "";
 	excelServerAction("kacRptRinsEditRptList", kacRptRinsEditRptForm );  
}

/**
 * 근무보고 총괄 출력
 */
function goWorkrptprint()
{
	var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'WRKRPTHQID'); //Grid, check box column seq, pk column seq
    if(typeof selArray == "undefined"){
    alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
    return;
    }

    var selectArray = selArray.substring(1,selArray.length).split("&");
    var selectStr='';
    for(var i=0; i<selectArray.length;i++){
         selectStr +=","+selectArray[i].split("=")[1];
    
         }
	
    // 남현씨 작업후 Report명 변경하기 *********************
    openUbiReport("Z180F122", "compNo="+loginUser.compNo+"&zinsupdrptId="+selectStr.substring(1));
}

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacRptRinsEditRptList">
<html:hidden property="strutsAction"/>
<html:hidden property="kacRptRinsEditRptDTO.zinsupdrptId"/>
<html:hidden property="kacRptRinsEditRptDTO.filterEmpId"/>
<html:hidden property="kacRptRinsEditRptDTO.filterDeptId"/>
<html:hidden property="kacRptRinsEditRptDTO.filterApprStatus"/>
<html:hidden property="kacRptRinsEditRptDTO.pmKind"/>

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
			<div class="field">
				<label>일자</label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="kacRptRinsEditRptDTO.filterReqFromDate" tabindex="110" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box input_carendar">
						<html:text property="kacRptRinsEditRptDTO.filterReqToDate" tabindex="120" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
			</div>
			<div class="field">
				<label>작성자</label>
				<div class="input_box">
					<html:text property="kacRptRinsEditRptDTO.filterEmpName" tabindex="130" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			
			<div class="field">
				<label>부서</label>
				<div class="input_box">
					<html:text property="kacRptRinsEditRptDTO.filterDeptDesc" tabindex="140" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			
			<div class="field">
				<label>결재상태</label>
				<div class="input_box">
					<html:text property="kacRptRinsEditRptDTO.filterApprStatusDesc" tabindex="140" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>

            <!-- 결재번호 -->
            <div class="field">
                <label><bean:message key="LABEL.apprNo"/></label>
                <div class="input_box">
                    <html:text property="kacRptRinsEditRptDTO.filterApprNo" tabindex="80"/>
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