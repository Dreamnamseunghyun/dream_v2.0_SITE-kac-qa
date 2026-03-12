
/* Index 변경 */
DROP INDEX IDX02_TAWORKORDER;

CREATE INDEX IDX02_TAWORKORDER ON TAWORKORDER
(COMP_NO, WO_TYPE, WKOR_DATE, WO_STATUS);







 
 /*2016.12.14일 금형에 사용자 코드 추가건. 박철완**/
 insert into TACDUSRD(comp_no, cdusrd_id, cdusrm_id,cdusrd_no, p_cdusrd_id, description, remark, ord_no, is_use)
select 
    (select comp_no from tacomp where init_ct_path_yn = 'Y')   as comp_no
    ,sqacdusrd_id.nextval as cdusrd_id
    ,(select cdusrm_id from tacdusrm where dir_type = 'EQSTRLOC_NO') as cdusem_id
    ,'IR' as cdusrd_no
    ,0 as p_cdusrd_id
    ,'Internal Repair' as description
    ,'Internal Repairing' as remark
    ,900  as ord_no
    ,'N'  as is_use
from dual;



insert into TACDUSRD(comp_no, cdusrd_id, cdusrm_id,cdusrd_no, p_cdusrd_id, description, remark, ord_no, is_use)
select 
    (select comp_no from tacomp where init_ct_path_yn = 'Y')   as comp_no
    ,sqacdusrd_id.nextval as cdusrd_id
    ,(select cdusrm_id from tacdusrm where dir_type = 'EQSTRLOC_NO') as cdusem_id
    ,'ER' as cdusrd_no
    ,0 as p_cdusrd_id
    ,'External Repair' as description
    ,'External Repairing' as remark
    ,910  as ord_no
    ,'N'  as is_use
from dual;


delete  from TACDUSRD where description like '%Mold Stock%';

insert into TACDUSRD(comp_no, cdusrd_id, cdusrm_id,cdusrd_no, p_cdusrd_id, description, remark, ord_no, is_use)
select 
    (select comp_no from tacomp where init_ct_path_yn = 'Y')   as comp_no
    ,sqacdusrd_id.nextval as cdusrd_id
    ,(select cdusrm_id from tacdusrm where dir_type = 'EQSTRLOC_NO') as cdusem_id
    ,'STOCK' as cdusrd_no
    ,0 as p_cdusrd_id
    ,'Mold Stock' as description
    ,'Mold Stock Storage Location' as remark
    ,920  as ord_no
    ,'Y'  as is_use
from dual;



/*2016.01.13 권한그룹에 일괄매뉴 생성*/
select * from TAUSRGRP;
--그룹별 매뉴
select comp_no, usrgrpmenu_id, usrgrp_id, menu_id from TAUSRGRPMENU where usrgrp_id = 68;

insert into TAUSRGRPMENU(comp_no, usrgrpmenu_id, usrgrp_id, menu_id)
select '100' as comp_no
          ,sqausrgrpmenu_id.nextval as usrgrpmenu_id
          ,68  as usrgrp_id
          ,menu_id
from TAMENU
where is_use = 'Y'
;
-- 그룹별 페이지.
select ugpgau_id, usrgrp_id, page_id from TAUGPGAU where usrgrp_id = 68;

insert into TAUGPGAU(ugpgau_id, usrgrp_id, page_id)
select sqaugpgau_id.nextval as ugpgau_id
       , 68 as usrgrp_id
       , page_id
 from TAPAGE where is_use = 'Y'
 ;
 
 -- 그룹별 탭
select ugpgpgau_id, usrgrp_id, pgpage_id from  TAUGPGPGAU where usrgrp_id = 68;

insert into TAUGPGPGAU(ugpgpgau_id, usrgrp_id, pgpage_id)
select 
    sqaugpgpgau_id.nextval as ugpgpgau_id
    ,68 as usrgrp_id
    ,pgpage_id
from TAPGPAGE
where is_use = 'Y'
;

-- 그룹별 탭 권한..
select ugpgbtnau_id, usrgrp_id, pgbtn_id from TAUGPGBTNAU where usrgrp_id = 68;

insert into TAUGPGBTNAU(ugpgbtnau_id, usrgrp_id, pgbtn_id)
select 
    SQAUGPGBTN_ID.nextval as ugpgbtnau_id
    , 68 as usrgrp_id
    , pgbtn_id
 from TAPGBTN
 where is_use = 'Y'
 ;

 
 /*2016.01.13 다름권한 그룹  권한 카피하기.*/
 -- 그룹별 페이지.
insert into TAUSRGRPMENU(comp_no, usrgrpmenu_id, usrgrp_id, menu_id)
select comp_no, sqausrgrpmenu_id.nextval as usrgrpmenu_id, 68 as usrgrp_id, menu_id  from TAUSRGRPMENU where usrgrp_id = 25;

-- 그룹별 페이지.
insert into TAUGPGAU(ugpgau_id, usrgrp_id, page_id)
select sqaugpgau_id.nextval as ugpgau_id, 68 as usrgrp_id, page_id from TAUGPGAU where usrgrp_id = 25;

 
 -- 그룹별 탭
 insert into TAUGPGPGAU(ugpgpgau_id, usrgrp_id, pgpage_id)
select sqaugpgpgau_id.nextval as ugpgpgau_id, 68 as usrgrp_id, pgpage_id  from  TAUGPGPGAU where usrgrp_id = 25;

-- 그룹별 탭 권한..
insert into TAUGPGBTNAU(ugpgbtnau_id, usrgrp_id, pgbtn_id)
select SQAUGPGBTN_ID.nextval as ugpgbtnau_id, 68 as usrgrp_id, pgbtn_id  from TAUGPGBTNAU where usrgrp_id = 25;

/*영어로 등록되어 있는 다국어를 다른 언어에 영어로 바로 넣기..*/

 insert into TALANG(lang_id, lang, key_type, key_no, key_name, upd_date, is_comm_Js_use, remark)
 select sqalang_id.nextval as lang_id, 'br' as lang, a.key_type, a.key_no, a.key_name, a.upd_date, a.is_comm_Js_use, a.remark
 from (
     select a.lang, a.key_type, a.key_no, a.key_name, a.upd_date, a.is_comm_Js_use, a.remark, b.lang as b_lang
     from talang a,  talang b 
     where a.key_type = b.key_type(+)
               and a.key_no = b.key_no(+)
               and a.lang = 'en' 
               and b.lang (+) = 'br'
        ) a
where a.b_lang is null
;

--SELECT 'INSERT INTO TAUSRGRP(COMP_NO, USRGRP_ID, USRGRP_NO, GROUP_NAME, REMARK) VALUES('''||COMP_NO||''','''||USRGRP_ID||''', '''||USRGRP_NO||''', '''||GROUP_NAME||''','''||REMARK||''');' FROM TAUSRGRP
--SELECT 'INSERT INTO TADEPT(COMP_NO, DEPT_ID, DEPT_NO, DESCRIPTION, P_DEPT_ID) VALUES('''||COMP_NO||''','''||DEPT_ID||''', '''||DEPT_NO||''', '''||DESCRIPTION||''','''||P_DEPT_ID||''');' FROM TADEPT
--SELECT 'INSERT INTO TAEMP(COMP_NO, EMP_ID, EMP_NO, EMP_NAME, DEPT_ID,IS_JOIN) VALUES('''||COMP_NO||''','''||EMP_ID||''', '''||EMP_NO||''', '''||EMP_NAME||''','''||DEPT_ID||''','''||IS_JOIN||''');'  FROM TAEMP
--SELECT  'INSERT INTO TAUSER(COMP_NO, USER_ID, USER_NO, PASSWORD, USER_NAME,USRGRP_ID, INIT_MENU_ID, EMP_ID, IS_USE, MENU_DISPLAY) VALUES('''||COMP_NO||''','''||USER_ID||''', '''||USER_NO||''', '''||PASSWORD||''','''||USER_NAME||''','''||USRGRP_ID||''','''||INIT_MENU_ID||''','''||EMP_ID||''','''||IS_USE||''','''||MENU_DISPLAY||''');'   FROM TAUSER


/*패치 순서.. 잘 지켜야 함..*/
1) table
2) tabutton
3) tacdsysm_d
4) TACONFIG
5) TALANG
6) TAPAGE
7) TAPGBTN
8) TAPGPAGE
9) TAPGGRID
10) TGPGGRIDCOL
11) TAMENU
12. procedure





