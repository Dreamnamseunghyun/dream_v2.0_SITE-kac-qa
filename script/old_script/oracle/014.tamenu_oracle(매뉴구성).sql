---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-11   박철완 최초 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'설비정보',0,NULL,'010',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'위치분류',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='설비정보'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maEqLocList'),'10',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'설비마스터',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='설비정보'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maEqMstrList'),'30',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'설비종류',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='설비정보'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maEqCatalogList'),'20',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'고장분류',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='설비정보'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maFailureList'),'60',''); 
 
 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'예방작업',0,NULL,'020',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'예방작업일정(연간)',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='예방작업'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maWoYearSchedList'),'30',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'연간부품사용일정',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='예방작업'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maPmYearPtSchedList'),'60',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'예방작업기준',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='예방작업'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maPmMstrList'),'10',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'예방작업일정(월간)',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='예방작업'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maWoMonthSchedList'),'40',''); 
 
 
 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'작업관리',0,NULL,'030',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'이상점검조치',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='작업관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maBdPointList'),'60',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'월간작업일정',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='작업관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maWoMonthWoList'),'50',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'작업결과',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='작업관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maWoResultMstrList'),'20',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'라인가동내역',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='작업관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maWoLinepfList'),'70',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'부품사용이력',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='작업관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maWoPtHistList'),'40',''); 
 
 
 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'부품관리',0,NULL,'040',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'예산계획',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='부품관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maPtBudgetList'),'80',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'부품수리',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='부품관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maPtRepList'),'20',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'구매입고',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='부품관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maPtRecList'),'10',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'부품마스터',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='부품관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maPtMstrList'),'70',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'부품창고',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='부품관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maPtWhList'),'900',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'부품재고',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='부품관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maPtStckList'),'30',''); 
 
 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'분석지표',0,NULL,'050',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'설비작업현황',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='분석지표'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maEqWoChart'),'10',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'설비종류별고장분석',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='분석지표'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maBmCtgChart'),'70',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'부품비용분석',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='분석지표'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maPtCostChart'),'20',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'설비별고장분석',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='분석지표'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maBmEqList'),'80',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'부품수리내역',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='분석지표'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maPtRepStatList'),'40',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'일별작업실행율',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='분석지표'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maWoDailyChart'),'100',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'라인고장분석',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='분석지표'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maBmLnChart'),'60',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'과별고장분석',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='분석지표'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maBmGwChart'),'50',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'예산사용현황',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='분석지표'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maPtBgList'),'110',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'고장조치작업',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='분석지표'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maBmActList'),'90',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'부품입고내역',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='분석지표'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maPtRecStatList'),'30',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'예방점검경향분석',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='분석지표'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maPmTrendChart'),'120',''); 
 
 
 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'일반관리',0,NULL,'060',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'보전사원',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='일반관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maEmpList'),'210',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'작업부서',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='일반관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maDeptList'),'200',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'사진첨부',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='일반관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maDocImgList'),'60',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'일반자료실',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='일반관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maDocCntrCdList'),'70',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'첨부문서',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='일반관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maDocLibList'),'50',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'업체정보',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='일반관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maVendorList'),'30',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'동종기계정보',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='일반관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maDocCntrEcList'),'80',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'개인설정',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='일반관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maMyInfo'),'250',''); 
 
 
 
 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'시스템관리',0,NULL,'070',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'설비담당자변경',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='시스템관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maEqMngList'),'50',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'배치작업내역',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='시스템관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maBatchMngList'),'260',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'실시간 접속자',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='시스템관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maSesMngList'),'240',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'사용자',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='시스템관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maUserList'),'230',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'권한명',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='시스템관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maUsrGrpList'),'250',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'사용자코드',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='시스템관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maCdUsrList'),'160',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'메일수신자설정',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='시스템관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maMailList'),'270',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'시스템 접속현황',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='시스템관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maConnChart'),'270',''); 
  INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'시스템 사용현황',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='시스템관리'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maUseChart'),'280',''); 
 
 
 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'MWARE설정',0,NULL,'090',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'다국어',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='MWARE설정'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maLangMngList'),'180',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'레포트',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='MWARE설정'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maReport'),'210',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'시스템코드',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='MWARE설정'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maCdSysList'),'50',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'버튼',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='MWARE설정'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maBtnMngList'),'130',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM) 
 VALUES(SQAMENU_ID.NEXTVAL,'메뉴',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='MWARE설정'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maMenuMngList'),'150',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'화면',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='MWARE설정'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maPgMngList'),'140',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'시스템 환경변수',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='MWARE설정'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maConfigList'),'190',''); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM)
 VALUES(SQAMENU_ID.NEXTVAL,'화면컬럼정의',(SELECT AA.MENU_ID FROM TAMENU AA WHERE AA.DESCRIPTION='MWARE설정'),(SELECT AA.PAGE_ID FROM TAPAGE AA WHERE AA.FILE_NAME='maGrdMngList'),'200',''); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-12   김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system)
values (SQAMENU_ID.nextval,'설비고장내역',(select menu_id FROM TAMENU where description = '분석지표'),(select page_id FROM TAPAGE WHERE file_name='maEqBmList'),'130','N');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system)
values (SQAMENU_ID.nextval,'예방수리내역',(select menu_id FROM TAMENU where description = '분석지표'),(select page_id FROM TAPAGE WHERE file_name='maPmRepList'),'140','N');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system)
values (SQAMENU_ID.nextval,'예방점검내역',(select menu_id FROM TAMENU where description = '분석지표'),(select page_id FROM TAPAGE WHERE file_name='maPmPointList'),'150','N');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system)
values (SQAMENU_ID.nextval,'부서별작업분석',(select menu_id FROM TAMENU where description = '분석지표'),(select page_id FROM TAPAGE WHERE file_name='maDeptWoList'),'160','N');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-12   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-12   노정현 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAMENU (menu_id,description,p_menu_id,page_id,ord_no,is_system)
VALUES (SQAMENU_ID.NEXTVAL, '무정지대표라인', (SELECT menu_id FROM TAMENU WHERE description ='일반관리') , (SELECT page_id FROM TAPAGE WHERE file_name='maNstGrpList'), '260', 'N');

--일반자료실 메뉴 파라미터 세팅
UPDATE TAMENU SET        
    param        = 'maDocCntrCdCommonDTO.docCntrType=CD'       
WHERE menu_id = (SELECT x.menu_id FROM TAMENU x WHERE x.description = '일반자료실')  ;

--일반자료실 자료 (자료타입 세팅)
UPDATE TADOCCNTR SET doccntr_type = 'CD' WHERE description LIKE '%교육자료%';
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-12   노정현 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-16   김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------

delete FROM TAMENU where page_id = (select page_id from tapage where file_name='maStdPointList');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system)
values (SQAMENU_ID.nextval,'예방작업 표준항목',(select menu_id FROM TAMENU where description = '예방작업'),(select page_id FROM TAPAGE WHERE file_name='maStdPointHdrList'),'70','N');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-16   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-26   김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system)
values (SQAMENU_ID.nextval,'질의응답',(select menu_id FROM TAMENU where description = '일반관리'),(select page_id FROM TAPAGE WHERE file_name='maQnaList'),'260','N');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-26   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------

 ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-01   김정우 구매신청 메뉴 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system)
values (SQAMENU_ID.nextval,'구매신청',(select menu_id FROM TAMENU where description = '부품관리'),(select page_id FROM TAPAGE WHERE file_name='maPtBuyReqHdrList'),'80','N');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-01  김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------

 
 /*
  * 
  * 
  * 설비분류	위치분류	설비가 어디에 위치하는지에 대한 위치분류 작성하는 기능
	종류분류	설비가 어떤종류를 가지고 있는지에 대한 종류분류를 작성하는 기능
	설비분류	보유설비에 대한 목록를 확인하고 작성하는 기능
	고장분류	고장현상,원인,조치에 대한 분류코들 확인하고 작성하는 기능
		
예방작업	작업기준	일상점검,정기점검,계획보전 작업 기준을 확인하고 작성하는 기능
	작업계획	일상점검,정기점검,계획보전의 년간,월간작업계획을 확인하는 기능
	부품계획	계획보전의 투입되는 부품의 년간,월간사용계획을 확인하는 기능
		
보전작업	작업일정	보전작업자의 작업일정을 확인하고 작업내용을 등록하는 기능
	이상점검	일상점검,정기점검중에서 이상시 즉시조치를 할 수 없는 작업을 확인하는 기능
		
부품관리	부품분류	부품에 대한 마스터 정보를 관리하는 기능, ERP부품을 수신하고 자재품번을 채번하는 기능
	부품재고	창고별로 부품에 대한 장부재고를 확인하는 기능
	부품신청(현장)	현장에서 부품의 구매가 필요한 경우 작성하는 기능
	부품입고(무상)	현장에서 무상입고품에 대한 내용을 등록하는 기능
	부품수리	부품에 대한 수리내역을 등록하고 수리입고를 처리하는 기능
	부품출고(확정)	사용한 부품에 대한 내용을 확인하고 저장품,비저장품의 출고확정하는 기능
	부품창고	부품창고를 확인하고 등록하는 기능
		
사원관리	조직	보전조직을 확인하고 등록하는 기능
	사원	보전사원을 확인하고 등록하는 기능
	개인설정	접속자의 개인설정 정보를 확인하고 조정하는 기능
		
MES연계	라인정지이력	MES에 라인정지 내역을 조회하는 기능
	라인가동시간	MES에 라이별 가동시간을 조회하는 기능
		
자료실	일반자료실	일반자료를 조회하고 등록하는 기능
	매뉴얼자료실	시스템사용자의 매뉴얼 조회하는 기능
	첨부자료실	시스템에 첨부된 파일을 검색하고 조회하는 기능
		
시스템관리	사용자	시스템 접근 사용자를 확인하고 등록하는 기능
	접근권한	시스템 접근권한을 설정하는 기능
	시스템코드	시스템 사용분류코드를 확인하고 등록하는 기능
	현재접속자	현재 시스템에 접속하고 있는 실시간 접속자를 확인하는 기능
	접속이력	시스템 접속이력을 조회하는 기능
		
보전작업분석	설비작업이력	설비별 작업이력을 조회하는 기능
	작업진행현황(부서별)	부서별 작업진행현황을 조회하는 기능
	작업진행현황(전체)	전체부서의 일별로 작업 진행현황을 조회하는 기능
	작업종류분석	부서별 작업종류별 작업건수 및 시간을 조회하는 기능
		
예방작업분석	예방작업이행율(점검)	예방작업중에서 예방점검에 대한 이행율을 조회하는 기능
	예방작업이력(점검)	예방작업중에서 예방점검이력을 조회하는 기능
	예방작업이행율(계획보전)	예방작업중에서 계획보전에 대한 이행율을 조회하는 기능
	예방작업이력(계획보전)	예방작업중에서 계획보전이력을 조회하는 기능
		
설비고장분석	설비고장이력	설비고장이력을 조회하는 기능
	고장분석(부서별)	부서별 고장분석을 조회하는 기능
	고장분석(위치별)	위치별 고장분석을 조회하는 기능
	고장분석(설비종류별)	설비종류별 고장분석을 조회하는 기능
		
부품사용분석	부품사용이력	부품의 작업에 대한 사용이력을 조회하는 기능
	부품사용분석(월별)	월별로 부품의 사용수량, 사용금액을 조회하는 기능
	ERP구매청구현황	ERP에 구매청구 현황을 조회하는 기능
		
예산관리	예산계획	월별 부서별 예산계획을 조회하고 등록하는 기능
	예산사용현황	월별 부서별 예산의 사용현황을 조회하는 기능
  */
 
 
 ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-31   이규선 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------

 INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system)
values (SQAMENU_ID.nextval,'현장구매신청',(select menu_id FROM TAMENU where description = '부품관리'),(select page_id FROM TAPAGE WHERE file_name='maPtPurReqList'),'80','N');
 
  ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-31   이규선 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-08   김정우 메뉴 다국어 라벨  추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
update TAMENU set key_no='CDSYS' WHERE description='시스템코드';
update TAMENU set key_no='EQCTG' WHERE description='설비종류';
update TAMENU set key_no='PTSTCK' WHERE description='부품재고';
update TAMENU set key_no='WORESULT' WHERE description='작업결과';
update TAMENU set key_no='PTREC' WHERE description='구매입고';
update TAMENU set key_no='PTREP' WHERE description='부품수리';
update TAMENU set key_no='YEARPMSCHED' WHERE description='예방작업일정(연간)';
update TAMENU set key_no='PAGECOL' WHERE description='화면컬럼정의';
update TAMENU set key_no='DOCCNTR_EC' WHERE description='동종기계정보';
update TAMENU set key_no='BMEQLIST' WHERE description='설비별고장분석';
update TAMENU set key_no='MAILSET' WHERE description='메일수신자설정';
update TAMENU set key_no='EQBMLIST' WHERE description='설비고장내역';
update TAMENU set key_no='BUDGETMNG' WHERE description='예산관리';
update TAMENU set key_no='PMSTDPOINT' WHERE description='예방작업 표준항목';
update TAMENU set key_no='PTRECSTAT' WHERE description='부품입고내역';
update TAMENU set key_no='BMLNCHART' WHERE description='라인고장분석';
update TAMENU set key_no='PTREPSTAT' WHERE description='부품수리내역';
update TAMENU set key_no='BMCTGCHART' WHERE description='설비종류별고장분석';
update TAMENU set key_no='EQACTION' WHERE description='설비조치작업';
update TAMENU set key_no='PMYEARPTSCHED' WHERE description='연간부품사용일정';
update TAMENU set key_no='MONTHWOSCHED' WHERE description='월간작업일정';
update TAMENU set key_no='BDPOINT' WHERE description='이상점검조치';
update TAMENU set key_no='PTSTOCK' WHERE description='부품창고';
update TAMENU set key_no='SYSUSELIST' WHERE description='시스템 사용현황';
update TAMENU set key_no='EQMSTR' WHERE description='설비마스터';
update TAMENU set key_no='VENDOR' WHERE description='업체정보';
update TAMENU set key_no='NORMALMNG' WHERE description='일반관리';
update TAMENU set key_no='DOCLIB' WHERE description='첨부문서';
update TAMENU set key_no='PTMSTR' WHERE description='부품마스터';
update TAMENU set key_no='PMMSTR' WHERE description='예방작업기준';
update TAMENU set key_no='DOCCNTR_CD' WHERE description='일반자료실';
update TAMENU set key_no='PTCOSTCHART' WHERE description='부품비용분석';
update TAMENU set key_no='BMGWCHART' WHERE description='과별고장분석';
update TAMENU set key_no='PMTREND' WHERE description='예방점검경향분석';
update TAMENU set key_no='COMPSET' WHERE description='회사설정';
update TAMENU set key_no='EQLOC' WHERE description='위치분류';
update TAMENU set key_no='EQINFO' WHERE description='설비정보';
update TAMENU set key_no='PTMNG' WHERE description='부품관리';
update TAMENU set key_no='BMCATEG' WHERE description='고장분류';
update TAMENU set key_no='DOCIMG' WHERE description='사진첨부';
update TAMENU set key_no='MONTHPMSCHED' WHERE description='예방작업일정(월간)';
update TAMENU set key_no='EQWOCHART' WHERE description='설비작업현황';
update TAMENU set key_no='REPORTMNG' WHERE description='레포트';
update TAMENU set key_no='PM' WHERE description='예방작업';
update TAMENU set key_no='maEqMngList' WHERE description='설비담당자변경';
update TAMENU set key_no='BUDGETPLAN' WHERE description='예산계획';
update TAMENU set key_no='SYSCONNLIST' WHERE description='시스템 접속현황';
update TAMENU set key_no='USERMANUAL' WHERE description='사용자매뉴얼';
update TAMENU set key_no='PMPOINTLIST' WHERE description='예방점검내역';
update TAMENU set key_no='MWARESET' WHERE description='MWARE설정';
update TAMENU set key_no='PAGE' WHERE description='화면';
update TAMENU set key_no='MENU' WHERE description='메뉴';
update TAMENU set key_no='BUTTON' WHERE description='버튼';
update TAMENU set key_no='CDUSR' WHERE description='사용자코드';
update TAMENU set key_no='DEPT' WHERE description='작업부서';
update TAMENU set key_no='EMP' WHERE description='보전사원';
update TAMENU set key_no='USRGRP' WHERE description='권한명';
update TAMENU set key_no='USER' WHERE description='사용자';
update TAMENU set key_no='MYINFO' WHERE description='개인설정';
update TAMENU set key_no='LANG' WHERE description='다국어';
update TAMENU set key_no='CONFIG' WHERE description='시스템 환경변수';
update TAMENU set key_no='SESSION' WHERE description='실시간 접속자';
update TAMENU set key_no='SYSMNG' WHERE description='시스템관리';
update TAMENU set key_no='WOMNG' WHERE description='작업관리';
update TAMENU set key_no='KPI' WHERE description='분석지표';
update TAMENU set key_no='PTUSELIST' WHERE description='부품사용내역';
update TAMENU set key_no='BATCHMNG' WHERE description='배치작업내역';
update TAMENU set key_no='WODAILYRATE' WHERE description='일별작업실행율';
update TAMENU set key_no='WOLINEPF' WHERE description='라인가동내역';
update TAMENU set key_no='BUDGETUSELIST' WHERE description='예산사용현황';
update TAMENU set key_no='NONSTOPLIST' WHERE description='무정지현황';
update TAMENU set key_no='NONSTOPGOAL' WHERE description='무정지목표율';
update TAMENU set key_no='PMREPLIST' WHERE description='예방수리내역';
update TAMENU set key_no='DEPTWO' WHERE description='부서별작업분석';
update TAMENU set key_no='PURREQ' WHERE description='현장구매신청';
update TAMENU set key_no='QNA' WHERE description='질의응답';
update TAMENU set key_no='PTBUY' WHERE description='구매신청';
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-08   김정우 메뉴 다국어 라벨  추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/** 2016-06-14 노정현 일일작업일지확인 메뉴 추가 */
INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '작업관리'), (SELECT page_id FROM TAPAGE WHERE file_name ='maWoDailyList'), '90', 
    'N', 'WODAILY');

INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '일반관리'), (SELECT page_id FROM TAPAGE WHERE file_name ='maAppLineList'), '230', 
    'N', 'APPLINE');
     
INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '일반관리'), (SELECT page_id FROM TAPAGE WHERE file_name ='appReadyList'), '235', 
    'N', 'APPREADY');
    
/** 2016-06-28 김정우 무상입고 메뉴추가 */
     INSERT INTO TAMENU
   (MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO)
 VALUES
   (SQAMENU_ID.NEXTVAL, '무상입고',(SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '부품관리'), (SELECT page_id FROM TAPAGE WHERE file_name ='maPtFcRecList'), '90', 
    'N', 'PTFCREC');
    
/** 2016-06-29 노정현 월별보전목표  */
INSERT INTO TAMENU
   (MENU_ID, DESCRIPTION,P_MENU_ID, ORD_NO, IS_SYSTEM, KEY_NO)
 VALUES
       (SQAMENU_ID.NEXTVAL,'보전목표', 0, '100', 'N', 'MAINTGOAL');
 INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '보전목표'), (SELECT page_id FROM TAPAGE WHERE file_name ='maMtGoalList'), '900', 
    'N', 'MONGOAL'); 
    
-------------------------------------
/** 2016-06-30 김정우 - 라인가동계획 메뉴 추가 */
-------------------------------------
INSERT INTO TAMENU
   (MENU_ID, DESCRIPTION,P_MENU_ID, ORD_NO, IS_SYSTEM, KEY_NO)
 VALUES
       (SQAMENU_ID.NEXTVAL,'라인가동', 0, '45', 'N', 'LNRUN');
  INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '보전목표'), (SELECT page_id FROM TAPAGE WHERE file_name ='maLnGoalList'), '910', 
    'N', 'LNGOAL');
     INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '라인가동'), (SELECT page_id FROM TAPAGE WHERE file_name ='maLineRunPlanList'), '900', 
    'N', 'LNRUNPLAN');
    
    
INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '부품관리'), (SELECT page_id FROM TAPAGE WHERE file_name ='maPtIssList'), '95', 
    'N', 'PTISS','MENU', 'Y');
    /** 2016-07-27 김정우 월별재고목표 메뉴추가 */
INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '부품관리'), (SELECT page_id FROM TAPAGE WHERE file_name ='maMonthStockGoalList'), '96', 
    'N', 'MONTHSTOCKGOAL','MENU', 'Y');
/** 2016-07-28 Working Calendar 메뉴추가 */
INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '라인가동'), (SELECT page_id FROM TAPAGE WHERE file_name ='maWoCalList'), '910', 
    'N', 'WORKCAL','MENU', 'Y');
/** 2016-08-01 김정우 일일보전지표 */
INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), (SELECT page_id FROM TAPAGE WHERE file_name ='maDayLocDnChart'), '170', 
    'N', 'DAYLOCDN','MENU', 'Y');
/** 2016-08-03 김정우 월간보전지표 */
INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), (SELECT page_id FROM TAPAGE WHERE file_name ='maMonLocDnChart'), '180', 
    'N', 'MONLOCDN','MENU', 'Y');
/** 2016-08-04 김정우 월간Mttr,Mtbf지표 */
INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), (SELECT page_id FROM TAPAGE WHERE file_name ='maMonMttrChart'), '190', 
    'N', 'MONMTTRMTBF','MENU', 'Y');
INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), (SELECT page_id FROM TAPAGE WHERE file_name ='maYearMttrChart'), '210', 
    'N', 'YEARMTTRMTBF','MENU', 'Y');
 /** 2016-08-03 이규선 연간BD지표 */   
    INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), (SELECT page_id FROM TAPAGE WHERE file_name ='maBmYearChart'), '190', 
    'N', 'BMYEAR','MENU', 'Y');
 /** 2016-08-08 작업유형별현황 */   
    INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), (SELECT page_id FROM TAPAGE WHERE file_name ='maWoTypeChart'), '220', 
    'N', 'WOTYPE','MENU', 'Y');
 /** 2016-08-03 이규선 월간BD지표 */   
        INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), (SELECT page_id FROM TAPAGE WHERE file_name ='maBmMonthChart'), '2000', 
    'N', 'BMMONTH','MENU', 'Y');
 /** 2016-08-16 김정우  교육지표 */   
        INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), (SELECT page_id FROM TAPAGE WHERE file_name ='maTrChart'), '230', 
    'N', 'TRTYPEKPI','MENU', 'Y');
     /** 2016-08-18 김정우  투자지표 */   
        INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), (SELECT page_id FROM TAPAGE WHERE file_name ='maIvChart'), '240', 
    'N', 'IVTYPEKPI','MENU', 'Y');
    
         /** 2016-08-24 김정우  재고지표  */   
        INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), (SELECT page_id FROM TAPAGE WHERE file_name ='maStckChart'), '250', 
    'N', 'STCKKPI','MENU', 'Y');
    
        /** 2016-08-24 이규선  공기구관리 */   
INSERT into TAMENU
   (MENU_ID, DESCRIPTION, P_MENU_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 Values
   (SQAMENU_ID.NEXTVAL, '공기구관리', 0, '920', 
    'N', 'PTTMNG', 'MENU', 'Y');
    
    INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '공기구관리'), (SELECT page_id FROM TAPAGE WHERE file_name ='maPttMstrList'), '100', 
    'N', 'PTTMSTR','MENU', 'Y');
    
     INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '공기구관리'), (SELECT page_id FROM TAPAGE WHERE file_name ='maPttStckList'), '110', 
    'N', 'PTTSTCK','MENU', 'Y');
    
    
     INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '공기구관리'), (SELECT page_id FROM TAPAGE WHERE file_name ='maPttRecList'), '120', 
    'N', 'PTTREC','MENU', 'Y');
    
     
 
      INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '공기구관리'), (SELECT page_id FROM TAPAGE WHERE file_name ='maPttIssList'), '130', 
    'N', 'PTTISS','MENU', 'Y');
 
    INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '공기구관리'), (SELECT page_id FROM TAPAGE WHERE file_name ='maPttRtnList'), '140', 
    'N', 'PTTRTN','MENU', 'Y');
    
        INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '공기구관리'), (SELECT page_id FROM TAPAGE WHERE file_name ='maPttRentList'), '160', 
    'N', 'PTTRENT','MENU', 'Y');
 
     INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '공기구관리'), (SELECT page_id FROM TAPAGE WHERE file_name ='maPttDisList'), '150', 
    'N', 'PTTDIS','MENU', 'Y');
    
    
   /** 2016-09-06 박철완 추가 */     
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE) VALUES(SQAMENU_ID.NEXTVAL,'공장(Plant)',0,NULL,'220','','N','PLANTMNG','MENU','Y'); 
    
 
 
 INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, '0' , null, '960', 'N', 'INTERFACE','MENU', 'Y');
 INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = 'Interface'), (SELECT page_id FROM TAPAGE WHERE file_name ='maIfPtIssList'), '900', 
    'N', 'PTISSINTFHIST','MENU', 'Y');
    /** 2016-09-07 김정우 부품마스터 Interface */
     INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = 'Interface'), (SELECT page_id FROM TAPAGE WHERE file_name ='maIfPtMstrList'), '100', 
    'N', 'PTMSTRINTFHIST','MENU', 'Y');
     /** 2016-09-07 김정우 구매청구 Interface */
    
  INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = 'Interface'), (SELECT page_id FROM TAPAGE WHERE file_name ='maIfPtPoList'), '200', 
    'N', 'PTPOINTFHIST','MENU', 'Y');
    
    /** 2016-09-07 김정우 부품출고처리내역 Interface */
  INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = 'Interface'), (SELECT page_id FROM TAPAGE WHERE file_name ='maIfPtIssErpList'), '300', 
    'N', 'PTISSERPINTFHIST','MENU', 'Y');
    /** 2016-09-07 김정우 재고 Interface */
  INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = 'Interface'), (SELECT page_id FROM TAPAGE WHERE file_name ='maIfPtStockList'), '910', 
    'N', 'PTSTOCKINTFHIST','MENU', 'Y');
    /** 2016-09-08 이규선 예방작업-예방작업일정(기간)*/
    INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
       (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '예방작업'), (SELECT page_id FROM TAPAGE WHERE file_name ='maWoSchedList'), '50', 
    'N', 'WOSCHED','MENU', 'Y');

    /** 2016-09-07 김정우 MES 가동시간 Interface */
  INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = 'Interface'), (SELECT page_id FROM TAPAGE WHERE file_name ='maIfMesRunList'), '500', 
    'N', 'PTMESRUNINTFHIST','MENU', 'Y');
    
    /** 2016-09-07 김정우 MES 정지시간 Interface */
  INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = 'Interface'), (SELECT page_id FROM TAPAGE WHERE file_name ='maIfMesStopList'), '600', 
    'N', 'PTMESSTOPINTFHIST','MENU', 'Y');
/** 2016-09-12 김정우 주간작업일정 추가 */
    
  INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '작업관리'), (SELECT page_id FROM TAPAGE WHERE file_name ='maWoWeekWoList'), '40', 
    'N', 'WEEKWOSCHED','MENU', 'Y');
    
 INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maEqBdChart'), '260', 'N', 'MAEQBDCHART','MENU', 'Y');
/** 2016-09-20 김정우 일별 BD 지표(라인별) 추가 */
 INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maBmDailyLineChart'), '270', 'N', 'BMDAILYLINE','MENU', 'Y');
 INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maWkBdChart'), '280', 'N', 'MAWKBDCHART','MENU', 'Y');
    
     /** 2016-09-21 이규선 월간 BD 지표(라인별) 추가 */
 INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maBmMonthLineChart'), '265', 'N', 'BMMONTHLINE','MENU', 'Y');
/** 2016-09-21 김정우 일별 BD 지표 추가 */
 INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maBmDailyChart'), '290', 'N', 'BMDAILY','MENU', 'Y');
    
    
/** 20160926 김정우 슬로박지표 추가 */
 INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, 0, 
    null, '610', 'N', 'PLANTREPORT','MENU', 'Y');
    
 INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '공장별지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maSlovakReport'), '900', 'N', 'SLOVAKREPORT','MENU', 'Y');
    
    
     INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '공장별지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maCzechReport'), '910', 'N', 'CZECHREPORT','MENU', 'Y');
    
    
  /** 2016-10-13 김정우 메뉴 추가 */
 INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '부품관리'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maPtPoList'), '410', 'N', 'PTPO','MENU', 'Y');

  /** 2016-10-17 김정우 메뉴 추가 */
 INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '일반관리'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maWkCtrList'), '110', 'N', 'WKCTR','MENU', 'Y');
    
      /** 2016-10-19 이규선 메뉴 추가 */
 INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maMonitoring'), '280', 'N', 'CZMONITORING','MENU', 'Y');
    
/** 2016-10-24 노정현 메뉴 추가 */    
 INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '부품관리'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maPtIssEmgList'), '650', 'N', 'PTEMG','MENU', 'Y');
    
/** 2016-10-24 김정우 추가 */
     INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '시스템관리'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maResList'), '910', 'N', 'RES','MENU', 'Y');
    /** 2016- 10-27 금형 관리  슬로바키아만 적용 */
     INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maMoldLayout'), '280', 'N', 'MOLDLAYOUT','MENU', 'Y');
    
    
/** 2016-10-27 노정현 추가 */
INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = 'Interface'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maIfPtRecList'), '920', 'N', 'ERPREC','MENU', 'Y'); 
    
/** 2016-10-28 김정우 금형관리 추가 */
     INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '작업관리'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maMoldsList'), '91', 'N', 'MOLDSMNG','MENU', 'Y');
   
/** 2016-11-03 노정현 Help Desk 추가 */
INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '일반관리'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maHelpList'), '91', 'N', 'HELPDESK','MENU', 'Y');

/** 2016-11-16 노정현 개선진행현황 추가 */
INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = 'MWare Config'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maWrkImpList'), '230', 'Y', 'WRKIMP','MENU', 'Y');
    
/** 2016- 11- 21 김정우 추가 */
INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, 0, null, '620', 'N', 'GKPI','MENU', 'Y');
   
INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '글로벌지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maGlMonthlyMtChart'), '100', 'N', 'GLMONMTCHART','MENU', 'Y');
   
    /** 2016- 11- 22 김정우 추가 */
INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '글로벌지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maGlStockList'), '110', 'N', 'GLSTOCK','MENU', 'Y');
    
    
        /** 2016- 12-14 금형 관리  슬로바키아만 적용 */
     INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maMtlMoldLayout'), '290', 'N', 'MTLMOLDLAYOUT','MENU', 'N');
    
        /** 2017-01-05 몬테레이 일일레포트 */
   INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maMtlDailyReport'), '300', 'N', 'MTLDAILYREPORT','MENU', 'N');
   
    /** 2017-01-05 김정우 작업시간 설정 */
    
     INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '라인가동'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maLineTimeList'), '300', 'N', 'RUNTIMESET','MENU', 'N');
    
    -----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.01.13일-------------------
-----------------------------------------------------------------------------

    /** 2017- 01- 12 이규선 추가 */  
         INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '공장별지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maMtlReport'), '910', 'N', 'MTLREPORT','MENU', 'N');
        
/**2017-01-18 김정우 작업요청 추가 */
         INSERT INTO TAMENU(MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES(SQAMENU_ID.NEXTVAL, 0,null, '210', 'N', 'WOREQ','MENU', 'N');
   
         INSERT INTO TAMENU(MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND 
a.key_type='MENU' AND a.lang='ko') = '작업요청'), null, '100', 'N', 'WOREQDOC','MENU', 'N');
    
         INSERT INTO TAMENU(MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND 
a.key_type='MENU' AND a.lang='ko') = '작업요청서'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maWoReqList'), '100', 'N', 'WOREQLIST','MENU', 'N');

    /** 2017-01-25 김정우 추가 */
        
INSERT INTO TAMENU(MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND 
a.key_type='MENU' AND a.lang='ko') = '작업관리'), 
  (SELECT page_id FROM TAPAGE WHERE file_name ='maWoDayRptList'), '92', 'N', 'WRKDAYRPT','MENU', 'N');
  
  /** 2017-03-02 김정우 추가 */
  
INSERT INTO TAMENU(MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND 
a.key_type='MENU' AND a.lang='ko') = '분석지표'), 
  (SELECT page_id FROM TAPAGE WHERE file_name ='maWoTopFiveList'), '310', 'N', 'WOTOP5','MENU', 'N');
  
/** 2017-03-08 노정현 추가  */
 INSERT INTO TSDEVMENU (sdevmenu_id, sdevmenu_no, description, p_sdevmenu_id, p_sdevmenu_no, sfile_id, sfile_name, ord_no, isuse, key_no, key_type)
 VALUES(sqasdevmenu_id.NEXTVAL, sqasdevmenu_id.CURRVAL, '테스트메뉴', '0', '0',  (SELECT sfile_id FROM TSFILE WHERE sfile_name ='gaPgMngList'), 'gaPgMngList', '500', 'Y', 'gaPgMngList','MENU' );

 /** 2017-03-13 이규선 추가  */
   INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maBzDailyReport'), '300', 'N', 'BZDAILYREPORT','MENU', 'N');
    
 -----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.03.15일-------------------
-----------------------------------------------------------------------------    
     /** 2017-03-16 이규선 추가  */
           INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '공장별지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maBzReport'), '910', 'N', 'BZREPORT','MENU', 'N');
    
    
/** 2017-03-21 노정현 추가  */
    
 INSERT INTO TAEHMENU (ehmenu_id, ehmenu_no, description, p_ehmenu_id, p_ehmenu_no, page_id, file_name, ord_no, is_use, key_no, key_type, param)
 VALUES(sqaehmenu_id.NEXTVAL, sqaehmenu_id.CURRVAL, '메뉴사용자', '0', '0',  (SELECT page_id FROM TAPAGE WHERE file_name ='mcMenuList'), 'mcMenuList', '120', 'Y', 'mcMenuList','MENU', '' );
 
 
 INSERT INTO TAEHMENU (ehmenu_id, ehmenu_no, description, p_ehmenu_id, p_ehmenu_no, page_id, file_name, ord_no, is_use, key_no, key_type, param)
 VALUES(sqaehmenu_id.NEXTVAL, sqaehmenu_id.CURRVAL, '셋팅사용자', '0', '0',  (SELECT page_id FROM TAPAGE WHERE file_name ='mcUserList'), 'mcUserList', '125', 'Y', 'mcUserList','MENU', '' );
 /** 2017-03-23 김정우 추가 */

  INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '분석지표'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maGaDailyReport'), '900', 'N', 'GADAILYREPORT','MENU', 'N');
    



     /** 2017-04-04 이규선 추가 */
     INSERT INTO TAEHMENU (ehmenu_id, ehmenu_no, description, p_ehmenu_id, p_ehmenu_no, page_id, file_name, ord_no, is_use, key_no, key_type, param)
 VALUES(sqaehmenu_id.NEXTVAL, sqaehmenu_id.CURRVAL, '데이터 테이블', '1023', '0',  (SELECT page_id FROM TAPAGE WHERE file_name ='maTableList'), 'maTableList', '99950', 'N', 'maTableList','MENU', '' );
 
 
-----------------------------------------------------------------------------
--------------------------------mseat patch완료 2017.04.04일-------------------
-----------------------------------------------------------------------------   
-----------------------------------------------------------------------------
--------------------------------다이모스 체코 patch완료 2017.04.04일-------------------
-----------------------------------------------------------------------------
 -----------------------------------------------------------------------------
--------------------------------다이모스 슬로박 patch완료 2017.04.04일-------------------
-----------------------------------------------------------------------------
 -----------------------------------------------------------------------------
--------------------------------다이모스 몬테레이 patch완료 2017.04.04일-------------------
-----------------------------------------------------------------------------
 -----------------------------------------------------------------------------
--------------------------------다이모스 slp patch완료 2017.04.04일-------------------
-----------------------------------------------------------------------------
 -----------------------------------------------------------------------------
--------------------------------브라질 patch완료 2017.03.24일-------------------
-----------------------------------------------------------------------------  

-----------------------------------------------------------------------------
--------------------------------다이모스 조지아 patch완료 2017.03.24일-------------------
----------------------------------------------------------------------------
 
 
/** 2017-04-07 노정현 사용자데이터 조회 추가  */
   INSERT INTO TAEHMENU (ehmenu_id, ehmenu_no, description, p_ehmenu_id, p_ehmenu_no, page_id, file_name, ord_no, is_use, key_no, key_type, param)
 VALUES(sqaehmenu_id.NEXTVAL, sqaehmenu_id.CURRVAL, '사용자데이터조회', '0', '0',  (SELECT page_id FROM TAPAGE WHERE file_name ='mcDataSelectList'), 'mcDataSelectList', '130', 'Y', 'mcDataSelectList','MENU', '' );
 
 
 
-----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.04.12일-------------------
-----------------------------------------------------------------------------
 
 /** 2017-04-13 노정현 메뉴 이동 */
 
 INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '시스템관리'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='mcDataSelectList'), '900', 'N', 'mcDataSelectList','MENU', 'N');
  
delete  taehmenu where page_id in (SELECT page_id FROM TAPAGE WHERE file_name ='mcDataSelectList');


UPDATE TAMENU set param = 'mcDataSelectCommonDTO.usrrptType=SEL' WHERE page_id = (
select page_id from tapage where  file_name ='mcDataSelectList'
);


 /** 2017-05-17 노정현 사용자레포트  */
 
  INSERT INTO TAMENU
   (MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES
   (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '시스템관리'), 
    (SELECT page_id FROM TAPAGE WHERE file_name ='maUserRptList'), '900', 'N', 'maUserRptList','MENU', 'N');
    
    
    
     /** 2017-07-03 이규선 자재실사 메뉴추가 */
     INSERT INTO TAMENU
   (MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO)
 VALUES
   (SQAMENU_ID.NEXTVAL, '부품실사',(SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '부품관리'), (SELECT page_id FROM TAPAGE WHERE file_name ='partAdjStkTakeList'), '100', 
    'N', 'PTADJ');
    
    
    
 /** 2017-07-04 박철완  */
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE)
 VALUES(SQAMENU_ID.NEXTVAL,'금형목록'
             ,(select menu_id from tamenu where description = '설비자산')
             ,(select page_id from tapage where file_name = 'maEqMstrMoldList')
             ,'35','','N','EQMOLDMSTR','MENU','Y');
    
    /** 2017-07-11 김정우 추가 */
 INSERT INTO TAEHMENU (ehmenu_id, ehmenu_no, description, p_ehmenu_id, p_ehmenu_no, page_id, file_name, ord_no, is_use,is_basic, key_no, key_type, param)
 VALUES(sqaehmenu_id.NEXTVAL, sqaehmenu_id.CURRVAL, '접근터미널',(SELECT ehmenu_id FROM TAEHMENU WHERE ehmenu_no = 'SITE'),'SITE',  (SELECT page_id FROM TAPAGE WHERE file_name ='consultCompTerminalList'), 'consultCompTerminalList', '99940', 'Y', 'Y', 'TERMINAL','MENU', '' );
 
    
 /** 2017-07-11 노정현 추가  */
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'고장Library',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '고장코드관리'), 
             (select page_id from tapage where file_name = 'failLibraryList')
             ,'310','','N','FAILCODELIB','MENU','Y', 'WEB');
             
             
 /** 2017-07-18 이규선 추가  */            
INSERT INTO TAMENU
   (MENU_ID, DESCRIPTION, P_MENU_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES
   (SQAMENU_ID.NEXTVAL, '자격관리', 0, '1110', 
    'N', 'CERT', 'MENU', 'Y', 'WEB');
    
    
      INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE,SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'자격관리'
             ,(SELECT menu_id FROM tamenu WHERE description = '자격관리')
             ,(SELECT page_id FROM tapage WHERE file_name = 'certList')
             ,'10','','N','CERTLIST','MENU','Y','WEB');
             
/** 2017-07-18 노정현 추가 */
             
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'문서분류체계',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '공유자료'), 
             (select page_id from tapage where file_name = 'docCtgList')
             ,'210','','N','DOCCATEG','MENU','Y', 'WEB');
             
/** 2017-07-18 이규선 추가 */             
INSERT INTO TAMENU
   (MENU_ID, DESCRIPTION, P_MENU_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES
   (SQAMENU_ID.NEXTVAL, '교육관리', 0, '1120', 
    'N', 'EDU', 'MENU', 'Y', 'WEB');

    
    
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE,SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'교육과정'
             ,(SELECT menu_id FROM tamenu WHERE description = '교육관리')
             ,(SELECT page_id FROM tapage WHERE file_name = 'eduList')
             ,'10','','N','EDULIST','MENU','Y','WEB');
             
   /** 2017-07-21 차한결 추가  */
 INSERT INTO TAEHMENU (ehmenu_id, ehmenu_no, description, p_ehmenu_id, p_ehmenu_no, page_id, file_name, ord_no, is_use,is_basic, key_no, key_type, param)
 VALUES(sqaehmenu_id.NEXTVAL, sqaehmenu_id.CURRVAL, '근무일달력'
 		,(SELECT ehmenu_id FROM TAEHMENU WHERE ehmenu_no = 'SITE')
 		,'SITE'
 		,(SELECT page_id FROM TAPAGE WHERE file_name ='consultCompWrkcalList')
 		,'consultCompWrkcalList', '99950', 'Y', 'Y', 'WRKCALLIST','MENU', '' );
 		
 		
 		
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'고장 부위관계',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = 'RCM'), 
             (SELECT page_id FROM tapage WHERE file_name = 'rcmFuncEqList')
             ,'130','','N','RCMFUNCEQ','MENU','Y', 'WEB');
             


/** 2017-07-30 박철완 추가 */             
             
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'예방점검일정(연간)',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '작업일정'),
             (select page_id from tapage where file_name = 'workCalPmRInsYearList')
             ,'600','','N','WORKCALPMRINSYEAR','MENU','Y', 'WEB');

INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'예방점검일정(월간)',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '작업일정'),
             (select page_id from tapage where file_name = 'workCalPmRInsMonthList')
             ,'700','','N','WORKCALPMRINSMONTH','MENU','Y', 'WEB');

INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'예방점검일정(기간)',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '작업일정'),
             (select page_id from tapage where file_name = 'workCalPmRInsPeriodList')
             ,'800','','N','WORKCALPMRINSPERIOD','MENU','Y', 'WEB');

INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'일상점검일정',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '작업일정'),
             (select page_id from tapage where file_name = 'workCalPmDInsMonthList')
             ,'900','','N','WORKCALPMDINSMONTH','MENU','Y', 'WEB');

             
             
/** 2017-07-31 박철완 추가 */             
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'Report',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '자격관리'),
             '','900','','N','REPORT','MENU','Y', 'WEB');


INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'자격증 보유현황',
             (select menu_id from tamenu where description = 'Report' and p_menu_id =  
                                      (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '자격관리')),
             (select page_id from tapage where file_name = 'certRptEmpList')
                                      ,'100','','N','CERTEMPLIST','MENU','Y', 'WEB');

INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'Report',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '교육관리'),
             '','900','','N','REPORT','MENU','Y', 'WEB');
             

INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'교육이수이력',
             (select menu_id from tamenu where description = 'Report' and p_menu_id =  
                                      (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '교육관리')),
             (select page_id from tapage where file_name = 'eduRptEmpList')
                                      ,'100','','N','EDUEMPHIST','MENU','Y', 'WEB');             


                 
/** 2017-08-01 노정현 추가 */
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'FMEA',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = 'RCM'), 
             (SELECT page_id FROM tapage WHERE file_name = 'rcmFmeaList')
             ,'140','','N','RCMFMEA','MENU','Y', 'WEB');
             
/** 2017-08-02 이규선 추가 */
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'Task Selection Map',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = 'RCM'), 
             (SELECT page_id FROM tapage WHERE file_name = 'rcmTaskMapList')
             ,'150','','N','RCMTASK','MENU','Y', 'WEB');
             
/** 2017-08-03 노정현 추가  */
             
             
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'PMTASK',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = 'RCM'), 
             (SELECT page_id FROM tapage WHERE file_name = 'rcmPmtaskList')
             ,'170','','N','RCMPMTASK','MENU','Y', 'WEB');
             
             
  /** 2017-08-08 이규선 추가  */           
 INSERT INTO TAEHMENU (ehmenu_id, ehmenu_no, description, p_ehmenu_id, p_ehmenu_no, page_id, file_name, ord_no, is_use,is_basic, key_no, key_type, param)
 VALUES(sqaehmenu_id.NEXTVAL, sqaehmenu_id.CURRVAL, '컨설팅 부서','1220','0',  (SELECT page_id FROM TAPAGE WHERE file_name ='consultCompDeptList'), 'consultCompTerminalList', '1120', 'Y', 'Y', 'consultCompTerminalList','MENU', '' );
 
  /** 2017-08-08 차한결 추가  */
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
VALUES(SQAMENU_ID.NEXTVAL, 'RCM', 0, '1130', 'N', 'RCM', 'MENU', 'Y', 'WEB');
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE,SERVICE_TYPE)
VALUES(SQAMENU_ID.NEXTVAL,'System분석'
             ,(SELECT menu_id FROM tamenu WHERE description = 'RCM')
             ,(SELECT page_id FROM tapage WHERE file_name = 'rcmSysList')
             ,'10','','N','RCMSYSTEM','MENU','Y','WEB');
             
 /** 2017-08-08 김정우 추가 */
  INSERT INTO TAEHMENU (ehmenu_id, ehmenu_no, description, p_ehmenu_id, p_ehmenu_no, page_id, file_name, ord_no, is_use,is_basic, key_no, key_type, param)
 VALUES(sqaehmenu_id.NEXTVAL, sqaehmenu_id.CURRVAL, '프로그램 가이드',(SELECT ehmenu_id FROM TAEHMENU WHERE ehmenu_no = 'SITE'),'SITE',  (SELECT page_id FROM TAPAGE WHERE file_name ='consultPgmGuideList'), 'consultPgmGuideList', '1500', 'Y', 'Y', 'PGMGUIDE','MENU', '' );
 
   /** 2017-08-08 김정우 추가 */
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE,SERVICE_TYPE)
VALUES(SQAMENU_ID.NEXTVAL,'Criticality Matrix'
             ,(SELECT menu_id FROM tamenu WHERE description = 'RCM')
             ,(SELECT page_id FROM tapage WHERE file_name = 'rcmCrityList')
             ,'180','','N','CRITICALMATRIX','MENU','Y','WEB');
             
/** 2017-08-17 이규선 추가 */          
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'구매절차',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '시스템관리'), 
             (SELECT page_id FROM tapage WHERE file_name = 'invtPrcTpList')
             ,'150','','N','INVTPRC','MENU','Y', 'WEB');
             
/** 2017-08-21 김영주 추가 */
INSERT INTO TAEHMENU (ehmenu_id, ehmenu_no, description, p_ehmenu_id, p_ehmenu_no, page_id, file_name, ord_no, is_basic, is_use, key_type, key_no)
VALUES(SQAEHMENU_ID.NEXTVAL, SQAEHMENU_ID.CURRVAL, '사용자', (SELECT ehmenu_id FROM TAEHMENU WHERE ehmenu_no = 'SITE')
                , 'SITE', (SELECT page_id FROM TAPAGE WHERE file_name='consultCompUserList'), 'consultCompUserList', '1130', 'Y', 'Y', 'MENU', 'USER' )
                
/** 2017-08-22 이근환 추가  */
             
 INSERT INTO TAEHMENU (ehmenu_id, ehmenu_no, description, p_ehmenu_id, p_ehmenu_no, page_id, file_name, ord_no, is_use,is_basic, key_no, key_type, param)
 VALUES(sqaehmenu_id.NEXTVAL, sqaehmenu_id.CURRVAL, '컨설팅 사원','1220','0',  (SELECT page_id FROM TAPAGE WHERE file_name ='consultCompEmpList'), 'consultCompEmpList', '1110', 'Y', 'Y', 'EMP','MENU', '' );
 
 /** 2017-08-22 노정현 추가  */
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'Equipment Investment',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '시스템관리'),
             (SELECT page_id FROM tapage WHERE file_name = 'invtList'),'160','','N','EQUIPINVT','MENU','Y', 'WEB');


/** 2017-08-23 김영주 추가 */
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'설비등급 평가',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '시스템관리'),
             (SELECT page_id FROM TAPAGE WHERE file_name = 'assAssetList'),'992','','N','ASSASSET','MENU','Y', 'WEB');

 
    /** 2017-08-23 김정우 추가 */
    INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE,SERVICE_TYPE)
VALUES(SQAMENU_ID.NEXTVAL,'설비등급 평가기준'
             ,(SELECT menu_id FROM tamenu WHERE description = '시스템관리')
             ,(SELECT page_id FROM tapage WHERE file_name = 'assBaseList')
             ,'991','','N','ASSBASE','MENU','Y','WEB');
             
   /** 2017-08-24 박철완 추가 */             
update tamenu set key_no= 'WOREQRECLIST'  ,ord_no = '200' where  key_no = 'WOREQLIST';


INSERT INTO TAMENU(MENU_ID, P_MENU_ID, PAGE_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES (SQAMENU_ID.NEXTVAL, (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '요청관리')
         ,   (SELECT page_id FROM TAPAGE WHERE file_name ='reqWorkList'), '100', 'N', 'WOREQLIST','MENU', 'N','WEB');
              
              
              
/** 2017-08-24 노정현 */
         
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'Equipment Investment',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '시스템관리'),
             (SELECT page_id FROM tapage WHERE file_name = 'invtPrcList'),'170','','N','EQUIPINVTPRC','MENU','Y', 'WEB');


/** 2017-08-25 이근환 추가 */
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE) 
VALUES(SQAMENU_ID.NEXTVAL,'승인Flow',
			(SELECT menu_id FROM TAMENU WHERE key_no='SYSMNG'),
			(SELECT page_id FROM TAPAGE WHERE file__name='mgrWorkflowList'),'170','','N','WORKFLOW','MENU','Y','WEB');

  /**2017-09-15 장효성 추가 */
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE) 
VALUES(SQAMENU_ID.NEXTVAL,'생산설비목록',
            (SELECT menu_id FROM TAMENU WHERE key_no='EQINFO'),
            (SELECT page_id FROM TAPAGE WHERE file_name='maEqMachMstrList'),'140','','N','EQMACHMSTR','MENU','Y','WEB');

INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE) 
VALUES(SQAMENU_ID.NEXTVAL,'계측기목록',
            (SELECT menu_id FROM TAMENU WHERE key_no='EQINFO'),
             (SELECT page_id FROM TAPAGE WHERE file_name='maEqToolMstrList'),'160','','N','EQTOOLSMSTR','MENU','Y','WEB');

INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE) 
VALUES(SQAMENU_ID.NEXTVAL,'토지,건물목록',
            (SELECT menu_id FROM TAMENU WHERE key_no='EQINFO'),
            (SELECT page_id FROM TAPAGE WHERE file_name='maEqBuildingMstrList'),'170','','N','EQBUILDMSTR','MENU','Y','WEB');
  
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE) 
VALUES(SQAMENU_ID.NEXTVAL,'Utility목록',
            (SELECT menu_id FROM TAMENU WHERE key_no='EQINFO'),
            (SELECT page_id FROM TAPAGE WHERE file_name='maEqUtilityMstrList'),'180','','N','EQUTILMSTR','MENU','Y','WEB');
           
             
  /** 2017-09-19 김정우 추가 */
    INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE,SERVICE_TYPE)
VALUES(SQAMENU_ID.NEXTVAL,'교정표준값'
             ,(SELECT menu_id FROM tamenu WHERE description = '시스템관리')
             ,(SELECT page_id FROM tapage WHERE file_name = 'workPmStdCalibList')
             ,'994','','N','STDCALIB','MENU','Y','WEB');

  /** 2017-09-20 차한결 추가 */
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'PM Work',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT A.key_name FROM TALANG A WHERE A.key_no = x.key_no AND A.key_type='MENU' AND A.lang='ko') = '예방작업' AND page_id IS NULL),
             (SELECT page_id FROM tapage WHERE file_name = 'workPmListWorkList'),'20','','N','PMWMSTR','MENU','Y', 'WEB');           
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'PM Inspection',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT A.key_name FROM TALANG A WHERE A.key_no = x.key_no AND A.key_type='MENU' AND A.lang='ko') = '예방작업' AND page_id IS NULL),
             (SELECT page_id FROM tapage WHERE file_name = 'workPmListInsList'),'30','','N','PMIMSTR','MENU','Y', 'WEB');
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'PM Calibration',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT A.key_name FROM TALANG A WHERE A.key_no = x.key_no AND A.key_type='MENU' AND A.lang='ko') = '예방작업' AND page_id IS NULL),
             (SELECT page_id FROM tapage WHERE file_name = 'workPmListCalList'),'40','','N','PMCMSTR','MENU','Y', 'WEB'); 
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'PM Training',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT A.key_name FROM TALANG A WHERE A.key_no = x.key_no AND A.key_type='MENU' AND A.lang='ko') = '예방작업' AND page_id IS NULL),
             (SELECT page_id FROM tapage WHERE file_name = 'workPmListTrList'),'40','','N','PMTRMSTR','MENU','Y', 'WEB');    

/** 2017-09-20 이규선 추가 */
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'고장작업목록',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT A.key_name FROM TALANG A WHERE A.key_no = x.key_no AND A.key_type='MENU' AND A.lang='ko') = '작업관리' AND page_id IS NULL),
             (SELECT page_id FROM tapage WHERE file_name = 'maWoResultBmMstrList'),'110','','N','WOBMRESULT','MENU','Y', 'WEB');            
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'개선작업목록',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT A.key_name FROM TALANG A WHERE A.key_no = x.key_no AND A.key_type='MENU' AND A.lang='ko') = '작업관리' AND page_id IS NULL),
             (SELECT page_id FROM tapage WHERE file_name = 'maWoCmResultMstrList'),'120','','N','WOCMRESULT','MENU','Y', 'WEB');  
     
/** 2017-09-21 김영주 추가 */
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'순회일정',
             (SELECT menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '작업일정'),
             (SELECT page_id FROM TAPAGE WHERE file_name = 'workListPtrlResultList'),'990','','N','PTRLCAL','MENU','Y', 'WEB');
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'순회일정(월간)',
             (SELECT menu_id FROM TAMENU x WHERE (SELECT a.key_name FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = '작업일정'),
             (SELECT page_id FROM TAPAGE WHERE file_name = 'workCalPmPtrlMonthList'),'991','','N','MONPTRLCAL','MENU','Y', 'WEB');
             
/** 2017-09-21 김정우 */
    INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE,SERVICE_TYPE)
VALUES(SQAMENU_ID.NEXTVAL,'고장영향성 평가'
             ,(SELECT menu_id FROM tamenu WHERE description = '작업관리')
             ,(SELECT page_id FROM tapage WHERE file_name = 'workFmeaList')
             ,'310','','N','WORKFMEA','MENU','Y','WEB');
             
/** 2017-09-22 차한결 추가 */
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'예방점검작업목록',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT A.key_name FROM TALANG A WHERE A.key_no = x.key_no AND A.key_type='MENU' AND A.lang='ko') = '작업관리' AND page_id IS NULL),
             (SELECT page_id FROM tapage WHERE file_name = 'workListPmiList'),'20','','N','WOPMIRESULT','MENU','Y', 'WEB');
             
             
             /**2017-09-22 장효성 추가*/ 
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE) 
VALUES(SQAMENU_ID.NEXTVAL,'교육목록',
            (SELECT menu_id FROM TAMENU WHERE key_no='WOMNG'),
            (SELECT page_id FROM TAPAGE WHERE file_name='maWoResultTrMstrList'),'140','','N','WOTRAINRESULT','MENU','Y','WEB');
            
/**2017-09-25 이규선 추가*/              
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'예방수리작업목록',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT A.key_name FROM TALANG A WHERE A.key_no = x.key_no AND A.key_type='MENU' AND A.lang='ko') = '작업관리' AND page_id IS NULL),
             (SELECT page_id FROM tapage WHERE file_name = 'maWoPmwResultMstrList'),'130','','N','WOPMWRESULT','MENU','Y', 'WEB');  
               
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'교정작업목록',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT A.key_name FROM TALANG A WHERE A.key_no = x.key_no AND A.key_type='MENU' AND A.lang='ko') = '작업관리' AND page_id IS NULL),
             (SELECT page_id FROM tapage WHERE file_name = 'maWoPmcResultMstrList'),'150','','N','WOPMCRESULT','MENU','Y', 'WEB');  
             
/** 2017-09-26 노정현 추가 */
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE) 
VALUES(SQAMENU_ID.NEXTVAL,'자산부품목록',
            (SELECT menu_id FROM TAMENU WHERE key_no='EQINFO'),
            (SELECT page_id FROM TAPAGE WHERE file_name='maEqPartMstrList'),'190','','N','EQDEVICEMSTR','MENU','Y','WEB');
            
/** 2017-09-28 김영주 추가 */
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE,SERVICE_TYPE)
VALUES(SQAMENU_ID.NEXTVAL,'고장영향성 평가요청'
             ,(SELECT menu_id FROM TAMENU WHERE description = '작업관리')
             ,(SELECT page_id FROM TAPAGE WHERE file_name = 'workFmeaReqList')
             ,'311','','N','WORKFMEAREQ','MENU','Y','WEB');
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE,SERVICE_TYPE)
VALUES(SQAMENU_ID.NEXTVAL,'고장영향성 평가접수'
             ,(SELECT menu_id FROM TAMENU WHERE description = '작업관리')
             ,(SELECT page_id FROM TAPAGE WHERE file_name = 'workFmeaResList')
             ,'312','','N','WORKFMEARES','MENU','Y','WEB');
             
/** 2017-10-11 이근환 추가 */
INSERT INTO TAMENU(menu_id,description,p_menu_id,ord_no,is_system,key_no,key_type,is_use,service_type) 
VALUES(SQAMENU_ID.NEXTVAL,'설비종합효율',(SELECT menu_id FROM TAMENU WHERE key_no=(SELECT key_no FROM TALANG WHERE key_name='외부Interface')),'950','N','OEE','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type) 
VALUES(SQAMENU_ID.NEXTVAL,'설비효율(일별)',(SELECT menu_id FROM TAMENU WHERE key_no=(SELECT key_no FROM TALANG WHERE key_name='설비종합효율')),(SELECT page_id FROM TAPAGE WHERE file_name='daewoongKpiOeeDailyList'),'100','N','dailyOEE','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type) 
VALUES(SQAMENU_ID.NEXTVAL,'설비효율(월별)',(SELECT menu_id FROM TAMENU WHERE key_no=(SELECT key_no FROM TALANG WHERE key_name='설비종합효율')),(SELECT page_id FROM TAPAGE WHERE file_name='daewoongKpiOeeMonthlyList'),'200','N','monthlyOEE','MENU','Y','WEB');


/** 2017-10-16 김영주 추가 */
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES(SQAMENU_ID.NEXTVAL,'표준점검항목',
             (SELECT x.menu_id FROM TAMENU x WHERE (SELECT a.key_no FROM TALANG a WHERE a.key_no = x.key_no AND a.key_type='MENU' AND a.lang='ko') = 'PM'),
             (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmCheckList'),'60','','N','StdPmCheckList','MENU','Y', 'WEB');
             
/**  2017-10-17 이근환 추가*/
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'Report',(SELECT menu_id FROM TAMENU WHERE key_no='EQINFO'),'',400,'N','REPORT','MENU','Y','WEB');

INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'설비LCC분석 - 고장TOP(설비)',(SELECT menu_id FROM TAMENU WHERE p_menu_id=(SELECT menu_id FROM TAMENU WHERE key_no='EQINFO') AND key_no='REPORT'),(SELECT page_id FROM TAPAGE WHERE file_name='assetReportLccEquipList'),'0010','N','LCCByEqp','MENU','Y','WEB');

INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'설비LCC분석 - 고장TOP(위치)',(SELECT menu_id FROM TAMENU WHERE p_menu_id=(SELECT menu_id FROM TAMENU WHERE key_no='EQINFO') AND key_no='REPORT'),(SELECT page_id FROM TAPAGE WHERE file_name='assetReportLccLocList'),'0020','N','LCCByLoc','MENU','Y','WEB');

/** 2017-10-24 김영주 추가 */
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE,SERVICE_TYPE)
VALUES(SQAMENU_ID.NEXTVAL,'일상점검목록'
             ,(SELECT menu_id FROM TAMENU WHERE description = '예방점검작업목록')
             ,(SELECT page_id FROM TAPAGE WHERE file_name = 'workPmiDInsList')
             ,'300','','N','TINSPECTION','MENU','Y','WEB');

/** 2017-10-24 장효성 추가 */             
 INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'장애보고'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='WOMNG')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='kacBdList')
               ,'800','N','BDLIST','MENU','Y','WEB');            

/** 2017-10-30 이규선 추가 */  
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE,SERVICE_TYPE)
VALUES(SQAMENU_ID.NEXTVAL,'비행검사 목록'
             ,(SELECT menu_id FROM TAMENU WHERE description = '예방작업설정')
             ,(SELECT page_id FROM TAPAGE WHERE file_name = 'workFinsList')
             ,'300','','N','WORKFINS','MENU','Y','WEB');
             
             
 /** 2017-11-09 이규선 추가 */               
 INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE,SERVICE_TYPE)
VALUES(SQAMENU_ID.NEXTVAL,'관리검사 목록'
             ,(SELECT menu_id FROM TAMENU WHERE description = '예방작업설정')
             ,(SELECT page_id FROM TAPAGE WHERE file_name = 'workMnginsList')
             ,'310','','N','WORKMNGINS','MENU','Y','WEB');
             
             
 /** 2017-11-10 장효성 KAC 추가 */                           
 INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'안전컨설팅'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='WOMNG')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='kacBdSafetyList')
               ,'810','N','SAFETYCONSULT','MENU','Y','WEB');       
               
     /** 2017-11-16 장효성 KAC 추가 */            
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'교육훈련과정'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduCourseList')
               ,'010','N','TREDULIST','MENU','Y','WEB');

/** 2017-11-21 차한결 KAC 추가 */
INSERT INTO TAMENU(MENU_ID, DESCRIPTION, P_MENU_ID, PAGE_ID,ORD_NO,PARAM,IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE,SERVICE_TYPE)
VALUES(SQAMENU_ID.NEXTVAL,'공항현황 목록'
             ,(SELECT menu_id FROM TAMENU WHERE description = '설비자산' AND service_type = 'WEB')
             ,(SELECT page_id FROM TAPAGE WHERE file_name = 'assetAirportList')
             ,'350','','N','ASSETAIRPORT','MENU','Y','WEB');
             
             
/** 2017-11-23 이규선 KAC 추가 */             
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'교육훈련과정'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduYearPlanHdrList')
               ,'050','N','EDUYEAR','MENU','Y','WEB');
               
/** 2017-11-23 장효성 KAC 추가 */
 INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'교수목록'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduMngProfList')
               ,'020','N','PROFLIST','MENU','Y','WEB');     

INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'교육조직관리'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduMngDeptList')
               ,'030','N','EDUOGMNG','MENU','Y','WEB');

/** 2017-11-27 차한결 KAC 추가 */
 INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'교육훈련기록'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduHistList')
               ,'060','N','EDUHIST','MENU','Y','WEB');
               
    /** 2017-11-27 장효성 KAC 추가 */           
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'교관관리'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduMngTchList')
               ,'040','N','EDUTCHMNG','MENU','Y','WEB');

/** 2017-11-29 장효성 KAC 추가 */                          
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'초기교육훈련'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduTrplanBasicList')
               ,'070','N','BASICEDUTR','MENU','Y','WEB');
               
               INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'정기교육훈련'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduTrplanRoutineList')
               ,'120','N','ROUTINEEDUTR','MENU','Y','WEB');

               
  /** 2017-12-01 장효성 KAC 추가 */                
               INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'직무교육훈련실기'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduTrevalJobList')
               ,'100','N','TREVALJOB','MENU','Y','WEB');

    /** 2017-12-01 차한결 KAC 추가 */ 
  INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'직무교육훈련'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduTrplanJobList')
               ,'080','N','EDUJOBTRAIN','MENU','Y','WEB');
               
/**  2017-12-12 차한결 KAC */
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'자격증관리'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduMngCertList')
               ,'130','N','EDUCERTMNG','MENU','Y','WEB');
INSERT INTO TAMENU
   (MENU_ID, DESCRIPTION, P_MENU_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES
   (SQAMENU_ID.NEXTVAL, '정기검사', 0, '0310', 
    'N', 'REGINS', 'MENU', 'Y', 'WEB');
    
INSERT INTO TAMENU
   (MENU_ID, DESCRIPTION, P_MENU_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES
   (SQAMENU_ID.NEXTVAL, '장애관리', 0, '0320', 
    'N', 'BDMNG', 'MENU', 'Y', 'WEB');
    
INSERT INTO TAMENU
   (MENU_ID, DESCRIPTION, P_MENU_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES
   (SQAMENU_ID.NEXTVAL, '안전컨설팅', 0, '0330', 
    'N', 'SAFETYCONSULT', 'MENU', 'Y', 'WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type,param)
VALUES(SQAMENU_ID.NEXTVAL,'무선국검사'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='REGINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='maPmMstrList')
               ,'920','N','FREQINS','MENU','Y','WEB'
               ,'maPmMstrCommonDTO.workKind=FREQINS');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type,param)
VALUES(SQAMENU_ID.NEXTVAL,'성능검사'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='REGINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='maPmMstrList')
               ,'930','N','FUNCINS','MENU','Y','WEB'
               ,'maPmMstrCommonDTO.workKind=FUNCINS');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type,param)
VALUES(SQAMENU_ID.NEXTVAL,'운용중지검사'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='REGINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='maPmMstrList')
               ,'940','N','BDSTINS','MENU','Y','WEB'
               ,'maPmMstrCommonDTO.workKind=BDSTINS');
INSERT INTO TAMENU
   (MENU_ID, DESCRIPTION, P_MENU_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES
   (SQAMENU_ID.NEXTVAL, '예방점검KPI', 0, '0360', 
    'N', 'INSREPORT', 'MENU', 'Y', 'WEB');
UPDATE tamenu set p_menu_id = (SELECT menu_id FROM tamenu WHERE key_no = 'INSREPORT')
WHERE key_no IN ('BDPOINT','PMTREND','PMPOINTLIST','workNoGoodInsList');


               
/**  2017-12-13 장효성 KAC */
  INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'SMSKPI지표'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='INSREPORT')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='kacPmkpiSmsList')
               ,'100','N','SMSKPIINDICA','MENU','Y','WEB');
               
/**  2017-12-15 차한결 KAC */
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'파티션관리'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='SYSCONFIGSETTING')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='mgrPttList')
               ,'200','N','MGRPTT','MENU','Y','WEB');

/** 2018-01-17 차한결 KAC */
INSERT INTO TAMENU
   (MENU_ID, DESCRIPTION, P_MENU_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES
   (SQAMENU_ID.NEXTVAL, '비행점검', 0, '0380', 
    'N', 'FLYINS', 'MENU', 'Y', 'WEB');
    
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'비행점검정의'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='FLYINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workPmListFInsList')
               ,'010','N','FLYINSMSTR','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'비행점검일정관리(연간)'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='FLYINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workCalPmFInsYearList')
               ,'020','N','FLYINSYEAR','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'비행점검일정관리(월간)'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='FLYINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workCalPmFInsMonthList')
               ,'030','N','FLYINSMONTH','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'비행점검일정관리(기간)'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='FLYINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workCalPmFInsPeriodList')
               ,'040','N','FLYINSPERIOD','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'비행점검결과기록/확인'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='FLYINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workPmiFInsList')
               ,'050','N','FLYINSRSLT','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'비행점검업무일지'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='FLYINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='maWoDayRptFInsList')
               ,'060','N','FLYINSDAYRPT','MENU','Y','WEB');
               
               
/** 2018-01-18 장효성 KAC */
  INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'작업그룹관리'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='NORMALMNG')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='orgWrkgrpList')
               ,'310','N','WRKGRP','MENU','Y','WEB');

/** 2018-01-23 김영완 KAC */
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'개인별훈련계획'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduUserPlanList')
               ,'140','N','EDUUSERPLAN','MENU','Y','WEB');
/** 2018-01-24 장효성 KAC */
               
               
 INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'게시판'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='FLYINS')
               ,0,'070','N','RESOURCES','MENU','Y','WEB');

  INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'연간비행검사'
               ,(SELECT menu_id FROM TAMENU WHERE p_menu_id=(SELECT menu_id FROM TAMENU WHERE key_no='FLYINS') AND key_no='RESOURCES')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='reqQnaYFinsList')
               ,'010','N','YQNA','MENU','Y','WEB');

INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'월간비행검사'
               ,(SELECT menu_id FROM TAMENU WHERE p_menu_id=(SELECT menu_id FROM TAMENU WHERE key_no='FLYINS') AND key_no='RESOURCES')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='reqQnaMFinsList')
               ,'020','N','MQNA','MENU','Y','WEB');

 INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'주간비행검사'
               ,(SELECT menu_id FROM TAMENU WHERE p_menu_id=(SELECT menu_id FROM TAMENU WHERE key_no='FLYINS') AND key_no='RESOURCES')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='reqQnaWFinsList')
               ,'030','N','WQNA','MENU','Y','WEB');
 
/** 2018-01-29 김영완 KAC */
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'개인별근무표'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduUserWorkList')
               ,'150','N','EDUUSERWORK','MENU','Y','WEB');

/** 2018-01-30 김영완 KAC */
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'자격증목록'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduCertList')
               ,'160','N','EDUCERT','MENU','Y','WEB');

/** 2018-02-05 차한결 KAC */               
INSERT INTO TAMENU
   (MENU_ID, DESCRIPTION, P_MENU_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES
   (SQAMENU_ID.NEXTVAL, '성능확인점검', 0, '0390', 
    'N', 'FUNCINS', 'MENU', 'Y', 'WEB');
    
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'성능확인점검정의'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='FUNCINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workPmListFuncInsList')
               ,'010','N','FUNCINSMSTR','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'성능확인점검일정관리(연간)'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='FUNCINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workCalPmFuncInsYearList')
               ,'020','N','FUNCINSYEAR','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'성능확인점검일정관리(월간)'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='FUNCINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workCalPmFuncInsMonthList')
               ,'030','N','FUNCINSMONTH','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'성능확인점검일정관리(기간)'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='FUNCINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workCalPmFuncInsPeriodList')
               ,'040','N','FUNCINSPERIOD','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'성능확인점검결과기록/확인'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='FUNCINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workPmiFuncInsList')
               ,'050','N','FUNCINSRSLT','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'성능확인점검업무일지'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='FUNCINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='maWoDayRptFuncInsList')
               ,'060','N','FUNCINSDAYRPT','MENU','Y','WEB');

               
  /** 2018-02-06 장효성 KAC */              
 INSERT INTO TAMENU
   (MENU_ID, DESCRIPTION, P_MENU_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES
   (SQAMENU_ID.NEXTVAL, '관리검사', 0, '0385', 
    'N', 'MNGINS', 'MENU', 'Y', 'WEB');
    
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'관리검사일정계획'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='MNGINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workMngList')
               ,'010','N','MNGINSPLAN','MENU','Y','WEB');
       
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'현장진행상태'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='MNGINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workMngFieldMng')
               ,'020','N','MNGFIELDMNG','MENU','Y','WEB');
               
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'지적사항상태'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='MNGINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workMngErMng')
               ,'030','N','MNGERMNG','MENU','Y','WEB');
               
  /** 2018-02-13 차한결 KAC */
INSERT INTO TAMENU
   (MENU_ID, DESCRIPTION, P_MENU_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES
   (SQAMENU_ID.NEXTVAL, '무선국점검', 0, '0392', 
    'N', 'RADIOINS', 'MENU', 'Y', 'WEB');
    
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'무선국점검정의'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='RADIOINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workPmListRadioInsList')
               ,'010','N','RADIOINSMSTR','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'무선국점검일정관리(연간)'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='RADIOINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workCalPmRadioInsYearList')
               ,'020','N','RADIOINSYEAR','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'무선국점검일정관리(월간)'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='RADIOINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workCalPmRadioInsMonthList')
               ,'030','N','RADIOINSMONTH','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'무선국점검일정관리(기간)'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='RADIOINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workCalPmRadioInsPeriodList')
               ,'040','N','RADIOINSPERIOD','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'무선국점검결과기록/확인'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='RADIOINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workPmiRadioInsList')
               ,'050','N','RADIOINSRSLT','MENU','Y','WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'무선국점검업무일지'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='RADIOINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='maWoDayRptRadioInsList')
               ,'060','N','RADIOINSDAYRPT','MENU','Y','WEB');
               
               
 /** 2018-02-21 장효성 KAC */
INSERT INTO TAMENU
   (MENU_ID, DESCRIPTION, P_MENU_ID, ORD_NO, IS_SYSTEM, KEY_NO, KEY_TYPE, IS_USE, SERVICE_TYPE)
 VALUES
   (SQAMENU_ID.NEXTVAL, '전파혼신관리', 0, '0395', 
    'N', 'RADIOINTRMNG', 'MENU', 'Y', 'WEB');
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'전파혼신보고'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='RADIOINTRMNG')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='radioIntrList')
               ,'010','N','RADIOINTR','MENU','Y','WEB');

/** 2018-02-22 장효성 KAC */

INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'전파혼신보고'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='FUNCINS')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workPmiFuncUserList')
               ,'070','N','PMIFUNCUSER','MENU','Y','WEB');

/** 2018-03-01 김영완 KAC */
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'교육훈련기록부'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduTrainRecordList')
               ,'170','N','EDUTRAINRECORD','MENU','Y','WEB');

/** 2018-03-05 김영완 KAC */
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'교과목관리'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='EDU')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='eduMngCourseList')
               ,'180','N','EDUMNGCOURSE','MENU','Y','WEB');
  
/** 2018-03-14 차한결 KAC*/
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'결재요청내역'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='PERSONAL')
               ,(SELECT page_id FROM TAPAGE WHERE file_name='appReqPrcList')
               ,'500','N','APPREQPRCLIST','MENU','Y','WEB');
               
/** 2018-03-14 장효성 KAC*/

UPDATE TAMENU SET
description='작업현황'
,key_no='WORKCHART'
WHERE page_id=(SELECT page_id FROM TAPAGE WHERE file_name='maEqWoChart')
AND key_no='EQWOCHART';

  INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'유지보수비용현황'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='REPORT' AND p_menu_id=(SELECT menu_id FROM TAMENU WHERE key_no='WOMNG' AND p_menu_id=(SELECT menu_id FROM TAMENU WHERE key_no='PMINSMNG' )))
               ,(SELECT page_id FROM TAPAGE WHERE file_name='workRptPtcostList')
               ,'750','N','EQWOCHART','MENU','Y','WEB');
 
/** 2018-03-22 차한결 KAC*/
INSERT INTO TAMENU(menu_id,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type)
VALUES(SQAMENU_ID.NEXTVAL,'일상점검'
,(SELECT menu_id FROM TAMENU WHERE key_no='RINS')
,''
,'003','N','PMIDAY','MENU','Y','WEB'
);