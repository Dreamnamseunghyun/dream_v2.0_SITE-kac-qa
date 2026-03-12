<%--===========================================================================
설비마스터 - 목록
author  kim21017
version $Id: maEqMstrMoldList.jsp,v 1.1 2015/12/03 01:45:27 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="dream.asset.list.action.MaEqMstrListAction"%>
<%@ page import="dream.asset.list.action.MaEqMstrMoldDetailAction"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<html>
<head>
<!-- 설비마스터 -->
<title></title>
<title><bean:message key="MENU.EQMACHMSTR"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//

var myGrid;
var selectedEqId;
/** 자동완성 변수 */
var eqLocAc;
var eqCtgTypeAc;
var deptAc;
var mainMngAc;
var subMngAc;
//생성 타입
var createType;

function loadPage() 
{
	if(window.name=="LOCLIST_EQ_POPUP"||window.name=="DEPTLIST_EQ_POPUP"){
	}else{
		//부서
		maEqMstrListForm.elements['maEqMstrCommonDTO.filterDeptId'].value    = loginUser.deptId;
		maEqMstrListForm.elements['maEqMstrCommonDTO.filterDeptDesc'].value  = loginUser.deptDesc;
		if(loginUser.eqLocId!='null'){
            maEqMstrListForm.elements['maEqMstrCommonDTO.filterEqLocId'].value = loginUser.eqLocId;
            maEqMstrListForm.elements['maEqMstrCommonDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
        }
	}
	
    initGrid();

    maEqMstrListForm.elements['maEqMstrCommonDTO.filterIsLastVersionId'].value = 'Y';
    maEqMstrListForm.elements['maEqMstrCommonDTO.filterIsLastVersionDesc'].value = 'Y';
	//valSysDir('maEqMstrCommonDTO.filterIsLastVersionId', 'maEqMstrCommonDTO.filterIsLastVersionDesc', 'IS_USE', true);
	
    //설비위치 자동완성
    eqLocAc = new autoC({"maEqMstrCommonDTO.filterEqLocDesc":"full_desc"});
    eqLocAc.setTable("TAEQLOC");
    eqLocAc.setAcConditionMap({
  	   "comp_no":loginUser.compNo
  	   });
    eqLocAc.setAcResultMap({
        "maEqMstrCommonDTO.filterEqLocId":"eqloc_id"
    });
    eqLocAc.init();
    
    //설비종류
    eqCtgTypeAc = new autoC({"maEqMstrCommonDTO.filterEqCtgDesc":"full_desc"});
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "maEqMstrCommonDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();
    //설비상태
    acSysDesc("maEqMstrCommonDTO.eqStatusDesc","maEqMstrCommonDTO.eqStatusId","EQ_STATUS");
    //관리부서
    
    deptAc = new autoC({"maEqMstrCommonDTO.filterDeptDesc":"description"});
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "maEqMstrCommonDTO.filterDeptId":"dept_id",
    });
    deptAc.setAcConditionMap({
        "comp_no":loginUser.compNo
    }); 

    deptAc.init();
  	//--------------------------관리자(정)----------------------------------//
    mainMngAc = new autoC({"maEqMstrCommonDTO.filterMainMngName":"emp_name"});
    mainMngAc.setTable("TAEMP");
    mainMngAc.setAcResultMap({
        "maEqMstrCommonDTO.filterMainMngId":"emp_id"
    });
    mainMngAc.init();
    //--------------------------관리자(부)--------------------------------------//
    subMngAc = new autoC({"maEqMstrCommonDTO.filterSubMngName":"emp_name"});
    subMngAc.setTable("TAEMP");
    subMngAc.setAcResultMap({
        "maEqMstrCommonDTO.filterSubMngId":"emp_id"
    });
   
    subMngAc.init();
    
    acSysDesc("maEqMstrCommonDTO.filterIsLastVersionDesc","maEqMstrCommonDTO.filterIsLastVersionId","IS_USE");
}

function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500); 
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		selectedEqId=rowId;
        goOpen(rowId);
	});

    /* myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
    	maEqMstrListForm.elements['maEqMstrCommonDTO.equipId'].value = "";
    	return sortColumn("maEqMstrList", this, maEqMstrListForm, "EQUIPID)", ind, direction);
	}); */
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox")}); myGrid.init();
	setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{
	var url = contextPath + "/maEqMstrMoldList.do";

    maEqMstrListForm.elements['strutsAction'].value = '<%=MaEqMstrListAction.EQ_MOLD_LIST_FIND%>';
    
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(maEqMstrListForm), "EQUIPID","Y");
}

/**
 * 엑셀 다운.
 */
function goExcel()
{
	excelAction(myGrid);
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	maEqMstrListForm.elements['maEqMstrCommonDTO.equipId'].value = "";	// 검색시 Tab 이동Key Clear
    findGridList('Search');   
}

/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_equipId)
{
	// 검색 요청번호와 Tab이동시 요청번호가 다르면 상세에서 입력한것이므로 조회 하지 않는다.
	//if (maEqMstrListForm.elements['maEqMstrCommonDTO.equipId'].value != _equipId) return;
	maEqMstrListForm.elements['maEqMstrCommonDTO.equipId'].value = _equipId;
	findGridList('ReloadRow');
	maEqMstrListForm.elements['maEqMstrCommonDTO.equipId'].value = "";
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
	var form = document.maEqMstrListForm;
	 
	form.elements['maEqMstrCommonDTO.equipId'].value = getValueById(myGrid, selectedId,'EQUIPID');
	goCommonTabPage(form, <%= MaEqMstrMoldDetailAction.EQ_MSTR_DETAIL_INIT %>, pageId);
	
}

/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('maEqMstrMoldDetail');
}
 
 /**
 *
 * 상세열기 버튼
 */
function goOpenAction()
{
   var selectedId=myGrid.getSelectedRowId();
   if(selectedId == null) return;
   openQuickTabPage(FormQueryString(maEqMstrListForm), 'maEqMstrMoldDetail'); 
}  
 
  /**
   * 생성
   */
 function goCreate()
 {
 	createValidationCheck(myGrid, "maEqMstrMoldDetail" , "goCreateAction");
 }

 function goCreateAction(pageId)
 {
	maEqMstrListForm.elements['maEqMstrCommonDTO.equipId'].value = "";
	maEqMstrListForm.elements['maEqMstrCommonDTO.selectedEqCtgTypeId'].value = 'MD';
	goCommonTabPage(maEqMstrListForm, '', pageId);
// 	var param = "strutsAction=&commRevCommonDTO.eqCtgTypeId="+maEqMstrListForm.elements['maEqMstrCommonDTO.selectedEqCtgTypeId'].value;
// 	param += "&" + "commRevCommonDTO.revisionObjType="+"ASSET";
//  	openLayerPopup("commRevRegislate", param);
 }

 function afterCreate(_equipId, pageId)
 {
 	findGridRow(_equipId);
 	 
 	var form = document.maEqMstrListForm;

 	form.elements['maEqMstrCommonDTO.equipId'].value = _equipId;
 	goCommonTabPage(form, '<%=MaEqMstrMoldDetailAction.EQ_MSTR_DETAIL_INIT%>', pageId);
 }

 /**
  * 레포트 출력
  */
function goPrint()
 {
    var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'EQUIPID'); //Grid, check box column seq, pk column seq
    
    if(typeof selArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }
    
    maEqMstrListForm.strutsAction.value = '<%=MaEqMstrListAction.EQ_MSTR_QR_INSERT%>';
    var url = contextPath + "/maEqMstrMoldList.do";
    $.post(url,FormQueryString(maEqMstrListForm)+selArray , function(_data){
        startReportCall();
    });
 } 
 
 
/**
 * goEqpdf
 */
 function goEqpdf(){
     //goPrint();
     var selArray = getSelectRows(myGrid, 'ISDELCHECK', 'EQUIPID'); //Grid, check box column seq, pk column seq
     if(typeof selArray == "undefined"){
         alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
         return;
     }
     
     var selectArray = selArray.substring(1,selArray.length).split("&");
     var selectStr='';
     for(var i=0; i<selectArray.length;i++){
         selectStr +=","+selectArray[i].split("=")[1];
     }
     
      
     openUbiReport("eqMold", "compNo="+loginUser.compNo+"&equipId="+selectStr);
 }
 
 
 
 
/**
 * 삭제
*/
function goDelete(){
	var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'EQUIPID'); //Grid, check box column seq, pk column seq
	if(typeof delArray == "undefined") return;
	
	maEqMstrListForm.strutsAction.value = '<%=MaEqMstrListAction.EQ_MSTR_LIST_DELETE%>';
	var url = contextPath + "/maEqMstrMoldList.do";
	$.post(url,FormQueryString(maEqMstrListForm)+delArray , function(_data){
    	afterDelete();
    });
}

function afterDelete()
{
	goClose('maEqMstrMoldDetail');
   	//goSearch();
   	alertMessage1('<bean:message key="COMMON.MSG021"/>');
}
/*
  *설비고장 버튼 
  */
  function goEqbm(){
      if(selectedEqId == null||selectedEqId==''){
          alertMessage1('<bean:message key="MESSAGE.MSG0049"/>');
      }else{
          var equipId = getValueById(myGrid, selectedEqId, "EQUIPID");
          var equipDesc = getValueById(myGrid, selectedEqId, "EQUIPDESC").split(")");
          var deptId = getValueById(myGrid, selectedEqId, "DEPTID");
          var deptDesc = getValueById(myGrid, selectedEqId, "DEPTDESC");
          var url   = contextPath + "/maWoResultMstrList.do";
          var popWidth = 1010;
          var popHeight = 640;
          // pop up이 중앙에 위치하게 한다.
          var TopPosition  = (screen.height/2 - popHeight/2);
          var LeftPosition = (screen.width/2 - popWidth/2);

          var pos = "width=" + popWidth + ",height=" + popHeight + "" +
                    ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
          pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
          
          var param = "isDecoratorName=popupPage"+
                      "&maWoResultMstrCommonDTO.strutsAction="+
                      "&maWoResultMstrCommonDTO.filterStartDate="+getMinusDay(365).replace(/\-/gi, "")+
                      "&maWoResultMstrCommonDTO.filterEndDate="+getToday().replace(/\-/gi, "")+
                      "&maWoResultMstrCommonDTO.filterWoTypeId=BM"+
                      "&maWoResultMstrCommonDTO.filterEquipId="+equipId+
                      "&maWoResultMstrCommonDTO.filterEquipDesc="+equipDesc[1]+
                      "&maWoResultMstrCommonDTO.filterDeptId="+deptId+
                      "&maWoResultMstrCommonDTO.filterDeptDesc="+deptDesc; 
          //post 전송
          openWindowWithPost(url, "CHART_WO_LIST_POPUP", param, pos);
      }
  }
  /*
  *예방작업기준 버튼 
  */
function goPmmstr(){
 if(selectedEqId == null||selectedEqId==''){
           alertMessage1('<bean:message key="MESSAGE.MSG0049"/>');
       }else{
           var equipId = getValueById(myGrid, selectedEqId, "EQUIPID");
           var equipDesc = getValueById(myGrid, selectedEqId, "EQUIPDESC").split(")");;
           var deptId = getValueById(myGrid, selectedEqId, "DEPTID");
           var deptDesc = getValueById(myGrid, selectedEqId, "DEPTDESC");
          var url   = contextPath + "/maPmMstrList.do";
          var popWidth = 1010;
          var popHeight = 640;
          // pop up이 중앙에 위치하게 한다.
          var TopPosition  = (screen.height/2 - popHeight/2);
          var LeftPosition = (screen.width/2 - popWidth/2);

          var pos = "width=" + popWidth + ",height=" + popHeight + "" +
                    ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
          pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
          
          var param = "isDecoratorName=popupPage"+
                      "&maPmMstrCommonDTO.strutsAction="+
                      "&maPmMstrCommonDTO.equipId="+equipId+
                      "&maPmMstrCommonDTO.equipDesc="+equipDesc[1]+
                      "&maPmMstrCommonDTO.deptId="+deptId+
                      "&maPmMstrCommonDTO.deptDesc="+deptDesc; 
          //post 전송
          openWindowWithPost(url, "PM_LIST", param, pos);
       }
  }
  /*
  *예방작업 버튼 
  */
  function goPmwo(){
      if(selectedEqId == null||selectedEqId==''){
          alertMessage1('<bean:message key="MESSAGE.MSG0049"/>');
      }else{
          var equipId = getValueById(myGrid, selectedEqId, "EQUIPID");
          var equipDesc = getValueById(myGrid, selectedEqId, "EQUIPDESC").split(")");;
          var deptId = getValueById(myGrid, selectedEqId, "DEPTID");
          var deptDesc = getValueById(myGrid, selectedEqId, "DEPTDESC");
          var url   = contextPath + "/maWoResultMstrList.do";
          var popWidth = 1010;
          var popHeight = 640;
          // pop up이 중앙에 위치하게 한다.
          var TopPosition  = (screen.height/2 - popHeight/2);
          var LeftPosition = (screen.width/2 - popWidth/2);

          var pos = "width=" + popWidth + ",height=" + popHeight + "" +
                    ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
          pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
          
          var param = "isDecoratorName=popupPage"+
                      "&maWoResultMstrCommonDTO.strutsAction="+
                      "&maWoResultMstrCommonDTO.filterStartDate="+getMinusDay(365).replace(/\-/gi, "")+
                      "&maWoResultMstrCommonDTO.filterEndDate="+getToday().replace(/\-/gi, "")+
                      "&maWoResultMstrCommonDTO.filterWoTypeId=PM"+
                      "&maWoResultMstrCommonDTO.filterEquipId="+equipId+
                      "&maWoResultMstrCommonDTO.filterEquipDesc="+equipDesc[1]+
                      "&maWoResultMstrCommonDTO.filterDeptId="+deptId+
                      "&maWoResultMstrCommonDTO.filterDeptDesc="+deptDesc; 
          //post 전송
          openWindowWithPost(url, "CHART_WO_LIST_POPUP", param, pos);
      }
  }
  /*
  *사용부품 버튼 
  */
  function goUseparts(){
      if(selectedEqId == null||selectedEqId==''){
          alertMessage1('<bean:message key="MESSAGE.MSG0049"/>');
      }else{
          var equipId = getValueById(myGrid, selectedEqId, "EQUIPID");
          var equipDesc = getValueById(myGrid, selectedEqId, "EQUIPDESC").split(")");;
          var deptId = getValueById(myGrid, selectedEqId, "DEPTID");
          var deptDesc = getValueById(myGrid, selectedEqId, "DEPTDESC");
          var url   = contextPath + "/maWoPtHistList.do";
          
          var popWidth = 1010;
          var popHeight = 640;
          // pop up이 중앙에 위치하게 한다.
          var TopPosition  = (screen.height/2 - popHeight/2);
          var LeftPosition = (screen.width/2 - popWidth/2);
          var pos = "width=" + popWidth + ",height=" + popHeight + "" +
                    ",top=" + TopPosition + "px,left=" + LeftPosition + "px";
          pos = pos + ",toolbar=no, scrollbars=yes, status=no, resizable=yes";
          
          var param = "isDecoratorName=popupPage"+
                      "&maWoPtHistCommonDTO.strutsAction="+
                      "&maWoPtHistCommonDTO.filterStartDate="+getMinusDay(365).replace(/\-/gi, "")+
                      "&maWoPtHistCommonDTO.filterEndDate="+getToday().replace(/\-/gi, "")+
                      "&maWoPtHistCommonDTO.filterEquipId="+equipId+
                      "&maWoPtHistCommonDTO.filterEquipDesc="+equipDesc[1]+
                      "&maWoPtHistCommonDTO.filterDeptId="+deptId+
                      "&maWoPtHistCommonDTO.filterDeptDesc="+deptDesc; 
          //post 전송
          openWindowWithPost(url, "USE_PT_LIST_POPUP", param, pos);
      }
  }
	    
//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/maEqMstrMoldList.do">
<html:hidden property="maEqMstrCommonDTO.equipId"/><!-- Key -->
<html:hidden property="maEqMstrCommonDTO.filterEqLocId"/>
<html:hidden property="maEqMstrCommonDTO.filterEqCtgId"/>
<html:hidden property="maEqMstrCommonDTO.filterPlfTypeId"/>
<html:hidden property="maEqMstrCommonDTO.filterDeptId"/>
<html:hidden property="maEqMstrCommonDTO.filterMainMngId"/>
<html:hidden property="maEqMstrCommonDTO.filterSubMngId"/>
<html:hidden property="maEqMstrCommonDTO.selectedEqCtgTypeId"/>
<html:hidden property="maEqMstrCommonDTO.eqStatusId"/>
<html:hidden property="maEqMstrCommonDTO.filterIsLastVersionId"/>

<html:hidden property="strutsAction"/>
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
				<!-- 설비명 -->
				<div class="field">
					<label><bean:message key="LABEL.equipName"/></label>
					<div class="input_box">
						<html:text property="maEqMstrCommonDTO.filterEquipDesc" tabindex="10"/>
					</div>
				</div>
				<!-- 위치 -->
				<div class="field">
					<label><bean:message key="LABEL.location"/></label>
					<div class="input_box">
						<html:text property="maEqMstrCommonDTO.filterEqLocDesc" tabindex="20"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 종류 -->
				<div class="field">
					<label><bean:message key="LABEL.type"/></label>
					<div class="input_box">
						<html:text property="maEqMstrCommonDTO.filterEqCtgDesc" tabindex="30"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 상태 -->
				<div class="field">
					<label><bean:message key="LABEL.equipStatus"/></label>
					<div class="input_box">
						<html:text property="maEqMstrCommonDTO.eqStatusDesc" tabindex="35"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 관리부서 -->
				<div class="field">
					<label><bean:message key="LABEL.mngDept"/></label>
					<div class="input_box">
						<html:text property="maEqMstrCommonDTO.filterDeptDesc" tabindex="50"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 관리자(정) -->
				<div class="field">
					<label><bean:message key="LABEL.mainManager"/></label>
					<div class="input_box">
						<html:text property="maEqMstrCommonDTO.filterMainMngName" tabindex="70"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 제작사 -->
				<div class="field">
					<label><bean:message key="LABEL.maker"/></label>
					<div class="input_box">
						<html:text property="maEqMstrCommonDTO.filterMaker" tabindex="80"/>
					</div>
				</div>
				<!-- 관리자(부) -->
				<div class="field">
					<label><bean:message key="LABEL.subManager"/></label>
					<div class="input_box">
						<html:text property="maEqMstrCommonDTO.filterSubMngName" tabindex="90"/>
						<p class="open_spop"><a><span>조회</span></a></p>
					</div>
				</div>
				<!-- 모델 -->
				<div class="field">
					<label><bean:message key="LABEL.model"/></label>
					<div class="input_box">
						<html:text property="maEqMstrCommonDTO.filterModelNo" tabindex="100"/>
					</div>
				</div>
				<!-- 기존금형번호 -->
				<div class="field">
					<label><bean:message key="LABEL.oldMoldNo"/></label>
					<div class="input_box">
						<html:text property="maEqMstrCommonDTO.filterOldEqNo" tabindex="110"/>
					</div>
				</div>
								<!-- 최신version여부  -->
				<div class="field">
					<label><bean:message key="LABEL.isLastVersion"/></label>
					<div class="input_box">
						<html:text property="maEqMstrCommonDTO.filterIsLastVersionDesc" tabindex="140"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 문서번호  -->
				<div class="field">
					<label><bean:message key="LABEL.docNo"/></label>
					<div class="input_box">
						<html:text property="maEqMstrCommonDTO.filterDocNo" tabindex="150"/>
					</div>
				</div>
				<!-- revision No  -->
				<div class="field">
					<label><bean:message key="LABEL.revNo"/></label>
					<div class="input_box">
						<html:text property="maEqMstrCommonDTO.filterRevNo" tabindex="160"/>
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
			<!--<div class="stitle_box"><bean:message key="LABEL.Filter"/></div>  -->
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