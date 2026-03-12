<%--===========================================================================
작업결과(고장작업 - 교체) 투입자재
author  kim21017
version $Id: maWoResultBmRplPartDetail.jsp,v 1.0 2015/12/04 07:26:18 kim21017 Exp $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@page import="dream.work.list.action.MaWoResultPartDetailAction"%>
<%@ page import="common.bean.User"%>
<%@ page import="common.bean.MwareConfig"%>
<%
	String partGrade = MwareConfig.getPartGrade();
    User loginUser = (User)request.getSession().getAttribute(request.getSession().getId()); 
%>
<html>
<head>
<!-- 자재-->
<title><bean:message key="LABEL.parts"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="tabPage">
<!-- 공통메뉴 -->
 
<script language="javascript">
<!--//
var partNoAc;
var wareHouseAc;
var ptStock;
function loadPage() 
{
	if(ckCreate(currentPageId)) goInput();

	checkSerial();
	
	<%-- maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.partGrade'].value = '<%=partGrade%>';
	valSysDirCode('maWoResultPartDetailDTO.partGrade', 'maWoResultPartDetailDTO.partGradeDesc', 'PART_GRADE', true); --%>
	
	setTitle("maWoResultPartDetailDTO.partNo","maWoResultPartDetailDTO.partDesc");
	setForUpdate();

    partNoAc = new autoC({"maWoResultPartDetailDTO.partNo":"part_no"});
    partNoAc.setTable("TAPARTS");
    partNoAc.setAcResultMap({
    	"maWoResultPartDetailDTO.partDesc":"full_desc",
        "maWoResultPartDetailDTO.partId":"part_id",
        "maWoResultPartDetailDTO.isSerialPart":"is_serial_part",
        "maWoResultPartDetailDTO.parentPart":"parentPart"
    });
    partNoAc.setKeyName("maWoResultPartDetailDTO.partId");
    partNoAc.init();

	wareHouseAc = new autoC({"maWoResultPartDetailDTO.wcodeDesc":"wname"});
    wareHouseAc.setAcDisplay("WNAME");
    wareHouseAc.setAcConditionMap({
    	"comp_no":loginUser.compNo,
    	"wh_categ":"PART"
  	   });
    wareHouseAc.setTable("TAWAREHOUSE");
    wareHouseAc.setAcResultMap({
        "maWoResultPartDetailDTO.wcodeId":"wcode_id"
    });
    wareHouseAc.setKeyName("maWoResultPartDetailDTO.wcodeId");
    wareHouseAc.init();
    
  //Charg
    ptStock = new autoC({"maWoResultPartDetailDTO.chargDesc":"chargDesc"});
    ptStock.setTable("TAPTSTOCK");
    ptStock.setAcDConditionMap({
    	"wcode_id":"maWoResultPartDetailDTO.wcodeId",
    	"part_id":"maWoResultPartDetailDTO.partId"
  	   });
    ptStock.setKeyName("maWoResultPartDetailDTO.charg");
    ptStock.setAcResultMap({
        "maWoResultPartDetailDTO.stockQty":"stockQty"
        ,"maWoResultPartDetailDTO.charg":"charg"
        ,"maWoResultPartDetailDTO.partNo":"partNo"
        ,"maWoResultPartDetailDTO.partDesc":"partDesc"
        ,"maWoResultPartDetailDTO.partGrade":"partGrade"
        ,"maWoResultPartDetailDTO.partGradeDesc":"partGradeDesc"
        ,"maWoResultPartDetailDTO.wcodeId":"wcode_id"
        ,"maWoResultPartDetailDTO.wcodeDesc":"description"
        ,"maWoResultPartDetailDTO.partId":"part_id"
        ,"maWoResultPartDetailDTO.parentPart":"parentPart"
    }); 
    ptStock.init();//maWoResultPartDetailDTO.bwartCodeDesc
    
    
	//자재등급 AC
    acSysDesc("maWoResultPartDetailDTO.partGradeDesc","maWoResultPartDetailDTO.partGrade","PART_GRADE",true);
 	 //이동유형
    acSysDesc("maWoResultPartDetailDTO.bwartCodeDesc","maWoResultPartDetailDTO.bwartCode","BWART_CODE",true);
}

/**
 * Serial Parts 확인
 */
function checkSerial()
{
	var isSerialPart = maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.isSerialPart'].value;

	if(isSerialPart == "Y") 
	{
		$('.SERIAL').find('label').removeClass("check");
		$('.SERIAL').find('input').val('');
		$('.SERIAL').hide();
		
		$('.SERIAL_S').find('label').addClass("check");
		$('.SERIAL_S').show();
		
		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.wcodeId'].value ="";
		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.wcode'].value ="";
		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.charg'].value ="";
		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.partGrade'].value ="";
		
		$('#workListBmRplPartSerialList_tabList').show();
		
		var ifm = getParentIframe("workListBmRplPartSerialList");
		
		if(typeof ifm.goSearch == "function") ifm.goSearch();
		//보이게 해주세요.
		
		resizeTabFrame();
	}
	else
	{
		$('.SERIAL').find('label').addClass("check");
		$('.SERIAL').show();
		
		//안 보이게 해주세요.
		$('#workListBmRplPartSerialList_tabList').hide();
		
		resizeTabFrame();
	}

	checkGrade();
}

 function afterAutoCmpt (code)
 {
 	
 	if("maWoResultPartDetailDTO.partNo" == code)
 	{
 		getStockQty();
 		
 		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.charg'].value = "";
 		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.chargDesc'].value = "";
 		
 	 	checkSerial();
 	}
 	else if(code== "maWoResultPartDetailDTO.partGradeDesc")
 	{
 		getStockQty();

 		//이동유형 조정
 		checkPartGrade();
 		
 		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.charg'].value = "";
 		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.chargDesc'].value = "";
 		
 	 	checkSerial();
 	}
 	else if(code=="maWoResultPartDetailDTO.bwartCodeDesc")
 	{

 	}
 	
 }


 /**
  * 재활용 자재 확인
  */
 function checkGrade()
 {
 	var isSerialPart = maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.isSerialPart'].value;


 	if(isSerialPart == "Y")
 	{
 		$('#workListRecList_tabList').hide();
 		resizeTabFrame();
 	}
 	else
 	{	 		
	 	if(maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.partGrade'].value=="R")
	 	{
	 		$('.REC').find('label').removeClass("check");
	 		$('.REC').find('input').val('');
	 		$('.REC').hide();
	 		
	 		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.wcodeId'].value ="";
	 		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.wcode'].value ="";
	 		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.charg'].value ="";
	 		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.bwartCode'].value ="";
	 		
	 		$('#workListRecList_tabList').show();
	 	}
	 	else
	 	{
	 		$('.REC').find('label').addClass("check");
	 		$('.REC').show();
	 		
	 		$('#workListRecList_tabList').hide();
	 	}
 	}
 	
 }
 

 /**
  * 이동유형 조정 
  */
 function checkPartGrade()
 {
 	if(maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.partGrade'].value == "C" || maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.partGrade'].value == "B")
 	{
 		var sysCode = acSysCode("maWoResultPartDetailDTO.bwartCode","maWoResultPartDetailDTO.bwartCodeDesc","BWART_CODE");
 		
 		//부외예비품
 		if("B" == maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.partGrade'].value) 
 		{
 			maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.bwartCode'].value = "981";
 			sysCode.exec();
 		}//비용재고는 이동유형이 정해져 있다. 
 		else if("C" == maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.partGrade'].value)
 		{
 			maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.bwartCode'].value = "983";
 			sysCode.exec();
 		}
 	}
 	else
 	{
 		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.bwartCodeDesc'].value = "";
 		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.bwartCode'].value = "";
 	}
 }
 
 
 
function goInput(){
	// 시퀀스를 조회한다.
	sequenceNextVal('SQAWOPART_ID');
	
	//부서창고로 기본 세팅
    maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.wcodeId'].value = loginUser.wcodeId;
    maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.wcodeDesc'].value = loginUser.wname;
   /*  
	if(loginUser.compNo=='130')
	{
		//부품등급-A
		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.partGrade'].value = "B";
	}
	else
	{
		//부품등급-A
		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.partGrade'].value = "A";
	} */
}


function setSequenceVal(sequenceVal)
{
	maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.woPartId'].value = sequenceVal;
	
	goTabPage("workListBmRplPartSerialList");
}

function goSave(){
	//================================
	// 필수 항목 체크한다.
	//================================
	if(checkValidation()) return;
	if(parseInt(maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.useQty'].value) <= 0 )
    {
    	alertMessage1("<bean:message key='LABEL.useQty'/>"+"<bean:message key='MESSAGE.MSG0013' />");
    	return;
    }
	//사용수량이 현재고보다 높으면 저장 불가처리.
// 	if(parseInt(maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.useQty'].value)>
// 	parseInt(maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.stockQty'].value)){
// 		alertMessage1("<bean:message key='MESSAGE.MSG0067'/>");
// 		return;
// 	}
	if(ckCreate(currentPageId)) maWoResultPartDetailForm.strutsAction.value = '<%=MaWoResultPartDetailAction.WO_RESULT_PART_DETAIL_INPUT%>';
	else maWoResultPartDetailForm.strutsAction.value = '<%= MaWoResultPartDetailAction.WO_RESULT_PART_DETAIL_UPDATE %>';
	
	var actionUrl = contextPath + "/maWoResultPartDetail.do";
	XMLHttpPost(actionUrl, FormQueryString(maWoResultPartDetailForm), 'afterSave');
}

function afterSave(ajaxXmlDoc)
{
	//=====================================
    if (!checkHttpXml(ajaxXmlDoc)) return;
    //=====================================
    if (parent.findGridRow)	parent.findGridRow(maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.woPartId'].value);
    getTopPage().afterSaveAll(currentPageId); 
    
    checkSerial();
}

function afterSetValue(type){
	if(""==maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.useQty'].value){
		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.useQty'].value = "1";
	}
	getStockQty();
}

/**
 * 재고 확인
 */
function getStockQty()
{
	var wcodeId = maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.wcodeId'].value;
	var partId  = maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.partId'].value;
	if(partId!=""){
		var actionUrl = contextPath + "/maWoResultPartDetail.do";
		var param =  "&strutsAction=" + '<%= MaWoResultPartDetailAction.WO_RESULT_PART_STOCK_CHECK %>'
		          +  "&" + FormQueryString(maWoResultPartDetailForm);
		XMLHttpPostVal(actionUrl, param, 'setStockQty');
	}else{
		maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.stockQty'].value = '';
	}
}

var isValid = 0;
function setStockQty(ajaxXmlDoc)
{
    isValid = parseXmlDoc(ajaxXmlDoc, 'DESC');
    
    if(isValid != '0')
    {
    	maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.stockQty'].value = isValid;
    }
    if(maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.stockQty'].value==''){
    	maWoResultPartDetailForm.elements['maWoResultPartDetailDTO.stockQty'].value = '0';
    }
}

function goTabPage(pageId)
{
	var form = document.maWoResultPartDetailForm;

	goCommonTabPage(form, '' , pageId);   
}

//-->
</script>
</head>
<BODY style="MARGIN: 0px; width: 900px;" marginheight="0" marginwidth="0" > 
<html:form action="/maWoResultPartDetail.do">
	<html:hidden property="strutsAction"/>
	<html:hidden property="maWoResultMstrCommonDTO.wkOrId"/>
	<html:hidden property="maWoResultPartDetailDTO.woPartId"/>
	<html:hidden property="maWoResultPartDetailDTO.partId"/>
	<html:hidden property="maWoResultPartDetailDTO.wcodeId"/>
	<html:hidden property="maWoResultPartDetailDTO.wcode"/>
	<html:hidden property="maWoResultPartDetailDTO.partGrade"/>
	<html:hidden property="maWoResultPartDetailDTO.isSerialPart"/>
	<html:hidden property="maWoResultPartDetailDTO.charg"/>
	<html:hidden property="maWoResultPartDetailDTO.bwartCode"/>
	<!-- searchbox 박스 Line -->
	<div class="article_box">
		<div class="form_box">
			<!-- 부품번호 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.partNo"/></label>
				<div class="input_box">
					<html:text property="maWoResultPartDetailDTO.partNo" tabindex="10" />
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 부품명/규격 -->
			<div class="field">
				<label><bean:message key="LABEL.partNameSize"/></label>
				<div class="input_read">
					<html:text property="maWoResultPartDetailDTO.partDesc" readonly="true" />
				</div>
			</div>
			<div class="field">
				<label><bean:message key="LABEL.parentPart"/></label>
				<div class="input_read">
					<html:text property="maWoResultPartDetailDTO.parentPart" readonly="true" />
				</div>
			</div>
			<!-- 등급 -->
			<div class="field SERIAL">
				<label class="check"><bean:message key="LABEL.partGrade"/></label>
				<div class="input_box">
					<html:text property="maWoResultPartDetailDTO.partGradeDesc" tabindex="20" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 창고 -->
			<div class="field SERIAL REC">
				<label class="check"><bean:message key="LABEL.useWareHouse"/></label>
				<div class="input_box">
					<html:text property="maWoResultPartDetailDTO.wcodeDesc" tabindex="30" />
					<p class="open_spop">
						<a>
							<span>조회</span>
						</a>
					</p>
				</div>
			</div>
			<!-- 배치번호 -->
			<div class="field SERIAL REC">
				<label class="check"><bean:message key="LABEL.charg"/></label>
				<div class="input_box">
					<html:text property="maWoResultPartDetailDTO.chargDesc" tabindex="35" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			<!-- 이동유형 -->
			<div class="field RERIAL_S REC">
				<label class="check"><bean:message key="LABEL.bwartCode"/></label>
				<div class="input_box">
					<html:text property="maWoResultPartDetailDTO.bwartCodeDesc" tabindex="40" />
					<p class="open_spop"><a><span>조회</span></a></p>
				</div>
			</div>
			
			<!-- 사용수량 -->
			<div class="field">
				<label class="check"><bean:message key="LABEL.useQty"/></label>
				<div class="input_box">
					<html:text property="maWoResultPartDetailDTO.useQty" tabindex="45" styleClass="num"/>
				</div>
			</div>
			<!-- 현재고 -->
			<div class="field">
				<label><bean:message key="LABEL.stockQty"/></label>
				<div class="input_read">
					<html:text property="maWoResultPartDetailDTO.stockQty" tabindex="50" readonly="true" styleClass="num"/>
				</div>
			</div>
			<!-- 비고 -->
			<div class="field_long">
				<label><bean:message key="LABEL.remark"/></label>
				<div class="input_box">
					<html:textarea property="maWoResultPartDetailDTO.remark" styleClass="ta50" tabindex="60" />
				</div>
			</div>
		</div><!--form_box end-->
	</div> <!-- End of Article_box -->
</html:form> 
</body>
</html>