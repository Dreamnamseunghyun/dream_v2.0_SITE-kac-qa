CREATE OR REPLACE PROCEDURE SP_PM_MAKE_TO_PMIDAY(
      v_comp_no     IN VARCHAR2      
     ,v_pminsdsched_id IN NUMBER
) IS
    v_count                         NUMBER(18); 
    --v_wo_res_before           number(4);  
    v_pminsdlist_id                  NUMBER(18);
    --v_wo_no                      number(18);  
    --v_sched_date               varchar2(8);
    --v_is_work                    varchar2(20);
    
    CURSOR c_pm_sched_id IS
        SELECT 
             b.pm_id
            ,(SELECT aa.wcode_id FROM TADEPT aa WHERE b.comp_no = aa.comp_no AND b.dept_id = aa.dept_id) AS wcode_id
            ,b.wo_type
            ,b.pm_type
            ,A.pminsdsched_id
            ,A.sched_date
            ,A.pmequip_id
            ,A.equip_id
            ,b.description
            ,A.work_number
        FROM TAPMINSDSCHED A, TAPMLST b
        WHERE 1=1
            AND A.comp_no = b.comp_no
            AND A.pm_id = b.pm_id
            AND b.is_active = 'Y'
            AND b.is_last_version = 'Y'
            AND A.pmsched_status = 'P' -- not release work order 
            AND A.comp_no = v_comp_no
            AND A.pminsdsched_id = v_pminsdsched_id
        ;
     
        
BEGIN
        
        
    FOR c1 IN c_pm_sched_id LOOP
                 
                 SELECT sqapminsdlist_id.NEXTVAL 
                 INTO v_pminsdlist_id
                 FROM dual;
                     
                  INSERT INTO TAPMINSDLIST(
                     comp_no
                    ,pminsdlist_id
                    ,pminsdsched_id
                    ,pm_id
                    ,equip_id
                    ,pmsched_status
                    ,description
                    ,wo_type
                    ,pm_type
                    ,work_number
                    ,wkor_date
                    ,start_date
                    ,end_date
                    ,dept_id
                    ,wkctr_id
                    ,emp_id
                    ,REMARK
                )
                SELECT 
                     v_comp_no          AS comp_no
                    ,v_pminsdlist_id      AS pminsdlist_id
                    ,c1.pminsdsched_id      AS pminsdsched_id
                    ,A.pm_id               AS pm_id
                    ,c1.equip_id           AS equip_id
                    ,'S'                       AS pmsched_status
                    ,A.description      AS description
                    ,A.wo_type      AS wo_type  -- preventmaint
                    ,A.pm_type      AS pm_type
                    ,NVL(c1.work_number,1) AS work_number
                    ,c1.sched_date  AS wkor_date
                    ,c1.sched_date   AS start_date
                    ,c1.sched_date    AS end_date
                    ,A.dept_id         AS dept_id
                    ,A.wkctr_id       AS wkctr_id
                    ,A.emp_id        AS emp_id
                    ,A.REMARK         AS REMARK
                FROM TAPMLST A
                WHERE 1=1
                    AND A.comp_no = v_comp_no
                    AND A.pm_id = c1.pm_id
                    AND EXISTS (SELECT 1 FROM TAPMPOINT aa 
                    			WHERE aa.comp_no = A.comp_no
                    			AND aa.pm_id = A.pm_id
                    			AND aa.is_active = 'Y'
                    			AND (CASE 
							             WHEN c1.work_number = 1 THEN ZIS_MORNING
							             WHEN c1.work_number = 2 THEN ZIS_DAY
							             WHEN c1.work_number = 3 THEN ZIS_NIGHT
						             ELSE NULL
						        END) = 'Y')
                ;
                   
                    
                -- inspection point
                INSERT INTO TAPMINSDPOINT(
                    comp_no
                    ,pminsdpoint_id
                    ,pminsdlist_id
                    ,pminsdsched_id
                    ,pm_id
                    ,pmequip_id
                    ,equip_id
                    ,pmsched_status
                    ,pm_point_id
                    ,pm_point_rslt_status
                    ,REMARK
                )
                SELECT v_comp_no AS comp_no
                    ,sqapminsdpoint_id.NEXTVAL AS pminsdpoint_id
                    ,v_pminsdlist_id                 AS pminsdlist_id
                    ,c1.pminsdsched_id                AS pminsdsched_id
                    ,c1.pm_id
                    ,c1.pmequip_id
                    ,c1.equip_id
                    ,'S'                                 AS pmsched_status
                    ,A.pm_point_id                AS pm_point_id
                    ,(SELECT cdsysd_no FROM 
                            (SELECT * FROM TACDSYSD
                            WHERE list_type='PM_POINT_RSLT_STATUS'
                                       AND is_use = 'Y'
                            ORDER BY ord_no)
                            WHERE ROWNUM=1)               AS pm_point_rslt_status
                    ,A.REMARK
                FROM TAPMPOINT A
                WHERE 1=1
                    AND A.comp_no = v_comp_no
                    AND A.pm_id =  c1.pm_id
                    AND A.is_active = 'Y'
                    AND (CASE 
						      WHEN c1.work_number = 1 THEN ZIS_MORNING
						      WHEN c1.work_number = 2 THEN ZIS_DAY
						      WHEN c1.work_number = 3 THEN ZIS_NIGHT
						      ELSE NULL
						 END) = 'Y'
                ;
                    
                -- update wo_no in TAPMSCHED
                UPDATE TAPMINSDSCHED SET
                     pminsdlist_id = v_pminsdlist_id
                    ,pmsched_status =  'S' 
                WHERE comp_no = v_comp_no
                    AND pminsdsched_id = c1.pminsdsched_id
                ;
                
--                alter table TAPMSCHED add pminslist_id number(8)
                    
    END LOOP;
    
    
END;