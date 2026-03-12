CREATE OR REPLACE PROCEDURE SP_MUP_PMINSRESULT (
	V_COMP_NO	varchar2 default '100'
	,V_USER_NO	varchar2 default 'ADMIN'
	,V_KEY_ID number DEFAULT 0
) IS

	V_COUNT				number(4);
	V_CHECK_TYPE		varchar2(8); --수치/판정 구분
	V_DATETIME_COUNT	number(18); --날짜&시간 오류 카운트
	V_EXE_TYPE_ID		number(18) ; -- -1이면 오류체크

	CURSOR c_data IS
		SELECT
				trim(pminslist_id) as pminslist_id
				,trim(equipdesc) as equipdesc
				,trim(pmdesc) as pmdesc
				,trim(start_date) as start_date
				,trim(start_time) as start_time
				,trim(end_date) as end_date
				,trim(end_time) as end_time
				,trim(work_time) as work_time
				,trim(emp_no) as emp_no
				,trim(pminspoint_id) as pminspoint_id
				,trim(pmPointDesc) as pmPointDesc
				,trim(check_type) as check_type
				,trim(pm_point_rslt_status) as pm_point_rslt_status
				,trim(result_value) as result_value
				,trim(check_min) as check_min
				,trim(check_basic_val) as check_basic_val
				,trim(check_max) as check_max
				,trim(uom) as uom
				,is_success
				,skey_id
				,CASE WHEN skey_id = (MIN(skey_id) OVER(PARTITION BY pminslist_id))
					THEN 'Y'
					ELSE 'N' END as is_first_row
		FROM	TYPMINSRESULT
		WHERE	1=1
		AND		comp_no = V_COMP_NO
		AND 	user_no = V_USER_NO
		ORDER BY skey_id ASC;
	
	BEGIN

		-- V_KEY_ID가 -1이면 오류검증 호출이므로 오류검증이 끝나면 종료함.
		IF V_KEY_ID > -1 THEN 
		V_EXE_TYPE_ID := V_KEY_ID;
		ELSE
		V_EXE_TYPE_ID := 0;
		END IF;
           
		--유효성검사
		FOR C1 IN C_DATA LOOP
		
			UPDATE	TYPMINSRESULT
			SET		is_success = 'Y' 
					,message = ''
			WHERE	comp_no = V_COMP_NO
			AND		user_no = V_USER_NO
			AND		SKEY_ID = C1.SKEY_ID;

			--------------------------------------------------------------------------------------------------------------------------------------------------
			--pminslist_id 검증
			
			IF	C1.pminslist_id IS NULL OR C1.pminslist_id = '' THEN
				UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 작업결과번호' ELSE NVL(message, '') || ', 필수값 누락: 작업결과번호' END
				WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
			ELSIF IS_NUMBER(C1.pminslist_id) != 0 THEN
					SELECT	count(*) INTO V_COUNT
					FROM	TAPMINSLIST
					WHERE	1=1
					AND		pmsched_status = 'C' --이미 완료된 건
					AND		comp_no = V_COMP_NO
					AND		pminslist_id = C1.pminslist_id;
						IF V_COUNT != 0 THEN
							UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '이미 완료처리된 점검은 결과입력 불가' ELSE NVL(message, '') || ', 이미 완료처리된 점검은 결과입력 불가' END
							WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
						END IF;
			END IF;
			
			--------------------------------------------------------------------------------------------------------------------------------------------------
			--pminspoint_id 검증
			
			IF C1.pminspoint_id IS NULL OR C1.pminspoint_id = '' THEN
				UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검항목번호' ELSE NVL(message, '') || ', 필수값 누락: 점검항목번호' END
				WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
			ELSIF IS_NUMBER(C1.pminspoint_id) != 0 THEN
				SELECT	count(*) INTO V_COUNT
				FROM	TAPMINSPOINT
				WHERE	1=1
				AND		pmsched_status = 'C' --이미 완료된 건
				AND		comp_no = V_COMP_NO
				AND		pminspoint_id = C1.pminspoint_id;
					IF V_COUNT != 0 THEN
						UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '이미 완료처리된 점검항목은 결과입력 불가' ELSE NVL(message, '') || ', 이미 완료처리된 점검항목은 결과입력 불가' END
						WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
					END IF;
			END IF;
			
			--------------------------------------------------------------------------------------------------------------------------------------------------
			--점검시작/종료일자 검증
			
			IF C1.start_date IS NULL OR C1.start_date = '' THEN
				UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검시작일자' ELSE NVL(message, '') || ', 필수값 누락: 점검시작일자' END
				WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
				V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜&시간 오류 카운트
			ELSIF IS_DATE(REPLACE(C1.start_date, '-', '')) = 0 THEN
				UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검시작일자 형식 오류' ELSE NVL(message, '') || ', 점검시작일자 형식 오류' END
				WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
				V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜&시간 오류 카운트
			END IF;
			
			IF C1.end_date IS NULL OR C1.end_date = '' THEN
				UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검종료일자' ELSE NVL(message, '') || ', 필수값 누락: 점검종료일자' END
				WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
			ELSIF IS_DATE(REPLACE(C1.end_date, '-', '')) = 0 THEN
				UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검종료일자 형식 오류' ELSE NVL(message, '') || ', 점검종료일자 형식 오류' END
				WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
				V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜&시간 오류 카운트
			END IF;
			
			--------------------------------------------------------------------------------------------------------------------------------------------------
			--점검시간 검증
			
			IF C1.start_time IS NOT NULL AND C1.start_time != '' THEN
				IF LENGTH(REPLACE(C1.start_time, ':', '')) <> 4 THEN
					UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '시작시간 형식 오류' ELSE NVL(message, '') || ', 시작시간 형식 오류' END
					WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
					V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜&시간 오류 카운트
				END IF;
			END IF;
		
			IF C1.end_time IS NOT NULL AND C1.end_time != '' THEN
				IF LENGTH(REPLACE(C1.end_time, ':', '')) <> 4 THEN
					UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '종료시간 형식 오류' ELSE NVL(message, '') || ', 종료시간 형식 오류' END
					WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
					V_DATETIME_COUNT := V_DATETIME_COUNT+1; --날짜&시간 오류 카운트
				END IF;
			END IF;
		
			--------------------------------------------------------------------------------------------------------------------------------------------------
			--점검시간 검증
			IF V_DATETIME_COUNT = 0 THEN --날짜&시간 오류가 없을 때만 계산
				IF TO_DATE((REPLACE(C1.start_date, '-', '')||' '||(REPLACE(C1.start_time, ':', ''))),'YYYYMMDDHH24MISS') 
					> TO_DATE((REPLACE(C1.end_date, '-', '')||' '||(REPLACE(C1.end_time, ':', ''))),'YYYYMMDDHH24MISS') THEN
					UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '시작일자+시간이 종료일자+시간보다 클 수 없음' ELSE NVL(message, '') || ', 시작일자+시간이 종료일자+시간보다 클 수 없음' END
					WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
				END IF;
			END IF;
		
			--------------------------------------------------------------------------------------------------------------------------------------------------
			--담당자 검증
			
			IF C1.emp_no IS NULL OR C1.emp_no = '' THEN
				UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 담당자' ELSE NVL(message, '') || ', 필수값 누락: 담당자' END
				WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
			ELSE
				SELECT	count(*) INTO V_COUNT
				FROM	TAEMP
				WHERE	1=1
				AND		comp_no = V_COMP_NO
				AND		is_join = 'Y'
				AND		emp_no = C1.emp_no;
					IF V_COUNT = 0 THEN
						UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '유효하지 않은 사원번호' ELSE NVL(message, '') || ', 유효하지 않은 사원번호' END
						WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
					END IF;
			END IF;
			
			--------------------------------------------------------------------------------------------------------------------------------------------------
			--점검결과(pm_point_rslt_status) 검증
			
			IF C1.check_type IS NULL OR C1.check_type = '' THEN
				UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 점검결과' ELSE NVL(message, '') || ', 필수값 누락: 점검결과' END
				WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
			ELSE
				SELECT	count(*) INTO V_COUNT
				FROM	TACDSYSD
				WHERE	1=1
				AND		list_type = 'PM_POINT_RSLT_STATUS'
				AND		CDSYSD_NO = C1.pm_point_rslt_status;
					IF V_COUNT = 0 THEN
						UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '점검결과는 코드로 입력(GD, BD)' ELSE NVL(message, '') || ', 점검결과는 코드로 입력(GD, BD)' END
						WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
					END IF;
			END IF;
			
			--------------------------------------------------------------------------------------------------------------------------------------------------
			--점검값(result_value) 검증
			
			--혹시 엑셀내용을 수정했을 수 있기 때문에 DB에서 CHECK_TYPE 가져옴
			IF IS_NUMBER(C1.pminslist_id) != 0  AND IS_NUMBER(C1.pminspoint_id) != 0 THEN
				SELECT	z.CHECK_TYPE	INTO V_CHECK_TYPE
				FROM	TAPMINSPOINT x
				INNER JOIN TAPMPOINT z
				ON		x.pm_point_id = z.pm_point_id
				WHERE	1=1
				AND		x.comp_no = V_COMP_NO
				AND		x.pminspoint_id = C1.pminspoint_id;
			END IF;
		
			IF V_CHECK_TYPE = 'VAL' THEN --CHECK_TYPE 수치입력일 경우
				IF C1.result_value IS NULL OR C1.result_value = '' THEN
					UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '필수값 누락: 수치판정 구분이 수치입력일 경우 점검값필수' ELSE NVL(message, '') || ', 필수값 누락: 수치판정 구분이 수치입력일 경우 점검값필수' END
					WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
				END IF;
			ELSE
				IF V_CHECK_TYPE = 'SEN' THEN --CHECK_TYPE 판정일 경우
					IF C1.result_value IS NOT NULL OR C1.result_value != '' THEN
						UPDATE TYPMINSRESULT SET is_success = 'N', message = CASE WHEN message IS NULL THEN '수치판정 구분이 판정일 경우 점검값 입력불가' ELSE NVL(message, '') || ', 수치판정 구분이 판정일 경우 점검값 입력불가' END
						WHERE comp_no = V_COMP_NO AND user_no = V_USER_NO AND skey_id = C1.SKEY_ID;
					END IF;
				END IF;
			END IF;
			
			--------------------------------------------------------------------------------------------------------------------------------------------------
		END LOOP; --유효성검사 끝
	

		-- DATA update 시작
		FOR C1 IN C_DATA LOOP
			
			IF C1.IS_SUCCESS = 'Y' THEN	--유효성검사를 통과했을 경우

				--------------------------------------------------------------------------------------------------------------------------------------------------
				--TAPMINSLIST UPDATE
				IF C1.is_first_row = 'Y' THEN  -- 각 pminslist_id별로 첫 번째 데이터만 적용, 나머지 row의 데이터는 버림		
							
					UPDATE	TAPMINSLIST SET	
							emp_id		= (SELECT	MAX(emp_id)
											FROM	TAEMP 
											WHERE	comp_no = V_COMP_NO
											AND		emp_no = C1.emp_no)
							,start_date	= (REPLACE(C1.start_date, '-', ''))
							,start_time	= (REPLACE(C1.start_time, ':', ''))
							,end_date	= (REPLACE(C1.end_date, '-', ''))
							,end_time	= (REPLACE(C1.end_time, ':', ''))
							,dept_id	= (SELECT	DEPT_ID 
											FROM	TAEMP
											WHERE	EMP_NO = C1.emp_no)
							,work_time	= ROUND((TO_DATE((REPLACE(C1.end_date, '-', '')||' '||(REPLACE(C1.end_time, ':', ''))),'YYYYMMDDHH24MISS')
												-TO_DATE((REPLACE(C1.start_date, '-', '')||' '||(REPLACE(C1.start_time, ':', ''))),'YYYYMMDDHH24MISS'))*24*60)
					WHERE	pminslist_id= C1.pminslist_id
					  AND	comp_no		= V_COMP_NO;
					 
				END IF;

				--------------------------------------------------------------------------------------------------------------------------------------------------
				
				--TAPMINSPOINT UPDATE
				UPDATE	TAPMINSPOINT SET
						pm_point_rslt_status	= C1.pm_point_rslt_status
						,result_value			= C1.result_value
				WHERE	pminspoint_id			= C1.pminspoint_id
				AND		comp_no					= V_COMP_NO;
				
				--------------------------------------------------------------------------------------------------------------------------------------------------
			-- DATA update 끝
			
			END IF;	--IF C1.IS_SUCCESS = 'Y' THEN
		
		END LOOP; -- DATA update 끝
	
	END; --BEGIN