---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-20 KAC 차한결 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-24 차한결 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrWoList') ,'20','Y','TAB','MAEQTOOLMSTRWO'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrWoList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrWoDetail') ,'10','Y','TAB','MAEQTOOLMSTRWO');

/*2019-06-24 KAC 운영 반영*/ 
/*2019-07-04 KAC 운영 반영*/ 
/*2019-07-11 KAC 운영 반영*/ 

/** 2019-10-21 차한결 */
INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtList') ,  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtDetail') ,  '110',  'Y',  'TAB',  'mgrAtDetail',  'mgrAtList',  'mgrAtDetail',  'DREAM',  '2.00',  'TAB',  'mgrAtDetail', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));
INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtDetail') ,  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtHistList') ,  '110',  'Y',  'TAB',  'mgrAtHistList',  'mgrAtDetail',  'mgrAtHistList',  'DREAM',  '2.00',  'TAB',  'mgrAtHistList', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO, FILE_NAME, C_FILE_NAME) VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrAudTrailList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrAudTrailDetail') ,'10','Y','LABEL','docCountrNo','mgrAudTrailList','mgrAudTrailDetail'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO, FILE_NAME, C_FILE_NAME) VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrAudTrailDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrAudTrailDtlList') ,'10','Y','LABEL','changedValue','mgrAudTrailDetail','mgrAudTrailDtlList');

/*2019-10-31 KAC 운영 반영*/

 /*2019-11-12 차한결 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrDtChangeList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrDtChangeDetail') ,'10','Y','TAB','DTCHANGE'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrDtChangeDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrDtChangeHistList') ,'10','Y','TAB','DTCHANGEHIST');

/*2019-12-20 KAC 운영 반영*/
/*2020-01-22 KAC 운영 반영*/

/*2019-12-24 차한결 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdEquipList') ,'10','Y','TAB','BDEQUIP'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdEquipList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdEquipDetail') ,'10','Y','LABEL','equipment'); 
