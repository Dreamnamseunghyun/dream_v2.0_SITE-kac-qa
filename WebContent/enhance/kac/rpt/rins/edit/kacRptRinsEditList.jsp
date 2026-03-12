<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.rpt.rins.edit.kacrptrinsedit.action.KacRptRinsEditListAction" %>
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
<title><bean:message key='MENU.Z180A135'/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
 
<script language="javascript">
<!--//

var myGrid;

var eqLocDescAc;
var deptAc;
var eqCtgTypeAc;
var equipDescAc;
var pminsResultAc;

var callFlag;
function loadPage() 
{
    initGrid();

	if(loginUser.eqLocId!='null'){
		kacRptRinsEditListForm.elements['rptRinsEditDTO.filterEqLocId'].value = loginUser.eqLocId;
		kacRptRinsEditListForm.elements['rptRinsEditDTO.filterEqLocDesc'].value = loginUser.eqLocDesc;
	}

    deptAc = new autoC({"rptRinsEditDTO.filterDeptDesc":"description"});
    deptAc.setAcConditionMap({
    	"comp_no":loginUser.compNo
  	   });
    deptAc.setTable("TADEPT");
    deptAc.setAcResultMap({
        "rptRinsEditDTO.filterDeptId":"dept_id"
    });
    deptAc.init();   
    
    eqCtgTypeAc = new autoC({"rptRinsEditDTO.filterEqCtgDesc":"full_desc"});
    eqCtgTypeAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqCtgTypeAc.setTable("TAEQCTG");
    eqCtgTypeAc.setAcResultMap({
        "rptRinsEditDTO.filterEqCtgId":"eqctg_id"
    });
    eqCtgTypeAc.init();
    
    equipDescAc = new autoC({"rptRinsEditDTO.filterEquipDesc":"description"});
    equipDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    equipDescAc.setTable("TAEQUIPMENT");
    equipDescAc.setAcResultMap({
        "rptRinsEditDTO.filterEquipId":"equip_id"
    });
    equipDescAc.init();
    
    eqLocDescAc = new autoC({"rptRinsEditDTO.filterEqLocDesc":"full_desc"});
    eqLocDescAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
 	   });
    eqLocDescAc.setTable("TAEQLOC");
    eqLocDescAc.setAcResultMap({
        "rptRinsEditDTO.filterEqLocId":"eqloc_id"
    });
    eqLocDescAc.init();
    
    //실질적으로 리턴받는게 없음
    pminsResultAc = new autoC({"rptRinsEditDTO.zpminslistId":"zpminslistId"});
    pminsResultAc.setAcConditionMap({
 	   "comp_no":loginUser.compNo
		, "emp_id":loginUser.empId
		, "emp_name":loginUser.empName
		, "pm_kind": kacRptRinsEditListForm.elements['rptRinsEditDTO.filterPmKind'].value
    });
    pminsResultAc.setTable("TARPTRINSEDIT");
    pminsResultAc.init();
    
}


function initGrid()
{
	myGrid = new dhtmlXGridObject('gridbox');
	myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
	
	myGrid.enableSmartRendering(true,500);
	myGrid.attachEvent("onRowSelect",function(rowId, columnId){
		goOpen(rowId);
	});
	myGrid.attachEvent("onBeforeSorting",function(ind,type,direction){
		kacRptRinsEditListForm.elements['rptRinsEditDTO.zpminslistId'].value = "";
		return sortColumn("kacRptRinsEditList", this, kacRptRinsEditListForm, "ZPMINSLISTID", ind, direction);
	});
	myGrid.attachEvent("onXLE",function(grdObj,count){ setCounter(grdObj,"gridbox");}); myGrid.init();

	setHeader(myGrid, "gridbox"); // grid, grid id
}

/**
 * 현재 셋팅된 조건으로 값을 조회하여 sheet에 셋팅한다.
 */
function findGridList(sheetAction)
{	
    var url = contextPath + "/kacRptRinsEditList.do";

    kacRptRinsEditListForm.elements['strutsAction'].value = '<%=KacRptRinsEditListAction.LIST_FIND%>';
    doGridAction(sheetAction, myGrid, "gridbox", url, FormQueryString(kacRptRinsEditListForm), "zpminslistId","Y");
}

function afterRowSearch()
{
	if(kacRptRinsEditListForm.elements['rptRinsEditDTO.zpminslistId'].value != "" && !callFlag)
	{
		goOpen();	
	}
	
	kacRptRinsEditListForm.elements['rptRinsEditDTO.zpminslistId'].value = "";
}
/** 
 * 수정된 그리드 1건을 다시 조회한다.
 */
function findGridRow(_zpminslistId,_callFlag)
{
	callFlag = _callFlag;
	kacRptRinsEditListForm.elements['rptRinsEditDTO.zpminslistId'].value = _zpminslistId;
	findGridList('ReloadRow');
}

/**
 * 검색 클릭시 호출
 */
function goSearch()
{
	if(checkValidation()) return;
	
	kacRptRinsEditListForm.elements['rptRinsEditDTO.zpminslistId'].value = "";	// 검색시 Tab 이동Key Clear
    findGridList('Search');   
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
	var form = document.kacRptRinsEditListForm;
	form.elements['rptRinsEditDTO.zpminslistId'].value = getValueById(myGrid, selectedId,'zpminslistId');
	goCommonTabPage(kacRptRinsEditListForm, '<%=KacRptRinsEditListAction.DETAIL_INIT%>', pageId);
}

/**
 * 상세열기
 */
 function goOpen(){
	goTabPage('kacRptRinsEditDetail');	
}

/**
 * Open 버튼 클릭
 */
function goOpenAction()
{
	var selectedId=myGrid.getSelectedRowId();
 	if(selectedId == null) return;

 	var pageId = getValueById(myGrid, selectedId,'PARAM');
 	
 	openQuickTabPage(FormQueryString(kacRptRinsEditListForm), 'kacRptRinsEditDetail'); 
}
 
  /**
   * 생성
   */
function goCreate()
{
	pminsResultAc.openLov();
}


/**
  * 삭제
  */
function goDelete()
{
	var checkedRows = myGrid.getCheckedRows(getIndexById(myGrid, 'isDelCheck')).split(",");
	var pubYn = false;
	
	var failList = new Array();
	
	for(var i = 0; checkedRows.length > i; i++)
	{
		if(getValueById(myGrid, checkedRows[i],'apprStatus') == "C" && getValueById(myGrid, checkedRows[i],'apprStatus') =="P")
		{
			failList.push(getValueById(myGrid, checkedRows[i],'zpminslistId'));
			pubYn = true;
		}
	}
	
	if(pubYn)
	{
		alertMessage1('점검번호( '+failList.join(', ')+' ) <bean:message key="MESSAGE.MSG0142"/>');
		return;
	}
	
	
    var delArray = getDeletRows(myGrid, 'ISDELCHECK', 'zpminslistId'); //Grid, check box column seq, pk column seq
    if(typeof delArray == "undefined"){
        alertMessage1('<bean:message key="MESSAGE.MSG0074"/>');
        return;
    }

    kacRptRinsEditListForm.strutsAction.value = '<%=KacRptRinsEditListAction.LIST_DELETE%>';
    var url = contextPath + "/kacRptRinsEditList.do";
    
    $.post(url,FormQueryString(kacRptRinsEditListForm)+delArray , function(_data){
        afterDelete();
    });
    
}

function afterDelete()
{
	goClose('kacRptRinsEditDetail');
    //goSearch();
    alertMessage1('<bean:message key="MESSAGE.MSG021"/>');
}

function goExcel()
{
	//excelAction(myGrid);
	kacRptRinsEditListForm.elements['rptRinsEditDTO.zpminslistId'].value = "";
    excelServerAction("kacRptRinsEditList", kacRptRinsEditListForm ); 
}


//-->
</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/kacRptRinsEditList.do">
<html:hidden property="strutsAction"/>
<html:hidden property="rptRinsEditDTO.zpminslistId"/>
<html:hidden property="rptRinsEditDTO.pmId"/>
<html:hidden property="rptRinsEditDTO.filterInsId"/>
<html:hidden property="rptRinsEditDTO.filterInsId"/>
<html:hidden property="rptRinsEditDTO.filterEqLocId"/>
<html:hidden property="rptRinsEditDTO.filterDeptId"/>
<html:hidden property="rptRinsEditDTO.filterEqCtgId"/>
<html:hidden property="rptRinsEditDTO.filterEquipId"/>
<html:hidden property="rptRinsEditDTO.pmKind"/>
<html:hidden property="rptRinsEditDTO.equipId"/>
<html:hidden property="rptRinsEditDTO.insId"/>
<html:hidden property="rptRinsEditDTO.empId"/>
<html:hidden property="rptRinsEditDTO.deptId"/>
<html:hidden property="rptRinsEditDTO.modifierId"/>
<html:hidden property="rptRinsEditDTO.modifierDeptId"/>
<html:hidden property="rptRinsEditDTO.param"/>
<html:hidden property="rptRinsEditDTO.pminslistId"/>
<html:hidden property="rptRinsEditDTO.status"/>
<html:hidden property="rptRinsEditDTO.filterPmKind"/>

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
				<!-- 점검번호 -->
				<div class="field">
					<label><bean:message key="LABEL.pminslistId"/></label>
					<div class="input_box">
						<html:text property="rptRinsEditDTO.filterPminslistId" tabindex="10"/>
					</div>
				</div>
				<!-- 점검명 -->
				<div class="field">
					<label><bean:message key="LABEL.filterInsDesc"/></label>
					<div class="input_box">
						<html:text property="rptRinsEditDTO.filterInsDesc" tabindex="20"/>
					</div>
				</div>
				<!-- 시설위치  -->
				<div class="field">
					<label><bean:message key="LABEL.filterEqLocDesc"/></label>
					<div class="input_box">
						<html:text property="rptRinsEditDTO.filterEqLocDesc" tabindex="30"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 부서명 -->
				<div class="field">
					<label><bean:message key="LABEL.filterDeptDesc"/></label>
					<div class="input_box">
						<html:text property="rptRinsEditDTO.filterDeptDesc" tabindex="40"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 시설종류 -->
				<div class="field">
					<label><bean:message key="LABEL.filterEqCtgDesc"/></label>
					<div class="input_box">
						<html:text property="rptRinsEditDTO.filterEqCtgDesc" tabindex="50"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
					</div>
				</div>
				<!-- 시설명 -->
				<div class="field">
					<label class="check"><bean:message key="LABEL.filterEquipDesc"/></label>
					<div class="input_box">
						<html:text property="rptRinsEditDTO.filterEquipDesc" tabindex="30"/>
						<p class="open_spop">
							<a>
								<span>조회</span>
							</a>
						</p>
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