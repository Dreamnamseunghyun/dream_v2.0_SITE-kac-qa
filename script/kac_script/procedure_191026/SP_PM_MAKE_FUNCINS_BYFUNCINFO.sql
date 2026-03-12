CREATE OR REPLACE PROCEDURE SP_PM_MAKE_FUNCINS_BYFUNCINFO(
     v_comp_no     IN VARCHAR2          
    ,v_pm_finfo_id  IN NUMBER   
) IS
    v_count                                                       NUMBER(4);  
    v_pm_id                                                     NUMBER(18);     
    v_pm_point_id                                             NUMBER(18);
    v_pmequip_id                                              NUMBER(18);
    v_revisionhist_id                                          NUMBER(18);
    v_pm_type                                                  VARCHAR2(20);           
    
    --점검항목
    CURSOR c_point IS      
         SELECT
                     x.description
                     ,x.work_kind
                     ,x.pm_no
                     ,y.pm_point_no
                     ,y.step_num
                     ,y.pm_group_no
                     ,y.eqasmb_id
                     ,y.check_point
                     ,y.check_method
                     ,y.fit_basis
                     ,y.check_type
                     ,y.check_min
                     ,y.check_basis_val
                     ,y.check_max
                     ,y.uom
                     ,z.schedule_type
                     ,z.CYCLE
                     ,z.period_type
                     ,z.USAGE
                     ,z.is_force
                     ,z.fins_type
                   --  ,NVL(y.is_fins,'N') is_fins
                   --  ,NVL(y.is_fins_rslt,'N') is_fins_rslt
                     ,NVL(z.is_funcins,'N') is_funcins
                     ,x.dept_id
                     ,x.remark
                     ,z.is_stopeq
                     ,y.eqasmb_desc
                     ,y.is_active
                     ,z.min_arith
                     ,z.max_arith
                     ,z.min_arith_type
                     ,z.max_arith_type
                     ,y.check_point1
                     ,y.check_point2
                     ,y.check_point3
                     ,y.check_point4
                FROM TAPMLST x INNER JOIN TAPMPOINT y ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id
                            INNER JOIN TASTEQPOINT z ON y.comp_no = z.comp_no AND y.pm_point_id = z.pm_point_id
                WHERE 1=1
                   AND x.comp_no = v_comp_no
                   AND x.pm_id = v_pm_finfo_id
                    AND x.is_last_version = 'Y'
                    AND x.is_active = 'Y'
                    AND y.is_active = 'Y'
                    AND x.work_kind = 'FUNCINFO'
                ORDER BY y.pm_id, y.pm_group_no
            ;
            
        --비행점검용 Header
            CURSOR c_fhdr IS      
                 SELECT
                     x.description
                     ,x.work_kind
                     ,x.pm_no
                     ,x.dept_id
                     ,x.stwrk_no
                FROM TAPMLST x 
                WHERE 1=1
                    AND x.comp_no = v_comp_no
                    AND x.pm_id = v_pm_finfo_id
                    AND x.is_last_version = 'Y'
                    AND x.is_active = 'Y'
                    AND x.work_kind = 'FUNCINFO'
            ;
                
        --해당 설비 
        CURSOR c_equip IS
              SELECT
                         x.equip_id
                         ,x.eqloc_id
                         ,NVL(( SELECT wrkcallist_id
                                   FROM TAEQLOC 
                                   WHERE eqloc_lvl_type = 'L'
                                   START WITH eqloc_id = x.eqloc_id
                                   CONNECT BY PRIOR p_eqloc_id = eqloc_id)
                                 ,(SELECT A.wrkcallist_id
                                   FROM TAWRKCALLIST A 
                                   WHERE ROWNUM = 1)
                          ) wrkcallist_id
                         ,x.eqctg_id
                         ,NVL(y.is_fins,'N') is_fins  -- 비행점검대상설비대상유무 
                         ,NVL(x.run_date,  TO_CHAR(SYSDATE,'yyyymmdd')) run_date
                         ,NVL(y.run_date,  TO_CHAR(SYSDATE,'yyyymmdd')) fins_run_date
                         ,y.CYCLE CYCLE
                         ,y.period_type period_type
                         ,x.dept_id
                         ,NVL(y.is_func,'N') is_func  --성능확인점검대상유무
                         ,y.func_cycle
                         ,y.func_period_type
                         ,y.func_week_nd
                         ,y.func_dow
                         ,NVL(y.is_radiost,'N') is_radiost
                         ,radiost_insp_cycle
                         ,radiost_period_type
                         ,x.description
                    FROM TAEQUIPMENT x  LEFT OUTER JOIN TAEQNAVIGATION y ON x.comp_no = y.comp_no AND x.equip_id = y.equip_id
                            INNER JOIN TAPMEQUIP z ON x.comp_no = z.comp_no AND x.equip_id =  z.equip_id     
                    WHERE 1=1
                        AND x.comp_no = v_comp_no
                        AND x.is_last_version = 'Y'
                        AND x.eq_status = 'R'
                        AND x.eqctg_type IN ('AS', 'BD', 'IT', 'UT') -- 항행안전시설, 시설물, 정보통신시설, 부대설비 
                        AND z.pm_id = v_pm_finfo_id
                ;      
        
BEGIN

             --비행점검 마스터 생성 (비행전, 비행본, 비행후, 결과) 생성 
             FOR cf IN c_fhdr LOOP

                 FOR cfeq IN c_equip LOOP
                    
                    -- 성능확인점검 대상 설비여부
                    IF cfeq.is_func = 'Y' THEN
                       ----------------------------------------------------------------
                       --성능확인점검  , IS_FUNCINS 'Y' (성능확인항목)           ---
                       ----------------------------------------------------------------
                        SELECT COUNT(*)
                        INTO v_count
                        FROM TAPMLST x LEFT OUTER JOIN TAPMEQUIP y ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id
                        WHERE x.comp_no = v_comp_no
                            AND x.pm_no = cf.pm_no
                            AND y.equip_id = cfeq.equip_id
                            AND x.is_last_version = 'Y'
                            AND x.is_active = 'Y'
                            AND y.is_active = 'Y'
                            AND x.work_kind = 'FUNCINS'
                        ;

                            
                       IF v_count > 0 THEN 
                            NULL
                            ;
                       ELSE 
                             --insert
                            v_pm_id := sqapm_id.NEXTVAL;
                            v_revisionhist_id := SQAREVISIONHIST_ID.NEXTVAL;
                            -- Pm Regislate
                            INSERT INTO TAREVISIONHIST
                            (
                                comp_no,    revisionhist_id,    revision_object_type,       object_id, 
                                object_no,   revision_status,   revision_type,                  wrk_date,  
                                wrk_id,       revision_gen_type,    object_desc
                            ) VALUES (
                                v_comp_no, v_revisionhist_id, 'PMSTD',     v_pm_id, 
                                v_pm_id,      'C',                                           'C',             TO_CHAR(SYSDATE,'yyyymmdd'),
                                '10001',        'STWRKPM',      '[성능확인점검]'||cfeq.description
                           );

                            -- DBMS_OUTPUT.put_line('!!!!'||v_pm_id);
                            --Pm Header
                            INSERT INTO TAPMLST                      
                            (                                        
                                pm_id,           comp_no,        pm_no,                description,        
                                dept_id,         pm_type,         schedule_type,     CYCLE,           
                                period_type,   USAGE,           wo_res_bef,         init_wrk_date,  
                                wo_type,        pm_categ,      emp_id,               week_nd,
                                eqloc_id,        is_active,         remark,               wkctr_id,           
                                wrkcallist_id,  work_number,  work_kind,          start_time,      
                                end_time,      is_stopeq,        dow,                   stwrk_no,
                                is_last_version,    revision_status,        revisionhist_id                    
                            )VALUES                                  
                            (      
                                v_pm_id,                    v_comp_no,     v_pm_id,              '[성능확인점검]'||cfeq.description,
                                cfeq.dept_id,              'RINS',             'T',                      cfeq.func_cycle,
                                cfeq.func_period_type,'',                    '1',                      cfeq.run_date,
                                'PMI',                         'PVT',               '',                       cfeq.func_week_nd,
                                cfeq.eqloc_id,             'Y',                   '',                       '',
                                cfeq.wrkcallist_id,       '1',                   'FUNCINS',           '',
                                '',                              '',                     cfeq.func_dow,    cf.stwrk_no,
                                'Y',                            'C',                   v_revisionhist_id
                            );


                            --Equipment 
                            SELECT  sqapmequip_id.NEXTVAL
                            INTO v_pmequip_id
                            FROM DUAL
                            ;
                            
                            INSERT INTO TAPMEQUIP                      
                            (                                        
                                comp_no,       pmequip_id,      pm_id,      equip_id,
                                eqctg_id,        description,       last_sch_date,      next_sch_date,
                                remark,         init_wrk_date,    last_cplt_date,      next_plan_date,
                                is_active,       step_num                                    
                            )VALUES                                  
                            (      
                                v_comp_no,   v_pmequip_id,   v_pm_id,        cfeq.equip_id,
                                cfeq.eqctg_id,'',                     TO_CHAR(SYSDATE,'yyyymmdd'), TO_CHAR(SYSDATE,'yyyymmdd'),
                                '',                 TO_CHAR(SYSDATE,'yyyymmdd'),'',     '',
                                'Y',               ''
                            );
                            
                            FOR cfd IN c_point LOOP

                                --성능확인점검항목 
                                IF cfd.is_funcins = 'Y' THEN

                                    -- Point
                                    SELECT  sqapm_point_id.NEXTVAL
                                    INTO v_pm_point_id
                                    FROM DUAL
                                    ;
                                
                                   INSERT INTO TAPMPOINT                             
                                    (comp_no,          pm_point_id,               pm_id,                 pmequip_id,                
                                     step_num,         eqasmb_id,                 check_point,         check_method,              
                                     fit_basis,           check_type,                 check_min,           check_basis_val,           
                                     check_max,        uom,                          is_active,             REMARK,                    
                                     eqasmb_desc,    pm_point_no,              pm_group_no,
                                     check_point1,     check_point2,             check_point3,        check_point4                                  
                                    )    VALUES                                   
                                    (                            
                                        v_comp_no,        v_pm_point_id,        v_pm_id,                 v_pmequip_id,
                                        cfd.step_num,     cfd.eqasmb_id,         cfd.check_point,      cfd.check_method,
                                        cfd.fit_basis,       cfd.check_type,         cfd.check_min,        cfd.check_basis_val,
                                        cfd.check_max,   cfd.uom,                   'Y',                         cfd.remark,
                                        cfd.eqasmb_desc,    cfd.pm_point_no,             cfd.pm_group_no,
                                        cfd.check_point1,     cfd.check_point2,             cfd.check_point3,       cfd.check_point4
                                    )
                                    ;          
                                
                                END IF;
                            
                            END LOOP; --point 
                         
                       END IF;
                       --성능확인점검 끝
                       
                    END IF; --성능확인점검 여부 (is_func)
                       
                 END LOOP; --equipment
                 
             END LOOP; --header 비행점검 
  
    
END ;
/
