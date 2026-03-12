<%--===========================================================================
시리얼 Popup
author  hyosung
version $Id: lovChargList.jsp,v 1.1 2016/02/18 09:12:01 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ page import="dream.part.stk.action.LovChargListAction"%>
<html>
<head>
<!-- 교육훈련과정명 -->
<title><bean:message key="LABEL.charg"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- ########## page 상단 공통 : 모든 페이지 적용 ########## --> 

<script language="javascript">
<!--//

//그리드명
var myGrid,wareHouseAc,partNoAc;

function loadPage() 
{
	initGrid();

	
	wareHouseAc = new autoC({"lovChargListDTO.wcodeDesc":"wname"});
    wareHouseAc.setAcDisplay("WNAME");
    wareHouseAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"wh_categ":"PART"
  	   });
    wareHouseAc.setTable("TAWAREHOUSE");
    wareHouseAc.setAcResultMap({
        "lovChargListDTO.wcodeId":"wcode_id"
    });
    //wareHouseAc.setKeyName("lovChargListDTO.wcodeId");
    wareHouseAc.init();
    
    
    partNoAc = new autoC({"lovChargListDTO.partNo":"part_no"});
    partNoAc.setTable("TAPARTS");
    partNoAc.setAcResultMap({
    	"lovChargListDTO.partDesc":"full_desc",
        "lovChargListDTO.partId":"part_id"
    });
    //partNoAc.setKeyName("lovChargListDTO.partId");
    partNoAc.init();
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
	setHeader(myGrid, "gridbox", "goSearch", "lovChargList"); // grid, grid id
}


/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
	var url = contextPath + "/lovChargList.do";
	lovChargListForm.elements['strutsAction'].value = '<%=LovChargListAction.LOV_EDU_AC_FIND%>';
	
	doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(lovChargListForm),"charg","Y");
}

function goSelect(){
	goConfirm();
}

/**
 * 확인
 */
function goConfirm()
{	
	setAcValue(myGrid, "charg");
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
	<html:form action="/lovChargList" >

	<html:hidden property="currentPageId"/>
	<html:hidden property="keyCode" /><html:hidden property="chName" />
	<html:hidden property="resultCol" /><html:hidden property="multiSelect"/>
	<html:hidden property="codeType" />
	<html:hidden property="param" />
	<html:hidden property="label" />
	<html:hidden property="title" />
		
		<html:hidden property="strutsAction" />
		<html:hidden property="lovChargListDTO.partId" />
		<html:hidden property="lovChargListDTO.wcodeId" />
		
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
					<!-- 부품번호 -->
					<div class="field">
						<label><bean:message key="LABEL.partNo"/></label>
						<div class="input_box">
							<html:text property="lovChargListDTO.partNo" tabindex="10" />
							<p class="open_spop">
								<a>
									<span>조회</span>
								</a>
							</p>
						</div>
					</div>
					<!-- 부품명/규격 -->
					<div class="field">
						<label><bean:message key="LABEL.partDesc"/></label>
						<div class="input_box">
							<html:text property="lovChargListDTO.partDesc" tabindex="15" />
						</div>
					</div>
					<!-- 창고 -->
					<div class="field">
						<label><bean:message key="LABEL.useWareHouse"/></label>
						<div class="input_box">
							<html:text property="lovChargListDTO.wcodeDesc" tabindex="30" />
							<p class="open_spop">
								<a>
									<span>조회</span>
								</a>
							</p>
						</div>
					</div>
					<div class="field">
						<!-- desc -->
						<label><bean:message key="LABEL.charg"/></label>
						<div class="input_box">
							<html:text property="lovChargListDTO.charg" />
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
				<div class="grid_area">
					<div id="gridbox" style="width:100%; height:270px; background-color:white;"></div>
				</div>
			</div>
		</div> <!--  End of section_wrap -->
	</html:form> 
</body>
</html>