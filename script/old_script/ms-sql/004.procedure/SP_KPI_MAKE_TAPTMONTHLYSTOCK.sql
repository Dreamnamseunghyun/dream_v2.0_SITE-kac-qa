CREATE PROCEDURE [dbo].[SP_KPI_MAKE_TAPTMONTHLYSTOCK] (
       @v_comp_no      varchar(6)
      ,@v_user_no      varchar(40)
) 
as
    SET NOCOUNT ON;
    
    declare @v_count          as bigint
     
    DECLARE c_used_part CURSOR FOR
           select 
                a.comp_no
                ,a.wcode_id
                ,left(a.iss_date,6) as yyyymm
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
                and a.comp_no = @v_comp_no
                and a.ptiss_type = 'WOISS'
                and a.iss_date >= left(convert(varchar(8), DATEADD(month,-1,GETDATE()), 112),6)+ '01'  -- 한달전 1일 부터 재 계산 처리...
                and a.iss_date <= CONVERT(varchar(8), getdate(), 112)
            group by a.comp_no,a.wcode_id,left(a.iss_date,6),a.part_id,a.part_grade   
            ;
            
            
    -- c_used_part cursor parameter
    DECLARE  @c1_comp_no    varchar(6)
            ,@c1_wcode_id   bigint
            ,@c1_yyyymm    varchar(6)
            ,@c1_part_id    bigint
            ,@c1_part_grade varchar(20)
            ,@c1_iss_qty    numeric(18,3)
            ,@c1_tot_price  numeric(18,3)
            
            
    DECLARE c_stock CURSOR FOR
           select 
                a.comp_no
                ,a.wcode_id
                ,CONVERT(varchar(6), getdate(), 112) as yyyymm
                ,a.part_id
                ,a.part_grade
                ,a.stock_qty
                ,isnull(a.unit_price,0) as unit_price
                ,a.stock_qty * isnull(a.unit_price,0) as tot_price
            from taptstock a
            where 1=1
                and a.comp_no = @v_comp_no
                and a.stock_qty > 0
            ;
            
    -- c_used_part cursor parameter
    DECLARE  @c2_comp_no   varchar(6)
                ,@c2_wcode_id  bigint
                ,@c2_yyyymm    varchar(6)
                ,@c2_part_id    bigint
                ,@c2_part_grade  varchar(6)
                ,@c2_stock_qty  numeric(18,3)
                ,@c2_unit_price numeric(18,3)
                ,@c2_tot_price numeric(18,3)       
            

       update a set 
           a.issue_qty = 0
           ,a.issue_tot_price = 0
       from taptmonthlystock a
       where 1=1
           and a.yyyymm >= convert(varchar(6), DATEADD(month,-1,GETDATE()), 112)
           and a.yyyymm <= CONVERT(varchar(6), getdate(), 112)
       ;
       
       update a set 
           a.result_tot = 0
           ,a.result_unit_price = 0
           ,a.result_tot_price = 0
       from taptmonthlystock a
       where 1=1
           and a.yyyymm = CONVERT(varchar(6), getdate(), 112)
       ;
       
    
    OPEN c_used_part
    FETCH NEXT FROM c_used_part INTO @c1_comp_no,@c1_wcode_id,@c1_yyyymm,@c1_part_id,@c1_part_grade,@c1_iss_qty,@c1_tot_price
    WHILE (@@FETCH_STATUS=0)
        BEGIN
            -------------------------------------------------------------------------------------------
            select @v_count = count(*)
            from taptmonthlystock
            where comp_no = @c1_comp_no
                and wcode_id = @c1_wcode_id
                and yyyymm = @c1_yyyymm
                and part_id = @c1_part_id
                and part_grade = @c1_part_grade
            ;
           
            if @v_count > 0
               update   a set
                         a.issue_qty = @c1_iss_qty
                        ,a.issue_tot_price = @c1_tot_price
                from taptmonthlystock a
                where a.comp_no = @c1_comp_no
                   and a.wcode_id = @c1_wcode_id
                   and a.yyyymm = @c1_yyyymm
                   and a.part_id = @c1_part_id
                   and a.part_grade = @c1_part_grade
                    ;
           else
               insert into taptmonthlystock( comp_no, wcode_id, yyyymm, part_id, part_grade, issue_qty, issue_tot_price
               ) values (
                   @c1_comp_no, @c1_wcode_id, @c1_yyyymm, @c1_part_id, @c1_part_grade, @c1_iss_qty,  @c1_tot_price
               );

            -------------------------------------------------------------------------------------------
            FETCH NEXT FROM c_used_part INTO @c1_comp_no,@c1_wcode_id,@c1_yyyymm,@c1_part_id,@c1_part_grade,@c1_iss_qty,@c1_tot_price
        END
    CLOSE c_used_part
    DEALLOCATE c_used_part
    
    
    
    OPEN c_stock
    FETCH NEXT FROM c_stock INTO @c2_comp_no,@c2_wcode_id,@c2_yyyymm,@c2_part_id,@c2_part_grade,@c2_stock_qty,@c2_unit_price,@c2_tot_price
    WHILE (@@FETCH_STATUS=0)
        BEGIN
            -------------------------------------------------------------------------------------------
            select @v_count = count(*)
            from taptmonthlystock
            where comp_no = @c2_comp_no
                and wcode_id = @c2_wcode_id
                and yyyymm = @c2_yyyymm
                and part_id = @c2_part_id
                and part_grade = @c2_part_grade
            ;
           
            if @v_count > 0
               update   a set
                         a.result_tot = @c2_stock_qty
                        ,a.result_unit_price = @c2_unit_price
                        ,a.result_tot_price = @c2_tot_price
                from taptmonthlystock a
                where a.comp_no = @c2_comp_no
                   and a.wcode_id = @c2_wcode_id
                   and a.yyyymm = @c2_yyyymm
                   and a.part_id = @c2_part_id
                   and a.part_grade = @c2_part_grade
                    ;
           else
               insert into taptmonthlystock( comp_no, wcode_id, yyyymm, part_id, part_grade, result_tot, result_unit_price, result_tot_price
               ) values (
                   @c2_comp_no, @c2_wcode_id, @c2_yyyymm, @c2_part_id, @c2_part_grade, @c2_stock_qty,  @c2_unit_price, @c2_tot_price
               );
            -------------------------------------------------------------------------------------------
            FETCH NEXT FROM c_stock INTO @c2_comp_no,@c2_wcode_id,@c2_yyyymm,@c2_part_id,@c2_part_grade,@c2_stock_qty,@c2_unit_price,@c2_tot_price
        END
    CLOSE c_stock
    DEALLOCATE c_stock
    

   
    update TABATPGM set 
         exe_by = (select top 1 user_id 
                        from tauser 
                        where comp_no = @v_comp_no 
                            and user_no = @v_user_no 
                       )
        ,last_exe_date = convert(varchar(8), getdate(), 112)
        ,last_exe_time = GETDATE()
    where comp_no = @v_comp_no
        and batpgm_no = 'TAPTMONTHLYSTOCK'
    ;
    
    