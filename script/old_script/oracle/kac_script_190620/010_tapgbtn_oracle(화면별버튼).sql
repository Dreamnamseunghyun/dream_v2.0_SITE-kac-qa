---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-03-23 KAC 차한결 최초 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/*2018-03-28 KAC 장효성 생성*/

  INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanHdrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'PDF'),'DETAIL','교육훈련과정','050','Y','N','Y','N','EDUTRA1','BUTTON');

INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanHdrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'WOPDF'),'DETAIL','교육훈련시기및기간','060','Y','N','Y','N','EDUTRA2','BUTTON');

INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanHdrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'BDREPORT'),'DETAIL','교육훈련대상','070','Y','N','Y','N','EDUTRA3','BUTTON');

INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanHdrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EQPDF'),'DETAIL','교관이력및경력','080','Y','N','Y','N','EDUTRA4','BUTTON');


---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-02 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-17 KAC 김영완 생성*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maReportList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','검색','100','Y','N','Y','N','SEARCH','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maReportList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'FILTER','화면설정','110','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maReportList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'REPORTPRINT' ),'LIST','레포트출력','120','Y','N','Y','N','REPORTPRINT','BUTTON');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-19 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-24 KAC 김영완 생성*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngPastList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','검색','100','Y','N','Y','N','SEARCH','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngPastList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'FILTER','화면설정','110','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngPastList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CREATE' ),'LIST','생성','930','Y','N','Y','N','CREATE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngPastList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'DELETE' ),'LIST','삭제','940','Y','Y','Y','N','DELETE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngPastList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','화면설정','950','Y','Y','Y','N','SETTING','BUTTON');

INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngPastDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING'),'DETAIL','화면설정','990','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngPastDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CLOSE' ),'DETAIL','닫기','120','Y','Y','Y','N','CLOSE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngPastDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SAVE' ),'DETAIL','저장','700','Y','Y','Y','N','SAVE','BUTTON');

UPDATE
      TAPGBTN
SET
      is_use = 'N'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name ='eduMngTchInfoList')
AND   key_no IN ('CREATE', 'DELETE', 'OPEN')
;            

INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngToolList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','검색','100','Y','N','Y','N','SEARCH','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngToolList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'FILTER','화면설정','110','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngToolList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CREATE' ),'LIST','생성','930','Y','N','Y','N','CREATE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngToolList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'DELETE' ),'LIST','삭제','940','Y','Y','Y','N','DELETE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngToolList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','화면설정','950','Y','Y','Y','N','SETTING','BUTTON');

INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngToolDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING'),'DETAIL','화면설정','990','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngToolDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CLOSE' ),'DETAIL','닫기','120','Y','Y','Y','N','CLOSE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngToolDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SAVE' ),'DETAIL','저장','700','Y','Y','Y','N','SAVE','BUTTON');

/*2018-04-25 KAC 김영완 생성*/
UPDATE 
      TAPGBTN
SET
      is_use = 'N'
      ,is_chkauth = 'N'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name LIKE 'maEqMstrDetail')
AND   key_no = 'HISTORY'
;
UPDATE 
      TAPGBTN
SET
      is_use = 'N'
      ,is_chkauth = 'N'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name LIKE 'maEqMstrDetail')
AND   key_no = 'EQPDF'
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-11 KAC 김영완 생성*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EDUTCHLIST' ),'LIST','교관이력및경력','10','Y','N','Y','N','EDUTCHLIST','BUTTON');

/*2018-05-14 KAC 김영완 생성*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CERTLISTPRINT' ),'DETAIL','자격증출력(별지포함)','710','Y','N','Y','N','CERTLISTPRINT','BUTTON');

/*2018-05-16 KAC 김영완 생성*/
UPDATE 
      TAPGBTN
SET
      is_use = 'N'
      ,is_chkauth = 'N'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name LIKE 'eduTrevalJobList')
AND   key_no = 'EDUPRACPRINT'
;
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrevalJobDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EQPDF' ),'DETAIL','직무교육훈련일지출력','040','Y','Y','Y','N','EDUPRACPRINT','BUTTON');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-17 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/*2018-05-18 KAC 김영완 생성*/
UPDATE
      TAPGBTN
SET   
      is_use = 'N'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name LIKE 'eduYearPlanHdrDetail')
AND   button_id = (SELECT button_id FROM TABUTTON WHERE button_no = 'EQPDF')
;

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCourseList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CREATE' ),'LIST','생성','930','Y','N','Y','N','CREATE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCourseList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'DELETE' ),'LIST','삭제','940','Y','Y','Y','N','DELETE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCourseList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','화면설정','950','Y','Y','Y','N','SETTING','BUTTON');

INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCourseDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING'),'DETAIL','화면설정','990','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCourseDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CLOSE' ),'DETAIL','닫기','120','Y','Y','Y','N','CLOSE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCourseDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SAVE' ),'DETAIL','저장','700','Y','Y','Y','N','SAVE','BUTTON');

/*2018-05-23 KAC 김영완 생성*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngEqTypeList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','검색','100','Y','N','Y','N','SEARCH','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngEqTypeList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'FILTER','화면설정','110','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngEqTypeList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CREATE' ),'LIST','생성','930','Y','N','Y','N','CREATE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngEqTypeList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'DELETE' ),'LIST','삭제','940','Y','N','Y','N','DELETE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngEqTypeList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','화면설정','950','Y','N','Y','N','SETTING','BUTTON');

INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngEqTypeDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING'),'DETAIL','화면설정','990','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngEqTypeDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CLOSE' ),'DETAIL','닫기','120','Y','N','Y','N','CLOSE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngEqTypeDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SAVE' ),'DETAIL','저장','700','Y','N','Y','N','SAVE','BUTTON');

INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduMngEqTypeList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','검색','100','Y',' N','Y','N','SEARCH','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduMngEqTypeList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'FILTER','화면설정','110','Y','N','Y','N','SETTING','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduMngEqTypeList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SELECT' ),'LIST','데이타선택하기','500','Y',' N','Y','N','SELECT','BUTTON');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-23 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------   
/** 2018-05-24 김영완 KAC*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CONFIRM' ),'DETAIL','확정','106','Y','Y','Y','N','CONFIRM','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'REJECT' ),'DETAIL','반려','107','Y','Y','Y','N','REJECT','BUTTON');

/*2018-05-25 KAC 김영완 생성*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngStopCertList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','검색','100','Y','N','Y','N','SEARCH','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngStopCertList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'FILTER','화면설정','110','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngStopCertList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','화면설정','950','Y','Y','Y','N','SETTING','BUTTON');

UPDATE
      TAPGBTN
SET
      is_use = 'N'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name LIKE 'eduYearPlanHdrList')
AND   key_no = 'DELETE'
AND   button_loc = 'LIST'
;

UPDATE
      TAPGBTN
SET
      is_use = 'N'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name LIKE 'eduCourseList')
AND   key_no = 'DELETE'
AND   button_loc = 'LIST'
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-29 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------  
/*2018-05-29 KAC 김영완 생성*/
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCourseList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','화면설정','950','Y','Y','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCourseList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','EXCEL','910','Y','N','Y','N','EXCEL','BUTTON');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','검색','100','Y','N','Y','N','SEARCH','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'FILTER','화면설정','110','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','EXCEL','920','Y','N','Y','N','EXCEL','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CREATE' ),'LIST','생성','930','Y','N','Y','N','CREATE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'DELETE' ),'LIST','삭제','940','Y','Y','Y','N','DELETE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','화면설정','950','Y','Y','Y','N','SETTING','BUTTON');

INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING'),'DETAIL','화면설정','990','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CLOSE' ),'DETAIL','닫기','120','Y','Y','Y','N','CLOSE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SAVE' ),'DETAIL','저장','700','Y','Y','Y','N','SAVE','BUTTON');

/*2018-05-30 KAC 김영완 생성*/
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetSpList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','화면설정','950','Y','Y','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanTargetSpList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','EXCEL','910','Y','N','Y','N','EXCEL','BUTTON');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-31 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-31 KAC 김영완 생성*/
UPDATE
      TAPGBTN
SET
      is_use = 'Y'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name LIKE 'eduYearPlanHdrList')
AND   key_no = 'DELETE'
AND   button_loc = 'LIST'
;

UPDATE
      TAPGBTN
SET
      is_use = 'N'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name LIKE 'eduYearPlanHdrDetail')
AND   key_no IN ('APPRO', 'APPRHIST', 'EDUTRA2', 'REVISION', 'REVISIONHISTORY', 'REVCOMPLETED')
AND   button_loc = 'DETAIL'
;

UPDATE
      TAPGBTN
SET
      is_use = 'N'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name LIKE 'eduYearPlanCrsList')
AND   key_no IN ('DELETE', 'CREATE')
AND   button_loc = 'LIST'
;

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngToolList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','EXCEL','910','Y','N','Y','N','EXCEL','BUTTON');

/*2018-06-05 KAC 차한결 생성*/
UPDATE TAPGBTN set key_no = 'ADDFINFO'
WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmListDInsPointList')
AND key_no = 'STDCHSELECT'
;

/*2018-06-05 KAC 김영완 생성*/
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
SELECT
      sqapgbtn_id.NEXTVAL AS pgbtn_id
      ,(SELECT page_id FROM TAPAGE WHERE file_name = 'maEqItMstrList') AS page_id
      , button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type
FROM  TAPGBTN
WHERE 1=1 
AND  page_id =  (SELECT page_id FROM TAPAGE WHERE file_name = 'maEqUtilityMstrList')
;
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
SELECT
      sqapgbtn_id.NEXTVAL AS pgbtn_id
      ,(SELECT page_id FROM TAPAGE WHERE file_name = 'maEqItMstrDetail') AS page_id
      , button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type
FROM  TAPGBTN
WHERE 1=1 
AND  page_id =  (SELECT page_id FROM TAPAGE WHERE file_name = 'maEqUtilityMstrDetail')
;
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
SELECT
      sqapgbtn_id.NEXTVAL AS pgbtn_id
      ,(SELECT page_id FROM TAPAGE WHERE file_name = 'maEqItDocLibList') AS page_id
      , button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type
FROM  TAPGBTN
WHERE 1=1 
AND  page_id =  (SELECT page_id FROM TAPAGE WHERE file_name = 'maEqUtilityDocLibList')
;
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
SELECT
      sqapgbtn_id.NEXTVAL AS pgbtn_id
      ,(SELECT page_id FROM TAPAGE WHERE file_name = 'maEqItDocLibDetail') AS page_id
      , button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type
FROM  TAPGBTN
WHERE 1=1 
AND  page_id =  (SELECT page_id FROM TAPAGE WHERE file_name = 'maEqUtilityDocLibDetail')
;

/*2018-06-06 KAC 김영완 생성*/
UPDATE
      TAPGBTN
SET
      key_no = 'EQITLIST'
      ,REMARK = '정보통신현황'
      ,is_use = 'Y'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'maEqItMstrList')
AND   key_no = 'EQUTILLIST'
;
UPDATE
      TAPGBTN
SET
      is_use = 'Y'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'maEqUtilityMstrList')
AND   key_no = 'EQUTILLIST'
;
UPDATE
      TAPGBTN
SET
      is_use = 'Y'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'maEqBuildingMstrList')
AND   key_no = 'EQBUILDLIST'
;
UPDATE
      TAPGBTN
SET
      is_use = 'Y'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'maEqToolMstrList')
AND   key_no = 'EQTOOLLIST'
;
UPDATE
      TAPGBTN
SET
      is_use = 'Y'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'maEqPartMstrList')
AND   key_no = 'EQSERIALLIST'
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-07 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-07 KAC 김영완 생성*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrMngPtList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','검색','100','Y','N','Y','N','SEARCH','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrMngPtList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'FILTER','화면설정','110','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrMngPtList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COPYMNGPT' ),'LIST','파티션이동','930','Y','N','Y','N','COPYMNGPT','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrMngPtList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'DELETE' ),'LIST','삭제','940','Y','Y','Y','N','DELETE','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrMngPtList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','화면설정','950','Y','Y','Y','N','SETTING','BUTTON');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-11 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-13 KAC 김영완 생성*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','검색','100','Y','N','Y','N','SEARCH','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'FILTER','화면설정','110','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','EXCEL','920','Y','N','Y','N','EXCEL','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','화면설정','950','Y','Y','Y','N','SETTING','BUTTON');

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING'),'DETAIL','화면설정','990','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CLOSE' ),'DETAIL','닫기','120','Y','Y','Y','N','CLOSE','BUTTON');

INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsPointList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','EXCEL','920','Y','N','Y','N','EXCEL','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsPointList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','화면설정','950','Y','Y','Y','N','SETTING','BUTTON');

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsPointDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING'),'DETAIL','화면설정','990','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPastDInsPointDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CLOSE' ),'DETAIL','닫기','120','Y','Y','Y','N','CLOSE','BUTTON');

/*2018-06-13 KAC 김영완 생성*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmPastDInsMonthList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','검색','100','Y','N','Y','N','SEARCH','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmPastDInsMonthList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'FILTER','화면설정','110','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmPastDInsMonthList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','EXCEL','920','Y','N','Y','N','EXCEL','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmPastDInsMonthList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','화면설정','950','Y','Y','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmPastDInsMonthList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'PMSTD' ),'LIST','기준서','900','Y','Y','Y','N','PMSTD','BUTTON');

INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtPoDetail') ,(select aa.button_id from tabutton aa where aa.button_no = 'COLSETTING' ),'DETAIL','화면설정','990','Y','N','Y','N','SETTING','BUTTON'); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-04 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-11 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-13 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-08-10 차한결 KAC*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtStckChargList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','EXCEL','910','Y','Y','Y','N','EXCEL','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtStckChargList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','Setting','950','Y','Y','Y','N','SETTING','BUTTON');

 /** 2018-08-16 차한결 KAC*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetListFuncinsHistList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','EXCEL','910','Y','Y','Y','N','EXCEL','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetListFuncinsHistList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','Setting','950','Y','Y','Y','N','SETTING','BUTTON');

 /** 2018-08-23 차한결 KAC*/
 UPDATE TAPGBTN set is_use = 'N'
WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'maWoDayRptRInsList')
AND key_no = 'OPEN'
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-23 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-08-27 차한결 KAC*/
UPDATE TAPGBTN set is_use = 'N'
WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'appPrcList')
AND key_no = 'SETTING'
;

UPDATE TAPGBTN set is_use = 'N'
WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'appPrcList')
AND key_no = 'EXCEL'
;

UPDATE TAPGBTN set is_use = 'N'
WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'appPrcList')
AND key_no = 'OPEN'
;

UPDATE TAPGBTN set is_use = 'N'
WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'appPrcList')
AND key_no = 'APPRLINE'
;

UPDATE TAPGBTN set is_chkauth = 'Y'
WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmiRInsList')
AND key_no = 'OPEN'
;

UPDATE TAPGBTN set is_chkauth = 'Y'
WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmiPointList')
AND key_no = 'OPEN'
;

INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmTrendChart') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','Setting','950','Y','Y','Y','N','SETTING','BUTTON');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-27 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-08-28 차한결 KAC*/
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiRsltHistList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','EXCEL','910','Y','Y','Y','N','EXCEL','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiRsltHistList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','Setting','950','Y','Y','Y','N','SETTING','BUTTON');
 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-28 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
  /** 2018-09-03 차한결 KAC*/
 UPDATE TAPGBTN set is_use = 'Y', is_chkauth='Y'
WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmiFuncInsList')
AND key_no = 'OPEN'
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-09-06 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-09-11 차한결 KAC*/
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRInsDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'WITHDRAW' ),'DETAIL','회수','400','Y','Y','Y','N','WITHDRAW','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRInsDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'REAPPROVAL' ),'DETAIL','재결재','300','Y','Y','Y','N','REAPPROVAL','BUTTON');
 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-09-13 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-09-19 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 
/* 2018-09-28 김은아 KAC */
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtStckPutDateList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','Excel다운로드','100','Y','Y','Y','N','EXCEL','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtStckPutDateList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','Grid사용자설정','150','Y','Y','Y','N','SETTING','BUTTON'); 

/* 2018-10-01 김은아 KAC */
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMachMstrFunCheckList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','Excel다운로드','100','Y','N','Y','N','EXCEL','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMachMstrFunCheckList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','Grid사용자설정','150','Y','N','Y','N','SETTING','BUTTON'); 

/* 2018-10-01 김남현 KAC */
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocDataSendMailLocList') ,(select aa.button_id from tabutton aa where aa.button_no = 'CREATE' ),'LIST','신규생성하기','930','Y','Y','Y','N','CREATE','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocDataSendMailLocList') ,(select aa.button_id from tabutton aa where aa.button_no = 'DELETE' ),'LIST','삭제하기','940','Y','Y','Y','N','DELETE','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocDataSendMailLocList') ,(select aa.button_id from tabutton aa where aa.button_no = 'SETTING' ),'LIST','Grid사용자설정','950','Y','N','Y','N','SETTING','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocDataSendMailLocDetail') ,(select aa.button_id from tabutton aa where aa.button_no = 'SAVE' ),'DETAIL','자료저장하기','945','Y','Y','Y','N','SAVE','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocDataSendMailLocDetail') ,(select aa.button_id from tabutton aa where aa.button_no = 'COLSETTING' ),'DETAIL','화면설정','950','Y','N','Y','N','SETTING','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocDataSendMailLocDetail') ,(select aa.button_id from tabutton aa where aa.button_no = 'CLOSE' ),'DETAIL','화면닫기','990','Y','N','Y','N','CLOSE','BUTTON');

/* 2018-10-02 차한결 KAC */
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiRInsDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CANCONFIRM' ),'DETAIL','확정취소','400','Y','Y','Y','N','CANCONFIRM','BUTTON');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-02 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/* 2018-10-02 이지수 KAC */
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultBmRplMstrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'APPROVAL' ),'DETAIL','결재','200','Y','Y','Y','N','APPRO','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultBmRplMstrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'REAPPROVAL' ),'DETAIL','재결재','300','Y','Y','Y','N','REAPPROVAL','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultBmRplMstrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'WITHDRAW' ),'DETAIL','회수','400','Y','Y','Y','N','WITHDRAW','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultBmRprMstrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'APPROVAL' ),'DETAIL','결재','200','Y','Y','Y','N','APPRO','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultBmRprMstrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'REAPPROVAL' ),'DETAIL','재결재','300','Y','Y','Y','N','REAPPROVAL','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultBmRprMstrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'WITHDRAW' ),'DETAIL','회수','400','Y','Y','Y','N','WITHDRAW','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultPmRplMstrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'APPROVAL' ),'DETAIL','결재','200','Y','Y','Y','N','APPRO','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultPmRplMstrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'REAPPROVAL' ),'DETAIL','재결재','300','Y','Y','Y','N','REAPPROVAL','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultPmRplMstrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'WITHDRAW' ),'DETAIL','회수','400','Y','Y','Y','N','WITHDRAW','BUTTON');

/** 2018-10-03 김은아 KAC */
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrCalList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'OPEN' ),'LIST','세부정보열기','100','Y','N','Y','N','OPEN','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrCalList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CREATE' ),'LIST','신규생성하기','110','Y','N','Y','N','CREATE','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrCalList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'DELETE' ),'LIST','삭제하기','120','Y','N','Y','N','DELETE','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrCalList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','Excel다운로드','130','Y','N','Y','N','EXCEL','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrCalList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','Grid사용자설정','140','Y','N','Y','N','SETTING','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrCalDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SAVE' ),'DETAIL','자료저장하기','100','Y','N','Y','N','SAVE','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrCalDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'DETAIL','화면설정','110','Y','N','Y','N','SETTING','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrCalDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CLOSE' ),'DETAIL','화면닫기','120','Y','N','Y','N','CLOSE','BUTTON'); 

/** 2018-10-05 이지수 KAC*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','자료검색하기','100','Y','N','Y','N','SEARCH','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'FILTER','항목정의','990','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'DATAUPLOAD' ),'LIST','데이터 반영','100','Y','Y','Y','N','DATAUPLOAD','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'TEMPLATE' ),'LIST','템플릿 가져오기','200','Y','N','Y','N','TEMPLATE','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SELECTFILE' ),'LIST','파일선택','300','Y','Y','Y','N','SELECTFILE','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'OPEN' ),'LIST','세부정보열기','400','Y','N','Y','N','OPEN','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'DELETE' ),'LIST','삭제하기','500','Y','Y','Y','N','DELETE','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','Excel다운로드','900','Y','N','Y','N','EXCEL','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','Grid사용자설정','990','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataUploadDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'UPLOAD' ),'DETAIL','업로드','500','Y','N','Y','N','UPLOAD','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataUploadDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'DETAIL','화면설정','950','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataUploadDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CLOSE' ),'DETAIL','화면닫기','990','Y','N','Y','N','CLOSE','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'UPLOAD' ),'DETAIL','업로드','500','Y','Y','Y','N','UPLOAD','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SAVE' ),'DETAIL','자료저장하기','945','Y','Y','Y','N','SAVE','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrExldataDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CLOSE' ),'DETAIL','화면닫기','990','Y','N','Y','N','CLOSE','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','자료검색하기','100','Y','N','Y','N','SEARCH','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'FILTER','화면설정','990','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'OPEN' ),'LIST','세부정보열기','920','Y','N','Y','N','OPEN','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CREATE' ),'LIST','신규생성하기','930','Y','N','Y','N','CREATE','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'DELETE' ),'LIST','삭제하기','940','Y','N','Y','N','DELETE','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','Excel다운로드','950','Y','N','Y','N','EXCEL','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','Grid사용자설정','960','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CONFIRM' ),'DETAIL','테이블생성 확정하기','500','Y','N','Y','N','CONFIRM','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'DROP' ),'DETAIL','테이블생성취소','510','Y','N','Y','N','DROP','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SAVE' ),'DETAIL','자료저장하기','945','Y','N','Y','N','SAVE','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'DETAIL','Grid사용자설정','950','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CLOSE' ),'DETAIL','화면닫기','990','Y','N','Y','N','CLOSE','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataColList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','자료검색하기','100','Y','N','Y','N','SEARCH','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataColList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'FILTER','화면설정','900','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataColList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'OPEN' ),'LIST','세부정보열기','100','Y','N','Y','N','OPEN','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataColList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CREATE' ),'LIST','신규생성하기','900','Y','N','Y','N','CREATE','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataColList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'DELETE' ),'LIST','삭제하기','945','Y','N','Y','N','DELETE','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataColList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','Excel다운로드','950','Y','N','Y','N','EXCEL','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataColList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','Grid사용자설정','990','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataColDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SAVE' ),'DETAIL','자료저장하기','100','Y','N','Y','N','SAVE','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataColDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'DETAIL','Grid사용자설정','900','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultProgramUploadDataColDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CLOSE' ),'DETAIL','화면닫기','945','Y','N','Y','N','CLOSE','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovExcelTabAcList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','검색','10','Y','N','Y','N','SEARCH','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovExcelTabAcList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'FILTER','화면설정','990','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovExcelTabAcList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SELECT' ),'LIST','선택','10','Y','N','Y','N','SELECT','BUTTON');

/** 2018-10-05 김남현 KAC*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'workPmiRInsDetail') ,(select aa.button_id from tabutton aa where aa.button_no = 'CANCONFIRM' ),'DETAIL','확정취소','400','Y','Y','Y','N','CANCONFIRM','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'workPmiDInsDetail') ,(select aa.button_id from tabutton aa where aa.button_no = 'CANCONFIRM' ),'DETAIL','확정취소','400','Y','Y','Y','N','CANCONFIRM','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'workPmiFuncInsDetail') ,(select aa.button_id from tabutton aa where aa.button_no = 'CANCONFIRM' ),'DETAIL','확정취소','400','Y','Y','Y','N','CANCONFIRM','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'workPmiFInsDetail') ,(select aa.button_id from tabutton aa where aa.button_no = 'CANCONFIRM' ),'DETAIL','확정취소','400','Y','Y','Y','N','CANCONFIRM','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmiRadioInsDetail') ,(SELECT aa.button_id FROM tabutton aa WHERE aa.button_no = 'CANCONFIRM' ),'DETAIL','확정취소','400','Y','Y','Y','N','CANCONFIRM','BUTTON'); 

/** 2018-10-06 차한결 KAC*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmRInsYearList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COMPREPORT' ),'LIST','예방점검실적표(년간)','200','Y','Y','Y','N','COMPREPORT','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmRInsMonthList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COMPREPORT' ),'LIST','예방점검실적표(월간)','200','Y','Y','Y','N','COMPMONREPORT','BUTTON');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-06 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/** 2018-10-10 이지수 KAC*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtBuyReqHdrList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SAPEXL' ),'LIST','SAP양식','942','Y','N','Y','N','SAPEXL','BUTTON');

/** 2018-10-12 이지수 KAC*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmRInsYearList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'APPINTF' ),'LIST','승인요청(SKN)','030','Y','Y','Y','N','APPINTF','BUTTON');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-12 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-10-16 김은아 추가 KAC */
UPDATE TAPGBTN SET ord_no = 950 WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'maWoResultBmRprMstrDetail') AND key_no = 'NOTAM';
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultBmRprMstrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CANCONFIRM' ),'DETAIL','확정취소','120','Y','N','Y','N','CANCONFIRM','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultBmRplMstrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CANCONFIRM' ),'DETAIL','확정취소','120','Y','N','Y','N','CANCONFIRM','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultPmRplMstrDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CANCONFIRM' ),'DETAIL','확정취소','120','Y','N','Y','N','CANCONFIRM','BUTTON'); 

/** 2018-10-16 김남현 KAC*/
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduUserWorkList') ,(SELECT button_id FROM tabutton aa WHERE aa.button_no = 'INSERTWORKPERS' ),'LIST','현장배치가능자','900','Y','Y','Y','N','INSERTWORKPERS','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maEqMachMstrDetail') ,(SELECT aa.button_id FROM tabutton aa WHERE aa.button_no = 'LOCMANAGEREG' ),'DETAIL','시설물대장을지','400','Y','Y','Y','N','LOCMANAGEREG','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'ASMNGREPORT' ),'LIST','운용현황분석표','500','Y','Y','Y','N','ASMNGREPORT','BUTTON');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-17 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 /** 2018-10-19 김정우 */
  insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaMFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'SELECT' ), 'LIST', '기존문서선택', '550','Y','N','Y','N','selDoc','BUTTON');
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaMFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'SEARCH' ),'FILTER','자료검색하기','100','Y','N','Y','N','SEARCH','BUTTON');
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaMFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'EXCEL' ),'LIST','Excel다운로드','910','Y','N','Y','N','EXCEL','BUTTON'); 
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaMFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'OPEN' ),'LIST','세부정보열기','920','Y','N','Y','N','OPEN','BUTTON'); 
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaMFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'CREATE' ),'LIST','신규생성하기','930','Y','N','Y','N','newDoc','BUTTON');  
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaMFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'DELETE' ),'LIST','삭제하기','940','Y','N','Y','N','DELETE','BUTTON'); 
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaMFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'SETTING' ),'LIST','Grid사용자설정','950','Y','N','Y','N','SETTING','BUTTON'); 

 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaMFinsDocLibDetail') ,(select aa.button_id from tabutton aa where aa.button_no = 'SAVE' ),'','자료저장하기','945','Y','N','Y','N','SAVE','BUTTON'); 
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaMFinsDocLibDetail') ,(select aa.button_id from tabutton aa where aa.button_no = 'CLOSE' ),'','화면닫기','990','Y','N','Y','N','CLOSE','BUTTON');
 
  insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaYFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'SELECT' ), 'LIST', '기존문서선택', '550','Y','N','Y','N','selDoc','BUTTON');
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaYFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'SEARCH' ),'FILTER','자료검색하기','100','Y','N','Y','N','SEARCH','BUTTON');
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaYFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'EXCEL' ),'LIST','Excel다운로드','910','Y','N','Y','N','EXCEL','BUTTON'); 
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaYFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'OPEN' ),'LIST','세부정보열기','920','Y','N','Y','N','OPEN','BUTTON'); 
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaYFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'CREATE' ),'LIST','신규생성하기','930','Y','N','Y','N','newDoc','BUTTON');  
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaYFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'DELETE' ),'LIST','삭제하기','940','Y','N','Y','N','DELETE','BUTTON'); 
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaYFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'SETTING' ),'LIST','Grid사용자설정','950','Y','N','Y','N','SETTING','BUTTON'); 

 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaYFinsDocLibDetail') ,(select aa.button_id from tabutton aa where aa.button_no = 'SAVE' ),'','자료저장하기','945','Y','N','Y','N','SAVE','BUTTON'); 
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaYFinsDocLibDetail') ,(select aa.button_id from tabutton aa where aa.button_no = 'CLOSE' ),'','화면닫기','990','Y','N','Y','N','CLOSE','BUTTON');
 
  insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaWFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'SELECT' ), 'LIST', '기존문서선택', '550','Y','N','Y','N','selDoc','BUTTON');
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaWFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'SEARCH' ),'FILTER','자료검색하기','100','Y','N','Y','N','SEARCH','BUTTON');
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaWFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'EXCEL' ),'LIST','Excel다운로드','910','Y','N','Y','N','EXCEL','BUTTON'); 
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaWFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'OPEN' ),'LIST','세부정보열기','920','Y','N','Y','N','OPEN','BUTTON'); 
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaWFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'CREATE' ),'LIST','신규생성하기','930','Y','N','Y','N','newDoc','BUTTON');  
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaWFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'DELETE' ),'LIST','삭제하기','940','Y','N','Y','N','DELETE','BUTTON'); 
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaWFinsDocLibList') ,(select aa.button_id from tabutton aa where aa.button_no = 'SETTING' ),'LIST','Grid사용자설정','950','Y','N','Y','N','SETTING','BUTTON'); 

 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaWFinsDocLibDetail') ,(select aa.button_id from tabutton aa where aa.button_no = 'SAVE' ),'','자료저장하기','945','Y','N','Y','N','SAVE','BUTTON'); 
 insert into tapgbtn(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 values(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqQnaWFinsDocLibDetail') ,(select aa.button_id from tabutton aa where aa.button_no = 'CLOSE' ),'','화면닫기','990','Y','N','Y','N','CLOSE','BUTTON');
 
 /** 2018-10-20 김남현 */
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocCntrCdDetail') ,(select aa.button_id from tabutton aa where aa.button_no = 'SENDMAIL' ),'DETAIL','메일발송','940','Y','Y','Y','N','SENDMAIL','BUTTON');

/** 2018-10-20 김정우 */
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
 VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoPmwResultMstrList')  ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'WOPDF' ),'LIST','검색','850','Y','N','Y','N','WOPDF','BUTTON');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-24 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-25 운영서버 적용*/ 
--------------------------------------------------------------------------------------------------------------------------------------------------- 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-29 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-11-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-07 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-12-17 차한결 */
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmRInsMonthList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'APPINTF' ),'LIST','승인요청(SKN)','710','Y','Y','Y','N','APPINTF','BUTTON');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-27 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-01-04 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2019-02-12 차한결 */
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'DELETE' ),'LIST','삭제','940','Y','Y','Y','N','DELETE','BUTTON'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-02-12 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-02-25 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-04-09 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2019-05-21 차한결 */
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','검색','100','Y','Y','Y','N','SEARCH','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'OPEN' ),'LIST','상세보기','920','Y','Y','Y','N','OPEN','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CREATE' ),'LIST','생성','930','Y','Y','Y','N','CREATE','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'DELETE' ),'LIST','삭제','940','Y','Y','Y','N','DELETE','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','Excel','945','Y','Y','Y','N','EXCEL','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','Setting','950','Y','Y','Y','N','SETTING','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'FILTER','Setting','990','Y','N','Y','N','SETTING','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CONFIRM' ),'DETAIL','확정','940','Y','Y','Y','N','CONFIRM','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SAVE' ),'DETAIL','저장','945','Y','Y','Y','N','SAVE','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'DETAIL','Setting','990','Y','N','Y','N','SETTING','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CLOSE' ),'DETAIL','닫기','990','Y','Y','Y','N','CLOSE','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDocLibList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','검색','100','Y','N','Y','N','SEARCH','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDocLibList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SELECT' ),'LIST','기존파일선택','550','Y','N','Y','N','selDoc','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDocLibList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','Excel','910','Y','N','Y','N','EXCEL','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDocLibList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'OPEN' ),'LIST','상세보기','920','Y','N','Y','N','OPEN','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDocLibList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CREATE' ),'LIST','신규파일등록','930','Y','N','Y','N','newDoc','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDocLibList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'DELETE' ),'LIST','삭제','940','Y','N','Y','N','DELETE','BUTTON'); 
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDocLibList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','Setting','950','Y','N','Y','N','SETTING','BUTTON');
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDocLibDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SAVE' ),'','자료저장하기','945','Y','N','Y','N','SAVE','BUTTON');
 INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, remark, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMromanDocLibDetail') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'CLOSE' ),'','화면닫기','990','Y','N','Y','N','CLOSE','BUTTON'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-05-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------