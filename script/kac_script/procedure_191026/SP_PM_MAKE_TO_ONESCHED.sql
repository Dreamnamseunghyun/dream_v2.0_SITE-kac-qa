CREATE OR REPLACE PROCEDURE SP_PM_MAKE_TO_ONESCHED(
      v_comp_no          IN varchar2      
     ,v_pm_id              IN number
) IS
    v_count                         number(20); 
    
    -- exec SP_PM_MAKE_WORKORDER('100','ADMIN');
    CURSOR c_pm_sched_list IS
        SELECT 
             b.pm_type
            ,b.wo_type
            ,A.pmsched_id
            ,b.pm_id
        FROM TAPMSCHED A, TAPMLST b
        WHERE 1=1
            AND A.comp_no = b.comp_no
            AND A.pm_id = b.pm_id
            AND A.pm_id = v_pm_id
            AND A.comp_no = v_comp_no
            AND b.is_active = 'Y'
            AND b.is_last_version = 'Y'
            AND A.pmsched_status = 'P' -- not release work order 
            AND ( to_date(A.sched_date,'yyyymmdd') - trunc(sysdate) ) <= nvl(b.wo_res_bef,7)
        ORDER BY sched_date
        ;
        
    CURSOR c_pmins_sched_list IS
        SELECT 
             b.pm_type
            ,b.wo_type
            ,A.pminssched_id
            ,b.pm_id
        FROM TAPMINSSCHED A, TAPMLST b
        WHERE 1=1
            AND A.comp_no = b.comp_no
            AND A.pm_id = b.pm_id
            AND A.pm_id = v_pm_id
            AND A.comp_no = v_comp_no
            AND b.is_active = 'Y'
            AND b.is_last_version = 'Y'
            AND A.pmsched_status = 'P' -- not release work order 
            AND ( to_date(A.sched_date,'yyyymmdd') - trunc(sysdate) ) <= nvl(b.wo_res_bef,7)
        ORDER BY sched_date
        ;
        
    CURSOR c_pminsday_sched_list IS
        SELECT 
             b.pm_type
            ,b.wo_type
            ,A.pminsdsched_id
            ,b.pm_id
        FROM TAPMINSDSCHED A, TAPMLST b
        WHERE 1=1
            AND A.comp_no = b.comp_no
            AND A.pm_id = b.pm_id
            AND A.pm_id = v_pm_id
            AND A.comp_no = v_comp_no
            AND b.is_active = 'Y'
            AND b.is_last_version = 'Y'
            AND A.pmsched_status = 'P' -- not release work order 
            AND ( to_date(A.sched_date,'yyyymmdd') - trunc(sysdate) ) <= nvl(b.wo_res_bef,7)
        ORDER BY sched_date
        ;
        
    CURSOR c_pmpatrol_sched_list IS
        SELECT 
             b.pm_type
            ,b.wo_type
            ,A.pmptrlsched_id
            ,b.pm_id
        FROM TAPMPTRLSCHED A, TAPMLST b
        WHERE 1=1
            AND A.comp_no = b.comp_no
            AND A.pm_id = b.pm_id
            AND A.pm_id = v_pm_id
            AND A.comp_no = v_comp_no
            AND b.is_active = 'Y'
            AND b.is_last_version = 'Y'
            AND A.pmsched_status = 'P' -- not release work order 
            AND ( to_date(A.sched_date,'yyyymmdd') - trunc(sysdate) ) <= nvl(b.wo_res_bef,7)
        ORDER BY sched_date
        ;
     
        
        
BEGIN
    
        v_count := 0;
        FOR c1 IN c_pm_sched_list LOOP
                SP_PM_MAKE_TO_WO(v_comp_no, c1.pmsched_id);
                IF v_count = 0 THEN
                    SP_PM_UPDATE_LASTCPLT_DATE(v_comp_no, c1.pm_id,c1.pmsched_id);
                END IF;
                v_count := v_count + 1; 
        END LOOP;

        v_count := 0;
        FOR c1 IN c_pmins_sched_list LOOP
                SP_PM_MAKE_TO_PMI(v_comp_no, c1.pminssched_id);
                IF v_count = 0 THEN
                    SP_PM_UPDATE_LASTCPLT_DATE(v_comp_no, c1.pm_id,c1.pminssched_id);
                END IF;
                v_count := v_count + 1; 
        END LOOP;
        
        v_count := 0;
        FOR c1 IN c_pminsday_sched_list LOOP
                SP_PM_MAKE_TO_PMIDAY(v_comp_no, c1.pminsdsched_id);
                IF v_count = 0 THEN
                    SP_PM_UPDATE_LASTCPLT_DATE(v_comp_no, c1.pm_id,c1.pminsdsched_id);
                END IF;
                v_count := v_count + 1; 
        END LOOP;
        
        v_count := 0;
        FOR c1 IN c_pmpatrol_sched_list LOOP
                SP_PM_MAKE_TO_PATROL(v_comp_no, c1.pmptrlsched_id);
                IF v_count = 0 THEN
                    SP_PM_UPDATE_LASTCPLT_DATE(v_comp_no, c1.pm_id,c1.pmptrlsched_id);
                END IF;
                v_count := v_count + 1; 
        END LOOP;

    
END;
/
