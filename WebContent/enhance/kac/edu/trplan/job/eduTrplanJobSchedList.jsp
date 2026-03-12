<%--===========================================================================
직무교육훈련 교과목
author  kim21017
version $Id: eduTrplanJobSchedList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.trplan.job.action.EduTrplanJobSchedListAction" %>
<%@ page import="enhance.kac.edu.trplan.job.action.EduTrplanJobSchedDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 기능정의 -->
<title><bean:message key='TAB.eduTrplanJobSchedList'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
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
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goTabPage("eduTrplanJobSchedDetail");
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id, callBack
}

function afterDisable()
{
	$('.b_wopdf').show();
}

function setDisable()
{
	$('.b_wopdf').show();
	$('.b_excel').hide();
	$('.b_create').hide();
	$('.b_delete').hide();
	$('.b_setting').show();
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{	
	$('.b_wopdf').show();
    findGridList('Search');   
}

function findGridList(sheetAction)
{
	//id에 값이 없는경우 Grid 조회를 하지않기 위해 return 한다.
	if (eduTrplanJobSchedListForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value == '') return;
	
	var form = document.eduTrplanJobSchedListForm;	
	form.strutsAction.value = '<%=EduTrplanJobSchedListAction.EDU_TRPLAN_JOB_SCHED_LIST_FIND %>';
	
	var url = contextPath + "/eduTrplanJobSchedList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduTrplanJobSchedListForm), "EDUSPECIALLISTID");
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(eduSpecialListId)
{
	eduTrplanJobSchedListForm.elements['eduTrplanJobSchedListDTO.eduSpecialListId'].value = eduSpecialListId;
	findGridList('ReloadRow');
	eduTrplanJobSchedListForm.elements['eduTrplanJobSchedListDTO.eduSpecialListId'].value = "";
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
	var form = document.eduTrplanJobSchedListForm;
	 
	form.elements['eduTrplanJobSchedListDTO.eduSpecialId'].value = getValueById(myGrid, selectedId,'EDUSPECIALID');
	form.elements['eduTrplanJobSchedListDTO.eduSpecialListId'].value = getValueById(myGrid, selectedId,'EDUSPECIALLISTID');
	goCommonTabPage(form, <%= EduTrplanJobSchedDetailAction.EDU_TRPLAN_JOB_SCHED_DETAIL_INIT %>, pageId);
	form.elements['eduTrplanJobSchedListDTO.eduSpecialListId'].value = "";
}

function goOpen()
{
	goTabPage('eduTrplanJobSchedDetail');
}

function goCreate()
{
 	createValidationCheck(myGrid, "eduTrplanJobSchedDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduTrplanJobSchedListForm.elements['eduTrplanJobSchedListDTO.eduSpecialListId'].value = "";
	goCommonTabPage(eduTrplanJobSchedListForm, '', pageId);
}
 
function goDelete(){
	var delArray = getDeletRows(myGrid, 'isDelCheck', 'EDUSPECIALLISTID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	eduTrplanJobSchedListForm.strutsAction.value = '<%=EduTrplanJobSchedListAction.EDU_TRPLAN_JOB_SCHED_LIST_DELETE%>';
	var url = contextPath + "/eduTrplanJobSchedList.do";
	
	$.post(url,FormQueryString(eduTrplanJobSchedListForm)+delArray , function(_data){
		afterDelete();
	});
  }
 
function afterDelete(){
	goClose('eduTrplanJobSchedDetail',this);
   	//goSearch();
   	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
   }
   
function goExcel()
{
    //excelAction(myGrid);
	eduTrplanJobSchedListForm.elements['eduTrplanJobSchedListDTO.eduSpecialListId'].value = "";
    excelServerAction("eduTrplanJobSchedList", eduTrplanJobSchedListForm );
}

function goWopdf()
{
	/*
	var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'EDUSPECIALLISTID'); //Grid, check box column seq, pk column seq
    if(typeof selArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }
    
    var selectArray = selArray.substring(1,selArray.length).split("&");
    var selectStr='';
    for(var i=0; i<selectArray.length;i++){
        selectStr +=","+selectArray[i].split("=")[1];
    }
    */
	
    var eduSpecialId = eduTrplanJobSchedListForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value;
    //console.log(loginUser.compNo + ' / ' + eduSpecialId);
    openUbiReport("eduTrplanReport", "compNo="+loginUser.compNo+"&eduSpecialId="+eduSpecialId);
}


//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/eduTrplanJobSchedList">
<html:hidden property="strutsAction"/>
<html:hidden property="eduTrplanJobCommonDTO.eduSpecialId"/>
<html:hidden property="eduTrplanJobCommonDTO.specialStatus"/>
<html:hidden property="eduTrplanJobSchedListDTO.eduSpecialId"/>
<html:hidden property="eduTrplanJobSchedListDTO.eduSpecialListId"/>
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