<%--===========================================================================
상세코드 Popup
author  youngjoo38
version $Id:$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ page import="dream.work.pm.list.action.LovStdWrkPointListAction"%>
<html>
<head>
<!-- 표준점검항목 검색 -->
<title><bean:message key="MENU.StdPmCheckList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- ########## page 상단 공통 : 모든 페이지 적용 ########## --> 

<script language="javascript">
<!--//

//그리드명
var myGrid;
var eqCtgAc;
function loadPage() 
{
	var param = JSON.parse(M$("param").value);
	if(typeof param.eqctg_id != "undefined") 
	{
		lovStdWrkPointListForm.elements['lovStdWrkPointListDTO.eqCtgId'].value = param.eqctg_id;
		lovStdWrkPointListForm.elements['lovStdWrkPointListDTO.eqCtgDesc'].value = param.eqctg_desc;
	}
	
	initGrid();
	
	//설비종류 자동완성
    eqCtgAc = new autoC({"lovStdWrkPointListDTO.eqCtgDesc":"full_desc"});
    eqCtgAc.setTable("TAEQCTG");
    eqCtgAc.setCustomLov("lovEqCtg('lovStdWrkPointListDTO.eqCtgId', 'lovStdWrkPointListDTO.eqCtgDesc')");
    eqCtgAc.setAcResultMap({
        "lovStdWrkPointListDTO.eqCtgId":"eqctg_id"
    });
    eqCtgAc.init();
    //운영중지
		lovStdWrkPointListForm.elements['lovStdWrkPointListDTO.isStopEq'].value = "Y";
    acSysDesc("lovStdWrkPointListDTO.isStopEq","lovStdWrkPointListDTO.isStopEq","IS_STOPEQ");
}

/**
 * 그리드 초기화
 */
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableMultiselect(chkFilter());
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowDblClicked",function(rowId, columnId){
		goConfirm();
	});
	
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();
	setHeader(myGrid, "gridbox", "goSearch", "lovStdWrkPointList"); // grid, grid id
}


/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
	var form = document.lovStdWrkPointListForm;	
	form.strutsAction.value = '<%=LovStdWrkPointListAction.LOV_STD_CHECK_POINT_AC_FIND%>';
	var url = contextPath + "/lovStdWrkPointList.do";
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(lovStdWrkPointListForm));
}

function goSelect(){
	goConfirm();
}

/**
 * 확인
 */
function goConfirm()
{	
	setAcValue(myGrid, "stwrk_point_id");
}
/**
 * 검색
 */
function goSearch()
{
    findGridList('Search');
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
<html:form action="/lovStdWrkPointList" >
	
<html:hidden property="currentPageId"/>
<html:hidden property="keyCode" />
<html:hidden property="chName" />
<html:hidden property="resultCol" />
<html:hidden property="multiSelect"/>
<html:hidden property="codeType" />
<html:hidden property="param" />
<html:hidden property="label" />
<html:hidden property="title" />
<html:hidden property="lovStdWrkPointListDTO.eqCtgId" />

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
                    <!-- 항목번호 -->
					<div class="field">
						<label><bean:message key="LABEL.stdCheckPointNo"/></label>
						    <div class="input_box">
							<html:text property="lovStdWrkPointListDTO.stdCheckPointNo" />
						</div>
					</div>
					<!-- 항목구분 -->
					<div class="field">
						<label><bean:message key="LABEL.pointType"/></label>
                        <div class="input_box">
    						<html:text property="lovStdWrkPointListDTO.checkPointType" />
   						</div>
					</div>
					<!-- 항목 -->
					<div class="field">
						<label><bean:message key="LABEL.prompt"/></label>
						<div class="input_box">
							<html:text property="lovStdWrkPointListDTO.checkPoint" />
						</div>
					</div>
					<!-- 내용 -->
					<div class="field">
						<label><bean:message key="LABEL.contents"/></label>
						<div class="input_box">
							<html:text property="lovStdWrkPointListDTO.checkValue" />
						</div>
					</div>
					<!-- 설비종류 -->
					<div class="field">
						<label><bean:message key="LABEL.type"/></label>
						<div class="input_box">
							<html:text property="lovStdWrkPointListDTO.eqCtgDesc" />
							<p class="open_spop">
								<a>
									<span>조회</span>
								</a>
							</p>
						</div>
					</div>
					<!-- 운영중지 -->
                    <div class="field">
                        <label><bean:message key="LABEL.runStop"/></label>
                        <div class="input_box">
                            <html:text property="lovStdWrkPointListDTO.isStopEq" />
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
			<div class="article_box" id="listBox">
				<div class="grid_area">
					<div id="gridbox" style="width:100%; height:270px; background-color:white;"></div>
				</div>
			</div>
		</div> <!--  End of section_wrap -->
	</html:form> 
</body>
</html>