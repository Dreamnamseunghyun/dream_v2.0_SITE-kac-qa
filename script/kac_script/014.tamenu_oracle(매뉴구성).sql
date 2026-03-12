---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-20 KAC 차한결 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-24 KAC 운영 반영*/ 
/*2019-07-04 KAC 운영 반영*/ 
/*2019-07-11 KAC 운영 반영*/ 

/** 2019-10-21 차한결 */
MERGE INTO TAMENU A
using (
 SELECT
    LEVEL AS lvl
    , x.menu_id AS menuId
 FROM TAMENU x
 WHERE 1=1
 AND service_type = 'WEB'
 start WITH p_menu_id = 0
 connect BY PRIOR menu_id =  p_menu_id
 ) b 
ON (A.menu_id = b.menuId)
WHEN MATCHED THEN 
    UPDATE set A.menu_lvl = b.lvl
;

UPDATE TAMENU 
set basic_key_type = key_type
    , basic_key_no = key_no
;

MERGE INTO TAMENU A
using ( 
SELECT 
    menu_id AS menuId
    ,(SELECT file_name FROM TAPAGE WHERE 1=1 AND page_id= x.page_id) AS fileName
FROM TAMENU x
) b
ON (A.menu_id = b.menuId) 
WHEN MATCHED THEN
UPDATE set A.file_name = b.fileName
;

 INSERT INTO TAMENU(menu_id, menu_no,description, menu_lvl, p_menu_id, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  
 VALUES(sqamenu_id.NEXTVAL, 'AO000','Audit Trail','1',0,'0',nvl((SELECT page_id FROM TAPAGE WHERE file_name=''),0),'','250','','N','MENU','AO000','MENU','AO000','Y','WEB','DREAM','2.00','');
 INSERT INTO TAMENU(menu_id, menu_no,description, menu_lvl, p_menu_id, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  
 VALUES(sqamenu_id.NEXTVAL, 'AO110','로그인TryLog','2',(SELECT menu_id FROM TAMENU WHERE menu_no = 'AO000'), 'AO000',nvl((SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginTryLogList'),0),'mgrRptLoginTryLogList','110','','N','MENU','AO110','MENU','AO110','Y','WEB','DREAM','2.00','');
 INSERT INTO TAMENU(menu_id, menu_no,description, menu_lvl, p_menu_id, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  
 VALUES(sqamenu_id.NEXTVAL, 'AO120','로그인Log','2',(SELECT menu_id FROM TAMENU WHERE menu_no = 'AO000'),'AO000',nvl((SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginLogList'),0),'mgrRptLoginLogList','120','','N','MENU','AO120','MENU','AO120','Y','WEB','DREAM','2.00','');
 INSERT INTO TAMENU(menu_id, menu_no,description, menu_lvl, p_menu_id, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  
 VALUES(sqamenu_id.NEXTVAL, 'AO130','화면접속Log','2',(SELECT menu_id FROM TAMENU WHERE menu_no = 'AO000'),'AO000',nvl((SELECT page_id FROM TAPAGE WHERE file_name='mgrRptScrnLogList'),0),'mgrRptScrnLogList','130','','N','MENU','AO130','MENU','AO130','Y','WEB','DREAM','2.00','');
 INSERT INTO TAMENU(menu_id, menu_no,description, menu_lvl, p_menu_id, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  
 VALUES(sqamenu_id.NEXTVAL, 'AO140','Data변경Log','2',(SELECT menu_id FROM TAMENU WHERE menu_no = 'AO000'),'AO000',nvl((SELECT page_id FROM TAPAGE WHERE file_name='mgrAtList'),0),'mgrAtList','140','','N','MENU','AO140','MENU','AO140','Y','WEB','DREAM','2.00','');
 
UPDATE TAMENU
set page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'mgrRptLoginTryLogList')
WHERE description = '로그인TryLog'
;

UPDATE TAMENU
set page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'mgrRptLoginLogList')
WHERE description = '로그인Log'
;

UPDATE TAMENU
set page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'mgrRptScrnLogList')
WHERE description = '화면접속Log'
;

/*2019-10-31 KAC 운영 반영*/

 /*2019-11-12 차한결 */
INSERT INTO TAMENU(menu_id,menu_no,p_menu_no,description,p_menu_id,page_id,ord_no,is_system,key_no,key_type,is_use,service_type,menu_lvl,basic_key_type,basic_key_no,site_type,version_info, file_name)
VALUES(SQAMENU_ID.NEXTVAL,'점검일지 수정이력', 'AO150','AO000'
               ,(SELECT menu_id FROM TAMENU WHERE key_no='AO000' AND p_menu_id = 0)
               ,(SELECT page_id FROM TAPAGE WHERE file_name='mgrDtChangeList') 
               ,'150','N','DTCHANGE','MENU','Y','WEB','2','MENU','DTCHANGE','DREAM','2.00','mgrDtChangeList');

/*2019-12-20 KAC 운영 반영*/      
/*2020-01-22 KAC 운영 반영*/               