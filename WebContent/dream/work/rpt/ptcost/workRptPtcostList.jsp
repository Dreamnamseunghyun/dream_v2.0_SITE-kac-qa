<%--===========================================================================
설비작업현황
author  kim21017
version $Id: workRptPtcostList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.rpt.ptcost.action.WorkRptPtcostListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ page import="common.bean.User"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 설비작업현황 -->
<title><bean:message key='MENU.EQWOCHART'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
//그리드명
var ptGrid;			//부품입고
var eqLocDescAc;
var selectedPtId, selectedPtInd; //부품 id, ind
var lang = loginUser.locale;

var deptAc;
function loadPage() 
{
	//수리일자 세팅
	workRptPtcostListForm.elements['workRptPtcostListDTO.filterStartDate'].value = getMinusDay(4);
	workRptPtcostListForm.elements['workRptPtcostListDTO.filterEndDate'].value   = getToday();

	//부서정보 세팅
	workRptPtcostListForm.elements['workRptPtcostListDTO.filterEqlocId'].value    = "<%=user.getEqLocId()%>";
	workRptPtcostListForm.elements['workRptPtcostListDTO.filterEqlocDesc'].value  = "<%=user.getEqLocDesc()%>";
	//부품입고 그리드 초기화
	initPtGrid(workRptPtcostListForm.elements['workRptPtcostListDTO.filterStartDate'].value,
			workRptPtcostListForm.elements['workRptPtcostListDTO.filterEndDate'].value);
	//부품사용 그리드 초기화
	
	goSearch();
	
	
    eqLocDescAc = new autoC({"workRptPtcostListDTO.filterEqlocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setAcResultMap({
        "workRptPtcostListDTO.filterEqlocId":"eqloc_id"
    });
    eqLocDescAc.init();
}

/**
 * 부품입고 그리드 초기화
 */
function initPtGrid(fromDate,toDate)
{
	var days = getDayInterval(fromDate.replace(/\-/gi, ""),toDate.replace(/\-/gi, ""));
    workRptPtcostListForm.elements['workRptPtcostListDTO.dateArrStr'].value = getDays(fromDate,toDate,days);
    ptGrid = new dhtmlXGridObject('ptgridbox');
    ptGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	ptGrid.setHeader(",<bean:message key='LABEL.parts'/>,#cspan,#cspan"+getDays2(fromDate,toDate,days,lang));
	ptGrid.setColumnIds("TYPE,PTREC,PTTYPE,PTCNT"+getDays(fromDate,toDate,days));
	ptGrid.setInitWidths("50,70,65,65"+getWords(days,"100"));
	ptGrid.setColAlign("left,left,left,left"+getWords(days,"center"));
	ptGrid.setColTypes("ro,ro,ro,ro"+getWords(days,"ron"));
	ptGrid.setColumnHidden(0,true);
	for(var i=4; i<=days+4;i++){
		ptGrid.setNumberFormat("0,000",i); 
	}
	ptGrid.setColumnColor(getWeekendColor("TYPE,PTREC,PTTYPE,PTCNT"+getDays(fromDate,toDate,days)));
	ptGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"ptgridbox"); setRowSpan(ptGrid,'PTREC');setRowSpan(ptGrid,'PTTYPE');});
	ptGrid.attachEvent("onRowSelect", function(id,ind){
		selectedPtId = id;
		selectedPtInd = ind;
	});
	ptGrid.attachEvent("onRowDblClicked", function(id,ind){
		goPtList(id, ind);
	});
	ptGrid.init();
}

function goPt(){
	goPtList(selectedPtId, selectedPtInd);
}

function goPtList(id, ind){
	if(typeof id=="undefined"||typeof ind=="undefined") return ;
	
	if(ind>3&&getValueById(ptGrid, ptGrid.getRowId(id-1), ptGrid.getColumnId(0))!='total'){
		var ptDate = ptGrid.getColumnId(ind).replace(/\-/gi, "");
		//구매, 수리 구분 
		var type = getValueById(ptGrid, ptGrid.getRowId(id-1), ptGrid.getColumnId(0));
		
		//값이 0 이상일 때
		if(getValueById(ptGrid, ptGrid.getRowId(id-1), ptGrid.getColumnId(ind))>0){
			if(type=='use'){
				 var url   = contextPath + "/maPtIssList.do";
				var popWidth = 1010;
				var popHeight = 640;
			    // pop up이 중앙에 위치하게 한다.
			    var TopPosition  = (screen.height/2 - popHeight/2);
			    var LeftPosition = (screen.width/2 - popWidth/2);

			    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
			              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
			    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
				
				var param = "isDecoratorName=popupPage"+
							"&maPtIssCommonDTO.strutsAction="+
							"&maPtIssCommonDTO.issDateFrom="+ptDate+
							"&maPtIssCommonDTO.issDateTo="+ptDate+
							//"&maPtIssCommonDTO.prRecStatus="+"C"+
							"&maPtIssCommonDTO.filterEqlocId="+workRptPtcostListForm.elements['workRptPtcostListDTO.filterEqlocId'].value+
							"&maPtIssCommonDTO.filterEqlocDesc="+workRptPtcostListForm.elements['workRptPtcostListDTO.filterEqlocDesc'].value;
				//post 전송
				openWindowWithPost(url, "CHART_PT_LIST_POPUP", param, pos);
			}
			else if(type=='buy'){
				var url   = contextPath + "/maPtRecList.do";
				
				var popWidth = 1010;
				var popHeight = 640;
			    // pop up이 중앙에 위치하게 한다.
			    var TopPosition  = (screen.height/2 - popHeight/2);
			    var LeftPosition = (screen.width/2 - popWidth/2);

			    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
			              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
			    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
				
				var param = "isDecoratorName=popupPage"+
							"&maPtRecCommonDTO.strutsAction="+
							"&maPtRecCommonDTO.filterRecStartDate="+ptDate+
							"&maPtRecCommonDTO.filterRecEndDate="+ptDate+
							"&maPtRecCommonDTO.prRecStatus="+"C"+
							"&maPtRecCommonDTO.filterEqlocId="+workRptPtcostListForm.elements['workRptPtcostListDTO.filterEqlocId'].value+
							"&maPtRecCommonDTO.filterEqlocDesc="+workRptPtcostListForm.elements['workRptPtcostListDTO.filterEqlocDesc'].value;
				//post 전송
				openWindowWithPost(url, "CHART_PT_LIST_POPUP", param, pos);
				
			}else if(type=='repair'){
				var url   = contextPath + "/maPtRepList.do";
				
				var popWidth = 1010;
				var popHeight = 640;
			    // pop up이 중앙에 위치하게 한다.
			    var TopPosition  = (screen.height/2 - popHeight/2);
			    var LeftPosition = (screen.width/2 - popWidth/2);

			    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
			              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
			    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";

				var param = "isDecoratorName=popupPage"+
							"&maPtRepCommonDTO.strutsAction="+
							"&maPtRepCommonDTO.filterStartDate="+ptDate+
							"&maPtRepCommonDTO.filterEndDate="+ptDate+
							"&maPtRepCommonDTO.ptRepStatus="+"V"+
							"&maPtRepCommonDTO.filterEqlocId="+workRptPtcostListForm.elements['workRptPtcostListDTO.filterEqlocId'].value+
							"&maPtRepCommonDTO.filterEqlocDesc="+workRptPtcostListForm.elements['workRptPtcostListDTO.filterEqlocDesc'].value;
				//post 전송
				openWindowWithPost(url, "CHART_PT_LIST_POPUP", param, pos);
//					bottomForm.elements['isDecoratorName'].value = "";
				
			}
		}else{
			if(type=='buy')
				alertMessage1('<bean:message key="MESSAGE.MSG0025"/>');
			else if(type=='repair')
				alertMessage1('<bean:message key="MESSAGE.MSG0026"/>');
		}
		
	}
}

/**
 * 부품사용 그리드 초기화
 */
function initUsePtGrid(fromDate,toDate)
{
	var days = getDayInterval(fromDate.replace(/\-/gi, ""),toDate.replace(/\-/gi, ""));
    workRptPtcostListForm.elements['workRptPtcostListDTO.dateArrStr'].value = getDays(fromDate,toDate,days);
    usePtGrid = new dhtmlXGridObject('useptgridbox');
    usePtGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	usePtGrid.setHeader("<bean:message key='LABEL.separation'/>,#cspan"+getDays2(fromDate,toDate,days,lang));
	usePtGrid.setColumnIds("USETYPE,USECNT"+getDays(fromDate,toDate,days));
	usePtGrid.setInitWidths("100,100"+getWords(days,"100"));
	usePtGrid.setColAlign("left,left"+getWords(days,"center"));
	usePtGrid.setColTypes("ro,ro"+getWords(days,"ron"));
	for(var i=3; i<=days+3;i++){
		usePtGrid.setNumberFormat("0,000",i); 
	}
	usePtGrid.setColumnColor(getWeekendColor("USETYPE,USECNT"+getDays(fromDate,toDate,days)));
	usePtGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"useptgridbox"); setRowSpan(usePtGrid,'USETYPE');});
	usePtGrid.attachEvent("onRowSelect",function(id, ind){
		selectedUseId = id;
		selectedUseInd = ind;
	});
	usePtGrid.attachEvent("onRowDblClicked", function(id,ind){
		goUseList(id, ind);
	});
	
	usePtGrid.init();
}


/**
 * 현재 셋팅된 조건으로 값을 조회하여 부품입고 그리드에 셋팅한다.
 */
function findPtGridList()
{
    var url = contextPath + "/workRptPtcostList.do";
    workRptPtcostListForm.elements['strutsAction'].value = '<%=WorkRptPtcostListAction.PT_LIST_FIND%>';

    ptGrid.clearAll();
    setLoading("ptgridbox");
    //부품입고 그리드 초기화
    initPtGrid(workRptPtcostListForm.elements['workRptPtcostListDTO.filterStartDate'].value,workRptPtcostListForm.elements['workRptPtcostListDTO.filterEndDate'].value);
    
    $.post(url,FormQueryString(workRptPtcostListForm), function(_data){
    	ptGrid.parse(_data,findUsePtGridList,"js");
    });
}
/**
 * 현재 셋팅된 조건으로 값을 조회하여 부품사용 그리드에 셋팅한다.
 */
function findUsePtGridList()
{
}


/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	//validation
	if(checkRequireValue("workRptPtcostListDTO.filterStartDate","<bean:message key='LABEL.overhaulDate'/>")) return;
	if(checkRequireValue("workRptPtcostListDTO.filterEndDate","<bean:message key='LABEL.overhaulDate'/>")) return;
	if(checkTwoDate(workRptPtcostListForm.elements['workRptPtcostListDTO.filterStartDate'],
			workRptPtcostListForm.elements['workRptPtcostListDTO.filterEndDate'])) return;
	if(checkRequireValue("workRptPtcostListDTO.filterEqlocDesc","<bean:message key='LABEL.eqLocDesc'/>")) return;
	
	//검색 기간 제한 
	var days = getDayInterval(workRptPtcostListForm.elements['workRptPtcostListDTO.filterStartDate'].value.replace(/\-/gi, ""),
			workRptPtcostListForm.elements['workRptPtcostListDTO.filterEndDate'].value.replace(/\-/gi, ""));
	if(days>30){
		alertMessage1("<bean:message key='MESSAGE.MSG0011'/>");
		return;
	}

	workRptPtcostListForm.elements['workRptPtcostListDTO.deptId'].value = workRptPtcostListForm.elements['workRptPtcostListDTO.filterEqlocId'].value;
	workRptPtcostListForm.elements['workRptPtcostListDTO.deptDesc'].value = workRptPtcostListForm.elements['workRptPtcostListDTO.filterEqlocDesc'].value;
	
    findPtGridList();
	
}
/**
 * 주말 row 색 변경.
 */
function getWeekendColor(str){
	var strArr = str.split(",");
	str = "";
	for(var i=0; i<strArr.length;i++){
		var day = strArr[i].replace(/\-/gi, "");
		//일요일
		if(new Date(day.substring(0, 4), day.substring(4, 6) - 1, day.substring(6)).getDay()==0){
			str +=",#f8f8f8";
		}
		//토요일
		else if(new Date(day.substring(0, 4), day.substring(4, 6) - 1, day.substring(6)).getDay()==6){
			str +=",#f8f8f8";
		}else{
			str +=",";
		}
	}
	
	str = str.substring(1,str.length);
	return str;
}
/**
 * 부품입고 엑셀 다운
 */
 function goPtExcel()
 {
 	excelAction(ptGrid);
 } 
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workRptPtcostList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="workRptPtcostListDTO.deptId"/>
<html:hidden property="workRptPtcostListDTO.filterEqlocId"/>
<html:hidden property="workRptPtcostListDTO.deptDesc"/>
<html:hidden property="workRptPtcostListDTO.dateArrStr"/>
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
				<!-- 설비위치 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.eqLocDesc"/></label>
					<div class="input_box">
						<html:text property="workRptPtcostListDTO.filterEqlocDesc" tabindex="10" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 수리일자 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.overhaulDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="workRptPtcostListDTO.filterStartDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="workRptPtcostListDTO.filterEndDate" tabindex="30" />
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
				<div class="stitle_tx"><bean:message key="LABEL.parts"/></div>
			</div>
			<div class="function_box list">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;">
					</div>
				</div>

				<div class="fb_group2">
					<a href="javascript:goPt();" class="b_standard"><span><bean:message key="BUTTON.REQREPVIEW"/></span></a>
					<a href="javascript:goPtExcel();" class="b_excel"><span><bean:message key="BUTTON.EXCEL"/></span></a>
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="grid_area">
				<div id="ptgridbox" style="width:100%; height:280px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	
</html:form> 
</body>
</html>