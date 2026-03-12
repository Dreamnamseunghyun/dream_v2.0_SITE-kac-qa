<%--===========================================================================
개인별근무표 상세
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.work.action.EduUserWorkDetailAction" %>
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
<title><bean:message key="LABEL.name"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<script language="javascript">
<!--//

//자동완성변수
var nameAc;
var eqLocDescAc;

function loadPage() 
{
	if(ckCreate(currentPageId))
    {
		if(eduUserWorkDetailForm.elements['eduUserWorkCommonDTO.assignType'].value == "A")
		{
			$('#workEndDateDiv').removeClass().addClass('input_read').find('input,textarea').attr("readonly",true).datepicker("option", "disabled", true );
			$('#workEndDateDiv').find('.open_calendar').hide();
		}		
		else if(eduUserWorkDetailForm.elements['eduUserWorkCommonDTO.assignType'].value == "B")
		{
		}
    	goInput();
    }
	else
	{
		setDisable();
		setEnable($('#remarkDiv'));
		setEnable($('#firstDateDiv'));
		$("[name='eduUserWorkDetailDTO.remark']").attr("readonly", false);
		//$('#firstAssignDateDiv').removeClass().addClass('input_read').find('input,textarea').attr("readonly",true).datepicker("option", "disabled", true );
		//$('#firstAssignDateDiv').find('.open_calendar').hide();
		
		$('.b_colsetting').show();
		$('.b_save').show();

		if(eduUserWorkDetailForm.elements['eduUserWorkCommonDTO.assignType'].value == "C")
		{
			setEnable($('#workGroupDiv'));
			setEnable($('#workTeamDiv'));
			$('#workStartDateDiv').removeClass().addClass('input_read').find('input,textarea').attr("readonly",true).datepicker("option", "disabled", true );
			$('#workStartDateDiv').find('.open_calendar').hide();
			$('#workEndDateDiv').removeClass().addClass('input_read').find('input,textarea').attr("readonly",true).datepicker("option", "disabled", true );
			$('#workEndDateDiv').find('.open_calendar').hide();
		}
	}
    setForUpdate();
    setTitle("eduUserWorkDetailDTO.empName");

    //성명
    nameAc = new autoC({"eduUserWorkDetailDTO.empName":"empName"});
    nameAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    nameAc.setTable("TAEDUEMPHIST");
    nameAc.setKeyName("eduUserWorkDetailDTO.empId");
    nameAc.setAcResultMap({
        "eduUserWorkDetailDTO.empId":"empId"
        ,"eduUserWorkDetailDTO.deptId":"deptId"
        ,"eduUserWorkDetailDTO.deptDesc":"deptDesc"
    });
    nameAc.init();
    
	//설비위치
    eqLocDescAc = new autoC({"eduUserWorkDetailDTO.eqLocDesc":"full_desc"});
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcConditionMap({
  	   "comp_no":loginUser.compNo
  	   ,"eqloc_lvl_type":"L"
  	   ,"eqLocLvlTypeDesc":getSysCodeDesc('EQLOC_LVL_TYPE','L')
  	   });
    eqLocDescAc.setAcResultMap({
        "eduUserWorkDetailDTO.eqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
	
    //근무그룹
    acSysDesc("eduUserWorkDetailDTO.workGroupDesc","eduUserWorkDetailDTO.workGroup","WORK_GROUP");
    //근무조
    acSysDesc("eduUserWorkDetailDTO.workTeamDesc","eduUserWorkDetailDTO.workTeam","WORK_TEAM");
}
 
function afterSetDate(_name)
{
	if(eduUserWorkDetailForm.elements['eduUserWorkCommonDTO.assignType'].value == "B")
	{
		var today = new Date();
		var inputDate = new Date();
		var getDate = "";
		
		if(_name == "eduUserWorkDetailDTO.workStartDate")
		{
			getDate = eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.workStartDate'];
			
			inputDate.setFullYear(getDate.value.substring(0,4));
			inputDate.setMonth(Number(getDate.value.substring(5,7)) -1);
			inputDate.setDate(getDate.value.substring(8,10));
		} 
		else if(_name == "eduUserWorkDetailDTO.workEndDate")
		{
			getDate = eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.workEndDate'];
			
			inputDate.setFullYear(getDate.value.substring(0,4));
			inputDate.setMonth(Number(getDate.value.substring(5,7)) -1);
			inputDate.setDate(getDate.value.substring(8,10));
		}
		
		/*
		if(today > inputDate)
		{
			alertMessage1("오늘보다 이전 날짜는 입력하실 수 없습니다.");
			getDate.value = "";
			getDate.focus();
			return;
		}
		*/
	}
}

 
function goInput()
{
	sequenceNextVal('SQAEDUUSERPLAN_ID');
}

function setSequenceVal(sequenceVal)
{
    eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.workTableId'].value = sequenceVal;
    eduUserWorkDetailForm.elements['eduUserWorkCommonDTO.workTableId'].value = sequenceVal;
}

function goTabPage(pageId) 
{
    var form = document.eduUserWorkDetailForm;
    goCommonTabPage(form, '' , pageId);
}

function goSave()
{
	//파견일 경우만 시작,종료일자를 모두 입력
	if(eduUserWorkDetailForm.elements['eduUserWorkCommonDTO.assignType'].value == "A")
	{
		if(eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.workStartDate'].value == '')
		{
			alertMessage1('근무시작일자를 입력하세요.');
			return;
		}
	}
	else if(eduUserWorkDetailForm.elements['eduUserWorkCommonDTO.assignType'].value == "B")
	{
		if(eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.workStartDate'].value == '' || eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.workEndDate'].value == '')
		{
			alertMessage1('근무일자를 입력하세요.');
			return;
		}
		
	   	if(checkTwoDate(eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.workStartDate'],
	   			eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.workEndDate']))
	   	{
	   		alertMessage1('근무시작일자와 종료일자가 유효하지 않습니다.'); 
	   		closeModal();
	   		return;
	   	}
	}
	
	if(eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.workGroup'].value.substr(0, 1)
			!= eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.workTeam'].value.substr(0, 1))
	{
		alert('근무그룹에 맞는 근무조가 아닙니다.');
		eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.workTeamDesc'].value = "";
		eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.workTeam'].value = "";
		return;
	}
   	
    if(checkValidation()) return;
    var struts=eduUserWorkDetailForm.strutsAction.value;
    
    eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.assignType'].value = eduUserWorkDetailForm.elements['eduUserWorkCommonDTO.assignType'].value;
    
   	if(eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.firstAssignDate'].value == '' || eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.firstAssignDate'].value == null)
	{
		eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.firstAssignDate'].value = eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.workStartDate'].value;
	}
   	
    if(ckCreate(currentPageId))
   	{
    	//현장배치
    	if(eduUserWorkDetailForm.elements['eduUserWorkCommonDTO.assignType'].value == 'A')
   		{
	    	eduUserWorkDetailForm.strutsAction.value = "<%=EduUserWorkDetailAction.EDU_DETAIL_INPUT%>";
   		}
    	//파견
    	else if(eduUserWorkDetailForm.elements['eduUserWorkCommonDTO.assignType'].value == 'B')
   		{
	    	eduUserWorkDetailForm.strutsAction.value = "<%=EduUserWorkDetailAction.EDU_DETAIL_MOVE%>";
   		}
   	}
    else
   	{
    	if(eduUserWorkDetailForm.elements['eduUserWorkCommonDTO.assignType'].value == 'C')
   		{
    		eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.workChangeDate'].value = eduUserWorkDetailForm.elements['eduUserWorkDetailDTO.workStartDate'].value;
	    	eduUserWorkDetailForm.strutsAction.value = "<%=EduUserWorkDetailAction.EDU_DETAIL_GROUP_CHANGE%>";
   		}
    	else
   		{
	    	eduUserWorkDetailForm.strutsAction.value = '<%=EduUserWorkDetailAction.EDU_DETAIL_UPDATE%>';
   		}
   	}
  
    var actionUrl = contextPath + "/eduUserWorkDetail.do";
    XMLHttpPost(actionUrl, FormQueryString(eduUserWorkDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
    if (!checkHttpXml(ajaxXmlDoc)) return;
    
    //if (parent.findGridRow) parent.findGridRow(eduUserWorkDetailForm.elements['eduUserWorkCommonDTO.workTableId'].value);
    if (parent.findGridRow) parent.goSearch();
    getTopPage().afterSaveAll(currentPageId);
  
    setTitle("eduUserWorkDetailDTO.empName");
    
	setDisable();
	setEnable($('#remarkDiv'));
	setEnable($('#firstDateDiv'));
	$("[name='eduUserWorkDetailDTO.remark']").attr("readonly", false);
	//$('#firstAssignDateDiv').removeClass().addClass('input_read').find('input,textarea').attr("readonly",true).datepicker("option", "disabled", true );
	//$('#firstAssignDateDiv').find('.open_calendar').hide();
	
	$('.b_colsetting').show();
	$('.b_save').show();

	if(eduUserWorkDetailForm.elements['eduUserWorkCommonDTO.assignType'].value == "C")
	{
		setEnable($('#workGroupDiv'));
		setEnable($('#workTeamDiv'));
		$('#workStartDateDiv').removeClass().addClass('input_read').find('input,textarea').attr("readonly",true).datepicker("option", "disabled", true );
		$('#workStartDateDiv').find('.open_calendar').hide();
		$('#workEndDateDiv').removeClass().addClass('input_read').find('input,textarea').attr("readonly",true).datepicker("option", "disabled", true );
		$('#workEndDateDiv').find('.open_calendar').hide();
	}
	
	eduUserWorkDetailForm.elements['eduUserWorkCommonDTO.assignType'].value = "";
}

//-->

</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduUserWorkDetail">
<html:hidden property="strutsAction"/>
<html:hidden property="eduUserWorkCommonDTO.workTableId"/>
<html:hidden property="eduUserWorkCommonDTO.eqLocId"/>
<html:hidden property="eduUserWorkCommonDTO.assignType"/>
<html:hidden property="eduUserWorkDetailDTO.workTableId"/>
<html:hidden property="eduUserWorkDetailDTO.empId"/>
<html:hidden property="eduUserWorkDetailDTO.deptId"/>
<html:hidden property="eduUserWorkDetailDTO.eqLocId"/>
<html:hidden property="eduUserWorkDetailDTO.workGroup"/>
<html:hidden property="eduUserWorkDetailDTO.workTeam"/>
<html:hidden property="eduUserWorkDetailDTO.assignType"/>
<html:hidden property="eduUserWorkDetailDTO.workChangeDate"/>
	<div class="article_box" id="detailBox">
    	<div class="form_box">
        	<!-- 성명 -->
           	<div class="field" id="empDiv">
            	<label id="empLabel" class="check"><bean:message key="LABEL.name"/></label>
                <div class="input_box">
                	<html:text property="eduUserWorkDetailDTO.empName" tabindex="5"/>
                  	<p class="open_spop"><a><span>조회</span></a></p>
                </div>
          	</div>
            <!--부서 -->
           	<div class="field">
            	<label><bean:message key="LABEL.dept"/></label>
                <div class="input_read">
                	<html:text property="eduUserWorkDetailDTO.deptDesc" tabindex="10" readonly="true" />
                </div>
          	</div>
			<!-- 근무일 -->
			<div class="field" id="workStartEndDateDiv">
				<label><bean:message key="LABEL.workStartEndDate"/></label>
				<div class="calendar_wrap">
					<div class="input_box input_carendar" id="workStartDateDiv">
						<html:text property="eduUserWorkDetailDTO.workStartDate" tabindex="15" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
					<div class="input_box input_carendar" id="workEndDateDiv">
						<html:text property="eduUserWorkDetailDTO.workEndDate" tabindex="20" />
						<p class="open_calendar"><span>날짜</span></p>
					</div>
				</div>
			</div>
			<!-- 최초배정일 -->
			<div class="field" id="firstDateDiv">
				<label><bean:message key="LABEL.firstAssignDate"/></label>
				<div class="input_box input_carendar" id="firstAssignDateDiv">
					<html:text property="eduUserWorkDetailDTO.firstAssignDate" tabindex="25"/>
					<p class="open_calendar"><span>날짜</span></p>
				</div>
			</div>
          	<!-- 근무그룹 -->
      		<div class="field" id="workGroupDiv">
          		<label id="workGroupLabel" class="check"><bean:message key="LABEL.workGroupDesc"/></label>
          		<div class="input_box">
              		<html:text property="eduUserWorkDetailDTO.workGroupDesc" tabindex="30"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
          	<!-- 근무팀 -->
      		<div class="field" id="workTeamDiv">
          		<label id="workTeamLabel" class="check"><bean:message key="LABEL.workTeamDesc"/></label>
          		<div class="input_box">
              		<html:text property="eduUserWorkDetailDTO.workTeamDesc" tabindex="35"/>
              		<p class="open_spop"><a><span>조회</span></a></p>
          		</div>
      		</div>
			<!-- 위치 -->
			<div class="field">
				<label id="eqLocLabel" class="check"><bean:message key="LABEL.location"/></label>
				<div class="input_box">
					<html:text property="eduUserWorkDetailDTO.eqLocDesc" tabindex="40"/>
					<p class="open_spop"><a><span>조회</span>	</a></p>
				</div>
			</div>
		    <!-- 비고 -->
	    	<div class="field_long" id="remarkDiv">
	        	<label><bean:message key="LABEL.remark"/></label>
	        	<div class="input_box">
	            	<html:textarea property="eduUserWorkDetailDTO.remark" tabindex="50" styleClass="ta50" />
	            </div>
	      	</div>    
		</div> <!-- End of Form_box -->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>
