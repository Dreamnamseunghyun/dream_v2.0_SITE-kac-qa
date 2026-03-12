---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-11   박철완 최초 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'SEARCH','자료검색하기','','100','Y')
go 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'INTERFACE','I/F 수신','','490','Y')
go
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'CONFIRM','작업완료 확정하기','','500','Y')
go
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'REPORT','레포트파일변환하기(FO)','','510','Y')
go
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'PDF','출력하기','','520','Y')
go 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'SELECT','데이타선택하기','','530','Y')
go
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'CHPW','비밀번호변경하기','','540','Y')
go
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'HISTORY','변경이력보기','','550','Y')
go
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'PHOTO','사진등록하기','','570','Y')
go 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'REC_COMPLETE','입고완료 확정하기','','630','Y')
go 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'REC_CANCEL','입고취소하기','','640','Y')
go 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'REPAIR_V','외주수리완료처리하기','','650','Y')
go
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'REPAIR_L','사내수리완료처리하기','','660','Y')
go
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'REPAIR_X','수리불가처리하기','','670','Y')
go
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'CANCEL','수리취소하기','','680','Y')
go 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'FIX','일정확정하기','','800','Y')
go 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'SAVENEW','저장후신규생성하기','','860','Y')
go
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'EXCEL','Excel다운로드','','910','Y')
go
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'OPEN','세부정보열기','','920','Y')
go 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'CREATE','신규생성하기','','930','Y')
go
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'DELETE','삭제하기','','940','Y')
go 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'SAVE','자료저장하기','','945','Y')
go
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'SETTING','Grid사용자설정','','950','Y')
go
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'CLOSE','화면닫기','','990','Y')
go 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'PLAY','실행하기','','991','Y')
go 
 
 insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
 values(NEXT VALUE FOR sqabutton_id, 'WOEX','WO발행','','992','Y')
go 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-12   김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TABUTTON (button_id, button_no, description, is_use, ord_no) VALUES (NEXT VALUE FOR sqabutton_id, 'BREAK','설비고장검색하기','Y',994)
go
INSERT INTO TABUTTON (button_id, button_no, description, is_use, ord_no) VALUES (NEXT VALUE FOR sqabutton_id, 'CHPART','부품교체검색하기','Y',995)
go
INSERT INTO TABUTTON (button_id, button_no, description, is_use, ord_no) VALUES (NEXT VALUE FOR sqabutton_id, 'REPAIR','예방수리검색하기','Y',996)
go
INSERT INTO TABUTTON (button_id, button_no, description, is_use, ord_no) VALUES (NEXT VALUE FOR sqabutton_id, 'INSPECTION','예방점검검색하기','Y',997)
go
INSERT INTO TABUTTON (button_id, button_no, description, is_use, ord_no) VALUES (NEXT VALUE FOR sqabutton_id, 'STANDARD','예방기준확인하기','Y',998)
go
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-12   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/* 2016-06-22 노정현 결재 승인요청 버튼 추가 */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'APPROVAL', '승인요청', 'Y', '480')
go
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'APPRLINE', '결재선 선택', 'Y', '485')
go
   /** 2016-06-27 노정현 버튼 추가  */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'APPRACTION', '결재처리', 'Y', '500')
go
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'APPRHIST', '결재이력', 'Y', '510')
go
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'REJECT', '반려', 'Y', '515')
go
   /** 2016-06-28 김정우 필드가져오기 버튼 추가 */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'IMP_FIELD', '필드가져오기', 'Y', '520')
go
   /** 2016-07-06 김정우 설비마스터 버튼 추가 */
   
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'EQBM', '설비고장', 'Y', '530')
go
   
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'PMMSTR', '예방작업기준', 'Y', '540')
go
   
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'PMWO', '예방작업', 'Y', '550')
go
   
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'USEPARTS', '사용부품', 'Y', '560')
go


INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'PMSTD', '기준서', 'Y', '530')
go
   /** 2016-07-13 김정우  구매신청 버튼 추가 */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'BUYREQ', '구매신청', 'Y', '570')
go

/** 2016-07-21 노정현 버튼 추가 */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'CONFIRMISS', '출고처리', 'Y', '580')
go
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'CANCELISS', '출고취소', 'Y', '590')
go
   ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-07-25   김정우 자재내역확인 버튼 추가 추가작업  */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'PARTHIST', '자재내역보기', 'Y', '999')
go
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-07-25   김정우 외주수리의뢰 버튼 추가 추가작업  */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'REQREPVEN', '외주수리의뢰', 'Y', '999')
go
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-07-28   김정우 근무지정, 휴무지정 추가작업  */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
    INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'DAYON', '선택항목 근무로 지정', 'Y', '999')
go
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'DAYOFF', '선택항목 휴무로 지정', 'Y', '999')
go
   
   ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-08-2   이규선 출력버튼 추가작업 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'PRINT', '출력하기', 'Y', '993')
go
   /** 2016-09-01 김정우 버튼 추가 */
   
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'EQPDF', '설비이력출력', 'Y', '994')
go
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'WOPDF', '작업결과출력', 'Y', '995')
go
   
       INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'CONFIRMRTN', '반납확정', 'Y', '994')
go
   /** 2016-09-05 김정우 버튼 추가 */
   
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'PTREQPDF', '구매요청서출력', 'Y', '996')
go
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'WODAILYPDF', '작업일지출력', 'Y', '997')
go
   
 INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'RELOAD', '로딩', 'Y', '810')
go
   /** 2016-09-06 이규선 버튼 추가 */
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'CONFIRMDIS', '폐기확정', 'Y', '994')
go
   /** 2016-09-07 김정우 접수 버튼추가 */
   
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'RECCONFIRM', '접수확인', 'Y', '999')
go
   
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'COLSETTING', '항목설정', 'Y', '999')
go
   
    INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'CHECKDIS', '폐기처리', 'Y', '999')
go
   
       INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'CHECKRETURN', '반납', 'Y', '999')
go
   
    /** 20160926 김정우 슬로박지표 추가 */
       INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'REPORTPRINT', '레포트 출력', 'Y', '999')
go
   
       /** 20161011 이규선 일저재조정 추가 */
          INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'SCHEDRESET', '일정재조정', 'Y', '999')
go
   
             INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'SCHDRSTCON', '일정재조정확정', 'Y', '999')
go
   
   
      /** 2016-10-13 김정우 버튼 추가 */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'POCOMPLETE', '발주완료', 'Y', '999')
go
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'RECCOMPLETE', '입고완료', 'Y', '999')
go
   /**2016-10-19 김정우 버튼 추가 */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'TRANSFERBSTOCK', '무상입고완료', 'Y', '999')
go
   
   /** 2016-11-16 김정우 복사 버튼 */
   
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'COPYCREATE', '복사', 'Y', '999')
go
   
   /** 2016-12-16 이규선 출력 버튼 */   
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'MTLPRPRINT', '몬테레이PR출력', 'N', '999')
go
      /** 2017-01-11 이규선 작업일정 버튼 */  
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'PMSCHED', '작업일정', 'Y', '999')
go
   
-----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.01.13일-------------------
-----------------------------------------------------------------------------
   
    
   /**2017-03-03 김정우 추가 */
   
   INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'PTSTOCKPDF', 'STOCK of PARTS', 'Y', '999')
go
   
     /** 2017-03-03 이규선 출력 버튼 */   
 INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'BZPRPRINT', '브라질PR출력', 'N', '999')
go
   
 -----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.03.15일-------------------
-----------------------------------------------------------------------------   
   /** 2017-03-16 김정우 추가 */
   
 INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'LISTBARCODE', 'LIST BARCODE', 'N', '999')
go
   
   
       /** 2017-03-20 이규선 출력 버튼 */   
 INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (NEXT VALUE FOR sqabutton_id, 'BZSHIFTPRINT', '브라질Daily(Shift)출력', 'N', '999')
go
   
   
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

INSERT INTO TABUTTON
	(BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO) 
VALUES
	(NEXT VALUE FOR sqabutton_id, 'SENDMAIL','메일발송','Y','993')
go	
	 /** 2017-08-08 김정우 추가 */
INSERT INTO TABUTTON
   (BUTTON_ID, BUTTON_NO, DESCRIPTION, IS_USE, ORD_NO)
 VALUES
   (sqabutton_id.NEXTVAL, 'MATRIXVIEW', 'Matrix 보기', 'Y', '999');
   
    /** 2017-08-25 김영주 추가 */
INSERT INTO TABUTTON
    (button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES
    (NEXT VALUE FOR sqabutton_id, 'ASSCOMPLETED','평가 완료','','500','Y');
    
       /** 2017-08-30 차한결 추가  */
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(NEXT VALUE FOR sqabutton_id, 'ADDFENV','운전환경추가','','900','Y');
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(NEXT VALUE FOR sqabutton_id, 'ADDEMP','분석자추가','','900','Y'); 
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(NEXT VALUE FOR sqabutton_id, 'ADDEQ','설비설정추가','','900','Y');
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(NEXT VALUE FOR sqabutton_id, 'ADDASMB','설비부위추가','','900','Y');

/** 2017-09-20 이근환 추가  */
insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use)
values(NEXT VALUE FOR sqabutton_id, 'REQUEST','요청','','450','Y'); 
insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use)
values(NEXT VALUE FOR sqabutton_id, 'RECEIVE','접수','','450','Y'); 

/** 2017-09-21 김영주 추가  */
INSERT INTO TABUTTON
    (button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES
    (NEXT VALUE FOR sqabutton_id, 'PTRLCOMPLETED','순회완료','','500','Y');


/** 2017-09-21 김정우 */
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(NEXT VALUE FOR sqabutton_id, 'APPREQUEST','결재요청','','900','Y');

/** 2017-09-21 김정우 */
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(NEXT VALUE FOR sqabutton_id, 'COPYCALIBSTDVALUE','교정표준값복사','','900','Y');
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(NEXT VALUE FOR sqabutton_id, 'REGBATCHCALIBVAL','측정값일괄등록','','900','Y');

/** 2017-09-22 차한결 */
INSERT INTO tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES(NEXT VALUE FOR sqabutton_id, 'EMPPWRESET','전사원비번리셋','','950','Y');

/** 2017-09-28 김영주 추가 */
INSERT INTO TABUTTON
    (button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES
    (NEXT VALUE FOR sqabutton_id, 'COMPLETED','완료','','500','Y');
    
/** 2017-10-11 김정우 추가 */
INSERT INTO TABUTTON (button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES (NEXT VALUE FOR sqabutton_id, 'REVISION','개정','','500','Y');
INSERT INTO TABUTTON (button_id, button_no, description, btn_img, ord_no, is_use) 
VALUES (NEXT VALUE FOR sqabutton_id, 'REVISIONHISTORY','개정이력','','500','Y');

/** 2017-10-17 이근환 추가 */
insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
values(NEXT VALUE FOR sqabutton_id, 'EQLCC','설비별 보기','','100','Y'); 

/** 2017-10-19 이근환 추가 */
insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
values(NEXT VALUE FOR sqabutton_id, 'RESETPW','비밀번호리셋','','500','Y'); 

/** 2017-10-20 차한결 추가 */
insert into tabutton(button_id, button_no, description, btn_img, ord_no, is_use) 
values(NEXT VALUE FOR sqabutton_id, 'REVCOMPLETED','제개정완료','','950','Y'); 