/** 2018-10-05 이지수 KAC*/
INSERT INTO TAEXCELTAB(exceltab_id, exceltab_no, description, table_name, upload_pgm_name, excellist_status, is_use,remark) 
values(sqaexceltab_id.nextval,'EQMACHINE','설비(기계장치)','TYEQMACHINE_EXCEL','SP_MUP_EQMACHINE','C','Y','설비(기계장치) 일괄 업로드시 사용') ;  

INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'10000','순서','SUNBEON','SUNBEON','STRING','30','순번','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'11000','등록수정구분','CU_TYPE','등록수정구분','STRING','20','C:신규생성 U:수정','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'11100','Excel작성번호','EXCEL_NO','Excel작성번호','STRING','100','Excel고유번호 부여, 예방점검, 예방정비에서 이 번호로 찾아감','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'12000','PLANT','PLANT','PLANT','STRING','100','공장명을 기입(ex:평택공장, 화성공장 등)','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'13000','기존 설비번호','OLD_EQ_NO','기존 설비번호','STRING','100','기존설비번호가 존재하면 기입','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'14000','설비번호','ITEM_NO','설비번호','STRING','30','시스템에서 채번한 신규번호, 수정할 경우 기입, 신규생성시 공백','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'15000','설비명','DESCRIPTION','설비명','STRING','100','설비명','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'16000','위치L1','L1','위치L1','STRING','100','위치분류 Level 첫번째 명(Ex:공장명)','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'17000','위치L2','L2','위치L2','STRING','100','위치분류 Level 두번째 명(Ex:공정)','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'18000','위치L3','L3','위치L3','STRING','100','위치분류 Level 세번째 명(Ex:라인)','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'19000','위치L4','L4','위치L4','STRING','100','위치분류 Level 네번째 명','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'20000','위치L5','L5','위치L5','STRING','100','위치분류 Level 다섯번째 명','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'21000','위치L6','L6','위치L6','STRING','100','위치분류 Level 여섯번째 명','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'22000','위치L7','L7','위치L7','STRING','100','위치분류 Level 일곱번째 명','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'23000','위치L8','L8','위치L8','STRING','100','위치분류 Level 여덟번째 명','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'24000','위치L9','L9','위치L9','STRING','100','위치분류 Level 아홉번째 명','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'25000','종류C1','C1','종류C1','STRING','100','종류분류 Level 첫번째 명(Ex:기계설비)','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'26000','종류C2','C2','종류C2','STRING','100','종류분류 Level 두번째 명(Ex:충전기)','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'27000','종류C3','C3','종류C3','STRING','100','종류분류 Level 세번째 명(Ex:자동충전기)','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'28000','종류C4','C4','종류C4','STRING','100','종류분류 Level 네번째 명','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'29000','종류C5','C5','종류C5','STRING','100','종류분류 Level 다섯번째 명','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'30000','설비중요등급','EQ_GRADE','설비중요등급','STRING','100','A,B,C 등의 중요도 ','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'31000','관리부서코드','DEPT_NO','관리부서코드','STRING','100','','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'31100','관리부서명','DEPT_NAME','관리부서명','STRING','100','','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'32000','담당자(정)','MAIN_MNG','담당자(정)','STRING','100','성명','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'33000','담당자(부)','SUB_MNG','담당자(부)','STRING','100','성명','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'34000','구입일자','BUY_DATE','구입일자','STRING','100','일자(Ex: 2001-03-09)','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'35000','설치일자','SETUP_DATE','설치일자','STRING','100','일자(Ex: 2001-03-30)','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'36000','구입금액','BUY_AMT','구입금액','STRING','100','금액(Ex: 2,000,000)','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'37000','내/외자구분','PLF_TYPE','내/외자구분','STRING','100','내자,외자','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'38000','제작사','MAKER','제작사','STRING','100','제작사','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'39000','공급업체','SUPPLIER','공급업체','STRING','100','공급업체','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'40000','제조국','COUNTRY_MAKER','제조국','STRING','100','제조국(한국,일본,독일 등)','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'41000','모델','MODEL_NO','모델','STRING','100','','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'42000','일련번호','SERIAL_NO','일련번호','STRING','100','','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'43000','생산능력(용량)','CAPACITY','생산능력(용량)','STRING','100','','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'44000','전력','UTIL_CAPA','전력','STRING','100','','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'45000','법정설비여부','IS_LAW_EQ','법정설비여부','STRING','100','','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'46000','AS업체명','AS_VENDOR','AS업체명','STRING','100','','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'47000','AS업체담당자','AS_NAME','AS업체담당자','STRING','100','','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'48000','AS업체전화번호','AS_PHONE','AS업체전화번호','STRING','100','','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'49000','회계자산번호','FI_ASSET_NO','회계자산번호','STRING','100','','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'50000','회계자산명','FI_ASSET_DESC','회계자산명','STRING','512','','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'51000','비고','REMARK','비고','STRING','512','','Y','N','N','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'9995','','SKEY_ID','keyID','NUMBER','18','','N','Y','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'9996','','COMP_NO','회사코드','STRING','6','','N','Y','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'9997','','USER_NO','사용자번호','STRING','30','','N','Y','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'9998','','IS_SUCCESS','성공여부','STRING','20','','N','N','Y','Y','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_system,is_system_display,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='EQMACHINE'),'9999','','MESSAGE','알림','STRING','1024','','N','N','Y','Y','Y');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-06 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-10-11 김남현 KAC*/
update TAQUESTION a SET a.user_id = (select b.emp_id from TAUSER b where b.user_id = a.user_id);
update TAANSWER a SET a.user_id = (select b.emp_id from TAUSER b where b.user_id = a.user_id);

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-12 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-10-14 김남현 KAC*/
ALTER TABLE TXMAILREQ MODIFY(MAIL_CONTENT varchar2(4000));

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-17 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-10-24 차한결 KAC*/
UPDATE TAUSER set alarm_view_yn = 'Y';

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
/** 2018-12-05 차한결 */
UPDATE TAEMPWRKSPC set wrkspc_grade = '1'
WHERE 1=1
AND emp_id <> '3140';


UPDATE TAUSRPGFIELD set key_no = 'attachedEquipDesc'
WHERE pgfield_id = (
SELECT pgfield_id FROM TAPGFIELD x
WHERE page_id = (SELECT page_id FROM TAPAGE  WHERE file_name = 'maEqPartMstrList')
AND field_id = 'maEqMstrCommonDTO.filterEquipDesc');

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-07 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-12-26 차한결 */
UPDATE TAPMEQUIP set last_sch_date = '20181226'
WHERE pm_id IN (SELECT pm_id FROM TAPMLST WHERE is_last_version = 'Y' AND is_active = 'Y' AND pm_type IN ('RINS','EINS','DINS'))
;

exec SP_PM_MAKE_SCHEDULE_BYALL('100','4880');

UPDATE TABDLST set bdlst_type = '';
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-27 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2019-01-03 차한결 */
MERGE INTO TAUSER A
using (
        SELECT  
            x.eqloc_id
            ,x.emp_id
            ,z.E                                                     
        FROM TAEDUWORKTABLE x                                                  
              INNER JOIN TADAILYWORKTABLE y ON x.comp_no = y.comp_no AND x.worktable_id = y.worktable_id
              INNER JOIN EQLOCWCODEMAP z ON x.eqloc_id = z.G
        WHERE 1=1                                               
        AND y.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')
        AND x.emp_id IS NOT NULL
) b
ON (
    A.emp_id = b.emp_id
)
WHEN MATCHED THEN 
    UPDATE set A.filter_wcode_id = b.E
; 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-01-04 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2019-01-30 차한결 */
UPDATE TAPMPOINT 
    set pm_group_no = '99930'
        ,step_num = '99930'
WHERE pm_group_no = '24050'
;

UPDATE TAPMPOINT 
    set pm_group_no = '99940'
        ,step_num = '99940'
WHERE pm_group_no = '24060'
;

UPDATE TAPMPOINT 
    set pm_group_no = '99950'
        ,step_num = '99950'
WHERE pm_group_no = '24070'
;

UPDATE TAPMPOINT 
    set pm_group_no = '99960'
        ,step_num = '99960'
WHERE pm_group_no = '24080'
;

UPDATE TAPMPOINT 
    set pm_group_no = '99970'
        ,step_num = '99970'
WHERE pm_group_no = '24090'
;

UPDATE TAPMPOINT 
    set pm_group_no = '99980'
        ,step_num = '99980'
WHERE pm_group_no = '24100'
;

UPDATE TAPMPOINT 
    set pm_group_no = '99990'
        ,step_num = '99990'
WHERE pm_group_no = '24110'
;

UPDATE FUNCINS_TEMP 
    set b = '99930'
WHERE b = '24050'
;

UPDATE FUNCINS_TEMP 
    set b = '99940'
WHERE b = '24060'
;

UPDATE FUNCINS_TEMP 
    set b = '99950'
WHERE b = '24070'
;

UPDATE FUNCINS_TEMP 
    set b = '99960'
WHERE b = '24080'
;

UPDATE FUNCINS_TEMP 
    set b = '99970'
WHERE b = '24090'
;

UPDATE FUNCINS_TEMP 
    set b = '99980'
WHERE b = '24100'
;

UPDATE FUNCINS_TEMP 
    set b = '99990'
WHERE b = '24110'
;

INSERT INTO TAPMPOINT
(                                            
  pm_point_id,                             
  comp_no,            pm_id,                
    check_type,            check_point,        
  check_method,        is_active,             
  is_funcinsrslt,        is_print,            
  pm_group_no,        step_num            
)                                                       
SELECT
    SQAPM_POINT_ID.NEXTVAL 
    ,'100'
    ,A.pm_id AS aId
    ,'SEN'
    ,c.A
    ,'판정'
    ,'Y','Y','Y'
    ,c.b, c.b
FROM 
(SELECT
    pm_id
FROM TAPMLST
WHERE 1=1
AND work_kind = 'FUNCINS'
AND is_last_version = 'Y'
) A
,(SELECT 
    y.pm_id
    ,y.pm_group_no
  FROM TAPMLST x, TAPMPOINT y
  WHERE 1=1
  AND x.pm_id = y.pm_id
  AND work_kind = 'FUNCINS'
  AND is_last_version = 'Y'
  AND y.pm_group_no IS NOT NULL
  AND y.pm_group_no = '99930'
  GROUP BY y.pm_id,  y.pm_group_no
  ) b
  ,FUNCINS_TEMP c
  WHERE 1=1
  AND A.pm_id = b.pm_id(+)
  AND b.pm_id IS NULL
;

/** 2019-02-12 차한결 */
UPDATE TAPMPOINT
set first_std_value = mod_val
    ,check_basis_val = mod_val
WHERE 1=1
AND pm_id IN (SELECT x.pm_id 
                        FROM TAPMLST x
                                  , TAPMEQUIP y
                                  , TAEQUIPMENT z
                     WHERE 1=1
                     AND x.pm_id = y.pm_id
                     AND y.equip_id = z.equip_id
                     AND x.work_kind = 'FUNCINFO'
                     AND x.is_last_version = 'Y'
                     AND z.eqloc_id IN (SELECT eqloc_id FROM TAEQLOC
                                                 start WITH eqloc_id = 1065
                                                 connect BY PRIOR eqloc_id = p_eqloc_id)
                   )
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-02-12 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-02-25 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-04-09 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2019-05-27 차한결 */
UPDATE TAWORKTIMETYPE 
set work_time = '5.5'
WHERE work_group = 'B'
AND work_team = 'BD'
AND ord_no ='40' 
;

UPDATE TAWORKTIMETYPE 
set work_time = '5.5'
WHERE work_group = 'B'
AND work_team = 'BD'
AND ord_no ='10'
;

UPDATE TAWORKTIMETYPE 
set work_time_type = 'D'
WHERE work_group = 'B'
AND work_team = 'BD'
AND ord_no ='20'
;

UPDATE TAWORKTIMETYPE 
set work_time = '5.5'
WHERE work_group = 'B'
AND work_team = 'BC'
AND ord_no ='10' 
;

UPDATE TAWORKTIMETYPE 
set work_time = '5.5'
WHERE work_group = 'B'
AND work_team = 'BC'
AND ord_no ='20'
;

UPDATE TAWORKTIMETYPE 
set work_time_type = 'D'
WHERE work_group = 'B'
AND work_team = 'BC'
AND ord_no ='30'
;

UPDATE TAWORKTIMETYPE 
set work_time = '5.5'
WHERE work_group = 'B'
AND work_team = 'BB'
AND ord_no ='20' 
;

UPDATE TAWORKTIMETYPE 
set work_time = '5.5'
WHERE work_group = 'B'
AND work_team = 'BB'
AND ord_no ='30'
;

UPDATE TAWORKTIMETYPE 
set work_time_type = 'D'
WHERE work_group = 'B'
AND work_team = 'BB'
AND ord_no ='40'
;

UPDATE TAWORKTIMETYPE 
set work_time = '5.5'
WHERE work_group = 'B'
AND work_team = 'BA'
AND ord_no ='30' 
;

UPDATE TAWORKTIMETYPE 
set work_time = '5.5'
WHERE work_group = 'B'
AND work_team = 'BA'
AND ord_no ='40'
;

UPDATE TAWORKTIMETYPE 
set work_time_type = 'D'
WHERE work_group = 'B'
AND work_team = 'BA'
AND ord_no ='10'
;
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-05-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------