<%--===========================================================================
성능확인점검실적
author ghlee
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.kpi.funcins.action.KacKpiFuncInsAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<title><bean:message key="PAGE.kacKpiFuncInsList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">

var myGrid;
var selectedId, selectedInd;
var eqLocDescAc;
/** 자동완성 변수 */
function loadPage() 
{
	kacKpiFuncInsForm.elements['kacKpiFuncInsDTO.filterFromDate'].value = getMinusYear(1)+'-'+getMonth();
	kacKpiFuncInsForm.elements['kacKpiFuncInsDTO.filterToDate'].value = getYear()+'-'+getMonth();
	
    eqLocDescAc = new autoC({"kacKpiFuncInsDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
  	   "comp_no":loginUser.compNo
  	   });
    eqLocDescAc.setKeyName("kacKpiFuncInsDTO.filterEqLocId");
    eqLocDescAc.setAcResultMap({
        "kacKpiFuncInsDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    initGrid(kacKpiFuncInsForm.elements['kacKpiFuncInsDTO.filterFromDate'].value, kacKpiFuncInsForm.elements['kacKpiFuncInsDTO.filterToDate'].value);
}

function getMonths1(fromDate,toDate,months){
    var str = "";
    var arr1 = toDate.split('-');

    toDate = arr1[0]+"-"+(arr1[1].substring(0,1)=="0"?arr1[1].substring(1,2):arr1[1])+"-1";
    arr1 = toDate.split('-');

    for(var i=months; i>=0; i--){
        var dat1 = new Date(arr1[0], arr1[1]-1, arr1[2]);
        var date = getMinusMonth2(dat1,-(i));
        
        var dateArr = date.split("-");
        var dateStr = date.replace(/\-/gi, "");
        var year    = dateArr[0];
        var month   = dateArr[1];
        
        if(i == months) str = year+"-"+month;
        else    str +=","+year+"-"+month; 
    }
    return str;
}

function initGrid(fromDate,toDate)
{
	var months = getMonthInterval(fromDate.replace(/\-/gi, ""),toDate.replace(/\-/gi, ""));
	var dateArrStr = getMonths1(fromDate,toDate,months);
	var dateArr = dateArrStr.split(',');
	var dateHeader = '';
	var dateAttachHeader = '';
	var dateColumnIds = '';
	for(var i in dateArr)
	{
		dateHeader += ","+dateArr[i]+",#cspan";
		dateAttachHeader += ",<bean:message key='LABEL.planCnt'/>,<bean:message key='LABEL.completeCnt'/>";
		dateColumnIds += ","+dateArr[i]+"_PLANCNT,"+dateArr[i]+"_COMPCNT";
	}
	
    kacKpiFuncInsForm.elements['kacKpiFuncInsDTO.dateArrStr'].value = dateArrStr;
	myGrid = new dhtmlXGridObject('gridbox');
// 	myGrid.enableSmartRendering(true,500);
    myGrid.setImageSize(1,1);
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    myGrid.setHeader(",<bean:message key='LABEL.seqNo'/>"
            +",<bean:message key='LABEL.gisaDesc'/>"
            +dateHeader
            );
    myGrid.attachHeader("#rspan"
            +",#rspan"
            +",#rspan"
            +dateAttachHeader
            );
    
    myGrid.setColumnIds("EQLOCID,SEQNO,FULLDESC"+dateColumnIds);
    myGrid.setInitWidths("100,50,400"+getWords(months,"70")+getWords(months,"70"));
    myGrid.setColAlign("left,center,left"+getWords(months,"right")+getWords(months,"right"));
    myGrid.setColTypes("ro,cntr,ro"+getWords(months,"ron")+getWords(months,"ron"));
    myGrid.setColumnHidden(0,true);
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox"); });
    myGrid.init();
    
    isHeaderLoaded[currentPageId+".gridbox"] = "Y";
    setCounter(myGrid,"gridbox");
    
    for(var i = 0; myGrid.getColumnsNum() > i; i++)
    {
        if(myGrid.getColType(i) == "ron") myGrid.setNumberFormat("0,000",i,".",",");
    }
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/kacKpiFuncInsList.do";
    kacKpiFuncInsForm.elements['strutsAction'].value = '<%=KacKpiFuncInsAction.LIST_FIND%>';
    //월별접속현황 그리드 초기화
    initGrid(kacKpiFuncInsForm.elements['kacKpiFuncInsDTO.filterFromDate'].value, kacKpiFuncInsForm.elements['kacKpiFuncInsDTO.filterToDate'].value);
    
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(kacKpiFuncInsForm), "EQLOCID");
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	//validation
    if(checkRequireValue("kacKpiFuncInsDTO.filterFromDate","<bean:message key='LABEL.yyyymm'/>")) return;
    if(checkRequireValue("kacKpiFuncInsDTO.filterToDate","<bean:message key='LABEL.yyyymm'/>")) return;
    if(checkTwoDate(kacKpiFuncInsForm.elements['kacKpiFuncInsDTO.filterFromDate']+"-01",
    		kacKpiFuncInsForm.elements['kacKpiFuncInsDTO.filterToDate']+"-01")) return;
    
    //검색 기간 제한 (최대 1년)
    var months = getMonthInterval(kacKpiFuncInsForm.elements['kacKpiFuncInsDTO.filterFromDate'].value.replace(/\-/gi, ""),
            kacKpiFuncInsForm.elements['kacKpiFuncInsDTO.filterToDate'].value.replace(/\-/gi, ""));
    if(months>12){
        alertMessage1("최대 1년 단위로 검색 가능합니다.");
        return;
    }
    
    findGridList('Search');   
}

/**
 * 엑셀 다운.
 */
function goExcel()
{
	excelAction(myGrid);
}

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/kacKpiFuncInsList">
<html:hidden property="strutsAction"/>
<html:hidden property="kacKpiFuncInsDTO.dateArrStr"/>
<html:hidden property="kacKpiFuncInsDTO.filterEqLocId"/>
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
                        <label><bean:message key="LABEL.eqLocName"/></label>
                        <div class="input_box">
                           <html:text property="kacKpiFuncInsDTO.filterEqLocDesc" tabindex="30"/>
                            <p class="open_spop">
                                <a>
                                    <span>조회</span>
                                </a>
                            </p>
                      </div>
                   </div> 
				<div class="field">
				    <label><bean:message key="LABEL.yyyymm"/></label>
					<div class="calendar_wrap">
				    	<div class="input_box input_carendar">
				       		 <html:text property="kacKpiFuncInsDTO.filterFromDate" tabindex="30" />
				    		<p class="open_mon_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
				    		<html:text property="kacKpiFuncInsDTO.filterToDate" tabindex="40" />
							<p class="open_mon_calendar"><span>날짜</span></p>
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