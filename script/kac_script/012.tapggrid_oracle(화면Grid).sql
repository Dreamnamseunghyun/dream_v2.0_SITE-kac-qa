---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-20 KAC 차한결 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-24 차한결 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrWoList') ,'gridbox','측정장비현황-측정기기이력 목록','10');

/*2019-06-24 KAC 운영 반영*/ 
/*2019-07-04 KAC 운영 반영*/ 
/*2019-07-11 KAC 운영 반영*/ 

/** 2019-10-21 차한결 */
MERGE INTO TAPGGRID A
using ( 
SELECT 
    pggrid_id AS pggridId
    ,(SELECT file_name FROM TAPAGE WHERE 1=1 AND page_id= x.page_id) AS fileName
FROM TAPGGRID x
) b
ON (A.pggrid_id = b.pggridId) 
WHEN MATCHED THEN
UPDATE set 
    A.file_name = b.fileName
;

 INSERT INTO TAPGGRID(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) 
 VALUES( sqapggrid_id.NEXTVAL, (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginTryLogList') ,'gridbox', (SELECT description FROM TAPAGE WHERE file_name = 'mgrRptLoginTryLogList') ,'15','mgrRptLoginTryLogList','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 INSERT INTO TAPGGRID(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) 
 VALUES( sqapggrid_id.NEXTVAL, (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginLogList') ,'gridbox', (SELECT description FROM TAPAGE WHERE file_name = 'mgrRptLoginLogList') ,'15','mgrRptLoginLogList','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 INSERT INTO TAPGGRID(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) VALUES( sqapggrid_id.NEXTVAL, (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptScrnLogList') ,'gridbox', (SELECT description FROM TAPAGE WHERE file_name = 'mgrRptScrnLogList') ,'15','mgrRptScrnLogList','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'));
 INSERT INTO TAPGGRID(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) VALUES( sqapggrid_id.NEXTVAL, (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtList') ,'gridbox', (SELECT description FROM TAPAGE WHERE file_name = 'mgrAtList') ,'15','mgrAtList','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 INSERT INTO TAPGGRID(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) VALUES( sqapggrid_id.NEXTVAL, (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtHistList') ,'gridbox', (SELECT description FROM TAPAGE WHERE file_name = 'mgrAtHistList') ,'5','mgrAtHistList','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT, FILE_NAME) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrAudTrailList') ,'gridbox','Audit Trail (목록)','5','mgrAudTrailList'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT, FILE_NAME) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrAudTrailDtlList') ,'gridbox','변경사항 (목록)','5','mgrAudTrailDtlList');

 /*2019-10-31 KAC 운영 반영*/
 
 /*2019-11-12 차한결 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrDtChangeList') ,'gridbox','점검일지수정이력 목록','10'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrDtChangeHistList') ,'gridbox','점검일지수정이력 히스토리 목록','4');

/*2019-12-20 KAC 운영 반영*/
/*2020-01-22 KAC 운영 반영*/

/*2019-12-24 차한결 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdEquipList') ,'gridbox','Notam 설비 목록','4');

 