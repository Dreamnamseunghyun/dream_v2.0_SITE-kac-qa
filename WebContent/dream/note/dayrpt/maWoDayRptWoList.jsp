<%--===========================================================================
업무일지 - W/O리스트
author  kim21017
version $Id: maWoDayRptWoList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.note.dayrpt.action.MaWoDayRptWoListAction" %> 
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- W/O리스트 -->
<title><bean:message key='TAB.maWoDayRptWoList'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var woAc;
function loadPage() 
{
	initGrid();
	
	woAc = new autoC({"maWoDayRptWoListDTO.multiDesc":"description"});
	woAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	  ,"dept_id":parent.M$('maWoDayRptDetailDTO.deptId').value
	  ,"dept_desc":parent.M$('maWoDayRptDetailDTO.deptDesc').value
	  ,"start_date":parent.M$('maWoDayRptDetailDTO.startDate').value
	  ,"end_date":parent.M$('maWoDayRptDetailDTO.endDate').value
 	});
	woAc.setTable("TAWORKORDER");
	woAc.setAcResultMap({
        "maWoDayRptWoListDTO.multiKey":"wkorId"
    });
	woAc.setMultiSelect(true);   // <<------Enable Multi Select Function (Must not enable in Detail Page)
	woAc.init();
}

var myGrid;
var selectedWoId;
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); 
	myGrid.init();
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		selectedWoId = rowId;
	});
	setHeader(myGrid, "gridbox"); // grid, grid id, callBack
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
    findGridList('Search');   
}

function findGridList(sheetAction)
{
	//id에 값이 없는경우 Grid 조회를 하지않기 위해 return 한다.
	if (maWoDayRptWoListForm.elements['maWoDayRptCommonDTO.wrkDayRptId'].value == '') return;
	
	var form = document.maWoDayRptWoListForm;	
	form.strutsAction.value = '<%=MaWoDayRptWoListAction.LIST_FIND %>';
	
	var url = contextPath + "/maWoDayRptWoList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maWoDayRptWoListForm), "WKORID");

}

 /**
  * 엑셀 다운.
  */
  function goExcel()
  {
  	excelAction(myGrid);
  } 
  /**
   * w/o 상세 열기
   */
  function goWo()
  { 
  	if(selectedId == "undefined" || selectedId == "") return;
  	
  	var wkOrId = getValueById(myGrid, selectedWoId, "WKORID");
  	var param = getValueById(myGrid, selectedWoId, "PARAM");
  	
	var url   = contextPath + "/"+param+".do";

	var popWidth = 1010;
	var popHeight = 640;

    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
    
    var param = "strutsAction=1001&maWoResultMstrCommonDTO.wkOrId="+ wkOrId;
  
    openWindowWithPost(url, "WO_DETAIL", param, pos);
  }
  
  /**
   * 삭제
   */
  function goDelete(){
  	var delArray = getDeletRows(myGrid, 'isDelCheck', 'WRKDAYRPTWOID'); //Grid, check box column seq, pk column seq
  	if(typeof delArray == "undefined"){
  		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
  		return;
  	}
  	
  	maWoDayRptWoListForm.strutsAction.value = '<%=MaWoDayRptWoListAction.LIST_DELETE%>';
  	var url = contextPath + "/maWoDayRptWoList.do";
  	$.post(url,FormQueryString(maWoDayRptWoListForm)+delArray , function(_data){
     		afterDelete();
     	});
  }

  function afterDelete(){
 		goSearch();
    	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
  }

  /**
   * 설비설정 추가 버튼 클릭 시
   */
  function goAddwo()
  {
  	//Open LOV for AC
      woAc.openLov();
  }

  /**
   * Return Selected multi Keys as rtnValueArr[0]
   */
  function setAcLovValue(rtnValueArr, acInputName)
  {
  	//Make Ajax Code..Here.
  	$('[name="maWoDayRptWoListDTO.multiKey"]').val(rtnValueArr[0]); //Multi Selected Key Setting
  	
  	afterSetValue();
  }

  /**
   * 팝업 값 선택 후 DB INSERT
   */
  function afterSetValue(lovType,rtnValue)
  {
  		maWoDayRptWoListForm.strutsAction.value = '<%=MaWoDayRptWoListAction.LIST_INPUT%>';
  		var url = contextPath + "/maWoDayRptWoList.do";
  	
      	$.post(url,FormQueryString(maWoDayRptWoListForm), function(_data){
      		goSearch()
      	});
  }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maWoDayRptWoList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maWoDayRptCommonDTO.wrkDayRptId" />
<html:hidden property="maWoDayRptWoListDTO.wrkDayRptWoId" />
<html:hidden property="maWoDayRptWoListDTO.multiDesc"/><!-- MultiSelect Desc -->
<html:hidden property="maWoDayRptWoListDTO.multiKey"/><!-- MultiSelect Key -->
    <!-- searchbox 박스 Line -->

    <div class="article_box" id="listBox">
           <div class="grid_area">
           	<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
           </div>
 	</div>

</html:form> 
</body>
</html>