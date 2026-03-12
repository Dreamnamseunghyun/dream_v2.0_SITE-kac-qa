CREATE OR REPLACE PROCEDURE SP_PM_MAKE_TO_PATROL(
      v_comp_no     IN varchar2      
     ,v_pmptrlsched_id IN number
) IS
    v_count                         number(18); 
    v_pmptrlrsltlist_id                  number(18);


-- TAPMPTRLRSLTPOINT 테이블 삽입하는 컬럼 수정 필요..


    
    CURSOR c_pm_patrol_sched_id IS
        SELECT 
             b.pm_id
            ,(SELECT aa.wcode_id FROM TADEPT aa WHERE b.comp_no = aa.comp_no AND b.dept_id = aa.dept_id) AS wcode_id
            ,b.wo_type
            ,b.pm_type
            ,A.pmptrlsched_id
            ,A.sched_date
            ,A.pmequip_id
            ,A.equip_id
            ,b.description
            ,A.shift_type
        FROM TAPMPTRLSCHED A, TAPMLST b
        WHERE 1=1
            AND A.comp_no = b.comp_no
            AND A.pm_id = b.pm_id
            AND b.is_active = 'Y'
            AND b.is_last_version = 'Y'
            AND A.pmsched_status = 'P' -- not release work order 
            AND A.comp_no = v_comp_no
            AND A.pmptrlsched_id = v_pmptrlsched_id
        ;
     
        
BEGIN
        
        
    FOR c1 IN c_pm_patrol_sched_id LOOP
                 
                 SELECT sqapmptrlrsltlist_id.NEXTVAL 
                 INTO v_pmptrlrsltlist_id
                 FROM dual;
                     
                  INSERT INTO TAPMPTRLRSLTLIST(
                     comp_no
                    ,pmptrlrsltlist_id
                    ,pmptrlsched_id
                    ,pm_id
                    ,equip_id
                    ,pmsched_status
                    ,description
                    ,wo_type
                    ,pm_type
                    ,wkor_date
                    ,start_date
                    ,end_date
                    ,dept_id
                    ,wkctr_id
                    ,emp_id
                    ,remark
                    ,shift_type
                )
                SELECT 
                     v_comp_no          AS comp_no
                    ,v_pmptrlrsltlist_id      AS pmptrlrsltlist_id
                    ,c1.pmptrlsched_id      AS pmptrlsched_id
                    ,A.pm_id               AS pm_id
                    ,c1.equip_id           AS equip_id
                    ,'S'                       AS pmsched_status
                    ,A.description      AS description
                    ,A.wo_type      AS wo_type  -- preventmaint
                    ,A.pm_type      AS pm_type
                    ,c1.sched_date  AS wkor_date
                    ,c1.sched_date   AS start_date
                    ,c1.sched_date    AS end_date
                    ,A.dept_id         AS dept_id
                    ,A.wkctr_id       AS wkctr_id
                    ,A.emp_id        AS emp_id
                    ,A.remark         AS remark
                    ,c1.shift_type
                FROM TAPMLST A
                WHERE 1=1
                    AND A.comp_no = v_comp_no
                    AND A.pm_id = c1.pm_id
                ;
                   
                    
                -- inspection point
                INSERT INTO TAPMPTRLRSLTPOINT(
                    comp_no
                    ,pmptrlrsltpoint_id
                    ,pmptrlrsltlist_id
                    ,pmptrlsched_id
                    ,pm_id
                    ,pmequip_id
                    ,equip_id
                    ,eqctg_id
                    ,description
                    ,pmsched_status
                    ,pm_point_id
                    ,pm_point_rslt_status
                    ,remark
                )
                SELECT v_comp_no AS comp_no
                    ,sqapmptrlrsltpoint_id.NEXTVAL AS pmptrlrsltpoint_id
                    ,v_pmptrlrsltlist_id                 AS pmptrlrsltlist_id
                    ,c1.pmptrlsched_id                AS pmptrlsched_id
                    ,c1.pm_id
                    ,c1.pmequip_id
                    ,c1.equip_id
                    ,b.eqctg_id
                    ,b.description
                    ,'S'                                 AS pmsched_status
                    ,A.pm_point_id                AS pm_point_id
                    ,(SELECT cdsysd_no FROM 
                            (SELECT * FROM TACDSYSD
                            WHERE list_type='PM_POINT_RSLT_STATUS'
                                       AND is_use = 'Y'
                            ORDER BY ord_no)
                            WHERE ROWNUM=1)               AS pm_point_rslt_status
                    ,A.remark
                FROM TAPMPOINT A, TAPMEQUIP b
                WHERE 1=1
                    AND A.comp_no = b.comp_no
                    AND A.pm_id = b.pm_id
                    AND b.pmequip_id = c1.pmequip_id
                    AND b.comp_no = v_comp_no
                    AND A.comp_no = v_comp_no
                    AND A.pm_id =  c1.pm_id
                    AND A.is_active = 'Y'
                ;
                    
                -- update wo_no in TAPMSCHED
                UPDATE TAPMPTRLSCHED set
                     pmptrlrsltlist_id = v_pmptrlrsltlist_id
                    ,pmsched_status =  'S' 
                WHERE comp_no = v_comp_no
                    AND pmptrlsched_id = c1.pmptrlsched_id
                ;
                
--                alter table TAPMSCHED add pminslist_id number(8)
                    
    END LOOP;
    
    
END;
/
