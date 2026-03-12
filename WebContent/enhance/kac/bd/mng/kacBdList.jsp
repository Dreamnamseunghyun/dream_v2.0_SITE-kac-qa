<%--===========================================================================
장애보고
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.bd.mng.action.KacBdListAction"%> 
<%@ page import="enhance.kac.bd.mng.action.KacBdDetailAction"%>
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
<!-- 장애보고 -->
<title><bean:message key="MENU.BDLIST"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;
/** 자동완성 변수 */
var deptAc;
var equipDescAc;
var eqLocDescAc;



function loadPage() 
{
	
	if(window.name=="DASHBOARD_POPUP"){

	}else{
		//kacBdListForm.elements['kacBdCommonDTO.filterDeptId'].value = loginUser.deptId;
	   // kacBdListForm.elements['kacBdCommonDTO.filterDeptName'].value = loginUser.deptDesc; 
		
	    if(loginUser.eqLocId!='null'){
	    	kacBdListForm.elements['kacBdCommonDTO.filterEqLocId'].value = loginUser.eqLocId;
	    	kacBdListForm.elements['kacBdCommonDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
		}
		
	}
	
	initGrid();	
	
	//설비명
    equipDescAc = new autoC({"kacBdCommonDTO.filterEquipDesc":"description"});
    equipDescAc.setAcConditionMap({
      "comp_no":loginUser.compNo
      });
    equipDescAc.setTable("TAEQUIPMENT");//kacBdCommonDTO.equipId
    equipDescAc.setAcResultMap({
        "kacBdCommonDTO.filterEquipId":"equip_id"
    });
    equipDescAc.init();
	//============================================================================
	//부서명
	deptAc = new autoC({"kacBdCommonDTO.filterDeptName":"description"});
	deptAc.setAcConditionMap({
		"comp_no":loginUser.compNo
	   });
	deptAc.setTable("TADEPT");
	deptAc.setAcResultMap({
	    "kacBdCommonDTO.filterDeptId":"dept_id"
	});
	deptAc.init();
	//============================================================================
	//설비위치
	eqLocDescAc = new autoC({"kacBdCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
       "comp_no":loginUser.compNo
       });
    eqLocDescAc.setAcResultMap({
        "kacBdCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    acSysDesc("kacBdCommonDTO.filterBdlstTypeDesc","kacBdCommonDTO.filterBdlstType","BDLST_TYPE");
    
    acSysDesc("kacBdCommonDTO.bdStatusDesc","kacBdCommonDTO.bdStatus","BD_STATUS");
    
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
   /*  myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	kacBdListForm.elements['kacBdCommonDTO.bdlstId'].value = "";
        return sortColumn("kacBdList", this, kacBdListForm, "bdlstId)", ind, direction);
    }); */
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id

    
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/kacBdList.do";

    kacBdListForm.elements['strutsAction'].value = '<%=KacBdListAction.BD_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(kacBdListForm), "bdlstId","Y");
    
}

/**
 * Filter에서 Sheet 검색을 하는 경우이다.
 */
function goSearch()
{
	kacBdListForm.elements['kacBdCommonDTO.bdlstId'].value = "";     // 검색시 Tab 이동Key Clear
	findGridList('Search');
}
function findGridRow(bdlstId)
{
	kacBdListForm.elements['kacBdCommonDTO.bdlstId'].value 	= bdlstId;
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
    kacBdListForm.elements['kacBdCommonDTO.bdlstId'].value = getValueById(myGrid, selectedId, 'bdlstId');
    goCommonTabPage(kacBdListForm, <%=KacBdDetailAction.BD_DETAIL_INIT%>, pageId);
    kacBdListForm.elements['kacBdCommonDTO.bdlstId'].value = '';
    
}

function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
	if(selectedId == null) return;
	
	kacBdListForm.elements['kacBdCommonDTO.bdlstId'].value = getValueById(myGrid, selectedId, 'bdlstId');
	kacBdListForm.elements['strutsAction'].value = '<%=KacBdDetailAction.BD_DETAIL_INIT%>';
	openQuickTabPage(FormQueryString(kacBdListForm), "kacBdDetail"); 
} 

/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('kacBdDetail');
}



/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "kacBdDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	kacBdListForm.elements['kacBdCommonDTO.bdlstId'].value = "";
	
    goCommonTabPage(kacBdListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'bdlstId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    kacBdListForm.strutsAction.value = '<%=KacBdListAction.BD_LIST_DELETE%>';
    var url = contextPath + "/kacBdList.do";

    $.post(url,FormQueryString(kacBdListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('kacBdDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}
/*
 * 장애기록부 print  
 */
function goBdreport()
{
	var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'BDLSTID'); //Grid, check box column seq, pk column seq
    if(typeof selArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }
	
    var selectArray = selArray.substring(1,selArray.length).split("&");
    var selectStr='';
    for(var i=0; i<selectArray.length;i++){
        selectStr +=","+selectArray[i].split("=")[1];
    }
     
    openUbiReport("bdReport", "compNo="+loginUser.compNo+"&bdlstId="+selectStr);

}

/*
 * 시설운용중지 및 항공고시보 발행기록일지  
 */
function goStopnotam()
{  
	var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'BDLSTID'); //Grid, check box column seq, pk column seq
    if(typeof selArray == "undefined"){
    alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
    return;
    }

    var selectArray = selArray.substring(1,selArray.length).split("&");
    var selectStr='';
    for(var i=0; i<selectArray.length;i++){
         selectStr +=","+selectArray[i].split("=")[1];
    
         }
	
    openUbiReport("stopAndNotamReport", "compNo="+loginUser.compNo+"&bdlstId="+selectStr);
   
	
}

/*
 * 장애원인보고서
 */
function goCausereport()
{   
	var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'BDLSTID'); //Grid, check box column seq, pk column seq
    if(typeof selArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }
    var selectArray = selArray.substring(1,selArray.length).split("&");
    var selectStr='';
    for(var i=0; i<selectArray.length;i++){
        selectStr +=selectArray[i].split("=")[1]+",";
    }
    openUbiReport("bdCauseReport", "compNo="+loginUser.compNo+"&bdlstId="+selectStr);
}

/*
 * 운용현황분석표
 */
function goAsmngreport()
{   
	openUbiReport("asMngReport", "compNo="+loginUser.compNo);
}

/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	kacBdListForm.elements['kacBdCommonDTO.bdlstId'].value = "";
    excelServerAction("kacBdList", kacBdListForm );
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/kacBdList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="kacBdCommonDTO.bdlstId"/>
<html:hidden property="kacBdCommonDTO.filterEquipId"/>
<html:hidden property="kacBdCommonDTO.filterEqLocId"/>
<html:hidden property="kacBdCommonDTO.filterDeptId"/>
<html:hidden property="kacBdCommonDTO.filterBdlstType"/>
<html:hidden property="kacBdCommonDTO.bdStatus"/>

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
	                 <!-- 장애번호 -->
                    <div class="field">
                        <label><bean:message key="LABEL.bdlstNo"/></label>
                        <div class="input_box">
                            <html:text property="kacBdCommonDTO.bdlstNo" tabindex="10"/>
                        </div>
                    </div>
	                <!-- 설비명 -->
                    <div class="field">
                        <label><bean:message key="LABEL.equipDesc"/></label>
                        <div class="input_box">
                            <html:text property="kacBdCommonDTO.filterEquipDesc" tabindex="15"/>
                            <p class="open_spop">
                                <a>
                                    <span>조회</span>
                                </a>
                            </p>
                        </div>
                    </div>
	                <!-- 설비위치 -->
                    <div class="field">
                        <label><bean:message key="LABEL.eqLocDesc"/></label>
                        <div class="input_box">
                            <html:text property="kacBdCommonDTO.filterEqLocDesc" tabindex="20"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div>
                    </div>
					<!-- 부서 -->
					<div class="field">
						<label><bean:message key="LABEL.deptName"/></label>
						<div class="input_box">
							<html:text property="kacBdCommonDTO.filterDeptName" tabindex="25"/>
							<p class="open_spop"><a><span>조회</span></a></p>
						</div>
					</div>
					<!-- 장애보고종류 -->
					<div class="field">
						<label><bean:message key="LABEL.bdlstType"/></label>
						<div class="input_box">
							<html:text property="kacBdCommonDTO.filterBdlstTypeDesc" tabindex="28"/>
							<p class="open_spop"><a><span>조회</span></a></p>
						</div>
					</div>
					
					<!-- 모델 -->
                    <div class="field">
                        <label><bean:message key="LABEL.model"/></label>
                        <div class="input_box">
                            <html:text property="kacBdCommonDTO.filterModel" tabindex="30"/>
                        </div>
                    </div>
				    <!-- 제작사 -->
                    <div class="field">
                        <label><bean:message key="LABEL.maker"/></label>
                        <div class="input_box">
                            <html:text property="kacBdCommonDTO.filterMaker" tabindex="35"/>
                        </div>
                    </div>
					<!-- 설치일자 -->
                    <div class="field">
                        <label><bean:message key="LABEL.setupDate"/></label>
                        <div class="calendar_wrap">
                            <div class="input_box input_carendar">
                                <html:text property="kacBdCommonDTO.filterSetSDate" tabindex="40" />
                                <p class="open_calendar"><span>날짜</span></p>
                            </div>
                            <div class="input_box input_carendar">
                                <html:text property="kacBdCommonDTO.filterSetEDate" tabindex="45" />
                                <p class="open_calendar"><span>날짜</span></p>
                            </div>
                        </div>
                    </div>
                    <!-- 운용개시일자 -->
                    <div class="field">
                        <label><bean:message key="LABEL.runDate"/></label>
                        <div class="calendar_wrap">
                            <div class="input_box input_carendar">
                                <html:text property="kacBdCommonDTO.filterEqSDate" tabindex="50" />
                                <p class="open_calendar"><span>날짜</span></p>
                            </div>
                            <div class="input_box input_carendar">
                                <html:text property="kacBdCommonDTO.filterEqEDate" tabindex="55" />
                                <p class="open_calendar"><span>날짜</span></p>
                            </div>
                        </div>
                    </div>
                    <!-- 장애일자 -->
                    <div class="field">
                        <label><bean:message key="LABEL.bdDate"/></label>
                        <div class="calendar_wrap">
                            <div class="input_box input_carendar">
                                <html:text property="kacBdCommonDTO.filterBdSDate" tabindex="60" />
                                <p class="open_calendar"><span>날짜</span></p>
                            </div>
                            <div class="input_box input_carendar">
                                <html:text property="kacBdCommonDTO.filterBdEDate" tabindex="65" />
                                <p class="open_calendar"><span>날짜</span></p>
                            </div>
                        </div>
                    </div>					
					 <!-- 장애내용&원인 -->
                    <div class="field">
                        <label><bean:message key="LABEL.bdCause"/></label>
                        <div class="input_box">
                           <html:text property="kacBdCommonDTO.filterCause" tabindex="70" />
                        </div>
                    </div>  
					 <!-- 장애복구일자 -->
                    <div class="field">
                        <label><bean:message key="LABEL.bdRecDate"/></label>
                        <div class="calendar_wrap">
                            <div class="input_box input_carendar">
                                <html:text property="kacBdCommonDTO.filterBdEndSDate" tabindex="80" />
                                <p class="open_calendar"><span>날짜</span></p>
                            </div>
                            <div class="input_box input_carendar">
                                <html:text property="kacBdCommonDTO.filterBdEndEDate" tabindex="85" />
                                <p class="open_calendar"><span>날짜</span></p>
                            </div>
                        </div>
                    </div>      
					 <!-- 운용중지기간 -->
                    <div class="field">
                        <label><bean:message key="LABEL.bdStopTerm"/></label>
                        <div class="calendar_wrap">
                            <div class="input_box input_carendar">
                                <html:text property="kacBdCommonDTO.filterEqStopSDate" tabindex="90" />
                                <p class="open_calendar"><span>날짜</span></p>
                            </div>
                            <div class="input_box input_carendar">
                                <html:text property="kacBdCommonDTO.filterEqStopEDate" tabindex="95" />
                                <p class="open_calendar"><span>날짜</span></p>
                            </div>
                        </div>
                    </div>
                    <!-- 장애상태 -->
					<div class="field">
						<label><bean:message key="LABEL.bdStatus"/></label>
						<div class="input_box">
							<html:text property="kacBdCommonDTO.bdStatusDesc" tabindex="100"/>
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