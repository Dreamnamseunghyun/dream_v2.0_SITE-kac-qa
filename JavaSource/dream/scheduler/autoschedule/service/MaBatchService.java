package dream.scheduler.autoschedule.service;

import com.sap.conn.jco.JCoException;

/**
 * Batch 서비스 인터페이스
 * @author kim21017
 *
 */
public interface MaBatchService
{
	/**
	 * 예방작업 전체일정을 생성하는 프로그램
	 * @author  kim21017
	 * @version $Id: MaBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_PM_MAKE_SCHEDULE_BYALL() throws Exception;
	/**
	 * 예방작업 일정에서 작업서(WO)를 자동으로 발행해 주는 프로그램
	 * @author  kim21017
	 * @version $Id: MaBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_PM_MAKE_WO_BYALL() throws Exception;
	/**
	 * 일별로 사용현황모니터링 데이터를 집계해주는 프로그램
	 * @author  kim21017
	 * @version $Id: MaBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_MAKE_USE_MONITORING() throws Exception;
	/**
	 * default 투자금액을 셋팅해주는 프로그램.
	 * @author  kim21017
	 * @version $Id: MaBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_MAKE_TAINVESTAMT() throws Exception;
	/**
	 * default 라인가동시간 셋팅해주는 프로그램.
	 * @author  kim21017
	 * @version $Id: MaBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_MAKE_TALNWRKTIME() throws Exception;
	/**
	 * 공장 가동카렌다를 default로 만들어주는 프로그램
	 * @author  kim21017
	 * @version $Id: MaBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_SETDEFAULT_DUMYDAYS() throws Exception;
	/**
	 * 일별고장율 데이터를 집계하는 프로그램[전월 1일부터 오늘까지 재생성]
	 * @author  kim21017
	 * @version $Id: MaBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_KPI_MAKE_TAKPIDLOCDN() throws Exception;
	/**
	 * 월별고장율 데이터를 집계하는 프로그램[전월,당월 재생성]
	 * @author  kim21017
	 * @version $Id: MaBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_KPI_MAKE_TAKPIMLOCDN() throws Exception;
	/**
	 * 설비종류별고장율 데이터를 집계하는 프로그램[전월 1일부터 오늘까지 재생성]
	 * @author  kim21017
	 * @version $Id: MaBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_KPI_MAKE_TAKPIDLOCCTGDN() throws Exception;
	/**
	 * 설비종류별 고장율 데이터를 월별로 집계
	 * @author  kim21017
	 * @version $Id: MaBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_KPI_MAKE_TAKPIMLOCCTGDN() throws Exception;
	/**
	 * 월간보전항목 지표 데이터를 생성하는 프로그램.
	 * @author  kim21017
	 * @version $Id: MaBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_KPI_MAKE_TAKPIMMPOINT() throws Exception;
	/**
	 * 주간단위 고장지표 데이터를 생성하는 프로그램
	 * @author  kim21017
	 * @version $Id: MaBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_KPI_MAKE_TAKPIWMPOINT() throws Exception;
	/**
	 * 월간교육계획 지표 데이터를 생성하는 프로그램
	 * @author  kim21017
	 * @version $Id: MaBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_KPI_MAKE_TAKPIMEDU() throws Exception;
	/**
	 * 월간 수불부를 생성하는 프로그램
	 * @author  kim21017
	 * @version $Id: MaBatchService.java,v 1.0 2016/03/24 08:20:09 kim21017 Exp $ 
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_KPI_MAKE_TAPTMONTHLYSTOCK() throws Exception;
	
	/**
	 * ERP 자재 싱크 프로그램
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_IF_UPD_TAPARTS() throws Exception;
	
	/**
	 * ERP 자재 Stock 싱크 프로그램
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_IF_UPD_TAPTSTOCK() throws Exception;
	
	/**
	 * ERP 자재 출고 내역 싱크 프로그램
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_IF_UPD_TAERPISSHIST() throws Exception;
	
	/**
	 * 구매청구 진행현황을 수신함
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_IF_UPD_TXERPPRPOLIST() throws Exception;
	
	/**
	 * 라인가동시간 수신프로그램
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_IF_UPD_TXLNWRKTIME() throws Exception;

	
	/**
	 * 라인비가동시간 수신프로그램
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_IF_UPD_TXLNNTWRKTIME() throws Exception;
	
	
	/**
	 * 부품구입내역 (GR) 
	 * @throws Exception
	 */
	void SP_IF_UPD_TXPTERPRECLIST() throws Exception;
	
	
	/**
	 * Global KPI 전송
	 * @throws Exception
	 */
	void GLOBAL_KPI() throws Exception;
	
	void SP_WOMAKE_4WP_BYALL() throws Exception;
	
	/**
	 * KAC 플랜트 Interface
	 * @author  jung7126
	 * @version $Id:$
	 * @throws JCoException 
	 * @throws Exception 
	 * @since   1.0
	 * 
	 */
	void SP_IF_PLANT_KAC() throws JCoException, Exception;
	
	/**
	 * KAC 저장위치 Interface
	 * @author  jung7126
	 * @version $Id:$
	 * @throws JCoException 
	 * @throws Exception 
	 * @since   1.0
	 * 
	 */
	void SP_IF_WAREHOUSE_KAC() throws JCoException, Exception;
	
	/**
	 * 자재재고현황및단가
	 * @author  jung7126
	 * @version $Id:$
	 * @throws Exception 
	 * @since   1.0
	 * 
	 */
	void SP_IF_PTSTOCK_KAC() throws Exception;
	
	/**
	 * 자재마스터
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @throws JCoException
	 * @throws Exception 
	 */
	public void SP_IF_PTMSTR_KAC() throws JCoException, Exception ;

	/**
	 * 인사정보
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @throws JCoException
	 * @throws Exception 
	 */
	public void SP_IF_EMP_KAC() throws JCoException, Exception ;

	/**
	 * 자격증
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @throws JCoException
	 * @throws Exception 
	 */
	public void SP_IF_EMPCERT_KAC() throws JCoException, Exception ;

	/**
	 * 조직정보
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @throws JCoException
	 * @throws Exception 
	 */
	public void SP_IF_DEPT_KAC() throws JCoException, Exception ;

	
	/**
	 * 재활용품 목록
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_IF_RECPTSTOCK_KAC() throws Exception;
	
	/**
	 * Course Master
	 * @author  jung7126
	 * @version $Id:$
	 * @throws Exception 
	 * @since   1.0
	 * 
	 */
	void SP_IF_EDUCRS_KAC() throws Exception;
	
	/**
	 * 개설과목
	 * @author  jung7126
	 * @version $Id:$
	 * @throws Exception 
	 * @since   1.0
	 * 
	 */
	void SP_IF_EDUOPENCRS() throws Exception;
	
	/**
	 * 수강히스토리
	 * @author  jung7126
	 * @version $Id:$
	 * @throws Exception 
	 * @since   1.0
	 * 
	 */
	void SP_IF_EDUUSERHIST() throws Exception;
	
	/**
	 * 교육관리 - 개인별근무표 - 개인별근무표 작성시 매일 근무표에 기재된 오늘 날짜의 근무시간을 현장내의 설비종류 lvl-2 의 데이터만큼 저장함
	 * 해당 데이터를 기반으로 자격증 유지 여부 및 교육훈련배치 내용 작성
	 * @author  user
	 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
	 * @since   1.0
	 *
	 */
	void SP_EDU_MAKE_WORK_EQCTG_TABLE() throws Exception;

	/**
	 * 교육관리 - 개인별근무표 - 개인별근무표 중 현장배치된 work_end_Date가 null or '' 인 데이터의 연간 일정생성
	 * @author  user
	 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_EDU_MAKE_WORK_TABLE_YEAR() throws Exception;

	/**
	 * 교육관리 - 매일 유저별 자격증 유효여부 체크 및 유효여부 N일 경우 재교육 발행 및 자격증 정지
	 * @author  user
	 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_EDU_CHECK_CERT() throws Exception;
	
	/**
	 * Serial Parts Information
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @throws Exception
	 */
	void SP_IF_SERIAL_PARTS() throws Exception;
}
