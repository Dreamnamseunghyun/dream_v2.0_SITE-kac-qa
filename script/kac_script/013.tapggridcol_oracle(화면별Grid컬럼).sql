---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-20 KAC 차한결 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-24 차한결 */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqToolMstrWoList' AND A.grid_obj_id = 'gridbox') ,'IsDelCheck','0010','60','ch','center','ch','false','LABEL','ISDELCHECK','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqToolMstrWoList' AND A.grid_obj_id = 'gridbox') ,'stepNum','0020','60','cntr','center','int','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqToolMstrWoList' AND A.grid_obj_id = 'gridbox') ,'REPDATE','0030','80','ro','center','str','false','LABEL','overhaulDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqToolMstrWoList' AND A.grid_obj_id = 'gridbox') ,'VOUCHERNO','0040','80','ro','center','str','false','LABEL','voucherNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqToolMstrWoList' AND A.grid_obj_id = 'gridbox') ,'REPDETAIL','0050','150','ro','left','str','false','LABEL','rPrList','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqToolMstrWoList' AND A.grid_obj_id = 'gridbox') ,'REPVENDOR','0060','100','ro','left','str','false','LABEL','repVendor','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqToolMstrWoList' AND A.grid_obj_id = 'gridbox') ,'REPAMT','0070','80','ro','center','str','false','LABEL','amt','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqToolMstrWoList' AND A.grid_obj_id = 'gridbox') ,'ACCOUNTCODE','0080','100','ro','left','str','false','LABEL','accountCode','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqToolMstrWoList' AND A.grid_obj_id = 'gridbox') ,'REMARK','0090','150','ro','left','str','false','LABEL','remark','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqToolMstrWoList' AND A.grid_obj_id = 'gridbox') ,'EQTOOLWOHISTID','0100','100','ro','center','str','true','LABEL','','Y');

/*2019-06-24 KAC 운영 반영*/ 
/*2019-07-04 차한결 */
UPDATE TAPGGRIDCOL z set hidden = 'FALSE'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRInsMonthList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'preSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRInsMonthList')
AND column_id IN ('SCHEDDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'aftSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRInsMonthList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set hidden = 'FALSE'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRInsYearList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'preSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRInsYearList')
AND column_id IN ('SCHEDDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'aftSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRInsYearList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set hidden = 'FALSE'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRInsPeriodList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'preSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRInsPeriodList')
AND column_id IN ('SCHEDDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'aftSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRInsPeriodList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set hidden = 'FALSE'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFuncInsYearList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'preSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFuncInsYearList')
AND column_id IN ('SCHEDDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'aftSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFuncInsYearList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set hidden = 'FALSE'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFuncInsMonthList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'preSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFuncInsMonthList')
AND column_id IN ('SCHEDDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'aftSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFuncInsMonthList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set hidden = 'FALSE'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFuncInsPeriodList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'preSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFuncInsPeriodList')
AND column_id IN ('SCHEDDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'aftSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFuncInsPeriodList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set hidden = 'FALSE'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFInsYearList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'preSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFInsYearList')
AND column_id IN ('SCHEDDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'aftSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFInsYearList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set hidden = 'FALSE'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFInsMonthList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'preSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFInsMonthList')
AND column_id IN ('SCHEDDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'aftSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFInsMonthList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set hidden = 'FALSE'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFInsPeriodList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'preSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFInsPeriodList')
AND column_id IN ('SCHEDDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'aftSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmFInsPeriodList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set hidden = 'FALSE'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRadioInsYearList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'preSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRadioInsYearList')
AND column_id IN ('SCHEDDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'aftSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRadioInsYearList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set hidden = 'FALSE'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRadioInsMonthList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'preSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRadioInsMonthList')
AND column_id IN ('SCHEDDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'aftSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRadioInsMonthList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set hidden = 'FALSE'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRadioInsPeriodList')
AND column_id IN ('WKORDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'preSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRadioInsPeriodList')
AND column_id IN ('SCHEDDATE')
;

UPDATE TAPGGRIDCOL z set key_no = 'aftSchedChange'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workCalPmRadioInsPeriodList')
AND column_id IN ('WKORDATE')
;

/*2019-07-04 KAC 운영 반영*/ 
/*2019-07-11 KAC 운영 반영*/ 

/*2019-10-01 김남현 */
UPDATE TAPGGRIDCOL SET column_id = 'seqNo' WHERE pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT pagE_id FROM TAPAGE WHERE file_name = 'maEqToolMstrWoList')) AND column_id = 'stepNum';

/** 2019-10-21 차한결 */
MERGE INTO TAPGGRIDCOL A
using ( 
SELECT 
    pggridcol_id AS pggridcolId
    ,key_type AS keyType
    ,key_no AS keyNo
    ,(SELECT file_name FROM TAPAGE WHERE 1=1 AND page_id= (SELECT page_id FROM TAPGGRID WHERE pggrid_id = x.pggrid_id)) AS fileName
FROM TAPGGRIDCOL x
) b
ON (A.pggridcol_id = b.pggridcolId) 
WHEN MATCHED THEN
UPDATE set 
    A.file_name = b.fileName
    ,A.grid_obj_id = 'gridbox'
    ,A.basic_key_type = b.keyType
    ,A.basic_key_no = b.keyNo
    ,A.display_yn = 'Y'
;

INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginTryLogList')   AND grid_obj_id = 'gridbox' ),'SEQNO','110','seqNo','80','cntr','center','na','false','LABEL','N','순번','mgrRptLoginTryLogList','gridbox','','','DREAM','2.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginTryLogList')   AND grid_obj_id = 'gridbox' ),'LOGINDATE','120','loginTryDate','100','ro','center','str','false','LABEL','N','접속시도일자','mgrRptLoginTryLogList','gridbox','TALOGINTRYLOG','LOGIN_DATE','DREAM','2.00','LABEL','loginTryDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginTryLogList')   AND grid_obj_id = 'gridbox' ),'USERNO','140','UserLoginId','100','ro','left','str','false','LABEL','N','사용자ID','mgrRptLoginTryLogList','gridbox','TALOGINTRYLOG','USER_NO','DREAM','2.00','LABEL','UserLoginId',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginTryLogList')   AND grid_obj_id = 'gridbox' ),'TMLTYPEDESC','150','TerminalType','200','ro','left','str','false','LABEL','N','Terminal Type','mgrRptLoginTryLogList','gridbox','TALOGINTRYLOG','LOGIN_TERMINAL','DREAM','2.00','LABEL','TerminalType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginTryLogList')   AND grid_obj_id = 'gridbox' ),'TMLNO','160','terminalNo','200','ro','left','str','false','LABEL','N','Terminal No','mgrRptLoginTryLogList','gridbox','TALOGINTRYLOG','TERMINAL_NO','DREAM','2.00','LABEL','terminalNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginTryLogList')   AND grid_obj_id = 'gridbox' ),'TMLVERDESC','170','TerminalVer','100','ro','left','str','false','LABEL','N','Terminal Ver','mgrRptLoginTryLogList','gridbox','TALOGINTRYLOG','TERMINAL_VER','DREAM','2.00','LABEL','TerminalVer',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginTryLogList')   AND grid_obj_id = 'gridbox' ),'LOGINTIME','130','loginTime','100','ro','center','str','false','LABEL','N','접속시간','mgrRptLoginTryLogList','gridbox','TALOGINTRYLOG','LOGIN_TIME','DREAM','2.00','LABEL','loginTime',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginTryLogList')   AND grid_obj_id = 'gridbox' ),'ISSUCCESSDESC','180','isSuccess','100','ro','center','str','false','LABEL','N','성공여부','mgrRptLoginTryLogList','gridbox','TALOGINTRYLOG','IS_SUCCESS','DREAM','2.00','LABEL','isSuccess',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginLogList')   AND grid_obj_id = 'gridbox' ),'SeqNo','110','seqNo','80','cntr','center','na','false','LABEL','N','순번','mgrRptLoginLogList','gridbox','','','DREAM','2.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginLogList')   AND grid_obj_id = 'gridbox' ),'LoginDate','120','loginTryDate','100','ro','center','str','false','LABEL','N','접속시도일자','mgrRptLoginLogList','gridbox','TALOGINCCLOG','LOGIN_DATE','DREAM','2.00','LABEL','loginTryDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginLogList')   AND grid_obj_id = 'gridbox' ),'UserNo','130','UserLoginId','100','ro','left','str','false','LABEL','N','사용자ID','mgrRptLoginLogList','gridbox','TALOGINCCLOG','USER_ID','DREAM','2.00','LABEL','UserLoginId',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginLogList')   AND grid_obj_id = 'gridbox' ),'UserName','140','userName','200','ro','left','str','false','LABEL','N','사용자명','mgrRptLoginLogList','gridbox','TALOGINCCLOG','USER_ID','DREAM','2.00','LABEL','userName',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginLogList')   AND grid_obj_id = 'gridbox' ),'LoginHour','150','LoginHour','200','ro','center','str','false','LABEL','N','로그인시간','mgrRptLoginLogList','gridbox','TALOGINCCLOG','LOGIN_TIME','DREAM','2.00','LABEL','LoginHour',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginLogList')   AND grid_obj_id = 'gridbox' ),'LogoutHour','160','LogoutHour','200','ro','center','str','false','LABEL','N','로그아웃시간','mgrRptLoginLogList','gridbox','TALOGINCCLOG','LOGOUT_TIME','DREAM','2.00','LABEL','LogoutHour',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginLogList')   AND grid_obj_id = 'gridbox' ),'TerminalType','170','TerminalType','200','ro','left','str','false','LABEL','N','Terminal Type','mgrRptLoginLogList','gridbox','TALOGINCCLOG','LOGIN_TERMINAL','DREAM','2.00','LABEL','TerminalType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginLogList')   AND grid_obj_id = 'gridbox' ),'TerminalNo','180','terminalNo','200','ro','left','str','false','LABEL','N','Terminal No','mgrRptLoginLogList','gridbox','TALOGINCCLOG','TERMINAL_NO','DREAM','2.00','LABEL','terminalNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginLogList')   AND grid_obj_id = 'gridbox' ),'TerminalVer','190','TerminalVer','100','ro','left','str','false','LABEL','N','Terminal Ver','mgrRptLoginLogList','gridbox','TALOGINCCLOG','TERMINAL_VER','DREAM','2.00','LABEL','TerminalVer',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginLogList')   AND grid_obj_id = 'gridbox' ),'LoginccLogId','200','','1','ro','center','str','true','','Y','','mgrRptLoginLogList','gridbox','TALOGINCCLOG','LOGINCCLOG_ID','DREAM','2.00','','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptLoginLogList')   AND grid_obj_id = 'gridbox' ),'IsDelCheck','210','ISDELCHECK','1','ch','center','ch','true','LABEL','N','선택','mgrRptLoginLogList','gridbox','','','','','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptScrnLogList')   AND grid_obj_id = 'gridbox' ),'SeqNo','110','seqNo','80','cntr','center','na','false','LABEL','N','순번','mgrRptScrnLogList','gridbox','','','DREAM','2.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptScrnLogList')   AND grid_obj_id = 'gridbox' ),'LOGINDATE','120','connDate','100','ro','center','str','false','LABEL','N','접속일자','mgrRptScrnLogList','gridbox','TAACCESSCCLOG','USR_ID','DREAM','2.00','LABEL','connDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptScrnLogList')   AND grid_obj_id = 'gridbox' ),'UserNo','130','UserLoginId','100','ro','left','str','false','LABEL','N','사용자ID','mgrRptScrnLogList','gridbox','TAACCESSCCLOG','USER_NO','DREAM','2.00','LABEL','UserLoginId',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptScrnLogList')   AND grid_obj_id = 'gridbox' ),'UserName','140','userName','200','ro','left','str','false','LABEL','N','사용자명','mgrRptScrnLogList','gridbox','TAACCESSCCLOG','USER_NAME','DREAM','2.00','LABEL','userName',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptScrnLogList')   AND grid_obj_id = 'gridbox' ),'MenuDesc','150','menuName','300','ro','left','str','false','LABEL','N','메뉴명','mgrRptScrnLogList','gridbox','TAMENU','KEY_NO, KEY_TYPE','DREAM','2.00','LABEL','menuName',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptScrnLogList')   AND grid_obj_id = 'gridbox' ),'FileName','160','fileName','200','ro','left','str','false','LABEL','N','화면ID','mgrRptScrnLogList','gridbox','TAACCESSCCLOG','FILE_NAME','DREAM','2.00','LABEL','fileName',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptScrnLogList')   AND grid_obj_id = 'gridbox' ),'LoginTime','170','loginTime','200','ro','center','str','false','LABEL','N','접속시간','mgrRptScrnLogList','gridbox','TAACCESSCCLOG','ACCESS_TIME','DREAM','2.00','LABEL','loginTime',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrRptScrnLogList')   AND grid_obj_id = 'gridbox' ),'IsDelCheck','180','ISDELCHECK','1','ch','center','ch','true','LABEL','N','선택','mgrRptScrnLogList','gridbox','','','','','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtList')   AND grid_obj_id = 'gridbox' ),'SEQNO','110','seqNo','80','cntr','center','na','false','LABEL','N','순번','mgrAtList','gridbox','','','DREAM','2.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtList')   AND grid_obj_id = 'gridbox' ),'FILENAME','120','fName','100','ro','left','str','false','LABEL','N','File Name','mgrAtList','gridbox','TATRACELOG','FILE_NAME','DREAM','2.00','LABEL','fName',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtList')   AND grid_obj_id = 'gridbox' ),'FIELDDESC','130','pageName','200','ro','left','str','false','LABEL','N','화면명','mgrAtList','gridbox','TATRACELOG','FILE_NAME','DREAM','2.00','LABEL','pageName',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtList')   AND grid_obj_id = 'gridbox' ),'FIELDID','140','itemId','300','ro','left','str','false','LABEL','N','항목 Id','mgrAtList','gridbox','TATRACELOG','TRACELOG_ID','DREAM','2.00','LABEL','itemId',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtList')   AND grid_obj_id = 'gridbox' ),'ITEMDESC','150','prompt','200','ro','left','str','false','LABEL','N','항목','mgrAtList','gridbox','TAPGFIELD','KEY_NO, KEY_TYPE','DREAM','2.00','LABEL','prompt',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtList')   AND grid_obj_id = 'gridbox' ),'DATACUDTYPEDESC','160','dataCudType','100','ro','left','str','false','LABEL','N','변경구분','mgrAtList','gridbox','TATRACELOG','DATA_CUD_TYPE','DREAM','2.00','LABEL','dataCudType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtList')   AND grid_obj_id = 'gridbox' ),'UPDBYDESC','190','changeBy','200','ro','left','str','false','LABEL','N','변경자','mgrAtList','gridbox','TATRACELOG','EMP_NO','DREAM','2.00','LABEL','changeBy',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtList')   AND grid_obj_id = 'gridbox' ),'UPDTIME','170','changeDate','200','ro','center','str','false','LABEL','N','변경일자','mgrAtList','gridbox','TATRACELOG','UPDATE_TIME','DREAM','2.00','LABEL','changeDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtList')   AND grid_obj_id = 'gridbox' ),'AFTERVALUE','180','afterChange','200','ro','left','str','false','LABEL','N','변경후','mgrAtList','gridbox','TATRACELOGDTL','FIELD_VALUE','DREAM','2.00','LABEL','afterChange',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtList')   AND grid_obj_id = 'gridbox' ),'OBJECTID','200','objectId','1','ro','center','str','true','LABEL','Y','Object Id','mgrAtList','gridbox','TATRACELOG','OBJECt_ID','DREAM','2.00','LABEL','objectId',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtList')   AND grid_obj_id = 'gridbox' ),'TRACELOGDTLID','210','','1','ro','center','str','true','','Y','','mgrAtList','gridbox','TATRACELOG','TRACELOG_ID','DREAM','2.00','','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtHistList')   AND grid_obj_id = 'gridbox' ),'SEQNO','00002','seqNo','80','cntr','center','na','false','LABEL','N','순번','mgrAtHistList','gridbox','','','DREAM','2.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtHistList')   AND grid_obj_id = 'gridbox' ),'UPDTIME','0040','changeDate','150','ro','center','str','false','LABEL','N','변경일자','mgrAtHistList','gridbox','TATRACELOG','UPDATE_TIME','DREAM','2.00','LABEL','changeDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtHistList')   AND grid_obj_id = 'gridbox' ),'DATACUDTYPEDESC','0050','dataCudType','120','ro','center','str','false','LABEL','N','변경구분','mgrAtHistList','gridbox','TATRACELOG','DATA_CUD_TYPE','DREAM','2.00','LABEL','dataCudType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtHistList')   AND grid_obj_id = 'gridbox' ),'UPDBYDESC','0060','changeBy','100','ro','center','str','false','LABEL','N','변경자','mgrAtHistList','gridbox','TATRACELOG','EMP_NO','DREAM','2.00','LABEL','changeBy',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtHistList')   AND grid_obj_id = 'gridbox' ),'BEFOREVALUE','0070','beforeChange','150','ro','center','str','false','LABEL','N','변경전','mgrAtHistList','gridbox','TATRACELOGDTL','FIELD_ID','DREAM','2.00','LABEL','beforeChange',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtHistList')   AND grid_obj_id = 'gridbox' ),'AFTERVALUE','0080','afterChange','150','ro','center','str','false','LABEL','N','변경후','mgrAtHistList','gridbox','TATRACELOGDTL','FIELD_VALUE','DREAM','2.00','LABEL','afterChange',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='mgrAtHistList')   AND grid_obj_id = 'gridbox' ),'TRACELOGDTLID','0030','','60','ro','center','str','true','','Y','','mgrAtHistList','gridbox','TATRACELOGDTL','TRACELOGDTL_ID','DREAM','2.00','','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrAudTrailList' AND A.grid_obj_id = 'gridbox') ,'SEQNO','00002','60','cntr','center','int','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrAudTrailList' AND A.grid_obj_id = 'gridbox') ,'TRACELOGID','0030','60','ro','center','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrAudTrailList' AND A.grid_obj_id = 'gridbox') ,'UPDTIME','0040','100','ro','center','str','false','LABEL','changeDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrAudTrailList' AND A.grid_obj_id = 'gridbox') ,'UPDBYDESC','0050','100','ro','center','str','false','LABEL','changeBy','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrAudTrailList' AND A.grid_obj_id = 'gridbox') ,'DEPTDESC','0060','120','ro','left','str','false','LABEL','dept','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrAudTrailList' AND A.grid_obj_id = 'gridbox') ,'DATACUDTYPEDESC','0070','100','ro','center','str','false','LABEL','separation','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrAudTrailDtlList' AND A.grid_obj_id = 'gridbox') ,'SEQNO','00002','60','cntr','center','int','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrAudTrailDtlList' AND A.grid_obj_id = 'gridbox') ,'TRACELOGDTLID','0030','60','ro','center','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrAudTrailDtlList' AND A.grid_obj_id = 'gridbox') ,'ITEMDESC','0040','150','ro','center','str','false','LABEL','prompt','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrAudTrailDtlList' AND A.grid_obj_id = 'gridbox') ,'BEFORECHANGE','0050','200','ro','left','str','false','LABEL','beforeChange','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrAudTrailDtlList' AND A.grid_obj_id = 'gridbox') ,'AFTERCHANGE','0060','200','ro','left','str','false','LABEL','afterChange','N');

UPDATE TAPGGRIDCOL z set SORT = 'str'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maWoDayRptRInsList')
;

/*2019-10-31 KAC 운영 반영*/
/*2019-11-07 차한결 */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrAudTrailDtlList' AND A.grid_obj_id = 'gridbox') ,'DATATITLE','0035','100','ro','left','str','false','LABEL','dataTitle','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) values( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='workPmiRInsList' and a.grid_obj_id = 'gridbox') ,'ISDATACHANGED','0230','60','ro','center','str','false','LABEL','dataChanged','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) values( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='workPmiFuncInsList' and a.grid_obj_id = 'gridbox') ,'ISDATACHANGED','0210','60','ro','center','str','false','LABEL','dataChanged','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) values( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='workPmiDInsList' and a.grid_obj_id = 'gridbox') ,'ISDATACHANGED','0230','60','ro','center','str','false','LABEL','dataChanged','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrAudTrailList' AND A.grid_obj_id = 'gridbox') ,'CHANGEPOINTDESC','0080','200','ro','left','str','false','LABEL','changePointDesc','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeList' AND A.grid_obj_id = 'gridbox') ,'IsDelCheck','0010','60','ch','center','ch','true','LABEL','ISDELCHECK','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeList' AND A.grid_obj_id = 'gridbox') ,'seqNo','0020','60','cntr','center','int','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeList' AND A.grid_obj_id = 'gridbox') ,'UPDTIME','0030','160','ro','center','str','false','LABEL','changeDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeList' AND A.grid_obj_id = 'gridbox') ,'EQLOCDESC','0040','300','ro','left','str','false','LABEL','location','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeList' AND A.grid_obj_id = 'gridbox') ,'EQDESC','0050','100','ro','left','str','false','LABEL','equipName','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeList' AND A.grid_obj_id = 'gridbox') ,'PROCSUBTYPEDESC','0060','100','ro','left','str','false','LABEL','procSubType','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeList' AND A.grid_obj_id = 'gridbox') ,'PMDESC','0070','200','ro','left','str','false','LABEL','checkPoint','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeList' AND A.grid_obj_id = 'gridbox') ,'CHANGEPOINTDESC','0080','100','ro','left','str','false','LABEL','changePointDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeList' AND A.grid_obj_id = 'gridbox') ,'CHANGEREASON','0090','150','ro','left','str','false','LABEL','changeReason','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeList' AND A.grid_obj_id = 'gridbox') ,'UPDBYDESC','0100','80','ro','center','str','false','LABEL','changeBy','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeList' AND A.grid_obj_id = 'gridbox') ,'OBJECTID','0110','80','ro','center','str','false','LABEL','objectId','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeList' AND A.grid_obj_id = 'gridbox') ,'DATACHANGELOGID','0120','80','ro','center','str','true','LABEL','','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeList' AND A.grid_obj_id = 'gridbox') ,'DATACHANGELOGDTLID','0130','80','ro','center','str','true','LABEL','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeHistList' AND A.grid_obj_id = 'gridbox') ,'IsDelCheck','0010','60','ch','center','ch','true','LABEL','ISDELCHECK','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeHistList' AND A.grid_obj_id = 'gridbox') ,'seqNo','0020','60','cntr','center','int','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeHistList' AND A.grid_obj_id = 'gridbox') ,'UPDTIME','0030','80','ro','center','str','false','LABEL','changeDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeHistList' AND A.grid_obj_id = 'gridbox') ,'CHANGEPOINTDESC','0040','100','ro','left','str','false','LABEL','changePointDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeHistList' AND A.grid_obj_id = 'gridbox') ,'BEFOREVALUE','0050','100','ro','center','str','false','LABEL','beforeChange','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeHistList' AND A.grid_obj_id = 'gridbox') ,'AFTERVALUE','0060','100','ro','center','str','false','LABEL','afterChange','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrDtChangeHistList' AND A.grid_obj_id = 'gridbox') ,'DATACHANGELOGDTLID','0070','80','ro','center','str','true','LABEL','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrAudTrailList' AND A.grid_obj_id = 'gridbox') ,'CHANGEREASON','0090','150','ro','left','str','false','LABEL','changeReason','N'); 


/*2019-12-20 KAC 운영 반영*/
/*2020-01-22 KAC 운영 반영*/

/*2019-12-24 차한결 */
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='kacBdEquipList' AND A.grid_obj_id = 'gridbox') ,'IsDelCheck','0010','60','ch','center','ch','true','LABEL','ISDELCHECK','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='kacBdEquipList' AND A.grid_obj_id = 'gridbox') ,'seqNo','0020','60','cntr','center','int','false','LABEL','seqNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='kacBdEquipList' AND A.grid_obj_id = 'gridbox') ,'EQUIPNO','0030','100','ro','center','str','false','LABEL','equipNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='kacBdEquipList' AND A.grid_obj_id = 'gridbox') ,'EQLOCDESC','0040','700','ro','left','str','false','LABEL','location','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='kacBdEquipList' AND A.grid_obj_id = 'gridbox') ,'EQUIPDESC','0050','180','ro','left','str','false','LABEL','equipName','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='kacBdEquipList' AND A.grid_obj_id = 'gridbox') ,'BDEQUIPID','0060','60','ro','left','str','true','LABEL','','Y'); 

 
