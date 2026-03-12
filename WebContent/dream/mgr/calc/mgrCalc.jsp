<%--===========================================================================
author jung7126
version $Id: $
since   1.0
===========================================================================--%>
<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>

<html>
<head>
<!-- Working Calendar -->
<title><bean:message key="MENU.CALCULATOR"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="popupPage">
<!-- 공통메뉴 -->
<script language="javascript">
//<!--//

var myGrid,mySGrid,myTGrid,my4Grid;

/** 자동완성 변수 */
var plantTypeAc;
var wrkcalAc;

function loadPage() 
{
	today = new Date();
	var year  = today.getFullYear();
	var month = today.getMonth()+1;
	
	var lastDate;
	lastDate = new Date(today.getYear(), today.getMonth()+1,0);
	
	initGrid();
	
	initSecondGrid();
	
	initThirdGrid();
	
	init4Grid();
	
	init5Grid();
	
	init6Grid();
	
	$('.form_box>div').append("<img src='"+contextPath+"/dream/mgr/calc/photo1.jpg' name='photo1.jsp' width='50%' height='200px'>");
	$('.form_box>div').append("<img src='"+contextPath+"/dream/mgr/calc/photo2.jpg' name='photo2.jsp' width='50%' height='200px'>");
}

var data = {"data":[
					{"TYPE":"DME N","RM":"300","AD":"1","CRM":"3000","JM":"N/A","HM":"100000000","STD":"안테나 하단 높이 기준","ANTH":50,"BLCKH":70,"ANTW":220,"R1":"","R2":"","R3":""},
					{"TYPE":"DVOR","RM":"600","AD":"1","CRM":"3000","JM":"10000","HM":"52","STD":"안테나 중심, 하단높이기준","ANTH":50,"BLCKH":70,"ANTW":590,"R1":"","R2":"","R3":""},
					{"TYPE":"Markers","RM":"50","AD":"20","CRM":"200","JM":"N/A","HM":"100000000","STD":"안테나 하단 높이 기준","ANTH":50,"BLCKH":70,"ANTW":245,"R1":"","R2":"","R3":""},
					{"TYPE":"VHF","RM":"300","AD":"1","CRM":"2000","JM":"N/A","HM":"100000000","STD":"안테나 하단 높이 기준","ANTH":50,"BLCKH":70,"ANTW":245,"R1":"","R2":"","R3":""},
					{"TYPE":"PSR/SSR","RM":"500","AD":"0.25","CRM":"15000","JM":"N/A","HM":"100000000","STD":"안테나 하단 높이 기준","ANTH":50,"BLCKH":70,"ANTW":245,"R1":"","R2":"","R3":""}
			]};

function initGrid()
{
    myGrid = new dhtmlXGridObject('gridbox');
    myGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    myGrid.setHeader("구분,r(m),a(도),R(m),j(m),h(m),기준점,안테나높이(MSL),장애물높이(MSL),안테나로부터의거리,검토결과(r거리이내),검토결과(안테나로부터r거리이상R거리이하),검토결과(안테나로부터R거리이상)");
    myGrid.setColumnIds("TYPE,RM,AD,CRM,JM,HM,STD,ANTH,BLCKH,ANTW,R1,R2,R3");
    myGrid.setInitWidths("70,45,45,45,45,70,120,90,90,90,90,90,90");
    myGrid.setColAlign("center,center,center,center,center,center,center,center,center,center,center,center,center");
    myGrid.setColTypes("ro,ro,ro,ro,ro,ed,ro,ed,ed,ed,ro,ro,ro");

    myGrid.attachEvent("onXLE",function(grdObj,count){ 
    setEvent();
    }); 

    myGrid.init();
    myGrid.parse(data,"js");
}


function setEvent()
{
	Math.radians = function(degrees){
		return degrees * Math.PI / 180;
	};
	
	myGrid.attachEvent("onCellChanged", function(rId,cInd,nValue){
        if(cInd < 10)
        {
        	var M4  = parseFloat(myGrid.cells(rId,1).getValue()); //M4
        	var N4  = parseFloat(myGrid.cells(rId,2).getValue()); //N4
        	var Q4  = parseFloat(myGrid.cells(rId,5).getValue()); //Q4
	        var O12 = parseFloat(myGrid.cells(rId,9).getValue()); //O12
	        var N12 = parseFloat(myGrid.cells(rId,8).getValue()); //N12
	        var M12 = parseFloat(myGrid.cells(rId,7).getValue()); //M12
	        var exc = "BRA 초과";
	        var saf = "BRA 충족";
	        
	        if(rId == "1")
	        {
	        	if(O12<M4 && (N12-M12)>0) myGrid.cells(rId,10).setValue(exc);
	         	else myGrid.cells(rId,10).setValue(saf);
	        	
	        	if((N12-M12) < (Math.tan(Math.radians(N4))*O12)) myGrid.cells(rId,11).setValue(saf);
	        	else myGrid.cells(rId,11).setValue(exc);
	        	
	        	if(N12-M12 < Q4)myGrid.cells(rId,12).setValue(saf);
	        	else myGrid.cells(rId,12).setValue(exc);
	        }
	        else
	        {
	        	if((N12-M12) > 0) myGrid.cells(rId,10).setValue(exc);
	        	else myGrid.cells(rId,10).setValue(saf);
	        	
	        	if((N12-M12) < (Math.tan(Math.radians(N4))*O12)) myGrid.cells(rId,11).setValue(saf);
	        	else myGrid.cells(rId,11).setValue(exc);
	        	
	        	if(N12-M12 < Q4)myGrid.cells(rId,12).setValue(saf);
	        	else myGrid.cells(rId,12).setValue(exc);
	        }
        }
    });
}


var data3 = {"data":[
					{"TYPE":"a(m)","LLZ":"Distance to threshold","GP":"800"},
					{"TYPE":"b(m)","LLZ":"500","GP":"50"},
					{"TYPE":"h(m)","LLZ":"70","GP":"70"},
					{"TYPE":"r(m)","LLZ":"a+600","GP":"6000"},
					{"TYPE":"D(m)","LLZ":"500","GP":"250"},
					{"TYPE":"H(m)","LLZ":"20","GP":"5"},
					{"TYPE":"L(m)","LLZ":"1500","GP":"325"},
					{"TYPE":"∅(도)","LLZ":"20","GP":"10"},
			]};

function initThirdGrid()
{
    myTGrid = new dhtmlXGridObject('gridbox3');
    myTGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    myTGrid.setHeader("구분,LLZ(Dual Freq),GP(M-Type/Dual Freq)");
    myTGrid.setColumnIds("TYPE,LLZ,GP");
    myTGrid.setInitWidths("80,100,100");
    myTGrid.setColAlign("center,center,center");
    myTGrid.setColTypes("ro,ro,ro");
    myTGrid.attachEvent("onXLE",function(grdObj,count){ 
    //	setCounter(grdObj,"gridbox");
    //	setRowSpan(myGrid,'YYYY'); 
    //	setRowSpan(myGrid,'MM'); 
    //setEvent();
    }); 

    
    myTGrid.init();
    
    myTGrid.parse(data3,"js");

    //setHeader(myGrid, "gridbox"); // grid, grid id

}


var data2 = {"data":[
					{"TYPE":"LLZ","ANTH":50,"BLCKH":70,"ANTW":3000,"THW":3000,"R1":"","R2":""},
					{"TYPE":"GP","ANTH":50,"BLCKH":70,"ANTW":1000,"THW":300,"R1":"","R2":""}
			]};
			
function initSecondGrid()
{
    mySGrid = new dhtmlXGridObject('gridbox2');
    mySGrid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    mySGrid.setHeader("구분,안테나높이(MSL),장애물높이(MSL),안테나로부터의거리,TH로부터의거리,a거리이내,a부터r거리이내");
    mySGrid.setColumnIds("TYPE,ANTH,BLCKH,ANTW,THW,R1,R2");
    mySGrid.setInitWidths("70,100,100,100,100,80,100");
    mySGrid.setColAlign("center,center,center,center,center,center,center");
    mySGrid.setColTypes("ro,ed,ed,ed,ed,ro,ro");
    mySGrid.attachEvent("onXLE",function(grdObj,count){ 
    //	setCounter(grdObj,"gridbox");
    //	setRowSpan(myGrid,'YYYY'); 
    //	setRowSpan(myGrid,'MM'); 
    setEvent2();
    }); 

    
    mySGrid.init();
    
    mySGrid.parse(data2,"js");

    //setHeader(myGrid, "gridbox"); // grid, grid id

}

function setEvent2()
{
	mySGrid.attachEvent("onCellChanged", function(rId,cInd,nValue){
        if(cInd < 5)
        {
        	var M30  = parseFloat(mySGrid.cells(rId,1).getValue()); //
        	var N30  = parseFloat(mySGrid.cells(rId,2).getValue()); //
        	var O30  = parseFloat(mySGrid.cells(rId,3).getValue()); //
	        var P30  = parseFloat(mySGrid.cells(rId,4).getValue()); //
	        var N19  = parseFloat(myTGrid.cells(1,2).getValue()); //

	        var exc = "BRA 초과";
	        var saf = "BRA 충족";
	        
	        if(rId == "1")
	        {
	        	if((O30<P30) && (N30-M30)>0) mySGrid.cells(rId,5).setValue(exc);
	         	else mySGrid.cells(rId,5).setValue(saf);
	        	
	        	if((70/(6000+O30)*O30)-(N30-M30) > 0) mySGrid.cells(rId,6).setValue(saf);
	        	else mySGrid.cells(rId,6).setValue(exc);
	        }
	        else
	        {
	        	if(O30<N19 && (N30-M30)>0) mySGrid.cells(rId,5).setValue(exc);
	         	else mySGrid.cells(rId,5).setValue(saf);
	        	
	        	if(((70/6000)*O30)-(N30-M30) > 0) mySGrid.cells(rId,6).setValue(saf);
	        	else mySGrid.cells(rId,6).setValue(exc);
	        }
        }
    });
}

var data4 = {"data":[
 					{"TYPE":"LOC uA->DDM","UA":150,"DDM":0.155,"INVAL":0.002,"RSLT":1.9,"UOM":"uA"},
 					{"TYPE":"LOC DDM->uA","UA":150,"DDM":0.155,"INVAL":5,"RSLT":0.0052,"UOM":"DDM"},
 					{"TYPE":"LOC uA->DDM","UA":150,"DDM":0.175,"INVAL":0.002,"RSLT":1.7,"UOM":"uA"},
 					{"TYPE":"GP DDM->uA","UA":150,"DDM":0.175,"INVAL":5,"RSLT":0.0058,"UOM":"DDM"}
 			]};
 	
function init4Grid()
{
    my4Grid = new dhtmlXGridObject('gridbox4');
    my4Grid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    my4Grid.setHeader("ua계산,기준값(uA),기준값(DDM),입력값,계산결과,단위");
    my4Grid.setColumnIds("TYPE,UA,DDM,INVAL,RSLT,UOM");
    my4Grid.setInitWidths("110,80,80,80,80,50");
    my4Grid.setColAlign("center,center,center,center,center,center");
    my4Grid.setColTypes("ro,ed,ed,ed,ro,ro");
    my4Grid.attachEvent("onXLE",function(grdObj,count){ 

    setEvent4();
    }); 

    
    my4Grid.init();
    
    my4Grid.parse(data4,"js");

}

function setEvent4()
{
	my4Grid.attachEvent("onCellChanged", function(rId,cInd,nValue){
        if(cInd < 4)
        {
        	var C3  = parseFloat(my4Grid.cells(rId,1).getValue()); //
        	var D3  = parseFloat(my4Grid.cells(rId,2).getValue()); //
        	var E3  = parseFloat(my4Grid.cells(rId,3).getValue()); //
        	
        	var val1 = (C3/D3)*E3;
        	var val2 = (D3/C3)*E3;
        	if(rId == "1"){
        		var val1 = (C3/D3)*E3;
        		my4Grid.cells(rId,4).setValue(val1.toFixed(2));
	        }else if(rId == "2"){
	        	my4Grid.cells(rId,4).setValue(val2.toFixed(4));
	        }else if(rId == "3"){
        		my4Grid.cells(rId,4).setValue(val1.toFixed(2));
	        }else {
	        	my4Grid.cells(rId,4).setValue(val2.toFixed(4));
	        }
        	
        }
    });
}


//======================

var data5 = {"data":[
 					{"TYPE":"SBO POWER 조정값(제곱비례)","UA":0.7,"DDM":0.8,"INVAL":34,"RSLT":31.8,"UOM":"uA"},
 					{"TYPE":"SBO POWER 조정값(단순비례)","UA":0.7,"DDM":0.8,"INVAL":34,"RSLT":29.8,"UOM":"DDM"}
 			]};
 	
function init5Grid()
{
    my5Grid = new dhtmlXGridObject('gridbox5');
    my5Grid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    my5Grid.setHeader("WIDTH 조정값 계산,목표 PATH WIDTH(각도),현재 PATH WIDTH(각도),GP SBO POWER 현재값(mW),GP SBO POWER 목표값(mW),단위");
    my5Grid.setColumnIds("TYPE,UA,DDM,INVAL,RSLT,UOM");
    my5Grid.setInitWidths("110,80,80,80,80,50");
    my5Grid.setColAlign("center,center,center,center,center,center");
    my5Grid.setColTypes("ro,ed,ed,ed,ro,ro");
    my5Grid.attachEvent("onXLE",function(grdObj,count){ 

    setEvent5();
    }); 

    
    my5Grid.init();
    
    my5Grid.parse(data5,"js");

}

function setEvent5()
{
	my5Grid.attachEvent("onCellChanged", function(rId,cInd,nValue){
        if(cInd < 4)
        {
        	var C9  = parseFloat(my5Grid.cells(rId,1).getValue()); //
        	var D9  = parseFloat(my5Grid.cells(rId,2).getValue()); 
        	var E9  = parseFloat(my5Grid.cells(rId,3).getValue()); //
	        
        	if(rId == "1")
        	{
        		var value = (Math.sqrt(C9)/Math.sqrt(D9))*E9;
        		my5Grid.cells(rId,4).setValue(value.toFixed(2));
        	}
        	else
        	{
        		var value = (C9/D9)*E9;
        		my5Grid.cells(rId,4).setValue(value.toFixed(2));
        	}

        }
    });
}


//================================

var data6 = {"data":[
 					{"TYPE":"mW->dB 환산","CURVAL":1,"RVAL":10000,"CVAL":40.00}
			]};
 	
function init6Grid()
{
    my6Grid = new dhtmlXGridObject('gridbox6');
    my6Grid.setImagesPath('<c:url value="common/dhtmlxSuite/codebase/imgs/" />');
    my6Grid.setHeader("제목,현재값(mW),목표값(mW),계산값(dBm)");
    my6Grid.setColumnIds("TYPE,CURVAL,RVAL,CVAL");
    my6Grid.setInitWidths("100,80,80,80");
    my6Grid.setColAlign("center,center,center,center");
    my6Grid.setColTypes("ro,ed,ed,ro");
    my6Grid.attachEvent("onXLE",function(grdObj,count){ 

    setEvent6();
    }); 

    
    my6Grid.init();
    my6Grid.parse(data6,"js");

}

function setEvent6()
{
	my6Grid.attachEvent("onCellChanged", function(rId,cInd,nValue){
        if(cInd < 3)
        {
        	var C14  = parseFloat(my6Grid.cells(rId,1).getValue()); //
        	var D14  = parseFloat(my6Grid.cells(rId,2).getValue()); 
			
        	
        	var value = 10*log10(D14/C14);
        	my6Grid.cells(rId,3).setValue(value.toFixed(2));

        }
    });
}
//상용 로그 함수
function log10(x) {
  return Math.log(x) / Math.log(10);
}
//-->
</script>
</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0">
<html:form action="/maWoCalList">
<html:hidden property="strutsAction"/>

<!-- searchbox 박스 Line -->
<div class="section_wrap">
	<div class="sheader_box">
		<div class="sheader_wrap"><a></a></div>
		<div class="stitle_wrap">
			<div class="stitle_icon"><a></a></div>
			<div class="stitle_tx">사진</div>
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
			<div style="width: 100%;height:200px;"></div>
		</div>
	</div><!--article_box end-->
</div> <!--  end section_wrap -->
<div class="section_wrap">
	<div class="sheader_box">
		<div class="sheader_wrap"><a></a></div>
		<div class="stitle_wrap">
			<div class="stitle_icon"><a></a></div>
			<div class="stitle_tx">Ommi-Directional Antanna 검토</div>
		</div>
		<div class="function_box list">
			<div class="fb_group3">
				<div class="sfb_wrap" style="display:none;">
				</div>
			</div>
			<div class="fb_group2"></div>
		</div>
	</div><!--sheader_box end-->
	<div class="article_box" id="listBox">
		<div class="grid_area">
			<div id="gridbox" style="width:100%; height:230px; background-color:white;"></div>
		</div>
	</div>
</div> <!--  End of section_wrap -->
<div class="section_wrap">
	<div class="sheader_box">
		<div class="sheader_wrap"><a></a></div>
		<div class="stitle_wrap">
			<div class="stitle_icon"><a></a></div>
			<div class="stitle_tx">Directional Antanna 검토</div>
		</div>
		<div class="function_box list">
			<div class="fb_group3">
				<div class="sfb_wrap" style="display:none;">
				</div>
			</div>
			<div class="fb_group2"></div>
		</div>
	</div><!--sheader_box end-->
	<div class="article_box" id="listBox" style="float: left; width: 32%;">
		<div class="grid_area">
			<div id="gridbox3" style="width:100%; height:190px; background-color:white;"></div>
		</div>
	</div>
	<div class="article_box" id="listBox" style="float: left; width: 66%;">
		<div class="grid_area">
			<div id="gridbox2" style="width:100%; height:190px; background-color:white;"></div>
		</div>
	</div>
</div> <!--  End of section_wrap -->
<div class="section_wrap">
	<div class="sheader_box">
		<div class="sheader_wrap"><a></a></div>
		<div class="stitle_wrap">
			<div class="stitle_icon"><a></a></div>
			<div class="stitle_tx">조정값, 단위환산값</div>
		</div>
		<div class="function_box list">
			<div class="fb_group3">
				<div class="sfb_wrap" style="display:none;">
				</div>
			</div>
			<div class="fb_group2"></div>
		</div>
	</div><!--sheader_box end-->
	<div class="article_box" id="listBox">
		<div class="grid_area">
			<div id="gridbox6" style="width:100%; height:70px; background-color:white;"></div>
		</div>
	</div>
</div>
<div class="section_wrap">
	<div class="sheader_box">
		<div class="sheader_wrap"><a></a></div>
		<div class="stitle_wrap">
			<div class="stitle_icon"><a></a></div>
			<div class="stitle_tx">조정값, 단위환산값</div>
		</div>
		<div class="function_box list">
			<div class="fb_group3">
				<div class="sfb_wrap" style="display:none;">
				</div>
			</div>
			<div class="fb_group2"></div>
		</div>
	</div><!--sheader_box end-->
	<div class="article_box" id="listBox" style="float: left; width: 49%;">
		<div class="grid_area">
			<div id="gridbox4" style="width:100%; height:180px; background-color:white;"></div>
		</div>
	</div>
	<div class="article_box" id="listBox" style="float: left; width: 49%;">
		<div class="grid_area">
			<div id="gridbox5" style="width:100%; height:180px; background-color:white;"></div>
		</div>
	</div>
</div> <!--  End of section_wrap -->

</html:form> 
</body>
</html>