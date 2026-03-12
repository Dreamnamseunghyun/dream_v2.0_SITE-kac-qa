---------------------------------------------------------------------------------------------------------------------------------------------------
/* 2016-10-06 
 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/* 1. Put the All Employee in the User Table with password "kEhtWX7kmN1bbkBGrmgEcg=="*/
insert into tauser(comp_no, user_id,user_no,password,user_name,usrgrp_id,emp_id,m_phone,e_mail,is_use
                        ,INIT_MENU_ID, REG_DATE, SECUR_GRADE, SCRN_FONT_SIZE, IS_MONITOR,  ALARM_VIEW_YN)
     select comp_no
         , sqauser_id.nextval
         , emp_no
         , '주석 참조'
         ,emp_name
         ,(select usrgrp_id from TAUSRGRP where usrgrp_no='ADMIN' and comp_no='110') as usrgrp_id
         ,emp_id
         ,m_phone
         ,e_mail
         ,'Y'
         ,(select menu_id from TAMENU where page_id = (select page_id from TAPAGE where file_name = 'maWoWeekWoList'))
         ,to_char(sysdate,'yyyymmdd')
         ,'2'
         ,'GENERAL'
         ,'N'
         ,'N'
      from taemp
      ;
