
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-11   박철완 최초 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
 VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'MAIL_SENDER_ID', 'oems@ottogi.co.kr', '메일을 보내는 계정', 'N')
go 
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
 VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'SYSTEM_ADMIN_GROUP', 'SYSTEM', '홈에 어드민 버튼이 보이는 권한그룹', 'Y')
go 
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
 VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'FILE_DIR', 'D:\mware_data\file\', '첨부파일 저장 경로', 'Y')
go 
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
 VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'BATCH_EXEC_USER_ID', 'ADMIN', '배치프로그램 실행시 사용할 User', 'Y')
go 
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
 VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'LOGINKEYVALUE', 'MWARE', 'SSO로그인시 키값', 'Y')
go 
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
 VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'CLOSING_DAY', '10', '매월 5일이 지나면 전월 데이터 마감', 'N')
go 
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM)
 VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'LAST_CLOSED_DATE', '2016-04-30', '최종마감 일자[현재~이값의 월데이타 재집계]', 'N')
go 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-17  노정현 추가 작업*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

INSERT INTO TACONFIG
   (COMP_NO, CONFIG_ID, NAME, VALUE$, DESCRIPTION, IS_SYSTEM)
 VALUES
   ('100', NEXT VALUE FOR SQACONFIG_ID, 'IMG_FILE_TYPE', 'jpg,bmp,jpeg,png,gif,raw,tiff', '업로드 허용파일', 
    'Y')
go
INSERT INTO TACONFIG
   (COMP_NO, CONFIG_ID, NAME, VALUE$, DESCRIPTION, IS_SYSTEM)
 VALUES
   ('100', NEXT VALUE FOR SQACONFIG_ID, 'MAX_FILE_SIZE', '200', '업로드 파일 허용 크기 (MB)', 
    'Y')
go
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-17  노정현 추가 작업 끝*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-19  박철완 - 작업마감일 설정값.*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
  INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
    VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'WORK_CLOSE_TERM_DAY', '30', '작업마감완료일간격(며칠전 작업마감완료)', 'N')
go 

    ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-01  박철완 - 암호화 ㄴSEED.*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM)
 VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'IFAUTHSEED', '123456789', '인터페이스 암호화 Seed', 'Y')
go 
 
 
 /*2016-07-07  박철완 - 가동시간 DEFAULT 값 셋팅...*/  
  
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'DAY_WORKING_TIME', '480', '낮 가동시간', 'Y')
go 
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'NIGHT_WORKING_TIME', '480', '밤 가동시간', 'Y')
go 
  INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'BD_MONTHLY_TVALUE', '0.3', 'B/D(%)목표 월별 default 값', 'Y')
go 
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'MTTR_MONTHLY_TVALUE', '20', 'MTTR(분)  월별 default값', 'Y')
go 
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'MTBF_MONTHLY_TVALUE', '20000', 'MTBF(분)  월별 default값', 'Y')
go 
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'STOCK_MONTHLY_TVALUE', '6000000', 'STOCK  월별 default 값', 'Y')
go 

 /** 2016-07-18 노정현 ERP Interface Info */
  INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM)
 VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'IF_ERP_URL', '10.214.100.222:5510', 'ERP SAP URL', 'Y')
go 
 
  INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM)
 VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'IF_ERP_USER_NAME', 'if_dymos', 'ERP SAP User Name', 'Y')
go 
 
  INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM)
 VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'IF_ERP_PASSWORD', 'if_dymos', 'ERP SAP Password', 'Y')
go  
 
  /*2016-11-18  이규선 - 모니터링페이지 넘김 조건 시간 ...*/  
  INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'POPUP_NEXT_TIME', '60', '모니터링페이지 팝업 넘기시간 조건(초단위)', 'N')
go
  
/** 2016-11-21 노정현 Global Monitering Parameter for DB Connection 
 */  
  INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'GLOBAL_URL', 'jdbc:oracle:thin:@10.214.100.156:1521:GMMS', 'GLOBAL KPI URL', 'Y')
go  --158 (dev)

INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'GLOBAL_USER_NAME', 'gmmsadmin', 'GLOBAL KPI USER NAME', 'Y')
go 

INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'GLOBAL_PASSWORD', 'gmmsadmin1#', 'GLOBAL KPI PASSWORD', 'Y')
go 

INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'GLOBAL_DRIVE_NAME', 'oracle.jdbc.driver.OracleDriver', 'GLOBAL KPI DB Driver', 'Y')
go

/** 2017-01-10 SLP 설비고장+라인고장 목표값 수치 */

  INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'BD_MONTHLY_TVALUE_EQ', '2.0', 'B/D(%)목표(설비고장+라인고장) 월별 default 값', 'Y')
go 
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'MTTR_MONTHLY_TVALUE_EQ', '30', 'MTTR(분)(설비고장+라인고장)  월별 default값', 'Y')
go 
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'MTBF_MONTHLY_TVALUE_EQ', '570', 'MTBF(분)(설비고장+라인고장)  월별 default값', 'Y')
go 
 
 
 -----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.01.13일-------------------
-----------------------------------------------------------------------------
 
 
 /** 2017-01-18  노정현 추가  */
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
 VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'AC_LENGTH', '10', 'Length of AutoComplete Result', 'Y')
go 
 
 
 /** 2017-01-25 김정우 추가 */
  INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'BDN_MONTHLY_TVALUE_EQ', '20', 'B/D(건수)목표(설비고장+라인고장) 월별 default 값', 'Y')
go 
  INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'BDN_MONTHLY_TVALUE', '2.0', 'B/D(건수)목표(라인고장) 월별 default 값', 'Y')
go 
  
  /** 2017-02-20 김정우 추가 ※공장별로 값 변경 */
  INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'PART_GRADE', 'B', 'PART_GRADE 기본 값', 'Y')
go 
  
  /** 2017-03-17 고장시간 목표 추가 */
    INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'BDH_MONTHLY_TVALUE', '1.0', 'B/D(시간)목표(라인고장) 월별 default 값', 'Y')
go 
  INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'BDH_MONTHLY_TVALUE_EQ', '2.0', 'B/D(시간)목표(설비고장+라인고장) 월별 default 값', 'Y')
go 



/** 2017-04-3 메일전송자 추가 */  
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'MAIL_SENDER_PWD', 'emaintec4231', '메일보내는 패스워드', 'Y')
go 
 INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'MAIL_SENDER_SERVER', 'mail.emaintec.com', '메일보는서버주소', 'Y')
go 
-----------------------------------------------------------------------------
--------------------------------다이모스 체코 patch완료 2017.04.05일-------------------
----------------------------------------------------------------------------- 
 -----------------------------------------------------------------------------
--------------------------------다이모스 슬로박 patch완료 2017.04.05일-------------------
-----------------------------------------------------------------------------
 -----------------------------------------------------------------------------
--------------------------------다이모스 몬테레이 patch완료 2017.04.05일-------------------
-----------------------------------------------------------------------------
 -----------------------------------------------------------------------------
--------------------------------다이모스 slp patch완료 2017.04.05일-------------------
-----------------------------------------------------------------------------
 -----------------------------------------------------------------------------
--------------------------------브라질 patch완료 2017.03.24일-------------------
-----------------------------------------------------------------------------  
-----------------------------------------------------------------------------
--------------------------------mseat patch완료 2017.04.04일-------------------
-----------------------------------------------------------------------------
-----------------------------------------------------------------------------
--------------------------------다이모스 조지아 patch완료 2017.03.24일-------------------
-----------------------------------------------------------------------------
 
 
-----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.04.12일-------------------
-----------------------------------------------------------------------------



/** 2017-06-26 박철완, 주기적인 패스워드 변경 설정값 추가 */ 
INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'IS_CHANGE_PW_NEEDED', 'Y', '주기적으로 로그인 패스워드를 변경해야 하는지 여부 Y:주기적으로 변경해야 함, N:하지 않아도 됨', 'Y');
go
INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'PW_CHANGE_CYCLE_DAY', '60', '주기적으로 로그인 패스워드를 변경해야 할때 몇일마다 변경해야 하는지 설정값, 30이면 30일마다 변경', 'Y'); 
go
INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'IS_PW_SAFETY_LENGTH', 'Y', '패스워드 변경할때 패스워드 복잡도(특수문자, 숫자,대문자,소문자, 8자이상)를 적용할지 여부', 'Y');
go

/*2017.05.23 박철완**/


/** 2017-09-19 노정현 추가  */

INSERT INTO TACONFIG(COMP_NO,CONFIG_ID,NAME,VALUE$,DESCRIPTION,IS_SYSTEM) 
VALUES('100',NEXT VALUE FOR SQACONFIG_ID,'FILE_TYPE', 'asp,aspx,jsp,php,cer,cdx,asa,php3,war', '파일 업로드 금지 확장자', 'Y');

