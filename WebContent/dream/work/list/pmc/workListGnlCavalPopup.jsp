<%--===========================================================================
검교정상세 측정값 일괄등록
author  kim21017
version $Id: workListGnlCavalPopup.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.list.action.WorkListGnlCavalListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 측정값 -->
<title><bean:message key='LABEL.regBatchCalibVal'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

function loadPage() 
{
	initGrid();
}

var myGrid;
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.setHeader("<bean:message key='LABEL.seqNo'/>,<bean:message key='LABEL.ISDELCHECK'/>,<bean:message key='LABEL.calibPointType'/>,<bean:message key='LABEL.calibPoint'/>,<bean:message key='LABEL.allowValue'/>,<bean:message key='LABEL.asFound'/>,#cspan,#cspan,<bean:message key='LABEL.asLeft'/>,#cspan,#cspan,ID");
	myGrid.attachHeader(["#rspan","#rspan","#rspan","#rspan","#rspan","<bean:message key='LABEL.asfStdValue'/>","<bean:message key='LABEL.asfCalValue'/>","<bean:message key='LABEL.asfDiffValue'/>","<bean:message key='LABEL.aslStdValue'/>","<bean:message key='LABEL.aslCalValue'/>","<bean:message key='LABEL.aslDiffValue'/>","#rspan"]);
	myGrid.setColumnIds("SEQNO,ISDELCHECK,CLIBPOINTTYPEDESC,CALIBPOINT,ALLOWVALUE,ASFSTDVALUE,ASFCALVALUE,ASFDIFFVALUE,ASLSTDVALUE,ASLCALVALUE,ASLDIFFVALUE,WOCALIBGNLVALUEID");
	myGrid.setInitWidths("60,60,120,80,80,80,80,80,80,80,80,80");
	myGrid.setColAlign("center,center,left,center,center,center,center,center,center,center,center,center");
	myGrid.setColTypes("cntr,ch,ro,ro,ro,ro,edn,ro,ro,edn,ro,ro");
	myGrid.setNumberFormat("0,000.00",6,".",",");
	myGrid.setNumberFormat("0,000.00",9,".",",");
	myGrid.attachEvent("onEditCell",function(stage,id,index,new_value,old_value){
		if(index == 1) return true;
		if(index == 6){
			if(new_value=='') myGrid.cells(id, 7).setValue('');
			else{
				var basicVal = parseFloat(myGrid.cells(id, 5).getValue());
				var newVal   = parseFloat(new_value);
				myGrid.cells(id, 7).setValue(parseFloat(basicVal - newVal));
			}
			
			return true;
		}
		if(index == 9){

			if(new_value=='') myGrid.cells(id, 10).setValue('');
			else{
				var basicVal = parseFloat(myGrid.cells(id, 8).getValue());
				var newVal   = parseFloat(new_value);
				myGrid.cells(id, 10).setValue(parseFloat(basicVal - newVal));
			}
			
			return true;
		}
		
	});

	myGrid.enableSmartRendering(true,500);
	myGrid.setColumnHidden(1,true);
	myGrid.setColumnHidden(11,true);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){setCounter(myGrid,"gridbox", true)}); myGrid.init();

	isHeaderLoaded = "Y";
	
	goSearch();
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
	if (workListGnlCavalListForm.elements['maWoResultMstrCommonDTO.wkOrId'].value == '') return;
	
	var form = document.workListGnlCavalListForm;	
	form.strutsAction.value = '<%=WorkListGnlCavalListAction.WORK_LIST_GNL_CAVAL_LIST_FIND %>';
	
	var url = contextPath + "/workListGnlCavalPopup.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workListGnlCavalListForm), "WOCALIBGNLVALUEID");

}

 /**
  * 엑셀 다운.
  */
  function goExcel()
  {
  	excelAction(myGrid);
  }

  function afterRegbatchcalibval()
  {
	  alertMessage1('<bean:message key="MESSAGE.CMSG057"/>');
	  getIframeContent().goSearch();
  }
  
  function goRegbatchcalibval(){
	myGrid.setCheckedRows(1,1);
	myGrid.selectRow(0);
	var allArray = getSelectedAllCol(myGrid,'ISDELCHECK');
	if(typeof allArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	workListGnlCavalListForm.strutsAction.value = '<%= WorkListGnlCavalListAction.WORK_LIST_GNL_BATCH_SAVE %>';
	var url = contextPath + "/workListGnlCavalPopup.do";
	$.post(url,FormQueryString(workListGnlCavalListForm)+"&allArray="+allArray , function(_data){
		afterRegbatchcalibval();
		});
	}
  
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/workListGnlCavalList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maWoResultMstrCommonDTO.wkOrId"/><!-- Key -->
<html:hidden property="maWoResultMstrCommonDTO.pmCalibStdTpId"/>
<html:hidden property="maWoResultMstrCommonDTO.wocalibgnlvalueId"/>
    <!-- searchbox 박스 Line -->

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