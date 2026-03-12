<%--===========================================================================
직무교육훈련실기
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.treval.job.action.EduTrevalJobListAction"%> 
<%@ page import="enhance.kac.edu.treval.job.action.EduTrevalJobDetailAction"%>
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
<!-- 교수목록  -->
<title><bean:message key="MENU.TREVALJOB"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;
/** 자동완성 변수 */
var nameAc;
var eduDeptAc;
var eduSpAc;
var eduProfAc;

function loadPage() 
{
    initGrid();	
    
    nameAc = new autoC({"eduTrevalJobCommonDTO.filterEmpName":"emp_name"});
    nameAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    nameAc.setTable("TAEMP");
    nameAc.setAcResultMap({
        "eduTrevalJobCommonDTO.filterEmpId":"emp_id"
    });
    nameAc.init();
    
    eduDeptAc = new autoC({"eduTrevalJobCommonDTO.filterDeptDesc":"description"});
    eduDeptAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduDeptAc.setTable("TADEPT");
    eduDeptAc.setAcResultMap({
        "eduTrevalJobCommonDTO.filterDeptId":"eduDeptId"
    });
    eduDeptAc.init();

    eduProfAc = new autoC({"eduTrevalJobCommonDTO.filterProfName":"eduProfDesc"});
    eduProfAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduProfAc.setTable("TAEDUPROF");
    eduProfAc.setAcResultMap({
        "eduTrevalJobCommonDTO.filterProfId":"eduProfId"
    });
    eduProfAc.init();

    eduSpAc = new autoC({"eduTrevalJobCommonDTO.filterEduSpecialDesc":"eduSpecialDesc"});
    eduSpAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduSpAc.setTable("TAEDUSPECIAL");
    eduSpAc.setAcResultMap({
        "eduTrevalJobCommonDTO.filterEduSpecialId":"eduSpecialId"
    });
    eduSpAc.init();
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

function findGridList(sheetAction)
{
    var url = contextPath + "/eduTrevalJobList.do";
    eduTrevalJobListForm.elements['strutsAction'].value = '<%=EduTrevalJobListAction.EDU_LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduTrevalJobListForm), "eduPracticalId","Y");
}

function goSearch()
{
	eduTrevalJobListForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value = "";     // 검색시 Tab 이동Key Clear
	findGridList('Search');
}

function findGridRow(eduPracticalId)
{
	eduTrevalJobListForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value 	= eduPracticalId;
	findGridList('ReloadRow');
}

function goTabPage(pageId)
{
    tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
    eduTrevalJobListForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value = getValueById(myGrid, selectedId, 'EDUPRACTICALID');
    goCommonTabPage(eduTrevalJobListForm, <%=EduTrevalJobDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduTrevalJobListForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value = '';
}

function goTabDetailPageAction(eduPracticalId)
{
    eduTrevalJobListForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value = eduPracticalId;
    goCommonTabPage(eduTrevalJobListForm, <%=EduTrevalJobDetailAction.EDU_DETAIL_INIT%>, 'eduTrevalJobDetail');
    eduTrevalJobListForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value = '';
}

function goOpen()
{
	goTabPage('eduTrevalJobDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduTrevalJobListForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value = getValueById(myGrid, selectedId, 'EDUPRACTICALID');
    eduTrevalJobListForm.elements['strutsAction'].value = '<%=EduTrevalJobDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduTrevalJobListForm), "eduTrevalJobDetail"); 
} 

function goCreate()
{
	createValidationCheck(myGrid, "eduTrevalJobDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	eduTrevalJobListForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value = "";
    goCommonTabPage(eduTrevalJobListForm, '', pageId);
}

function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'EDUPRACTICALID'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    eduTrevalJobListForm.strutsAction.value = '<%=EduTrevalJobListAction.EDU_LIST_DELETE%>';
    var url = contextPath + "/eduTrevalJobList.do";

    $.post(url,FormQueryString(eduTrevalJobListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('eduTrevalJobDetail');
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

function goExcel()
{
	eduTrevalJobListForm.elements['eduTrevalJobCommonDTO.eduPracticalId'].value = "";
    excelServerAction("eduTrevalJobList", eduTrevalJobListForm );
}

function goEqpdf()
{
	return;
	/*
	 var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'EDUPRACTICALID'); //Grid, check box column seq, pk column seq
	    if(typeof selArray == "undefined"){
	        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
	        return;
	    }
	    
	    var selectArray = selArray.substring(1,selArray.length).split("&");
	    var selectStr='';
	    for(var i=0; i<selectArray.length;i++){
	        selectStr +=","+selectArray[i].split("=")[1];
	    }
	 	
	 	openUbiReport("eduTrevalJob", "compNo="+loginUser.compNo+"&edupracticalId="+selectStr);
	 	*/
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduTrevalJobList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduTrevalJobCommonDTO.eduPracticalId"/>
<html:hidden property="eduTrevalJobCommonDTO.filterEmpId"/>
<html:hidden property="eduTrevalJobCommonDTO.filterDeptId"/>
<html:hidden property="eduTrevalJobCommonDTO.filterEduSpecialId"/>
<html:hidden property="eduTrevalJobCommonDTO.filterProfId"/>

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
                        <label><bean:message key="LABEL.eduPracticalDesc"/></label>
                        <div class="input_box">
                            <html:text property="eduTrevalJobCommonDTO.filterEduPracticalDesc" tabindex="10"/>
                        </div>
                    </div>
                    <div class="field">
                        <label><bean:message key="LABEL.specialDesc"/></label>
                        <div class="input_box">
                            <html:text property="eduTrevalJobCommonDTO.filterEduSpecialDesc" tabindex="40"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div>
                    </div>
                    <div class="field">
                        <label><bean:message key="LABEL.name"/></label>
                        <div class="input_box">
                            <html:text property="eduTrevalJobCommonDTO.filterEmpName" tabindex="30"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div>
                    </div>
                    <div class="field">
                        <label><bean:message key="LABEL.dept"/></label>
                        <div class="input_box">
                            <html:text property="eduTrevalJobCommonDTO.filterDeptDesc" tabindex="40"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div>
                    </div>
                    <div class="field">
                        <label><bean:message key="LABEL.eduProfName"/></label>
                        <div class="input_box">
                            <html:text property="eduTrevalJobCommonDTO.filterProfName" tabindex="40"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div>
                    </div>
					<div class="field">
						<label><bean:message key="LABEL.eduPracticalDate"/></label>
						<div class="calendar_wrap">
							<div class="input_box input_carendar">
								<html:text property="eduTrevalJobCommonDTO.filterStartDate" tabindex="50" />
								<p class="open_calendar"><span>날짜</span></p>
							</div>
							<div class="input_box input_carendar">
								<html:text property="eduTrevalJobCommonDTO.filterEndDate" tabindex="60" />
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