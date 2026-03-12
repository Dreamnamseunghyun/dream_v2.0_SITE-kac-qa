CREATE OR REPLACE PROCEDURE SP_PM_MAKE_SCHEDPMI_TIME(
     v_comp_no     IN varchar2          
    ,v_pm_id       IN number
    ,v_target_date IN varchar2   -- 이 일자까지를 목표로 예방작업일정을 생성함.  
) IS
    v_count                   number(4);   
    v_del_start_date      varchar2(8);  -- 기존작업을 삭제할 시작 일자 변
    v_last_sch_date       varchar2(8);  -- 일정이 생성된 마지막 일자를 기준으로 다음일정을 생성할 일자..
    v_next_sch_date      varchar2(8);
    v_to_day                 varchar2(8);  -- 오늘
    v_sched_count         number(4);
    
    CURSOR c_pm IS
            SELECT
                 A.pm_id
                ,A.CYCLE
                ,A.period_type 
                ,b.last_sch_date    -- 다음일정 예정일[주말보정전]
                ,b.equip_id
                ,NVL(A.work_number,1) AS work_number
                ,A.wrkcallist_id
                ,B.PMEQUIP_ID
                ,A.week_nd
                ,A.dow
                ,A.pm_no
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

    --v_to_day := '20181226';
    v_to_day := TO_CHAR(SYSDATE,'yyyymmdd');
    -- IS_USE_WORK_CALENDAR 값은 사용하지 않음.
     
    
    FOR c1 IN c_pm LOOP
    
                -- 스케쥴을 시작하기로 한 날짜 이후에 점검결과가 완료되었는지 확인.
                -- 발행된건이 있으면 그 건의 날짜를 시작날짜로 지정하여 스케쥴을 생성함.
                SELECT COUNT(*)
                INTO v_count
                FROM TAPMINSSCHED
                WHERE comp_no = v_comp_no
                    AND pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no)
                    AND pmequip_id IN (SELECT pmequip_id FROM TAPMEQUIP WHERE pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no))
                    AND pmsched_status IN ('C') -- work order가 완료되었는지 확인.
                    AND plan_init_date >= c1.last_sch_date  -- 스케쥴을 시작하기로 한 날짜 이후에 점검결과가 완료되었는지 확인.
                ;
                
                IF v_count > 0 THEN 
                        -- 오늘부터 스케쥴시작 날짜 이전까지의  완료되지 않는 스케쥴,설비,점검결과를 삭제해야 함. 
                        SELECT NVL(MAX(plan_init_date),c1.last_sch_date)
                        INTO v_last_sch_date  -- 이 날짜가 스케쥴을 시작할 날짜임.
                        FROM TAPMINSSCHED
                        WHERE comp_no = v_comp_no
                            AND pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no)
                            AND pmequip_id IN (SELECT pmequip_id FROM TAPMEQUIP WHERE pm_id IN (SELECT pm_id FROM TAPMLST WHERE pm_no = c1.pm_no))
                            AND pmsched_status IN ('C') -- work order가 완료된 상태
                            AND plan_init_date >= c1.last_sch_date
                        ;
                        
                        -- 스케쥴 시작할 날짜가 오늘보다 큰지 비교해서 기존에 생성된 작업중에 완료안된 작업을 삭제함.
                        -- 미 작업이라고 하더라도 오늘일자 이후에 데이타만 삭제함. 오늘이전 데이타는 삭제하지 않음.
                        -----------------------------------------------------------------------------------------------------------------------------------------------
                        IF v_to_day > v_last_sch_date THEN
                            v_del_start_date := v_to_day;
                        ELSE
                            v_del_start_date := v_last_sch_date;
                        END IF;
                        
                        -- 작업이 완료되지 않은 점검설비를 삭제함. 
                        SP_PM_MAKE_SCHEDPMI_DELETE(v_comp_no , c1.pm_id, c1.pmequip_id, v_del_start_date);
                       -----------------------------------------------------------------------------------------------------------------------------------------------
                       
                       -- 예방작업을 완료한 최종일자를 확인했으므로 그 다음 일정을 언제 생성해야 할지를 알아냄.
                       SELECT    
                            CASE 
                                 WHEN c1.period_type = 'D' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (c1.CYCLE * 1 ),'yyyymmdd')
                                 WHEN c1.period_type = 'W' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (7 * c1.CYCLE * 1 ),'yyyymmdd') 
                                 WHEN c1.period_type = 'M' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM') + EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                                 WHEN c1.period_type = 'Y' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),12 * c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM')+EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                            END AS next_date
                        INTO v_last_sch_date
                        FROM dual
                        ;


                ELSE 
                        -- 사용자가 입력한 날짜를 작업일정의 시작으로 결정함.
                        v_last_sch_date := c1.last_sch_date;
                       
                       -- 미 작업이라고 하더라도 오늘일자 이후에 데이타만 삭제함. 오늘이전 데이타는 삭제하지 않음. 
                        IF v_to_day > v_last_sch_date THEN
                            v_del_start_date := v_to_day;
                        ELSE
                            v_del_start_date := v_last_sch_date;
                        END IF;
                        
                        -- 작업이 완료되지 않은 오더를 삭제함. 오더에 상태가 결재중이거나, 취소이거나 하면 어떻게 처리해야 할지 추가로 결정해야 함.
                        SP_PM_MAKE_SCHEDPMI_DELETE(v_comp_no , c1.pm_id, c1.pmequip_id, v_del_start_date);
                       
                END IF;
                -- 여기까지 정리...
                -- 예방작업 주기의 시작일자를 기준으로 기존 데이타를 정리했음.
                -- 예방작업 주기의 시작일자 이후에 완료건이 없으면 그 날짜 이후에 작업이나 작업일정을 삭제함.
                -- 예방작업 주기의 시작일자 이후에 완교건이 있으면 그 완료된 일자를 시점으로 작업이나 작업예정일정을 삭제함.
                
                
                
                -- 여기서 부터는 예방작업 일정을 만드는 작업을 수행함.
                -- 먼저 예방작업을 언제 만들지를 갱신하고 시작업..v_last_sch_date는 이 날짜 부터 일정을 생성해야 한다는 의미임.
                UPDATE TAPMEQUIP SET
                       last_sch_date = v_last_sch_date
                      ,next_sch_date = v_last_sch_date
                WHERE comp_no = v_comp_no
                      AND pm_id = c1.pm_id
                      AND pmequip_id = c1.pmequip_id
                ; 
                
                
                --  v_target_date까지 예방작업일정을 생성함.
                WHILE v_last_sch_date <= v_target_date  LOOP
                        
                        -- v_last_sch_date 는 이 날짜에 일정을 생성해야 하는 일자인데 이 날짜가 근무일이 아니면 근무일을 찾아서 보정해 줘야 함.
                        -- v_last_sch_date 이 작업을 만들어야 하는 일자. cycle,period_type을 체크해서 이 과거 범위한에 최대한 근접한 근무일자에 작업을 만들어 줌.
                            SELECT  NVL(MAX(cal_date), '19721126')
                            INTO v_next_sch_date
                            FROM TAWRKCALENDAR A
                            WHERE A.comp_no = v_comp_no
                                AND A.wrkcallist_id = c1.wrkcallist_id
                                AND A.cal_date <=v_last_sch_date
                                AND A.cal_date >  (CASE 
                                                                 WHEN c1.period_type = 'D' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (c1.CYCLE *- 1 ),'yyyymmdd')
                                                                 WHEN c1.period_type = 'W' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (7 * c1.CYCLE * -1 ),'yyyymmdd') 
                                                                 WHEN c1.period_type = 'M' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * -1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM') + EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                                                                 WHEN c1.period_type = 'Y' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),12 * c1.CYCLE * -1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM')+EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                            
                                                            END )
                                AND A.is_work = 'Y'
                            ;
                            
                            --주,요일 데이터가 있으면 적용 
                        IF c1.week_nd IS NOT NULL AND c1.dow IS NOT NULL THEN 
                        
                            SELECT SFADAYOFWEEK(c1.week_nd,c1.dow,SUBSTR(v_next_sch_date, 0, 6)) 
                            INTO v_next_sch_date
                            FROM dual;
                            
                        END IF;
                        
                            -- 19721126일 아니라면 근무일이 있다는 얘기이므로 그 날짜를 기준으로 작업을 생성하면 됨.
                            IF v_next_sch_date <> '19721126' THEN
                                -- 단 그 근무일에 과거이면 생성하지 않고 오늘이후 조건시에만 생성해야 함.
                                IF v_next_sch_date >= v_to_day THEN
                                    
                                   FOR i IN 1..c1.work_number LOOP
                                         IF v_next_sch_date = v_to_day THEN
                                        
                                            SELECT nvl(count(*),0)
                                            INTO v_sched_count
                                            FROM TAPMINSSCHED
                                            WHERE plan_date = v_next_sch_date
                                            AND work_number = i
                                            AND pm_id IN (SELECT pm_id
                                                                  FROM    TAPMLST
                                                                  WHERE  pm_no = c1.pm_no)
                                            ;
                                            
                                            IF v_sched_count = 0 THEN 
                                                INSERT INTO TAPMINSSCHED(comp_no, pminssched_id, pmequip_id, equip_id,  pm_id, plan_init_date, plan_date,sched_date, pmsched_status, work_number)
                                                VALUES( v_comp_no, sqapminssched_id.NEXTVAL, c1.pmequip_id, c1.equip_id, c1.pm_id, v_last_sch_date, v_next_sch_date, v_next_sch_date,'P',i );
                                            END IF;
                                            
                                         ELSE
                                         
                                            INSERT INTO TAPMINSSCHED(comp_no, pminssched_id, pmequip_id, equip_id,  pm_id, plan_init_date, plan_date,sched_date, pmsched_status, work_number)
                                            VALUES( v_comp_no, sqapminssched_id.NEXTVAL, c1.pmequip_id, c1.equip_id, c1.pm_id, v_last_sch_date, v_next_sch_date, v_next_sch_date,'P',i );
                                              
                                         END IF;
                                       
                                   END LOOP;
                                   
                                END IF;  
                            ELSE
                                -- 19721126이면 근무일이 없다는 얘기이므로 상황이 복잡하기 때문에 경우에 따라서 다른 논리를 적용함.
                                -- 1. 일상점검이 아닌경우 휴일이라고 하더라도 일정을 생성함.                                
                                -- 2. 일상점검을 일정을 생성하지 않음.(일상점검의 기준: cycle < 7, period_type=D)
                                v_next_sch_date := v_last_sch_date;
                                IF v_next_sch_date > v_to_day THEN
                                
                                    FOR i IN 1..c1.work_number LOOP
                                       INSERT INTO TAPMINSSCHED(comp_no, pminssched_id, pmequip_id, equip_id,  pm_id, plan_init_date, plan_date,sched_date, pmsched_status, work_number)
                                       VALUES( v_comp_no, sqapminssched_id.NEXTVAL, c1.pmequip_id, c1.equip_id, c1.pm_id, v_last_sch_date, v_next_sch_date, v_next_sch_date,'P',i );
                                   END LOOP;
                                   
                                END IF;  
                                  
                            END IF;
                            
                            UPDATE TAPMEQUIP SET
                                       last_sch_date = v_last_sch_date   -- 휴일 보전전 일정, 이 일정으로 다음 작업을 생성해야 함
                                      ,next_sch_date = v_next_sch_date  -- 휴일을 보정하고 난 실제 작업일정.
                            WHERE comp_no = v_comp_no
                                AND pm_id = c1.pm_id
                                AND pmequip_id = c1.pmequip_id
                            ; 
                            
                            -- 다음에는 언제 일정을 생성해야할지 찾기.
                         SELECT    
                            CASE 
                                 WHEN c1.period_type = 'D' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (c1.CYCLE * 1 ),'yyyymmdd')
                                 WHEN c1.period_type = 'W' THEN TO_CHAR(TO_DATE(v_last_sch_date,'yyyymmdd') + (7 * c1.CYCLE * 1 ),'yyyymmdd') 
                                 WHEN c1.period_type = 'M' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM') + EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                                 WHEN c1.period_type = 'Y' THEN TO_CHAR(LEAST(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),12 * c1.CYCLE * 1),TRUNC(ADD_MONTHS(TO_DATE(v_last_sch_date,'yyyymmdd'),c1.CYCLE * 1),'MM')+EXTRACT(DAY FROM TO_DATE(v_last_sch_date,'yyyymmdd'))-1),'yyyymmdd')
                            END AS next_date
                        INTO v_last_sch_date
                        FROM dual
                        ;
                        
                END LOOP;
                
        
    END LOOP;
    
    
END;
/
