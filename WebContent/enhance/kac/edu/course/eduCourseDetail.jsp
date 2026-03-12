<%--===========================================================================
교육훈련과정 상세
author  hyosung
version $Id: eduCourseDetail.jsp,v 1.0 2015/12/04 07:26:18 hyosung Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.course.action.EduCourseDetailAction" %>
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
<!-- 교육훈련과정 -->
<title><bean:message key="LABEL.trainDesc"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<script src="<c:url value="/common/smarteditor2/js/service/HuskyEZCreator.js" />" charset="utf-8"></script>
<!-- 공통메뉴 -->
<script language="javascript">
<!--//


//자동완성변수


function loadPage() 
{
	if(eduCourseDetailForm.elements['eduCourseCommonDTO.eduCrsLstType'].value != 'M')
	{
		$('#certLabel').removeClass("check");
		$('#certDiv').hide();
	}
	else
	{
		$('#certDiv').show();
	}

	if(ckCreate(currentPageId))
    {
    	goInput();
    }
    
    setForUpdate();
    setTitle("eduCourseDetailDTO.description");
 
    //자격증
    eduCertAc = new autoC({"eduCourseDetailDTO.eduCertDesc":"eduCertDesc"});
    eduCertAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCertAc.setTable("TAEDUCERT");
    eduCertAc.setKeyName("eduCourseDetailDTO.eduCertId");
    eduCertAc.setAcResultMap({
        "eduCourseDetailDTO.eduCertId":"eduCertId"
    });
    eduCertAc.init();
    
  	//교육구분
    acSysDesc("eduCourseDetailDTO.trTypeDesc","eduCourseDetailDTO.trType","EDUCRSLST_KIND",true);
    //교육종류
    acSysDesc("eduCourseDetailDTO.eduCrsTypeDesc","eduCourseDetailDTO.eduCrsLstType","EDUCRSLST_TYPE",true);
    //사용여부
    acSysDesc("eduCourseDetailDTO.isUse","eduCourseDetailDTO.isUse","IS_USE",true);

 	// 제/개정 화면제어
	//revDisplayCtrl(M$('eduCourseDetailDTO.revisionStatus').value, M$('eduCourseDetailDTO.isLastVersion').value);
 	
    $('.b_revisionhistory').hide();
    $('.b_revcompleted').hide();
    $('.b_revision').hide();
    
    //$('#certDiv').show();
    
	if(eduCourseDetailForm.elements['eduCourseCommonDTO.eduCrsLstType'].value != "")
	{
		eduCourseDetailForm.elements['eduCourseDetailDTO.eduCrsLstType'].value = eduCourseDetailForm.elements['eduCourseCommonDTO.eduCrsLstType'].value;
		eduCourseDetailForm.elements['eduCourseDetailDTO.eduCrsTypeDesc'].value = eduCourseDetailForm.elements['eduCourseCommonDTO.eduCrsLstType'].value;
		valSysDir('eduCourseDetailDTO.eduCrsLstType', 'eduCourseDetailDTO.eduCrsTypeDesc', 'EDUCRSLST_TYPE', true);
	}
}
 
function callListFunc()
{
	//console.log("callFunc");
	if(eduCourseDetailForm.elements['eduCourseDetailDTO.eduCrsLstType'].value != 'M')
	{
		$('#certLabel').removeClass("check");
		$('#certDiv').hide();
	}
	else
	{
		$('#certDiv').show();
	}
}

function afterDisable()
{
	$('.b_colsetting').show();
	$('.b_revisionhistory').show();

	if(M$('eduCourseDetailDTO.isLastVersion').value == "Y")
	{
		$('.b_revision').show();	
	}
	
	//oEditors.getById["eduCourseDetailDTO.goal"].exec("DISABLE_WYSIWYG", []);
}

function afterEnable()
{
	if(M$('eduCourseDetailDTO.revisionStatus').value == "W")
	{
		$('.b_revisionhistory').hide();
		$('.b_revision').hide();	
	} 
	else if(M$('eduCourseDetailDTO.revisionStatus').value == "P")
	{
		$('.b_revision').hide();	
	}
	
	if(M$('eduCourseDetailDTO.isLastVersion').value == "Y")
	{
		//$('.b_save').hide();
		$('.b_revcompleted').hide();
		$('.b_revision').hide();
	}
	
	//oEditors.getById["eduCourseDetailDTO.goal"].exec("ENABLE_WYSIWYG", []);
}
 
/**
 * 입력
 */
function goInput()
{
	//적용버튼 감추기
	$(".b_confirm").css("display","none");
	
	sequenceNextVal('SQAEDUCRSLST_ID');
	/*
	eduCourseDetailForm.elements['eduCourseDetailDTO.isUse'].value="Y";
	eduCourseDetailForm.elements['eduCourseDetailDTO.isLastVersion'].value="Y";
	eduCourseDetailForm.elements['eduCourseDetailDTO.revisionStatus'].value="W";
	valSysDir('eduCourseDetailDTO.revisionStatus', 'eduCourseDetailDTO.revisionStatusDesc', 'REVISION_STATUS', true);
	*/
}

function setSequenceVal(sequenceVal)
{
    eduCourseDetailForm.elements['eduCourseDetailDTO.eduCrsLstId'].value = sequenceVal;
    eduCourseDetailForm.elements['eduCourseCommonDTO.eduCrsLstId'].value = sequenceVal;
    eduCourseDetailForm.elements['eduCourseDetailDTO.eduCrsLstNo'].value = sequenceVal;
}

/*
 * tab페이지로 이동
 */
function goTabPage(pageId) 
{
    var form = document.eduCourseDetailForm;
    goCommonTabPage(form, '' , pageId);
}

/**
 * 저장
 */ 
function goSave()
{
	
	//oEditors.getById["eduCourseDetailDTO.goal"].exec("UPDATE_CONTENTS_FIELD", []);

    //================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;
    var struts=eduCourseDetailForm.strutsAction.value;
    
   if(ckCreate(currentPageId))eduCourseDetailForm.strutsAction.value = "<%=EduCourseDetailAction.EDU_DETAIL_INPUT%>";
    else eduCourseDetailForm.strutsAction.value = '<%=EduCourseDetailAction.EDU_DETAIL_UPDATE%>';
  
    var actionUrl = contextPath + "/eduCourseDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduCourseDetailForm), 'afterSave');
}

/**
 * 저장후 호출
 */
function afterSave(ajaxXmlDoc)
{
	
   //=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    
    if (parent.findGridRow) parent.findGridRow(eduCourseDetailForm.elements['eduCourseCommonDTO.eduCrsLstId'].value);
    getTopPage().afterSaveAll(currentPageId);

  
    setTitle("eduCourseDetailDTO.description");
}

/**
 * 완료
 */ 
function goRevcompleted()
{
	//oEditors.getById["eduCourseDetailDTO.goal"].exec("UPDATE_CONTENTS_FIELD", []);
    if(checkValidation()) return;
	
	var revStatus = eduCourseDetailForm.elements['eduCourseDetailDTO.revisionStatus'].value;
	var objId = eduCourseDetailForm.elements['eduCourseDetailDTO.eduCrsLstId'].value;
	var objNo = eduCourseDetailForm.elements['eduCourseDetailDTO.eduCrsLstNo'].value;
	var revhistId = eduCourseDetailForm.elements['eduCourseDetailDTO.revisionHistId'].value;
 
	revCompleted(revStatus, objId, objNo, revhistId, "EDUCOURSE");
}

function afterRevcompleted(ajaxXmlDoc)
{
	//=====================================
	if (!checkHttpXml(ajaxXmlDoc)) return;
	//=====================================
	alertMessage1("<bean:message key='MESSAGE.CMSG102'/>");
	//조회후 선택!
	if(parent.findGridRow) parent.findGridRow(eduCourseDetailForm.elements['eduCourseCommonDTO.eduCrsLstId'].value);
	if(parent.goTabPage) parent.goTabPage(currentPageId);
}

/**
 * 개정
 */ 
function goRevision()
{
	//oEditors.getById["eduCourseDetailDTO.goal"].exec("UPDATE_CONTENTS_FIELD", []);
    if(checkValidation()) return;

	var revhistId = eduCourseDetailForm.elements['eduCourseDetailDTO.revisionHistId'].value;
	var desc = eduCourseDetailForm.elements['eduCourseDetailDTO.description'].value;
	
	openRev("commRevRevision", revhistId, desc, currentPageId);
}

function goRevisionhistory()
{
	openRevHistory(eduCourseDetailForm.elements['eduCourseDetailDTO.eduCrsLstId'].value, eduCourseDetailForm.elements['eduCourseDetailDTO.eduCrsLstNo'].value);
}

//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduCourseDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduCourseCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseCommonDTO.eduCourseType"/>
<html:hidden property="eduCourseCommonDTO.eduCrsLstType"/>
<html:hidden property="eduCourseDetailDTO.eduCrsLstId"/>
<html:hidden property="eduCourseDetailDTO.trType"/>
<html:hidden property="eduCourseDetailDTO.eduCrsLstType"/>
<html:hidden property="eduCourseDetailDTO.revisionStatus"/>
<html:hidden property="eduCourseDetailDTO.revisionHistId"/>
<html:hidden property="eduCourseDetailDTO.eduCertId"/>

<html:hidden property="eduCourseDetailDTO.isLastVersion"/>
<html:hidden property="eduCourseDetailDTO.revisionStatusDesc"/>

<div class="article_box" id="detailBox">
        <div class="form_box">
          <!--교육과정No -->
           <div class="field">
             <label class="check"><bean:message key="LABEL.eduNo"/></label>
                <div class="input_box">
                  <html:text property="eduCourseDetailDTO.eduCrsLstNo" tabindex="100"/>
                </div>
          </div>
      		<!--  자격증 -->
      		<div class="field" id="certDiv">
          		<label id="certLabel" class="check"><bean:message key="LABEL.certifiDesc"/></label>
          		<div class="input_box">
              		<html:text property="eduCourseDetailDTO.eduCertDesc" tabindex="105"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
          
            <!--교육과정명 -->
           <div class="field">
             <label class="check"><bean:message key="LABEL.trainDesc"/></label>
                <div class="input_box">
                  <html:text property="eduCourseDetailDTO.description" tabindex="110" />
                </div>
          </div>
           
           <!--교육구분 -->
           <div class="field">
             <label><bean:message key="LABEL.trType"/></label>
                <div class="input_box">
                  <html:text property="eduCourseDetailDTO.trTypeDesc" tabindex="120" />
                  <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
          
          <!-- 교육기관  -->
           <div class="field">
                <label><bean:message key="LABEL.trainAgency"/></label>
                <div class="input_box">
                  <html:text property="eduCourseDetailDTO.trainAgency" tabindex="130"    />
                </div>
            </div>
           <!-- 교육종류 -->
           <div class="field">
                <label><bean:message key="LABEL.eduCrsType"/></label>
                <div class="input_read">
                  <html:text property="eduCourseDetailDTO.eduCrsTypeDesc" tabindex="140" readonly="true" />
                  <!-- <p class="open_spop"><a><span>조회</span></a></p> -->
                </div>
            </div>
          <!-- 기간  -->
           <div class="field">
                <label><bean:message key="LABEL.period"/></label>
                <div class="input_box">
                  <html:text property="eduCourseDetailDTO.assignTime" tabindex="145"    />
                </div>
            </div>
            
           <!-- 목표-->
           <div class="field_long">
             <label><bean:message key="LABEL.goal"/></label>
                <div class="input_box">
                  <html:textarea styleId="eduCourseDetailDTO.goal" property="eduCourseDetailDTO.goal" tabindex="150" styleClass="ta50" />
                </div>
          </div>
         
          <!-- 교육방법 -->
           <div class="field_long">
             <label><bean:message key="LABEL.eduMethod"/></label>
                <div class="input_box">
                  <html:textarea styleId="eduCourseDetailDTO.eduMethod" property="eduCourseDetailDTO.eduMethod" tabindex="160" styleClass="ta50" />
                </div>
          </div>
          <!-- 사용여부 -->
           <div class="field">
             <label><bean:message key="LABEL.isUse"/></label>
                <div class="input_box">
                  <html:text property="eduCourseDetailDTO.isUse" tabindex="170"    />
                    <p class="open_spop"><a><span>조회</span></a></p>
                </div>
          </div>
          
           <!-- Revision진행상태 
           <div class="field">
             <label><bean:message key="LABEL.revisionStatus"/></label>
                <div class="input_read">
                  <html:text property="eduCourseDetailDTO.revisionStatusDesc" tabindex="180" readonly="true"/>
                </div>
          </div>
          -->
           <!-- 최신Ver 여부
           <div class="field">
             <label><bean:message key="LABEL.isLastVersion"/></label>
                <div class="input_read">
                  <html:text property="eduCourseDetailDTO.isLastVersion" tabindex="190"   readonly="true" />
                </div>
          </div>
          -->
          
           <!-- 비고 -->
           <div class="field_long">
             <label><bean:message key="LABEL.remark"/></label>
                <div class="input_box">
                  <html:textarea property="eduCourseDetailDTO.remark" tabindex="200" styleClass="ta50" />
                </div>
          </div>
         
       

        </div> <!-- End of Form_box -->
    </div> <!-- End of Article_box -->

</html:form> 
<script type="text/javascript">
var oEditors = [];

var sLang = "ko_KR";	// 언어 (ko_KR/ en_US/ ja_JP/ zh_CN/ zh_TW), default = ko_KR

// 추가 글꼴 목록
//var aAdditionalFontSet = [["MS UI Gothic", "MS UI Gothic"], ["Comic Sans MS", "Comic Sans MS"],["TEST","TEST"]];

/*
var oEditors = [];
nhn.husky.EZCreator.createInIFrame({
    oAppRef: oEditors,
    elPlaceHolder: "eduCourseDetailDTO.goal",
    sSkinURI: "common/smarteditor2/SmartEditor2Skin.html",
    htParams : {
    	bUseToolbar : true,
    	bUseVerticalResizer : false,
    	fOnBeforeUnload : function() {}
    },
    fCreator: "createSEditor2"
});
*/

/* nhn.husky.EZCreator.createInIFrame({
    oAppRef: oEditors,
    elPlaceHolder: "eduCourseDetailDTO.eduMethod",
    sSkinURI: "common/smarteditor2/SmartEditor2Skin.html",
    fCreator: "createSEditor2"
});  */
</script>

</body>
</html>

