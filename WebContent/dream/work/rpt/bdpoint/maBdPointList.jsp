<%--===========================================================================
이상점검조치 - 목록
author  kim21017
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.rpt.mabdpoint.action.MaBdPointListAction" %>
<%@ page import="dream.work.rpt.mabdpoint.action.MaBdPointDetailAction" %>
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
<!-- 이상점검조치 -->
<title><bean:message key='MENU.BDPOINT'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid, selectedId;
/** 자동완성 변수 */
var deptAc;
var empNameAc;
var eqLocDescAc;
var EqTypeDescAc;
var wkCtrDescAc;

var selected = false;

function loadPage() 
{
	if(window.name=="DASHBOARD_POPUP")
	{

	}else{
	// 	maBdPointListForm.elements['maBdPointCommonDTO.filterDeptId'].value   = loginUser.filterDeptId;
	// 	maBdPointListForm.elements['maBdPointCommonDTO.filterDeptDesc'].value = loginUser.filterDeptDesc;
		
		maBdPointListForm.elements['maBdPointCommonDTO.filterStartDate'].value = getMinusMonth2(new Date(), -1); 
	    maBdPointListForm.elements['maBdPointCommonDTO.filterEndDate'].value   = getToday();
	    
	    maBdPointListForm.elements['maBdPointCommonDTO.filterRepStatus'].value = 'BD'; 
	    maBdPointListForm.elements['maBdPointCommonDTO.filterRepStatusDesc'].value   = 'BD'; 
	    
	    valSysDirCode('maBdPointCommonDTO.filterRepStatus', 'maBdPointCommonDTO.filterRepStatusDesc', 'PM_POINT_REP_STATUS','', true);
	    
		if(loginUser.eqLocId!='null'){
			maBdPointListForm.elements['maBdPointCommonDTO.filterEqLocId'].value = loginUser.eqLocId;
			maBdPointListForm.elements['maBdPointCommonDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
		}
		if(loginUser.eqCtgTypeId!='null'){
			maBdPointListForm.elements['maBdPointCommonDTO.filterEqCtgTypeId'].value = loginUser.eqCtgTypeId;
			maBdPointListForm.elements['maBdPointCommonDTO.filterEqCtgTypeDesc'].value = loginUser.eqCtgTypeDesc;
		}
		if(loginUser.wkctrId!='null'){
			maBdPointListForm.elements['maBdPointCommonDTO.filterWkCtrId'].value = loginUser.wkctrId;
			maBdPointListForm.elements['maBdPointCommonDTO.filterWkCtrDesc'].value = loginUser.wkctrDesc;
		}
	    
	}
	
    initGrid();

    //조치결과 AC
    acSysDesc("maBdPointCommonDTO.filterRepStatusDesc","maBdPointCommonDTO.filterRepStatus","PM_POINT_REP_STATUS");
    
    deptAc = new autoC({"maBdPointCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "maBdPointCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    empNameAc = new autoC({"maBdPointCommonDTO.filterEmpName":"emp_name"});
    empNameAc.setAcDisplay("EMP_NAME");
    empNameAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    empNameAc.setTable("TAEMP");
    empNameAc.setAcResultMap({
        "maBdPointCommonDTO.filterEmpId":"emp_id"
    });
    empNameAc.init();
    
    eqLocDescAc = new autoC({"maBdPointCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "maBdPointCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    eqTypeAc = new autoC({"maBdPointCommonDTO.filterEqCtgDesc":"full_desc"});
    eqTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqTypeAc.setTable("TAEQCTG");
    eqTypeAc.setAcResultMap({
        "maBdPointCommonDTO.filterEqCtgId":"eqctg_id"
    });
    eqTypeAc.init();

    //설비유형 AC
    acSysDesc("maBdPointCommonDTO.filterEqCtgTypeDesc","maBdPointCommonDTO.filterEqCtgTypeId","EQCTG_TYPE");
    
    wkCtrDescAc = new autoC({"maBdPointCommonDTO.filterWkCtrDesc":"description"});
    wkCtrDescAc.setAcDisplay("DESCRIPTION");
    wkCtrDescAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    wkCtrDescAc.setTable("TAWKCTR");
    wkCtrDescAc.setAcResultMap({
        "maBdPointCommonDTO.filterWkCtrId":"wkctr_id"
    });
    wkCtrDescAc.init();
    
    
    /**작업종류*/
    acSysDesc("maBdPointCommonDTO.filterWoTypeDesc","maBdPointCommonDTO.filterWoTypeId","WO_TYPE");
    /** 작업분류*/
    acSysDesc("maBdPointCommonDTO.filterWorkKindDesc","maBdPointCommonDTO.filterWorkKindId","WORK_KIND");
    /**주기타입*/
    acSysDesc("maBdPointCommonDTO.filterPeriodTypeDesc","maBdPointCommonDTO.filterPeriodType","PERIOD_TYPE");
}


/*작업종류 선택후 실행*/
function afterAutoCmpt(code)
{
    if(code=="maBdPointCommonDTO.filterWoTypeDesc")
    {
        var listType2 = maBdPointListForm.elements['maBdPointCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("maBdPointCommonDTO.filterPmTypeDesc","maBdPointCommonDTO.filterPmTypeId",listType2);
    }
}


/*작업종류 선택후 실행*/
function afterSetValue(lovType)
{
    if(lovType=="WO_TYPE")
    {
        var listType2 = maBdPointListForm.elements['maBdPointCommonDTO.filterWoTypeId'].value+"_TYPE";
        acSysDesc("maBdPointCommonDTO.filterPmTypeDesc","maBdPointCommonDTO.filterPmTypeId",listType2);
    }
}


function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		selectedId = rowId;
		goOpen();
	});
	myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
		maBdPointListForm.elements['maBdPointCommonDTO.woNgPointId'].value = "";
		return sortColumn("maBdPointList", this, maBdPointListForm, "WONGPOINTID", ind, direction);
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/maBdPointList.do";

    maBdPointListForm.elements['strutsAction'].value = '<%=MaBdPointListAction.BD_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maBdPointListForm), "woNgPointId");
    
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_woPointId)
{
	maBdPointListForm.elements['maBdPointCommonDTO.woNgPointId'].value = _woPointId;
	findGridList('ReloadRow');
	maBdPointListForm.elements['maBdPointCommonDTO.woNgPointId'].value = "";
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	if(checkValidation()) return;
	
	maBdPointListForm.elements['maBdPointCommonDTO.woNgPointId'].value = "";	// 검색시 Tab 이동Key Clear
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
	var form = document.maBdPointListForm;

	form.elements['maBdPointCommonDTO.woNgPointId'].value = getValueById(myGrid, selectedId, 'woNgPointId');
	goCommonTabPage(form, <%= MaBdPointDetailAction.BD_DETAIL_INIT %>, pageId);
}

/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('maBdPointDetail');	
}
 
/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "maBdPointDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	maBdPointListForm.elements['maBdPointCommonDTO.woNgPointId'].value = "";
	goCommonTabPage(maBdPointListForm, '', pageId);
}

/**
 * Excel Export
 */
function goExcel()
{
	maBdPointListForm.elements['maBdPointCommonDTO.woNgPointId'].value = "";
    //excelAction(myGrid);
    excelServerAction("maBdPointList", maBdPointListForm );  
}

function goSelect(){
	var param = "strutsAction=1001";
    var url =  contextPath + "/maWoResultSelect.do";
        
    openLayerPopup("maWoResultSelect", param);
}

function setAfterSelect(returnArray){

    var woType = returnArray[0];
    var pmType = returnArray[1];
    var _pageId  = returnArray[2];

    var ifm = getIframeContent();
    
    maBdPointListForm.elements['maBdPointCommonDTO.woType'].value = woType;
    maBdPointListForm.elements['maBdPointCommonDTO.pmType'].value = pmType;
    
    //alert(maBdPointListForm.elements['maBdPointCommonDTO.woType'].value);
    //alert(maBdPointListForm.elements['maBdPointCommonDTO.pmType'].value);
    selected = true;

    goWoex();
}

	
/**
 * 조치 WO 발행
 */
 function goWoex(){
	
	var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'WONGPOINTID');
	
	var woNgPointIdArr = selArray.split("&");
	
	for(var i in woNgPointIdArr)
	{
		if(typeof woNgPointIdArr[i] == "undefined" || woNgPointIdArr[i] == "") continue;
		
		var woNgPointId = woNgPointIdArr[i].split("=")[1];

		var rowId = getRowIdByValue(myGrid, "WONGPOINTID", woNgPointId); //key Value로 row Id 조회
		
		if(getValueById(myGrid, rowId, 'pmRepMethodType') != ""){
			alertMessage1(getValueById(myGrid, rowId, 'equipDesc')+"의 "+getValueById(myGrid, rowId, 'asmbInspect')+"은 조치가 취해진 점검입니다.");
			return;
		}
		
	}
		
	if (selected == false)
	{
		// 선택
		goSelect();
	}
	else
	{
	
	getTopPage().dhtmlx.confirm("<bean:message key='MESSAGE.MSG0028'/>", function(result){
		 if(result){
			 
			 var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'WONGPOINTID'); //Grid, check box column seq, pk column seq
			 
			 var pmiArray = getSelectRows(myGrid, 'ISDELCHECK', 'PMITYPE');
			 
			 if(typeof selArray == "undefined"){
					alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
					return;
				}
				maBdPointListForm.strutsAction.value = '<%=MaBdPointListAction.BD_LIST_WO_CREATE%>';
				var url = contextPath + "/maBdPointList.do";
				$.post(url,FormQueryString(maBdPointListForm)+selArray+pmiArray , function(_data){
			    	afterWoex();
			    });
		 }
	 });
	}
}

 function afterWoex(){
	 goClose('maBdPointDetail');
	 alertMessage1('<bean:message key="MESSAGE.MSG0027"/>');
	 goSearch();
	 selected=false;
 }
 
 
 /**
  *   W/O 열기
  */
 function goWo(){
	 
	 var id = "";
	 
	 id = getValueById(myGrid, selectedId, "pm_wkor_id");
     if(id == "undefined" || id == "") {
         alertMessage1('<bean:message key="MESSAGE.MSG0024"/>');
         return;
     }
     if(selectedId == "undefined" || selectedId == "") return;
     var wkorId = getValueById(myGrid, selectedId, "pm_wkor_id");
     var pmType = getValueById(myGrid, selectedId, "pm_type");
     var equipId = getValueById(myGrid, selectedId, "equip_id");

     var woparam = "maWoResultPmRprMstrDetail";
     pmType = pmType.substring(0,1)+pmType.substring(1,pmType.length).toLowerCase();
     
     var url   = contextPath + "/"+woparam+".do";

     var popWidth = 1010;
     var popHeight = 640;

     // pop up이 중앙에 위치하게 한다.
     var TopPosition  = (screen.height/2 - popHeight/2);
     var LeftPosition = (screen.width/2 - popWidth/2);

     var pos = "width=" + popWidth + ",height=" + popHeight + "" +
               ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
     pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
     
     var param = "strutsAction=1001&maWoResultMstrCommonDTO.wkOrId="+ wkorId+"&maWoResultMstrDetailDTO.equipId="+equipId;
   
     openWindowWithPost(url, "WO_DETAIL", param, pos);
    
 }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maBdPointList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maBdPointCommonDTO.woNgPointId"/><!-- Key -->
<html:hidden property="maBdPointCommonDTO.filterDeptId"/>
<html:hidden property="maBdPointCommonDTO.filterEmpId"/>
<html:hidden property="maBdPointCommonDTO.filterEqLocId"/>
<html:hidden property="maBdPointCommonDTO.filterEqCtgId"/>
<html:hidden property="maBdPointCommonDTO.filterWkCtrId"/>
<html:hidden property="maBdPointCommonDTO.filterEqCtgTypeId"/>
<html:hidden property="maBdPointCommonDTO.filterRepStatus"/>
<html:hidden property="maBdPointCommonDTO.filterWoTypeId"/>
<html:hidden property="maBdPointCommonDTO.filterPmTypeId"/>
<html:hidden property="maBdPointCommonDTO.filterWorkKindId"/>
<html:hidden property="maBdPointCommonDTO.filterPeriodType"/>
<html:hidden property="maBdPointCommonDTO.filterIsFuncInsRslt"/>
<html:hidden property="maBdPointCommonDTO.pmiType"/>
<html:hidden property="maBdPointCommonDTO.pmType"/>
<html:hidden property="maBdPointCommonDTO.woType"/>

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
				<!-- 점검일자 -->
				<div class="field">
					<label><bean:message key="LABEL.inspectDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="maBdPointCommonDTO.filterStartDate" tabindex="10" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="maBdPointCommonDTO.filterEndDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 조치결과  -->
				<div class="field">
					<label><bean:message key="LABEL.reCdResult"/></label>
					<div class="input_box">
						<html:text property="maBdPointCommonDTO.filterRepStatusDesc" tabindex="30" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
                <!-- 부서 -->
				<div class="field">
					<label><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="maBdPointCommonDTO.filterDeptDesc" tabindex="40" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				
                <!-- 작업자 -->
                <div class="field">
                    <label><bean:message key="LABEL.woCraft"/></label>
                    <div class="input_box">
                        <html:text property="maBdPointCommonDTO.filterEmpName" tabindex="50" />
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
				<!-- 위치 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="maBdPointCommonDTO.filterEqLocDesc" tabindex="60"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 종류 -->
				<div class="field">
					<label><bean:message key="MENU.EQCTG"/></label>
					<div class="input_box">
						<html:text property="maBdPointCommonDTO.filterEqCtgDesc" tabindex="70" />
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 설비유형  -->
				<div class="field">
					<label><bean:message key="LABEL.eqCtgType"/></label>
					<div class="input_box">
						<html:text property="maBdPointCommonDTO.filterEqCtgTypeDesc" tabindex="80" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
                <div class="field">
                     <label><bean:message key="LABEL.wkCtr"/></label>
                     <div class="input_box">
                        <html:text property="maBdPointCommonDTO.filterWkCtrDesc" tabindex="90"/>
                         <p class="open_spop">
                             <a>
                                 <span>조회</span>
                             </a>
                         </p>
                   </div>
                </div>
                  <!-- 작업종류  -->
                <div class="field">
                    <label><bean:message key="LABEL.woType"/></label>
                    <div class="input_box">
                        <html:text property="maBdPointCommonDTO.filterWoTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                 <!-- 작업형태  -->
                <div class="field">
                    <label><bean:message key="LABEL.pmType"/></label>
                    <div class="input_box">
                        <html:text property="maBdPointCommonDTO.filterPmTypeDesc" tabindex="45"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 작업분류  -->
                <div class="field">
                    <label><bean:message key="LABEL.workKind"/></label>
                    <div class="input_box">
                        <html:text property="maBdPointCommonDTO.filterWorkKindDesc" tabindex="35"/>
                        <p class="open_spop"><a><span>조회</span></a></p>
                    </div>
                </div>
                <!-- 주기  -->
                <div class="field">
                    <label><bean:message key="LABEL.cycleDesc"/></label>
                    <div class="datetime_wrap">
	                    <div class="input_box">
	                    		<html:text property="maBdPointCommonDTO.filterCycle" tabindex="35"/>
	                    </div>
	                    <div class="input_box">
	                        <html:text property="maBdPointCommonDTO.filterPeriodTypeDesc" tabindex="35"/>
	                        <p class="open_spop"><a><span>조회</span></a></p>
	                    </div>
                    </div>
                </div>
                <!-- 점검명 -->
				<div class="field">
					<label><bean:message key="LABEL.woName"/></label>
					<div class="input_box">
						<html:text property="maBdPointCommonDTO.filterWkOrDesc" tabindex="30"/>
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