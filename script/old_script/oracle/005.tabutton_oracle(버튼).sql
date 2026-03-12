---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-11   박철완 최초 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'SEARCH','자료검색하기','','100','Y'); 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'INTERFACE','I/F 수신','','490','Y');
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'CONFIRM','작업완료 확정하기','','500','Y');
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'REPORT','레포트파일변환하기(FO)','','510','Y');
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'PDF','출력하기','','520','Y'); 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'SELECT','데이타선택하기','','530','Y');
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'CHPW','비밀번호변경하기','','540','Y');
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'HISTORY','변경이력보기','','550','Y');
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'PHOTO','사진등록하기','','570','Y'); 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'REC_COMPLETE','입고완료 확정하기','','630','Y'); 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'REC_CANCEL','입고취소하기','','640','Y'); 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'REPAIR_V','외주수리완료처리하기','','650','Y');
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'REPAIR_L','사내수리완료처리하기','','660','Y');
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'REPAIR_X','수리불가처리하기','','670','Y');
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'CANCEL','수리취소하기','','680','Y'); 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'FIX','일정확정하기','','800','Y'); 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'SAVENEW','저장후신규생성하기','','860','Y');
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'EXCEL','Excel다운로드','','910','Y');
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'OPEN','세부정보열기','','920','Y'); 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'CREATE','신규생성하기','','930','Y');
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'DELETE','삭제하기','','940','Y'); 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'SAVE','자료저장하기','','945','Y');
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'SETTING','Grid사용자설정','','950','Y');
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'CLOSE','화면닫기','','990','Y'); 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'PLAY','실행하기','','991','Y'); 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(sqabutton_id.nextval, 'WOEX','WO발행','','992','Y'); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-12   김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TABUTTON (button_id, button_no, description, is_use, ord_no) VALUES (SQABUTTON_ID.nextval, 'BREAK','설비고장검색하기','Y',994);
INSERT INTO TABUTTON (button_id, button_no, description, is_use, ord_no) VALUES (SQABUTTON_ID.nextval, 'CHPART','부품교체검색하기','Y',995);
INSERT INTO TABUTTON (button_id, button_no, description, is_use, ord_no) VALUES (SQABUTTON_ID.nextval, 'REPAIR','예방수리검색하기','Y',996);
INSERT INTO TABUTTON (button_id, button_no, description, is_use, ord_no) VALUES (SQABUTTON_ID.nextval, 'INSPECTION','예방점검검색하기','Y',997);
INSERT INTO TABUTTON (button_id, button_no, description, is_use, ord_no) VALUES (SQABUTTON_ID.nextval, 'STANDARD','예방기준확인하기','Y',998);
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-12   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/* 2016-06-22 노정현 결재 승인요청 버튼 추가 */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (SQABUTTON_ID.NEXTVAL, 'APPROVAL', '승인요청', 'Y', '480');
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (SQABUTTON_ID.NEXTVAL, 'APPRLINE', '결재선 선택', 'Y', '485');
   /** 2016-06-27 노정현 버튼 추가  */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (SQABUTTON_ID.NEXTVAL, 'APPRACTION', '결재처리', 'Y', '500');
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (SQABUTTON_ID.NEXTVAL, 'APPRHIST', '결재이력', 'Y', '510');
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (SQABUTTON_ID.NEXTVAL, 'REJECT', '반려', 'Y', '515');
   /** 2016-06-28 김정우 필드가져오기 버튼 추가 */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (SQABUTTON_ID.NEXTVAL, 'IMP_FIELD', '필드가져오기', 'Y', '520');
   /** 2016-07-06 김정우 설비마스터 버튼 추가 */
   
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (SQABUTTON_ID.NEXTVAL, 'EQBM', '설비고장', 'Y', '530');
   
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (SQABUTTON_ID.NEXTVAL, 'PMMSTR', '예방작업기준', 'Y', '540');
   
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (SQABUTTON_ID.NEXTVAL, 'PMWO', '예방작업', 'Y', '550');
   
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (SQABUTTON_ID.NEXTVAL, 'USEPARTS', '사용부품', 'Y', '560');


INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (SQABUTTON_ID.NEXTVAL, 'PMSTD', '기준서', 'Y', '530');
   /** 2016-07-13 김정우  구매신청 버튼 추가 */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (SQABUTTON_ID.NEXTVAL, 'BUYREQ', '구매신청', 'Y', '570');

/** 2016-07-21 노정현 버튼 추가 */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (SQABUTTON_ID.NEXTVAL, 'CONFIRMISS', '출고처리', 'Y', '580');
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (SQABUTTON_ID.NEXTVAL, 'CANCELISS', '출고취소', 'Y', '590');
   ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-07-25   김정우 자재내역확인 버튼 추가 추가작업  */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'PARTHIST', '자재내역보기', 'Y', '999');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-07-25   김정우 외주수리의뢰 버튼 추가 추가작업  */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'REQREPVEN', '외주수리의뢰', 'Y', '999');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-07-28   김정우 근무지정, 휴무지정 추가작업  */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
    INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'DAYON', '선택항목 근무로 지정', 'Y', '999');
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'DAYOFF', '선택항목 휴무로 지정', 'Y', '999');
   
   ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-08-2   이규선 출력버튼 추가작업 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'PRINT', '출력하기', 'Y', '993');
   /** 2016-09-01 김정우 버튼 추가 */
   
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'EQPDF', '설비이력출력', 'Y', '994');
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'WOPDF', '작업결과출력', 'Y', '995');
   
       INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'CONFIRMRTN', '반납확정', 'Y', '994');
   /** 2016-09-05 김정우 버튼 추가 */
   
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.NEXTVAL, 'PTREQPDF', '구매요청서출력', 'Y', '996');
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.NEXTVAL, 'WODAILYPDF', '작업일지출력', 'Y', '997');
   
 INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'RELOAD', '로딩', 'Y', '810');
   /** 2016-09-06 이규선 버튼 추가 */
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'CONFIRMDIS', '폐기확정', 'Y', '994');
   /** 2016-09-07 김정우 접수 버튼추가 */
   
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'RECCONFIRM', '접수확인', 'Y', '999');
   
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'COLSETTING', '항목설정', 'Y', '999');
   
    INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'CHECKDIS', '폐기처리', 'Y', '999');
   
       INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'CHECKRETURN', '반납', 'Y', '999');
   
    /** 20160926 김정우 슬로박지표 추가 */
       INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'REPORTPRINT', '레포트 출력', 'Y', '999');
   
       /** 20161011 이규선 일저재조정 추가 */
          INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'SCHEDRESET', '일정재조정', 'Y', '999');
   
             INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'SCHDRSTCON', '일정재조정확정', 'Y', '999');
   
   
      /** 2016-10-13 김정우 버튼 추가 */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'POCOMPLETE', '발주완료', 'Y', '999');
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'RECCOMPLETE', '입고완료', 'Y', '999');
   /**2016-10-19 김정우 버튼 추가 */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'TRANSFERBSTOCK', '무상입고완료', 'Y', '999');
   
   /** 2016-11-16 김정우 복사 버튼 */
   
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'COPYCREATE', '복사', 'Y', '999');
   
   /** 2016-12-16 이규선 출력 버튼 */   
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'MTLPRPRINT', '몬테레이PR출력', 'N', '999');
      /** 2017-01-11 이규선 작업일정 버튼 */  
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'PMSCHED', '작업일정', 'Y', '999');
   
-----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.01.13일-------------------
-----------------------------------------------------------------------------
   
    
   /**2017-03-03 김정우 추가 */
   
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'PTSTOCKPDF', 'STOCK of PARTS', 'Y', '999');
   
     /** 2017-03-03 이규선 출력 버튼 */   
 INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'BZPRPRINT', '브라질PR출력', 'N', '999');
   
 -----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.03.15일-------------------
-----------------------------------------------------------------------------   
   /** 2017-03-16 김정우 추가 */
   
 INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'LISTBARCODE', 'LIST BARCODE', 'N', '999');
   
   
       /** 2017-03-20 이규선 출력 버튼 */   
 INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.nextval, 'BZSHIFTPRINT', '브라질Daily(Shift)출력', 'N', '999');
   
   
 -----------------------------------------------------------------------------
--------------------------------mseat patch완료 2017.04.04일-------------------
----------------------------------------------------------------------------- 
-----------------------------------------------------------------------------
--------------------------------다이모스체코 patch완료 2017.04.04일-------------------
-----------------------------------------------------------------------------
-----------------------------------------------------------------------------
--------------------------------다이모스 슬로박 patch완료 2017.04.04일-------------------
-----------------------------------------------------------------------------   
-----------------------------------------------------------------------------
--------------------------------다이모스 조지아 patch완료 2017.03.24일-------------------
-----------------------------------------------------------------------------
-----------------------------------------------------------------------------
--------------------------------다이모스 몬테레이 patch완료 2017.03.24일-------------------
-----------------------------------------------------------------------------
-----------------------------------------------------------------------------
--------------------------------다이모스 slp patch완료 2017.03.24일-------------------
-----------------------------------------------------------------------------
   -----------------------------------------------------------------------------
--------------------------------다이모스 조지아 patch완료 2017.03.24일-------------------
-----------------------------------------------------------------------------
-----------------------------------------------------------------------------
--------------------------------다이모스 브라질 patch완료 2017.03.24일-------------------
-----------------------------------------------------------------------------

   
   -----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.04.12일-------------------
----------------------------------------------------------------------------- 
/** 2017-04-18 차한결  메일수신자설정 메일발송 버튼추가  */  
INSERT INTO TABUTTON
	(BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO) 
VALUES
	(sqabutton_id.NEXTVAL, 'SENDMAIL','메일발송','Y','993'); 
	
	
	 /** 2017-07-05 이규선  실사확정 버튼추가  */  
     INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.NEXTVAL, 'CONFIRMTAKE', '실사확정', 'Y', '994');
   
   /** 2017-08-08 김정우 추가 */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.NEXTVAL, 'MATRIXVIEW', 'Matrix 보기', 'Y', '999');
   
      /** 2017-08-17 이규선 추가 */
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.NEXTVAL, 'CTGSELECT', '설비(부위) 선택', 'Y', '999');
   
   /** 2017-08-23 김영주 추가 */
INSERT INTO TABUTTON
    (button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES
    (sqabutton_id.NEXTVAL, 'ASSCOMPLETED','평가 완료','','500','Y');
  
   /** 2017-08-30 차한결 추가  */
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'ADDFENV','운전환경추가','','900','Y');
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'ADDEMP','분석자추가','','900','Y'); 
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'ADDEQ','설비설정추가','','900','Y');
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'ADDASMB','설비부위추가','','900','Y');

/** 2017-09-20 이근환 추가  */
insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use)
values(sqabutton_id.nextval, 'REQUEST','요청','','450','Y'); 
insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use)
values(sqabutton_id.nextval, 'RECEIVE','접수','','450','Y'); 

/** 2017-09-21 김영주 추가  */
INSERT INTO TABUTTON
    (button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES
    (sqabutton_id.NEXTVAL, 'PTRLCOMPLETED','순회완료','','500','Y');

    
/** 2017-09-21 김정우 */
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'APPREQUEST','결재요청','','900','Y');
/** 2017-09-21 김정우 */
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'COPYCALIBSTDVALUE','교정표준값복사','','900','Y');
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'REGBATCHCALIBVAL','측정값일괄등록','','900','Y');

/** 2017-09-22 차한결 */
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'EMPPWRESET','전사원비번리셋','','950','Y');

/** 2017-09-28 김영주 추가 */
INSERT INTO TABUTTON
    (button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES
    (sqabutton_id.NEXTVAL, 'COMPLETED','완료','','500','Y');
    
/** 2017-10-11 김정우 추가 */
INSERT INTO TABUTTON (button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES (sqabutton_id.NEXTVAL, 'REVISION','개정','','500','Y');
INSERT INTO TABUTTON (button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES (sqabutton_id.NEXTVAL, 'REVISIONHISTORY','개정이력','','500','Y');

/** 2017-10-17 이근환 추가 */
insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
values(sqabutton_id.nextval, 'EQLCC','설비별 보기','','100','Y'); 

/** 2017-10-19 이근환 추가 */
insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
values(sqabutton_id.nextval, 'RESETPW','비밀번호리셋','','500','Y'); 

/** 2017-10-20 차한결 추가 */
insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
values(sqabutton_id.nextval, 'REVCOMPLETED','제개정완료','','950','Y'); 

/** 2017-10-31 장효성 추가 KAC*/
 INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'BDREPORT','장애기록부','','200','Y'); 
INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'STOPNOTAM','시설운용중지기록','','200','Y'); 

INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'CAUSEREPORT','시설운용중지기록','','200','Y'); 
INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'RECCANCEL','취소하기','','200','Y'); 

/** 2017-11-02 이규선 추가 KAC*/
 INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'CREATESCHED','일정생성','','200','Y');

  INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'SELECTEQUIP','설비선택','','200','Y'); 

   INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'STDCHSELECT','표준점검항목추가','','200','Y'); 

/** 2017-11-17 차한결 추가 KAC*/
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use)
 VALUES(sqabutton_id.NEXTVAL, 'ADDPMTASK','예방업무적용','','900','Y');

 

 /** 2017-11-30 이규선추가 KAC*/
    INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'UPDATECHECK','점검값변경','','200','Y'); 

 /**  2017-12-08 차한결 KAC */
 INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'ADDPMRSLT','점검결과추가','','900','Y'); 
 INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'ADDWO','W/O 추가','','900','Y');
 
 
  /**  2017-12-08 이규선 KAC */
    INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(sqabutton_id.NEXTVAL, 'APPINTF','결재연동','','200','Y'); 

 /**  2017-12-12 차한결 KAC */
 INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'CERTISSUE','발급','','800','Y'); 
 INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'CERTSTOP','정지','','830','Y'); 
 INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'CERTCANCEL','취소','','860','Y'); 
 
 /**  2017-12-15 차한결 KAC */
 INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'APPLY','적용','','900','Y'); 
 INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'CERTEXPIRY','유효','','900','Y');
 
 /** 2018-01-23 차한결 KAC */
 INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'FPREINSCREATE','비행검사 사전생성','','400','Y'); 
 INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'FPOSINSCREATE','비행검사 사후생성','','500','Y'); 
 INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'FRSTINSCREATE','비행검사 결과생성','','600','Y'); 
 
 /** 2018-01-26 장효성 KAC*/
 
INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'NOTAM','NOTAM','','800','Y'); 

/**  2017-01-29 김영완 KAC */
INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'INSERTWORK','현장배치','','900','Y');
INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'MOVEWORK','현장파견','','900','Y');

/**  2017-02-01 김영완 KAC */
INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'CHANGEWORK','근무조변경','','900','Y');

/** 2018-02-07 차한결 KAC */
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'CHANGESCHED','점검일정 변경','','900','Y');

/** 2018-02-08 노정현 KAC */
INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'REFDOC','관련문서','','910','Y');

/**  2017-02-25 김영완 KAC */
INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'REEXAM','재시험','','900','Y');
INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'CERTCONFIRM','자격확인','','910','Y');
INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'EDUCOMP','교육수료','','900','Y');
INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'PRACREQ','실기평가요청','','900','Y');

/**  2017-02-27 장효성 KAC */
INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'SPECREATE','특별점검일추가','','900','Y');

/**  2017-03-12 김영완 KAC */
INSERT INTO TABUTTON(button_id, button_no, description, btn_img, ord_no, is_use) VALUES(sqabutton_id.NEXTVAL, 'TEMPCERT','임시자격증','','900','Y');
