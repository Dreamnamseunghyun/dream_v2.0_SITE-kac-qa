<%--===========================================================================
개인별 자격증 및 근무이력 Popup
author  hyosung
version $Id: lovEduTrainRecordList.jsp,v 1.1 2016/02/18 09:12:01 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ page import="enhance.kac.edu.trainrecord.action.LovEduTrainRecordListAction"%>
<html>
<head>
<title><bean:message key="LABEL.emp"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- ########## page 상단 공통 : 모든 페이지 적용 ########## --> 

<script language="javascript">
<!--//

var myGrid;
var certGrid;
var workGrid;
var wrkgrpGrid;

var deptAc;
var empAc;

function loadPage() 
{
	initGrid();
	initCertGrid();
	initWorkGrid();
	initWrkgrpGrid();

	//부서세팅
	lovEduTrainRecordListForm.elements['lovEduTrainRecordListDTO.deptId'].value = loginUser.deptId;
	lovEduTrainRecordListForm.elements['lovEduTrainRecordListDTO.deptDesc'].value = loginUser.deptDesc;
	
	//교관
    empAc = new autoC({"lovEduTrainRecordListDTO.empName":"emp_name"});
    empAc.setAcConditionMap({
     "comp_no":loginUser.compNo
       });
    empAc.setTable("TAEMP");
    empAc.setAcResultMap({
        "lovEduTrainRecordListDTO.empId":"emp_id"
    });
    empAc.init();
    
    //부서
    deptAc = new autoC({"lovEduTrainRecordListDTO.deptDesc":"description"});
    deptAc.setAcConditionMap({
     "comp_no":loginUser.compNo
       });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "lovEduTrainRecordListDTO.deptId":"dept_id"
    });
    deptAc.init();

    //자격증
    //자격증
    eduCertAc = new autoC({"lovEduTrainRecordListDTO.eduCertDesc":"eduCertDesc"});
    eduCertAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCertAc.setTable("TAEDUCERT");
    eduCertAc.setAcResultMap({
        "lovEduTrainRecordListDTO.eduCertId":"eduCertId"
    });
    eduCertAc.init();
    
    //시설종류
    eqCtgAc = new autoC({"lovEduTrainRecordListDTO.eqCtgDesc":"description"});
    eqCtgAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eqCtgAc.setTable("TAEQCTG");
    eqCtgAc.setKeyName("lovEduTrainRecordListDTO.eqCtgId");
    eqCtgAc.setAcResultMap({
        "lovEduTrainRecordListDTO.eqCtgId":"eqctg_id"
    });
    eqCtgAc.init();
    
    /**작업그룹 */
    acSysDesc("lovEduTrainRecordListDTO.wrkGroupDesc","lovEduTrainRecordListDTO.wrkGroup","WRK_GROUP",true);
    
}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
    	var empId = myGrid.cells(rowId, myGrid.getColIndexById("EMPID")).getValue();
    	lovEduTrainRecordListForm.elements['lovEduTrainRecordListDTO.selectEmpId'].value = empId;
    	findCertGridList('Search');
    	findWorkGridList('Search');
    	findWrkgrpGridList('Search');
    });
	myGrid.attachEvent("onRowDblClicked",function(rowId, columnId){
		goConfirm();
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();
	setHeader(myGrid, "gridbox", "goSearch", "lovEduTrainRecordList"); // grid, grid id
}

function initCertGrid()
{
	certGrid = new dhtmlXGridObject('certgridbox');
	certGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	certGrid.enableSmartRendering(true,500);
	certGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"certgridbox")}); certGrid.init();
	setHeader(certGrid, "certgridbox"); // grid, grid id
}

function initWorkGrid()
{
	workGrid = new dhtmlXGridObject('workgridbox');
	workGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	workGrid.enableSmartRendering(true,500);
	workGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"workgridbox")}); workGrid.init();
	setHeader(workGrid, "workgridbox"); // grid, grid id
}


function initWrkgrpGrid()
{
	wrkgrpGrid = new dhtmlXGridObject('wrkgrpgridbox');
	wrkgrpGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	wrkgrpGrid.enableSmartRendering(true,500);
	wrkgrpGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"wrkgrpgridbox")}); wrkgrpGrid.init();
	setHeader(wrkgrpGrid, "wrkgrpgridbox"); // grid, grid id
}

function findGridList(sheetAction)
{
	var url = contextPath + "/lovEduTrainRecordList.do";
	lovEduTrainRecordListForm.elements['strutsAction'].value = '<%=LovEduTrainRecordListAction.LOV_EDU_AC_FIND%>';
	
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(lovEduTrainRecordListForm),"EMPID", "Y");
}

function findCertGridList(sheetAction)
{
	certGrid.clearAll();
	var url = contextPath + "/lovEduTrainRecordList.do";
	lovEduTrainRecordListForm.elements['strutsAction'].value = '<%=LovEduTrainRecordListAction.LOV_EDU_AC_CERT_FIND%>';
	
	doGridAction(sheetAction, certGrid, "certgridbox", url, FormQueryString(lovEduTrainRecordListForm),"EDUCERTID");
}

function findWorkGridList(sheetAction)
{
	workGrid.clearAll();
	var url = contextPath + "/lovEduTrainRecordList.do";
	lovEduTrainRecordListForm.elements['strutsAction'].value = '<%=LovEduTrainRecordListAction.LOV_EDU_AC_WORK_FIND%>';
	
	doGridAction(sheetAction, workGrid, "workgridbox", url, FormQueryString(lovEduTrainRecordListForm),"WORKTABLEID");
}


function findWrkgrpGridList(sheetAction)
{
	wrkgrpGrid.clearAll();
	var url = contextPath + "/lovEduTrainRecordList.do";
	lovEduTrainRecordListForm.elements['strutsAction'].value = '<%=LovEduTrainRecordListAction.LOV_EDU_AC_WRKGRP_FIND%>';
	
	doGridAction(sheetAction, wrkgrpGrid, "wrkgrpgridbox", url, FormQueryString(lovEduTrainRecordListForm),"WRKGROUPID");
}

function goSelect(){
	goConfirm();
}

function goConfirm()
{	
	setAcValue(myGrid, "EMPID");
}

function goSearch()
{
	findGridList('Search');
	certGrid.clearAll();
	workGrid.clearAll();
	wrkgrpGrid.clearAll();
}

function goClose()
{
	closeLayerPopup(this);
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<!-- searchbox 박스 Line -->
	<html:form action="/lovEduTrainRecordList" >
	<html:hidden property="lovEduTrainRecordListDTO.selectEmpId"/>
	<html:hidden property="lovEduTrainRecordListDTO.empId"/>
	<html:hidden property="lovEduTrainRecordListDTO.deptId"/>
	<html:hidden property="lovEduTrainRecordListDTO.eqCtgId"/>
	<html:hidden property="lovEduTrainRecordListDTO.eduCertId"/>
	<html:hidden property="lovEduTrainRecordListDTO.wrkGroup"/>
	<html:hidden property="currentPageId"/>
	<html:hidden property="keyCode" /><html:hidden property="chName" />
	<html:hidden property="resultCol" /><html:hidden property="multiSelect"/>
	<html:hidden property="codeType" />
	<html:hidden property="param" />
	<html:hidden property="label" />
	<html:hidden property="title" />
	<html:hidden property="strutsAction" />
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
				<div class="b_line"></div> 
				<div class="fb_group1">
					 
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="form_box">
	             <!-- 교관 -->
	             <div class="field">
	                 <label><bean:message key="LABEL.empName"/></label>
	                 <div class="input_box">
	                     <html:text property="lovEduTrainRecordListDTO.empName" tabindex="35"/>
	                     <p class="open_spop"><a><span>조회</span></a></p>
	                 </div> 
	             </div>
	             <!-- 부서 -->
	             <div class="field">
	                 <label><bean:message key="LABEL.dept"/></label>
	                 <div class="input_box">
	                     <html:text property="lovEduTrainRecordListDTO.deptDesc" tabindex="40"/>
	                     <p class="open_spop"><a><span>조회</span></a></p>
	                 </div> 
	             </div>
	      		<!--  자격증 -->
	      		<div class="field">
	          		<label><bean:message key="LABEL.certifiDesc"/></label>
	          		<div class="input_box">
	              		<html:text property="lovEduTrainRecordListDTO.eduCertDesc" tabindex="45"/>
	              		<p class="open_spop"><a><span>조회</span></a></p>
	          		</div>
	      		</div>
                    <!-- 설비종류 -->
                   <div class="field">
                       <label><bean:message key="LABEL.eqCtg2"/></label>
                       <div class="input_box">
                           <html:text property="lovEduTrainRecordListDTO.eqCtgDesc" tabindex="55"/>
                           <p class="open_spop"><a><span>조회</span></a></p>
                       </div> 
                   </div>
                   <!-- 작업그룹 -->
                    <div class="field">
                       <label><bean:message key="LABEL.wkCtr"/></label>
                       <div class="input_box">
                           <html:text property="lovEduTrainRecordListDTO.wrkGroupDesc" tabindex="65"/>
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
				<div class="b_line"></div> 
				<div class="fb_group1">
				</div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box" id="listBox">
			<div  style="width: 40%; float: left;">
				<div class="grid_area">
					<div id="gridbox" style="width:100%; height:170px; background-color:white;"></div>
				</div>
			</div>
			<div  style="width: 60%; float: right;">
				<div class="grid_area">
					<div id="certgridbox" style="width:100%; height:130px; background-color:white;"></div>
				</div>
				<div class="grid_area">
					<div id="workgridbox" style="width:100%; height:130px; background-color:white;"></div>
				</div>
				<div class="grid_area">
					<div id="wrkgrpgridbox" style="width:100%; height:130px; background-color:white;"></div>
				</div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
	</html:form> 
</body>
</html>