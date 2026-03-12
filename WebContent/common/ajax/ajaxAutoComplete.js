/*===========================================================================
AJAX AutoComplete 체크
author  jung7126
version $Id:$
since   1.0
===========================================================================*/
var autSt,gkeyMap={},gColMap={},gCondition={},gKeyIdMap={},gVal={},gDcondition={},gLabelMap={};gIsCustom={};gChild={};//Keep Map Object Info as Global
var myPop, popGrid, eId, myPopTop;
var lovCommonMap = {
		"TADOCCTG":"docCtgLov"
		,"TAFAILURE":"failCodeLov"
		,"TACRITYVALUE":"rcmCrityValLov"
		,"TADEPT":"deptValLov"
		,"TAEQLOC":"eqLocValLov"
		,"TAPLANT":"plantValLov"
		,"TAASSBASE":"assBaseValLov"
		,"TAASSBASEPVAL":"assBasePointValValLov"
		,"TATABLE":"tableValLov"
		,"TATABCOL":"tableColValLov"
		,"TAPARTS":"partsValLov"
		,"TAEHMENU":"ehMenuValLov"
		,"TALANG":"langValLov"
		,"TAEQASMB":"eqAsmbValLov"	
		,"TACOMP":"compValLov"	
		,"TACDSYSD":"listOfSysVal"
		,"TAUSER":"lovUserAcList"
		,"TAEMP":"lovEmpAcList"
		,"TAEQUIPMENT":"lovEquipAcList"
		,"TAEQCTG":"lovEqCtgAcList"
		,"TAPMTASKMAPLIST":"rcmTaskMapListLov"
		,"TAINVTPRCTP":"invtPrcTpLov"
		,"TAINVTPRCPH":"invtPrcPhLov"
		,"TAINVTLIST":"invtLov"
		,"TAPMTASKMAP":"lovTaskMapList"
		,"TACRITYLIST":"crityValLov"
		,"TACOURSELIST":"lovEduList"
		,"TAPAGE":"pageValLov"
		,"TAVENDOR":"lovVendorAcList"
		,"TAWORKORDER":"lovWoAcList"
		,"TACERTLIST" :"lovCertList"
		,"TAWKCTR" :"wkCtrValLov"
		,"TAPMENU":"menuValLov"
		,"TAASSET":"lovAssetAcList"
		,"TAPMLST" :"pmValLov"
		,"TAWAREHOUSE":"consultCompWarehouseLov"
		,"TAWRKCALLIST":"wrkCalListLov"
		,"TACDUSRD":"lovCdUsrdAcList"
		,"TARCMLIST":"rcmPmtaskAcList"
		,"TAEQTOOL":"lovEqToolAcList"
		,"TAEQCTGASMB":"lovEqCtgAsmbList"
		,"TACTCTR":"lovCtCtrList"
		,"TAMESLINE":"lovMesLineList"
		,"TAUSRRPTTAB":"lovUsrRptTabAcList"
		,"TAUSRGRP":"lovUsrGrpAcList"
		,"TAPARTEQUIP":"lovSerialList"
		,"TAPMCALIBSTDTP":"workPmStdCalibValLov"
		,"TASTDCHECKPOINT":"lovStdCheckPointList"		
	    ,"TASTWRKWORK":"lovStdWrkWorkList"
	    ,"TASTWRKPOINT":"lovStdWrkPointList"
	    ,"TAEDUCRSLST":"lovEduCourseList"
	    //,"TAEDUCRSCERT":"lovEduCourseCertList"
	    ,"TAEDUCERT":"lovEduCourseCertList"
	    ,"TAEDUDEPT":"lovEduDeptList"
	    ,"PMIRESULT":"lovPmiRstList"
	    ,"TXRECPTSTOCK":"lovRecPartList"
	    ,"TAPTSTOCK":"lovChargList"
	    ,"TAEMPWRKSPC":"lovWrkgrpList"
	    ,"TAMNGINSLST":"lovMnginsList"
	    ,"TAPTSERNR":"lovPtsernrList"
	    ,"TAEDUTCH":"lovEduMngTchList"
    	,"TAEDUPROF":"lovEduMngProfList"
   		,"EHRDEDUUSER":"lovEhrdEduUserList"
		,"TAEDUUSERPLAN":"lovEduUserPlanList"
		,"TAEDUSPECIAL":"lovEduTrplanJobList"
		,"PMISCHED":"lovPmiSchedList"  //예방점검계획
		,"TAEDUCOURSE":"lovEduMngCourseList"
		,"TAEDUEMPHIST":"lovEduTrainRecordList" //개인별 자격증 및 근무이력
		,"TAPMPOINT":"lovFInfoPointList" //기술성능기록부 점검항목 조회
		,"TAEDUEQTYPE":"lovEduMngEqTypeList" //교육시설구분
		,"TARPTRINSEDIT":"lovKacRptRinsEditList" //점검결과수정
		,"TARPTRINSEDITRPT":"lovKacRptRinsEditRptList" //점검결과수정
};

function autoC(name)
{ 
	var acObjName;   //The Name of Input Object set by AutoComplete function 
	var acKeyMap={};   //This Map is configured with input object name for display and column name to search.
	var acResultMap={}; //This Map is for hidden input object.
	var acConditionMap={}; //This Map is configured with column name and cnodition value for search condition.
	var acDconditionMap={}; //Dynamic Condition 
	var acTable; //The Table Name in Database.
 	var acKeyObjName; // The input object name which is one of 'acResultMap' is for validation.
 	var acResultLabel; // Label for List of Validation ( must pair with resultMap) 
 	var acCustomLov; //Custom LOV String trigger when clicked.
 	var acIsCustom = false; //CustomFunc...Only TableType, promised input names....
 	var acIsMultiSelect = false; //Multi Select Option
 	var acChild; // Input Name of Child Object

 	//It could be Map<input name,column> or just input name. In the case of only input name inserted, the 'setAcName' is essential.
	if(typeof name == "object")
	{
		var cntN = 0;
		for (var key in name)  // key : maPtMstrList.partNo, value : part_no
		{

			if(cntN ==0) acObjName = key;
			
			cntN++;
		}
		acKeyMap = $.extend({}, name);
		acResultMap = $.extend({}, name);

	}
	else if(typeof name == "string")
	{
		//acObjName = name;
		for(var i = 0; i < arguments.length; i++) {
			acKeyMap[arguments[i]] = arguments[i];
			acResultMap[arguments[i]] = arguments[i];
	    }
	}
	
	this.customAc = function(isCustom)
	{
		acIsCustom = isCustom;
	}
	
	this.getAcName = function()
	{ 
		return acObjName; 
	}; 
	
	this.setAcName = function (value) 
	{ 
		acObjName = value; 
	}; 
	
	this.setChild = function (value) 
	{
		acChild = value;
	};
	
	this.setAcCol = function(acColName)
	{
		acKeyMap = {};
		if(typeof acObjName == "undefined" || acObjName == "") 
		{
			alertMessage1("자동완성을 사용할 Input Object의 Name을 넣으세요. ex) setName(name)");
			return;
		}
		else if(typeof acColName == "undefined" || acColName == "")
		{
			alertMessage1("자동완성에 사용할 Table Column명을 넣으세요.");
		}
		
		acKeyMap[acObjName] = acColName;
	}
	
	this.getAcCol = function()
	{
		if(typeof acKeyJson == "undefined" || acKeyJson == "")
		{
			alertMessage1("자동완성에 사용한 Table Column이 없습니다.");
			return;
		}
		else return acKeyJson;
	}
	
	this.setAcResultMap = function(resultMap){

		//acResultMap["DISPLAY"] = "";
		if(typeof resultMap == "object")
		{
			if(typeof acResultMap == "undefined" || acResultMap == "")
			{
				acResultMap = resultMap;			
			}
			else 
			{
				for (var key in resultMap)  // key : maPtMstrList.partNo, value : part_no
				{
					acResultMap[key] = resultMap[key];
				}
			}
		}
		else if(typeof resultMap == "string")
		{
			//Set the unlimited arguments for Value Setting.
			for(var i = 0; i < arguments.length; i++) {
		        acResultMap[arguments[i]] = arguments[i];
		    }
		}
	}
	
	this.getAcResultMap = function()
	{
		if(typeof acResultMap == "undefined" || acResultMap == "")
		{
			alertMessage1("결과 Map이 입력되지 않았습니다.");
			return;
		}
		else return acResultMap;
	}
	
	this.setAcConditionMap = function(condMap)
	{
		if(typeof condMap == "object")
		{
			acConditionMap = condMap;
		}
		else if(typeof condMap == "string")
		{
			//Set the unlimited arguments for Value Setting.
			for(var i = 0; i < arguments.length; i++) {
				acConditionMap[i] = arguments[i];
		    }
		}
	}
	
	this.setAcDConditionMap = function(dCondMap)
	{
		acDconditionMap = dCondMap;
	}
	
	this.setTable = function(tableName)
	{
		acTable = tableName;
	}
	
	this.init = function()
	{
		//Check Essential Value 
		/*if(typeof acKeyMap == "undefined"){
			alertMessage1("자동완성 기능을 사용할 input name과 column명이 없습니다.");
			return;
		}*/
		
		if(typeof acTable == "undefined")
		{
			alertMessage1("자동완성을 사용할 Table명이 필요합니다.");
		}
		
		//Set Only Display 
		if(typeof acResultMap == "undefined")
		{
			acResultMap = {};
			acResultMap["DISPLAY"] = "1";
		}
		else
		{
			var keyAddedColMap = JSON.parse(JSON.stringify(acResultMap));
			var colCnt = 0;
			var newAcResultMap = {};
			
			for (var key in keyAddedColMap)  // key : maPtMstrList.partNo, value : part_no
			{
				acResultMap[key] = keyAddedColMap[key];
			}
			
			for (var key in acResultMap)  // key : maPtMstrList.partNo, value : part_no
			{
				if(colCnt == 0) newAcResultMap = {"DISPLAY" :acResultMap[key]};
				
				newAcResultMap[key] = acResultMap[key];
				colCnt++;
			}
		}
		
		autoCmpt(acKeyMap, newAcResultMap, acTable, acConditionMap, acDconditionMap, acKeyObjName, acResultLabel, acCustomLov, acIsCustom, acIsMultiSelect, acChild);
	}
	
	this.destroy = function()
	{
		$("input[name='"+acObjName+"']").unbind("keyup");
		$("input[name='"+acObjName+"']").next().unbind("click");
	}
	
	this.setAcDisplay = function(colValue)
	{
		/*if(typeof acResultMap == "undefined")
		{
			acResultMap = {};
			acResultMap["DISPLAY"] = colValue;
		}
		else
		{
			var keyAddedColMap = JSON.parse(JSON.stringify(acResultMap));
			var colCnt = 0;
			acResultMap = {"DISPLAY":colValue};
			for (var key in keyAddedColMap)  // key : maPtMstrList.partNo, value : part_no
			{
				acResultMap[key] = keyAddedColMap[key];
			}
		}*/
	}
	//Validation
	this.setKeyName = function(keyName)
	{
		acKeyObjName = {};
		acKeyObjName[keyName] = "";
	}
	//LOV 용 라벨 
	this.setAcResultLabel = function(label)
	{
		if(typeof label == "object")
		{
			acResultLabel = label;
		}
		else alert("라벨 타입설정 필요합니다");
	}
	//Set Custom LOV
	this.setCustomLov = function(lovFnc)
	{
		acCustomLov = lovFnc;
		acIsCustom = true;
	}
	
	this.getCustomLov = function()
	{
		return acCustomLov;
	}

	this.setMultiSelect = function(multi)
	{
		return acIsMultiSelect = multi;
	}
	
	this.exec = function()
	{
		//실행시 한개면 바로 넣고 아니면 냅두고...
		autoComplete(acObjName, acTable, false, true); //code, codeType, val, _exec, _isCustom)
	}
	
	this.openLov = function()
	{
		$("input[name='"+acObjName+"']").next().trigger("click");
	}
}



/**
 * AutoComplete Function (자동완성) 
 * 1
 * @param pkeyMap MAP<Search Key Input Name,Search Key Column> ex) {"maPtDTO.partNo":"part_no"}
 * @param pColMap MAP<Result Input Name,Result Column> ex) {"maPtDTO.partNo":"part_no","maPtDTO.ptDesc":"description"}
 * @param pTable ex) "TAPARTS"
 * @param pCondition MAP<Condition Column,Condition Value> ex) {"part_categ":"SPPT"}
 * @param pkeyIdMap Key Input Name ex){"maPtDTO.partId":"part_id"}
 * @returns
 */
function autoCmpt(pkeyMap, pColMap, pTable, pCondition, pDcondition, pkeyIdMap, pLabel, pCustomLov, pIsCustom, pIsMultiSelect, pChild)
{
	if(typeof pColMap == "undefined" || pColMap == "") pColMap = {};
	if(typeof pCondition == "undefined" || pCondition == "") pCondition = {};
	if(typeof pDcondition == "undefined" || pDcondition == "") pDcondition = {};
	if(typeof pkeyIdMap == "undefined" || pkeyIdMap == "") pkeyIdMap = {};
	if(typeof pLabel == "undefined" || pLabel == "") pLabel = {};
	if(typeof pCustomLov == "undefined") pCustomLov = "";
	if(typeof pIsMultiSelect == "undefined") pIsMultiSelect = false;
	if(typeof pChild == "undefined") pChild = "";
	
	var pCode; 
	var keyCnt = 0;
	for (var key in pkeyMap)
	{
		if(keyCnt == 0) pCode = key;
		
		keyCnt++;
	}
	
	//=================== Remove Inline Event Handler ==============
	
	var tObj = $("[name='"+pCode+"']")
	tObj.removeAttr("onkeydown");
	tObj.next().find('a').removeAttr("href"); //onClick Function
	

	//=================== Key Search & Result Map ==================
	var isInCol = false;
	for(var colKey in pColMap)
	{
		if(colKey == pCode) isInCol = true;
	}	
	//Key Search Condition and input info
	var keyAddedColMap = JSON.parse(JSON.stringify(pkeyMap));
	var colCnt = 0;
	if(!isInCol)
		for (var key in keyAddedColMap)  // key : maPtMstrList.partNo, value : part_no
		{
			pColMap[key] = keyAddedColMap[key];
		}
	//==============================================================
	
	gkeyMap[pCode] = JSON.stringify(pkeyMap);
	gColMap[pCode] = JSON.stringify(pColMap);
	gCondition[pCode] = JSON.stringify(pCondition);
	gDcondition[pCode] = JSON.stringify(pDcondition);  //Dynamic Condition
	gKeyIdMap[pCode] = JSON.stringify(pkeyIdMap);
	gLabelMap[pCode] = JSON.stringify(pLabel);
	gChild[pCode] = pChild;
		
	var inputObj = $("input[name='"+pCode+"']");
	
	if(inputObj.prop("readonly") && inputObj.next(".open_spop").css("display") != "block") return;
	
	if(pChild != "") setReadOnly(pChild);
	
//	if(inputObj.attr("type") == "hidden") return;

	inputObj.on({
		"focusin":function(e){
			if(inputObj.prop("readonly")) return; 
			
			//keyup event 이후로 0.5초 이내에 다시 keyup event 발생시 이전의 keyup event는 Clear.
			if(autSt)clearTimeout(autSt);

			//Before All the process is started, use this function.
			if(typeof beforeAutoCmpt =="function") if(!beforeAutoCmpt(pCode)) return;

			//up arrow, down arrow, enter, tab Key event는 autoComplete function trigger 안함.
			if(!(e.keyCode == 38 || e.keyCode == 40 || e.keyCode == 13 || e.keyCode == 9) || typeof e.keyCode == "undefined")
			{
				autSt = setTimeout("$.globalEval( \"autoComplete('"+pCode+"','"+ pTable+"', "+false+","+false+", "+pIsCustom+");\" )", 500); 
			}
		
			if (!popGrid) return //when Grid in popup is not available, stop here. 
			if (myPop.isVisible()) {
				if (e.keyCode == 38) { // up
					var id = popGrid.getSelectedRowId();
					if (id != null) {
						var ind = popGrid.getRowIndex(id);
						popGrid.selectRow(ind-1);
					} else {
						popGrid.selectRow(0);
					}
				}
				if (e.keyCode == 40) { // down
					var id = popGrid.getSelectedRowId();
					if (id != null) {
						var ind = popGrid.getRowIndex(id);
						popGrid.selectRow(ind+1);
					} else {
						popGrid.selectRow(0);
					}
				}
				if (e.keyCode == 13) { // enter
					var id = popGrid.getSelectedRowId();
					if (id != null && popGrid.getRowIndex(id) >= 0) {
						popGrid.callEvent("onRowSelect",[id]);
					}
					if(myPop) myPop.hide(); 
				}
			}
		},
		"keyup":function(e){
			
			if(inputObj.prop("readonly")) return; 
			
			//console.log(e.ctrlKey +" !!!!	@@@  "+ e.keyCode);
			//키업 event가 발생하면 key Input 제외하고 다른 Input 값을 Clear (TAB 키는 제외)
			var colJsonObj = JSON.parse(gColMap[pCode]);
			if(!(e.keyCode == 38 || e.keyCode == 40 || e.keyCode == 13 || e.keyCode == 9 || (e.ctrlKey && e.keyCode ==67) || e.keyCode == 17 ))
			{
				for (var key in colJsonObj)
				{
					if(M$(key) && key != pCode) M$(key).value = "";
				}
				
				if(pChild != "")
				{
					var colChJsonObj = JSON.parse(gColMap[pChild]);
					for (var key in colChJsonObj)
					{
						if(M$(key)) M$(key).value = "";
					}
					
					if(pChild != "") setReadOnly(pChild);
				}
				
			}
			
			//keyup event 이후로 0.5초 이내에 다시 keyup event 발생시 이전의 keyup event는 Clear.
			if(autSt)clearTimeout(autSt);

			//Before All the process is started, use this function.
			if(typeof beforeAutoCmpt =="function") if(!beforeAutoCmpt(pCode)) return;
			
			//up arrow, down arrow, enter, tab Key event는 autoComplete function trigger 안함.
			if(!(e.keyCode == 38 || e.keyCode == 40 || e.keyCode == 13 || e.keyCode == 9))
			autSt = setTimeout("$.globalEval( \"autoComplete('"+pCode+"','"+ pTable+"', "+false+","+false+", "+pIsCustom+");\" )", 500); 
		
			if (!popGrid) return //when Grid in popup is not available, stop here. 
			if (myPop.isVisible()) {
				if (e.keyCode == 38) { // up
					var id = popGrid.getSelectedRowId();
					if (id != null) {
						var ind = popGrid.getRowIndex(id);
						popGrid.selectRow(ind-1);
					} else {
						popGrid.selectRow(0);
					}
				}
				if (e.keyCode == 40) { // down
					var id = popGrid.getSelectedRowId();
					if (id != null) {
						var ind = popGrid.getRowIndex(id);
						popGrid.selectRow(ind+1);
					} else {
						popGrid.selectRow(0);
					}
				}
				if (e.keyCode == 13) { // enter
					var id = popGrid.getSelectedRowId();
					if (id != null && popGrid.getRowIndex(id) >= 0) {
						popGrid.callEvent("onRowSelect",[id]);
					}
					if(myPop) myPop.hide(); 
				}
			}
		},
   		"blur":function(e){

   			//if (myPop && myPop.isVisible()) return 
   			if(inputObj.prop("readonly")) return; 

   			var pCode = $(e.target).prop("name");  //maPtMstrDetailDTO.partNo
   			var valKeyCnt = 0;
   			for(var key in pkeyIdMap)
   			{
   				valKeyCnt++;
   			}
   			
			//Before All the process is started, use this function.
			if(typeof beforeAutoCmpt =="function") if(!beforeAutoCmpt(pCode)) return;
			
   			if(valKeyCnt>0){
   				setTimeout("$.globalEval( \"autoComplete('"+pCode+"','"+ pTable+"', "+true+","+false+");\" )", 500); 
   			}
   			
   			//autoComplete(pCode,pTable, true); //Validation
   		}
   	}); 
   	
   	if(inputObj.prop("readonly")) inputObj.off("keyup");


   	function openLov(_pageId)
   	{
   		$("input[name='"+pCode+"']").next().on({
   			"click":function(e){

   				//Before All the process is started, use this function.
   				if(typeof beforeAutoCmpt =="function") if(!beforeAutoCmpt(pCode)) return;
   				
   				var pkeyCode;
   				var keyJsonObj = JSON.parse(gkeyMap[pCode]);
   				var keyCodeCnt = 0;
   				for (var key in keyJsonObj){
   					if(keyCodeCnt == 0){
   						pkeyCode = keyJsonObj[key];   // part_no
   					}
   					keyCodeCnt++;
   				}
   				
   				//dDcondition(Dynamic Condition Setting) 
   				var dCondStr = JSON.parse(gDcondition[pCode]);
   				for(var key in dCondStr)  //key : Column 
   				{
   					if(M$(dCondStr[key]))
   					{
   						var conditionJson = JSON.parse(gCondition[pCode]);
   						conditionJson[key] = M$(dCondStr[key]).value;
   						
   						
   						gCondition[pCode] = JSON.stringify(conditionJson);	
   					}
   				}

   				var param = //"code=" + M$(pCode).value + //Key Search Value
				"&keyCode=" + pkeyCode +  //Key Search Column
	            "&codeType=" + pTable +   // Table for Search
	            "&resultCol=" + gColMap[pCode] +// JSON.stringify(gColMap) +
	            "&label=" + gLabelMap[pCode] +// JSON.stringify(gColMap) +
	            "&chName=" + gChild[pCode] +// 
	            "&title=" + $(this).parent().prev().text() +
 	            "&param=" + gCondition[pCode] + //JSON.stringify(gCondition) +  //Search Condition
	            "&isGridSearch=true"+  //For Session Check
   				"&isDecoratorName=popupPage" + 
		        "&popupWidth=810";
   				
   				var multiS = JSON.stringify({multiSelect:"Y"});
   				
   				if(pIsMultiSelect) param = param+"&extCode1="+multiS+"&multiSelect=Y";
   				
   				openLayerPopup(_pageId, param);
   			}
   		});
   	}

   	//if(typeof lovCommonMap[pTable] != "undefined" && pCustomLov == "")
   	if(typeof lovCommonMap[pTable] != "undefined")
   	{
   		openLov(lovCommonMap[pTable]);
   	}
   	else if($("input[name='"+pCode+"']").next().is('.open_spop') && !pIsCustom && $("input[name='"+pCode+"']").next().find('a').prop("href") == "")
   	{
   		openLov("maFinderAc");
   	}
   	else if($("input[name='"+pCode+"']").next().is('.open_spop') && pCustomLov != "")
   	{
   		$("input[name='"+pCode+"']").next().on({
   			"click":function(e){
   				$.globalEval(pCustomLov);
   			}
   		});
   	}
}

/**
 * Request Auto Complete as Post Ajax
 * 
 * code : maPtMstrList.partNo
 * codeType :TAPARTS
 * pIsValidate  : true
 */
function autoComplete(code, codeType, val, _exec, _isCustom)
{
	//Condition could be blank, then {} should be put for JSON Object;
	if(typeof pParam == "undefined" || pParam == "") param = {};
	if(typeof val == "undefined") val = false;
	if(typeof _exec == "undefined") _exec = false;
	if(typeof _isCustom == "undefined") _isCustom = false;
    
	gVal[code] = val;
	
	//Extracting Key Input Name 
	var pCode, pkeyCode;
	var keyJsonObj = JSON.parse(gkeyMap[code]);
	var keyCodeCnt = 0;
	for (var key in keyJsonObj){
		if(keyCodeCnt == 0){
			pCode = key;  //maPtMstrList.partNo
			pkeyCode = keyJsonObj[key];   // part_no
		}
		keyCodeCnt++;
	}
    //If there is no value in Key Input object, the process should stopped!
	/*if(M$(pCode).value == ""){
		if(myPop) myPop.hide(); 
		return;
	}*/
	
	//키값 채크 필요!
	var keyIdJObj 	= JSON.parse(gKeyIdMap[code]);
	var colJsonObj 	= JSON.parse(gColMap[code]);
	var isKeyNull = false;
	if(val)
		for(var key in keyIdJObj)
		{
			for(var i in colJsonObj) // maPtMstrListDTO.partNo
			{
				if(key == i && M$(i).value != "") isKeyNull = true;
			}
		}
	
	//dDcondition(Dynamic Condition Setting) 
	var dCondStr = JSON.parse(gDcondition[code]);
	for(var key in dCondStr)  //key : Column 
	{
		if(M$(dCondStr[key]))
		{
			var conditionJson = JSON.parse(gCondition[code]);
			conditionJson[key] = M$(dCondStr[key]).value;
			
			
			gCondition[code] = JSON.stringify(conditionJson);	
		}
	}
		
	var strutsActionForAc = strutsActionAutoComplete;
	//키항목에 값이 없으면 정지
	if(isKeyNull) return;
	//if(_isCustom) strutsActionForAc = strutsActionValCustom;

	//Post Ajax 
	var actionUrl = contextPath + "/maFinderAc.do";
	var param = "code=" + M$(pCode).value + //Key Search Value
				"&keyCode=" + pkeyCode +  //Key Search Column
	            "&codeType=" + codeType +   // Table for Search
	            "&resultCol=" + gColMap[code] +// JSON.stringify(gColMap) +
	            "&param=" + encodeURIComponent(gCondition[code]) + //JSON.stringify(gCondition) +  //Search Condition
	            "&isGridSearch=true"+  //For Session Check
			    "&strutsAction=" + strutsActionForAc;

	$.post(actionUrl , param,  function(_data){
		if(checkSession(_data) && !_exec) autoCompleteSet(_data, code, codeType, val);
		else setOneValue(_data, code, codeType, val);
	}).done(function() {
	  })
	  .fail(function() {
	  })
	  .always(function() {
	});
	
}

function setOneValue(_jsonObj, code,  pVarDirType, val)
{
	var jsonO = JSON.parse(_jsonObj);
	var listObj = jsonO.data;
	var pValDesc = {};
	
	//Extracting Result Input Name Array for Ajax Result.  
	var colJsonObj = JSON.parse(gColMap[code]);

	//조회 List가 하나일 경우만 세팅
	if(listObj.length == 1)
	{
		var inp = $("input[name='"+code+"']").get(0);

		for (var key in listObj[0])
		{
			for (var colId in colJsonObj)
			{
				//console.log(key+"    "+colJsonObj[colId]);
				if(key.toUpperCase() == colJsonObj[colId].toUpperCase())
				{
					if(M$(colId))
						M$(colId).value = listObj[0][key];
				}
			}

		}
	}
	
}

/**
 * After Post Ajax Request for Auto Compelete.
 * 
 * @param _jsonObj : resultData (JSON)
 * @param code : maPtMstrList.partNo
 * @param pVarDirType : TAPARTS
 * @param pIsValidate : true
 * @returns
 */
function autoCompleteSet(_jsonObj, code,  pVarDirType, val)
{	
	var pValDesc = {};
	var pValCode,onClkE,onHideE;
	var colCnt = 0;
	//Extracting Result Input Name Array for Ajax Result.  
	var colJsonObj = JSON.parse(gColMap[code]);
	for (var key in colJsonObj)
	{
		pValDesc[colCnt] = key; 
		colCnt++;
	}

	//Extracting Key Input Name 
	var keyJsonObj = JSON.parse(gkeyMap[code]);
	pValCode = code;
	
	var ajaxKeyDescType = typeof pValDesc;

	var jsonO = JSON.parse(_jsonObj);
	var listObj = jsonO.data;
	//조회 List가 하나 이상일 경우 팝업으로 띄움
	if(listObj.length >= 1)
	{
		var inp = $("input[name='"+pValCode+"']").get(0);
		var inpWidth = ($("input[name='"+pValCode+"']").width());
		
		if (!myPop)myPop = new dhtmlXPopup({"mode":"bottom"}); //팝업은 아래쪽에...
		else myPop.hide();

		//Set the position of popup.
		var x = window.dhx4.absLeft(inp);	
		var y = window.dhx4.absTop(inp);
		//var w = inp.offsetWidth;
		var w = $("input[name='"+pValCode+"']").parent().width();
		var h = inp.offsetHeight;
		var gridHeight;
		
		eId = myPop.attachEvent("onShow",function(){
			
			gridHeight = (listObj.length)*30+5;

			if(($(window).outerHeight()-y-30) < gridHeight )
			{
				gridHeight = $(window).outerHeight()-30-y;
			}
			
			popGrid = myPop.attachGrid(inpWidth, gridHeight-5);
			popGrid.setImagePath("../dhtmlxSuite/codebase/imgs/")
			popGrid.setNoHeader(true);
			popGrid.init();

			popGrid.parse(_jsonObj,"js");

			popGrid.attachEvent("onRowDblClicked", function(id){
				var topDoc = getTopPage();
				//myForm.setItemValue("country", popGrid.cells(id,1).getValue());
				for(var i = 0; popGrid.getColumnsNum() > i; i++)
		  		{
					if(M$(pValDesc[i]))
					{
						M$(pValDesc[i]).value = popGrid.cells(id,i).getValue().replace(/&gt;/gi, ">");
						if(curPageUpdate)topDoc.updateArray[currentPageId] = pValDesc[i];
					}
		  		}
				
				myPop.hide();
				popGrid.clearSelection();
				
				//After All the process is ended, use this function.
				if(typeof afterAutoCmpt =="function") afterAutoCmpt(code);

			});
			popGrid.attachEvent("onRowSelect", function(id){
				var topDoc = getTopPage();
				for(var i = 0; popGrid.getColumnsNum() > i; i++)
		  		{
					//console.log(popGrid.getColumnId(i));
					for (var key in colJsonObj)
					{
						//console.log(key+"  "+colJsonObj[key]+"   "+id+"   "+getValueById(popGrid, id, colJsonObj[key].toUpperCase()));
						if(colJsonObj[key].toUpperCase() == popGrid.getColumnId(i).toUpperCase())	
						{
							if(M$(key))
							{
								M$(key).value = getValueById(popGrid, id, colJsonObj[key]).replace(/&gt;/gi, ">");
								if(curPageUpdate)topDoc.updateArray[currentPageId] = key;
							}
							//	M$(key).value = popGrid.cells(id,i).getValue().replace(/&gt;/gi, ">");
						}
						
					}
					
					/*if(M$(pValDesc[i]))
						M$(pValDesc[i]).value = popGrid.cells(id,i).getValue().replace(/&gt;/gi, ">");*/
		  		}

				myPop.hide();
				popGrid.clearSelection();
				
				var childName = gChild[code];
				if(typeof childName != "undefined") setReadable(childName);
				
				
				//After All the process is ended, use this function.
				if(typeof afterAutoCmpt =="function") afterAutoCmpt(code);
			});
			
			myPop.detachEvent(eId);
			
		});

		myPop.attachEvent("onClick", function(id){
		      console.log("You have clicked on the item with id="+id);
		});
		
		myPop.show(x,y,w,h);

		if($.browser.name == "Chrome") //크롬의 경우 css가 다르게 적용.
		{
			w = w - 1;
			//gridHeight = gridHeight +17;
		}
		x = x - 1; //border 때문에 1 px 이동.

		//console.log("x:"+x+ " y:"+y+"   gridHeight:"+gridHeight+"  $(window).outerHeight():"+$(window).outerHeight());
		
		//Resize Popup myPop.setDimension(x, gridHeight) 
		var node = document.getElementById(myPop._nodeId);
		node.style.width = w+"px";
		node.style.height = gridHeight+"px";
		myPop._repaint();
		if (myPop._nodeObj != null && typeof(myPop._nodeObj.setSizes) == "function") myPop._nodeObj.setSizes();
		node = null;
		
		$('.dhx_popup_dhx_skyblue').css({
			"left":x
		});

		//When the popup is closed, All of the attached Event should be detached.
		onHideE = myPop.attachEvent("onHide", function(){

			//Is Validation Input?
			if(gVal[code])validKey(code);
			
			myPop.detachEvent(onHideE);
		});

	}
	//When there is no result, if the popup is showed, it should be closed.
	else if(listObj.length == 0)
	{
		if(myPop) myPop.hide();
	}

	var keyIdJson = JSON.parse(gKeyIdMap[code]);
	var keyIdSize = 0;
	for(var key in keyIdJson){
		keyIdSize++;
	}

	//If the Validate is true, all the data inserted will be removed.
	//if(keyIdSize > 0 && listObj.length == 0 && val)
	if(keyIdSize > 0 && val)
	{
		validKey(code);
	}
}

/**
 * Validation
 * Key Input value Check if not clear all
 * @param code
 * @returns
 */
function validKey(code)
{
	var keyIdJObj 	= JSON.parse(gKeyIdMap[code]);
	var colJsonObj 	= JSON.parse(gColMap[code]);
	var isKeyNull = false;
	for(var key in keyIdJObj)
	{
		for(var i in colJsonObj) // maPtMstrListDTO.partNo
		{
			if(key == i && M$(i).value != "") isKeyNull = true;
		}
	}

	if(!isKeyNull)
	{
		if(M$(code).value == "")
		{
			if(myPop) myPop.hide();
		}
		else
		{
			M$(code).value = "";
			for(var i in colJsonObj)
			{
				if(M$(i)) M$(i).value = "";
			}
			
			//M$(code).focus();
			
			alertMessage1(COMMON_CMSG039);
			if(myPop) myPop.hide();			
		}
	}
}



/** ========================CUSTOM FUNCTION ================================== **/

/*
 * System Code Description Auto Complete
 * acSysDesc(targetObjectName, codeObjectName, CodeType);
 * 시스템 코드명으로 시스템 코드 및 코드명 자동완성
 */
function acSysDesc()
{
	var asSysObj, objName, objType, resultObjName, isVal, isYn;
	for(var i = 0; i < arguments.length; i++) {
		if(i == 0) 		objName = arguments[i];
		else if(i == 1) resultObjName = arguments[i];
		else if(i == 2) objType = arguments[i]; 
		else if(i == 3) isVal = arguments[i]; 
		
		if(typeof isVal == "undefined") isVal = false;
    }
	
	isYn = false;
	if(resultObjName == objName && isVal)
	{
		$('form').eq(0).append($("<input type='hidden' name='"+resultObjName+"Id"+"'></input>"));
		$("[name='"+resultObjName+"Id']").val($("[name='"+resultObjName+"']").val());
		
		resultObjName = resultObjName+ "Id";
		
		isYn = true;
	}

	var keyMap = {},labelMap={},resultMap={};
	keyMap[objName] = "description";
	labelMap[objName] = "LABEL.desc";
	resultMap[resultObjName] = "cdsysd_no";

	asSysObj = new autoC(keyMap);
	asSysObj.setTable("TACDSYSD");
	asSysObj.setAcConditionMap({
        	"list_type":objType,
        	"is_use":"Y"
  	   });
	asSysObj.setAcResultMap(resultMap);
	if(isVal && !isYn) asSysObj.setKeyName(resultObjName);
	
	if(objType == "IS_USE")asSysObj.setAcResultLabel(labelMap);  
	else asSysObj.setCustomLov("lovSysDir('"+resultObjName+"', '"+objName+"', '"+objType+"')");
	
	asSysObj.init();

    return asSysObj;
}

/**
 * 시스템코드 Code로 Description을 세팅 (Status나 type등에 사용, 자동완성아님)
 * exec(); 로 실행
 * ex) maPtMstrListForm.elements['maPtMstrCommonDTO.filterMroType'].value = "C";
	   var sysCode = acSysCode("maPtMstrCommonDTO.filterMroType","maPtMstrCommonDTO.filterMroTypeDesc","MRO_TYPE");
	   sysCode.exec();
 * @returns
 */
function acSysCode()
{
	var asSysObj, objName, objType, resultObjName;
	for(var i = 0; i < arguments.length; i++) {
		if(i == 0) objName = arguments[i];
		else if(i == 1) resultObjName = arguments[i];
		else if(i == 2) objType = arguments[i]; 
    }

	var keyMap = {},labelMap={},resultMap={};
	keyMap[objName] = "cdsysd_no";
	labelMap[objName] = "LABEL.code";
	resultMap[resultObjName] = "description";
	
	asSysObj = new autoC(keyMap);
	asSysObj.setTable("TACDSYSD_CODE");
	asSysObj.setAcConditionMap({
			"lang":loginUser.langId,
        	"list_type":objType,
        	"is_use":"Y"
  	   });
	asSysObj.setAcResultMap(resultMap);
	asSysObj.init();

    return asSysObj;
}