<%--===========================================================================
점검결과수정결재 - 상세
author  kane9529
version $Id$
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<script>
var loadPage_subDetail = loadPage;

//권한 채크 코드 
	loadPage = function(){
		
		loadPage_subDetail();
		setDisableAll();
	}

</script>
<c:import charEncoding="UTF-8" url="/enhance/kac/rpt/rins/edit/kacRptRinsEditDetail.jsp"></c:import>
