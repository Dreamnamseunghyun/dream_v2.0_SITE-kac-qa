    <%--===========================================================================
로그인사용자 - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@page import="dream.mgr.user.action.MaUserPwAction"%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="dream.mgr.user.action.MaUserDetailAction"%>
<html:html>
<head>
<!-- 로그인사용자 -->
<title><bean:message key='LABEL.userId' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript"> // 저장 시 수행되는 action
<!--//
var mainMngAc;
var usrGrpAc;
var initMenuAc;
var isUseAc;
var isMonitorAc;
var shiftTypeAc;
var eqCtgTypeAc;


function loadPage() 
{
    if(ckCreate(currentPageId)) goInput();
    else 
    {
    	goUpdate();
    }
    
    setTitle("maUserDetailDTO.userNo", "maUserDetailDTO.userName");
    
    setForUpdate();
    
    mainMngAc = new autoC({"maUserDetailDTO.empNo":"emp_no"});
    mainMngAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"is_join":"Y"
  	   });
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "maUserDetailDTO.empId":"emp_id",
        "maUserDetailDTO.userName":"emp_name",
        "maUserDetailDTO.empNo":"emp_no"
    });
    mainMngAc.setKeyName("maUserDetailDTO.empId");
    mainMngAc.init();
    
    usrGrpAc = new autoC({"maUserDetailDTO.usrGrpName":"group_name"});
    usrGrpAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    usrGrpAc.setTable("TAUSRGRP");
    usrGrpAc.setKeyName("maUserDetailDTO.usrGrpId");
    usrGrpAc.setAcResultMap({
        "maUserDetailDTO.usrGrpId":"usrgrp_id"
    });
    usrGrpAc.init();
    
    initMenuAc = new autoC({"maUserDetailDTO.initMenuDesc":"description"});
    initMenuAc.setAcConditionMap({
 //   	"comp_no":loginUser.compNo
  	   });
    initMenuAc.setTable("TAPMENU");
    initMenuAc.setKeyName("maUserDetailDTO.initMenuId");
    initMenuAc.setAcResultMap({
        "maUserDetailDTO.initMenuId":"menu_id"
    });
    initMenuAc.init();

    // 사용여부
    acSysDesc("maUserDetailDTO.isUseDesc","maUserDetailDTO.isUse","IS_USE");
    // 잠김여부
    acSysDesc("maUserDetailDTO.isLockedDesc","maUserDetailDTO.isLocked","IS_USE");
    // 교대조
    acSysDesc("maUserDetailDTO.shiftTypeDesc","maUserDetailDTO.shiftTypeId","SHIFT_TYPE", true);
    // 관리설비유형
    acSysDesc("maUserDetailDTO.eqCtgTypeDesc","maUserDetailDTO.eqCtgTypeId","EQCTG_TYPE", true);
    // 모니터링 대상 여부
    acSysDesc("maUserDetailDTO.isMonitor","maUserDetailDTO.isMonitor","IS_USE");
    // 메뉴표시
    acSysDesc("maUserDetailDTO.menuDisplayDesc","maUserDetailDTO.menuDisplayId","MENU_DISPLAY", true);
 	// 기술등급
    acSysDesc("maUserDetailDTO.facilGradeDesc","maUserDetailDTO.facilGradeId","FACIL_GRADE", true);
 	// 성능검사 책임자
    acSysDesc("maUserDetailDTO.isFunc","maUserDetailDTO.isFunc","IS_USE");
 	// 유지보수일지 검토책임자
    acSysDesc("maUserDetailDTO.isWoRpt","maUserDetailDTO.isWoRpt","IS_USE");
 	// 성능점검일지 검토책임자
    acSysDesc("maUserDetailDTO.isFnInsRpt","maUserDetailDTO.isFnInsRpt","IS_USE");

    acSysDesc("maUserDetailDTO.securGradeDesc","maUserDetailDTO.securGrade","SECUR_GRADE", true);
}

/**
 * 입력
 */
function goInput()
{
    sequenceNextVal('SQAUSER_ID');
    maUserDetailForm.elements['maUserDetailDTO.isUse'].value = 'Y';
    maUserDetailForm.elements['maUserDetailDTO.isUseDesc'].value = 'Y';
    maUserDetailForm.elements['maUserDetailDTO.isFunc'].value = 'N';
//    maUserDetailForm.elements['maUserDetailDTO.menuDisplayId'].value = 'EXPAND';
//    maUserDetailForm.elements['maUserDetailDTO.menuDisplayDesc'].value = '펼치기';
}

/**
 * 수정
 */
function goUpdate()
{
    //수정시 등록유형과 등록id readonly설정 
    maUserDetailForm.elements['maUserDetailDTO.userNo'].readOnly = false;
}

function setSequenceVal(sequenceVal)
{
    maUserDetailForm.elements['maUserDetailDTO.userId'].value = sequenceVal;
    maUserDetailForm.elements['maUserDetailDTO.userNo'].value = sequenceVal;
    maUserDetailForm.elements['maUserCommonDTO.userId'].value = sequenceVal;
    

	//교대조 - 주간
	maUserDetailForm.elements['maUserDetailDTO.shiftTypeDesc'].value = "DAY";
	valSysDir('maUserDetailDTO.shiftTypeId', 'maUserDetailDTO.shiftTypeDesc', 'SHIFT_TYPE', true);
}

/**
 * usrGrpNo 중복 체크
 */
function valUserNo()
{
    isValid = 0;
   
    if(maUserDetailForm.strutsAction.value == '0')
    {
        var actionUrl = contextPath + "/maUserDetail.do";
        var param =  "&strutsAction=" + '<%= MaUserDetailAction.USER_DETAIL_CHECK %>'
                  +  "&" + FormQueryString(maUserDetailForm);
        XMLHttpPostVal(actionUrl, param, 'setValidUserNo');
    }
}

/**
 * valUserNo()실행 후 호출
 */
var isValid = 0;
function setValidUserNo(ajaxXmlDoc)
{
    isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
    
    if(isValid != '0')
    {
        maUserDetailForm.elements['maUserDetailDTO.userNo'].value = '';
        maUserDetailForm.elements['maUserDetailDTO.userNo'].focus();
        
        // 중복되었습니다.
        alertMessage1("<bean:message key='MESSAGE.MSG0009' />");
    }
}

/**
 * 저장
 */ 
function goSave()
{
    //================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;
    
    //strutsAction 셋팅.
    if(ckCreate(currentPageId)) maUserDetailForm.strutsAction.value = "<%=MaUserDetailAction.USER_DETAIL_INPUT%>";
    else maUserDetailForm.strutsAction.value = '<%=MaUserDetailAction.USER_DETAIL_UPDATE%>';
    
    var actionUrl = contextPath + "/maUserDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(maUserDetailForm), 'afterSave');
}

 /**
  * 저장후 호출
  */
 function afterSave(ajaxXmlDoc)
 {
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     maUserDetailForm.elements['maUserCommonDTO.userId'].value = maUserDetailForm.elements['maUserDetailDTO.userId'].value;

     if (parent.findGridRow)	parent.findGridRow(maUserDetailForm.elements['maUserCommonDTO.userId'].value);
     setTitle("maUserDetailDTO.userNo", "maUserDetailDTO.userName");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
 }
 
 /**
  * 비밀번호변경
  */
 function goChpw()
 {
    var userId      = maUserDetailForm.elements['maUserCommonDTO.userId'].value;
    var userNo      = maUserDetailForm.elements['maUserCommonDTO.userNo'].value;
    var userName    = maUserDetailForm.elements['maUserCommonDTO.userName'].value;
    chgPwLayer(userId, userNo, userName);
}

/**
 * 비밀번호 변경 팝업
 */
function chgPwLayer(userId,userNo,userName)
{
    var url = contextPath + "/maUserPw.do";

    var popWidth = 910;
    var popHeight = 680;

    // pop up이 중앙에 위치하게 한다.
    var TopPosition  = (screen.height/2 - popHeight/2);
    var LeftPosition = (screen.width/2 - popWidth/2);

    var pos = "width=" + popWidth + ",height=" + popHeight + "" +
              ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
    pos = pos + ",toolbar=no, scrollbars=no, status=no";
    var strutsVal= "<%=MaUserPwAction.USER_PW_INIT%>";
    var param = "strutsAction="+strutsVal+"&maUserCommonDTO.userId="+userId+"&maUserPwDTO.userId="+userId+"&maUserPwDTO.userName="+userName+"&maUserPwDTO.userNo="+userNo;
    openLayerPopup("maUserPw", param);
}
//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/maUserDetail" >
<html:hidden property="strutsAction"/>
<html:hidden property="maUserCommonDTO.compNo" />
<html:hidden property="maUserCommonDTO.userId" />
<html:hidden property="maUserCommonDTO.userNo" />
<html:hidden property="maUserCommonDTO.userName" />
<html:hidden property="maUserDetailDTO.userId" />
<html:hidden property="maUserDetailDTO.empId" />
<html:hidden property="maUserDetailDTO.initMenuId" />
<html:hidden property="maUserDetailDTO.usrGrpId" />
<html:hidden property="maUserDetailDTO.isUse" />
<html:hidden property="maUserDetailDTO.shiftTypeId" />
<html:hidden property="maUserDetailDTO.eqCtgTypeId" />
<html:hidden property="maUserDetailDTO.menuDisplayId" />
<html:hidden property="maUserDetailDTO.facilGradeId" />
<html:hidden property="maUserDetailDTO.isLocked" />
<html:hidden property="maUserDetailDTO.securGrade" />

<div class="article_box" id="detailBox">
    <div class="form_box">
        <div class="field">
	 	    <label class="check"><bean:message key="LABEL.userId"/></label>
			<div id="usrNoDiv" class="input_box">
				<html:text property="maUserDetailDTO.userNo" 
				    onblur="valUserNo();" tabindex="1"/>
			</div>
	   	</div>
	   	<div class="field">
	        <label class="check"><bean:message key="LABEL.empNo"/></label> 
            <div class="input_box">
                <html:text property="maUserDetailDTO.empNo" tabindex="10"/>
                <p class="open_spop"><a><span>조회</span></a></p>
            </div>
	    </div>
		<div class="field"> 
			<label class="check"><bean:message key="LABEL.userName"/></label>
			<div class="input_box">
				<html:text property="maUserDetailDTO.userName" tabindex="20"/>
			</div>
		</div>
		<div class="field">
			<label><bean:message key="LABEL.mphone"/></label>
			<div class="input_box">
				<html:text property="maUserDetailDTO.mphone" tabindex="30"/>
			</div>
		</div>
		<div class="field">
		    <label class="check"><bean:message key="LABEL.userGroup"/></label>
            <div class="input_box">
                <html:text property="maUserDetailDTO.usrGrpName" tabindex="40"/>
                <p class="open_spop"><a><span>조회</span></a></p>
            </div>
		</div>
		<div class="field">
			<label><bean:message key="LABEL.email"/></label>
			<div class="input_box">
				<html:text property="maUserDetailDTO.email" tabindex="50"/>
			</div>
		</div>
		<div class="field">
			<label class="check"><bean:message key="LABEL.menuId"/></label>
            <div class="input_box">
                <html:text property="maUserDetailDTO.initMenuDesc" tabindex="60"/>
                <p class="open_spop"><a><span>조회</span></a></p>
            </div>
		</div>
		<div class="field">
			<label><bean:message key="LABEL.isJoin"/></label>
            <div class="input_box">
                <html:text property="maUserDetailDTO.isUseDesc" tabindex="70"/>
                <p class="open_spop">
                    <a>
                        <span>조회</span>
                    </a>
                </p>
            </div>
        </div>
		<div class="field">
			<label><bean:message key="LABEL.regDate"/></label>
			<div class="input_read">
			    <html:text property="maUserDetailDTO.regDate" tabindex="80" readonly="true"/>
			</div>
        </div>
		<div class="field">
		   <label><bean:message key="LABEL.loginDate"/></label>
		   <div class="input_read">
		       <html:text property="maUserDetailDTO.loginDate" tabindex="90" readonly="true"/>
		   </div>
	    </div>
	    <div class="field">
			<label><bean:message key="LABEL.isMonitor"/></label>
            <div class="input_box">
                <html:text property="maUserDetailDTO.isMonitor" tabindex="90"/>
                <p class="open_spop">
                    <a>
                        <span>조회</span>
                    </a>
                </p>
            </div>
        </div>
		<!-- 교대조. -->
		<div class="field">
			<label><bean:message key="LABEL.shiftType"/></label>
			<div class="input_box">
				<html:text property="maUserDetailDTO.shiftTypeDesc" tabindex="100" />
				<p class="open_spop"><a><span>조회</span></a></p>
			</div>
		</div>
		<!-- 관리 설비유형  -->
		<div class="field">
			<label><bean:message key="LABEL.mngEqCtgType"/></label>
			<div class="input_box">
				<html:text property="maUserDetailDTO.eqCtgTypeDesc" tabindex="110" />
				<p class="open_spop"><a><span>조회</span></a></p>
			</div>
		</div>
		<!-- 메뉴표시  -->
		<div class="field">
			<label><bean:message key="LABEL.menuDisplay"/></label>
			<div class="input_box">
				<html:text property="maUserDetailDTO.menuDisplayDesc" tabindex="120" />
				<p class="open_spop"><a><span>조회</span></a></p>
			</div>
		</div>
		<!-- 성능검사책임자  -->
		<div class="field">
			<label><bean:message key="LABEL.funcInsManager"/></label>
			<div class="input_box">
				<html:text property="maUserDetailDTO.isFunc" tabindex="130" />
				<p class="open_spop"><a><span>조회</span></a></p>
			</div>
		</div>
		<!-- 유지보수일지 검토책임자  -->
		<div class="field">
			<label><bean:message key="LABEL.woRptManager"/></label>
			<div class="input_box">
				<html:text property="maUserDetailDTO.isWoRpt" tabindex="140" />
				<p class="open_spop"><a><span>조회</span></a></p>
			</div>
		</div>
		<!-- 성능점검일지 검토책임자  -->
		<div class="field">
			<label><bean:message key="LABEL.fnInsRptManager"/></label>
			<div class="input_box">
				<html:text property="maUserDetailDTO.isFnInsRpt" tabindex="150" />
				<p class="open_spop"><a><span>조회</span></a></p>
			</div>
		</div>
		<!-- 기술등급  -->
		<div class="field">
			<label><bean:message key="LABEL.facilGrade"/></label>
			<div class="input_box">
				<html:text property="maUserDetailDTO.facilGradeDesc" tabindex="160" />
				<p class="open_spop"><a><span>조회</span></a></p>
			</div>
		</div>
		<div class="field">
			<label><bean:message key="LABEL.isLocked"/></label>
            <div class="input_box">
                <html:text property="maUserDetailDTO.isLockedDesc" tabindex="75"/>
                <p class="open_spop">
                    <a>
                        <span>조회</span>
                    </a>
                </p>
            </div>
        </div>
        <div class="field">
			<label><bean:message key="LABEL.secureGrade"/></label>
            <div class="input_box">
                <html:text property="maUserDetailDTO.securGradeDesc" tabindex="185"/>
                <p class="open_spop">
                    <a>
                        <span>조회</span>
                    </a>
                </p>
            </div>
        </div>
	</div> <!-- End of Form_box -->
</div> <!-- End of Article_box -->
</html:form>
</body>
</html:html>
