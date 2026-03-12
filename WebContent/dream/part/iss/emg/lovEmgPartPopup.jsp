<%--===========================================================================
긴급출고 Popup
author  jung7126
version $Id: lovEmgPartPopup.jsp,v 1.1 2016/02/18 09:12:01 ssong Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ page import="dream.part.iss.emg.action.LovEmgPartListAction"%>
<html>
<head>
<!-- 긴급출고 -->
<title><bean:message key="MENU.PTEMG"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<script language="javascript">
<!--//

//그리드명
var myGrid;

function loadPage() 
{

	lovEmgPartListForm.elements['lovEmgPartListDTO.recByName'].value = loginUser.empName;
	lovEmgPartListForm.elements['lovEmgPartListDTO.recBy'].value = loginUser.empId;
	
	initGrid();
}

/**
 * 그리드 초기화
 */
function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowDblClicked",function(rowId, columnId){
		//goConfirm();
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

	setHeader(myGrid, "gridbox", "goSearch", "lovEmgPartList"); // grid, grid id
}


/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList()
{
	var form = document.lovEmgPartListForm;	
	form.strutsAction.value = '<%=LovEmgPartListAction.LOV_EMGPART_FIND%>';
	var url = contextPath + "/lovEmgPartList.do";
	myGrid.clearAll(); setLoading("gridbox");
    $.post(url,FormQueryString(form), function(_data){
    	myGrid.parse(_data,"js");
    });
}

function goSelect()
{
	var selArray = getSelectedRows(myGrid, 'ISDELCHECK', 'ptemgisslistId');
	if(typeof selArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	
	//W/O Create 여부?
	var woDtlPage = getIframeContent().parent;
	if(woDtlPage.ckCreate(woDtlPage.currentPageId)) 
	{
		alertMessage1('<bean:message key="LABEL.saveWo"/>');
		//closeLayerPopup(this);
		return;
	}
	
	goConfirm();
}

/**
 * 확인
 */
function goConfirm()
{	
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'ptemgisslistId'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	
	lovEmgPartListForm.strutsAction.value = '<%=LovEmgPartListAction.LOV_EMGPART_INPUT %>';
	var url = contextPath + "/lovEmgPartList.do";
	$.post(url,FormQueryString(lovEmgPartListForm)+delArray , function(_data){
		getIframeContent().goSearch();
		closeLayerPopup();
    });
	
	/* var returnArray = new Array();
	var selectedId=myGrid.getSelectedRowId();
    if(selectedId==null) return;

	returnArray[0] = getValueById(myGrid, selectedId, 'vendorId'); // ID
    returnArray[1] = getValueById(myGrid, selectedId, 'vendorNo'); // NO
    returnArray[2] = getValueById(myGrid, selectedId, 'vendorDesc'); // Desc
    returnArray[3] = getValueById(myGrid, selectedId, 'addrNrepName'); // addrNrepName
    returnArray[4] = getValueById(myGrid, selectedId, 'person'); //person
    returnArray[5] = getValueById(myGrid, selectedId, 'office'); //office;
    returnArray[6] = getValueById(myGrid, selectedId, 'mobile'); //mobile;
    returnArray[7] = getValueById(myGrid, selectedId, 'email'); //email;
	

	var dirType = lovEmgPartListForm.elements['lovEmgPartListDTO.codeType'].value;
	
// 	opener.setLovValue(returnArray, dirType);
    getIframeContent().setLovValue(returnArray, dirType); */
// 	self.close();
//    closeLayerPopup();
}

/**
 * 검색
 */
function goSearch()
{
	findGridList();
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
	<html:form action="/lovEmgPartList" >
		<html:hidden property="strutsAction" />
		<html:hidden property="lovEmgPartListDTO.issueDept"/>
		<html:hidden property="lovEmgPartListDTO.ptemgTaskStatus"/>
		<html:hidden property="lovEmgPartListDTO.recBy"/>
		<html:hidden property="lovEmgPartListDTO.ptemgissStatus"/>
		<html:hidden property="lovEmgPartListDTO.ptemgisslistId"/>
		<html:hidden property="lovEmgPartListDTO.wkorId"/>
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
					<!-- 출고부서 -->
					<div class="field">
						<label><bean:message key="LABEL.issDept"/></label>
						<div class="input_box">
							<html:text property="lovEmgPartListDTO.issueDeptDesc" tabindex="10"
										onkeydown="validationKeyDown('lovEmgPartListDTO.issueDeptDesc', 'lovEmgPartListDTO.issueDept');"/>
							<p class="open_spop"><a href="javascript:lovDept('lovEmgPartListDTO.issueDept', '', 'lovEmgPartListDTO.issueDeptDesc');"><span>조회</span></a></p>
						</div>
					</div>
					
	                <!-- 출고일자 -->
					<div class="field">
						<label><bean:message key="LABEL.issDate"/></label>
						<div class="calendar_wrap">
							<div class="input_box input_carendar">
								<html:text property="lovEmgPartListDTO.issueDateFrom" tabindex="20" />
								<p class="open_calendar"><span>날짜</span></p>
							</div>
							<div class="input_box input_carendar">
								<html:text property="lovEmgPartListDTO.issueDateTo" tabindex="30" />
								<p class="open_calendar"><span>날짜</span></p>
							</div>
						</div>
					</div>
					<!-- 품명/규격 -->
					<div class="field">
						<label><bean:message key="LABEL.partNameSize"/></label>
						<div class="input_box">
							<html:text property="lovEmgPartListDTO.partDesc" tabindex="40"/>
						</div>
					</div>
					<!-- 수령자 -->
					<div class="field">
						<label><bean:message key="LABEL.recBy"/></label>
						<div class="input_box">
							<html:text property="lovEmgPartListDTO.recByName" tabindex="50"
										onkeydown="validationKeyDown('lovEmgPartListDTO.recByName', 'lovEmgPartListDTO.recBy');"/>
							<p class="open_spop"><a href="javascript:lovTable('lovEmgPartListDTO.recBy', 'lovEmgPartListDTO.recByName','TAEMPNAME');"><span>조회</span></a></p>
						</div>
					</div>
					<!-- 출고번호 -->
					<div class="field">
                       <label><bean:message key="LABEL.ptIssListId"/></label>
                       <div class="input_box">
                            <html:text property="lovEmgPartListDTO.filterPtemgisslistId" tabindex="80" />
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
					<div id="gridbox" style="width:100%; height:150px; background-color:white;"></div>
				</div>
			</div>
		</div> <!--  End of section_wrap -->
	</html:form> 
</body>
</html>