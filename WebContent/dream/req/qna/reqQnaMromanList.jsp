<%--===========================================================================
질의 - 목록
author  kim21017
version $Id: reqQnaMromanList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.req.qna.action.MaQnaListAction" %>
<%@ page import="dream.req.qna.action.MaQnaDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ page import="common.bean.User"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 제목-->
<title><bean:message key="MENU.MROMAN"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;

var deptAc;
var mainMngAc;
function loadPage() 
{
    initGrid();
    
//     if(maQnaListForm.elements['maQnaCommonDTO.questionType'].value==null)
//     	maQnaListForm.elements['maQnaCommonDTO.questionType'].value = 'MROMAN';
    
    deptAc = new autoC({"maQnaCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "maQnaCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    mainMngAc = new autoC({"maQnaCommonDTO.filterUserDesc":"emp_name"});
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "maQnaCommonDTO.filterUserId":"emp_id"
    });
    mainMngAc.init();
}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,20);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goOpen();
	});
	
	myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
		maQnaListForm.elements['maQnaCommonDTO.questionId'].value = "";
        return sortColumn("reqQnaMromanList", this, maQnaListForm, "questionId)", ind, direction);
         });
	
	myGrid.attachEvent("onCheck", function(rId,cInd,state){
		
		if(cInd == myGrid.getColIndexById("ISTOP") && !state)
			myGrid.cells(rId,cInd).setValue("Y");
		else if(cInd == myGrid.getColIndexById("ISTOP") && state) {
			myGrid.cells(rId,cInd).setValue("");
		}
	});

	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();
	
	setHeader(myGrid, "gridbox", "goSearch"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/reqQnaMromanList.do";
    maQnaListForm.elements['strutsAction'].value = '<%=MaQnaListAction.QNA_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maQnaListForm), "QUESTIONID","Y");

}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	maQnaListForm.elements['maQnaCommonDTO.questionId'].value = "";	// 검색시 Tab 이동Key Clear
    findGridList('Search', '<%=MaQnaListAction.QNA_LIST_FIND%>');   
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
	maQnaListForm.elements['maQnaCommonDTO.questionId'].value = getValueById(myGrid, selectedId,'QUESTIONID');
	maQnaListForm.elements['maQnaCommonDTO.questionUserId'].value = getValueById(myGrid, selectedId,'QUESTIONUSERID');
// 	maQnaListForm.elements['maQnaCommonDTO.questionType'].value = getValueById(myGrid, selectedId,'QUESTIONTYPE');
	
	goCommonTabPage(maQnaListForm, <%= MaQnaDetailAction.QNA_DETAIL_INIT %>, pageId);
// 	maQnaListForm.elements['maQnaCommonDTO.questionType'].value = "";
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_questionId)
{
// 	if(maQnaListForm.elements['maQnaCommonDTO.questionType'].value==null)
// 		maQnaListForm.elements['maQnaCommonDTO.questionType'].value = 'MROMAN';
	
	maQnaListForm.elements['maQnaCommonDTO.questionId'].value = _questionId;
	findGridList('ReloadRow');
	maQnaListForm.elements['maQnaCommonDTO.questionId'].value = "";
}
/**
 * 상세열기
 */
function goOpen()
{
	goTabPage('reqQnaMromanDetail');	
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    openQuickTabPage(FormQueryString(maQnaListForm), 'reqQnaMromanDetail'); 
} 

 /**
  * 생성
  */
function goCreate()
{
	createValidationCheck(myGrid, "reqQnaMromanDetail" , "goCreateAction");
	maQnaListForm.elements['maQnaCommonDTO.questionUserId'].value = "<%=user.getUserNo()%>";
	
}

function goCreateAction(pageId)
{
// 	if(maQnaListForm.elements['maQnaCommonDTO.questionType'].value==null)
// 		maQnaListForm.elements['maQnaCommonDTO.questionType'].value = 'MROMAN';
	
	maQnaListForm.elements['maQnaCommonDTO.questionId'].value = "";
	goCommonTabPage(maQnaListForm, '', pageId);
}


/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	 maQnaListForm.elements['maQnaCommonDTO.questionId'].value = "";
	 excelServerAction("reqQnaMromanList", maQnaListForm );  
}

/**
 * 삭제
 */
function goDelete(){
	
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'QUESTIONID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

	maQnaListForm.strutsAction.value = '<%=MaQnaListAction.QNA_LIST_DELETE%>';
	var url = contextPath + "/reqQnaMromanList.do";
	
    $.post(url,FormQueryString(maQnaListForm)+delArray , function(_data){
    	afterDelete();
    });
}

  
function afterDelete(){
	goClose('reqQnaMromanDetail');
	//goSearch();
	alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
 }
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/reqQnaMromanList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maQnaCommonDTO.questionId"/>
<html:hidden property="maQnaCommonDTO.questionUserId"/>
<html:hidden property="maQnaCommonDTO.questionType"/>
<html:hidden property="maQnaCommonDTO.filterUserId"/>
<html:hidden property="maQnaCommonDTO.filterDeptId"/>
<html:hidden property="maQnaCommonDTO.isTop"/>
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
		<div class="article_box" >
			<div class="form_box">
				<div class="field">
					<label><bean:message key="LABEL.regNo"/></label>
					<div class="input_box">
						<html:text property="maQnaCommonDTO.filterQuestionNo" tabindex="10"/>
					</div>
				</div>
				<!-- 작성일자 -->
				<div class="field">
					<label><bean:message key="LABEL.regiDate"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="maQnaCommonDTO.filterStartRegDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="maQnaCommonDTO.filterEndRegDate" tabindex="30" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<div class="field">
					<label><bean:message key="LABEL.title"/></label>
					<div class="input_box">
						<html:text property="maQnaCommonDTO.filterQuestionTitle" tabindex="40"/>
					</div>
				</div>
				<!-- 작성자 -->
				<div class="field">
					<label><bean:message key="LABEL.regId"/></label>
					<div class="input_box">
						<html:text property="maQnaCommonDTO.filterUserDesc" tabindex="50"/>
						<p class="open_spop">
                            <a>
                                <span>조회</span>
                            </a>
                        </p>
					</div>
				</div>
				<!-- 부서 -->
				<div class="field">
					<label><bean:message key="LABEL.deptId"/></label>
					<div class="input_box">
						<html:text property="maQnaCommonDTO.filterDeptDesc" tabindex="60"/>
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
		<div class="article_box" >
			<div class="grid_area">
				<div id="gridbox" style="height:270px; background-color:white;"></div>		
			</div>			
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>

