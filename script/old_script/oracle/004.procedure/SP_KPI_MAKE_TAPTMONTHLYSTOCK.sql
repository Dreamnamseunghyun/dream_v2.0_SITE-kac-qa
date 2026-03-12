CREATE OR REPLACE procedure SP_KPI_MAKE_TAPTMONTHLYSTOCK(
      v_comp_no     in varchar2      
     ,v_user_no      in varchar2
) is
    v_count                                 number(4); 
    
    -- exec SP_KPI_MAKE_TAPTMONTHLYSTOCK('100','ADMIN');
     
    cursor c_used_part is
           select 
                a.comp_no
                ,a.wcode_id
                ,substr(a.iss_date,1,6) as yyyymm
                ,a.part_id
                ,a.part_grade
                ,sum(case when a.ptiss_mode ='C' then a.iss_qty 
                        when a.ptiss_mode = 'R' then a.iss_qty * -1
                        end) as iss_qty
                ,sum(case when a.ptiss_mode ='C' then a.tot_price 
                        when a.ptiss_mode = 'R' then a.tot_price * -1
                        end) as tot_price
            from taptisshist a
            where 1=1
                and a.comp_no = '100'
                and a.ptiss_type = 'WOISS'
                and a.iss_date >= to_char(trunc(add_months(sysdate,-1),'mm'),'yyyymmdd')  -- 한달전 1일 부터 재 계산 처리...
                and a.iss_date <= to_char(sysdate,'yyyymmdd')
            group by a.comp_no,a.wcode_id,substr(a.iss_date,1,6),a.part_id,a.part_grade   
            ;
            
       cursor c_stock is
           select 
                a.comp_no
                ,a.wcode_id
                ,to_char(sysdate,'yyyymm') as yyyymm
                ,a.part_id
                ,a.part_grade
                ,a.stock_qty
                ,nvl(a.unit_price,0) as unit_price
                ,a.stock_qty * nvl(a.unit_price,0) as tot_price
            from taptstock a
            where 1=1
                and a.comp_no = v_comp_no
                and a.stock_qty > 0
            ;
    
        
begin

   update taptmonthlystock a set 
       a.issue_qty = 0
       ,a.issue_tot_price = 0
   where 1=1
       and a.yyyymm >= to_char(trunc(add_months(sysdate,-1),'mm'),'yyyymm') 
       and a.yyyymm <= to_char(sysdate,'yyyymm')
   ;
   
   update taptmonthlystock a set 
       a.result_tot = 0
       ,a.result_unit_price = 0
       ,a.result_tot_price = 0
   where 1=1
       and a.yyyymm = to_char(sysdate,'yyyymm')
   ;

    
        
   for c1 in c_used_part loop
   
       select count(*)
       into v_count
       from taptmonthlystock
       where comp_no = c1.comp_no
           and wcode_id = c1.wcode_id
           and yyyymm = c1.yyyymm
           and part_id = c1.part_id
           and part_grade = c1.part_grade
       ;
       
       if v_count > 0 then
           update taptmonthlystock  a set
                     a.issue_qty = c1.iss_qty
                    ,a.issue_tot_price = c1.tot_price
            where a.comp_no = c1.comp_no
               and a.wcode_id = c1.wcode_id
               and a.yyyymm = c1.yyyymm
               and a.part_id = c1.part_id
               and a.part_grade = c1.part_grade
                ;
       else
           insert into taptmonthlystock( comp_no, wcode_id, yyyymm, part_id, part_grade, issue_qty, issue_tot_price
           ) values (
               c1.comp_no, c1.wcode_id, c1.yyyymm, c1.part_id, c1.part_grade, c1.iss_qty,  c1.tot_price
           );
       end if;
       
   end loop;
   
   
   for c1 in c_stock loop
   
       select count(*)
       into v_count
       from taptmonthlystock
       where comp_no = c1.comp_no
           and wcode_id = c1.wcode_id
           and yyyymm = c1.yyyymm
           and part_id = c1.part_id
           and part_grade = c1.part_grade
       ;
       
       if v_count > 0 then
           update taptmonthlystock  a set
                     a.result_tot = c1.stock_qty
                    ,a.result_unit_price = c1.unit_price
                    ,a.result_tot_price = c1.tot_price
            where a.comp_no = c1.comp_no
               and a.wcode_id = c1.wcode_id
               and a.yyyymm = c1.yyyymm
               and a.part_id = c1.part_id
               and a.part_grade = c1.part_grade
                ;
       else
           insert into taptmonthlystock( comp_no, wcode_id, yyyymm, part_id, part_grade, result_tot, result_unit_price, result_tot_price
           ) values (
               c1.comp_no, c1.wcode_id, c1.yyyymm, c1.part_id, c1.part_grade, c1.stock_qty,  c1.unit_price, c1.tot_price
           );
       end if;
       
   end loop;
   
   
   
   
   
   
    update TABATPGM set 
         exe_by = (select user_id 
                        from tauser 
                        where comp_no = v_comp_no 
                            and user_no = v_user_no 
                            and rownum = 1
                       )
        ,last_exe_date = to_char(sysdate,'yyyymmdd')
        ,last_exe_time = to_char(sysdate,'yyyymmddhh24miss')
    where comp_no = v_comp_no
        and batpgm_no = 'TAPTMONTHLYSTOCK'
    ;
    
    
    
    
end;
/
