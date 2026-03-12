<%--===========================================================================
대시보드 - 유지보수자 현황
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.dashboard.edu.work.action.DbEduWorkAction" %>
<%@ page import="enhance.kac.edu.work.action.EduUserWorkListAction"%> 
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
<title>유지보수자 현황</title>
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
 	var url = contextPath + "/dbEduWork.do";
	dbEduWorkForm.elements['strutsAction'].value = '<%=DbEduWorkAction.DB_EDU_WORK_FIND%>';
    
	$.post(url,FormQueryString(dbEduWorkForm), function(_data){
		afterFindData(_data);
    });
}

function afterFindData(data)
{
	var arr0   = parseXmlDoc(data, 'ARR0'); // 전체 
	var arr1   = parseXmlDoc(data, 'ARR1'); // 일근
	var arr2   = parseXmlDoc(data, 'ARR2'); // 교대근무
	
	document.getElementById("total").innerHTML = '<a onclick=\"goPopup();\">'+arr0+'</a>명'; 
	document.getElementById("allDay").innerHTML = '<a onclick=\"goPopup();\">'+arr1+'</a>명'; 
	document.getElementById("partTime").innerHTML = '<a onclick=\"goPopup();\">'+arr2+'</a>명'; 
}

function goPopup()
{
	var url =  contextPath + "/eduUserWorkList.do";
	var eqLocId = loginUser.eqLocId;
	var eqLocDesc = loginUser.eqLocDesc;
	
	var popWidth = 1010;
	var popHeight = 640;
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
    
    var param = "strutsAction=" + '<%=EduUserWorkListAction.BASE_QUICK_SEARCH%>'
                +"&eduUserWorkCommonDTO.filterEqLocId="+eqLocId
                +"&eduUserWorkCommonDTO.filterEqLocDesc="+eqLocDesc
                +"&eduUserWorkCommonDTO.filterWorkEndDateNull=Y"
                +"&ACTION_FUNCTION=goSearch"
                +"&isDecoratorName=popupPage";
    
    openWindowWithPost(url, "DASHBOARD_POPUP", param, pos);
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px;" marginheight="0" marginwidth="0">
<html:form action="/dbEduWork">
<html:hidden property="strutsAction"/>

		<div class="kdb_box kdb_st" style="height:130px;">
			
			<h3><a onclick="goPopup();">유지보수자<br>현황</a></h3>
			<dl>
				<dt>전체</dt><dd id = 'total'></dd>
				<dt>일근</dt><dd id = 'allDay'></dd>
				<dt style="border:none;">교대근무</dt><dd  id = 'partTime' style="border:none;"></dd>
			</dl>
		</div>

</html:form> 
</body>
</html>