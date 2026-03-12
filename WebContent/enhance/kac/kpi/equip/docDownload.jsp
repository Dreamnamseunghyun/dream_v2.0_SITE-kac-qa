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
<html:form action="/docDownload">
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
            <div class="grid_area">
                <div id="gridbox" style="width:100%; height:600px; background-color:white;">
                
					<div class="ap_wrap">
						<div class="ab_home"><a href="#"><span>home</span></a></div> 					
						<div class="line_group">
							<div class="lon" style="left:130px ; top:232px; width:650px; height:1px; border-width:0 0 3px 0;"></div>
							<div class="lon" style="left:130px ; top:232px; width:190px; height:120px; border-width:0 3px 3px 0;"></div>
							<div class="lon" style="left:130px ; top:352px; width:190px; height:120px; border-width:0 3px 3px 0;"></div>
							<div class="lon" style="left:120px ; top:120px; width:1px; height:100px; border-width:0 0 0 3px;"></div>
							<div class="lon" style="left:520px ; top:120px; width:1px; height:100px; border-width:0 0 0 3px;"></div>
							<div class="lon" style="left:630px ; top:90px; width:50px; height:140px; border-width:3px 0 0 3px;"></div>
							<div class="lon" style="left:740px ; top:120px; width:1px; height:300px; border-width:0 0 0 3px;"></div>
							<div class="lon" style="left:720px ; top:232px; width:200px; height:1px; border-width:0 0 3px 0;"></div>
							<div class="lon" style="left:850px ; top:233px; width:100px; height:120px; border-width:0 0 3px 3px;"></div>
							<div class="lon" style="left:520px; top:232px; width:200px; height:180px; border-width:0 0 3px 3px;"></div>
						</div>
					
						<div class="abox_group">
						
							<div class="abox go_left" style="left:30px ; top:50px;">
								<a href="#">
									<div class="inner">
										<p><span class="ap_title">설비등록</span></p>
									</div>
								</a> 
							</div>
							
							<div class="abox go_left" style="left:430px ; top:50px;">
								<a href="#">
									<div class="inner">
										<p><span class="ap_title">예방수리</span></p>
									</div>
								</a> 
							</div>
							
							<div class="abox go_left" style="left:650px ; top:50px;">
								<a href="#">
									<div class="inner">
										<p><span class="ap_title">작업허가</span></p>
									</div>
								</a> 
							</div>
							
							<div class="abox" style="left:30px ; top:200px;">
								<a href="#">
									<div class="inner">
										<p><span class="ap_title">수리요청</span><span class="ap_num">3</span></p>
									</div>
								</a> 
							</div>
							
							<div class="abox" style="left:230px ; top:200px;">
								<a href="#">
									<div class="inner">
										<p><span class="ap_title">수리요청접수</span><span class="ap_num">5</span></p>
									</div>
								</a> 
							</div>
				
							<div class="abox" style="left:430px ; top:200px;">
								<a href="#">
									<div class="inner">
										<p><span class="ap_title">수리작업계획</span><span class="ap_num">4</span></p>
									</div>
								</a> 
							</div>
							
							<div class="abox" style="left:650px ; top:200px;">
								<a href="#">
									<div class="inner">
										<p><span class="ap_title">수리작업실행</span><span class="ap_num">4</span></p>
									</div>
								</a> 
							</div>
							
							<div class="abox" style="left:30px ; top:320px;">
								<a href="#">
									<div class="inner">
										<p><span class="ap_title">설비Alarm</span><span class="ap_num">20</span></p>
									</div>
								</a> 
							</div>	
							
							<div class="abox disbox" style="left:900px ; top:200px;">
								<div class="inner">
									<p><span class="ap_title">분석지표</span></p>
								</div>
							</div>
							
							<div class="abox go_left" style="left:30px ; top:450px;">
								<a href="#">
									<div class="inner">
										<p><span class="ap_title">예방점검</span></p>
									</div>
								</a> 
							</div>
							
							<div class="abox go_right" style="left:650px ; top:380px;">
								<a href="#">
									<div class="inner">
										<p><span class="ap_title">부품출고</span></p>
									</div>
								</a> 
							</div>
							
							<div class="abox go_right" style="left:900px ; top:320px;">
								<a href="#">
									<div class="inner">
										<p><span class="ap_title">부품수리</span></p>
									</div>
								</a> 
							</div>
						</div>
					</div>
                
                </div>
            </div>
        </div>
     </div> <!--  End of section_wrap -->

</html:form> 
</body>
</html>