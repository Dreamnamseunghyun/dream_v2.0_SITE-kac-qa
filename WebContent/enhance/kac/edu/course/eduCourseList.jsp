<%--===========================================================================
교육훈련과정
author  
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.edu.course.action.EduCourseListAction"%> 
<%@ page import="enhance.kac.edu.course.action.EduCourseDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<%
	User user = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 교육훈련과정  -->
<title><bean:message key="MENU.TREDULIST"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
<script language="javascript">
<!--//

var myGrid;
/** 자동완성 변수 */
var eqCtgAc;
var eduCrsAc;
var cEduAc;
var eduCertAc;

function loadPage() 
{
	
    initGrid();	
	
    eduCourseListForm.elements['eduCourseCommonDTO.isUse'].value="Y"
    eduCourseListForm.elements['eduCourseCommonDTO.isLastVersion'].value="Y"

    
    
    //교육명
    eduCrsAc = new autoC({"eduCourseCommonDTO.description":"description"});
    eduCrsAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCrsAc.setTable("TAEDUCRSLST");
    eduCrsAc.setAcResultMap({
        "eduCourseCommonDTO.eduCrsLstId":"educrslstId"
   });
    eduCrsAc.init();
    //입교가능 교육
    cEduAc = new autoC({"eduCourseCommonDTO.cEduCrsLstDesc":"description"});
    cEduAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    cEduAc.setTable("TAEDUCRSLST");
    cEduAc.setAcResultMap({
        "eduCourseCommonDTO.cEduCrsLstId":"educrslstId"
    });
    cEduAc.init();
    
    //자격증
    eduCertAc = new autoC({"eduCourseCommonDTO.filterEduCertDesc":"eduCertDesc"});
    eduCertAc.setAcConditionMap({
        "comp_no":loginUser.compNo
       });
    eduCertAc.setTable("TAEDUCERT");
    eduCertAc.setAcResultMap({
        "eduCourseCommonDTO.filterEduCertId":"eduCertId"
    });
    eduCertAc.init();
    
    //설비종류
    eqCtgAc = new autoC({"eduCourseCommonDTO.eqCtgDesc":"description"});
    eqCtgAc.setAcConditionMap({
        "comp_no":loginUser.compNo
//         ,"is_hist":"Y"
       });
    eqCtgAc.setTable("TAEQCTG");
    eqCtgAc.setAcResultMap({
        "eduCourseCommonDTO.eqCtgId":"eqctg_id"
    });
    eqCtgAc.init();
    
    //교육구분
    acSysDesc("eduCourseCommonDTO.trTypeDesc","eduCourseCommonDTO.trType","EDUCRSLST_KIND");
    //교육종류
    acSysDesc("eduCourseCommonDTO.eduCrsTypeDesc","eduCourseCommonDTO.eduCrsLstType","EDUCRSLST_TYPE");
    //사용여부
    acSysDesc("eduCourseCommonDTO.isUse","eduCourseCommonDTO.isUse","IS_USE");
}

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    
    myGrid.enableSmartRendering(true,500);
    myGrid.attachEvent("onRowSelect",function(rowId, columnId){
        goOpen();
    });
   /*  myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	eduCourseListForm.elements['eduCourseCommonDTO.eduCrsLstId'].value = "";
        return sortColumn("eduCourseList", this, eduCourseListForm, "EDUCRSLSTID)", ind, direction);
    }); */
    myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();

    setHeader(myGrid, "gridbox"); // grid, grid id

    
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
    var url = contextPath + "/eduCourseList.do";

    eduCourseListForm.elements['strutsAction'].value = '<%=EduCourseListAction.EDU_LIST_FIND%>';

    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(eduCourseListForm), "eduCrsLstId","Y");
    
}

/**
 * Filter에서 Sheet 검색을 하는 경우이다.
 */
function goSearch()
{
	eduCourseListForm.elements['eduCourseCommonDTO.eduCrsLstId'].value = "";     // 검색시 Tab 이동Key Clear
	findGridList('Search');
}
function findGridRow(eduCrsLstId)
{
	eduCourseListForm.elements['eduCourseCommonDTO.eduCrsLstId'].value 	= eduCrsLstId;
	findGridList('ReloadRow');
}
/**
 * Tab 이동시 호출
 */
function goTabPage(pageId)
{
    tabValidationCheck(myGrid, pageId, "goTabPageAction");
}

function goTabPageAction(pageId, selectedId)
{
    eduCourseListForm.elements['eduCourseCommonDTO.eduCrsLstId'].value = getValueById(myGrid, selectedId, 'eduCrsLstId');
    eduCourseListForm.elements['eduCourseCommonDTO.eduCourseType'].value = getValueById(myGrid, selectedId, 'eduCourseType');
    goCommonTabPage(eduCourseListForm, <%=EduCourseDetailAction.EDU_DETAIL_INIT%>, pageId);
    eduCourseListForm.elements['eduCourseCommonDTO.eduCrsLstId'].value = '';
}

/**
 * 상세 열기
 */
function goOpen()
{
	goTabPage('eduCourseDetail');
}

function goOpenAction()
{
    var selectedId=myGrid.getSelectedRowId();
    if(selectedId == null) return;
    
    eduCourseListForm.elements['eduCourseCommonDTO.eduCrsLstId'].value = getValueById(myGrid, selectedId, 'eduCrsLstId');
    eduCourseListForm.elements['eduCourseCommonDTO.eduCourseType'].value = getValueById(myGrid, selectedId, 'eduCourseType');
    eduCourseListForm.elements['strutsAction'].value = '<%=EduCourseDetailAction.EDU_DETAIL_INIT%>';
    openQuickTabPage(FormQueryString(eduCourseListForm), "eduCourseDetail"); 
} 

function setAfterSelect(returnArray)
{
	var eduCrsLstType = returnArray[0];
	eduCourseListForm.elements['eduCourseCommonDTO.eduCrsLstType'].value = eduCrsLstType;
	goCommonTabPage(eduCourseListForm, '', "eduCourseDetail");
	
	/*
 	var param = "strutsAction=1001";
	param += "&" + "popupWidth=800";
	param += "&" + "commRevCommonDTO.revisionObjType="+"EDUCOURSE";
	param += "&" + "commRevCommonDTO.param="+eduCrsLstType;
	
 	openLayerPopup("commRevRegislate", param);
 	*/
}

function openCourseType()
{
 	width  = 550;
 	height = 540;
 	sleft = (screen.width - width) / 2;
 	stop = (screen.height - height) / 2;
 	features = "left=" + sleft + ",top=" + stop;
 	
 	var param = "strutsAction=1001";
 	
 	openLayerPopup("lovEduCourseTypeList", param);
}

/**
 * 생성
 */
function goCreate()
{
	createValidationCheck(myGrid, "eduCourseDetail" , "goCreateAction");
}

function goCreateAction(pageId)
{
	openCourseType();
	eduCourseListForm.elements['eduCourseCommonDTO.eduCrsLstId'].value = "";
    //goCommonTabPage(eduCourseListForm, '', pageId);

}

function afterCreate(_eduCrsLstId, pageId)
{
	/*
	eduCourseListForm.elements['eduCourseCommonDTO.eduCrsLstType'].value = "";
	goCommonTabPage(eduCourseListForm, '', pageId);
	findGridRow(_eduCrsLstId);
	 
	var form = document.eduCourseListForm;

	form.elements['eduCourseCommonDTO.eduCrsLstId'].value = _eduCrsLstId;
	goCommonTabPage(form, '< %=EduCourseDetailAction.EDU_DETAIL_INIT%>', pageId);
	*/
}


/**
 * 삭제
 */
function goDelete()
{
	return;
	/*
    var delArray = getDeletRows(myGrid, 'isDelCheck', 'eduCrsLstId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
		alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
		return;
	}
    
    eduCourseListForm.strutsAction.value = '< %=EduCourseListAction.EDU_LIST_DELETE%>';
    var url = contextPath + "/eduCourseList.do";

    $.post(url,FormQueryString(eduCourseListForm)+delArray , function(_data){
        afterDelete();
    });
    */
}

function afterDelete()
{
    goClose('eduCourseDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}
/**
 * Excel Export
 */
function goExcel()
{
    //excelAction(myGrid);
	eduCourseListForm.elements['eduCourseCommonDTO.eduCrsLstId'].value = "";
    excelServerAction("eduCourseList", eduCourseListForm );
}


//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/eduCourseList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="eduCourseCommonDTO.eduCrsLstId"/>
<html:hidden property="eduCourseCommonDTO.cEduCrsLstId"/>
<html:hidden property="eduCourseCommonDTO.trType"/>
<html:hidden property="eduCourseCommonDTO.eduCrsLstType"/>
<html:hidden property="eduCourseCommonDTO.eqCtgId"/>
<html:hidden property="eduCourseCommonDTO.certificateId"/>
<html:hidden property="eduCourseCommonDTO.revisionStatus"/>
<html:hidden property="eduCourseCommonDTO.eduCourseType"/>
<html:hidden property="eduCourseCommonDTO.certifi"/>
<html:hidden property="eduCourseCommonDTO.filterEduCertId"/>

<html:hidden property="eduCourseCommonDTO.isLastVersion"/>
<html:hidden property="eduCourseCommonDTO.revisionStatusDesc"/>
<html:hidden property="eduCourseCommonDTO.revisionHistId"/>

    <!-- searchbox 박스 Line -->
    <div class="section_wrap">
        <div class="sheader_box">
            <div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
			</div>
			<div class="function_box filter">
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
	                 <!--  교육과정명 -->
                    <div class="field">
                        <label><bean:message key="LABEL.trainDesc"/></label>
                        <div class="input_box">
                            <html:text property="eduCourseCommonDTO.description" tabindex="10"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div>
                    </div>
	                <!-- 교육구분  -->
                    <div class="field">
                        <label><bean:message key="LABEL.trType"/></label>
                        <div class="input_box">
                            <html:text property="eduCourseCommonDTO.trTypeDesc" tabindex="15"/>
                            <p class="open_spop"><a><span>조회</span> </a>
                            </p>
                        </div>
                    </div>
	                <!-- 입교가능교육 -->
                    <div class="field">
                        <label><bean:message key="LABEL.cEduCrsLst"/></label>
                        <div class="input_box">
                            <html:text property="eduCourseCommonDTO.cEduCrsLstDesc" tabindex="20"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div>
                    </div>
	 
					 <!-- 교육종류 -->
                    <div class="field">
                        <label><bean:message key="LABEL.eduCrsType"/></label>
                        <div class="input_box">
                            <html:text property="eduCourseCommonDTO.eduCrsTypeDesc" tabindex="25"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div> 
                    </div>
                     <!-- 교육기관 -->
                    <div class="field">
                        <label><bean:message key="LABEL.trainAgency"/></label>
                        <div class="input_box">
                            <html:text property="eduCourseCommonDTO.trainAgency" tabindex="30"/>
                        </div> 
                    </div>
		      		<!--  자격증 -->
		      		<div class="field">
		          		<label><bean:message key="LABEL.certifiDesc"/></label>
		          		<div class="input_box">
		              		<html:text property="eduCourseCommonDTO.filterEduCertDesc" tabindex="32"/>
		              		<p class="open_spop"><a><span>조회</span></a></p>
		          		</div>
		      		</div>
                     <!-- 설비종류 -->
                    <div class="field">
                        <label><bean:message key="LABEL.eqCtg2"/></label>
                        <div class="input_box">
                            <html:text property="eduCourseCommonDTO.eqCtgDesc" tabindex="35"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div> 
                    </div>
                    <!-- 최신Ver여부
                    <div class="field">
                        <label><bean:message key="LABEL.isLastVersion"/></label>
                        <div class="input_box">
                            <html:text property="eduCourseCommonDTO.isLastVersion" tabindex="45"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div> 
                    </div>
                     -->
                    <!-- Revision상태 
                    <div class="field">
                        <label><bean:message key="LABEL.revisionStatus"/></label>
                        <div class="input_box">
                            <html:text property="eduCourseCommonDTO.revisionStatusDesc" tabindex="50"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div> 
                    </div>
                    -->
                    <!-- Revision번호 
                    <div class="field">
                        <label><bean:message key="LABEL.revNo"/></label>
                        <div class="input_box">
                            <html:text property="eduCourseCommonDTO.revisionHistId" tabindex="55"/>
                        </div> 
                    </div>
                    -->
                     <!-- 사용여부 -->
                    <div class="field">
                        <label><bean:message key="LABEL.isUse"/></label>
                        <div class="input_box">
                            <html:text property="eduCourseCommonDTO.isUse" tabindex="60"/>
                            <p class="open_spop"><a><span>조회</span></a></p>
                        </div> 
                    </div>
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
                <div id="gridbox" style="width:100%; height:270px; background-color:white;"></div>
            </div>
        </div>
     </div> <!--  End of section_wrap -->

</html:form> 
</body>
</html>