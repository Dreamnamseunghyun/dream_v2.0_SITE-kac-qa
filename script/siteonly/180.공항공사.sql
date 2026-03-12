/** 2020-10-23 김영주 */
update tamenu set menu_no = 'ZA000' where key_no = 'MSTRMNG' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZB000' where key_no = 'PMINSMNG' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZC000' where key_no = 'EXAMMNG' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZD000' where key_no = 'REGINS' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZE000' where key_no = 'WORKPMISCHED' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZF000' where key_no = 'PMIRSLTCONF' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZG000' where key_no = 'CERTEDUMNG' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZH000' where key_no = 'PTTMNG' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZI000' where key_no = 'BUDGETMNG' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZJ000' where key_no = 'RESOURCES' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZK000' where key_no = 'REFRO' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZL000' where key_no = 'NOTES' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZN000' where key_no = 'PERSONAL' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZO000' where key_no = 'RCM' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZP000' where key_no = 'SYSMNG' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZQ000' where key_no = 'INTERFACE' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';
update tamenu set menu_no = 'ZR000' where key_no = 'AO000' and p_menu_id = '0' and service_type = 'WEB' and is_use = 'Y';

ALTER TABLE TAPGFIELD ADD SYSTEM_YN varchar2(20) default 'N' ;
ALTER TABLE TAPGFIELD modify SYSTEM_YN  not null;
update tapgfield set SYSTEM_YN = 'N' WHERE 1=1;
ALTER TABLE TAPGFIELD ADD SITE_TYPE varchar2(20) ; 	
COMMENT ON COLUMN TAPGFIELD.SITE_TYPE IS 'Site구분';
ALTER TABLE TAPGFIELD ADD VERSION_INFO varchar2(20) ; 	
COMMENT ON COLUMN TAPGFIELD.VERSION_INFO IS '버전정보';
ALTER TABLE TAPGFIELD ADD BASIC_KEY_TYPE varchar2(20) ; 	
COMMENT ON COLUMN TAPGFIELD.BASIC_KEY_TYPE IS '기본화면레이블 타입';
ALTER TABLE TAPGFIELD ADD BASIC_KEY_NO varchar2(100) ; 	
COMMENT ON COLUMN TAPGFIELD.BASIC_KEY_NO IS '기본화면레이블 번호';
ALTER TABLE TAPGFIELD ADD CRE_DATE varchar2(20) ; 	
COMMENT ON COLUMN TAPGFIELD.CRE_DATE IS '생성일자';
ALTER TABLE TAPGFIELD ADD UPD_DATE varchar2(20) ; 	
COMMENT ON COLUMN TAPGFIELD.UPD_DATE IS '수정일자';

insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','searchOption','조회조건',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','조회조건'); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacAssetSyntSaftyeqList','항행안전시설관리',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','항행안전시설관리'); 
insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacAssetSyntSaftyeqList','항행안전시설관리','항행안전시설관리', 'Y' ,'Y','ML','WEB','PAGE','kacAssetSyntSaftyeqList','ZA101','SITE','1.00','PAGE','kacAssetSyntSaftyeqList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacAssetSyntSaftyeqList') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'FILTER', '950', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacAssetSyntSaftyeqList', 'COLSETTING', 'SITE', '1.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacAssetSyntSaftyeqList') , 'kacAssetSyntSaftyeqDTO.filterStartDate', '조회조건', 'N', '110', 'Y', 'LABEL', 'searchOption', 'Y',   'N',  'kacAssetSyntSaftyeqList',  'N',  'SITE',  '1.00',  'LABEL',  'searchOption', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacAssetSyntSaftyeqList') , 'kacAssetSyntSaftyeqDTO.filterEqLocDesc', '현장명', 'N', '120', 'Y', 'LABEL', 'wname', 'Y',   'N',  'kacAssetSyntSaftyeqList',  'N',  'SITE',  '1.00',  'LABEL',  'wname', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

insert into tamenu(menu_id, menu_no,description, menu_lvl, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  values(sqamenu_id.nextval, 'ZA101','항행안전시설관리','3','ZA100',nvl((select page_id from tapage where file_name='kacAssetSyntSaftyeqList'),0),'kacAssetSyntSaftyeqList','110','','N','MENU','ZA101','MENU','ZA101','Y','WEB','SITE','1.00',''); 
update tamenu set description = '항행안전시설관리' ,p_menu_id = nvl((select menu_id from tamenu where menu_no = 'ZA100'),0) ,p_menu_no = 'ZA100' ,menu_lvl = '3' ,page_id =  (select page_id from tapage where file_name = 'kacAssetSyntSaftyeqList') ,file_name = 'kacAssetSyntSaftyeqList' ,ord_no = '110' ,param = '' ,is_system = 'N' ,key_type ='MENU' ,key_no ='ZA101' ,basic_key_type ='MENU'  ,basic_key_no = 'ZA101' ,is_use ='Y' ,service_type ='WEB' ,site_type ='SITE' ,version_info =  '1.00' ,remark ='' where menu_no ='ZA101'; 	 	 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MENU','ZA101','항행안전시설관리',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','항행안전시설관리'); 

/** 2020-10-26 김영주 */
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','funcInfoPersonal','기술성능기록부(개별)',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','기술성능기록부(개별)'); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','funcInfoTotal','기술성능기록부 변경사항(전체)',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','기술성능기록부 변경사항(전체)'); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacAssetSyntSaftyeqFuncInfoList','기술성능기록부',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','기술성능기록부'); 
insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacAssetSyntSaftyeqFuncInfoList','기술성능기록부','기술성능기록부', 'Y' ,'N','ML','WEB','PAGE','kacAssetSyntSaftyeqFuncInfoList','ZA104','DREAM','2.00','PAGE','kacAssetSyntSaftyeqFuncInfoList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacAssetSyntSaftyeqFuncInfoList') ,   (select button_id from tabutton where button_no = 'SEARCH') , 'FILTER', '100', 'Y', 'N', 'Y', 'N', 'SEARCH', 'BUTTON', 'kacAssetSyntSaftyeqFuncInfoList', 'SEARCH', 'SITE', '1.00', 'BUTTON', 'SEARCH',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacAssetSyntSaftyeqFuncInfoList') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'FILTER', '950', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacAssetSyntSaftyeqFuncInfoList', 'COLSETTING', 'SITE', '1.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacAssetSyntSaftyeqFuncInfoList') ,   (select button_id from tabutton where button_no = 'EXCEL') , 'LIST', '140', 'Y', 'N', 'Y', 'N', 'EXCEL', 'BUTTON', 'kacAssetSyntSaftyeqFuncInfoList', 'EXCEL', 'SITE', '1.00', 'BUTTON', 'EXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacAssetSyntSaftyeqFuncInfoList') ,   (select button_id from tabutton where button_no = 'SETTING') , 'LIST', '150', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacAssetSyntSaftyeqFuncInfoList', 'SETTING', 'SITE', '1.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacAssetSyntSaftyeqFuncInfoList') , 'kacAssetSyntSaftyeqDTO.filterEqLocDesc', '현장명', 'N', '110', 'Y', 'LABEL', 'wname', 'N',   'N',  'kacAssetSyntSaftyeqFuncInfoList',  'N',  'SITE',  '1.00',  'LABEL',  'wname', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacAssetSyntSaftyeqFuncInfoList') ,'gridbox', (select description from tapage where file_name = 'kacAssetSyntSaftyeqFuncInfoList') ,'8','kacAssetSyntSaftyeqFuncInfoList','SITE','1.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacAssetSyntSaftyeqFuncInfoList')   and grid_obj_id = 'gridbox' ),'SEQNO','120','seqNo','80','cntr','center','na','false','LABEL','N','순번','kacAssetSyntSaftyeqFuncInfoList','gridbox','','','SITE','1.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,''  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacAssetSyntSaftyeqFuncInfoList')   and grid_obj_id = 'gridbox' ),'equipDesc','130','equipDesc','150','ro','left','str','false','LABEL','N','시설명','kacAssetSyntSaftyeqFuncInfoList','gridbox','','','SITE','1.00','LABEL','equipDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,''  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacAssetSyntSaftyeqFuncInfoList')   and grid_obj_id = 'gridbox' ),'funcInfo','140','funcInfo','200','ro','left','str','false','LABEL','N','기술성능기록부','kacAssetSyntSaftyeqFuncInfoList','gridbox','','','SITE','1.00','LABEL','funcInfo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,''  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacAssetSyntSaftyeqFuncInfoList')   and grid_obj_id = 'gridbox' ),'wrkDate','150','wrkDate','100','ro','center','str','false','LABEL','N','제정일자','kacAssetSyntSaftyeqFuncInfoList','gridbox','','','SITE','1.00','LABEL','wrkDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,''  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacAssetSyntSaftyeqFuncInfoList')   and grid_obj_id = 'gridbox' ),'revNo','160','revNo','80','ro','left','str','false','LABEL','N','Revision번호','kacAssetSyntSaftyeqFuncInfoList','gridbox','','','SITE','1.00','LABEL','revNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,''  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacAssetSyntSaftyeqFuncInfoList')   and grid_obj_id = 'gridbox' ),'wrkEmp','170','wrkEmp','100','ro','center','str','false','LABEL','N','제정 담당자','kacAssetSyntSaftyeqFuncInfoList','gridbox','','','SITE','1.00','LABEL','wrkEmp',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,''  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacAssetSyntSaftyeqFuncInfoList')   and grid_obj_id = 'gridbox' ),'wrkDept','180','wrkDept','300','ro','left','str','false','LABEL','N','제정담당부서','kacAssetSyntSaftyeqFuncInfoList','gridbox','','','SITE','1.00','LABEL','wrkDept',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,''  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacAssetSyntSaftyeqFuncInfoList')   and grid_obj_id = 'gridbox' ),'revDesc','190','revDesc','100','ro','left','str','false','LABEL','N','제정내용','kacAssetSyntSaftyeqFuncInfoList','gridbox','','','SITE','1.00','LABEL','revDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,''  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacAssetSyntSaftyeqFuncInfoList')   and grid_obj_id = 'gridbox' ),'funcInfoPersonal','200','funcInfoPersonal','200','link','center','str','false','LABEL','N','기술성능기록부(개별)','kacAssetSyntSaftyeqFuncInfoList','gridbox','','','SITE','1.00','LABEL','funcInfoPersonal',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,''  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacAssetSyntSaftyeqFuncInfoList')   and grid_obj_id = 'gridbox' ),'funcInfoTotal','210','funcInfoTotal','200','link','center','str','false','LABEL','N','기술성능기록부 변경사항(전체)','kacAssetSyntSaftyeqFuncInfoList','gridbox','','','SITE','1.00','LABEL','funcInfoTotal',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,''  ); 

/** 2020-10-27 김영주 */
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacPmiPlanList','예방점검계획서',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','예방점검계획서'); 
insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacPmiPlanList','예방점검계획서','예방점검계획서', 'Y' ,'N','ML','WEB','PAGE','kacPmiPlanList','ZA107','SITE','1.00','PAGE','kacPmiPlanList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacPmiPlanList') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'FILTER', '950', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacPmiPlanList', 'COLSETTING', 'SITE', '1.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacPmiPlanList') , 'kacAssetSyntSaftyeqDTO.filterFromDate', '년월', 'N', '120', 'Y', 'LABEL', 'yyyymm', 'N',   'N',  'kacPmiPlanList',  'N',  'SITE',  '1.00',  'LABEL',  'yyyymm', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacPmiPlanList') , 'kacAssetSyntSaftyeqDTO.filterEqLocDesc', '현장명', 'N', '130', 'Y', 'LABEL', 'wname', 'N',   'N',  'kacPmiPlanList',  'N',  'SITE',  '1.00',  'LABEL',  'wname', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

/** 2020-10-29 이지수 */
 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacBdEquipList','장애시설',TO_CHAR(SYSDATE,'yyyymmdd'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','장애시설'); 
 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacBdEquipDetail','장애시설',TO_CHAR(SYSDATE,'yyyymmdd'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','장애시설'); 
 insert into TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacBdEquipList','장애시설','Notam 장애시설 탭 목록', 'Y' ,'Y','SL','WEB','PAGE','kacBdEquipList','Z180A110','','','PAGE','kacBdEquipList',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),TO_CHAR(SYSDATE,'yyyymmddhh24miss')); 
 insert into TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacBdEquipDetail','장애시설','Notam 장애시설 탭 상세', 'Y' ,'Y','SD','WEB','PAGE','kacBdEquipDetail','Z180A110','','','PAGE','kacBdEquipDetail',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),TO_CHAR(SYSDATE,'yyyymmddhh24miss')); 
 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacBdEquipList','장애시설',TO_CHAR(SYSDATE, 'yyyymmddhh24miss'),'N','Y','N',TO_CHAR(SYSDATE, 'yyyymmddhh24miss'),'','','장애시설'); 
 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacBdEquipDetail','장애시설',TO_CHAR(SYSDATE, 'yyyymmddhh24miss'),'N','Y','N',TO_CHAR(SYSDATE, 'yyyymmddhh24miss'),'','','장애시설'); 
INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from TAPAGE where file_name='kacBdDetail') ,  (select page_id from TAPAGE where file_name='kacBdEquipList') ,  '120',  'Y',  'TAB',  'kacBdEquipList',  'kacBdDetail',  'kacBdEquipList',  '',  '',  'TAB',  'kacBdEquipList', TO_CHAR(SYSDATE, 'yyyymmddhh24miss'), TO_CHAR(SYSDATE, 'yyyymmddhh24miss'));
INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from TAPAGE where file_name='kacBdEquipList') ,  (select page_id from TAPAGE where file_name='kacBdEquipDetail') ,  '110',  'Y',  'TAB',  'kacBdEquipDetail',  'kacBdEquipList',  'kacBdEquipDetail',  '',  '',  'TAB',  'kacBdEquipDetail', TO_CHAR(SYSDATE, 'yyyymmddhh24miss'), TO_CHAR(SYSDATE, 'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from TAPAGE where file_name = 'kacBdEquipList') ,   (select button_id from TABUTTON where button_no = 'OPEN') , 'LIST', '100', 'Y', 'N', 'Y', 'N', 'OPEN', 'BUTTON', 'kacBdEquipList', 'OPEN', '', '', 'BUTTON', 'OPEN',  TO_CHAR(SYSDATE,'yyyymmddhh24miss'),  TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from TAPAGE where file_name = 'kacBdEquipList') ,   (select button_id from TABUTTON where button_no = 'CREATE') , 'LIST', '110', 'Y', 'N', 'Y', 'N', 'CREATE', 'BUTTON', 'kacBdEquipList', 'CREATE', '', '', 'BUTTON', 'CREATE',  TO_CHAR(SYSDATE,'yyyymmddhh24miss'),  TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from TAPAGE where file_name = 'kacBdEquipList') ,   (select button_id from TABUTTON where button_no = 'DELETE') , 'LIST', '120', 'Y', 'N', 'Y', 'N', 'DELETE', 'BUTTON', 'kacBdEquipList', 'DELETE', '', '', 'BUTTON', 'DELETE',  TO_CHAR(SYSDATE,'yyyymmddhh24miss'),  TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from TAPAGE where file_name = 'kacBdEquipList') ,   (select button_id from TABUTTON where button_no = 'EXCEL') , 'LIST', '130', 'Y', 'N', 'Y', 'N', 'EXCEL', 'BUTTON', 'kacBdEquipList', 'EXCEL', '', '', 'BUTTON', 'EXCEL',  TO_CHAR(SYSDATE,'yyyymmddhh24miss'),  TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from TAPAGE where file_name = 'kacBdEquipList') ,   (select button_id from TABUTTON where button_no = 'SETTING') , 'LIST', '140', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacBdEquipList', 'SETTING', '', '', 'BUTTON', 'SETTING',  TO_CHAR(SYSDATE,'yyyymmddhh24miss'),  TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from TAPAGE where file_name = 'kacBdEquipDetail') ,   (select button_id from TABUTTON where button_no = 'SAVE') , 'DETAIL', '100', 'Y', 'N', 'Y', 'N', 'SAVE', 'BUTTON', 'kacBdEquipDetail', 'SAVE', '', '', 'BUTTON', 'SAVE',  TO_CHAR(SYSDATE,'yyyymmddhh24miss'),  TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from TAPAGE where file_name = 'kacBdEquipDetail') ,   (select button_id from TABUTTON where button_no = 'SETTING') , 'DETAIL', '110', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacBdEquipDetail', 'SETTING', '', '', 'BUTTON', 'SETTING',  TO_CHAR(SYSDATE,'yyyymmddhh24miss'),  TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from TAPAGE where file_name = 'kacBdEquipDetail') ,   (select button_id from TABUTTON where button_no = 'CLOSE') , 'DETAIL', '120', 'Y', 'N', 'Y', 'N', 'CLOSE', 'BUTTON', 'kacBdEquipDetail', 'CLOSE', '', '', 'BUTTON', 'CLOSE',  TO_CHAR(SYSDATE,'yyyymmddhh24miss'),  TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
 insert into TAPGGRID(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from TAPAGE where file_name='kacBdEquipList') ,'gridbox', (select description from TAPAGE where file_name = 'kacBdEquipList') ,'5','kacBdEquipList','','',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),TO_CHAR(SYSDATE,'yyyymmddhh24miss')); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacBdEquipList')   and grid_obj_id = 'gridbox' ),'IsDelCheck','0010','ISDELCHECK','60','ch','center','ch','false','LABEL','N','선택','kacBdEquipList','gridbox','','','','','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacBdEquipList')   and grid_obj_id = 'gridbox' ),'seqNo','0020','seqNo','60','cntr','center','int','false','LABEL','N','순번','kacBdEquipList','gridbox','','','','','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacBdEquipList')   and grid_obj_id = 'gridbox' ),'EQUIPNO','0030','equipNo','100','ro','center','str','false','LABEL','N','시설번호','kacBdEquipList','gridbox','','','','','LABEL','equipNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacBdEquipList')   and grid_obj_id = 'gridbox' ),'EQLOCDESC','0040','location','700','ro','left','str','false','LABEL','N','시설위치','kacBdEquipList','gridbox','','','','','LABEL','location',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacBdEquipList')   and grid_obj_id = 'gridbox' ),'EQUIPDESC','0050','equipName','180','ro','left','str','false','LABEL','N','시설명','kacBdEquipList','gridbox','','','','','LABEL','equipName',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacBdEquipList')   and grid_obj_id = 'gridbox' ),'BDEQUIPID','0060','','60','ro','left','str','true','','Y','','kacBdEquipList','gridbox','','','','','','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 
CREATE TABLE TABDEQUIP (
COMP_NO VARCHAR2(6) not null 
,BDEQUIP_ID NUMBER(18) not null 
,BDLST_ID NUMBER(18)
,EQUIP_ID NUMBER(18)
,EQCTG_ID NUMBER(18)
,EQLOC_ID NUMBER(18)
,REMARK VARCHAR2(256)
,CONSTRAINT PK_TABDEQUIP PRIMARY KEY(COMP_NO, BDEQUIP_ID)    );
 CREATE UNIQUE INDEX PKU_TABDEQUIP ON TABDEQUIP(COMP_NO, BDEQUIP_ID)   ; 
 CREATE SEQUENCE SQABDEQUIP_ID START WITH 1000  NOMAXVALUE NOMINVALUE;
 COMMENT ON TABLE TABDEQUIP IS '(TABDEQUIP)';
COMMENT ON COLUMN TABDEQUIP.COMP_NO IS '회사코드';
COMMENT ON COLUMN TABDEQUIP.BDEQUIP_ID IS '장애설비ID';
COMMENT ON COLUMN TABDEQUIP.BDLST_ID IS '장애작업ID';
COMMENT ON COLUMN TABDEQUIP.EQUIP_ID IS '설비ID';
COMMENT ON COLUMN TABDEQUIP.EQCTG_ID IS '설비종류ID';
COMMENT ON COLUMN TABDEQUIP.EQLOC_ID IS '설비위치ID';
COMMENT ON COLUMN TABDEQUIP.REMARK IS '비고';
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacBdEquipDetail') , 'kacBdEquipDetailDTO.equipDesc', '시설', 'N', '100', 'Y', 'LABEL', 'equipment', 'Y',   'N',  'kacBdEquipDetail',  'N',  '',  '',  'LABEL',  'equipment', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacBdEquipDetail') , 'kacBdEquipDetailDTO.eqLocDesc', '시설위치', 'N', '110', 'Y', 'LABEL', 'location', 'N',   'Y',  'kacBdEquipDetail',  'Y',  '',  '',  'LABEL',  'location', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacBdEquipDetail') , 'kacBdEquipDetailDTO.eqCtgDesc', '시설종류', 'N', '120', 'Y', 'LABEL', 'type', 'N',   'Y',  'kacBdEquipDetail',  'Y',  '',  '',  'LABEL',  'type', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacBdEquipDetail') , 'kacBdEquipDetailDTO.model', '모델', 'N', '130', 'Y', 'LABEL', 'model', 'N',   'Y',  'kacBdEquipDetail',  'Y',  '',  '',  'LABEL',  'model', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacBdEquipDetail') , 'kacBdEquipDetailDTO.setupDate', '운용개시일자', 'N', '140', 'Y', 'LABEL', 'setupDate', 'N',   'Y',  'kacBdEquipDetail',  'Y',  '',  '',  'LABEL',  'setupDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacBdEquipDetail') , 'kacBdEquipDetailDTO.runDate', '설치일자', 'N', '150', 'Y', 'LABEL', 'runDate', 'N',   'Y',  'kacBdEquipDetail',  'Y',  '',  '',  'LABEL',  'runDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
ALTER TABLE TAEQUIPMENT ADD DRUN_HOUR NUMBER(18) ; 
COMMENT ON COLUMN TAEQUIPMENT.DRUN_HOUR IS '일일운용예정시간(Hour)';
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','drunHour','일일 운영예정시간(H/D)',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','일일 운영예정시간(H/D)'); 
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='maEqMachMstrDetail') , 'maEqMstrDetailDTO.drunHour', '일일 운영예정시간(H/D)', 'N', '217', 'Y', 'LABEL', 'drunHour', 'N',   'N',  'maEqMachMstrDetail',  'N',  '',  '',  'LABEL',  'drunHour', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));


/** 2020-11-02 김영주 */
ALTER TABLE TABUTTON ADD SERVICE_TYPE varchar2(20) ; 	
COMMENT ON COLUMN TABUTTON.SERVICE_TYPE IS 'Client 프로그램 종류';
ALTER TABLE TABUTTON ADD SITE_TYPE varchar2(20) ; 	
COMMENT ON COLUMN TABUTTON.SITE_TYPE IS 'Site구분';
ALTER TABLE TABUTTON ADD VERSION_INFO varchar2(20) ; 	
COMMENT ON COLUMN TABUTTON.VERSION_INFO IS '버전정보';
ALTER TABLE TABUTTON ADD CRE_DATE varchar2(20) ; 	
COMMENT ON COLUMN TABUTTON.CRE_DATE IS '생성일자';
ALTER TABLE TABUTTON ADD UPD_DATE varchar2(20) ; 	
COMMENT ON COLUMN TABUTTON.UPD_DATE IS '수정일자';

insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacMgrExcelDownloadList','관리과학화자료다운로드',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','관리과학화자료다운로드');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','downloadType','다운로드 유형',to_char(sysdate,'yyyymmdd'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'','','다운로드 유형');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MENU','kacMgrExcelDownloadList','관리과학화자료다운로드',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','관리과학화자료다운로드');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','BUTTON','DOWNLOADEX','다운로드',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','다운로드'); 
insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacMgrExcelDownloadList','관리과학화자료다운로드','관리과학화자료다운로드목록', 'Y' ,'Y','ML','WEB','PAGE','kacMgrExcelDownloadList','ZA109','DREAM','2.00','PAGE','kacMgrExcelDownloadList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'));
insert into tabutton(button_id, button_no, description, is_use, ord_no,service_type, site_type, version_info, cre_date, upd_date) values(sqabutton_id.nextval,'DOWNLOADEX','다운로드','Y','100','WEB','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacMgrExcelDownloadList') ,   (select button_id from tabutton where button_no = 'DOWNLOADEX') , 'FILTER', '100', 'Y', 'N', 'Y', 'N', 'DOWNLOADEX', 'BUTTON', 'kacMgrExcelDownloadList', 'DOWNLOADEX', 'DREAM', '2.00', 'BUTTON', 'DOWNLOADEX',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacMgrExcelDownloadList') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'FILTER', '950', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacMgrExcelDownloadList', 'COLSETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacMgrExcelDownloadList') , 'kacMgrExcelDownloadDTO.filterDownloadType', '다운로드유형', 'N', '110', 'Y', 'LABEL', 'downloadType', 'N',   'N',  'kacMgrExcelDownloadList',  'N',  'DREAM',  '2.00',  'LABEL',  'downloadType', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
insert into tamenu(menu_id, menu_no,description, menu_lvl, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  values(sqamenu_id.nextval, 'ZA109','관리과학화자료다운로드','2','ZP000',nvl((select page_id from tapage where file_name='kacMgrExcelDownloadList'),0),'kacMgrExcelDownloadList','110','','N','MENU','kacMgrExcelDownloadList','MENU','kacMgrExcelDownloadList','Y','WEB','SITE','1.00','');
update tamenu set description = '관리과학화자료다운로드' ,p_menu_id = nvl((select menu_id from tamenu where menu_no = 'ZP000'),0) ,p_menu_no = 'ZP000' ,menu_lvl = '2' ,page_id =  (select page_id from tapage where file_name = 'kacMgrExcelDownloadList') ,file_name = 'kacMgrExcelDownloadList' ,ord_no = '110' ,param = '' ,is_system = 'N' ,key_type ='MENU' ,key_no ='kacMgrExcelDownloadList' ,basic_key_type ='MENU'  ,basic_key_no = 'kacMgrExcelDownloadList' ,is_use ='Y' ,service_type ='WEB' ,site_type ='SITE' ,version_info =  '1.00' ,remark ='' where menu_no ='ZA109';

/** 2020-11-03 김남현 */
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','PAGE','kacTechPmiList','성능점검일지',TO_CHAR(SYSDATE,'yyyymmdd'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'KAC','1.00','성능점검일지'); 
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','PAGE','kacTechPmiDetail','성능점검일지',TO_CHAR(SYSDATE,'yyyymmdd'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'KAC','1.00','성능점검일지'); 

INSERT INTO TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES(sqapage_id.NEXTVAL, 'kacTechPmiList','성능점검일지','성능점검일지목록', 'Y' ,'N','ML','WEB','PAGE','kacTechPmiList','ZA105','KAC','1.00','PAGE','kacTechPmiList',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),TO_CHAR(SYSDATE,'yyyymmddhh24miss')); 
 
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM TAPAGE WHERE file_name = 'kacTechPmiList') ,   (SELECT button_id FROM TABUTTON WHERE button_no = 'COLSETTING') , 'FILTER', '990', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacTechPmiList', 'COLSETTING', 'KAC', '1.00', 'BUTTON', 'SETTING',  TO_CHAR(SYSDATE,'yyyymmddhh24miss'),  TO_CHAR(SYSDATE,'yyyymmddhh24miss'));

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='kacTechPmiList') , 'kacTechPmiDTO.filterEquipDesc', '시설명', 'N', '110', 'Y', 'LABEL', 'equipDesc', 'N',   'N',  'kacTechPmiList',  'N',  'KAC',  '1.00',  'LABEL',  'equipDesc', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='kacTechPmiList') , 'kacTechPmiDTO.filterYyyymm', '년월', 'N', '120', 'Y', 'LABEL', 'yyyymm', 'N',   'N',  'kacTechPmiList',  'N',  'KAC',  '1.00',  'LABEL',  'yyyymm', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));

/** 2020-11-04 김영주 */
ALTER TABLE TACDSYSM ADD MENU_NO varchar2(50) ;
COMMENT ON COLUMN TACDSYSM.MENU_NO IS '매뉴코드';
ALTER TABLE TACDSYSM ADD SITE_TYPE varchar2(20) ;
COMMENT ON COLUMN TACDSYSM.SITE_TYPE IS 'Site구분';
ALTER TABLE TACDSYSM ADD VERSION_INFO varchar2(20) ;
COMMENT ON COLUMN TACDSYSM.VERSION_INFO IS '버전정보';
ALTER TABLE TACDSYSM ADD BASIC_KEY_TYPE varchar2(20) ;
COMMENT ON COLUMN TACDSYSM.BASIC_KEY_TYPE IS '기본화면레이블 타입';
ALTER TABLE TACDSYSM ADD BASIC_KEY_NO varchar2(100) ;
COMMENT ON COLUMN TACDSYSM.BASIC_KEY_NO IS '기본화면레이블 번호';
ALTER TABLE TACDSYSM ADD CRE_DATE varchar2(20) default TO_CHAR(SYSDATE,'YYYYMMDDHH24MISS') ;
ALTER TABLE TACDSYSM modify CRE_DATE not null ;
COMMENT ON COLUMN TACDSYSM.CRE_DATE IS '생성일자';
ALTER TABLE TACDSYSM ADD CRE_BY number(18)   ;
COMMENT ON COLUMN TACDSYSM.CRE_BY IS '생성자';
ALTER TABLE TACDSYSM ADD UPD_DATE varchar2(20) default TO_CHAR(SYSDATE,'YYYYMMDDHH24MISS') ;
ALTER TABLE TACDSYSM modify UPD_DATE not null ;
COMMENT ON COLUMN TACDSYSM.UPD_DATE IS '수정일자';
ALTER TABLE TACDSYSM ADD UPD_BY number(18)  ;
COMMENT ON COLUMN TACDSYSM.UPD_BY IS '수정자';
ALTER TABLE TACDSYSM ADD IS_SYSTEM varchar2(20) default 'N' ;
ALTER TABLE TACDSYSM modify IS_SYSTEM varchar2(20) not null ;
COMMENT ON COLUMN TACDSYSM.IS_SYSTEM IS '시스템관리여부';

ALTER TABLE TACDSYSD ADD PARAM3 varchar2(512) ;
COMMENT ON COLUMN TACDSYSD.PARAM3 IS '파라미터값3';
ALTER TABLE TACDSYSD ADD CRE_DATE varchar2(20) default TO_CHAR(SYSDATE,'YYYYMMDDHH24MISS') ;
COMMENT ON COLUMN TACDSYSD.CRE_DATE IS '생성일자';
ALTER TABLE TACDSYSD ADD UPD_DATE varchar2(20) default TO_CHAR(SYSDATE,'YYYYMMDDHH24MISS') ;
COMMENT ON COLUMN TACDSYSD.UPD_DATE IS '수정일자';
ALTER TABLE TACDSYSD ADD SITE_TYPE varchar2(20) ;
COMMENT ON COLUMN TACDSYSD.SITE_TYPE IS 'Site구분';
ALTER TABLE TACDSYSD ADD VERSION_INFO varchar2(20) ;
COMMENT ON COLUMN TACDSYSD.VERSION_INFO IS '버전정보';
ALTER TABLE TACDSYSD ADD BASIC_KEY_TYPE varchar2(20) ;
COMMENT ON COLUMN TACDSYSD.BASIC_KEY_TYPE IS '기본화면레이블 타입';
ALTER TABLE TACDSYSD ADD BASIC_KEY_NO varchar2(100) ;
COMMENT ON COLUMN TACDSYSD.BASIC_KEY_NO IS '기본화면레이블 번호';

insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','ZRCYXLS_DATA_TYPE','관리과학화다운로드자료',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','관리과학화다운로드자료');
insert into tacdsysm(cdsysm_id, list_type, description, remark, is_use, key_type, key_no, version_info, basic_key_type, basic_key_no, menu_no,site_type,is_system,cre_date,upd_date) values(sqacdsysm_id.nextval, 'ZRCYXLS_DATA_TYPE','관리과학화다운로드자료','관리과학화다운로드자료','Y','CODESET','ZRCYXLS_DATA_TYPE','1.00','CODESET','1.00','Z180A109' ,'SITE','Y',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss'));

/** 2020-11-03 김남현 */
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','PAGE','kacPmiTrendList','최근3개년점검결과추이',TO_CHAR(SYSDATE,'yyyymmdd'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'KAC','1.00','최근3개년점검결과추이'); 
 
INSERT INTO TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES(sqapage_id.NEXTVAL, 'kacPmiTrendList','최근3개년점검결과추이','최근3개년점검결과추이', 'Y' ,'N','ML','WEB','PAGE','kacPmiTrendList','ZA106','KAC','1.00','PAGE','kacPmiTrendList',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),TO_CHAR(SYSDATE,'yyyymmddhh24miss')); 

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM TAPAGE WHERE file_name = 'kacPmiTrendList') ,   (SELECT button_id FROM TABUTTON WHERE button_no = 'SEARCH') , 'FILTER', '100', 'Y', 'N', 'Y', 'N', 'SEARCH', 'BUTTON', 'kacPmiTrendList', 'SEARCH', 'KAC', '1.00', 'BUTTON', 'SEARCH',  TO_CHAR(SYSDATE,'yyyymmddhh24miss'),  TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM TAPAGE WHERE file_name = 'kacPmiTrendList') ,   (SELECT button_id FROM TABUTTON WHERE button_no = 'COLSETTING') , 'FILTER', '950', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacPmiTrendList', 'COLSETTING', 'KAC', '1.00', 'BUTTON', 'SETTING',  TO_CHAR(SYSDATE,'yyyymmddhh24miss'),  TO_CHAR(SYSDATE,'yyyymmddhh24miss'));

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='kacPmiTrendList') , 'kacPmiTrendDTO.filterEquipDesc', '시설명', 'N', '110', 'Y', 'LABEL', 'equipDesc', 'N',   'N',  'kacPmiTrendList',  'N',  'KAC',  '1.00',  'LABEL',  'equipDesc', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='kacPmiTrendList') , 'kacPmiTrendDTO.filterFromDate', '기간', 'N', '120', 'Y', 'LABEL', 'yyyymm', 'N',   'N',  'kacPmiTrendList',  'N',  'KAC',  '1.00',  'LABEL',  'yyyymm', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));

/** 2020-11-10 김은아 */

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','workRunRate','운용률',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','운용률'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','workRunRate','Employment rate',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','Employment rate'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','pmInspectRate','예방점검이행율',to_char(sysdate,'yyyymmdd'),'','','',to_char(sysdate,'yyyymmddhh24miss'),'','','예방점검이행율'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','pmInspectRate','PM Inspection fulfillment rate',to_char(sysdate,'yyyymmdd'),'','','',to_char(sysdate,'yyyymmddhh24miss'),'','','PM Inspection fulfillment rate'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MENU','Z180A102','시설목록',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','시설목록'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MENU','Z180A103','현장개요',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','현장개요'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','worker','근무자',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','근무자'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','worker','worker',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','worker'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','certification','자격인증서',to_char(sysdate,'yyyymmdd'),'N','','',to_char(sysdate,'yyyymmddhh24miss'),'','','자격인증서'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','certification','certification',to_char(sysdate,'yyyymmdd'),'N','','',to_char(sysdate,'yyyymmddhh24miss'),'','','certification'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','manageFac','관리시설',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','관리시설'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','manageFac','Management facility',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','Management facility'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacKpiEquipList','시설목록',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'','','시설목록'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacKpiEquipDetail','시설목록',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'','','시설목록'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','kacKpiEquipList','',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'','',''); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','kacKpiEquipDetail','',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'','',''); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacKpiEquipDetail','시설목록',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'','','시설목록'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','TAB','kacKpiEquipDetail','',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'','',''); 

 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacKpiEquipList','시설목록','시설목록', 'Y' ,'Y','ML','WEB','PAGE','kacKpiEquipList','Z180A102','','','PAGE','kacKpiEquipList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacKpiEquipDetail','시설목록','시설목록', 'Y' ,'Y','ML','WEB','PAGE','kacKpiEquipDetail','Z180A102','','','PAGE','kacKpiEquipDetail',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from tapage where file_name='kacKpiEquipList') ,  (select page_id from tapage where file_name='kacKpiEquipDetail') ,  '110',  'Y',  'TAB',  'kacKpiEquipDetail',  'kacKpiEquipList',  'kacKpiEquipDetail',  '',  '',  'TAB',  'kacKpiEquipDetail', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacKpiEquipList') ,   (select button_id from tabutton where button_no = 'SEARCH') , 'FILTER', '100', 'Y', 'N', 'Y', 'N', 'SEARCH', 'BUTTON', 'kacKpiEquipList', 'SEARCH', '', '', 'BUTTON', 'SEARCH',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacKpiEquipList') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'FILTER', '180', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacKpiEquipList', 'COLSETTING', '', '', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacKpiEquipDetail') ,   (select button_id from tabutton where button_no = 'SETTING') , 'FILTER', '110', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacKpiEquipDetail', 'SETTING', '', '', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacKpiEquipList') , 'kacKpiEquipDTO.filterEqLocDesc', '시설위치', 'N', '110', 'Y', 'LABEL', 'location', 'N',   'Y',  'kacKpiEquipList',  'Y',  '',  '',  'LABEL',  'location', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacKpiEquipList') , 'kacKpiEquipDTO.filterFromDate', '조회조건', 'N', '120', 'Y', 'LABEL', 'searchOption', 'N',   'Y',  'kacKpiEquipList',  'Y',  '',  '',  'LABEL',  'searchOption', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacKpiEquipDetail') , 'kacKpiEquipDTO.equipDesc', '시설명', 'N', '110', 'Y', 'LABEL', 'equipDesc', 'N',   'Y',  'kacKpiEquipDetail',  'Y',  '',  '',  'LABEL',  'equipDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacKpiEquipDetail') , 'kacKpiEquipDTO.makerDesc', '제작사', 'N', '120', 'Y', 'LABEL', 'maker', 'N',   'Y',  'kacKpiEquipDetail',  'Y',  '',  '',  'LABEL',  'maker', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacKpiEquipDetail') , 'kacKpiEquipDTO.modelDesc', '모델명', 'N', '130', 'Y', 'LABEL', 'model', 'N',   'Y',  'kacKpiEquipDetail',  'Y',  '',  '',  'LABEL',  'model', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacKpiEquipDetail') , 'kacKpiEquipDTO.setupDateDesc', '설치일자', 'N', '140', 'Y', 'LABEL', 'setupDate', 'N',   'Y',  'kacKpiEquipDetail',  'Y',  '',  '',  'LABEL',  'setupDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacKpiEquipDetail') , 'kacKpiEquipDTO.workRunRateDesc', '운용율', 'N', '150', 'Y', 'LABEL', 'workRunRate', 'N',   'Y',  'kacKpiEquipDetail',  'Y',  '',  '',  'LABEL',  'workRunRate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacKpiEquipDetail') , 'kacKpiEquipDTO.pmInspectRateDesc', '예방점검이행율', 'N', '200', 'Y', 'LABEL', 'pmInspectRate', 'N',   'Y',  'kacKpiEquipDetail',  'Y',  '',  '',  'LABEL',  'pmInspectRate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

 insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacKpiEquipList') ,'gridbox', (select description from tapage where file_name = 'kacKpiEquipList') ,'8','kacKpiEquipList','','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacKpiEquipList')   and grid_obj_id = 'gridbox' ),'ISDELCHECK','110','ISDELCHECK','60','ch','center','na','false','LABEL','N','선택','kacKpiEquipList','gridbox','','','','','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,'Y'  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacKpiEquipList')   and grid_obj_id = 'gridbox' ),'SEQNO','120','seqNo','80','cntr','center','na','false','LABEL','N','순번','kacKpiEquipList','gridbox','','','','','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,'Y'  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacKpiEquipList')   and grid_obj_id = 'gridbox' ),'ITEMNO','130','equipNo','150','ro','left','str','false','LABEL','N','시설번호','kacKpiEquipList','gridbox','','','','','LABEL','equipNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,'Y'  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacKpiEquipList')   and grid_obj_id = 'gridbox' ),'EQLOCDESC','140','mngFieldDesc','200','ro','left','str','false','LABEL','N','현장명','kacKpiEquipList','gridbox','','','','','LABEL','mngFieldDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,'Y'  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacKpiEquipList')   and grid_obj_id = 'gridbox' ),'EQUIPDESC','150','equipDesc','200','ro','left','str','false','LABEL','N','시설명','kacKpiEquipList','gridbox','','','','','LABEL','equipDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,'Y'  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacKpiEquipList')   and grid_obj_id = 'gridbox' ),'MODELDESC','160','model','150','ro','left','str','false','LABEL','N','모델','kacKpiEquipList','gridbox','','','','','LABEL','model',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,'Y'  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacKpiEquipList')   and grid_obj_id = 'gridbox' ),'MAKERDESC','170','maker','180','ro','left','str','false','LABEL','N','제작사','kacKpiEquipList','gridbox','','','','','LABEL','maker',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,'Y'  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacKpiEquipList')   and grid_obj_id = 'gridbox' ),'SETUPDATEDESC','180','setupDate','180','ro','center','str','false','LABEL','N','설치일자','kacKpiEquipList','gridbox','','','','','LABEL','setupDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,'Y'  ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacKpiEquipList')   and grid_obj_id = 'gridbox' ),'EQUIPID','990','','100','ro','left','str','false','','Y','시설ID','kacKpiEquipList','gridbox','','','','','','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,'N'  ); 

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacLocInfoList','현장개요',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'','','현장개요'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacLocInfoDetail','현장개요',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'','','현장개요'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','kacLocInfoList','',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'','',''); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','kacLocInfoDetail','',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'','',''); 
 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacLocInfoList','현장개요','현장개요', 'Y' ,'Y','ML','WEB','PAGE','kacLocInfoList','Z180A103','','','PAGE','kacLocInfoList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacLocInfoDetail','현장개요','현장개요', 'Y' ,'Y','MD','WEB','PAGE','kacLocInfoDetail','Z180A103','','','PAGE','kacLocInfoDetail',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacLocInfoDetail','현장개요',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'','','현장개요'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','TAB','kacLocInfoDetail','',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'','',''); 

 INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from tapage where file_name='kacLocInfoList') ,  (select page_id from tapage where file_name='kacLocInfoDetail') ,  '110',  'Y',  'TAB',  'kacLocInfoDetail',  'kacLocInfoList',  'kacLocInfoDetail',  '',  '',  'TAB',  'kacLocInfoDetail', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacLocInfoList') ,   (select button_id from tabutton where button_no = 'SEARCH') , 'FILTER', 'Y', 'Y', 'N', 'Y', 'N', 'SEARCH', 'BUTTON', 'kacLocInfoList', 'SEARCH', '', '', 'BUTTON', 'SEARCH',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacLocInfoList') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'FILTER', 'Y', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacLocInfoList', 'COLSETTING', '', '', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacLocInfoList') , 'kacLocInfoDTO.workDesc', '근무자', 'N', '120', 'Y', 'LABEL', 'worker', 'N',   'Y',  'kacLocInfoList',  'Y',  '',  '',  'LABEL',  'worker', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacLocInfoList') , 'kacLocInfoDTO.certifiDesc', '자격인증서', 'N', '130', 'Y', 'LABEL', 'certification', 'N',   'Y',  'kacLocInfoList',  'Y',  '',  '',  'LABEL',  'certification', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacLocInfoList') , 'kacLocInfoDTO.manageFacDesc', '관리시설', 'N', '140', 'Y', 'LABEL', 'manageFac', 'N',   'Y',  'kacLocInfoList',  'Y',  '',  '',  'LABEL',  'manageFac', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacLocInfoList') , 'kacLocInfoDTO.workRunRateDesc', '운용율', 'N', '150', 'Y', 'LABEL', 'workRunRate', 'N',   'Y',  'kacLocInfoList',  'Y',  '',  '',  'LABEL',  'workRunRate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacLocInfoList') , 'kacLocInfoDTO.pmInspectRateDesc', '예방점검이행율', 'N', '200', 'Y', 'LABEL', 'pmInspectRate', 'N',   'Y',  'kacLocInfoList',  'Y',  '',  '',  'LABEL',  'pmInspectRate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

 insert into tamenu(menu_id, p_menu_id, menu_no,description, menu_lvl, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  
 values(sqamenu_id.nextval, (select menu_id from tamenu where menu_no = 'ZA100'), 'Z180A102','시설목록','3','ZA100',nvl((select page_id from tapage where file_name='kacKpiEquipList'),0),'kacKpiEquipList','120','','N','MENU','Z180A102','MENU','Z180A102','Y','WEB','SITE','1.00',''); 

 insert into tamenu(menu_id, p_menu_id, menu_no,description, menu_lvl, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  
 values(sqamenu_id.nextval, (select menu_id from tamenu where menu_no = 'ZA100'), 'Z180A103','현장개요','3','ZA100',nvl((select page_id from tapage where file_name='kacLocInfoList'),0),'kacLocInfoList','120','','N','MENU','Z180A103','MENU','Z180A103','Y','WEB','SITE','1.00',''); 
 
 
/** 2020-11-20 김영주 */
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacKpiEquipList')   and grid_obj_id = 'gridbox' ),'EQLOC_ID','991','','100','ro','left','str','true','','Y','시설위치ID','kacKpiEquipList','gridbox','','','','','','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,'N'  );
 
/** 2020-11-23 이지수 */
 insert into TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'dbEduWork','유지보수자현황','','Y','N','DB','WEB','PAGE','dbEduWork','Z180A108','','','PAGE','dbEduWork',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),TO_CHAR(SYSDATE,'yyyymmddhh24miss')); 
 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','dbEduWork','유지보수자현황',TO_CHAR(SYSDATE,'yyyymmdd'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','유지보수자현황'); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'dbEquipment','관리시설 현황','','Y','N','DB','WEB','PAGE','dbEquipment','Z180A108','','','PAGE','dbEquipment',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','dbEquipment','관리시설 현황',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'','','관리시설 현황'); 
 insert into TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'dbWeekBarChart','금주작업현황','','Y','N','DB','WEB','PAGE','dbWeekBarChart','Z180A108','','','PAGE','dbWeekBarChart',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),TO_CHAR(SYSDATE,'yyyymmddhh24miss')); 
 insert into TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'dbPmInsChart','성능점검 현황','','Y','N','DB','WEB','PAGE','dbPmInsChart','Z180A108','','','PAGE','dbPmInsChart',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),TO_CHAR(SYSDATE,'yyyymmddhh24miss')); 
 insert into TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'dbPmFuncInsChart','성능확인점검 현황','','Y','N','DB','WEB','PAGE','dbPmFuncInsChart','Z180A108','','','PAGE','dbPmFuncInsChart',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),TO_CHAR(SYSDATE,'yyyymmddhh24miss')); 
 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','dbWeekBarChart','금주작업현황',TO_CHAR(SYSDATE,'yyyymmdd'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','금주작업현황'); 
 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','dbPmInsChart','성능점검 현황',TO_CHAR(SYSDATE,'yyyymmdd'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','성능점검 현황'); 
 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','dbPmFuncInsChart','성능확인점검 현황',TO_CHAR(SYSDATE,'yyyymmdd'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','성능확인점검 현황'); 
 insert into TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'dbWorkRunRateChart','항행안전시설 운용율','','Y','N','DB','WEB','PAGE','dbWorkRunRateChart','Z180A108','','','PAGE','dbWorkRunRateChart',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),TO_CHAR(SYSDATE,'yyyymmddhh24miss')); 
 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','dbWorkRunRateChart','항행안전시설 운용율',TO_CHAR(SYSDATE,'yyyymmdd'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','항행안전시설 운용율'); 
 insert into TAPAGE(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'dbPmMonthlyCalendar','검사 일정','','Y','N','DB','WEB','PAGE','dbPmMonthlyCalendar','Z180A108','','','PAGE','dbPmMonthlyCalendar',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),TO_CHAR(SYSDATE,'yyyymmddhh24miss')); 
 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','dbPmMonthlyCalendar','검사 일정',TO_CHAR(SYSDATE,'yyyymmdd'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','검사 일정'); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'dashboard','대시보드','','Y','Y','DB','WEB','PAGE','dashboard','Z180A108','','','PAGE','dashboard',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','dashboard','대시보드',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'','','대시보드'); 

 /** 2020-11-24 이지수 */
 delete from  TAPGGRIDCOL where pggrid_id = (select pggrid_id from TAPGGRID where page_id = (Select page_id from TAPAGE where file_name = 'kacBdList')) and column_id in ('EQUIPDESC','EQLOCDESC','MAKER','MODEL','EQLOCID','RUNDATE');
 
 INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from TAPAGE where file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.empName', '성명', 'N', '110', 'Y', 'LABEL', 'name', 'Y',   'N',  'eduMngCertDetail',  'N',  '',  '',  'LABEL',  'name', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from TAPAGE where file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.deptDesc', '부서', 'N', '120', 'Y', 'LABEL', 'dept', 'N',   'Y',  'eduMngCertDetail',  'Y',  '',  '',  'LABEL',  'dept', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from TAPAGE where file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.eduCertDesc', '자격증', 'N', '130', 'Y', 'LABEL', 'certifi', 'Y',   'N',  'eduMngCertDetail',  'N',  '',  '',  'LABEL',  'certifi', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from TAPAGE where file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.eduCertNo', '자격증번호', 'N', '140', 'Y', 'LABEL', 'cert_no', 'N',   'Y',  'eduMngCertDetail',  'Y',  '',  '',  'LABEL',  'cert_no', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from TAPAGE where file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.certEqDesc', '시설명칭', 'N', '150', 'Y', 'LABEL', 'certEqDesc', 'N',   'Y',  'eduMngCertDetail',  'Y',  '',  '',  'LABEL',  'certEqDesc', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from TAPAGE where file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.issueAuth', '발급기관', 'N', '160', 'Y', 'LABEL', 'issueOrg', 'N',   'Y',  'eduMngCertDetail',  'Y',  '',  '',  'LABEL',  'issueOrg', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from TAPAGE where file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.eduUsrCertTypeDesc', '자격증 구분', 'N', '170', 'Y', 'LABEL', 'certType', 'Y',   'N',  'eduMngCertDetail',  'N',  '',  '',  'LABEL',  'certType', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from TAPAGE where file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.eduUsrCertStatusDesc', '자격증 상태', 'N', '180', 'Y', 'LABEL', 'empCertStatus', 'N',   'Y',  'eduMngCertDetail',  'Y',  '',  '',  'LABEL',  'empCertStatus', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from TAPAGE where file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.issueDate', '취득일자', 'N', '190', 'Y', 'LABEL', 'acqDate', 'Y',   'N',  'eduMngCertDetail',  'N',  '',  '',  'LABEL',  'acqDate', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from TAPAGE where file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.expDate', '유효일자', 'N', '200', 'Y', 'LABEL', 'validDate', 'Y',   'N',  'eduMngCertDetail',  'N',  '',  '',  'LABEL',  'validDate', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from TAPAGE where file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.certEqNum', '시설코드', 'N', '210', 'Y', 'LABEL', 'certEqNum', 'N',   'Y',  'eduMngCertDetail',  'Y',  '',  '',  'LABEL',  'certEqNum', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from TAPAGE where file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.eduCertSerialId', '연번', 'N', '220', 'Y', 'LABEL', 'yearNo', 'N',   'N',  'eduMngCertDetail',  'N',  '',  '',  'LABEL',  'yearNo', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from TAPAGE where file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.eduEndDate', '교육수료일', 'N', '230', 'Y', 'LABEL', 'eduCertEndDate', 'N',   'Y',  'eduMngCertDetail',  'Y',  '',  '',  'LABEL',  'eduCertEndDate', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from TAPAGE where file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.eduDeptDesc', '자격취득시 소속', 'N', '240', 'Y', 'LABEL', 'eduCertDeptDesc', 'N',   'N',  'eduMngCertDetail',  'N',  '',  '',  'LABEL',  'eduCertDeptDesc', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from TAPAGE where file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.remark', '비고', 'N', '250', 'Y', 'LABEL', 'remark', 'N',   'N',  'eduMngCertDetail',  'N',  '',  '',  'LABEL',  'remark', TO_CHAR(SYSDATE,'yyyymmddhh24miss'), TO_CHAR(SYSDATE,'yyyymmddhh24miss'));

/** 2020-11-30 이지수 */
 insert into TAMENU(menu_id, menu_no,description, menu_lvl, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  values(sqamenu_id.nextval, 'Z180A108','대시보드','3','ZA100',NVL((select page_id from TAPAGE where file_name='dashboard'),0),'dashboard','130','','N','MENU','Z180A108','MENU','Z180A108','Y','WEB','','',''); 
 update TAMENU SET description = '대시보드' ,p_menu_id = NVL((select menu_id from TAMENU where menu_no = 'ZA100'),0) ,p_menu_no = 'ZA100' ,menu_lvl = '3' ,page_id =  (select page_id from TAPAGE where file_name = 'dashboard') ,file_name = 'dashboard' ,ord_no = '130' ,param = '' ,is_system = 'N' ,key_type ='MENU' ,key_no ='Z180A108' ,basic_key_type ='MENU'  ,basic_key_no = 'Z180A108' ,is_use ='Y' ,service_type ='WEB' ,site_type ='' ,version_info =  '' ,remark ='' where menu_no ='Z180A108'; 
 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MENU','Z180A108','대시보드',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','대시보드'); 

/** 2020-11-30 김은아 */
DELETE FROM TAPGGRIDCOL
WHERE pggrid_id = (SELECT pggrid_id FROM TAPGGRID WHERE page_id = (SELECT page_id FROM TAPAGE WHERE file_name = 'kacKpiEquipList'))
AND column_id = 'ISDELCHECK';

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM TAPAGE WHERE file_name = 'kacKpiEquipList') ,   (SELECT button_id FROM TABUTTON WHERE button_no = 'EXCEL') , 'LIST', '110', 'Y', 'N', 'Y', 'N', 'EXCEL', 'BUTTON', 'kacKpiEquipList', 'EXCEL', '', '', 'BUTTON', 'EXCEL',  TO_CHAR(SYSDATE,'yyyymmddhh24miss'),  TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM TAPAGE WHERE file_name = 'kacKpiEquipList') ,   (SELECT button_id FROM TABUTTON WHERE button_no = 'SETTING') , 'LIST', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacKpiEquipList', 'SETTING', '', '', 'BUTTON', 'SETTING',  TO_CHAR(SYSDATE,'yyyymmddhh24miss'),  TO_CHAR(SYSDATE,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM TAPAGE WHERE file_name = 'kacLocInfoDetail') ,   (SELECT button_id FROM TABUTTON WHERE button_no = 'COLSETTING') , 'DETAIL', 'Y', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacLocInfoDetail', 'COLSETTING', '', '', 'BUTTON', 'SETTING',  TO_CHAR(SYSDATE,'yyyymmddhh24miss'),  TO_CHAR(SYSDATE,'yyyymmddhh24miss'));

insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','workRunRateDesc','',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','',''); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','pmInspectRateDesc','',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','',''); 

UPDATE TAPGFIELD
SET key_type = 'LABEL'
, key_no = 'workRunRate'
WHERE field_id = 'kacLocInfoDTO.workRunRateDesc';

UPDATE TAPGFIELD
SET key_type = 'LABEL'
, key_no = 'pmInspectRate'
WHERE field_id = 'kacLocInfoDTO.pmInspectRateDesc';

/** 2020-12-08 김은아 */
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacKpiEquipList')   and grid_obj_id = 'gridbox' ),'EQLOCID','990','','100','ro','left','str','true','','Y','시설위치ID','kacKpiEquipList','gridbox','','','','','','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')  ,'N' ); 

/** 2020-12-09 김영주 */
INSERT INTO tacdsysd (CDSYSD_ID, CDSYSM_ID, CDSYSD_NO, DESCRIPTION, ORD_NO, IS_USE, LIST_TYPE, REMARK, PARAM1, PARAM2, KEY_TYPE, KEY_NO)
VALUES (SQACDSYSD_ID.NEXTVAL,(SELECT CDSYSM_ID  from TACDSYSM where LIST_TYPE = 'MAIN_NOTICE'), 'E07','자격유효기간만료(개인)', '450','Y','MAIN_NOTICE','자격유효기간만료(개인)','E','','CODESET','MAIN_NOTICE.E07');
INSERT INTO tacdsysd (CDSYSD_ID, CDSYSM_ID, CDSYSD_NO, DESCRIPTION, ORD_NO, IS_USE, LIST_TYPE, REMARK, PARAM1, PARAM2, KEY_TYPE, KEY_NO)
VALUES (SQACDSYSD_ID.NEXTVAL,(SELECT CDSYSM_ID  from TACDSYSM where LIST_TYPE = 'MAIN_NOTICE'), 'E08','자격유효기간만료(전체)', '460','Y','MAIN_NOTICE','자격유효기간만료(전체)','E','','CODESET','MAIN_NOTICE.E08');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','MAIN_NOTICE.E07','자격유효기간만료(개인)',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','자격유효기간만료(개인)'); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','MAIN_NOTICE.E08','자격유효기간만료(전체)',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','자격유효기간만료(전체)'); 

/** 2020-12-14 김영주 */
delete from tacdsysd where list_type = 'ZRCYXLS_DATA_TYPE';
insert into tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no)  values(sqacdsysd_id.nextval, (select cdsysm_id from tacdsysm where list_type = 'ZRCYXLS_DATA_TYPE') , 'ZRCYXLS_DATA_TYPE','BDEQ','시설리스트','110','Y','','','','','CODESET' ,'ZRCYXLS_DATA_TYPE.BDEQ',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss') ,'SITE','1.00','CODESET' ,'Y' );
insert into tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no)  values(sqacdsysd_id.nextval, (select cdsysm_id from tacdsysm where list_type = 'ZRCYXLS_DATA_TYPE') , 'ZRCYXLS_DATA_TYPE','PMIM','성능확인점검','120','Y','','','','','CODESET' ,'ZRCYXLS_DATA_TYPE.PMIM',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss') ,'SITE','1.00','CODESET' ,'Y' );
insert into tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no)  values(sqacdsysd_id.nextval, (select cdsysm_id from tacdsysm where list_type = 'ZRCYXLS_DATA_TYPE') , 'ZRCYXLS_DATA_TYPE','PMIR','성능확인점검계획및결과_Header','130','Y','','','','','CODESET' ,'ZRCYXLS_DATA_TYPE.PMIR',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss') ,'SITE','1.00','CODESET' ,'Y' );
insert into tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no)  values(sqacdsysd_id.nextval, (select cdsysm_id from tacdsysm where list_type = 'ZRCYXLS_DATA_TYPE') , 'ZRCYXLS_DATA_TYPE','PMIL','성능확인점검계획및결과_List','140','Y','','','','','CODESET' ,'ZRCYXLS_DATA_TYPE.PMIL',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss') ,'SITE','1.00','CODESET' ,'Y' );
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','ZRCYXLS_DATA_TYPE.BDEQ','시설리스트',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','시설리스트');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','ZRCYXLS_DATA_TYPE.PMIM','성능확인점검',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','성능확인점검');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','ZRCYXLS_DATA_TYPE.PMIR','성능확인점검계획및결과_Header',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','성능확인점검계획및결과_Header');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','ZRCYXLS_DATA_TYPE.PMIL','성능확인점검계획및결과_List',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','성능확인점검계획및결과_List');

/** 2020-12-15 김영주 */
insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacMgrExcelDownloadList') ,'pmir_gridbox', (select description from tapage where file_name = 'kacMgrExcelDownloadList') ,'8','kacMgrExcelDownloadList','SITE','1.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacMgrExcelDownloadList') ,'pmil_gridbox', (select description from tapage where file_name = 'kacMgrExcelDownloadList') ,'8','kacMgrExcelDownloadList','SITE','1.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacMgrExcelDownloadList') ,'bdeq_gridbox', (select description from tapage where file_name = 'kacMgrExcelDownloadList') ,'8','kacMgrExcelDownloadList','SITE','1.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacMgrExcelDownloadList') ,'pmim_gridbox', (select description from tapage where file_name = 'kacMgrExcelDownloadList') ,'8','kacMgrExcelDownloadList','SITE','1.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'SEQNO','110','seqNo','80','cntr','center','na','false','LABEL','N','순번','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'itemNo','130','itemNo','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','itemNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'equipDesc','140','equipDesc','80','ro','left','str','false','LABEL','N','시설명','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','equipDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'eqLocDesc','150','eqLocDesc','80','ro','left','str','false','LABEL','N','시설위치','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','eqLocDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'eqCtgDesc','160','eqCtgDesc','80','ro','left','str','false','LABEL','N','시설종류','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','eqCtgDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'maker','170','maker','80','ro','left','str','false','LABEL','N','제작사','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','maker',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'modelNo','180','modelNo','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','modelNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'setupDate','190','setupDate','80','ro','left','str','false','LABEL','N','설치일자','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','setupDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'asName','200','asName','80','ro','left','str','false','LABEL','N','사업주체','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','asName',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'ordNo','210','ordNo','80','ro','left','str','false','LABEL','N','정렬값','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','ordNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'plfTypeDesc','220','plfType','80','ro','left','str','false','LABEL','N','내/외자','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','plfType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'eqCtgType','230','eqCtgType','80','ro','left','str','false','LABEL','N','시설유형','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','eqCtgType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'eqCtgTypeDesc','240','eqCtgTypeDesc','80','ro','left','str','false','LABEL','N','시설유형','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','eqCtgTypeDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'isLawEq','250','isLawEq','80','ro','left','str','false','LABEL','N','항행안전시설여부','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','isLawEq',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'deptDesc','260','deptDesc','80','ro','left','str','false','LABEL','N','부서명','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','deptDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'mainMngName','270','mainManager','80','ro','left','str','false','LABEL','N','관리자(정)','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','mainManager',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'subMngName','280','subManager','80','ro','left','str','false','LABEL','N','관리자(부)','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','subManager',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'excelNo','290','excelNo','80','ro','left','str','false','LABEL','N','엑셀번호','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','excelNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'remark','300','remark','80','ro','left','str','false','LABEL','N','비고','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','remark',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'revisionStatus','310','revisionStatus','80','ro','left','str','false','LABEL','N','Revision 진행상태','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','revisionStatus',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'isLastVersion','320','isLastVersion','80','ro','left','str','false','LABEL','N','최종Version 여부','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','isLastVersion',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'eqStatusDesc','330','eqStatusDesc','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','eqStatusDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'capacity','340','capacity','80','ro','left','str','false','LABEL','N','기계능력','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','capacity',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'utilCapa','350','utilCapa','80','ro','left','str','false','LABEL','N','사용Utility','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','utilCapa',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'oldEqNo','360','oldEqNo','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','oldEqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'serialNo','370','serialNo','80','ro','left','str','false','LABEL','N','Serial#','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','serialNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'asVendor','380','asVendor','80','ro','left','str','false','LABEL','N','AS업체명','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','asVendor',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'asPhone','390','asPhone','80','ro','left','str','false','LABEL','N','AS전화번호','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','asPhone',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'eqGradeDesc','400','eqGradeDesc','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','eqGradeDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'emgGradeDesc','410','emgGradeDesc','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','emgGradeDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'impGradeDesc','420','impGradeDesc','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','impGradeDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'eqFamilyDesc','430','eqFamilyDesc','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','eqFamilyDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'isRadiost','440','isRadiost','80','ro','left','str','false','LABEL','N','무선국시설여부','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','isRadiost',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'radiostType','450','radiostType','80','ro','left','str','false','LABEL','N','무선국종별','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','radiostType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'radiostLicenseNo','460','radiostLicenseNo','80','ro','left','str','false','LABEL','N','무선국허가번호','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','radiostLicenseNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'frequency','470','frequency','80','ro','left','str','false','LABEL','N','주파수','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','frequency',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'channel','480','channel','80','ro','left','str','false','LABEL','N','채널','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','channel',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'useYear','490','useYear','80','ro','left','str','false','LABEL','N','내용연수','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','useYear',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'output','500','output','80','ro','left','str','false','LABEL','N','출력','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','output',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'callSign','510','callSign','80','ro','left','str','false','LABEL','N','호출부호','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','callSign',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'antennaType','520','antennaType','80','ro','left','str','false','LABEL','N','안테나형식','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','antennaType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'waveType','530','waveType','80','ro','left','str','false','LABEL','N','전파형식','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','waveType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'radiostPmDate','540','radiostPmDate','80','ro','left','str','false','LABEL','N','무선국허가일자','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','radiostPmDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'radiostInspCycle','550','radiostInspCycle','80','ro','left','str','false','LABEL','N','무선국 본 검사주기(연)','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','radiostInspCycle',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'radiostValPeriod','560','radiostValPeriod','80','ro','left','str','false','LABEL','N','무선국유효기간','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','radiostValPeriod',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'radiostLastInspDate','570','radiostLastInspDate','80','ro','left','str','false','LABEL','N','무선국최종검사일','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','radiostLastInspDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'radiostInspAgency','580','radiostInspAgency','80','ro','left','str','false','LABEL','N','무선국검사기관','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','radiostInspAgency',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'radiostFunc','590','radiostFunc','80','ro','left','str','false','LABEL','N','기능','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','radiostFunc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'isFins','600','isFins','80','ro','left','str','false','LABEL','N','비행검사대상시설여부','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','isFins',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'finsAirportDesc','610','finsAirportDesc','80','ro','left','str','false','LABEL','N','공항명(무선표지소명)','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','finsAirportDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'airportLoc','620','airportLoc','80','ro','left','str','false','LABEL','N','공항위치','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','airportLoc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'eqDesc','630','eqDesc','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','eqDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'runDate','640','runDate','80','ro','left','str','false','LABEL','N','운용개시일자','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','runDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'firstAdjRemark','650','firstAdjRemark','80','ro','left','str','false','LABEL','N','조정시특이사항','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','firstAdjRemark',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'operinspPassDate','660','operinspPassDate','80','ro','left','str','false','LABEL','N','운용개시검사합격일자','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','operinspPassDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'operinspRemark','670','operinspRemark','80','ro','left','str','false','LABEL','N','운용개시검사시 특이사항','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','operinspRemark',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'latitude','680','latitude','80','ro','left','str','false','LABEL','N','좌표(E)','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','latitude',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'longitude','690','longitude','80','ro','left','str','false','LABEL','N','좌표(WGS-84)경도','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','longitude',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'altitude','700','altitude','80','ro','left','str','false','LABEL','N','고도(표고)','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','altitude',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'rwyCenterLen','710','rwyCenterLen','80','ro','left','str','false','LABEL','N','활주로중심거리(m)','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','rwyCenterLen',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'rwyEndLen','720','rwyEndLen','80','ro','left','str','false','LABEL','N','활주로말단거리(m)','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','rwyEndLen',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'lenFromAirport','730','lenFromAirport','80','ro','left','str','false','LABEL','N','공항으로부터','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','lenFromAirport',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'lenFromCity','740','lenFromCity','80','ro','left','str','false','LABEL','N','주요도시로부터','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','lenFromCity',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'maintenanceManager','750','maintenanceManager','80','ro','left','str','false','LABEL','N','유지보수책임자','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','maintenanceManager',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'maintenancePhone','760','maintenancePhone','80','ro','left','str','false','LABEL','N','유지보수소(연락처)','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','maintenancePhone',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'radiostDesc','770','radiostDesc','80','ro','left','str','false','LABEL','N','무선국시설명','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','radiostDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'radiostFreq','780','radiostFreq','80','ro','left','str','false','LABEL','N','무선국주파수','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','radiostFreq',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'cntreqLoc','790','cntreqLoc','80','ro','left','str','false','LABEL','N','제어시설위치','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','cntreqLoc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'notam','800','notam','80','ro','left','str','false','LABEL','N','신설후NOTAM내역','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','notam',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'eqOwner','810','eqOwner','80','ro','left','str','false','LABEL','N','시설소유주','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','eqOwner',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'addRemark','820','addRemark','80','ro','left','str','false','LABEL','N','추가기록자료','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','addRemark',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'creDate','830','creDate','80','ro','left','str','false','LABEL','N','생성일자','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','creDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'creBy','840','creBy','80','ro','left','str','false','LABEL','N','생성자','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','creBy',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'creuserPosition','850','creuserPosition','80','ro','left','str','false','LABEL','N','작성자직책','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','creuserPosition',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'bdeq_gridbox' ),'totMaintPrice','860','totMaintPrice','80','ro','left','str','false','LABEL','N','유지보수비용','kacMgrExcelDownloadList','bdeq_gridbox','','','SITE','1.00','LABEL','totMaintPrice',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 

insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'SEQNO','110','seqNo','80','cntr','center','na','false','LABEL','N','순번','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'pmNo','130','pmNo','80','ro','left','str','false','LABEL','N','예방점검번호','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','pmNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'description','140','pmDesc','80','ro','left','str','false','LABEL','N','점검(작업)명','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','pmDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'equipDesc','150','equipDesc','80','ro','left','str','false','LABEL','N','시설명','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','equipDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'eqlocDesc','160','eqLocDesc','80','ro','left','str','false','LABEL','N','시설위치','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','eqLocDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'airportDesc','170','airportDesc','80','ro','left','str','false','LABEL','N','공항명','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','airportDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'deptDesc','180','deptDesc','80','ro','left','str','false','LABEL','N','부서명','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','deptDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'wkCtrDesc','190','wkCtrDesc','80','ro','left','str','false','LABEL','N','작업그룹명','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','wkCtrDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'empName','200','empName','80','ro','left','str','false','LABEL','N','사원명','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','empName',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'pmTypeDesc','210','pmTypeDesc','80','ro','left','str','false','LABEL','N','점검형태','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','pmTypeDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'workKindDesc','220','workKind','80','ro','left','str','false','LABEL','N','작업분류','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','workKind',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'scheduleType','230','scheduleTypeDesc','80','ro','left','str','false','LABEL','N','TBM/CBM/UBM 구분','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','scheduleTypeDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'cycleDesc','240','cycleDesc','80','ro','left','str','false','LABEL','N','주기','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','cycleDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'lastSchDate','250','lastSchDate','80','ro','left','str','false','LABEL','N','다음일정예정일','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','lastSchDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'isActive','260','isActive','80','ro','left','str','false','LABEL','N','시행여부','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','isActive',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'revisionStatus','270','revisionStatus','80','ro','left','str','false','LABEL','N','Revision 진행상태','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','revisionStatus',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmim_gridbox' ),'isLastVersion','280','isLastVersion','80','ro','left','str','false','LABEL','N','최종Version 여부','kacMgrExcelDownloadList','pmim_gridbox','','','SITE','1.00','LABEL','isLastVersion',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 

insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'SEQNO','110','seqNo','80','cntr','center','na','false','LABEL','N','순번','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'description','130','pmDesc','80','ro','left','str','false','LABEL','N','점검(작업)명','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','pmDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'wkorDate','140','wkorDate','80','ro','left','str','false','LABEL','N','작업일자','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','wkorDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'equipNo','150','equipNo','80','ro','left','str','false','LABEL','N','시설번호','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','equipNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'eqasmbDesc','160','asmb','80','ro','left','str','false','LABEL','N','점검코드','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','asmb',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'airportDesc','170','airportDesc','80','ro','left','str','false','LABEL','N','공항명','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','airportDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'eqlocDesc','180','eqLocDesc','80','ro','left','str','false','LABEL','N','시설위치','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','eqLocDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'equipDesc','190','equipDesc','80','ro','left','str','false','LABEL','N','시설명','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','equipDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'shiftType','200','shiftType','80','ro','left','str','false','LABEL','N','교대조','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','shiftType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'deptDesc','210','deptDesc','80','ro','left','str','false','LABEL','N','부서명','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','deptDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'pmType','220','pmType','80','ro','left','str','false','LABEL','N','점검형태','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','pmType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'workKind','230','workKind','80','ro','left','str','false','LABEL','N','작업분류','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','workKind',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'pmSchedStatus','240','pmSchedStatus','80','ro','left','str','false','LABEL','N','일정상태','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','pmSchedStatus',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'workTime','250','workTime','80','ro','left','str','false','LABEL','N','작업시간','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','workTime',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'empDesc','260','manager','80','ro','left','str','false','LABEL','N','담당자','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','manager',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'remark','270','remark','80','ro','left','str','false','LABEL','N','비고','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','remark',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'examiner','280','examiner','80','ro','left','str','false','LABEL','N','검사관','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','examiner',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'aircraft','290','aircraft','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','aircraft',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'flyTime','300','flyTime','80','ro','left','str','false','LABEL','N','비행시간','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','flyTime',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'cycle','310','cycleDesc','80','ro','left','str','false','LABEL','N','주기','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','cycleDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmir_gridbox' ),'rsltStatus','320','rsltStatusDesc','80','ro','left','str','false','LABEL','N','점검결과','kacMgrExcelDownloadList','pmir_gridbox','','','SITE','1.00','LABEL','rsltStatusDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 

insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmil_gridbox' ),'SEQNO','110','seqNo','80','cntr','center','na','false','LABEL','N','순번','kacMgrExcelDownloadList','pmil_gridbox','','','SITE','1.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmil_gridbox' ),'stepNum','130','stepNum','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','pmil_gridbox','','','SITE','1.00','LABEL','stepNum',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmil_gridbox' ),'eqAsmbDesc','140','eqAsmbDesc','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','pmil_gridbox','','','SITE','1.00','LABEL','eqAsmbDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmil_gridbox' ),'checkPoint','150','checkPoint','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','pmil_gridbox','','','SITE','1.00','LABEL','checkPoint',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmil_gridbox' ),'checkMethod','160','checkMethod','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','pmil_gridbox','','','SITE','1.00','LABEL','checkMethod',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmil_gridbox' ),'fitBasis','170','fitBasis','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','pmil_gridbox','','','SITE','1.00','LABEL','fitBasis',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmil_gridbox' ),'check_type','180','check_type','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','pmil_gridbox','','','SITE','1.00','LABEL','check_type',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmil_gridbox' ),'resultValue','190','resultValue','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','pmil_gridbox','','','SITE','1.00','LABEL','resultValue',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmil_gridbox' ),'checkMin','200','checkMin','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','pmil_gridbox','','','SITE','1.00','LABEL','checkMin',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmil_gridbox' ),'checkBasisVal','210','checkBasisVal','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','pmil_gridbox','','','SITE','1.00','LABEL','checkBasisVal',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmil_gridbox' ),'checkMax','220','checkMax','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','pmil_gridbox','','','SITE','1.00','LABEL','checkMax',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmil_gridbox' ),'uom','230','uom','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','pmil_gridbox','','','SITE','1.00','LABEL','uom',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmil_gridbox' ),'isActive','240','isActive','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','pmil_gridbox','','','SITE','1.00','LABEL','isActive',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmil_gridbox' ),'pmNo','250','pmNo','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','pmil_gridbox','','','SITE','1.00','LABEL','pmNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmil_gridbox' ),'pmPointNo','260','pmPointNo','80','ro','left','str','false','LABEL','N','','kacMgrExcelDownloadList','pmil_gridbox','','','SITE','1.00','LABEL','pmPointNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 

/* 2020-12-16 공항공사 반영 kac */

 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','EQCTG_TYPE.IT','정보통신시설',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'N','Y','Y',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'DREAM','2.01','IT장비'); 
 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','EQCTG_TYPE.AS','항행안전시설',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'N','Y','Y',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'DREAM','2.01','IT장비'); 

/* 2020-12-22 공항공사 반영 kac */
 
/** 2021-01-11 김영주 */
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacCertDnList','자격인증훈령고시 목록',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','자격인증훈령고시 목록');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacCertDnDetail','자격인증훈령고시 상세',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','자격인증훈령고시 상세');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','certDnNo','고지번호',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','고지번호');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','certDnDesc','고지명',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','고지명');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','expireDate','만료일자',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','만료일자');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','clauses','조항',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','조항');

insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacCertDnList','자격인증훈령고시 목록','자격인증훈령고시 목록','Y','Y','ML','WEB','PAGE','kacCertDnList','ZA115','SITE','1.00','PAGE','kacCertDnList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'));
insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacCertDnDetail','자격인증훈령고시 상세','자격인증훈령고시 상세','Y','Y','MD','WEB','PAGE','kacCertDnDetail','ZA115','SITE','1.00','PAGE','kacCertDnDetail',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from tapage where file_name='kacCertDnList') ,  (select page_id from tapage where file_name='kacCertDnDetail') ,  '110',  'Y',  'LABEL',  'docCountrNo',  'kacCertDnList',  'kacCertDnDetail',  '',  '',  'LABEL',  'docCountrNo', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacCertDnList') ,   (select button_id from tabutton where button_no = 'SEARCH') , 'FILTER', '110', 'Y', 'N', 'Y', 'N', 'SEARCH', 'BUTTON', 'kacCertDnList', 'SEARCH', 'SITE', '1.00', 'BUTTON', 'SEARCH',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacCertDnList') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'FILTER', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacCertDnList', 'COLSETTING', 'SITE', '1.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacCertDnList') ,   (select button_id from tabutton where button_no = 'OPEN') , 'LIST', '110', 'Y', 'N', 'Y', 'N', 'OPEN', 'BUTTON', 'kacCertDnList', 'OPEN', 'SITE', '1.00', 'BUTTON', 'OPEN',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacCertDnList') ,   (select button_id from tabutton where button_no = 'CREATE') , 'LIST', '120', 'Y', 'Y', 'Y', 'N', 'CREATE', 'BUTTON', 'kacCertDnList', 'CREATE', 'SITE', '1.00', 'BUTTON', 'CREATE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacCertDnList') ,   (select button_id from tabutton where button_no = 'DELETE') , 'LIST', '130', 'Y', 'Y', 'Y', 'N', 'DELETE', 'BUTTON', 'kacCertDnList', 'DELETE', 'SITE', '1.00', 'BUTTON', 'DELETE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacCertDnList') ,   (select button_id from tabutton where button_no = 'EXCEL') , 'LIST', '140', 'Y', 'N', 'Y', 'N', 'EXCEL', 'BUTTON', 'kacCertDnList', 'EXCEL', 'SITE', '1.00', 'BUTTON', 'EXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacCertDnList') ,   (select button_id from tabutton where button_no = 'SETTING') , 'LIST', '150', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacCertDnList', 'SETTING', 'SITE', '1.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacCertDnDetail') ,   (select button_id from tabutton where button_no = 'SAVE') , 'DETAIL', '110', 'Y', 'Y', 'Y', 'N', 'SAVE', 'BUTTON', 'kacCertDnDetail', 'SAVE', 'DREAM', '2.01', 'BUTTON', 'SAVE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacCertDnDetail') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'DETAIL', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacCertDnDetail', 'COLSETTING', 'DREAM', '2.01', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacCertDnDetail') ,   (select button_id from tabutton where button_no = 'CLOSE') , 'DETAIL', '130', 'Y', 'N', 'Y', 'N', 'CLOSE', 'BUTTON', 'kacCertDnDetail', 'CLOSE', 'DREAM', '2.01', 'BUTTON', 'CLOSE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacCertDnDetail') , 'kacCertDnDTO.certDnNo', '고지번호', 'N', '110', 'Y', 'LABEL', 'certDnNo', 'Y',   'N',  'kacCertDnDetail',  'N',  'SITE',  '1.00',  'LABEL',  'certDnNo', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacCertDnDetail') , 'kacCertDnDTO.certDnDesc', '고지명', 'N', '120', 'Y', 'LABEL', 'certDnDesc', 'Y',   'N',  'kacCertDnDetail',  'N',  'SITE',  '1.00',  'LABEL',  'certDnDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacCertDnDetail') , 'kacCertDnDTO.revisionDate', '개정일자', 'N', '130', 'Y', 'LABEL', 'revisionDate', 'Y',   'N',  'kacCertDnDetail',  'N',  'SITE',  '1.00',  'LABEL',  'revisionDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacCertDnDetail') , 'kacCertDnDTO.expireDate', '만료일자', 'N', '140', 'Y', 'LABEL', 'expireDate', 'Y',   'N',  'kacCertDnDetail',  'N',  'SITE',  '1.00',  'LABEL',  'expireDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacCertDnDetail') , 'kacCertDnDTO.clauses', '조항', 'N', '150', 'Y', 'LABEL', 'clauses', 'N',   'N',  'kacCertDnDetail',  'N',  'SITE',  '1.00',  'LABEL',  'clauses', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacCertDnDetail') , 'kacCertDnDTO.remark', '비고', 'N', '160', 'Y', 'LABEL', 'remark', 'N',   'N',  'kacCertDnDetail',  'N',  'SITE',  '1.00',  'LABEL',  'remark', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacCertDnList') ,'gridbox', (select description from tapage where file_name = 'kacCertDnList') ,'8','kacCertDnList','SITE','1.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'));

insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacCertDnList')   and grid_obj_id = 'gridbox' ),'ISDELCHECK','110','ISDELCHECK','60','ch','center','na','false','LABEL','N','선택','kacCertDnList','gridbox','','','SITE','1.00','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacCertDnList')   and grid_obj_id = 'gridbox' ),'SEQNO','120','seqNo','80','cntr','center','na','false','LABEL','N','순번','kacCertDnList','gridbox','','','SITE','1.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacCertDnList')   and grid_obj_id = 'gridbox' ),'CERTDNNO','130','certDnNo','100','ro','center','str','false','LABEL','N','고지번호','kacCertDnList','gridbox','','','SITE','1.00','LABEL','certDnNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacCertDnList')   and grid_obj_id = 'gridbox' ),'CERTDNDESC','140','certDnDesc','150','ro','left','str','false','LABEL','N','고지명','kacCertDnList','gridbox','','','SITE','1.00','LABEL','certDnDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacCertDnList')   and grid_obj_id = 'gridbox' ),'REVISIONDATE','150','revisionDate','80','ro','center','str','false','LABEL','N','개정일자','kacCertDnList','gridbox','','','SITE','1.00','LABEL','revisionDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacCertDnList')   and grid_obj_id = 'gridbox' ),'EXPIREDATE','160','expireDate','80','ro','center','str','false','LABEL','N','만료일자','kacCertDnList','gridbox','','','SITE','1.00','LABEL','expireDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacCertDnList')   and grid_obj_id = 'gridbox' ),'CLAUSES','170','clauses','100','ro','left','str','false','LABEL','N','조항','kacCertDnList','gridbox','','','SITE','1.00','LABEL','clauses',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacCertDnList')   and grid_obj_id = 'gridbox' ),'REMARK','180','remark','200','ro','center','str','false','LABEL','N','비고','kacCertDnList','gridbox','','','SITE','1.00','LABEL','remark',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacCertDnList')   and grid_obj_id = 'gridbox' ),'CERTDNID','190','','60','ro','left','str','true','','Y','','kacCertDnList','gridbox','','','SITE','1.00','','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 

CREATE TABLE TACERTDNLIST (
COMP_NO VARCHAR2(6) not null
,CERTDNLIST_ID NUMBER(6) not null
,CERTDNLIST_NO VARCHAR2(50) not null
,DESCRIPTION VARCHAR2(200)
,START_DATE VARCHAR2(8)
,END_DATE VARCHAR2(8)
,CLAUSES VARCHAR2(50)
,REMARK VARCHAR2(512)
,CONSTRAINT PK_TACERTDNLIST PRIMARY KEY(COMP_NO, CERTDNLIST_ID)    );
CREATE UNIQUE INDEX PKU_TACERTDNLIST ON TACERTDNLIST(COMP_NO, CERTDNLIST_NO)   ;
CREATE SEQUENCE SQACERTDNLIST_ID START WITH 1000  NOMAXVALUE NOMINVALUE;

INSERT INTO TACERTDNLIST(COMP_NO, CERTDNLIST_ID, CERTDNLIST_NO, DESCRIPTION, START_DATE, END_DATE, CLAUSES, REMARK) VALUES('100',SQACERTDNLIST_ID.NEXTVAL, '제0000-0호','항공안전본부훈령','19600101','20070425','제8조','');
INSERT INTO TACERTDNLIST(COMP_NO, CERTDNLIST_ID, CERTDNLIST_NO, DESCRIPTION, START_DATE, END_DATE, CLAUSES, REMARK) VALUES('100',SQACERTDNLIST_ID.NEXTVAL, '제2007-7호','항공안전본부훈령','20070426','20090610','제8조','');
INSERT INTO TACERTDNLIST(COMP_NO, CERTDNLIST_ID, CERTDNLIST_NO, DESCRIPTION, START_DATE, END_DATE, CLAUSES, REMARK) VALUES('100',SQACERTDNLIST_ID.NEXTVAL, '제2009-338호','국토해양부고시','20090611','20110329','제8조','');
INSERT INTO TACERTDNLIST(COMP_NO, CERTDNLIST_ID, CERTDNLIST_NO, DESCRIPTION, START_DATE, END_DATE, CLAUSES, REMARK) VALUES('100',SQACERTDNLIST_ID.NEXTVAL, '제2011-125호','국토해양부고시','20110330','20130415','제8조','');
INSERT INTO TACERTDNLIST(COMP_NO, CERTDNLIST_ID, CERTDNLIST_NO, DESCRIPTION, START_DATE, END_DATE, CLAUSES, REMARK) VALUES('100',SQACERTDNLIST_ID.NEXTVAL, '제2013-127호','국토해양부고시','20130416','20131231','제8조','');
INSERT INTO TACERTDNLIST(COMP_NO, CERTDNLIST_ID, CERTDNLIST_NO, DESCRIPTION, START_DATE, END_DATE, CLAUSES, REMARK) VALUES('100',SQACERTDNLIST_ID.NEXTVAL, '제2013-889호','국토해양부고시','20140101','20140727','제8조','');
INSERT INTO TACERTDNLIST(COMP_NO, CERTDNLIST_ID, CERTDNLIST_NO, DESCRIPTION, START_DATE, END_DATE, CLAUSES, REMARK) VALUES('100',SQACERTDNLIST_ID.NEXTVAL, '제2014-462호','국토해양부고시','20140728','20150903','제8조','');
INSERT INTO TACERTDNLIST(COMP_NO, CERTDNLIST_ID, CERTDNLIST_NO, DESCRIPTION, START_DATE, END_DATE, CLAUSES, REMARK) VALUES('100',SQACERTDNLIST_ID.NEXTVAL, '제2015-660호','국토해양부고시','20150904','20161129','제8조','');
INSERT INTO TACERTDNLIST(COMP_NO, CERTDNLIST_ID, CERTDNLIST_NO, DESCRIPTION, START_DATE, END_DATE, CLAUSES, REMARK) VALUES('100',SQACERTDNLIST_ID.NEXTVAL, '제2016-805호','국토해양부고시','20161130','20170427','제8조','');
INSERT INTO TACERTDNLIST(COMP_NO, CERTDNLIST_ID, CERTDNLIST_NO, DESCRIPTION, START_DATE, END_DATE, CLAUSES, REMARK) VALUES('100',SQACERTDNLIST_ID.NEXTVAL, '제2017-264호','국토해양부고시','20170428','20171123','제8조','');
INSERT INTO TACERTDNLIST(COMP_NO, CERTDNLIST_ID, CERTDNLIST_NO, DESCRIPTION, START_DATE, END_DATE, CLAUSES, REMARK) VALUES('100',SQACERTDNLIST_ID.NEXTVAL, '제2017-777호','국토해양부고시','20171124','99991231','제8조','');

COMMENT ON TABLE TACERTDNLIST IS '(TACERTDNLIST)자격인증서 훈령고시 ';
COMMENT ON COLUMN TACERTDNLIST.COMP_NO IS '회사코드';
COMMENT ON COLUMN TACERTDNLIST.CERTDNLIST_ID IS '훈령고시ID';
COMMENT ON COLUMN TACERTDNLIST.CERTDNLIST_NO IS '고지번호';
COMMENT ON COLUMN TACERTDNLIST.DESCRIPTION IS '고시명';
COMMENT ON COLUMN TACERTDNLIST.START_DATE IS '개정일자';
COMMENT ON COLUMN TACERTDNLIST.END_DATE IS '만료일자';
COMMENT ON COLUMN TACERTDNLIST.CLAUSES IS '조항';
COMMENT ON COLUMN TACERTDNLIST.REMARK IS '비고';

insert into tamenu(menu_id, menu_no,description, menu_lvl, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  values(sqamenu_id.nextval, 'ZA115','자격인증훈령고시','2','ZG000',nvl((select page_id from tapage where file_name='kacCertDnList'),0),'kacCertDnList','110','','N','MENU','ZA115','MENU','ZA115','Y','WEB','SITE','1.00','');      update tamenu set description = '자격인증훈령고시' ,p_menu_id = nvl((select menu_id from tamenu where menu_no = 'ZG000'),0) ,p_menu_no = 'ZG000' ,menu_lvl = '2' ,page_id =  (select page_id from tapage where file_name = 'kacCertDnList') ,file_name = 'kacCertDnList' ,ord_no = '110' ,param = '' ,is_system = 'N' ,key_type ='MENU' ,key_no ='ZA115' ,basic_key_type ='MENU'  ,basic_key_no = 'ZA115' ,is_use ='Y' ,service_type ='WEB' ,site_type ='SITE' ,version_info =  '1.00' ,remark ='' where menu_no ='ZA115';           insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MENU','ZA115','자격인증훈령고시',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','자격인증훈령고시'); 
 
/** 2021-01-12 노정현  */

INSERT INTO TAPAGE(page_id, file_name, description, is_chkauth, REMARK, is_use, page_type) 
VALUES(SQAPAGE_ID.NEXTVAL, 'noAuthPageList','NoAuthPageList','N','No Auth','Y','SUB');


INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) 
VALUES(SQalang_id.NEXTVAL,'ko','MESSAGE','MGS0241','이 페이지에 대한 권한이 없습니다.','N','Y');      

INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) 
VALUES(SQalang_id.NEXTVAL,'ko','MESSAGE','MGS0242','관리자에게 문의 바랍니다..','N','Y');      

INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) 
VALUES(SQalang_id.NEXTVAL,'ko','MENU','NOAUTHPAGELIST','권한없음','N','Y');      

/* 2021-02-02 공항공사 반영 kac */

/** 2021-03-22 김영주  */

CREATE TABLE TAWRKRPTFIELD (
COMP_NO VARCHAR2(6) not null 
,WRKRPTFIELD_ID NUMBER(18) not null 
,WORK_DATE VARCHAR2(8)
,EQLOC_ID NUMBER(18)
,WRKTIME_TYPE VARCHAR2(20)
,EMP_ID NUMBER(18)
,WOWRK_NUM NUMBER(4)
,UPD_DATE VARCHAR2(20)
,REMARK VARCHAR2(512)
,CONSTRAINT PK_TAWRKRPTFIELD PRIMARY KEY(COMP_NO, WRKRPTFIELD_ID)    );
 CREATE UNIQUE INDEX PKU_TAWRKRPTFIELD ON TAWRKRPTFIELD(COMP_NO, WORK_DATE, EQLOC_ID, WRKTIME_TYPE)   ; 
 CREATE SEQUENCE SQAWRKRPTFIELD_ID START WITH 1000  NOMAXVALUE NOMINVALUE; 

COMMENT ON TABLE TAWRKRPTFIELD IS '(TAWRKRPTFIELD)근무보고(현장)';
COMMENT ON COLUMN TAWRKRPTFIELD.COMP_NO IS '회사코드';
COMMENT ON COLUMN TAWRKRPTFIELD.WRKRPTFIELD_ID IS '근무보고(현장) ID';
COMMENT ON COLUMN TAWRKRPTFIELD.WORK_DATE IS '근무일자';
COMMENT ON COLUMN TAWRKRPTFIELD.EQLOC_ID IS '현장id';
COMMENT ON COLUMN TAWRKRPTFIELD.WRKTIME_TYPE IS '근무형태';
COMMENT ON COLUMN TAWRKRPTFIELD.EMP_ID IS '보고자';
COMMENT ON COLUMN TAWRKRPTFIELD.WOWRK_NUM IS '근무인원';
COMMENT ON COLUMN TAWRKRPTFIELD.UPD_DATE IS '저장시간';
COMMENT ON COLUMN TAWRKRPTFIELD.REMARK IS '비고';

CREATE TABLE TAWRKRPTHQ (
COMP_NO VARCHAR2(6) not null 
,WRKRPTHQ_ID NUMBER(18) not null 
,WORK_DATE VARCHAR2(8)
,WRKTIME_TYPE VARCHAR2(20)
,EMP_ID NUMBER(18)
,REMARK VARCHAR2(512)
,CONSTRAINT PK_TAWRKRPTHQ PRIMARY KEY(COMP_NO, WRKRPTHQ_ID)    );
 CREATE UNIQUE INDEX PKU_TAWRKRPTHQ ON TAWRKRPTHQ(COMP_NO, WORK_DATE,  WRKTIME_TYPE)   ; 
 CREATE SEQUENCE SQAWRKRPTHQ_ID START WITH 1000  NOMAXVALUE NOMINVALUE; 

COMMENT ON TABLE TAWRKRPTHQ IS '(TAWRKRPTHQ)근무보고(본사)';
COMMENT ON COLUMN TAWRKRPTHQ.COMP_NO IS '회사코드';
COMMENT ON COLUMN TAWRKRPTHQ.WRKRPTHQ_ID IS '근무보고(본사) ID';
COMMENT ON COLUMN TAWRKRPTHQ.WORK_DATE IS '근무일자';
COMMENT ON COLUMN TAWRKRPTHQ.WRKTIME_TYPE IS '근무형태';
COMMENT ON COLUMN TAWRKRPTHQ.EMP_ID IS '보고자';
COMMENT ON COLUMN TAWRKRPTHQ.REMARK IS '비고';

update tamenu set p_menu_no = 'ZA000', menu_no = 'ZA200'
where p_menu_id = (select menu_id from tamenu where menu_no =  'ZA000')
and key_no = 'NORMALMNG';

insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacWorkReportFieldList','근무보고(현장)',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','근무보고(현장)'); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacWorkReportFieldDetail','근무보고(현장)',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','근무보고(현장)'); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacWorkReportFieldDetail','근무보고(현장) 상세',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'SITE','1.00','근무보고(현장) 상세'); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','workerCnt','근무인원(명)',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'','','근무인원(명)'); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','workType','근무형태',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'','','근무형태'); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','briefer','보고자',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','보고자'); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','lastUpdDate','최종수정일자',to_char(sysdate,'yyyymmdd'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','최종수정일자'); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MENU','ZA116','근무보고(현장)',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','근무보고(현장)'); 

insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacWorkReportFieldList','근무보고(현장)','근무보고(현장) 목록', 'Y' ,'Y','ML','WEB','PAGE','kacWorkReportFieldList','ZA116','DREAM','2.00','PAGE','kacWorkReportFieldList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacWorkReportFieldDetail','근무보고(현장)','근무보고(현장) 상세', 'Y' ,'Y','SD','WEB','PAGE','kacWorkReportFieldDetail','ZA116','DREAM','2.00','PAGE','kacWorkReportFieldDetail',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from tapage where file_name='kacWorkReportFieldList') ,  (select page_id from tapage where file_name='kacWorkReportFieldDetail') ,  '110',  'Y',  'TAB',  'kacWorkReportFieldDetail',  'kacWorkReportFieldList',  'kacWorkReportFieldDetail',  'SITE',  '1.00',  'TAB',  'kacWorkReportFieldDetail', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportFieldList') ,   (select button_id from tabutton where button_no = 'SEARCH') , 'FILTER', '110', 'Y', 'N', 'Y', 'N', 'SEARCH', 'BUTTON', 'kacWorkReportFieldList', 'SEARCH', 'DREAM', '2.00', 'BUTTON', 'SEARCH',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportFieldList') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'FILTER', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacWorkReportFieldList', 'COLSETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportFieldList') ,   (select button_id from tabutton where button_no = 'OPEN') , 'LIST', '110', 'Y', 'N', 'Y', 'N', 'OPEN', 'BUTTON', 'kacWorkReportFieldList', 'OPEN', 'DREAM', '2.00', 'BUTTON', 'OPEN',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportFieldList') ,   (select button_id from tabutton where button_no = 'CREATE') , 'LIST', '120', 'Y', 'Y', 'Y', 'N', 'CREATE', 'BUTTON', 'kacWorkReportFieldList', 'CREATE', 'DREAM', '2.00', 'BUTTON', 'CREATE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportFieldList') ,   (select button_id from tabutton where button_no = 'DELETE') , 'LIST', '130', 'Y', 'Y', 'Y', 'N', 'DELETE', 'BUTTON', 'kacWorkReportFieldList', 'DELETE', 'DREAM', '2.00', 'BUTTON', 'DELETE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportFieldList') ,   (select button_id from tabutton where button_no = 'EXCEL') , 'LIST', '140', 'Y', 'N', 'Y', 'N', 'EXCEL', 'BUTTON', 'kacWorkReportFieldList', 'EXCEL', 'DREAM', '2.00', 'BUTTON', 'EXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportFieldList') ,   (select button_id from tabutton where button_no = 'SETTING') , 'LIST', '150', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacWorkReportFieldList', 'SETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportFieldDetail') ,   (select button_id from tabutton where button_no = 'SAVE') , 'DETAIL', '110', 'Y', 'Y', 'Y', 'N', 'SAVE', 'BUTTON', 'kacWorkReportFieldDetail', 'SAVE', 'DREAM', '2.00', 'BUTTON', 'SAVE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportFieldDetail') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'DETAIL', '130', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacWorkReportFieldDetail', 'COLSETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportFieldDetail') ,   (select button_id from tabutton where button_no = 'CLOSE') , 'DETAIL', '140', 'Y', 'N', 'Y', 'N', 'CLOSE', 'BUTTON', 'kacWorkReportFieldDetail', 'CLOSE', 'DREAM', '2.00', 'BUTTON', 'CLOSE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacWorkReportFieldList') , 'kacWorkReportFieldDTO.filterEqLocDesc', '현장명', 'N', '110', 'Y', 'LABEL', 'mngFieldDesc', 'N',   'N',  'kacWorkReportFieldList',  'N',  'SITE',  '1.00',  'LABEL',  'mngFieldDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacWorkReportFieldList') , 'kacWorkReportFieldDTO.filterFromWorkDate', '근무일자', 'N', '120', 'Y', 'LABEL', 'workStartEndDate', 'N',   'N',  'kacWorkReportFieldList',  'N',  'SITE',  '1.00',  'LABEL',  'workStartEndDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacWorkReportFieldList') , 'kacWorkReportFieldDTO.filterWorkTypeDesc', '근무형태', 'N', '130', 'Y', 'LABEL', 'workType', 'N',   'N',  'kacWorkReportFieldList',  'N',  'SITE',  '1.00',  'LABEL',  'workType', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacWorkReportFieldDetail') , 'kacWorkReportFieldDTO.eqLocDesc', '현장명', 'N', '110', 'Y', 'LABEL', 'mngFieldDesc', 'Y',   'N',  'kacWorkReportFieldDetail',  'N',  'SITE',  '1.00',  'LABEL',  'mngFieldDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacWorkReportFieldDetail') , 'kacWorkReportFieldDTO.workDate', '근무일자', 'N', '120', 'Y', 'LABEL', 'workStartEndDate', 'Y',   'N',  'kacWorkReportFieldDetail',  'N',  'SITE',  '1.00',  'LABEL',  'workStartEndDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacWorkReportFieldDetail') , 'kacWorkReportFieldDTO.workTypeDesc', '근무형태', 'N', '130', 'Y', 'LABEL', 'workType', 'Y',   'N',  'kacWorkReportFieldDetail',  'N',  'SITE',  '1.00',  'LABEL',  'workType', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacWorkReportFieldDetail') , 'kacWorkReportFieldDTO.empName', '보고자', 'N', '140', 'Y', 'LABEL', 'briefer', 'Y',   'N',  'kacWorkReportFieldDetail',  'N',  'SITE',  '1.00',  'LABEL',  'briefer', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacWorkReportFieldDetail') , 'kacWorkReportFieldDTO.empCnt', '근무인원(명)', 'N', '150', 'Y', 'LABEL', 'workerCnt', 'Y',   'N',  'kacWorkReportFieldDetail',  'N',  'SITE',  '1.00',  'LABEL',  'workerCnt', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacWorkReportFieldDetail') , 'kacWorkReportFieldDTO.updDateTime', '최종수정일자', 'N', '160', 'Y', 'LABEL', 'lastUpdDate', 'N',   'Y',  'kacWorkReportFieldDetail',  'Y',  'SITE',  '1.00',  'LABEL',  'lastUpdDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacWorkReportFieldDetail') , 'kacWorkReportFieldDTO.remark', '비고', 'N', '170', 'Y', 'LABEL', 'remark', 'N',   'N',  'kacWorkReportFieldDetail',  'N',  'SITE',  '1.00',  'LABEL',  'remark', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacWorkReportFieldList') ,'gridbox', (select description from tapage where file_name = 'kacWorkReportFieldList') ,'8','kacWorkReportFieldList','SITE','1.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportFieldList')   and grid_obj_id = 'gridbox' ),'ISDELCHECK','110','ISDELCHECK','60','ch','center','na','false','LABEL','N','선택','kacWorkReportFieldList','gridbox','','','SITE','1.00','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportFieldList')   and grid_obj_id = 'gridbox' ),'SEQNO','120','seqNo','80','cntr','center','na','false','LABEL','N','순번','kacWorkReportFieldList','gridbox','','','SITE','1.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportFieldList')   and grid_obj_id = 'gridbox' ),'EQLOCDESC','130','mngFieldDesc','500','ro','left','str','false','LABEL','N','현장명','kacWorkReportFieldList','gridbox','','','SITE','1.00','LABEL','mngFieldDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportFieldList')   and grid_obj_id = 'gridbox' ),'WORKDATE','140','workStartEndDate','100','datero','center','str','false','LABEL','N','근무일자','kacWorkReportFieldList','gridbox','','','SITE','1.00','LABEL','workStartEndDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportFieldList')   and grid_obj_id = 'gridbox' ),'WORKTYPEDESC','150','workType','100','ro','center','str','false','LABEL','N','근무형태','kacWorkReportFieldList','gridbox','','','SITE','1.00','LABEL','workType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportFieldList')   and grid_obj_id = 'gridbox' ),'EMPNAME','160','briefer','80','ro','center','str','false','LABEL','N','보고자','kacWorkReportFieldList','gridbox','','','SITE','1.00','LABEL','briefer',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportFieldList')   and grid_obj_id = 'gridbox' ),'EMPCNT','170','workerCnt','80','ron','right','int','false','LABEL','N','근무인원(명)','kacWorkReportFieldList','gridbox','','','SITE','1.00','LABEL','workerCnt',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportFieldList')   and grid_obj_id = 'gridbox' ),'REMARK','180','remark','150','ro','left','str','false','LABEL','N','비고','kacWorkReportFieldList','gridbox','','','SITE','1.00','LABEL','remark',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportFieldList')   and grid_obj_id = 'gridbox' ),'WRKRPTFIELDID','190','','60','ro','left','str','true','','Y','','kacWorkReportFieldList','gridbox','','','SITE','1.00','','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' );
 
insert into tamenu(menu_id, menu_no,description, menu_lvl, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  values(sqamenu_id.nextval, 'ZA116','근무보고(현장)','3','ZA200',nvl((select page_id from tapage where file_name='kacWorkReportFieldList'),0),'kacWorkReportFieldList','110','','N','MENU','ZA116','MENU','ZA116','Y','WEB','SITE','1.00','');      
update tamenu set description = '근무보고(현장)' ,p_menu_id = nvl((select menu_id from tamenu where menu_no = 'ZA200'),0) ,p_menu_no = 'ZA200' ,menu_lvl = '3' ,page_id =  (select page_id from tapage where file_name = 'kacWorkReportFieldList') ,file_name = 'kacWorkReportFieldList' ,ord_no = '110' ,param = '' ,is_system = 'N' ,key_type ='MENU' ,key_no ='ZA116' ,basic_key_type ='MENU'  ,basic_key_no = 'ZA116' ,is_use ='Y' ,service_type ='WEB' ,site_type ='SITE' ,version_info =  '1.00' ,remark ='' where menu_no ='ZA116';

/** 2021-03-25 이지수  */
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacWorkReportHqList','근무보고(본사)',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','근무보고(본사)'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacWorkReportHqDetail','근무보고(본사)',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','근무보고(본사)'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacWorkReportHqDetail','근무보고(본사) 상세',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'','','근무보고(본사) 상세'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','BUTTON','WORKRPTPRINT','근무보고 총괄 출력',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','근무보고 총괄 출력'); 
 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','HQMANAGER','본사담당자',TO_CHAR(SYSDATE,'yyyymmdd'),'N','Y','',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','본사담당자'); 
 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','NOTICEKR','공지사항',TO_CHAR(SYSDATE,'yyyymmdd'),'N','Y','',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','공지사항'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MENU','ZA117','근무보고(본사)',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','근무보고(본사)'); 

 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacWorkReportHqList','근무보고(본사)','근무보고(본사) 목록', 'Y' ,'Y','ML','WEB','PAGE','kacWorkReportHqList','ZA117','DREAM','2.00','PAGE','kacWorkReportHqList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacWorkReportHqDetail','근무보고(본사)','근무보고(본사) 상세', 'Y' ,'Y','SD','WEB','PAGE','kacWorkReportHqDetail','ZA117','DREAM','2.00','PAGE','kacWorkReportHqDetail',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from tapage where file_name='kacWorkReportHqList') ,  (select page_id from tapage where file_name='kacWorkReportHqDetail') ,  '110',  'Y',  'TAB',  'kacWorkReportHqDetail',  'kacWorkReportHqList',  'kacWorkReportHqDetail',  '',  '',  'TAB',  'kacWorkReportHqDetail', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));

insert into tabutton(button_id, button_no, description, is_use, ord_no,service_type, site_type, version_info, cre_date, upd_date) values(sqabutton_id.nextval,'WORKRPTPRINT','근무보고 총괄 출력','Y','100','WEB','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportHqList') ,   (select button_id from tabutton where button_no = 'SEARCH') , 'FILTER', '110', 'Y', 'N', 'Y', 'N', 'SEARCH', 'BUTTON', 'kacWorkReportHqList', 'SEARCH', 'DREAM', '2.00', 'BUTTON', 'SEARCH',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportHqList') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'FILTER', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacWorkReportHqList', 'COLSETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportHqList') ,   (select button_id from tabutton where button_no = 'WORKRPTPRINT') , 'LIST', '100', 'Y', 'Y', 'Y', 'N', 'WORKRPTPRINT', 'BUTTON', 'kacWorkReportHqList', 'WORKRPTPRINT', 'DREAM', '2.00', 'BUTTON', 'WORKRPTPRINT',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportHqList') ,   (select button_id from tabutton where button_no = 'OPEN') , 'LIST', '110', 'Y', 'N', 'Y', 'N', 'OPEN', 'BUTTON', 'kacWorkReportHqList', 'OPEN', 'DREAM', '2.00', 'BUTTON', 'OPEN',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportHqList') ,   (select button_id from tabutton where button_no = 'CREATE') , 'LIST', '120', 'Y', 'Y', 'Y', 'N', 'CREATE', 'BUTTON', 'kacWorkReportHqList', 'CREATE', 'DREAM', '2.00', 'BUTTON', 'CREATE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportHqList') ,   (select button_id from tabutton where button_no = 'DELETE') , 'LIST', '130', 'Y', 'Y', 'Y', 'N', 'DELETE', 'BUTTON', 'kacWorkReportHqList', 'DELETE', 'DREAM', '2.00', 'BUTTON', 'DELETE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportHqList') ,   (select button_id from tabutton where button_no = 'EXCEL') , 'LIST', '140', 'Y', 'N', 'Y', 'N', 'EXCEL', 'BUTTON', 'kacWorkReportHqList', 'EXCEL', 'DREAM', '2.00', 'BUTTON', 'EXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportHqList') ,   (select button_id from tabutton where button_no = 'SETTING') , 'LIST', '150', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacWorkReportHqList', 'SETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportHqDetail') ,   (select button_id from tabutton where button_no = 'SAVE') , 'DETAIL', '110', 'Y', 'Y', 'Y', 'N', 'SAVE', 'BUTTON', 'kacWorkReportHqDetail', 'SAVE', 'DREAM', '2.00', 'BUTTON', 'SAVE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportHqDetail') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'DETAIL', '130', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacWorkReportHqDetail', 'COLSETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacWorkReportHqDetail') ,   (select button_id from tabutton where button_no = 'CLOSE') , 'DETAIL', '140', 'Y', 'N', 'Y', 'N', 'CLOSE', 'BUTTON', 'kacWorkReportHqDetail', 'CLOSE', 'DREAM', '2.00', 'BUTTON', 'CLOSE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

 insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacWorkReportHqList') ,'gridbox', (select description from tapage where file_name = 'kacWorkReportHqList') ,'10','kacWorkReportHqList','','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportHqList')   and grid_obj_id = 'gridbox' ),'ISDELCHECK','110','ISDELCHECK','60','ch','center','na','false','LABEL','N','선택','kacWorkReportHqList','gridbox','','','','','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportHqList')   and grid_obj_id = 'gridbox' ),'SEQNO','120','seqNo','80','cntr','center','na','false','LABEL','N','순번','kacWorkReportHqList','gridbox','','','','','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportHqList')   and grid_obj_id = 'gridbox' ),'WORKDATE','130','workDate','100','datero','left','str','false','LABEL','N','일자','kacWorkReportHqList','gridbox','TAWRKRPTHQ','WORK_DATE','','','LABEL','workDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportHqList')   and grid_obj_id = 'gridbox' ),'WORKTYPEDESC','140','workType','100','ro','left','str','false','LABEL','N','근무형태','kacWorkReportHqList','gridbox','TAWRKRPTHQ','WRKTIME_TYPE','','','LABEL','workType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportHqList')   and grid_obj_id = 'gridbox' ),'EMPNAME','150','HQMANAGER','100','ro','left','str','false','LABEL','N','본사담당자','kacWorkReportHqList','gridbox','TAWRKRPTHQ','EMP_ID','','','LABEL','HQMANAGER',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportHqList')   and grid_obj_id = 'gridbox' ),'REMARK','160','NOTICEKR','200','ro','left','str','false','LABEL','N','공지사항','kacWorkReportHqList','gridbox','TAWRKRPTHQ','REMARK','','','LABEL','NOTICEKR',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacWorkReportHqList')   and grid_obj_id = 'gridbox' ),'WRKRPTHQID','170','','60','ro','left','str','true','','Y','','kacWorkReportHqList','gridbox','TAWRKRPTHQ','WRKRPTHQ_ID','','','','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 

 insert into tamenu(menu_id, menu_no,description, menu_lvl, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  values(sqamenu_id.nextval, 'ZA117','근무보고(본사)','3','ZA200',nvl((select page_id from tapage where file_name='kacWorkReportHqList'),0),'kacWorkReportHqList','130','','N','MENU','ZA117','MENU','ZA117','Y','WEB','SITE','1.00',''); 
 update tamenu set description = '근무보고(본사)' ,p_menu_id = nvl((select menu_id from tamenu where menu_no = 'ZA200'),0) ,p_menu_no = 'ZA200' ,menu_lvl = '3' ,page_id =  (select page_id from tapage where file_name = 'kacWorkReportHqList') ,file_name = 'kacWorkReportHqList' ,ord_no = '130' ,param = '' ,is_system = 'N' ,key_type ='MENU' ,key_no ='ZA117' ,basic_key_type ='MENU'  ,basic_key_no = 'ZA117' ,is_use ='Y' ,service_type ='WEB' ,site_type ='SITE' ,version_info =  '1.00' ,remark ='' where menu_no ='ZA117'; 

/** 2021-03-25 이근환  */
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacKpiInsList','성능점검실적',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','성능점검실적'); 
INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','MENU','ZA119','성능점검실적',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','성능점검실적'); 
INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','PAGE','kacKpiFuncInsList','성능확인점검실적',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','성능확인점검실적'); 
INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','MENU','ZA120','성능확인점검실적',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','성능확인점검실적'); 

insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacKpiInsList','성능점검실적','성능점검실적','Y','Y','ML','WEB','PAGE','kacKpiInsList','ZA119','SITE','1.00','PAGE','kacKpiInsList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
INSERT INTO tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES(sqapage_id.NEXTVAL, 'kacKpiFuncInsList','성능확인점검실적','성능확인점검실적','Y','Y','ML','WEB','PAGE','kacKpiFuncInsList','ZA120','SITE','1.00','PAGE','kacKpiFuncInsList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacKpiInsList') ,   (select button_id from tabutton where button_no = 'SEARCH') , 'FILTER', '100', 'Y', 'N', 'Y', 'N', 'SEARCH', 'BUTTON', 'kacKpiInsList', 'SEARCH', 'SITE', '1.00', 'BUTTON', 'SEARCH',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacKpiInsList') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'FILTER', '180', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacKpiInsList', 'COLSETTING', 'SITE', '1.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacKpiInsList') ,   (select button_id from tabutton where button_no = 'EXCEL') , 'LIST', '110', 'Y', 'N', 'Y', 'N', 'EXCEL', 'BUTTON', 'kacKpiInsList', 'EXCEL', 'SITE', '1.00', 'BUTTON', 'EXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacKpiInsList') ,   (select button_id from tabutton where button_no = 'SETTING') , 'LIST', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacKpiInsList', 'SETTING', 'SITE', '1.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacKpiFuncInsList') ,   (select button_id from tabutton where button_no = 'SEARCH') , 'FILTER', '100', 'Y', 'N', 'Y', 'N', 'SEARCH', 'BUTTON', 'kacKpiFuncInsList', 'SEARCH', 'SITE', '1.00', 'BUTTON', 'SEARCH',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacKpiFuncInsList') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'FILTER', '180', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacKpiFuncInsList', 'COLSETTING', 'SITE', '1.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacKpiFuncInsList') ,   (select button_id from tabutton where button_no = 'EXCEL') , 'LIST', '110', 'Y', 'N', 'Y', 'N', 'EXCEL', 'BUTTON', 'kacKpiFuncInsList', 'EXCEL', 'SITE', '1.00', 'BUTTON', 'EXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacKpiFuncInsList') ,   (select button_id from tabutton where button_no = 'SETTING') , 'LIST', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacKpiFuncInsList', 'SETTING', 'SITE', '1.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacKpiInsList') , 'kacKpiInsDTO.filterEqLocDesc', '위치명', 'N', '110', 'Y', 'LABEL', 'eqLocName', 'N',   'N',  'kacKpiInsList',  'N',  'SITE',  '1.00',  'LABEL',  'eqLocName', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacKpiInsList') , 'kacKpiInsDTO.filterFromDate', '년월', 'N', '120', 'Y', 'LABEL', 'yyyymm', 'N',   'N',  'kacKpiInsList',  'N',  'SITE',  '1.00',  'LABEL',  'yyyymm', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacKpiFuncInsList') , 'kacKpiFuncInsDTO.filterEqLocDesc', '위치명', 'N', '110', 'Y', 'LABEL', 'eqLocName', 'N',   'N',  'kacKpiFuncInsList',  'N',  'SITE',  '1.00',  'LABEL',  'eqLocName', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacKpiFuncInsList') , 'kacKpiFuncInsDTO.filterFromDate', '년월', 'N', '120', 'Y', 'LABEL', 'yyyymm', 'N',   'N',  'kacKpiFuncInsList',  'N',  'SITE',  '1.00',  'LABEL',  'yyyymm', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO tamenu(menu_id, menu_no,description, menu_lvl, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  VALUES(sqamenu_id.NEXTVAL, 'ZA119','성능점검실적','3','ZA100',nvl((SELECT page_id FROM tapage WHERE file_name='kacKpiInsList'),0),'kacKpiInsList','130','','N','MENU','ZA119','MENU','ZA119','Y','WEB','SITE','1.00','');      
UPDATE tamenu set description = '성능점검실적' ,p_menu_id = nvl((SELECT menu_id FROM tamenu WHERE menu_no = 'ZA100'),0) ,p_menu_no = 'ZA100' ,menu_lvl = '3' ,page_id =  (SELECT page_id FROM tapage WHERE file_name = 'kacKpiInsList') ,file_name = 'kacKpiInsList' ,ord_no = '130' ,param = '' ,is_system = 'N' ,key_type ='MENU' ,key_no ='ZA119' ,basic_key_type ='MENU'  ,basic_key_no = 'ZA119' ,is_use ='Y' ,service_type ='WEB' ,site_type ='SITE' ,version_info =  '1.00' ,remark ='' WHERE menu_no ='ZA119'; 
INSERT INTO tamenu(menu_id, menu_no,description, menu_lvl, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  VALUES(sqamenu_id.NEXTVAL, 'ZA120','성능확인점검실적','3','ZA100',nvl((SELECT page_id FROM tapage WHERE file_name='kacKpiFuncInsList'),0),'kacKpiFuncInsList','140','','N','MENU','ZA120','MENU','ZA120','Y','WEB','SITE','1.00','');      
UPDATE tamenu set description = '성능확인점검실적' ,p_menu_id = nvl((SELECT menu_id FROM tamenu WHERE menu_no = 'ZA100'),0) ,p_menu_no = 'ZA100' ,menu_lvl = '3' ,page_id =  (SELECT page_id FROM tapage WHERE file_name = 'kacKpiFuncInsList') ,file_name = 'kacKpiFuncInsList' ,ord_no = '140' ,param = '' ,is_system = 'N' ,key_type ='MENU' ,key_no ='ZA120' ,basic_key_type ='MENU'  ,basic_key_no = 'ZA120' ,is_use ='Y' ,service_type ='WEB' ,site_type ='SITE' ,version_info =  '1.00' ,remark ='' WHERE menu_no ='ZA120'; 

/** 2021-04-08 박준영  */

insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','MAIN_NOTICE.F04','',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'','',''); 

insert into tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no)  values(sqacdsysd_id.nextval, (select cdsysm_id from tacdsysm where list_type = 'MAIN_NOTICE') , 'MAIN_NOTICE','F04','','540','Y','근무보고','F','','','CODESET' ,'MAIN_NOTICE.F04',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss') ,'','','CODESET' ,'MAIN_NOTICE.F04' ); 
update tacdsysd set description='근무보고', ord_no='540', is_use='Y',remark='근무보고',param1='F',param2='',param3='',key_type='CODESET',key_no='MAIN_NOTICE.F04',upd_date=to_char(sysdate,'yyyymmhh24miss'),site_type='',version_info='' where list_type='MAIN_NOTICE' and cdsysd_no='F04' ; 
 
/* 2021-04-20 공항공사 반영 kac */

/** 2021-07-20 김영주  */
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','ZRCYXLS_DATA_TYPE.PMIO','성능확인점검결과',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','성능확인점검결과'); 
insert into tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no)  values(sqacdsysd_id.nextval, (select cdsysm_id from tacdsysm where list_type = 'ZRCYXLS_DATA_TYPE') , 'ZRCYXLS_DATA_TYPE','PMIO','성능확인점검결과','150','Y','','','','','CODESET' ,'ZRCYXLS_DATA_TYPE.PMIO',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss') ,'SITE','1.00','CODESET' ,'Y' ); 
insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacMgrExcelDownloadList') ,'pmio_gridbox', (select description from tapage where file_name = 'kacMgrExcelDownloadList') ,'8','kacMgrExcelDownloadList','SITE','1.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'));
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmio_gridbox' ),'SEQNO','110','seqNo','80','cntr','center','na','false','LABEL','N','순번','kacMgrExcelDownloadList','pmio_gridbox','','','SITE','1.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmio_gridbox' ),'airportDesc','120','airportDesc','80','ro','left','str','false','LABEL','N','공항명','kacMgrExcelDownloadList','pmio_gridbox','','','SITE','1.00','LABEL','airportDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmio_gridbox' ),'deptDesc','130','deptDesc','80','ro','left','str','false','LABEL','N','부서명','kacMgrExcelDownloadList','pmio_gridbox','','','SITE','1.00','LABEL','deptDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmio_gridbox' ),'empEqlocDesc','140','wname','80','ro','left','str','false','LABEL','N','현장명','kacMgrExcelDownloadList','pmio_gridbox','','','SITE','1.00','LABEL','wname',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmio_gridbox' ),'equipDesc','150','equipDesc','80','ro','left','str','false','LABEL','N','시설명','kacMgrExcelDownloadList','pmio_gridbox','','','SITE','1.00','LABEL','equipDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmio_gridbox' ),'wkorDate','160','inspectDate','80','datero','left','str','false','LABEL','N','점검일자','kacMgrExcelDownloadList','pmio_gridbox','','','SITE','1.00','LABEL','inspectDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmio_gridbox' ),'CHECKPOINT','170','checkPoint','80','ro','left','str','false','LABEL','N','점검항목','kacMgrExcelDownloadList','pmio_gridbox','','','SITE','1.00','LABEL','checkPoint',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmio_gridbox' ),'resultValue','180','resultVal','80','ro','center','str','false','LABEL','N','점검값','kacMgrExcelDownloadList','pmio_gridbox','','','SITE','1.00','LABEL','resultVal',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmio_gridbox' ),'checkMin','190','checkMin','80','ro','right','str','false','LABEL','N','하한치','kacMgrExcelDownloadList','pmio_gridbox','','','SITE','1.00','LABEL','checkMin',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmio_gridbox' ),'checkBasisVal','200','checkBasisVal','80','ro','right','str','false','LABEL','N','표준치','kacMgrExcelDownloadList','pmio_gridbox','','','SITE','1.00','LABEL','checkBasisVal',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmio_gridbox' ),'checkMax','210','checkMax','80','ro','right','str','false','LABEL','N','상한치','kacMgrExcelDownloadList','pmio_gridbox','','','SITE','1.00','LABEL','checkMax',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmio_gridbox' ),'uom','220','uom','80','ro','center','str','false','LABEL','N','단위','kacMgrExcelDownloadList','pmio_gridbox','','','SITE','1.00','LABEL','uom',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 

/* 2021-08-31 공항공사 반영 kac */

/** 2021-09-24 김영주  */
ALTER TABLE TAAPPRLIST MODIFY REMARK varchar2(1024);

/* 2021-10-12 공항공사 반영 kac */

/** 2021-11-04 김영주  */
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmio_gridbox' ),'rsltStatusDesc','175','rsltStatusDesc','80','ro','left','str','false','LABEL','N','점검결과','kacMgrExcelDownloadList','pmio_gridbox','','','SITE','1.00','LABEL','rsltStatusDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' ); 
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacMgrExcelDownloadList') , 'kacMgrExcelDownloadDTO.filterAirportDesc', '공항명', 'N', '120', 'Y', 'LABEL', 'airportDesc', 'N',   'N',  'kacMgrExcelDownloadList',  'N',  'DREAM',  '2.00',  'LABEL',  'airportDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacMgrExcelDownloadList') , 'kacMgrExcelDownloadDTO.filterFromDate', '조회기간', 'N', '130', 'Y', 'LABEL', 'fromtoday1', 'N',   'N',  'kacMgrExcelDownloadList',  'N',  'DREAM',  '2.00',  'LABEL',  'fromtoday1', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
update tapggridcol set key_no = 'equipNo' where pggrid_id in (SElect pggrid_id from tapggrid where page_id in  (Select page_id from tapage where file_name = 'kacMgrExcelDownloadList')) and grid_obj_id = 'bdeq_gridbox' and upper(column_id) = upper('itemNo');
update tapggridcol set key_no = 'model' where pggrid_id in (SElect pggrid_id from tapggrid where page_id in  (Select page_id from tapage where file_name = 'kacMgrExcelDownloadList')) and grid_obj_id = 'bdeq_gridbox' and upper(column_id) = upper('modelNo');
update tapggridcol set key_no = 'eqCtgType' where pggrid_id in (SElect pggrid_id from tapggrid where page_id in  (Select page_id from tapage where file_name = 'kacMgrExcelDownloadList')) and grid_obj_id = 'bdeq_gridbox' and upper(column_id) = upper('eqCtgTypeDesc');
update tapggridcol set key_no = 'equipStatus' where pggrid_id in (SElect pggrid_id from tapggrid where page_id in  (Select page_id from tapage where file_name = 'kacMgrExcelDownloadList')) and grid_obj_id = 'bdeq_gridbox' and upper(column_id) = upper('eqStatusDesc');
update tapggridcol set key_no = 'OldEqNo' where pggrid_id in (SElect pggrid_id from tapggrid where page_id in  (Select page_id from tapage where file_name = 'kacMgrExcelDownloadList')) and grid_obj_id = 'bdeq_gridbox' and upper(column_id) = upper('oldEqNo');
update tapggridcol set key_no = 'eqGrade' where pggrid_id in (SElect pggrid_id from tapggrid where page_id in  (Select page_id from tapage where file_name = 'kacMgrExcelDownloadList')) and grid_obj_id = 'bdeq_gridbox' and upper(column_id) = upper('eqGradeDesc');
update tapggridcol set key_no = 'emgGrade' where pggrid_id in (SElect pggrid_id from tapggrid where page_id in  (Select page_id from tapage where file_name = 'kacMgrExcelDownloadList')) and grid_obj_id = 'bdeq_gridbox' and upper(column_id) = upper('emgGradeDesc');
update tapggridcol set key_no = 'imptGrade' where pggrid_id in (SElect pggrid_id from tapggrid where page_id in  (Select page_id from tapage where file_name = 'kacMgrExcelDownloadList')) and grid_obj_id = 'bdeq_gridbox' and upper(column_id) = upper('impGradeDesc');
update tapggridcol set key_no = 'eqFamily' where pggrid_id in (SElect pggrid_id from tapggrid where page_id in  (Select page_id from tapage where file_name = 'kacMgrExcelDownloadList')) and grid_obj_id = 'bdeq_gridbox' and upper(column_id) = upper('eqFamilyDesc');
update tapggridcol set key_no = 'equipDesc' where pggrid_id in (SElect pggrid_id from tapggrid where page_id in  (Select page_id from tapage where file_name = 'kacMgrExcelDownloadList')) and grid_obj_id = 'bdeq_gridbox' and upper(column_id) = upper('eqDesc');

/* 2021-11-09 공항공사 반영 kac */

/** 2022-01-21 김영주  */
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmio_gridbox' ),'maker','153','maker','100','ro','left','str','false','LABEL','N','제작사','kacMgrExcelDownloadList','pmio_gridbox','','','SITE','1.00','LABEL','maker',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' );
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacMgrExcelDownloadList')   and grid_obj_id = 'pmio_gridbox' ),'model','156','model','80','ro','left','str','false','LABEL','N','모델','kacMgrExcelDownloadList','pmio_gridbox','','','SITE','1.00','LABEL','model',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' );

/** 2022-01-28 김영주  */
insert into tapgpage (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO, REMARK, FILE_NAME, C_FILE_NAME)
values (sqapgpage_id.nextval, (select page_id from tapage where file_name = 'workCalPmRInsPeriodList'), (select page_id from tapage where file_name = 'workPmiDetail'), '10','Y','LABEL','pmNo','', 'workCalPmRInsPeriodList', 'workPmiDetail' );

/* 2022-02-15 공항공사 반영 kac */

/** 2022-04-20 노정현  */
ALTER TABLE TAUSER ADD IS_LOCKED varchar2(20 BYTE);

ALTER TABLE TAUSER ADD LOGIN_FAIL_CNT number(18);

INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
VALUES((SELECT comp_no FROM TACOMP WHERE is_use = 'Y' AND init_ct_path_yn = 'Y' AND ROWNUM = 1),SQACONFIG_ID.NEXTVAL,'PW_FAIL_LIMIT_CNT', '5', '로그인시 비밀번호를 이 값 이상으로 실패하면 해당 계정은 관리자가 사용자에 대한 계정을 Reset해야만 로그인 가능 설정값이 0이면 무제한으로 로그인 시도 가능', 'Y'); 

 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','MESSAGE','MSG0253','회 연속 로그인 실패 시, 해당 계정은 잠금상태가 됩니다.',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','회 연속 로그인 실패 시, 해당 계정은 잠금상태가 됩니다.'); 
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','MESSAGE','MSG0254','(현재',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','(현재'); 
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','MESSAGE','MSG0255','회 로그인 실패)',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','회 로그인 실패)'); 
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','MESSAGE','MSG0286','계정정보가 맞지 않습니다.',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','계정정보가 맞지 않습니다.'); 
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','MESSAGE','MSG0287','아이디와 비밀번호를 다시 한번 확인 해 주세요.',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','아이디와 비밀번호를 다시 한번 확인 해 주세요.'); 
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','MESSAGE','MSG0288','아이디나 비밀번호를 잊어버렸을 경우 시스템담당자에게 문의하세요.',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','아이디나 비밀번호를 잊어버렸을 경우 시스템담당자에게 문의하세요.'); 
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','MESSAGE','MSG0289','계정이 잠금상태입니다.',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','계정이 잠금상태입니다.'); 
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','MESSAGE','MSG0290','관리자에게 문의바랍니다.',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'','','관리자에게 문의바랍니다.'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','isLocked','잠김여부',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','잠김여부'); 

 update tauser set is_locked ='N';
 
/* 2022-04-26 공항공사 반영 kac */
 
/** 2022-08-17 김영주  */
ALTER TABLE TAWRKDAYRPT ADD APPR_DATE varchar2(8) ;
ALTER TABLE TAWRKDAYRPT ADD APPR_BY number(18) ;
COMMENT ON COLUMN TAWRKDAYRPT.APPR_DATE IS '결재일자';
COMMENT ON COLUMN TAWRKDAYRPT.APPR_BY IS '결재자';
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAWRKDAYRPT'),'TAWRKDAYRPT', 'APPR_DATE','결재일자','varchar2','8','18','','','','','','',to_char(sysdate,'yyyymmdd'),'Y');
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAWRKDAYRPT'),'TAWRKDAYRPT', 'APPR_BY','결재자','number','18','19','','','','','','',to_char(sysdate,'yyyymmdd'),'Y');

ALTER TABLE TAPMINSLIST ADD APPR_DATE varchar2(8) ;
ALTER TABLE TAPMINSLIST ADD APPR_BY number(18) ;
ALTER TABLE TAPMINSLIST ADD REVIEW_DATE varchar2(8) ;
ALTER TABLE TAPMINSLIST ADD REVIEW_BY number(18) ;
COMMENT ON COLUMN TAPMINSLIST.APPR_DATE IS '결재일자';
COMMENT ON COLUMN TAPMINSLIST.APPR_BY IS '결재자';
COMMENT ON COLUMN TAPMINSLIST.REVIEW_DATE IS '검토일자';
COMMENT ON COLUMN TAPMINSLIST.REVIEW_BY IS '검토자';
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAPMINSLIST'),'TAPMINSLIST', 'APPR_DATE','결재일자','varchar2','8','35','','','','','','',to_char(sysdate,'yyyymmdd'),'Y');
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAPMINSLIST'),'TAPMINSLIST', 'APPR_BY','결재자','number','18','36','','','','','','',to_char(sysdate,'yyyymmdd'),'Y');
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAPMINSLIST'),'TAPMINSLIST', 'REVIEW_DATE','검토일자','varchar2','8','37','','','','','','',to_char(sysdate,'yyyymmdd'),'Y');
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAPMINSLIST'),'TAPMINSLIST', 'REVIEW_BY','검토자','number','18','38','','','','','','',to_char(sysdate,'yyyymmdd'),'Y');

ALTER TABLE TAPMINSDLIST ADD APPR_DATE varchar2(8) ;
ALTER TABLE TAPMINSDLIST ADD APPR_BY number(18) ;
ALTER TABLE TAPMINSDLIST ADD REVIEW_DATE varchar2(8) ;
ALTER TABLE TAPMINSDLIST ADD REVIEW_BY number(18) ;
COMMENT ON COLUMN TAPMINSDLIST.APPR_DATE IS '결재일자';
COMMENT ON COLUMN TAPMINSDLIST.APPR_BY IS '결재자';
COMMENT ON COLUMN TAPMINSDLIST.REVIEW_DATE IS '검토일자';
COMMENT ON COLUMN TAPMINSDLIST.REVIEW_BY IS '검토자';
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAPMINSDLIST'),'TAPMINSDLIST', 'APPR_DATE','결재일자','varchar2','8','34','','','','','','',to_char(sysdate,'yyyymmdd'),'Y');
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAPMINSDLIST'),'TAPMINSDLIST', 'APPR_BY','결재자','number','18','35','','','','','','',to_char(sysdate,'yyyymmdd'),'Y');
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAPMINSDLIST'),'TAPMINSDLIST', 'REVIEW_DATE','검토일자','varchar2','8','36','','','','','','',to_char(sysdate,'yyyymmdd'),'Y');
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAPMINSDLIST'),'TAPMINSDLIST', 'REVIEW_BY','검토자','number','18','37','','','','','','',to_char(sysdate,'yyyymmdd'),'Y');

update tapggridcol set column_id = 'reviewDate' where pggrid_id =(SELECT PGGRID_ID FROM TAPGGRID WHERE PAGE_ID = (SELECT PAGE_ID FROM TAPAGE WHERE FILE_NAME = 'workPmiDInsList')) and upper(column_id) = upper('VIEWDATE');
update tapggridcol set column_id = 'reviewByName' where pggrid_id =(SELECT PGGRID_ID FROM TAPGGRID WHERE PAGE_ID = (SELECT PAGE_ID FROM TAPAGE WHERE FILE_NAME = 'workPmiDInsList')) and upper(column_id) = upper('VIEWBY');
update tapggridcol set column_id = 'apprDate' where pggrid_id =(SELECT PGGRID_ID FROM TAPGGRID WHERE PAGE_ID = (SELECT PAGE_ID FROM TAPAGE WHERE FILE_NAME = 'workPmiDInsList')) and upper(column_id) = upper('APPDATE');
update tapggridcol set column_id = 'apprByName' where pggrid_id =(SELECT PGGRID_ID FROM TAPGGRID WHERE PAGE_ID = (SELECT PAGE_ID FROM TAPAGE WHERE FILE_NAME = 'workPmiDInsList')) and upper(column_id) = upper('APPRBY');

update tapggridcol set column_id = 'reviewDate' where pggrid_id =(SELECT PGGRID_ID FROM TAPGGRID WHERE PAGE_ID = (SELECT PAGE_ID FROM TAPAGE WHERE FILE_NAME = 'workPmiRInsList')) and upper(column_id) = upper('VIEWDATE');
update tapggridcol set column_id = 'reviewByName' where pggrid_id =(SELECT PGGRID_ID FROM TAPGGRID WHERE PAGE_ID = (SELECT PAGE_ID FROM TAPAGE WHERE FILE_NAME = 'workPmiRInsList')) and upper(column_id) = upper('VIEWBY');
update tapggridcol set column_id = 'apprDate' where pggrid_id =(SELECT PGGRID_ID FROM TAPGGRID WHERE PAGE_ID = (SELECT PAGE_ID FROM TAPAGE WHERE FILE_NAME = 'workPmiRInsList')) and upper(column_id) = upper('APPDATE');
update tapggridcol set column_id = 'apprByName' where pggrid_id =(SELECT PGGRID_ID FROM TAPGGRID WHERE PAGE_ID = (SELECT PAGE_ID FROM TAPAGE WHERE FILE_NAME = 'workPmiRInsList')) and upper(column_id) = upper('APPRBY');

update tapggridcol set column_id = 'apprDate' where pggrid_id =(SELECT PGGRID_ID FROM TAPGGRID WHERE PAGE_ID = (SELECT PAGE_ID FROM TAPAGE WHERE FILE_NAME = 'workPmiFuncInsList')) and upper(column_id) = upper('APPDATE');
update tapggridcol set column_id = 'apprByName' where pggrid_id =(SELECT PGGRID_ID FROM TAPGGRID WHERE PAGE_ID = (SELECT PAGE_ID FROM TAPAGE WHERE FILE_NAME = 'workPmiFuncInsList')) and upper(column_id) = upper('APPRBY');

CREATE OR REPLACE PROCEDURE UPD_DINS_APPR
(
    v_year IN varchar2 default '2017'
) IS


    CURSOR c_data IS
            select
                x.pminsdlist_id  AS pminsdlist_id
                ,dr.apprby        AS apprby
                ,dr.apprDate     AS apprDate
             FROM TAPMINSDLIST x INNER JOIN TAPMLST y              
                    ON  x.comp_no = y.comp_no                        
                  AND x.pm_id = y.pm_id                     
            AND   x.pmsched_status = 'C'                                                 
            AND   x.comp_no = 100                
            and x.wkor_date like v_year||'%'                     
            LEFT OUTER JOIN                                                                                 
                  (
            SELECT                                                                             
                 b.pm_type                                                                     
                 ,b.pmins_id                                                                   
                 ,b.comp_no                                                                    
                 ,MAX(E.emp_id) KEEP(DENSE_RANK FIRST ORDER BY d.appr_seq DESC) AS apprBy    
                 ,MAX(d.appr_date) KEEP(DENSE_RANK FIRST ORDER BY d.appr_seq DESC)  AS apprDate 
            FROM TAWRKDAYRPT A                                                                          
               INNER JOIN TAWRKDAYRPTPM b ON A.comp_no = b.comp_no AND A.wrkdayrpt_id = B.wrkdayrpt_id  
               INNER JOIN TAAPPRLIST c ON A.comp_no = c.comp_no AND A.wrkdayrpt_id = c.object_id        
               INNER JOIN TAAPPRUSR d ON c.comp_no = d.comp_no  AND c.apprlist_id = d.apprlist_id       
               INNER JOIN TAEMP E ON d.comp_no = E.comp_no AND d.appr_by = E.emp_id                     
            WHERE 1=1           
            AND A.wrkdayrpt_type IN ('DR','STOPEQ')                                                     
            AND c.appr_type IN ('WRKDAYRPT','WRKFDAY','WRKFUNCDAY','WRKRDAY')                           
            GROUP BY b.comp_no, b.pm_type, b.pmins_id           
            ) dr
             ON  dr.pm_type  = y.pm_type         
             AND dr.pmins_id = x.pminsdlist_id
             and dr.comp_no = x.comp_no
            where 1=1
             and dr.apprBy is not null   
             order by dr.apprDate
             ;
             

BEGIN 
    FOR c1 IN c_data LOOP
    
        update tapminsdlist a set 
                      appr_date = c1.apprDate
                     ,appr_by =  c1.apprBy
        where 1=1 
           and a.pminsdlist_id = c1.pminsdlist_id
        ;
        
    END LOOP;
    
END;
/


CREATE OR REPLACE PROCEDURE UPD_RINS_APPR
(
    v_year IN varchar2 default '2017'
) IS


    CURSOR c_data IS
            select
                x.pminslist_id  AS pminslist_id
                ,dr.apprby        AS apprby
                ,dr.apprDate     AS apprDate
             FROM TAPMINSLIST x INNER JOIN TAPMLST y              
                    ON  x.comp_no = y.comp_no                        
                  AND x.pm_id = y.pm_id                     
            AND   x.pmsched_status = 'C'                                                 
            AND   x.comp_no = 100                
            and x.wkor_date like v_year||'%'
            
               LEFT OUTER JOIN                                                                                      
                  (SELECT                                                                                         
                        b.pm_type                                                                                 
                        ,b.pmins_id                                                                                
                        ,b.comp_no                                                                                   
                        ,MAX(E.emp_id) KEEP(DENSE_RANK FIRST ORDER BY d.appr_seq DESC) AS apprBy                 
                        ,MAX(d.appr_date) KEEP(DENSE_RANK FIRST ORDER BY d.appr_seq DESC)  AS apprDate             
                     FROM TAWRKDAYRPT A                                                                           
                        INNER JOIN TAWRKDAYRPTPM b ON A.comp_no = b.comp_no AND A.wrkdayrpt_id = B.wrkdayrpt_id    
                        INNER JOIN TAAPPRLIST c ON A.comp_no = c.comp_no AND A.wrkdayrpt_id = c.object_id         
                        INNER JOIN TAAPPRUSR d ON c.comp_no = d.comp_no  AND c.apprlist_id = d.apprlist_id        
                        INNER JOIN TAEMP E ON d.comp_no = E.comp_no AND d.appr_by = E.emp_id                      
                     WHERE 1=1                                                                                    
                                 AND A.wrkdayrpt_type IN ('DR','STOPEQ')                                                        
                         AND c.appr_type IN ('WRKDAYRPT','WRKFDAY','WRKFUNCDAY','WRKRDAY')                             
                         GROUP BY b.comp_no, b.pm_type, b.pmins_id                                                     
                         ) dr                                                                                         
                      ON  dr.pm_type  = y.pm_type                                                                      
                      AND dr.pmins_id = x.pminslist_id
             and dr.comp_no = x.comp_no
            where 1=1
             and dr.apprBy is not null   
             order by dr.apprDate
             ;
             

BEGIN 
    FOR c1 IN c_data LOOP
    
        update tapminslist a set 
                      appr_date = c1.apprDate
                     ,appr_by =  c1.apprBy
        where 1=1 
           and a.pminslist_id = c1.pminslist_id
        ;
        
    END LOOP;
    
END;
/


CREATE OR REPLACE PROCEDURE UPD_RINS_REVIEW
(
    v_year IN varchar2 default '2017'
) IS


    CURSOR c_data IS
            select
                x.pminslist_id  AS pminslist_id
                ,mr.viewby        AS viewby
                ,mr.viewDate     AS viewDate
             FROM TAPMINSLIST x INNER JOIN TAPMLST y              
                    ON  x.comp_no = y.comp_no                        
                  AND x.pm_id = y.pm_id                     
            AND   x.pmsched_status = 'C'                                                 
            AND   x.comp_no = 100                
            and x.wkor_date like v_year||'%'                     
            LEFT OUTER JOIN                                                                                     
             (SELECT                                                                                         
                 b.pm_type                                                                                 
                 ,b.pmins_id                                                                                 
                 ,b.comp_no                                                                                   
                 ,MAX(E.emp_name) KEEP(DENSE_RANK FIRST ORDER BY d.appr_seq DESC) AS viewBy                 
                 ,MAX(d.appr_date) KEEP(DENSE_RANK FIRST ORDER BY d.appr_seq DESC)  AS viewDate            
              FROM TAWRKDAYRPT A                                                                           
                 INNER JOIN TAWRKDAYRPTPM b ON A.comp_no = b.comp_no AND A.wrkdayrpt_id = B.wrkdayrpt_id   
                 INNER JOIN TAAPPRLIST c ON A.comp_no = c.comp_no AND A.wrkdayrpt_id = c.object_id         
                 INNER JOIN TAAPPRUSR d ON c.comp_no = d.comp_no  AND c.apprlist_id = d.apprlist_id        
                 INNER JOIN TAEMP E ON d.comp_no = E.comp_no AND d.appr_by = E.emp_id                      
              WHERE 1=1                                                                                    
              AND A.wrkdayrpt_type = 'MR'             
               AND c.appr_type IN ('WRKDAYRPT','WRKFDAY','WRKFUNCDAY','WRKRDAY')             
                 GROUP BY b.comp_no, b.pm_type, b.pmins_id                                     
                 ) mr                                                                         
              ON  mr.pm_type   = y.pm_type                                                      
              AND mr.pmins_id  = x.pminslist_id                                                 
             and mr.comp_no = x.comp_no
            where 1=1
             and mr.viewBy is not null   
             order by mr.viewDate
             ;
             
BEGIN 
    FOR c1 IN c_data LOOP
    
        update tapminslist a set 
                      review_date = c1.viewDate
                     ,review_by =  c1.viewBy
        where 1=1 
           and a.pminslist_id = c1.pminslist_id
        ;
        
    END LOOP;
    
END;
/

CREATE OR REPLACE PROCEDURE UPD_WRKDAYRPT_APPR
(
    v_year IN varchar2 default '2017'
) IS

    CURSOR c_data IS
            select
                x.wrkdayrpt_id  AS wrkdayrpt_id
                ,(SELECT MAX(c.emp_id) KEEP(DENSE_RANK FIRST ORDER BY b.appr_seq DESC)                         
                FROM TAAPPRLIST A                                                                          
                    INNER JOIN TAAPPRUSR b                                                                     
                      ON  A.comp_no = b.comp_no                                                             
                      AND A.apprlist_id = b.apprlist_id                                                     
                  INNER JOIN TAEMP c                                                                         
                      ON  b.comp_no = c.comp_no                                                              
                         AND b.appr_by = c.emp_id                                                              
               WHERE 1=1                                                                                   
                 AND A.object_id  = x.wrkdayrpt_id                                                           
                 AND A.appr_type = 'WRKDAYRPT')                                         apprBy             
            ,(SELECT MAX(b.appr_date) KEEP(DENSE_RANK FIRST ORDER BY b.appr_seq DESC)                        
                FROM TAAPPRLIST A                                                                          
                    INNER JOIN TAAPPRUSR b                                                                     
                        ON  a.comp_no = b.comp_no                                                             
                        AND A.apprlist_id = b.apprlist_id                                                   
               WHERE 1=1                                                                                  
                 AND A.appr_status = 'C'                                                                  
                 AND A.appr_type = 'WRKDAYRPT'                                                              
                 AND A.object_id = x.wrkdayrpt_id)                                      apprDate            
      FROM TAWRKDAYRPT x                                                                                  
                LEFT OUTER JOIN TAWRKDAYRPTPM y                                                             
                    ON  x.comp_no = y.comp_no                                                                 
                    AND x.wrkdayrpt_id  = y.wrkdayrpt_id                                                       
              LEFT OUTER JOIN (SELECT comp_no AS compNo                                                     
                                         ,pminslist_id AS pminsId                                                 
                                         ,pm_type AS pmType                                                         
                                         ,pm_id  AS pmId                                                             
                                    FROM TAPMINSLIST                                                                 
                                  UNION ALL                                                                         
                                  SELECT comp_no AS compNo                                                         
                                         ,pminsdlist_id AS pminsId                                                 
                                         ,pm_type AS pmType                                                         
                                         ,pm_id  AS pmId                                                             
                                    FROM TAPMINSDLIST                                                             
                                 ) ins                                                                             
                          ON  y.comp_no = ins.compNo                                                              
                          AND y.pmins_id = ins.pminsId                                                              
                          AND y.pm_type = ins.pmType                                                              
                      LEFT OUTER JOIN TAPMLST mstr                                                                
                          ON  ins.compNo = mstr.comp_no                                                           
                          AND ins.pmId = mstr.pm_id                                                                 
             WHERE 1=1                     
             AND   x.comp_no = 100   
             and x.wrkdayrpt_status = 'C'
             and x.wrk_date like v_year||'%'   
             ;
             

BEGIN 
    FOR c1 IN c_data LOOP
    
        update tawrkdayrpt a set 
                      appr_date = c1.apprDate
                     ,appr_by =  c1.apprBy
        where 1=1 
           and a.wrkdayrpt_id = c1.wrkdayrpt_id
        ;
        
    END LOOP;
    
END;
/


/* 하나씩 실행 */
EXEC UPD_DINS_APPR('2018');
EXEC UPD_DINS_APPR('2019');
EXEC UPD_DINS_APPR('2020');
EXEC UPD_DINS_APPR('2021');
EXEC UPD_DINS_APPR('2022');

EXEC UPD_DINS_REVIEW('2018');
EXEC UPD_DINS_REVIEW('2019');
EXEC UPD_DINS_REVIEW('2020');
EXEC UPD_DINS_REVIEW('2021');
EXEC UPD_DINS_REVIEW('2022');

EXEC UPD_RINS_APPR('2018');
EXEC UPD_RINS_APPR('2019');
EXEC UPD_RINS_APPR('2020');
EXEC UPD_RINS_APPR('2021');
EXEC UPD_RINS_APPR('2022');

EXEC UPD_RINS_REVIEW('2018');
EXEC UPD_RINS_REVIEW('2019');
EXEC UPD_RINS_REVIEW('2020');
EXEC UPD_RINS_REVIEW('2021');
EXEC UPD_RINS_REVIEW('2022');

EXEC UPD_WRKDAYRPT_APPR('2018');
EXEC UPD_WRKDAYRPT_APPR('2019');
EXEC UPD_WRKDAYRPT_APPR('2020');
EXEC UPD_WRKDAYRPT_APPR('2021');
EXEC UPD_WRKDAYRPT_APPR('2022');

/* 20220-11-08 공항공사 반영 kac */


/** 2022-11-07 youngjoo38_3487 김영주 */
ALTER TABLE TAPMINSLIST ADD PM_POINT_RSLT_STATUS varchar2(20) ; 
COMMENT ON COLUMN TAPMINSLIST.PM_POINT_RSLT_STATUS IS '점검결과상태'; 
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAPMINSLIST'),'TAPMINSLIST', 'PM_POINT_RSLT_STATUS','점검결과상태','varchar2','20','39','','','','','','',to_char(sysdate,'yyyymmdd'),'Y'); 

ALTER TABLE TAPMINSDLIST ADD PM_POINT_RSLT_STATUS varchar2(20) ; 
COMMENT ON COLUMN TAPMINSDLIST.PM_POINT_RSLT_STATUS IS '점검결과상태';
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAPMINSDLIST'),'TAPMINSDLIST', 'PM_POINT_RSLT_STATUS','점검결과상태','varchar2','20','38','','','','','','',to_char(sysdate,'yyyymmdd'),'Y'); 


/* 일상점검 점검결과 update */
CREATE OR REPLACE PROCEDURE UPD_DINS_RSLTSTATUS
(
    v_year IN varchar2 default '2017'
    ,v_month IN varchar2 default '01'
) IS
    v_bdcount int(10);
    v_resultStatus varchar2(10);

    CURSOR c_data IS
        select a.*
        from
        (SELECT
            x.pminsdlist_id
        FROM TAPMINSDLIST x
        WHERE 1=1
        AND x.comp_no = 100
        and x.pmsched_status = 'C'
        and x.wkor_date like v_year||v_month||'%'
        and pm_point_rslt_status is null
        ) a
        where rownum<=10
        ;

BEGIN
    FOR c1 IN c_data LOOP

        select count(1) into v_bdcount
        from tapminsdpoint a
        where 1=1
        and a.pminsdlist_id = c1.PMINSDLIST_ID
        and a.comp_no = '100'
        and a.pm_point_rslt_status = 'BD'
        ;

        if(v_bdcount>0) THEN
            SELECT 'BD' INTO v_resultStatus FROM DUAL;
        else
            SELECT 'GD' INTO v_resultStatus FROM DUAL;
        end if
        ;

        update TAPMINSDLIST set
            pm_point_rslt_status = v_resultStatus
        where 1=1
          and comp_no = '100'
          and pminsdlist_id = c1.PMINSDLIST_ID
        ;

        commit;

    END LOOP;

END;
/

/* 
 * 일상점검은 10개씩 처리하도록 프로시저 구성 
 * 1분에 한번씩 프로시저 호출하는 JOB 생성
 */
DECLARE 
  X NUMBER; 
BEGIN 
SYS.DBMS_JOB.SUBMIT ( 
  JOB => X , 
  WHAT => 'UPD_DINS_RSLTSTATUS(''2022'',''12'');' , 
  NEXT_DATE => SYSDATE+1/24/60 , 
  INTERVAL => 'SYSDATE+1/24/60' ,
  NO_PARSE => TRUE 
); 
END;

--등록된 job 조회
--select * from user_jobs;

--등록된 job 삭제(필요한경우사용)
--EXECUTE dbms_job.REMOVE(job번호);


/* 정기점검 점검결과 update */
CREATE OR REPLACE PROCEDURE UPD_RINS_RSLTSTATUS
(
    v_year IN varchar2 default '2017'
    ,v_month IN varchar2
) IS
    v_bdcount int(10);
    v_resultStatus varchar2(10);

    CURSOR c_data IS
        SELECT
            x.pminslist_id
        FROM TAPMINSLIST x
        WHERE 1=1
        AND x.comp_no = 100
        and x.pmsched_status = 'C'
        and x.wkor_date like v_year||v_month||'%'
        and pm_point_rslt_status is null
        ;

BEGIN
    FOR c1 IN c_data LOOP

        select count(1) into v_bdcount
        from tapminspoint a
        where 1=1
        and a.pminslist_id = c1.PMINSLIST_ID
        and a.comp_no = '100'
        and a.pm_point_rslt_status = 'BD'
        ;

        if(v_bdcount>0) THEN
            SELECT 'BD' INTO v_resultStatus FROM DUAL;
        else
            SELECT 'GD' INTO v_resultStatus FROM DUAL;
        end if
        ;

        update TAPMINSLIST set
            pm_point_rslt_status = v_resultStatus
        where 1=1
          and comp_no = '100'
          and pminslist_id = c1.PMINSLIST_ID
        ;

        commit;
        
    END LOOP;

END;
/

/**2023-01-10 반영*/
/* 하나씩 실행 */
begin UPD_RINS_RSLTSTATUS('2022','12'); end;
begin UPD_RINS_RSLTSTATUS('2022','11'); end;
begin UPD_RINS_RSLTSTATUS('2022','10'); end;
begin UPD_RINS_RSLTSTATUS('2022','09'); end;
begin UPD_RINS_RSLTSTATUS('2022','08'); end;
begin UPD_RINS_RSLTSTATUS('2022','07'); end;
begin UPD_RINS_RSLTSTATUS('2022','06'); end;
begin UPD_RINS_RSLTSTATUS('2022','05'); end;
begin UPD_RINS_RSLTSTATUS('2022','04'); end;
begin UPD_RINS_RSLTSTATUS('2022','03'); end;
begin UPD_RINS_RSLTSTATUS('2022','02'); end;
begin UPD_RINS_RSLTSTATUS('2022','01'); end;

begin UPD_RINS_RSLTSTATUS('2021','12'); end;
begin UPD_RINS_RSLTSTATUS('2021','11'); end;
begin UPD_RINS_RSLTSTATUS('2021','10'); end;
begin UPD_RINS_RSLTSTATUS('2021','09'); end;
begin UPD_RINS_RSLTSTATUS('2021','08'); end;
begin UPD_RINS_RSLTSTATUS('2021','07'); end;
begin UPD_RINS_RSLTSTATUS('2021','06'); end;
begin UPD_RINS_RSLTSTATUS('2021','05'); end;
begin UPD_RINS_RSLTSTATUS('2021','04'); end;
begin UPD_RINS_RSLTSTATUS('2021','03'); end;
begin UPD_RINS_RSLTSTATUS('2021','02'); end;
begin UPD_RINS_RSLTSTATUS('2021','01'); end;

begin UPD_RINS_RSLTSTATUS('2020','12'); end;
begin UPD_RINS_RSLTSTATUS('2020','11'); end;
begin UPD_RINS_RSLTSTATUS('2020','10'); end;
begin UPD_RINS_RSLTSTATUS('2020','09'); end;
begin UPD_RINS_RSLTSTATUS('2020','08'); end;
begin UPD_RINS_RSLTSTATUS('2020','07'); end;
begin UPD_RINS_RSLTSTATUS('2020','06'); end;
begin UPD_RINS_RSLTSTATUS('2020','05'); end;
begin UPD_RINS_RSLTSTATUS('2020','04'); end;
begin UPD_RINS_RSLTSTATUS('2020','03'); end;
begin UPD_RINS_RSLTSTATUS('2020','02'); end;
begin UPD_RINS_RSLTSTATUS('2020','01'); end;

begin UPD_RINS_RSLTSTATUS('2019','12'); end;
begin UPD_RINS_RSLTSTATUS('2019','11'); end;
begin UPD_RINS_RSLTSTATUS('2019','10'); end;
begin UPD_RINS_RSLTSTATUS('2019','09'); end;
begin UPD_RINS_RSLTSTATUS('2019','08'); end;
begin UPD_RINS_RSLTSTATUS('2019','07'); end;
begin UPD_RINS_RSLTSTATUS('2019','06'); end;
begin UPD_RINS_RSLTSTATUS('2019','05'); end;
begin UPD_RINS_RSLTSTATUS('2019','04'); end;
begin UPD_RINS_RSLTSTATUS('2019','03'); end;
begin UPD_RINS_RSLTSTATUS('2019','02'); end;
begin UPD_RINS_RSLTSTATUS('2019','01'); end;
begin UPD_RINS_RSLTSTATUS('2020','01'); end;

begin UPD_RINS_RSLTSTATUS('2018','12'); end;
begin UPD_RINS_RSLTSTATUS('2018','11'); end;
begin UPD_RINS_RSLTSTATUS('2018','10'); end;
begin UPD_RINS_RSLTSTATUS('2018','09'); end;
begin UPD_RINS_RSLTSTATUS('2018','08'); end;
begin UPD_RINS_RSLTSTATUS('2018','07'); end;
begin UPD_RINS_RSLTSTATUS('2018','06'); end;
begin UPD_RINS_RSLTSTATUS('2018','05'); end;
begin UPD_RINS_RSLTSTATUS('2018','04'); end;
begin UPD_RINS_RSLTSTATUS('2018','03'); end;
begin UPD_RINS_RSLTSTATUS('2018','02'); end;
begin UPD_RINS_RSLTSTATUS('2018','01'); end;

begin UPD_RINS_RSLTSTATUS('2017','12'); end;
begin UPD_RINS_RSLTSTATUS('2017','11'); end;
begin UPD_RINS_RSLTSTATUS('2017','10'); end;
begin UPD_RINS_RSLTSTATUS('2017','09'); end;
begin UPD_RINS_RSLTSTATUS('2017','08'); end;
begin UPD_RINS_RSLTSTATUS('2017','07'); end;
begin UPD_RINS_RSLTSTATUS('2017','06'); end;
begin UPD_RINS_RSLTSTATUS('2017','05'); end;
begin UPD_RINS_RSLTSTATUS('2017','04'); end;
begin UPD_RINS_RSLTSTATUS('2017','03'); end;
begin UPD_RINS_RSLTSTATUS('2017','02'); end;
begin UPD_RINS_RSLTSTATUS('2017','01'); end;


/** 2023-01-04 youngjoo38_3631 김영주 */
-- 2023 중복발행된 계획서/결과서 삭제
-- 1. 중복 발행 건 중 완료한 작업이 없는 경우 
-- 중복된것 중 하나만 남기고 지우면 됨.

-- 남길 계획서 조회
select a.pm_id, max(a.pminssched_id) pminssched_id, count(1) cnt
from tapminssched a inner join tapmlst b on a.comp_no = b.comp_no and a.pm_id = b.pm_id
and a.plan_init_date like '2023%'
and a.pmsched_status <> 'C'
where 1=1   
group by a.pm_id, a.plan_init_date, b.work_number 
having count(a.pm_id) > b.work_number
;

-- 남길 계획서 리스트 생성 
create table tapminssched_230103 as   
select a.pm_id, max(a.pminssched_id) pminssched_id, count(1) cnt
from tapminssched a inner join tapmlst b on a.comp_no = b.comp_no and a.pm_id = b.pm_id
and a.plan_init_date like '2023%'
and a.pmsched_status <> 'C'
where 1=1   
group by a.pm_id, a.plan_init_date, b.work_number 
having count(a.pm_id) > b.work_number
;

-- 삭제할 리스트 조회 
select a.pminssched_id
from tapminssched a inner join tapmlst  b on a.comp_no = b.comp_no and a.pm_id = b.pm_id
and a.plan_init_date like '2023%'
and a.pmsched_status <> 'C'
where 1=1   
and a.pm_id in (select aa.pm_id from tapminssched_230103 aa)
and a.pminssched_id not in (select aa.pminssched_id from tapminssched_230103 aa )
;

-- 삭제할 리스트 생성
create table sched_dellist_230103 AS
select a.pminssched_id
from tapminssched a inner join tapmlst  b on a.comp_no = b.comp_no and a.pm_id = b.pm_id
and a.plan_init_date like '2023%'
and a.pmsched_status <> 'C'
where 1=1   
and a.pm_id in (select aa.pm_id from tapminssched_230103 aa)
and a.pminssched_id not in (select aa.pminssched_id from tapminssched_230103 aa )
;

-- 삭제리스트 확인
select count(1) from tapminssched where pminssched_id in (Select pminssched_id from sched_dellist_230103);

-- 계획서 삭제
delete from tapminssched where pminssched_id in (Select pminssched_id from sched_dellist_230103);

-- 결과서 삭제
DELETE from tapminslist where pminssched_id in (Select pminssched_id from sched_dellist_230103);

/** 2023-03-22 imjeongjun_3875 임정준 */
-- 성능확인점검결재 결재자 표시
update TAWRKDAYRPT x set appr_date =(select first_Value(c.appr_date) over ( order by appr_seq desc)
                                       from TAAPPRUSR c
                                 inner join taapprlist d
                                         on c.apprlist_id = d.apprlist_id
                                        and d.APPR_TYPE ='WRKFUNCDAY'
                                      where d.object_id = x.wrkdayrpt_id
                                        and rownum = 1)
                         ,appr_by = (select first_Value(c.appr_by) over ( order by appr_seq desc)
                                       from TAAPPRUSR c
                                 inner join taapprlist d 
                                         on c.apprlist_id = d.apprlist_id       
                                        and d.APPR_TYPE ='WRKFUNCDAY' 
                                      where d.object_id= x.wrkdayrpt_id          
                                        and rownum = 1)
                   where WRKDAYRPT_STATUS ='C'and appr_by is null;

/**2023-03-20 반영*/

/* 2023-04-20 youngjoo38_4040 */
ALTER TABLE TAPMPOINT ADD LAST_RESULT_VALUE   NUMBER;
create index idx_TADATACHANGELOG_01 on TADATACHANGELOG (comp_no, object_id);
create index idx_TADATACHANGELOGDTL_01 on TADATACHANGELOGDTL (datachangelog_id);
create index idx_TAPMINSDPOINT_01 on TAPMINSDPOINT (comp_no, pminsdlist_id);

/** 2023-05-02 mihee_4059 김미희 */
--라벨
INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','LABEL','Z180.1003','자격취득시 직급',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','자격취득시 직급'); 
INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','LABEL','Z180.1004','UPS포함',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','UPS포함'); 
INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','LABEL','Z180.1005','적용고시',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','적용고시'); 
INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','LABEL','Z180.1003','',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','',''); 
INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','LABEL','Z180.1004','',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','',''); 
INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','LABEL','Z180.1005','',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','',''); 
--메세지
INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','MESSAGE','MSG222','선택한 데이터를 삭제하시겠습니까? 복구할 수 없습니다.',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','선택한 데이터를 삭제하시겠습니까? 복구할 수 없습니다.'); 
--필드
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.NEXTVAL,  (SELECT page_id FROM tapage WHERE file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.rankDesc', '자격취득시 직급', 'N', '140', 'Y', 'LABEL', 'Z180.1003', 'N',   'N',  'eduMngCertDetail',  'N',  '',  '',  'LABEL',  'Z180.1003', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.NEXTVAL,  (SELECT page_id FROM tapage WHERE file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.upsDesc', 'UPS포함', 'N', '150', 'Y', 'LABEL', 'Z180.1004', 'N',   'N',  'eduMngCertDetail',  'N',  '',  '',  'LABEL',  'Z180.1004', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.NEXTVAL,  (SELECT page_id FROM tapage WHERE file_name='eduMngCertDetail') , 'eduMngCertDetailDTO.notiLaw', '적용고시', 'N', '160', 'Y', 'LABEL', 'Z180.1005', 'N',   'N',  'eduMngCertDetail',  'N',  '',  '',  'LABEL',  'Z180.1005', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
--버튼
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM tapage WHERE file_name = 'eduMngCertList') ,   (SELECT button_id FROM tabutton WHERE button_no = 'DELETE') , 'LIST', '935', '', 'Y', 'Y', 'DELETE', 'BUTTON', 'eduMngCertList', 'DELETE', '', '', 'BUTTON', 'DELETE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
--테이블
ALTER TABLE TAEDUUSRCERT ADD RANK_DESC VARCHAR2(64) ; 
ALTER TABLE TAEDUUSRCERT ADD UPS_DESC VARCHAR2(64) ; 
ALTER TABLE TAEDUUSRCERT ADD NOTI_LAW VARCHAR2(126) ; 
COMMENT ON COLUMN TAEDUUSRCERT.RANK_DESC IS '자격취득시 직급';
COMMENT ON COLUMN TAEDUUSRCERT.UPS_DESC IS 'UPS포함';
COMMENT ON COLUMN TAEDUUSRCERT.NOTI_LAW IS '적용고시';
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,CREDATE,ISUSE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAEDUUSRCERT'),'TAEDUUSRCERT', 'RANK_DESC','자격취득시 직급','VARCHAR2','64','12','','','','',to_char(sysdate,'yyyymmdd'),''); 
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,CREDATE,ISUSE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAEDUUSRCERT'),'TAEDUUSRCERT', 'UPS_DESC','UPS포함','VARCHAR2','64','12','','','','',to_char(sysdate,'yyyymmdd'),''); 
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,CREDATE,ISUSE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAEDUUSRCERT'),'TAEDUUSRCERT', 'NOTI_LAW','적용고시','VARCHAR2','126','12','','','','',to_char(sysdate,'yyyymmdd'),''); 
    
/**2023-05-23 반영*/

/** 2023-08-28 youngjoo38_4517 */
update tacdsysd set param3 = 'PMI' WHERE LIST_TYPE = 'PMI_TYPE' AND CDSYSD_NO IN ('EINS','RINS');

/**2023-09-12 반영*/

/** 2023-11-17 jwchoi_4914 최지원 */

--만료일자 백업
--TABLE
ALTER TABLE TAEDUUSRCERT ADD EXP_DATE_BACKUP varchar2(8) ; 
COMMENT ON COLUMN TAEDUUSRCERT.EXP_DATE_BACKUP IS '만료일자백업';
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAEDUUSRCERT'),'TAEDUUSRCERT', 'EXP_DATE_BACKUP','만료일자백업','varchar2','20','9','','','','','','',TO_CHAR(SYSDATE,'yyyymmdd'),'Y'); 

--TABUTTON 해제버튼
INSERT INTO TABUTTON(button_id, button_no, description, is_use, ord_no,service_type, site_type, version_info, cre_date, upd_date) VALUES(sqabutton_id.NEXTVAL,'REVERT','해제','Y','690','WEB','DREAM','2.00',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),TO_CHAR(SYSDATE,'yyyymmddhh24miss')); 

--TAPGBTN 해제버튼
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM TAPAGE WHERE file_name = 'eduMngCertDetail') ,   (SELECT button_id FROM TABUTTON WHERE button_no = 'REVERT') , 'DETAIL', '690', 'Y', 'Y', 'Y', 'N', 'REVERT', 'BUTTON', 'eduMngCertDetail', 'REVERT', 'DREAM', '2.00', 'BUTTON', 'REVERT',  TO_CHAR(SYSDATE,'yyyymmddhh24miss'),  TO_CHAR(SYSDATE,'yyyymmddhh24miss'));

--TALANG 해제 버튼
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','BUTTON','REVERT','해제',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'N','Y','N',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'DREAM','2.00','해제'); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','BUTTON','REVERT','revert status',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','revert status'); 

--TAPGGRIDCOL 만료일자 백업
INSERT INTO TAPGGRIDCOL(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM TAPGGRID WHERE page_id =  (SELECT page_id FROM TAPAGE WHERE file_name='eduMngCertList')   AND grid_obj_id = 'gridbox' ),'invtlistId','0160','','1','ro','left','str','true','','N','','eduMngCertList','gridbox','TAEDUUSRCERT','EXP_DATE_BACKUP','DREAM','2.00','','',TO_CHAR(SYSDATE,'yyyymmddhh24miss'),TO_CHAR(SYSDATE,'yyyymmddhh24miss'),'N' ); 

/** 2023-12-12 반영 */

/** 2024-02-26 jwchoi_5319 최지원 */
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date,IS_SHOW) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'eduMngCertHistList') ,   (select button_id from tabutton where button_no = 'DELETE') , 'LIST', '110', 'Y', 'Y', 'Y', 'N', 'DELETE', 'BUTTON', 'eduMngCertHistList', 'DELETE', 'DREAM', '2.00', 'BUTTON', 'DELETE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'),'');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date,IS_SHOW) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'eduMngCertHistDetail') ,   (select button_id from tabutton where button_no = 'SAVE') , 'DETAIL', '110', 'Y', 'Y', 'Y', 'N', 'SAVE', 'BUTTON', 'eduMngCertHistDetail', 'SAVE', 'DREAM', '2.00', 'BUTTON', 'SAVE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'),'');

update tapgfield set version_info='2.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='Y',ord_no='100',key_type='LABEL',key_no='certifiDesc',site_type='DREAM',basic_key_type='LABEL',basic_key_no='certifiDesc' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='eduMngCertHistDetail')  and field_id = 'eduMngCertHistDetailDTO.eduCertDesc';
update tapgfield set version_info='2.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='105',key_type='LABEL',key_no='certType',site_type='DREAM',basic_key_type='LABEL',basic_key_no='certType' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='eduMngCertHistDetail')  and field_id = 'eduMngCertHistDetailDTO.eduUsrCertTypeDesc';
update tapgfield set version_info='2.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='110',key_type='LABEL',key_no='empCertStatus',site_type='DREAM',basic_key_type='LABEL',basic_key_no='empCertStatus' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='eduMngCertHistDetail')  and field_id = 'eduMngCertHistDetailDTO.eduUsrCertStatusDesc';
update tapgfield set version_info='2.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='115',key_type='LABEL',key_no='acqDate',site_type='DREAM',basic_key_type='LABEL',basic_key_no='acqDate' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='eduMngCertHistDetail')  and field_id = 'eduMngCertHistDetailDTO.issueDate';
update tapgfield set version_info='2.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='120',key_type='LABEL',key_no='validDate',site_type='DREAM',basic_key_type='LABEL',basic_key_no='validDate' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='eduMngCertHistDetail')  and field_id = 'eduMngCertHistDetailDTO.expDate';
update tapgfield set version_info='2.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='125',key_type='LABEL',key_no='remark',site_type='DREAM',basic_key_type='LABEL',basic_key_no='remark' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='eduMngCertHistDetail')  and field_id = 'eduMngCertHistDetailDTO.remark';
/** 2024-07-16 반영 */
/** 2024-09-10 반영 */
/** 2024-11-27 반영 */

/** 2024-10-29 hjkim_6845 일상점검주기 점검 탭  순서변경 , 김훈진 시작*/
--순서변경 버튼 추가
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1006','순서변경',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','순서변경'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1006','change the order',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','change the order'); 

--작업회차 LABEL 추가
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1007','작업회차',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','작업회차'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1007','work cycle',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','work cycle'); 

--workPmListDInsPointList에 작업회차 그리드 열 삽입
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListDInsPointList')   and grid_obj_id = 'gridbox' ),'zworkNumber','45','Z180.1007','100','ro','center','str','false','LABEL','N','작업회차','workPmListDInsPointList','gridbox','TAPMPOINT','ZWORK_NUMBER','','','LABEL','Z180.1007',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 

--workPmListDInsPointDetail에 작업회차 필드 삽입
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='workPmListDInsPointDetail') , 'workPmListDInsPointDetailDTO.zworkNumber', '작업회차', 'N', '165', 'Y', 'LABEL', 'Z180.1007', 'Y',   'N',  'workPmListDInsPointDetail',  'N',  '',  '',  'LABEL',  'Z180.1007', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

--순서변경버튼 삽입
insert into tabutton(button_id, button_no, description, is_use, ord_no,service_type, site_type, version_info, cre_date, upd_date) values(sqabutton_id.nextval,'CHANGEORDER','순서변경','Y','930','WEB','','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'workPmListDInsPointList') ,   (select button_id from tabutton where button_no = 'CHANGEORDER') , 'LIST', '930', 'Y', 'N', 'Y', 'N', 'Z180.1006', 'BUTTON', 'workPmListDInsPointList', 'CHANGEORDER', '', '', 'BUTTON', 'Z180.1006',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','BUTTON','Z180.1006','순서변경',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'','','순서변경'); 

--저장버튼 페이지에 추가
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'workPmListDInsPointList') ,   (select button_id from tabutton where button_no = 'SAVE') , 'LIST', '940', 'Y', 'N', 'Y', 'N', 'SAVE', 'BUTTON', 'workPmListDInsPointList', 'SAVE', '', '', 'BUTTON', 'SAVE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

--TAPMPOINT테이블에 작업회차 컬럼 추가하기 및 기본값 0으로 설정
ALTER TABLE TAPMPOINT
ADD ZWORK_NUMBER NUMBER(18,0) DEFAULT 0 NOT NULL;
-- comment 추가
COMMENT ON COLUMN TAPMPOINT.ZWORK_NUMBER IS '작업회차';

--작업회차 초과 메세지 추가
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MESSAGE','MSG223','입력하신 작업회차가 1일 작업횟수를 초과하였습니다. ',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','입력하신 작업회차가 1일 작업횟수를 초과하였습니다. '); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','MESSAGE','MSG223','The entered work cycle exceeds the number of work cycles per day',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','The entered work cycle exceeds the number of work cycles per day'); 

--취소버튼 추가
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1008','취소',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','취소'); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1008','Edit Cancel',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Edit Cancel'); 
insert into tabutton(button_id, button_no, description, is_use, ord_no,service_type, site_type, version_info, cre_date, upd_date) values(sqabutton_id.nextval,'EDITCNCL','취소','Y','960','WEB','','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'workPmListDInsPointList') ,   (select button_id from tabutton where button_no = 'EDITCNCL') , 'LIST', '960', 'Y', 'Y', 'Y', 'N', 'Z180.1008', 'BUTTON', 'workPmListDInsPointList', 'EDITCNCL', '', '', 'BUTTON', 'Z180.1008',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','BUTTON','Z180.1008','취소',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'','','취소'); 


/** 2024-10-29 hjkim_6845 일상점검 주기 점검 탭  순서변경 , 김훈진 끝*/

/** 2024-11-05 hjkim_6847 성능점검항목별관리, 성능확인점검항목관리 점검 탭  순서변경 , 김훈진 시작*/
--순서변경, 저장, 취소 버튼 페이지에 삽입하기
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'maPmMstrPointList') ,   (select button_id from tabutton where button_no = 'CHANGEORDER') , 'LIST', '970', 'Y', 'Y', 'Y', 'N', 'Z180.1006', 'BUTTON', 'maPmMstrPointList', 'CHANGEORDER', '', '', 'BUTTON', 'Z180.1006',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'maPmMstrPointList') ,   (select button_id from tabutton where button_no = 'SAVE') , 'LIST', '980', 'Y', 'Y', 'Y', 'N', 'SAVE', 'BUTTON', 'maPmMstrPointList', 'SAVE', '', '', 'BUTTON', 'SAVE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'maPmMstrPointList') ,   (select button_id from tabutton where button_no = 'EDITCNCL') , 'LIST', '990', 'Y', 'Y', 'Y', 'N', 'Z180.1008', 'BUTTON', 'maPmMstrPointList', 'EDITCNCL', '', '', 'BUTTON', 'Z180.1008',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

--버튼 orderNo 변경
UPDATE TAPGBTN SET REMARK = 'Setting', ORD_NO = '990', IS_USE = 'Y', IS_CHKAUTH = 'Y', KEY_TYPE = 'BUTTON', KEY_NO = 'SETTING', FILE_NAME = 'maPmMstrPointList', BUTTON_NO = 'SETTING', VERSION_INFO = NULL, BASIC_KEY_TYPE = NULL, BASIC_KEY_NO = NULL, UPD_DATE = TO_CHAR(SYSDATE, 'YYYYMMDDHH24MISS'), SITE_TYPE = NULL WHERE PAGE_ID = (select page_id from tapage where file_name = 'maPmMstrPointList') AND BUTTON_ID = (select button_id from tabutton where button_no = 'SETTING') AND BUTTON_LOC = 'LIST';
UPDATE TAPGBTN SET REMARK = 'EXCEL', ORD_NO = '980', IS_USE = 'Y', IS_CHKAUTH = 'Y', KEY_TYPE = 'BUTTON', KEY_NO = 'EXCEL', FILE_NAME = 'maPmMstrPointList', BUTTON_NO = 'EXCEL', VERSION_INFO = NULL, BASIC_KEY_TYPE = NULL, BASIC_KEY_NO = NULL, UPD_DATE = TO_CHAR(SYSDATE, 'YYYYMMDDHH24MISS'), SITE_TYPE = NULL WHERE PAGE_ID = (select page_id from tapage where file_name = 'maPmMstrPointList') AND BUTTON_ID = (select button_id from tabutton where button_no = 'EXCEL') AND BUTTON_LOC = 'LIST';
update TAPGBTN set remark = '순서변경', ord_no = '950' ,is_use = 'Y' ,is_chkauth = 'Y' ,key_type = 'BUTTON',key_no = 'Z180.1006', file_name = 'maPmMstrPointList', button_no = 'CHANGEORDER'  ,version_info = '',basic_key_type = 'BUTTON', basic_key_no = 'Z180.1006', upd_date= to_char(sysdate,'yyyymmddhh24miss') , SITE_TYPE='' where page_id =   (select page_id from tapage where file_name = 'maPmMstrPointList')   and button_id =   (select button_id from tabutton where button_no = 'CHANGEORDER')      and button_loc = 'LIST' ; 
update TAPGBTN set remark = '저장', ord_no = '960' ,is_use = 'Y' ,is_chkauth = 'Y' ,key_type = 'BUTTON',key_no = 'SAVE', file_name = 'maPmMstrPointList', button_no = 'SAVE'  ,version_info = '',basic_key_type = 'BUTTON', basic_key_no = 'SAVE', upd_date= to_char(sysdate,'yyyymmddhh24miss') , SITE_TYPE='' where page_id =   (select page_id from tapage where file_name = 'maPmMstrPointList')   and button_id =   (select button_id from tabutton where button_no = 'SAVE')      and button_loc = 'LIST' ; 
update TAPGBTN set remark = '취소', ord_no = '970' ,is_use = 'Y' ,is_chkauth = 'Y' ,key_type = 'BUTTON',key_no = 'Z180.1008', file_name = 'maPmMstrPointList', button_no = 'EDITCNCL'  ,version_info = '',basic_key_type = 'BUTTON', basic_key_no = 'Z180.1008', upd_date= to_char(sysdate,'yyyymmddhh24miss') , SITE_TYPE='' where page_id =   (select page_id from tapage where file_name = 'maPmMstrPointList')   and button_id =   (select button_id from tabutton where button_no = 'EDITCNCL')      and button_loc = 'LIST' ; 

--버튼 권한 필요없게
 update TAPGBTN set remark = '순서변경', ord_no = '930' ,is_use = 'Y' ,is_chkauth = 'N' ,key_type = 'BUTTON',key_no = 'Z180.1006', file_name = 'workPmListDInsPointList', button_no = 'CHANGEORDER'  ,version_info = '',basic_key_type = 'BUTTON', basic_key_no = 'Z180.1006', upd_date= to_char(sysdate,'yyyymmddhh24miss') , SITE_TYPE='' where page_id =   (select page_id from tapage where file_name = 'workPmListDInsPointList')   and button_id =   (select button_id from tabutton where button_no = 'CHANGEORDER')      and button_loc = 'LIST' ; 
 update TAPGBTN set remark = '저장', ord_no = '940' ,is_use = 'Y' ,is_chkauth = 'N' ,key_type = 'BUTTON',key_no = 'SAVE', file_name = 'workPmListDInsPointList', button_no = 'SAVE'  ,version_info = '',basic_key_type = 'BUTTON', basic_key_no = 'SAVE', upd_date= to_char(sysdate,'yyyymmddhh24miss') , SITE_TYPE='' where page_id =   (select page_id from tapage where file_name = 'workPmListDInsPointList')   and button_id =   (select button_id from tabutton where button_no = 'SAVE')      and button_loc = 'LIST' ; 
 update TAPGBTN set remark = '취소', ord_no = '960' ,is_use = 'Y' ,is_chkauth = 'N' ,key_type = 'BUTTON',key_no = 'Z180.1008', file_name = 'workPmListDInsPointList', button_no = 'EDITCNCL'  ,version_info = '',basic_key_type = 'BUTTON', basic_key_no = 'Z180.1008', upd_date= to_char(sysdate,'yyyymmddhh24miss') , SITE_TYPE='' where page_id =   (select page_id from tapage where file_name = 'workPmListDInsPointList')   and button_id =   (select button_id from tabutton where button_no = 'EDITCNCL')      and button_loc = 'LIST' ; 

UPDATE TAPGBTN SET REMARK = 'Setting', ORD_NO = '990', IS_USE = 'Y', IS_CHKAUTH = 'N', KEY_TYPE = 'BUTTON', KEY_NO = 'SETTING', FILE_NAME = 'maPmMstrPointList', BUTTON_NO = 'SETTING', VERSION_INFO = NULL, BASIC_KEY_TYPE = NULL, BASIC_KEY_NO = NULL, UPD_DATE = TO_CHAR(SYSDATE, 'YYYYMMDDHH24MISS'), SITE_TYPE = NULL WHERE PAGE_ID = (select page_id from tapage where file_name = 'maPmMstrPointList') AND BUTTON_ID = (select button_id from tabutton where button_no = 'SETTING') AND BUTTON_LOC = 'LIST';
UPDATE TAPGBTN SET REMARK = 'EXCEL', ORD_NO = '980', IS_USE = 'Y', IS_CHKAUTH = 'N', KEY_TYPE = 'BUTTON', KEY_NO = 'EXCEL', FILE_NAME = 'maPmMstrPointList', BUTTON_NO = 'EXCEL', VERSION_INFO = NULL, BASIC_KEY_TYPE = NULL, BASIC_KEY_NO = NULL, UPD_DATE = TO_CHAR(SYSDATE, 'YYYYMMDDHH24MISS'), SITE_TYPE = NULL WHERE PAGE_ID = (select page_id from tapage where file_name = 'maPmMstrPointList') AND BUTTON_ID = (select button_id from tabutton where button_no = 'EXCEL') AND BUTTON_LOC = 'LIST';
update TAPGBTN set remark = '순서변경', ord_no = '950' ,is_use = 'Y' ,is_chkauth = 'N' ,key_type = 'BUTTON',key_no = 'Z180.1006', file_name = 'maPmMstrPointList', button_no = 'CHANGEORDER'  ,version_info = '',basic_key_type = 'BUTTON', basic_key_no = 'Z180.1006', upd_date= to_char(sysdate,'yyyymmddhh24miss') , SITE_TYPE='' where page_id =   (select page_id from tapage where file_name = 'maPmMstrPointList')   and button_id =   (select button_id from tabutton where button_no = 'CHANGEORDER')      and button_loc = 'LIST' ; 
update TAPGBTN set remark = '저장', ord_no = '960' ,is_use = 'Y' ,is_chkauth = 'N' ,key_type = 'BUTTON',key_no = 'SAVE', file_name = 'maPmMstrPointList', button_no = 'SAVE'  ,version_info = '',basic_key_type = 'BUTTON', basic_key_no = 'SAVE', upd_date= to_char(sysdate,'yyyymmddhh24miss') , SITE_TYPE='' where page_id =   (select page_id from tapage where file_name = 'maPmMstrPointList')   and button_id =   (select button_id from tabutton where button_no = 'SAVE')      and button_loc = 'LIST' ; 
update TAPGBTN set remark = '취소', ord_no = '970' ,is_use = 'Y' ,is_chkauth = 'N' ,key_type = 'BUTTON',key_no = 'Z180.1008', file_name = 'maPmMstrPointList', button_no = 'EDITCNCL'  ,version_info = '',basic_key_type = 'BUTTON', basic_key_no = 'Z180.1008', upd_date= to_char(sysdate,'yyyymmddhh24miss') , SITE_TYPE='' where page_id =   (select page_id from tapage where file_name = 'maPmMstrPointList')   and button_id =   (select button_id from tabutton where button_no = 'EDITCNCL')      and button_loc = 'LIST' ; 

/** 2024-11-05 hjkim_6847 성능점검항목별관리, 성능확인점검항목관리 점검 탭  순서변경 , 김훈진 끝*/

/* 2024-10-31 / #6789 / 정유정 스크립트 시작 */

insert into tabutton(button_id, button_no, description, is_use, ord_no,service_type, site_type, version_info, cre_date, upd_date) values(sqabutton_id.nextval,'PMCKLISTEXCEL','점검목록다운로드','Y','100','WEB','SITE','1.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'));
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','BUTTON','PMCKLISTEXCEL','점검목록다운로드',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','점검목록다운로드');

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'workPmiRInsList') ,   (select button_id from tabutton where button_no = 'PMCKLISTEXCEL') , 'LIST', '100', 'Y', 'N', 'Y', 'N', 'PMCKLISTEXCEL', 'BUTTON', 'workPmiRInsList', 'PMCKLISTEXCEL', 'SITE', '1.00', 'BUTTON', 'PMCKLISTEXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
update tapggridcol set ord_no ='105' , key_type = 'LABEL', key_no ='pmschedStatus' , site_type ='DREAM', version_info ='2.00' , basic_key_type ='LABEL' , basic_key_no ='pmschedStatus', width='100' ,type='ro' ,align='center' ,sort='na' ,hidden='true' ,system_col='N' ,display_yn='Y' ,description='' ,file_name='workPmiRInsList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmiRInsList')   and grid_obj_id = 'gridbox' ) and column_id = 'PMSCHEDSTATUS' ; 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmiRInsList')   and grid_obj_id = 'gridbox' ),'PMSCHEDSTATUSDESC','110','pmschedStatus','100','ro','center','na','false','LABEL','N','','workPmiRInsList','gridbox','','','DREAM','2.00','LABEL','pmschedStatus',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'workPmiFuncInsList') ,   (select button_id from tabutton where button_no = 'PMCKLISTEXCEL') , 'LIST', '100', 'Y', 'N', 'Y', 'N', 'PMCKLISTEXCEL', 'BUTTON', 'workPmiFuncInsList', 'PMCKLISTEXCEL', 'SITE', '1.00', 'BUTTON', 'PMCKLISTEXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
update tapggridcol set ord_no ='105' , key_type = 'LABEL', key_no ='pmschedStatus' , site_type ='DREAM', version_info ='2.00' , basic_key_type ='LABEL' , basic_key_no ='pmschedStatus', width='100' ,type='ro' ,align='center' ,sort='na' ,hidden='true' ,system_col='N' ,display_yn='Y' ,description='' ,file_name='workPmiFuncInsList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmiFuncInsList')   and grid_obj_id = 'gridbox' ) and column_id = 'PMSCHEDSTATUS' ; 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmiFuncInsList')   and grid_obj_id = 'gridbox' ),'PMSCHEDSTATUSDESC','110','pmschedStatus','100','ro','center','na','false','LABEL','N','','workPmiFuncInsList','gridbox','','','DREAM','2.00','LABEL','pmschedStatus',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss') ,'Y'  ); 

insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MESSAGE','Z180.311','계획확정 상태인 건만 다운로드가능합니다.',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','계획확정 상태인 건만 다운로드 가능합니다.'); 


/* 2024-10-31 / #6789 / 정유정 스크립트 끝 */

/* 2024-11-14 / #6940 / 정유정 스크립트 시작 */
-- 점검결과 엑셀업로드
 insert into TAEXCELTAB(exceltab_id, exceltab_no, description, table_name, upload_pgm_name, excellist_status,is_use,remark) values(sqaexceltab_id.nextval,'ZPMINSRESULT','성능점검(성능확인점검)결과일괄등록','TYPMINSRESULT','SP_MUP_PMINSRESULT','C','Y','성능점검(성능확인점검)결과일괄등록') ;  
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'12000','시설명','EQUIPDESC','시설명','STRING','256','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'11000','작업결과번호','PMINSLIST_ID','작업결과번호','STRING','30','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'13000','점검명','PMDESC','점검명','STRING','256','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'14000','점검시작일자(*)','START_DATE','점검시작일자(*)','STRING','10','입력필수','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'15000','점검시작시간','START_TIME','점검시작시간','STRING','10','숫자 4자리로 입력','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'16000','점검종료일자(*)','END_DATE','점검종료일자(*)','STRING','10','입력필수','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'17000','점검종료시간','END_TIME','점검종료시간','STRING','10','숫자 4자리로 입력','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'18000','작업시간','WORK_TIME','작업시간','STRING','10','입력x, 자동계산','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'19000','담당자(*)','EMP_NO','담당자(*)','STRING','18','사원번호 입력','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'20000','점검항목번호','PMINSPOINT_ID','점검항목번호','STRING','20','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'21000','점검항목','PMPOINTDESC','점검항목','STRING','256','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'21500','수치/판정','CHECK_TYPE','수치/판정','STRING','20','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'22000','점검결과(*)','PM_POINT_RSLT_STATUS','점검결과(*)','STRING','20','점검결과는 코드로 입력(GD, BD)','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'23000','점검값(*)','RESULT_VALUE','점검값(*)','STRING','20','수치판정 구분이 수치입력일 경우 필수','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'24000','하한치','CHECK_MIN','하한치','STRING','20','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'25000','표준치','CHECK_BASIC_VAL','표준치','STRING','20','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'26000','상한치','CHECK_MAX','상한치','STRING','20','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
 INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT'),'27000','단위','UOM','단위','STRING','20','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
 
CREATE TABLE TYPMINSRESULT (      
       PMINSLIST_ID varchar2(30) 
       , EQUIPDESC varchar2(256) 
       , PMDESC varchar2(256) 
       , START_DATE varchar2(10) 
       , START_TIME varchar2(10) 
       , END_DATE varchar2(10) 
       , END_TIME varchar2(10) 
       , WORK_TIME varchar2(10) 
       , EMP_NO varchar2(18) 
       , PMINSPOINT_ID varchar2(20) 
       , PMPOINTDESC varchar2(256) 
       , CHECK_TYPE varchar2(20) 
       , PM_POINT_RSLT_STATUS varchar2(20) 
       , RESULT_VALUE varchar2(20) 
       , CHECK_MIN varchar2(20) 
       , CHECK_BASIC_VAL varchar2(20) 
       , CHECK_MAX varchar2(20) 
       , UOM varchar2(20) 
       , COMP_NO varchar2(6) NOT NULL 
       , SKEY_ID number(18) NOT NULL 
       , USER_NO varchar2(30) NOT NULL 
       , IS_SUCCESS varchar2(20) 
       , MESSAGE varchar2(1024)      
 , CONSTRAINT PK_TYPMINSRESULT PRIMARY KEY(   COMP_NO, SKEY_ID, USER_NO  ) 
 );
 
-- IS_DATE 함수 이관
CREATE OR REPLACE FUNCTION IS_DATE (p_string IN VARCHAR2)
   RETURN INT
IS
   v_new_date date;
BEGIN
   v_new_date := to_date(p_string,'yyyymmdd');
   RETURN 1;
EXCEPTION
WHEN others THEN
   RETURN 0;
END is_date;

/* 2024-11-14 / #6940 / 정유정 스크립트 끝 */


/* 2024-11-15 / #6886 / 김영석 스크립트 시작 */

UPDATE TACONFIG SET VALUE$ = '2.022' WHERE name = 'ANDROID_VERSION_CODE';

-- 1. 화면

 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'MromanListFragment','유지보수교범','유지보수교범 조회','Y','Y','ML','Dreamo','PAGE','MromanListFragment','Z180CB113','','','PAGE','MromanListFragment',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'MromanListFilterFragment','유지보수교범','유지보수교범 필터링','Y','Y','ML','Dreamo','PAGE','MromanListFilterFragment','Z180CB113','','','PAGE','MromanListFilterFragment',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'MromanDetailFragment','유지보수교범','유지보수교범 상세 조회','Y','Y','MD','Dreamo','PAGE','MromanDetailFragment','Z180CB113','','','PAGE','MromanDetailFragment',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','MromanListFragment','유지보수교범',to_char(sysdate,'yyyymmdd'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'','','유지보수교범'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','MromanListFilterFragment','유지보수교범',to_char(sysdate,'yyyymmdd'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'','','유지보수교범'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','MromanDetailFragment','유지보수교범',to_char(sysdate,'yyyymmdd'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'','','유지보수교범'); 

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','MromanListFragment','Mroman',to_char(sysdate,'yyyymmdd'),'N','Y','Y',to_char(sysdate,'yyymmddhh24miss'),'','','Mroman'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','MromanListFilterFragment','Mroman',to_char(sysdate,'yyyymmdd'),'N','Y','Y',to_char(sysdate,'yyymmddhh24miss'),'','','Mroman'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','MromanDetailFragment','Mroman',to_char(sysdate,'yyyymmdd'),'N','Y','Y',to_char(sysdate,'yyymmddhh24miss'),'','','Mroman'); 

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'cn','PAGE','MromanListFragment','',to_char(sysdate,'yyyymmdd'),'N','Y','Y',to_char(sysdate,'yyymmddhh24miss'),'','',''); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'cn','PAGE','MromanListFilterFragment','',to_char(sysdate,'yyyymmdd'),'N','Y','Y',to_char(sysdate,'yyymmddhh24miss'),'','',''); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'cn','PAGE','MromanDetailFragment','',to_char(sysdate,'yyyymmdd'),'N','Y','Y',to_char(sysdate,'yyymmddhh24miss'),'','',''); 


-- 유지보수교범 메뉴 추가
insert into tamenu(menu_id, menu_no, description, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark, p_menu_id)  
values(sqamenu_id.nextval, 'MROMAN','유지보수교범','ASSETMNG',nvl((select page_id from tapage where file_name='MromanListFragment'),0),'MromanListFragment','130','','N','MENU','MROMAN','MENU','MROMAN','Y','ANDROID','','','',nvl((select MENU_ID from tamenu where KEY_NO ='ASSETMNG'),0)); 



 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','regiDateFrom','등록일자(From)',to_char(sysdate,'yyyymmdd'),'N','N','Y',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.01','등록일자(From)'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','regiDateTo','등록일자(To)',to_char(sysdate,'yyyymmdd'),'N','N','Y',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.01','등록일자(To)'); 

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','regiDateFrom','regi Date From',to_char(sysdate,'yyyymmdd'),'N','N','Y',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.01','regi Date From'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','regiDateTo','regi Date To',to_char(sysdate,'yyyymmdd'),'N','N','Y',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.01','regi Date To'); 

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'cn','LABEL','regiDateFrom','',to_char(sysdate,'yyyymmdd'),'N','N','Y',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.01',''); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'cn','LABEL','regiDateTo','',to_char(sysdate,'yyyymmdd'),'N','N','Y',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.01',''); 

--기타

UPDATE TALANG SET USE_ANDROID ='Y' WHERE KEY_NAME LIKE '%등록번호%'
UPDATE TALANG SET USE_ANDROID ='Y' WHERE KEY_NAME = '유지보수교범' AND KEY_TYPE = 'MENU'



/* 2024-11-15 / #6886 / 김영석 스크립트 끝 */

/* 2024-11-04 / #6830 / 임정준 스크립트 시작 */
UPDATE tapgbtn set is_use = 'Y'  WHERE page_id =(SELECT page_id FROM tapage WHERE file_name ='workPmListFuncInsList') and key_no ='COPYCREATE'
/* 2024-11-04 / #6830 / 임정준 스크립트 끝 */

/** 2024-11-08 imjeongjun 점검결과수정LOV 시작 */
 --tapage
 INSERT INTO tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES(sqapage_id.NEXTVAL, 'lovKacRptRinsEditList','점검결과수정LOV','점검결과수정LOV','Y','N','LOV','WEB','PAGE','lovKacRptRinsEditList','Z630A103','DREAM','2.00','PAGE','lovKacRptRinsEditList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','PAGE','lovKacRptRinsEditList','점검결과수정LOV',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','점검결과수정LOV'); 
 INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','PAGE','lovKacRptRinsEditList','Work Result Edit',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','Work Result Edit'); 
--tapgbtn
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM tapage WHERE file_name = 'lovKacRptRinsEditList') ,   (SELECT button_id FROM tabutton WHERE button_no = 'SEARCH') , 'FILTER', '110', 'Y', 'N', 'Y', 'N', 'SEARCH', 'BUTTON', 'lovKacRptRinsEditList', 'SEARCH', 'DREAM', '3.00', 'BUTTON', 'SEARCH',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM tapage WHERE file_name = 'lovKacRptRinsEditList') ,   (SELECT button_id FROM tabutton WHERE button_no = 'COLSETTING') , 'FILTER', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'lovKacRptRinsEditList', 'COLSETTING', 'DREAM', '3.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM tapage WHERE file_name = 'lovKacRptRinsEditList') ,   (SELECT button_id FROM tabutton WHERE button_no = 'SELECT') , 'LIST', '110', 'Y', 'N', 'Y', 'N', 'SELECT', 'BUTTON', 'lovKacRptRinsEditList', 'SELECT', 'DREAM', '3.00', 'BUTTON', 'SELECT',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM tapage WHERE file_name = 'lovKacRptRinsEditList') ,   (SELECT button_id FROM tabutton WHERE button_no = 'SETTING') , 'LIST', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'lovKacRptRinsEditList', 'SETTING', 'DREAM', '3.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
--tapgfield
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.NEXTVAL,  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditList') , 'lovKacRptRinsEditListDTO.filterPmTypeDesc', '점검형태', 'N', '100', 'Y', 'LABEL', 'pmTypeDesc', 'N',   'N',  'lovKacRptRinsEditList',  'N',  'DREAM',  '2.00',  'LABEL',  'pmTypeDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.NEXTVAL,  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditList') , 'lovKacRptRinsEditListDTO.filterFromInspectDate', '점검일자', 'N', '110', 'Y', 'LABEL', 'inspectDate', 'N',   'N',  'lovKacRptRinsEditList',  'N',  'DREAM',  '2.00',  'LABEL',  'inspectDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.NEXTVAL,  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditList') , 'lovKacRptRinsEditListDTO.filterPmNo', '예방점검번호', 'N', '120', 'Y', 'LABEL', 'pmNo', 'N',   'N',  'lovKacRptRinsEditList',  'N',  'DREAM',  '2.00',  'LABEL',  'pmNo', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.NEXTVAL,  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditList') , 'lovKacRptRinsEditListDTO.filterPmDesc', '점검명', 'N', '130', 'Y', 'LABEL', 'pmDesc', 'N',   'N',  'lovKacRptRinsEditList',  'N',  'DREAM',  '2.00',  'LABEL',  'pmDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.NEXTVAL,  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditList') , 'lovKacRptRinsEditListDTO.filterEquipDesc', '시설명', 'N', '140', 'Y', 'LABEL', 'equipDesc', 'N',   'N',  'lovKacRptRinsEditList',  'N',  'DREAM',  '2.00',  'LABEL',  'equipDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.NEXTVAL,  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditList') , 'lovKacRptRinsEditListDTO.filterManager', '담당자', 'N', '150', 'Y', 'LABEL', 'manager', 'N',   'N',  'lovKacRptRinsEditList',  'N',  'DREAM',  '2.00',  'LABEL',  'manager', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
 UPDATE tapgfield set version_info='2.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='Y',readonly_yn='N',ord_no='110',key_type='LABEL',key_no='inspectDate',site_type='DREAM',basic_key_type='LABEL',basic_key_no='inspectDate' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') WHERE page_id =  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditList')  AND field_id = 'lovKacRptRinsEditListDTO.filterFromInspectDate'; 

--tapggrid
 INSERT INTO tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) VALUES( sqapggrid_id.NEXTVAL, (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditList') ,'gridbox', (SELECT description FROM tapage WHERE file_name = 'lovKacRptRinsEditList') ,'8','lovKacRptRinsEditList','DREAM','3.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
--tapggridcol
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='lovKacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'ISDELCHECK','110','ISDELCHECK','60','ch','center','na','false','LABEL','N','','lovKacRptRinsEditList','gridbox','','','DREAM','3.00','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='lovKacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'SEQNO','120','seqNo','60','cntr','center','na','false','LABEL','N','순번','lovKacRptRinsEditList','gridbox','','','DREAM','3.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='lovKacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'pminslistId','120','Z180.1018','60','ro','center','na','false','LABEL','N','작업번호','lovKacRptRinsEditList','gridbox','tapmlst','pm_no','DREAM','3.00','LABEL','Z180.1018',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='lovKacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'pmTypeDesc','130','pmTypeDesc','80','ro','Left','str','false','LABEL','N','점검형태','lovKacRptRinsEditList','gridbox','tacdsysd','description','DREAM','3.00','LABEL','pmTypeDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='lovKacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'inspectDate','140','inspectDate','100','datero','Left','str','false','LABEL','N','점검일자','lovKacRptRinsEditList','gridbox','tapminslist','wkor_date','DREAM','3.00','LABEL','inspectDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='lovKacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'equipDesc','150','equipDesc','200','ro','Left','str','false','LABEL','N','시설명','lovKacRptRinsEditList','gridbox','taequip','description','DREAM','3.00','LABEL','equipDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='lovKacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'pmDesc','160','pmDesc','80','ro','Left','str','false','LABEL','N','점검명','lovKacRptRinsEditList','gridbox','tapminslist','description','DREAM','3.00','LABEL','pmDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='lovKacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'pmSchedStatus','170','workStatus','100','ro','Left','str','false','LABEL','N','작업상태','lovKacRptRinsEditList','gridbox','tapmlinslist','pmsched_status','DREAM','3.00','LABEL','workStatus',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='lovKacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'rsltStatusDesc','180','rsltStatusDesc','100','ro','Left','str','false','LABEL','N','점검결과','lovKacRptRinsEditList','gridbox','tacdsysd','description','DREAM','3.00','LABEL','rsltStatusDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='lovKacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'manager','190','manager','100','ro','Right','str','false','LABEL','N','담당자','lovKacRptRinsEditList','gridbox','tacdsysd','emp_id','DREAM','3.00','LABEL','manager',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='lovKacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'pmTypeId','','','','ro','','str','false','LABEL','Y','점검형태 ID','lovKacRptRinsEditList','gridbox','tapminslist','','DREAM','3.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='lovKacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'pmId','','','','ro','','str','false','LABEL','Y','기준서 ID','lovKacRptRinsEditList','gridbox','','','DREAM','3.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 

---신규라벨
 INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','LABEL','Z180.1016','결재회수',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','결재회수'); 
 INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','LABEL','Z180.1017','점검결과수정추가',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','점검결과수정추가'); 
 INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','LABEL','Z180.1016','Approval Recall',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Approval Recall'); 
 INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','LABEL','Z180.1017','Add UpdatedResult',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Add UpdatedResult'); 
 INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','LABEL','Z180.1018','작업번호',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','작업번호'); 
 INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','LABEL','Z180.1018','PM no',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','PM no'); 

--시스템코드
 INSERT INTO tacdsysm(cdsysm_id, list_type, description, remark, is_use, key_type, key_no, version_info, basic_key_type, basic_key_no, menu_no,site_type,is_system,cre_date,upd_date) VALUES(sqacdsysm_id.NEXTVAL, 'PM_KIND','점검구분','점검구분','Y','CODESET','PM_KIND','1.00','CODESET','1.00','' ,'SITE','Y',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss')); 
 INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','CODESET','PM_KIND','점검구분',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','점검구분'); 
 INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','CODESET','PM_KIND','PM Kind',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','PM Kind'); 
 INSERT INTO tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no)  VALUES(sqacdsysd_id.NEXTVAL, (SELECT cdsysm_id FROM tacdsysm WHERE list_type = 'PM_KIND') , 'PM_KIND','RINS','성능점검','110','Y','','','','','CODESET' ,'PM_KIND.RINS',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss') ,'SITE','1.00','CODESET' ,'Y' ); 
 INSERT INTO tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no)  VALUES(sqacdsysd_id.NEXTVAL, (SELECT cdsysm_id FROM tacdsysm WHERE list_type = 'PM_KIND') , 'PM_KIND','FUNCINS','성능확인점검','120','Y','','','','','CODESET' ,'PM_KIND.FUNCINS',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss') ,'SITE','1.00','CODESET' ,'Y' ); 
 INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','CODESET','PM_KIND.RINS','성능점검',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','성능점검'); 
 INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','CODESET','PM_KIND.FUNCINS','성능확인점검',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','성능확인점검'); 

/** 2024-11-08 imjeongjun 점검결과수정LOV 끝 */
/** 2024-11-12 imjeongjun 점검결과수정결재LOV 시작 */ 
  --tapage
 INSERT INTO tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES(sqapage_id.NEXTVAL, 'lovKacRptRinsEditRptList','점검결과수정결재LOV','점검결과수정결재LOV','Y','N','LOV','WEB','PAGE','lovKacRptRinsEditRptList','','DREAM','2.00','PAGE','lovKacRptRinsEditRptList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
--tapgbtn
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM tapage WHERE file_name = 'lovKacRptRinsEditRptList') ,   (SELECT button_id FROM tabutton WHERE button_no = 'SEARCH') , 'FILTER', '110', 'Y', 'N', 'Y', 'N', 'SEARCH', 'BUTTON', 'lovKacRptRinsEditRptList', 'SEARCH', 'DREAM', '3.00', 'BUTTON', 'SEARCH',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM tapage WHERE file_name = 'lovKacRptRinsEditRptList') ,   (SELECT button_id FROM tabutton WHERE button_no = 'COLSETTING') , 'FILTER', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'lovKacRptRinsEditRptList', 'COLSETTING', 'DREAM', '3.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM tapage WHERE file_name = 'lovKacRptRinsEditRptList') ,   (SELECT button_id FROM tabutton WHERE button_no = 'SELECT') , 'LIST', '110', 'Y', 'N', 'Y', 'N', 'SELECT', 'BUTTON', 'lovKacRptRinsEditRptList', 'SELECT', 'DREAM', '3.00', 'BUTTON', 'SELECT',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM tapage WHERE file_name = 'lovKacRptRinsEditRptList') ,   (SELECT button_id FROM tabutton WHERE button_no = 'SETTING') , 'LIST', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'lovKacRptRinsEditRptList', 'SETTING', 'DREAM', '3.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
--tapgfield
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='lovKacRptRinsEditRptList') , 'lovKacRptRinsEditRptListDTO.filterPmTypeDesc', '점검형태', 'N', '100', 'Y', 'LABEL', 'pmTypeDesc', 'N',   'N',  'lovKacRptRinsEditRptList',  'N',  'DREAM',  '2.00',  'LABEL',  'pmTypeDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='lovKacRptRinsEditRptList') , 'lovKacRptRinsEditRptListDTO.filterFromInspectDate', '점검일자', 'N', '110', 'Y', 'LABEL', 'inspectDate', 'N',   'N',  'lovKacRptRinsEditRptList',  'N',  'DREAM',  '2.00',  'LABEL',  'inspectDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='lovKacRptRinsEditRptList') , 'lovKacRptRinsEditRptListDTO.filterPminslistId', '점검번호', 'N', '120', 'Y', 'LABEL', 'pmNo', 'N',   'N',  'lovKacRptRinsEditRptList',  'N',  'DREAM',  '2.00',  'LABEL',  'pmNo', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='lovKacRptRinsEditRptList') , 'lovKacRptRinsEditRptListDTO.filterPmDesc', '점검명', 'N', '130', 'Y', 'LABEL', 'pmDesc', 'N',   'N',  'lovKacRptRinsEditRptList',  'N',  'DREAM',  '2.00',  'LABEL',  'pmDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='lovKacRptRinsEditRptList') , 'lovKacRptRinsEditRptListDTO.filterEquipDesc', '시설명', 'N', '140', 'Y', 'LABEL', 'equipDesc', 'N',   'N',  'lovKacRptRinsEditRptList',  'N',  'DREAM',  '2.00',  'LABEL',  'equipDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='lovKacRptRinsEditRptList') , 'lovKacRptRinsEditRptListDTO.filterUpdByDesc', '수정자', 'N', '150', 'Y', 'LABEL', 'manager', 'N',   'N',  'lovKacRptRinsEditRptList',  'N',  'DREAM',  '2.00',  'LABEL',  'manager', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

--tapggrid
 INSERT INTO tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) VALUES( sqapggrid_id.NEXTVAL, (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditRptList') ,'gridbox', (SELECT description FROM tapage WHERE file_name = 'lovKacRptRinsEditRptList') ,'8','lovKacRptRinsEditRptList','DREAM','3.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
--tapggridcol
INSERT INTO tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM tapggrid WHERE page_id =  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditRptList')   AND grid_obj_id = 'gridbox' ),'ISDELCHECK','110','ISDELCHECK','60','ch','center','na','false','LABEL','N','','lovKacRptRinsEditRptList','gridbox','','','DREAM','3.00','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM tapggrid WHERE page_id =  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditRptList')   AND grid_obj_id = 'gridbox' ),'SEQNO','120','seqNo','60','cntr','center','na','false','LABEL','N','순번','lovKacRptRinsEditRptList','gridbox','','','DREAM','3.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM tapggrid WHERE page_id =  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditRptList')   AND grid_obj_id = 'gridbox' ),'pminslistId','130','Z180.1009','60','ro','center','na','false','LABEL','N','점검번호','lovKacRptRinsEditRptList','gridbox','','','DREAM','3.00','LABEL','Z180.1009',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM tapggrid WHERE page_id =  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditRptList')   AND grid_obj_id = 'gridbox' ),'pmKindDesc','140','pmTypeDesc','80','ro','Left','str','false','LABEL','N','점검형태','lovKacRptRinsEditRptList','gridbox','','','DREAM','3.00','LABEL','pmTypeDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM tapggrid WHERE page_id =  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditRptList')   AND grid_obj_id = 'gridbox' ),'remark','150','modReason','100','ro','Left','str','false','LABEL','N','수정사유','lovKacRptRinsEditRptList','gridbox','','','DREAM','3.00','LABEL','modReason',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM tapggrid WHERE page_id =  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditRptList')   AND grid_obj_id = 'gridbox' ),'equipDesc','160','equipDesc','200','ro','Left','str','false','LABEL','N','시설명','lovKacRptRinsEditRptList','gridbox','','','DREAM','3.00','LABEL','equipDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM tapggrid WHERE page_id =  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditRptList')   AND grid_obj_id = 'gridbox' ),'description','170','Z180.1010','80','ro','Left','str','false','LABEL','N','점검명','lovKacRptRinsEditRptList','gridbox','','','DREAM','3.00','LABEL','Z180.1010',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM tapggrid WHERE page_id =  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditRptList')   AND grid_obj_id = 'gridbox' ),'content','180','Z180.1014','100','ro','Left','str','false','LABEL','N','수정내용','lovKacRptRinsEditRptList','gridbox','','','DREAM','3.00','LABEL','Z180.1014',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM tapggrid WHERE page_id =  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditRptList')   AND grid_obj_id = 'gridbox' ),'updByDesc','190','Z180.1012','100','ro','center','str','false','LABEL','N','수정자','lovKacRptRinsEditRptList','gridbox','','','DREAM','3.00','LABEL','Z180.1012',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM tapggrid WHERE page_id =  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditRptList')   AND grid_obj_id = 'gridbox' ),'updDate','200','modDate','100','datero','center','str','false','LABEL','N','수정일자','lovKacRptRinsEditRptList','gridbox','','','DREAM','3.00','LABEL','modDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
INSERT INTO tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM tapggrid WHERE page_id =  (SELECT page_id FROM tapage WHERE file_name='lovKacRptRinsEditRptList')   AND grid_obj_id = 'gridbox' ),'zpminslistId','','','','ro','','str','false','LABEL','Y','점검결과수정Id','lovKacRptRinsEditRptList','gridbox','','','DREAM','3.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 
--테이블 칼럼 추가
ALTER TABLE TZPMINSLIST ADD UPD_DATE varchar2(8) ; 
/** 2024-11-12 imjeongjun 점검결과수정결재LOV 끝 */ 

CREATE TABLE TZPMINSLIST (
COMP_NO varchar2(6) NOT NULL 
,ZPMINSLIST_ID number(18) NOT NULL 
,PM_KIND varchar2(20)
,PMINSLIST_ID number(18)
,INSUPD_STATUS varchar2(20)
,PM_ID number(18)
,EQUIP_ID number(18)
,DESCRIPTION varchar2(256)
,WKOR_DATE varchar2(8)
,START_DATE varchar2(8)
,START_TIME varchar2(6)
,END_DATE varchar2(8)
,END_TIME varchar2(6)
,WORK_TIME number(6)
,DEPT_ID number(18)
,EMP_ID number(18)
,UPD_DEPT_ID number(18)
,UPD_BY number(18)
,UPD_DATE varchar2(8)
,REMARK varchar2(512)
,CONTENT varchar2(1024)
,CONSTRAINT PK_TZPMINSLIST PRIMARY KEY(COMP_NO, ZPMINSLIST_ID)    );

 INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','PAGE','lovKacRptRinsEditRptList','점검결과수정결재LOV',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','점검결과수정결재LOV'); 
 INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','PAGE','lovKacRptRinsEditRptList','Work Result Edit Approval',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','Work Result Edit Approval'); 

 /** 2024-11-14 kane9529 점검결과수정결재  시작*/
 

 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacRptRinsEditRptList','점검결과수정결재','점검결과수정결재','Y','N','ML','WEB','PAGE','kacRptRinsEditRptList','Z180A136','DREAM','2.00','PAGE','kacRptRinsEditRptList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacRptRinsEditRptDetail','점검결과수정결재 상세','점검결과수정결재 상세','Y','N','MD','WEB','PAGE','kacRptRinsEditRptDetail','Z180A136','DREAM','2.00','PAGE','kacRptRinsEditRptDetail',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacRptRinsEditRptSubList','수정내역','수정내역','Y','N','SL','WEB','PAGE','kacRptRinsEditRptSubList','Z180A136','DREAM','2.00','PAGE','kacRptRinsEditRptSubList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
  insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacRptRinsEditRptSubDetail','수정내역 상세','수정내역','Y','Y','SD','WEB','PAGE','kacRptRinsEditRptSubDetail','Z180A136','DREAM','2.00','PAGE','kacRptRinsEditRptSubDetail',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacRptRinsEditRptSubCheckList','정검항목 목록','정검항목 목록','Y','N','SL','WEB','PAGE','kacRptRinsEditRptSubCheckList','Z180A136','DREAM','2.00','PAGE','kacRptRinsEditRptSubCheckList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacRptRinsEditRptSubCheckDetail','정검항목 상세','정검항목 상세','Y','N','SD','WEB','PAGE','kacRptRinsEditRptSubCheckDetail','Z180A136','DREAM','2.00','PAGE','kacRptRinsEditRptSubCheckDetail',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

 insert into tamenu(menu_id, menu_no,description, menu_lvl, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  values(sqamenu_id.nextval, 'Z180A136','점검결과수정결재','3','ZB100',nvl((select page_id from tapage where file_name='kacRptRinsEditRptList'),0),'kacRptRinsEditRptList','140','','N','MENU','Z180A136','MENU','Z180A136','Y','WEB','SITE','1.00',''); 
  update tamenu set description = '점검결과수정결재' ,p_menu_id = nvl((select menu_id from tamenu where menu_no = 'ZB100'),0) ,p_menu_no = 'ZB100' ,menu_lvl = '3' ,page_id =  (select page_id from tapage where file_name = 'kacRptRinsEditRptList') ,file_name = 'kacRptRinsEditRptList' ,ord_no = '140' ,param = '' ,is_system = 'N' ,key_type ='MENU' ,key_no ='Z180A136' ,basic_key_type ='MENU'  ,basic_key_no = 'Z180A136' ,is_use ='Y' ,service_type ='WEB' ,site_type ='SITE' ,version_info =  '1.00' ,remark ='' where menu_no ='Z180A136'; 


  update tapage set description='점검결과수정결재',remark='점검결과수정결재',is_use='Y',is_chkauth='Y',page_type='ML',service_type='WEB',key_type='PAGE',key_no='kacRptRinsEditRptList',menu_no='Z180A136',site_type='DREAM',version_info='2.00',basic_key_type='PAGE',basic_key_no='kacRptRinsEditRptList',upd_date=to_char(sysdate,'yyyymmddhh24miss') where file_name =  'kacRptRinsEditRptList' ; 
 update tapage set description='점검결과수정결재 상세',remark='점검결과수정결재 상세',is_use='Y',is_chkauth='Y',page_type='MD',service_type='WEB',key_type='PAGE',key_no='kacRptRinsEditRptDetail',menu_no='Z180A136',site_type='DREAM',version_info='2.00',basic_key_type='PAGE',basic_key_no='kacRptRinsEditRptDetail',upd_date=to_char(sysdate,'yyyymmddhh24miss') where file_name =  'kacRptRinsEditRptDetail' ; 
 update tapage set description='수정내역',remark='수정내역',is_use='Y',is_chkauth='Y',page_type='SL',service_type='WEB',key_type='PAGE',key_no='kacRptRinsEditRptSubList',menu_no='Z180A136',site_type='DREAM',version_info='2.00',basic_key_type='PAGE',basic_key_no='kacRptRinsEditRptSubList',upd_date=to_char(sysdate,'yyyymmddhh24miss') where file_name =  'kacRptRinsEditRptSubList' ; 
 update tapage set description='정검항목 목록',remark='정검항목 목록',is_use='Y',is_chkauth='Y',page_type='SL',service_type='WEB',key_type='PAGE',key_no='kacRptRinsEditRptSubCheckList',menu_no='Z180A136',site_type='DREAM',version_info='2.00',basic_key_type='PAGE',basic_key_no='kacRptRinsEditRptSubCheckList',upd_date=to_char(sysdate,'yyyymmddhh24miss') where file_name =  'kacRptRinsEditRptSubCheckList' ; 
 update tapage set description='정검항목 상세',remark='정검항목 상세',is_use='Y',is_chkauth='Y',page_type='SD',service_type='WEB',key_type='PAGE',key_no='kacRptRinsEditRptSubCheckDetail',menu_no='Z180A136',site_type='DREAM',version_info='2.00',basic_key_type='PAGE',basic_key_no='kacRptRinsEditRptSubCheckDetail',upd_date=to_char(sysdate,'yyyymmddhh24miss') where file_name =  'kacRptRinsEditRptSubCheckDetail' ; 

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','BUTTON','Z180.1017','점검결과수정추가',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','점검결과수정추가'); 	
  insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','BUTTON','Z180.1017','Add UpdatedResult',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','Add UpdatedResult'); 



 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacRptRinsEditRptList','점검결과수정결재',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','점검결과수정결재'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacRptRinsEditRptDetail','점검결과수정결재 상세',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','점검결과수정결재 상세'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacRptRinsEditRptSubList','수정내역',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','수정내역'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacRptRinsEditRptSubCheckList','정검항목 목록',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','정검항목 목록'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacRptRinsEditRptSubCheckDetail','정검항목 상세',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','정검항목 상세'); 

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','kacRptRinsEditRptList','kacRptRinsEditList',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','kacRptRinsEditList'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','kacRptRinsEditRptDetail','kacRptRinsEditRptDetail',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','kacRptRinsEditRptDetail'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','kacRptRinsEditRptSubList','kacRptRinsEditRptSubList',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','kacRptRinsEditRptSubList'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','kacRptRinsEditRptSubCheckList','kacRptRinsEditRptSubCheckList',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','kacRptRinsEditRptSubCheckList'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','kacRptRinsEditRptSubCheckDetail','kacRptRinsEditRptSubCheckDetail',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','kacRptRinsEditRptSubCheckDetail'); 

INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from tapage where file_name='kacRptRinsEditRptList') ,  (select page_id from tapage where file_name='kacRptRinsEditRptDetail') ,  '110',  'Y',  'TAB',  'kacRptRinsEditRptDetail',  'kacRptRinsEditRptList',  'kacRptRinsEditRptDetail',  'DREAM',  '2.00',  'TAB',  'kacRptRinsEditRptDetail', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));
INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from tapage where file_name='kacRptRinsEditRptDetail') ,  (select page_id from tapage where file_name='kacRptRinsEditRptSubList') ,  '110',  'Y',  'TAB',  'kacRptRinsEditRptSubList',  'kacRptRinsEditRptDetail',  'kacRptRinsEditRptSubList',  'DREAM',  '2.00',  'TAB',  'kacRptRinsEditRptSubList', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));
INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from tapage where file_name='kacRptRinsEditRptSubList') ,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') ,  '110',  'Y',  'TAB',  'kacRptRinsEditRptSubDetail',  'kacRptRinsEditRptSubList',  'kacRptRinsEditRptSubDetail',  'DREAM',  '2.00',  'TAB',  'kacRptRinsEditRptSubDetail', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));
INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') ,  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList') ,  '110',  'Y',  'TAB',  'kacRptRinsEditRptSubCheckList',  'kacRptRinsEditRptSubDetail',  'kacRptRinsEditRptSubCheckList',  'DREAM',  '2.00',  'TAB',  'kacRptRinsEditRptSubCheckList', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));
INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList') ,  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckDetail') ,  '110',  'Y',  'TAB',  'kacRptRinsEditRptSubCheckDetail',  'kacRptRinsEditRptSubCheckList',  'kacRptRinsEditRptSubCheckDetail',  'DREAM',  '2.00',  'TAB',  'kacRptRinsEditRptSubCheckDetail', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));


 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacRptRinsEditRptSubDetail','수정내역',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','수정내역'); 

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacRptRinsEditRptDetail','점검결과수정결재상세',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','점검결과수정결재상세'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacRptRinsEditRptSubList','수정내역',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','수정내역'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacRptRinsEditRptSubCheckList','점검항목 ',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','점검항목 '); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacRptRinsEditRptSubCheckDetail','점검항목상세',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','점검항목상세'); 

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','TAB','kacRptRinsEditRptDetail','kacRptRinsEditRptDetail',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','kacRptRinsEditRptDetail'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','TAB','kacRptRinsEditRptSubList','kacRptRinsEditRptSubList',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','kacRptRinsEditRptSubList'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','TAB','kacRptRinsEditRptSubCheckList','kacRptRinsEditRptSubCheckList',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','kacRptRinsEditRptSubCheckList'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','TAB','kacRptRinsEditRptSubCheckDetail','kacRptRinsEditRptSubCheckDetail',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','kacRptRinsEditRptSubCheckDetail'); 


insert into tabutton(button_id, button_no, description, is_use, ord_no,service_type, site_type, version_info, cre_date, upd_date) values(sqabutton_id.nextval,'ADDCHECKRESULT','점검결과수정추가','Y','110','WEB','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 


INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptList') ,   (select button_id from tabutton where button_no = 'SEARCH') , 'FILTER', '110', 'Y', 'N', 'Y', 'N', 'SEARCH', 'BUTTON', 'kacRptRinsEditRptList', 'SEARCH', 'DREAM', '2.00', 'BUTTON', 'SEARCH',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptList') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'FILTER', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacRptRinsEditRptList', 'COLSETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptList') ,   (select button_id from tabutton where button_no = 'CREATE') , 'LIST', '110', 'Y', 'N', 'Y', 'N', 'CREATE', 'BUTTON', 'kacRptRinsEditRptList', 'CREATE', 'DREAM', '2.00', 'BUTTON', 'CREATE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptList') ,   (select button_id from tabutton where button_no = 'DELETE') , 'LIST', '120', 'Y', 'N', 'Y', 'N', 'DELETE', 'BUTTON', 'kacRptRinsEditRptList', 'DELETE', 'DREAM', '2.00', 'BUTTON', 'DELETE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptList') ,   (select button_id from tabutton where button_no = 'EXCEL') , 'LIST', '130', 'Y', 'N', 'Y', 'N', 'EXCEL', 'BUTTON', 'kacRptRinsEditRptList', 'EXCEL', 'DREAM', '2.00', 'BUTTON', 'EXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptList') ,   (select button_id from tabutton where button_no = 'SETTING') , 'LIST', '140', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacRptRinsEditRptList', 'SETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptDetail') ,   (select button_id from tabutton where button_no = 'APPRECALL') , 'DETAIL', '110', 'Y', 'N', 'Y', 'N', 'Z180.1016', 'BUTTON', 'kacRptRinsEditRptDetail', 'APPRECALL', 'DREAM', '2.00', 'BUTTON', 'Z180.1016',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptDetail') ,   (select button_id from tabutton where button_no = 'APP') , 'DETAIL', '120', 'Y', 'N', 'Y', 'N', 'APP', 'BUTTON', 'kacRptRinsEditRptDetail', 'APP', 'DREAM', '2.00', 'BUTTON', 'APP',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptDetail') ,   (select button_id from tabutton where button_no = 'SAVE') , 'DETAIL', '130', 'Y', 'N', 'Y', 'N', 'SAVE', 'BUTTON', 'kacRptRinsEditRptDetail', 'SAVE', 'DREAM', '2.00', 'BUTTON', 'SAVE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptDetail') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'DETAIL', '140', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacRptRinsEditRptDetail', 'COLSETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

delete FROM TAPGBTN WHERE PAGE_ID = (select page_id from tapage where file_name = 'kacRptRinsEditRptSubList');

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptSubList') ,   (select button_id from tabutton where button_no = 'ADDCHECKRESULT') , 'LIST', '110', 'Y', 'Y', 'Y', 'N', 'Z180.1017', 'BUTTON', 'kacRptRinsEditRptSubList', 'ADDCHECKRESULT', 'DREAM', '2.00', 'BUTTON', 'Z180.1017',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptSubList') ,   (select button_id from tabutton where button_no = 'DELETE') , 'LIST', '120', 'Y', 'Y', 'Y', 'N', 'DELETE', 'BUTTON', 'kacRptRinsEditRptSubList', 'DELETE', 'DREAM', '2.00', 'BUTTON', 'DELETE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptSubList') ,   (select button_id from tabutton where button_no = 'EXCEL') , 'LIST', '130', 'Y', 'Y', 'Y', 'N', 'EXCEL', 'BUTTON', 'kacRptRinsEditRptSubList', 'EXCEL', 'DREAM', '2.00', 'BUTTON', 'EXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptSubList') ,   (select button_id from tabutton where button_no = 'SETTING') , 'LIST', '140', 'Y', 'Y', 'Y', 'N', 'SETTING', 'BUTTON', 'kacRptRinsEditRptSubList', 'SETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));


INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptSubCheckList') ,   (select button_id from tabutton where button_no = 'EXCEL') , 'LIST', '110', 'Y', 'N', 'Y', 'N', 'EXCEL', 'BUTTON', 'kacRptRinsEditRptSubCheckList', 'EXCEL', 'DREAM', '2.00', 'BUTTON', 'EXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptSubCheckList') ,   (select button_id from tabutton where button_no = 'SETTING') , 'LIST', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacRptRinsEditRptSubCheckList', 'SETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditRptSubCheckDetail') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'DETAIL', '110', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacRptRinsEditRptSubCheckDetail', 'COLSETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

 
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptList') , 'kacRptRinsEditRptDTO.filterReqFromDate', '일자', 'N', '110', 'Y', 'LABEL', 'date', 'N',   'N',  'kacRptRinsEditRptList',  'N',  'DREAM',  '2.00',  'LABEL',  'date', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptList') , 'kacRptRinsEditRptDTO.filterEmpName', '작성자', 'N', '130', 'Y', 'LABEL', 'writeBy', 'N',   'N',  'kacRptRinsEditRptList',  'N',  'DREAM',  '2.00',  'LABEL',  'writeBy', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptList') , 'kacRptRinsEditRptDTO.filterDeptName', '부서', 'N', '150', 'Y', 'LABEL', 'regDept', 'N',   'N',  'kacRptRinsEditRptList',  'N',  'DREAM',  '2.00',  'LABEL',  'regDept', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptList') , 'kacRptRinsEditRptDTO.filterApprStatusDesc', '결재상태', 'N', '170', 'Y', 'LABEL', 'status', 'N',   'N',  'kacRptRinsEditRptList',  'N',  'DREAM',  '2.00',  'LABEL',  'status', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptDetail') , 'kacRptRinsEditRptDTO.title', '제목', 'N', '110', 'Y', 'LABEL', 'title', 'Y',   'N',  'kacRptRinsEditRptDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'title', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptDetail') , 'kacRptRinsEditRptDTO.contents', '내용', 'N', '120', 'Y', 'LABEL', 'contents', 'N',   'N',  'kacRptRinsEditRptDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'contents', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptDetail') , 'kacRptRinsEditRptDTO.empName', '작성자', 'N', '130', 'Y', 'LABEL', 'writeBy', 'N',   'Y',  'kacRptRinsEditRptDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'writeBy', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptDetail') , 'kacRptRinsEditRptDTO.dpetName', '작성부서', 'N', '140', 'Y', 'LABEL', 'regDept', 'N',   'Y',  'kacRptRinsEditRptDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'regDept', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptDetail') , 'kacRptRinsEditRptDTO.apprStatusDesc', '상태', 'N', '150', 'Y', 'LABEL', 'status', 'N',   'Y',  'kacRptRinsEditRptDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'status', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

delete from TAPGFIELD where page_id = (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckDetail');

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckDetail') , 'kacRptRinsEditRptSubCheckDTO.pmPointRsltStatusDesc', '점검결과', 'N', '110', 'Y', 'LABEL', 'rsltStatusDesc', 'N',   'N',  'kacRptRinsEditRptSubCheckDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'rsltStatusDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckDetail') , 'kacRptRinsEditRptSubCheckDTO.resultValue', '점검값', 'N', '120', 'Y', 'LABEL', 'resultVal', 'N',   'N',  'kacRptRinsEditRptSubCheckDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'resultVal', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckDetail') , 'kacRptRinsEditRptSubCheckDTO.remark', '변경사유', 'N', '130', 'Y', 'LABEL', 'remark', 'N',   'N',  'kacRptRinsEditRptSubCheckDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'remark', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));


 insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacRptRinsEditRptList') ,'gridbox', (select description from tapage where file_name = 'kacRptRinsEditRptList') ,'8','kacRptRinsEditRptList','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

delete from tapggridcol where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptList'));
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptList')   and grid_obj_id = 'gridbox' ),'ISDELCHECK','110','ISDELCHECK','60','ch','center','na','false','LABEL','N','선택','kacRptRinsEditRptList','gridbox','','','DREAM','2.00','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptList')   and grid_obj_id = 'gridbox' ),'SEQNO','120','seqNo','60','cntr','center','na','false','LABEL','N','순번','kacRptRinsEditRptList','gridbox','','','DREAM','2.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptList')   and grid_obj_id = 'gridbox' ),'zinsupdrptId','130','apprNo','100','ro','left','str','false','LABEL','N','결재번호','kacRptRinsEditRptList','gridbox','TZINSUPDRPT','INSUPDRPT_ID','DREAM','2.00','LABEL','apprNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptList')   and grid_obj_id = 'gridbox' ),'title','140','title','150','ro','left','str','false','LABEL','N','제목','kacRptRinsEditRptList','gridbox','TZINSUPDRPT','TITLE','DREAM','2.00','LABEL','title',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptList')   and grid_obj_id = 'gridbox' ),'deptDesc','150','deptDesc','150','ro','left','str','false','LABEL','N','부서명','kacRptRinsEditRptList','gridbox','TADEPT','DESCRIPTION','DREAM','2.00','LABEL','deptDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptList')   and grid_obj_id = 'gridbox' ),'ApprStatusDesc','160','status','100','ro','left','str','false','LABEL','N','결재상태','kacRptRinsEditRptList','gridbox','TACDSYSD','DESCRIPTION','DREAM','2.00','LABEL','status',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptList')   and grid_obj_id = 'gridbox' ),'empName','170','writeBy','100','ro','left','str','false','LABEL','N','작성자','kacRptRinsEditRptList','gridbox','TAEMP','EMP_NAME','DREAM','2.00','LABEL','writeBy',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptList')   and grid_obj_id = 'gridbox' ),'reqDate','180','authoStartday','100','datero','center','str','false','LABEL','N','결재상신일','kacRptRinsEditRptList','gridbox','TZINSUPDRPT','REQ_DATE','DREAM','2.00','LABEL','authoStartday',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptList')   and grid_obj_id = 'gridbox' ),'apprByName','190','apprByName','100','ro','left','str','false','LABEL','N','결재자','kacRptRinsEditRptList','gridbox','TAEMP','EMP_NAME','DREAM','2.00','LABEL','apprByName',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptList')   and grid_obj_id = 'gridbox' ),'apprDate','200','apprCDate','100','datero','center','str','false','LABEL','N','결재완료일','kacRptRinsEditRptList','gridbox','TZINSUPDRPT','APPR_DATE','DREAM','2.00','LABEL','apprCDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptList')   and grid_obj_id = 'gridbox' ),'ApprStatus','210','status','100','ro','left','str','true','LABEL','N','결재상태','kacRptRinsEditRptList','gridbox','TACDSYSD','DESCRIPTION','DREAM','2.00','LABEL','status',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 


 insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacRptRinsEditRptSubList') ,'gridbox', (select description from tapage where file_name = 'kacRptRinsEditRptSubList') ,'8','kacRptRinsEditRptSubList','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 
 delete from tapggridcol where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubList'));
 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubList')   and grid_obj_id = 'gridbox' ),'ISDELCHECK','110','ISDELCHECK','60','ch','center','na','false','LABEL','N','선택','kacRptRinsEditRptSubList','gridbox','','','DREAM','2.00','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubList')   and grid_obj_id = 'gridbox' ),'SEQNO','120','seqNo','60','cntr','center','na','false','LABEL','N','순번','kacRptRinsEditRptSubList','gridbox','','','DREAM','2.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubList')   and grid_obj_id = 'gridbox' ),'zpmlinslistId','130','Z180.1009','100','ro','left','str','false','LABEL','N','점검번호','kacRptRinsEditRptSubList','gridbox','TZPMINSLIST','PMINSLIST_ID','DREAM','2.00','LABEL','Z180.1009',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubList')   and grid_obj_id = 'gridbox' ),'pmkindDesc','140','procSubType','100','ro','left','str','false','LABEL','N','점검종류','kacRptRinsEditRptSubList','gridbox','TACDUSRD','DESCRIPTION','DREAM','2.00','LABEL','procSubType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubList')   and grid_obj_id = 'gridbox' ),'equipDesc','150','equipDesc','100','ro','left','str','false','LABEL','N','시설명','kacRptRinsEditRptSubList','gridbox','TAEQUIPMENT','DESCRIPTION','DREAM','2.00','LABEL','equipDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubList')   and grid_obj_id = 'gridbox' ),'description','160','Z180.1010','200','ro','left','str','false','LABEL','N','점검명','kacRptRinsEditRptSubList','gridbox','TZPMINSLIST','DESCRIPTION','DREAM','2.00','LABEL','Z180.1010',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubList')   and grid_obj_id = 'gridbox' ),'remark','170','modReason','200','ro','left','str','false','LABEL','N','수정사유','kacRptRinsEditRptSubList','gridbox','TZPMINSLIST','REMARK','DREAM','2.00','LABEL','modReason',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubList')   and grid_obj_id = 'gridbox' ),'contents','180','Z180.1014','300','ro','left','str','false','LABEL','N','수정내용','kacRptRinsEditRptSubList','gridbox','TZPMINSLIST','CONTENTS','DREAM','2.00','LABEL','Z180.1014',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubList')   and grid_obj_id = 'gridbox' ),'updBy','190','Z180.1012','100','ro','left','str','false','LABEL','N','수정자','kacRptRinsEditRptSubList','gridbox','TZPMINSLIST','UPD_BY','DREAM','2.00','LABEL','Z180.1012',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubList')   and grid_obj_id = 'gridbox' ),'updDate','200','modDate','100','datero','center','str','false','LABEL','N','수정일','kacRptRinsEditRptSubList','gridbox','TZPMINSLIST','UPD_DATE','DREAM','2.00','LABEL','modDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubList')   and grid_obj_id = 'gridbox' ),'zinsupdrptpmId','200','','100','ro','left','str','true','LABEL','N','점검번호','kacRptRinsEditRptSubList','gridbox','TZPMINSLIST','UPD_DATE','DREAM','2.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 


  
  
 insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList') ,'gridbox', (select description from tapage where file_name = 'kacRptRinsEditRptSubCheckList') ,'8','kacRptRinsEditRptSubCheckList','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 
 delete from tapggridcol where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList'));
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList')   and grid_obj_id = 'gridbox' ),'ISDELCHECK','110','ISDELCHECK','60','ch','center','na','false','LABEL','N','선택','kacRptRinsEditRptSubCheckList','gridbox','','','DREAM','2.00','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList')   and grid_obj_id = 'gridbox' ),'SEQNO','120','seqNo','60','cntr','center','na','false','LABEL','N','순번','kacRptRinsEditRptSubCheckList','gridbox','','','DREAM','2.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList')   and grid_obj_id = 'gridbox' ),'checkPoint','130','checkPoint','300','ro','left','str','false','LABEL','N','점검항목','kacRptRinsEditRptSubCheckList','gridbox','TPMPOINT','CHECK_POINT','DREAM','2.00','LABEL','checkPoint',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList')   and grid_obj_id = 'gridbox' ),'checkTypeDesc','140','checkType','100','ro','left','str','false','LABEL','N','수치/판정구분','kacRptRinsEditRptSubCheckList','gridbox','TACDSYSD','DESCRIPTION','DREAM','2.00','LABEL','checkType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList')   and grid_obj_id = 'gridbox' ),'pmPointRsltStatusDesc','150','rsltStatusDesc','100','ro','left','str','false','LABEL','N','점검결과','kacRptRinsEditRptSubCheckList','gridbox','TACDSYSD','DESCRIPTION','DREAM','2.00','LABEL','rsltStatusDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList')   and grid_obj_id = 'gridbox' ),'resultValue','160','resultVal','100','ro','right','str','false','LABEL','N','점검값','kacRptRinsEditRptSubCheckList','gridbox','TZPMINSPOINT','RESULT_VALUE','DREAM','2.00','LABEL','resultVal',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList')   and grid_obj_id = 'gridbox' ),'checkMin','170','checkMin','100','ro','right','str','false','LABEL','N','하한치','kacRptRinsEditRptSubCheckList','gridbox','TAPMPOINT','CHECK_MIN','DREAM','2.00','LABEL','checkMin',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList')   and grid_obj_id = 'gridbox' ),'checkBasisVal','180','checkBasisVal','100','ro','right','str','false','LABEL','N','표준치','kacRptRinsEditRptSubCheckList','gridbox','TAPMPOINT','CHECK_BASIS_VAL','DREAM','2.00','LABEL','checkBasisVal',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList')   and grid_obj_id = 'gridbox' ),'checkMax','190','checkMax','100','ro','right','str','false','LABEL','N','상한치','kacRptRinsEditRptSubCheckList','gridbox','TAPMPOINT','CHECK_MAX','DREAM','2.00','LABEL','checkMax',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList')   and grid_obj_id = 'gridbox' ),'uom','200','uom','100','ro','left','str','false','LABEL','N','단위','kacRptRinsEditRptSubCheckList','gridbox','TAPMPOINT','UOM','DREAM','2.00','LABEL','uom',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList')   and grid_obj_id = 'gridbox' ),'zpmlinslistId','210','','100','ro','left','str','true','LABEL','N','점검번호','kacRptRinsEditRptSubCheckList','gridbox','','','DREAM','2.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList')   and grid_obj_id = 'gridbox' ),'pmPointId','220','','100','ro','left','str','true','LABEL','N','점검항목번호','kacRptRinsEditRptSubCheckList','gridbox','','','DREAM','2.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 




 update tapgpage set is_use = 'Y', ord_no = '110', key_type = 'TAB', key_no= 'kacRptRinsEditRptSubCheckList' ,basic_key_type='TAB',basic_key_no='kacRptRinsEditRptSubCheckList',version_info='2.00',site_type='DREAM', upd_date=to_char(sysdate, 'yyyymmddhh24miss')  where page_id= (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail')  and c_page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList')  ; 
 update tapgpage set is_use = 'Y', ord_no = '110', key_type = 'TAB', key_no= 'kacRptRinsEditRptSubCheckDetail' ,basic_key_type='TAB',basic_key_no='kacRptRinsEditRptSubCheckDetail',version_info='2.00',site_type='DREAM', upd_date=to_char(sysdate, 'yyyymmddhh24miss')  where page_id= (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckList')  and c_page_id =  (select page_id from tapage where file_name='kacRptRinsEditRptSubCheckDetail')  ; 


INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.pmKind', '점검종류', 'N', '110', 'Y', 'LABEL', 'procSubType', 'N',   'Y',  'kacRptRinsEditRptSubDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'procSubType', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.status', '상태', 'N', '130', 'Y', 'LABEL', 'status', 'N',   'Y',  'kacRptRinsEditRptSubDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'status', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.equipDesc', '시설', 'N', '150', 'Y', 'LABEL', 'equipment', 'N',   'Y',  'kacRptRinsEditRptSubDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'equipment', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.insDesc', '점검명', 'N', '170', 'Y', 'LABEL', 'Z180.1010', 'N',   'Y',  'kacRptRinsEditRptSubDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'Z180.1010', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.wkorDate', '점검일자', 'N', '190', 'Y', 'LABEL', 'inspectDate', 'Y',   'N',  'kacRptRinsEditRptSubDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'inspectDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.startDate', '점검시작시간', 'N', '210', 'Y', 'LABEL', 'pmiFromTime', 'Y',   'N',  'kacRptRinsEditRptSubDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'pmiFromTime', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.startTime', '점검시작시간', 'N', '230', 'Y', 'LABEL', 'pmiFromTime', 'N',   'N',  'kacRptRinsEditRptSubDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'pmiFromTime', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.endDate', '점검종료시간', 'N', '250', 'Y', 'LABEL', 'pmiToTime', 'Y',   'N',  'kacRptRinsEditRptSubDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'pmiToTime', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.endTime', '점검종료시간', 'N', '270', 'Y', 'LABEL', 'pmiToTime', 'N',   'N',  'kacRptRinsEditRptSubDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'pmiToTime', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.workTime', '점검시간(분)', 'N', '290', 'Y', 'LABEL', 'Z180.1011', 'N',   'Y',  'kacRptRinsEditRptSubDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'Z180.1011', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.empName', '담당자', 'N', '310', 'Y', 'LABEL', 'manager', 'N',   'Y',  'kacRptRinsEditRptSubDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'manager', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.deptDesc', '담당부서', 'N', '330', 'Y', 'LABEL', 'manageDept', 'N',   'Y',  'kacRptRinsEditRptSubDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'manageDept', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.modifierName', '수정자', 'N', '350', 'Y', 'LABEL', 'Z180.1012', 'Y',   'N',  'kacRptRinsEditRptSubDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'Z180.1012', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.modifierDeptDesc', '수정부서', 'N', '370', 'Y', 'LABEL', 'Z180.1013', 'N',   'Y',  'kacRptRinsEditRptSubDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'Z180.1013', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.modifyReason', '수정사유', 'N', '390', 'Y', 'LABEL', 'modReason', 'Y',   'N',  'kacRptRinsEditRptSubDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'modReason', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptSubDetail') , 'kacRptRinsEditRptSubDTO.modifyContent', '수정내용', 'N', '410', 'Y', 'LABEL', 'Z180.1014', 'Y',   'N',  'kacRptRinsEditRptSubDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'Z180.1014', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

 insert into tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no)  values(sqacdsysd_id.nextval, (select cdsysm_id from tacdsysm where list_type = 'APPR_TYPE') , 'APPR_TYPE','INSUPDRPT','점검결과수정결재','150','Y','','','','','CODESET' ,'APPR_TYPE.INSUPDRPT',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss') ,'SITE','1.00','CODESET' ,'Y' ); 
 update tacdsysd set description='점검결과수정결재', ord_no='150', is_use='Y',remark='',param1='',param2='',param3='',key_type='CODESET',key_no='APPR_TYPE.INSUPDRPT',upd_date=to_char(sysdate,'yyyymmhh24miss'),site_type='SITE',version_info='1.00',basic_key_type='CODESET',basic_key_no='APPR_TYPE.INSUPDRPT' where list_type='APPR_TYPE' and cdsysd_no='INSUPDRPT' ; 


 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','APPR_TYPE.INSUPDRPT','점검결과수정결재',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','점검결과수정결재'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','CODESET','APPR_TYPE.INSUPDRPT','',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00',''); 


 /** 2024-11-14 kane9529 점검결과수정결재  끝*/
 
 ---------------#6931 성능점검결과결재 Z180A122, Z180A123 김훈진 시작
--결재 상태 필드 위치 변경
update tapgfield set version_info='',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='Y',readonly_yn='N',ord_no='103',key_type='LABEL',key_no='status',site_type='',basic_key_type='LABEL',basic_key_no='status' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='maWoDayRptRInsDetail')  and field_id = 'maWoDayRptDetailDTO.wrkDayRptStatusDesc'; 
--maWoDayRptRInsPmList 그리드 컬럼 추가
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptRInsPmList')   and grid_obj_id = 'gridbox' ),'checkPoint','160','checkPoint','300','ro','center','str','false','LABEL','N','점검항목','maWoDayRptRInsPmList','gridbox','','','','','LABEL','checkPoint',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptRInsPmList')   and grid_obj_id = 'gridbox' ),'checkType','180','checkType','100','ro','center','str','false','LABEL','N','수치/판정 구분','maWoDayRptRInsPmList','gridbox','','','','','LABEL','checkType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 

--TAPMINSPOINT 점검결과 추가된 컬럼
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptRInsPmList')   and grid_obj_id = 'gridbox' ),'pointRsltStatusDesc','190','rsltStatusDesc','100','ro','center','str','false','LABEL','N','점검결과','maWoDayRptRInsPmList','gridbox','','','','','LABEL','rsltStatusDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptFuncInsPmList')   and grid_obj_id = 'gridbox' ),'POINTRSLTSTATUSDESC','0230','rsltStatusDesc','100','ro','center','str','false','LABEL','N','점검결과','maWoDayRptFuncInsPmList','gridbox','','','','','LABEL','rsltStatusDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 


insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptRInsPmList')   and grid_obj_id = 'gridbox' ),'resultVal','200','resultVal','100','ro','right','str','false','LABEL','N','점검값','maWoDayRptRInsPmList','gridbox','','','','','LABEL','resultVal',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptRInsPmList')   and grid_obj_id = 'gridbox' ),'checkMin','220','checkMin','100','ro','right','str','false','LABEL','N','하한치','maWoDayRptRInsPmList','gridbox','','','','','LABEL','checkMin',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptRInsPmList')   and grid_obj_id = 'gridbox' ),'checkBasisVal','240','checkBasisVal','100','ro','right','str','false','LABEL','N','표준치','maWoDayRptRInsPmList','gridbox','','','','','LABEL','checkBasisVal',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptRInsPmList')   and grid_obj_id = 'gridbox' ),'checkMax','260','checkMax','100','ro','right','str','false','LABEL','N','상한치','maWoDayRptRInsPmList','gridbox','','','','','LABEL','checkMax',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptRInsPmList')   and grid_obj_id = 'gridbox' ),'uom','280','uom','100','ro','center','str','false','LABEL','N','단위','maWoDayRptRInsPmList','gridbox','','','','','LABEL','uom',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
--그리드에서 점검코드와 주기 안보이게
UPDATE tapggridcol SET ord_no = '120', key_type = 'LABEL', key_no = 'pmCode', site_type = NULL, version_info = NULL, basic_key_type = 'LABEL', basic_key_no = 'pmCode', width = '100', type = 'ro', align = 'center', sort = 'str', hidden = 'true', system_col = 'N', display_yn = 'Y', description = NULL, file_name = 'maWoDayRptRInsPmList', grid_obj_id = 'gridbox', table_name = NULL, column_name = NULL, upd_date = TO_CHAR(SYSDATE, 'YYYYMMDDHH24MISS') WHERE pggrid_id = (SELECT pggrid_id FROM tapggrid WHERE page_id = (SELECT page_id FROM tapage WHERE file_name = 'maWoDayRptRInsPmList') AND grid_obj_id = 'gridbox') AND column_id = 'pmCode';
UPDATE tapggridcol SET ord_no = '125', key_type = 'LABEL', key_no = 'cycleDesc', site_type = NULL, version_info = NULL, basic_key_type = 'LABEL', basic_key_no = 'cycleDesc', width = '80', type = 'ro', align = 'center', sort = 'str', hidden = 'true', system_col = 'N', display_yn = 'Y', description = NULL, file_name = 'maWoDayRptRInsPmList', grid_obj_id = 'gridbox', table_name = NULL, column_name = NULL, upd_date = TO_CHAR(SYSDATE, 'YYYYMMDDHH24MISS') WHERE pggrid_id = (SELECT pggrid_id FROM tapggrid WHERE page_id = (SELECT page_id FROM tapage WHERE file_name = 'maWoDayRptRInsPmList') AND grid_obj_id = 'gridbox') AND column_id = 'CYCLE';

--maWoDayRptFuncInsPmList 그리드 컬럼 추가
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptFuncInsPmList')   and grid_obj_id = 'gridbox' ),'workNumber','23','workNumber','80','ro','center','str','false','LABEL','N','회차','maWoDayRptFuncInsPmList','gridbox','','','','','LABEL','workNumber',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptFuncInsPmList')   and grid_obj_id = 'gridbox' ),'RSLTSTATUSDESC','0085','rsltStatusDesc','100','ro','center','str','false','LABEL','N','점검결과','maWoDayRptFuncInsPmList','gridbox','','','','','LABEL','rsltStatusDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptFuncInsPmList')   and grid_obj_id = 'gridbox' ),'checkPoint','0200','checkPoint','300','ro','center','str','false','LABEL','N','점검항목','maWoDayRptFuncInsPmList','gridbox','','','','','LABEL','checkPoint',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptFuncInsPmList')   and grid_obj_id = 'gridbox' ),'checkType','0220','checkType','100','ro','center','str','false','LABEL','N','수치/판정 구분','maWoDayRptFuncInsPmList','gridbox','','','','','LABEL','checkType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptFuncInsPmList')   and grid_obj_id = 'gridbox' ),'resultVal','0240','resultVal','100','ro','right','str','false','LABEL','N','점검값','maWoDayRptFuncInsPmList','gridbox','','','','','LABEL','resultVal',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptFuncInsPmList')   and grid_obj_id = 'gridbox' ),'checkMin','0260','checkMin','100','ro','right','str','false','LABEL','N','하한치','maWoDayRptFuncInsPmList','gridbox','','','','','LABEL','checkMin',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptFuncInsPmList')   and grid_obj_id = 'gridbox' ),'checkBasisVal','0280','checkBasisVal','100','ro','right','str','false','LABEL','N','표준치','maWoDayRptFuncInsPmList','gridbox','','','','','LABEL','checkBasisVal',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptFuncInsPmList')   and grid_obj_id = 'gridbox' ),'checkMax','0300','checkMax','100','ro','right','str','false','LABEL','N','상한치','maWoDayRptFuncInsPmList','gridbox','','','','','LABEL','checkMax',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maWoDayRptFuncInsPmList')   and grid_obj_id = 'gridbox' ),'uom','0320','uom','100','ro','center','str','false','LABEL','N','단위','maWoDayRptFuncInsPmList','gridbox','','','','','LABEL','uom',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
--그리드에서 주기랑 주기구분 안보이게
UPDATE TAPGGRIDCOL SET ord_no = '0160', key_type = 'LABEL', key_no = 'cycleDesc', site_type = NULL, version_info = NULL, basic_key_type = 'LABEL', basic_key_no = 'cycleDesc', width = '80', type = 'ro', align = 'center', sort = 'str', hidden = 'TRUE', system_col = 'N', display_yn = 'Y', description = NULL, file_name = 'maWoDayRptFuncInsPmList', grid_obj_id = 'gridbox', table_name = NULL, column_name = NULL, upd_date = TO_CHAR(SYSDATE, 'YYYYMMDDHH24MISS') WHERE pggrid_id = (SELECT pggrid_id FROM tapggrid WHERE page_id = (SELECT page_id FROM tapage WHERE file_name = 'maWoDayRptFuncInsPmList') AND grid_obj_id = 'gridbox') AND column_id = 'CYCLE';
UPDATE TAPGGRIDCOL SET ord_no = '0170', key_type = 'LABEL', key_no = 'periodType', site_type = NULL, version_info = NULL, basic_key_type = 'LABEL', basic_key_no = 'periodType', width = '80', type = 'ro', align = 'center', sort = 'str', hidden = 'TRUE', system_col = 'N', display_yn = 'Y', description = NULL, file_name = 'maWoDayRptFuncInsPmList', grid_obj_id = 'gridbox', table_name = NULL, column_name = NULL, upd_date = TO_CHAR(SYSDATE, 'YYYYMMDDHH24MISS') WHERE pggrid_id = (SELECT pggrid_id FROM tapggrid WHERE page_id = (SELECT page_id FROM tapage WHERE file_name = 'maWoDayRptFuncInsPmList') AND grid_obj_id = 'gridbox') AND column_id = 'PERIODTYPE';
--점검계획추가 버튼 안보이게
UPDATE TAPGBTN SET remark = '점검계획추가', ord_no = '790', is_use = 'N', is_chkauth = 'N', is_basic = 'Y', is_set_group = 'N', key_type = 'BUTTON', key_no = 'ADDPMSCHED', is_show = NULL, file_name = 'maWoDayRptRInsPmList', button_no = 'ADDPMSCHED', site_type = NULL, version_info = NULL, basic_key_type = NULL, basic_key_no = NULL, cre_date = NULL, upd_date = TO_CHAR(SYSDATE, 'YYYYMMDDHH24MISS') WHERE page_id = (SELECT page_id FROM tapage WHERE file_name = 'maWoDayRptRInsPmList') AND button_id = (SELECT button_id FROM tabutton WHERE button_no = 'ADDPMSCHED') AND button_loc = 'LIST';
UPDATE TAPGBTN SET remark = '점검계획추가', ord_no = '790', is_use = 'N', is_chkauth = 'N', is_basic = 'Y', is_set_group = 'N', key_type = 'BUTTON', key_no = 'ADDPMSCHED', is_show = NULL, file_name = 'maWoDayRptFuncInsPmList', button_no = 'ADDPMSCHED', site_type = NULL, version_info = NULL, basic_key_type = NULL, basic_key_no = NULL, cre_date = NULL, upd_date = TO_CHAR(SYSDATE, 'YYYYMMDDHH24MISS') WHERE page_id = (SELECT page_id FROM tapage WHERE file_name = 'maWoDayRptFuncInsPmList') AND button_id = (SELECT button_id FROM tabutton WHERE button_no = 'ADDPMSCHED') AND button_loc = 'LIST';


---------------#6931 성능점검결과결재 Z180A122 결재 상태 필드 위치 변경 김훈진 끝
 
  /** 2024-11-15 hjkim 점검결과수정 김훈진 시작*/

--성능확인점검 상태 시스템코드
insert into tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no)  values(sqacdsysd_id.nextval, (select cdsysm_id from tacdsysm where list_type = 'INSUPD_STATUS') , 'INSUPD_STATUS','W','작성중','','','','','','','CODESET' ,'INSUPD_STATUS.W',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss') ,'SITE','1.00','CODESET' ,'' ); 
insert into tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no)  values(sqacdsysd_id.nextval, (select cdsysm_id from tacdsysm where list_type = 'INSUPD_STATUS') , 'INSUPD_STATUS','C','확정','','','','','','','CODESET' ,'INSUPD_STATUS.C',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss') ,'SITE','1.00','CODESET' ,'' );
 
 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','INSUPD_STATUS.W','작성중',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','작성중'); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','INSUPD_STATUS.C','확정',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','확정'); 

-- TZPMINSPOINT 테이블 및 시퀀스 생성
CREATE TABLE TZPMINSPOINT (
COMP_NO varchar2(6) not null 
,ZPMINSPOINT_ID number(18) not null 
,ZPMINSLIST_ID number(18) not null 
,PM_ID number(18) not null 
,PM_POINT_ID number(18)
,PM_POINT_RSLT_STATUS varchar2(20)
,RESULT_VALUE number(18,3)
,REMARK varchar2(512)
,CONSTRAINT PK_TZPMINSPOINT PRIMARY KEY(COMP_NO, ZPMINSPOINT_ID)    );

 CREATE SEQUENCE SQAZPMINSPOINT_ID START WITH 1000  NOMAXVALUE NOMINVALUE; 

-- TZPMINSPOINT COMMENT 생성
COMMENT ON TABLE TZPMINSPOINT IS '(TZPMINSPOINT)점검결과수정결과값';
COMMENT ON COLUMN TZPMINSPOINT.COMP_NO IS '회사코드';
COMMENT ON COLUMN TZPMINSPOINT.ZPMINSPOINT_ID IS '예방점검작업결과 항목번호';
COMMENT ON COLUMN TZPMINSPOINT.ZPMINSLIST_ID IS '점검결과수정ID';
COMMENT ON COLUMN TZPMINSPOINT.PM_ID IS 'PM ID';
COMMENT ON COLUMN TZPMINSPOINT.PM_POINT_ID IS '점검항목ID';
COMMENT ON COLUMN TZPMINSPOINT.PM_POINT_RSLT_STATUS IS '점검결과';
COMMENT ON COLUMN TZPMINSPOINT.RESULT_VALUE IS '점검값';
COMMENT ON COLUMN TZPMINSPOINT.REMARK IS '변경사유';

--메뉴추가 kacRptRinsEditList
UPDATE tamenu SET menu_no ='ZB100' WHERE menu_id = 652 AND p_menu_id = 680;
insert into tamenu(menu_id, menu_no,description, menu_lvl, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  values(sqamenu_id.nextval, 'Z180A135','점검결과수정','3','ZB100',nvl((select page_id from tapage where file_name='kacRptRinsEditList'),0),'kacRptRinsEditList','130','','N','MENU','Z180A135','MENU','Z180A135','Y','WEB','SITE','1.00',''); 
update tamenu set description = '점검결과수정' ,p_menu_id = nvl((select menu_id from tamenu where menu_no = 'ZB100'),0) ,p_menu_no = 'ZB100' ,menu_lvl = '3' ,page_id =  (select page_id from tapage where file_name = 'kacRptRinsEditList') ,file_name = 'kacRptRinsEditList' ,ord_no = '130' ,param = '' ,is_system = 'N' ,key_type ='MENU' ,key_no ='Z180A135' ,basic_key_type ='MENU'  ,basic_key_no = 'Z180A135' ,is_use ='Y' ,service_type ='WEB' ,site_type ='SITE' ,version_info =  '1.00' ,remark ='' where menu_no ='Z180A135'; 

--메뉴 언어추가
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MENU','Z180A135','점검결과수정',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','점검결과수정'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','MENU','Z180A135','Inspection Results and Modifications',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','Inspection Results and Modifications'); 

--없는 레이블 언어 추가
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1009','점검번호',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','점검번호'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1010','점검명',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','점검명'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1011','점검시간(분)',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','점검시간(분)'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1012','수정자',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','수정자'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1013','수정부서',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','수정부서'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1014','수정내용',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','수정내용'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1015','결재일',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','결재일'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1009','Inspection Number',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Inspection Number'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1010','Inspection Name',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Inspection Name'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1011','Inspection Time (Minutes)',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Inspection Time (Minutes)'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1012','Modifier',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Modifier'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1013','Modification Department',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Modification Department'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1014','Modification Details',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Modification Details'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1015','Approval Date',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Approval Date'); 


--화면 추가
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacRptRinsEditList','성능확인점검','성능확인점검','Y','N','ML','WEB','PAGE','kacRptRinsEditList','Z180A135','DREAM','2.00','PAGE','kacRptRinsEditList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacRptRinsEditDetail','성능확인점검상세','성능확인점검상세','Y','N','MD','WEB','PAGE','kacRptRinsEditDetail','Z180A135','DREAM','2.00','PAGE','kacRptRinsEditDetail',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacInsResEditInsList','점검항목','점검항목','Y','N','SL','WEB','PAGE','kacInsResEditInsList','Z180A135','DREAM','2.00','PAGE','kacInsResEditInsList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacInsResEditInsDetail','점검항목상세','점검항목상세','Y','N','SD','WEB','PAGE','kacInsResEditInsDetail','Z180A135','DREAM','2.00','PAGE','kacInsResEditInsDetail',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

--화면 언어추가
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacRptRinsEditList','성능확인점검',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','성능확인점검'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacRptRinsEditDetail','성능확인점검상세',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','성능확인점검상세'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacInsResEditInsList','점검항목',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','점검항목'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacInsResEditInsDetail','점검항목상세',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','점검항목상세'); 

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','kacRptRinsEditList','kacRptRinsEditList',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','kacRptRinsEditList'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','kacRptRinsEditDetail','kacRptRinsEditDetail',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','kacRptRinsEditDetail'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','kacInsResEditInsList','kacInsResEditInsList',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','kacInsResEditInsList'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','kacInsResEditInsDetail','kacInsResEditInsDetail',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','kacInsResEditInsDetail'); 

--화면별 탭화면 추가
INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from tapage where file_name='kacRptRinsEditList') ,  (select page_id from tapage where file_name='kacRptRinsEditDetail') ,  '110',  'Y',  'TAB',  'kacRptRinsEditDetail',  'kacRptRinsEditList',  'kacRptRinsEditDetail',  'DREAM',  '2.00',  'TAB',  'kacRptRinsEditDetail', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));
INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from tapage where file_name='kacRptRinsEditDetail') ,  (select page_id from tapage where file_name='kacInsResEditInsList') ,  '110',  'Y',  'TAB',  'kacInsResEditInsList',  'kacRptRinsEditDetail',  'kacInsResEditInsList',  'DREAM',  '2.00',  'TAB',  'kacInsResEditInsList', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));
INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from tapage where file_name='kacInsResEditInsList') ,  (select page_id from tapage where file_name='kacInsResEditInsDetail') ,  '110',  'Y',  'TAB',  'kacInsResEditInsDetail',  'kacInsResEditInsList',  'kacInsResEditInsDetail',  'DREAM',  '2.00',  'TAB',  'kacInsResEditInsDetail', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));

--화면별 탭화면 언어추가
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacRptRinsEditDetail','성능확인점검상세',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','성능확인점검상세'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacInsResEditInsList','점검항목',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','점검항목'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacInsResEditInsDetail','점검항목상세',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','점검항목상세'); 

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','TAB','kacRptRinsEditDetail','kacRptRinsEditDetail',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','kacRptRinsEditDetail'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','TAB','kacInsResEditInsList','kacInsResEditInsList',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','kacInsResEditInsList'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','TAB','kacInsResEditInsDetail','kacInsResEditInsDetail',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','kacInsResEditInsDetail'); 

--화면별 버튼 추가
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditList') ,   (select button_id from tabutton where button_no = 'SEARCH') , 'FILTER', '110', 'Y', 'N', 'Y', 'N', 'SEARCH', 'BUTTON', 'kacRptRinsEditList', 'SEARCH', 'DREAM', '2.00', 'BUTTON', 'SEARCH',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditList') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'FILTER', '130', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacRptRinsEditList', 'COLSETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditList') ,   (select button_id from tabutton where button_no = 'CREATE') , 'LIST', '150', 'Y', 'N', 'Y', 'N', 'CREATE', 'BUTTON', 'kacRptRinsEditList', 'CREATE', 'DREAM', '2.00', 'BUTTON', 'CREATE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditList') ,   (select button_id from tabutton where button_no = 'DELETE') , 'LIST', '170', 'Y', 'N', 'Y', 'N', 'DELETE', 'BUTTON', 'kacRptRinsEditList', 'DELETE', 'DREAM', '2.00', 'BUTTON', 'DELETE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditList') ,   (select button_id from tabutton where button_no = 'EXCEL') , 'LIST', '190', 'Y', 'N', 'Y', 'N', 'EXCEL', 'BUTTON', 'kacRptRinsEditList', 'EXCEL', 'DREAM', '2.00', 'BUTTON', 'EXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditList') ,   (select button_id from tabutton where button_no = 'SETTING') , 'LIST', '210', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacRptRinsEditList', 'SETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditDetail') ,   (select button_id from tabutton where button_no = 'CONFIRM') , 'DETAIL', '100', 'Y', 'N', 'Y', 'N', 'CONFIRM', 'BUTTON', 'kacRptRinsEditDetail', 'CONFIRM', 'DREAM', '2.00', 'BUTTON', 'CONFIRM',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditDetail') ,   (select button_id from tabutton where button_no = 'SAVE') , 'DETAIL', '110', 'Y', 'N', 'Y', 'N', 'SAVE', 'BUTTON', 'kacRptRinsEditDetail', 'SAVE', 'DREAM', '2.00', 'BUTTON', 'SAVE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacRptRinsEditDetail') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'DETAIL', '130', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacRptRinsEditDetail', 'COLSETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacInsResEditInsList') ,   (select button_id from tabutton where button_no = 'EXCEL') , 'LIST', '110', 'Y', 'N', 'Y', 'N', 'EXCEL', 'BUTTON', 'kacInsResEditInsList', 'EXCEL', 'DREAM', '2.00', 'BUTTON', 'EXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacInsResEditInsList') ,   (select button_id from tabutton where button_no = 'SETTING') , 'LIST', '130', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacInsResEditInsList', 'SETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacInsResEditInsDetail') ,   (select button_id from tabutton where button_no = 'SAVE') , 'DETAIL', '110', 'Y', 'N', 'Y', 'N', 'SAVE', 'BUTTON', 'kacInsResEditInsDetail', 'SAVE', 'DREAM', '2.00', 'BUTTON', 'SAVE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacInsResEditInsDetail') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'DETAIL', '130', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacInsResEditInsDetail', 'COLSETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

--화면별 필드
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditList') , 'rptRinsEditDTO.filterPminslistId', '점검번호', 'N', '110', 'Y', 'LABEL', 'Z180.1009', 'N',   'N',  'kacRptRinsEditList',  'N',  'DREAM',  '2.00',  'LABEL',  'Z180.1009', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditList') , 'rptRinsEditDTO.filterInsDesc', '점검명', 'N', '130', 'Y', 'LABEL', 'Z180.1010', 'N',   'N',  'kacRptRinsEditList',  'N',  'DREAM',  '2.00',  'LABEL',  'Z180.1010', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditList') , 'rptRinsEditDTO.filterEqLocDesc', '시설위치', 'N', '150', 'Y', 'LABEL', 'eqLocDesc', 'N',   'N',  'kacRptRinsEditList',  'N',  'DREAM',  '2.00',  'LABEL',  'eqLocDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditList') , 'rptRinsEditDTO.filterDeptDesc', '부서명', 'N', '170', 'Y', 'LABEL', 'deptDesc', 'N',   'N',  'kacRptRinsEditList',  'N',  'DREAM',  '2.00',  'LABEL',  'deptDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditList') , 'rptRinsEditDTO.filterEqCtgDesc', '시설종류', 'N', '190', 'Y', 'LABEL', 'eqCtgDesc', 'N',   'N',  'kacRptRinsEditList',  'N',  'DREAM',  '2.00',  'LABEL',  'eqCtgDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditList') , 'rptRinsEditDTO.filterEquipDesc', '시설명', 'N', '210', 'Y', 'LABEL', 'equipDesc', 'N',   'N',  'kacRptRinsEditList',  'N',  'DREAM',  '2.00',  'LABEL',  'equipDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.pmKind', '점검종류', 'N', '110', 'Y', 'LABEL', 'procSubType', 'N',   'Y',  'kacRptRinsEditDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'procSubType', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.status', '상태', 'N', '130', 'Y', 'LABEL', 'status', 'N',   'Y',  'kacRptRinsEditDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'status', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.equipDesc', '시설', 'N', '150', 'Y', 'LABEL', 'equipment', 'N',   'Y',  'kacRptRinsEditDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'equipment', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.insDesc', '점검명', 'N', '170', 'Y', 'LABEL', 'Z180.1010', 'N',   'Y',  'kacRptRinsEditDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'Z180.1010', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.wkorDate', '점검일자', 'N', '190', 'Y', 'LABEL', 'inspectDate', 'Y',   'N',  'kacRptRinsEditDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'inspectDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.startDate', '점검시작시간', 'N', '210', 'Y', 'LABEL', 'pmiFromTime', 'Y',   'N',  'kacRptRinsEditDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'pmiFromTime', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.startTime', '점검시작시간', 'N', '230', 'Y', 'LABEL', 'pmiFromTime', 'N',   'N',  'kacRptRinsEditDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'pmiFromTime', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.endDate', '점검종료시간', 'N', '250', 'Y', 'LABEL', 'pmiToTime', 'Y',   'N',  'kacRptRinsEditDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'pmiToTime', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.endTime', '점검종료시간', 'N', '270', 'Y', 'LABEL', 'pmiToTime', 'N',   'N',  'kacRptRinsEditDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'pmiToTime', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.workTime', '점검시간(분)', 'N', '290', 'Y', 'LABEL', 'Z180.1011', 'N',   'Y',  'kacRptRinsEditDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'Z180.1011', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.empName', '담당자', 'N', '310', 'Y', 'LABEL', 'manager', 'N',   'Y',  'kacRptRinsEditDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'manager', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.deptDesc', '담당부서', 'N', '330', 'Y', 'LABEL', 'manageDept', 'N',   'Y',  'kacRptRinsEditDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'manageDept', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.modifierName', '수정자', 'N', '350', 'Y', 'LABEL', 'Z180.1012', 'Y',   'N',  'kacRptRinsEditDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'Z180.1012', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.modifierDeptDesc', '수정부서', 'N', '370', 'Y', 'LABEL', 'Z180.1013', 'N',   'Y',  'kacRptRinsEditDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'Z180.1013', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.modifyReason', '수정사유', 'N', '390', 'Y', 'LABEL', 'modReason', 'Y',   'N',  'kacRptRinsEditDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'modReason', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditDetail') , 'rptRinsEditDTO.modifyContent', '수정내용', 'N', '410', 'Y', 'LABEL', 'Z180.1014', 'Y',   'N',  'kacRptRinsEditDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'Z180.1014', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacInsResEditInsDetail') , 'insResEditInsDTO.insResult', '점검결과', 'N', '110', 'Y', 'LABEL', 'rsltStatusDesc', 'N',   'N',  'kacInsResEditInsDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'rsltStatusDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacInsResEditInsDetail') , 'insResEditInsDTO.insValue', '점검값', 'N', '130', 'Y', 'LABEL', 'resultVal', 'N',   'N',  'kacInsResEditInsDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'resultVal', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacInsResEditInsDetail') , 'insResEditInsDTO.insReason', '변경사유', 'N', '150', 'Y', 'LABEL', 'changeReason', 'N',   'N',  'kacInsResEditInsDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'changeReason', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

--화면별 그리드
 insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacRptRinsEditList') ,'gridbox', (select description from tapage where file_name = 'kacRptRinsEditList') ,'8','kacRptRinsEditList','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

 insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacInsResEditInsList') ,'gridbox', (select description from tapage where file_name = 'kacInsResEditInsList') ,'8','kacInsResEditInsList','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'ISDELCHECK','110','ISDELCHECK','60','ch','center','na','false','LABEL','N','선택','kacRptRinsEditList','gridbox','','','DREAM','2.00','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'SEQNO','130','seqNo','60','cntr','center','na','false','LABEL','N','순번','kacRptRinsEditList','gridbox','','','DREAM','2.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'pminslistId','150','Z180.1009','100','ro','center','str','false','LABEL','N','점검번호','kacRptRinsEditList','gridbox','TZPMINSLIST','','DREAM','2.00','LABEL','Z180.1009',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'pmKind','170','procSubType','100','ro','left','str','false','LABEL','N','점검종류','kacRptRinsEditList','gridbox','TACDUSRD','','DREAM','2.00','LABEL','procSubType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'equipDesc','190','equipDesc','100','ro','left','str','false','LABEL','N','시설명','kacRptRinsEditList','gridbox','TAEQUIPMENT','','DREAM','2.00','LABEL','equipDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'insDesc','210','Z180.1010','200','ro','left','str','false','LABEL','N','점검명','kacRptRinsEditList','gridbox','TZPMINSLIST','','DREAM','2.00','LABEL','Z180.1010',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'modifyReason','230','modReason','200','ro','left','str','false','LABEL','N','수정사유','kacRptRinsEditList','gridbox','TZPMINSLIST','','DREAM','2.00','LABEL','modReason',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'modifierName','250','Z180.1012','100','ro','center','str','false','LABEL','N','수정자','kacRptRinsEditList','gridbox','TZPMINSLIST','','DREAM','2.00','LABEL','Z180.1012',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'status','330','status','100','ro','center','str','false','LABEL','N','상태','kacRptRinsEditList','gridbox','TACDSYSD','','DREAM','2.00','LABEL','status',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'zpminslistId','0','','0','ro','left','str','true','LABEL','Y','','kacRptRinsEditList','gridbox','','','DREAM','2.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'pmId','0','','0','ro','left','str','true','LABEL','Y','','kacRptRinsEditList','gridbox','','','DREAM','2.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 


insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'ISDELCHECK','110','ISDELCHECK','60','ch','center','na','false','LABEL','N','선택','kacInsResEditInsList','gridbox','','','DREAM','2.00','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'SEQNO','130','seqNo','60','cntr','center','na','false','LABEL','N','순번','kacInsResEditInsList','gridbox','','','DREAM','2.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'checkPoint','150','checkPoint','200','ro','left','str','false','LABEL','N','점검항목','kacInsResEditInsList','gridbox','TAPMPOINT','','DREAM','2.00','LABEL','checkPoint',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'checkType','170','checkType','100','ro','center','str','false','LABEL','N','수치/판정 구분','kacInsResEditInsList','gridbox','TACDSYSD','','DREAM','2.00','LABEL','checkType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'insResult','190','rsltStatusDesc','100','ro','center','str','false','LABEL','N','점검결과','kacInsResEditInsList','gridbox','TACDSYSD','','DREAM','2.00','LABEL','rsltStatusDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'resultValue','210','resultVal','100','ro','right','str','false','LABEL','N','점검값','kacInsResEditInsList','gridbox','TZPMINSPOINT','','DREAM','2.00','LABEL','resultVal',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'checkMin','230','checkMin','100','ro','right','str','false','LABEL','N','하한치','kacInsResEditInsList','gridbox','TAPMPOINT','','DREAM','2.00','LABEL','checkMin',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'checkBasisVal','250','checkBasisVal','100','ro','right','str','false','LABEL','N','표준치','kacInsResEditInsList','gridbox','TAPMPOINT','','DREAM','2.00','LABEL','checkBasisVal',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'checkMax','270','checkMax','100','ro','right','str','false','LABEL','N','상한치','kacInsResEditInsList','gridbox','TAPMPOINT','','DREAM','2.00','LABEL','checkMax',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'uom','290','uom','100','ro','center','str','false','LABEL','N','단위','kacInsResEditInsList','gridbox','TAPMPOINT','','DREAM','2.00','LABEL','uom',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'zpminslistId','0','','0','ro','left','str','true','LABEL','Y','','kacInsResEditInsList','gridbox','','','DREAM','2.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'zpminspointId','0','','0','ro','left','str','true','LABEL','Y','','kacInsResEditInsList','gridbox','','','DREAM','2.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 

insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'pmId','0','','0','ro','left','str','true','LABEL','Y','','kacInsResEditInsList','gridbox','','','DREAM','2.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'pmpointId','0','','0','ro','left','str','true','LABEL','Y','','kacInsResEditInsList','gridbox','','','DREAM','2.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 

/** 2024-11-15 hjkim 점검결과수정 김훈진 끝*/


delete from tapggridcol where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList'));

insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'ISDELCHECK','110','ISDELCHECK','60','ch','center','na','false','LABEL','N','선택','kacInsResEditInsList','gridbox','','','DREAM','2.00','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'SEQNO','130','seqNo','60','cntr','center','na','false','LABEL','N','순번','kacInsResEditInsList','gridbox','','','DREAM','2.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'checkPoint','150','checkPoint','200','ro','left','str','false','LABEL','N','점검항목','kacInsResEditInsList','gridbox','TAPMPOINT','','DREAM','2.00','LABEL','checkPoint',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'checkType','170','checkType','100','ro','center','str','false','LABEL','N','수치/판정 구분','kacInsResEditInsList','gridbox','TACDSYSD','','DREAM','2.00','LABEL','checkType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'insResult','190','rsltStatusDesc','100','ro','center','str','false','LABEL','N','점검결과','kacInsResEditInsList','gridbox','TACDSYSD','','DREAM','2.00','LABEL','rsltStatusDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'insValue','210','resultVal','100','numro','right','str','false','LABEL','N','점검값','kacInsResEditInsList','gridbox','TZPMINSPOINT','','DREAM','2.00','LABEL','resultVal',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'checkMin','230','checkMin','100','ro','right','str','false','LABEL','N','하한치','kacInsResEditInsList','gridbox','TAPMPOINT','','DREAM','2.00','LABEL','checkMin',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'checkBasisVal','250','checkBasisVal','100','ro','right','str','false','LABEL','N','표준치','kacInsResEditInsList','gridbox','TAPMPOINT','','DREAM','2.00','LABEL','checkBasisVal',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'checkMax','270','checkMax','100','ro','right','str','false','LABEL','N','상한치','kacInsResEditInsList','gridbox','TAPMPOINT','','DREAM','2.00','LABEL','checkMax',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'uom','290','uom','100','ro','center','str','false','LABEL','N','단위','kacInsResEditInsList','gridbox','TAPMPOINT','','DREAM','2.00','LABEL','uom',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'zpminslistId','0','','0','ro','left','str','true','LABEL','Y','','kacInsResEditInsList','gridbox','','','DREAM','2.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacInsResEditInsList')   and grid_obj_id = 'gridbox' ),'zpminspointId','0','','0','ro','left','str','true','LABEL','Y','','kacInsResEditInsList','gridbox','','','DREAM','2.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 

UPDATE tamenu set page_id =(SELECT page_id FROM tapage WHERE file_name = 'kacRptRinsEditList') WHERE file_name = 'kacRptRinsEditList';
UPDATE tamenu set p_menu_id =(SELECT menu_id FROM tamenu WHERE menu_no ='ZB100')  WHERE file_name = 'kacRptRinsEditRptList';
CREATE SEQUENCE SQAZINSUPDRPT_ID START WITH 1000  NOMAXVALUE NOMINVALUE; 

INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','MENU','Z180A136','점검결과수정결재',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','점검결과수정결재');

insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','BUTTON','Z180.1016','결재회수',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','결재회수'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','BUTTON','APP','결재',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','결재'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','BUTTON','Z180.1016','Approval Recall',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','Approval Recall'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','BUTTON','APP','Approval',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','Approval'); 

 
 CREATE TABLE TZINSUPDRPT (

COMP_NO varchar2(6) NOT NULL 
,ZINSUPDRPT_ID number(18) NOT NULL 
,APPR_STATUS varchar2(20)
,DEPT_ID number(18) NOT NULL 
,EMP_ID number(18)
,TITLE varchar2(126)
,CONTENTS varchar2(1024)
,REQ_DATE varchar2(8)
,APPR_DATE varchar2(8)
,APPR_BY number(18)



,CONSTRAINT PK_TZINSUPDRPT PRIMARY KEY(COMP_NO,ZINSUPDRPT_ID)    );
 
COMMENT ON TABLE TZINSUPDRPT IS '(TZINSUPDRPT)점검결과수정결재';




COMMENT ON COLUMN TZINSUPDRPT.COMP_NO IS '회사코드';
COMMENT ON COLUMN TZINSUPDRPT.ZINSUPDRPT_ID IS '작업일자ID';
COMMENT ON COLUMN TZINSUPDRPT.APPR_STATUS IS '결재상태';
COMMENT ON COLUMN TZINSUPDRPT.DEPT_ID IS '부서';
COMMENT ON COLUMN TZINSUPDRPT.EMP_ID IS '사원';
COMMENT ON COLUMN TZINSUPDRPT.TITLE IS '제목';
COMMENT ON COLUMN TZINSUPDRPT.CONTENTS IS '실적내용';
COMMENT ON COLUMN TZINSUPDRPT.REQ_DATE IS '상신일자';
COMMENT ON COLUMN TZINSUPDRPT.APPR_DATE IS '결재일자';
COMMENT ON COLUMN TZINSUPDRPT.APPR_BY IS '결재자';

 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZINSUPDRPT'),'TZINSUPDRPT', 'COMP_NO','회사코드','varchar2','6','1','','','','','','Y',to_char(sysdate,'yyyymmdd'),'Y'); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZINSUPDRPT'),'TZINSUPDRPT', 'ZINSUPDRPT_ID','작업일자ID','number','18','2','','Y','','','','Y',to_char(sysdate,'yyyymmdd'),'Y'); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZINSUPDRPT'),'TZINSUPDRPT', 'APPR_STATUS','결재상태','varchar2','20','3','','','TACDSYSD','CDSYSD_NO','W:작성  C:승인','',to_char(sysdate,'yyyymmdd'),'Y'); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZINSUPDRPT'),'TZINSUPDRPT', 'DEPT_ID','부서','number','18','4','','','TADEPT','DEPT_ID','','Y',to_char(sysdate,'yyyymmdd'),'Y'); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZINSUPDRPT'),'TZINSUPDRPT', 'EMP_ID','사원','number','18','5','','','TAEMP','EMP_ID','','',to_char(sysdate,'yyyymmdd'),'Y'); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZINSUPDRPT'),'TZINSUPDRPT', 'TITLE','제목','varchar2','126','6','','','','','','',to_char(sysdate,'yyyymmdd'),'Y'); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZINSUPDRPT'),'TZINSUPDRPT', 'CONTENTS','실적내용','varchar2','1024','7','','','','','금일또는 금주실적','',to_char(sysdate,'yyyymmdd'),'Y'); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZINSUPDRPT'),'TZINSUPDRPT', 'REQ_DATE','상신일자','varchar2','8','8','','','','','','',to_char(sysdate,'yyyymmdd'),'Y'); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZINSUPDRPT'),'TZINSUPDRPT', 'APPR_DATE','결재일자','varchar2','8','9','','','','','','',to_char(sysdate,'yyyymmdd'),'Y'); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZINSUPDRPT'),'TZINSUPDRPT', 'APPR_BY','결재자','number','18','10','','','','','','',to_char(sysdate,'yyyymmdd'),'Y'); 

 CREATE TABLE TZINSUPDRPTPM (




COMP_NO varchar2(6) NOT NULL 
,ZINSUPDRPTPM_ID number(18) NOT NULL 
,ZINSUPDRPT_ID varchar2(8) NOT NULL 
,ZPMLINSLIST_ID number(18) NOT NULL 


,CONSTRAINT PK_TZINSUPDRPTPM PRIMARY KEY(COMP_NO,ZINSUPDRPTPM_ID)    );

 CREATE SEQUENCE SQAZINSUPDRPTPM_ID START WITH 1000  NOMAXVALUE NOMINVALUE; 

COMMENT ON COLUMN TZINSUPDRPTPM.COMP_NO IS '회사코드';
COMMENT ON COLUMN TZINSUPDRPTPM.ZINSUPDRPTPM_ID IS '점검결과수정결재 PM LitsID';
COMMENT ON COLUMN TZINSUPDRPTPM.ZINSUPDRPT_ID IS '점검결과수정결재ID';
COMMENT ON COLUMN TZINSUPDRPTPM.ZPMLINSLIST_ID IS '점검결과수정ID';

 INSERT INTO tabutton(button_id, button_no, description, is_use, ord_no,service_type, site_type, version_info, cre_date, upd_date) VALUES(sqabutton_id.NEXTVAL,'APP','결재','Y','120','WEB','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (SELECT page_id FROM tapage WHERE file_name = 'kacRptRinsEditRptDetail') ,   (SELECT button_id FROM tabutton WHERE button_no = 'APP') , 'DETAIL', '120', 'Y', 'N', 'Y', 'N', 'APP', 'BUTTON', 'kacRptRinsEditRptDetail', 'APP', 'DREAM', '2.00', 'BUTTON', 'APP',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO tabutton(button_id, button_no, description, is_use, ord_no,service_type, site_type, version_info, cre_date, upd_date) VALUES(sqabutton_id.NEXTVAL,'APPRECALL','결재회수','Y','110','WEB','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'));

 UPDATE  tapgbtn set  button_id =(SELECT button_id FROM tabutton WHERE button_no = 'APPRECALL') WHERE file_name ='kacRptRinsEditRptDetail' AND key_no = 'Z180.1016'

/* 2024-11-04 / #6868 / 임정준 스크립트 시작 */ 
INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','MESSAGE','Z180.313','점검결과를 입력하지 않은 PM List가 있습니다.',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','점검결과를 입력하지 않은 PM List가 있습니다.'); 
INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','MESSAGE','Z180.313','The PM List has not been completed for approval',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','The PM List has not been completed for approval'); 
/* 2024-11-04 / #6868 / 임정준 스크립트 끝 */


/* 2024-12-03 / #7068 / 정유정 스크립트 시작 */
-- 점검결과 엑셀업로드 수정
UPDATE TAEXCELCOL SET excel_col_name='점검시작시간(*)', description='점검시작시간(*)', remark ='입력필수, 숫자 4자리로 입력' WHERE exceltab_id=(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT') and table_col_name = 'START_TIME' ;
UPDATE TAEXCELCOL SET excel_col_name='점검종료시간(*)', description='점검종료시간(*)',  remark ='입력필수, 숫자 4자리로 입력' WHERE exceltab_id=(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT') and table_col_name = 'END_TIME' ;
UPDATE TAEXCELCOL SET excel_col_name='사번(*)', description ='사번(*)', remark ='사원번호 입력' WHERE exceltab_id=(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT') and table_col_name = 'EMP_NO' ;
UPDATE TAEXCELCOL SET excel_col_name='점검결과(GD/BD)(*)', description='점검결과(GD/BD)(*)', remark ='점검결과는 코드로 입력(GD, BD)' WHERE exceltab_id=(select exceltab_id from TAEXCELTAB where exceltab_no='ZPMINSRESULT') and table_col_name = 'PM_POINT_RSLT_STATUS' ;
/* 2024-12-03 / #7068 / 정유정 스크립트 끝 */

/* 2024-12-02 / #7066 / 김훈진 일상점검 스크립트 시작 */
-----TAPMPOINT 테이블에 아침, 점심, 저녁 추가

ALTER TABLE TAPMPOINT ADD ZIS_MORNING varchar2(20) ; 
ALTER TABLE TAPMPOINT ADD ZIS_DAY varchar2(20) ; 
ALTER TABLE TAPMPOINT ADD ZIS_NIGHT varchar2(20) ; 

COMMENT ON COLUMN TAPMPOINT.ZIS_MORNING IS '조간작업여부';
COMMENT ON COLUMN TAPMPOINT.ZIS_DAY IS '주간작업여부';
COMMENT ON COLUMN TAPMPOINT.ZIS_NIGHT IS '야간작업여부';


UPDATE TAPMPOINT
SET ZIS_MORNING = 'Y',
    ZIS_DAY = 'Y',
    ZIS_NIGHT = 'Y';

-----SITE_LABEL 추가
--조간/주간/야간 Z180.1019/Z180.1020/Z180.1021
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1019','조간',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','조간'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1020','주간',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','주간'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1021','야간',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','야간'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1019','Moring',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Morning'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1020','Day',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Day'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1021','Night',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Night'); 
--조간작업여부/주간작업여부/야간작업여부 Z180.1022/Z180.1023/Z180.1024
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1022','조간작업여부',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','조간작업여부'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1023','주간작업여부',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','주간작업여부'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1024','야간작업여부',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','야간작업여부'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1022','Morning Work Status',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Morning Work Status'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1023','Daytime Work Status',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Daytime Work Status'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','LABEL','Z180.1024','Nighttime Work Status',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','Nighttime Work Status'); 



-----화면별 필드
update tapgfield set version_info='',description='작업회차',system_yn='Y',hidden_yn='N',display_yn ='N'  ,check_yn='Y',readonly_yn='N',ord_no='165',key_type='LABEL',key_no='Z180.1007',site_type='',basic_key_type='LABEL',basic_key_no='Z180.1007' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListDInsPointDetail')  and field_id = 'workPmListDInsPointDetailDTO.zworkNumber'; 
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='workPmListDInsPointDetail') , 'workPmListDInsPointDetailDTO.zisMorning', '조간작업여부', 'N', '180', 'Y', 'LABEL', 'Z180.1022', 'N',   'N',  'workPmListDInsPointDetail',  'N',  '',  '',  'LABEL',  'Z180.1022', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='workPmListDInsPointDetail') , 'workPmListDInsPointDetailDTO.zisDay', '주간작업여부', 'N', '200', 'Y', 'LABEL', 'Z180.1023', 'N',   'N',  'workPmListDInsPointDetail',  'N',  '',  '',  'LABEL',  'Z180.1023', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='workPmListDInsPointDetail') , 'workPmListDInsPointDetailDTO.zisNight', '야간작업여부', 'N', '220', 'Y', 'LABEL', 'Z180.1024', 'N',   'N',  'workPmListDInsPointDetail',  'N',  '',  '',  'LABEL',  'Z180.1024', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));


-----화면별 그리드
update tapggridcol set ord_no ='45' , key_type = 'LABEL', key_no ='Z180.1007' , site_type ='', version_info ='' , basic_key_type ='LABEL' , basic_key_no ='Z180.1007', width='100' ,type='ro' ,align='center' ,sort='str' ,hidden='true' ,system_col='Y' ,display_yn='N' ,description='작업회차' ,file_name='workPmListDInsPointList' ,grid_obj_id='gridbox' ,table_name='TAPMPOINT' ,column_name='ZWORK_NUMBER' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListDInsPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'zworkNumber' ; 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListDInsPointList')   and grid_obj_id = 'gridbox' ),'zisMorning','130','Z180.1019','60','ro','center','str','false','LABEL','N','조간','workPmListDInsPointList','gridbox','','','','','LABEL','Z180.1019',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListDInsPointList')   and grid_obj_id = 'gridbox' ),'zisDay','150','Z180.1020','60','ro','center','str','false','LABEL','N','주간','workPmListDInsPointList','gridbox','','','','','LABEL','Z180.1020',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListDInsPointList')   and grid_obj_id = 'gridbox' ),'zisNight','170','Z180.1021','60','ro','center','str','false','LABEL','N','야간','workPmListDInsPointList','gridbox','','','','','LABEL','Z180.1021',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
update tapggridcol set ord_no ='190' , key_type = 'LABEL', key_no ='isActive' , site_type ='', version_info ='' , basic_key_type ='LABEL' , basic_key_no ='isActive', width='60' ,type='ro' ,align='center' ,sort='' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='시행여부' ,file_name='workPmListDInsPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListDInsPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'ISACTIVE' ; 

--메세지 추가 Z180.315
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MESSAGE','Z180.315','작업여부가 모두 N인 데이터가 존재합니다',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','작업여부가 모두 N인 데이터가 존재합니다'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','MESSAGE','Z180.315','There is data where all work statuses are N',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','There is data where all work statuses are N'); 


/* 2024-12-02 / #7066 / 김훈진 일상점검 스크립트 끝 */

/* 2024-12-04 / #7070 / 한규능 스크립트 시작 */
CREATE TABLE TZFLYINSHDR (

COMP_NO varchar2(6)
,FLYINSHDR_ID number(18)
,INS_DATE varchar2(8)
,FLYINS_TYPE varchar2(20)
,EQUIP_ID varchar2(20)
,REMARK varchar2(512)
,CRT_BY varchar2(20)
,CRT_DATE varchar2(8)
,UPD_BY varchar2(20)
,UPD_DATE varchar2(8)

,CONSTRAINT PK_TZFLYINSHDR PRIMARY KEY(COMP_NO, FLYINSHDR_ID)    );

 CREATE SEQUENCE SQAFLYINSHDR_ID START WITH 1000  NOMAXVALUE NOMINVALUE; 

COMMENT ON TABLE TZFLYINSHDR IS '(TZFLYINSHDR)비행검서결과HDR';
COMMENT ON COLUMN TZFLYINSHDR.COMP_NO IS '회사코드';
COMMENT ON COLUMN TZFLYINSHDR.FLYINSHDR_ID IS '비행검사HDR ID';
COMMENT ON COLUMN TZFLYINSHDR.INS_DATE IS '검사일';
COMMENT ON COLUMN TZFLYINSHDR.FLYINS_TYPE IS '시설ID';
COMMENT ON COLUMN TZFLYINSHDR.EQUIP_ID IS '시설ID';
COMMENT ON COLUMN TZFLYINSHDR.REMARK IS '프로그램실행 일자';
COMMENT ON COLUMN TZFLYINSHDR.CRT_BY IS '입력자';
COMMENT ON COLUMN TZFLYINSHDR.CRT_DATE IS '입력일';
COMMENT ON COLUMN TZFLYINSHDR.UPD_BY IS '수정자';
COMMENT ON COLUMN TZFLYINSHDR.UPD_DATE IS '수정일';

 INSERT INTO TATABLE(TABLE_ID, TABLE_NAME, CREDATE,DESCRIPTION, REMARK, IS_USE, IS_SYSTEM) VALUES(SQATABLE_ID.NEXTVAL, 'TZFLYINSHDR',TO_CHAR(SYSDATE,'YYYYMMDD'),'비행검서결과HDR','비행검사결과HDR','Y','Y'); 

 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSHDR'),'TZFLYINSHDR', 'COMP_NO','회사코드','varchar2','6','1','','','','','','',to_char(sysdate,'yyyymmdd')); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSHDR'),'TZFLYINSHDR', 'FLYINSHDR_ID','비행검사HDR ID','number','18','2','','Y','','','Sequence','',to_char(sysdate,'yyyymmdd')); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSHDR'),'TZFLYINSHDR', 'INS_DATE','검사일','varchar2','8','3','','','','','','',to_char(sysdate,'yyyymmdd')); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSHDR'),'TZFLYINSHDR', 'FLYINS_TYPE','시설ID','varchar2','20','4','','','TACDUSRD','CDUSRD_NO','','',to_char(sysdate,'yyyymmdd')); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSHDR'),'TZFLYINSHDR', 'EQUIP_ID','시설ID','varchar2','20','5','','','TAEQUIPMENT','EQUIP_ID','','',to_char(sysdate,'yyyymmdd')); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSHDR'),'TZFLYINSHDR', 'REMARK','프로그램실행 일자','varchar2','512','6','','','','','','',to_char(sysdate,'yyyymmdd')); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSHDR'),'TZFLYINSHDR', 'CRT_BY','입력자','varchar2','20','7','','','TAEMP','EMP_ID','','',to_char(sysdate,'yyyymmdd')); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSHDR'),'TZFLYINSHDR', 'CRT_DATE','입력일','varchar2','8','8','','','','','','',to_char(sysdate,'yyyymmdd')); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSHDR'),'TZFLYINSHDR', 'UPD_BY','수정자','varchar2','20','9','','','TAEMP','EMP_ID','','',to_char(sysdate,'yyyymmdd')); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSHDR'),'TZFLYINSHDR', 'UPD_DATE','수정일','varchar2','8','10','','','','','','',to_char(sysdate,'yyyymmdd')); 

CREATE TABLE TZFLYINSDTL (

COMP_NO varchar2(6)
,FLYINSDTL_ID number(18)
,FLYINSHDR_ID varchar2(8)
,FLYINS_POINT varchar2(20)
,EQUIP_ID varchar2(20)
,TX1 number(11,3)
,TX2 number(11,3)

,CONSTRAINT PK_TZFLYINSDTL PRIMARY KEY(COMP_NO, FLYINSDTL_ID)    );

 CREATE SEQUENCE SQAFLYINSDTL_ID START WITH 1000  NOMAXVALUE NOMINVALUE; 

COMMENT ON TABLE TZFLYINSDTL IS '(TZFLYINSDTL)비행검서결과DTL';

COMMENT ON COLUMN TZFLYINSDTL.COMP_NO IS '회사코드';
COMMENT ON COLUMN TZFLYINSDTL.FLYINSDTL_ID IS '비행검사DTL ID';
COMMENT ON COLUMN TZFLYINSDTL.FLYINSHDR_ID IS '비행검사HDR ID';
COMMENT ON COLUMN TZFLYINSDTL.FLYINS_POINT IS '점검항목';
COMMENT ON COLUMN TZFLYINSDTL.EQUIP_ID IS '시설ID';
COMMENT ON COLUMN TZFLYINSDTL.TX1 IS '프로그램실행 일자';
COMMENT ON COLUMN TZFLYINSDTL.TX2 IS '입력자';

 INSERT INTO TATABLE(TABLE_ID, TABLE_NAME, CREDATE,DESCRIPTION, REMARK, IS_USE, IS_SYSTEM) VALUES(SQATABLE_ID.NEXTVAL, 'TZFLYINSDTL',TO_CHAR(SYSDATE,'YYYYMMDD'),'비행검서결과DTL','비행검사결과DTL','Y','Y'); 

 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSDTL'),'TZFLYINSDTL', 'COMP_NO','회사코드','varchar2','6','1','','','','','','',to_char(sysdate,'yyyymmdd')); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSDTL'),'TZFLYINSDTL', 'FLYINSDTL_ID','비행검사DTL ID','number','18','2','','Y','','','Sequence','',to_char(sysdate,'yyyymmdd')); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSDTL'),'TZFLYINSDTL', 'FLYINSHDR_ID','비행검사HDR ID','varchar2','8','3','','','TZFLYINS_HDR','FLYINSHDR_ID','','',to_char(sysdate,'yyyymmdd')); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSDTL'),'TZFLYINSDTL', 'FLYINS_POINT','점검항목','varchar2','20','4','','','TACDUSRD','CDUSRD_NO','','',to_char(sysdate,'yyyymmdd')); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSDTL'),'TZFLYINSDTL', 'EQUIP_ID','시설ID','varchar2','20','5','','','','','','',to_char(sysdate,'yyyymmdd')); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSDTL'),'TZFLYINSDTL', 'TX1','프로그램실행 일자','number','11,3','6','','','','','','',to_char(sysdate,'yyyymmdd')); 
 INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TZFLYINSDTL'),'TZFLYINSDTL', 'TX2','입력자','number','11,3','7','','','','','','',to_char(sysdate,'yyyymmdd')); 

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1026','입력일',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','입력일'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1027','입력자',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','입력자'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1028','수정일',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','수정일'); 

UPDATE TAMENU SET menu_no = 'ZC100' ,p_menu_no ='ZC000' WHERE key_no = 'FLYINS' AND KEY_TYPE = 'MENU';

 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacFInsRsltInputList','비행검사결과입력 목록','비행검사결과입력 목록','Y','Y','ML','WEB','PAGE','kacFInsRsltInputList','Z180A137','DREAM','2.00','PAGE','kacFInsRsltInputList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacFInsRsltInputDetail','비행검사결과입력 상세','비행검사결과입력 상세','Y','Y','MD','WEB','PAGE','kacFInsRsltInputDetail','Z180A137','DREAM','2.00','PAGE','kacFInsRsltInputDetail',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'kacFInsRsltList','비행검사결과 목록','비행검사결과 목록','Y','Y','SL','WEB','PAGE','kacFInsRsltList','Z180A137','DREAM','2.00','PAGE','kacFInsRsltList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacFInsRsltInputList','비행검사결과입력 목록',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','비행검사결과입력 목록'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacFInsRsltInputDetail','비행검사결과입력 상세',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','비행검사결과입력 상세'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','kacFInsRsltList','비행검사결과 목록',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','비행검사결과 목록'); 

 insert into tamenu(menu_id, menu_no,description, menu_lvl, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  values(sqamenu_id.nextval, 'Z180A137','비행검사결과입력','3','ZC100',nvl((select page_id from tapage where file_name='kacFInsRsltInputList'),0),'kacFInsRsltInputList','80','','N','MENU','kacFInsRsltInputList','MENU','kacFInsRsltInputList','Y','WEB','SITE','1.00',''); 
 update tamenu set description = '비행검사결과입력' ,p_menu_id = nvl((select menu_id from tamenu where menu_no = 'ZC100'),0) ,p_menu_no = 'ZC100' ,menu_lvl = '3' ,page_id =  (select page_id from tapage where file_name = 'kacFInsRsltInputList') ,file_name = 'kacFInsRsltInputList' ,ord_no = '080' ,param = '' ,is_system = 'N' ,key_type ='MENU' ,key_no ='kacFInsRsltInputList' ,basic_key_type ='MENU'  ,basic_key_no = 'kacFInsRsltInputList' ,is_use ='Y' ,service_type ='WEB' ,site_type ='SITE' ,version_info =  '1.00' ,remark ='' where menu_no ='Z180A137'; 
 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MENU','kacFInsRsltInputList','비행검사결과입력',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','비행검사결과입력'); 


-- tabpage
INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from tapage where file_name='kacFInsRsltInputList') ,  (select page_id from tapage where file_name='kacFInsRsltInputDetail') ,  '110',  'Y',  'TAB',  'kacFInsRsltInputDetail',  'kacFInsRsltInputList',  'kacFInsRsltInputDetail',  'DREAM',  '2.00',  'TAB',  'kacFInsRsltInputDetail', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));
INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (select page_id from tapage where file_name='kacFInsRsltInputDetail') ,  (select page_id from tapage where file_name='kacFInsRsltList') ,  '110',  'Y',  'TAB',  'kacFInsRsltList',  'kacFInsRsltInputDetail',  'kacFInsRsltList',  'DREAM',  '2.00',  'TAB',  'kacFInsRsltList', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacFInsRsltInputDetail','비행검사결과입력 상세',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','비행검사결과입력 상세'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','TAB','kacFInsRsltList','비행검사결과 목록',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','비행검사결과 목록'); 

insert into tabutton(button_id, button_no, description, is_use, ord_no,service_type, site_type, version_info, cre_date, upd_date) values(sqabutton_id.nextval,'EDIT','Edit','Y','110','WEB','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','BUTTON','EDIT','Edit',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','Edit'); 

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacFInsRsltInputList') ,   (select button_id from tabutton where button_no = 'SEARCH') , 'FILTER', '110', 'Y', 'N', 'Y', 'N', 'SEARCH', 'BUTTON', 'kacFInsRsltInputList', 'SEARCH', 'DREAM', '2.00', 'BUTTON', 'SEARCH',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacFInsRsltInputList') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'FILTER', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacFInsRsltInputList', 'COLSETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacFInsRsltInputList') ,   (select button_id from tabutton where button_no = 'CREATE') , 'LIST', '110', 'Y', 'N', 'Y', 'N', 'CREATE', 'BUTTON', 'kacFInsRsltInputList', 'CREATE', 'DREAM', '2.00', 'BUTTON', 'CREATE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacFInsRsltInputList') ,   (select button_id from tabutton where button_no = 'DELETE') , 'LIST', '120', 'Y', 'N', 'Y', 'N', 'DELETE', 'BUTTON', 'kacFInsRsltInputList', 'DELETE', 'DREAM', '2.00', 'BUTTON', 'DELETE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacFInsRsltInputList') ,   (select button_id from tabutton where button_no = 'SETTING') , 'LIST', '130', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacFInsRsltInputList', 'SETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacFInsRsltInputDetail') ,   (select button_id from tabutton where button_no = 'SAVE') , 'DETAIL', '110', 'Y', 'N', 'Y', 'N', 'SAVE', 'BUTTON', 'kacFInsRsltInputDetail', 'SAVE', 'DREAM', '2.00', 'BUTTON', 'SAVE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacFInsRsltInputDetail') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'DETAIL', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacFInsRsltInputDetail', 'COLSETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacFInsRsltList') ,   (select button_id from tabutton where button_no = 'EDIT') , 'LIST', '110', 'Y', 'N', 'Y', 'N', 'EDIT', 'BUTTON', 'kacFInsRsltList', 'EDIT', 'DREAM', '2.00', 'BUTTON', 'EDIT',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date, remark) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacFInsRsltList') ,   (select button_id from tabutton where button_no = 'EDITCNCL') , 'LIST', '120', 'Y', 'N', 'Y', 'N', 'Z180.1008', 'BUTTON', 'kacFInsRsltList', 'EDITCNCL', 'DREAM', '2.00', 'BUTTON', 'Z180.1008',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'), '취소');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacFInsRsltList') ,   (select button_id from tabutton where button_no = 'SAVE') , 'LIST', '120', 'Y', 'N', 'Y', 'N', 'SAVE', 'BUTTON', 'kacFInsRsltList', 'SAVE', 'DREAM', '2.00', 'BUTTON', 'SAVE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'kacFInsRsltList') ,   (select button_id from tabutton where button_no = 'SETTING') , 'LIST', '130', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'kacFInsRsltList', 'SETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacFInsRsltInputList') , 'kacFInsRsltInputListDTO.filterStartDate', '검사일자', 'N', '110', 'Y', 'LABEL', 'calDate', 'N',   'N',  'kacFInsRsltInputList',  'N',  'DREAM',  '2.00',  'LABEL',  'calDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacFInsRsltInputList') , 'kacFInsRsltInputListDTO.filterFlyinsTypeDesc', '검사구분', 'N', '120', 'Y', 'LABEL', 'calType', 'N',   'N',  'kacFInsRsltInputList',  'N',  'DREAM',  '2.00',  'LABEL',  'calType', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacFInsRsltInputList') , 'kacFInsRsltInputListDTO.filterEquipDesc', '시설', 'N', '130', 'Y', 'LABEL', 'equipment', 'N',   'N',  'kacFInsRsltInputList',  'N',  'DREAM',  '2.00',  'LABEL',  'equipment', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacFInsRsltInputDetail') , 'kacFInsRsltInputDetailDTO.insDate', '검사일', 'N', '110', 'Y', 'LABEL', 'calDate', 'Y',   'N',  'kacFInsRsltInputDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'calDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacFInsRsltInputDetail') , 'kacFInsRsltInputDetailDTO.flyinsTypeDesc', '검사구분', 'N', '120', 'Y', 'LABEL', 'calType', 'Y',   'N',  'kacFInsRsltInputDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'calType', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacFInsRsltInputDetail') , 'kacFInsRsltInputDetailDTO.itemNoDesc', '시설', 'N', '130', 'Y', 'LABEL', 'equipment', 'Y',   'N',  'kacFInsRsltInputDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'equipment', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacFInsRsltInputDetail') , 'kacFInsRsltInputDetailDTO.remark', '비고', 'N', '140', 'Y', 'LABEL', 'remark', 'N',   'N',  'kacFInsRsltInputDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'remark', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacFInsRsltInputDetail') , 'kacFInsRsltInputDetailDTO.crtBydesc', '입력자', 'N', '150', 'Y', 'LABEL', 'Z180.1027', 'N',   'Y',  'kacFInsRsltInputDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'Z180.1027', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacFInsRsltInputDetail') , 'kacFInsRsltInputDetailDTO.crtDate', '입력일', 'N', '160', 'Y', 'LABEL', 'Z180.1026', 'N',   'Y',  'kacFInsRsltInputDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'Z180.1026', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacFInsRsltInputDetail') , 'kacFInsRsltInputDetailDTO.updByDesc', '수정자', 'N', '170', 'Y', 'LABEL', 'Z180.1012', 'N',   'Y',  'kacFInsRsltInputDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'Z180.1012', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacFInsRsltInputDetail') , 'kacFInsRsltInputDetailDTO.updDate', '수정일', 'N', '180', 'Y', 'LABEL', 'Z180.1028', 'N',   'Y',  'kacFInsRsltInputDetail',  'Y',  'DREAM',  '2.00',  'LABEL',  'Z180.1028', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

 insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacFInsRsltInputList') ,'gridbox', (select description from tapage where file_name = 'kacFInsRsltInputList') ,'8','kacFInsRsltInputList','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacFInsRsltInputList')   and grid_obj_id = 'gridbox' ),'ISDELCHECK','110','ISDELCHECK','60','ch','center','na','false','LABEL','N','선택','kacFInsRsltInputList','gridbox','','','DREAM','2.00','LABEL','ISDELCHECK',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacFInsRsltInputList')   and grid_obj_id = 'gridbox' ),'SEQNO','120','seqNo','60','cntr','center','na','false','LABEL','N','순번','kacFInsRsltInputList','gridbox','','','DREAM','2.00','LABEL','seqNo',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacFInsRsltInputList')   and grid_obj_id = 'gridbox' ),'insDate','130','calDate','100','datero','center','str','false','LABEL','N','검사일자','kacFInsRsltInputList','gridbox','TZFLYINSHDR','INS_DATE','DREAM','2.00','LABEL','calDate',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacFInsRsltInputList')   and grid_obj_id = 'gridbox' ),'flyinsTypeDesc','140','calType','100','ro','center','str','false','LABEL','N','검사구분','kacFInsRsltInputList','gridbox','TZFLYINSHDR','FLYINS_TYPE','DREAM','2.00','LABEL','calType',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacFInsRsltInputList')   and grid_obj_id = 'gridbox' ),'itemNoDesc','150','equipment','100','ro','left','str','false','LABEL','N','시설','kacFInsRsltInputList','gridbox','TAEQUIPMENT','ITEM_NO/DESCRIPTION','DREAM','2.00','LABEL','equipment',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacFInsRsltInputList')   and grid_obj_id = 'gridbox' ),'eqLocDesc','160','eqLocDesc','200','ro','left','str','false','LABEL','N','시설위치','kacFInsRsltInputList','gridbox','TAEQLOC','FULL_DESC','DREAM','2.00','LABEL','eqLocDesc',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacFInsRsltInputList')   and grid_obj_id = 'gridbox' ),'remark','170','remark','200','ro','left','str','false','LABEL','N','비고','kacFInsRsltInputList','gridbox','TZFLYINSHDR','REMARK','DREAM','2.00','LABEL','remark',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacFInsRsltInputList')   and grid_obj_id = 'gridbox' ),'crtByDesc','180','Z180.1027','100','ro','center','str','false','LABEL','N','입력자','kacFInsRsltInputList','gridbox','TZFLYINSHDR','CRT_BY','DREAM','2.00','LABEL','Z180.1027',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacFInsRsltInputList')   and grid_obj_id = 'gridbox' ),'crtDate','190','Z180.1026','100','datero','center','str','false','LABEL','N','입력일','kacFInsRsltInputList','gridbox','TZFLYINSHDR','CRT_DATE','DREAM','2.00','LABEL','Z180.1026',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacFInsRsltInputList')   and grid_obj_id = 'gridbox' ),'flyinshdrId','0','','0','ro','left','str','true','LABEL','Y','','kacFInsRsltInputList','gridbox','TZFLYINSHDR','FLYINSHDR_ID','DREAM','2.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 

 insert into tapggrid(pggrid_id,page_id,grid_obj_id,description,height,file_name,site_type,version_info,cre_date,upd_date) values( sqapggrid_id.nextval, (select page_id from tapage where file_name='kacFInsRsltList') ,'gridbox', (select description from tapage where file_name = 'kacFInsRsltList') ,'8','kacFInsRsltList','DREAM','2.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 

insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacFInsRsltList')   and grid_obj_id = 'gridbox' ),'flyinsPointDesc','110','checkPoint','200','ro','left','str','false','LABEL','N','점검항목','kacFInsRsltList','gridbox','TZFLYINSDTL','FLYINS_POINT','DREAM','2.00','LABEL','checkPoint',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacFInsRsltList')   and grid_obj_id = 'gridbox' ),'flyinsPointRemark','120','Z180.1031','150','ro','left','str','false','LABEL','N','표준치 및 허용치','kacFInsRsltList','gridbox','TZFLYINSDTL','FLYINS_POINT','DREAM','2.00','LABEL','Z180.1031',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacFInsRsltList')   and grid_obj_id = 'gridbox' ),'tx1','130','Z180.1029','100','numro','left','str','false','LABEL','N','TX1','kacFInsRsltList','gridbox','TZFLYINSDTL','TX1','DREAM','2.00','LABEL','Z180.1029',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacFInsRsltList')   and grid_obj_id = 'gridbox' ),'tx2','140','Z180.1030','100','numro','left','str','false','LABEL','N','TX2','kacFInsRsltList','gridbox','TZFLYINSDTL','TX2','DREAM','2.00','LABEL','Z180.1030',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' ); 
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacFInsRsltList')   and grid_obj_id = 'gridbox' ),'flyinsdtlId','150','','0','ro','left','str','true','LABEL','Y','','kacFInsRsltList','gridbox','TZFLYINSDTL','FLYINSDTL_ID','DREAM','2.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' ); 

 insert into tacdusrm(comp_no, cdusrm_id, dir_type, description, remark, is_use) select comp_no, sqacdusrm_id.nextval, 'FLYINS_TYPE','비햄검사결과','비행검사결과입력 종류','Y'  from tacomp where is_use = 'Y' ; 
 insert into tacdusrm(comp_no, cdusrm_id, dir_type, description, remark, is_use) select comp_no, sqacdusrm_id.nextval, 'GP','활공각 제공 시설(GP) 검사','활공각 제공 시설(GLIDE PARH) 검사','Y'  from tacomp where is_use = 'Y' ; 
 insert into tacdusrm(comp_no, cdusrm_id, dir_type, description, remark, is_use) select comp_no, sqacdusrm_id.nextval, 'LOC','방위각제공 시설(LOC) 검사','방위각제공 시설(LOCALLIZER) 검사','Y'  from tacomp where is_use = 'Y' ; 
 insert into tacdusrm(comp_no, cdusrm_id, dir_type, description, remark, is_use) select comp_no, sqacdusrm_id.nextval, 'TACAN','전술항행 표지 시설(TACAN) 검사','전술항행 표지 시설(TACAN) 검사','Y'  from tacomp where is_use = 'Y' ; 
 insert into tacdusrm(comp_no, cdusrm_id, dir_type, description, remark, is_use) select comp_no, sqacdusrm_id.nextval, 'VOR','전 방향 표지 시설(VOR) 검사','전 방향 표지 시설(VHF OMNI-DIRECTION RNAGE) 검사','Y'  from tacomp where is_use = 'Y' ; 

insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id, 'LOC','방위각 제공 시설(LOCALLIZER) 검사', '', '10', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'FLYINS_TYPE'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP','활공각 제공 시설(GLIDE PARH) 검사', '', '20', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'FLYINS_TYPE'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'VOR','전 방향 표지 시설(VHF OMNI-DIRECTION RNAGE) 검사', '', '30', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'FLYINS_TYPE'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'TACAN','전술항행 표지 시설 검사', '', '40', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'FLYINS_TYPE'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP010','NORMAL-MODULATION', '80%±5%', '10', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP020','NORMAL-ANGLE', '3°±0.225°', '20', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP030','NORMAL-WIDTH', '0.7°±0.2°', '30', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP040','NORMAL-STRUCTURE BELOW PATH ', '≥0.3Θ', '40', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP050','NORMAL-PATH STRUCTURE Z-1', '0 ± 30uA', '50', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP060','NORMAL-PATH STRUCTURE Z-2 ', '0 ± 30uA-> ± 20uA', '60', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP070','NORMAL-PATH STRUCTURE Z-3', '0 ± 20uA', '70', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP080','NORMAL-SYMMETRY', '42%~58%', '80', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP090','MONITOR-DEPHASE(ADVANCE 10°)-ANGLE', '3°±0.225°', '90', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP100','MONITOR-DEPHASE(ADVANCE 10°)-WIDTH', '0.7°±0.2°', '100', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP110','MONITOR-DEPHASE(ADVANCE 10°)-STRUCTURE BELOW PATH', '≥0.3Θ', '110', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP120','MONITOR-DEPHASE(ADVANCE 10°)-SYMMETRY ', '42%~58%', '120', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP130','MONITOR-DEPHASE(RETARD 10°)-ANGLE', '3°±0.225°', '130', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP140','MONITOR-DEPHASE(RETARD 10°)-WIDTH', '0.7°±0.2°', '140', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP150','MONITOR-DEPHASE(RETARD 10°)-STRUCTURE BELOW PATH', '≥0.3Θ', '150', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP160','MONITOR-DEPHASE(RETARD 10°)-SYMMETRY', '42%~58%', '160', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP170','MONITOR-UPPER ANT-ANGLE', '3°±0.225°', '170', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP180','MONITOR-UPPER ANT-IDTH', '0.7°±0.2°', '180', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP190','MONITOR-UPPER ANT-STRUCTURE BELOW PATH', '≥0.3Θ', '190', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP200','MONITOR-UPPER ANT-SYMMETRY ', '42%~58%', '200', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP210','MONITOR-CRS WIDE-ANGLE', '3°±0.225°', '210', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP220','MONITOR-CRS WIDE-WIDTH', '0.7°±0.2°', '220', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP230','MONITOR-CRS WIDE-STRUCTURE BELOW PATH ', '≥0.3Θ', '230', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'GP240','MONITOR-CRS WIDE-SYMMETRY ', '42%~58%', '240', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'GP'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'LOC010','NORMAL-MODULATION', '40 ± 4%', '10', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'LOC'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'LOC020','NORMAL-COURSE WIDTH', '3.5°±0.59°', '20', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'LOC'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'LOC030','NORMAL-CLEARANCE 150', '150uA이상', '30', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'LOC'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'LOC040','NORMAL-CLEARANCE 90', '150uA이상', '40', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'LOC'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'LOC050','NORMAL- COURSE STRUCTURE Z-1', '0 ± 30uA', '50', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'LOC'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'LOC060','NORMAL- COURSE STRUCTURE Z-2', '0 ± 30uA -> ± 5uA', '60', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'LOC'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'LOC070','NORMAL-COURSE STRUCTURE Z-3', '0 ± 5uA', '70', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'LOC'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'LOC080','NORMAL-COURSE STRUCTURE Z-4', '0 ± 5uA', '80', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'LOC'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'LOC090','NORMAL-COURSE STRUCTURE Z-5', '0 ± 5uA', '90', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'LOC'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'LOC100','NORMAL-SYMMETRY', '45 ～ 55 %', '100', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'LOC'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'LOC110','NORMAL-ALIGNMENT', '0 ± 11uA', '110', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'LOC'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'LOC120','MONITOR-WIDTH', '≤4.09°', '120', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'LOC'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'LOC130','MONITOR-CLEARANCE 150', '135uA이상', '130', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'LOC'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'LOC140','MONITOR-CLEARANCE 90 ', '135uA이상', '140', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'LOC'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'TACAN010','ROUGHNESS AND SCALLOPING', '±3.0°이내', '10', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'TACAN'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'TACAN020','BENDS', '±3.5°이내', '20', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'TACAN'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'TACAN030','ALIGNMENT ERROR', '±2.0°이내', '30', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'TACAN'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'TACAN040','SIGNAL STRENGTH ', '-80dBm 이상', '40', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'TACAN'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'TACAN050','ALIGNMENT ORBITAL ERROR SPREAD', '±1.0°이내', '50', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'TACAN'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'VOR010','ROUGHNESS AND SCALLOPING전 방향 표지 시설(VOR) 검사', '±3.0°이내', '10', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'VOR'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'VOR020','BENDS', '±3.5°이내', '20', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'VOR'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'VOR030','ALIGNMENT ERROR', '±2.0°이내', '30', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'VOR'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'VOR040','SIGNAL STRENGTH', '5μV 또는 -93dBm 이상', '40', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'VOR'; 
insert into tacdusrd(comp_no, cdusrd_id, cdusrm_id, cdusrd_no, description, remark, ord_no, is_use, p_cdusrd_id)  select comp_no, sqacdusrd_id.nextval, cdusrm_id,'VOR050','ALIGNMENT ORBITAL ERROR SPREAD', '±1.0°이내', '50', 'Y',0  from tacdusrm where comp_no in ( select comp_no from tacomp where is_use = 'Y' ) and dir_type = 'VOR'; 

 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MESSAGE','Z180.316','수정모드입니다.',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','수정모드입니다.'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MESSAGE','Z180.317','수정을 취소하였습니다.',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','수정을 취소하였습니다.'); 

/* 2024-12-04 / #7070 / 한규능 스크립트 끝 */

/* 2024-12-04 / #7070 비행검사결과추이그래프/ 김훈진 스크립트 시작 */

-----화면
 insert into tapage(page_id, file_name, description, remark, is_use, is_chkauth, page_type, service_type, key_type, key_no, menu_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) values(sqapage_id.nextval, 'flightInsResTrendGraphList','비행검사결과추이그래프','비행검사결과추이그래프','Y','N','ML','WEB','PAGE','flightInsResTrendGraphList','Z180A138','DREAM','2.00','PAGE','flightInsResTrendGraphList',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss')); 


insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','PAGE','flightInsResTrendGraphList','비행검사결과추이그래프',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','비행검사결과추이그래프'); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','PAGE','flightInsResTrendGraphList','flightInsResTrendGraphList',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','flightInsResTrendGraphList'); 

-----화면별 버튼
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'flightInsResTrendGraphList') ,   (select button_id from tabutton where button_no = 'SEARCH') , 'FILTER', '110', 'Y', 'N', 'Y', 'N', 'SEARCH', 'BUTTON', 'flightInsResTrendGraphList', 'SEARCH', 'DREAM', '2.00', 'BUTTON', 'SEARCH',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'flightInsResTrendGraphList') ,   (select button_id from tabutton where button_no = 'COLSETTING') , 'FILTER', '120', 'Y', 'N', 'Y', 'N', 'SETTING', 'BUTTON', 'flightInsResTrendGraphList', 'COLSETTING', 'DREAM', '2.00', 'BUTTON', 'SETTING',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

-----화면별 필드
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='flightInsResTrendGraphList') , 'flightInsResTrendGraphDTO.filterInsFromDate', '검사일자', 'N', '110', 'Y', 'LABEL', 'calDate', 'Y',   'N',  'flightInsResTrendGraphList',  'N',  'DREAM',  '2.00',  'LABEL',  'calDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='flightInsResTrendGraphList') , 'flightInsResTrendGraphDTO.filterFlyinsTypeDesc', '검사구분', 'N', '130', 'Y', 'LABEL', 'calType', 'Y',   'N',  'flightInsResTrendGraphList',  'N',  'DREAM',  '2.00',  'LABEL',  'calType', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='flightInsResTrendGraphList') , 'flightInsResTrendGraphDTO.filterEquipDesc', '시설', 'N', '150', 'Y', 'LABEL', 'equipment', 'Y',   'N',  'flightInsResTrendGraphList',  'N',  'DREAM',  '2.00',  'LABEL',  'equipment', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='flightInsResTrendGraphList') , 'flightInsResTrendGraphDTO.filterFlyinsPointDesc', '점검항목', 'N', '170', 'Y', 'LABEL', 'checkPoint', 'Y',   'N',  'flightInsResTrendGraphList',  'N',  'DREAM',  '2.00',  'LABEL',  'checkPoint', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));



-----메뉴추가 Z180A138 flightInsResTrendGraphList
 insert into tamenu(menu_id, menu_no,description, menu_lvl, p_menu_no, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)  values(sqamenu_id.nextval, 'Z180A138','비행검사결과추이그래프','3','ZC100',nvl((select page_id from tapage where file_name='flightInsResTrendGraphList'),0),'flightInsResTrendGraphList','090','','N','MENU','Z180A138','MENU','Z180A138','Y','WEB','SITE','1.00',''); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MENU','Z180A138','비행검사결과추이그래프',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','비행검사결과추이그래프'); 
 insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'en','MENU','Z180A138','Flight Inspection Results Trend Graph',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','Flight Inspection Results Trend Graph'); 
 update tamenu set description = '비행검사결과추이그래프' ,p_menu_id = nvl((select menu_id from tamenu where menu_no = 'ZC100'),0) ,p_menu_no = 'ZC100' ,menu_lvl = '3' ,page_id =  (select page_id from tapage where file_name = 'flightInsResTrendGraphList') ,file_name = 'flightInsResTrendGraphList' ,ord_no = '090' ,param = '' ,is_system = 'N' ,key_type ='MENU' ,key_no ='Z180A138' ,basic_key_type ='MENU'  ,basic_key_no = 'Z180A138' ,is_use ='Y' ,service_type ='WEB' ,site_type ='SITE' ,version_info =  '1.00' ,remark ='' where menu_no ='Z180A138'; 

/* 2024-12-04 / #7070 비행검사결과추이그래프/ 김훈진 스크립트 끝 */

/* 2024-12-09 / #7118 / yj.jeong 스크립트 시작 */

update talang set key_name = '점검목록다운로드(계획)', basic_key_name = '점검목록다운로드(계획)',site_type = 'SITE', version_info = '1.00',  upd_date = to_char(sysdate,'yyyymmddhh24miss')  where lang = 'ko' and key_type =  'BUTTON' and key_no =  'PMCKLISTEXCEL' ;
UPDATE tabutton SET DESCRIPTION = '점검목록다운로드(계획)' WHERE BUTTON_NO = 'PMCKLISTEXCEL';
update TAPGBTN set remark = '점검목록다운로드(계획)', ord_no = '100' ,is_use = 'Y' ,is_chkauth = 'Y' ,key_type = 'BUTTON',key_no = 'PMCKLISTEXCEL', file_name = 'workPmiRInsList', button_no = 'PMCKLISTEXCEL'  ,version_info = '1.00',basic_key_type = 'BUTTON', basic_key_no = 'PMCKLISTEXCEL', upd_date= to_char(sysdate,'yyyymmddhh24miss') , SITE_TYPE='SITE' where page_id =   (select page_id from tapage where file_name = 'workPmiRInsList')   and button_id =   (select button_id from tabutton where button_no = 'PMCKLISTEXCEL')      and button_loc = 'LIST' ;
update TAPGBTN set remark = '점검목록다운로드(계획)', ord_no = '100' ,is_use = 'Y' ,is_chkauth = 'Y' ,key_type = 'BUTTON',key_no = 'PMCKLISTEXCEL', file_name = 'workPmiFuncInsList', button_no = 'PMCKLISTEXCEL'  ,version_info = '1.00',basic_key_type = 'BUTTON', basic_key_no = 'PMCKLISTEXCEL', upd_date= to_char(sysdate,'yyyymmddhh24miss') , SITE_TYPE='SITE' where page_id =   (select page_id from tapage where file_name = 'workPmiFuncInsList')   and button_id =   (select button_id from tabutton where button_no = 'PMCKLISTEXCEL')      and button_loc = 'LIST' ; 

insert into tabutton(button_id, button_no, description, is_use, ord_no,service_type, site_type, version_info, cre_date, upd_date) values(sqabutton_id.nextval,'PMCKRESULTEXCEL','점검목록다운로드(결과)','Y','100','WEB','SITE','1.00',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'));
Insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','BUTTON','PMCKRESULTEXCEL','점검목록다운로드(결과)',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','점검목록다운로드(결과)');  

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'workPmiRInsList') ,   (select button_id from tabutton where button_no = 'PMCKRESULTEXCEL') , 'LIST', '110', 'Y', 'Y', 'Y', 'N', 'PMCKRESULTEXCEL', 'BUTTON', 'workPmiRInsList', 'PMCKRESULTEXCEL', 'SITE', '1.00', 'BUTTON', 'PMCKRESULTEXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'workPmiFuncInsList') ,   (select button_id from tabutton where button_no = 'PMCKRESULTEXCEL') , 'LIST', '110', 'Y', 'Y', 'Y', 'N', 'PMCKRESULTEXCEL', 'BUTTON', 'workPmiFuncInsList', 'PMCKRESULTEXCEL', 'SITE', '1.00', 'BUTTON', 'PMCKRESULTEXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

/* 2024-12-09 / #7118 / yj.jeong 스크립트 끝 */
/** 2024-12-09 반영 공항공사 고도화*/
INSERT INTO tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,TYPE,align,SORT,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  VALUES( sqapggridcol_id.NEXTVAL , (SELECT pggrid_id FROM tapggrid WHERE page_id =  (SELECT page_id FROM tapage WHERE file_name='kacRptRinsEditList')   AND grid_obj_id = 'gridbox' ),'apprstatus','0','','100','ro','center','str','true','LABEL','N','결재상태','kacRptRinsEditList','gridbox','TACDSYSD','','DREAM','2.00','LABEL','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' );

/** 2025-03-19 사이버 보안 센터 보안조치**/
ALTER TABLE TAUSER ADD ACCESS_ADDRESS varchar2(20);
INSERT INTO talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','MESSAGE','Z180.318','접근 불가한 위치입니다.',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','접근 불가한 위치입니다.'); 
 
CREATE TABLE TAUSERACCESSADDRESS(    
COMP_NO varchar2(6) not null     
,USERACCESSADDRESS_ID number(18) not null          
,ACCESSADDRESS varchar2(200) 
,USER_NO varchar2(200)
,CONSTRAINT PK_TAUSERACCESSADDRESS PRIMARY KEY(COMP_NO, USERACCESSADDRESS_ID)    );

 CREATE SEQUENCE SQAUSERACCESSADDRESS_ID START WITH 1000  NOMAXVALUE NOMINVALUE; 

COMMENT ON TABLE TAUSERACCESSADDRESS IS '접근권한통제 IP 테이블';
COMMENT ON COLUMN TAUSERACCESSADDRESS.COMP_NO IS '회사코드';
COMMENT ON COLUMN TAUSERACCESSADDRESS.USERACCESSADDRESS_ID IS '접근권한통제 IP 테이블 ID';
COMMENT ON COLUMN TAUSERACCESSADDRESS.ACCESSADDRESS IS '접근 가능 IP';
COMMENT ON COLUMN TAUSERACCESSADDRESS.USER_NO IS '사번';

INSERT INTO TAUSERACCESSADDRESS(COMP_NO
,USERACCESSADDRESS_ID           
,ACCESSADDRESS 
,USER_NO 
)
SELECT 
comp_no,
SQAUSERACCESSADDRESS_ID.NEXTVAL
, '172.25.64.134'
,user_No
FROM tauser 
WHERE usrgrp_id IN(27);
 
ALTER TABLE tauser DROP COLUMN access_address;
/** 2025-04-08 반영 공항공사 고도화*/
ALTER TABLE TASTWRKLST ADD  equip_id number(18);
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.NEXTVAL,  (SELECT page_id FROM tapage WHERE file_name='maEqMachMstrDetail') , 'maEqMstrDetailDTO.manualTitle', '유지보수교범 제목', 'N', '146', 'Y', 'LABEL', 'manualTitle', 'N',   'N',  'maEqMachMstrDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'manualTitle', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.NEXTVAL,  (SELECT page_id FROM tapage WHERE file_name='maEqMachMstrDetail') , 'maEqMstrDetailDTO.manualInitDate', '발간일자', 'N', '147', 'Y', 'LABEL', 'manualInitDate', 'N',   'N',  'maEqMachMstrDetail',  'N',  'DREAM',  '2.00',  'LABEL',  'manualInitDate', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

/* 2025-04-29/ 김영석 스크립트 시작 */

UPDATE TACONFIG SET VALUE$ = '2.023' WHERE name = 'ANDROID_VERSION_CODE';

/* 2025-04-29/ 김영석 스크립트 끝 */
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacMgrExcelDownloadList') , 'kacMgrExcelDownloadDTO.filterDeptDesc', '부서명', 'N', '140', 'Y', 'LABEL', 'deptDesc', 'N',   'N',  'kacMgrExcelDownloadList',  'N',  'DREAM',  '2.00',  'LABEL',  'deptDesc', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

/* 2025-05-06/ 운영 반영 */

CREATE INDEX idx_TAPMINSDLIST_ANDROID_COUNT ON TAPMINSDLIST(comp_no,IS_DELETED);
CREATE INDEX idx_TAPMINSLIST_ANDROID_COUNT ON TAPMINSLIST(comp_no,IS_DELETED);
INSERT INTO TAPGPAGE (pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, file_name, c_file_name, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM tapage WHERE file_name='appReadyList') ,  (SELECT page_id FROM tapage WHERE file_name='kacRptRinsEditRptDetail') ,  '100',  'Y',  'TAB',  'kacRptRinsEditRptDetail',  'appReadyList',  'kacRptRinsEditRptDetail',  'DREAM',  '2.00',  'TAB',  'kacRptRinsEditRptDetail', to_char(sysdate, 'yyyymmddhh24miss'), to_char(sysdate, 'yyyymmddhh24miss'));

/** 2024-07-02 공항공사(kac) 고객사-운영 반영 */

/** 2025-07-08 jwchoi_0136 최지원 */
update talang set USE_WEB = 'Y' where key_type = 'MESSAGE' and key_no = 'MSG035';

/** 2025-07-09 공항공사(kac) 고객사-운영 반영 */

/** 2025-07-22 jwchoi_0173 최지원 */
-- 시스템 코드 ‘없음’ 추가
insert into tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no)  values(sqacdsysd_id.nextval, (select cdsysm_id from tacdsysm where list_type = 'PM_POINT_RSLT_STATUS') , 'PM_POINT_RSLT_STATUS','NA','없음[None]','910','Y','없음','','','','CODESET' ,'PM_POINT_RSLT_STATUS.NA',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss') ,'SITE','1.00','CODESET' ,'Y' );
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','PM_POINT_RSLT_STATUS.NA','없음[None]',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','없음[None]');

-- 표준값 맞는지 확인
select * from talang where key_no = 'asfStdValue';
-- TAPGFIELD 라벨 변경
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='115',key_type='LABEL',key_no='checkBasisVal',site_type='DREAM',basic_key_type='LABEL',basic_key_no='checkBasisVal' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='maPmMstrPointDetail')  and field_id = 'maPmMstrPointDetailDTO.fitBasis';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='145',key_type='LABEL',key_no='asfStdValue',site_type='DREAM',basic_key_type='LABEL',basic_key_no='asfStdValue' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='maPmMstrPointDetail')  and field_id = 'maPmMstrPointDetailDTO.checkBasisVal';
-- TAPGGRIDCOL 라벨 변경
update tapggridcol set ord_no ='100' , key_type = 'LABEL', key_no ='asfStdValue' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='asfStdValue', width='60' ,type='ro' ,align='center' ,sort='' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='표준값' ,file_name='maPmMstrPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maPmMstrPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'CHECKBASISVAL' ;
update tapggridcol set ord_no ='70' , key_type = 'LABEL', key_no ='checkBasisVal' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='checkBasisVal', width='80' ,type='ro' ,align='center' ,sort='' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='표준치' ,file_name='maPmMstrPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maPmMstrPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'FITBASIS' ;

/** 2025-07-31 공항공사(kac) 고객사-운영 반영 */
/** 2025-08-05 공항공사(kac) 고객사-운영 반영 */

/** 2025-08-06 hotfix 최지원 */
-- 1년주기 ADD_MONTHS 오타 수정
-- 기존 프로시저
/*
create PROCEDURE SP_PM_MAKE_SCHEDPMI_TIME(
     v_comp_no     IN varchar2          
    ,v_pm_id       IN number
    ,v_target_date IN varchar2   -- 이 일자까지를 목표로 예방작업일정을 생성함.  
) IS
    v_count                   number(4);   
    v_del_start_date      varchar2(8);  -- 기존작업을 삭제할 시작 일자 변
    v_last_sch_date       varchar2(8);  -- 일정이 생성된 마지막 일자를 기준으로 다음일정을 생성할 일자..
    v_next_sch_date      varchar2(8);
    v_to_day                 varchar2(8);  -- 오늘
    v_sched_count         number(4);
    
    CURSOR c_pm IS
            SELECT
                 A.pm_id
                ,A.CYCLE
                ,A.period_type 
                ,b.last_sch_date    -- 다음일정 예정일[주말보정전]
                ,b.equip_id
                ,NVL(A.work_number,1) AS work_number
                ,A.wrkcallist_id
                ,B.PMEQUIP_ID
                ,A.week_nd
                ,A.dow
                ,A.pm_no
            FROM TAPMLST A, TAPMEQUIP B
            WHERE 1=1
                AND A.COMP_NO = B.COMP_NO
                AND A.PM_ID = B.PM_ID
                AND A.comp_no = v_comp_no
                AND A.pm_id     = v_pm_id
                AND A.is_active = 'Y'
                AND A.is_last_version = 'Y'
                AND B.last_sch_date <= v_target_date
        ;
  
BEGIN

    --v_to_day := '20181226';
    v_to_day := TO_CHAR(SYSDATE,'yyyymmdd');
    -- IS_USE_WORK_CALENDAR 값은 사용하지 않음.
     
    
    FOR c1 IN c_pm LOOP
    
                -- 스케쥴을 시작하기로 한 날짜 이후에 점검결과가 완료되었는지 확인.
                -- 발행된건이 있으면 그 건의 날짜를 시작날짜로 지정하여 스케쥴을 생성함.
                SELECT COUNT(*)
                INTO v_count
                FROM TAPMINSSCHED
                WHERE comp_no = v_comp_no
                    AND pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no)
                    AND pmequip_id IN (SELECT pmequip_id FROM TAPMEQUIP WHERE pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no))
                    AND pmsched_status IN ('C') -- work order가 완료되었는지 확인.
                    AND plan_init_date >= c1.last_sch_date  -- 스케쥴을 시작하기로 한 날짜 이후에 점검결과가 완료되었는지 확인.
                ;
                
                IF v_count > 0 THEN 
                        -- 오늘부터 스케쥴시작 날짜 이전까지의  완료되지 않는 스케쥴,설비,점검결과를 삭제해야 함. 
                        SELECT NVL(MAX(plan_init_date),c1.last_sch_date)
                        INTO v_last_sch_date  -- 이 날짜가 스케쥴을 시작할 날짜임.
                        FROM TAPMINSSCHED
                        WHERE comp_no = v_comp_no
                            AND pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no)
                            AND pmequip_id IN (SELECT pmequip_id FROM TAPMEQUIP WHERE pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no))
                            AND pmsched_status IN ('C') -- work order가 완료된 상태
                            AND plan_init_date >= c1.last_sch_date
                        ;
                        
                        -- 스케쥴 시작할 날짜가 오늘보다 큰지 비교해서 기존에 생성된 작업중에 완료안된 작업을 삭제함.
                        -- 미 작업이라고 하더라도 오늘일자 이후에 데이타만 삭제함. 오늘이전 데이타는 삭제하지 않음.
                        -----------------------------------------------------------------------------------------------------------------------------------------------
                        IF v_to_day > v_last_sch_date THEN
                            v_del_start_date := v_to_day;
                        ELSE
                            v_del_start_date := v_last_sch_date;
                        END IF;
                        
                        -- 작업이 완료되지 않은 점검설비를 삭제함. 
                        SP_PM_MAKE_SCHEDPMI_DELETE(v_comp_no , c1.pm_id, c1.pmequip_id, v_del_start_date);
                       -----------------------------------------------------------------------------------------------------------------------------------------------
                       
                       -- 예방작업을 완료한 최종일자를 확인했으므로 그 다음 일정을 언제 생성해야 할지를 알아냄.
                       SELECT    
                            CASE 
                                 WHEN c1.period_type = 'D' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (c1.CYCLE * 1 ),'yyyymmdd')
                                 WHEN c1.period_type = 'W' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (7 * c1.CYCLE * 1 ),'yyyymmdd') 
                                 WHEN c1.period_type = 'M' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM') + EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                                 WHEN c1.period_type = 'Y' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),12 * c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM')+EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                            END AS next_date
                        INTO v_last_sch_date
                        FROM dual
                        ;


                ELSE 
                        -- 사용자가 입력한 날짜를 작업일정의 시작으로 결정함.
                        v_last_sch_date := c1.last_sch_date;
                       
                       -- 미 작업이라고 하더라도 오늘일자 이후에 데이타만 삭제함. 오늘이전 데이타는 삭제하지 않음. 
                        IF v_to_day > v_last_sch_date THEN
                            v_del_start_date := v_to_day;
                        ELSE
                            v_del_start_date := v_last_sch_date;
                        END IF;
                        
                        -- 작업이 완료되지 않은 오더를 삭제함. 오더에 상태가 결재중이거나, 취소이거나 하면 어떻게 처리해야 할지 추가로 결정해야 함.
                        SP_PM_MAKE_SCHEDPMI_DELETE(v_comp_no , c1.pm_id, c1.pmequip_id, v_del_start_date);
                       
                END IF;
                -- 여기까지 정리...
                -- 예방작업 주기의 시작일자를 기준으로 기존 데이타를 정리했음.
                -- 예방작업 주기의 시작일자 이후에 완료건이 없으면 그 날짜 이후에 작업이나 작업일정을 삭제함.
                -- 예방작업 주기의 시작일자 이후에 완교건이 있으면 그 완료된 일자를 시점으로 작업이나 작업예정일정을 삭제함.
                
                
                
                -- 여기서 부터는 예방작업 일정을 만드는 작업을 수행함.
                -- 먼저 예방작업을 언제 만들지를 갱신하고 시작업..v_last_sch_date는 이 날짜 부터 일정을 생성해야 한다는 의미임.
                UPDATE TAPMEQUIP SET
                       last_sch_date = v_last_sch_date
                      ,next_sch_date = v_last_sch_date
                WHERE comp_no = v_comp_no
                      AND pm_id = c1.pm_id
                      AND pmequip_id = c1.pmequip_id
                ; 
                
                
                --  v_target_date까지 예방작업일정을 생성함.
                WHILE v_last_sch_date <= v_target_date  LOOP
                        
                        -- v_last_sch_date 는 이 날짜에 일정을 생성해야 하는 일자인데 이 날짜가 근무일이 아니면 근무일을 찾아서 보정해 줘야 함.
                        -- v_last_sch_date 이 작업을 만들어야 하는 일자. cycle,period_type을 체크해서 이 과거 범위한에 최대한 근접한 근무일자에 작업을 만들어 줌.
                            SELECT  NVL(MAX(cal_date), '19721126')
                            INTO v_next_sch_date
                            FROM TAWRKCALENDAR A
                            WHERE A.comp_no = v_comp_no
                                AND A.wrkcallist_id = c1.wrkcallist_id
                                AND A.cal_date <=v_last_sch_date
                                AND A.cal_date >  (CASE 
                                                                 WHEN c1.period_type = 'D' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (c1.CYCLE *- 1 ),'yyyymmdd')
                                                                 WHEN c1.period_type = 'W' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (7 * c1.CYCLE * -1 ),'yyyymmdd') 
                                                                 WHEN c1.period_type = 'M' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * -1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM') + EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                                                                 WHEN c1.period_type = 'Y' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),12 * c1.CYCLE * -1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM')+EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                            
                                                            END )
                                AND A.is_work = 'Y'
                            ;
                            
                            --주,요일 데이터가 있으면 적용 
                        IF c1.week_nd IS NOT NULL AND c1.dow IS NOT NULL THEN 
                        
                            SELECT SFADAYOFWEEK(c1.week_nd,c1.dow,SUBSTR(v_next_sch_date, 0, 6)) 
                            INTO v_next_sch_date
                            FROM dual;
                            
                        END IF;
                        
                            -- 19721126일 아니라면 근무일이 있다는 얘기이므로 그 날짜를 기준으로 작업을 생성하면 됨.
                            IF v_next_sch_date <> '19721126' THEN
                                -- 단 그 근무일에 과거이면 생성하지 않고 오늘이후 조건시에만 생성해야 함.
                                IF v_next_sch_date >= v_to_day THEN
                                    
                                   FOR i IN 1..c1.work_number LOOP
                                         IF v_next_sch_date = v_to_day THEN
                                        
                                            SELECT nvl(count(*),0)
                                            INTO v_sched_count
                                            FROM TAPMINSSCHED
                                            WHERE plan_date = v_next_sch_date
                                            AND work_number = i
                                            AND pm_id IN (SELECT pm_id
                                                                  FROM    TAPMLST
                                                                  WHERE  pm_no = c1.pm_no)
                                            ;
                                            
                                            IF v_sched_count = 0 THEN 
                                                INSERT INTO TAPMINSSCHED(comp_no, pminssched_id, pmequip_id, equip_id,  pm_id, plan_init_date, plan_date,sched_date, pmsched_status, work_number)
                                                VALUES( v_comp_no, sqapminssched_id.NEXTVAL, c1.pmequip_id, c1.equip_id, c1.pm_id, v_last_sch_date, v_next_sch_date, v_next_sch_date,'P',i );
                                            END IF;
                                            
                                         ELSE
                                         
                                            INSERT INTO TAPMINSSCHED(comp_no, pminssched_id, pmequip_id, equip_id,  pm_id, plan_init_date, plan_date,sched_date, pmsched_status, work_number)
                                            VALUES( v_comp_no, sqapminssched_id.NEXTVAL, c1.pmequip_id, c1.equip_id, c1.pm_id, v_last_sch_date, v_next_sch_date, v_next_sch_date,'P',i );
                                              
                                         END IF;
                                       
                                   END LOOP;
                                   
                                END IF;  
                            ELSE
                                -- 19721126이면 근무일이 없다는 얘기이므로 상황이 복잡하기 때문에 경우에 따라서 다른 논리를 적용함.
                                -- 1. 일상점검이 아닌경우 휴일이라고 하더라도 일정을 생성함.                                
                                -- 2. 일상점검을 일정을 생성하지 않음.(일상점검의 기준: cycle < 7, period_type=D)
                                v_next_sch_date := v_last_sch_date;
                                IF v_next_sch_date > v_to_day THEN
                                
                                    FOR i IN 1..c1.work_number LOOP
                                       INSERT INTO TAPMINSSCHED(comp_no, pminssched_id, pmequip_id, equip_id,  pm_id, plan_init_date, plan_date,sched_date, pmsched_status, work_number)
                                       VALUES( v_comp_no, sqapminssched_id.NEXTVAL, c1.pmequip_id, c1.equip_id, c1.pm_id, v_last_sch_date, v_next_sch_date, v_next_sch_date,'P',i );
                                   END LOOP;
                                   
                                END IF;  
                                  
                            END IF;
                            
                            UPDATE TAPMEQUIP SET
                                       last_sch_date = v_last_sch_date   -- 휴일 보전전 일정, 이 일정으로 다음 작업을 생성해야 함
                                      ,next_sch_date = v_next_sch_date  -- 휴일을 보정하고 난 실제 작업일정.
                            WHERE comp_no = v_comp_no
                                AND pm_id = c1.pm_id
                                AND pmequip_id = c1.pmequip_id
                            ; 
                            
                            -- 다음에는 언제 일정을 생성해야할지 찾기.
                         SELECT    
                            CASE 
                                 WHEN c1.period_type = 'D' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (c1.CYCLE * 1 ),'yyyymmdd')
                                 WHEN c1.period_type = 'W' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (7 * c1.CYCLE * 1 ),'yyyymmdd') 
                                 WHEN c1.period_type = 'M' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM') + EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                                 WHEN c1.period_type = 'Y' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),12 * c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM')+EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                            END AS next_date
                        INTO v_last_sch_date
                        FROM dual
                        ;
                        
                END LOOP;
                
        
    END LOOP;
    
    
END;
*/
-- 1년주기 ADD_MONTHS 오타 수정
-- 수정된 프로시저
-- 반영완료
/*
CREATE OR REPLACE PROCEDURE SP_PM_MAKE_SCHEDPMI_TIME(
    v_comp_no     IN varchar2
    ,v_pm_id       IN number
    ,v_target_date IN varchar2   -- 이 일자까지를 목표로 예방작업일정을 생성함.
) IS
    v_count                   number(4);
    v_del_start_date      varchar2(8);  -- 기존작업을 삭제할 시작 일자 변
    v_last_sch_date       varchar2(8);  -- 일정이 생성된 마지막 일자를 기준으로 다음일정을 생성할 일자..
    v_next_sch_date      varchar2(8);
    v_to_day                 varchar2(8);  -- 오늘
    v_sched_count         number(4);

    CURSOR c_pm IS
        SELECT
            A.pm_id
             ,A.CYCLE
             ,A.period_type
             ,b.last_sch_date    -- 다음일정 예정일[주말보정전]
             ,b.equip_id
             ,NVL(A.work_number,1) AS work_number
             ,A.wrkcallist_id
             ,B.PMEQUIP_ID
             ,A.week_nd
             ,A.dow
             ,A.pm_no
        FROM TAPMLST A, TAPMEQUIP B
        WHERE 1=1
          AND A.COMP_NO = B.COMP_NO
          AND A.PM_ID = B.PM_ID
          AND A.comp_no = v_comp_no
          AND A.pm_id     = v_pm_id
          AND A.is_active = 'Y'
          AND A.is_last_version = 'Y'
          AND B.last_sch_date <= v_target_date
    ;

BEGIN

    --v_to_day := '20181226';
    v_to_day := TO_CHAR(SYSDATE,'yyyymmdd');
    -- IS_USE_WORK_CALENDAR 값은 사용하지 않음.


    FOR c1 IN c_pm LOOP

        -- 스케쥴을 시작하기로 한 날짜 이후에 점검결과가 완료되었는지 확인.
        -- 발행된건이 있으면 그 건의 날짜를 시작날짜로 지정하여 스케쥴을 생성함.
            SELECT COUNT(*)
            INTO v_count
            FROM TAPMINSSCHED
            WHERE comp_no = v_comp_no
              AND pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no)
              AND pmequip_id IN (SELECT pmequip_id FROM TAPMEQUIP WHERE pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no))
              AND pmsched_status IN ('C') -- work order가 완료되었는지 확인.
              AND plan_init_date >= c1.last_sch_date  -- 스케쥴을 시작하기로 한 날짜 이후에 점검결과가 완료되었는지 확인.
            ;

            IF v_count > 0 THEN
                -- 오늘부터 스케쥴시작 날짜 이전까지의  완료되지 않는 스케쥴,설비,점검결과를 삭제해야 함.
                SELECT NVL(MAX(plan_init_date),c1.last_sch_date)
                INTO v_last_sch_date  -- 이 날짜가 스케쥴을 시작할 날짜임.
                FROM TAPMINSSCHED
                WHERE comp_no = v_comp_no
                  AND pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no)
                  AND pmequip_id IN (SELECT pmequip_id FROM TAPMEQUIP WHERE pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no))
                  AND pmsched_status IN ('C') -- work order가 완료된 상태
                  AND plan_init_date >= c1.last_sch_date
                ;

                -- 스케쥴 시작할 날짜가 오늘보다 큰지 비교해서 기존에 생성된 작업중에 완료안된 작업을 삭제함.
                -- 미 작업이라고 하더라도 오늘일자 이후에 데이타만 삭제함. 오늘이전 데이타는 삭제하지 않음.
                -----------------------------------------------------------------------------------------------------------------------------------------------
                IF v_to_day > v_last_sch_date THEN
                    v_del_start_date := v_to_day;
                ELSE
                    v_del_start_date := v_last_sch_date;
                END IF;

                -- 작업이 완료되지 않은 점검설비를 삭제함.
                SP_PM_MAKE_SCHEDPMI_DELETE(v_comp_no , c1.pm_id, c1.pmequip_id, v_del_start_date);
                -----------------------------------------------------------------------------------------------------------------------------------------------

                -- 예방작업을 완료한 최종일자를 확인했으므로 그 다음 일정을 언제 생성해야 할지를 알아냄.
                SELECT
                    CASE
                        WHEN c1.period_type = 'D' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (c1.CYCLE * 1 ),'yyyymmdd')
                        WHEN c1.period_type = 'W' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (7 * c1.CYCLE * 1 ),'yyyymmdd')
                        WHEN c1.period_type = 'M' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM') + EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                        WHEN c1.period_type = 'Y' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),12 * c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 12),'MM')+EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                        END AS next_date
                INTO v_last_sch_date
                FROM dual
                ;


            ELSE
                -- 사용자가 입력한 날짜를 작업일정의 시작으로 결정함.
                v_last_sch_date := c1.last_sch_date;

                -- 미 작업이라고 하더라도 오늘일자 이후에 데이타만 삭제함. 오늘이전 데이타는 삭제하지 않음.
                IF v_to_day > v_last_sch_date THEN
                    v_del_start_date := v_to_day;
                ELSE
                    v_del_start_date := v_last_sch_date;
                END IF;

                -- 작업이 완료되지 않은 오더를 삭제함. 오더에 상태가 결재중이거나, 취소이거나 하면 어떻게 처리해야 할지 추가로 결정해야 함.
                SP_PM_MAKE_SCHEDPMI_DELETE(v_comp_no , c1.pm_id, c1.pmequip_id, v_del_start_date);

            END IF;
            -- 여기까지 정리...
            -- 예방작업 주기의 시작일자를 기준으로 기존 데이타를 정리했음.
            -- 예방작업 주기의 시작일자 이후에 완료건이 없으면 그 날짜 이후에 작업이나 작업일정을 삭제함.
            -- 예방작업 주기의 시작일자 이후에 완교건이 있으면 그 완료된 일자를 시점으로 작업이나 작업예정일정을 삭제함.



            -- 여기서 부터는 예방작업 일정을 만드는 작업을 수행함.
            -- 먼저 예방작업을 언제 만들지를 갱신하고 시작업..v_last_sch_date는 이 날짜 부터 일정을 생성해야 한다는 의미임.
            UPDATE TAPMEQUIP SET
                last_sch_date = v_last_sch_date
                               ,next_sch_date = v_last_sch_date
            WHERE comp_no = v_comp_no
              AND pm_id = c1.pm_id
              AND pmequip_id = c1.pmequip_id
            ;


            --  v_target_date까지 예방작업일정을 생성함.
            WHILE v_last_sch_date <= v_target_date  LOOP

                -- v_last_sch_date 는 이 날짜에 일정을 생성해야 하는 일자인데 이 날짜가 근무일이 아니면 근무일을 찾아서 보정해 줘야 함.
                -- v_last_sch_date 이 작업을 만들어야 하는 일자. cycle,period_type을 체크해서 이 과거 범위한에 최대한 근접한 근무일자에 작업을 만들어 줌.
                    SELECT  NVL(MAX(cal_date), '19721126')
                    INTO v_next_sch_date
                    FROM TAWRKCALENDAR A
                    WHERE A.comp_no = v_comp_no
                      AND A.wrkcallist_id = c1.wrkcallist_id
                      AND A.cal_date <=v_last_sch_date
                      AND A.cal_date >  (CASE
                                             WHEN c1.period_type = 'D' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (c1.CYCLE *- 1 ),'yyyymmdd')
                                             WHEN c1.period_type = 'W' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (7 * c1.CYCLE * -1 ),'yyyymmdd')
                                             WHEN c1.period_type = 'M' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * -1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM') + EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                                             WHEN c1.period_type = 'Y' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),12 * c1.CYCLE * -1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 12),'MM')+EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')

                        END )
                      AND A.is_work = 'Y'
                    ;

                    --주,요일 데이터가 있으면 적용
                    IF c1.week_nd IS NOT NULL AND c1.dow IS NOT NULL THEN

                        SELECT SFADAYOFWEEK(c1.week_nd,c1.dow,SUBSTR(v_next_sch_date, 0, 6))
                        INTO v_next_sch_date
                        FROM dual;

                    END IF;

                    -- 19721126일 아니라면 근무일이 있다는 얘기이므로 그 날짜를 기준으로 작업을 생성하면 됨.
                    IF v_next_sch_date <> '19721126' THEN
                        -- 단 그 근무일에 과거이면 생성하지 않고 오늘이후 조건시에만 생성해야 함.
                        IF v_next_sch_date >= v_to_day THEN

                            FOR i IN 1..c1.work_number LOOP
                                    IF v_next_sch_date = v_to_day THEN

                                        SELECT nvl(count(*),0)
                                        INTO v_sched_count
                                        FROM TAPMINSSCHED
                                        WHERE plan_date = v_next_sch_date
                                          AND work_number = i
                                          AND pm_id IN (SELECT pm_id
                                                        FROM    TAPMLST
                                                        WHERE  pm_no = c1.pm_no)
                                        ;

                                        IF v_sched_count = 0 THEN
                                            INSERT INTO TAPMINSSCHED(comp_no, pminssched_id, pmequip_id, equip_id,  pm_id, plan_init_date, plan_date,sched_date, pmsched_status, work_number)
                                            VALUES( v_comp_no, sqapminssched_id.NEXTVAL, c1.pmequip_id, c1.equip_id, c1.pm_id, v_last_sch_date, v_next_sch_date, v_next_sch_date,'P',i );
                                        END IF;

                                    ELSE

                                        INSERT INTO TAPMINSSCHED(comp_no, pminssched_id, pmequip_id, equip_id,  pm_id, plan_init_date, plan_date,sched_date, pmsched_status, work_number)
                                        VALUES( v_comp_no, sqapminssched_id.NEXTVAL, c1.pmequip_id, c1.equip_id, c1.pm_id, v_last_sch_date, v_next_sch_date, v_next_sch_date,'P',i );

                                    END IF;

                                END LOOP;

                        END IF;
                    ELSE
                        -- 19721126이면 근무일이 없다는 얘기이므로 상황이 복잡하기 때문에 경우에 따라서 다른 논리를 적용함.
                        -- 1. 일상점검이 아닌경우 휴일이라고 하더라도 일정을 생성함.
                        -- 2. 일상점검을 일정을 생성하지 않음.(일상점검의 기준: cycle < 7, period_type=D)
                        v_next_sch_date := v_last_sch_date;
                        IF v_next_sch_date > v_to_day THEN

                            FOR i IN 1..c1.work_number LOOP
                                    INSERT INTO TAPMINSSCHED(comp_no, pminssched_id, pmequip_id, equip_id,  pm_id, plan_init_date, plan_date,sched_date, pmsched_status, work_number)
                                    VALUES( v_comp_no, sqapminssched_id.NEXTVAL, c1.pmequip_id, c1.equip_id, c1.pm_id, v_last_sch_date, v_next_sch_date, v_next_sch_date,'P',i );
                                END LOOP;

                        END IF;

                    END IF;

                    UPDATE TAPMEQUIP SET
                        last_sch_date = v_last_sch_date   -- 휴일 보전전 일정, 이 일정으로 다음 작업을 생성해야 함
                                       ,next_sch_date = v_next_sch_date  -- 휴일을 보정하고 난 실제 작업일정.
                    WHERE comp_no = v_comp_no
                      AND pm_id = c1.pm_id
                      AND pmequip_id = c1.pmequip_id
                    ;

                    -- 다음에는 언제 일정을 생성해야할지 찾기.
                    SELECT
                        CASE
                            WHEN c1.period_type = 'D' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (c1.CYCLE * 1 ),'yyyymmdd')
                            WHEN c1.period_type = 'W' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (7 * c1.CYCLE * 1 ),'yyyymmdd')
                            WHEN c1.period_type = 'M' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM') + EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                            WHEN c1.period_type = 'Y' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),12 * c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 12),'MM')+EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                            END AS next_date
                    INTO v_last_sch_date
                    FROM dual
                    ;

                END LOOP;


        END LOOP;


END;
*/

/** 2025-08-13 jwchoi_0173 최지원 */
-- 시스템 코드 ‘청결’ 추가
insert into tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no)  values(sqacdsysd_id.nextval, (select cdsysm_id from tacdsysm where list_type = 'PM_POINT_RSLT_STATUS') , 'PM_POINT_RSLT_STATUS','CL','청결','920','Y','청결[CLEAN]','','','','CODESET' ,'PM_POINT_RSLT_STATUS.CL',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss') ,'SITE','1.00','CODESET' ,'Y' ); 
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','PM_POINT_RSLT_STATUS.CL','청결',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','청결'); 

/** 2025-08-13 공항공사(kac) 고객사-운영 반영 */

/** 2025-08-20 hotfix_g250820 최지원 */
-- 기술성능점검, 성능점검, 성능확인점검 기준서 '점검항목' TAB '점검번호(PM_POINT_NO)' 추가
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ),'pmPointNo','910','Z180.1009','100','ro','center','str','false','LABEL','N','점검번호','workPmListFInfoPointList','gridbox','','','SITE','1.00','LABEL','Z180.1009',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'' );
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='maPmMstrPointList')   and grid_obj_id = 'gridbox' ),'pmPointNo','910','Z180.1009','100','ro','center','str','false','LABEL','N','점검번호','maPmMstrPointList','gridbox','','','DREAM','1.00','LABEL','Z180.1009',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' );
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListDInsPointList')   and grid_obj_id = 'gridbox' ),'pmPointNo','910','Z180.1009','100','ro','center','str','false','LABEL','N','점검번호','workPmListDInsPointList','gridbox','','','','','LABEL','Z180.1009',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' );

/** 2025-08-21 공항공사(kac) 고객사-운영 반영 */

/** 2025-08-25 hotfix_250825 최지원 */
-- 기술성능점검, 성능점검, 성능확인점검 기준서 '점검항목' TAB 상세 '점검번호(PM_POINT_NO)' 추가
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='maPmMstrPointDetail') , 'maPmMstrPointDetailDTO.pmPointNo', '점검번호', 'N', '102', 'Y', 'LABEL', 'Z180.1009', 'N',   'Y',  'maPmMstrPointDetail',  'N',  'DREAM',  '1.00',  'LABEL',  'Z180.1009', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='workPmListFInfoPointDetail') , 'maPmMstrPointDetailDTO.pmPointNo', '점검번호', 'N', '011', 'Y', 'LABEL', 'Z180.1009', 'N',   'Y',  'workPmListFInfoPointDetail',  'N',  'SITE',  '1.00',  'LABEL',  'Z180.1009', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));


/** 2025-08-29 youngjoo38_0163 추가 */
update tapgfield set readonly_yn = 'Y' where field_id = 'lovKacRptRinsEditRptListDTO.filterUpdByDesc' and page_id =(Select page_id from tapage where file_name = 'lovKacRptRinsEditRptList');
update tapgfield set readonly_yn = 'Y' where field_id = 'lovKacRptRinsEditListDTO.filterManager' and page_id =(Select page_id from tapage where file_name = 'lovKacRptRinsEditList');

/** 2025-09-01 youngjoo38_0170 김영주 */

create OR REPLACE PROCEDURE SP_PM_MAKE_SCHEDPMI_TIME(
    v_comp_no     IN varchar2
,v_pm_id       IN number
,v_target_date IN varchar2   -- 이 일자까지를 목표로 예방작업일정을 생성함.
) IS
    v_count                   number(4);
v_del_start_date      varchar2(8);  -- 기존작업을 삭제할 시작 일자 변
    v_last_sch_date       varchar2(8);  -- 일정이 생성된 마지막 일자를 기준으로 다음일정을 생성할 일자..
    v_next_sch_date      varchar2(8);
    v_to_day                 varchar2(8);  -- 오늘
    v_sched_count         number(4);

CURSOR c_pm IS
SELECT
    A.pm_id
     ,A.CYCLE
     ,A.period_type
     ,b.last_sch_date    -- 다음일정 예정일[주말보정전]
     ,b.equip_id
     ,NVL(A.work_number,1) AS work_number
     ,A.wrkcallist_id
     ,B.PMEQUIP_ID
     ,A.week_nd
     ,A.dow
     ,A.pm_no
FROM TAPMLST A, TAPMEQUIP B
WHERE 1=1
  AND A.COMP_NO = B.COMP_NO
  AND A.PM_ID = B.PM_ID
  AND A.comp_no = v_comp_no
  AND A.pm_id     = v_pm_id
  AND A.is_active = 'Y'
  AND A.is_last_version = 'Y'
  AND B.last_sch_date <= v_target_date
;

BEGIN

    --v_to_day := '20181226';
    v_to_day := TO_CHAR(SYSDATE,'yyyymmdd');
    -- IS_USE_WORK_CALENDAR 값은 사용하지 않음.


FOR c1 IN c_pm LOOP

        -- 스케쥴을 시작하기로 한 날짜 이후에 점검결과가 완료되었는지 확인.
        -- 발행된건이 있으면 그 건의 날짜를 시작날짜로 지정하여 스케쥴을 생성함.
SELECT COUNT(*)
INTO v_count
FROM TAPMINSSCHED
WHERE comp_no = v_comp_no
  AND pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no)
  AND pmequip_id IN (SELECT pmequip_id FROM TAPMEQUIP WHERE pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no))
  AND pmsched_status IN ('C') -- work order가 완료되었는지 확인.
  AND plan_init_date >= c1.last_sch_date  -- 스케쥴을 시작하기로 한 날짜 이후에 점검결과가 완료되었는지 확인.
;

IF v_count > 0 THEN
                -- 오늘부터 스케쥴시작 날짜 이전까지의  완료되지 않는 스케쥴,설비,점검결과를 삭제해야 함.
--                 [25.07.15 제주공항 관리검사 요구사항]
--                 => 기준서 계획 발행 시 작업완료일이 아닌 최초작업예정일 기준으로 편성되도록 수정
--                 SELECT NVL(MAX(plan_init_date),c1.last_sch_date)
SELECT MAX(c1.last_sch_date)
INTO v_last_sch_date  -- 이 날짜가 스케쥴을 시작할 날짜임.
FROM TAPMINSSCHED
WHERE comp_no = v_comp_no
  AND pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no)
  AND pmequip_id IN (SELECT pmequip_id FROM TAPMEQUIP WHERE pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no))
  AND pmsched_status IN ('C') -- work order가 완료된 상태
  AND plan_init_date >= c1.last_sch_date
;

-- 스케쥴 시작할 날짜가 오늘보다 큰지 비교해서 기존에 생성된 작업중에 완료안된 작업을 삭제함.
-- 미 작업이라고 하더라도 오늘일자 이후에 데이타만 삭제함. 오늘이전 데이타는 삭제하지 않음.
-----------------------------------------------------------------------------------------------------------------------------------------------
IF v_to_day > v_last_sch_date THEN
                    v_del_start_date := v_to_day;
ELSE
                    v_del_start_date := v_last_sch_date;
END IF;

                -- 작업이 완료되지 않은 점검설비를 삭제함.
                SP_PM_MAKE_SCHEDPMI_DELETE(v_comp_no , c1.pm_id, c1.pmequip_id, v_del_start_date);
                -----------------------------------------------------------------------------------------------------------------------------------------------

                -- 예방작업을 완료한 최종일자를 확인했으므로 그 다음 일정을 언제 생성해야 할지를 알아냄.
SELECT
    CASE
        WHEN c1.period_type = 'D' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (c1.CYCLE * 1 ),'yyyymmdd')
        WHEN c1.period_type = 'W' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (7 * c1.CYCLE * 1 ),'yyyymmdd')
        WHEN c1.period_type = 'M' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM') + EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
        WHEN c1.period_type = 'Y' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),12 * c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 12),'MM')+EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
        END AS next_date
INTO v_last_sch_date
FROM dual
;


ELSE
                -- 사용자가 입력한 날짜를 작업일정의 시작으로 결정함.
                v_last_sch_date := c1.last_sch_date;

                -- 미 작업이라고 하더라도 오늘일자 이후에 데이타만 삭제함. 오늘이전 데이타는 삭제하지 않음.
                IF v_to_day > v_last_sch_date THEN
                    v_del_start_date := v_to_day;
ELSE
                    v_del_start_date := v_last_sch_date;
END IF;

                -- 작업이 완료되지 않은 오더를 삭제함. 오더에 상태가 결재중이거나, 취소이거나 하면 어떻게 처리해야 할지 추가로 결정해야 함.
                SP_PM_MAKE_SCHEDPMI_DELETE(v_comp_no , c1.pm_id, c1.pmequip_id, v_del_start_date);

END IF;
            -- 여기까지 정리...
            -- 예방작업 주기의 시작일자를 기준으로 기존 데이타를 정리했음.
            -- 예방작업 주기의 시작일자 이후에 완료건이 없으면 그 날짜 이후에 작업이나 작업일정을 삭제함.
            -- 예방작업 주기의 시작일자 이후에 완교건이 있으면 그 완료된 일자를 시점으로 작업이나 작업예정일정을 삭제함.



            -- 여기서 부터는 예방작업 일정을 만드는 작업을 수행함.
            -- 먼저 예방작업을 언제 만들지를 갱신하고 시작업..v_last_sch_date는 이 날짜 부터 일정을 생성해야 한다는 의미임.
UPDATE TAPMEQUIP SET
    last_sch_date = v_last_sch_date
                   ,next_sch_date = v_last_sch_date
WHERE comp_no = v_comp_no
  AND pm_id = c1.pm_id
  AND pmequip_id = c1.pmequip_id
;


--  v_target_date까지 예방작업일정을 생성함.
WHILE v_last_sch_date <= v_target_date  LOOP

                -- v_last_sch_date 는 이 날짜에 일정을 생성해야 하는 일자인데 이 날짜가 근무일이 아니면 근무일을 찾아서 보정해 줘야 함.
                -- v_last_sch_date 이 작업을 만들어야 하는 일자. cycle,period_type을 체크해서 이 과거 범위한에 최대한 근접한 근무일자에 작업을 만들어 줌.
SELECT  NVL(MAX(cal_date), '19721126')
INTO v_next_sch_date
FROM TAWRKCALENDAR A
WHERE A.comp_no = v_comp_no
  AND A.wrkcallist_id = c1.wrkcallist_id
  AND A.cal_date <=v_last_sch_date
  AND A.cal_date >  (CASE
                         WHEN c1.period_type = 'D' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (c1.CYCLE *- 1 ),'yyyymmdd')
                         WHEN c1.period_type = 'W' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (7 * c1.CYCLE * -1 ),'yyyymmdd')
                         WHEN c1.period_type = 'M' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * -1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM') + EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                         WHEN c1.period_type = 'Y' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),12 * c1.CYCLE * -1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 12),'MM')+EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')

    END )
  AND A.is_work = 'Y'
;

--주,요일 데이터가 있으면 적용
IF c1.week_nd IS NOT NULL AND c1.dow IS NOT NULL THEN

SELECT SFADAYOFWEEK(c1.week_nd,c1.dow,SUBSTR(v_next_sch_date, 0, 6))
INTO v_next_sch_date
FROM dual;

END IF;

                    -- 19721126일 아니라면 근무일이 있다는 얘기이므로 그 날짜를 기준으로 작업을 생성하면 됨.
                    IF v_next_sch_date <> '19721126' THEN
                        -- 단 그 근무일에 과거이면 생성하지 않고 오늘이후 조건시에만 생성해야 함.
                        IF v_next_sch_date >= v_to_day THEN

                            FOR i IN 1..c1.work_number LOOP
                                    IF v_next_sch_date = v_to_day THEN

SELECT nvl(count(*),0)
INTO v_sched_count
FROM TAPMINSSCHED
WHERE plan_date = v_next_sch_date
  AND work_number = i
  AND pm_id IN (SELECT pm_id
                FROM    TAPMLST
                WHERE  pm_no = c1.pm_no)
;

IF v_sched_count = 0 THEN
                                            INSERT INTO TAPMINSSCHED(comp_no, pminssched_id, pmequip_id, equip_id,  pm_id, plan_init_date, plan_date,sched_date, pmsched_status, work_number)
                                            VALUES( v_comp_no, sqapminssched_id.NEXTVAL, c1.pmequip_id, c1.equip_id, c1.pm_id, v_last_sch_date, v_next_sch_date, v_next_sch_date,'P',i );
END IF;

ELSE

                                        INSERT INTO TAPMINSSCHED(comp_no, pminssched_id, pmequip_id, equip_id,  pm_id, plan_init_date, plan_date,sched_date, pmsched_status, work_number)
                                        VALUES( v_comp_no, sqapminssched_id.NEXTVAL, c1.pmequip_id, c1.equip_id, c1.pm_id, v_last_sch_date, v_next_sch_date, v_next_sch_date,'P',i );

END IF;

END LOOP;

END IF;
ELSE
                        -- 19721126이면 근무일이 없다는 얘기이므로 상황이 복잡하기 때문에 경우에 따라서 다른 논리를 적용함.
                        -- 1. 일상점검이 아닌경우 휴일이라고 하더라도 일정을 생성함.
                        -- 2. 일상점검을 일정을 생성하지 않음.(일상점검의 기준: cycle < 7, period_type=D)
                        v_next_sch_date := v_last_sch_date;
                        IF v_next_sch_date > v_to_day THEN

                            FOR i IN 1..c1.work_number LOOP
                                    INSERT INTO TAPMINSSCHED(comp_no, pminssched_id, pmequip_id, equip_id,  pm_id, plan_init_date, plan_date,sched_date, pmsched_status, work_number)
                                    VALUES( v_comp_no, sqapminssched_id.NEXTVAL, c1.pmequip_id, c1.equip_id, c1.pm_id, v_last_sch_date, v_next_sch_date, v_next_sch_date,'P',i );
END LOOP;

END IF;

END IF;

UPDATE TAPMEQUIP SET
    last_sch_date = v_last_sch_date   -- 휴일 보전전 일정, 이 일정으로 다음 작업을 생성해야 함
                   ,next_sch_date = v_next_sch_date  -- 휴일을 보정하고 난 실제 작업일정.
WHERE comp_no = v_comp_no
  AND pm_id = c1.pm_id
  AND pmequip_id = c1.pmequip_id
;

-- 다음에는 언제 일정을 생성해야할지 찾기.
SELECT
    CASE
        WHEN c1.period_type = 'D' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (c1.CYCLE * 1 ),'yyyymmdd')
        WHEN c1.period_type = 'W' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (7 * c1.CYCLE * 1 ),'yyyymmdd')
        WHEN c1.period_type = 'M' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM') + EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
        WHEN c1.period_type = 'Y' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),12 * c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 12),'MM')+EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
        END AS next_date
INTO v_last_sch_date
FROM dual
;

END LOOP;


END LOOP;


END;
/


create OR REPLACE PROCEDURE SP_PM_MAKE_SCHEDDAY_TIME(
    v_comp_no     IN varchar2
,v_pm_id       IN number
,v_target_date IN varchar2   -- 이 일자까지를 목표로 예방작업일정을 생성함.
) IS
    v_count                   number(4);
v_del_start_date      varchar2(8);  -- 기존작업을 삭제할 시작 일자 변
    v_last_sch_date       varchar2(8);  -- 일정이 생성된 마지막 일자를 기준으로 다음일정을 생성할 일자..
    v_next_sch_date      varchar2(8);
    v_to_day                 varchar2(8);  -- 오늘
    v_sched_count         number(4);

CURSOR c_pm IS
SELECT
    A.pm_id
     ,A.CYCLE
     ,A.period_type
     ,b.last_sch_date    -- 다음일정 예정일[주말보정전]
     ,b.equip_id
     ,A.wrkcallist_id
     ,b.pmequip_id
     ,NVL(A.work_number,1) AS work_number
     ,3 AS work_loop_number
     ,NVL(A.wo_res_bef,3) AS wo_res_bef
     ,A.pm_no
     ,b.init_wrk_date
FROM TAPMLST A, TAPMEQUIP B
WHERE 1=1
  AND A.COMP_NO = B.COMP_NO
  AND A.PM_ID = B.PM_ID
  AND A.comp_no = v_comp_no
  AND A.pm_id     = v_pm_id
  AND A.is_active = 'Y'
  AND A.is_last_version = 'Y'
  AND b.is_active = 'Y'
  AND B.last_sch_date <= v_target_date
;

BEGIN

    v_to_day := TO_CHAR(SYSDATE,'yyyymmdd');
    --v_to_day := '20180101';


FOR c1 IN c_pm LOOP

                -- 스케쥴을 시작하기로 한 날짜 이후에 점검결과가 완료되었는지 확인.
                -- 발행된건이 있으면 그 건의 날짜를 시작날짜로 지정하여 스케쥴을 생성함.
SELECT COUNT(*)
INTO v_count
FROM TAPMINSDSCHED
WHERE comp_no = v_comp_no
  AND pm_id IN (SELECT pm_id FROM TAPMLST WHERE 1=1 AND pm_no = c1.pm_no)
  AND pmequip_id IN (SELECT pmequip_id FROM TAPMEQUIP WHERE pm_id IN (SELECT pm_id FROM TAPMLST WHERE 1=1 AND pm_no = c1.pm_no))
  AND pmsched_status IN ('C') -- work order가 완료되었는지 확인.
  AND plan_init_date >= c1.last_sch_date  -- 스케쥴을 시작하기로 한 날짜 이후에 점검결과가 완료되었는지 확인.
;

IF v_count > 0 THEN
                        -- 오늘부터 스케쥴시작 날짜 이전까지의  완료되지 않는 스케쥴,설비,점검결과를 삭제해야 함.
--                 [25.07.15 제주공항 관리검사 요구사항]
--                 => 기준서 계획 발행 시 작업완료일이 아닌 최초작업예정일 기준으로 편성되도록 수정
--                         SELECT NVL(MAX(plan_init_date),c1.last_sch_date)
SELECT MAX(c1.last_sch_date)
INTO v_last_sch_date  -- 이 날짜가 스케쥴을 시작할 날짜임.
FROM TAPMINSDSCHED
WHERE comp_no = v_comp_no
  AND pm_id IN (SELECT pm_id FROM TAPMLST WHERE 1=1 AND pm_no = c1.pm_no)
  AND pmequip_id IN (SELECT pmequip_id FROM TAPMEQUIP WHERE pm_id IN (SELECT pm_id FROM TAPMLST WHERE 1=1 AND pm_no = c1.pm_no))
  AND pmsched_status IN ('C') -- work order가 완료된 상태
  AND plan_init_date >= c1.last_sch_date
;

-- 스케쥴 시작할 날짜가 오늘보다 큰지 비교해서 기존에 생성된 작업중에 완료안된 작업을 삭제함.
-- 미 작업이라고 하더라도 오늘일자 이후에 데이타만 삭제함. 오늘이전 데이타는 삭제하지 않음.
-----------------------------------------------------------------------------------------------------------------------------------------------
IF v_to_day > v_last_sch_date THEN
                            v_del_start_date := v_to_day;
                        ELSIF v_to_day = v_last_sch_date THEN
                            v_del_start_date := to_char(to_date(v_last_sch_date)+1, 'YYYYMMDD');
ELSE
                            v_del_start_date := v_last_sch_date;
END IF;
                        -- 작업이 완료되지 않은 점검설비를 삭제함.
                       SP_PM_MAKE_SCHEDDAY_DELETE(v_comp_no , c1.pm_id, c1.pmequip_id, v_del_start_date);
                       -----------------------------------------------------------------------------------------------------------------------------------------------

                       -- 예방작업을 완료한 최종일자를 확인했으므로 그 다음 일정을 언제 생성해야 할지를 알아냄.
SELECT
    CASE
        WHEN c1.period_type = 'D' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (c1.CYCLE * 1 ),'yyyymmdd')
        WHEN c1.period_type = 'W' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (7 * c1.CYCLE * 1 ),'yyyymmdd')
        WHEN c1.period_type = 'M' THEN TO_CHAR(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'yyyymmdd')
        WHEN c1.period_type = 'Y' THEN TO_CHAR(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),12 * c1.CYCLE * 1),'yyyymmdd')
        END AS next_date
INTO v_last_sch_date
FROM dual
;

ELSE
                        -- 사용자가 입력한 날짜를 작업일정의 시작으로 결정함.
                        v_last_sch_date := c1.last_sch_date;

                       -- 미 작업이라고 하더라도 오늘일자 이후에 데이타만 삭제함. 오늘이전 데이타는 삭제하지 않음.
                        IF v_to_day > v_last_sch_date THEN
                            v_del_start_date := v_to_day;
ELSE
                            v_del_start_date := v_last_sch_date;
END IF;



                        -- 작업이 완료되지 않은 오더를 삭제함. 오더에 상태가 결재중이거나, 취소이거나 하면 어떻게 처리해야 할지 추가로 결정해야 함.

                         SP_PM_MAKE_SCHEDDAY_DELETE(v_comp_no , c1.pm_id, c1.pmequip_id, v_del_start_date);

END IF;
                -- 여기까지 정리...
                -- 예방작업 주기의 시작일자를 기준으로 기존 데이타를 정리했음.
                -- 예방작업 주기의 시작일자 이후에 완료건이 없으면 그 날짜 이후에 작업이나 작업일정을 삭제함.
                -- 예방작업 주기의 시작일자 이후에 완교건이 있으면 그 완료된 일자를 시점으로 작업이나 작업예정일정을 삭제함.



                -- 여기서 부터는 예방작업 일정을 만드는 작업을 수행함.
                -- 먼저 예방작업을 언제 만들지를 갱신하고 시작업..v_last_sch_date는 이 날짜 부터 일정을 생성해야 한다는 의미임.
UPDATE TAPMEQUIP SET
    last_sch_date = v_last_sch_date
                   ,next_sch_date = v_last_sch_date
WHERE comp_no = v_comp_no
  AND pm_id = c1.pm_id
  AND pmequip_id = c1.pmequip_id
;


-- 현재일을 기준으로 3일 후까지의 물량을 생성
--WHILE v_last_sch_date <= TO_CHAR(SYSDATE+c1.wo_res_bef,'yyyymmdd')  LOOP
--WHILE v_last_sch_date <= '20181231'  LOOP -- 2021.01.05 당해년도까지만 발행되도록 임시조치
WHILE v_last_sch_date <= TO_CHAR(ADD_MONTHS(SYSDATE,0),'yyyy') || '1231'  LOOP

                        -- v_last_sch_date 는 이 날짜에 일정을 생성해야 하는 일자인데 이 날짜가 근무일이 아니면 근무일을 찾아서 보정해 줘야 함.
                        -- v_last_sch_date 이 작업을 만들어야 하는 일자. cycle,period_type을 체크해서 이 과거 범위한에 최대한 근접한 근무일자에 작업을 만들어 줌.
SELECT  NVL(MAX(cal_date), '19721126')
INTO v_next_sch_date
FROM TAWRKCALENDAR A
WHERE A.comp_no = v_comp_no
  AND A.wrkcallist_id = c1.wrkcallist_id
  AND A.cal_date <=v_last_sch_date
  AND A.cal_date >  (CASE
                         WHEN c1.period_type = 'D' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (c1.CYCLE *- 1 ),'yyyymmdd')
                         WHEN c1.period_type = 'W' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (7 * c1.CYCLE * -1 ),'yyyymmdd')
                         WHEN c1.period_type = 'M' THEN TO_CHAR(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),1 * -1),'yyyymmdd')
                         WHEN c1.period_type = 'Y' THEN TO_CHAR(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),1 * -1),'yyyymmdd') -- 연간이더라도 한달범위로 제한함.
    END )
  AND A.is_work = 'Y'
;

-- 19721126일 아니라면 근무일이 있다는 얘기이므로 그 날짜를 기준으로 작업을 생성하면 됨.
IF v_next_sch_date <> '19721126' THEN
                                -- 단 그 근무일에 과거이면 생성하지 않고 오늘이후 조건시에만 생성해야 함.
                                IF v_next_sch_date >= v_to_day THEN

                                   FOR i IN 1..c1.work_loop_number LOOP

SELECT COUNT(*)
INTO   V_COUNT
FROM   TAPMPOINT A
WHERE  comp_no = v_comp_no
  AND    pm_id = c1.pm_id
  AND    (
    (i = 1 AND ZIS_MORNING = 'Y')
        OR (i = 2 AND ZIS_DAY = 'Y')
        OR (i = 3 AND ZIS_NIGHT = 'Y')
    );

IF V_COUNT > 0 THEN
                                            IF v_next_sch_date = v_to_day THEN

SELECT nvl(count(*),0)
INTO v_sched_count
FROM TAPMINSDSCHED
WHERE plan_date = v_next_sch_date
  AND work_number = i
  AND pm_id IN (SELECT pm_id
                FROM    TAPMLST
                WHERE  pm_no = c1.pm_no)
;

IF v_sched_count = 0 THEN
                                                    INSERT INTO TAPMINSDSCHED(comp_no, pminsdsched_id, pmequip_id, equip_id,  pm_id, plan_init_date, plan_date,sched_date, pmsched_status, work_number)
                                                    VALUES( v_comp_no, sqapminsdsched_id.NEXTVAL, c1.pmequip_id, c1.equip_id, c1.pm_id, v_last_sch_date, v_next_sch_date, v_next_sch_date,'P',i );
END IF;

ELSE
                                                INSERT INTO TAPMINSDSCHED(comp_no, pminsdsched_id, pmequip_id, equip_id,  pm_id, plan_init_date, plan_date,sched_date, pmsched_status, work_number)
                                                VALUES( v_comp_no, sqapminsdsched_id.NEXTVAL, c1.pmequip_id, c1.equip_id, c1.pm_id, v_last_sch_date, v_next_sch_date, v_next_sch_date,'P',i );
END IF;
END IF;

END LOOP;

END IF;
ELSE
                               v_next_sch_date := v_last_sch_date;
END IF;

UPDATE TAPMEQUIP SET
    last_sch_date = v_last_sch_date   -- 휴일 보전전 일정, 이 일정으로 다음 작업을 생성해야 함
                   ,next_sch_date = v_next_sch_date  -- 휴일을 보정하고 난 실제 작업일정.
WHERE comp_no = v_comp_no
  AND pm_id = c1.pm_id
  AND pmequip_id = c1.pmequip_id
;

-- 다음에는 언제 일정을 생성해야할지 찾기.
SELECT
    CASE
        WHEN c1.period_type = 'D' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (c1.CYCLE * 1 ),'yyyymmdd')
        WHEN c1.period_type = 'W' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (7 * c1.CYCLE * 1 ),'yyyymmdd')
        WHEN c1.period_type = 'M' THEN TO_CHAR(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'yyyymmdd')
        WHEN c1.period_type = 'Y' THEN TO_CHAR(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),12 * c1.CYCLE * 1),'yyyymmdd')
        END AS next_date
INTO v_last_sch_date
FROM dual
;

END LOOP;


END LOOP;


END;
/

/** 2025-09-09 공항공사(kac) 고객사-운영 반영 */
/** 2025-09-10 youngjoo38_0172 김영주 */
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MESSAGE','Z180.321','확정취소가 불가한 건(결재대기 등)을 제외하고 취소되었습니다.',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','',to_char(sysdate,'yyyymmddhh24miss'),'','','확정취소가 불가한 건(결재대기 등)을 제외하고 취소되었습니다.');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'workPmiDInsList') ,   (select button_id from tabutton where button_no = 'CANCONFIRM') , 'LIST', '800', 'Y', 'Y', 'Y', 'N', 'CANCONFIRM', 'BUTTON', 'workPmiDInsList', 'CANCONFIRM', 'SITE', '1.00', 'BUTTON', 'CANCONFIRM',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));

/** 2025-09-17 공항공사(kac) 고객사-운영 반영 */

/** 2025-10-23 공항공사(kac) 고객사-운영 반영 */

/** 2025-10-30 jwchoi_0168 최지원 */
update tapgfield set
    field_id = 'workPmiDInsPointDetailDTO.pmPointRsltStatusDesc'
where page_id = (select page_id from tapage where file_name = 'workPmiDInsPointDetail') and field_id = 'workPmiDInsPointDetailDTO.pmPointRsltStatus';

/** 2025-10-31 김영석 */
UPDATE TACONFIG SET VALUE$ = '2.026' WHERE name = 'ANDROID_VERSION_CODE';

/** 2025-11-25 공항공사(kac) 고객사-운영 반영 */

/** 2025-11-25 seunghyun_0183 남승현 */
insert into tacdsysm(cdsysm_id, list_type, description, remark, is_use, key_type, key_no, version_info, basic_key_type, basic_key_no, menu_no, site_type, is_system, cre_date, upd_date) values (sqacdsysm_id.nextval, 'ZAPPR_PROC_STATUS', '결재처리상태', '결재처리상태', 'Y', 'CODESET', 'ZAPPR_PROC_STATUS', '1.00', 'CODESET', '1.00', '', 'SITE', 'Y', to_char(sysdate, 'yyyymmhh24miss'), to_char(sysdate, 'yyyymmhh24miss'));

insert into tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no) values (sqacdsysd_id.nextval, (select cdsysm_id from tacdsysm where list_type = 'ZAPPR_PROC_STATUS'), 'ZAPPR_PROC_STATUS', 'PR', '처리중', '110', 'Y', '처리중[Processing]', '', '', '', 'CODESET', 'ZAPPR_PROC_STATUS.PR', to_char(sysdate, 'yyyymmhh24miss'), to_char(sysdate, 'yyyymmhh24miss'), 'SITE', '1.00', 'CODESET', 'Y');
insert into tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no) values (sqacdsysd_id.nextval, (select cdsysm_id from tacdsysm where list_type = 'ZAPPR_PROC_STATUS'), 'ZAPPR_PROC_STATUS', 'CM', '완료', '120', 'Y', '완료[Completed]', '', '', '', 'CODESET', 'ZAPPR_PROC_STATUS.CM', to_char(sysdate, 'yyyymmhh24miss'), to_char(sysdate, 'yyyymmhh24miss'), 'SITE', '1.00', 'CODESET', 'Y');

ALTER TABLE TAAPPRLIST
    ADD ZAPPR_PROC_STATUS varchar2(512);
COMMENT ON COLUMN TAAPPRLIST.ZAPPR_PROC_STATUS IS '결재처리상태';
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH, ORD_NO,
                     IS_SYSTEM, IS_SEQUENCE, REF_TABLE_NAME, REF_COLUMN_NAME, REMARK, IS_NOTNULL, CREDATE, IS_USE)
VALUES (SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME = 'TAAPPRLIST'), 'TAAPPRLIST',
        'ZAPPR_PROC_STATUS', '결재처리상태', 'varchar2', '512', '9', '', '', 'TACDSYSD', 'CDSYSD_NO',
        '서버 처리 상태로 결재문서 상태와 다름.', '', to_char(sysdate, 'yyyymmdd'), 'Y');
UPDATE TATABCOL
SET DESCRIPTION='결재처리상태',
    DATA_TYPE='varchar2',
    DATA_LENGTH='512',
    ORD_NO='9',
    IS_SYSTEM='',
    IS_SEQUENCE='',
    REF_TABLE_NAME='TACDSYSD',
    REF_COLUMN_NAME='CDSYSD_NO',
    REMARK='서버 처리 상태로 결재문서 상태와 다름.',
    IS_NOTNULL='',
    IS_USE='Y'
WHERE TABLE_NAME = 'TAAPPRLIST'
  AND COLUMN_NAME = 'ZAPPR_PROC_STATUS';
ALTER TABLE TAAPPRLIST
    ADD ZAPPR_PROC_STATUS varchar(512);

-- INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID, PGGRID_ID, COLUMN_ID, ORD_NO, KEY_NO, WIDTH, TYPE, ALIGN, SORT, HIDDEN, KEY_TYPE, SYSTEM_COL, DESCRIPTION, FILE_NAME, GRID_OBJ_ID, TABLE_NAME, COLUMN_NAME, SITE_TYPE, VERSION_INFO, BASIC_KEY_TYPE, BASIC_KEY_NO, CRE_DATE, UPD_DATE, DISPLAY_YN)
-- VALUES (12074, 756, 'zapprProcStatusDesc', 1080, 'procStatus', 150, 'ro', 'center', NULL, 'FALSE', 'LABEL', 'N', NULL, 'appReadyList', 'gridbox', NULL, NULL, NULL, NULL, 'LABEL', 'procStatus', '20251014144455', '20251014144455', 'Y');

insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date, is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values (sqalang_id.nextval, 'ko', 'CODESET', 'ZAPPR_PROC_STATUS', '결재처리상태', to_char(sysdate, 'yyyymmddhh24miss'), 'N', 'Y', 'Y', to_char(sysdate, 'yyyymmddhh24miss'), 'SITE', '1.00', '결재처리상태');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date, is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values (sqalang_id.nextval, 'ko', 'CODESET', 'ZAPPR_PROC_STATUS.PR', '처리중', to_char(sysdate, 'yyyymmddhh24miss'), 'N', 'Y', 'Y', to_char(sysdate, 'yyyymmddhh24miss'), 'SITE', '1.00', '처리중');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date, is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values (sqalang_id.nextval, 'ko', 'CODESET', 'ZAPPR_PROC_STATUS.DN', '반려', to_char(sysdate, 'yyyymmddhh24miss'), 'N', 'Y', 'Y', to_char(sysdate, 'yyyymmddhh24miss'), 'SITE', '1.00', '반려');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date, is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values (sqalang_id.nextval, 'ko', 'MESSAGE', 'Z180.322', '처리중입니다.\n잠시만 기다려주세요.', to_char(sysdate, 'yyyymmddhh24miss'), 'N', 'Y', '', to_char(sysdate, 'yyyymmddhh24miss'), '', '', '처리중입니다.\n잠시만 기다려주세요.');

-- INSERT INTO TAPGGRIDCOL (PGGRIDCOL_ID, PGGRID_ID, COLUMN_ID, ORD_NO, KEY_NO, WIDTH, TYPE, ALIGN, SORT, HIDDEN, KEY_TYPE, SYSTEM_COL, DESCRIPTION, FILE_NAME, GRID_OBJ_ID, TABLE_NAME, COLUMN_NAME, SITE_TYPE, VERSION_INFO, BASIC_KEY_TYPE, BASIC_KEY_NO, CRE_DATE, UPD_DATE, DISPLAY_YN)
-- VALUES (TAPGGRIDCOL_SEQ.nextval, 756, 'zapprProcStatusId', 1090, NULL, 100, 'ro', 'left', 'str', 'TRUE', NULL, 'Y', NULL, 'appReadyList', 'gridbox', NULL, NULL, NULL, NULL, NULL, NULL, TO_CHAR(SYSDATE,'YYYYMMDDHH24MISS'), TO_CHAR(SYSDATE,'YYYYMMDDHH24MISS'), 'Y');

/** 2025-11-27 jwchoi_0168 최지원 */
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1032','성능점검명',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','성능점검명');
-- 대기 시스템코드, TALANG
insert into tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no)  values(sqacdsysd_id.nextval, (select cdsysm_id from tacdsysm where list_type = 'ZAPPR_PROC_STATUS') , 'ZAPPR_PROC_STATUS','WT','대기','130','Y','대기[Waiting]','','','','CODESET' ,'ZAPPR_PROC_STATUS.WT',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss') ,'SITE','1.00','CODESET' ,'Y' );
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','ZAPPR_PROC_STATUS.WT','대기',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','대기');
-- 반려 시스템코드
insert into tacdsysd(cdsysd_id, cdsysm_id, list_type, cdsysd_no, description, ord_no, is_use, remark, param1, param2, param3, key_type, key_no, cre_date, upd_date, site_type, version_info, basic_key_type, basic_key_no)  values(sqacdsysd_id.nextval, (select cdsysm_id from tacdsysm where list_type = 'ZAPPR_PROC_STATUS') , 'ZAPPR_PROC_STATUS','DN','반려','120','Y','반려[Denied]','','','','CODESET' ,'ZAPPR_PROC_STATUS.DN',to_char(sysdate,'yyyymmhh24miss'),to_char(sysdate,'yyyymmhh24miss') ,'SITE','1.00','CODESET' ,'Y' );
-- 완료 TALANG
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','CODESET','ZAPPR_PROC_STATUS.CM','완료',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','Y',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','완료');

insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='appReadyList')   and grid_obj_id = 'gridbox' ),'zapprProcStatusId','910','','1','ro','left','str','true','','Y','','appReadyList','gridbox','TAAPPRLIST','ZAPPR_PROC_STATUS','SITE','1.00','','',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'N' );
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='appReadyList')   and grid_obj_id = 'gridbox' ),'zapprProcStatusDesc','920','ZAPPR_PROC_STATUS','1','ro','center','str','false','CODESET','N','결재처리상태','appReadyList','gridbox','TAAPPRLIST','ZAPPR_PROC_STATUS','SITE','1.00','CODESET','ZAPPR_PROC_STATUS',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' );

/** 2025-12-09 공항공사(kac) 고객사-운영 반영 */
/* 2025-12-09 youngjoo38_0314 김영주 */
update tamenu set param = 'rptRinsEditDTO.filterPmKind=RINS' , KEY_NO = 'Z180A135A' where page_id =(Select page_id from tapage where file_name = 'kacRptRinsEditList');
update tapgfield set check_yn = 'Y', READONLY_YN = 'Y' where page_id =(SElect page_id from tapage where file_name = 'lovKacRptRinsEditList') and field_id = 'lovKacRptRinsEditListDTO.filterPmTypeDesc';
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='kacRptRinsEditList')   and grid_obj_id = 'gridbox' ),'EQLOCDESC','180','location','500','ro','left','str','false','LABEL','N','시설위치','kacRptRinsEditList','gridbox','','','','','LABEL','location',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' );
insert into tamenu(menu_id, menu_no,description, menu_lvl, p_menu_ID, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)values(sqamenu_id.nextval, 'Z180A135B','성능확인점검결과수정','3',(select menu_id from tamenu where service_type = 'WEB' and key_TYPE = 'MENU' and key_no = 'FUNCINS'),nvl((select page_id from tapage where file_name='kacRptRinsEditList'),0),'kacRptRinsEditList','080','rptRinsEditDTO.filterPmKind=FUNCINS','N','MENU','Z180A135B','MENU','Z180A135B','Y','WEB','SITE','1.00','');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MENU','Z180A135A','성능점검결과수정',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','성능점검결과수정');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MENU','Z180A135B','성능확인점검결과수정',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','성능확인점검결과수정');
update tamenu set param = 'kacRptRinsEditRptDTO.pmKind=RINS' , KEY_NO = 'Z180A136A' where page_id =(Select page_id from tapage where file_name = 'kacRptRinsEditRptList');
insert into tamenu(menu_id, menu_no,description, menu_lvl, p_menu_ID, page_id, file_name, ord_no, param, is_system, key_type, key_no, basic_key_type, basic_key_no,is_use, service_type, site_type, version_info, remark)values(sqamenu_id.nextval, 'Z180A136B','성능확인점검결과수정','3',(select menu_id from tamenu where service_type = 'WEB' and key_TYPE = 'MENU' and key_no = 'FUNCINS'),nvl((select page_id from tapage where file_name='kacRptRinsEditRptList'),0),'kacRptRinsEditRptList','090','kacRptRinsEditRptDTO.pmKind=FUNCINS','N','MENU','Z180A136B','MENU','Z180A136B','Y','WEB','SITE','1.00','');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MENU','Z180A136A','성능점검결과수정결재',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','성능점검결과수정결재');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','MENU','Z180A136B','성능확인점검결과수정결재',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'SITE','1.00','성능확인점검결과수정결재');
update tapgfield set check_yn = 'Y', READONLY_YN = 'Y' where page_id =(SElect page_id from tapage where file_name = 'lovKacRptRinsEditRptList') and field_id = 'lovKacRptRinsEditRptListDTO.filterPmTypeDesc';

alter table TZINSUPDRPT add PM_KIND VARCHAR2(20);
UPDATE TZINSUPDRPT x
SET x.pm_kind = (
    SELECT pm_kind
    FROM (
             SELECT z.pm_kind
             FROM TZINSUPDRPTPM y
                      INNER JOIN TZPMINSLIST z
                                 ON y.comp_no = z.comp_no
                                     AND y.zpmlinslist_id = z.zpminslist_id
             WHERE x.comp_no = y.comp_no
               AND x.zinsupdrpt_id = y.zinsupdrpt_id
             ORDER BY z.pm_kind  -- 필요하면 정렬 기준 지정
         )
    WHERE ROWNUM = 1
)
WHERE EXISTS (
    SELECT 1
    FROM TZINSUPDRPTPM y
             INNER JOIN TZPMINSLIST z
                        ON y.comp_no = z.comp_no
                            AND y.zpmlinslist_id = z.zpminslist_id
    WHERE x.comp_no = y.comp_no
      AND x.zinsupdrpt_id = y.zinsupdrpt_id
);

/** 2025-12-17 공항공사(kac) 고객사-운영 반영 */
/* 2025-12-17 kyjin_0307 권영진 */
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='kacRptRinsEditRptList') , 'kacRptRinsEditRptDTO.filterApprNo', '결재번호', 'N', '180', 'Y', 'LABEL', 'apprNo', 'N',   'N',  'kacRptRinsEditRptList',  'N',  'DREAM',  '2.00',  'LABEL',  'apprNo', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='appReqPrcList') , 'AppReqPrcCommonDTO.filterAppReqNo', '결재요청번호', 'N', '140', 'Y', 'LABEL', 'appReqNo', 'N',   'N',  'appReqPrcList',  'N',  'DREAM',  '2.00',  'LABEL',  'appReqNo', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));


/* 2025-12-18 youngjoo38_0202 김영주 */
ALTER TABLE TAPMPOINT ADD CHECK_MIN_DP number default 0 ;
ALTER TABLE TAPMPOINT ADD CHECK_BASIS_VAL_DP number default 0 ;
ALTER TABLE TAPMPOINT ADD CHECK_MAX_DP number default 0 ;
ALTER TABLE TAPMPOINT ADD LAST_RESULT_VALUE_DP number default 0 ;
ALTER TABLE TAPMPOINT ADD FIRST_STD_VALUE_DP number default 0 ;
COMMENT ON COLUMN TAPMPOINT.CHECK_MIN_DP IS '하한값 소수점 자리수';
COMMENT ON COLUMN TAPMPOINT.CHECK_BASIS_VAL_DP IS '점검기준값 소수점 자리수';
COMMENT ON COLUMN TAPMPOINT.CHECK_MAX_DP IS '상한값 소수점 자리수';
COMMENT ON COLUMN TAPMPOINT.LAST_RESULT_VALUE_DP IS '마지막 점검값 소수점 자리수';
COMMENT ON COLUMN TAPMPOINT.FIRST_STD_VALUE_DP IS '최초표준치 소수점 자리수';
ALTER TABLE TAPMINSDPOINT ADD RESULT_VALUE_DP number default 0 ;
COMMENT ON COLUMN TAPMINSDPOINT.RESULT_VALUE_DP IS '점검값 소수점 자리수';
ALTER TABLE TAPMINSDPOINT ADD RESULT_VALUE2_DP number default 0 ;
COMMENT ON COLUMN TAPMINSDPOINT.RESULT_VALUE2_DP IS '점검값2 소수점 자리수';
ALTER TABLE TAPMINSDPOINT ADD RESULT_VALUE3_DP number default 0 ;
COMMENT ON COLUMN TAPMINSDPOINT.RESULT_VALUE3_DP IS '점검값3 소수점 자리수';

-- 일상점검 점검결과 소수점 아래 자릿수 보정
UPDATE TAPMINSDPOINT
SET RESULT_VALUE_DP =
    CASE
        WHEN RESULT_VALUE = TRUNC(RESULT_VALUE)
            THEN 0
        ELSE LENGTH(
                REGEXP_SUBSTR(TO_CHAR(RESULT_VALUE), '\.(\d+)', 1, 1, NULL, 1)
             )
        END
  , RESULT_VALUE2_DP =
    CASE
        WHEN RESULT_VALUE2 = TRUNC(RESULT_VALUE2)
            THEN 0
        ELSE LENGTH(
                REGEXP_SUBSTR(TO_CHAR(RESULT_VALUE2), '\.(\d+)', 1, 1, NULL, 1)
             )
        END
  , RESULT_VALUE3_DP =
    CASE
        WHEN RESULT_VALUE3 = TRUNC(RESULT_VALUE3)
            THEN 0
        ELSE LENGTH(
                REGEXP_SUBSTR(TO_CHAR(RESULT_VALUE3), '\.(\d+)', 1, 1, NULL, 1)
             )
        END
WHERE COMP_NO = 100;

-- 정기점검 기준서 소수점 아래 자릿수 보정
UPDATE tapmpoint
SET check_min_DP =
    CASE
        WHEN check_min = TRUNC(check_min)
            THEN 0
        ELSE LENGTH(
                REGEXP_SUBSTR(TO_CHAR(check_min), '\.(\d+)', 1, 1, NULL, 1)
             )
        END
  , check_max_DP =
    CASE
        WHEN check_max = TRUNC(check_max)
            THEN 0
        ELSE LENGTH(
                REGEXP_SUBSTR(TO_CHAR(check_max), '\.(\d+)', 1, 1, NULL, 1)
             )
        END
  , check_basis_val_DP =
    CASE
        WHEN check_basis_val = TRUNC(check_basis_val)
            THEN 0
        ELSE LENGTH(
                REGEXP_SUBSTR(TO_CHAR(check_basis_val), '\.(\d+)', 1, 1, NULL, 1)
             )
        END
  , last_result_value_DP =
    CASE
        WHEN last_result_value = TRUNC(last_result_value)
            THEN 0
        ELSE LENGTH(
                REGEXP_SUBSTR(TO_CHAR(last_result_value), '\.(\d+)', 1, 1, NULL, 1)
             )
        END
WHERE COMP_NO = 100;

update tapggridcol set type = 'ro' where pggrid_id = (Select pggrid_id from tapggrid where page_id =(Select page_id from tapage where file_name = 'lovFInfoPointList')) and column_id in ('CHECKMIN','CHECKBASISVAL','CHECKMAX');

update tapmpoint set check_min_dp = 0 where check_min_dp is null;
update tapmpoint set check_max_dp = 0 where check_max_dp is null;
update tapmpoint set check_basis_val_dp = 0 where check_basis_val_dp is null;
update tapmpoint set last_result_value_dp = 0 where last_result_value_dp is null;

update tapmpoint set check_min_dp = 0 where check_min_dp is null;
update tapmpoint set check_max_dp = 0 where check_max_dp is null;
update tapmpoint set check_basis_val_dp = 0 where check_basis_val_dp is null;
update tapmpoint set last_result_value_dp = 0 where last_result_value_dp is null;

/** 2025-12-16 seunghyun_0241 남승현 **/
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval, (select page_id from tapage where file_name='maWoDayRptRInsList'), 'maWoDayRptRInsDTO.filterApprNo', '결재번호', 'N', '180', 'Y', 'LABEL', 'apprNo', 'N', 'N', 'maWoDayRptRInsList', 'N', 'DREAM', '2.00', 'LABEL', 'apprNo', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval, (select page_id from tapage where file_name='maWoDayRptRInsList'), 'maWoDayRptRInsDTO.filterAppReqNo', '결재요청번호', 'N', '190', 'Y', 'LABEL', 'appReqNo', 'N', 'N', 'maWoDayRptRInsList', 'N', 'DREAM', '2.00', 'LABEL', 'appReqNo', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval, (select page_id from tapage where file_name='maWoDayRptFuncInsList'), 'maWoDayRptFuncInsDTO.filterAppReqNo', '결재요청번호', 'N', '190', 'Y', 'LABEL', 'appReqNo', 'N', 'N', 'maWoDayRptFuncInsList', 'N', 'DREAM', '2.00', 'LABEL', 'appReqNo', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));

/** 2026-01-06 공항공사(kac) 고객사-운영 반영 */

/** 2026-01-21 hotfix_260112 최지원 **/
/* 점검결과 엑셀업로드 프로시저 (원본) - 점검시간 24:00 오라클 문제
create or replace PROCEDURE SP_MUP_PMINSRESULT (
    V_COMP_NO    varchar2 DEFAULT '100'
,V_USER_NO    varchar2 DEFAULT 'ADMIN'
,V_KEY_ID number DEFAULT 0
) IS

    V_COUNT                number(4);
    V_CHECK_TYPE        varchar2(8); --수치/판정 구분
    V_DATETIME_COUNT    number(18); --날짜 시간 오류 카운트
    V_EXE_TYPE_ID        number(18) ; -- -1이면 오류체크

    CURSOR c_data IS
        SELECT
            trim(pminslist_id) AS pminslist_id
             ,trim(equipdesc) AS equipdesc
             ,trim(pmdesc) AS pmdesc
             ,trim(start_date) AS start_date
             ,trim(start_time) AS start_time
             ,trim(end_date) AS end_date
             ,trim(end_time) AS end_time
             ,trim(work_time) AS work_time
             ,trim(emp_no) AS emp_no
             ,trim(pminspoint_id) AS pminspoint_id
             ,trim(pmPointDesc) AS pmPointDesc
             ,trim(check_type) AS check_type
             ,trim(pm_point_rslt_status) AS pm_point_rslt_status
             ,trim(result_value) AS result_value
             ,trim(check_min) AS check_min
             ,trim(check_basic_val) AS check_basic_val
             ,trim(check_max) AS check_max
             ,trim(uom) AS uom
             ,is_success
             ,skey_id
             ,CASE WHEN skey_id = (MIN(skey_id) OVER(PARTITION BY pminslist_id))
                       THEN 'Y'
                   ELSE 'N' END AS is_first_row
        FROM    TYPMINSRESULT
        WHERE    1=1
          AND        comp_no = V_COMP_NO
          AND     user_no = V_USER_NO
        ORDER BY skey_id ASC;

BEGIN

    -- V_KEY_ID가 -1이면 오류검증 호출이므로 오류검증이 끝나면 종료함.
    IF V_KEY_ID > -1 THEN
        V_EXE_TYPE_ID := V_KEY_ID;
    ELSE
        V_EXE_TYPE_ID := 0;
    END IF;

    --유효성검사
    FOR C1 IN C_DATA LOOP

            UPDATE    TYPMINSRESULT
            SET        is_success = 'Y'
              ,message = ''
            WHERE    comp_no = V_COMP_NO
              AND        user_no = V_USER_NO
              AND        SKEY_ID = C1.SKEY_ID;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --pminslist_id 검증

            IF    C1.pminslist_id IS NULL OR C1.pminslist_id = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 작업결과번호' ELSE NVL(message, '') || ', 필수값 누락: 작업결과번호' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            ELSIF IS_NUMBER(C1.pminslist_id) != 0 THEN
                SELECT    count(*) INTO V_COUNT
                FROM    TAPMINSLIST
                WHERE    1=1
                  AND        pmsched_status = 'C' --이미 완료된 건
                  AND        comp_no = V_COMP_NO
                  AND        pminslist_id = C1.pminslist_id;
                IF V_COUNT != 0 THEN
                    UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '이미 완료처리된 점검은 결과입력 불가' ELSE NVL(message, '') || ', 이미 완료처리된 점검은 결과입력 불가' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --pminspoint_id 검증

            IF C1.pminspoint_id IS NULL OR C1.pminspoint_id = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검항목번호' ELSE NVL(message, '') || ', 필수값 누락: 점검항목번호' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            ELSIF IS_NUMBER(C1.pminspoint_id) != 0 THEN
                SELECT    count(*) INTO V_COUNT
                FROM    TAPMINSPOINT
                WHERE    1=1
                  AND        pmsched_status = 'C' --이미 완료된 건
                  AND        comp_no = V_COMP_NO
                  AND        pminspoint_id = C1.pminspoint_id;
                IF V_COUNT != 0 THEN
                    UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '이미 완료처리된 점검항목은 결과입력 불가' ELSE NVL(message, '') || ', 이미 완료처리된 점검항목은 결과입력 불가' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --점검시작/종료 일자 검증

            IF C1.start_date IS NULL OR C1.start_date = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검시작일자' ELSE NVL(message, '') || ', 필수값 누락: 점검시작일자' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            ELSIF IS_DATE(REPLACE(C1.start_date, '-', '')) = 0 THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검시작일자 형식 오류' ELSE NVL(message, '') || ', 점검시작일자 형식 오류' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            END IF;

            IF C1.end_date IS NULL OR C1.end_date = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검종료일자' ELSE NVL(message, '') || ', 필수값 누락: 점검종료일자' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            ELSIF IS_DATE(REPLACE(C1.end_date, '-', '')) = 0 THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검종료일자 형식 오류' ELSE NVL(message, '') || ', 점검종료일자 형식 오류' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --점검시작/종료 시간 검증

            IF C1.start_time IS NULL OR C1.start_time = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검시작시간' ELSE NVL(message, '') || ', 필수값 누락: 점검시작시간' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            ELSIF LENGTH(REPLACE(C1.start_time, ':', '')) <> 4 THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검시작시간 형식 오류' ELSE NVL(message, '') || ', 점검시작시간 형식 오류' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            ELSIF SUBSTR(C1.start_time, 0, 2) = '24' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검시작시간 형식 오류(24:00 -> 00:00)' ELSE NVL(message, '') || ', 점검시작시간 형식 오류(24:00 -> 00:00)' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            END IF;

            IF C1.end_time IS NULL OR C1.end_time = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검종료시간' ELSE NVL(message, '') || ', 필수값 누락: 점검종료시간' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            ELSIF LENGTH(REPLACE(C1.end_time, ':', '')) <> 4 THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검종료시간 형식 오류' ELSE NVL(message, '') || ', 점검종료시간 형식 오류' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            ELSIF SUBSTR(C1.end_time, 0, 2) = '24' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검종료시간 형식 오류(24:00 -> 00:00)' ELSE NVL(message, '') || ', 점검종료시간 형식 오류(24:00 -> 00:00)' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --점검시간 검증
            IF V_DATETIME_COUNT = 0 THEN --날짜 시간 오류가 없을 때만 계산
                IF TO_DATE((REPLACE(C1.start_date, '-', '')||' '||(REPLACE(C1.start_time, ':', ''))),'YYYYMMDDHH24MISS')
                    > TO_DATE((REPLACE(C1.end_date, '-', '')||' '||(REPLACE(C1.end_time, ':', ''))),'YYYYMMDDHH24MISS') THEN
                    UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '시작일자+시간이 종료일자+시간보다 클 수 없음' ELSE NVL(message, '') || ', 시작일자+시간이 종료일자+시간보다 클 수 없음' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --담당자 검증

            IF C1.emp_no IS NULL OR C1.emp_no = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 담당자' ELSE NVL(message, '') || ', 필수값 누락: 담당자' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            ELSE
                SELECT    count(*) INTO V_COUNT
                FROM    TAEMP
                WHERE    1=1
                  AND        comp_no = V_COMP_NO
                  AND        is_join = 'Y'
                  AND        emp_no = C1.emp_no;
                IF V_COUNT = 0 THEN
                    UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '유효하지 않은 사원번호' ELSE NVL(message, '') || ', 유효하지 않은 사원번호' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --점검결과(pm_point_rslt_status) 검증

            IF C1.check_type IS NULL OR C1.check_type = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검결과' ELSE NVL(message, '') || ', 필수값 누락: 점검결과' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            ELSE
                SELECT    count(*) INTO V_COUNT
                FROM    TACDSYSD
                WHERE    1=1
                  AND        list_type = 'PM_POINT_RSLT_STATUS'
                  AND        CDSYSD_NO = C1.pm_point_rslt_status;
                IF V_COUNT = 0 THEN
                    UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검결과는 코드로 입력(GD, BD)' ELSE NVL(message, '') || ', 점검결과는 코드로 입력(GD, BD)' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --점검값(result_value) 검증

            --혹시 엑셀내용을 수정했을 수 있기 때문에 DB에서 CHECK_TYPE 가져옴
            IF IS_NUMBER(C1.pminslist_id) != 0  AND IS_NUMBER(C1.pminspoint_id) != 0 THEN
                SELECT    z.CHECK_TYPE    INTO V_CHECK_TYPE
                FROM    TAPMINSPOINT x
                            INNER JOIN TAPMPOINT z
                                       ON        x.pm_point_id = z.pm_point_id
                WHERE    1=1
                  AND        x.comp_no = V_COMP_NO
                  AND        x.pminspoint_id = C1.pminspoint_id;
            END IF;

            IF V_CHECK_TYPE = 'VAL' THEN --CHECK_TYPE 수치입력일 경우
                IF C1.result_value IS NULL OR C1.result_value = '' THEN
                    UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 수치판정 구분이 수치입력일 경우 점검값필수' ELSE NVL(message, '') || ', 필수값 누락: 수치판정 구분이 수치입력일 경우 점검값필수' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            ELSE
                IF V_CHECK_TYPE = 'SEN' THEN --CHECK_TYPE 판정일 경우
                    IF C1.result_value IS NOT NULL OR C1.result_value != '' THEN
                        UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '수치판정 구분이 판정일 경우 점검값 입력불가' ELSE NVL(message, '') || ', 수치판정 구분이 판정일 경우 점검값 입력불가' END
                        WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                    END IF;
                END IF;
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
        END LOOP; --유효성검사 끝


    -- DATA update 시작
    FOR C1 IN C_DATA LOOP

            IF C1.IS_SUCCESS = 'Y' THEN    --유효성검사를 통과했을 경우

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --TAPMINSLIST UPDATE
                IF C1.is_first_row = 'Y' THEN  -- 각 pminslist_id별로 첫 번째 데이터만 적용, 나머지 row의 데이터는 버림

                    UPDATE    TAPMINSLIST SET
                        emp_id        = (SELECT    MAX(emp_id)
                                         FROM    TAEMP
                                         WHERE    comp_no = V_COMP_NO
                                           AND        emp_no = C1.emp_no)
                                            ,start_date    = (REPLACE(C1.start_date, '-', ''))
                                            ,start_time    = (REPLACE(C1.start_time, ':', ''))
                                            ,end_date    = (REPLACE(C1.end_date, '-', ''))
                                            ,end_time    = (REPLACE(C1.end_time, ':', ''))
                                            ,dept_id    = (SELECT    DEPT_ID
                                                           FROM    TAEMP
                                                           WHERE    EMP_NO = C1.emp_no)
                                            ,work_time    = ROUND((TO_DATE((REPLACE(C1.end_date, '-', '')||' '||(REPLACE(C1.end_time, ':', ''))),'YYYYMMDDHH24MISS')
                            -TO_DATE((REPLACE(C1.start_date, '-', '')||' '||(REPLACE(C1.start_time, ':', ''))),'YYYYMMDDHH24MISS'))*24*60)
                    WHERE    pminslist_id= C1.pminslist_id
                      AND    comp_no        = V_COMP_NO;

                END IF;

                --------------------------------------------------------------------------------------------------------------------------------------------------

                --TAPMINSPOINT UPDATE
                UPDATE    TAPMINSPOINT SET
                    pm_point_rslt_status    = C1.pm_point_rslt_status
                                         ,result_value            = C1.result_value
                WHERE    pminspoint_id            = C1.pminspoint_id
                  AND        comp_no                    = V_COMP_NO;

                --------------------------------------------------------------------------------------------------------------------------------------------------
                -- DATA update 끝

            END IF;    --IF C1.IS_SUCCESS = 'Y' THEN

        END LOOP; -- DATA update 끝

END; --BEGIN
*/

/* 점검결과 엑셀업로드 프로시저 (수정본) - 점검시간 24:00 오라클 문제 validation 추가
create or replace PROCEDURE SP_MUP_PMINSRESULT (
    V_COMP_NO    varchar2 DEFAULT '100'
,V_USER_NO    varchar2 DEFAULT 'ADMIN'
,V_KEY_ID number DEFAULT 0
) IS

    V_COUNT                number(4);
    V_CHECK_TYPE        varchar2(8); --수치/판정 구분
    V_DATETIME_COUNT    number(18); --날짜 시간 오류 카운트
    V_EXE_TYPE_ID        number(18) ; -- -1이면 오류체크

    CURSOR c_data IS
        SELECT
            trim(pminslist_id) AS pminslist_id
             ,trim(equipdesc) AS equipdesc
             ,trim(pmdesc) AS pmdesc
             ,trim(start_date) AS start_date
             ,trim(start_time) AS start_time
             ,trim(end_date) AS end_date
             ,trim(end_time) AS end_time
             ,trim(work_time) AS work_time
             ,trim(emp_no) AS emp_no
             ,trim(pminspoint_id) AS pminspoint_id
             ,trim(pmPointDesc) AS pmPointDesc
             ,trim(check_type) AS check_type
             ,trim(pm_point_rslt_status) AS pm_point_rslt_status
             ,trim(result_value) AS result_value
             ,trim(check_min) AS check_min
             ,trim(check_basic_val) AS check_basic_val
             ,trim(check_max) AS check_max
             ,trim(uom) AS uom
             ,is_success
             ,skey_id
             ,CASE WHEN skey_id = (MIN(skey_id) OVER(PARTITION BY pminslist_id))
                       THEN 'Y'
                   ELSE 'N' END AS is_first_row
        FROM    TYPMINSRESULT
        WHERE    1=1
          AND        comp_no = V_COMP_NO
          AND     user_no = V_USER_NO
        ORDER BY skey_id ASC;

BEGIN

    -- V_KEY_ID가 -1이면 오류검증 호출이므로 오류검증이 끝나면 종료함.
    IF V_KEY_ID > -1 THEN
        V_EXE_TYPE_ID := V_KEY_ID;
    ELSE
        V_EXE_TYPE_ID := 0;
    END IF;

    --유효성검사
    FOR C1 IN C_DATA LOOP

            UPDATE    TYPMINSRESULT
            SET        is_success = 'Y'
              ,message = ''
            WHERE    comp_no = V_COMP_NO
              AND        user_no = V_USER_NO
              AND        SKEY_ID = C1.SKEY_ID;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --pminslist_id 검증

            IF    C1.pminslist_id IS NULL OR C1.pminslist_id = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 작업결과번호' ELSE NVL(message, '') || ', 필수값 누락: 작업결과번호' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            ELSIF IS_NUMBER(C1.pminslist_id) != 0 THEN
                SELECT    count(*) INTO V_COUNT
                FROM    TAPMINSLIST
                WHERE    1=1
                  AND        pmsched_status = 'C' --이미 완료된 건
                  AND        comp_no = V_COMP_NO
                  AND        pminslist_id = C1.pminslist_id;
                IF V_COUNT != 0 THEN
                    UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '이미 완료처리된 점검은 결과입력 불가' ELSE NVL(message, '') || ', 이미 완료처리된 점검은 결과입력 불가' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --pminspoint_id 검증

            IF C1.pminspoint_id IS NULL OR C1.pminspoint_id = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검항목번호' ELSE NVL(message, '') || ', 필수값 누락: 점검항목번호' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            ELSIF IS_NUMBER(C1.pminspoint_id) != 0 THEN
                SELECT    count(*) INTO V_COUNT
                FROM    TAPMINSPOINT
                WHERE    1=1
                  AND        pmsched_status = 'C' --이미 완료된 건
                  AND        comp_no = V_COMP_NO
                  AND        pminspoint_id = C1.pminspoint_id;
                IF V_COUNT != 0 THEN
                    UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '이미 완료처리된 점검항목은 결과입력 불가' ELSE NVL(message, '') || ', 이미 완료처리된 점검항목은 결과입력 불가' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --점검시작/종료 일자 검증

            IF C1.start_date IS NULL OR C1.start_date = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검시작일자' ELSE NVL(message, '') || ', 필수값 누락: 점검시작일자' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            ELSIF IS_DATE(REPLACE(C1.start_date, '-', '')) = 0 THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검시작일자 형식 오류' ELSE NVL(message, '') || ', 점검시작일자 형식 오류' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            END IF;

            IF C1.end_date IS NULL OR C1.end_date = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검종료일자' ELSE NVL(message, '') || ', 필수값 누락: 점검종료일자' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            ELSIF IS_DATE(REPLACE(C1.end_date, '-', '')) = 0 THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검종료일자 형식 오류' ELSE NVL(message, '') || ', 점검종료일자 형식 오류' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --점검시작/종료 시간 검증

            IF C1.start_time IS NULL OR C1.start_time = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검시작시간' ELSE NVL(message, '') || ', 필수값 누락: 점검시작시간' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            ELSIF LENGTH(REPLACE(C1.start_time, ':', '')) <> 4 THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검시작시간 형식 오류' ELSE NVL(message, '') || ', 점검시작시간 형식 오류' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            ELSIF SUBSTR(C1.start_time, 0, 2) = '24' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검시작시간 형식 오류(24:00 -> 00:00)' ELSE NVL(message, '') || ', 점검시작시간 형식 오류(24:00 -> 00:00)' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            END IF;

            IF C1.end_time IS NULL OR C1.end_time = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검종료시간' ELSE NVL(message, '') || ', 필수값 누락: 점검종료시간' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            ELSIF LENGTH(REPLACE(C1.end_time, ':', '')) <> 4 THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검종료시간 형식 오류' ELSE NVL(message, '') || ', 점검종료시간 형식 오류' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            ELSIF SUBSTR(C1.end_time, 0, 2) = '24' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검종료시간 형식 오류(24:00 -> 00:00)' ELSE NVL(message, '') || ', 점검종료시간 형식 오류(24:00 -> 00:00)' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --점검시간 검증
            IF V_DATETIME_COUNT = 0 THEN --날짜 시간 오류가 없을 때만 계산
                IF TO_DATE((REPLACE(C1.start_date, '-', '')||' '||(REPLACE(C1.start_time, ':', ''))),'YYYYMMDDHH24MISS')
                    > TO_DATE((REPLACE(C1.end_date, '-', '')||' '||(REPLACE(C1.end_time, ':', ''))),'YYYYMMDDHH24MISS') THEN
                    UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '시작일자+시간이 종료일자+시간보다 클 수 없음' ELSE NVL(message, '') || ', 시작일자+시간이 종료일자+시간보다 클 수 없음' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --담당자 검증

            IF C1.emp_no IS NULL OR C1.emp_no = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 담당자' ELSE NVL(message, '') || ', 필수값 누락: 담당자' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            ELSE
                SELECT    count(*) INTO V_COUNT
                FROM    TAEMP
                WHERE    1=1
                  AND        comp_no = V_COMP_NO
                  AND        is_join = 'Y'
                  AND        emp_no = C1.emp_no;
                IF V_COUNT = 0 THEN
                    UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '유효하지 않은 사원번호' ELSE NVL(message, '') || ', 유효하지 않은 사원번호' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --점검결과(pm_point_rslt_status) 검증

            IF C1.check_type IS NULL OR C1.check_type = '' THEN
                UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검결과' ELSE NVL(message, '') || ', 필수값 누락: 점검결과' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            ELSE
                SELECT    count(*) INTO V_COUNT
                FROM    TACDSYSD
                WHERE    1=1
                  AND        list_type = 'PM_POINT_RSLT_STATUS'
                  AND        CDSYSD_NO = C1.pm_point_rslt_status;
                IF V_COUNT = 0 THEN
                    UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검결과는 코드로 입력(GD, BD)' ELSE NVL(message, '') || ', 점검결과는 코드로 입력(GD, BD)' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --점검값(result_value) 검증

            --혹시 엑셀내용을 수정했을 수 있기 때문에 DB에서 CHECK_TYPE 가져옴
            IF IS_NUMBER(C1.pminslist_id) != 0  AND IS_NUMBER(C1.pminspoint_id) != 0 THEN
                SELECT    z.CHECK_TYPE    INTO V_CHECK_TYPE
                FROM    TAPMINSPOINT x
                            INNER JOIN TAPMPOINT z
                                       ON        x.pm_point_id = z.pm_point_id
                WHERE    1=1
                  AND        x.comp_no = V_COMP_NO
                  AND        x.pminspoint_id = C1.pminspoint_id;
            END IF;

            IF V_CHECK_TYPE = 'VAL' THEN --CHECK_TYPE 수치입력일 경우
                IF C1.result_value IS NULL OR C1.result_value = '' THEN
                    UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 수치판정 구분이 수치입력일 경우 점검값필수' ELSE NVL(message, '') || ', 필수값 누락: 수치판정 구분이 수치입력일 경우 점검값필수' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            ELSE
                IF V_CHECK_TYPE = 'SEN' THEN --CHECK_TYPE 판정일 경우
                    IF C1.result_value IS NOT NULL OR C1.result_value != '' THEN
                        UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '수치판정 구분이 판정일 경우 점검값 입력불가' ELSE NVL(message, '') || ', 수치판정 구분이 판정일 경우 점검값 입력불가' END
                        WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                    END IF;
                END IF;
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
        END LOOP; --유효성검사 끝


    -- DATA update 시작
    FOR C1 IN C_DATA LOOP

            IF C1.IS_SUCCESS = 'Y' THEN    --유효성검사를 통과했을 경우

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --TAPMINSLIST UPDATE
                IF C1.is_first_row = 'Y' THEN  -- 각 pminslist_id별로 첫 번째 데이터만 적용, 나머지 row의 데이터는 버림

                    UPDATE    TAPMINSLIST SET
                        emp_id        = (SELECT    MAX(emp_id)
                                         FROM    TAEMP
                                         WHERE    comp_no = V_COMP_NO
                                           AND        emp_no = C1.emp_no)
                                            ,start_date    = (REPLACE(C1.start_date, '-', ''))
                                            ,start_time    = (REPLACE(C1.start_time, ':', ''))
                                            ,end_date    = (REPLACE(C1.end_date, '-', ''))
                                            ,end_time    = (REPLACE(C1.end_time, ':', ''))
                                            ,dept_id    = (SELECT    DEPT_ID
                                                           FROM    TAEMP
                                                           WHERE    EMP_NO = C1.emp_no)
                                            ,work_time    = ROUND((TO_DATE((REPLACE(C1.end_date, '-', '')||' '||(REPLACE(C1.end_time, ':', ''))),'YYYYMMDDHH24MISS')
                            -TO_DATE((REPLACE(C1.start_date, '-', '')||' '||(REPLACE(C1.start_time, ':', ''))),'YYYYMMDDHH24MISS'))*24*60)
                    WHERE    pminslist_id= C1.pminslist_id
                      AND    comp_no        = V_COMP_NO;

                END IF;

                --------------------------------------------------------------------------------------------------------------------------------------------------

                --TAPMINSPOINT UPDATE
                UPDATE    TAPMINSPOINT SET
                    pm_point_rslt_status    = C1.pm_point_rslt_status
                                         ,result_value            = C1.result_value
                WHERE    pminspoint_id            = C1.pminspoint_id
                  AND        comp_no                    = V_COMP_NO;

                --------------------------------------------------------------------------------------------------------------------------------------------------
                -- DATA update 끝

            END IF;    --IF C1.IS_SUCCESS = 'Y' THEN

        END LOOP; -- DATA update 끝

END; --BEGIN
*/

/** 2025-11-203 jwchoi_0201 최지원 */
ALTER TABLE TASTEQPOINT ADD MIN_ARITH_VAL NUMBER;
ALTER TABLE TASTEQPOINT ADD MAX_ARITH_VAL NUMBER;
COMMENT ON COLUMN TASTEQPOINT.MIN_ARITH_VAL IS '하한값(최종)';
COMMENT ON COLUMN TASTEQPOINT.MAX_ARITH_VAL IS '상한값(최종)';
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TASTEQPOINT'),'TASTEQPOINT', 'MIN_ARITH_VAL','하한값(최종)','number','18','16','','','','','','',to_char(sysdate,'yyyymmdd'),'Y');
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,IS_SEQUENCE,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,IS_NOTNULL,CREDATE,IS_USE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TASTEQPOINT'),'TASTEQPOINT', 'MAX_ARITH_VAL','상한값(최종)','number','18','17','','','','','','',to_char(sysdate,'yyyymmdd'),'Y');

update talang set key_name = '상한값', basic_key_name = '상한값',site_type = '', version_info = '',  upd_date = to_char(sysdate,'yyyymmdd'), is_comm_js_use='N' ,use_web='', use_android='Y' where lang = 'ko' and key_type =  'LABEL' and key_no =  'checkMax' ;
update talang set key_name = '하한값', basic_key_name = '하한값',site_type = '', version_info = '',  upd_date = to_char(sysdate,'yyyymmdd'), is_comm_js_use='N' ,use_web='', use_android='Y' where lang = 'ko' and key_type =  'LABEL' and key_no =  'checkMin' ;
update talang set key_name = '최초표준값', basic_key_name = '최초표준값',site_type = '', version_info = '',  upd_date = to_char(sysdate,'yyyymmdd'), is_comm_js_use='N' ,use_web='Y', use_android='' where lang = 'ko' and key_type =  'LABEL' and key_no =  'firstStdValue' ;
update talang set key_name = '표준값(수정값최종)', basic_key_name = '표준값(수정값최종)',site_type = '', version_info = '',  upd_date = to_char(sysdate,'yyyymmdd'), is_comm_js_use='N' ,use_web='Y', use_android='' where lang = 'ko' and key_type =  'LABEL' and key_no =  'modVal' ;
update talang set key_name = '표준값(이전값)', basic_key_name = '표준값이전값)',site_type = '', version_info = '',  upd_date = to_char(sysdate,'yyyymmdd'), is_comm_js_use='N' ,use_web='N', use_android='' where lang = 'ko' and key_type =  'LABEL' and key_no =  'preVal' ;

insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1033','하한값(최종)',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','하한값(최종)');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1034','상한값(최종)',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','상한값(최종)');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1035','하한값(최초)',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','하한값(최초)');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1036','상한값(최초)',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','상한값(최초)');

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='workPmListFInfoPointDetail') , 'workPmListFinfoDetailDTO.minArithVal', '하한값(최종)', 'N', '064', 'Y', 'LABEL', 'Z180.1033', 'N',   'Y',  'workPmListFInfoPointDetail',  'Y',  'DREAM',  '1.00',  'LABEL',  'Z180.1033', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='workPmListFInfoPointDetail') , 'workPmListFinfoDetailDTO.maxArithVal', '상한값(최종)', 'N', '066', 'Y', 'LABEL', 'Z180.1034', 'N',   'Y',  'workPmListFInfoPointDetail',  'Y',  'DREAM',  '1.00',  'LABEL',  'Z180.1034', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='030',key_type='LABEL',key_no='checkBasisVal',site_type='DREAM',basic_key_type='LABEL',basic_key_no='checkBasisVal' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.fitBasis';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='032',key_type='LABEL',key_no='firstStdValue',site_type='DREAM',basic_key_type='LABEL',basic_key_no='firstStdValue' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.firstStdValue';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='034',key_type='LABEL',key_no='preVal',site_type='DREAM',basic_key_type='LABEL',basic_key_no='preVal' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.modVal';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='038',key_type='LABEL',key_no='modVal',site_type='DREAM',basic_key_type='LABEL',basic_key_no='modVal' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.checkBasisVal';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='040',key_type='LABEL',key_no='Z180.1035',site_type='DREAM',basic_key_type='LABEL',basic_key_no='Z180.1035' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.checkMin';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='050',key_type='LABEL',key_no='Z180.1036',site_type='DREAM',basic_key_type='LABEL',basic_key_no='Z180.1036' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.checkMax';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='060',key_type='LABEL',key_no='minArithType',site_type='DREAM',basic_key_type='LABEL',basic_key_no='minArithType' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'workPmListFinfoDetailDTO.minArithTypeDesc';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='062',key_type='LABEL',key_no='maxArithType',site_type='DREAM',basic_key_type='LABEL',basic_key_no='maxArithType' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'workPmListFinfoDetailDTO.maxArithTypeDesc';

update tapggridcol set ord_no ='110' , key_type = 'LABEL', key_no ='ISDELCHECK' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='ISDELCHECK', width='60' ,type='ch' ,align='center' ,sort='ch' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='선택' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'ISDELCHECK' ;
update tapggridcol set ord_no ='120' , key_type = 'LABEL', key_no ='seqNo' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='seqNo', width='60' ,type='cntr' ,align='center' ,sort='str' ,hidden='true' ,system_col='N' ,display_yn='N' ,description='순번' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'SEQNO' ;
update tapggridcol set ord_no ='130' , key_type = 'LABEL', key_no ='pmGroupNo' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='pmGroupNo', width='40' ,type='ro' ,align='center' ,sort='str' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='점검그룹번호' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'PMGROUPNO' ;
update tapggridcol set ord_no ='140' , key_type = 'LABEL', key_no ='pmStepNum' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='pmStepNum', width='40' ,type='ro' ,align='center' ,sort='str' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='점검순서' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'STEPNUM' ;
update tapggridcol set ord_no ='150' , key_type = 'LABEL', key_no ='asmb' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='asmb', width='100' ,type='ro' ,align='center' ,sort='str' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='점검코드' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'EQASMBDESC' ;
update tapggridcol set ord_no ='160' , key_type = 'LABEL', key_no ='checkPoint' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='checkPoint', width='200' ,type='ro' ,align='left' ,sort='str' ,hidden='true' ,system_col='N' ,display_yn='Y' ,description='점검항목' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'CHECKPOINT' ;
update tapggridcol set ord_no ='170' , key_type = 'LABEL', key_no ='checkMethod' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='checkMethod', width='300' ,type='ro' ,align='left' ,sort='str' ,hidden='true' ,system_col='N' ,display_yn='N' ,description='점검방법' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'CHECKMETHOD' ;
update tapggridcol set ord_no ='180' , key_type = 'LABEL', key_no ='checkBasisVal' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='checkBasisVal', width='100' ,type='ro' ,align='left' ,sort='str' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='표준치' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'FITBASIS' ;
update tapggridcol set ord_no ='190' , key_type = 'LABEL', key_no ='checkType' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='checkType', width='100' ,type='ro' ,align='left' ,sort='str' ,hidden='true' ,system_col='N' ,display_yn='N' ,description='수치/판정 구분' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'CHECKTYPEDESC' ;
update tapggridcol set ord_no ='200' , key_type = 'LABEL', key_no ='initValue' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='initValue', width='80' ,type='ro' ,align='center' ,sort='str' ,hidden='true' ,system_col='N' ,display_yn='N' ,description='표준값(이전값)' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'MODVAL' ;
update tapggridcol set ord_no ='210' , key_type = 'LABEL', key_no ='checkMin' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='checkMin', width='80' ,type='ro' ,align='center' ,sort='str' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='하한값' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'CHECKMIN' ;
update tapggridcol set ord_no ='220' , key_type = 'LABEL', key_no ='checkMax' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='checkMax', width='80' ,type='ro' ,align='center' ,sort='str' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='상한값' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'CHECKMAX' ;
update tapggridcol set ord_no ='230' , key_type = 'LABEL', key_no ='uom' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='uom', width='58' ,type='ro' ,align='center' ,sort='str' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='단위' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'UOM' ;
update tapggridcol set ord_no ='240' , key_type = 'LABEL', key_no ='initBasisVal' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='initBasisVal', width='80' ,type='ro' ,align='center' ,sort='str' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='측정치' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'INITBASISVAL' ;
update tapggridcol set ord_no ='250' , key_type = 'LABEL', key_no ='modDate' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='modDate', width='80' ,type='datero' ,align='center' ,sort='str' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='수정일자' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'MODDATE' ;
update tapggridcol set ord_no ='260' , key_type = 'LABEL', key_no ='modReason' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='modReason', width='80' ,type='ro' ,align='left' ,sort='str' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='수정사유' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'MODREASON' ;
update tapggridcol set ord_no ='270' , key_type = 'LABEL', key_no ='lastPmResult' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='lastPmResult', width='60' ,type='ro' ,align='left' ,sort='str' ,hidden='true' ,system_col='N' ,display_yn='Y' ,description='최종점검결과값' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'LASTPMRESULT' ;
update tapggridcol set ord_no ='280' , key_type = 'LABEL', key_no ='modVal' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='modVal', width='62' ,type='ro' ,align='right' ,sort='str' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='표준값(수정값최종)' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'CHECKBASISVAL' ;
update tapggridcol set ord_no ='290' , key_type = 'LABEL', key_no ='cycleDesc' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='cycleDesc', width='80' ,type='ro' ,align='center' ,sort='str' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='주기' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'CYCLE' ;
update tapggridcol set ord_no ='910' , key_type = 'LABEL', key_no ='Z180.1009' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='Z180.1009', width='100' ,type='ro' ,align='center' ,sort='str' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='점검번호' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'pmPointNo' ;
update tapggridcol set ord_no ='990' , key_type = '', key_no ='' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='' , basic_key_no ='', width='60' ,type='ro' ,align='left' ,sort='str' ,hidden='true' ,system_col='Y' ,display_yn='N' ,description='' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'PMPOINTID' ;
update tapggridcol set ord_no ='990' , key_type = 'LABEL', key_no ='isActive' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='isActive', width='60' ,type='ro' ,align='left' ,sort='str' ,hidden='true' ,system_col='N' ,display_yn='N' ,description='시행여부' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'ISACTIVE' ;

INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'workPmListDInsPointDetail') ,   (select button_id from tabutton where button_no = 'CLOSE') , 'DETAIL', '130', 'Y', 'N', 'Y', 'N', 'CLOSE', 'BUTTON', 'workPmListDInsPointDetail', 'CLOSE', 'DREAM', '2.00', 'BUTTON', 'CLOSE',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));
update TAPGBTN set remark = '저장', ord_no = '110' ,is_use = 'Y' ,is_chkauth = 'Y' ,key_type = 'BUTTON',key_no = 'SAVE', file_name = 'workPmListDInsPointDetail', button_no = 'SAVE'  ,version_info = '2.00',basic_key_type = 'BUTTON', basic_key_no = 'SAVE', upd_date= to_char(sysdate,'yyyymmddhh24miss') , SITE_TYPE='DREAM' where page_id =   (select page_id from tapage where file_name = 'workPmListDInsPointDetail')   and button_id =   (select button_id from tabutton where button_no = 'SAVE')      and button_loc = 'DETAIL' ;
update TAPGBTN set remark = 'Setting', ord_no = '120' ,is_use = 'Y' ,is_chkauth = 'N' ,key_type = 'BUTTON',key_no = 'SETTING', file_name = 'workPmListDInsPointDetail', button_no = 'COLSETTING'  ,version_info = '2.00',basic_key_type = 'BUTTON', basic_key_no = 'SETTING', upd_date= to_char(sysdate,'yyyymmddhh24miss') , SITE_TYPE='DREAM' where page_id =   (select page_id from tapage where file_name = 'workPmListDInsPointDetail')   and button_id =   (select button_id from tabutton where button_no = 'COLSETTING')      and button_loc = 'DETAIL' ;
update TAPGBTN set remark = '닫기', ord_no = '130' ,is_use = 'Y' ,is_chkauth = 'N' ,key_type = 'BUTTON',key_no = 'CLOSE', file_name = 'workPmListDInsPointDetail', button_no = 'CLOSE'  ,version_info = '2.00',basic_key_type = 'BUTTON', basic_key_no = 'CLOSE', upd_date= to_char(sysdate,'yyyymmddhh24miss') , SITE_TYPE='DREAM' where page_id =   (select page_id from tapage where file_name = 'workPmListDInsPointDetail')   and button_id =   (select button_id from tabutton where button_no = 'CLOSE')      and button_loc = 'DETAIL' ;

update talang set key_name = '상한,하한 계산값이 있는 경우 최초표준값은 필수 입력입니다.', basic_key_name = '상한,하한 계산값이 있는 경우 최초표준값은 필수 입력입니다.',site_type = '', version_info = '',  upd_date = to_char(sysdate,'yyyymmddhh24miss'), is_comm_js_use='N' ,use_web='Y', use_android='' where lang = 'ko' and key_type =  'MESSAGE' and key_no =  'MSG056' ;

/** 2026-01-27 공항공사(kac) 고객사-운영 반영 */

/** 2026-01-28 seunghyun_393 남승현 */
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1038','제개정일자',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','제개정일자');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1039','제개정 담당부서',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','제개정 담당부서');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1040','제개정 담당자',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','제개정 담당자');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1041','제개정내용',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','제개정내용');
UPDATE tapggridcol c SET c.key_no = CASE UPPER(c.column_id) WHEN 'WRKDATE' THEN 'Z180.1038' WHEN 'WRKDEPTDESC' THEN 'Z180.1039' WHEN 'WRKEMPDESC' THEN 'Z180.1040' WHEN 'REVDESC' THEN 'Z180.1041' ELSE c.key_no END, c.upd_date = TO_CHAR(SYSDATE,'YYYYMMDDHH24MISS') WHERE c.pggrid_id = (SELECT g.pggrid_id FROM tapggrid g WHERE g.page_id = (SELECT p.page_id FROM tapage p WHERE p.file_name = 'commRevHistList') AND g.grid_obj_id = 'gridbox') AND UPPER(c.column_id) IN ('WRKDATE','WRKDEPTDESC','WRKEMPDESC','REVDESC');

/** 2026-01-28 jwchoi_392 최지원 */
ALTER TABLE TAPMPOINT ADD FIRST_FIT_BASIS varchar2(200) ;
COMMENT ON COLUMN TAPMPOINT.FIRST_FIT_BASIS IS '최초 적정기준';
INSERT INTO TATABCOL(TABCOL_ID, TABLE_ID, TABLE_NAME, COLUMN_NAME, DESCRIPTION, DATA_TYPE, DATA_LENGTH , ORD_NO, IS_SYSTEM,REF_TABLE_NAME, REF_COLUMN_NAME,REMARK,CREDATE)   VALUES(SQATABCOL_ID.NEXTVAL, (SELECT TABLE_ID FROM TATABLE WHERE TABLE_NAME='TAPMPOINT'),'TAPMPOINT', 'FIRST_FIT_BASIS','최초 적정기준','varchar2','200','33','','','텍스트','',to_char(sysdate,'yyyymmdd'));

insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1037','최초 표준치',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','최초 표준치');
insert into talang(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) values(sqalang_id.nextval, 'ko','LABEL','Z180.1042','표준치(최종)',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'Z180','','표준치(최종)');

INSERT INTO TAPGFIELD (pgfield_id, page_id, field_id, description, hidden_yn, ord_no, display_yn, key_type, key_no, check_yn, readonly_yn, file_name, system_yn, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgfield_id.nextval,  (select page_id from tapage where file_name='workPmListFInfoPointDetail') , 'maPmMstrPointDetailDTO.firstFitBasis', '최초 표준치', 'N', '029', 'Y', 'LABEL', 'Z180.1037', 'N',   'N',  'workPmListFInfoPointDetail',  'N',  'SITE',  '1.00',  'LABEL',  'Z180.1037', to_char(sysdate,'yyyymmddhh24miss'), to_char(sysdate,'yyyymmddhh24miss'));
insert into tapggridcol(pggridcol_id,pggrid_id,column_id,ord_no,key_no,width,type,align,sort,hidden,key_type,system_col,description,file_name,grid_obj_id,table_name,column_name,site_type,version_info,basic_key_type,basic_key_no,cre_date,upd_date ,display_yn)  values( sqapggridcol_id.nextval , (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ),'firstFitBasis','185','Z180.1037','100','ro','left','str','false','LABEL','N','최초 표준치','workPmListFInfoPointList','gridbox','','','DREAM','1.00','LABEL','Z180.1037',to_char(sysdate,'yyyymmddhh24miss'),to_char(sysdate,'yyyymmddhh24miss'),'Y' );
update tapggridcol set ord_no ='185' , key_type = 'LABEL', key_no ='Z180.1037' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='Z180.1037', width='100' ,type='ro' ,align='left' ,sort='str' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='최초 표준치' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'firstFitBasis' ;
update tapggridcol set ord_no ='180' , key_type = 'LABEL', key_no ='checkBasisVal' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='checkBasisVal', width='100' ,type='ro' ,align='left' ,sort='str' ,hidden='true' ,system_col='N' ,display_yn='N' ,description='표준치' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'FITBASIS' ;
update tapggridcol set ord_no ='160' , key_type = 'LABEL', key_no ='checkPoint' , site_type ='DREAM', version_info ='1.00' , basic_key_type ='LABEL' , basic_key_no ='checkPoint', width='200' ,type='ro' ,align='left' ,sort='str' ,hidden='false' ,system_col='N' ,display_yn='Y' ,description='점검항목' ,file_name='workPmListFInfoPointList' ,grid_obj_id='gridbox' ,table_name='' ,column_name='' , upd_date =to_char(sysdate,'yyyymmddhh24miss')  where pggrid_id = (select pggrid_id from tapggrid where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointList')   and grid_obj_id = 'gridbox' ) and column_id = 'CHECKPOINT' ;

-- 필드 정렬
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='Y',readonly_yn='N',ord_no='110',key_type='LABEL',key_no='pmGroupNo',site_type='DREAM',basic_key_type='LABEL',basic_key_no='pmGroupNo' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.pmGroupNo';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='Y',ord_no='120',key_type='LABEL',key_no='Z180.1009',site_type='DREAM',basic_key_type='LABEL',basic_key_no='Z180.1009' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.pmPointNo';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='Y',readonly_yn='N',ord_no='130',key_type='LABEL',key_no='pmStepNum',site_type='DREAM',basic_key_type='LABEL',basic_key_no='pmStepNum' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.stepNum';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='140',key_type='LABEL',key_no='pmAsmb',site_type='DREAM',basic_key_type='LABEL',basic_key_no='pmAsmb' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.eqAsmbDesc';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='Y',readonly_yn='N',ord_no='150',key_type='LABEL',key_no='checkPoint',site_type='DREAM',basic_key_type='LABEL',basic_key_no='checkPoint' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.checkPoint';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='Y',readonly_yn='N',ord_no='160',key_type='LABEL',key_no='checkType',site_type='DREAM',basic_key_type='LABEL',basic_key_no='checkType' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.checkTypeDesc';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='170',key_type='LABEL',key_no='Z180.1037',site_type='DREAM',basic_key_type='LABEL',basic_key_no='Z180.1037' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.firstFitBasis';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='180',key_type='LABEL',key_no='Z180.1042',site_type='DREAM',basic_key_type='LABEL',basic_key_no='Z180.1042' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.fitBasis';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='190',key_type='LABEL',key_no='initBasisVal',site_type='DREAM',basic_key_type='LABEL',basic_key_no='initBasisVal' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.initBasisVal';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='200',key_type='LABEL',key_no='firstStdValue',site_type='DREAM',basic_key_type='LABEL',basic_key_no='firstStdValue' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.firstStdValue';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='210',key_type='LABEL',key_no='preVal',site_type='DREAM',basic_key_type='LABEL',basic_key_no='preVal' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.modVal';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='220',key_type='LABEL',key_no='modVal',site_type='DREAM',basic_key_type='LABEL',basic_key_no='modVal' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.checkBasisVal';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='230',key_type='LABEL',key_no='Z180.1035',site_type='DREAM',basic_key_type='LABEL',basic_key_no='Z180.1035' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.checkMin';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='240',key_type='LABEL',key_no='Z180.1036',site_type='DREAM',basic_key_type='LABEL',basic_key_no='Z180.1036' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.checkMax';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='250',key_type='LABEL',key_no='minArithType',site_type='DREAM',basic_key_type='LABEL',basic_key_no='minArithType' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'workPmListFinfoDetailDTO.minArithTypeDesc';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='260',key_type='LABEL',key_no='maxArithType',site_type='DREAM',basic_key_type='LABEL',basic_key_no='maxArithType' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'workPmListFinfoDetailDTO.maxArithTypeDesc';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='Y',ord_no='270',key_type='LABEL',key_no='Z180.1033',site_type='DREAM',basic_key_type='LABEL',basic_key_no='Z180.1033' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'workPmListFinfoDetailDTO.minArithVal';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='Y',ord_no='280',key_type='LABEL',key_no='Z180.1034',site_type='DREAM',basic_key_type='LABEL',basic_key_no='Z180.1034' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'workPmListFinfoDetailDTO.maxArithVal';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='290',key_type='LABEL',key_no='modReason',site_type='DREAM',basic_key_type='LABEL',basic_key_no='modReason' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.modReasonDesc';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='300',key_type='LABEL',key_no='modDate',site_type='DREAM',basic_key_type='LABEL',basic_key_no='modDate' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.modDate';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='310',key_type='LABEL',key_no='uom',site_type='DREAM',basic_key_type='LABEL',basic_key_no='uom' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.uom';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='320',key_type='LABEL',key_no='cycleDesc',site_type='DREAM',basic_key_type='LABEL',basic_key_no='cycleDesc' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'workPmListFinfoDetailDTO.cycle';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='330',key_type='LABEL',key_no='isStopEq',site_type='DREAM',basic_key_type='LABEL',basic_key_no='isStopEq' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'workPmListFinfoDetailDTO.isStopeq';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='340',key_type='LABEL',key_no='finsTypeDesc',site_type='DREAM',basic_key_type='LABEL',basic_key_no='finsTypeDesc' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'workPmListFinfoDetailDTO.finsTypeDesc';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='350',key_type='LABEL',key_no='isFuncins',site_type='DREAM',basic_key_type='LABEL',basic_key_no='isFuncins' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'workPmListFinfoDetailDTO.isFuncins';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='360',key_type='LABEL',key_no='scheduleTypeDesc',site_type='DREAM',basic_key_type='LABEL',basic_key_no='scheduleTypeDesc' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'workPmListFinfoDetailDTO.scheduleTypeDesc';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='Y'  ,check_yn='N',readonly_yn='N',ord_no='370',key_type='LABEL',key_no='isPrint',site_type='DREAM',basic_key_type='LABEL',basic_key_no='isPrint' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.isPrint';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='N'  ,check_yn='N',readonly_yn='N',ord_no='380',key_type='LABEL',key_no='isActive',site_type='DREAM',basic_key_type='LABEL',basic_key_no='isActive' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.isActive';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='N'  ,check_yn='N',readonly_yn='N',ord_no='390',key_type='LABEL',key_no='remark',site_type='DREAM',basic_key_type='LABEL',basic_key_no='remark' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.remark';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='N'  ,check_yn='N',readonly_yn='N',ord_no='400',key_type='LABEL',key_no='usage',site_type='DREAM',basic_key_type='LABEL',basic_key_no='usage' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'workPmListFinfoDetailDTO.usage';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='N'  ,check_yn='N',readonly_yn='N',ord_no='410',key_type='LABEL',key_no='isForcePm',site_type='DREAM',basic_key_type='LABEL',basic_key_no='isForcePm' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'workPmListFinfoDetailDTO.isForce';
update tapgfield set version_info='1.00',system_yn='N',hidden_yn='N',display_yn ='N'  ,check_yn='N',readonly_yn='N',ord_no='420',key_type='LABEL',key_no='checkMethod',site_type='DREAM',basic_key_type='LABEL',basic_key_no='checkMethod' ,field_option='' ,upd_date= to_char(sysdate,'yyyymmddhh24miss') where page_id =  (select page_id from tapage where file_name='workPmListFInfoPointDetail')  and field_id = 'maPmMstrPointDetailDTO.checkMethod';

-- 표준치 값에 최초 표준치 마이그레이션 작업
--------------------테이블 백업 후 update 스크립트 실행--------------------
---- backup ----
create table tapmpoint_260128_bak as
select * from  tapmpoint where fit_basis is not null;
---- update ----
-- update tapmpoint set FIRST_FIT_BASIS = FIT_BASIS where fit_basis is not null;
----------------------------------------------------------------------

/** 2026-01-30 공항공사(kac) 고객사-운영 반영 */

/** 2026-02-02 jwchoi_0368 최지원 */
insert into TAEXCELTAB(exceltab_id, exceltab_no, description, table_name, upload_pgm_name, excellist_status, is_use,remark) values(sqaexceltab_id.nextval,'Z180E102','Z180E102_기술성능기록부점검항목일괄등록','TYZ180E102_EXCEL','SP_MUP_TYZ180E102','W','Y','기술성능기록부점검항목일괄등록') ;

INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'11000','예방점검번호*','PM_NO','예방점검번호','STRING','20','예방점검번호, 필수','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'12000','점검그룹번호*','PM_GROUP_NO','점검그룹번호','STRING','20','숫자만, 필수','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'13000','점검순서*','STEP_NUM','점검순서','STRING','10','숫자만, 필수','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'14000','점검코드','EQASMB_DESC','점검코드','STRING','200','텍스트','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'15000','점검항목*','CHECK_POINT','점검항목','STRING','300','텍스트, 필수','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'16000','수치/판정 구분*','CHECK_TYPE','수치/판정 구분','STRING','20','SEN,VAL중 선택,SEN:판정,VAL:수치, 필수','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'17000','최초 표준치','FIRST_FIT_BASIS','최초 표준치','STRING','200','텍스트','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'18000','표준치(최종)','FIT_BASIS','표준치(최종)','STRING','20','숫자만','Y','N','N');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'19000','측정치','INIT_BASIS_VAL','측정치','STRING','20','텍스트','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'20000','최초표준값','FIRST_STD_VALUE','최초표준값','STRING','20','숫자만','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'21000','표준치(이전값)','MOD_VAL','표준치(이전값)','STRING','20','숫자만','Y','N','N');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'22000','표준치(수정값최종)','CHECK_BASIS_VAL','표준치(수정값최종)','STRING','20','숫자만','Y','N','N');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'23000','하한값(최초)','CHECK_MIN','하한값(최초)','STRING','20','숫자만','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'24000','상한값(최초)','CHECK_MAX','상한값(최초)','STRING','20','숫자만','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'25000','하한계산식(부호)','MIN_ARITH_TYPE','하한계산식(부호)','STRING','20','P,M,T,D중 선택,P:+,M:-,T:X,D:/','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'26000','하한계산식(숫자)','MIN_ARITH','하한계산식(숫자)','STRING','20','숫자만','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'27000','상한계산식(부호)','MAX_ARITH_TYPE','상한계산식(부호)','STRING','20','P,M,T,D중 선택,P:+, M:-, T:X, D:/','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'28000','상한계산식(숫자)','MAX_ARITH','상한계산식(숫자)','STRING','20','숫자만','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'29000','단위','UOM','단위','STRING','20','텍스트','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'30000','주기','CYCLE','주기','STRING','10','숫자만','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'31000','주기구분(D/W/M/Y)','PERIOD_TYPE','주기구분(D/W/M/Y)','STRING','5','D,W,M,Y중 선택,D:일,W:주,M:월,Y:년','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'32000','운용중지항목','IS_STOPEQ','운용중지항목','STRING','5','Y/N','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'33000','비행/무선국 검사 항목속성','FINS_TYPE','비행/무선국 검사 항목속성','STRING','20','FR,FRN,R,RADIO중에 선택,FR:비행전후검사(결과반영),FRN:비행전후검사(반영없음),R:비행검사결과,RADIO:무선국검사','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'34000','성능확인점검항목','IS_FUNCINS','성능확인점검항목','STRING','5','Y/N','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'35000','TBM/CBM/UBM구분','SCHEDULE_TYPE','TBM/CBM/UBM구분','STRING','5','미지정시 T','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E102'),'36000','출력여부','IS_PRINT','출력여부','STRING','5','Y/N, 미지정시 Y','Y','N','Y');

--------------------------------------------------------------------------------
---------- consult 페이지 > 업로드데이터 설정 > Z180E102 확정 후 스크립트 실행!!!
--------------------------------------------------------------------------------
create or replace PROCEDURE SP_MUP_TYZ180E102 (
    V_COMP_NO  varchar2 DEFAULT '100'
    ,V_USER_NO varchar2 DEFAULT 'ADMIN'
    ,V_KEY_ID  number   DEFAULT 0
) IS

    V_COUNT             number(4);
    V_USER_ID           number(18);
    V_UPLOAD_EMP_ID     number(18);
    V_CUR_DATE          varchar2(8);
    V_CUR_TIME          varchar2(20);

    V_NULL              varchar2(20);
    V_EXE_TYPE_ID       number(18) ; -- -1이면 오류체크

    V_ACTIVE_STATUS     varchar2(20);
    V_WO_TYPE           varchar2(20);
    V_WORK_KIND         varchar2(20);

    V_PM_POINT_ID       NUMBER(18);
    V_PM_POINT_NO       VARCHAR2(30);

    -- TAPMPOINT
    V_PM_ID             number(18);
    V_STEP_NUM          number(18);
    V_CHECK_TYPE        varchar2(20);
    V_FIRST_STD_VALUE   number;
    V_CHECK_BASIS_VAL   number;
    V_CHECK_MIN         number;
    V_CHECK_MAX         number;

    -- TASTEQPOINT
    V_MIN_ARITH         number;
    V_MAX_ARITH         number;
    V_CYCLE             number(5);
    V_SCHEDULE_TYPE     varchar2(20) DEFAULT 'T';
    V_IS_PRINT          varchar2(20) DEFAULT 'Y';
    V_MIN_ARITH_VAL     number;
    V_MAX_ARITH_VAL     number;

    -- 계산식 적용할 표준값(최초/최종)
    V_BASIS_VAL         number;

    -- 기존 삭제여부
    V_IS_CLEAR          varchar2(20);

    -- 실패 COUNT
    V_FAIL_CNT          number;


    CURSOR C_DATA IS
        SELECT
            *
        FROM (
                 SELECT
                     UPPER(TRIM(PM_NO))                AS PM_NO
                      ,TRIM(PM_GROUP_NO)               AS PM_GROUP_NO
                      ,TRIM(STEP_NUM)                  AS STEP_NUM
                      ,TRIM(EQASMB_DESC)               AS EQASMB_DESC
                      ,TRIM(CHECK_POINT)               AS CHECK_POINT
                      ,UPPER(TRIM(CHECK_TYPE))         AS CHECK_TYPE
                      ,TRIM(FIRST_FIT_BASIS)           AS FIRST_FIT_BASIS
                      ,TRIM(FIT_BASIS)                 AS FIT_BASIS
                      ,TRIM(INIT_BASIS_VAL)            AS INIT_BASIS_VAL
                      ,TRIM(FIRST_STD_VALUE)           AS FIRST_STD_VALUE
                      ,TRIM(CHECK_BASIS_VAL)           AS CHECK_BASIS_VAL
                      ,TRIM(CHECK_MIN)                 AS CHECK_MIN
                      ,TRIM(CHECK_MAX)                 AS CHECK_MAX
                      ,UPPER(TRIM(MIN_ARITH_TYPE))     AS MIN_ARITH_TYPE
                      ,UPPER(TRIM(MIN_ARITH))          AS MIN_ARITH
                      ,UPPER(TRIM(MAX_ARITH_TYPE))     AS MAX_ARITH_TYPE
                      ,UPPER(TRIM(MAX_ARITH))          AS MAX_ARITH
                      ,TRIM(UOM)                       AS UOM
                      ,TRIM(CYCLE)                     AS CYCLE
                      ,UPPER(TRIM(PERIOD_TYPE))        AS PERIOD_TYPE
                      ,UPPER(TRIM(IS_STOPEQ))          AS IS_STOPEQ
                      ,UPPER(TRIM(FINS_TYPE))          AS FINS_TYPE
                      ,UPPER(TRIM(IS_FUNCINS))         AS IS_FUNCINS
                      ,UPPER(TRIM(SCHEDULE_TYPE))      AS SCHEDULE_TYPE
                      ,UPPER(TRIM(IS_PRINT))           AS IS_PRINT

                      ,IS_SUCCESS
                      ,SKEY_ID
                 FROM TYZ180E102_EXCEL
                 WHERE COMP_NO = V_COMP_NO
                   AND USER_NO = V_USER_NO
                   AND 0 = V_EXE_TYPE_ID
                 UNION ALL
                 SELECT
                     UPPER(TRIM(PM_NO))                AS PM_NO
                      ,TRIM(PM_GROUP_NO)               AS PM_GROUP_NO
                      ,TRIM(STEP_NUM)                  AS STEP_NUM
                      ,TRIM(EQASMB_DESC)               AS EQASMB_DESC
                      ,TRIM(CHECK_POINT)               AS CHECK_POINT
                      ,UPPER(TRIM(CHECK_TYPE))         AS CHECK_TYPE
                      ,TRIM(FIRST_FIT_BASIS)           AS FIRST_FIT_BASIS
                      ,TRIM(FIT_BASIS)                 AS FIT_BASIS
                      ,TRIM(INIT_BASIS_VAL)            AS INIT_BASIS_VAL
                      ,TRIM(FIRST_STD_VALUE)           AS FIRST_STD_VALUE
                      ,TRIM(CHECK_BASIS_VAL)           AS CHECK_BASIS_VAL
                      ,TRIM(CHECK_MIN)                 AS CHECK_MIN
                      ,TRIM(CHECK_MAX)                 AS CHECK_MAX
                      ,UPPER(TRIM(MIN_ARITH_TYPE))     AS MIN_ARITH_TYPE
                      ,UPPER(TRIM(MIN_ARITH))          AS MIN_ARITH
                      ,UPPER(TRIM(MAX_ARITH_TYPE))     AS MAX_ARITH_TYPE
                      ,UPPER(TRIM(MAX_ARITH))          AS MAX_ARITH
                      ,TRIM(UOM)                       AS UOM
                      ,TRIM(CYCLE)                     AS CYCLE
                      ,UPPER(TRIM(PERIOD_TYPE))        AS PERIOD_TYPE
                      ,UPPER(TRIM(IS_STOPEQ))          AS IS_STOPEQ
                      ,UPPER(TRIM(FINS_TYPE))          AS FINS_TYPE
                      ,UPPER(TRIM(IS_FUNCINS))         AS IS_FUNCINS
                      ,UPPER(TRIM(SCHEDULE_TYPE))      AS SCHEDULE_TYPE
                      ,UPPER(TRIM(IS_PRINT))           AS IS_PRINT

                      ,IS_SUCCESS
                      ,SKEY_ID
                 FROM TYZ180E102_EXCEL
                 WHERE COMP_NO = V_COMP_NO
                   AND USER_NO = V_USER_NO
                   AND SKEY_ID = V_EXE_TYPE_ID
             ) A
        WHERE 1=1
        ORDER BY SKEY_ID ASC      ;

BEGIN

    -- V_KEY_ID가 -1이면 오류검증 호출이므로 오류검증이 끝나면 종료함.
    IF V_KEY_ID > -1 THEN
        V_EXE_TYPE_ID := V_KEY_ID;
    ELSE
            V_EXE_TYPE_ID := 0;
    END IF;

    SELECT MAX(USER_ID) INTO V_USER_ID
    FROM TAUSER
    WHERE COMP_NO = V_COMP_NO
      AND USER_NO = V_USER_NO;

    SELECT MAX(EMP_ID) INTO V_UPLOAD_EMP_ID
    FROM TAEMP
    WHERE COMP_NO = V_COMP_NO
      AND EMP_ID = (SELECT NVL(MAX(EMP_ID) ,-1)
                    FROM TAUSER
                    WHERE COMP_NO = V_COMP_NO
                      AND USER_NO = V_USER_NO
    );

    V_CUR_DATE := TO_CHAR(SYSDATE,'YYYYMMDD');
    V_CUR_TIME := TO_CHAR(SYSDATE,'YYYYMMDDHH24MISS');

    V_WO_TYPE := 'PMI';
    V_WORK_KIND := 'FUNCINFO';

    V_IS_CLEAR := 'Y';

    FOR C1 IN C_DATA LOOP

            UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'Y', MESSAGE = '' WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO  AND SKEY_ID = c1.SKEY_ID;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            -- 예방점검번호
            IF c1.PM_NO IS NULL OR c1.PM_NO = '' OR c1.PM_NO = NULL OR c1.PM_NO = 'NULL' THEN
                UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '예방점검번호 필수' ELSE NVL(MESSAGE, '') || '예방점검번호 필수' END
                WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
            ELSE
                SELECT COUNT(*)
                     ,MAX(IS_ACTIVE)
                INTO V_COUNT
                    ,V_ACTIVE_STATUS
                FROM TAPMLST
                WHERE COMP_NO = V_COMP_NO
                  AND UPPER(PM_NO) = c1.PM_NO
                  AND IS_LAST_VERSION = 'N'
                  AND REVISION_STATUS != 'C' -- 제정중W/개정중P만 가능
                                  AND WORK_KIND = V_WORK_KIND
                                  AND WO_TYPE = V_WO_TYPE;
                IF V_COUNT = 0 THEN
                    UPDATE TYZ180E102_EXCEL SET  IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '예방점검번호 확인, 제정중/개정중만 가능' ELSE NVL(MESSAGE, '') || ',예방점검번호 확인, 제정중/개정중만 가능' END
                    WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
                ELSIF V_ACTIVE_STATUS = 'N' THEN
                    UPDATE TYZ180E102_EXCEL SET  IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '시행여부 N 확인' ELSE NVL(MESSAGE, '') || ',시행여부 N 확인' END
                    WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
                END IF;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF c1.PM_GROUP_NO IS NULL OR c1.PM_GROUP_NO = '' OR c1.PM_GROUP_NO = NULL OR c1.PM_GROUP_NO = 'NULL' THEN
                UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '점검그룹번호 필수' ELSE NVL(MESSAGE, '') || ',점검그룹번호 필수' END
                WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
            ELSIF IS_NUMBER(REPLACE(REPLACE(REPLACE(LTRIM(RTRIM(c1.PM_GROUP_NO)), '.', ''), '-', ''), ' ', '')) = 0 THEN
                UPDATE TYZ180E102_EXCEL SET  IS_SUCCESS = 'N', MESSAGE =CASE WHEN MESSAGE IS NULL THEN '점검그룹번호 확인(숫자)' ELSE NVL(MESSAGE, '') || ',점검그룹번호 확인(숫자)' END
                WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            V_STEP_NUM := -1;
            IF C1.STEP_NUM IS NULL OR C1.STEP_NUM = '' OR C1.STEP_NUM = NULL OR C1.STEP_NUM = 'NULL' THEN
                UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '점검순서 필수' ELSE NVL(MESSAGE, '') || ',점검순서 필수' END
                WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
            ELSE
                IF IS_NUMBER(REPLACE(REPLACE(REPLACE(LTRIM(RTRIM(C1.STEP_NUM)), '.', ''), '-', ''), ' ', '')) = 0 THEN
                    UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N',MESSAGE =CASE WHEN MESSAGE IS NULL THEN '점검순서 확인(숫자)' ELSE NVL(MESSAGE, '') || ',점검순서 확인(숫자)' END
                    WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
                ELSE
                    V_STEP_NUM := TO_NUMBER(REPLACE(REPLACE(REPLACE(LTRIM(RTRIM(c1.STEP_NUM)), '.', ''), '-', ''), ' ', '') );
                    IF V_STEP_NUM < 1 THEN
                        UPDATE TYZ180E102_EXCEL SET  IS_SUCCESS = 'N', MESSAGE =CASE WHEN MESSAGE IS NULL THEN '점검순서 확인(숫자)' ELSE NVL(MESSAGE, '') || ',점검순서 확인(숫자)' END
                        WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
                    END IF;
                END IF;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF C1.CHECK_POINT IS NULL OR C1.CHECK_POINT = '' OR C1.CHECK_POINT = NULL OR C1.CHECK_POINT = 'NULL' THEN
                UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '점검항목 필수' ELSE NVL(MESSAGE, '') || ',점검항목 필수' END
                WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF C1.CHECK_TYPE IS NULL OR C1.CHECK_TYPE = '' OR C1.CHECK_TYPE = NULL OR C1.CHECK_TYPE = 'NULL' THEN
                UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '수치/판정기준 필수' ELSE NVL(MESSAGE, '') || ',수치/판정기준 필수' END
                WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = C1.SKEY_ID;
            ELSIF C1.CHECK_TYPE NOT IN ( 'SEN','VAL','수치','판정' ) THEN
                UPDATE TYZ180E102_EXCEL SET  IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '수치/판정기준 확인' ELSE NVL(MESSAGE, '') || ',수치/판정기준 확인' END
                WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = C1.SKEY_ID;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF C1.FIRST_STD_VALUE IS NULL OR C1.FIRST_STD_VALUE = '' OR C1.FIRST_STD_VALUE = NULL OR C1.FIRST_STD_VALUE = 'NULL' THEN
                V_FIRST_STD_VALUE := NULL;
            ELSIF REGEXP_LIKE(TRIM(C1.FIRST_STD_VALUE), '^[+-]?(\d+(\.\d+)?|\.\d+)$') THEN
                V_FIRST_STD_VALUE := TO_NUMBER(TRIM(C1.FIRST_STD_VALUE));
            ELSE
                UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '최초표준값 확인(숫자)' ELSE NVL(MESSAGE, '') || ',최초표준값 확인(숫자)' END
                WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = C1.SKEY_ID;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF C1.CHECK_BASIS_VAL IS NULL OR C1.CHECK_BASIS_VAL = '' OR C1.CHECK_BASIS_VAL = NULL OR C1.CHECK_BASIS_VAL = 'NULL' THEN
                V_CHECK_BASIS_VAL := NULL;
            ELSIF REGEXP_LIKE(TRIM(C1.CHECK_BASIS_VAL), '^[+-]?(\d+(\.\d+)?|\.\d+)$') THEN
                V_CHECK_BASIS_VAL := TO_NUMBER(TRIM(C1.CHECK_BASIS_VAL));
            ELSE
                UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '표준치(수정값최종) 확인(숫자)' ELSE NVL(MESSAGE, '') || ',표준치(수정값최종) 확인(숫자)' END
                WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = C1.SKEY_ID;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF C1.CHECK_MIN IS NULL OR C1.CHECK_MIN = '' OR C1.CHECK_MIN = NULL OR C1.CHECK_MIN = 'NULL' THEN
                V_CHECK_MIN := NULL;
            ELSIF REGEXP_LIKE(TRIM(C1.CHECK_MIN), '^[+-]?(\d+(\.\d+)?|\.\d+)$') THEN
                V_CHECK_MIN := TO_NUMBER(TRIM(C1.CHECK_MIN));
            ELSE
                UPDATE TYZ180E102_EXCEL SET  IS_SUCCESS = 'N',MESSAGE =CASE WHEN MESSAGE IS NULL THEN '하한값(최초) 확인(숫자)' ELSE NVL(MESSAGE, '') || ',하한값(최초) 확인(숫자)' END
                WHERE COMP_NO = V_COMP_NO   AND USER_NO = V_USER_NO  AND SKEY_ID = C1.SKEY_ID;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF C1.CHECK_MAX IS NULL OR C1.CHECK_MAX = '' OR C1.CHECK_MAX = NULL OR C1.CHECK_MAX = 'NULL' THEN
                V_CHECK_MAX := NULL;
            ELSIF REGEXP_LIKE(TRIM(C1.CHECK_MAX), '^[+-]?(\d+(\.\d+)?|\.\d+)$') THEN
                V_CHECK_MAX := TO_NUMBER(TRIM(C1.CHECK_MAX));
            ELSE
                UPDATE TYZ180E102_EXCEL SET  IS_SUCCESS = 'N',MESSAGE =CASE WHEN MESSAGE IS NULL THEN '상한값(최초) 확인(숫자)' ELSE NVL(MESSAGE, '') || ',상한값(최초) 확인(숫자)' END
                WHERE COMP_NO = V_COMP_NO   AND USER_NO = V_USER_NO  AND SKEY_ID = C1.SKEY_ID;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF c1.MIN_ARITH_TYPE IS NULL OR c1.MIN_ARITH_TYPE = '' OR c1.MIN_ARITH_TYPE = NULL OR c1.MIN_ARITH_TYPE = 'NULL' THEN
                V_NULL := '';
            ELSE
                SELECT COUNT(*) INTO V_COUNT
                FROM TACDSYSD
                WHERE LIST_TYPE = 'ARITH_TYPE'
                  AND CDSYSD_NO = c1.MIN_ARITH_TYPE
                  AND IS_USE = 'Y';
                IF V_COUNT = 0 THEN
                    UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '하한계산식(부호) 확인' ELSE NVL(MESSAGE, '') || ',하한계산식(부호) 확인' END
                    WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
                END IF;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF C1.MIN_ARITH IS NULL OR C1.MIN_ARITH = '' OR C1.MIN_ARITH = NULL OR C1.MIN_ARITH = 'NULL' THEN
                V_MIN_ARITH := NULL;
            ELSIF REGEXP_LIKE(TRIM(C1.MIN_ARITH), '^[+-]?(\d+(\.\d+)?|\.\d+)$') THEN
                V_MIN_ARITH := TO_NUMBER(TRIM(C1.MIN_ARITH));
            ELSE
                UPDATE TYZ180E102_EXCEL SET  IS_SUCCESS = 'N',MESSAGE =CASE WHEN MESSAGE IS NULL THEN '하한계산식(숫자) 확인(숫자)' ELSE NVL(MESSAGE, '') || ',하한계산식(숫자) 확인(숫자)' END
                WHERE COMP_NO = V_COMP_NO   AND USER_NO = V_USER_NO  AND SKEY_ID = C1.SKEY_ID;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF c1.MAX_ARITH_TYPE IS NULL OR c1.MAX_ARITH_TYPE = '' OR c1.MAX_ARITH_TYPE = NULL OR c1.MAX_ARITH_TYPE = 'NULL' THEN
                V_NULL := '';
            ELSE
                SELECT COUNT(*) INTO V_COUNT
                FROM TACDSYSD
                WHERE LIST_TYPE = 'ARITH_TYPE'
                  AND CDSYSD_NO = c1.MAX_ARITH_TYPE
                  AND IS_USE = 'Y';
                IF V_COUNT = 0 THEN
                    UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '상한계산식(부호) 확인' ELSE NVL(MESSAGE, '') || ',상한계산식(부호) 확인' END
                    WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
                END IF;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF C1.MAX_ARITH IS NULL OR C1.MAX_ARITH = '' OR C1.MAX_ARITH = NULL OR C1.MAX_ARITH = 'NULL' THEN
                V_MAX_ARITH := NULL;
            ELSIF REGEXP_LIKE(TRIM(C1.MAX_ARITH), '^[+-]?(\d+(\.\d+)?|\.\d+)$') THEN
                V_MAX_ARITH := TO_NUMBER(TRIM(C1.MAX_ARITH));
            ELSE
                UPDATE TYZ180E102_EXCEL SET  IS_SUCCESS = 'N',MESSAGE =CASE WHEN MESSAGE IS NULL THEN '상한계산식(숫자) 확인(숫자)' ELSE NVL(MESSAGE, '') || ',상한계산식(숫자) 확인(숫자)' END
                WHERE COMP_NO = V_COMP_NO   AND USER_NO = V_USER_NO  AND SKEY_ID = C1.SKEY_ID;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            V_CYCLE := -1;
            IF c1.CYCLE IS NULL OR c1.CYCLE = '' OR c1.CYCLE = NULL OR c1.CYCLE = 'NULL' THEN
                V_NULL := '';
            ELSE
                IF IS_NUMBER(REPLACE(REPLACE(REPLACE(LTRIM(RTRIM(c1.CYCLE)), '.', ''), '-', ''), ' ', '')) = 0 THEN
                    UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '주기 확인(숫자)' ELSE NVL(MESSAGE, '') || ',주기 확인(숫자)' END
                    WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
                ELSE
                    V_CYCLE := TO_NUMBER(REPLACE(REPLACE(REPLACE(LTRIM(RTRIM(c1.CYCLE)), '.', ''), '-', ''), ' ', '') );
                    IF V_CYCLE < 1 THEN
                        UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '주기 확인' ELSE NVL(MESSAGE, '') || ',주기 확인' END
                        WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
                    END IF;
                END IF;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF c1.PERIOD_TYPE IS NULL OR c1.PERIOD_TYPE = '' OR c1.PERIOD_TYPE = NULL OR c1.PERIOD_TYPE = 'NULL' THEN
                V_NULL := '';
            ELSE
                SELECT COUNT(*) INTO V_COUNT
                FROM TACDSYSD
                WHERE LIST_TYPE = 'PERIOD_TYPE'
                  AND CDSYSD_NO = c1.PERIOD_TYPE
                  AND IS_USE = 'Y';
                IF V_COUNT = 0 THEN
                    UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '주기구분 확인' ELSE NVL(MESSAGE, '') || ',주기구분 확인' END
                    WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
                END IF;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF c1.IS_STOPEQ IS NULL OR c1.IS_STOPEQ = '' OR c1.IS_STOPEQ = NULL OR c1.IS_STOPEQ = 'NULL' THEN
                V_NULL := '';
            ELSE
                IF c1.IS_STOPEQ NOT IN ( 'Y', 'N' ) THEN
                    UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '운용중지항목 확인' ELSE NVL(MESSAGE, '') || ',운용중지항목 확인' END
                    WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
                END IF;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF c1.FINS_TYPE IS NULL OR c1.FINS_TYPE = '' OR c1.FINS_TYPE = NULL OR c1.FINS_TYPE = 'NULL' THEN
                V_NULL := '';
            ELSE
                SELECT COUNT(*) INTO V_COUNT
                FROM TACDSYSD
                WHERE LIST_TYPE = 'FINS_TYPE'
                  AND CDSYSD_NO = c1.FINS_TYPE
                  AND IS_USE = 'Y';
                IF V_COUNT = 0 THEN
                    UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '비행/무선국 검사 항목속성 확인' ELSE NVL(MESSAGE, '') || ',비행/무선국 검사 항목속성 확인' END
                    WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
                END IF;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF c1.IS_FUNCINS IS NULL OR c1.IS_FUNCINS = '' OR c1.IS_FUNCINS = NULL OR c1.IS_FUNCINS = 'NULL' THEN
                V_NULL := '';
            ELSE
                IF c1.IS_FUNCINS NOT IN ( 'Y', 'N' ) THEN
                    UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '성능확인점검항목 확인' ELSE NVL(MESSAGE, '') || ',성능확인점검항목 확인' END
                    WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
                END IF;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF c1.SCHEDULE_TYPE IS NULL OR c1.SCHEDULE_TYPE = '' OR c1.SCHEDULE_TYPE = NULL OR c1.SCHEDULE_TYPE = 'NULL' THEN
                V_NULL := '';
            ELSE
                SELECT COUNT(*) INTO V_COUNT
                FROM TACDSYSD
                WHERE LIST_TYPE = 'SCHEDULE_TYPE'
                  AND CDSYSD_NO = c1.SCHEDULE_TYPE
                  AND IS_USE = 'Y';
                IF V_COUNT = 0 THEN
                    UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN 'TBM/CBM/UBM구분 확인' ELSE NVL(MESSAGE, '') || ',TBM/CBM/UBM구분 확인' END
                    WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
                END IF;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            IF c1.IS_PRINT IS NULL OR c1.IS_PRINT = '' OR c1.IS_PRINT = NULL OR c1.IS_PRINT = 'NULL' THEN
                V_NULL := '';
            ELSE
                IF c1.IS_PRINT NOT IN ( 'Y', 'N' ) THEN
                    UPDATE TYZ180E102_EXCEL SET IS_SUCCESS = 'N', MESSAGE = CASE WHEN MESSAGE IS NULL THEN '출력여부 확인' ELSE NVL(MESSAGE, '') || ',출력여부 확인' END
                    WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO AND SKEY_ID = c1.SKEY_ID;
                END IF;
            END IF;
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
            -----------------------------------------------------------------------------------------------------------------------------------------------------------------
        END LOOP;

    -- V_KEY_ID가 -1이면 오류검증 호출이므로 오류검증이 끝나면 종료함.
    IF V_KEY_ID > -1  THEN

        SELECT COUNT(*) INTO V_FAIL_CNT
        FROM TYZ180E102_EXCEL
        WHERE COMP_NO = V_COMP_NO
          AND USER_NO = V_USER_NO
          AND IS_SUCCESS = 'N';
        -- 1건이라도 실패하면 수행하지 않음.
        IF V_FAIL_CNT = 0 THEN

            FOR C1 IN C_DATA LOOP

                    IF c1.IS_SUCCESS = 'Y' THEN
                        -----------------------------------------------------------------------------------------------------------------------------------------------------------------
                        SELECT NVL(MAX(PM_ID),-1) INTO V_PM_ID
                        FROM TAPMLST
                        WHERE COMP_NO = V_COMP_NO
                          AND UPPER(PM_NO) = c1.PM_NO
                          AND IS_LAST_VERSION = 'N'
                          AND REVISION_STATUS != 'C' -- 제정중W/개정중P 인 ID
                          AND WORK_KIND = V_WORK_KIND
                          AND WO_TYPE = V_WO_TYPE;
                        -----------------------------------------------------------------------------------------------------------------------------------------------------------------
                        IF C1.CHECK_TYPE IN ('VAL','수치') THEN
                            V_CHECK_TYPE := 'VAL';
                        ELSE
                            V_CHECK_TYPE := 'SEN';
                        END IF;
                        -----------------------------------------------------------------------------------------------------------------------------------------------------------------
                        IF c1.SCHEDULE_TYPE IS NULL OR c1.SCHEDULE_TYPE = '' OR c1.SCHEDULE_TYPE = NULL OR c1.SCHEDULE_TYPE = 'NULL' THEN
                            V_SCHEDULE_TYPE := 'T';
                        ELSE
                            V_SCHEDULE_TYPE := c1.SCHEDULE_TYPE;
                        END IF;
                        -----------------------------------------------------------------------------------------------------------------------------------------------------------------
                        IF c1.IS_PRINT IS NULL OR c1.IS_PRINT = '' OR c1.IS_PRINT = NULL OR c1.IS_PRINT = 'NULL' THEN
                            V_IS_PRINT := 'Y';
                        ELSE
                            V_IS_PRINT := c1.IS_PRINT;
                        END IF;
                        -----------------------------------------------------------------------------------------------------------------------------------------------------------------
                        V_STEP_NUM := TO_NUMBER(REPLACE(REPLACE(REPLACE(LTRIM(RTRIM(c1.STEP_NUM)), '.', ''), '-', ''), ' ', '') );
                        -----------------------------------------------------------------------------------------------------------------------------------------------------------------
                        V_CYCLE := TO_NUMBER(REPLACE(REPLACE(REPLACE(LTRIM(RTRIM(c1.CYCLE)), '.', ''), '-', ''), ' ', '') );
                        -----------------------------------------------------------------------------------------------------------------------------------------------------------------
                        V_FIRST_STD_VALUE := TO_NUMBER(TRIM(C1.FIRST_STD_VALUE));
                        V_CHECK_BASIS_VAL := TO_NUMBER(TRIM(C1.CHECK_BASIS_VAL));
                        V_CHECK_MIN := TO_NUMBER(TRIM(C1.CHECK_MIN));
                        V_CHECK_MAX := TO_NUMBER(TRIM(C1.CHECK_MAX));
                        V_MIN_ARITH := TO_NUMBER(TRIM(C1.MIN_ARITH));
                        V_MAX_ARITH := TO_NUMBER(TRIM(C1.MAX_ARITH));
                        -----------------------------------------------------------------------------------------------------------------------------------------------------------------
                        -- V_CHECK_BASIS_VAL null 이면 V_BASIS_VAL :=V_FIRST_STD_VALUE
                        --                       아니면 V_BASIS_VAL:= V_CHECK_BASIS_VAL
                        IF C1.CHECK_BASIS_VAL IS NULL OR C1.CHECK_BASIS_VAL = '' OR C1.CHECK_BASIS_VAL = NULL OR C1.CHECK_BASIS_VAL = 'NULL' THEN
                            V_BASIS_VAL := V_FIRST_STD_VALUE;
                        ELSE
                            V_BASIS_VAL:= V_CHECK_BASIS_VAL;
                        END IF;
                        -----------------------------------------------------------------------------------------------------------------------------------------------------------------
                        IF V_BASIS_VAL IS NULL THEN
                            V_MIN_ARITH_VAL := V_CHECK_MIN;
                            V_MAX_ARITH_VAL := V_CHECK_MAX;
                        ELSE
                            IF V_MIN_ARITH IS NULL THEN
                                V_MIN_ARITH_VAL := V_CHECK_MIN;
                            ELSE
                                IF c1.MIN_ARITH_TYPE IS NULL OR c1.MIN_ARITH_TYPE = '' OR c1.MIN_ARITH_TYPE = NULL OR c1.MIN_ARITH_TYPE = 'NULL' THEN
                                    V_MIN_ARITH_VAL := V_CHECK_MIN;
                                ELSE
                                    -- c1.MIN_ARITH_TYPE 이랑 V_MIN_ARITH 둘다 null 아니면 진.짜 계산
                                    V_MIN_ARITH_VAL :=
                                        CASE c1.MIN_ARITH_TYPE
                                            WHEN 'T' THEN V_BASIS_VAL * V_MIN_ARITH
                                            WHEN 'P' THEN V_BASIS_VAL + V_MIN_ARITH
                                            WHEN 'M' THEN V_BASIS_VAL - V_MIN_ARITH
                                            WHEN 'D' THEN V_BASIS_VAL / V_MIN_ARITH
                                        END;
                                END IF;
                            END IF;

                            IF V_MAX_ARITH IS NULL THEN
                                V_MAX_ARITH_VAL := V_CHECK_MAX;
                            ELSE
                                IF c1.MAX_ARITH_TYPE IS NULL OR c1.MAX_ARITH_TYPE = '' OR c1.MAX_ARITH_TYPE = NULL OR c1.MAX_ARITH_TYPE = 'NULL' THEN
                                    V_MAX_ARITH_VAL := V_CHECK_MAX;
                                ELSE
                                    -- c1.MAX_ARITH_TYPE 이랑 V_MAX_ARITH 둘다 null 아니면 진.짜 계산
                                    V_MAX_ARITH_VAL :=
                                        CASE c1.MAX_ARITH_TYPE
                                            WHEN 'T' THEN V_BASIS_VAL * V_MAX_ARITH
                                            WHEN 'P' THEN V_BASIS_VAL + V_MAX_ARITH
                                            WHEN 'M' THEN V_BASIS_VAL - V_MAX_ARITH
                                            WHEN 'D' THEN V_BASIS_VAL / V_MAX_ARITH
                                        END;
                                END IF;
                            END IF;
                        END IF;
                        -----------------------------------------------------------------------------------------------------------------------------------------------------------------
                        -----------------------------------------------------------------------------------------------------------------------------------------------------------------
                        -----------------------------------------------------------------------------------------------------------------------------------------------------------------
                        SELECT NVL(MAX(PM_ID), -1) INTO V_PM_ID
                        FROM TAPMLST
                        WHERE COMP_NO = V_COMP_NO
                          AND UPPER(PM_NO) = c1.PM_NO
                          AND IS_LAST_VERSION = 'N'
                          AND REVISION_STATUS != 'C' -- 제정중W/개정중P만 가능
                          AND WORK_KIND = V_WORK_KIND
                          AND WO_TYPE = V_WO_TYPE;

                        IF V_PM_ID > 0  THEN

                            IF V_IS_CLEAR = 'Y' THEN
                                -- 1번만 실행.
                                DELETE TAPMPOINT WHERE COMP_NO = V_COMP_NO AND PM_ID = V_PM_ID;
                                DELETE TASTEQPOINT WHERE COMP_NO = V_COMP_NO AND PM_ID = V_PM_ID;
                                V_IS_CLEAR := 'N';
                            END IF;

                            select SQAPM_POINT_ID.nextval INTO V_PM_POINT_ID from dual;
                            V_PM_POINT_NO := 'M'||V_PM_POINT_ID;

                            INSERT INTO TAPMPOINT
                            (comp_no,          pm_point_id,
                             pm_id,            pmEquip_id,
                             step_num,         eqasmb_id,
                             check_point,      check_method,
                             fit_basis,        check_type,
                             check_min,        check_basis_val,
                             check_max,        uom,
                             init_basis_val,
                             mod_reason,       mod_date,
                             is_active,        REMARK,
                             eqasmb_desc,      is_funcinsrslt,
                             is_print,         pm_point_no,
                             pm_group_no,	   first_std_value,
                             FIRST_FIT_BASIS
                            )    VALUES
                                (V_COMP_NO,          V_PM_POINT_ID,
                                 V_PM_ID,            null,
                                 V_STEP_NUM,         null,
                                 C1.CHECK_POINT,     null,
                                 C1.FIT_BASIS,       C1.CHECK_TYPE,
                                 V_CHECK_MIN,        V_CHECK_BASIS_VAL,
                                 V_CHECK_MAX,        C1.UOM,
                                 c1.INIT_BASIS_VAL,
                                 null,               null,
                                 'Y',				 null,
                                 c1.EQASMB_DESC,	 null,
                                 V_IS_PRINT,         V_PM_POINT_NO,
                                 c1.PM_GROUP_NO,	 V_FIRST_STD_VALUE,
                                 c1.FIRST_FIT_BASIS
                                );

                            MERGE INTO TASTEQPOINT A
                                USING(    SELECT
                                              V_COMP_NO               AS compNo
                                               ,V_PM_POINT_ID           AS pmPointId
                                               ,V_PM_ID                 AS pmId
                                               ,c1.SCHEDULE_TYPE        AS scheduleType
                                               ,V_CYCLE                 AS CYCLE
                                               ,c1.PERIOD_TYPE          AS periodType
                                               ,''                      AS USAGE
                                               ,''                      AS isForce
                                               ,c1.IS_STOPEQ            AS isStopeq
                                               ,c1.IS_FUNCINS           AS isFuncins
                                               ,V_MIN_ARITH             AS minArith
                                               ,V_MAX_ARITH             AS maxArith
                                               ,c1.MIN_ARITH_TYPE       AS minArithType
                                               ,c1.MAX_ARITH_TYPE       AS maxArithType
                                               ,c1.FINS_TYPE            AS finsType
                                               ,V_PM_POINT_NO           AS pmPointNo
                                               ,V_MIN_ARITH_VAL         AS minArithVal
                                               ,V_MAX_ARITH_VAL         AS maxArithVal
                                          FROM DUAL) b
                                ON(   A.pm_point_id = b.pmPointId
                                    AND A.pm_id = b.pmId
                                    )
                                WHEN MATCHED THEN
                                    UPDATE SET
                                        schedule_type       = b.scheduleType,
                                        CYCLE               = b.CYCLE,
                                        period_type         = b.periodType,
                                        USAGE               = b.USAGE,
                                        is_force            = b.isForce,
                                        is_stopeq           = b.isStopeq,
                                        is_funcins          = b.isFuncins,
                                        min_arith           = b.minArith,
                                        max_arith           = b.maxArith,
                                        min_arith_type      = b.minArithType,
                                        max_arith_type      = b.maxArithType,
                                        fins_type           = b.finsType,
                                        pm_point_no         = b.pmPointNo,
                                        min_arith_val       = b.minArithVal,
                                        max_arith_val       = b.maxArithVal
                                WHEN NOT MATCHED THEN
                                    INSERT (
                                            comp_no,          pm_point_id,
                                            pm_id,
                                            schedule_type,    CYCLE,
                                            period_type,      USAGE,
                                            is_force,         is_stopeq,
                                            is_funcins,       min_arith,
                                            max_arith,        min_arith_type,
                                            max_arith_type,   fins_type,
                                            pm_point_no,
                                            min_arith_val,    max_arith_val
                                        ) VALUES (
                                                     b.compNo,          b.pmPointId,
                                                     b.pmId,
                                                     b.scheduleType,    b.CYCLE,
                                                     b.periodType,      b.USAGE,
                                                     b.isForce,         b.isStopeq,
                                                     b.isFuncins,       b.minArith,
                                                     b.maxArith,        b.minArithType,
                                                     b.maxArithType,    b.finsType,
                                                     b.pmPointNo,
                                                     b.minArithVal,     b.maxArithVal
                                                 );
                        END IF;
                        -----------------------------------------------------------------------------------------------------------------------------------------------------------------
                        UPDATE TYZ180E102_EXCEL SET MESSAGE = CASE WHEN MESSAGE IS NULL THEN '업로드 완료, 기술성능기록부 점검항목을 확인하세요.' ELSE NVL(MESSAGE, '') || ',업로드 완료, 기술성능기록부 점검항목을 확인하세요.' END
                        WHERE COMP_NO = V_COMP_NO AND USER_NO = V_USER_NO  AND SKEY_ID = c1.SKEY_ID;
                        -----------------------------------------------------------------------------------------------------------------------------------------------------------------
                    END IF; -- END OF c1.IS_SUCCESS = 'Y'
            END LOOP;
        END IF; -- END OF V_FAIL_CNT = 0
    END IF;  -- END OF  V_KEY_ID > -1
END;

/* 2026-02-23 kyjin_0367 권영진 */
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type, file_name, button_no, site_type, version_info, basic_key_type, basic_key_no, cre_date, upd_date) VALUES (sqapgbtn_id.NEXTVAL,   (select page_id from tapage where file_name = 'workPmiDInsList') ,   (select button_id from tabutton where button_no = 'PMCKRESULTEXCEL') , 'LIST', '110', 'Y', 'Y', 'Y', 'N', 'PMCKRESULTEXCEL', 'BUTTON', 'workPmiDInsList', 'PMCKRESULTEXCEL', 'SITE', '1.00', 'BUTTON', 'PMCKRESULTEXCEL',  to_char(sysdate,'yyyymmddhh24miss'),  to_char(sysdate,'yyyymmddhh24miss'));




/** 2026-01-23 seunghyun_0367 남승현 **/
INSERT INTO TAPGBTN (PGBTN_ID, PAGE_ID, BUTTON_ID, BUTTON_LOC, REMARK, ORD_NO, IS_USE, IS_CHKAUTH, IS_BASIC, IS_SET_GROUP, KEY_NO, KEY_TYPE, IS_SHOW, FILE_NAME, BUTTON_NO, SITE_TYPE, VERSION_INFO, BASIC_KEY_TYPE, BASIC_KEY_NO, CRE_DATE, UPD_DATE) SELECT (SELECT NVL(MAX(PGBTN_ID), 0) + 1 FROM TAPGBTN), (SELECT PAGE_ID FROM TAPAGE WHERE FILE_NAME = 'workPmiDInsList'), BUTTON_ID, BUTTON_LOC, REMARK, ORD_NO, IS_USE, IS_CHKAUTH, IS_BASIC, IS_SET_GROUP, KEY_NO, KEY_TYPE, IS_SHOW, 'workPmiDInsList', BUTTON_NO, SITE_TYPE, VERSION_INFO, BASIC_KEY_TYPE, BASIC_KEY_NO, TO_CHAR(SYSDATE, 'YYYYMMDDHH24MISS'), TO_CHAR(SYSDATE, 'YYYYMMDDHH24MISS') FROM TAPGBTN WHERE FILE_NAME = 'workPmiFuncInsList' AND BUTTON_ID = 228;
INSERT INTO TAEXCELTAB(exceltab_id, exceltab_no, description, table_name, upload_pgm_name, excellist_status, is_use, remark) VALUES (sqaexceltab_id.nextval, 'Z180E101', 'Z180E101_일상점검결과일괄등록', 'TYZ180E101_EXCEL', 'SP_MUP_TYZ180E101', 'W', 'Y','일상점검결과일괄등록');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'11000','작업결과번호','PMINSDLIST_ID','작업결과번호','STRING','30','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'12000','시설명','EQUIPDESC','시설명','STRING','256','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'13000','점검명','PMDESC','점검명','STRING','256','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'14000','점검시작일자(*)','START_DATE','점검시작일자(*)','STRING','10','입력필수','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'15000','점검시작시간(*)','START_TIME','점검시작시간(*)','STRING','10','입력필수, 숫자 4자리로 입력','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'16000','점검종료일자(*)','END_DATE','점검종료일자(*)','STRING','10','입력필수','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'17000','점검종료시간(*)','END_TIME','점검종료시간(*)','STRING','10','입력필수, 숫자 4자리로 입력','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'18000','작업시간','WORK_TIME','작업시간','STRING','10','입력x, 자동계산','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'19000','사번(*)','EMP_NO','사번(*)','STRING','18','사원번호 입력','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'20000','점검항목번호','PMINSDPOINT_ID','점검항목번호','STRING','20','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'21000','점검항목','PMPOINTDESC','점검항목','STRING','256','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'21500','수치/판정','CHECK_TYPE','수치/판정','STRING','20','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'22000','점검결과(GD/BD)(*)','PM_POINT_RSLT_STATUS','점검결과(GD/BD)(*)','STRING','20','점검결과는 코드로 입력(GD, BD)','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'23000','점검값(*)','RESULT_VALUE','점검값(*)','STRING','20','수치판정 구분이 수치입력일 경우 필수','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'24000','하한치','CHECK_MIN','하한치','STRING','20','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'25000','표준치','CHECK_BASIC_VAL','표준치','STRING','20','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'26000','상한치','CHECK_MAX','상한치','STRING','20','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
INSERT INTO TAEXCELCOL(excelcolumn_id,exceltab_id,ord_no,excel_col_name,table_col_name,description,table_col_type,table_col_size,remark,is_editable,is_key,is_use)VALUES(sqaexcelcolumn_id.nextval,(select exceltab_id from TAEXCELTAB where exceltab_no='Z180E101'),'27000','단위','UOM','단위','STRING','20','입력x, 대상 목록 다운로드한 데이터 그대로 사용','Y','N','Y');
-- 컨설트 > 프로그램설정 > 업로드데이타설정 메뉴에서
-- Excel 유형 No : Z180E101 검색
-- 확정처리 한 후 아래 프로시저 생성
    CREATE OR REPLACE PROCEDURE SP_MUP_TYZ180E101
    (
          V_COMP_NO   VARCHAR2 DEFAULT '100'
        , V_USER_NO   VARCHAR2 DEFAULT 'ADMIN'
        , V_KEY_ID    NUMBER   DEFAULT 0
    ) IS

        V_COUNT            NUMBER(4);
        V_CHECK_TYPE       VARCHAR2(8);   -- 수치/판정 구분
        V_DATETIME_COUNT   NUMBER(18);    -- 날짜&시간 오류 카운트
        V_EXE_TYPE_ID      NUMBER(18);    -- -1이면 오류체크

        CURSOR c_data IS
        SELECT  TRIM(pminsDlist_id)        AS pminsDlist_id
             , TRIM(equipdesc)            AS equipdesc
             , TRIM(pmdesc)               AS pmdesc
             , TRIM(start_date)           AS start_date
             , TRIM(start_time)           AS start_time
             , TRIM(end_date)             AS end_date
             , TRIM(end_time)             AS end_time
             , TRIM(work_time)            AS work_time
             , TRIM(emp_no)               AS emp_no
             , TRIM(pminsDpoint_id)       AS pminsDpoint_id
             , TRIM(pmPointDesc)          AS pmPointDesc
             , TRIM(check_type)           AS check_type
             , TRIM(pm_point_rslt_status) AS pm_point_rslt_status
             , TRIM(result_value)         AS result_value
             , TRIM(check_min)            AS check_min
             , TRIM(check_basic_val)      AS check_basic_val
             , TRIM(check_max)            AS check_max
             , TRIM(uom)                  AS uom
             , is_success
             , skey_id
             , CASE
                   WHEN skey_id = (MIN(skey_id) OVER (PARTITION BY pminsDlist_id))
                       THEN 'Y'
                   ELSE 'N'
            END AS is_first_row
        FROM TYZ180E101_EXCEL
        WHERE comp_no = V_COMP_NO
          AND user_no = V_USER_NO
        ORDER BY skey_id ASC;

            BEGIN

            -- V_KEY_ID가 -1이면 오류검증 호출이므로 오류검증이 끝나면 종료함.
        IF V_KEY_ID > -1 THEN
            V_EXE_TYPE_ID := V_KEY_ID;
        ELSE
            V_EXE_TYPE_ID := 0;
        END IF;

        ---------------------------------------------------------------------------
        -- 유효성검사
        ---------------------------------------------------------------------------
    FOR C1 IN C_DATA LOOP

        UPDATE TYZ180E101_EXCEL
        SET is_success = 'Y'
          , message    = ''
        WHERE comp_no = V_COMP_NO
          AND user_no = V_USER_NO
          AND skey_id = C1.skey_id;

        -----------------------------------------------------------------------
        -- pminsDlist_id 검증
        -----------------------------------------------------------------------
        IF C1.pminsDlist_id IS NULL OR C1.pminsDlist_id = '' THEN
            UPDATE TYZ180E101_EXCEL SET is_success = 'N' , message = CASE WHEN message IS NULL THEN '필수값 누락: 작업결과번호' ELSE NVL(message,'') || ', 필수값 누락: 작업결과번호' END
            WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.skey_id;
        ELSIF IS_NUMBER(C1.pminsDlist_id) != 0 THEN
            SELECT COUNT(*)
                INTO V_COUNT
                FROM TAPMINSDLIST
                WHERE pmsched_status = 'C'
                  AND comp_no = V_COMP_NO
                  AND pminsDlist_id = C1.pminsDlist_id;

                IF V_COUNT != 0 THEN
                    UPDATE TYZ180E101_EXCEL SET is_success = 'N' , message = CASE WHEN message IS NULL THEN '이미 완료처리된 점검은 결과입력 불가' ELSE NVL(message,'') || ', 이미 완료처리된 점검은 결과입력 불가' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.skey_id;
                END IF;
        END IF;

        -----------------------------------------------------------------------
        -- pminsDpoint_id 검증
        -----------------------------------------------------------------------
        IF C1.pminsDpoint_id IS NULL OR C1.pminsDpoint_id = '' THEN
            UPDATE TYZ180E101_EXCEL SET is_success = 'N' , message = CASE WHEN message IS NULL THEN '필수값 누락: 점검항목번호' ELSE NVL(message,'') || ', 필수값 누락: 점검항목번호' END
            WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.skey_id;
        ELSIF IS_NUMBER(C1.pminsDpoint_id) != 0 THEN
            SELECT COUNT(*)
            INTO V_COUNT
            FROM TAPMINSDPOINT
            WHERE pmsched_status = 'C'
              AND comp_no = V_COMP_NO
              AND pminsDpoint_id = C1.pminsDpoint_id;
                    IF V_COUNT != 0 THEN
                        UPDATE TYZ180E101_EXCEL SET is_success = 'N' , message = CASE WHEN message IS NULL THEN '이미 완료처리된 점검항목은 결과입력 불가' ELSE NVL(message,'') || ', 이미 완료처리된 점검항목은 결과입력 불가' END
                        WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.skey_id;
                    END IF;
        END IF;

        -----------------------------------------------------------------------
        --------------------------------------------------------------------------------------------------------------------------------------------------
            --점검시작/종료일자 검증

            IF C1.start_date IS NULL OR C1.start_date = '' THEN
                UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검시작일자' ELSE NVL(message, '') || ', 필수값 누락: 점검시작일자' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            ELSIF IS_DATE(REPLACE(C1.start_date, '-', '')) = 0 THEN
                UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검시작일자 형식 오류' ELSE NVL(message, '') || ', 점검시작일자 형식 오류' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            END IF;

            IF C1.end_date IS NULL OR C1.end_date = '' THEN
                UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검종료일자' ELSE NVL(message, '') || ', 필수값 누락: 점검종료일자' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            ELSIF IS_DATE(REPLACE(C1.end_date, '-', '')) = 0 THEN
                UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검종료일자 형식 오류' ELSE NVL(message, '') || ', 점검종료일자 형식 오류' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --점검시작/종료시간 검증

            IF C1.start_time IS NULL OR C1.start_time = '' THEN
                UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검시작시간' ELSE NVL(message, '') || ', 필수값 누락: 점검시작시간' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            ELSIF LENGTH(REPLACE(C1.start_time, ':', '')) <> 4 THEN
                UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검시작시간 형식 오류' ELSE NVL(message, '') || ', 점검시작시간 형식 오류' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            ELSIF SUBSTR(C1.start_time, 0, 2) = '24' THEN
                UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검시작시간 형식 오류(24:00 -> 00:00)' ELSE NVL(message, '') || ', 점검시작시간 형식 오류(24:00 -> 00:00)' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            END IF;

            IF C1.end_time IS NULL OR C1.end_time = '' THEN
                UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검종료시간' ELSE NVL(message, '') || ', 필수값 누락: 점검종료시간' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            ELSIF LENGTH(REPLACE(C1.end_time, ':', '')) <> 4 THEN
                UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검종료시간 형식 오류' ELSE NVL(message, '') || ', 점검종료시간 형식 오류' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            ELSIF SUBSTR(C1.end_time, 0, 2) = '24' THEN
                UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검시작시간 형식 오류(24:00 -> 00:00)' ELSE NVL(message, '') || ', 점검시작시간 형식 오류(24:00 -> 00:00)' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜 시간 오류 카운트
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --점검시간 검증
            IF V_DATETIME_COUNT = 0 THEN --날짜 시간 오류가 없을 때만 계산
                IF TO_DATE((REPLACE(C1.start_date, '-', '')||' '||(REPLACE(C1.start_time, ':', ''))),'YYYYMMDDHH24MISS')
                    > TO_DATE((REPLACE(C1.end_date, '-', '')||' '||(REPLACE(C1.end_time, ':', ''))),'YYYYMMDDHH24MISS') THEN
                    UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '시작일자+시간이 종료일자+시간보다 클 수 없음' ELSE NVL(message, '') || ', 시작일자+시간이 종료일자+시간보다 클 수 없음' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --담당자 검증

            IF C1.emp_no IS NULL OR C1.emp_no = '' THEN
                UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 담당자' ELSE NVL(message, '') || ', 필수값 누락: 담당자' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            ELSE
                SELECT    count(*) INTO V_COUNT
                FROM    TAEMP
                WHERE    1=1
                  AND        comp_no = V_COMP_NO
                  AND        is_join = 'Y'
                  AND        emp_no = C1.emp_no;
                IF V_COUNT = 0 THEN
                    UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '유효하지 않은 사원번호' ELSE NVL(message, '') || ', 유효하지 않은 사원번호' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            END IF;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            --점검결과(pm_point_rslt_status) 검증

            IF C1.check_type IS NULL OR C1.check_type = '' THEN
                UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검결과' ELSE NVL(message, '') || ', 필수값 누락: 점검결과' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            ELSE
            SELECT    count(*) INTO V_COUNT
            FROM    TACDSYSD
            WHERE    1=1
              AND        list_type = 'PM_POINT_RSLT_STATUS'
              AND        CDSYSD_NO = C1.pm_point_rslt_status;
                IF V_COUNT = 0 THEN
                    UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검결과는 코드로 입력(GD, BD)' ELSE NVL(message, '') || ', 점검결과는 코드로 입력(GD, BD)' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            END IF;

        -----------------------------------------------------------------------
        -- CHECK_TYPE에 따른 점검값 검증
        -----------------------------------------------------------------------
        --혹시 엑셀내용을 수정했을 수 있기 때문에 DB에서 CHECK_TYPE 가져옴
            IF IS_NUMBER(C1.pminsDlist_id) != 0  AND IS_NUMBER(C1.pminsDpoint_id) != 0 THEN
                SELECT    z.CHECK_TYPE    INTO V_CHECK_TYPE
                FROM    TAPMINSDPOINT x
                            INNER JOIN TAPMPOINT z
                                       ON        x.pm_point_id = z.pm_point_id
                WHERE    1=1
                  AND        x.comp_no = V_COMP_NO
                  AND        x.pminsDpoint_id = C1.pminsDpoint_id;
            END IF;

            IF V_CHECK_TYPE = 'VAL' THEN --CHECK_TYPE 수치입력일 경우
                IF C1.result_value IS NULL OR C1.result_value = '' THEN
                UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 수치판정 구분이 수치입력일 경우 점검값필수' ELSE NVL(message, '') || ', 필수값 누락: 수치판정 구분이 수치입력일 경우 점검값필수' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            ELSE
                IF V_CHECK_TYPE = 'SEN' THEN --CHECK_TYPE 판정일 경우
                    IF C1.result_value IS NOT NULL OR C1.result_value != '' THEN
                        UPDATE TYZ180E101_EXCEL SET is_success = 'N', message = CASE WHEN message IS NULL THEN '수치판정 구분이 판정일 경우 점검값 입력불가' ELSE NVL(message, '') || ', 수치판정 구분이 판정일 경우 점검값 입력불가' END
                        WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                        END IF;
                END IF;
            END IF;

    END LOOP;
    ---------------------------------------------------------------------------
    -- DATA UPDATE
    ---------------------------------------------------------------------------
    FOR C1 IN C_DATA LOOP

        IF C1.is_success = 'Y' THEN

            IF C1.is_first_row = 'Y' THEN

                UPDATE TAPMINSDLIST SET
                    emp_id        = (SELECT    MAX(emp_id)
                                     FROM    TAEMP
                                     WHERE    comp_no = V_COMP_NO
                                       AND        emp_no = C1.emp_no)
                                      ,start_date    = (REPLACE(C1.start_date, '-', ''))
                                      ,start_time    = (REPLACE(C1.start_time, ':', ''))
                                      ,end_date    = (REPLACE(C1.end_date, '-', ''))
                                      ,end_time    = (REPLACE(C1.end_time, ':', ''))
                                      ,dept_id    = (SELECT    DEPT_ID
                                                     FROM    TAEMP
                                                     WHERE    EMP_NO = C1.emp_no)
                                      ,work_time    = ROUND((TO_DATE((REPLACE(C1.end_date, '-', '')||' '||(REPLACE(C1.end_time, ':', ''))),'YYYYMMDDHH24MISS')
                        -TO_DATE((REPLACE(C1.start_date, '-', '')||' '||(REPLACE(C1.start_time, ':', ''))),'YYYYMMDDHH24MISS'))*24*60)
                WHERE comp_no = V_COMP_NO
                  AND pminsDlist_id = C1.pminsDlist_id;

            END IF;

            UPDATE TAPMINSDPOINT SET
                pm_point_rslt_status    = C1.pm_point_rslt_status
                                   ,result_value            = C1.result_value
            WHERE comp_no = V_COMP_NO
              AND pminsDpoint_id = C1.pminsDpoint_id;

            --------------------------------------------------------------------------------------------------------------------------------------------------
            -- DATA update 끝

        END IF;    --IF C1.IS_SUCCESS = 'Y' THEN

    END LOOP; -- DATA update 끝

END; --BEGIN

/** 2026-03-04 seunghyun_260304 남승현 **/
ALTER TABLE TAPMPOINT ADD MOD_BY VARCHAR2(20);
COMMENT ON COLUMN TAPMPOINT.MOD_BY IS '점검항목 수정자(로그인 사용자명)';