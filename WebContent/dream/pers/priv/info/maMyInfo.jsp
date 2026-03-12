<%--===========================================================================
내정보
author  kim21017
version $Id: maMyInfo.jsp,v 1.5 2014/07/02 04:13:54 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="common.tree.action.TreeAction" %>
<%@ page import="dream.pers.priv.info.action.MaMyInfoAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>
<%
	List list = (List)request.getAttribute("slideFileList");
%>
<html:html>
<head>
<!-- 내정보 -->
<title><bean:message key='MENU.MYINFO'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">

<script language="javascript">// 저장 시 수행되는 action
var saveStrutsAction;

var menuIdAc;
var shiftTypeAc;
var eqLocDescAc;
var plantTypeAc;
var secureTypeAc;
var scrnFontAc;
var isUseAc;
// var wkCtrDescAc;
var eqCtgAc;
var deptAc;
var menuDisAc;
var wareHouseAc;
var slideImage = new Array();
<%
if(list != null)
	for(int i= 0; list.size() > i ; i++)
	{
	    Map map = (Map)list.get(i);
%>
	slideImage.push('<%=(String)map.get("FILE_NAME")%>');
<% 
	}
%>	

function loadPage() 
{
	
	setDetailTitle("<bean:message key='MENU.MYINFO' />",maMyInfoForm.elements['maMyInfoCommonDTO.userNo'].value,maMyInfoForm.elements['maMyInfoCommonDTO.userName'].value," : "," / "); //detail 상단에 button  id/desc 세팅
	goUpdate();
	
	//For Save
	setForUpdate();
    setSlideImage();

	//초기화면
 	menuIdAc = new autoC({"maMyInfoCommonDTO.menuDesc":"description"});
 	menuIdAc.setAcConditionMap({
     	//"is_use":"Y"
   	   });
 	menuIdAc.setTable("TAPMENU");
 	menuIdAc.setAcResultMap({
         "maMyInfoCommonDTO.menuId":"menu_id"
    });
 	menuIdAc.setKeyName("maMyInfoCommonDTO.menuId");
 	menuIdAc.init(); 

	
 	//---------------------------------------------------------------------//
	eqLocDescAc = new autoC({"maMyInfoCommonDTO.eqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setKeyName("maMyInfoCommonDTO.eqLocId");
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setAcResultMap({
        "maMyInfoCommonDTO.eqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
  //---------------------------------------------------------------------//
    plantTypeAc = new autoC({"maMyInfoCommonDTO.plantDesc":"description"});
	plantTypeAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
	plantTypeAc.setKeyName("maMyInfoCommonDTO.plant");
	plantTypeAc.setTable("TAPLANT");
	plantTypeAc.setAcResultMap({
        "maMyInfoCommonDTO.plant":"plant"
    });
	plantTypeAc.init();

	//--------------------작업그룹 명------------------------------------//
//     wkCtrDescAc = new autoC({"maMyInfoCommonDTO.wkCtrDesc":"description"});
//     wkCtrDescAc.setAcConditionMap({
//     	"comp_no":loginUser.compNo,
// 		"is_use":"Y"
//   	   });
//     wkCtrDescAc.setTable("TAWKCTR");
//     wkCtrDescAc.setAcResultMap({
//         "maMyInfoCommonDTO.wkCtrId":"wkctr_id"
//     });
//     wkCtrDescAc.setKeyName("maMyInfoCommonDTO.wkCtrId");
//     wkCtrDescAc.setCustomLov("lovWkCtr('maMyInfoCommonDTO.wkCtrId', 'maMyInfoCommonDTO.wkCtrDesc')");
//     wkCtrDescAc.init();

    //---------------------------------------------------------------------//
    deptAc = new autoC({"maMyInfoCommonDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setKeyName("maMyInfoCommonDTO.filterDeptId");
    deptAc.setAcResultMap({
        "maMyInfoCommonDTO.filterDeptId":"dept_id"
    });
    deptAc.init();

	wareHouseAc = new autoC({"maMyInfoCommonDTO.wcodeDesc":"wname"});
    wareHouseAc.setAcDisplay("WNAME");
    wareHouseAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"wh_categ":"PART"
  	   });
    wareHouseAc.setTable("TAWAREHOUSE");
    wareHouseAc.setAcResultMap({
        "maMyInfoCommonDTO.wcodeId":"wcode_id"
    });
    wareHouseAc.setKeyName("maMyInfoCommonDTO.wcodeId");
    wareHouseAc.init();
    
	acSysDesc("maMyInfoCommonDTO.shiftTypeDesc","maMyInfoCommonDTO.shiftTypeId","SHIFT_TYPE", true);
	acSysDesc("maMyInfoCommonDTO.securGradeDesc","maMyInfoCommonDTO.securGradeId","SECUR_GRADE", true);
	acSysDesc("maMyInfoCommonDTO.scrnFontSizeDesc","maMyInfoCommonDTO.scrnFontSizeId","SCRN_FONT_SIZE", true);
    acSysDesc("maMyInfoCommonDTO.alarmViewYn","maMyInfoCommonDTO.alarmViewYn","IS_USE", true);
    acSysDesc("maMyInfoCommonDTO.eqCtgTypeDesc","maMyInfoCommonDTO.eqCtgTypeId","EQCTG_TYPE", true);
    acSysDesc("maMyInfoCommonDTO.menuDisplayDesc","maMyInfoCommonDTO.menuDisplay","MENU_DISPLAY", true);
}

function goTabPage(pageId)
{
	var form = document.maMyInfoForm;

	if(pageId == "maDocLibList" || pageId == "maPtDocLibList")
    {   
		maMyInfoForm.elements['maDocLibCommonDTO.objectId'].value = maMyInfoForm.elements['maMyInfoCommonDTO.userId'].value;
		maMyInfoForm.elements['maDocLibCommonDTO.objectType'].value = "USERID";  
		maMyInfoForm.elements['maDocLibCommonDTO.securGrade'].value = "3";  // 3등급 기본세팅 
		maMyInfoForm.elements['maDocLibCommonDTO.description'].value = maMyInfoForm.elements['maMyInfoCommonDTO.userName'].value;  
        goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
    }
    else
    	
	goCommonTabPage(form, '' , pageId);
}

/**
 * 저장
 */ 
function goSave()
{
	maMyInfoForm.strutsAction.value = '<%=MaMyInfoAction.MYINFO_DETAIL_UPDATE%>';
	var actionUrl = contextPath + "/maMyInfo.do";
	XMLHttpPost(actionUrl, FormQueryString(maMyInfoForm), 'afterSave');
}

/**
 * detail 상단 ID/DESC
 */
 function setDetailTitle(title,desc1,desc2,and1, and2){
	var detailTitle = document.getElementById('detailTitle');
	detailTitle.innerHTML = title+and1+desc1+and2+desc2;
}
/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
 	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
		
    getTopPage().afterSaveAll(currentPageId);
}
/**
 * 수정버튼을 누른경우
 */
function goUpdate()
{
	
	maMyInfoForm.elements['maMyInfoCommonDTO.userNo'].readOnly		= "true";
	maMyInfoForm.elements['maMyInfoCommonDTO.loginNo'].readOnly		= "true";
	maMyInfoForm.elements['maMyInfoCommonDTO.userName'].readOnly	= "true";
	maMyInfoForm.elements['maMyInfoCommonDTO.userGroup'].readOnly	= "true";
	maMyInfoForm.elements['maMyInfoCommonDTO.regDate'].readOnly		= "true";
	maMyInfoForm.elements['maMyInfoCommonDTO.loginDate'].readOnly	= "true";
}
/**
 * 비밀번호변경
 */
 function goChpw(){
	
	var userId 		= maMyInfoForm.elements['maMyInfoCommonDTO.userId'].value;
	var userNo 		= maMyInfoForm.elements['maMyInfoCommonDTO.userNo'].value;
	var userName 	= maMyInfoForm.elements['maMyInfoCommonDTO.userName'].value;
	changePasswordLayer(userId, userNo, userName);
}


function loadSlideImages()
{
	var url = contextPath + "/maMyInfo.do";

    var oldSAction = maMyInfoForm.elements['strutsAction'].value;
    maMyInfoForm.elements['strutsAction'].value = '<%=MaMyInfoAction.MYINFO_DETAIL_PHOTO%>'

    $.post(url,FormQueryString(maMyInfoForm), function(_data){

    	var jsonObj = JSON.parse(_data);  
		slideImage = new Array()
    	for(var i = 0; jsonObj.length >i ; i++)
    	{
    		slideImage.push(jsonObj[i].FILE_NAME);
    	}
		
		setSlideImage();
    });
    
    maMyInfoForm.elements['strutsAction'].value = oldSAction;
}
 

 /**
  * Attach Images
  */
function goPhoto()
{
	var url =  contextPath + "/maDocImgPopList.do";
    
    var param = "strutsAction=" + '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' +
                "&" + "maDocImgCommonDTO.objectId=" + maMyInfoForm.elements['maMyInfoCommonDTO.userId'].value +
                "&" + "maDocImgCommonDTO.objectType=USERID"+
                "&" + "maDocImgCommonDTO.description="+ maMyInfoForm.elements['maMyInfoCommonDTO.userName'].value +
                "&" + "isDecoratorName=popupPage";
    
    openLayerPopup("maDocImgList", param);	
}

function setSlideImage()
{
	 var change_img_time 	= 5000;	
	 var transition_speed	= 500;
	 
	 $('.img_box').children('img').remove();

	for(var i=0; slideImage.length > i ; i++)
	{
		var onError = "document.forms[0].photo"+i+".src='"+contextPath+"/common/images/ma/no_image.png'";
		$('.img_box').append("<img src='"+contextPath+"/dream/imgSlide/"+slideImage[i]+"' name='photo"+i+"' onerror="+onError+">");
	}
	
	var slideShow = $('.img_box'),
	    listItems = slideShow.children('img'),
	    listLen	  = listItems.length,
        i 		  = 0,
		changeList = function (e) {
			if(typeof e =="undefined") e = 1;
			$('.img_prev,.img_next').hide();
			listItems.eq(i).fadeOut(transition_speed, function () {
				i = i + e;
				if(i < 0) i = listLen - 1;
				if (i == listLen) {
					i = 0;
				}
				$('.img_prev,.img_next').hide();
				listItems.eq(i).fadeIn(transition_speed, function(){
					$('.img_prev,.img_next').show();
				});
			});

        };
		
    listItems.not(':first').hide();
    
   // var go = setInterval(changeList, change_img_time);
	 
	$('.img_prev').on("click",function(e){
	//	clearInterval(go)

		changeList(-1);
	});
	
	$('.img_next').on("click",function(e){
	//	clearInterval(go)

		changeList(1);
	});
}
	

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">

	<html:form action="/maMyInfo" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="maMyInfoCommonDTO.userId" />
	<html:hidden property="maMyInfoCommonDTO.menuId" />
	<html:hidden property="maMyInfoCommonDTO.securGradeId" />
	<html:hidden property="maMyInfoCommonDTO.shiftTypeId" />
	<html:hidden property="maMyInfoCommonDTO.scrnFontSizeId" />
	<html:hidden property="maMyInfoCommonDTO.eqLocId" />
	<html:hidden property="maMyInfoCommonDTO.eqLocDesc" />
	<html:hidden property="maMyInfoCommonDTO.plant" />
    <html:hidden property="maMyInfoCommonDTO.description" />
	<html:hidden property="maMyInfoCommonDTO.plantDesc" />
	<html:hidden property="maMyInfoCommonDTO.wkCtrId" />
	<html:hidden property="maMyInfoCommonDTO.eqCtgTypeId" />
	<html:hidden property="maMyInfoCommonDTO.eqCtgTypeDesc" />
	<html:hidden property="maMyInfoCommonDTO.filterDeptId" />
	<html:hidden property="maMyInfoCommonDTO.menuDisplay" />
	<html:hidden property="maMyInfoCommonDTO.wcodeId" />
	<html:hidden property="maMyInfoCommonDTO.wkCtrDesc" />
	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
    <html:hidden property="maDocLibCommonDTO.objectType" />
    <html:hidden property="maDocLibCommonDTO.securGrade" />
    <html:hidden property="maDocLibCommonDTO.description" />
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx" id="detailTitle"></div>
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
			<div class="form_box">
			<!-- 사진 -->
			<div class="field_img">
				<label><bean:message key="LABEL.photo"/></label>
				<div class="img_box" name="maMyInfoCommonDTO.imgslide">
					<div class="function_box manual"><div class="fb_group1"><a class="b_photo"></a></div> </div>
					<div class="img_prev">
						<a></a>
					</div>
					<div class="img_next">
						<a></a>
					</div>
				</div>
			</div>			
				<!--로그인계정  -->
				<div class="field">
					<label><bean:message key="LABEL.loginNo"/></label>
					<div class="input_read">
						<html:text property="maMyInfoCommonDTO.loginNo" readonly="true"/>
					</div>
				</div>
				<!--사용자 번호  -->
				<div class="field">
					<label><bean:message key="LABEL.userNo"/></label>
					<div class="input_read">
						<html:text property="maMyInfoCommonDTO.userNo" readonly="true"/>
					</div>
				</div>
				<!--사용자명  -->
				<div class="field">
					<label><bean:message key="LABEL.userName"/></label>
					<div class="input_read">
						<html:text property="maMyInfoCommonDTO.userName" readonly="true"/>
					</div>
				</div>
				<!--권  한 -->
				<div class="field">
					<label><bean:message key="LABEL.auth"/></label>
					<div class="input_read">
						<html:text property="maMyInfoCommonDTO.userGroup" readonly="true"/>
					</div>
				</div>
				<!--등록일  -->
				<div class="field">
					<label><bean:message key="LABEL.regDate"/></label>
					<div class="input_read">
						<html:text property="maMyInfoCommonDTO.regDate" readonly="true"/>
					</div>
				</div>
				<!-- 최근접속일 -->
				<div class="field">
					<label><bean:message key="LABEL.lastLoginDate"/></label>
					<div class="input_read">
						<html:text property="maMyInfoCommonDTO.loginDate" readonly="true"/>
					</div>
				</div>
				<!-- 전화번호 -->
				<div class="field">
					<label><bean:message key="LABEL.phone"/></label>
					<div class="input_box">
						<html:text property="maMyInfoCommonDTO.phone" tabindex="10" />
					</div>
				</div>
				<!-- EMAIL -->
				<div class="field">
					<label><bean:message key="LABEL.email"/></label>
					<div class="input_box">
						<html:text property="maMyInfoCommonDTO.email" tabindex="20" />
					</div>
				</div>
				<!--초기화면  -->
				<div class="field">
					<label><bean:message key="LABEL.initPage"/></label>
					<div class="input_box">
						<html:text property="maMyInfoCommonDTO.menuDesc" tabindex="30" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 교대조. -->
				<div class="field">
					<label><bean:message key="LABEL.shiftType"/></label>
					<div class="input_box">
						<html:text property="maMyInfoCommonDTO.shiftTypeDesc" tabindex="40" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 위치 
				<div class="field">
					<label><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="maMyInfoCommonDTO.eqLocDesc" tabindex="50"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				-->
				<!-- 공장. -->
				<!-- 
				<div class="field">
					<label><bean:message key="LABEL.plant"/></label>
					<div class="input_box">
						<html:text property="maMyInfoCommonDTO.plantDesc" tabindex="60" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				-->
				<!-- 창고 -->
				<div class="field">
					<label><bean:message key="LABEL.useWareHouse"/></label>
					<div class="input_box">
						<html:text property="maMyInfoCommonDTO.wcodeDesc" tabindex="60" />
						<p class="open_spop"><a><span>조회</span></a>	</p>
					</div>
				</div>
				<!-- 화면글자크기  -->
				<div class="field hidden">
					<label><bean:message key="LABEL.scrnFontSize"/></label>
					<div class="input_box">
						<html:text property="maMyInfoCommonDTO.scrnFontSizeDesc" tabindex="80" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- Alarm On -->
				<div class="field">
                        <label><bean:message key="LABEL.alarmViewYn"/></label>
                        <div class="input_box">
                           <html:text property="maMyInfoCommonDTO.alarmViewYn" tabindex="90"/>
                            <p class="open_spop">
                                <a>
                                    <span>조회</span>
                                </a>
                            </p>
                      </div>
                   </div> 
				<!-- 관리 설비유형  
				<div class="field">
					<label><bean:message key="LABEL.mngEqCtgType"/></label>
					<div class="input_box">
						<html:text property="maMyInfoCommonDTO.eqCtgTypeDesc" tabindex="110" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				-->
				<!-- 자주보는부서
				<div class="field" id="deptDiv">
					<label><bean:message key="LABEL.favoritesDept"/></label>
					<div class="input_box">
			            <html:text property="maMyInfoCommonDTO.filterDeptDesc" tabindex="120"/>
			            <p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				 -->
				<!-- 메뉴표시  -->
				<div class="field">
					<label><bean:message key="LABEL.menuDisplay"/></label>
					<div class="input_box">
						<html:text property="maMyInfoCommonDTO.menuDisplayDesc" tabindex="130" />
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				
				
			</div> <!-- End of Form_box -->
		</div> <!-- End of Article_box -->
</div>
</html:form>
</body>
</html:html>