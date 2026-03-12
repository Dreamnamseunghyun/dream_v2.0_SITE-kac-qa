---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-20 KAC 차한결 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-24 KAC 운영 반영*/ 
/*2019-07-04 KAC 운영 반영*/ 

/*2019-07-08 차한결 */
UPDATE TAWRKDAYRPT aa
set aa.eqloc_id = (
SELECT                                        
                   x.eqloc_id                                
          FROM TAEDUWORKTABLE x                                               
              INNER JOIN TADAILYWORKTABLE y ON x.comp_no = y.comp_no AND x.worktable_id = y.worktable_id  
         WHERE x.emp_id = aa.emp_id                                            
           AND y.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')                     
           AND  y.comp_no = '100'
)

/*2019-07-11 KAC 운영 반영*/ 

/*2019-10-11 차한결 */
DELETE FROM TAUSRMENU
WHERE 1=1
AND user_id = '7835'
;

/*2019-10-15 차한결 */
CREATE SEQUENCE SQATRACELOG_ID
  START WITH 1000
  MAXVALUE 9999999999999999999999
  MINVALUE 1
  CYCLE
  CACHE 20
  NOORDER;
  
CREATE SEQUENCE SQATRACELOG_ID
  START WITH 1000
  MAXVALUE 9999999999999999999999
  MINVALUE 1
  CYCLE
  CACHE 20
  NOORDER;

CREATE SEQUENCE SQATRACELOGDTL_ID
  START WITH 1000
  MAXVALUE 9999999999999999999999999999
  MINVALUE 1
  NOCYCLE
  CACHE 20
  NOORDER;

CREATE SEQUENCE SQALOGINTRYLOG_ID
  START WITH 1000
  MAXVALUE 9999999999999999999999999999
  MINVALUE 1
  NOCYCLE
  CACHE 20
  NOORDER;

  
UPDATE TASTEQPOINT bb
set pm_point_no = 'M'||bb.pm_point_id
WHERE pm_point_id IN (
SELECT pm_point_id
FROM (
SELECT
    x.pm_id
    ,x.pm_no 
    ,y.pm_point_id
    ,y.check_point
    ,y.pm_point_no
    ,y.step_num
    ,(SELECT count(*) FROM TAPMLST WHERE pm_no = x.pm_no) AS pmCnt
FROM TAPMLST x, TAPMPOINT y
WHERE 1=1
AND x.pm_id= y.pm_id
AND pm_point_no IS NULL
AND x.is_last_version = 'Y'
AND y.step_num NOT IN ('99930', '99940', '99950', '99960', '99970', '99980', '99990')
) aa
WHERE aa.pmCnt = 1 
)
;

UPDATE TAPMPOINT bb
set pm_point_no = 'M'||bb.pm_point_id
WHERE pm_point_id IN (
SELECT pm_point_id
FROM (
SELECT
    x.pm_id
    ,x.pm_no 
    ,y.pm_point_id
    ,y.check_point
    ,y.pm_point_no
    ,y.step_num
    ,(SELECT count(*) FROM TAPMLST WHERE pm_no = x.pm_no) AS pmCnt
FROM TAPMLST x, TAPMPOINT y
WHERE 1=1
AND x.pm_id= y.pm_id
AND pm_point_no IS NULL
AND x.is_last_version = 'Y'
AND y.step_num NOT IN ('99930', '99940', '99950', '99960', '99970', '99980', '99990')
) aa
WHERE aa.pmCnt = 1
)
;

/*2019-10-17 김남현 */
UPDATE TAEQNAVIGATION SET period_type = 'D' WHERE cycle = '720' AND period_type = 'Y'; 

UPDATE TAEQNAVIGATION x SET 
x.period_type = 'D'
, x.cycle = (CASE x.period_type
                 WHEN 'W' THEN cycle * 7
                 WHEN 'M' THEN cycle * 30
                 WHEN 'Y' THEN cycle * 360
                 END)
WHERE 1 = 1
AND x.period_type IS NOT NULL
AND x.cycle IS NOT NULL
AND x.cycle IN (SELECT cdsysd_no FROM TACDSYSD WHERE list_type = 'CYCLE_TYPE')
AND x.period_type != 'D';

UPDATE TAEQNAVIGATION x SET 
x.func_period_type = 'D'
, x.func_cycle = (CASE x.func_period_type
                 WHEN 'W' THEN func_cycle * 7
                 WHEN 'M' THEN func_cycle * 30
                 WHEN 'Y' THEN func_cycle * 360
                 END)
WHERE 1 = 1
AND x.func_period_type IS NOT NULL
AND x.func_cycle IS NOT NULL
AND x.func_cycle IN (SELECT cdsysd_no FROM TACDSYSD WHERE list_type = 'CYCLE_TYPE')
AND x.func_period_type != 'D';

UPDATE TAEQNAVIGATION x SET 
x.radiost_period_type = 'D'
, x.radiost_insp_cycle = (CASE x.radiost_period_type
                 WHEN 'W' THEN radiost_insp_cycle * 7
                 WHEN 'M' THEN radiost_insp_cycle * 30
                 WHEN 'Y' THEN radiost_insp_cycle * 360
                 END)
WHERE 1 = 1
AND x.radiost_period_type IS NOT NULL
AND x.radiost_insp_cycle IS NOT NULL
AND x.radiost_insp_cycle IN (SELECT cdsysd_no FROM TACDSYSD WHERE list_type = 'CYCLE_TYPE')
AND x.radiost_period_type != 'D';


/** 2019-10-18 김정우 --- 기존에 작업 is_started 변경 */

UPDATE TAPMINSDLIST SET is_started = 'Y' where start_time is not null;
UPDATE TAPMINSLIST SET is_started = 'Y' where start_time is not null;

/*2019-10-30 차한결 */
UPDATE TAUSER 
set vpn_user_no = user_no || '_CMMS'
; 

/*2019-10-31 KAC 운영 반영*/
/*2019-12-20 KAC 운영 반영*/

/*2020-01-21 차한결 */
UPDATE TAAPPRLIST SET OBJECT_EQLOC_ID = 1094 WHERE 1=1 AND OBJECT_EQLOC_ID = 1093;
UPDATE TABDLST SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TADOCCNTRMAIL SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAEDUWORKTABLE SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAEQALTHIST SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAEQLOC SET P_EQLOC_ID = 1094 WHERE 1=1 AND P_EQLOC_ID = 1093;
UPDATE TAEQLOCDOWRUN SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAEQUIPMENT SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAFINSEQLST SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAFINSLST SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAINVESTAMT SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAINVTLIST SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAKPIDLOCCTGDN SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAKPIDLOCDN SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAKPIMLOCCTGDN SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAKPIMLOCDN SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TALNWRKLIST SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TALNWRKTIME SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAMNGINSEQLST SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAMTLNPOINT SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAPMIFUNCUSER SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAPMLST SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAPTISSLIST SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAPTPOLIST SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAPTREPAIRLIST SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TARADIOINTRMNG SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TARCMEQ SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TARCMLIST SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAUSER SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAWOFMEA SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAWOREQ SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAWORKORDER SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAWORKORDER4WP SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TAWRKDAYRPT SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;
UPDATE TXPGGUIDE SET EQLOC_ID = 1094 WHERE 1=1 AND EQLOC_ID = 1093;

UPDATE TAEQLOC set description = '항행시설 통합감시소' WHERE 1=1 AND eqloc_id = 1094;

CREATE TABLE eqlocFullDescTemp (
A varchar2(1000)
,b varchar2(1000)
);

INSERT INTO eqlocFullDescTemp
SELECT 
eqloc_id AS eqlocId
,substr(sys_connect_by_path(description, ' > '), 4) AS fullDesc                      
FROM TAEQLOC x
start WITH p_eqloc_id = 0
connect BY PRIOR eqloc_id = p_eqloc_id
;

UPDATE TAEQLOC x set full_desc = (SELECT b FROM eqlocFullDescTemp WHERE A = x.eqloc_id);

DROP TABLE eqlocFullDescTemp;

/*2020-01-22 KAC 운영 반영*/

/*2019-12-24 차한결 */
INSERT INTO tabdequip
SELECT 
    '100'
    ,SQABDEQUIP_ID.NEXTVAL
    ,x.bdlst_id
    ,x.equip_id
    ,(SELECT eqctg_id FROM TAEQUIPMENT A WHERE A.equip_id = x.equip_id)
    ,(SELECT eqloc_id FROM TAEQUIPMENT A WHERE A.equip_id = x.equip_id)
    ,''
FROM TABDLST x
;