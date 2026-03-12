CREATE OR REPLACE PROCEDURE SP_MUP_TYZ180E101 (
    V_COMP_NO   varchar2 default '100'
   ,V_USER_NO   varchar2 default 'ADMIN'
   ,V_KEY_ID    number   DEFAULT 0
) IS

    V_COUNT             number(4);
    V_CHECK_TYPE        varchar2(8);  --수치/판정 구분
    V_DATETIME_COUNT    number(18) := 0; --날짜&시간 오류 카운트
    V_EXE_TYPE_ID       number(18);  -- -1이면 오류체크

    CURSOR c_data IS
        SELECT
              trim(pminsDlist_id)           as pminsDlist_id
             ,trim(equipdesc)               as equipdesc
             ,trim(pmdesc)                  as pmdesc
             ,trim(start_date)              as start_date
             ,trim(start_time)              as start_time
             ,trim(end_date)                as end_date
             ,trim(end_time)                as end_time
             ,trim(work_time)               as work_time
             ,trim(emp_no)                  as emp_no
             ,trim(pminsDpoint_id)          as pminsDpoint_id
             ,trim(pmPointDesc)             as pmPointDesc
             ,trim(check_type)              as check_type
             ,trim(pm_point_rslt_status)    as pm_point_rslt_status
             ,trim(result_value)            as result_value
             ,trim(check_min)               as check_min
             ,trim(check_basic_val)         as check_basic_val
             ,trim(check_max)               as check_max
             ,trim(uom)                     as uom
             ,is_success
             ,skey_id
             ,CASE WHEN skey_id = (MIN(skey_id) OVER(PARTITION BY pminsDlist_id))
                       THEN 'Y' ELSE 'N' END    as is_first_row
        FROM    TYZ180E101_EXCEL
        WHERE   1=1
          AND   comp_no = V_COMP_NO
          AND   user_no = V_USER_NO
        ORDER BY skey_id ASC;

BEGIN

    IF V_KEY_ID > -1 THEN
        V_EXE_TYPE_ID := V_KEY_ID;
    ELSE
            V_EXE_TYPE_ID := 0;
    END IF;

    ---------------------------------------------------------------------------
    -- 유효성검사
    FOR C1 IN C_DATA LOOP

        UPDATE  TYZ180E101_EXCEL
        SET     is_success = 'Y',
                message = ''
        WHERE   comp_no = V_COMP_NO
          AND   user_no = V_USER_NO
          AND   SKEY_ID = C1.SKEY_ID;

        -----------------------------------------------------------------------
        -- pminsDlist_id (DINS: PMINSDLIST_ID) 검증

        IF C1.pminsDlist_id IS NULL OR C1.pminsDlist_id = '' THEN
            UPDATE TYZ180E101_EXCEL
            SET is_success = 'N',
                message = CASE WHEN message IS NULL THEN '필수값 누락: 작업결과번호'
                               ELSE NVL(message,'') || ', 필수값 누락: 작업결과번호' END
            WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;

        ELSIF IS_NUMBER(C1.pminsDlist_id) != 0 THEN
            SELECT count(*) INTO V_COUNT
              FROM TAPMINSDLIST
            WHERE comp_no = V_COMP_NO
              AND PMSCHED_STATUS = 'C'  -- 이미 완료된 건
              AND PMINSDLIST_ID = TO_NUMBER(C1.pminsDlist_id);

            IF V_COUNT != 0 THEN
                UPDATE TYZ180E101_EXCEL
                    SET is_success = 'N',
                        message = CASE WHEN message IS NULL THEN '이미 완료처리된 점검은 결과입력 불가'
                                       ELSE NVL(message,'') || ', 이미 완료처리된 점검은 결과입력 불가' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            END IF;
        END IF;

        -----------------------------------------------------------------------
        -- pminsDpoint_id (DINS: PMINSDPOINT_ID) 검증

        IF C1.pminsDpoint_id IS NULL OR C1.pminsDpoint_id = '' THEN
            UPDATE TYZ180E101_EXCEL
            SET is_success = 'N',
                message = CASE WHEN message IS NULL THEN '필수값 누락: 점검항목번호'
                               ELSE NVL(message,'') || ', 필수값 누락: 점검항목번호' END
            WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;

        ELSIF IS_NUMBER(C1.pminsDpoint_id) != 0 THEN
            SELECT count(*) INTO V_COUNT
              FROM TAPMINSDPOINT
            WHERE comp_no = V_COMP_NO
              AND PMSCHED_STATUS = 'C' -- 이미 완료된 건
              AND PMINSDPOINT_ID = TO_NUMBER(C1.pminsDpoint_id);

            IF V_COUNT != 0 THEN
                UPDATE TYZ180E101_EXCEL
                    SET is_success = 'N',
                        message = CASE WHEN message IS NULL THEN '이미 완료처리된 점검항목은 결과입력 불가'
                                       ELSE NVL(message,'') || ', 이미 완료처리된 점검항목은 결과입력 불가' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            END IF;
        END IF;

        -----------------------------------------------------------------------
        -- 점검시작/종료일자 검증 (DINS 엑셀은 wkor_date 기반이라 날짜는 반드시 있어야 함)

        IF C1.start_date IS NULL OR C1.start_date = '' THEN
            UPDATE TYZ180E101_EXCEL
            SET is_success = 'N',
                message = CASE WHEN message IS NULL THEN '필수값 누락: 점검시작일자'
                               ELSE NVL(message,'') || ', 필수값 누락: 점검시작일자' END
            WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            V_DATETIME_COUNT := V_DATETIME_COUNT + 1;
        ELSIF IS_DATE(REPLACE(C1.start_date, '-', '')) = 0 THEN
            UPDATE TYZ180E101_EXCEL
            SET is_success = 'N',
                message = CASE WHEN message IS NULL THEN '점검시작일자 형식 오류'
                               ELSE NVL(message,'') || ', 점검시작일자 형식 오류' END
            WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            V_DATETIME_COUNT := V_DATETIME_COUNT + 1;
        END IF;

        IF C1.end_date IS NULL OR C1.end_date = '' THEN
            UPDATE TYZ180E101_EXCEL
            SET is_success = 'N',
                message = CASE WHEN message IS NULL THEN '필수값 누락: 점검종료일자'
                               ELSE NVL(message,'') || ', 필수값 누락: 점검종료일자' END
            WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            V_DATETIME_COUNT := V_DATETIME_COUNT + 1;
        ELSIF IS_DATE(REPLACE(C1.end_date, '-', '')) = 0 THEN
            UPDATE TYZ180E101_EXCEL
            SET is_success = 'N',
                message = CASE WHEN message IS NULL THEN '점검종료일자 형식 오류'
                               ELSE NVL(message,'') || ', 점검종료일자 형식 오류' END
            WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            V_DATETIME_COUNT := V_DATETIME_COUNT + 1;
        END IF;

        -----------------------------------------------------------------------
        -- 점검시간 검증 (DINS 엑셀은 time이 ''로 내려올 수 있으니, 입력된 경우에만 체크)

        IF C1.start_time IS NOT NULL AND C1.start_time != '' THEN
            IF LENGTH(REPLACE(C1.start_time, ':', '')) <> 4 THEN
                UPDATE TYZ180E101_EXCEL
                    SET is_success = 'N',
                        message = CASE WHEN message IS NULL THEN '시작시간 형식 오류'
                                       ELSE NVL(message,'') || ', 시작시간 형식 오류' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT + 1;
            END IF;
        END IF;

        IF C1.end_time IS NOT NULL AND C1.end_time != '' THEN
            IF LENGTH(REPLACE(C1.end_time, ':', '')) <> 4 THEN
                UPDATE TYZ180E101_EXCEL
                    SET is_success = 'N',
                        message = CASE WHEN message IS NULL THEN '종료시간 형식 오류'
                                       ELSE NVL(message,'') || ', 종료시간 형식 오류' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                V_DATETIME_COUNT := V_DATETIME_COUNT + 1;
            END IF;
        END IF;

        -----------------------------------------------------------------------
        -- 시작/종료 일자+시간 비교 (시간이 비어있으면 비교하지 않음)

        IF V_DATETIME_COUNT = 0 THEN
            IF (C1.start_time IS NOT NULL AND C1.start_time != '') AND (C1.end_time IS NOT NULL AND C1.end_time != '') THEN
                IF TO_DATE((REPLACE(C1.start_date,'-','') || REPLACE(C1.start_time,':','') || '00'),'YYYYMMDDHH24MISS')
                   > TO_DATE((REPLACE(C1.end_date,'-','')   || REPLACE(C1.end_time,':','')   || '00'),'YYYYMMDDHH24MISS') THEN
                    UPDATE TYZ180E101_EXCEL
                        SET is_success = 'N',
                            message = CASE WHEN message IS NULL THEN '시작일자+시간이 종료일자+시간보다 클 수 없음'
                                           ELSE NVL(message,'') || ', 시작일자+시간이 종료일자+시간보다 클 수 없음' END
                    WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
                END IF;
            END IF;
        END IF;

        -----------------------------------------------------------------------
        -- 담당자 검증

        IF C1.emp_no IS NULL OR C1.emp_no = '' THEN
            UPDATE TYZ180E101_EXCEL
            SET is_success = 'N',
                message = CASE WHEN message IS NULL THEN '필수값 누락: 담당자'
                               ELSE NVL(message,'') || ', 필수값 누락: 담당자' END
            WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
        ELSE
            SELECT count(*) INTO V_COUNT
            FROM TAEMP
            WHERE comp_no = V_COMP_NO
              AND is_join = 'Y'
              AND emp_no = C1.emp_no;

            IF V_COUNT = 0 THEN
                UPDATE TYZ180E101_EXCEL
                    SET is_success = 'N',
                        message = CASE WHEN message IS NULL THEN '유효하지 않은 사원번호'
                                       ELSE NVL(message,'') || ', 유효하지 않은 사원번호' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            END IF;
        END IF;

        -----------------------------------------------------------------------
        -- 점검결과(pm_point_rslt_status) 검증

        IF C1.pm_point_rslt_status IS NULL OR C1.pm_point_rslt_status = '' THEN
            UPDATE TYZ180E101_EXCEL
                SET is_success = 'N',
                    message = CASE WHEN message IS NULL THEN '필수값 누락: 점검결과'
                                   ELSE NVL(message,'') || ', 필수값 누락: 점검결과' END
            WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
        ELSE
        SELECT count(*) INTO V_COUNT
        FROM TACDSYSD
        WHERE list_type = 'PM_POINT_RSLT_STATUS'
          AND CDSYSD_NO = C1.pm_point_rslt_status;

            IF V_COUNT = 0 THEN
                UPDATE TYZ180E101_EXCEL
                    SET is_success = 'N',
                        message = CASE WHEN message IS NULL THEN '점검결과는 코드로 입력(GD, BD)'
                                       ELSE NVL(message,'') || ', 점검결과는 코드로 입력(GD, BD)' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            END IF;
        END IF;

        -----------------------------------------------------------------------
        -- 점검값(result_value) 검증 (DINS: TAPMINSDPOINT 기준으로 CHECK_TYPE 조회)

        V_CHECK_TYPE := NULL;

        IF IS_NUMBER(C1.pminsDlist_id) != 0 AND IS_NUMBER(C1.pminsDpoint_id) != 0 THEN
            SELECT z.CHECK_TYPE INTO V_CHECK_TYPE
            FROM TAPMINSDPOINT x
                     JOIN TAPMPOINT z
                          ON x.pm_point_id = z.pm_point_id
            WHERE x.comp_no = V_COMP_NO
              AND x.PMINSDPOINT_ID = TO_NUMBER(C1.pminsDpoint_id);
        END IF;

        IF V_CHECK_TYPE = 'VAL' THEN
            IF C1.result_value IS NULL OR C1.result_value = '' THEN
                UPDATE TYZ180E101_EXCEL
                    SET is_success = 'N',
                        message = CASE WHEN message IS NULL THEN '수치입력 항목은 점검값 필수'
                                       ELSE NVL(message,'') || ', 수치입력 항목은 점검값 필수' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            END IF;
        ELSIF V_CHECK_TYPE = 'SEN' THEN
            IF C1.result_value IS NOT NULL AND C1.result_value != '' THEN
                UPDATE TYZ180E101_EXCEL
                    SET is_success = 'N',
                        message = CASE WHEN message IS NULL THEN '판정 항목은 점검값 입력불가'
                                       ELSE NVL(message,'') || ', 판정 항목은 점검값 입력불가' END
                WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
            END IF;
        END IF;

        END LOOP;
    -- 유효성검사 끝
    ---------------------------------------------------------------------------

    ---------------------------------------------------------------------------
    -- DATA update 시작
        FOR C1 IN C_DATA LOOP

            IF C1.IS_SUCCESS = 'Y' THEN

                -------------------------------------------------------------------
                -- TAPMINSDLIST UPDATE (DINS)
                IF C1.is_first_row = 'Y' THEN

                    UPDATE TAPMINSDLIST SET
                        emp_id      = (SELECT MAX(emp_id)
                                       FROM TAEMP
                                       WHERE comp_no = V_COMP_NO
                                         AND emp_no  = C1.emp_no)
                        ,start_date  = REPLACE(C1.start_date, '-', '')
                        ,start_time  = CASE WHEN C1.start_time IS NULL OR C1.start_time = '' THEN start_time
                                          ELSE REPLACE(C1.start_time, ':', '') END
                        ,end_date    = REPLACE(C1.end_date, '-', '')
                        ,end_time    = CASE WHEN C1.end_time IS NULL OR C1.end_time = '' THEN end_time
                                          ELSE REPLACE(C1.end_time, ':', '') END
                        ,dept_id     = (SELECT dept_id FROM TAEMP WHERE comp_no = V_COMP_NO AND emp_no = C1.emp_no)
                        ,work_time   = CASE
                                         WHEN (C1.start_time IS NOT NULL AND C1.start_time != '')
                                             AND (C1.end_time   IS NOT NULL AND C1.end_time   != '')
                                             THEN ROUND((TO_DATE((REPLACE(C1.end_date,'-','')   || REPLACE(C1.end_time,':','')   || '00'),'YYYYMMDDHH24MISS')
                                             - TO_DATE((REPLACE(C1.start_date,'-','') || REPLACE(C1.start_time,':','') || '00'),'YYYYMMDDHH24MISS'))*24*60)
                                         ELSE work_time
                                        END
                    WHERE comp_no = V_COMP_NO
                      AND PMINSDLIST_ID = TO_NUMBER(C1.pminsDlist_id);

                END IF;

            -------------------------------------------------------------------
            -- TAPMINSDPOINT UPDATE (DINS)
                UPDATE TAPMINSDPOINT SET
                    pm_point_rslt_status = C1.pm_point_rslt_status
                                       ,result_value         = CASE WHEN C1.result_value IS NULL OR C1.result_value = '' THEN NULL
                                                                    ELSE TO_NUMBER(C1.result_value) END
                WHERE comp_no = V_COMP_NO
                  AND PMINSDPOINT_ID = TO_NUMBER(C1.pminsDpoint_id);

            END IF;

        END LOOP;
        -- DATA update 끝
        ---------------------------------------------------------------------------
END;