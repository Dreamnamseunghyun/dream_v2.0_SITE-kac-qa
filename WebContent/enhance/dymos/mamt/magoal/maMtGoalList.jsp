<%--===========================================================================

author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.mamt.magoal.action.MaMtGoalListAction" %>
<%@ page import="enhance.dymos.mamt.magoal.action.MaMtGoalDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<head>
<!-- 월별보전목표 -->
<title><bean:message key="MENU.MONGOAL"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;

var plantTypeAc;
function loadPage() 
{
	initGrid();
	
	maMtGoalListForm.elements['maMtGoalCommonDTO.startYyyymm'].value = dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);
	maMtGoalListForm.elements['maMtGoalCommonDTO.endYyyymm'].value = dateToData(getToday()).substr(0, 4)+"-"+dateToData(getToday()).substr(4, 2);

	if(loginUser.plant!='null'&&loginUser.plant!=''){
		maMtGoalListForm.elements['maMtGoalCommonDTO.plant'].value = loginUser.plant;
		maMtGoalListForm.elements['maMtGoalCommonDTO.plantDesc'].value = loginUser.plantDesc;
	}
	
	plantTypeAc = new autoC({"maMtGoalCommonDTO.plantDesc":"description"});
	plantTypeAc.setAcDisplay("DESCRIPTION");
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setKeyName("maMtGoalCommonDTO.plant");
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setAcResultMap({
        "maMtGoalCommonDTO.plant":"plant"
    });
	plantTypeAc.init();
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/maMtGoalList.do";

    maMtGoalListForm.elements['strutsAction'].value = '<%=MaMtGoalListAction.MTGOAL_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maMtGoalListForm), "mtpointId");
    
    myGrid.setNumberFormat("0,000.00",getCoumnIdx(myGrid,"pvalue"),".",",");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(mtpointId)
{
	maMtGoalListForm.elements['maMtGoalCommonDTO.mtpointId'].value = mtpointId;
	findGridList('ReloadRow');
	maMtGoalListForm.elements['maMtGoalCommonDTO.mtpointId'].value = "";
}

/**
 * Filter에서 Sheet 검색을 하는 경우이다.
 */
function goSearch()
{
	maMtGoalListForm.elements['maMtGoalCommonDTO.mtpointId'].value = "";    // 검색시 Tab 이동Key Clear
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
	maMtGoalListForm.elements['maMtGoalCommonDTO.compNo'].value = getValueById(myGrid, selectedId, 'compNo');
    maMtGoalListForm.elements['maMtGoalCommonDTO.mtpointId'].value = getValueById(myGrid, selectedId, 'mtpointId');

    goCommonTabPage(maMtGoalListForm, <%=MaMtGoalDetailAction.MTGOAL_DETAIL_INIT%>, pageId);
}

/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('maMtGoalDetail');
}

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "maMtGoalDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	maMtGoalListForm.elements['maMtGoalCommonDTO.mtpointId'].value = "";
    goCommonTabPage(maMtGoalListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'mtpointId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    maMtGoalListForm.strutsAction.value = '<%=MaMtGoalListAction.MTGOAL_LIST_DELETE%>';
    var url = contextPath + "/maMtGoalList.do";

    $.post(url,FormQueryString(maMtGoalListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('maMtGoalDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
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
<html:form action="/maMtGoalList">
<html:hidden property="strutsAction"/>
<html:hidden property="maMtGoalCommonDTO.compNo"/><!-- Key -->
<html:hidden property="maMtGoalCommonDTO.mtpointId"/><!-- Key -->
<html:hidden property="maMtGoalCommonDTO.plant"/>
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
					<label class="check"><bean:message key="LABEL.yyyymm"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="maMtGoalCommonDTO.startYyyymm" tabindex="20" />
							<p class="open_mon_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="maMtGoalCommonDTO.endYyyymm" tabindex="30" />
							<p class="open_mon_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
                   <div class="field">
                       <label><bean:message key="LABEL.plant"/></label>
                       <div class="input_box">
                           <html:text property="maMtGoalCommonDTO.plantDesc" tabindex="50" />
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