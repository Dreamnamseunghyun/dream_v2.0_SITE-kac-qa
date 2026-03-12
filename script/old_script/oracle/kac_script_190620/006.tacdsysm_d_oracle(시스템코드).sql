---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-03-23 KAC 차한결 최초 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-04-09 김영완 KAC */ 
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,param1, param2,key_type, key_no)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'OBJECT_TYPE'),'OBJECT_TYPE', 'EDUTRPLAN', '직무교육훈련', '215', 'Y', '직무교육훈련', '', '', 'CODESET', 'OBJECT_TYPE.EDUTRPLAN');

/** 2018-04-10 김영완 KAC */ 
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no, param1) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'MAIN_NOTICE'),'MAIN_NOTICE', 'E04', '직무교육훈련실기신청', '440', 'Y', '직무교육훈련실기신청', 'CODESET', 'MAIN_NOTICE.E04', 'E');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-10 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-04-19 김영완 KAC */ 
INSERT INTO TACDSYSM(CDSYSM_ID,LIST_TYPE,DESCRIPTION,REMARK,IS_USE) 
VALUES(SQACDSYSM_ID.NEXTVAL,'EDU_FIELD','교육분야','교육분야(A01:통신전자,A02:전기,A03:관제,A04:행정)','Y'); 
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'EDU_FIELD'),'EDU_FIELD', 'A01', '통신전자', '10', 'Y', '통신전자', 'CODESET', 'EDU_FIELD.A01');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'EDU_FIELD'),'EDU_FIELD', 'A02', '전기', '20', 'Y', '전기', 'CODESET', 'EDU_FIELD.A02');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'EDU_FIELD'),'EDU_FIELD', 'A03', '관제', '10', 'Y', '관제', 'CODESET', 'EDU_FIELD.A03');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'EDU_FIELD'),'EDU_FIELD', 'A04', '행정', '10', 'Y', '행정', 'CODESET', 'EDU_FIELD.A04');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-19 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-04-24 김영완 KAC */ 
INSERT INTO TACDSYSM(CDSYSM_ID,LIST_TYPE,DESCRIPTION,REMARK,IS_USE) 
VALUES(SQACDSYSM_ID.NEXTVAL,'EDU_TOOL','교육교재구분','교육교재구분(상세 명칭은 길어서 상세 참조)','Y'); 
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'EDU_TOOL'),'EDU_TOOL', 'A01', '항공이동통신시설', '10', 'Y', '항공이동통신시설', 'CODESET', 'EDU_TOOL.A01');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'EDU_TOOL'),'EDU_TOOL', 'A02', '항공고정통신시설', '20', 'Y', '항공고정통신시설', 'CODESET', 'EDU_TOOL.A02');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'EDU_TOOL'),'EDU_TOOL', 'A03', '항공무선데이터통신시설', '30', 'Y', '항공무선데이터통신시설', 'CODESET', 'EDU_TOOL.A03');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'EDU_TOOL'),'EDU_TOOL', 'A04', '레이더시설(ASR/SSR/PAR)', '40', 'Y', '레이더시설(ASR/SSR/PAR)', 'CODESET', 'EDU_TOOL.A04');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-05-08 김영완 KAC*/
INSERT INTO TACDSYSM(CDSYSM_ID,LIST_TYPE,DESCRIPTION,REMARK,IS_USE) 
VALUES(SQACDSYSM_ID.NEXTVAL,'TCH_TYPE','교관종류','교관종류(초기/정기 교관, 직무 교관)','Y'); 
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'TCH_TYPE'),'TCH_TYPE', 'A01', '초기/정기 교관', '10', 'Y', '초기/정기 교관', 'CODESET', 'TCH_TYPE.A01');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'TCH_TYPE'),'TCH_TYPE', 'A02', '직무 교관', '10', 'Y', '직무 교관', 'CODESET', 'TCH_TYPE.A02');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-17 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-23 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------   
/** 2018-05-24 김영완 KAC*/
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'SPECIAL_STATUS'),'SPECIAL_STATUS', 'E', '확정', '050', 'Y', '확정','CODESET','SPECIAL_STATUS.E');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'SPECIAL_STATUS'),'SPECIAL_STATUS', 'F', '반려', '050', 'Y', '반려','CODESET','SPECIAL_STATUS.F');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-29 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------  
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-31 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-01 차한결 KAC*/
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'REVISION_GEN_TYPE'),'REVISION_GEN_TYPE', 'FINFOPM', '기술성능기록부PM', '080', 'Y', '기술성능기록부PM','CODESET','REVISION_GEN_TYPE.FINFOPM');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-07 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-08 김영완 KAC*/
INSERT INTO TACDSYSM(CDSYSM_ID,LIST_TYPE,DESCRIPTION,REMARK,IS_USE) 
VALUES(SQACDSYSM_ID.NEXTVAL,'TABLE_TYPE','테이블종류(업무종류)','테이블종류(업무종류)','Y'); 
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'TABLE_TYPE'),'TABLE_TYPE', 'A01', '일상점검 계획/결과', '10', 'Y', '일상점검 계획/결과', 'CODESET', 'TABLE_TYPE.A01');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-11 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-20 김영완 KAC*/
INSERT INTO TACDSYSM(CDSYSM_ID,LIST_TYPE,DESCRIPTION,REMARK,IS_USE) 
VALUES(SQACDSYSM_ID.NEXTVAL,'CERT_STOP_TARGET','자격정지대상','자격정지대상','Y'); 
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CERT_STOP_TARGET'),'CERT_STOP_TARGET', 'DATE', '만료예정대상', '10', 'Y', '만료예정대상', 'CODESET', 'CERT_STOP_TARGET.DATE');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CERT_STOP_TARGET'),'CERT_STOP_TARGET', 'TIME', '근무시간미수', '20', 'Y', '근무시간미수', 'CODESET', 'CERT_STOP_TARGET.TIME');

/** 2018-06-21 김영완 KAC*/
INSERT INTO TACDSYSM(CDSYSM_ID,LIST_TYPE,DESCRIPTION,REMARK,IS_USE) 
VALUES(SQACDSYSM_ID.NEXTVAL,'CAL_MONTH_BEFORE','정지대상개월','정지대상개월','Y'); 
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CAL_MONTH_BEFORE'),'CAL_MONTH_BEFORE', '6', '6', '10', 'Y', '6', 'CODESET', 'CAL_MONTH_BEFORE.6');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CAL_MONTH_BEFORE'),'CAL_MONTH_BEFORE', '7', '7', '20', 'Y', '7', 'CODESET', 'CAL_MONTH_BEFORE.7');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CAL_MONTH_BEFORE'),'CAL_MONTH_BEFORE', '8', '8', '30', 'Y', '8', 'CODESET', 'CAL_MONTH_BEFORE.8');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CAL_MONTH_BEFORE'),'CAL_MONTH_BEFORE', '9', '9', '40', 'Y', '9', 'CODESET', 'CAL_MONTH_BEFORE.9');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CAL_MONTH_BEFORE'),'CAL_MONTH_BEFORE', '10', '10', '50', 'Y', '10', 'CODESET', 'CAL_MONTH_BEFORE.10');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CAL_MONTH_BEFORE'),'CAL_MONTH_BEFORE', '11', '11', '60', 'Y', '11', 'CODESET', 'CAL_MONTH_BEFORE.11');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-07-03 차한결 KAC*/
 DELETE 
 FROM TACDSYSD 
 WHERE list_type = 'EQCTG_TYPE'
 AND cdsysd_no IN ('FQ','TP','UP','SB','UC')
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
/** 2018-08-07 차한결 KAC*/
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'REVISION_GEN_TYPE'),'REVISION_GEN_TYPE', 'FLYINSPM', '비행검사결과PM', '090', 'Y', '비행검사결과PM','CODESET','REVISION_GEN_TYPE.FLYINSPM');

/** 2018-08-23 차한결 KAC*/
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'MAIN_NOTICE'),'MAIN_NOTICE', 'C03', '성능점검기한도래', '225', 'Y', '성능점검기한도래','C','CODESET','MAIN_NOTICE.C03');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-23 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-27 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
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

/** 2018-09-28 이지수 KAC*/
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'MAIN_NOTICE'),'MAIN_NOTICE', 'C04', '운용중지작업', '230', 'Y', '운용중지작업','C','CODESET','MAIN_NOTICE.C04');

/** 2018-10-01 이지수 KAC*/
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'MAIN_NOTICE'),'MAIN_NOTICE', 'A06', '예비품교체작업', '060', 'Y', '예비품교체작업','A','CODESET','MAIN_NOTICE.A06');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-02 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/** 2018-10-02 이지수 KAC*/
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'WO_STATUS'),'WO_STATUS', 'PR', '작업계획 결재요청', '100', 'Y', '작업계획 결재요청','','CODESET','WO_STATUS.PR');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'WO_STATUS'),'WO_STATUS', 'PP', '작업계획 결재진행', '110', 'Y', '작업계획 결재진행','','CODESET','WO_STATUS.PP');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'WO_STATUS'),'WO_STATUS', 'PC', '작업계획 결재완료', '120', 'Y', '작업계획 결재완료','','CODESET','WO_STATUS.PC');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'WO_STATUS'),'WO_STATUS', 'PD', '작업계획 결재반려', '130', 'Y', '작업계획 결재반려','','CODESET','WO_STATUS.PD');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'WO_STATUS'),'WO_STATUS', 'RR', '작업진행 결재요청', '140', 'Y', '작업진행 결재요청','','CODESET','WO_STATUS.RR');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'WO_STATUS'),'WO_STATUS', 'RP', '작업진행 결재진행', '150', 'Y', '작업진행 결재진행','','CODESET','WO_STATUS.RP');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'WO_STATUS'),'WO_STATUS', 'RC', '작업진행 결재완료', '160', 'Y', '작업진행 결재완료','','CODESET','WO_STATUS.RP');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'WO_STATUS'),'WO_STATUS', 'RD', '작업진행 결재반려', '170', 'Y', '작업진행 결재반려','','CODESET','WO_STATUS.RD');

SET DEFINE %
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,PARAM2,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'APPR_TYPE'),'APPR_TYPE', 'WOPRPL', '수리/교체작업(계획)', '080', 'Y', '수리/교체작업(계획)','maWoResultPmRplMstrDetail','strutsAction=1001&maWoResultMstrCommonDTO.wkOrId','CODESET','APPR_TYPE.WOPRPL');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,PARAM2,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'APPR_TYPE'),'APPR_TYPE', 'WORRPL', '수리/교체작업(진행)', '090', 'Y', '수리/교체작업(진행)','maWoResultPmRplMstrDetail','strutsAction=1001&maWoResultMstrCommonDTO.wkOrId','CODESET','APPR_TYPE.WORRPL');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,PARAM2,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'APPR_TYPE'),'APPR_TYPE', 'WOPESP', '운용중지작업(계획)', '090', 'Y', '운용중지작업(계획)','maWoResultBmRplMstrDetail','strutsAction=1001&maWoResultMstrCommonDTO.wkOrId','CODESET','APPR_TYPE.WOPESP');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,PARAM2,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'APPR_TYPE'),'APPR_TYPE', 'WORESP', '운용중지작업(진행)', '100', 'Y', '운용중지작업(진행)','maWoResultBmRplMstrDetail','strutsAction=1001&maWoResultMstrCommonDTO.wkOrId','CODESET','APPR_TYPE.WORESP');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,PARAM2,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'APPR_TYPE'),'APPR_TYPE', 'WOPBSP', '운영중작업(계획)', '110', 'Y', '운영중작업(계획)','maWoResultBmRplMstrDetail','strutsAction=1001&maWoResultMstrCommonDTO.wkOrId','CODESET','APPR_TYPE.WOPBSP');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,PARAM2,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'APPR_TYPE'),'APPR_TYPE', 'WORBSP', '운영중작업(진행)', '120', 'Y', '운영중작업(진행)','maWoResultBmRplMstrDetail','strutsAction=1001&maWoResultMstrCommonDTO.wkOrId','CODESET','APPR_TYPE.WORBSP');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,PARAM2,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'APPR_TYPE'),'APPR_TYPE', 'WOPETC', '기타작업(계획)', '130', 'Y', '기타작업(계획)','maWoResultBmRplMstrDetail','strutsAction=1001&maWoResultMstrCommonDTO.wkOrId','CODESET','APPR_TYPE.WOPETC');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,PARAM2,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'APPR_TYPE'),'APPR_TYPE', 'WORETC', '기타작업(진행)', '140', 'Y', '기타작업(진행)','maWoResultBmRplMstrDetail','strutsAction=1001&maWoResultMstrCommonDTO.wkOrId','CODESET','APPR_TYPE.WORETC');

/** 2018-10-04 김은아 KAC */

INSERT INTO TACDSYSM(CDSYSM_ID,LIST_TYPE,DESCRIPTION,REMARK,IS_USE) 
VALUES(SQACDSYSM_ID.NEXTVAL,'WORKNUM_LIST','회차','회차(No1:1회차,No2:2회차,No3:3회차,No4:기타)','Y'); 
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'WORKNUM_LIST'),'WORKNUM_LIST', '1', '1회차', '10', 'Y', '1회차', 'CODESET', 'WORK_NUMBER.N1');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'WORKNUM_LIST'),'WORKNUM_LIST', '2', '2회차', '20', 'Y', '2회차', 'CODESET', 'WORK_NUMBER.N2');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'WORKNUM_LIST'),'WORKNUM_LIST', '3', '3회차', '30', 'Y', '3회차', 'CODESET', 'WORK_NUMBER.N3');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK, key_type, key_no) 
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'WORKNUM_LIST'),'WORKNUM_LIST', '4', '기타', '40', 'Y', '기타', 'CODESET', 'WORK_NUMBER.N4');

/** 2018-10-05 이지수 KAC*/
INSERT INTO TACDSYSM(CDSYSM_ID,LIST_TYPE,DESCRIPTION,REMARK,IS_USE, key_type, key_no) 
VALUES(SQACDSYSM_ID.NEXTVAL,'EXCELLIST_STATUS','유형작성상태','유형작성상태','Y','CODESET','EXCELLIST_STATUS');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'EXCELLIST_STATUS'),'EXCELLIST_STATUS', 'W', '작성중', '010', 'Y', 'Writing','','CODESET','EXCELLIST_STATUS.W');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'EXCELLIST_STATUS'),'EXCELLIST_STATUS', 'C', '확정', '020', 'Y', 'Completion','','CODESET','EXCELLIST_STATUS.C');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'DATA_TYPE'),'DATA_TYPE', 'NUMBER', 'number', '050', 'Y', 'number','','CODESET','DATA_TYPE.NUMBER');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'DATA_TYPE'),'DATA_TYPE', 'STRING', 'varchar2', '060', 'Y', 'varchar2','','CODESET','DATA_TYPE.STRING');

/** 2018-10-06 차한결 KAC*/
INSERT INTO TACDSYSM(CDSYSM_ID,LIST_TYPE,DESCRIPTION,REMARK,IS_USE, key_type, key_no) 
VALUES(SQACDSYSM_ID.NEXTVAL,'GRADUATE_STATE_CODE','교육수료상태','교육수료상태','Y','CODESET','GRADUATE_STATE_CODE');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'GRADUATE_STATE_CODE'),'GRADUATE_STATE_CODE', '01', '진행중', '10', 'Y', '','','CODESET','GRADUATE_STATE_CODE.01');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'GRADUATE_STATE_CODE'),'GRADUATE_STATE_CODE', '02', '수료', '20', 'Y', '','','CODESET','GRADUATE_STATE_CODE.02');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'GRADUATE_STATE_CODE'),'GRADUATE_STATE_CODE', '03', '미수료', '30', 'Y', '','','CODESET','GRADUATE_STATE_CODE.03');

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

INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,param1, param2,key_type, key_no)
  VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'OBJECT_TYPE'),'OBJECT_TYPE', 'WQNA', '주간비행검사일정', '150', 'Y', '', '', '', 'CODESET', 'OBJECT_TYPE.WQNA'); 
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,param1, param2,key_type, key_no)
  VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'OBJECT_TYPE'),'OBJECT_TYPE', 'MQNA', '월간비행검사일정', '150', 'Y', '', '', '', 'CODESET', 'OBJECT_TYPE.MQNA'); 
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,param1, param2,key_type, key_no)
  VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'OBJECT_TYPE'),'OBJECT_TYPE', 'YQNA', '연간비행검사일정', '150', 'Y', '', '', '', 'CODESET', 'OBJECT_TYPE.YQNA'); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-10-24 차한결 */
UPDATE TACDSYSD set description  = 'Black Down'
WHERE list_type = 'WO_TYPE'
AND cdsysd_no = 'BM';

INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'MAIN_NOTICE'),'MAIN_NOTICE', 'E05', '자격정지 대상건', '050', 'Y', '자격정지 대상건','E','CODESET','MAIN_NOTICE.E05');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'MAIN_NOTICE'),'MAIN_NOTICE', 'E06', '자격취소 대상건', '060', 'Y', '자격취소 대상건','E','CODESET','MAIN_NOTICE.E06');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-24 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-10-25 차한결 */
UPDATE TACDSYSD set is_use='N'
WHERE list_type = 'PMC_TYPE'
AND cdsysd_no IN ('ETC','PRS');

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
UPDATE TACDSYSD set description = 'Level 1 : 통신전자 직렬'
WHERE list_type = 'WRKSPC_GRADE'
AND cdsysd_no = '1';

UPDATE TACDSYSD set description = 'Level 2 : 해당시설 초기교육 이수자'
WHERE list_type = 'WRKSPC_GRADE'
AND cdsysd_no = '2';

UPDATE TACDSYSD set description = 'Level 3 : 해당시설 자격인증서 소지자'
WHERE list_type = 'WRKSPC_GRADE'
AND cdsysd_no = '3';

UPDATE TACDSYSD set description = 'Level 4 : 해당시설 성능확인점검 책임자'
WHERE list_type = 'WRKSPC_GRADE'
AND cdsysd_no = '4';

UPDATE TACDSYSD set description = '대상외 : 통신전자 직렬 외'
WHERE list_type = 'WRKSPC_GRADE'
AND cdsysd_no = '5';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-07 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-12-11 차한결 */
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'MAIN_NOTICE'),'MAIN_NOTICE', 'C05', '일상점검결과기록/확인', '240', 'Y', '일상점검결과기록/확인','C','CODESET','MAIN_NOTICE.C05');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-12-17 차한결 */
UPDATE TACDSYSD set is_use = 'N'
WHERE list_type = 'WRKDAYRPT_TYPE'
AND cdsysd_no IN ('MP','YP');

INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'MAIN_NOTICE'),'MAIN_NOTICE', 'C06', '점검기한 초과예정 항목', '250', 'Y', '점검기한 초과예정 항목','C','CODESET','MAIN_NOTICE.C06');

INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'MAIN_NOTICE'),'MAIN_NOTICE', 'C07', '점검기한 초과 항목', '260', 'Y', '점검기한 초과 항목','C','CODESET','MAIN_NOTICE.C07');

INSERT INTO TACDSYSM(CDSYSM_ID,LIST_TYPE,DESCRIPTION,REMARK,IS_USE, key_type, key_no) 
VALUES(SQACDSYSM_ID.NEXTVAL,'EXCEED_TYPE','점검기한 초과예정','점검기한 초과예정','Y','CODESET','EXCEED_TYPE');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'EXCEED_TYPE'),'EXCEED_TYPE', 'EXCSCHED', '점검기한 초과예정', '10', 'Y', '','','CODESET','EXCEED_TYPE.EXCSCHED');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'EXCEED_TYPE'),'EXCEED_TYPE', 'EXCEED', '점검기한 초과', '20', 'Y', '','','CODESET','EXCEED_TYPE.EXCEED');

DELETE FROM TACDSYSD WHERE list_type = 'BDLST_TYPE';

INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'BDLST_TYPE'),'BDLST_TYPE', 'BD010', '장애(시설운용불가)', '010', 'Y', '','','CODESET','BDLST_TYPE.BD010');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'BDLST_TYPE'),'BDLST_TYPE', 'BD020', '장애(시설운용불가)', '020', 'Y', '','','CODESET','BDLST_TYPE.BD020');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'BDLST_TYPE'),'BDLST_TYPE', 'BD030', '장애(시설운용불가)', '030', 'Y', '','','CODESET','BDLST_TYPE.BD030');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'BDLST_TYPE'),'BDLST_TYPE', 'BD040', '장애(시설운용불가)', '040', 'Y', '','','CODESET','BDLST_TYPE.BD040');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'BDLST_TYPE'),'BDLST_TYPE', 'BD050', '장애(시설운용불가)', '050', 'Y', '','','CODESET','BDLST_TYPE.BD050');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'BDLST_TYPE'),'BDLST_TYPE', 'BD060', '장애(시설운용불가)', '060', 'Y', '','','CODESET','BDLST_TYPE.BD060');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'BDLST_TYPE'),'BDLST_TYPE', 'BD070', '장애(시설운용불가)', '070', 'Y', '','','CODESET','BDLST_TYPE.BD070');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'BDLST_TYPE'),'BDLST_TYPE', 'BD080', '장애(시설운용불가)', '080', 'Y', '','','CODESET','BDLST_TYPE.BD080');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'BDLST_TYPE'),'BDLST_TYPE', 'BD090', '장애(시설운용불가)', '090', 'Y', '','','CODESET','BDLST_TYPE.BD090');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'BDLST_TYPE'),'BDLST_TYPE', 'BD100', '장애(시설운용불가)', '100', 'Y', '','','CODESET','BDLST_TYPE.BD100');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'BDLST_TYPE'),'BDLST_TYPE', 'BD110', '장애(시설운용불가)', '110', 'Y', '','','CODESET','BDLST_TYPE.BD110');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-27 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-12-31 차한결 */
INSERT INTO TACDSYSM(CDSYSM_ID,LIST_TYPE,DESCRIPTION,REMARK,IS_USE, key_type, key_no) 
VALUES(SQACDSYSM_ID.NEXTVAL,'CYCLE_TYPE','주기','주기','Y','CODESET','CYCLE_TYPE');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CYCLE_TYPE'),'CYCLE_TYPE', '1', '1', '010', 'Y', '','','CODESET','CYCLE_TYPE.1');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CYCLE_TYPE'),'CYCLE_TYPE', '3', '3', '020', 'Y', '','','CODESET','CYCLE_TYPE.3');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CYCLE_TYPE'),'CYCLE_TYPE', '7', '7', '030', 'Y', '','','CODESET','CYCLE_TYPE.7');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CYCLE_TYPE'),'CYCLE_TYPE', '14', '14', '040', 'Y', '','','CODESET','CYCLE_TYPE.14');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CYCLE_TYPE'),'CYCLE_TYPE', '21', '21', '050', 'Y', '','','CODESET','CYCLE_TYPE.21');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CYCLE_TYPE'),'CYCLE_TYPE', '30', '30', '060', 'Y', '','','CODESET','CYCLE_TYPE.30');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CYCLE_TYPE'),'CYCLE_TYPE', '60', '60', '070', 'Y', '','','CODESET','CYCLE_TYPE.60');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CYCLE_TYPE'),'CYCLE_TYPE', '90', '90', '080', 'Y', '','','CODESET','CYCLE_TYPE.90');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CYCLE_TYPE'),'CYCLE_TYPE', '120', '120', '090', 'Y', '','','CODESET','CYCLE_TYPE.120');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CYCLE_TYPE'),'CYCLE_TYPE', '180', '180', '100', 'Y', '','','CODESET','CYCLE_TYPE.180');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CYCLE_TYPE'),'CYCLE_TYPE', '360', '360', '110', 'Y', '','','CODESET','CYCLE_TYPE.360');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CYCLE_TYPE'),'CYCLE_TYPE', '720', '720', '120', 'Y', '','','CODESET','CYCLE_TYPE.720');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CYCLE_TYPE'),'CYCLE_TYPE', '1080', '1080', '130', 'Y', '','','CODESET','CYCLE_TYPE.1080');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CYCLE_TYPE'),'CYCLE_TYPE', '1440', '1440', '140', 'Y', '','','CODESET','CYCLE_TYPE.1440');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'CYCLE_TYPE'),'CYCLE_TYPE', '1800', '1800', '150', 'Y', '','','CODESET','CYCLE_TYPE.1800');

UPDATE TACDSYSD set is_use = 'N'
WHERE list_type = 'PERIOD_TYPE'
AND cdsysd_no NOT IN ('D');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-01-04 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2019-01-30 차한결 */
INSERT INTO TACDSYSM(CDSYSM_ID,LIST_TYPE,DESCRIPTION,REMARK,IS_USE, key_type, key_no) 
VALUES(SQACDSYSM_ID.NEXTVAL,'FUNCINS_GEN_POINT','성능확인점검 일반점검항목','성능확인점검 일반점검항목','Y','CODESET','FUNCINS_GEN_POINT');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'FUNCINS_GEN_POINT'),'FUNCINS_GEN_POINT', '99930', '성능확인 점검항목 직접 측정', '010', 'Y', '','','CODESET','FUNCINS_GEN_POINT.99930');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'FUNCINS_GEN_POINT'),'FUNCINS_GEN_POINT', '99940', '모니터 지시치 분석', '020', 'Y', '','','CODESET','FUNCINS_GEN_POINT.99940');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'FUNCINS_GEN_POINT'),'FUNCINS_GEN_POINT', '99950', '성능기록일지 분석', '030', 'Y', '','','CODESET','FUNCINS_GEN_POINT.99950');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'FUNCINS_GEN_POINT'),'FUNCINS_GEN_POINT', '99960', '이전 비행검사 결과치와 최근 비행검사 결과치와의 분석', '040', 'Y', '','','CODESET','FUNCINS_GEN_POINT.99960');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'FUNCINS_GEN_POINT'),'FUNCINS_GEN_POINT', '99970', '미터 지시치, 과도한 잡음, 과열, 의심스러운 냄새 등의 청각적, 시각적 관찰', '050', 'Y', '','','CODESET','FUNCINS_GEN_POINT.99970');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'FUNCINS_GEN_POINT'),'FUNCINS_GEN_POINT', '99980', '조종사의 장애 또는 불만제기 보고서', '060', 'Y', '','','CODESET','FUNCINS_GEN_POINT.99980');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,PARAM1,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'FUNCINS_GEN_POINT'),'FUNCINS_GEN_POINT', '99990', '장비설치 장소 또는 원격지점에서 하드웨어 또는 소프트웨어 진단점검', '070', 'Y', '','','CODESET','FUNCINS_GEN_POINT.99990');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-02-12 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2019-02-25 차한결 */
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'MOD_REASON'),'MOD_REASON', 'MCCHG', '장비교체', '030', 'Y', '장비교체');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'MOD_REASON'),'MOD_REASON', 'ETC', '기타', '040', 'Y', '기타');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-02-25 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-04-09 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2019-05-21 차한결 */
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'QUESTION_TYPE'),'QUESTION_TYPE', 'MROMAN', '유지보수교범', '050', 'Y', '유지보수교범');
INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'OBJECT_TYPE'),'OBJECT_TYPE', 'MROMAN', '유지보수교범', '230', 'Y', '유지보수교범');

 /** 2019-05-27 차한결 */
UPDATE TACDSYSD
set description = '휴주야조'
WHERE 1=1
AND list_type = 'WORK_TEAM'
AND cdsysd_no = 'BA'
;

UPDATE TACDSYSD
set description = '주야조휴'
WHERE 1=1
AND list_type = 'WORK_TEAM'
AND cdsysd_no = 'BB'
;

UPDATE TACDSYSD
set description = '야조휴주'
WHERE 1=1
AND list_type = 'WORK_TEAM'
AND cdsysd_no = 'BC'
;

UPDATE TACDSYSD
set description = '조휴주야'
WHERE 1=1
AND list_type = 'WORK_TEAM'
AND cdsysd_no = 'BD'
;

INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK,KEY_TYPE,KEY_NO)
VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'WORK_TIME_TYPE'),'WORK_TIME_TYPE', 'D', '휴일', '040', 'Y', '휴일','CODESET','WORK_TIME_TYPE.D');

UPDATE TACDSYSD 
set description = '조간', remark = '조간'
WHERE 1=1
AND list_Type = 'WORK_TIME_TYPE'
AND cdsysd_no = 'C'
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-05-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------