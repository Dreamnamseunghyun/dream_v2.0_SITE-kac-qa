---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-20 KAC 차한결 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-24 차한결 */
INSERT INTO TAPAGE(page_id, file_name, description, is_chkauth, remark, is_use, page_type) VALUES(SQAPAGE_ID.NEXTVAL, 'maEqToolMstrWoList','측정장비현황-측정기기이력 목록','Y','측정장비현황-측정기기이력 목록','Y','MAIN'); 
INSERT INTO TAPAGE(page_id, file_name, description, is_chkauth, remark, is_use, page_type) VALUES(SQAPAGE_ID.NEXTVAL, 'maEqToolMstrWoDetail','측정장비현황-측정기기이력 상세','Y','측정장비현황-측정기기이력 상세','Y','SUB');

/*2019-06-24 KAC 운영 반영*/ 
/*2019-07-04 KAC 운영 반영*/ 
/*2019-07-11 KAC 운영 반영*/

/** 2019-10-21 차한결 */
 INSERT INTO TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) 
 VALUES(sqapage_id.NEXTVAL, 'mgrRptLoginTryLogList','로그인TryLog','로그인TryLog','Y','Y','ML','WEB','PAGE','mgrRptLoginTryLogList','AO110','DREAM','2.00','PAGE','mgrRptLoginTryLogList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'));
 INSERT INTO TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) 
 VALUES(sqapage_id.NEXTVAL, 'mgrRptLoginLogList','로그인Log','로그인Log','Y','Y','ML','WEB','PAGE','mgrRptLoginLogList','AO120','DREAM','2.00','PAGE','mgrRptLoginLogList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'));
 INSERT INTO TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) 
 VALUES(sqapage_id.NEXTVAL, 'mgrRptScrnLogList','화면접속Log','화면접속Log','Y','Y','ML','WEB','PAGE','mgrRptScrnLogList','AO130','DREAM','2.00','PAGE','mgrRptScrnLogList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'));
 INSERT INTO TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES(sqapage_id.NEXTVAL, 'mgrAtList','Data변경Log','Data변경Log','Y','Y','ML','WEB','PAGE','mgrAtList','AO140','DREAM','2.00','PAGE','mgrAtList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 INSERT INTO TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES(sqapage_id.NEXTVAL, 'mgrAtDetail','Data변경Log','Data변경Log상세','Y','Y','MD','WEB','PAGE','mgrAtDetail','AO140','DREAM','2.00','PAGE','mgrAtDetail',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 INSERT INTO TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES(sqapage_id.NEXTVAL, 'mgrAtHistList','Audit Trail History','Audit Trail History (목록)','Y','Y','ML','WEB','PAGE','mgrAtHistList','AO140','DREAM','2.00','PAGE','mgrAtHistList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'));
 INSERT INTO TAPAGE(page_id, file_name, description, is_chkauth, REMARK, is_use, page_type) VALUES(sqapage_id.NEXTVAL, 'mgrAudTrailList','Audit Trail (목록)','Y','Audit Trail (목록)','Y','MAIN'); 
 INSERT INTO TAPAGE(page_id, file_name, description, is_chkauth, REMARK, is_use, page_type) VALUES(sqapage_id.NEXTVAL, 'mgrAudTrailDetail','Audit Trail (상세)','N','Audit Trail (상세)','Y','SUB'); 
 INSERT INTO TAPAGE(page_id, file_name, description, is_chkauth, REMARK, is_use, page_type) VALUES(sqapage_id.NEXTVAL, 'mgrAudTrailDtlList','변경사항 (목록)','Y','Audit Trail - 변경사항 (목록)','Y','MAIN');
 
 /*2019-10-31 KAC 운영 반영*/
 
 /*2019-11-12 차한결 */
INSERT INTO TAPAGE(page_id, file_name, description, is_chkauth, remark, is_use, page_type) VALUES(SQAPAGE_ID.NEXTVAL, 'mgrDtChangeList','점검일지수정이력 목록','Y','점검일지수정이력 목록','Y','MAIN'); 
INSERT INTO TAPAGE(page_id, file_name, description, is_chkauth, remark, is_use, page_type) VALUES(SQAPAGE_ID.NEXTVAL, 'mgrDtChangeDetail','점검일지수정이력 상세','Y','점검일지수정이력 상세','Y','SUB'); 
INSERT INTO TAPAGE(page_id, file_name, description, is_chkauth, remark, is_use, page_type) VALUES(SQAPAGE_ID.NEXTVAL, 'mgrDtChangeHistList','점검일지수정이력 히스토리 목록','Y','점검일지수정이력 히스토리 목록','Y','SUB');

/*2019-12-20 KAC 운영 반영*/
/*2020-01-22 KAC 운영 반영*/

/*2019-12-24 차한결 */
INSERT INTO TAPAGE(page_id, file_name, description, is_chkauth, remark, is_use, page_type) VALUES(SQAPAGE_ID.NEXTVAL, 'kacBdEquipList','Notam 설비 목록','Y','Notam 설비 목록','Y','MAIN'); 
INSERT INTO TAPAGE(page_id, file_name, description, is_chkauth, remark, is_use, page_type) VALUES(SQAPAGE_ID.NEXTVAL, 'kacBdEquipDetail','Notam 설비 상세','Y','Notam 설비 상세','Y','SUB');
 