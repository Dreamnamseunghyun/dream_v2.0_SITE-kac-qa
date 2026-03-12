<%--===========================================================================
직무교육훈련 - 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.trplan.job.action.EduTrplanJobDetailAction"%>
<%@ page import="dream.doc.file.action.MaDocLibListAction"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware"%>
<html:html>
<head>
<!-- 사원 -->
<title><bean:message key='MENU.RCMSYSTEM' />
</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<script language="javascript">
<!-- //

var nameAc;
var eduCrsAc;
var eduCertAc;
var eduUserPlanBAc;
var eduUserPlanMAc;

function loadPage() 
{
	checkBtnDetail();
	
    if(ckCreate(currentPageId)) goInput();
    else 
    {
    	goUpdate();
    }
    setTitle("eduTrplanJobDetailDTO.eduSpecialDesc");
    
    setForUpdate();

    //성명
    nameAc = new autoC({"eduTrplanJobDetailDTO.empName":"emp_name"});
    nameAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    nameAc.setTable("TAEMP");
    nameAc.setKeyName("eduTrplanJobDetailDTO.empId");
    nameAc.setAcResultMap({
        "eduTrplanJobDetailDTO.empId":"emp_id"
        ,"eduTrplanJobDetailDTO.deptId":"dept_id"
        ,"eduTrplanJobDetailDTO.deptDesc":"deptDesc"
    });
    nameAc.init();
    
    //교육
    eduCrsAc = new autoC({"eduTrplanJobDetailDTO.eduCrslstDesc":"description"});
    eduCrsAc.setAcConditionMap({
        "comp_no":loginUser.compNo
        ,"educrslst_type":"BL"
       });
    eduCrsAc.setTable("TAEDUCRSLST");
    eduCrsAc.setKeyName("eduTrplanJobDetailDTO.eduCrslstId");
    eduCrsAc.setAcResultMap({
        "eduTrplanJobDetailDTO.eduCrslstId":"educrslstId"
    });
    eduCrsAc.init();
    
    //자격증
    eduCertAc = new autoC({"eduTrplanJobDetailDTO.eduCertDesc":"eduCertDesc"});
    eduCertAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCertAc.setTable("TAEDUCERT");
    eduCertAc.setKeyName("eduTrplanJobDetailDTO.eduCertId");
    eduCertAc.setAcResultMap({
        "eduTrplanJobDetailDTO.eduCertId":"eduCertId"
    });
    eduCertAc.init();
    
    //초기교육훈련
    eduUserPlanBAc = new autoC({"eduTrplanJobDetailDTO.eduUserPlanDesc":"eduUserPlanDesc"});
    eduUserPlanBAc.setAcConditionMap({
        "comp_no":loginUser.compNo
        ,"educrslst_type":"B"
       });
    eduUserPlanBAc.setTable("TAEDUUSERPLAN");
    eduUserPlanBAc.setKeyName("eduTrplanJobDetailDTO.eduUserPlanId");
    eduUserPlanBAc.setAcResultMap({
        "eduTrplanJobDetailDTO.eduUserPlanId":"eduUserPlanId"
    });
    eduUserPlanBAc.init();

    //개인별직무교육
    eduUserPlanMAc = new autoC({"eduTrplanJobDetailDTO.eduUserPlanSpDesc":"eduUserPlanDesc"});
    eduUserPlanMAc.setAcConditionMap({
        "comp_no":loginUser.compNo
        ,"educrslst_type":"M"
    });
    eduUserPlanMAc.setAcDConditionMap({
        "emp_id":"eduTrplanJobDetailDTO.empId"    	
    });
    eduUserPlanMAc.setTable("TAEDUUSERPLAN");
    eduUserPlanMAc.setKeyName("eduTrplanJobDetailDTO.eduUserPlanSpId");
    eduUserPlanMAc.setAcResultMap({
        "eduTrplanJobDetailDTO.eduUserPlanSpId":"eduUserPlanId"
    });
    eduUserPlanMAc.init();

    acSysDesc("eduTrplanJobDetailDTO.specialStatusDesc","eduTrplanJobDetailDTO.specialStatus","SPECIAL_STATUS");
}

function checkBtnDetail()
{
	if(eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.isPracReq'].value == 'Y')
	{
		$('.b_educomp').hide();
		$('.b_pracreq').hide();
		$('.b_confirm').hide();
		$('.b_reject').hide();
	}
	else
	{
		if(eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatus'].value == 'A'
				|| eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatus'].value == 'B')
		{
			$('.b_educomp').show();
			$('.b_pracreq').hide();
			$('.b_confirm').hide();
			$('.b_reject').hide();
		}
		if(eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatus'].value == 'C')
		{
			$('.b_educomp').hide();
			$('.b_pracreq').show();
			$('.b_confirm').show();
			$('.b_reject').show();
		}
		else if(eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatus'].value == 'D')
		{
			$('.b_educomp').hide();
			$('.b_pracreq').hide();
			$('.b_confirm').hide();
			$('.b_reject').hide();
		}
		else if(eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatus'].value == 'E')
		{
			$('.b_educomp').hide();
			$('.b_pracreq').show();
			$('.b_confirm').hide();
			$('.b_reject').hide();
		}
		else if(eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatus'].value == 'F')
		{
			$('.b_educomp').show();
			$('.b_pracreq').hide();
			$('.b_confirm').hide();
			$('.b_reject').hide();
		}
		else
		{
			$('.b_educomp').show();
			$('.b_pracreq').hide();
		}
	}
	$('.b_bdreport').show();
}

function goInput()
{
    sequenceNextVal('SQAEDUSPECIAL_ID');
    
    eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatusDesc'].value = 'A';
    valSysDir('eduTrplanJobDetailDTO.specialStatus', 'eduTrplanJobDetailDTO.specialStatusDesc', 'SPECIAL_STATUS', true);
    
    eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.eduStartDate'].value = getToday();
    eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.eduStartDate'].value = getToday();
    
	//Hide Tab 
	$(".accordion_wrap").hide();
}

function goUpdate()
{
	if(eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.specialStatus'].value == "C")
	{
		setDisableAll();
		checkBtnDetail();
	}
	goTabPage('eduTrplanJobSchedList');
}

function setSequenceVal(sequenceVal)
{
    eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.eduSpecialId'].value = sequenceVal;
    eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value = sequenceVal;
}

function goSave()
{
    //================================
    // 필수 항목 체크한다.
    //================================
    if(checkValidation()) return;
    
    //strutsAction 셋팅.
    if(ckCreate(currentPageId)) 
   	{
    	eduTrplanJobDetailForm.strutsAction.value = "<%=EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_INPUT%>";
   	}
    else 
   	{
    	eduTrplanJobDetailForm.strutsAction.value = '<%=EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_UPDATE%>';
   	}
    
    var actionUrl = contextPath + "/eduTrplanJobDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduTrplanJobDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.eduSpecialId'].value;
     eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.specialStatus'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatus'].value;
     eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduCertId'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.eduCertId'].value;

     //parent.goSearch();
     if (parent.findGridRow)parent.findGridRow(eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value);
     
     setTitle("eduTrplanJobDetailDTO.eduSpecialId", "eduTrplanJobDetailDTO.eduSpecialDesc");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
     
     //Hide Tab 
 	$(".accordion_wrap").show();
 	resizeTabFrame();
}
 
function goTabPage(pageId)
{
 	var form = document.eduTrplanJobDetailForm;
	goCommonTabPage(form, '' , pageId);	
	
    //첨부파일
    if(pageId == "maDocLibList" || pageId == "eduTrplanJobDocLibList")
    {   
    	eduTrplanJobDetailForm.elements['maDocLibCommonDTO.objectId'].value = eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value;
    	eduTrplanJobDetailForm.elements['maDocLibCommonDTO.objectType'].value = "EDUTRPLAN";
    	eduTrplanJobDetailForm.elements['maDocLibCommonDTO.description'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.eduSpecialDesc'].value;
        goCommonTabPage(form, '<%=MaDocLibListAction.BASE_QUICK_SEARCH%>' , pageId);
    }
    else
   	{
        goCommonTabPage(form, '' , pageId);
   	}
}

function goEducomp()
{
    if(checkValidation()) return;
    
    eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatus'].value = 'C';
    eduTrplanJobDetailForm.strutsAction.value = "<%=EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_COMP%>";
    
    var actionUrl = contextPath + "/eduTrplanJobDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduTrplanJobDetailForm), 'afterEducomp');
}

function afterEducomp(ajaxXmlDoc)
{
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.eduSpecialId'].value;
     eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.specialStatus'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatus'].value;
     eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduCertId'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.eduCertId'].value;
     
     if (parent.findGridRow)parent.findGridRow(eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value);
     
     setTitle("eduTrplanJobDetailDTO.eduSpecialId", "eduTrplanJobDetailDTO.eduSpecialDesc");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
     
     eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatusDesc'].value = 'C';
     valSysDir('eduTrplanJobDetailDTO.specialStatus', 'eduTrplanJobDetailDTO.specialStatusDesc', 'SPECIAL_STATUS', true);
     eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.compDate'].value = getToday();
     
     setDisableAll();
     checkBtnDetail();
}

function goConfirm()
{
    if(checkValidation()) return;
    
    eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatus'].value = 'E';
    eduTrplanJobDetailForm.strutsAction.value = "<%=EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_CONFIRM%>";
    
    var actionUrl = contextPath + "/eduTrplanJobDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduTrplanJobDetailForm), 'afterConfirm');
}

function afterConfirm(ajaxXmlDoc)
{
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.eduSpecialId'].value;
     eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.specialStatus'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatus'].value;
     eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduCertId'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.eduCertId'].value;
     
     if (parent.findGridRow)parent.findGridRow(eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value);
     
     setTitle("eduTrplanJobDetailDTO.eduSpecialId", "eduTrplanJobDetailDTO.eduSpecialDesc");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
     
     eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatusDesc'].value = 'E';
     valSysDir('eduTrplanJobDetailDTO.specialStatus', 'eduTrplanJobDetailDTO.specialStatusDesc', 'SPECIAL_STATUS', true);
     
     setDisableAll();
     checkBtnDetail();
}

function goReject()
{
    if(checkValidation()) return;
    
    eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatus'].value = 'F';
    eduTrplanJobDetailForm.strutsAction.value = "<%=EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_REJECT%>";
    
    var actionUrl = contextPath + "/eduTrplanJobDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduTrplanJobDetailForm), 'afterReject');
}

function afterReject(ajaxXmlDoc)
{
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.eduSpecialId'].value;
     eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.specialStatus'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatus'].value;
     eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduCertId'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.eduCertId'].value;
     
     if (parent.findGridRow)parent.findGridRow(eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value);
     
     setTitle("eduTrplanJobDetailDTO.eduSpecialId", "eduTrplanJobDetailDTO.eduSpecialDesc");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
     
     eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatusDesc'].value = 'F';
     valSysDir('eduTrplanJobDetailDTO.specialStatus', 'eduTrplanJobDetailDTO.specialStatusDesc', 'SPECIAL_STATUS', true);
     
     checkBtnDetail();
}

function goPracreq()
{
	if(eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.isPracReq'].value == "Y")
	{
		alert("이미 실기평가 요청한 직무교육입니다.");
		return;
	}
    if(checkValidation()) return;
    
    eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.isPracReq'].value = 'Y';
    eduTrplanJobDetailForm.strutsAction.value = "<%=EduTrplanJobDetailAction.EDU_TRPLAN_JOB_DETAIL_PRACREQ%>";
    
    var actionUrl = contextPath + "/eduTrplanJobDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduTrplanJobDetailForm), 'afterPracreq');
}

function afterPracreq(ajaxXmlDoc)
{
    //=====================================
     if (!checkHttpXml(ajaxXmlDoc)) return;
     //=====================================
     eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.eduSpecialId'].value;
     eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.specialStatus'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.specialStatus'].value;
     eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduCertId'].value = eduTrplanJobDetailForm.elements['eduTrplanJobDetailDTO.eduCertId'].value;
     
     if (parent.findGridRow)parent.findGridRow(eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value);
     
     setTitle("eduTrplanJobDetailDTO.eduSpecialId", "eduTrplanJobDetailDTO.eduSpecialDesc");
     goUpdate();
     
     getTopPage().afterSaveAll(currentPageId);
     
     setDisableAll();
     checkBtnDetail();
}


function goBdreport()
{
	var eduspecialId=eduTrplanJobDetailForm.elements['eduTrplanJobCommonDTO.eduSpecialId'].value;	
	openUbiReport("eduTrplanJob", "compNo="+loginUser.compNo+"&eduspecialId="+eduspecialId);
}

//-->
</script>
</head>
<body style="MARGIN: 0px" marginheight="0" marginwidth="0">
	<html:form action="/eduTrplanJobDetail" >
	<html:hidden property="strutsAction"/>
	<html:hidden property="eduTrplanJobCommonDTO.eduSpecialId" />
	<html:hidden property="eduTrplanJobCommonDTO.specialStatus"/>
	<html:hidden property="eduTrplanJobCommonDTO.eduCertId"/>
	<html:hidden property="eduTrplanJobDetailDTO.eduSpecialId" />
	<html:hidden property="eduTrplanJobDetailDTO.empId" />
	<html:hidden property="eduTrplanJobDetailDTO.deptId" />
	<html:hidden property="eduTrplanJobDetailDTO.eduCertId" />
	<html:hidden property="eduTrplanJobDetailDTO.specialStatus" />
	<html:hidden property="eduTrplanJobDetailDTO.eduUserPlanId" />
	<html:hidden property="eduTrplanJobDetailDTO.eduUserPlanSpId" />
	<html:hidden property="eduTrplanJobDetailDTO.eduCrslstId" />
	<html:hidden property="eduTrplanJobDetailDTO.isPracReq" />
	
	<html:hidden property="maDocLibCommonDTO.objectId" /> <!-- 첨부문서 Key -->
	<html:hidden property="maDocLibCommonDTO.objectType" />
	<html:hidden property="maDocLibCommonDTO.description" />
	
    <div class="article_box"  id="detailBox">
        <div class="form_box">
        	<!-- 성명 -->
           	<div class="field">
            	<label class="check"><bean:message key="LABEL.name"/></label>
                <div class="input_box">
                	<html:text property="eduTrplanJobDetailDTO.empName" tabindex="5"/>
                  	<p class="open_spop"><a><span>조회</span></a></p>
                </div>
          	</div>
            <!--부서 -->
           	<div class="field">
            	<label><bean:message key="LABEL.dept"/></label>
                <div class="input_read">
                	<html:text property="eduTrplanJobDetailDTO.deptDesc" tabindex="10" readonly="true" />
                </div>
          	</div>
      		<!--  교육과정 -->
      		<div class="field">
          		<label class="check"><bean:message key="LABEL.trainDesc"/></label>
          		<div class="input_box">
              		<html:text property="eduTrplanJobDetailDTO.eduCrslstDesc" tabindex="15"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
			<!-- 훈련상태 -->
           	<div class="field">
               	<label><bean:message key="LABEL.specialStatus"/></label>
                <div class="input_read">
                   	<html:text property="eduTrplanJobDetailDTO.specialStatusDesc" tabindex="20" readonly="true"/>
                </div> 
            </div>
        	<!-- 직무교육훈련명 -->
        	<div class="field">
            	<label class="check"><bean:message key="LABEL.specialDesc"/></label>
                <div class="input_box">
                	<html:text property="eduTrplanJobDetailDTO.eduSpecialDesc" tabindex="25"/>
                </div>
          	</div>
      		<!--  자격증 -->
      		<div class="field">
          		<label><bean:message key="LABEL.certifiDesc"/></label>
          		<div class="input_box">
              		<html:text property="eduTrplanJobDetailDTO.eduCertDesc" tabindex="30"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
			<!-- 훈련계획일 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.eduStartDate"/></label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar">
						<html:text property="eduTrplanJobDetailDTO.eduStartDate" tabindex="35" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box input_carendar">
						<html:text property="eduTrplanJobDetailDTO.eduEndDate" tabindex="40" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
			</div>
			<!-- 수료일 -->
			<div class="field">
				<label><bean:message key="LABEL.eduCompDate"/></label>
				<div class="calendar_wrap">
					<div class="input_read">
						<html:text property="eduTrplanJobDetailDTO.compDate" tabindex="45" readonly="true" />
					</div>
				</div>
			</div>
      		<!--  개인별훈련계획 -->
      		<div class="field">
          		<label class="check"><bean:message key="MENU.BASICEDUTR"/></label>
          		<div class="input_box">
              		<html:text property="eduTrplanJobDetailDTO.eduUserPlanDesc" tabindex="50"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
      		<!--  개인별훈련계획 -->
      		<div class="field">
          		<label class="check"><bean:message key="MENU.EDUUSERPLAN"/></label>
          		<div class="input_box">
              		<html:text property="eduTrplanJobDetailDTO.eduUserPlanSpDesc" tabindex="55"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
		    <!-- 비고 -->
	    	<div class="field_long">
	        <label><bean:message key="LABEL.remark"/></label>
	        	<div class="input_box">
	            	<html:textarea property="eduTrplanJobDetailDTO.remark" tabindex="60" styleClass="ta50" />
	            </div>
	      	</div>    
		</div>
	</div> <!-- End of Article_box -->
</html:form>             
</body>
</html:html>
