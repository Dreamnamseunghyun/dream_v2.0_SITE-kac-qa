<%--===========================================================================
자재출고확정
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.part.iss.wo.action.MaPtIssListAction" %> 
<%@ page import="dream.part.iss.wo.action.MaPtIssDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 자재출고확정 -->
<title><bean:message key="MENU.PTISS"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;
/** 자동완성 변수 */
var deptAc;
var equipDescAc;
var partAc;
var workDescAc;
var mainMngAc;
var eqLocDescAc;

function loadPage() 
{
	var deptId = loginUser.deptId;
	var deptDesc = loginUser.deptDesc;

 	/* maPtIssListForm.elements['maPtIssCommonDTO.deptId'].value = deptId;
	maPtIssListForm.elements['maPtIssCommonDTO.deptDesc'].value = deptDesc; 
	
	maPtIssListForm.elements['maPtIssCommonDTO.startDateFrom'].value = getMinusDay(9);
	maPtIssListForm.elements['maPtIssCommonDTO.startDateTo'].value   = getToday(); */
    
	maPtIssListForm.elements['maPtIssCommonDTO.eqlocId'].value = loginUser.eqLocId;
	maPtIssListForm.elements['maPtIssCommonDTO.eqlocDesc'].value   = loginUser.eqLocDesc; 
	
	initGrid();	
	
	deptAc = new autoC({"maPtIssCommonDTO.deptDesc":"description"});
	deptAc.setAcConditionMap({
		"comp_no":loginUser.compNo
	   });
	deptAc.setTable("TADEPT");
	deptAc.setAcResultMap({
	    "maPtIssCommonDTO.deptId":"dept_id"
	});
	deptAc.init();
	
	equipDescAc = new autoC({"maPtIssCommonDTO.equipDesc":"description"});
	equipDescAc.setAcConditionMap({
	  "comp_no":loginUser.compNo
	  });
	equipDescAc.setTable("TAEQUIPMENT");//maPtIssCommonDTO.equipId
	equipDescAc.setAcResultMap({
        "maPtIssCommonDTO.equipId":"equip_id"
    });
	equipDescAc.init();
	
	partAc = new autoC({"maPtIssCommonDTO.partDesc":"description"});
    partAc.setAcConditionMap({
 	   "part_categ":"SPPT",
 	   "comp_no":loginUser.compNo
 	   });
    partAc.setTable("TAPARTS");//maPtIssCommonDTO.partId
    partAc.setAcResultMap({
        "maPtIssCommonDTO.partId":"part_id"
    });
    partAc.init();
    
    workDescAc = new autoC({"maPtIssCommonDTO.woDesc":"woDesc"});
    workDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    workDescAc.setTable("TAWORKORDER");
    workDescAc.init();
    
    mainMngAc = new autoC({"maPtIssCommonDTO.empDesc":"emp_name"});
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "maPtIssCommonDTO.empId":"emp_id"
    });
    mainMngAc.init();
    
    eqLocDescAc = new autoC({"maPtIssCommonDTO.eqlocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setAcResultMap({
        "maPtIssCommonDTO.eqlocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    
    acSysDesc("maPtIssCommonDTO.issStatusDesc","maPtIssCommonDTO.issStatus","PTISS_STATUS");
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
    	maPtIssListForm.elements['maPtIssCommonDTO.ptisslistId'].value = "";
        return sortColumn("maPtIssList", this, maPtIssListForm, "ptisslistId)", ind, direction);
    });
     */
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id

    myGrid.setNumberFormat("0,000",getCoumnIdx(myGrid,"userQty"),".",",");
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/maPtIssList.do";

    maPtIssListForm.elements['strutsAction'].value = '<%=MaPtIssListAction.PTISS_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maPtIssListForm), "ptisslistId","Y");
    
}

/**
 * Filter에서 Sheet 검색을 하는 경우이다.
 */
function goSearch()
{
	maPtIssListForm.elements['maPtIssCommonDTO.ptisslistId'].value = "";     // 검색시 Tab 이동Key Clear
	findGridList('Search');
}
function findGridRow(ptisslistId)
{
	maPtIssListForm.elements['maPtIssCommonDTO.ptisslistId'].value 	= ptisslistId;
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
    maPtIssListForm.elements['maPtIssCommonDTO.ptisslistId'].value = getValueById(myGrid, selectedId, 'ptisslistId');
    goCommonTabPage(maPtIssListForm, <%=MaPtIssDetailAction.PTISS_DETAIL_INIT%>, pageId);
    maPtIssListForm.elements['maPtIssCommonDTO.ptisslistId'].value = '';
    
}

/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('maPtIssDetail');
}



/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "maPtIssDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	maPtIssListForm.elements['maPtIssCommonDTO.ptisslistId'].value = "";
    goCommonTabPage(maPtIssListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'ptisslistId', 'wopartId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    maPtIssListForm.strutsAction.value = '<%=MaPtIssListAction.PTISS_LIST_DELETE%>';
    var url = contextPath + "/maPtIssList.do";

    $.post(url,FormQueryString(maPtIssListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('maPtIssDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	maPtIssListForm.elements['maPtIssCommonDTO.ptisslistId'].value = "";
    excelServerAction("maPtIssList", maPtIssListForm );
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/maPtIssList">
<html:hidden property="strutsAction"/>
<html:hidden property="maPtIssCommonDTO.deptId"/><!-- Key -->
<html:hidden property="maPtIssCommonDTO.equipId"/><!-- Key -->
<html:hidden property="maPtIssCommonDTO.partId"/><!-- Key -->
<html:hidden property="maPtIssCommonDTO.issStatus"/><!-- Key -->
<html:hidden property="maPtIssCommonDTO.ptisslistId"/>
<html:hidden property="maPtIssCommonDTO.eqlocId"/>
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
	                <!-- 작업일자 -->
					<div class="field">
						<label><bean:message key="LABEL.woDate"/></label>
						<div class="calendar_wrap">
							<div class="input_box input_carendar">
								<html:text property="maPtIssCommonDTO.startDateFrom" tabindex="10" />
								<p class="open_calendar"><span>날짜</span></p>
							</div>
							<div class="input_box input_carendar">
								<html:text property="maPtIssCommonDTO.startDateTo" tabindex="20" />
								<p class="open_calendar"><span>날짜</span></p>
							</div>
						</div>
					</div>
					<!-- 관리부서 -->
					<div class="field">
						<label><bean:message key="LABEL.dept"/></label>
						<div class="input_box">
							<html:text property="maPtIssCommonDTO.deptDesc" tabindex="40"/>
							<p class="open_spop"><a><span>조회</span></a></p>
						</div>
					</div>
					<!-- 설비 -->
					<div class="field">
						<label><bean:message key="LABEL.equipDesc"/></label>
						<div class="input_box">
							<html:text property="maPtIssCommonDTO.equipDesc" tabindex="35"/>
							<p class="open_spop">
								<a>
									<span>조회</span>
								</a>
							</p>
						</div>
					</div>
				    <!-- 품번 -->
					<div class="field">
					    <label><bean:message key="LABEL.ptNo"/></label>
					    <div class="input_box">
					        <html:text property="maPtIssCommonDTO.partDesc" tabindex="50"/>
					        <p class="open_spop">
					            <a>
					                <span>조회</span>
					            </a>
					        </p>
					    </div>
					</div> 
					<!-- 작업번호 -->
					<div class="field">
						<label><bean:message key="LABEL.woNo"/></label>
						<div class="input_box">
							<html:text property="maPtIssCommonDTO.woNo" tabindex="1"/>
						</div>
					</div>
					<!-- 작업명 -->
					<div class="field">
						<label><bean:message key="LABEL.woName"/></label>
						<div class="input_box">
							<html:text property="maPtIssCommonDTO.woDesc" tabindex="10"/>
						</div>
					</div>
					<!-- 담당자 -->
					<div class="field">
						<label><bean:message key="LABEL.manager"/></label>
						<div class="input_box">
							<html:text property="maPtIssCommonDTO.empDesc" tabindex="50"/>
							<p class="open_spop"><a><span>조회</span></a></p>
						</div>
					</div>
					<!-- 출고일자 -->
					<div class="field">
						<label><bean:message key="LABEL.issDate"/></label>
						<div class="calendar_wrap">
							<div class="input_box input_carendar">
								<html:text property="maPtIssCommonDTO.issDateFrom" tabindex="10" />
								<p class="open_calendar"><span>날짜</span></p>
							</div>
							<div class="input_box input_carendar">
								<html:text property="maPtIssCommonDTO.issDateTo" tabindex="20" />
								<p class="open_calendar"><span>날짜</span></p>
							</div>
						</div>
					</div>
					<!-- 출고상태 -->
					<div class="field">
						<label><bean:message key="LABEL.issStatus"/></label>
						<div class="input_box">
							<html:text property="maPtIssCommonDTO.issStatusDesc" tabindex="70"/>
							<p class="open_spop">
								<a>
									<span>조회</span>
								</a>
							</p>
						</div>
					</div>
					<!-- 시설위치 -->
					<div class="field">
						<label><bean:message key="LABEL.location"/></label>
						<div class="input_box">
							<html:text property="maPtIssCommonDTO.eqlocDesc" tabindex="75"/>
							<p class="open_spop">
								<a>
									<span>조회</span>
								</a>
							</p>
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