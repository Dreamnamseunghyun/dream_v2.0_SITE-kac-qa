---------------------------------------------------------------------------------------------------------------------------------------------------
/* 2016-10-06 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 
 
-- Data File 및 Table Space 확인 쿼리 
--SELECT * FROM DBA_DATA_FILES;
 
--DBA_TABLESPACES
--SELECT TABLESPACE_NAME, STATUS, CONTENTS FROM DBA_TABLESPACES;
 
--DBA_DATA_FILES
--SELECT FILE_NAME, BYTES, STATUS FROM DBA_DATA_FILES;
 
--DBA_FREE_SPACE 
--SELECT TABLESPACE_NAME, BYTES, BLOCKS FROM DBA_FREE_SPACE;
 
/**
 * Table Space 생성 (datafile path는 환경에 맞게 변경해야 함)
 * 2017-08-22 emaintec DREAM DB와 같은 이름으로 변경
 */
create tablespace TBS_MWARE
datafile 'D:\ora_data\GMMS\TBS_MWARE.dbf' --Oracle Data ��ġ Ȯ���� �����ʿ� 
size 10G
AUTOEXTEND ON NEXT 300M MAXSIZE UNLIMITED
NOLOGGING
ONLINE
PERMANENT
EXTENT MANAGEMENT LOCAL AUTOALLOCATE
BLOCKSIZE 8k
SEGMENT SPACE MANAGEMENT AUTO
FLASHBACK ON;

--Temp Tablespace
create temporary tablespace TBS_TEMP01
tempfile  'D:\ora_data\GMMS\TBS_TEMP01.dbf'  
size 3G
AUTOEXTEND ON NEXT 300M MAXSIZE UNLIMITED
EXTENT MANAGEMENT LOCAL uniform size 3M;

-- Index tablespace
CREATE TABLESPACE TBS_MWARE_IDX
DATAFILE 'D:\ora_data\GMMS\TBS_MWARE_IDX.DBF' 
SIZE 10G   
AUTOEXTEND ON NEXT 10M MAXSIZE UNLIMITED
LOGGING
ONLINE
PERMANENT
EXTENT MANAGEMENT LOCAL AUTOALLOCATE
BLOCKSIZE 8K
SEGMENT SPACE MANAGEMENT AUTO
FLASHBACK ON;


--Table Space online/offline
--ALTER TABLESPACE info_data offline;
--ALTER TABLESPACE info_data online;
 
--Table Space 교체 
--ALTER TABLESPACE info_data
--ADD DATAFILE '/DATA/oracle/oradata/ORCL/dbf'
--SIZE 100m;
 
--Table Space 
--ALTER DATABASE DATAFILE '/DATA/oracle/oradata/ORCL/infodata.dbf'
--RESIZE 200M;
 
--
--ALTER DATABASE DATAFILE '/DATA/oracle/oradata/ORCL/infodata.dbf'
--AUTOEXTEND ON NEXT 10m
--MAXSIZE 100m;
 
--
--DROP TABLESPACE ts_mware_temp
--INCLUDING CONTENTS
--CASCADE CONSTRAINTS;
 
--
--DROP TABLESPACE ts_mware_temp INCLUDING CONTENTS AND DATAFILES;
 
--유저생성
CREATE USER dream
IDENTIFIED BY dream
default tablespace TBS_MWARE
 temporary tablespace TBS_TEMP01;
 
--권한설정(DBA)

GRANT RESOURCE, CONNECT TO dream;

GRANT DBA TO dream;

CREATE USER dream_dev
IDENTIFIED BY dream_dev
default tablespace TBS_MWARE
 temporary tablespace TBS_TEMP01;

GRANT RESOURCE, CONNECT TO dream_dev;

GRANT DBA TO dream_dev;


CREATE USER MWARE_EAI
IDENTIFIED BY MWARE_EAI
default tablespace TBS_MWARE
 temporary tablespace TBS_TEMP01;
 
CREATE USER MWARE_EAI_DEV
IDENTIFIED BY MWARE_EAI_DEV
default tablespace TBS_MWARE
 temporary tablespace TBS_TEMP01;


GRANT RESOURCE, CONNECT TO MWARE_EAI;

GRANT DBA TO MWARE_EAI;

GRANT RESOURCE, CONNECT TO MWARE_EAI_DEV;

GRANT DBA TO MWARE_EAI_DEV;

/** 2017-08-22 김정우 추가 비밀번호만료기간 해제 */
--select * from dba_profiles where profile = 'DEFAULT';
--password_life_time의 값 확인. 180일것임. unlimited로 바꿔야 함.
 
alter profile default limit password_life_time unlimited;
--'DEFAULT' profile에서 비밀번호 만료일을 unlimited로 변경.



