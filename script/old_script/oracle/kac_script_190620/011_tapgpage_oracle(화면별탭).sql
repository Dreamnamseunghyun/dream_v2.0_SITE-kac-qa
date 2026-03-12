---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-03-23 KAC 차한결 최초 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-04-09 KAC 김영완 */
UPDATE
      TAPGPAGE
SET   
      is_use = 'Y'
WHERE 1=1
AND   page_id IN (SELECT page_id FROM TAPAGE WHERE 1=1 AND file_name = 'eduTrplanJobDocLibList');

UPDATE
      TAPGPAGE
SET   
      is_use = 'Y'
WHERE 1=1
AND   c_page_id IN (SELECT page_id FROM TAPAGE WHERE 1=1 AND file_name = 'eduTrplanJobDocLibList');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-10 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-04-24 김영완 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngPastList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngPastDetail') ,'10','Y','LABEL','empName'); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchCertList') ,'20','Y','LABEL','certifi'); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngToolList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngToolDetail') ,'10','Y','LABEL','eduToolDesc'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------     
/** 2018-05-03 김영완 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maDocMultiList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maDocMultiDetail') ,'10','Y','LABEL','docDesc'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-17 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/** 2018-05-18 김영완 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanHdrDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCourseList') ,'10','Y','LABEL','trainDesc'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCourseList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCourseDetail') ,'10','Y','LABEL','courseDesc'); 

/** 2018-05-23 김영완 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngEqTypeList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngEqTypeDetail') ,'10','Y','LABEL','trainDesc'); 
        
UPDATE TAPGPAGE
SET key_no = 'referCert'
WHERE 1=1
AND page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'eduMngTchDetail')
AND key_no = 'certifi'
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-23 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------   
/** 2018-05-24 김영완 KAC */
UPDATE  
      TAPGPAGE
SET
      key_no = 'course'
WHERE 1=1
AND   c_page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'eduTrplanJobSchedList')
;
UPDATE  
      TAPGPAGE
SET
      key_no = 'courseDesc'
WHERE 1=1
AND   c_page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'eduTrplanJobSchedDetail')
;
UPDATE  
      TAPGPAGE
SET
      key_no = 'eduTrainDesc'
WHERE 1=1
AND   c_page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'eduTrplanJobSchedPlanList')
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-29 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------  
/** 2018-05-28 김영완 KAC */
UPDATE 
      TAPGPAGE
SET
      key_no = 'eduTrain'
WHERE 1=1
AND   page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanHdrDetail')
AND   c_page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCourseList')
;

UPDATE 
      TAPGPAGE
SET
      key_no = 'eduTrain'
      ,is_use = 'N'
WHERE 1=1
AND   page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCourseList')
AND   c_page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCourseDetail')
;

/** 2018-05-29 김영완 KAC */
UPDATE 
      TAPGPAGE
SET
      is_use = 'N'
WHERE 1=1
AND   page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCrsList')
AND   c_page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCrsDetail')
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanHdrDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetList') ,'10','Y','LABEL','eduTargetBL'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetDetail') ,'10','Y','LABEL','eduTargetDesc'); 

/** 2018-05-30 김영완 KAC */        
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanHdrDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetSpList') ,'25','Y','LABEL','eduTargetBL'); 
UPDATE
      TAPGPAGE
SET
      ord_no = '20'
WHERE 1=1
AND   page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanHdrDetail')
AND   key_no = 'eduTargetBL'
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-31 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-01 김영완 KAC */
UPDATE
      TAPGPAGE
SET
      is_use = 'N'
WHERE 1=1
AND   c_page_id = (SELECT page_id FROM TAPAGE WHERE file_name LIKE 'assetListMstrToolsList')
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name LIKE 'maEqMachMstrDetail')
;

/** 2018-06-05 김영완 KAC*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqItMstrList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqItMstrDetail') ,'10','Y','LABEL','equipment'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqItMstrDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMstrSpecList') ,'10','Y','TAB','maEqMstrSpecList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqItMstrDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMstrPartList') ,'20','Y','TAB','maEqMstrPartList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqItMstrDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMstrAsmbList') ,'30','Y','TAB','maEqMstrAsmbList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqItMstrDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMstrAssetList') ,'40','Y','TAB','maEqMstrAssetList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqItMstrDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMstrItemsList') ,'15','Y','TAB','maEqMstrItemsList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqItMstrDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqItDocLibList') ,'70','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqItDocLibList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqItDocLibDetail') ,'10','Y','TAB','maDocLibList'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-07 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-11 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-13 김영완 KAC*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsDetail') ,'10','Y','LABEL','woNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsPointList') ,'10','Y','LABEL','pm'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsPointList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsPointDetail') ,'10','Y','LABEL','pm'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-18 김영완 KAC*/        
UPDATE
      TAPGPAGE
SET
      ord_no = '25'
      ,key_no ='eduTargetM'
WHERE 1=1
AND   page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanHdrDetail') 
AND   c_page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetSpList') 
;
        
/** 2018-06-19 김영완 KAC*/
UPDATE
      TAPGPAGE
SET
      key_no = 'eduToolDesc'
WHERE 1=1
AND   page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseDetail')
AND   c_page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseManualList') 
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-07-02 차한결 KAC*/
UPDATE TAPGPAGE x set key_no = 'workPmStdSpecList'
WHERE x.page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'maStdPointHdrDetail')
AND x.c_page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmStdSpecList')
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-04 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-11 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-13 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-08-10 차한결 KAC*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtStckDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtStckChargList') ,'20','Y','LABEL','ptChargList');

 /** 2018-08-16 차한결 KAC*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMachMstrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetListFuncinsHistList') ,'65','Y','TAB','funcinsHist');

 /** 2018-08-23 차한결 KAC*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appReadyPopup') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRInsDetail') ,'10','Y','SUB','funcInsDaily');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRInsPmList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDInsDetail') ,'45','Y','TAB','PMLIST');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-23 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-08-27 차한결 KAC*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appReadyList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRInsDetail') ,'40','Y','LABEL','date'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appReadyList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRadioInsDetail') ,'50','Y','LABEL','date'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appReadyList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFInsDetail') ,'60','Y','LABEL','date'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appReadyList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFuncInsDetail') ,'70','Y','LABEL','date');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-27 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-08-28 차한결 KAC*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmTrendChart') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiRsltHistList') ,'10','Y','TAB','pmInsHist');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPointDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiRsltHistList') ,'10','Y','TAB','pmInsHist');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-28 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-09-06 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-09-13 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-09-19 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/* 2018-09-28 김은아 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtStckDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtStckPutDateList') ,'20','Y','TAB','ptPutDate'); 

/* 2018-10-01 김은아 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMachMstrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMachMstrFunCheckList') ,'80','Y','LABEL','isFunc');

/* 2018-10-01 김남현 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocCntrCdDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocDataSendMailLocList') ,'10','Y','TAB','maDocDataSendMailLocList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maDocDataSendMailLocList') ,(SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maDocDataSendMailLocDetail') ,'10','Y','TAB','maDocDataMailDetail');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-02 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-10-03 김은아 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrCalList') ,'10','Y','TAB','caliRecord'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO ) VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrCalList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrCalDetail') ,'10','Y','TAB','caliRecord'); 

/** 2018-10-05 이지수 KAC*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataDetail') ,'100','Y','LABEL','docCountrNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataDetail') ,'100','Y','LABEL','excelTypeNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataColList') ,'100','Y','LABEL','column');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataColList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataColDetail') ,'100','Y','LABEL','column');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-06 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-12 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-17 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-10-19 김정우 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMFinsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMFinsDocLibList') ,'999','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMFinsDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMFinsDocLibDetail') ,'010','Y','TAB','maDocLibList');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaYFinsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaYFinsDocLibList') ,'999','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaYFinsDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaYFinsDocLibDetail') ,'010','Y','TAB','maDocLibList');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaWFinsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaWFinsDocLibList') ,'999','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaWFinsDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaWFinsDocLibDetail') ,'010','Y','TAB','maDocLibList');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-24 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-25 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-29 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-11-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-12-05 차한결 */
UPDATE TAPGPAGE x set is_use = 'N'
WHERE x.page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'maEqPartMstrDetail')
AND x.c_page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'maEqPartDocLibList')
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-07 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-27 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-01-04 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-02-12 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-02-25 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-04-09 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2019-05-21 차한결 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDetail') ,'10','Y','TAB','mroMan'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDocLibList') ,'10','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDocLibDetail') ,'10','Y','TAB','maDocLibDetail'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-05-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------