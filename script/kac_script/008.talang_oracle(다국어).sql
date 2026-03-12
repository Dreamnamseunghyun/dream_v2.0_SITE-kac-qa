---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-20 KAC 차한결 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-06-20 차한결 */ 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','FINSASEQUIP','비행검사 대상 항행시설 제원','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','EQTOOLHIST','측정기기 이력대장','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','artClsNo','물품분류번호','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','acquAccount','취득계정','N','Y'); 

/*2019-06-24 차한결 */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','EQTOOLWOHIST','측정기기이력대장(을지)','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','TAB','MAEQTOOLMSTRWO','측정기기이력','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','voucherNo','증빙서번호','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','repVendor','수리 및 운용처','N','Y');  
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','accountCode','계정과목','N','Y');

/*2019-06-24 KAC 운영 반영*/ 
/*2019-07-04 차한결 */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','preSchedChange','사전일정조정','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','aftSchedChange','사후일정조정','N','Y'); 

/*2019-07-04 KAC 운영 반영*/ 
/*2019-07-11 KAC 운영 반영*/ 

/*2019-09-27 김남현 */
UPDATE TALANG SET key_name = 'A' WHERE key_no = 'PT_ABC_CLASS.A' AND lang = 'ko';
UPDATE TALANG SET key_name = 'B' WHERE key_no = 'PT_ABC_CLASS.B' AND lang = 'ko';
UPDATE TALANG SET key_name = 'C' WHERE key_no = 'PT_ABC_CLASS.C' AND lang = 'ko';

/*2019-10-14 김남현 */
INSERT INTO TALANG VALUES(sqalang_id.NEXTVAL, 'ko', 'MESSAGE', 'MSG0246', '일자를 선택해 주세요.', TO_CHAR(SYSDATE,'yyyymmdd'), 'N', '', 'Y', 'N');
INSERT INTO TALANG VALUES(sqalang_id.NEXTVAL, 'en', 'MESSAGE', 'MSG0246', '일자를 선택해 주세요.', TO_CHAR(SYSDATE,'yyyymmdd'), 'N', '', 'Y', 'N');

/** 2019-10-18 김정우*/
INSERT INTO TALANG(LANG_ID, LANG, KEY_TYPE, KEY_NO, KEY_NAME, UPD_DATE, IS_COMM_JS_USE, REMARK, USE_WEB, USE_ANDROID) VALUES(sqalang_id.NEXTVAL, 'ko', 'BUTTON', 'START', '시작', TO_CHAR(SYSDATE,'yyyymmdd'), 'N', '', 'Y', 'Y');
INSERT INTO TALANG(LANG_ID, LANG, KEY_TYPE, KEY_NO, KEY_NAME, UPD_DATE, IS_COMM_JS_USE, REMARK, USE_WEB, USE_ANDROID) VALUES(sqalang_id.NEXTVAL, 'en', 'BUTTON', 'START', 'Start', TO_CHAR(SYSDATE,'yyyymmdd'), 'N', '', 'Y', 'Y');

INSERT INTO TALANG(LANG_ID, LANG, KEY_TYPE, KEY_NO, KEY_NAME, UPD_DATE, IS_COMM_JS_USE, REMARK, USE_WEB, USE_ANDROID) VALUES(sqalang_id.NEXTVAL, 'ko', 'MESSAGE', 'MSG0247', '점검을 시작하시겠습니까?', TO_CHAR(SYSDATE,'yyyymmdd'), 'N', '', 'Y', 'Y');
INSERT INTO TALANG(LANG_ID, LANG, KEY_TYPE, KEY_NO, KEY_NAME, UPD_DATE, IS_COMM_JS_USE, REMARK, USE_WEB, USE_ANDROID) VALUES(sqalang_id.NEXTVAL, 'en', 'MESSAGE', 'MSG0247', 'Do you start inspection?', TO_CHAR(SYSDATE,'yyyymmdd'), 'N', '', 'Y', 'Y');
INSERT INTO TALANG(LANG_ID, LANG, KEY_TYPE, KEY_NO, KEY_NAME, UPD_DATE, IS_COMM_JS_USE, REMARK, USE_WEB, USE_ANDROID) VALUES(sqalang_id.NEXTVAL, 'ko', 'MESSAGE', 'MSG0248', '점검을 시작하십시오.', TO_CHAR(SYSDATE,'yyyymmdd'), 'N', '', 'Y', 'Y');
INSERT INTO TALANG(LANG_ID, LANG, KEY_TYPE, KEY_NO, KEY_NAME, UPD_DATE, IS_COMM_JS_USE, REMARK, USE_WEB, USE_ANDROID) VALUES(sqalang_id.NEXTVAL, 'en', 'MESSAGE', 'MSG0248', 'Start the inspection.', TO_CHAR(SYSDATE,'yyyymmdd'), 'N', '', 'Y', 'Y');
INSERT INTO TALANG(LANG_ID, LANG, KEY_TYPE, KEY_NO, KEY_NAME, UPD_DATE, IS_COMM_JS_USE, REMARK, USE_WEB, USE_ANDROID) VALUES(sqalang_id.NEXTVAL, 'ko', 'MESSAGE', 'MSG0249', '시작 후 사용하십시오.', TO_CHAR(SYSDATE,'yyyymmdd'), 'N', '', 'Y', 'Y');
INSERT INTO TALANG(LANG_ID, LANG, KEY_TYPE, KEY_NO, KEY_NAME, UPD_DATE, IS_COMM_JS_USE, REMARK, USE_WEB, USE_ANDROID) VALUES(sqalang_id.NEXTVAL, 'en', 'MESSAGE', 'MSG0249', 'It can use after start inspection.', TO_CHAR(SYSDATE,'yyyymmdd'), 'N', '', 'Y', 'Y');


/** 2019-10-21 차한결 */
UPDATE TALANG
set basic_key_name = key_name
;
   
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) 
 VALUES(sqalang_id.NEXTVAL, 'ko','MENU','AO000','Audit Trail',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','Audit Trail');     
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) 
 VALUES(sqalang_id.NEXTVAL, 'en','MENU','AO000','Audit Trail',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','Audit Trail');     
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) 
 VALUES(sqalang_id.NEXTVAL, 'ko','MENU','AO110','로그인TryLog',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','로그인TryLog');     
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) 
 VALUES(sqalang_id.NEXTVAL, 'en','MENU','AO110','Login Try',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','Login Try');          
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) 
 VALUES(sqalang_id.NEXTVAL, 'ko','MENU','AO120','로그인Log',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','로그인Log');      
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) 
 VALUES(sqalang_id.NEXTVAL, 'en','MENU','AO120','Login',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','Login');      
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) 
 VALUES(sqalang_id.NEXTVAL, 'ko','MENU','AO130','화면접속Log',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','화면접속Log');     
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) 
 VALUES(sqalang_id.NEXTVAL, 'en','MENU','AO130','Page Access',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','Page Access');     
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) 
 VALUES(sqalang_id.NEXTVAL, 'ko','MENU','AO140','Data변경Log',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','Data변경Log');           
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) 
 VALUES(sqalang_id.NEXTVAL, 'en','MENU','AO140','Data Change',to_char(sysdate,'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','Data Change');     
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) 
 VALUES(sqalang_id.NEXTVAL, 'ko','PAGE','mgrRptLoginTryLogList','로그인TryLog',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','로그인TryLog');             
 INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) 
 VALUES(sqalang_id.NEXTVAL, 'en','PAGE','mgrRptLoginTryLogList','Login Try Log',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','Login Try Log');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','UserLoginId','사용자ID','N','Y');      
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','UserLoginId','사용자ID','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','TerminalType','Terminal Type','N','Y');      
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','TerminalType','Terminal Type','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','TerminalVer','Terminal Ver','N','Y');      
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','TerminalVer','Terminal Ver','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','loginTryDate','접속시도일자','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','LABEL','loginTryDate','접속시도일자','N','Y');

INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,upd_date,is_comm_js_use,remark,use_web,use_android,cre_date)
SELECT sqalang_id.NEXTVAL,lang,key_type,'COLSETTING',key_name,to_char(sysdate,'yyyymmdd'),is_comm_js_use,remark,use_web,use_android,to_char(sysdate,'yyyymmddhh24miss')
FROM TALANG WHERE key_type='BUTTON' AND key_no='SETTING';

INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','PAGE','mgrRptLoginLogList','로그인Log',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','로그인Log');  
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','PAGE','mgrRptLoginLogList','Login Log',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','Login Log'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','LoginHour','로그인시간','N','Y');      
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','LoginHour','로그인시간','N','Y');      
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','LogoutHour','로그아웃시간','N','Y');      
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','LogoutHour','로그아웃시간','N','Y'); 
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','PAGE','mgrRptScrnLogList','화면접속Log','20190331','N','Y','N','20190331131020','DREAM','2.00','화면접속Log');
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','PAGE','mgrAtList','Data변경Log',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','Data변경Log'); 
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','PAGE','mgrAtDetail','Data변경Log',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','Data변경Log'); 
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','PAGE','mgrAtHistList','Audit Trail History',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyyymmddhh24miss'),'DREAM','2.00','Audit Trail History'); 
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','PAGE','mgrAtList','Data Change Log',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','Data Change Log'); 
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','PAGE','mgrAtDetail','Data Change Log',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','Data Change Log'); 
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','PAGE','mgrAtHistList','Audit Trail History',to_char(sysdate,'yyyymmdd'),'N','Y','N',to_char(sysdate,'yyymmddhh24miss'),'DREAM','2.00','Audit Trail History'); 
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','TAB','mgrAtDetail','변경Log',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','변경Log'); 
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'ko','TAB','mgrAtHistList','Audit Trail History',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','Audit Trail History'); 
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','TAB','mgrAtDetail','Data Change Log',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','Data Change Log'); 
INSERT INTO TALANG(lang_id, lang, key_type, key_no, key_name, upd_date,is_comm_js_use, use_web, use_android, cre_date, site_type, version_info, basic_key_name) VALUES(sqalang_id.NEXTVAL, 'en','TAB','mgrAtHistList','Audit Trail History',to_char(sysdate, 'yyyymmddhh24miss'),'N','Y','N',to_char(sysdate, 'yyyymmddhh24miss'),'DREAM','2.00','Audit Trail History'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','dataCudType','변경구분','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','LABEL','dataCudType','변경구분','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','fName','File Name','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','LABEL','fName','File Name','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','itemId','항목 Id','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','LABEL','itemId','항목 Id','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','beforeChange','변경전','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','LABEL','beforeChange','변경전','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','afterChange','변경후','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','LABEL','afterChange','변경후','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','objectId','Object Id','N','Y');      
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name, IS_COMM_JS_USE,use_web) VALUES(SQALANG_ID.NEXTVAL,'en','LABEL','objectId','Object Id','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','AUDTRAILLINK','Audit Trail','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','MENU','AUDTRAIL','Audit Trail','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','MENU','AUDTRAIL','Audit Trail','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'ko','LABEL','changedValue','변경사항','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(sqalang_id.NEXTVAL,'en','LABEL','changedValue','변경사항','N','Y');

/*2019-10-31 KAC 운영 반영*/

/*2019-11-07 차한결 */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','PROC_SUB_TYPE.RINS','성능점검','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','PROC_SUB_TYPE.DINS','일상점검','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','PROC_SUB_TYPE.FUNCINS','성능확인점검','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','CODESET','PROC_TYPE.PM','점검','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','dataTitle','점검명/점검항목명','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','dataChanged','수정여부','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','changePointDesc','변경항목','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','TAB','DTCHANGE','점검일지 수정이력','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','MENU','DTCHANGE','점검일지 수정이력','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','changeReason','변경사유','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','LABEL','procSubType','점검종류','N','Y'); 
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','TAB','DTCHANGEHIST','점검일지 수정이력 History','N','Y');
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','DTCHANGE','점검일지 수정이력','N','Y'); 

INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','BUTTON','EQASLIST','항행안전시설현황','N','Y'); 
/*2019-12-20 KAC 운영 반영*/
/*2020-01-22 KAC 운영 반영*/

/*2019-12-24 차한결 */
INSERT INTO TALANG(lang_id,lang,key_type,key_no,key_name,IS_COMM_JS_USE, use_web) VALUES(SQalang_id.NEXTVAL,'ko','TAB','BDEQUIP','장애시설','N','Y'); 