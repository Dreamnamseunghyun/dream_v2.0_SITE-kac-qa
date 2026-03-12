<%--===========================================================================
작업그룹 - 목록
author  kim21017
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.org.wrkgrp.action.OrgWrkgrpListAction" %>
<%@ page import="dream.org.wrkgrp.action.OrgWrkgrpDetailAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 작업그룹 -->
<title><bean:message key='MENU.WRKGRP'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
var myGrid;
var empWrkspcNameAc;
function loadPage() 
{
    initGrid();
    
    /** 대상자*/
//     empWrkspcNameAc = new autoC({"orgWrkgrpCommonDTO.filterEmpwrkspcName":"empwrkspcName"});
//     empWrkspcNameAc.setAcConditionMap({
//         "comp_no":loginUser.compNo
//      });
//     empWrkspcNameAc.setAcDConditionMap({
//         "wrkspc_type":"orgWrkgrpCommonDTO.filterWrkspcType"
//     });
//     empWrkspcNameAc.setTable("TAEMPWRKSPC");
//     empWrkspcNameAc.setAcResultMap({
//         "orgWrkgrpCommonDTO.filterEmpwrkspcId":"emp_id"
//         ,"orgWrkgrpCommonDTO.filterWrkspcGrade":"wrkspc_grade"
//         ,"orgWrkgrpCommonDTO.filterWrkspcGradeDesc":"wrkspcGradeDesc"
//         ,"orgWrkgrpCommonDTO.filterWrkspcType":"wrkspc_type"
//         ,"orgWrkgrpCommonDTO.filterWrkspcTypeDesc":"wrkspcTypeDesc"
//     });
//     empWrkspcNameAc.init();
    
    empWrkspcNameAc = new autoC({"orgWrkgrpCommonDTO.filterEmpwrkspcName":"empName"});
    empWrkspcNameAc.setAcConditionMap({
        "comp_no":loginUser.compNo
     });
    empWrkspcNameAc.setTable("TAEMP");
    empWrkspcNameAc.setAcResultMap({
        "orgWrkgrpCommonDTO.filterEmpwrkspcId":"emp_id"
    });
    empWrkspcNameAc.init();
    
    /**작업그룹 */
    acSysDesc("orgWrkgrpCommonDTO.filterWrkGroupDesc","orgWrkgrpCommonDTO.filterWrkGroup","WRK_GROUP");
    /** 전문분야*/
    acSysDesc("orgWrkgrpCommonDTO.filterWrkspcTypeDesc","orgWrkgrpCommonDTO.filterWrkspcType","WRKSPC_TYPE");
    /** 기술등급*/
    acSysDesc("orgWrkgrpCommonDTO.filterWrkspcGradeDesc","orgWrkgrpCommonDTO.filterWrkspcGrade","WRKSPC_GRADE");
}
function afterAutoCmpt(code)
{
       if(code=='orgWrkgrpCommonDTO.filterWrkspcTypeDesc')
       {
    	   orgWrkgrpListForm.elements['orgWrkgrpCommonDTO.filterEmpwrkspcId'].value="";
    	   orgWrkgrpListForm.elements['orgWrkgrpCommonDTO.filterEmpwrkspcName'].value="";
    	   orgWrkgrpListForm.elements['orgWrkgrpCommonDTO.filterWrkspcGrade'].value="";
    	   orgWrkgrpListForm.elements['orgWrkgrpCommonDTO.filterWrkspcGradeDesc'].value="";
        }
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
        orgWrkgrpListForm.elements['orgWrkgrpCommonDTO.wrkgroupId'].value = "";
        return sortColumn("orgWrkgrpList", this, orgWrkgrpListForm, "wrkgroupId)", ind, direction);
         }); */
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();
    
    setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
	 var url = contextPath + "/orgWrkgrpList.do";
	 orgWrkgrpListForm.elements['strutsAction'].value = '<%=OrgWrkgrpListAction.WKCTR_LIST_FIND%>';
	 doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(orgWrkgrpListForm), "wrkgroupId","Y");
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	orgWrkgrpListForm.elements['orgWrkgrpCommonDTO.wrkgroupId'].value = "";	// 검색시 Tab 이동Key Clear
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
   	orgWrkgrpListForm.elements['orgWrkgrpCommonDTO.wrkgroupId'].value = getValueById(myGrid, selectedId, 'WRKGROUPID');

	goCommonTabPage(orgWrkgrpListForm, <%= OrgWrkgrpDetailAction.WKCTR_DETAIL_INIT %>, pageId);
}


/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(wrkgroupId)
{
	orgWrkgrpListForm.elements['orgWrkgrpCommonDTO.wrkgroupId'].value = wrkgroupId;

    findGridList('ReloadRow');
    
    orgWrkgrpListForm.elements['orgWrkgrpCommonDTO.wrkgroupId'].value = "";
}

/**
 * 상세 열기
 */
function goOpen()
{
    goTabPage('orgWrkgrpDetail');
}

/**
 * 생성
 */
function goCreate()
{
    createValidationCheck(myGrid, "orgWrkgrpDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	orgWrkgrpListForm.elements['orgWrkgrpCommonDTO.wrkgroupId'].value = "";
    goCommonTabPage(orgWrkgrpListForm, '', pageId);
}

/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'WRKGROUPID'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

    orgWrkgrpListForm.strutsAction.value = '<%=OrgWrkgrpListAction.WKCTR_LIST_DELETE%>';
    var url = contextPath + "/orgWrkgrpList.do";
    
    $.post(url,FormQueryString(orgWrkgrpListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
    goClose('orgWrkgrpDetail');
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	orgWrkgrpListForm.elements['orgWrkgrpCommonDTO.wrkgroupId'].value = "";
    excelServerAction("orgWrkgrpList", orgWrkgrpListForm );  
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/orgWrkgrpList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="orgWrkgrpCommonDTO.compNo"/><!-- Key -->
<html:hidden property="orgWrkgrpCommonDTO.wrkgroupId"/><!-- Key -->
<html:hidden property="orgWrkgrpCommonDTO.filterWrkGroup"/>
<html:hidden property="orgWrkgrpCommonDTO.filterWrkspcType"/>
<html:hidden property="orgWrkgrpCommonDTO.filterEmpwrkspcId"/>
<html:hidden property="orgWrkgrpCommonDTO.filterWrkspcGrade"/>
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
	           <!--작업그룹 -->
	           <div class="form_box">
	               <div class="field">
		               <label><bean:message key="LABEL.wkCtr"/></label>
		               <div class="input_box">
		               		<html:text property="orgWrkgrpCommonDTO.filterWrkGroupDesc" tabindex="10"/>
		               		<p class="open_spop"><a><span>조회</span></a></p>
		               </div>
	               </div>
	               <!--전문분야  -->
	               <div class="field">
		               <label><bean:message key="LABEL.wrkspcType"/></label>
                       <div class="input_box">
                            <html:text property="orgWrkgrpCommonDTO.filterWrkspcTypeDesc" tabindex="20"/>
                             <p class="open_spop"><a><span>조회</span></a></p>
                       </div>
               	   </div>
               	   <!-- 대상자 --> 
               	   <div class="field">
                       <label><bean:message key="LABEL.empwrkName"/></label>
                       <div class="input_box">
	                        <html:text property="orgWrkgrpCommonDTO.filterEmpwrkspcName" tabindex="30"/>
	                        <p class="open_spop"><a><span>조회</span></a></p>
                       </div>
                   </div>        
                   <!-- 기술등급 -->   
                   <div class="field">
                      <label><bean:message key="LABEL.facilGrade"/></label>
                      <div class="input_box">
                           <html:text property="orgWrkgrpCommonDTO.filterWrkspcGradeDesc" tabindex="40"/>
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