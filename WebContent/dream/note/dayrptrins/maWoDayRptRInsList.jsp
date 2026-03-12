<%--===========================================================================
 - 목록
author  kim21017
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.note.dayrpt.action.MaWoDayRptListAction" %>
<%@ page import="dream.note.dayrpt.action.MaWoDayRptDetailAction" %>
<%@ page import="common.util.CommonUtil"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%
    User loginUser = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 업무일지 -->
<title><bean:message key='MENU.RINSDAYRPT'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;
var mainMngAc;
var deptAc;
var eqLocDescAc;
var eqCtgTypeAc;
var eqTypeAc;
var workKindAc;

function loadPage() 
{
	maWoDayRptListForm.elements['maWoDayRptCommonDTO.workKindGrp'].value = "RINS";
	
	maWoDayRptListForm.elements['maWoDayRptCommonDTO.filterStartDate'].value = getMinusDay(7);
    maWoDayRptListForm.elements['maWoDayRptCommonDTO.filterEndDate'].value   = getToday();
    
	//부서
	maWoDayRptListForm.elements['maWoDayRptCommonDTO.filterDeptId'].value    = loginUser.deptId;
	maWoDayRptListForm.elements['maWoDayRptCommonDTO.filterDeptDesc'].value  = loginUser.deptDesc;
    
//     if(loginUser.eqLocId!='null'){
//     	maWoDayRptListForm.elements['maWoDayRptCommonDTO.filterEqLocId'].value = loginUser.eqLocId;
//     	maWoDayRptListForm.elements['maWoDayRptCommonDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
// 	}
    
    initGrid();
    
    
    /**작성자  */
    mainMngAc = new autoC({"maWoDayRptCommonDTO.filterEmpDesc":"emp_name"});
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "maWoDayRptCommonDTO.filterEmpId":"emp_id"
    });
    mainMngAc.init();
    
    /** 부서명  */
    deptAc = new autoC({"maWoDayRptCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "maWoDayRptCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    //설비위치
//     eqLocDescAc = new autoC({"maWoDayRptCommonDTO.filterEqLocDesc":"full_desc"});
//     eqLocDescAc.setAcConditionMap({
//        "comp_no":loginUser.compNo
//        });
//     eqLocDescAc.setTable("TAEQLOC");
//     eqLocDescAc.setAcResultMap({
//         "maWoDayRptCommonDTO.filterEqLocId":"eqloc_id"
//     });
//     eqLocDescAc.init();
    //종류
    eqTypeAc = new autoC({"maWoDayRptCommonDTO.filterEqCtgDesc":"full_desc"});
    eqTypeAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       });
    eqTypeAc.setTable("TAEQCTG");
    eqTypeAc.setAcResultMap({
        "maWoDayRptCommonDTO.filterEqCtgId":"eqctg_id"
    });
    eqTypeAc.init();
    
    workKindAc = new autoC({"maWoDayRptCommonDTO.filterWorkKindDesc":"description"});
    workKindAc.setAcConditionMap({
    	"is_use":"Y",
    	"list_type":"WORK_KIND"
  	   });
    workKindAc.setAcDConditionMap({
    	"param1":"maWoDayRptCommonDTO.workKindGrp"
  	   });
    workKindAc.setTable("TACDSYSD");
    workKindAc.setAcResultMap({
        "maWoDayRptCommonDTO.filterWorkKindId":"cdsysd_no"
    });
    workKindAc.setKeyName("maWoDayRptCommonDTO.filterWorkKindId");
    workKindAc.init();
    
    /**작업종류*/
    acSysDesc("maWoDayRptCommonDTO.filterWoTypeDesc","maWoDayRptCommonDTO.filterWoTypeId","WO_TYPE");
    /**결재구분*/
    acSysDesc("maWoDayRptCommonDTO.filterWrkdayrptTypeDesc","maWoDayRptCommonDTO.filterWrkdayrptTypeId","WRKDAYRPT_TYPE", true);
    /**구분*/
    acSysDesc("maWoDayRptCommonDTO.filterWrkdayrptStatusDesc","maWoDayRptCommonDTO.filterWrkdayrptStatusId","WRKDAYRPT_STATUS", true);
}


/*작업종류 선택후 실행*/
function afterAutoCmpt(code)
{
    if(code=="maWoDayRptCommonDTO.filterWoTypeDesc")
    {
        var listType2 = maWoDayRptListForm.elements['maWoDayRptCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("maWoDayRptCommonDTO.filterPmTypeDesc","maWoDayRptCommonDTO.filterPmTypeId",listType2);
    }
}


/*작업종류 선택후 실행*/
function afterSetValue(lovType)
{
    if(lovType=="WO_TYPE")
    {
        var listType2 = maWoDayRptListForm.elements['maWoDayRptCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("maWoDayRptCommonDTO.filterPmTypeDesc","maWoDayRptCommonDTO.filterPmTypeId",listType2);
    }
}



function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goOpen();
	});
	myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
		maWoDayRptListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = "";
		return sortColumn("maWoDayRptRInsList", this, maWoDayRptListForm, "WRKDAYRPTID", ind, direction);
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox", "goSearch"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/maWoDayRptRInsList.do";

    maWoDayRptListForm.elements['strutsAction'].value = '<%=MaWoDayRptListAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maWoDayRptListForm), "wrkDayRptId","Y");
    
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_wrkDayRptId)
{
	maWoDayRptListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = _wrkDayRptId;
	findGridList('ReloadRow');
	maWoDayRptListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = "";
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	if(checkValidation()) return;
	
	maWoDayRptListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = "";	// 검색시 Tab 이동Key Clear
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
	var form = document.maWoDayRptListForm;
	 
	form.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = getValueById(myGrid, selectedId, 'WRKDAYRPTID');
	goCommonTabPage(form, <%= MaWoDayRptDetailAction.DETAIL_INIT %>, pageId);
}

/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('maWoDayRptRInsDetail');	
}
 
/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "maWoDayRptRInsDetail" , "goCreateAction");
}


function goCreateAction(pageId)
{
	maWoDayRptListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = "";
	goCommonTabPage(maWoDayRptListForm, '', pageId);
}

/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	maWoDayRptListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value = "";
    excelServerAction("maWoDayRptRInsList", maWoDayRptListForm );  
}

/**
 * 삭제
 */
function goDelete(){
	var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'WRKDAYRPTSTATUSID');
	
 	var selSplit = paramSelSplit(selArray);
	 	
 	for(var i=0; i<selSplit.length; i++)
 	{
 		if(selSplit[i] == "R" || selSplit[i] == "P" || selSplit[i] == "C" || selSplit[i] == "D")
 		{
 			alertMessage1("결재중이거나 결재완료한 내용이 있습니다.");
 			return;
 		} else {
 			var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'WRKDAYRPTID'); //Grid, check box column seq, pk column seq
 			
 			if(typeof delArray == "undefined"){
 				alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
 				return;
 			}
 			
 			maWoDayRptListForm.strutsAction.value = '<%=MaWoDayRptListAction.LIST_DELETE%>';
 			var url = contextPath + "/maWoDayRptRInsList.do";
 			$.post(url,FormQueryString(maWoDayRptListForm)+delArray , function(_data){
 		    	afterDelete();
 		    });
 		}
 	}
}

function afterDelete(){
	goClose('maWoDayRptRInsDetail');
 	//goSearch();
 	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
 }
 

/**
 * goBDREPORT
 */
 function goBdreport(){
     //goPrint();
     var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'WRKDAYRPTID'); //Grid, check box column seq, pk column seq
     if(typeof selArray == "undefined"){
         alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
         return;
     }
     
     var selectArray = selArray.substring(1,selArray.length).split("&");
     var selectStr='';
     for(var i=0; i<selectArray.length;i++){
         selectStr +=","+selectArray[i].split("=")[1];
     }
     
      
     openUbiReport("woDayRpt", "compNo="+loginUser.compNo+"&wrkDayRptId="+selectStr);
 }
 
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maWoDayRptRInsList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maWoDayRptCommonDTO.wrkDayRptId"/><!-- Key -->
<html:hidden property="maWoDayRptCommonDTO.filterEmpId"/>
<html:hidden property="maWoDayRptCommonDTO.filterDeptId"/>
<html:hidden property="maWoDayRptCommonDTO.filterEqLocId"/>
<html:hidden property="maWoDayRptCommonDTO.filterEqLocDesc"/>
<html:hidden property="maWoDayRptCommonDTO.filterEqCtgId"/>
<html:hidden property="maWoDayRptCommonDTO.filterWoTypeId"/>
<html:hidden property="maWoDayRptCommonDTO.filterPmTypeId"/>
<html:hidden property="maWoDayRptCommonDTO.filterWorkKindId"/>
<html:hidden property="maWoDayRptCommonDTO.filterWrkdayrptTypeId"/>
<html:hidden property="maWoDayRptCommonDTO.filterWrkdayrptStatusId"/>
<html:hidden property="maWoDayRptCommonDTO.workKindGrp"/>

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
				<!-- 일자 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.date"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="maWoDayRptCommonDTO.filterStartDate" tabindex="10" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="maWoDayRptCommonDTO.filterEndDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 작성일자 -->
				<div class="field">
					<label><bean:message key="LABEL.updDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="maWoDayRptCommonDTO.wrkDateFrom" tabindex="24" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="maWoDayRptCommonDTO.wrkDateTo" tabindex="28" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 작성자 -->
				<div class="field">
					<label><bean:message key="LABEL.writeBy"/></label>
					<div class="input_box">
						<html:text property="maWoDayRptCommonDTO.filterEmpDesc" tabindex="30"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="maWoDayRptCommonDTO.filterDeptDesc" tabindex="40"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 결재구분  -->
                <div class="field">
                    <label><bean:message key="LABEL.apprusrAction"/></label>
                    <div class="input_box">
                        <html:text property="maWoDayRptCommonDTO.filterWrkdayrptTypeDesc" tabindex="35"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 구분  -->
                <div class="field">
                    <label><bean:message key="LABEL.separation"/></label>
                    <div class="input_box">
                        <html:text property="maWoDayRptCommonDTO.filterWrkdayrptStatusDesc" tabindex="35"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
				<!-- 결재번호 -->
				<div class="field">
					<label><bean:message key="LABEL.apprNo"/></label>
					<div class="input_box">
						<html:text property="maWoDayRptCommonDTO.filterApprNo" tabindex="55"/>
					</div>
				</div>
				<!-- 결재요청번호 -->
				<div class="field">
					<label><bean:message key="LABEL.appReqNo"/></label>
					<div class="input_box">
						<html:text property="maWoDayRptCommonDTO.filterAppReqNo" tabindex="50"/>
					</div>
				</div>


				<!-- 작업분류 
                <div class="field">
                    <label><bean:message key="LABEL.workKind"/></label>
                    <div class="input_box">
                        <html:text property="maWoDayRptCommonDTO.filterWorkKindDesc" tabindex="35"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                 -->
                <!-- 시설위치  
                <div class="field">
                    <label><bean:message key="LABEL.location"/></label>
                    <div class="input_box">
                        <html:text property="maWoDayRptCommonDTO.filterEqLocDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                -->
                  <!-- 계층체계관리(종류)  -->
                <div class="field">
                    <label><bean:message key="MENU.EQCTG"/></label>
                    <div class="input_box">
                        <html:text property="maWoDayRptCommonDTO.filterEqCtgDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                 <!-- 작업종류  
                <div class="field">
                    <label><bean:message key="LABEL.woType"/></label>
                    <div class="input_box">
                        <html:text property="maWoDayRptCommonDTO.filterWoTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                -->
                 <!-- 작업형태  
                <div class="field">
                    <label><bean:message key="LABEL.pmType"/></label>
                    <div class="input_box">
                        <html:text property="maWoDayRptCommonDTO.filterPmTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                -->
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