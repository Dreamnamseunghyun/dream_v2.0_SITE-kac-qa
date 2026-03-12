<%--===========================================================================
대시보드 - 관리시설 현황
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.dashboard.equipment.action.DbEquipmentAction" %>
<%@ page import="dream.asset.list.action.MaEqMstrListAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<style>
body
{
    background: none;
}
</style>
<head>
<title>관리시설 현황</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="dashboardChildPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//
function loadPage() 
{
	findData();
}

function findData()
{
	var url = contextPath + "/dbEquipment.do";
	dbEquipmentForm.elements['strutsAction'].value = '<%=DbEquipmentAction.DB_EQUIP_FIND%>';
    
	$.post(url,FormQueryString(dbEquipmentForm), function(_data){
		afterFindData(_data);
    });
}

function afterFindData(data)
{
	var arr0   = parseXmlDoc(data, 'ARR0'); // 항행시설
	var arr1   = parseXmlDoc(data, 'ARR1'); // 부대시설
	var arr2   = parseXmlDoc(data, 'ARR2'); // 교대근무
	
	document.getElementById("as").innerHTML = '<a onclick=\"goPopup(\'as\');\">'+arr0+'</a>개'; 
	document.getElementById("ut").innerHTML = '<a onclick=\"goPopup(\'ut\');\">'+arr1+'</a>개'; 
	document.getElementById("it").innerHTML = '<a onclick=\"goPopup(\'it\');\">'+arr2+'</a>개'; 
}

function goPopup(_type)
{
	if (typeof _type == 'undefined' || null ==_type  || _type == '') return;
	
	var url =  contextPath + "/maEqMstrList.do";
	var eqLocId = loginUser.eqLocId;
	var eqLocDesc = loginUser.eqLocDesc;
    var eqCtgType = _type.toUpperCase();
    var eqCtgTypeDesc = getSysCodeDesc('EQCTG_TYPE', _type.toUpperCase());
    
	var popWidth = 1010;
	var popHeight = 640;
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
    
    var param = "strutsAction=" + '<%=MaEqMstrListAction.BASE_QUICK_SEARCH%>'
                +"&maEqMstrCommonDTO.filterEqLocId="+eqLocId
                +"&maEqMstrCommonDTO.filterEqLocDesc="+eqLocDesc
                +"&maEqMstrCommonDTO.filterEqCtgTypeId="+eqCtgType
                +"&maEqMstrCommonDTO.filterEqCtgTypeDesc="+eqCtgTypeDesc
                +"&ACTION_FUNCTION=goSearch"
                +"&isDecoratorName=popupPage";
    
    openWindowWithPost(url, "DASHBOARD_POPUP", param, pos);
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px;" marginheight="0" marginwidth="0">
<html:form action="/dbEquipment">
<html:hidden property="strutsAction"/>

		<div class="kdb_box kdb_st" style="height:130px;">
				<h3>관리시설<br>현황</h3>
				<dl>
					<dt>항행시설</dt><dd id="as"></dd>
					<dt>부대시설</dt><dd id="ut"></dd>
					<dt style="border:none;">통신시설</dt><dd id="it" style="border:none;"></dd>
				</dl>
			</div>

</html:form> 
</body>
</html>