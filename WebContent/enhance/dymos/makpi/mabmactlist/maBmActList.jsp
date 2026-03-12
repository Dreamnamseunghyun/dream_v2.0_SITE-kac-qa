<%--===========================================================================
고장조치작업
author  kim21017
version $Id: maBmActList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.dymos.makpi.mabmactlist.action.MaBmActListAction" %>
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
<!-- 고장조치작업 -->
<title><bean:message key='MENU.BMACTLIST'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;

var deptAc;
var equipDescAc;
var eqLocDescAc;
var eqCtgTypeAc;
var isLawEqAc;
var mainMngAc;
var subMngAc;
var empNameAc;

function loadPage() 
{
	//일자 세팅
	maBmActListForm.elements['maBmActListDTO.filterStartDate'].value = getMinusDay(7);
	maBmActListForm.elements['maBmActListDTO.filterEndDate'].value   = getToday();

	//부서정보 세팅
	maBmActListForm.elements['maBmActListDTO.filterDeptId'].value    = loginUser.deptId;
	maBmActListForm.elements['maBmActListDTO.filterDeptDesc'].value  = loginUser.deptDesc;
	//사원 세팅
	maBmActListForm.elements['maBmActListDTO.filterEmpId'].value     = "<%=user.getEmpId()%>";
	maBmActListForm.elements['maBmActListDTO.filterEmpDesc'].value   = "<%=user.getEmpName()%>";
	if(loginUser.eqLocId!='null'){
		maBmActListForm.elements['maBmActListDTO.filterEqLocId'].value = loginUser.eqLocId;
		maBmActListForm.elements['maBmActListDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
	}
	
    initGrid();
    
	deptAc = new autoC({"maBmActListDTO.filterDeptDesc":"description"});
    deptAc.setAcDisplay("DESCRIPTION");
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "maBmActListDTO.filterDeptId":"dept_id"
    });
    deptAc.init();
    
    equipDescAc = new autoC({"maBmActListDTO.filterEquipDesc":"description"});
    equipDescAc.setAcDisplay("DESCRIPTION");
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
        "maBmActListDTO.filterEquipId":"equip_id"
    });
    equipDescAc.init();
    
    eqLocDescAc = new autoC({"maBmActListDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setAcResultMap({
        "maBmActListDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    eqCtgTypeAc = new autoC({"maBmActListDTO.filterEqCtgDesc":"description"});
    eqCtgTypeAc.setAcDisplay("DESCRIPTION");
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "maBmActListDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();
    
    isLawEqAc = new autoC({"maBmActListDTO.filterIsLawEq":"description"});
    isLawEqAc.setAcDisplay("DESCRIPTION");
    isLawEqAc.setAcConditionMap({
        	"list_type":"IS_USE"
  	   });
    isLawEqAc.setTable("TACDSYSD");
    isLawEqAc.init();
    
    mainMngAc = new autoC({"maBmActListDTO.filterMainMngName":"emp_name"});
    mainMngAc.setAcDisplay("EMP_NAME");
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "maBmActListDTO.filterMainMngId":"emp_id"
    });
    mainMngAc.init();
    
    subMngAc = new autoC({"maBmActListDTO.filterSubMngName":"emp_name"});
    subMngAc.setAcDisplay("EMP_NAME");
    subMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    subMngAc.setTable("TAEMP");
    subMngAc.setAcResultMap({
        "maBmActListDTO.filterSubMngId":"emp_id"
    });
    subMngAc.init();
    
    empNameAc = new autoC({"maBmActListDTO.filterEmpDesc":"emp_name"});
    empNameAc.setAcDisplay("EMP_NAME");
    empNameAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    empNameAc.setTable("TAEMP");
    empNameAc.setAcResultMap({
        "maBmActListDTO.filterEmpId":"emp_id"
    });
    empNameAc.init();

}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox") });
	myGrid.init();
	setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/maBmActList.do";

    maBmActListForm.elements['strutsAction'].value = '<%=MaBmActListAction.BM_LIST_FIND%>';
    
    myGrid.clearAll(); setLoading("gridbox");
    $.post(url,FormQueryString(maBmActListForm), function(_data){
    	myGrid.parse(_data,"js");
    });
}
/**
 * 엑셀 다운.
 */
 function goExcel()
 {
 	excelAction(myGrid);
 }

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	
	//validation
	if(checkRequireValue("maBmActListDTO.filterStartDate","<bean:message key='LABEL.date'/>")) return;
	if(checkRequireValue("maBmActListDTO.filterEndDate","<bean:message key='LABEL.date'/>")) return;
	if(checkTwoDate(maBmActListForm.elements['maBmActListDTO.filterStartDate'],
			maBmActListForm.elements['maBmActListDTO.filterEndDate'])) return;
	if(checkRequireValue("maBmActListDTO.filterDeptDesc","<bean:message key='LABEL.dept'/>")) return;
	
	//검색 기간 제한 
	var days = getDayInterval(maBmActListForm.elements['maBmActListDTO.filterStartDate'].value.replace(/\-/gi, ""),
			maBmActListForm.elements['maBmActListDTO.filterEndDate'].value.replace(/\-/gi, ""));
	//if(days>30){
		//alertMessage1("<bean:message key='MESSAGE.MSG0014'/>");
		//return;
	//}
	
    findGridList('Search', '<%=MaBmActListAction.BM_LIST_FIND%>');   
}

//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maBmActList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="maBmActListDTO.filterDeptId"/>
<html:hidden property="maBmActListDTO.filterEmpId"/>
<html:hidden property="maBmActListDTO.filterMainMngId"/>
<html:hidden property="maBmActListDTO.filterSubMngId"/>
<html:hidden property="maBmActListDTO.filterEqLocId"/>
<html:hidden property="maBmActListDTO.filterEqCtgId"/>
<html:hidden property="maBmActListDTO.filterEquipId"/>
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
				<!-- 부서 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.dept"/></label>
					<div class="input_box">
						<html:text property="maBmActListDTO.filterDeptDesc" tabindex="10"
									onkeydown="validationKeyDown('maBmActListDTO.filterDeptDesc', 'maBmActListDTO.filterDeptId');" />
						<p class="open_spop"><a href="javascript:lovDept('maBmActListDTO.filterDeptId', '', 'maBmActListDTO.filterDeptDesc');"><span>조회</span></a></p>
					</div>
				</div>
				<!-- 일자 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.date"/></label>
					<div class="calendar_wrap">
						<div class="input_box input_carendar">
							<html:text property="maBmActListDTO.filterStartDate" tabindex="20" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
							<html:text property="maBmActListDTO.filterEndDate" tabindex="30" />
							<p class="open_calendar"><span>날짜</span></p>
						</div>
					</div>
				</div>
				<!-- 담당자 -->
				<div class="field">
					<label><bean:message key="LABEL.manager"/></label>
					<div class="input_box">
						<html:text property="maBmActListDTO.filterEmpDesc" tabindex="50"
									onkeydown="validationKeyDown('maBmActListDTO.filterEmpDesc', 'maBmActListDTO.filterEmpId');"/>
						<p class="open_spop"><a href="javascript:lovTable('maBmActListDTO.filterEmpId', 'maBmActListDTO.filterEmpDesc','TAEMPNAME');"><span>조회</span></a></p>
					</div>
				</div>
				<!-- 위치 -->
				<div class="field">
					<label><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="maBmActListDTO.filterEqLocDesc" tabindex="30"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 종류 -->
				<div class="field">
					<label><bean:message key="LABEL.type"/></label>
					<div class="input_box">
						<html:text property="maBmActListDTO.filterEqCtgDesc" tabindex="40"/>
						<p class="open_spop">
							<a href="javascript:lovEqCtg('maBmActListDTO.filterEqCtgId', 'maBmActListDTO.filterEqCtgDesc');">
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 설비-->
				<div class="field">
					<label><bean:message key="LABEL.equipDesc"/></label>
					<div class="input_box">
						<html:text property="maBmActListDTO.filterEquipDesc" tabindex="50"
								onkeydown="validationKeyDown('maBmActListDTO.filterEquipDesc', 'maBmActListDTO.filterEquipId');"/>
						<p class="open_spop">
							<a href="javascript:lovEquip('maBmActListDTO.filterEquipId','maBmActListDTO.filterEquipDesc');">
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 관리자(정) -->
				<div class="field">
					<label><bean:message key="LABEL.mainManager"/></label>
					<div class="input_box">
						<html:text property="maBmActListDTO.filterMainMngName" tabindex="60"
									onkeydown="validationKeyDown('maBmActListDTO.filterMainMngName', 'maBmActListDTO.filterMainMngId');"/>
						<p class="open_spop"><a href="javascript:lovEmp('maBmActListDTO.filterMainMngId', '', 'maBmActListDTO.filterMainMngName');"><span>조회</span></a></p>
					</div>
				</div>
				<!-- 관리자(부) -->
				<div class="field">
					<label><bean:message key="LABEL.subManager"/></label>
					<div class="input_box">
						<html:text property="maBmActListDTO.filterSubMngName" tabindex="70"
									onkeydown="validationKeyDown('maBmActListDTO.filterSubMngName', 'maBmActListDTO.filterSubMngId');"/>
						<p class="open_spop"><a href="javascript:lovEmp('maBmActListDTO.filterSubMngId', '', 'maBmActListDTO.filterSubMngName');"><span>조회</span></a></p>
					</div>
				</div>
				<!-- 법정설비여부 -->
				<div class="field">
					<label><bean:message key="LABEL.isLawEq"/></label>
					<div class="input_box">
						<html:text property="maBmActListDTO.filterIsLawEq" tabindex="80" />
						<p class="open_spop">
							<a href="javascript:lovTable('maBmActListDTO.filterIsLawEq', 'maBmActListDTO.filterIsLawEq','YN');">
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
		<div class="article_box">
			<div class="grid_area">
				<div id="gridbox" style="width:100%; height:410px; background-color:white;"></div>
			</div>
		</div>
	</div> <!--  End of section_wrap -->
</html:form> 
</body>
</html>