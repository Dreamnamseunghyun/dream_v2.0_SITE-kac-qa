---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-03-23 KAC 차한결 최초 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-04-09 김영완 KAC*/
ALTER TABLE TAEDUCERT
ADD (cert_eq_num VARCHAR2(30), cert_eq_parent VARCHAR2(500));
COMMENT ON COLUMN TAEDUCERT.cert_eq_num IS '자격증 시설코드';
COMMENT ON COLUMN TAEDUCERT.cert_eq_parent IS '자격증 상위시설명칭';

/** 2018-04-10 김영완 KAC*/
ALTER TABLE TAEDUPROF
ADD (is_charge VARCHAR2(5));
COMMENT ON COLUMN TAEDUPROF.is_charge IS '담당교수여부';


/** 2018-04-10 차한결 KAC*/
ALTER TABLE TAEQUIPMENT ADD IS_DELETED VARCHAR2(20) DEFAULT 'N';

ALTER TABLE TAWORKORDER  ADD PLANT VARCHAR2(20);
ALTER TABLE TAWOREQ ADD PLANT VARCHAR2(20);
ALTER TABLE TAPMLST ADD PLANT VARCHAR(20);

ALTER TABLE TAPMINSLIST ADD PLANT VARCHAR2(20);
ALTER TABLE TAPMINSDLIST ADD PLANT VARCHAR2(20);
ALTER TABLE TAPMPTRLRSLTLIST ADD PLANT VARCHAR2(20);

ALTER TABLE TAPTSTKTAKELIST ADD PLANT VARCHAR2(20);

ALTER TABLE TAPTPRLIST ADD PLANT VARCHAR2(20);
ALTER TABLE TAPTFCRECLIST ADD PLANT VARCHAR2(20);
ALTER TABLE TAPTPRRECLIST ADD PLANT VARCHAR2(20);
ALTER TABLE TAPTEMGISSLIST ADD PLANT VARCHAR2(20);
ALTER TABLE TAPTISSLIST ADD PLANT VARCHAR2(20);
ALTER TABLE TAPTREPAIRLIST ADD PLANT VARCHAR2(20);

ALTER TABLE TAEQASMB ADD(full_desc VARCHAR2(512));
COMMENT ON COLUMN TAEQASMB.FULL_DESC IS '설비부위FULL명';

ALTER TABLE TAPTEMGISSLIST ADD (req_dept NUMBER(18));
COMMENT ON COLUMN TAPTEMGISSLIST.req_dept IS '긴급출고요청부서';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-10 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-04-16 김영완 KAC*/
CREATE TABLE TAREPORT
(
  COMP_NO           VARCHAR2(6 BYTE),
  report_id         NUMBER(18),
  DESCRIPTION       VARCHAR2(100 BYTE),
  param1            VARCHAR2(30 BYTE),
  param2            VARCHAR2(30 BYTE),
  param3            VARCHAR2(30 BYTE),
  is_use            VARCHAR2(10),
  report_file       VARCHAR2(50)
)
TABLESPACE TBS_MWARE
PCTUSED    0
PCTFREE    10
INITRANS   1
MAXTRANS   255
STORAGE    (
            INITIAL          576K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOLOGGING 
NOCOMPRESS 
NOCACHE
NOPARALLEL
MONITORING;

COMMENT ON TABLE TAREPORT IS '(TAREPORT)리포트출력';
COMMENT ON COLUMN TAREPORT.COMP_NO IS '회사코드';
COMMENT ON COLUMN TAREPORT.report_id IS '리포트 ID';
COMMENT ON COLUMN TAREPORT.DESCRIPTION IS '리포트명';
COMMENT ON COLUMN TAREPORT.param1 IS '추후 필요할 경우 사용 할 파라미터1';
COMMENT ON COLUMN TAREPORT.param2 IS '추후 필요할 경우 사용 할 파라미터2';
COMMENT ON COLUMN TAREPORT.param3 IS '추후 필요할 경우 사용 할 파라미터3';
COMMENT ON COLUMN TAREPORT.is_use IS '사용여부';
COMMENT ON COLUMN TAREPORT.report_file IS '리포트파일명';

CREATE SEQUENCE SQAREPORT_ID START WITH 1000  NOMAXVALUE NOMINVALUE;

/** 2018-04-18 김영완 KAC*/
ALTER TABLE TAEDUPROF
ADD (edu_field VARCHAR2(10));
COMMENT ON COLUMN TAEDUPROF.edu_field IS '교육분야';
ALTER TABLE TAEDUPROF
ADD (insert_date VARCHAR(8), recruit_date VARCHAR2(8));
COMMENT ON COLUMN TAEDUPROF.insert_date IS '등록일';
COMMENT ON COLUMN TAEDUPROF.recruit_date IS '임용일';
ALTER TABLE TAEDUPROF
MODIFY (resp_Work VARCHAR2(4000));

/** 2018-04-19 김영완 KAC*/
ALTER TABLE TAEDUDEPT
MODIFY REMARK VARCHAR2(4000);
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-19 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/** 2018-04-24 차한결 KAC*/
ALTER TABLE TASTWRKPOINT ADD (check_point1 VARCHAR2(200));
ALTER TABLE TASTWRKPOINT ADD (check_point2 VARCHAR2(200));
ALTER TABLE TASTWRKPOINT ADD (check_point3 VARCHAR2(200));
ALTER TABLE TASTWRKPOINT ADD (check_point4 VARCHAR2(200));
COMMENT ON COLUMN TASTWRKPOINT.check_point1 IS '점검항목1';
COMMENT ON COLUMN TASTWRKPOINT.check_point2 IS '점검항목2';
COMMENT ON COLUMN TASTWRKPOINT.check_point3 IS '점검항목3';
COMMENT ON COLUMN TASTWRKPOINT.check_point4 IS '점검항목4';

/** 2018-04-24 김영완 KAC*/
CREATE TABLE TAEDUTOOL
(
  COMP_NO           VARCHAR2(6 BYTE),
  EDUTOOL_ID        NUMBER(18),
  DESCRIPTION       VARCHAR2(300 BYTE),
  TOOL_TYPE         VARCHAR2(20),
  AIRPORT           VARCHAR2(1000 BYTE),
  REMARK            VARCHAR2(4000 BYTE)
)
TABLESPACE TBS_MWARE
PCTUSED    0
PCTFREE    10
INITRANS   1
MAXTRANS   255
STORAGE    (
            INITIAL          576K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOLOGGING 
NOCOMPRESS 
NOCACHE
NOPARALLEL
MONITORING;

COMMENT ON TABLE TAEDUTOOL IS '(TAEDUTOOL)교육교재마스터';
COMMENT ON COLUMN TAEDUTOOL.COMP_NO IS 'COMP_NO';
COMMENT ON COLUMN TAEDUTOOL.EDUTOOL_ID IS '교재ID';
COMMENT ON COLUMN TAEDUTOOL.DESCRIPTION IS '교재명칭';
COMMENT ON COLUMN TAEDUTOOL.TOOL_TYPE IS '구분';
COMMENT ON COLUMN TAEDUTOOL.AIRPORT IS '대상공항';
COMMENT ON COLUMN TAEDUTOOL.REMARK IS '비고';

CREATE SEQUENCE SQAEDUTOOL_ID START WITH 1000  NOMAXVALUE NOMINVALUE;

/** 2018-04-25 김영완 KAC*/
ALTER TABLE TAEDUPRACTICAL
ADD (first_exam_score VARCHAR2(100), first_exam_result VARCHAR2(100), first_exam_by_id NUMBER(18));
COMMENT ON COLUMN TAEDUPRACTICAL.first_exam_score IS '필기시험 배점기준';
COMMENT ON COLUMN TAEDUPRACTICAL.first_exam_result IS '필기시험 평가결과';
COMMENT ON COLUMN TAEDUPRACTICAL.first_exam_by_id IS '필기시험 평가자';

/** 2018-04-26 김영완 KAC*/
ALTER TABLE TAINVTLIST
ADD (business_content VARCHAR2(4000), order_end_yearmon VARCHAR2(10));
COMMENT ON COLUMN TAINVTLIST.business_content IS '추진일정 기록항목';
COMMENT ON COLUMN TAINVTLIST.order_end_yearmon IS '사업기간(종료)';

/** 2018-04-30 차한결 KAC*/
ALTER TABLE TAPMPOINT ADD (check_point1 VARCHAR2(200));
ALTER TABLE TAPMPOINT ADD (check_point2 VARCHAR2(200));
ALTER TABLE TAPMPOINT ADD (check_point3 VARCHAR2(200));
ALTER TABLE TAPMPOINT ADD (check_point4 VARCHAR2(200));
COMMENT ON COLUMN TAPMPOINT.check_point1 IS '점검항목1';
COMMENT ON COLUMN TAPMPOINT.check_point2 IS '점검항목2';
COMMENT ON COLUMN TAPMPOINT.check_point3 IS '점검항목3';
COMMENT ON COLUMN TAPMPOINT.check_point4 IS '점검항목4';

ALTER TABLE TAPMPOINT MODIFY (check_min NUMBER);
ALTER TABLE TAPMPOINT MODIFY (check_max NUMBER);
ALTER TABLE TAPMPOINT MODIFY (check_basis_val NUMBER);

ALTER TABLE TASTEQPOINT MODIFY (MIN_ARITH NUMBER);
ALTER TABLE TASTEQPOINT MODIFY (MAX_ARITH NUMBER);

ALTER TABLE TASTWRKPOINT MODIFY (check_min NUMBER);
ALTER TABLE TASTWRKPOINT MODIFY (check_max NUMBER);
ALTER TABLE TASTWRKPOINT MODIFY (check_basis_val NUMBER);
ALTER TABLE TASTWRKPOINT MODIFY (MIN_ARITH NUMBER);
ALTER TABLE TASTWRKPOINT MODIFY (MAX_ARITH NUMBER);

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-04-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-05-03 김영완 KAC*/
ALTER TABLE TAEDUCOURSELIST
ADD (educert_id NUMBER(18), ord_no VARCHAR2(5));
COMMENT ON COLUMN TAEDUCOURSELIST.educert_id IS '자격증 ID';
COMMENT ON COLUMN TAEDUCOURSELIST.ord_no IS '정렬';

ALTER TABLE TAEDUTCH
ADD (educert_id NUMBER(18), career VARCHAR2(200), edu_comp VARCHAR2(200), tch_edu_cert VARCHAR2(200));
COMMENT ON COLUMN TAEDUTCH.educert_id IS '자격증 ID';
COMMENT ON COLUMN TAEDUTCH.career IS '경력';
COMMENT ON COLUMN TAEDUTCH.edu_comp IS '교육이수';
COMMENT ON COLUMN TAEDUTCH.tch_edu_cert IS '교관 자격증';

ALTER TABLE TAEDUTCH
MODIFY REMARK VARCHAR2(4000);

/** 2018-05-08 김영완 KAC*/
ALTER TABLE TAEDUTCH
ADD (tch_type VARCHAR2(10));
COMMENT ON COLUMN TAEDUTCH.tch_type IS '교관종류(초기/정기, 직무)';

/** 2018-05-09 김영완 KAC*/
CREATE INDEX DAILYTABLE_EMP_DATE ON TADAILYWORKTABLE
(COMP_NO, EMP_ID, WORK_DATE)
NOLOGGING
TABLESPACE TBS_MWARE
PCTFREE    10
INITRANS   2
MAXTRANS   255
STORAGE    (
            INITIAL          256K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOPARALLEL;
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-09 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-05-09 김영완 KAC*/
ALTER TABLE TAEDUUSRCERT
ADD (educertserial_id VARCHAR2(10));
COMMENT ON COLUMN TAEDUUSRCERT.educertserial_id IS '개인자격증식별번호';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-17 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/** 2018-05-18 김영완 KAC*/
ALTER TABLE TAEDUCOURSELIST
ADD (course_comment VARCHAR2(4000));
COMMENT ON COLUMN TAEDUCOURSELIST.course_comment IS '(참고)코멘트';

/** 2018-05-23 김영완 KAC*/
CREATE TABLE TAEDUEQTYPE
(
  COMP_NO           VARCHAR2(6 BYTE),
  EDUEQTYPE_ID      NUMBER(18),
  EDUEQTYPE_NO      VARCHAR2(20),
  DESCRIPTION       VARCHAR2(500 BYTE),
  IS_USE            VARCHAR2(5),
  REMARK            VARCHAR2(4000 BYTE)
)
TABLESPACE TBS_MWARE
PCTUSED    0
PCTFREE    10
INITRANS   1
MAXTRANS   255
STORAGE    (
            INITIAL          576K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOLOGGING 
NOCOMPRESS 
NOCACHE
NOPARALLEL
MONITORING;

COMMENT ON TABLE TAEDUEQTYPE IS '(TAEDUEQTYPE)교육시설구분';
COMMENT ON COLUMN TAEDUEQTYPE.COMP_NO IS 'COMP_NO';
COMMENT ON COLUMN TAEDUEQTYPE.EDUEQTYPE_ID IS '교육시설구분ID';
COMMENT ON COLUMN TAEDUEQTYPE.EDUEQTYPE_NO IS '교육시설구분번호';
COMMENT ON COLUMN TAEDUEQTYPE.DESCRIPTION IS '교육시설구분명';
COMMENT ON COLUMN TAEDUEQTYPE.IS_USE IS '사용여부';
COMMENT ON COLUMN TAEDUEQTYPE.REMARK IS '비고';

CREATE SEQUENCE SQAEDUEQTYPE_ID START WITH 1000  NOMAXVALUE NOMINVALUE;

ALTER TABLE TAEDUTCH
ADD (edueqtype_id NUMBER(18));
COMMENT ON COLUMN TAEDUTCH.edueqtype_id IS '교육시설구분';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-23 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------   
/** 2018-05-25 김영완 KAC*/
ALTER TABLE TAEDUUSRCERTHIST
ADD (stop_date VARCHAR2(8));
COMMENT ON COLUMN TAEDUUSRCERTHIST.stop_date IS '정지일자';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-29 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------  
/** 2018-05-29 김영완 KAC*/
CREATE TABLE TAEDUYEARPLANTARGET
(
  COMP_NO               VARCHAR2(6),
  EDUYEARPLAN_ID        NUMBER(18),
  EDUYEARPLANTARGET_ID  NUMBER(18),
  educrslst_id          NUMBER(18),
  edu_target            VARCHAR2(1000),
  edu_num_people        VARCHAR2(50),
  edu_num_time          VARCHAR2(50),
  REMARK                VARCHAR2(4000)
)
TABLESPACE TBS_MWARE
PCTUSED    0
PCTFREE    10
INITRANS   1
MAXTRANS   255
STORAGE    (
            INITIAL          576K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOLOGGING 
NOCOMPRESS 
NOCACHE
NOPARALLEL
MONITORING;

COMMENT ON TABLE TAEDUYEARPLANTARGET IS '(TAEDUYEARPLANTARGET)교육훈련대상(초기/정기)';
COMMENT ON COLUMN TAEDUYEARPLANTARGET.COMP_NO IS '회사코드';
COMMENT ON COLUMN TAEDUYEARPLANTARGET.EDUYEARPLAN_ID IS '교육훈련계획 ID';
COMMENT ON COLUMN TAEDUYEARPLANTARGET.EDUYEARPLANTARGET_ID IS '교육훈련대상 ID';
COMMENT ON COLUMN TAEDUYEARPLANTARGET.educrslst_id IS '교육훈련과정 ID';
COMMENT ON COLUMN TAEDUYEARPLANTARGET.edu_target IS '교육대상';
COMMENT ON COLUMN TAEDUYEARPLANTARGET.edu_num_people IS '인원';
COMMENT ON COLUMN TAEDUYEARPLANTARGET.edu_num_time IS '회수(기간)';
COMMENT ON COLUMN TAEDUYEARPLANTARGET.REMARK IS '비고';

CREATE SEQUENCE SQAEDUYEARPLANTARGET_ID START WITH 1000  NOMAXVALUE NOMINVALUE;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-05-31 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-05-31 김영완 KAC*/
ALTER TABLE TAEDUEQTYPE
ADD (print_desc VARCHAR2(500));
COMMENT ON COLUMN TAEDUEQTYPE.print_desc IS '교관출력시설구분';

/** 2018-06-01 김영완 KAC*/
ALTER TABLE TAPMEQUIP MODIFY (is_active DEFAULT 'Y');

/** 2018-06-06 김영완 KAC*/
CREATE TABLE TAEDUWORKEQCTG
(
  COMP_NO       VARCHAR2(6 BYTE)                NOT NULL,
  WORKTABLE_ID  NUMBER(18)                      NOT NULL,
  EQCTG_ID      NUMBER(18)                      NOT NULL,
  EMP_ID        NUMBER(18)
)
TABLESPACE TBS_MWARE
PCTUSED    0
PCTFREE    10
INITRANS   1
MAXTRANS   255
STORAGE    (
            INITIAL          320K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOLOGGING 
NOCOMPRESS 
NOCACHE
NOPARALLEL
MONITORING;

COMMENT ON TABLE TAEDUWORKEQCTG IS '(TAEDUWORKEQCTG)근무표별 시설종류';
COMMENT ON COLUMN TAEDUWORKEQCTG.COMP_NO IS '회사코드';
COMMENT ON COLUMN TAEDUWORKEQCTG.WORKTABLE_ID IS '근무표 ID';
COMMENT ON COLUMN TAEDUWORKEQCTG.EQCTG_ID IS '시설종류';
COMMENT ON COLUMN TAEDUWORKEQCTG.EMP_ID IS '사원 ID';

CREATE UNIQUE INDEX PK_TAEDUWORKEQCTG_ID ON TAEDUWORKEQCTG
(COMP_NO, WORKTABLE_ID, EQCTG_ID, EMP_ID)
NOLOGGING
TABLESPACE TBS_MWARE
PCTFREE    10
INITRANS   2
MAXTRANS   255
STORAGE    (
            INITIAL          384K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOPARALLEL;

ALTER TABLE TAEDUWORKEQCTG ADD (
  CONSTRAINT PK_TAEDUWORKEQCTG_ID
 PRIMARY KEY
 (COMP_NO, WORKTABLE_ID, EQCTG_ID, EMP_ID)
    USING INDEX 
    TABLESPACE TBS_MWARE
    PCTFREE    10
    INITRANS   2
    MAXTRANS   255
    STORAGE    (
                INITIAL          384K
                NEXT             1M
                MINEXTENTS       1
                MAXEXTENTS       UNLIMITED
                PCTINCREASE      0
               ));

CREATE INDEX IDX_TAEDUWORKEQCTG_1 ON TAEDUWORKEQCTG
(WORKTABLE_ID, EMP_ID)
NOLOGGING
TABLESPACE TBS_MWARE
PCTFREE    10
INITRANS   2
MAXTRANS   255
STORAGE    (
            INITIAL          384K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOPARALLEL;
               
CREATE INDEX DAILYTABLE_EMP_WORK ON TADAILYWORKTABLE
(COMP_NO, EMP_ID, WORKTABLE_ID)
NOLOGGING
TABLESPACE TBS_MWARE
PCTFREE    10
INITRANS   2
MAXTRANS   255
STORAGE    (
            INITIAL          256K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOPARALLEL;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-07 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-08 김영완 KAC*/
CREATE TABLE TAMNGPTORI
(
  COMP_NO       VARCHAR2(6)                     NOT NULL,
  oritable_id   NUMBER(18)                      NOT NULL,
  oritable_type VARCHAR2(20)                    NOT NULL,
  oritable_name VARCHAR2(100)                   NOT NULL,
  description   VARCHAR2(500)
)
TABLESPACE TBS_MWARE
PCTUSED    0
PCTFREE    10
INITRANS   1
MAXTRANS   255
STORAGE    (
            INITIAL          320K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOLOGGING 
NOCOMPRESS 
NOCACHE
NOPARALLEL
MONITORING;

COMMENT ON TABLE TAMNGPTORI IS '(TAMNGPTORI)원본테이블';
COMMENT ON COLUMN TAMNGPTORI.oritable_id IS '테이블 ID';
COMMENT ON COLUMN TAMNGPTORI.oritable_type IS '테이블 종류(업무별 이동을 위한 값)';
COMMENT ON COLUMN TAMNGPTORI.oritable_name IS '테이블명';
COMMENT ON COLUMN TAMNGPTORI.description IS '업무명';

CREATE UNIQUE INDEX PK_TAoritable_id ON TAMNGPTORI
(COMP_NO, oritable_id)
NOLOGGING
TABLESPACE TBS_MWARE
PCTFREE    10
INITRANS   2
MAXTRANS   255
STORAGE    (
            INITIAL          384K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOPARALLEL;

ALTER TABLE TAMNGPTORI ADD (
  CONSTRAINT PK_TAoritable_id
 PRIMARY KEY
 (COMP_NO, oritable_id)
    USING INDEX 
    TABLESPACE TBS_MWARE
    PCTFREE    10
    INITRANS   2
    MAXTRANS   255
    STORAGE    (
                INITIAL          384K
                NEXT             1M
                MINEXTENTS       1
                MAXEXTENTS       UNLIMITED
                PCTINCREASE      0
               ));

CREATE TABLE TAMNGPTCOPY
(
  COMP_NO       VARCHAR2(6)                     NOT NULL,
  copytable_id  NUMBER(18)                      NOT NULL,
  copytable_type VARCHAR2(20)                    NOT NULL,
  copytable_name VARCHAR2(100)                   NOT NULL,
  description   VARCHAR2(500),
  copytable_version varchar2(10)
)
TABLESPACE TBS_MWARE
PCTUSED    0
PCTFREE    10
INITRANS   1
MAXTRANS   255
STORAGE    (
            INITIAL          320K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOLOGGING 
NOCOMPRESS 
NOCACHE
NOPARALLEL
MONITORING;

COMMENT ON TABLE TAMNGPTCOPY IS '(TAMNGPTCOPY)복사테이블';
COMMENT ON COLUMN TAMNGPTCOPY.copytable_id IS '테이블 ID';
COMMENT ON COLUMN TAMNGPTCOPY.copytable_type IS '테이블 종류(업무별 이동을 위한 값)';
COMMENT ON COLUMN TAMNGPTCOPY.copytable_name IS '테이블명';
COMMENT ON COLUMN TAMNGPTCOPY.description IS '업무명';
COMMENT ON COLUMN TAMNGPTCOPY.copytable_version IS '버전';

CREATE UNIQUE INDEX PK_TAcopytable_id ON TAMNGPTCOPY
(COMP_NO, copytable_id)
NOLOGGING
TABLESPACE TBS_MWARE
PCTFREE    10
INITRANS   2
MAXTRANS   255
STORAGE    (
            INITIAL          384K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOPARALLEL;

ALTER TABLE TAMNGPTCOPY ADD (
  CONSTRAINT PK_TAcopytable_id
 PRIMARY KEY
 (COMP_NO, copytable_id)
    USING INDEX 
    TABLESPACE TBS_MWARE
    PCTFREE    10
    INITRANS   2
    MAXTRANS   255
    STORAGE    (
                INITIAL          384K
                NEXT             1M
                MINEXTENTS       1
                MAXEXTENTS       UNLIMITED
                PCTINCREASE      0
               ));

CREATE SEQUENCE SQAoritable_id START WITH 1000  NOMAXVALUE NOMINVALUE;
CREATE SEQUENCE SQAcopytable_id START WITH 1000  NOMAXVALUE NOMINVALUE;
             
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-11 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-12 김영완 KAC*/
CREATE TABLE TAMNGPTHIST
(
  COMP_NO       VARCHAR2(6)                     NOT NULL,
  histtable_id  NUMBER(18)                      NOT NULL,
  oritable_id   NUMBER(18),
  copytable_id  NUMBER(18),
  hist_date     VARCHAR2(12),
  hist_user     NUMBER(18),
  REMARK        VARCHAR2(500)
)
TABLESPACE TBS_MWARE
PCTUSED    0
PCTFREE    10
INITRANS   1
MAXTRANS   255
STORAGE    (
            INITIAL          320K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOLOGGING 
NOCOMPRESS 
NOCACHE
NOPARALLEL
MONITORING;

COMMENT ON TABLE TAMNGPTHIST IS '(TAMNGPTHIST)테이블이력';
COMMENT ON COLUMN TAMNGPTHIST.histtable_id IS '테이블이력 ID';
COMMENT ON COLUMN TAMNGPTHIST.oritable_id IS '테이블 ID';
COMMENT ON COLUMN TAMNGPTHIST.copytable_id IS '테이블 ID';
COMMENT ON COLUMN TAMNGPTHIST.hist_date IS '이력일자';
COMMENT ON COLUMN TAMNGPTHIST.hist_user IS '이력변경자';
COMMENT ON COLUMN TAMNGPTHIST.REMARK IS '비고(변경내용)';

CREATE UNIQUE INDEX PK_TAhisttable_id ON TAMNGPTHIST
(COMP_NO, histtable_id)
NOLOGGING
TABLESPACE TBS_MWARE
PCTFREE    10
INITRANS   2
MAXTRANS   255
STORAGE    (
            INITIAL          384K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOPARALLEL;

ALTER TABLE TAMNGPTHIST ADD (
  CONSTRAINT PK_TAhisttable_id
 PRIMARY KEY
 (COMP_NO, histtable_id)
    USING INDEX 
    TABLESPACE TBS_MWARE
    PCTFREE    10
    INITRANS   2
    MAXTRANS   255
    STORAGE    (
                INITIAL          384K
                NEXT             1M
                MINEXTENTS       1
                MAXEXTENTS       UNLIMITED
                PCTINCREASE      0
               ));

CREATE SEQUENCE SQAhisttable_id START WITH 1000  NOMAXVALUE NOMINVALUE;

ALTER TABLE TAMNGPTORI
MODIFY (oritable_name VARCHAR2(100) NULL, oritable_type VARCHAR2(20) NULL);
ALTER TABLE TAMNGPTCOPY
MODIFY (copytable_name VARCHAR2(100) NULL, copytable_type VARCHAR2(20) NULL);

ALTER TABLE TAMNGPTCOPY
ADD (REMARK VARCHAR2(500));
COMMENT ON COLUMN TAMNGPTCOPY.REMARK IS '비고';

CREATE TABLE tapminsdsched_1
AS
SELECT * FROM TAPMINSDSCHED WHERE 1=2
;

CREATE TABLE tapminsdsched_2
AS
SELECT * FROM TAPMINSDSCHED WHERE 1=2
;

CREATE TABLE tapminsdsched_3
AS
SELECT * FROM TAPMINSDSCHED WHERE 1=2
;

CREATE TABLE TAPMINSDLIST_1
AS
SELECT * FROM TAPMINSDLIST WHERE 1=2
;

CREATE TABLE TAPMINSDLIST_2
AS
SELECT * FROM TAPMINSDLIST WHERE 1=2
;

CREATE TABLE TAPMINSDLIST_3
AS
SELECT * FROM TAPMINSDLIST WHERE 1=2
;

CREATE TABLE TAPMINSDPOINT_1
AS
SELECT * FROM TAPMINSDPOINT WHERE 1=2
;

CREATE TABLE TAPMINSDPOINT_2
AS
SELECT * FROM TAPMINSDPOINT WHERE 1=2
;

CREATE TABLE TAPMINSDPOINT_3
AS
SELECT * FROM TAPMINSDPOINT WHERE 1=2
;

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-20 김영완 KAC*/
ALTER TABLE TAEQCTG
ADD (is_hist VARCHAR2(5));
COMMENT ON COLUMN TAEQCTG.is_hist IS '이력관리대상';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-06-25 차한결 KAC*/
ALTER TABLE TAPMLST ADD (step_num NUMBER(10));
COMMENT ON COLUMN TAPMLST.step_num IS '점검순서';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-06-27 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-04 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-11 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-07-12 차한결 KAC*/
ALTER TABLE TAEQPART ADD (tot_maint_price NUMBER(18,3));
COMMENT ON COLUMN TAEQPART.tot_maint_price IS '유지보수비용';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-13 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-07-25 차한결 KAC*/
ALTER TABLE TARCMLIST ADD eqctg_id NUMBER(18);
COMMENT ON COLUMN TARCMLIST.eqctg_id IS '시설종류ID';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-07-30 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-23 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-27 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-08-28 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-09-06 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-09-13 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/** 2018-09-16 차한결 KAC*/
ALTER TABLE TAWONGPOINT ADD (REPAIR_VALUE NUMBER (18,3));
COMMENT ON COLUMN TAWONGPOINT.REPAIR_VALUE IS '조치결과점검값';

ALTER TABLE TAPMPOINT ADD (first_std_value number);
COMMENT ON COLUMN TAPMPOINT.first_std_value IS '최초표준치';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-09-19 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/* 2018-09-28 차한결 KAC*/
CREATE SEQUENCE SQADOCCNTRMAIL_ID
  START WITH 1000
  MAXVALUE 999999999999999999
  MINVALUE 1
  NOCYCLE
  NOCACHE
  NOORDER;
  
CREATE TABLE TADOCCNTRMAIL(
comp_no varchar2(6)
,doccntrmail_id number(18)
,doccntr_id number(18)
,eqloc_id number(18)
);

ALTER TABLE TADOCCNTRMAIL ADD (
  CONSTRAINT PK_TADOCCNTRMAIL
 PRIMARY KEY
 (COMP_NO, doccntrmail_id)
    USING INDEX 
    TABLESPACE TBS_MWARE
    PCTFREE    10
    INITRANS   2
    MAXTRANS   255
    STORAGE    (
                INITIAL          64K
                NEXT             1M
                MINEXTENTS       1
                MAXEXTENTS       UNLIMITED
                PCTINCREASE      0
               ));

COMMENT ON TABLE TADOCCNTRMAIL IS '공지사항 메일발송';
COMMENT ON COLUMN TADOCCNTRMAIL.COMP_NO IS '회사코드';
COMMENT ON COLUMN TADOCCNTRMAIL.DOCCNTRMAIL_ID IS '메일발송 ID';
COMMENT ON COLUMN TADOCCNTRMAIL.doccntr_id IS '공지사항ID';
COMMENT ON COLUMN TADOCCNTRMAIL.eqloc_id IS '시설위치';

/* 2018-10-02 차한결 KAC*/
CREATE TABLE TAEQTOOLHIST
(
    comp_no VARCHAR2(6 BYTE)
    ,eqtoolhist_id NUMBER(18)
    ,equip_id NUMBER(18)
    ,step_num NUMBER (10)
    ,cal_no varchar2(30)
    ,cal_date varchar2(8)
    ,cal_desc varchar2(200)
    ,cal_vendor varchar2(100)
    ,remark varchar2(300)
)
TABLESPACE TBS_MWARE
PCTUSED    0
PCTFREE    10
INITRANS   1
MAXTRANS   255
STORAGE    (
            INITIAL          64K
            NEXT             1M
            MINEXTENTS       1
            MAXEXTENTS       UNLIMITED
            PCTINCREASE      0
            BUFFER_POOL      DEFAULT
           )
NOLOGGING 
NOCOMPRESS 
NOCACHE
NOPARALLEL
MONITORING;

ALTER TABLE TAEQTOOLHIST ADD (
  CONSTRAINT PK_TAEQTOOLHIST
 PRIMARY KEY
 (COMP_NO, EQTOOLHIST_ID)
    USING INDEX 
    TABLESPACE TBS_MWARE
    PCTFREE    10
    INITRANS   2
    MAXTRANS   255
    STORAGE    (
                INITIAL          64K
                NEXT             1M
                MINEXTENTS       1
                MAXEXTENTS       UNLIMITED
                PCTINCREASE      0
               ));

COMMENT ON TABLE TAEQTOOLHIST IS '(TAEQTOOL)계측기(공구)이력정보';
COMMENT ON COLUMN TAEQTOOLHIST.COMP_NO IS '회사코드';
COMMENT ON COLUMN TAEQTOOLHIST.eqtoolhist_id IS '계측기이력정보ID';
COMMENT ON COLUMN TAEQTOOLHIST.equip_id IS '시설번호';
COMMENT ON COLUMN TAEQTOOLHIST.step_num IS '순번';
COMMENT ON COLUMN TAEQTOOLHIST.cal_no IS '교정번호';
COMMENT ON COLUMN TAEQTOOLHIST.cal_date IS '교정일자';
COMMENT ON COLUMN TAEQTOOLHIST.cal_desc IS '내용';
COMMENT ON COLUMN TAEQTOOLHIST.cal_vendor IS '교정업체명';
COMMENT ON COLUMN TAEQTOOLHIST.remark IS '비고';

CREATE SEQUENCE SQAEQTOOLHIST_ID
  START WITH 1000
  MAXVALUE 999999999999999999
  MINVALUE 1
  NOCYCLE
  NOCACHE
  NOORDER;
  
ALTER TABLE TAFAILURE MODIFY description VARCHAR2(100);

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-02 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/** 2018-10-05 이지수 KAC*/
CREATE TABLE TAEXCELTAB (    
 EXCELTAB_ID number(18) not null     
,EXCELTAB_NO varchar2(30)    
,DESCRIPTION varchar2(256)    
,TABLE_NAME varchar2(40)    
,UPLOAD_PGM_NAME varchar2(40)    
,EXCELLIST_STATUS varchar2(20)    
,IS_USE varchar2(20)    
,REMARK varchar2(512)    
,UPD_DATE date    
,UPD_BY number(18)    
,CONSTRAINT PK_TAEXCELTAB PRIMARY KEY(EXCELTAB_ID)    );    
    
CREATE SEQUENCE SQAEXCELTAB_ID START WITH 1000  NOMAXVALUE NOMINVALUE;

COMMENT ON TABLE TAEXCELTAB IS '(TAEXCELTAB)Excel 데이타 업로드 유형';
COMMENT ON COLUMN TAEXCELTAB.EXCELTAB_ID IS 'Excel 데이타 유형 ID';
COMMENT ON COLUMN TAEXCELTAB.EXCELTAB_NO IS 'Excel 데이타 유형No';
COMMENT ON COLUMN TAEXCELTAB.DESCRIPTION IS '파일 유형명';
COMMENT ON COLUMN TAEXCELTAB.TABLE_NAME IS '데이타 테이블 명';
COMMENT ON COLUMN TAEXCELTAB.UPLOAD_PGM_NAME IS '데이타 처리 프로그램 명';
COMMENT ON COLUMN TAEXCELTAB.EXCELLIST_STATUS IS '유형작성상태[포맷작성중,포맷확정]';
COMMENT ON COLUMN TAEXCELTAB.IS_USE IS '사용여부';
COMMENT ON COLUMN TAEXCELTAB.REMARK IS '비고';
COMMENT ON COLUMN TAEXCELTAB.UPD_DATE IS '수정일';
COMMENT ON COLUMN TAEXCELTAB.UPD_BY IS '수정자';

CREATE TABLE TAEXCELCOL (    
 EXCELCOLUMN_ID number(18) not null     
,EXCELTAB_ID number(18)    
,ORD_NO varchar2(20)    
,EXCEL_COL_NAME varchar2(126)    
,IS_KEY varchar2(20)    
,TABLE_COL_NAME varchar2(40)    
,DESCRIPTION varchar2(126)    
,TABLE_COL_TYPE varchar2(20)    
,TABLE_COL_SIZE varchar2(20)    
,REMARK varchar2(512)    
,UPD_DATE date    
,UPD_BY number(18)    
,IS_EDITABLE varchar2(20)
,IS_SYSTEM varchar2(20) default 'N'
,IS_SYSTEM_DISPLAY varchar2(20) default 'N'
,IS_USE varchar2(20) DEFAULT 'Y'
,CONSTRAINT PK_TAEXCELCOL PRIMARY KEY(EXCELCOLUMN_ID)    );    
    
CREATE SEQUENCE SQAEXCELCOLUMN_ID START WITH 1000  NOMAXVALUE NOMINVALUE;

COMMENT ON TABLE TAEXCELCOL IS '(TAEXCELCOL)Excel 데이타 업로드 컬럼유형';
COMMENT ON COLUMN TAEXCELCOL.EXCELCOLUMN_ID IS 'Excel 데이타 업로드 유형 ID';
COMMENT ON COLUMN TAEXCELCOL.EXCELTAB_ID IS 'Excel 데이타 업로드 유형 ID';
COMMENT ON COLUMN TAEXCELCOL.ORD_NO IS '조회순서';
COMMENT ON COLUMN TAEXCELCOL.EXCEL_COL_NAME IS 'Excel Column 명';
COMMENT ON COLUMN TAEXCELCOL.IS_KEY IS 'key 여부';
COMMENT ON COLUMN TAEXCELCOL.TABLE_COL_NAME IS '데이타 컬럼명';
COMMENT ON COLUMN TAEXCELCOL.DESCRIPTION IS '컬럼COMMENTS';
COMMENT ON COLUMN TAEXCELCOL.TABLE_COL_TYPE IS '데이타 컬럼타입';
COMMENT ON COLUMN TAEXCELCOL.TABLE_COL_SIZE IS '데이타 컬럼size';
COMMENT ON COLUMN TAEXCELCOL.REMARK IS '비고';
COMMENT ON COLUMN TAEXCELCOL.UPD_DATE IS '수정일';
COMMENT ON COLUMN TAEXCELCOL.UPD_BY IS '수정자';
COMMENT ON COLUMN TAEXCELCOL.IS_EDITABLE IS '수정가능여부';
COMMENT ON COLUMN TAEXCELCOL.IS_SYSTEM IS '시스템 컬럼여부';
COMMENT ON COLUMN TAEXCELCOL.IS_SYSTEM_DISPLAY IS '시스템 컬럼중에 사용자 표시컬럼여부';
COMMENT ON COLUMN TAEXCELCOL.IS_USE IS '사용여부';

CREATE TABLE TAEXCELTABLIST (        
 COMP_NO varchar2(6) not null         
,EXCELTABLIST_ID number(18) not null         
,EXCELTAB_ID number(18)        
,UPLOAD_DATE varchar2(8)        
,UPLOAD_BY number(18)        
,EXECUTE_DATE varchar2(8)        
,EXECUTE_BY number(18)        
,REMARK varchar2(512)        
,UPD_DATE varchar2(50)        
,UPD_BY number(18)        
,CONSTRAINT PK_TAEXCELTABLIST PRIMARY KEY(COMP_NO, EXCELTABLIST_ID)    );        
        
CREATE SEQUENCE SQAEXCELTABLIST_ID START WITH 1000  NOMAXVALUE NOMINVALUE;

COMMENT ON TABLE TAEXCELTABLIST IS '(TAEXCELTABLIST)Excel 업로드 리스트';
COMMENT ON COLUMN TAEXCELTABLIST.COMP_NO IS '회사코드';
COMMENT ON COLUMN TAEXCELTABLIST.EXCELTABLIST_ID IS 'Excel 데이타 업로드 리스트 ID';
COMMENT ON COLUMN TAEXCELTABLIST.EXCELTAB_ID IS 'Excel 데이타 업로드 유형 ID';
COMMENT ON COLUMN TAEXCELTABLIST.UPLOAD_DATE IS '업로드 일자';
COMMENT ON COLUMN TAEXCELTABLIST.UPLOAD_BY IS '업로드 담당자';
COMMENT ON COLUMN TAEXCELTABLIST.EXECUTE_DATE IS '프로그램실행 일자';
COMMENT ON COLUMN TAEXCELTABLIST.EXECUTE_BY IS '프로그램 실행담당자';
COMMENT ON COLUMN TAEXCELTABLIST.REMARK IS '비고';
COMMENT ON COLUMN TAEXCELTABLIST.UPD_DATE IS '수정일';
COMMENT ON COLUMN TAEXCELTABLIST.UPD_BY IS '수정자';

CREATE TABLE TYEQMACHINE (
COMP_NO varchar2(6) not null 
,USER_NO varchar2(20) not null 
,SUNBEON number(18) not null 
,EXCEL_NO varchar2(30)
,PLANT varchar2(200)
,ITEM_NO varchar2(200)
,DESCRIPTION varchar2(512)
,L1 varchar2(200)
,L2 varchar2(200)
,L3 varchar2(200)
,L4 varchar2(200)
,L5 varchar2(200)
,L6 varchar2(200)
,L7 varchar2(200)
,L8 varchar2(200)
,L9 varchar2(200)
,C1 varchar2(200)
,C2 varchar2(200)
,C3 varchar2(200)
,C4 varchar2(200)
,C5 varchar2(200)
,EQ_GRADE varchar2(20)
,DEPT_NO varchar2(100)
,MAIN_MNG varchar2(100)
,SUB_MNG varchar2(100)
,BUY_DATE varchar2(30)
,SETUP_DATE varchar2(30)
,BUY_AMT varchar2(100)
,PLF_TYPE varchar2(100)
,MAKER varchar2(100)
,SUPPLIER varchar2(100)
,COUNTRY_MAKER varchar2(100)
,MODEL_NO varchar2(100)
,SERIAL_NO varchar2(100)
,CAPACITY varchar2(512)
,UTIL_CAPA varchar2(512)
,IS_LAW_EQ varchar2(20)
,AS_VENDOR varchar2(256)
,AS_NAME varchar2(256)
,AS_PHONE varchar2(256)
,OLD_EQ_NO varchar2(20)
,REMARK varchar2(1024)
,UPD_DATE varchar2(8)
,CONSTRAINT PK_TYEQMACHINE PRIMARY KEY(COMP_NO,USER_NO,SUNBEON)    );


CREATE TABLE TYEQMACHINE_EXCEL (
SUNBEON VARCHAR2 (30)
,CU_TYPE  VARCHAR2 (20) 
,EXCEL_NO varchar2(100)
,PLANT varchar2(100)
,OLD_EQ_NO varchar2(100)
,ITEM_NO varchar2(30)
,DESCRIPTION varchar2(100)
,L1 varchar2(100)
,L2 varchar2(100)
,L3 varchar2(100)
,L4 varchar2(100)
,L5 varchar2(100)
,L6 varchar2(100)
,L7 varchar2(100)
,L8 varchar2(100)
,L9 varchar2(100)
,C1 varchar2(100)
,C2 varchar2(100)
,C3 varchar2(100)
,C4 varchar2(100)
,C5 varchar2(100)
,EQ_GRADE varchar2(100)
,DEPT_NO varchar2(100)
,DEPT_NAME varchar2(100)
,MAIN_MNG varchar2(100)
,SUB_MNG varchar2(100)
,BUY_DATE varchar2(100)
,SETUP_DATE varchar2(100)
,BUY_AMT varchar2(100)
,PLF_TYPE varchar2(100)
,MAKER varchar2(100)
,SUPPLIER varchar2(100)
,COUNTRY_MAKER varchar2(100)
,MODEL_NO varchar2(100)
,SERIAL_NO varchar2(100)
,CAPACITY varchar2(100)
,UTIL_CAPA varchar2(100)
,IS_LAW_EQ varchar2(100)
,AS_VENDOR varchar2(100)
,AS_NAME varchar2(100)
,AS_PHONE varchar2(100)
,REMARK varchar2(512)
,FI_ASSET_NO varchar2(100)
,FI_ASSET_DESC varchar2(512)
,SKEY_ID NUMBER(18) not null 
,COMP_NO varchar2(6) not null 
,USER_NO varchar2(30) not null 
,IS_SUCCESS varchar2(20)
,MESSAGE varchar2(1024)
,CONSTRAINT PK_TYEQMACHINE_EXCEL PRIMARY KEY(SKEY_ID,COMP_NO,USER_NO)    );

CREATE SEQUENCE SQASKEY_ID START WITH 1000  NOMAXVALUE NOMINVALUE;

/** 2018-10-06 차한결 KAC*/
ALTER TABLE TAEQTOOLHIST ADD (IS_PASS char(1));
COMMENT ON COLUMN TAEQTOOLHIST.IS_PASS IS '합격여부';

ALTER TABLE TAPTISSHIST ADD (bwart_code varchar2(20));
COMMENT ON COLUMN TAPTISSHIST.BWART_CODE IS '이동유형';
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-06 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-12 운영서버 적용*/ 
---------------------------------------------- -----------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-14 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-17 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/**2018-10-19 김정우 */

ALTER TABLE TAEQTOOL ADD CYCLE NUMBER(18);
ALTER TABLE TAEQTOOL ADD PERIOD_TYPE VARCHAR2(20);
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-10-20 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

/**2018-10-21 김정우 */
ALTER TABLE TABDLST ADD OBSTACLES_DESC VARCHAR2(256);
COMMENT ON COLUMN TABDLST.OBSTACLES_DESC IS '장애장치명';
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
/**2018-11-21 차한결 */
ALTER TABLE TADOCUMENT MODIFY (object_type varchar2(20));
ALTER TABLE TAOBJDOC MODIFY (object_type varchar2(20));

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2018-12-07 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/**2018-12-13 차한결 */
 ALTER TABLE TAPMINSPOINT MODIFY (result_value NUMBER);
 ALTER TABLE TAPMINSDPOINT MODIFY (result_value NUMBER);
 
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
/**2019-04-25 차한결 */
ALTER TABLE TAAPPRLIST ADD (object_eqloc_id number(18));
COMMENT ON COLUMN TAAPPRLIST.object_eqloc_id IS '요청자시설현장';

ALTER TABLE TAAPPRLIST ADD (object_dept_id number(18));
COMMENT ON COLUMN TAAPPRLIST.object_dept_id IS '요청자부서';

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2019-05-21 운영서버 적용*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------