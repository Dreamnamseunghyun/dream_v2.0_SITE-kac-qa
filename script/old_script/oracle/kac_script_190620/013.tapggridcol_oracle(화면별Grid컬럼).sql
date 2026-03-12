---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-03-23 KAC 차한결 최초 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/** 2018-03-26 KAC 장효성 추가*/
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPmMstrList' AND A.grid_obj_id = 'gridbox') ,'AIRPORTDESC','0025','150','ro','left','str','false','LABEL','airport','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPmMstrList' AND A.grid_obj_id = 'gridbox') ,'EQLOCDESC','0027','350','ro','left','str','false','LABEL','eqLocDesc','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiDInsList' AND A.grid_obj_id = 'gridbox') ,'AIRPORTDESC','025','150','ro','left','str','false','LABEL','airport','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiDInsList' AND A.grid_obj_id = 'gridbox') ,'EQLOCDESC','027','350','ro','left','str','false','LABEL','eqLocDesc','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workCalPmDInsMonthList' AND A.grid_obj_id = 'gridbox') ,'AIRPORTDESC','0003','150','ro','left','str','false','LABEL','airport','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workCalPmDInsMonthList' AND A.grid_obj_id = 'gridbox') ,'EQLOCDESC','00035','350','ro','left','str','false','LABEL','eqLocDesc','N');

/** 2018-03-27 KAC 장효성 추가*/
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workMngErList' AND A.grid_obj_id = 'gridbox') ,'APLOCDESC','35','150','ro','left','str','false','LABEL','airport','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workMngErList' AND A.grid_obj_id = 'gridbox') ,'TEAMDESC','37','150','ro','left','str','false','LABEL','team','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workMngBestList' AND A.grid_obj_id = 'gridbox') ,'APLOCDESC','35','150','ro','left','str','false','LABEL','airport','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workMngBestList' AND A.grid_obj_id = 'gridbox') ,'TEAMDESC','37','150','ro','left','str','false','LABEL','team','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workMngFieldList' AND A.grid_obj_id = 'gridbox') ,'APLOCDESC','35','150','ro','left','str','false','LABEL','airport','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workMngFieldList' AND A.grid_obj_id = 'gridbox') ,'TEAMDESC','37','150','ro','left','str','false','LABEL','team','N');

/** 2018-03-27 김영완 KAC */
DELETE TAPGGRIDCOL
WHERE pggrid_id = (SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqLocList' AND A.grid_obj_id = 'gridbox');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqLocList' AND a.grid_obj_id = 'gridbox') ,'ISDELCHECK','0010','60','ch','center','ch','false','LABEL','ISDELCHECK','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maEqLocList' and a.grid_obj_id = 'gridbox') ,'SEQNO','0020','60','cntr','center','na','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maEqLocList' and a.grid_obj_id = 'gridbox') ,'EQLOCDESC','0030','500','tree','left','na','false','LABEL','eqLocName','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maEqLocList' and a.grid_obj_id = 'gridbox') ,'PEQLOCID','0040','60','ro','left','na','true','LABEL','pEqLocId','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maEqLocList' and a.grid_obj_id = 'gridbox') ,'EQLOCID','0050','60','ro','left','na','true','LABEL','eqLocId','Y'); 

DELETE TAPGGRIDCOL
WHERE pggrid_id = (SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqCatalogList' AND A.grid_obj_id = 'gridbox');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqCatalogList' AND a.grid_obj_id = 'gridbox') ,'ISDELCHECK','0010','60','ch','center','ch','false','LABEL','ISDELCHECK','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maEqCatalogList' and a.grid_obj_id = 'gridbox') ,'SEQNO','0020','60','cntr','center','na','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maEqCatalogList' and a.grid_obj_id = 'gridbox') ,'EQCTGDESC','0030','500','tree','left','na','false','LABEL','ctgName','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maEqCatalogList' and a.grid_obj_id = 'gridbox') ,'PEQCTGID','0040','60','ro','left','na','true','LABEL','pEqCtgId','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maEqCatalogList' and a.grid_obj_id = 'gridbox') ,'EQCTGID','0050','60','ro','left','na','true','LABEL','eqCtgId','Y'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-02 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/** 2018-04-06 김영완 KAC */
update TAPGGRIDCOL set hidden = 'true' where 1=1 and pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='lovEduTrainRecordList' AND a.grid_obj_id = 'workgridbox') and column_id = 'WORKTIME';
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='lovEduTrainRecordList' AND a.grid_obj_id = 'workgridbox') ,'WORKDATE','0065','100','ro','center','str','false','LABEL','workStartEndDate','N');

/** 2018-04-09 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduCertList' AND a.grid_obj_id = 'gridbox') ,'CERTEQPARENT','0032','150','ro','left','str','false','LABEL','certEqParent','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduCertList' AND a.grid_obj_id = 'gridbox') ,'CERTEQNUM','0033','60','ro','left','str','false','LABEL','certEqNum','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduCertList' AND a.grid_obj_id = 'gridbox') ,'CERTEQDESC','0034','150','ro','left','str','false','LABEL','certEqDesc','N'); 

/** 2018-04-10 김영완 KAC */
DELETE TAPGGRIDCOL
WHERE 1=1
AND pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngProfList' AND a.grid_obj_id = 'gridbox');

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngProfList' AND a.grid_obj_id = 'gridbox') ,'ISDELCHECK','0010','60','ch','center','ch','false','LABEL','ISDELCHECK','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngProfList' AND a.grid_obj_id = 'gridbox') ,'SEQNO','0020','60','cntr','center','int','false','LABEL','seqNo','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngProfList' AND a.grid_obj_id = 'gridbox') ,'EMPNAME','0030','150','ro','center','str','false','LABEL','name','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngProfList' AND a.grid_obj_id = 'gridbox') ,'EDUDEPTDESC','0040','200','ro','left','str','false','LABEL','eduDept','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngProfList' AND a.grid_obj_id = 'gridbox') ,'ISCHARGE','0050','100','ro','center','str','false','LABEL','chargeProf','N');  
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngProfList' AND a.grid_obj_id = 'gridbox') ,'EDUPROFID','0060','60','ro','left','str','true','','','Y');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-10 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-04-13 김영완 KAC */
UPDATE
      TAPGGRIDCOL
SET
      key_no = 'yearNo'
WHERE 1=1
AND   column_id = 'frequence'
AND   pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name LIKE 'assetAirportList'))
;
UPDATE
      TAPGGRIDCOL
SET
      key_no = 'airPortCode'
WHERE 1=1
AND   column_id = 'ICAO'
AND   pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name LIKE 'assetAirportList'))
;

/** 2018-04-17 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maReportList' AND a.grid_obj_id = 'gridbox') ,'SEQNO','0010','80','cntr','center','int','false','LABEL','seqNo','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maReportList' AND a.grid_obj_id = 'gridbox') ,'DESCRIPTION','0020','700','ro','center','str','false','LABEL','reportName','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maReportList' AND a.grid_obj_id = 'gridbox') ,'ISUSE','0030','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maReportList' AND a.grid_obj_id = 'gridbox') ,'PARAM1','0040','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maReportList' AND a.grid_obj_id = 'gridbox') ,'PARAM2','0050','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maReportList' AND a.grid_obj_id = 'gridbox') ,'PARAM3','0060','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maReportList' AND a.grid_obj_id = 'gridbox') ,'REPORTFILE','0070','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maReportList' AND a.grid_obj_id = 'gridbox') ,'REPORTID','0080','60','ro','left','str','true','','','Y');

/** 2018-04-17 차한결 KAC */
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='lovEduTrainRecordList' AND A.grid_obj_id = 'gridbox') ,'EQLOCID','0060','60','ro','left','str','TRUE','','','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='lovEduTrainRecordList' AND A.grid_obj_id = 'gridbox') ,'EQLOCDESC','0070','60','ro','left','str','TRUE','','','N');
 
/** 2018-04-18 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngProfList' AND a.grid_obj_id = 'gridbox') ,'OCCAFFIL','0042','80','ro','center','str','false','LABEL','occAffil','N');  
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngProfList' AND a.grid_obj_id = 'gridbox') ,'OCCGROUP','0043','80','ro','center','str','false','LABEL','occGroup','N');  
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngProfList' AND a.grid_obj_id = 'gridbox') ,'POSITION','0044','80','ro','center','str','false','LABEL','grade','N');  
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngProfList' AND a.grid_obj_id = 'gridbox') ,'EDUFIELD','0045','80','ro','center','str','false','LABEL','eduField','N');  
/** 2018-04-19 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='lovEmpAcList' AND a.grid_obj_id = 'gridbox') ,'OCC_AFFIL','0100','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='lovEmpAcList' AND a.grid_obj_id = 'gridbox') ,'OCC_GROUP','0110','60','ro','left','str','true','','','Y');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-19 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-04-23 김영완 KAC */
UPDATE TAPGGRIDCOL
SET ord_no = '0040'
WHERE pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='lovEmpAcList' AND a.grid_obj_id = 'gridbox')
AND column_id = 'dept_Id'
;
UPDATE TAPGGRIDCOL
SET ord_no = '0050'
WHERE pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='lovEmpAcList' AND a.grid_obj_id = 'gridbox')
AND column_id = 'deptDesc'
;
UPDATE TAPGGRIDCOL
SET ord_no = '0055'
WHERE pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='lovEmpAcList' AND a.grid_obj_id = 'gridbox')
AND column_id = 'grade'
;
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='lovEmpAcList' AND a.grid_obj_id = 'gridbox') ,'POSITION','0060','100','ro','center','str','false','LABEL','empGrade','N');  

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngTchList' AND a.grid_obj_id = 'gridbox') ,'GRADE','0045','80','ro','center','str','false','LABEL','grade','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngTchList' AND a.grid_obj_id = 'gridbox') ,'POSITION','0046','80','ro','center','str','false','LABEL','empGrade','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngTchList' AND a.grid_obj_id = 'gridbox') ,'OCCAFFIL','0047','80','ro','center','str','false','LABEL','occAffil','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngTchList' AND a.grid_obj_id = 'gridbox') ,'OCCGROUP','0048','80','ro','center','str','false','LABEL','occGroup','N'); 

/** 2018-04-24 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngPastList' AND a.grid_obj_id = 'gridbox') ,'ISDELCHECK','0010','60','ch','center','ch','false','LABEL','ISDELCHECK','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngPastList' AND a.grid_obj_id = 'gridbox') ,'SEQNO','0020','60','cntr','center','int','false','LABEL','seqNo','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngPastList' AND a.grid_obj_id = 'gridbox') ,'DEPTDESC','0025','200','ro','left','str','false','LABEL','dept','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngPastList' AND a.grid_obj_id = 'gridbox') ,'EMPNAME','0030','100','ro','center','str','false','LABEL','name','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngPastList' AND a.grid_obj_id = 'gridbox') ,'DESCRIPTION','0040','300','ro','left','str','false','LABEL','pastHist','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngPastList' AND a.grid_obj_id = 'gridbox') ,'WORKSTARTDATE','0050','80','ro','center','str','false','LABEL','workStartDate','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngPastList' AND a.grid_obj_id = 'gridbox') ,'WORKENDDATE','0060','80','ro','center','str','false','LABEL','workEndDate','N');  
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngPastList' AND a.grid_obj_id = 'gridbox') ,'WORKDATE','0070','60','ro','center','str','false','LABEL','workStartEndDate','N');  
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngPastList' AND a.grid_obj_id = 'gridbox') ,'WORKTIME','0080','60','ro','center','str','false','LABEL','eduWorkTime','N');  
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngPastList' AND a.grid_obj_id = 'gridbox') ,'EQCTGDESC','0090','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngPastList' AND a.grid_obj_id = 'gridbox') ,'EQCTGFULLDESC','0100','300','ro','center','str','false','LABEL','eqCtgDesc','N');  
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngPastList' AND a.grid_obj_id = 'gridbox') ,'EQCTGID','0110','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngPastList' AND a.grid_obj_id = 'gridbox') ,'EMPID','0120','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngPastList' AND a.grid_obj_id = 'gridbox') ,'WORKHISTTIMEID','0130','60','ro','left','str','true','','','Y');

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngTchCertList' and a.grid_obj_id = 'gridbox') ,'ISDELCHECK','0010','60','ch','center','ch','false','LABEL','ISDELCHECK','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngTchCertList' and a.grid_obj_id = 'gridbox') ,'SEQNO','0020','60','cntr','center','int','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngTchCertList' AND A.grid_obj_id = 'gridbox') ,'DEPTDESC','0030','100','ro','left','str','false','LABEL','dept','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngTchCertList' AND A.grid_obj_id = 'gridbox') ,'EMPNAME','0040','70','ro','center','str','false','LABEL','name','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngTchCertList' and a.grid_obj_id = 'gridbox') ,'EDUCERTDESC','0050','150','ro','left','str','false','LABEL','certifiDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngTchCertList' and a.grid_obj_id = 'gridbox') ,'EDUUSRCERTTYPEDESC','0060','100','ro','center','str','false','LABEL','certType','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngTchCertList' and a.grid_obj_id = 'gridbox') ,'EDUUSRCERTSTATUSDESC','0070','100','ro','center','str','false','LABEL','empCertStatus','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngTchCertList' and a.grid_obj_id = 'gridbox') ,'ISSUEAUTH','0080','100','ro','left','str','false','LABEL','issueOrg','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngTchCertList' and a.grid_obj_id = 'gridbox') ,'ISSUEDATE','0090','100','ro','center','str','false','LABEL','acqDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngTchCertList' and a.grid_obj_id = 'gridbox') ,'EXPDATE','0100','100','ro','center','str','false','LABEL','validDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngTchCertList' and a.grid_obj_id = 'gridbox') ,'EMPID','0110','100','ro','left','str','true','','','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngTchCertList' and a.grid_obj_id = 'gridbox') ,'EDUCERTID','0120','100','ro','left','str','true','','','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngTchCertList' and a.grid_obj_id = 'gridbox') ,'EDUUSRCERTTYPE','0130','100','ro','left','str','true','','','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngTchCertList' and a.grid_obj_id = 'gridbox') ,'EDUUSRCERTSTATUS','0140','100','ro','left','str','true','','','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngTchCertList' and a.grid_obj_id = 'gridbox') ,'EDUUSRCERTID','0150','100','ro','left','str','true','','','N'); 

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngToolList' and a.grid_obj_id = 'gridbox') ,'ISDELCHECK','0010','60','ch','center','ch','false','LABEL','ISDELCHECK','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngToolList' and a.grid_obj_id = 'gridbox') ,'SEQNO','0020','60','cntr','center','int','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngToolList' AND A.grid_obj_id = 'gridbox') ,'TOOLDESC','0030','250','ro','left','str','false','LABEL','toolDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngToolList' AND A.grid_obj_id = 'gridbox') ,'TOOLTYPEDESC','0040','150','ro','left','str','false','LABEL','separation','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngToolList' and a.grid_obj_id = 'gridbox') ,'AIRPORT','0050','400','ro','left','str','false','LABEL','targetAirport','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngToolList' and a.grid_obj_id = 'gridbox') ,'TOOLTYPE','0060','100','ro','left','str','true','','','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngToolList' and a.grid_obj_id = 'gridbox') ,'EDUTOOLID','0070','100','ro','left','str','true','','','N'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-05-02 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduUserPlanList' AND a.grid_obj_id = 'gridbox') ,'eduCrslstTypeDesc','0065','90','ro','center','str','false','LABEL','eduCrsType','N'); 

/** 2018-05-03 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngCourseList' AND a.grid_obj_id = 'gridbox') ,'ORDNO','0055','60','ro','center','str','false','LABEL','align','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngCourseList' AND a.grid_obj_id = 'gridbox') ,'EDUCERTNO','0056','80','ro','center','str','false','LABEL','cert_no','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngCourseList' AND a.grid_obj_id = 'gridbox') ,'EDUCERTDESC','0057','150','ro','left','str','false','LABEL','certifiDesc','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngCourseList' AND a.grid_obj_id = 'gridbox') ,'EDUCERTID','0058','60','ro','left','str','true','','','Y'); 

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngTchList' AND a.grid_obj_id = 'gridbox') ,'EDUCERTNO','0042','80','ro','center','str','false','LABEL','cert_no','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngTchList' AND a.grid_obj_id = 'gridbox') ,'EDUCERTDESC','0043','150','ro','left','str','false','LABEL','certifiDesc','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngTchList' AND a.grid_obj_id = 'gridbox') ,'EDUCERTID','0055','60','ro','left','str','true','','','Y'); 

/** 2018-05-08 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngTchList' AND a.grid_obj_id = 'gridbox') ,'TCHTYPEDESC','0041','100','ro','center','str','false','LABEL','tchTypeDesc','N');

/** 2018-05-15 김영완 KAC */
UPDATE
      TAPGGRIDCOL
SET   
      hidden = 'true'
      ,system_col = 'Y'
WHERE 1=1
AND   pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'eduCourseList'))
AND   column_id IN ('REVISIONSTATUS', 'ISLASTVERSION')
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-17 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/** 2018-05-18 김영완 KAC */
UPDATE
      TAPGGRIDCOL
SET
      ord_no = '0100'
WHERE 1=1 
AND   pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngCourseList' AND a.grid_obj_id = 'gridbox')
AND   column_id = 'COURSELISTID'
;
UPDATE
      TAPGGRIDCOL
SET
      ord_no = '0090'
WHERE 1=1 
AND   pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngCourseList' AND a.grid_obj_id = 'gridbox')
AND   column_id = 'EDUCERTID'
;
UPDATE
      TAPGGRIDCOL
SET
      ord_no = '0060'
WHERE 1=1 
AND   pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngCourseList' AND a.grid_obj_id = 'gridbox')
AND   column_id = 'EDUCERTDESC'
;
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngCourseList' AND a.grid_obj_id = 'gridbox') ,'CERTEQDESC','0058','200','ro','left','str','false','LABEL','certEqDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngCourseList' AND a.grid_obj_id = 'gridbox') ,'REMARK','0070','200','ro','left','str','false','LABEL','remark','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngCourseList' AND a.grid_obj_id = 'gridbox') ,'COURSECOMMENT','0080','200','ro','left','str','false','LABEL','courseComment','N'); 

/** 2018-05-23 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngEqTypeList' AND a.grid_obj_id = 'gridbox') ,'ISDELCHECK','0010','60','ch','center','ch','false','LABEL','ISDELCHECK','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngEqTypeList' AND a.grid_obj_id = 'gridbox') ,'SEQNO','0020','60','cntr','center','int','false','LABEL','seqNo','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngEqTypeList' AND a.grid_obj_id = 'gridbox') ,'EDUEQTYPENO','0030','100','ro','left','str','false','LABEL','eduEqTypeNo','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngEqTypeList' AND a.grid_obj_id = 'gridbox') ,'EDUEQTYPEDESC','0040','300','ro','left','str','false','LABEL','eduEqTypeDesc','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngEqTypeList' AND a.grid_obj_id = 'gridbox') ,'ISUSE','0050','80','ro','center','str','false','LABEL','isUse','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngEqTypeList' AND a.grid_obj_id = 'gridbox') ,'EDUEQTYPEID','0060','60','ro','left','str','true','','','Y');

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='lovEduMngEqTypeList' AND a.grid_obj_id = 'gridbox') ,'EDUEQTYPENO','0010','100','ro','left','str','false','LABEL','eduEqTypeNo','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='lovEduMngEqTypeList' AND a.grid_obj_id = 'gridbox') ,'EDUEQTYPEDESC','0020','200','ro','left','str','false','LABEL','eduEqTypeDesc','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='lovEduMngEqTypeList' AND a.grid_obj_id = 'gridbox') ,'ISUSE','0030','70','ro','left','str','false','LABEL','isUse','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='lovEduMngEqTypeList' AND a.grid_obj_id = 'gridbox') ,'EDUEQTYPEID','0040','60','ro','left','str','true','','','Y'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-23 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------   
/** 2018-05-25 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngStopCertList' AND a.grid_obj_id = 'gridbox') ,'ISDELCHECK','0010','60','ch','center','ch','true','LABEL','ISDELCHECK','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngStopCertList' and a.grid_obj_id = 'gridbox') ,'SEQNO','0020','60','cntr','center','int','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngStopCertList' AND A.grid_obj_id = 'gridbox') ,'DEPTDESC','0030','100','ro','left','str','false','LABEL','dept','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngStopCertList' AND A.grid_obj_id = 'gridbox') ,'EMPNAME','0040','70','ro','center','str','false','LABEL','name','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngStopCertList' and a.grid_obj_id = 'gridbox') ,'EDUCERTDESC','0050','150','ro','left','str','false','LABEL','certifiDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngStopCertList' and a.grid_obj_id = 'gridbox') ,'EDUUSRCERTTYPEDESC','0060','100','ro','center','str','false','LABEL','certType','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngStopCertList' and a.grid_obj_id = 'gridbox') ,'EDUUSRCERTSTATUSDESC','0070','100','ro','center','str','false','LABEL','empCertStatus','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngStopCertList' and a.grid_obj_id = 'gridbox') ,'ISSUEAUTH','0080','100','ro','left','str','false','LABEL','issueOrg','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngStopCertList' and a.grid_obj_id = 'gridbox') ,'ISSUEDATE','0090','100','ro','center','str','false','LABEL','acqDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngStopCertList' and a.grid_obj_id = 'gridbox') ,'EXPDATE','0100','100','ro','center','str','false','LABEL','validDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngStopCertList' and a.grid_obj_id = 'gridbox') ,'EMPID','0110','100','ro','left','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngStopCertList' and a.grid_obj_id = 'gridbox') ,'EDUCERTID','0120','100','ro','left','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngStopCertList' and a.grid_obj_id = 'gridbox') ,'EDUUSRCERTTYPE','0130','100','ro','left','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngStopCertList' and a.grid_obj_id = 'gridbox') ,'EDUUSRCERTSTATUS','0140','100','ro','left','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='eduMngStopCertList' and a.grid_obj_id = 'gridbox') ,'EDUUSRCERTID','0150','100','ro','left','str','true','','','Y'); 

UPDATE
      TAPGGRIDCOL
SET
      hidden = 'true'              
WHERE 1=1
AND pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduCertList' AND a.grid_obj_id = 'gridbox')
AND column_id = 'CERTEQPARENT'
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-29 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------  
/** 2018-05-28 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanCourseList' AND a.grid_obj_id = 'gridbox') ,'ISDELCHECK','0010','60','ch','center','ch','true','LABEL','ISDELCHECK','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanCourseList' AND a.grid_obj_id = 'gridbox') ,'SEQNO','0020','60','cntr','center','int','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduYearPlanCourseList' AND A.grid_obj_id = 'gridbox') ,'EDUCRSLSTDESC','0030','150','ro','left','str','false','LABEL','eduTrain','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduYearPlanCourseList' AND A.grid_obj_id = 'gridbox') ,'EDUCRSTYPEDESC','0040','80','ro','center','str','false','LABEL','eduCrsType','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanCourseList' AND a.grid_obj_id = 'gridbox') ,'EDUCOURSEDESC','0050','250','ro','left','str','false','LABEL','courseDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanCourseList' AND a.grid_obj_id = 'gridbox') ,'EDUCOURSETIME','0060','80','ro','center','str','false','LABEL','eduTotalTime','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanCourseList' AND a.grid_obj_id = 'gridbox') ,'REMARK','0065','200','ro','left','str','false','LABEL','remark','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanCourseList' AND a.grid_obj_id = 'gridbox') ,'EDUCOURSELISTID','0070','60','ro','center','str','true','','','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanCourseList' AND a.grid_obj_id = 'gridbox') ,'EDUCRSLSTID','0080','60','ro','center','str','true','','','N'); 

/** 2018-05-29 김영완 KAC */
DELETE
      TAPGGRIDCOL
WHERE 1=1
AND   pggrid_id = (SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduYearPlanCrsList' AND A.grid_obj_id = 'gridbox')
;
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanCrsList' AND a.grid_obj_id = 'gridbox') ,'isDelCheck','0010','60','ch','center','ch','true','LABEL','ISDELCHECK','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanCrsList' AND a.grid_obj_id = 'gridbox') ,'seqNo','0020','60','cntr','center','int','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduYearPlanCrsList' AND A.grid_obj_id = 'gridbox') ,'eduCrslstNo','0030','100','ro','left','str','false','LABEL','trainCourse','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduYearPlanCrsList' AND A.grid_obj_id = 'gridbox') ,'eduCrslstDesc','0040','250','ro','left','str','false','LABEL','trainDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanCrsList' AND a.grid_obj_id = 'gridbox') ,'eduCrslstTypeDesc','0050','100','ro','center','str','false','LABEL','eduCrsType','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanCrsList' AND a.grid_obj_id = 'gridbox') ,'assignTime','0060','100','ro','center','str','false','LABEL','period','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanCrsList' AND a.grid_obj_id = 'gridbox') ,'eduInst','0070','150','ro','left','str','false','LABEL','trainAgency','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanCrsList' AND a.grid_obj_id = 'gridbox') ,'REMARK','0080','200','ro','left','str','false','LABEL','remark','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanCrsList' AND a.grid_obj_id = 'gridbox') ,'eduCrslstId','0090','60','ro','center','str','true','','','N'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanTargetList' AND a.grid_obj_id = 'gridbox') ,'isDelCheck','0010','60','ch','center','ch','false','LABEL','ISDELCHECK','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanTargetList' AND a.grid_obj_id = 'gridbox') ,'seqNo','0020','60','cntr','center','int','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduYearPlanTargetList' AND A.grid_obj_id = 'gridbox') ,'eduCrslstDesc','0030','250','ro','left','str','false','LABEL','trainDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduYearPlanTargetList' AND A.grid_obj_id = 'gridbox') ,'eduCrslstTypeDesc','0035','100','ro','left','str','false','LABEL','eduCrsType','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduYearPlanTargetList' AND A.grid_obj_id = 'gridbox') ,'eduTarget','0040','150','ro','left','str','false','LABEL','eduTarget','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanTargetList' AND a.grid_obj_id = 'gridbox') ,'eduNumPeople','0050','100','ro','center','str','false','LABEL','eduNumPeople','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanTargetList' AND a.grid_obj_id = 'gridbox') ,'eduNumTime','0060','100','ro','center','str','false','LABEL','eduNumTime','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanTargetList' AND a.grid_obj_id = 'gridbox') ,'REMARK','0070','200','ro','left','str','false','LABEL','remark','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanTargetList' AND a.grid_obj_id = 'gridbox') ,'eduYearPlanId','0080','60','ro','center','str','true','','','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanTargetList' AND a.grid_obj_id = 'gridbox') ,'eduYearPlanTargetId','0090','60','ro','center','str','true','','','N'); 

/** 2018-05-30 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanTargetSpList' AND a.grid_obj_id = 'gridbox') ,'isDelCheck','0010','60','ch','center','ch','true','LABEL','ISDELCHECK','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanTargetSpList' AND a.grid_obj_id = 'gridbox') ,'seqNo','0020','60','cntr','center','int','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduYearPlanTargetSpList' AND A.grid_obj_id = 'gridbox') ,'deptDesc','0030','150','ro','left','str','false','LABEL','gisaDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduYearPlanTargetSpList' AND A.grid_obj_id = 'gridbox') ,'eduCrslstDesc','0040','200','ro','left','str','false','LABEL','eduCrsType','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduYearPlanTargetSpList' AND A.grid_obj_id = 'gridbox') ,'eduEmpName','0050','80','ro','center','str','false','LABEL','eduTarget','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanTargetSpList' AND a.grid_obj_id = 'gridbox') ,'eduStartDate','0060','90','ro','center','str','false','LABEL','eduStartDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanTargetSpList' AND a.grid_obj_id = 'gridbox') ,'eduEndDate','0070','90','ro','center','str','false','LABEL','eduEndDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanTargetSpList' AND a.grid_obj_id = 'gridbox') ,'eduTotalTime','0070','90','ro','center','str','false','LABEL','eduTotalTime','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanTargetSpList' AND a.grid_obj_id = 'gridbox') ,'eduTchList','0080','150','ro','center','str','false','LABEL','eduTch','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanTargetSpList' AND a.grid_obj_id = 'gridbox') ,'REMARK','0090','250','ro','left','str','false','LABEL','remark','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanTargetSpList' AND a.grid_obj_id = 'gridbox') ,'eduSpecialId','0100','60','ro','center','str','true','','','N'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-31 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-05-31 김영완 KAC */
DELETE TAPGGRIDCOL
WHERE pggrid_id = (SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduYearPlanHdrList' AND A.grid_obj_id = 'gridbox');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanHdrList' AND a.grid_obj_id = 'gridbox') ,'ISDELCHECK','0010','60','ch','center','ch','false','LABEL','ISDELCHECK','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanHdrList' AND a.grid_obj_id = 'gridbox') ,'SEQNO','0020','60','cntr','center','na','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanHdrList' AND a.grid_obj_id = 'gridbox') ,'YEAR','0030','100','ro','left','na','false','LABEL','year','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanHdrList' AND a.grid_obj_id = 'gridbox') ,'TiTLE','0040','250','ro','left','na','false','LABEL','title','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduYearPlanHdrList' AND a.grid_obj_id = 'gridbox') ,'REMARK','0050','300','ro','left','na','false','LABEL','remark','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduYearPlanHdrList' AND A.grid_obj_id = 'gridbox') ,'EDUID','0060','60','ro','left','str','true','','','Y');

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='eduMngProfList' AND a.grid_obj_id = 'gridbox') ,'RESPWORK','0055','300','ro','left','str','false','LABEL','respWork','N');  

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='lovEduMngEqTypeList' AND a.grid_obj_id = 'gridbox') ,'EDUPRINTDESC','0025','200','ro','left','str','false','LABEL','tchPrintDesc','N');

/** 2018-05-31 차한결 KAC */
DELETE FROM TAPGGRIDCOL z
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maPmMstrPointList')
AND column_id = 'LASTPMRESULT'

/** 2018-06-01 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='workPmListFInfoList' AND a.grid_obj_id = 'gridbox') ,'revisionHistId','0155','100','ro','left','na','false','LABEL','revNo','N'); 

/** 2018-06-05 김영완 KAC */
UPDATE 
      TAPGGRIDCOL
SET
      hidden = 'true'
WHERE 1=1
AND   pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'maEqMstrList'))
AND   column_id IN ('revisionStatus', 'isLastVersion')
;

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
SELECT
      sqaPGGRIDCOL_ID.NEXTVAL AS PGGRIDCOL_ID
      ,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqItMstrList' AND a.grid_obj_id = 'gridbox') AS pggrid_id
      ,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col
FROM  TAPGGRIDCOL
WHERE 1=1
AND   pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'maEqUtilityMstrList'))
;

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
SELECT
      sqaPGGRIDCOL_ID.NEXTVAL AS PGGRIDCOL_ID
      ,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqItDocLibList' AND a.grid_obj_id = 'gridbox') AS pggrid_id
      ,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col
FROM  TAPGGRIDCOL
WHERE 1=1
AND   pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'maEqUtilityDocLibList'))
;

UPDATE
      TAPGGRIDCOL
SET
      width = TO_NUMBER(width) + 150
WHERE 1=1 
AND   pggrid_id  = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'maEqItMstrList'))
AND   column_id IN ('EQLOCDESC', 'EQCTGDESC')
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-07 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-08 김영완 KAC */
DELETE 
      TAPGGRIDCOL 
WHERE 1=1
AND   pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'origridbox')
;
DELETE 
      TAPGGRIDCOL 
WHERE 1=1
AND   pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'copygridbox')
;
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'origridbox') ,'ISDELCHECK','0010','60','ch','center','ch','false','LABEL','ISDELCHECK','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'origridbox') ,'SEQNO','0020','60','cntr','center','int','false','LABEL','seqNo','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'origridbox') ,'oriTableDesc','0030','150','ro','left','str','false','LABEL','practiceDesc','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'origridbox') ,'year','0040','100','ro','center','str','false','LABEL','year','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'origridbox') ,'dataCnt','0050','100','ro','center','str','false','LABEL','dataCnt','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'origridbox') ,'oriTableName','0060','150','ro','left','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrMngPtList' AND A.grid_obj_id = 'origridbox') ,'oriTableType','0070','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrMngPtList' AND A.grid_obj_id = 'origridbox') ,'oriTableId','0080','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'copygridbox') ,'ISDELCHECK','0010','60','ch','center','ch','false','LABEL','ISDELCHECK','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'copygridbox') ,'SEQNO','0020','60','cntr','center','int','false','LABEL','seqNo','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'copygridbox') ,'copyTableDesc','0030','150','ro','left','str','false','LABEL','practiceDesc','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'copygridbox') ,'year','0040','100','ro','center','str','false','LABEL','year','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'copygridbox') ,'dataCnt','0050','100','ro','center','str','false','LABEL','dataCnt','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'copygridbox') ,'copyTableName','0040','150','ro','left','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrMngPtList' AND A.grid_obj_id = 'copygridbox') ,'copyTableType','0060','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrMngPtList' AND A.grid_obj_id = 'copygridbox') ,'copyTableVersion','0070','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrMngPtList' AND A.grid_obj_id = 'copygridbox') ,'copyTableId','0080','60','ro','left','str','true','','','Y');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-11 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-12 김영완 KAC */
DELETE 
      TAPGGRIDCOL 
WHERE 1=1
AND   pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'copygridbox')
;
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'copygridbox') ,'ISDELCHECK','0010','60','ch','center','ch','false','LABEL','ISDELCHECK','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'copygridbox') ,'SEQNO','0020','60','cntr','center','int','false','LABEL','seqNo','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'copygridbox') ,'copyTableTypeDesc','0030','150','ro','left','str','false','LABEL','practiceDesc','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'copygridbox') ,'dataCnt','0040','100','ro','center','str','false','LABEL','dataCnt','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'copygridbox') ,'remark','0050','300','ro','center','str','false','LABEL','remark','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'copygridbox') ,'copyTableName','0060','150','ro','left','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrMngPtList' AND A.grid_obj_id = 'copygridbox') ,'copyTableType','0070','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrMngPtList' AND A.grid_obj_id = 'copygridbox') ,'copyTableVersion','0080','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrMngPtList' AND A.grid_obj_id = 'copygridbox') ,'copyTableId','0090','60','ro','left','str','true','','','Y');
DELETE 
      TAPGGRIDCOL 
WHERE 1=1
AND   pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'origridbox')
;
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'origridbox') ,'ISDELCHECK','0010','60','ch','center','ch','false','LABEL','ISDELCHECK','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'origridbox') ,'SEQNO','0020','60','cntr','center','int','false','LABEL','seqNo','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'origridbox') ,'oriTableTypeDesc','0030','150','ro','left','str','false','LABEL','practiceDesc','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'origridbox') ,'yyyy','0040','100','ro','center','str','false','LABEL','yyyy','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'origridbox') ,'dataCnt','0050','100','ro','center','str','false','LABEL','dataCnt','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='mgrMngPtList' AND a.grid_obj_id = 'origridbox') ,'oriTableName','0060','60','ro','left','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrMngPtList' AND A.grid_obj_id = 'origridbox') ,'oriTableDesc','0070','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrMngPtList' AND A.grid_obj_id = 'origridbox') ,'oriTableType','0080','60','ro','left','str','true','','','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrMngPtList' AND A.grid_obj_id = 'origridbox') ,'oriTableId','0090','60','ro','left','str','true','','','Y');

/** 2018-06-13 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
SELECT
      sqaPGGRIDCOL_ID.NEXTVAL AS PGGRIDCOL_ID
      ,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='workPmiPastDInsList' AND a.grid_obj_id = 'gridbox') AS pggrid_id
      ,column_id
      ,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col 
FROM  TAPGGRIDCOL
WHERE pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='workPmiDInsList' AND a.grid_obj_id = 'gridbox')
;
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
SELECT
      sqaPGGRIDCOL_ID.NEXTVAL AS PGGRIDCOL_ID
      ,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='workPmiPastDInsPointList' AND a.grid_obj_id = 'gridbox') AS pggrid_id
      ,column_id
      ,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col 
FROM  TAPGGRIDCOL
WHERE pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='workPmiDInsPointList' AND a.grid_obj_id = 'gridbox')
;

/** 2018-06-14 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
SELECT
      sqaPGGRIDCOL_ID.NEXTVAL AS PGGRIDCOL_ID
      ,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='workCalPmPastDInsMonthList' AND a.grid_obj_id = 'gridbox') AS pggrid_id
      ,column_id
      ,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col 
FROM  TAPGGRIDCOL
WHERE pggrid_id = (SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='workCalPmDInsMonthList' AND a.grid_obj_id = 'gridbox')
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-19 김영완 KAC */
UPDATE
      TAPGGRIDCOL
SET   
      hidden = 'true'
      ,system_col = 'Y'
WHERE 1=1
AND   pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'eduCourseEqList'))
AND   key_no = 'eqCtg2'
;
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduCourseEqList' AND A.grid_obj_id = 'gridbox') ,'lvl4desc','0230','200','ro','left','str','false','LABEL','eqCtg','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduCourseEqList' AND A.grid_obj_id = 'gridbox') ,'lvl5desc','0231','200','ro','left','str','false','LABEL','maker','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduCourseEqList' AND A.grid_obj_id = 'gridbox') ,'lvl6desc','0232','200','ro','left','str','false','LABEL','model','N');

UPDATE
      TAPGGRIDCOL
SET   
      Key_no = 'empGrade'
WHERE 1=1
AND   pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'eduMngTchList'))
AND   column_id = 'GRADE'
;
UPDATE
      TAPGGRIDCOL
SET   
      Key_no = 'grade'
WHERE 1=1
AND   pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'eduMngTchList'))
AND   column_id = 'POSITION'
;

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngTchList' AND A.grid_obj_id = 'gridbox') ,'eduEqTypeDesc','0053','150','ro','left','str','false','LABEL','eduEqTypeDesc','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngTchList' AND A.grid_obj_id = 'gridbox') ,'eduEqTypePrintDesc','0054','150','ro','left','str','false','LABEL','tchPrintDesc','N');

UPDATE
      TAPGGRIDCOL
SET
      key_no = 'eduToolDesc'      
WHERE 1=1
AND   pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'eduMngToolList'))
AND   column_id = 'TOOLDESC'
;

/** 2018-06-20 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='lovEduMngTchList' AND A.grid_obj_id = 'gridbox') ,'tchTypeDesc','0033','150','ro','left','str','false','LABEL','tchTypeDesc','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='lovEduMngTchList' AND A.grid_obj_id = 'gridbox') ,'eduEqTypeDesc','0034','150','ro','left','str','false','LABEL','eduEqTypeDesc','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='lovEduMngTchList' AND A.grid_obj_id = 'gridbox') ,'eduEqTypePrintDesc','0036','150','ro','left','str','false','LABEL','tchPrintDesc','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='lovEduMngTchList' AND A.grid_obj_id = 'gridbox') ,'tchType','0038','60','ro','left','str','true','','','Y');

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngCertList' AND A.grid_obj_id = 'gridbox') ,'eduCertNo','0045','150','ro','center','str','false','LABEL','cert_no','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngCertList' AND A.grid_obj_id = 'gridbox') ,'certEqDesc','0055','150','ro','left','str','false','LABEL','certEqDesc','N');

/** 2018-06-20 차한결KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maStdPointList' AND A.grid_obj_id = 'gridbox') ,'STWRKGROUPNO','0025','60','ro','left','str','FALSE','LABEL','pmGroupNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmListFInfoPointList' AND A.grid_obj_id = 'gridbox') ,'PMGROUPNO','25','60','ro','left','str','FALSE','LABEL','pmGroupNo','N');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-20 김영완 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngStopCertList' AND A.grid_obj_id = 'gridbox') ,'stopTypeDesc','0105','150','ro','center','str','false','LABEL','stopTypeTarget','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col)
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngStopCertList' AND A.grid_obj_id = 'gridbox') ,'stopType','0106','150','ro','left','str','true','','','Y');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-04 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-11 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-07-12 차한결 KAC*/
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqMstrPartList' AND A.grid_obj_id = 'gridbox') ,'TOTMAINTPRICE','0013','100','ro','right','str','FALSE','LABEL','totMaintPrice','N');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-13 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-07-25 차한결 KAC*/
UPDATE TAPGGRIDCOL z set column_id = 'EQCTGDESC', key_no = 'type'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'rcmSysList')
AND column_id = 'RCMCATEG'
;
UPDATE TAPGGRIDCOL z set key_no = 'coordinate'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maEqBuildingMstrList')
AND column_id = 'BUILDADDRES'
;
UPDATE TAPGGRIDCOL z set key_no = 'height'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maEqBuildingMstrList')
AND column_id = 'BUILDSTRUCT'
;
UPDATE TAPGGRIDCOL z set key_no = 'altitude'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maEqBuildingMstrList')
AND column_id = 'BUILDFLOOR'
;
UPDATE TAPGGRIDCOL z set key_no = 'ptSize'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maEqBuildingMstrList')
AND column_id = 'BUILDSECTION'
;
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-08-10 차한결 KAC*/
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPtStckChargList' AND A.grid_obj_id = 'gridbox') ,'ISDELCHECK','0010','60','ch','center','ch','TRUE','LABEL','ISDELCHECK','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPtStckChargList' AND A.grid_obj_id = 'gridbox') ,'SEQNO','0020','60','cntr','center','int','TRUE','LABEL','seqNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPtStckChargList' AND A.grid_obj_id = 'gridbox') ,'WNAME','0030','100','ro','left','str','FALSE','LABEL','wname','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPtStckChargList' AND A.grid_obj_id = 'gridbox') ,'PARTNO','0040','150','ro','left','str','FALSE','LABEL','partNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPtStckChargList' AND A.grid_obj_id = 'gridbox') ,'CHARG','0050','130','ro','left','str','FALSE','LABEL','charg','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPtStckChargList' AND A.grid_obj_id = 'gridbox') ,'RECDATE','0060','100','ro','center','str','FALSE','LABEL','recDate','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPtStckChargList' AND A.grid_obj_id = 'gridbox') ,'PARTGRADE','0070','100','ro','center','str','FALSE','LABEL','partGrade','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPtStckChargList' AND A.grid_obj_id = 'gridbox') ,'STOCKQTY','0080','80','ro','center','str','FALSE','LABEL','qty','N');
 
 /** 2018-08-16 차한결 KAC*/
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='assetListFuncinsHistList' AND A.grid_obj_id = 'gridbox') ,'ISDELCHECK','0010','60','ch','center','ch','TRUE','LABEL','ISDELCHECK','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='assetListFuncinsHistList' AND A.grid_obj_id = 'gridbox') ,'SEQNO','0020','60','cntr','center','int','FALSE','LABEL','seqNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='assetListFuncinsHistList' AND A.grid_obj_id = 'gridbox') ,'CLOSEDATE','0030','100','ro','center','str','FALSE','LABEL','inspectDate','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='assetListFuncinsHistList' AND A.grid_obj_id = 'gridbox') ,'CLOSENAME','0040','80','ro','center','str','FALSE','LABEL','ptrlInspector','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='assetListFuncinsHistList' AND A.grid_obj_id = 'gridbox') ,'ISPASS','0050','100','ro','center','str','FALSE','LABEL','isPass','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='assetListFuncinsHistList' AND A.grid_obj_id = 'gridbox') ,'INSTITLE','0060','400','ro','left','str','FALSE','LABEL','funcInsDesc','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='assetListFuncinsHistList' AND A.grid_obj_id = 'gridbox') ,'PMINSLISTID','0070','60','ro','left','str','TRUE','LABEL','','Y');
 
 /** 2018-08-21 차한결 KAC*/
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngCertList' AND A.grid_obj_id = 'gridbox') ,'EMPNO','0035','70','ro','center','str','FALSE','LABEL','empNumber','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngCertList' AND A.grid_obj_id = 'gridbox') ,'POSITION','0042','70','ro','center','str','FALSE','LABEL','grade','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngCertList' AND A.grid_obj_id = 'gridbox') ,'REMARK','0105','100','ro','left','str','FALSE','LABEL','remark','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngCertList' AND A.grid_obj_id = 'gridbox') ,'EDUCERTSERIALID','0044','100','ro','center','str','FALSE','LABEL','yearNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='eduMngCertList' AND A.grid_obj_id = 'gridbox') ,'CERTEQNUM','0043','70','ro','center','str','FALSE','LABEL','certEqNum','N');
 
  /** 2018-08-23 차한결 KAC*/
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptRInsList' AND A.grid_obj_id = 'gridbox') ,'EQLOCDESC','0082','400','ro','left','str','FALSE','LABEL','mngFieldDesc','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptRInsList' AND A.grid_obj_id = 'gridbox') ,'WRKDAYRPTTYPEDESC','0088','120','ro','left','str','FALSE','LABEL','wrkdayrptType','N');
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptRInsList' AND A.grid_obj_id = 'gridbox') ,'APPRDATE','0086','80','ro','center','str','FALSE','LABEL','apprCDate','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptRInsPmList' AND A.grid_obj_id = 'gridbox') ,'RSLTSTATUS','0085','80','ro','center','str','FALSE','LABEL','rsltStatusDesc','N');
 
UPDATE TAPGGRIDCOL z set key_no = 'regiDate', ord_no = '0080'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maWoDayRptRInsList')
AND column_id = 'STARTDATE'
;

UPDATE TAPGGRIDCOL z set key_no = 'separation'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maWoDayRptRInsList')
AND column_id = 'WRKDAYRPTSTATUS'
;

UPDATE TAPGGRIDCOL z set key_no = 'manager'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maWoDayRptRInsList')
AND column_id = 'EMPDESC'
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-23 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-08-27 차한결 KAC*/
UPDATE TAPGGRIDCOL z set hidden = 'true'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'appPrcList')
AND column_id = 'SEQNO'
;

UPDATE TAPGGRIDCOL z set key_no = 'separation'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'appReadyList')
AND column_id = 'apprTypeDesc'
;

UPDATE TAPGGRIDCOL z set key_no = 'arriveDate'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'appReadyList')
AND column_id = 'reqDate'
;

UPDATE TAPGGRIDCOL z set key_no = 'draftBy'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'appReadyList')
AND column_id = 'reqBy'
;

UPDATE TAPGGRIDCOL z set key_no = 'docStatus'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'appReadyList')
AND column_id = 'apprStatusDesc'
;

UPDATE TAPGGRIDCOL z set key_no = 'apprusrAction'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'appReqPrcList')
AND column_id = 'APPRTYPE'
;

UPDATE TAPGGRIDCOL z set key_no = 'regiDate'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'appReqPrcList')
AND column_id = 'REQDATE'
;

UPDATE TAPGGRIDCOL z set key_no = 'manager'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'appReqPrcList')
AND column_id = 'REQBY'
;

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='appReadyList' AND A.grid_obj_id = 'gridbox') ,'EQLOCDESC','0935','400','ro','left','str','FALSE','LABEL','mngFieldDesc','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='appReqPrcList' AND A.grid_obj_id = 'gridbox') ,'APPRNO','0065','80','ro','left','str','FALSE','LABEL','apprNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='appReqPrcList' AND A.grid_obj_id = 'gridbox') ,'DEPTDESC','0053','120','ro','left','str','FALSE','LABEL','deptDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='appReqPrcList' AND A.grid_obj_id = 'gridbox') ,'EQLOCDESC','0057','400','ro','left','str','FALSE','LABEL','mngFieldDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='appReqPrcList' AND A.grid_obj_id = 'gridbox') ,'APPRBY','0075','80','ro','center','str','FALSE','LABEL','apprByName','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiDInsPointList' AND A.grid_obj_id = 'gridbox') ,'PMPOINTRSLTSTATUSDESC','0133','100','ro','center','str','FALSE','LABEL','rsltStatusDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiDInsPointList' AND A.grid_obj_id = 'gridbox') ,'RESULTVALUE','0137','100','ro','left','str','FALSE','LABEL','resultVal','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiDInsPointList' AND A.grid_obj_id = 'gridbox') ,'REMARK','0150','200','ro','left','str','FALSE','LABEL','remark','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRInsList' AND A.grid_obj_id = 'gridbox') ,'RSLTSTATUS','0180','100','ro','center','str','FALSE','LABEL','rsltStatusDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRInsList' AND A.grid_obj_id = 'gridbox') ,'APPDATE','0190','100','ro','center','str','FALSE','LABEL','appDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRInsList' AND A.grid_obj_id = 'gridbox') ,'APPRBY','0200','80','ro','center','str','FALSE','LABEL','apprByName','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRInsList' AND A.grid_obj_id = 'gridbox') ,'VIEWDATE','0210','100','ro','center','str','FALSE','LABEL','viewDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRInsList' AND A.grid_obj_id = 'gridbox') ,'VIEWBY','0220','80','ro','center','str','FALSE','LABEL','viewBy','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPmTrendChart' AND A.grid_obj_id = 'gridbox') ,'AIRPORTDESC','0090','100','ro','center','str','FALSE','LABEL','airportDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPmTrendChart' AND A.grid_obj_id = 'gridbox') ,'PMDESC','0100','200','ro','left','str','FALSE','LABEL','woName','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPmTrendChart' AND A.grid_obj_id = 'gridbox') ,'CHECKMAX','0120','100','ro','left','str','FALSE','LABEL','checkMax','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPmTrendChart' AND A.grid_obj_id = 'gridbox') ,'CHECKBASISVAL','0130','100','ro','left','str','FALSE','LABEL','checkBasisVal','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPmTrendChart' AND A.grid_obj_id = 'gridbox') ,'CHECKMIN','0140','100','ro','left','str','FALSE','LABEL','checkMin','N');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-27 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-08-28 차한결 KAC*/
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRsltHistList' AND A.grid_obj_id = 'gridbox') ,'ISDELCHECK','0010','60','ch','center','ch','TRUE','LABEL','ISDELCHECK','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRsltHistList' AND A.grid_obj_id = 'gridbox') ,'SEQNO','0020','60','cntr','center','int','FALSE','LABEL','seqNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRsltHistList' AND A.grid_obj_id = 'gridbox') ,'CHECKPOINT','0030','100','ro','left','str','FALSE','LABEL','checkPoint','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRsltHistList' AND A.grid_obj_id = 'gridbox') ,'CHECKTYPEDESC','0040','100','ro','left','str','FALSE','LABEL','checkType','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRsltHistList' AND A.grid_obj_id = 'gridbox') ,'RSLTSTATUSDESC','0050','100','ro','center','str','FALSE','LABEL','rsltStatusDesc','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRsltHistList' AND A.grid_obj_id = 'gridbox') ,'RESULTVALUE','0060','100','ro','right','str','FALSE','LABEL','resultVal','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRsltHistList' AND A.grid_obj_id = 'gridbox') ,'CHECKMIN','0070','100','ro','right','str','FALSE','LABEL','checkMin','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRsltHistList' AND A.grid_obj_id = 'gridbox') ,'CHECKBASISVAL','0080','100','ro','right','str','FALSE','LABEL','checkBasisVal','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRsltHistList' AND A.grid_obj_id = 'gridbox') ,'CHECKMAX','0090','100','ro','right','str','FALSE','LABEL','checkMax','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRsltHistList' AND A.grid_obj_id = 'gridbox') ,'UOM','0100','80','ro','center','str','FALSE','LABEL','uom','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRsltHistList' AND A.grid_obj_id = 'gridbox') ,'APPRCOMPBY','0110','100','ro','center','str','FALSE','LABEL','apprByName','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRsltHistList' AND A.grid_obj_id = 'gridbox') ,'APPRCOMPDATE','0120','100','ro','center','str','FALSE','LABEL','appDate','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRsltHistList' AND A.grid_obj_id = 'gridbox') ,'PMINSPOINTID','0130','60','ro','center','str','TRUE','LABEL','','Y'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRsltHistList' AND A.grid_obj_id = 'gridbox') ,'WKORDATE','0055','80','ro','center','str','FALSE','LABEL','inspectDate','N');
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptRInsList' AND A.grid_obj_id = 'gridbox') ,'apprNo','0042','60','ro','center','str','FALSE','LABEL','apprNo','N');
 
 UPDATE TAPGGRIDCOL z set hidden = 'TRUE'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maWoDayRptRInsList')
AND column_id = 'WRKDAYRPTID'
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-28 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-09-03 차한결 KAC*/
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiFuncInsList' AND A.grid_obj_id = 'gridbox') ,'RSLTSTATUS','0180','100','ro','center','str','FALSE','LABEL','rsltStatusDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiFuncInsList' AND A.grid_obj_id = 'gridbox') ,'APPDATE','0190','100','ro','center','str','FALSE','LABEL','appDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiFuncInsList' AND A.grid_obj_id = 'gridbox') ,'APPRBY','0200','80','ro','center','str','FALSE','LABEL','apprByName','N');
 
UPDATE TAPGGRIDCOL z set hidden = 'separation'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'appReqPrcList')
AND column_id = 'APPRTYPE'
;

UPDATE TAPGGRIDCOL z set hidden = 'appDate'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'appReqPrcList')
AND column_id = 'REQDATE'
;

UPDATE TAPGGRIDCOL z set system_col = 'N'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'appReadyList')
AND column_id = 'isDelCheck'
;

UPDATE TAPGGRIDCOL z set system_col = 'N'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'appReadyList')
AND column_id = 'seqNo'
;

UPDATE TAPGGRIDCOL z set key_no = 'funcInsManager'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workPmiFuncInsList')
AND column_id = 'EMPDESC'
;  

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-09-06 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-09-09 차한결 KAC*/
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptRInsPmList' AND A.grid_obj_id = 'gridbox') ,'CYCLE','0160','80','ro','center','str','FALSE','LABEL','cycleDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptRInsPmList' AND A.grid_obj_id = 'gridbox') ,'PERIODTYPE','0170','80','ro','center','str','FALSE','LABEL','periodType','N');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-09-13 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-09-16 차한결 KAC*/
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptFuncInsPmList' AND A.grid_obj_id = 'gridbox') ,'CYCLE','0160','80','ro','center','str','FALSE','LABEL','cycleDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptFuncInsPmList' AND A.grid_obj_id = 'gridbox') ,'PERIODTYPE','0170','80','ro','center','str','FALSE','LABEL','periodType','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptFInsPmList' AND A.grid_obj_id = 'gridbox') ,'CYCLE','0160','80','ro','center','str','FALSE','LABEL','cycleDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptFInsPmList' AND A.grid_obj_id = 'gridbox') ,'PERIODTYPE','0170','80','ro','center','str','FALSE','LABEL','periodType','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptRadioInsPmList' AND A.grid_obj_id = 'gridbox') ,'CYCLE','0160','80','ro','center','str','FALSE','LABEL','cycleDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptRadioInsPmList' AND A.grid_obj_id = 'gridbox') ,'PERIODTYPE','0170','80','ro','center','str','FALSE','LABEL','periodType','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maBdPointList' AND A.grid_obj_id = 'gridbox') ,'CYCLE','0170','80','ro','center','str','FALSE','LABEL','cycleDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maBdPointList' AND A.grid_obj_id = 'gridbox') ,'PERIODTYPE','0180','80','ro','center','str','FALSE','LABEL','periodType','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maBdPointList' AND A.grid_obj_id = 'gridbox') ,'AIRPORTDESC','0190','100','ro','center','str','FALSE','LABEL','airportDesc','N');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-09-19 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/* 2018-09-28 김은아 KAC*/
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maPtStckPutDateList' AND a.grid_obj_id = 'gridbox') ,'IsDelCheck','10','60','ch','left','ch','false','LABEL','ISDELCHECK','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maPtStckPutDateList' AND a.grid_obj_id = 'gridbox') ,'SeqNo','15','60','cntr','left','int','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maPtStckPutDateList' AND a.grid_obj_id = 'gridbox') ,'ptissGrade','20','100','ro','center','str','false','LABEL','ptissGrade','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maPtStckPutDateList' AND a.grid_obj_id = 'gridbox') ,'stockQty','25','120','ro','left','str','false','LABEL','qty','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maPtStckPutDateList' AND a.grid_obj_id = 'gridbox') ,'unitPrice','30','150','ro','left','str','false','LABEL','unitPrice','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maPtStckPutDateList' AND a.grid_obj_id = 'gridbox') ,'charg','35','150','ro','left','str','false','LABEL','charg','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maPtStckPutDateList' AND a.grid_obj_id = 'gridbox') ,'recDate','40','150','ro','left','str','false','LABEL','recDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maPtStckPutDateList' AND a.grid_obj_id = 'gridbox') ,'wcodeId','45','80','ro','left','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maPtStckPutDateList' AND a.grid_obj_id = 'gridbox') ,'partId','50','80','ro','left','str','true','','','Y'); 

/* 2018-09-28 차한결 KAC*/
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmListFInfoPointList' AND A.grid_obj_id = 'gridbox') ,'CYCLE','0170','80','ro','center','str','FALSE','LABEL','cycleDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='workPmiRInsList' AND A.grid_obj_id = 'gridbox') ,'CYCLE','0220','80','ro','center','str','FALSE','LABEL','cycleDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maPmTrendChart' AND A.grid_obj_id = 'gridbox') ,'CYCLE','0150','80','ro','center','str','FALSE','LABEL','cycleDesc','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maBdPointList' AND A.grid_obj_id = 'gridbox') ,'WKORDESC','0200','150','ro','left','str','FALSE','LABEL','pmiDesc','N');

/* 2018-10-01 김은아 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqMachMstrFunCheckList' AND a.grid_obj_id = 'gridbox') ,'IsDelCheck','10','60','ch','center','ch','false','LABEL','ISDELCHECK','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqMachMstrFunCheckList' AND a.grid_obj_id = 'gridbox') ,'SeqNo','15','60','cntr','center','int','false','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqMachMstrFunCheckList' AND a.grid_obj_id = 'gridbox') ,'perfInsDate','20','150','ro','left','str','false','LABEL','perfInsDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqMachMstrFunCheckList' AND a.grid_obj_id = 'gridbox') ,'ptrlInspector','25','120','ro','left','str','false','LABEL','ptrlInspector','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqMachMstrFunCheckList' AND a.grid_obj_id = 'gridbox') ,'isPass','30','100','ro','left','str','false','LABEL','isPass','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqMachMstrFunCheckList' AND a.grid_obj_id = 'gridbox') ,'funcInsName','35','200','ro','left','str','false','LABEL','funcInsName','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqMachMstrFunCheckList' AND a.grid_obj_id = 'gridbox') ,'pmId','40','80','ro','left','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqMachMstrFunCheckList' AND a.grid_obj_id = 'gridbox') ,'equipId','50','82','ro','left','str','true','','','Y'); 

UPDATE TAPGGRIDCOL SET HIDDEN = 'false' WHERE column_id = 'PMTYPE' AND pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmiDInsList'));
UPDATE TAPGGRIDCOL SET HIDDEN = 'false' WHERE column_id = 'PMTYPE' AND pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmiRInsList'));
UPDATE TAPGGRIDCOL SET HIDDEN = 'false' WHERE column_id = 'PMTYPE' AND pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmiFuncInsList'));
UPDATE TAPGGRIDCOL SET HIDDEN = 'false' WHERE column_id = 'PMTYPE' AND pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmiFInsList'));
UPDATE TAPGGRIDCOL SET HIDDEN = 'false' WHERE column_id = 'PMTYPE' AND pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmiRadioInsList'));

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-02 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/* 2018-10-03 김은아 KAC */

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqToolMstrCalList' AND a.grid_obj_id = 'gridbox') ,'IsDelCheck','10','60','ch','center','ch','false','LABEL','ISDELCHECK','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqToolMstrCalList' AND a.grid_obj_id = 'gridbox') ,'SeqNo','15','60','cntr','center','int','true','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqToolMstrCalList' AND a.grid_obj_id = 'gridbox') ,'caliNo','20','150','ro','left','str','false','LABEL','caliNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqToolMstrCalList' AND a.grid_obj_id = 'gridbox') ,'planCalDate','25','120','ro','left','str','false','LABEL','planCalDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqToolMstrCalList' AND a.grid_obj_id = 'gridbox') ,'contents','30','180','ro','left','str','false','LABEL','contents','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqToolMstrCalList' AND a.grid_obj_id = 'gridbox') ,'caliEnterprise','35','150','ro','left','str','false','LABEL','caliEnterprise','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqToolMstrCalList' AND a.grid_obj_id = 'gridbox') ,'remark','40','180','ro','left','str','true','LABEL','remark','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqToolMstrCalList' AND a.grid_obj_id = 'gridbox') ,'equipId','45','80','ro','left','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqToolMstrCalList' AND a.grid_obj_id = 'gridbox') ,'eqToolHistId','50','80','ro','left','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maEqToolMstrCalList' AND a.grid_obj_id = 'gridbox') ,'stepNum','13','80','ro','left','str','false','LABEL','seqNo','N'); 

/* 2018-10-04 김은아 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='workPmiDInsList' AND a.grid_obj_id = 'gridbox') ,'WORKNUMBERID','60','80','ro','left','str','true','','calibPointType','Y'); 
UPDATE TAPGGRIDCOL SET COLUMN_ID = 'WORKNUMBERDESC' WHERE pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmiDInsList')) AND key_no = 'calibPointType' AND HIDDEN = 'false';

/** 2018-10-05 이지수 KAC*/
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrExldataList' AND A.grid_obj_id = 'gridbox') ,'ISDELCHECK','00001','60','ch','center','na','FALSE','LABEL','ISDELCHECK','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrExldataList' AND A.grid_obj_id = 'gridbox') ,'SEQNO','00002','60','cntr','center','na','FALSE','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrExldataList' AND A.grid_obj_id = 'gridbox') ,'dummyData','0030','1000','ro','left','str','FALSE','LABEL','excelData','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrExldataList' AND A.grid_obj_id = 'gridbox') ,'isSuccess','0040','100','ro','center','str','FALSE','LABEL','isSuccess','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrExldataList' AND A.grid_obj_id = 'gridbox') ,'message','0050','150','ro','left','str','FALSE','LABEL','message','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='mgrExldataList' AND A.grid_obj_id = 'gridbox') ,'dummyId','0060','60','ro','left','str','TRUE','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataList' AND A.grid_obj_id = 'gridbox') ,'ISDELCHECK','00001','60','ch','center','na','FALSE','LABEL','ISDELCHECK','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataList' AND A.grid_obj_id = 'gridbox') ,'SEQNO','00002','60','cntr','center','na','FALSE','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataList' AND A.grid_obj_id = 'gridbox') ,'EXCELTABID','0030','60','ro','left','str','true','LABEL','eqCtgId','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataList' AND A.grid_obj_id = 'gridbox') ,'EXCELTABNO','0040','80','ro','center','int','FALSE','LABEL','excelTypeNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataList' AND A.grid_obj_id = 'gridbox') ,'EXCELTABNAME','0050','120','ro','left','str','FALSE','LABEL','excelType','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataList' AND A.grid_obj_id = 'gridbox') ,'EXCELLISTSTATUS','0060','60','ro','center','str','FALSE','LABEL','status','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataList' AND A.grid_obj_id = 'gridbox') ,'TABLENAME','0070','120','ro','left','str','FALSE','LABEL','tableDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataList' AND A.grid_obj_id = 'gridbox') ,'UPLOADPGMNAME','0080','180','ro','left','str','FALSE','LABEL','programName','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataList' AND A.grid_obj_id = 'gridbox') ,'ISUSE','0090','60','ro','center','str','FALSE','LABEL','isUse','N');  
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataList' AND A.grid_obj_id = 'gridbox') ,'REMARK','0100','250','ro','left','str','FALSE','LABEL','remark','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataColList' AND A.grid_obj_id = 'gridbox') ,'ISDELCHECK','00001','60','ch','center','na','FALSE','LABEL','ISDELCHECK','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataColList' AND A.grid_obj_id = 'gridbox') ,'SEQNO','00002','60','cntr','center','na','FALSE','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataColList' AND A.grid_obj_id = 'gridbox') ,'excelTabId','0030','60','ro','left','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataColList' AND A.grid_obj_id = 'gridbox') ,'excelColId','0040','60','ro','left','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataColList' AND A.grid_obj_id = 'gridbox') ,'ordNo','0050','80','ro','center','int','FALSE','LABEL','order','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataColList' AND A.grid_obj_id = 'gridbox') ,'excelColName','0060','90','ro','center','str','FALSE','LABEL','excelColName','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataColList' AND A.grid_obj_id = 'gridbox') ,'tableColName','0070','100','ro','center','str','FALSE','LABEL','columnName','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataColList' AND A.grid_obj_id = 'gridbox') ,'tableColType','0080','120','ro','center','str','FALSE','LABEL','colType','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataColList' AND A.grid_obj_id = 'gridbox') ,'tableColSize','0090','80','ro','center','int','FALSE','LABEL','columnSize','N');  
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataColList' AND A.grid_obj_id = 'gridbox') ,'excelColComments','0100','150','ro','center','str','FALSE','LABEL','colDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataColList' AND A.grid_obj_id = 'gridbox') ,'isEditable','0110','80','ro','center','str','FALSE','LABEL','isEditCol','N');  
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='consultProgramUploadDataColList' AND A.grid_obj_id = 'gridbox') ,'REMARK','0120','250','ro','left','str','FALSE','LABEL','remark','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='lovExcelTabAcList' AND A.grid_obj_id = 'gridbox') ,'SEQNO','00002','60','cntr','center','na','FALSE','LABEL','seqNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='lovExcelTabAcList' AND A.grid_obj_id = 'gridbox') ,'exceltab_id','0030','60','ro','left','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='lovExcelTabAcList' AND A.grid_obj_id = 'gridbox') ,'exceltab_no','0040','100','ro','left','str','FALSE','LABEL','excelTypeNo','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='lovExcelTabAcList' AND A.grid_obj_id = 'gridbox') ,'description','0050','100','ro','left','str','FALSE','LABEL','excelType','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='lovExcelTabAcList' AND A.grid_obj_id = 'gridbox') ,'table_name','0060','100','ro','left','str','FALSE','LABEL','tableDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='lovExcelTabAcList' AND A.grid_obj_id = 'gridbox') ,'upload_pgm_name','0070','100','ro','left','str','FALSE','LABEL','programName','N'); 

/** 2018-10-06 차한결 KAC*/
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqToolMstrCalList' AND A.grid_obj_id = 'gridbox') ,'ISPASS','38','80','ro','center','str','FALSE','LABEL','isPass','N');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-06 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-10-11 김남현 KAC*/
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maPmTrendChart' and a.grid_obj_id = 'gridbox') ,'PMTYPE','0160','80','ro','center','str','true','LABEL','pmType','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maPmTrendChart' and a.grid_obj_id = 'gridbox') ,'PMNO','0170','80','ro','center','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maPmTrendChart' and a.grid_obj_id = 'gridbox') ,'PMPOINTNO','0180','80','ro','center','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='workPmiPointList' and a.grid_obj_id = 'gridbox') ,'PMNO','0180','80','ro','center','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='workPmiPointList' and a.grid_obj_id = 'gridbox') ,'PMPOINTNO','0190','80','ro','center','str','true','','','Y'); 

/* 2018-10-11 김은아 KAC */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT a.pggrid_id FROM TAPGGRID a, TAPAGE b WHERE a.page_id=b.page_id AND b.file_name='maWoResultPmRplPartList' AND a.grid_obj_id = 'gridbox') ,'CHANGEPERIOD','80','120','ro','right','str','false','LABEL','changePeriod','N'); 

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
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'SEQNO','0010','60','cntr','center','int','false','LABEL','seqNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'ISDELCHECK','0020','60','ch','center','ch','false','LABEL','ISDELCHECK','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'DOCNO','0030','60','ro','left','str','false','LABEL','docNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'DESCRIPTION','0040','200','ro','left','str','false','LABEL','docDesc','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'DOCCATEG','0050','100','ro','left','str','false','LABEL','docCateg','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'SECURGRADE','0060','100','ro','left','str','false','LABEL','securGrade','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'objectType','0065','100','ro','left','str','false','LABEL','objectType','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'DEPTID','0070','100','ro','left','str','false','LABEL','docDeptId','Y'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'REGID','0080','100','ro','left','str','false','LABEL','regId','Y'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'REGDATE','0090','100','ro','left','str','false','LABEL','regDate','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'COMPNO','0100','100','ro','left','str','true','LABEL','compNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'DOCID','0110','100','ro','left','str','true','LABEL','docId','Y'); 

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaYFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'SEQNO','0010','60','cntr','center','int','false','LABEL','seqNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaYFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'ISDELCHECK','0020','60','ch','center','ch','false','LABEL','ISDELCHECK','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaYFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'DOCNO','0030','60','ro','left','str','false','LABEL','docNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaYFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'DESCRIPTION','0040','200','ro','left','str','false','LABEL','docDesc','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaYFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'DOCCATEG','0050','100','ro','left','str','false','LABEL','docCateg','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaYFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'SECURGRADE','0060','100','ro','left','str','false','LABEL','securGrade','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaYFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'objectType','0065','100','ro','left','str','false','LABEL','objectType','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaYFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'DEPTID','0070','100','ro','left','str','false','LABEL','docDeptId','Y'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaYFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'REGID','0080','100','ro','left','str','false','LABEL','regId','Y'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaYFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'REGDATE','0090','100','ro','left','str','false','LABEL','regDate','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaYFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'COMPNO','0100','100','ro','left','str','true','LABEL','compNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaYFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'DOCID','0110','100','ro','left','str','true','LABEL','docId','Y'); 

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaWFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'SEQNO','0010','60','cntr','center','int','false','LABEL','seqNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaWFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'ISDELCHECK','0020','60','ch','center','ch','false','LABEL','ISDELCHECK','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaWFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'DOCNO','0030','60','ro','left','str','false','LABEL','docNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaWFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'DESCRIPTION','0040','200','ro','left','str','false','LABEL','docDesc','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaWFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'DOCCATEG','0050','100','ro','left','str','false','LABEL','docCateg','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaWFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'SECURGRADE','0060','100','ro','left','str','false','LABEL','securGrade','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaWFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'objectType','0065','100','ro','left','str','false','LABEL','objectType','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaWFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'DEPTID','0070','100','ro','left','str','false','LABEL','docDeptId','Y'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaWFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'REGID','0080','100','ro','left','str','false','LABEL','regId','Y'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaWFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'REGDATE','0090','100','ro','left','str','false','LABEL','regDate','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaWFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'COMPNO','0100','100','ro','left','str','true','LABEL','compNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) 
 VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaWFinsDocLibList' AND A.grid_obj_id = 'gridbox') ,'DOCID','0110','100','ro','left','str','true','LABEL','docId','Y'); 

/** 2018-10-20 김남현 */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maDocDataSendMailLocList' and a.grid_obj_id = 'gridbox') ,'ISDELCHECK','00001','60','ch','center','ch','false','LABEL','ISDELCHECK','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maDocDataSendMailLocList' and a.grid_obj_id = 'gridbox') ,'SEQNO','00002','60','cntr','center','int','false','LABEL','seqNo',''); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maDocDataSendMailLocList' and a.grid_obj_id = 'gridbox') ,'DOCCNTRMAILID','0010','80','ro','center','str','true','','',''); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maDocDataSendMailLocList' and a.grid_obj_id = 'gridbox') ,'EQLOCID','0020','80','ro','center','str','true','','','Y'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,type,align,sort,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.nextval,(select a.pggrid_id from TAPGGRID a, tapage b where a.page_id=b.page_id and b.file_name='maDocDataSendMailLocList' and a.grid_obj_id = 'gridbox') ,'EQLOCDESC','0030','350','ro','center','str','false','LABEL','eqLocDesc','');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-10-24 차한결 */
UPDATE TAPGGRIDCOL z set key_no = 'practiceDesc'
WHERE 1=1
AND z.pggrid_id IN (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maDbList')
AND column_id = 'TYPEDESC';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-24 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-25 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-10-29 차한결 */
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='rcmPmtaskList' AND A.grid_obj_id = 'gridbox') ,'ISDELCHECK','0010','60','ch','center','ch','FALSE','LABEL','ISDELCHECK','N');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-29 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-11-13 차한결 */ 
UPDATE TAPGGRIDCOL z set SORT='str'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workPmiDInsList')
AND column_id NOT IN ('ISDELCHECK', 'SEQNO')
;

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEmpList' AND A.grid_obj_id = 'gridbox') ,'OCCGROUP','0083','80','ro','left','str','FALSE','LABEL','occGroup','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEmpList' AND A.grid_obj_id = 'gridbox') ,'OCCAFFIL','0086','80','ro','left','str','FALSE','LABEL','occAffil','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEmpList' AND A.grid_obj_id = 'gridbox') ,'POSITION','0088','80','ro','left','str','FALSE','LABEL','empGrade','N');

/** 2018-11-19 차한결 */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='lovEmpAcList' AND A.grid_obj_id = 'gridbox') ,'EQLOCID','0120','80','ro','left','str','TRUE','LABEL','location','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='lovEmpAcList' AND A.grid_obj_id = 'gridbox') ,'EQLOCDESC','0130','80','ro','left','str','TRUE','LABEL','location','N');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-11-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-12-05 차한결 */
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqPartMstrList' AND A.grid_obj_id = 'gridbox') ,'AIRPORTDESC','0410','100','ro','center','str','FALSE','LABEL','airportDesc','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqUtilityMstrList' AND A.grid_obj_id = 'gridbox') ,'AIRPORTDESC','0410','100','ro','center','str','FALSE','LABEL','airportDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqUtilityMstrList' AND A.grid_obj_id = 'gridbox') ,'SETUPDATE','0420','80','ro','center','str','FALSE','LABEL','setupDate','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqItMstrList' AND A.grid_obj_id = 'gridbox') ,'AIRPORTDESC','0410','100','ro','center','str','FALSE','LABEL','airportDesc','N'); 
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqItMstrList' AND A.grid_obj_id = 'gridbox') ,'SETUPDATE','0420','80','ro','center','str','FALSE','LABEL','setupDate','N');

UPDATE TAPGGRIDCOL z set SORT='str'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workPmiRInsList')
AND upper(hidden) = upper('FALSE')
AND upper(column_id) NOT IN ('ISDELCHECK','SEQNO');

UPDATE TAPGGRIDCOL z set SORT='str'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maEqMachMstrList')
AND upper(hidden) = upper('FALSE')
AND upper(column_id) NOT IN ('ISDELCHECK','SEQNO');

UPDATE TAPGGRIDCOL z set SORT='str'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maEqItMstrList')
AND upper(hidden) = upper('FALSE')
AND upper(column_id) NOT IN ('ISDELCHECK','SEQNO');

UPDATE TAPGGRIDCOL z set SORT='str'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workPmiRInsList')
AND upper(hidden) = upper('FALSE')
AND upper(column_id) NOT IN ('ISDELCHECK','SEQNO');

UPDATE TAPGGRIDCOL z set SORT='str'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'workPmiDInsList')
AND upper(hidden) = upper('FALSE')
AND upper(column_id) NOT IN ('ISDELCHECK','SEQNO');

UPDATE TAPGGRIDCOL z set key_no = 'equipDesc'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maEqPartMstrList')
AND column_id = 'pEquipDesc';

UPDATE TAPGGRIDCOL z set key_no = 'attachedEquipDesc'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maEqPartMstrList')
AND column_id = 'EQUIPDESC';

UPDATE TAPGGRIDCOL z set key_no = 'eqBdDesc'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maEqBuildingMstrList')
AND column_id = 'EQUIPDESC';

UPDATE TAPGGRIDCOL z set hidden = 'false'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maEqUtilityMstrList')
AND column_id IN ('MAKER','MODELNO');

UPDATE TAPGGRIDCOL z set hidden = 'false'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'maEqItMstrList')
AND column_id IN ('MAKER','MODELNO');

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqToolMstrList' AND A.grid_obj_id = 'gridbox') ,'AIRPORTDESC','0410','100','ro','center','str','FALSE','LABEL','airportDesc','N');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-07 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-12-17 차한결 */
UPDATE TAPGGRIDCOL z set key_no = 'apprusrAction'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'appReqPrcList')
AND column_id IN ('APPRTYPE')
;

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEmpList' AND A.grid_obj_id = 'gridbox') ,'ISCRELOGINUSER','0140','100','ro','center','str','FALSE','LABEL','isCreLoginUser','N');

INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptRInsList' AND A.grid_obj_id = 'gridbox') ,'WKORDATE','30','70','dhxCalendar','center','str','FALSE','LABEL','inspectDate','N'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-27 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-01-04 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-02-12 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-02-25 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2019-04-09 차한결 */
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='appReqPrcList' AND A.grid_obj_id = 'gridbox') ,'APPREQNO','25','80','ro','center','str','FALSE','LABEL','appReqNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptRInsList' AND A.grid_obj_id = 'gridbox') ,'APPREQNO','0041','80','ro','center','str','FALSE','LABEL','appReqNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptRInsList' AND A.grid_obj_id = 'gridbox') ,'WRKDAYRPTSTATUSID','0110','60','ch','center','ch','TRUE','LABEL','separation','N'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-04-09 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2019-04-17 김남현 */
 UPDATE tapggridcol SET TYPE = 'ro', SORT = 'str', system_col = 'Y' WHERE pggrid_id = (SELECT pggrid_id FROM tapggrid WHERE page_id = (SELECT page_id FROM tapage WHERE file_name = 'maWoDayRptRInsList')) AND column_id = 'WRKDAYRPTSTATUSID';
 
 /** 2019-04-19 김남현 */
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maWoDayRptRInsPmList' AND A.grid_obj_id = 'gridbox') ,'workNumber','20','60','ro','center','str','FALSE','LABEL','workNumber','N');
 
 /** 2019-04-22 김남현 */
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqMachMstrList' AND A.grid_obj_id = 'gridbox') ,'eqFamilyDesc','0190','80','ro','left','str','FALSE','LABEL','eqFamily','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqMachMstrList' AND A.grid_obj_id = 'gridbox') ,'eqFamily','0195','80','ro','left','str','TRUE','LABEL','eqFamily','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqPartMstrList' AND A.grid_obj_id = 'gridbox') ,'eqFamilyDesc','27','80','ro','left','str','FALSE','LABEL','eqFamily','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqPartMstrList' AND A.grid_obj_id = 'gridbox') ,'eqFamily','28','80','ro','left','str','TRUE','LABEL','eqFamily','Y');
UPDATE tapggridcol SET ord_no = '0001' WHERE pggrid_id = (SELECT pggrid_id FROM tapggrid WHERE page_id = (SELECT page_id FROM tapage WHERE file_name = 'maEqToolMstrList')) AND column_id = 'ISDELCHECK';
UPDATE tapggridcol SET ord_no = '0002' WHERE pggrid_id = (SELECT pggrid_id FROM tapggrid WHERE page_id = (SELECT page_id FROM tapage WHERE file_name = 'maEqToolMstrList')) AND column_id = 'SEQNO';
UPDATE tapggridcol SET ord_no = '6' WHERE pggrid_id = (SELECT pggrid_id FROM tapggrid WHERE page_id = (SELECT page_id FROM tapage WHERE file_name = 'maEqToolMstrList')) AND column_id = 'EQLOCDESC';
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqToolMstrList' AND A.grid_obj_id = 'gridbox') ,'eqFamilyDesc','5','80','ro','left','str','FALSE','LABEL','eqFamily','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqToolMstrList' AND A.grid_obj_id = 'gridbox') ,'eqFamily','4','80','ro','left','str','TRUE','LABEL','eqFamily','Y');
UPDATE tapggridcol SET ord_no = '0014' WHERE pggrid_id = (SELECT pggrid_id FROM tapggrid WHERE page_id = (SELECT page_id FROM tapage WHERE file_name = 'maEqBuildingMstrList')) AND column_id = 'BUILDSECTION';
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqBuildingMstrList' AND A.grid_obj_id = 'gridbox') ,'eqFamilyDesc','0015','80','ro','left','str','FALSE','LABEL','eqFamily','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqBuildingMstrList' AND A.grid_obj_id = 'gridbox') ,'eqFamily','0015','80','ro','left','str','TRUE','LABEL','eqFamily','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqMstrList' AND A.grid_obj_id = 'gridbox') ,'eqFamilyDesc','0011','80','ro','left','str','FALSE','LABEL','eqFamily','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqMstrList' AND A.grid_obj_id = 'gridbox') ,'eqFamily','0011','80','ro','left','str','TRUE','LABEL','eqFamily','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqUtilityMstrList' AND A.grid_obj_id = 'gridbox') ,'eqFamilyDesc','80','80','ro','left','str','FALSE','LABEL','eqFamily','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqUtilityMstrList' AND A.grid_obj_id = 'gridbox') ,'eqFamily','80','80','ro','left','str','TRUE','LABEL','eqFamily','Y');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqItMstrList' AND A.grid_obj_id = 'gridbox') ,'eqFamilyDesc','80','80','ro','left','str','FALSE','LABEL','eqFamily','N');
INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='maEqItMstrList' AND A.grid_obj_id = 'gridbox') ,'eqFamily','80','80','ro','left','str','TRUE','LABEL','eqFamily','Y');

/** 2019-05-21 차한결 */
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanList' AND A.grid_obj_id = 'gridbox') ,'ISDELCHECK','0010','60','ch','center','ch','false','LABEL','ISDELCHECK','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanList' AND A.grid_obj_id = 'gridbox') ,'SEQNO','0020','60','cntr','center','','true','LABEL','seqNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanList' AND A.grid_obj_id = 'gridbox') ,'QUESTIONTYPE','0030','80','ro','left','str','true','LABEL','','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanList' AND A.grid_obj_id = 'gridbox') ,'QUESTIONID','0040','60','ro','center','str','true','LABEL','','Y'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanList' AND A.grid_obj_id = 'gridbox') ,'QUESTIONNO','0050','60','ro','center','str','false','LABEL','docCntrNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanList' AND A.grid_obj_id = 'gridbox') ,'ISTOP','0060','50','ch','center','str','false','LABEL','isTop','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanList' AND A.grid_obj_id = 'gridbox') ,'QUESTIONTITLE','0070','150','ro','left','str','false','LABEL','title','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanList' AND A.grid_obj_id = 'gridbox') ,'QUESTIONDESC','0080','300','ro','left','str','false','LABEL','questionDesc','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanList' AND A.grid_obj_id = 'gridbox') ,'ANSCNT','0090','60','ro','right','str','false','LABEL','answerCnt','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanList' AND A.grid_obj_id = 'gridbox') ,'REGDEPT','0100','100','ro','left','str','false','LABEL','regDept','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanList' AND A.grid_obj_id = 'gridbox') ,'REGUSER','0110','80','ro','center','str','false','LABEL','updBy','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanList' AND A.grid_obj_id = 'gridbox') ,'REGDATE','0120','80','ro','left','str','false','LABEL','repRegDate','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanList' AND A.grid_obj_id = 'gridbox') ,'QUESTIONUSERID','0130','80','ro','left','str','true','LABEL','','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanDocLibList' AND A.grid_obj_id = 'gridbox') ,'SEQNO','0010','60','cntr','center','int','false','LABEL','seqNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanDocLibList' AND A.grid_obj_id = 'gridbox') ,'ISDELCHECK','0020','60','ch','center','ch','false','LABEL','ISDELCHECK','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanDocLibList' AND A.grid_obj_id = 'gridbox') ,'DOCNO','0030','60','ro','left','str','false','LABEL','docNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanDocLibList' AND A.grid_obj_id = 'gridbox') ,'DESCRIPTION','0040','200','ro','left','str','false','LABEL','docDesc','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanDocLibList' AND A.grid_obj_id = 'gridbox') ,'DOCCATEG','0050','100','ro','left','str','false','LABEL','docCateg','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanDocLibList' AND A.grid_obj_id = 'gridbox') ,'SECURGRADE','0060','100','ro','left','str','false','LABEL','securGrade','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanDocLibList' AND A.grid_obj_id = 'gridbox') ,'objectType','0065','100','ro','left','str','false','LABEL','objectType','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanDocLibList' AND A.grid_obj_id = 'gridbox') ,'DEPTID','0070','100','ro','left','str','false','LABEL','docDeptId','Y'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanDocLibList' AND A.grid_obj_id = 'gridbox') ,'REGID','0080','100','ro','left','str','false','LABEL','regId','Y'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanDocLibList' AND A.grid_obj_id = 'gridbox') ,'REGDATE','0090','100','ro','left','str','false','LABEL','regDate','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanDocLibList' AND A.grid_obj_id = 'gridbox') ,'COMPNO','0100','100','ro','left','str','true','LABEL','compNo','N'); 
 INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID,pggrid_id,column_id,ord_no,width,TYPE,align,SORT,hidden,key_type, key_no, system_col) VALUES( sqaPGGRIDCOL_ID.NEXTVAL,(SELECT A.pggrid_id FROM TAPGGRID A, TAPAGE b WHERE A.page_id=b.page_id AND b.file_name='reqQnaMromanDocLibList' AND A.grid_obj_id = 'gridbox') ,'DOCID','0110','100','ro','left','str','true','LABEL','docId','Y'); 

UPDATE TAPGGRIDCOL z set key_no = 'regNo'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'reqQnaMromanList')
AND column_id IN ('QUESTIONNO')

UPDATE TAPGGRIDCOL z set key_no = 'contents'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'reqQnaMromanList')
AND column_id IN ('QUESTIONDESC')

UPDATE TAPGGRIDCOL z set key_no = 'deptId'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'reqQnaMromanList')
AND column_id IN ('REGDEPT')

UPDATE TAPGGRIDCOL z set key_no = 'regId'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'reqQnaMromanList')
AND column_id IN ('REGUSER')

UPDATE TAPGGRIDCOL z set key_no = 'regiDate'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'reqQnaMromanList')
AND column_id IN ('REGDATE')

UPDATE TAPGGRIDCOL z set hidden = 'true'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'reqQnaMromanList')
AND column_id IN ('ISTOP')

UPDATE TAPGGRIDCOL z set hidden = 'true'
WHERE 1=1
AND z.pggrid_id = (SELECT pggrid_id FROM TAPAGE x, TAPGGRID y WHERE x.page_id = y.page_id AND x.file_name = 'reqQnaMromanList')
AND column_id IN ('ANSCNT')

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-05-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------