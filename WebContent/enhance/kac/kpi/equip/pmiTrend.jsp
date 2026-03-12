<%--===========================================================================

author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.asset.synt.saftyeq.action.KacAssetSyntSaftyeqAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<head>
<!--  -->
<title>시설목록</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">

function loadPage() 
{
 	
}

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/pmiTrend">
<html:hidden property="strutsAction"/>
    <!-- searchbox 박스 Line -->
    <div class="section_wrap">
        <div class="sheader_box">
            <div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
			</div>
			<div class="function_box filter not_fold">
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
            <div class="trend_area">
            	<ul>
            		<li><div class="trend_chart"></div><div class="trend_name">chart name</div></li>
            		<li><div class="trend_chart"></div><div class="trend_name">chart name</div></li>
            		<li><div class="trend_chart"></div><div class="trend_name">chart name</div></li>
            		<li><div class="trend_chart"></div><div class="trend_name">chart name</div></li>
            		<li><div class="trend_chart"></div><div class="trend_name">chart name</div></li>
            		<li><div class="trend_chart"></div><div class="trend_name">chart name</div></li>
            		<li><div class="trend_chart"></div><div class="trend_name">chart name</div></li>
            		<li><div class="trend_chart"></div><div class="trend_name">chart name</div></li>
            		<li><div class="trend_chart"></div><div class="trend_name">chart name</div></li>
            		<li><div class="trend_chart"></div><div class="trend_name">chart name</div></li>
            		<li><div class="trend_chart"></div><div class="trend_name">chart name</div></li>
            		<li><div class="trend_chart"></div><div class="trend_name">chart name</div></li>
            	</ul>
            </div>
        </div>
     </div> <!--  End of section_wrap -->

</html:form> 
</body>
</html>