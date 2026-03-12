<%--===========================================================================
자재출고확정
author  
version $Id: workListRecList.jsp $
since   1.0
======================================================t=====================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.work.list.action.WorkListRecListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 자재출고확정 -->
<title><bean:message key="MENU.PTISS"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid, pointDescAc;
/** 자동완성 변수 */


function loadPage() 
{
	pointDescAc = new autoC({"workListRecListDTO.recptstockId":"recptstockId"});
	pointDescAc.setAcConditionMap({
 	   "recptstock_status":"R",
 	   });
	pointDescAc.setAcDConditionMap({
 	   "part_id":'maWoResultPartDetailDTO.partId',
 	   "wcode_id":'maWoResultPartDetailDTO.wcodeId'
 	   });
	pointDescAc.setTable("TXRECPTSTOCK");
	pointDescAc.setMultiSelect(true);   // <<------Enable Multi Select Function (Must not enable in Detail Page)
	pointDescAc.init();
	
	
	initGrid();	
	
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
       // goOpen();
    });
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id

    //myGrid.setNumberFormat("0,000",getCoumnIdx(myGrid,"userQty"),".",",");
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
	getParentParam();
	
    var url = contextPath + "/workListRecList.do";

    workListRecListForm.elements['strutsAction'].value = '<%=WorkListRecListAction.WOREC_LIST_FIND%>';
    
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(workListRecListForm), "recwopartsId","Y");
    
}

/**
 * 
 */
function goSearch()
{
	//workListRecListForm.elements['maWoResultPartListDTO.partId'].value = $(parent.document).find('[name="maWoResultPartDetailDTO.partId"]').val();
    
    findGridList('Search');
}

function findGridRow(ptisslistSerialId)
{  
	
	//id에 값이 없는경우 Grid 조회를 하지않기 위해 return 한다.
    if (workListRecListForm.elements['maWoResultPartListDTO.partId'].value == '') return;
	workListRecListForm.elements['workListRecListDTO.recwopartsId'].value=ptisslistSerialId;
	findGridList('ReloadRow');
	
}

function setAcLovValue(rtnValueArr, acInputName)
{
	if(typeof rtnValueArr == "undefined" || rtnValueArr  == ""){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
	
	$('[name="workListRecListDTO.recptstockId"]').val(rtnValueArr);
	
	workListRecListForm.strutsAction.value = '<%=WorkListRecListAction.WOREC_INSERT%>';
    var url = contextPath + "/workListRecList.do";

    $.post(url,FormQueryString(workListRecListForm) , function(_data){
    	goSearch();
    });
}

function getParentParam()
{
	var ifm = getIframeContent();

	var partId = $(ifm.document).find('[name="maWoResultPartDetailDTO.partId"]').val();
	var wcodeId = $(ifm.document).find('[name="maWoResultPartDetailDTO.wcodeId"]').val();
	
	workListRecListForm.elements['maWoResultPartDetailDTO.partId'].value = partId;
	workListRecListForm.elements['maWoResultPartDetailDTO.wcodeId'].value = wcodeId;
}

function goUseparts()
{
	getParentParam();
	
	//Open LOV for AC
	pointDescAc.openLov();
}


/**
 * 삭제
 */
function goDelete()
{
    var delArray = getDeletRows(myGrid, 'isDelCheck','recwopartsId'); //Grid, check box column seq, pk column seq
    
    
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}

    workListRecListForm.strutsAction.value = '<%=WorkListRecListAction.WOREC_LIST_DELETE%>';
    var url = contextPath + "/workListRecList.do";

    $.post(url,FormQueryString(workListRecListForm)+delArray , function(_data){
        afterDelete();
    });
}

function afterDelete()
{
 	//goClose('workListRecDetail',this);
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/workListRecList">
<html:hidden property="strutsAction"/>
<html:hidden property="maWoResultPartListDTO.woPartId"/> <!--key-->
<html:hidden property="maWoResultPartDetailDTO.woPartId"/> <!--key-->
<html:hidden property="maWoResultPartDetailDTO.partId"/> 
<html:hidden property="maWoResultPartDetailDTO.partGrade"/> 
<html:hidden property="maWoResultPartDetailDTO.wcodeId"/>
<html:hidden property="maWoResultPartDetailDTO.wcode"/>
<html:hidden property="workListRecListDTO.recwopartsId"/> 
<html:hidden property="workListRecListDTO.recptstockId"/>


        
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