CREATE OR REPLACE PROCEDURE SP_PM_MAKE_MASTER_BYFUNCINFO(
     v_comp_no     IN VARCHAR2          
    ,v_pm_finfo_id  IN NUMBER   
) IS
    v_count                                                       NUMBER(4);  
    v_pm_id                                                     NUMBER(18);     
    v_pm_point_id                                             NUMBER(18);
    v_pmequip_id                                              NUMBER(18);
    v_revisionhist_id                                          NUMBER(18);
    v_pm_type                                                  VARCHAR2(20);
    
    --일반 점검 Header
        CURSOR c_nhdr IS
                     SELECT
                         x.description
                         ,x.work_kind
                         ,x.pm_no
                         ,y.pm_group_no
                         ,z.CYCLE
                         ,z.period_type
                         ,DECODE(z.CYCLE||z.period_type, '1D', '3','1') work_number
                         ,z.schedule_type
                         ,x.dept_id
                         ,z.USAGE
                         ,x.remark
                         ,z.is_stopeq
                         ,COUNT(1) cnt
                         ,max(x.stwrk_no) AS stwrk_no
                    FROM TAPMLST x INNER JOIN TAPMPOINT y ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id
                            INNER JOIN TASTEQPOINT z ON y.comp_no = z.comp_no AND y.pm_point_id = z.pm_point_id
                    WHERE 1=1
                       AND x.comp_no = v_comp_no
                       AND x.pm_id = v_pm_finfo_id
                       AND x.is_last_version = 'Y'
                       AND x.is_active = 'Y'
                        AND y.is_active = 'Y'
                        AND NVL(z.fins_type,'N') NOT IN ( 'R' ) -- FR :비행전후 , FRN : 비행전후(반영없음), R :비행결과
                        AND z.CYCLE IS NOT NULL
                        AND z.period_type IS NOT NULL
                        AND x.work_kind = 'FUNCINFO'
                    GROUP BY x.description, x.work_kind, x.pm_no, y.pm_group_no, z.CYCLE, z.period_type, z.schedule_type, x.dept_id, z.USAGE, x.remark, z.is_stopeq
                    ORDER BY x.pm_no
                    ;               
    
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

            -----------------------------------------------------------------------------------------------
            --  비행점검결과 제외하고 일반 Preventive Maintenance Master 생성 ----
            -----------------------------------------------------------------------------------------------
             FOR cp IN c_nhdr LOOP

                 FOR eq IN c_equip LOOP

                         --설비대상으로 PM MSTR이 중복되는지 확인 
                        SELECT COUNT(1)
                        INTO v_count
                        FROM TAPMLST x INNER JOIN TAPMEQUIP y ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id
                        INNER JOIN TAPMPOINT z  ON x.comp_no = z.comp_no AND x.pm_id = z.pm_id
                        WHERE x.comp_no = v_comp_no
                            AND x.pm_no = cp.pm_no
                            AND y.equip_id = eq.equip_id
                            AND x.is_last_version = 'Y'
                            AND x.is_active = 'Y'
                            AND y.is_active = 'Y'
                            AND z.pm_group_no = cp.pm_group_no
                            AND x.period_type = cp.period_type
                            AND x.CYCLE = cp.CYCLE
                            AND x.schedule_type =cp.schedule_type
                            AND x.is_stopeq =cp.is_stopeq
                            AND NVL(x.work_kind,'N') NOT IN ('FRSTINS','FUNCINS')
                            AND x.pm_type ='RINS'
                        ;
               
                      IF v_count > 0 THEN 
                           NULL;
                       ELSE 
                             --insert
                            v_pm_id := sqapm_id.NEXTVAL;
                            v_revisionhist_id := SQAREVISIONHIST_ID.NEXTVAL;
                            
                            -- Pm Regislate
                            INSERT INTO TAREVISIONHIST
                            (
                                comp_no,    revisionhist_id,    revision_object_type,       object_id, 
                                object_no,   revision_status,   revision_type,                  wrk_date,  
                                wrk_id,       revision_gen_type, object_desc
                            ) VALUES (
                                v_comp_no, v_revisionhist_id, 'PMSTD',     v_pm_id, 
                                v_pm_id,      'C',                                           'C',             TO_CHAR(SYSDATE,'yyyymmdd'),
                                '10001',        'FINFOPM',      cp.description
                           );

                            IF(cp.CYCLE = 1 AND cp.period_type = 'D') THEN
                                v_pm_type := 'DINS';
                            ELSE
                                v_pm_type := 'RINS';
                            END IF; 

                            --Pm Header
                            INSERT INTO TAPMLST                      
                            (                                        
                                pm_id,           comp_no,        pm_no,                description,        
                                dept_id,         pm_type,         schedule_type,     CYCLE,           
                                period_type,   USAGE,           wo_res_bef,         init_wrk_date,  
                                wo_type,         pm_categ,      emp_id,          
                                eqloc_id,        is_active,         remark,               wkctr_id,           
                                wrkcallist_id,  work_number,  work_kind,          start_time,      
                                end_time,      is_stopeq,        dow,                   stwrk_no,
                                is_last_version,    revision_status, revisionhist_id                    
                            )VALUES                                  
                            (      
                                v_pm_id,        v_comp_no,     v_pm_id,           cp.description,
                                eq.dept_id,     v_pm_type,     cp.schedule_type, cp.CYCLE,
                                cp.period_type, cp.USAGE,     '1',                   eq.run_date,
                                'PMI',            'PVT',               '',
                                eq.eqloc_id,    'Y',                 cp.remark,         '',
                                eq.wrkcallist_id, cp.work_number,  '',                      '',
                                '',                  cp.is_stopeq,   '',                      cp.stwrk_no,
                                'Y',                'C',                  v_revisionhist_id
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
                                v_comp_no,   v_pmequip_id,   v_pm_id,        eq.equip_id,
                                eq.eqctg_id,  '',                      TO_CHAR(SYSDATE,'yyyymmdd'), TO_CHAR(SYSDATE,'yyyymmdd'),
                                '',                 TO_CHAR(SYSDATE,'yyyymmdd'),'',     '',
                                'Y',               ''
                            );

                            --일반검사용 항목 
                            FOR cfd IN c_point LOOP

                                --비행점검결과, 성능확인항목이 아니고,  주기나 주기종류가 없는 항목을 제외한 모든 항목으로 일반 PM Mstr Point 구성.
                                IF cp.pm_group_no = cfd.pm_group_no AND cp.CYCLE = cfd.CYCLE AND cp.period_type = cfd.period_type AND NVL(cp.schedule_type,'N') = NVL(cfd.schedule_type,'N') AND cp.is_stopeq = cfd.is_stopeq AND NVL(cfd.fins_type,'N') NOT IN('R','RADIO') THEN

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
                                        v_comp_no,        v_pm_point_id,        v_pm_id,               v_pmequip_id,
                                        cfd.step_num,     cfd.eqasmb_id,        cfd.check_point,     cfd.check_method,
                                        cfd.fit_basis,       cfd.check_type,        cfd.check_min,       cfd.check_basis_val,
                                        cfd.check_max,   cfd.uom,                  'Y',                       cfd.remark,
                                        cfd.eqasmb_desc,     cfd.pm_point_no,           cfd.pm_group_no,
                                        cfd.check_point1,     cfd.check_point2,             cfd.check_point3,       cfd.check_point4
                                    )
                                    ;           
                                    
                                    UPDATE TAPMLST SET description = REGEXP_SUBSTR(cfd.check_point, '[^>]+',1,1) WHERE pm_id = v_pm_id;

                                END IF;
                            
                            END LOOP;
                           
                            
                       END IF;
                 END LOOP;
             END LOOP;          
             
             --비행점검 마스터 생성 (비행전, 비행본, 비행후, 결과) 생성 
             FOR cf IN c_fhdr LOOP

                 FOR cfeq IN c_equip LOOP

                    -- 비행검사 대상 설비여부
                    IF cfeq.is_fins = 'Y' THEN
                      
                            ----------------------------------------------------------------------------------------
                            --비행본점검 마스터(주기)  생성 ( 본점검의 항목은 비행수검결과 상태만 포함된다.)----
                            ----------------------------------------------------------------------------------------
                            SELECT COUNT(*)
                            INTO v_count
                            FROM TAPMLST x LEFT OUTER JOIN TAPMEQUIP y ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id
                            WHERE x.comp_no = v_comp_no
                                AND x.pm_no = cf.pm_no
                                AND y.equip_id = cfeq.equip_id
                                AND x.is_last_version = 'Y'
                                AND x.is_active = 'Y'
                                AND y.is_active = 'Y'
                                AND x.work_kind = 'FREGINS'  --본검사
                                AND x.pm_type ='RINS'
                            ;
                            
                            IF v_count > 0 THEN 
                                NULL
                                ;
                            ELSE 

                                v_pm_id := sqapm_id.NEXTVAL;
                                v_revisionhist_id := SQAREVISIONHIST_ID.NEXTVAL;
                                -- Pm Regislate
                                INSERT INTO TAREVISIONHIST
                                (
                                    comp_no,    revisionhist_id,    revision_object_type,       object_id, 
                                    object_no,   revision_status,   revision_type,                  wrk_date,  
                                    wrk_id,       revision_gen_type, object_desc
                                ) VALUES (
                                    v_comp_no, v_revisionhist_id, 'PMSTD',     v_pm_id, 
                                    v_pm_id,      'C',                                           'C',             TO_CHAR(SYSDATE,'yyyymmdd'),
                                    '10001',        'STWRKPM',     cfeq.description || ' 비행검사 수검'
                                );

                                -- DBMS_OUTPUT.put_line('!!!!'||v_pm_id);
                                --Pm Header
                                INSERT INTO TAPMLST                      
                                (                                        
                                    pm_id,           comp_no,        pm_no,                description,        
                                    dept_id,         pm_type,         schedule_type,     CYCLE,           
                                    period_type,   USAGE,           wo_res_bef,         init_wrk_date,  
                                    wo_type,        pm_categ,      emp_id,          
                                    eqloc_id,        is_active,         remark,               wkctr_id,           
                                    wrkcallist_id,  work_number,  work_kind,          start_time,      
                                    end_time,      is_stopeq,        dow,                   stwrk_no,
                                    is_last_version,    revision_status,        revisionhist_id                    
                                )VALUES                                  
                                (      
                                    v_pm_id,             v_comp_no,      v_pm_id,          cfeq.description || ' 비행검사 수검',
                                    cfeq.dept_id,       'RINS',              'T',                     cfeq.CYCLE,
                                    cfeq.period_type, '',                    '1',                    cfeq.run_date,
                                    'PMI',                  'PVT',               '',
                                    cfeq.eqloc_id,      'Y',                   '',                       '',
                                    cfeq.wrkcallist_id,'1',                   'FREGINS',           '',
                                    '',                       '',                     '',                       cf.stwrk_no,
                                    'Y',                     'C',                   v_revisionhist_id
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
                                 eqasmb_desc,    pm_point_no,              pm_group_no                                  
                                )    VALUES                                   
                                (                            
                                    v_comp_no,        v_pm_point_id,        v_pm_id,                 v_pmequip_id,
                                    '10',                   '',                           '비행수검결과',           '',
                                    '',                      'SEN',                      '',                           '',
                                    '',                      '',                            'Y',                         '',
                                    '',                      '',                            ''
                                )
                                ;          

                            END IF;
                            --비행본점검 끝 

                     ------------------------------------------------------------------------------------------------
                     --비행전점검 항목, 타입 (FINS_TYPE : FR(비행전/후검사), FRN(비행전/후검사(반영없음))---
                     ------------------------------------------------------------------------------------------------
                        SELECT COUNT(*)
                        INTO v_count
                        FROM TAPMLST x LEFT OUTER JOIN TAPMEQUIP y ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id
                        WHERE x.comp_no = v_comp_no
                            AND x.pm_no = cf.pm_no
                            AND y.equip_id = cfeq.equip_id
                            AND x.is_last_version = 'Y'
                            AND x.is_active = 'Y'
                            AND y.is_active = 'Y'
                            AND x.work_kind = 'FPREINS'
                            AND x.pm_type ='EINS'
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
                                '10001',        'STWRKPM',      cfeq.description || ' 비행검사 사전점검'
                           );

                            -- DBMS_OUTPUT.put_line('!!!!'||v_pm_id);
                            --Pm Header
                            INSERT INTO TAPMLST                      
                            (                                        
                                pm_id,           comp_no,        pm_no,                description,        
                                dept_id,         pm_type,         schedule_type,     CYCLE,           
                                period_type,   USAGE,           wo_res_bef,         init_wrk_date,  
                                wo_type,        pm_categ,      emp_id,          
                                eqloc_id,        is_active,         remark,               wkctr_id,           
                                wrkcallist_id,  work_number,  work_kind,          start_time,      
                                end_time,      is_stopeq,        dow,                   stwrk_no,
                                is_last_version,    revision_status,        revisionhist_id                    
                            )VALUES                                  
                            (      
                                v_pm_id,        v_comp_no,     v_pm_id,             cfeq.description || ' 비행검사 사전점검',
                                cfeq.dept_id,     'EINS',              'T', cfeq.CYCLE,
                                cfeq.period_type,'',                    '1',                     cfeq.run_date,
                                'PMI',            'PVT',                '',
                                cfeq.eqloc_id,    'Y',                '',                       '',
                                cfeq.wrkcallist_id, '1',             'FPREINS',          '',
                                '',                  '',                      '',                      cf.stwrk_no,
                                'Y',                'C',                   v_revisionhist_id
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
                            
                             --비행 전후점검항목 입력 
                             FOR cfd IN c_point LOOP

                                IF cfd.fins_type = 'FR' OR cfd.fins_type = 'FRN' THEN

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
                                     eqasmb_desc,    pm_point_no,             pm_group_no,
                                     check_point1,     check_point2,             check_point3,        check_point4                                  
                                    )    VALUES                                   
                                    (                            
                                        v_comp_no,        v_pm_point_id,        v_pm_id,                 v_pmequip_id,
                                        cfd.step_num,     cfd.eqasmb_id,         cfd.check_point,      cfd.check_method,
                                        cfd.fit_basis,       cfd.check_type,         cfd.check_min,        cfd.check_basis_val,
                                        cfd.check_max,   cfd.uom,                   'Y',                        cfd.remark,
                                        cfd.eqasmb_desc,    cfd.pm_point_no,             cfd.pm_group_no,
                                        cfd.check_point1,     cfd.check_point2,             cfd.check_point3,       cfd.check_point4
                                    )
                                    ;         
                                
                                END IF; 
                            
                            END LOOP; --point 
                         
                       END IF;
                       --비행전점검 끝 
                       
                       ------------------------------------------------------------------------------------------------
                       --비행후점검 항목, 타입 (FINS_TYPE : FR(비행전/후검사), FRN(비행전/후검사(반영없음))---
                       ------------------------------------------------------------------------------------------------
                        SELECT COUNT(*)
                        INTO v_count
                        FROM TAPMLST x LEFT OUTER JOIN TAPMEQUIP y ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id
                        WHERE x.comp_no = v_comp_no
                            AND x.pm_no = cf.pm_no
                            AND y.equip_id = cfeq.equip_id
                            AND x.is_last_version = 'Y'
                            AND x.is_active = 'Y'
                            AND y.is_active = 'Y'
                            AND x.work_kind = 'FPOSINS'
                            AND x.pm_type ='EINS'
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
                                '10001',        'STWRKPM',      cfeq.description || ' 비행검사 사후점검'
                           );

                            -- DBMS_OUTPUT.put_line('!!!!'||v_pm_id);
                            --Pm Header
                            INSERT INTO TAPMLST                      
                            (                                        
                                pm_id,           comp_no,        pm_no,               description,        
                                dept_id,         pm_type,         schedule_type,     CYCLE,           
                                period_type,   USAGE,           wo_res_bef,         init_wrk_date,  
                                wo_type,        pm_categ,      emp_id,          
                                eqloc_id,        is_active,         remark,               wkctr_id,           
                                wrkcallist_id,  work_number,  work_kind,          start_time,      
                                end_time,      is_stopeq,        dow,                   stwrk_no,
                                is_last_version,    revision_status,        revisionhist_id                    
                            )VALUES                                  
                            (      
                                v_pm_id,        v_comp_no,     v_pm_id,             cfeq.description || ' 비행검사 사후점검',
                                cfeq.dept_id,     'EINS',              'T', cfeq.CYCLE,
                                cfeq.period_type,'',                    '1',                     cfeq.run_date,
                                'PMI',            'PVT',                '',
                                cfeq.eqloc_id,    'Y',                '',                       '',
                                cfeq.wrkcallist_id, '1',             'FPOSINS',          '',
                                '',                  '',                      '',                      cf.stwrk_no,
                                'Y',                'C',                   v_revisionhist_id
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
                            
                            --비행 전후 점검항목 입력 
                             FOR cfd IN c_point LOOP

                                IF cfd.fins_type = 'FR' OR cfd.fins_type = 'FRN' THEN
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
                                        cfd.check_max,   cfd.uom,                   'Y',                        cfd.remark,
                                        cfd.eqasmb_desc,    cfd.pm_point_no,             cfd.pm_group_no,
                                        cfd.check_point1,     cfd.check_point2,             cfd.check_point3,       cfd.check_point4
                                    )
                                    ;      
                                END IF;    

                              END LOOP; --point 
                         
                       END IF;
                       --비행후점검 끝 
                       
                       -----------------------------------------------------------
                       --비행결과점검 , 타입 (FINS_TYPE : R(비행검사결과)---
                       -----------------------------------------------------------
                        SELECT COUNT(*)
                        INTO v_count
                        FROM TAPMLST x LEFT OUTER JOIN TAPMEQUIP y ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id
                        WHERE x.comp_no = v_comp_no
                            AND x.pm_no = cf.pm_no
                            AND y.equip_id = cfeq.equip_id
                            AND x.is_last_version = 'Y'
                            AND x.is_active = 'Y'
                            AND y.is_active = 'Y'
                            AND x.work_kind = 'FRSTINS'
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
                                '10001',        'STWRKPM',      cfeq.description || ' 비행검사 결과리포트'
                           );

                            -- DBMS_OUTPUT.put_line('!!!!'||v_pm_id);
                            --Pm Header
                            INSERT INTO TAPMLST                      
                            (                                        
                                pm_id,           comp_no,        pm_no,                description,        
                                dept_id,         pm_type,         schedule_type,     CYCLE,           
                                period_type,   USAGE,           wo_res_bef,         init_wrk_date,  
                                wo_type,        pm_categ,      emp_id,          
                                eqloc_id,        is_active,         remark,               wkctr_id,           
                                wrkcallist_id,  work_number,  work_kind,          start_time,      
                                end_time,      is_stopeq,        dow,                   stwrk_no,
                                is_last_version,    revision_status,        revisionhist_id                    
                            )VALUES                                  
                            (      
                                v_pm_id,               v_comp_no,     v_pm_id,             cfeq.description || ' 비행검사 결과리포트',
                                cfeq.dept_id,         'EINS',             'T',                      cfeq.CYCLE,
                                cfeq.period_type,  '',                    '1',                      cfeq.run_date,
                                'PMI',                   'PVT',               '',
                                cfeq.eqloc_id,       'Y',                   '',                       '',
                                cfeq.wrkcallist_id, '1',                   'FRSTINS',           '',
                                '',                        '',                     '',                       cf.stwrk_no,
                                'Y',                      'C',                   v_revisionhist_id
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
                            
                            --비행점검결과 항목 
                            FOR cfd IN c_point LOOP

                                IF cfd.fins_type = 'R' THEN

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
                                     eqasmb_desc,    pm_point_no,             pm_group_no,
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
                       --비행결과점검 끝 

                    END IF;
                    --설비의 비행점검 유무 
                    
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
                       
                   -- 무선국검사 대상 설비여부
                    IF cfeq.is_radiost = 'Y' THEN
                      
                            ----------------------------------------------------------------------------------------
                            --무선국검사 본검사  마스터(주기)  생성 ( 본점검의 항목은 비행수검결과 상태만 포함된다.)----
                            ----------------------------------------------------------------------------------------
                            SELECT COUNT(*)
                            INTO v_count
                            FROM TAPMLST x LEFT OUTER JOIN TAPMEQUIP y ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id
                            WHERE x.comp_no = v_comp_no
                                AND x.pm_no = cf.pm_no
                                AND y.equip_id = cfeq.equip_id
                                AND x.is_last_version = 'Y'
                                AND x.is_active = 'Y'
                                AND y.is_active = 'Y'
                                AND x.work_kind = 'RREGINS'  --무선국본검사
                                AND x.pm_type ='RINS'
                            ;
                            
                            IF v_count > 0 THEN 
                                NULL
                                ;
                            ELSE 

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
                                    '10001',        'STWRKPM',      '[무선국본검사-주기]'||cf.description
                                );

                                -- DBMS_OUTPUT.put_line('!!!!'||v_pm_id);
                                --Pm Header
                                INSERT INTO TAPMLST                      
                                (                                        
                                    pm_id,           comp_no,        pm_no,                description,        
                                    dept_id,         pm_type,         schedule_type,     CYCLE,           
                                    period_type,   USAGE,           wo_res_bef,         init_wrk_date,  
                                    wo_type,        pm_categ,      emp_id,          
                                    eqloc_id,        is_active,         remark,               wkctr_id,           
                                    wrkcallist_id,  work_number,  work_kind,          start_time,      
                                    end_time,      is_stopeq,        dow,                   stwrk_no,
                                    is_last_version,    revision_status,        revisionhist_id                    
                                )VALUES                                  
                                (      
                                    v_pm_id,             v_comp_no,      v_pm_id,            '[무선국본검사-주기]'||cf.description,
                                    cfeq.dept_id,       'RINS',              'T',                     cfeq.radiost_insp_cycle,
                                    cfeq.radiost_period_type, '',                    '1',                    cfeq.run_date,
                                    'PMI',                  'PVT',               '',
                                    cfeq.eqloc_id,      'Y',                   '',                       '',
                                    cfeq.wrkcallist_id,'1',                   'RREGINS',           '',
                                    '',                       '',                     '',                       cf.stwrk_no,
                                    'Y',                     'C',                   v_revisionhist_id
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
                                 eqasmb_desc,    pm_point_no,              pm_group_no                                  
                                )    VALUES                                   
                                (                            
                                    v_comp_no,        v_pm_point_id,        v_pm_id,                 v_pmequip_id,
                                    '10',                   '',                           '무선국수검결과',           '',
                                    '',                      'SEN',                      '',                           '',
                                    '',                      '',                            'Y',                         '',
                                    '',                      '',                            ''
                                )
                                ;          

                            END IF;
                            --비행본점검 끝 

                     ------------------------------------------------------------------------------------------------
                     --무선국사전검사 항목, 타입 (FINS_TYPE : RADIO(무선국항목))---
                     ------------------------------------------------------------------------------------------------
                        SELECT COUNT(*)
                        INTO v_count
                        FROM TAPMLST x LEFT OUTER JOIN TAPMEQUIP y ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id
                        WHERE x.comp_no = v_comp_no
                            AND x.pm_no = cf.pm_no
                            AND y.equip_id = cfeq.equip_id
                            AND x.is_last_version = 'Y'
                            AND x.is_active = 'Y'
                            AND y.is_active = 'Y'
                            AND x.work_kind = 'RPREINS'
                            AND x.pm_type ='EINS'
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
                                '10001',        'STWRKPM',      '[무선국전검사]'||cf.description
                           );

                            -- DBMS_OUTPUT.put_line('!!!!'||v_pm_id);
                            --Pm Header
                            INSERT INTO TAPMLST                      
                            (                                        
                                pm_id,           comp_no,        pm_no,                description,        
                                dept_id,         pm_type,         schedule_type,     CYCLE,           
                                period_type,   USAGE,           wo_res_bef,         init_wrk_date,  
                                wo_type,        pm_categ,      emp_id,          
                                eqloc_id,        is_active,         remark,               wkctr_id,           
                                wrkcallist_id,  work_number,  work_kind,          start_time,      
                                end_time,      is_stopeq,        dow,                   stwrk_no,
                                is_last_version,    revision_status,        revisionhist_id                    
                            )VALUES                                  
                            (      
                                v_pm_id,        v_comp_no,     v_pm_id,             '[무선국전검사]'||cf.description,
                                cfeq.dept_id,     'EINS',              'T', cfeq.CYCLE,
                                cfeq.period_type,'',                    '1',                     cfeq.run_date,
                                'PMI',            'PVT',                '',
                                cfeq.eqloc_id,    'Y',                '',                       '',
                                cfeq.wrkcallist_id, '1',             'RPREINS',          '',
                                '',                  '',                      '',                      cf.stwrk_no,
                                'Y',                'C',                   v_revisionhist_id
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
                            
                             --무선국사전점검 점검항목 입력 
                             FOR cfd IN c_point LOOP

                                IF cfd.fins_type = 'RADIO' THEN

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
                                        cfd.check_max,   cfd.uom,                   'Y',                        cfd.remark,
                                        cfd.eqasmb_desc,    cfd.pm_point_no,             cfd.pm_group_no,
                                        cfd.check_point1,     cfd.check_point2,             cfd.check_point3,       cfd.check_point4
                                    )
                                    ;         
                                
                                END IF; 
                            
                            END LOOP; --point 
                         
                       END IF;
                       --무선국 사전점검 끝 

                    END IF;
                   --무선국검사 여부 (is_radiost)
                       
                 END LOOP; --equipment
                 
             END LOOP; --header 비행점검 
  
    
END ;
/
