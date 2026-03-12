---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-01 KAC 김은아 최초 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/* 2018-10-01 김은아 KAC */
UPDATE TAPGFIELD SET DISPLAY_YN = 'Y'  WHERE page_id = (SELECT page_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmiDInsList')) AND KEY_NO = 'pmType';
UPDATE TAPGFIELD SET DISPLAY_YN = 'Y'  WHERE page_id = (SELECT page_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmiRInsList')) AND KEY_NO = 'pmType';
UPDATE TAPGFIELD SET DISPLAY_YN = 'Y'  WHERE page_id = (SELECT page_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmiFuncInsList')) AND KEY_NO = 'pmType';
UPDATE TAPGFIELD SET DISPLAY_YN = 'Y'  WHERE page_id = (SELECT page_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmiFInsList')) AND KEY_NO = 'pmType';
UPDATE TAPGFIELD SET DISPLAY_YN = 'Y'  WHERE page_id = (SELECT page_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'workPmiRadioInsList')) AND KEY_NO = 'pmType';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-02 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/* 2018-10-03 김은아 KAC */
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn) VALUES(sqapgfield_id.nextval, (select a.page_id from tapage a where a.file_name = 'maEqToolMstrDetail'), 'MaEqToolMstrCalDetailDTO.caliNo','교정번호','N','10','N','LABEL','caliNo','N','','N'); 
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn) VALUES(sqapgfield_id.nextval, (select a.page_id from tapage a where a.file_name = 'maEqToolMstrDetail'), 'MaEqToolMstrCalDetailDTO.planCalDate','교정일자','N','30','N','LABEL','planCalDate','N','','N'); 
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn) VALUES(sqapgfield_id.nextval, (select a.page_id from tapage a where a.file_name = 'maEqToolMstrDetail'), 'MaEqToolMstrCalDetailDTO.contents','내용','N','40','N','LABEL','contents','N','','N'); 
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn) VALUES(sqapgfield_id.nextval, (select a.page_id from tapage a where a.file_name = 'maEqToolMstrDetail'), 'MaEqToolMstrCalDetailDTO.caliEnterprise','교정업체명','N','50','N','LABEL','caliEnterprise','N','','N'); 
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn) VALUES(sqapgfield_id.nextval, (select a.page_id from tapage a where a.file_name = 'maEqToolMstrDetail'), 'MaEqToolMstrCalDetailDTO.remark','비고','N','60','N','LABEL','remark','N','','N'); 
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn) VALUES(sqapgfield_id.nextval, (select a.page_id from tapage a where a.file_name = 'maEqToolMstrDetail'), 'MaEqToolMstrCalDetailDTO.eqToolHistId','계측기이력정보','Y','70','Y','LABEL','eqToolHistId','N','','N'); 
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn) VALUES(sqapgfield_id.nextval, (select a.page_id from tapage a where a.file_name = 'maEqToolMstrDetail'), 'MaEqToolMstrCalDetailDTO.equipId','설비ID','Y','80','Y','LABEL','equipId','N','','N'); 
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn) VALUES(sqapgfield_id.nextval, (select a.page_id from tapage a where a.file_name = 'maEqToolMstrDetail'), 'MaEqToolMstrCalDetailDTO.stepNum','순번','N','20','N','LABEL','seqNo','N','','N'); 

/* 2018-10-05 김은아 KAC */
insert into TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn) values(sqapgfield_id.nextval, (select a.page_id from tapage a where a.file_name = 'workPmiDInsList'), 'WorkPmiDInsCommonDTO.filterWorkNumberDesc','회차','N','90','N','LABEL','calibPointType','N','','N'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-06 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/* 2018-10-12 김은아 KAC */
UPDATE TAPGFIELD SET CHECK_YN = 'Y' WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'maPtStckList') AND KEY_NO = 'wname';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-12 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-17 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/**2018-10-19 김정우 */

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn)
 VALUES(sqapgfield_id.nextval, (select a.page_id from tapage a where a.file_name = 'maEqToolMstrDetail'), 'maEqToolMstrDetailDTO.cycle','주기','N','245','Y','LABEL','cycleDesc','N','','N'); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 
/**2018-10-21 김정우 */
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn)
 VALUES(sqapgfield_id.nextval, (select a.page_id from tapage a where a.file_name = 'kacBdDetail'), 'kacBdDetailDTO.obstaclesDesc','장애장치명','N','147','Y','LABEL','obstaclesDesc','N','','N'); 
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
 /**2018-12-13 차한결 */
 DELETE FROM TAPGFIELD x
WHERE page_id = (SELECT page_id FROM TAPAGE  WHERE file_name = 'maWoDayRptRInsList')
and field_id in ('maWoDayRptCommonDTO.filterWorkKindDesc','maWoDayRptCommonDTO.filterWoTypeDesc','maWoDayRptCommonDTO.filterPmTypeDesc'); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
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
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-04-09 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/**2019-04-22 김남현 */
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn)  VALUES(sqapgfield_id.NEXTVAL, (SELECT a.page_id FROM tapage a WHERE a.file_name = 'maEqMachMstrList'), 'maEqMstrCommonDTO.filterEqFamily','시설분류','N','190','Y','LABEL','eqFamily','N','','N');
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn)  VALUES(sqapgfield_id.NEXTVAL, (SELECT a.page_id FROM tapage a WHERE a.file_name = 'maEqMachMstrDetail'), 'maEqMstrDetailDTO.eqFamilyDesc','시설분류','N','210','Y','LABEL','eqFamily','N','','N');
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn)  VALUES(sqapgfield_id.NEXTVAL, (SELECT a.page_id FROM tapage a WHERE a.file_name = 'maEqPartMstrList'), 'maEqMstrCommonDTO.filterEqFamily','시설분류','N','110','Y','LABEL','eqFamily','N','','N');
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn)  VALUES(sqapgfield_id.NEXTVAL, (SELECT a.page_id FROM tapage a WHERE a.file_name = 'maEqPartMstrDetail'), 'maEqMstrDetailDTO.eqFamilyDesc','시설분류','N','210','Y','LABEL','eqFamily','N','','N');
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn)  VALUES(sqapgfield_id.NEXTVAL, (SELECT a.page_id FROM tapage a WHERE a.file_name = 'maEqToolMstrList'), 'maEqMstrCommonDTO.filterEqFamily','시설분류','N','180','Y','LABEL','eqFamily','N','','N');
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn)  VALUES(sqapgfield_id.NEXTVAL, (SELECT a.page_id FROM tapage a WHERE a.file_name = 'maEqToolMstrDetail'), 'maEqMstrDetailDTO.eqFamilyDesc','시설분류','N','248','Y','LABEL','eqFamily','N','','N');
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn)  VALUES(sqapgfield_id.NEXTVAL, (SELECT a.page_id FROM tapage a WHERE a.file_name = 'maEqBuildingMstrList'), 'maEqMstrCommonDTO.filterEqFamily','시설분류','N','160','Y','LABEL','eqFamily','N','','N');
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn)  VALUES(sqapgfield_id.NEXTVAL, (SELECT a.page_id FROM tapage a WHERE a.file_name = 'maEqBuildingMstrDetail'), 'maEqMstrDetailDTO.eqFamilyDesc','시설분류','N','217','Y','LABEL','eqFamily','N','','N');
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn)  VALUES(sqapgfield_id.NEXTVAL, (SELECT a.page_id FROM tapage a WHERE a.file_name = 'maEqMstrList'), 'maEqMstrCommonDTO.filterEqFamily','시설분류','N','180','Y','LABEL','eqFamily','N','','N');
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn)  VALUES(sqapgfield_id.NEXTVAL, (SELECT a.page_id FROM tapage a WHERE a.file_name = 'maEqUtilityMstrList'), 'maEqMstrCommonDTO.filterEqFamily','시설분류','N','180','Y','LABEL','eqFamily','N','','N');
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn)  VALUES(sqapgfield_id.NEXTVAL, (SELECT a.page_id FROM tapage a WHERE a.file_name = 'maEqUtilityMstrDetail'), 'maEqMstrDetailDTO.eqFamilyDesc','시설분류','N','213','Y','LABEL','eqFamily','N','','N');
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn)  VALUES(sqapgfield_id.NEXTVAL, (SELECT a.page_id FROM tapage a WHERE a.file_name = 'maEqItMstrList'), 'maEqMstrCommonDTO.filterEqFamily','시설분류','N','180','Y','LABEL','eqFamily','N','','N');
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description,hidden_yn,ord_no,display_yn,key_type,key_no,check_yn,field_option,readonly_yn)  VALUES(sqapgfield_id.NEXTVAL, (SELECT a.page_id FROM tapage a WHERE a.file_name = 'maEqItMstrDetail'), 'maEqMstrDetailDTO.eqFamilyDesc','시설분류','N','213','Y','LABEL','eqFamily','N','','N');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-05-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------