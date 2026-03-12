<%@ page language="java" buffer="8kb"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" autoFlush="true" isErrorPage="false"%>
<%@ page import="enhance.kac.fly.action.FlightInsResTrendGraphAction" %>
<%@ taglib uri="/WEB-INF/tld/c.tld" prefix="c"%>
<%@ taglib uri="/WEB-INF/tld/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/tld/struts-bean.tld" prefix="bean" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="mware" %>
<%@ page import="common.bean.User"%>
<html>
<head>
<!-- 위치고장TOP고장분석그래프 -->
<title><bean:message key="PAGE.flightInsResTrendGraphList"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="decorator" content="defaultPage">
<!-- 공통메뉴 -->

<!-- Fusion Charts --> 
<script type="text/javascript" src="common/js/fusioncharts.js"></script>
<script type="text/javascript" src="common/js/themes/fusioncharts.theme.fusion.js"></script>
 
<script language="javascript">
<!--//

var axisData;
var calTypeAc, equipAc, checkPointAc;
function loadPage() 
{
	setFuncAc();
}

function setFuncAc() {
	equipAc = new autoC({"flightInsResTrendGraphDTO.filterEquipDesc":"description"});
	equipAc.setTable("TAEQUIPMENT");
	equipAc.setAcConditionMap({
  	   "comp_no":loginUser.compNo
  	   });
	equipAc.setAcResultMap({
        "flightInsResTrendGraphDTO.filterEquipId":"equip_id"
    });
	equipAc.init();
	
   	calTypeAc = new autoC({"flightInsResTrendGraphDTO.filterFlyinsTypeDesc":"DESCRIPTION"});
   	calTypeAc.setTable("TACDUSRD");
   	calTypeAc.setAcConditionMap({
        	"comp_no":loginUser.compNo,
        	"dir_type":"FLYINS_TYPE"
  	   });
   	
   	calTypeAc.setKeyName("flightInsResTrendGraphDTO.filterFlyinsTypeId");
   	calTypeAc.setAcResultMap({
        "flightInsResTrendGraphDTO.filterFlyinsTypeId":"cdusrd_no"
    });
   	calTypeAc.init();
	
	checkPointAc = new autoC({"flightInsResTrendGraphDTO.filterFlyinsPointDesc":"DESCRIPTION"});
	checkPointAc.setTable("TACDUSRD");
	checkPointAc.setAcConditionMap({
  	   "comp_no":loginUser.compNo
  	});
	
	checkPointAc.setAcDConditionMap({
        "dir_type" : "flightInsResTrendGraphDTO.filterFlyinsTypeId"
    });
    
	checkPointAc.setAcResultMap({
        "flightInsResTrendGraphDTO.filterFlyinsPointId":"cdusrd_no"
    });
	checkPointAc.init();
	// 값 변경을 감지하는 폴링 방식
    let previousValue = "";
    setInterval(function () {
        const currentValue = document.querySelector(
            '[name="flightInsResTrendGraphDTO.filterFlyinsPointDesc"]'
        ).value;

        if (currentValue !== previousValue) {
            previousValue = currentValue;
            goSearch(); // 값이 변경된 경우 goSearch 호출
        }
    }, 500); // 0.5초 간격으로 감지
	
}

/**
 * 검색버튼 클릭시 호출
 */
function goSearch()
{
	if(checkValidation()) return;
	setAxisDate();
}

function setAxisDate()
{
	var url = contextPath + "/flightInsResTrendGraphList.do";
	var form = document.flightInsResTrendGraphForm;
	
	form.strutsAction.value = '<%=FlightInsResTrendGraphAction.AXIS_FIND %>';
    $.post(url,FormQueryString(form), function(_data){
    	var obj = JSON.parse(_data);
    	var cnt = obj.data.length;
    	
    	axisData = "";
    	
    	for(var i=0; i<cnt; i++){
    		if(i!=0)
    			axisData += ",";
    		axisData += "{\"label\" : \""+ obj.data[i].INSDATE +"\" }"
    	}
    	axisData = "{\"data\":["+ axisData +"] }";
    	
    	findChart();
    });
}



function findChart()
{
	var url = contextPath + "/flightInsResTrendGraphList.do";
	var form = flightInsResTrendGraphForm;
	
	form.strutsAction.value = '<%=FlightInsResTrendGraphAction.FLY_INS_TREND_FIND %>';

    $.post(url,FormQueryString(form), function(_data){
    	drawFlyInsTrendChart(_data)
    });
}


function drawFlyInsTrendChart(_data) {
    var myObj = JSON.parse(_data); // 서버에서 받은 데이터
    var dateObj = JSON.parse(axisData); // x축 데이터

    // 선택된 점검 항목 (checkPointAc의 명세)
    var selectedCheckPoint = document.flightInsResTrendGraphForm['flightInsResTrendGraphDTO.filterFlyinsPointDesc'].value;


    // TX1 및 TX2 데이터 배열 생성
    var tx1DataArr = [];
    var tx2DataArr = [];
    var contentsCnt = myObj.data.length;

    for (var i = 0; i < contentsCnt; i++) {
        tx1DataArr.push({ value: myObj.data[i].TX1 }); // TX1 데이터 추가
        tx2DataArr.push({ value: myObj.data[i].TX2 }); // TX2 데이터 추가
    }

    // 그래프 데이터 설정
    var rsltChartData = [
        {
            seriesname: selectedCheckPoint + " TX1", // 선택된 점검 항목 + "TX1"
            data: tx1DataArr,
            color: "#0000FF",
            lineThickness: "3",
            anchorSides: "3", // TX1 데이터 지점을 삼각형으로 설정
            anchorRadius: "10", // TX1 데이터 지점 크기
            anchorBorderColor: "#0000FF", // TX1 데이터 지점 테두리 색상
            anchorBgColor: "#FFFFFF", // TX1 데이터 지점 내부 색상
            legendIconSides: "3", // 범례 아이콘을 삼각형으로 설정
        },
        {
            seriesname: selectedCheckPoint + " TX2", // 선택된 점검 항목 + "TX2"
            data: tx2DataArr,
            color: "#FF0000",
            lineThickness: "3",
            anchorSides: "4", // TX2 데이터 지점을 사각형으로 설정
            anchorRadius: "10", // TX2 데이터 지점 크기
            anchorBorderColor: "#FF0000", // TX2 데이터 지점 테두리 색상
            anchorBgColor: "#FFFFFF", // TX2 데이터 지점 내부 색상
            legendIconSides: "4", // 범례 아이콘을 사각형으로 설정
        },
    ];

    // FusionCharts 그래프 생성
    var flyInsTrendChart = new FusionCharts({
        type: 'msline', // 다중 라인 그래프
        renderAt: 'chart-container', // 그래프를 렌더링할 컨테이너
        width: '80%', // 그래프 너비
        height: '80%', // 그래프 높이
        dataFormat: 'json', // 데이터 포맷
        dataSource: {
            chart: {
                xAxisName: "",
                baseFontSize: "14",
                baseFont: "Malgun Gothic",
                showToolTip: "1",
               // theme: "fusion",
                bgColor: "#ffffff",
                bgAlpha: "100",
                showLegend: "1",
                legendPosition: "bottom",
                drawcrossline: "1",
                legendShadow: "1",
                plotSpacePercent: "15", // 양쪽 간격을 15%로 설정
                labelDisplay: "rotate", // 라벨 회전
                slantLabels: "1", // 라벨 기울임
                legendIconScale: "2", // 범례 아이콘 크기를 2배로 설정
               
            },
            categories: [
                {
                    category: dateObj.data, // x축 데이터
                },
            ],
            dataset: rsltChartData, // 그래프 데이터
            annotations: {
                groups: [
                    {
                        items: [
                            {
                                type: "text",
                                id: "allowance-text",
                                text: "허용치: ±3.0° 이내", // 허용치 텍스트
                                align: "right",
                                font: "Malgun Gothic",
                                bold: "1",
                                fontSize: "14",
                                color: "#FF0000", // 텍스트 색상
                                x: "$canvasEndX - 10", // 그래프 오른쪽 끝
                                y: "$canvasStartY + 10", // 그래프 위쪽
                            },
                        ],
                    },
                ],
            },
        },
    });

    flyInsTrendChart.render(); // 그래프 렌더링
}





</script>

</head>
<BODY style="MARGIN: 0px" marginheight="0" marginwidth="0"> 
<html:form action="/flightInsResTrendGraphList">
<html:hidden property="strutsAction"/>

<html:hidden property="flightInsResTrendGraphDTO.flyinshdrId"/>
<html:hidden property="flightInsResTrendGraphDTO.filterFlyinsTypeId"/>
<html:hidden property="flightInsResTrendGraphDTO.filterEquipId"/>
<html:hidden property="flightInsResTrendGraphDTO.filterFlyinsPointId"/>
    <!-- searchbox 박스 Line -->
	<div class="section_wrap">
		<div class="sheader_box">
			<div class="sheader_wrap"><a></a></div>
			<div class="stitle_wrap">
				<div class="stitle_icon"><a></a></div>
				<div class="stitle_tx"><bean:message key="LABEL.Filter"/></div>
			</div>
			<div class="function_box filter not_fold">
				<div class="fb_group3">
					<div class="sfb_wrap" style="display:none;"></div>
				</div>
			<div class="fb_group2"></div>
			</div>
		</div><!--sheader_box end-->
		<div class="article_box">
			<div class="form_box">
				<!-- 기간 -->
				<div class="field">
				    <label><bean:message key="LABEL.calDate"/></label>
					<div class="calendar_wrap">
				    	<div class="input_box input_carendar">
				       		 <html:text property="flightInsResTrendGraphDTO.filterInsFromDate" tabindex="20" />
				    		<p class="open_calendar"><span>날짜</span></p>
						</div>
						<div class="input_box input_carendar">
				    		<html:text property="flightInsResTrendGraphDTO.filterInsToDate" tabindex="30" />
							<p class="open_calendar"><span>날짜</span></p>
				    	</div>
				    </div>
				</div>
				
				<!-- 검사구분  -->   
				<div class="field">
					<label><bean:message key="LABEL.calType"/></label>
					<div class="input_box">
						<html:text property="flightInsResTrendGraphDTO.filterFlyinsTypeDesc" tabindex="10"/>
							<p class="open_spop">
								<a><span>조회</span></a>
							</p>
					</div>
				</div> 
				
				<!-- 시설  -->   
				<div class="field">
					<label><bean:message key="LABEL.equipment"/></label>
					<div class="input_box">
						<html:text property="flightInsResTrendGraphDTO.filterEquipDesc" tabindex="10"/>
							<p class="open_spop">
								<a><span>조회</span></a>
							</p>
					</div>
				</div> 
				
				<!-- 점검항목  -->   
				<div class="field">
					<label><bean:message key="LABEL.checkPoint"/></label>
					<div class="input_box">
						<html:text property="flightInsResTrendGraphDTO.filterFlyinsPointDesc" tabindex="10"/>
							<p class="open_spop">
								<a><span>조회</span></a>
							</p>
					</div>
				</div> 
			</div>
		</div><!--article_box end-->
    </div> <!--  end section_wrap -->
		
		
	<div class="trend_area">
		<div id="chart-container" style="width:100%; height:100%; background-color:white;"></div>
	</div>

</html:form> 
</body>
</html>