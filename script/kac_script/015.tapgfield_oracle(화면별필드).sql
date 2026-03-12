---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-20 KAC 차한결 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-24 KAC 운영 반영*/ 
/*2019-07-04 KAC 운영 반영*/ 
/*2019-07-11 KAC 운영 반영*/ 

/** 2019-10-21 차한결 */
MERGE INTO TAPGFIELD A
using ( 
SELECT 
    pgfield_id AS pgfieldId
    ,(SELECT file_name FROM TAPAGE WHERE 1=1 AND page_id= x.page_id) AS fileName
FROM TAPGFIELD x
) b
ON (A.pgfield_id = b.pgfieldId) 
WHEN MATCHED THEN
UPDATE set 
    A.file_name = b.fileName
;

/*2019-10-31 KAC 운영 반영*/

 /*2019-11-12 차한결 */
UPDATE TAPGFIELD x set hidden_yn = 'N', display_yn='Y'
WHERE page_id = (SELECT page_id FROM TAPAGE  WHERE file_name = 'workPmiRInsDetail')
AND field_id = 'workPmiDetailDTO.startDate'
;

UPDATE TAPGFIELD x set hidden_yn = 'N', display_yn='Y'
WHERE page_id = (SELECT page_id FROM TAPAGE  WHERE file_name = 'workPmiDInsDetail')
AND field_id = 'workPmiDInsDetailDTO.startDate'
;

UPDATE TAPGFIELD x set hidden_yn = 'N', display_yn='Y'
WHERE page_id = (SELECT page_id FROM TAPAGE  WHERE file_name = 'workPmiFuncInsDetail')
AND field_id = 'workPmiDetailDTO.startDate'
;

UPDATE TAUSRPGFIELD set display_yn = 'Y'
WHERE pgfield_id = (
SELECT pgfield_id FROM TAPGFIELD x
WHERE page_id = (SELECT page_id FROM TAPAGE  WHERE file_name = 'workPmiRInsDetail')
AND field_id = 'workPmiDetailDTO.startDate'
);

/*2019-12-20 KAC 운영 반영*/
/*2020-01-22 KAC 운영 반영*/