---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-03-23 KAC 차한결 최초 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-03-27 KAC 장효성 추가*/
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) 
 VALUES(SQalang_id.NEXTVAL,'ko','LABEL','team','팀','N','Y');
   /** 2018-03-28 KAC 장효성 추가*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','EDUTRA1','교육훈련과정','N','Y');

INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','EDUTRA2','교육훈련시기및기간','N','Y');

INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','EDUTRA3','교육훈련대상','N','Y');

INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','EDUTRA4','교관이력및경력','N','Y');


---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-02 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-04-09 김영완 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','OBJECT_TYPE.EDUTRPLAN','직무교육훈련','N','Y','N'); 

INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','certEqParent','상위시설명칭','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','certEqNum','시설코드','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','certEqDesc','시설명칭','N','Y','N'); 

/** 2018-04-10 김영완 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','chargeProf','담당교수여부','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','MAIN_NOTICE.E04','직무교육훈련실기신청','N','Y','N'); 

/** 2018-04-10 차한결 KAC*/
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','MENU','EDUSTDMNG','교육기준정보관리','N','Y');      
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','MENU','EDUSTDMNG','Education Standard Management','N','Y');
 
 ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-10 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-04-16 김영완 KAC*/ 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','MENU','REPORTMNGLIST','리포트출력관리','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','MENU','REPORTLIST','리포트출력','N','Y','N'); 
/** 2018-04-17 김영완 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','reportName','리포트명','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','reportId','리포트ID','N','Y','N'); 

/** 2018-04-17 차한결 KAC */
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','MENU','PMIPART','Part Change 점검','N','Y');      
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','MENU','PMIPART','Part Change','N','Y'); 

/** 2018-04-18 김영완 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','occAffil','직렬','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','occGroup','직군','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','eduField','교육분야','N','Y','N'); 
/** 2018-04-19 김영완 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','EDU_FIELD.A01','통신전자','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','EDU_FIELD.A02','전기','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','EDU_FIELD.A03','관제','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','EDU_FIELD.A04','행정','N','Y','N'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-19 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-04-24 김영완 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','MENU','EDUMNGPAST','과거이력','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','pastHist','과거이력','N','Y','N'); 

INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','MENU','EDUMNGTOOL','교육교재','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','eduToolDesc','교육교재','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','targetAirport','대상공항','N','Y','N'); 

/** 2018-04-24 차한결 KAC*/
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','MESSAGE','MSG056','상한,하한 계산값이 있는 경우 표준치는 필수 입력입니다.','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','MESSAGE','MSG057','하한 계산값이 있는 경우 하한계산 수식타입은 필수 입력입니다.','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','MESSAGE','MSG058','상한 계산값이 있는 경우 상한계산 수식타입은 필수 입력입니다.','N','Y'); 

/** 2018-04-25 김영완 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','firstExamScore','필기시험배점기준','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','firstExamResult','필기시험평가결과','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','firstExamBy','필기시험평가자','N','Y','N'); 

/** 2018-04-26 김영완 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','invtOrderYearmon','사업기간(발주년월)','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','invtOrderEndYearmon','사업기간(종료)','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','standardInvtDesc','표준사업절차명','N','Y','N'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-05-03 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','MENU','DOCMULTI','멀티미디어','N','Y','N');

INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','tchEduCert','교관자격증','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','eduComp','교육이수','N','Y','N'); 

/** 2018-05-08 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','TCH_TYPE.A01','초기/정기 교관','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','TCH_TYPE.A02','직무 교관','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','tchTypeDesc','교관종류','N','Y','N'); 

/** 2018-05-09 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','eduCertSerialId','개인별자격증식별번호','N','Y','N');

/** 2018-05-11 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','EDUTCHLIST','교관이력및경력','N','Y','N');

/** 2018-05-14 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','CERTLISTPRINT','자격증출력(별지포함)','N','Y','N');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-17 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/** 2018-05-18 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','courseComment','코멘트','N','Y','N');

/** 2018-05-23 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','MENU','EDUMNGEQTYPE','교육시설구분','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','eduEqType','교육시설구분','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','eduEqTypeNo','교육시설구분번호','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','eduEqTypeDesc','교육시설구분명','N','Y','N');

INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','referCert','(참고)자격증','N','Y','N');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-23 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------   
/** 2018-05-24 김영완 KAC */
UPDATE
      TALANG
SET
      key_name = '항행인증담당교수'
WHERE 1=1
AND   key_no = 'chargeProf'
AND   lang = 'ko'
AND   key_type = 'LABEL'
;

INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','SPECIAL_STATUS.E','확정','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','SPECIAL_STATUS.F','반려','N','Y','N'); 

/** 2018-05-25 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','MENU','EDUMNGSTOPCERT','정지대상자격증목록','N','Y','N');

/** 2018-05-25 차한결 KAC */
UPDATE TALANG set key_name = '비행/무선국 검사 항목속성'
WHERE key_no LIKE '%finsTypeDesc%'
AND lang='ko';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-29 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------  
/** 2018-05-29 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','eduTargetBL','교육훈련대상(초기/정기)','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','eduTargetDesc','교육훈련대상명','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','eduTarget','교육대상','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','eduNumPeople','인원','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','eduNumTime','회수(기간)','N','Y','N');

/** 2018-05-30 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','eduTargetM','교육훈련대상(직무)','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','gisaDesc','지사명','N','Y','N');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-31 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-05-31 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','tchPrintDesc','교관출력시설구분','N','Y','N');

/** 2018-06-01 차한결 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','REVISION_GEN_TYPE.FINFOPM','기술성능기록부PM','N','Y');

/** 2018-06-05 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','MENU','EQITMSTR','정보통신시설현황','N','Y','N');

/** 2018-06-06 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','MENU','EQITMSTR','정보통신시설현황','N','Y','N');

/** 2018-06-06 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','EQITLIST','정보통신현황','N','Y','N');

UPDATE
      TALANG
SET
      key_name = '장착품'
WHERE 1=1
AND key_no = 'EQCTG_TYPE.PT'
AND lang = 'ko'
AND key_type = 'CODESET'
;
UPDATE
      TALANG
SET
      key_name = '장착품현황'
WHERE 1=1
AND key_no = 'EQSERIALLIST'
AND lang = 'ko'
AND key_type = 'BUTTON'
;
UPDATE
      TALANG
SET
      key_name = '장애물'
WHERE 1=1
AND key_no = 'EQCTG_TYPE.BD'
AND lang = 'ko'
AND key_type = 'CODESET'
;
UPDATE
      TALANG
SET
      key_name = '장애물현황'
WHERE 1=1
AND key_no = 'EQBUILDLIST'
AND lang = 'ko'
AND key_type = 'BUTTON'
;
UPDATE
      TALANG
SET
      key_name = '부대시설현황'
WHERE 1=1
AND key_no = 'EQUTILLIST'
AND lang = 'ko'
AND key_type = 'BUTTON'
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-07 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-07 김영완 KAC */
UPDATE
      TALANG
SET
      key_name = '(구)' || key_name
WHERE 1=1
AND   key_name LIKE '%파티션%'
AND   key_type = 'MENU'
;
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','MENU','MGRMNGPT','파티션관리','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','COPYMNGPT','파티션이동','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','dataCnt','데이터건수','N','Y','N');

/** 2018-06-08 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','TABLE_TYPE.A01','일상점검 계획/결과','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','practiceDesc','업무명','N','Y','N'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-11 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-12 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','yyyy','연도','N','Y','N'); 

/** 2018-06-13 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','MENU','WORKPMIPASTDINSLIST','일상점검결과기록/확인(과거이력)','N','Y','N'); 

/** 2018-06-14 김영완 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','MENU','WORKCALPMPASTDINSMONTH','일상점검일정확인(월간)(과거이력)','N','Y','N'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-20 차한결KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','pmGroupNo','점검그룹번호','N','Y');      
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','pmGroupNo','Pm Group No','N','Y');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-20 김영완 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CERT_STOP_TARGET.DATE','만료예정대상','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CERT_STOP_TARGET.TIME','근무시간미수','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','stopTypeDesc','정지대상','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','stopTypeTarget','정지대상','N','Y','N'); 

/** 2018-06-21 김영완 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CAL_MONTH_BEFORE.6','6','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CAL_MONTH_BEFORE.7','7','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CAL_MONTH_BEFORE.8','8','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CAL_MONTH_BEFORE.9','9','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CAL_MONTH_BEFORE.10','10','N','Y','N'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CAL_MONTH_BEFORE.11','11','N','Y','N'); 


INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','calMonthBefore','정지대상개월','N','Y','N'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-07-02 차한결 KAC*/
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','TAB','workPmStdSpecList','표준제원','N','Y');      
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','TAB','workPmStdSpecList','Standard Spec','N','Y'); 
 
 ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-04 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-07-11 차한결 KAC*/
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','finalFinsDate','최종비행검사수검일','N','Y'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-11 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-07-12 차한결 KAC*/
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','totMaintPrice','유지보수비용','N','Y');
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','MENU','MULTIMEDIA','멀티미디어','N','Y');
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','workNumber0','기타','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','workNumber1','1회차','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','workNumber2','2회차','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','workNumber3','3회차','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','MESSAGE','MSG0214','마지막 점검입니다.','N','Y','Y');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-13 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-07-30 차한결 KAC*/
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','MESSAGE','MSG0215','VPN 접속 중이 아닙니다.','N','Y','Y');
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','coordinate','좌표','N','Y');      
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','coordinate','Coordinate','N','Y'); 

 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','height','높이','N','Y');      
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','height','Height','N','Y'); 

UPDATE TALANG set key_name = '고도(표고)'
WHERE lang = 'ko'
AND key_no = 'altitude'
AND key_type = 'LABEL'
;
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-08-10 차한결 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','ptChargList','부품 세부내역','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','MENU','PTCHARGLIST','부품 세부내역','N','Y');

 /** 2018-08-16 차한결 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','MESSAGE','MSG0216','완료된 점검은 수정할 수 없습니다.','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','TAB','funcinsHist','성능확인점검 이력','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','isPass','합격여부','N','Y');

 /** 2018-08-23 차한결 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','MAIN_NOTICE.C03','성능점검기한도래','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','apprCDate','결재완료일','N','Y');

UPDATE TALANG set key_name = '성능점검계획/결과결재'
WHERE key_no LIKE '%RINSDAYRPT%'
AND lang='ko';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-23 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-08-27 차한결 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','appReadyList','결재대기 목록','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','arriveDate','도착일자','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','draftBy','기안자','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','docStatus','문서상태','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','MENU','APPRSLTPRCLIST','결재완료내역','N','Y');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-27 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-08-28 차한결 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','TAB','pmInsHist','점검이력','N','Y');

UPDATE TALANG set key_name = '일상점검일지'
WHERE key_no LIKE '%PMIDINS%'
AND lang='ko';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-28 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-09-06 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-09-09 차한결 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','MENU','SPECREATE','점검항목 목록','N','Y');

 /** 2018-09-11 차한결 KAC*/
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','WITHDRAW','회수','N','Y');      
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','BUTTON','WITHDRAW','WITHDRAW','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','REAPPROVAL','재결재','N','Y');      
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','BUTTON','REAPPROVAL','RE-APPROVAL','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','MESSAGE','MSG0217','OTP 번호 입력바랍니다.','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES( SQALANG_ID.NEXTVAL,'ko','MESSAGE','MSG220','비밀번호는 숫자,영문,특수문자를 포함한 8~12자만 사용 가능합니다.','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES( SQALANG_ID.NEXTVAL,'en','MESSAGE','MSG220','비밀번호는 숫자,영문,특수문자를 포함한 8~12자만 사용 가능합니다.','N','Y');
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES( SQALANG_ID.NEXTVAL,'ko','MESSAGE','MSG221','비밀번호를 공백으로 지정하실 수 없습니다.','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES( SQALANG_ID.NEXTVAL,'en','MESSAGE','MSG221','비밀번호를 공백으로 지정하실 수 없습니다.','N','Y');
 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-09-13 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-09-16 차한결 KAC*/
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','bdRsltVal','조치결과점검값','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','firstStdValue','최초표준치','N','Y');
 
 ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-09-19 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/** 2018-09-28 이지수 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','MAIN_NOTICE.C04','운용중지작업','N','Y','N');


/** 2018-09-28 이지수 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','MAIN_NOTICE.C04','운용중지작업','N','Y','N');
 
/** 2018-09-28 김은아 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','TAB','ptPutDate','예비품 입고일자','N','Y');      
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','TAB','ptPutDate','예비품 입고일자','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','ptissGrade','자재등급','N','Y');      
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','ptissGrade','자재등급','N','Y'); 

/** 2018-10-01 김은아 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','TAB','funcInsTitle','성능확인점검명칭','N','Y');      
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','TAB','funcInsTitle','성능확인점검명칭','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','funcInsName','성능확인점검명칭','N','Y');      
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','funcInsName','성능확인점검명칭','N','Y'); 

/** 2018-10-01 이지수 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','MAIN_NOTICE.A06','예비품교체작업','N','Y','N');

/** 2018-10-01 김남현 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','TAB','maDocDataSendMailLocList','메일발송현장','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','TAB','maDocDataSendMailLocList','메일발송현장','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','sendMailLoc','메일발송현장','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','LABEL','sendMailLoc','메일발송현장','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','MENU','SENDMAILLOC','메일발송현장','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','MENU','SENDMAILLOC','메일발송현장','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','TAB','maDocDataMailDetail','메일발송현장','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','TAB','maDocDataMailDetail','메일발송현장','N','Y');

/** 2018-10-02 차한결 KAC */
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','CANCONFIRM','확정취소','N','Y');      
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','BUTTON','CANCONFIRM','Cancel Confirm','N','Y'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-02 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-10-02 이지수 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','WO_STATUS.PR','작업계획 결재요청','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','WO_STATUS.PP','작업계획 결재진행','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','WO_STATUS.PC','작업계획 결재완료','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','WO_STATUS.PD','작업계획 결재반려','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','WO_STATUS.RR','작업진행 결재요청','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','WO_STATUS.RP','작업진행 결재진행','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','WO_STATUS.RC','작업진행 결재완료','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','WO_STATUS.RD','작업진행 결재반려','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','APPR_TYPE.WOPRPL','수리/교체작업(계획)','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','APPR_TYPE.WORRPL','수리/교체작업(진행)','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','APPR_TYPE.WOPESP','운용중지작업(계획)','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','APPR_TYPE.WORESP','운용중지작업(진행)','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','APPR_TYPE.WOPBSP','운영중작업(계획)','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','APPR_TYPE.WORBSP','운영중작업(진행)','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','APPR_TYPE.WOPETC','기타작업(계획)','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','APPR_TYPE.WORETC','기타작업(진행)','N','Y','N');

/** 2018-10-03 김은아 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','TAB','caliRecord','검교정 이력등록','N','Y');      
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','TAB','caliRecord','검교정 이력등록','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','caliNo','교정번호','N','Y');      
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','caliNo','교정번호','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','caliEnterprise','교정업체명','N','Y');      
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','caliEnterprise','교정업체명','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','eqToolHistId','계측기이력정보','N','Y');     
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','eqToolHistId','계측기이력정보','N','Y'); 

/** 2018-10-04 김은아 KAC */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','WORK_NUMBER.N1','1회차','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','CODESET','WORK_NUMBER.N1','1회차','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','WORK_NUMBER.N2','2회차','N','Y');   
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','CODESET','WORK_NUMBER.N2','2회차','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','WORK_NUMBER.N3','3회차','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','CODESET','WORK_NUMBER.N3','3회차','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','WORK_NUMBER.N4','기타','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','CODESET','WORK_NUMBER.N4','기타','N','Y');

/** 2018-10-05 이지수 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','MENU','EXCELUPLOAD','Excel 데이터 업로드','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','excelType','Excel 유형','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','isSuccess','성공여부','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','uploadDate','업로드일자','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','excelData','ExcelData','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','BUTTON','DATAUPLOAD','데이터 반영','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','BUTTON','SELECTFILE','파일선택','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','BUTTON','TEMPLATE','템플릿 가져오기','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','selectFile','파일선택','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','upload','업로드','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','MESSAGE','MSG0235','데이터를 반영하시겠습니까?','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','MENU','UPLOADDATA','업로드데이타설정','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','excelTypeNo','Excel 유형 No','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','BUTTON','DROP','취소','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','order','순서','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','excelColName','Excel 컬럼명','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','colType','컬럼타입','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','columnSize','컬럼길이','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','isEditCol','수정가능컬럼여부 No','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','EXCELLIST_STATUS','유형작성상태','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','EXCELLIST_STATUS.W','작성중','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','EXCELLIST_STATUS.C','확정','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','DATA_TYPE.NUMBER','number','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','DATA_TYPE.STRING','varchar2','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','MESSAGE','MSG0200','테이블 생성을 취소하시겠습니까?','N','Y','N');

/** 2018-10-05 김남현 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','MESSAGE','MSG0240','확정취소 하시겠습니까?','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','MESSAGE','MSG0240','확정취소 하시겠습니까?','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','MESSAGE','MSG0241','확정취소 처리하였습니다.','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','MESSAGE','MSG0241','확정취소 처리하였습니다.','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','MESSAGE','MSG0242','시설과 동일한 현장의 근무자만 확정 또는 취소가 가능합니다.','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','MESSAGE','MSG0242','시설과 동일한 현장의 근무자만 확정 또는 취소가 가능합니다.','N','Y'); 

/** 2018-10-06 차한결 KAC*/
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','GRADUATE_STATE_CODE.01','진행중','N','Y');      
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','CODESET','GRADUATE_STATE_CODE.01','Progress','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','GRADUATE_STATE_CODE.02','수료','N','Y');      
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','CODESET','GRADUATE_STATE_CODE.02','Complete','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','GRADUATE_STATE_CODE.03','미수료','N','Y');      
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','CODESET','GRADUATE_STATE_CODE.03','Not Complete','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','COMPMONREPORT','예방점검실적표(월간)','N','Y');
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','COMPREPORT','예방점검실적표(년간)','N','Y'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-06 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 
/** 2018-10-10 이지수 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','BUTTON','SAPEXL','SAP양식','N','Y','N');

/** 2018-10-11 김은아 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','changePeriod','평균교체기간(일자)','N','Y');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-12 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-10-14 김남현 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','MESSAGE','MSG0243','작업분류를 입력하시기 바랍니다.','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','MESSAGE','MSG0243','작업분류를 입력하시기 바랍니다.','N','Y');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/** 2018-10-16 김남현 KAC*/
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','BUTTON','INSERTWORKPERS','현장배치가능자','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','BUTTON','INSERTWORKPERS','현장배치가능자','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','BUTTON','LOCMANAGEREG','시설물대장을지','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','BUTTON','LOCMANAGEREG','시설물대장을지','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','ASMNGREPORT','운용현황분석표','N','Y');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-17 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/** 2018-10-19 김정우 */
update talang set key_name = '운용개시' where key_type='LABEL' and key_no='FLYINS_TYPE.O';

  /** 2018-10-19 김정우 */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','CODESET','OBJECT_TYPE.WQNA','주간비행검사일정','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','OBJECT_TYPE.WQNA','Weekly Fly Inspection Plan','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','CODESET','OBJECT_TYPE.MQNA','월간비행검사일정','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','OBJECT_TYPE.MQNA','Monthly Fly Inspection Plan','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','CODESET','OBJECT_TYPE.YQNA','연간비행검사일정','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','OBJECT_TYPE.YQNA','Yealy Fly Inspection Plan','N','Y');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

  /** 2018-10-21 김정우 */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) 
VALUES(SQalang_id.NEXTVAL,'ko','LABEL','obstaclesDesc','장애장치명','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) 
VALUES(SQalang_id.NEXTVAL,'en','LABEL','obstaclesDesc','장애장치명','N','Y');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-10-24 차한결 */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','MAIN_NOTICE.E05','자격정지 대상건','N','Y','N');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(sqalang_id.NEXTVAL,'ko','CODESET','MAIN_NOTICE.E06','자격취소 대상건','N','Y','N');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-24 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-10-25 차한결 */
UPDATE TALANG set key_name = '사내'
WHERE 1=1
AND key_no = 'PMC_TYPE.GNL'
AND lang='ko';

UPDATE TALANG set key_name = '사외'
WHERE 1=1
AND key_no = 'PMC_TYPE.RADIO'
AND lang='ko';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-25 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-10-29 차한결 */
UPDATE TALANG set key_name = '자격인증서 정지예정'
WHERE key_no LIKE '%MAIN_NOTICE.E05%'
AND lang='ko';

UPDATE TALANG set key_name = '자격인증서 취소내역'
WHERE key_no LIKE '%MAIN_NOTICE.E06%'
AND lang='ko';

INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','notamCnt','장애발생','N','Y');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-29 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-11-19 차한결 */
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','empEmpNo','담당자 사번','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','empDeptDesc','담당자 부서','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','empEqlocDesc','담당자 현장명','N','Y'); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-11-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-11-23 최지상*/ 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,is_comm_js_use,use_web,use_android) VALUES(SQALANG_ID.NEXTVAL,'ko','MENU','PMIDAYCOMB','일상점검통합','N','Y','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,is_comm_js_use,use_web,use_android) VALUES(SQALANG_ID.NEXTVAL,'en','MENU','PMIDAYCOMB','Daily Inspection Combine','N','Y','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,is_comm_js_use,use_web,use_android) VALUES(SQALANG_ID.NEXTVAL,'ko','LABEL','dailyCombinePoint','일상점검통합 항목','N','Y','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,is_comm_js_use,use_web,use_android) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','dailyCombinePoint','Daily Inspection Combine Point','N','Y','Y');
 
/** 2018-11-30 김정우 */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,is_comm_js_use,use_web,use_android) VALUES(SQALANG_ID.NEXTVAL,'ko','LABEL','beforeResultVal','이전점검값','N','Y','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,is_comm_js_use,use_web,use_android) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','Previous Value','','N','Y','Y');

/** 2018-12-05 차한결 */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','MENU','INSPDATE','점검계획일자','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','eqBdDesc','장애물명','N','Y');
 
UPDATE TALANG set key_name = 'Level 1 : 통신전자 직렬'
WHERE key_no LIKE '%WRKSPC_GRADE.1%'
AND lang='ko';

UPDATE TALANG set key_name = 'Level 2 : 해당시설 초기교육 이수자'
WHERE key_no LIKE '%WRKSPC_GRADE.2%'
AND lang='ko';

UPDATE TALANG set key_name = 'Level 3 : 해당시설 자격인증서 소지자'
WHERE key_no LIKE '%WRKSPC_GRADE.3%'
AND lang='ko';

UPDATE TALANG set key_name = 'Level 4 : 해당시설 성능확인점검 책임자'
WHERE key_no LIKE '%WRKSPC_GRADE.4%'
AND lang='ko';

UPDATE TALANG set key_name = '대상외 : 통신전자 직렬 외'
WHERE key_no LIKE '%WRKSPC_GRADE.5%'
AND lang='ko';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-07 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-12-10 김정우 */

INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(SQALANG_ID.NEXTVAL,'ko','MESSAGE','MSG0244','이상점검이 존재합니다. 그래도 저장하시겠습니까?','N','Y','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web,use_android) VALUES(SQALANG_ID.NEXTVAL,'en','MESSAGE','MSG0244','Abnormal check exists. Do you still want to save it?','N','Y','Y');

/** 2018-12-10 차한결 */
UPDATE TALANG set key_name = '기타점검'
WHERE key_no LIKE '%workNumber0%'
AND lang='ko';

UPDATE TALANG set key_name = '일일점검(1회차)'
WHERE key_no LIKE '%workNumber1%'
AND lang='ko';

UPDATE TALANG set key_name = '일일점검(2회차)'
WHERE key_no LIKE '%workNumber2%'
AND lang='ko';

UPDATE TALANG set key_name = '일일점검(3회차)'
WHERE key_no LIKE '%workNumber3%'
AND lang='ko';

 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','MAIN_NOTICE.C05','일상점검결과기록/확인','N','Y'); 
 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-12-19 차한결 */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','MAIN_NOTICE.C06','점검기한 초과예정 항목','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','MAIN_NOTICE.C07','점검기한 초과 항목','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','excSched','점검기한 초과예정','N','Y'); 
 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','EXCEED_TYPE','점검기한 초과예정','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','EXCEED_TYPE.EXCSCHED','점검기한 초과예정','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','EXCEED_TYPE.EXCEED','점검기한 초과','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','isCreLoginUser','로그인생성여부','N','Y');

 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','BDLST_TYPE.BD010','장애(시설운용불가)','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','BDLST_TYPE.BD020','예비장비 장애','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','BDLST_TYPE.BD030','성능확인취소 또는 주기초과','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','BDLST_TYPE.BD040','정비NOTAM','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','BDLST_TYPE.BD050','관리검사수검','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','BDLST_TYPE.BD060','관리검사관 운용중지 통보','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','BDLST_TYPE.BD070','비행검사수검','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','BDLST_TYPE.BD080','비행검사관 운용중지 통보','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','BDLST_TYPE.BD090','운용중지작업','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','BDLST_TYPE.BD100','공사','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','BDLST_TYPE.BD110','기타','N','Y'); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-27 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-12-31 차한결 */
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CYCLE_TYPE.1','1','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CYCLE_TYPE.3','3','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CYCLE_TYPE.7','7','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CYCLE_TYPE.14','14','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CYCLE_TYPE.21','21','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CYCLE_TYPE.30','30','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CYCLE_TYPE.60','60','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CYCLE_TYPE.90','90','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CYCLE_TYPE.120','120','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CYCLE_TYPE.180','180','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CYCLE_TYPE.360','360','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CYCLE_TYPE.720','2년','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CYCLE_TYPE.1080','3년','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CYCLE_TYPE.1440','4년','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','CYCLE_TYPE.1800','5년','N','Y'); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-01-04 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2019-01-30 차한결 */
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','FUNCINS_GEN_POINT','성능확인점검 일반점검항목','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','FUNCINS_GEN_POINT.99930','성능확인 점검항목 직접 측정','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','FUNCINS_GEN_POINT.99940','모니터 지시치 분석','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','FUNCINS_GEN_POINT.99950','성능기록일지 분석','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','FUNCINS_GEN_POINT.99960','이전 비행검사 결과치와 최근 비행검사 결과치와의 분석','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','FUNCINS_GEN_POINT.99970','미터 지시치, 과도한 잡음, 과열, 의심스러운 냄새 등의 청각적, 시각적 관찰','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','FUNCINS_GEN_POINT.99980','조종사의 장애 또는 불만제기 보고서','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','FUNCINS_GEN_POINT.99990','장비설치 장소 또는 원격지점에서 하드웨어 또는 소프트웨어 진단점검','N','Y');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-02-12 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-02-25 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2019-04-09 차한결 */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','appReqNo','결재요청번호','N','Y'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-04-09 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2019-04-18 김남현 */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','MESSAGE','MSG0245','점검결과 추가 후 결재가 가능합니다.','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','MESSAGE','MSG0245','점검결과 추가 후 결재가 가능합니다.','N','Y');
UPDATE talang SET key_name = '성능점검결과결재' WHERE key_no = 'RINSDAYRPT' AND lang = 'ko';

/** 2019-04-22 김남현 */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,is_comm_js_use,use_web,use_android) VALUES(SQALANG_ID.NEXTVAL,'ko','LABEL','eqFamily','시설분류','N','Y','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,is_comm_js_use,use_web,use_android) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','eqFamily','시설분류','N','Y','Y');

/** 2019-05-21 차한결 */
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','MENU','MROMAN','유지보수교범(자료전송용)','N','Y'); 
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','TAB','MROMAN','유지보수교범','N','Y');
 INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','regNo','등록번호','N','Y'); 

 /** 2019-05-27 차한결 */
 UPDATE TALANG
set key_name = '휴주야조'
WHERE 1=1
AND key_type = 'CODESET'
AND key_no = 'WORK_TEAM.BA'
;

UPDATE TALANG
set key_name = '주야조휴'
WHERE 1=1
AND key_type = 'CODESET'
AND key_no = 'WORK_TEAM.BB'
;

UPDATE TALANG
set key_name = '야조휴주'
WHERE 1=1
AND key_type = 'CODESET'
AND key_no = 'WORK_TEAM.BC'
;

UPDATE TALANG
set key_name = '조휴주야'
WHERE 1=1
AND key_type = 'CODESET'
AND key_no = 'WORK_TEAM.BD'
;

INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','WORK_TIME_TYPE.D','휴일','N','Y'); 

UPDATE TALANG 
set key_name = '조간'
WHERE key_type = 'CODESET'
AND key_no = 'WORK_TIME_TYPE.C'
;
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-05-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
