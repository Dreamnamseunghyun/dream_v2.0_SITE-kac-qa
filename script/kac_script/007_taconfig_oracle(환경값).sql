---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-20 KAC 차한결 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-24 KAC 운영 반영*/ 
/*2019-07-04 KAC 운영 반영*/ 
/*2019-07-11 KAC 운영 반영*/ 

 /** 2019-10-15 차한결 추가 */
  INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
 VALUES((SELECT comp_no FROM TACOMP WHERE is_use = 'Y' AND init_ct_path_yn = 'Y' AND ROWNUM = 1),SQACONFIG_ID.NEXTVAL,'IS_USE_AUDIT_TRAIL', 'N', 'Audit Trail 사용여부', 'Y'); 
  INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
 VALUES((SELECT comp_no FROM TACOMP WHERE is_use = 'Y' AND init_ct_path_yn = 'Y' AND ROWNUM = 1),SQACONFIG_ID.NEXTVAL,'IS_USE_AUDIT_TRAIL_READ', 'N', 'Audit Trail READ 사용여부', 'Y');
 
 UPDATE TACONFIG
set value$ = 'Y'
WHERE 1=1
AND NAME = 'IS_USE_AUDIT_TRAIL'
;

/** 2019-10-21 차한결 추가 */
INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
VALUES((SELECT comp_no FROM TACOMP WHERE is_use = 'Y' AND init_ct_path_yn = 'Y' AND ROWNUM = 1),SQACONFIG_ID.NEXTVAL,'IS_USE_PAGE_ACCESS_LOGGING', 'Y', '사용자가 접속한 페이지가 어떤 페이지인지 로그을 남길지 여부. 화면을 접근할때마다 TAACCESSCCLOG 에 기록함. 속도가 느렬질수 있고 데이타를 주기적으로 지워야 함', 'Y');


/*2019-10-31 KAC 운영 반영*/
/*2019-12-20 KAC 운영 반영*/
/*2020-01-22 KAC 운영 반영*/