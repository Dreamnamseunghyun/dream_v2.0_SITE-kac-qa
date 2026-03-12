CREATE OR REPLACE PROCEDURE SP_PM_MAKE_SCHEDWOEVT_TIME(
     v_comp_no     IN varchar2          
    ,v_pm_id       IN number
    ,v_target_date IN varchar2   -- 이 일자까지를 목표로 예방작업일정을 생성함.  
) IS
    v_count                   number(4);   
    v_del_start_date      varchar2(8);  -- 기존작업을 삭제할 시작 일자 변
    v_last_sch_date       varchar2(8);  -- 일정이 생성된 마지막 일자를 기준으로 다음일정을 생성할 일자..
    v_to_day                 varchar2(8);  -- 오늘
    
    CURSOR c_pm IS
            SELECT
                 A.pm_id
                ,A.CYCLE
                ,A.period_type 
                ,b.last_sch_date     -- 다음일정 예정일[주말보정전]
                ,b.equip_id
                ,B.PMEQUIP_ID
                ,A.wrkcallist_id
            FROM TAPMLST A, TAPMEQUIP B
            WHERE 1=1
                AND A.COMP_NO = B.COMP_NO
                AND A.PM_ID = B.PM_ID
                AND A.comp_no = v_comp_no
                AND A.pm_id     = v_pm_id
                AND A.is_active = 'Y'
                AND A.is_last_version = 'Y'
                AND B.last_sch_date <= v_target_date
        ;
  
BEGIN

    v_to_day := TO_CHAR(SYSDATE,'yyyymmdd');
    -- IS_USE_WORK_CALENDAR 값은 사용하지 않음.
     
    
    FOR c1 IN c_pm LOOP
    
                 -- 스케쥴을 시작하기로 한 날짜 이후에 work order가 완료되었는지 확인.
                -- 발행된건이 있으면 그 건의 날짜를 시작날짜로 지정하여 스케쥴을 생성함.
                SELECT COUNT(*)
                INTO v_count
                FROM TAPMSCHED
                WHERE comp_no = v_comp_no
                    AND pm_id = c1.pm_id
                    AND pmequip_id = c1.pmequip_id
                    AND pmsched_status IN ('C') -- work order가 완료되었는지 확인.
                    AND plan_date >= c1.last_sch_date  -- 스케쥴을 시작하기로 한 날짜 이후에 work order가 완료되었는지 확인.
                ;
                
                IF v_count > 0 THEN
                        -- 오늘부터 스케쥴시작 날짜 이전까지의  완료되지 않는 스케쥴, work order를 삭제해야 함. 
                        SELECT NVL(MAX(plan_date),c1.last_sch_date)
                        INTO v_last_sch_date  -- 이 날짜가 스케쥴을 시작할 날짜임.
                        FROM TAPMSCHED
                        WHERE comp_no = v_comp_no
                            AND pm_id = c1.pm_id
                            AND pmequip_id = c1.pmequip_id
                            AND pmsched_status IN ('C') -- work order가 완료된 상태
                            AND plan_date >= c1.last_sch_date
                        ;
                        
                        -- 스케쥴 시작할 날짜가 오늘보다 큰지 비교해서 기존에 생성된 작업중에 완료안된 작업을 삭제함.
                        -- 미 작업이라고 하더라도 오늘일자 이후에 데이타만 삭제함. 오늘이전 데이타는 삭제하지 않음.
                        -----------------------------------------------------------------------------------------------------------------------------------------------
                        IF v_to_day < v_last_sch_date THEN
                            v_del_start_date := v_to_day;
                        ELSE
                            v_del_start_date := v_last_sch_date;
                        END IF;
                        
                        -- 기존 생성된 work order, 예방작업일정  데이타를 삭제함.
                        SP_PM_MAKE_SCHEDWO_DELETE(v_comp_no , c1.pm_id, c1.pmequip_id, v_del_start_date);
                        
                        -- v_last_sch_date가 마지막 날짜이므로 이 날짜보다 큰 날짜가 있으면 그 날짜부터 생성하면 됨.
                        SELECT nvl(min(plan_date),'99991231')
                        INTO v_last_sch_date
                        FROM TAPMEVENTSCHED
                        WHERE comp_no = v_comp_no
                            AND pm_id = c1.pm_id
                            AND plan_date > v_last_sch_date  -- 최종완료된 일자보다 큰 일자가 있어야 생성할 수 있음.
                        ;
                 
                ELSE 
                       -- 사용자가 입력한 날짜를 작업일정의 시작으로 결정함.
                        v_last_sch_date := c1.last_sch_date;
                       
                       -- 미 작업이라고 하더라도 오늘일자 이후에 데이타만 삭제함. 오늘이전 데이타는 삭제하지 않음. 
                        IF v_to_day < v_last_sch_date THEN
                            v_del_start_date := v_to_day;
                        ELSE
                            v_del_start_date := v_last_sch_date;
                        END IF;
                        
                        -- 작업이 완료되지 않은 오더를 삭제함. 오더에 상태가 결재중이거나, 취소이거나 하면 어떻게 처리해야 할지 추가로 결정해야 함.
                        -- 기존 생성된 work order 데이타를 삭제함.
                        SP_PM_MAKE_SCHEDWO_DELETE(v_comp_no , c1.pm_id, c1.pmequip_id, v_del_start_date);
                        
                        -- v_last_sch_date가 마지막 날짜이므로 이 날짜보다 큰 날짜가 있으면 그 날짜부터 생성하면 됨.
                        SELECT nvl(min(plan_date),'99991231')
                        INTO v_last_sch_date
                        FROM TAPMEVENTSCHED
                        WHERE comp_no = v_comp_no
                            AND pm_id = c1.pm_id
                            AND plan_date >= v_last_sch_date  --사용자가 입력한 날짜보다 크거나 같은 데이타가 있어야 생성할수 있음.
                        ;
                        
                
                END IF;
                
                UPDATE TAPMEQUIP SET
                       last_sch_date = v_last_sch_date
                      ,next_sch_date = v_last_sch_date
                WHERE comp_no = v_comp_no
                      AND pm_id = c1.pm_id
                      AND pmequip_id = c1.pmequip_id
                ; 
                
                --  v_target_date까지 예방작업일정을 생성함.
                WHILE v_last_sch_date <= v_target_date  LOOP
                
                         IF v_last_sch_date > v_to_day THEN
                                 INSERT INTO TAPMSCHED(comp_no, pmsched_id, pmequip_id, equip_id,  pm_id, plan_init_date, plan_date,sched_date, pmsched_status)
                                 VALUES(v_comp_no, sqapmsched_id.NEXTVAL, c1.pmequip_id, c1.equip_id, c1.pm_id, v_last_sch_date, v_last_sch_date, v_last_sch_date,'P');
                         END IF;
                         
                        UPDATE TAPMEQUIP SET
                               last_sch_date = v_last_sch_date
                              ,next_sch_date = v_last_sch_date
                        WHERE comp_no = v_comp_no
                              AND pm_id = c1.pm_id
                              AND pmequip_id = c1.pmequip_id
                        ; 
                        
                         -- v_last_sch_date가 마지막 날짜이므로 이 날짜보다 큰 날짜가 있으면 그 날짜부터 생성하면 됨.
                        SELECT nvl(min(plan_date),'99991231')
                        INTO v_last_sch_date
                        FROM TAPMEVENTSCHED
                        WHERE comp_no = v_comp_no
                            AND pm_id = c1.pm_id
                            AND plan_date > v_last_sch_date
                        ;
                    
                END LOOP;
                
        
    END LOOP;
    
    
END;
/
