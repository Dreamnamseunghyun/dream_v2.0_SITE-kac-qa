<%--===========================================================================
자격증관리 - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.mng.cert.action.EduMngCertDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<%@ page import="common.bean.User"%>
<%
    User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<title><bean:message key='MENU.EDUHIST' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">

<script language="javascript">// 저장 시 수행되는 action

<!--//

var nameAc;
var eduCertAc;

function loadPage() 
{
    if(ckCreate(currentPageId)) 
  	{
    	goInput();
  	}
    else 
    {
    	goUpdate();
    }

    setTitle("eduMngCertDetailDTO.empName","eduMngCertDetailDTO.eduCertDesc");
    
    setForUpdate();
    
    setBtnCtrl();
    
    //성명
    nameAc = new autoC({"eduMngCertDetailDTO.empName":"emp_name"});
    nameAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    nameAc.setTable("TAEMP");
    nameAc.setKeyName("eduMngCertDetailDTO.empId");
    nameAc.setAcResultMap({
        "eduMngCertDetailDTO.empId":"emp_id"
        ,"eduMngCertDetailDTO.deptDesc":"deptDesc"
    });
    nameAc.init();
	
    //자격증
    eduCertAc = new autoC({"eduMngCertDetailDTO.eduCertDesc":"eduCertDesc"});
    eduCertAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCertAc.setTable("TAEDUCERT");
    eduCertAc.setKeyName("eduMngCertDetailDTO.eduCertId");
    eduCertAc.setAcResultMap({
        "eduMngCertDetailDTO.eduCertId":"eduCertId"
        ,"eduMngCertDetailDTO.issueAuth":"issueAuth"
        ,"eduMngCertDetailDTO.eduCertNo":"eduCertNo"
        ,"eduMngCertDetailDTO.certEqDesc":"certEqDesc"
    });
    eduCertAc.init();
	
    acSysDesc("eduMngCertDetailDTO.eduUsrCertStatusDesc","eduMngCertDetailDTO.eduUsrCertStatus","EDUUSRCERT_STATUS",true);
    acSysDesc("eduMngCertDetailDTO.eduUsrCertTypeDesc","eduMngCertDetailDTO.eduUsrCertType","EDUUSRCERT_TYPE",true);
}

function setBtnCtrl()
{
	var status = M$("eduMngCertDetailDTO.eduUsrCertStatus").value;
	
	if(ckCreate(currentPageId))
	{
		$('.b_certissue').hide();
		$('.b_certexpiry').hide();
		$('.b_certstop').hide();
		$('.b_certcancel').hide();
		$('.b_reportprint').hide();
		$('.b_certlistprint').hide();
		$('.b_revert').hide();
	}
	else
	{
		setDisable();
		
		if(status == "I")//유효
		{
			$('.b_certissue').hide();
			$('.b_certexpiry').show();
			$('.b_certstop').show();
			$('.b_certcancel').show();
			$('.b_save').show();
		    $('.b_revert').hide();
		    
		    setEnable($('#remarkDiv'));
			setEnable($('#acqDateDiv'));
			setEnable($('#validDateDiv'));
			setEnable($('#yearNoDiv'));
			setEnable($('#eduDeptDiv'));
			setEnable($('#rankDiv'));
			setEnable($('#upsDiv'));
			setEnable($('#notiLawDiv'));
			
			$("[name='eduMngCertDetailDTO.remark']").attr("readonly", false);
		} 
		else if(status == "S")//정지
		{
			$('.b_certissue').show();
			$('.b_certexpiry').hide();
			$('.b_certstop').hide();
			$('.b_certcancel').show();
            $('.b_revert').hide();
		    
            setEnable($('#remarkDiv'));

            $("[name='eduMngCertDetailDTO.remark']").attr("readonly", false);
		} 
		else if(status == "C")//취소
		{
			$('.b_certissue').hide();
			$('.b_certexpiry').hide();
			$('.b_certstop').hide();
			$('.b_certcancel').hide();
	        $('.b_revert').show();

	        setEnable($('#remarkDiv'));

            $("[name='eduMngCertDetailDTO.remark']").attr("readonly", false);
		}
		else if(status == "W")//발급대기
		{
			$('.b_certissue').show();
			$('.b_certexpiry').hide();
			$('.b_certstop').hide();
			$('.b_certcancel').hide();
			$('.b_save').show();
            $('.b_revert').hide();
			
			setEnable($('#remarkDiv'));
			setEnable($('#acqDateDiv'));
			setEnable($('#validDateDiv'));
			setEnable($('#yearNoDiv'));
			setEnable($('#eduDeptDiv'));
			
			$("[name='eduMngCertDetailDTO.remark']").attr("readonly", false);
		}
		$('.b_reportprint').show();
		$('.b_certlistprint').show();
	}
}

function goInput()
{
	sequenceNextVal('SQAEDUUSRCERT_ID');
	
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.eduUsrCertTypeDesc'].value = 'A';
    valSysDir('eduMngCertDetailDTO.eduUsrCertType', 'eduMngCertDetailDTO.eduUsrCertTypeDesc', 'EDUUSRCERT_TYPE', true);
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.eduUsrCertStatusDesc'].value = 'I';
    valSysDir('eduMngCertDetailDTO.eduUsrCertStatus', 'eduMngCertDetailDTO.eduUsrCertStatusDesc', 'EDUUSRCERT_STATUS', true);
    
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.issueDate'].value = getToday();
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.expDate'].value = getPlusYearDay(5);
}

function setSequenceVal(sequenceVal)
{
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.eduUsrCertId'].value = sequenceVal;
    eduMngCertDetailForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value = sequenceVal;
}

function goUpdate()
{
}

function goSave()
{
    if(checkValidation()) return;
    
    if(ckCreate(currentPageId)) eduMngCertDetailForm.strutsAction.value = "<%=EduMngCertDetailAction.EDU_MNG_CERT_DETAIL_INPUT%>";
    else eduMngCertDetailForm.strutsAction.value = '<%=EduMngCertDetailAction.EDU_MNG_CERT_DETAIL_UPDATE%>';
    
    var actionUrl = contextPath + "/eduMngCertDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduMngCertDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
     if (!checkHttpXml(ajaxXmlDoc)) return;
     eduMngCertDetailForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value = eduMngCertDetailForm.elements['eduMngCertDetailDTO.eduUsrCertId'].value;

     if (parent.findGridRow)parent.findGridRow(eduMngCertDetailForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value);
     
     setTitle("eduMngCertDetailDTO.empName","eduMngCertDetailDTO.eduCertDesc");
     setBtnCtrl();
     
     getTopPage().afterSaveAll(currentPageId);
     document.getElementById("tabFrameTAB.eduMngCertHistList").contentWindow.findGridList('Search');
}

function goTabPage(pageId)
{
	var form = document.eduMngCertDetailForm;
	if(pageId == "maDocLibList" || pageId == "eduMngCertDocLibList")
	{	
		eduMngCertDetailForm.elements['maDocLibCommonDTO.objectId'].value = eduMngCertDetailForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value;
		eduMngCertDetailForm.elements['maDocLibCommonDTO.objectType'].value = "EDUMNGCERT";
		eduMngCertDetailForm.elements['maDocLibCommonDTO.description'].value = eduMngCertDetailForm.elements['eduMngCertDetailDTO.eduCertDesc'].value;
		goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
	}
	else
	{
		goCommonTabPage(form, '' , pageId);
	}
}

function getPlusYearDay(year1) 
{
	var gubun = "-";
	
	today = new Date();

	var year  = today.getFullYear();
	var month = today.getMonth()+1;
	var day   = today.getDate()-1;
	
	if(year1 != '' && year1 != 'undefined')
	{
		year = year + year1;
	}

	if (month < 10)
	{
		month = "0" + month;
	}
	if (day < 10)
	{
		day = "0" + day;
	}
	
	return year+gubun+month+gubun+day;
}

//자격증 발급
function goCertissue()
{
    if(checkValidation()) return;
    var struts=eduMngCertDetailForm.strutsAction.value;
    
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.eduUsrCertStatus'].value = 'I';
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.issueDate'].value = getToday();
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.expDate'].value = getPlusYearDay(5);

    eduMngCertDetailForm.strutsAction.value = "<%=EduMngCertDetailAction.EDU_MNG_CERT_HIST_ISSUE_INPUT%>";
  
    var actionUrl = contextPath + "/eduMngCertDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduMngCertDetailForm), 'afterCertissue');	
}

function afterCertissue(ajaxXmlDoc)
{
    if (!checkHttpXml(ajaxXmlDoc)) return;

    eduMngCertDetailForm.elements['eduMngCertDetailDTO.eduUsrCertStatusDesc'].value = 'I';
    valSysDir('eduMngCertDetailDTO.eduUsrCertStatus', 'eduMngCertDetailDTO.eduUsrCertStatusDesc', 'EDUUSRCERT_STATUS', true);

    if (parent.findGridRow) parent.findGridRow(eduMngCertDetailForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value);
    getTopPage().afterSaveAll(currentPageId);

    setBtnCtrl();
    setTitle("eduMngCertDetailDTO.empName","eduMngCertDetailDTO.eduCertDesc");
    document.getElementById("tabFrameTAB.eduMngCertHistList").contentWindow.findGridList('Search');
}

//자격증 정지
function goCertstop()
{
    if(checkValidation()) return;
    var struts=eduMngCertDetailForm.strutsAction.value;
    
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.eduUsrCertStatus'].value = 'S';

    eduMngCertDetailForm.strutsAction.value = "<%=EduMngCertDetailAction.EDU_MNG_CERT_HIST_STOP_INPUT%>";
  
    var actionUrl = contextPath + "/eduMngCertDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduMngCertDetailForm), 'afterCertstop');	
}

function afterCertstop(ajaxXmlDoc)
{
    if (!checkHttpXml(ajaxXmlDoc)) return;

    eduMngCertDetailForm.elements['eduMngCertDetailDTO.eduUsrCertStatusDesc'].value = 'S';
    valSysDir('eduMngCertDetailDTO.eduUsrCertStatus', 'eduMngCertDetailDTO.eduUsrCertStatusDesc', 'EDUUSRCERT_STATUS', true);

    if (parent.findGridRow) parent.findGridRow(eduMngCertDetailForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value);
    getTopPage().afterSaveAll(currentPageId);

    setBtnCtrl();
    setTitle("eduMngCertDetailDTO.empName","eduMngCertDetailDTO.eduCertDesc");
    document.getElementById("tabFrameTAB.eduMngCertHistList").contentWindow.findGridList('Search');
}

//자격증 취소
function goCertcancel()
{
    if(checkValidation()) return;
    var struts=eduMngCertDetailForm.strutsAction.value;
    
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.eduUsrCertStatus'].value = 'C';
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.expDateBackup'].value = eduMngCertDetailForm.elements['eduMngCertDetailDTO.expDate'].value;
    
    eduMngCertDetailForm.strutsAction.value = "<%=EduMngCertDetailAction.EDU_MNG_CERT_HIST_CANCEL_INPUT%>";
    
    var actionUrl = contextPath + "/eduMngCertDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduMngCertDetailForm), 'afterCertcancel');	
}

function afterCertcancel(ajaxXmlDoc)
{
    if (!checkHttpXml(ajaxXmlDoc)) return;
    
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.eduUsrCertStatusDesc'].value = 'C';
    valSysDir('eduMngCertDetailDTO.eduUsrCertStatus', 'eduMngCertDetailDTO.eduUsrCertStatusDesc', 'EDUUSRCERT_STATUS', true);
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.expDate'].value = "";
    
    
    if (parent.findGridRow) parent.findGridRow(eduMngCertDetailForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value);
    getTopPage().afterSaveAll(currentPageId);

    setBtnCtrl();
    setTitle("eduMngCertDetailDTO.empName","eduMngCertDetailDTO.eduCertDesc");
    document.getElementById("tabFrameTAB.eduMngCertHistList").contentWindow.findGridList('Search');
}

//자격증 연장
function goCertexpiry()
{
    if(checkValidation()) return;
    var struts=eduMngCertDetailForm.strutsAction.value;
    
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.expDate'].value = getPlusYearDay(5);

    eduMngCertDetailForm.strutsAction.value = "<%=EduMngCertDetailAction.EDU_MNG_CERT_HIST_EXPIRY_INPUT%>";
  
    var actionUrl = contextPath + "/eduMngCertDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduMngCertDetailForm), 'afterCertexpiry');	
}

function afterCertexpiry(ajaxXmlDoc)
{
    if (!checkHttpXml(ajaxXmlDoc)) return;

    eduMngCertDetailForm.elements['eduMngCertDetailDTO.expDate'].value = getPlusYearDay(5);

    if (parent.findGridRow) parent.findGridRow(eduMngCertDetailForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value);
    getTopPage().afterSaveAll(currentPageId);

    setBtnCtrl();
    setTitle("eduMngCertDetailDTO.empName","eduMngCertDetailDTO.eduCertDesc");
    document.getElementById("tabFrameTAB.eduMngCertHistList").contentWindow.findGridList('Search');
}

function goReportprint()
{
	var eduusrcertId=eduMngCertDetailForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value;
	var empId=eduMngCertDetailForm.elements['eduMngCertDetailDTO.empId'].value;
	var type=eduMngCertDetailForm.elements['eduMngCertDetailDTO.eduUsrCertType'].value;
	if(type=='A')
	{
		openUbiReport("Z180F123", "compNo="+loginUser.compNo+"&eduusrcertId="+eduusrcertId+"&empId="+empId);
	}
	else 
	{
		openUbiReport("tempCertification", "compNo="+loginUser.compNo+"&eduusrcertId="+eduusrcertId);
	}
}

function goCertlistprint()
{
	var eduusrcertId=eduMngCertDetailForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value;
	var type=eduMngCertDetailForm.elements['eduMngCertDetailDTO.eduUsrCertType'].value;
	if(type=='A')
	{
		openUbiReport("Z180F123List", "compNo="+loginUser.compNo+"&eduusrcertId="+eduusrcertId);
	}
	else 
	{
		alert("임시자격증은 출력 할 수 없습니다.");
	}
}

//자격증 취소 해제 - 23.11.16 개발 이전의 데이터는 취소 해제 불가. (취소시점의 유효일지 데이터가 없음.)
function goRevert()
{
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.eduUsrCertStatus'].value = 'I';
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.expDate'].value = eduMngCertDetailForm.elements['eduMngCertDetailDTO.expDateBackup'].value;
    
    if(checkValidation()) return;
    var struts=eduMngCertDetailForm.strutsAction.value;
    
    eduMngCertDetailForm.strutsAction.value = "<%=EduMngCertDetailAction.EDU_MNG_CERT_HIST_CANCEL_INPUT%>";
    var actionUrl = contextPath + "/eduMngCertDetail.do";
  
    XMLHttpPost(actionUrl, FormQueryString(eduMngCertDetailForm), 'afterRevert');
}

function afterRevert(ajaxXmlDoc)
{
    if (!checkHttpXml(ajaxXmlDoc)) return;
    
    eduMngCertDetailForm.elements['eduMngCertDetailDTO.eduUsrCertStatusDesc'].value = 'I';
    valSysDir('eduMngCertDetailDTO.eduUsrCertStatus', 'eduMngCertDetailDTO.eduUsrCertStatusDesc', 'EDUUSRCERT_STATUS', true);
    
    if (parent.findGridRow) parent.findGridRow(eduMngCertDetailForm.elements['eduMngCertCommonDTO.eduUsrCertId'].value);
    getTopPage().afterSaveAll(currentPageId);
    
    setBtnCtrl();
    setTitle("eduMngCertDetailDTO.empName","eduMngCertDetailDTO.eduCertDesc");
    document.getElementById("tabFrameTAB.eduMngCertHistList").contentWindow.findGridList('Search');
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/eduMngCertDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="eduMngCertCommonDTO.eduUsrCertId" />
	<html:hidden property="eduMngCertDetailDTO.empId" />
	<html:hidden property="eduMngCertDetailDTO.eduCertId" />
	<html:hidden property="eduMngCertDetailDTO.eduUsrCertId" />
	<html:hidden property="eduMngCertDetailDTO.eduUsrCertType" />
	<html:hidden property="eduMngCertDetailDTO.eduUsrCertStatus" />
	<html:hidden property="eduMngCertDetailDTO.expDateBackup" />
	<html:hidden property="maDocLibCommonDTO.objectId" />
	<html:hidden property="maDocLibCommonDTO.objectType" />
	<html:hidden property="maDocLibCommonDTO.description" />
    <div class="article_box">
        <div class="form_box">
        	<!-- 성명  -->
            <div class="field">
				<label class="check"><bean:message key="LABEL.name"/></label>
				<div class="input_box">
					<html:text property="eduMngCertDetailDTO.empName"  tabindex="10" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 부서 -->
			<div class="field">
				<label><bean:message key="LABEL.dept"/></label>
				<div class="input_read">
		            <html:text property="eduMngCertDetailDTO.deptDesc" tabindex="20" readonly="true"/>
				</div>
			</div>
			<!-- 자격증 -->
            <div class="field">
				<label class="check"><bean:message key="LABEL.certifi"/></label>
				<div class="input_box">
					<html:text property="eduMngCertDetailDTO.eduCertDesc"  tabindex="30" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- cert_no -->
			<div class="field">
				<label><bean:message key="LABEL.cert_no"/></label>
				<div class="input_read">
		            <html:text property="eduMngCertDetailDTO.eduCertNo" tabindex="31" readonly="true"/>
				</div>
			</div>
			<!-- cert_no -->
			<div class="field">
				<label><bean:message key="LABEL.certEqDesc"/></label>
				<div class="input_read">
		            <html:text property="eduMngCertDetailDTO.certEqDesc" tabindex="31" readonly="true"/>
				</div>
			</div>
			<!-- 발급기관 -->
			<div class="field">
				<label><bean:message key="LABEL.issueOrg"/></label>
				<div class="input_read">
		            <html:text property="eduMngCertDetailDTO.issueAuth" tabindex="40" readonly="true"/>
				</div>
			</div>
			<!-- 자격증구분 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.certType"/></label>
				<div class="input_box">
		            <html:text property="eduMngCertDetailDTO.eduUsrCertTypeDesc" tabindex="45"/>
		            <p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 자격증상태 -->
			<div class="field">
				<label><bean:message key="LABEL.empCertStatus"/></label>
				<div class="input_read">
		            <html:text property="eduMngCertDetailDTO.eduUsrCertStatusDesc" tabindex="50" readonly="true"/>
				</div>
			</div>
			<!-- 취득일자 -->
			<div class="field" id="acqDateDiv">
				<label class="check"><bean:message key="LABEL.acqDate"/></label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="eduMngCertDetailDTO.issueDate" tabindex="55" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
			</div>
			<!-- 유효일자 -->
			<div class="field" id="validDateDiv">
				<label class="check"><bean:message key="LABEL.validDate"/></label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="eduMngCertDetailDTO.expDate" tabindex="60" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
			</div>
			<!-- 자격증시설코드 -->
			<div class="field">
				<label><bean:message key="LABEL.certEqNum"/></label>
				<div class="input_read">
		            <html:text property="eduMngCertDetailDTO.certEqNum" tabindex="70" readonly="true"/>
				</div>
			</div>
			<!-- 개인별자격증연번 -->
			<div class="field" id="yearNoDiv">
				<label><bean:message key="LABEL.yearNo"/></label>
				<div class="input_box">
		            <html:text property="eduMngCertDetailDTO.eduCertSerialId" tabindex="80"/>
				</div>
			</div>
			<!-- 교육수료일 -->
			<div class="field">
				<label><bean:message key="LABEL.eduCertEndDate"/></label>
				<div class="calendar_wrap">
					<div class="input_read input_carendar">
						<html:text property="eduMngCertDetailDTO.eduEndDate" tabindex="90" readonly="true"/>
					</div>
				</div>
			</div>
			<!-- 자격취득시 소속 -->
			<div class="field" id="eduDeptDiv">
				<label><bean:message key="LABEL.eduCertDeptDesc"/></label>
				<div class="input_box">
		            <html:text property="eduMngCertDetailDTO.eduDeptDesc" tabindex="100"/>
				</div>
			</div>
		    <!-- 비고 -->
	    	<div class="field_long" id="remarkDiv">
	        	<label><bean:message key="LABEL.remark"/></label>
	        	<div class="input_box">
	            	<html:textarea property="eduMngCertDetailDTO.remark" tabindex="110" styleClass="ta50" />
	            </div>
	      	</div>   
	      	<!-- 자격취득시 직급 -->
	    	<div class="field" id="rankDiv">
	        	<label>자격취득시 직급</label>
	        	<div class="input_box">
	            	<html:text property="eduMngCertDetailDTO.rankDesc" tabindex="120" />
	            </div>
	      	</div>     
	      	<!-- UPS포함 -->
	    	<div class="field" id="upsDiv">
	        	<label>UPS포함</label>
	        	<div class="input_box">
	            	<html:text property="eduMngCertDetailDTO.upsDesc" tabindex="130"/>
	            </div>
	      	</div>     
	      	<!-- 적용고시 -->
	    	<div class="field" id="notiLawDiv">
	        	<label>적용고시</label>
	        	<div class="input_box">
	            	<html:text property="eduMngCertDetailDTO.notiLaw" tabindex="140"/>
	            </div>
	      	</div>     
	    </div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form>             
</body>
</html>
