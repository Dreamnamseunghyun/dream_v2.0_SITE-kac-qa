package dream.work.list.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.pers.appreq.dto.AppReqDetailDTO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.MaWoResultMstrDetailDTO;
import dream.work.list.dto.MaWoResultPmCalDTO;
import enhance.ottogi.mawo.woresult.dto.MaWoResultFailDetailDTO;

/**
 * 작업결과 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 */
public interface MaWoResultMstrDetailDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public MaWoResultMstrDetailDTO findDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO);
    
    /**
     * detail fail find
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public MaWoResultFailDetailDTO findFailDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO);
    
    /**
     * detail calib find
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public MaWoResultPmCalDTO findCalDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int insertDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int updateDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultFailDetailDTO
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public int updateFailDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, MaWoResultFailDetailDTO maWoResultFailDetailDTO);
    
    /**
     * detail calib update
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultPmCalDTO
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public int updateCalDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, MaWoResultPmCalDTO maWoResultPmCalDTO);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int completeDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    public int create4wp(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * update pm sched
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int updatePmSched(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    public int createPMPointHistory(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * create point data
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int createPoint(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * 부품수리 자재데이터 생성
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int insertPtRepair(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * 출고이력 데이터 생성
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int insertPtIssHist(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * 정상출고내역 데이터 생성
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @param ptisslistId 
     * @param wopartId 
     * @return
     */
    public int insertPtIssList(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, String wopartId, String ptisslistId);
    /**
     * 정상출고재활용 데이터 생성
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @param ptisslistId 
     * @param wopartId 
     * @return
     */
    public int insertPtIssRecList(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, String wopartId, String ptisslistId);
    
    public int createPtRepairList(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * WOPART 최신단가(TAPARTS)로 수정 및 사용수량과 창고확인
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int updatePrice(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * 부품수리 아이디 업데이트
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int updatePtRepairId(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * 설비구성자재 수정
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int updateEqPart(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * 이상점검 조치결과 업데이트
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public int updateBdPoint(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    public int updateNgBdPoint(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * SP_PT_OUTSTOCK 스케쥴러 실행할 때 쓰이는 id 얻기
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public String[] getPtIssListIds(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * SP_PT_OUTSTOCK 스케쥴러 실행
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @param id
     * @return
     */
    public int execSP_PT_OUTSTOCK(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, String id);

    /**
     * 리포트 바디
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * 리포트 작업자
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoCraftDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * 리포트 투입부품
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoPartDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);

    /**
     * 리포트 검사항목
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoPointDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * 리포트 작업설비항목
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoEqDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);

    /**
     * 리포트 필수검사항목
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoStPointDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * 교정 리포트 바디
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findPmGnlReportWoDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * 교정 리포트 바디(압력계)
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findPmPrsReportWoDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * 교정 리포트 바디(저울)
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findPmSclReportWoDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * 교정 리포트 표준기
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoCalibStdEqDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * 교정 리포트 측정데이터
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoCalibGnlValueDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    /**
     * 교정 리포트(저울) 측정데이터
     * @author ghlee
     * @version $Id:$
     * @since   1.0
     * 
     * @param maEqMstrDetailDTO
     * @return
     */
    public List findReportWoCalibSclValueDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    
    public String checkPoint(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO,User user);
    
    /**
	 * Find WcodeID
	 * @param maWoResultMstrCommonDTO
	 * @return
	 */
	public String findWcodeId(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO); 
	
	public String findPmId(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
	
	public int updateLastSchDate(String pmId, String actDate);

	/**
	 * 순환부품 (Serial 자재 고장수리 테이블 데이터 생성
	 * @param maWoResultMstrDetailDTO
	 * @return 
	 */
	public int createSerialPtRepairList(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);

	public void updateInEquip(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);

	public void updateOutEquip(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);

	public List findWopartList(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);

	public void insertPtissSerialList(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, String wopartId,
			String ptisslistId);

	public int findSerialCount(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);

	public int checkIsSerialPart(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);

	public void updatePequip(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);

	public void insertEqhistory(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);

	/**
	 * 상태 업데이트
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param maWoResultMstrDetailDTO
	 */
	public void updateStatus(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
	
	public int recCount(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO,String wopartId);

	/**
	 * 시리얼 자재중 재활용 자재를 재활용출고 테이블에 입력
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param maWoResultMstrDetailDTO
	 * @param wopartId
	 * @param ptisslistId
	 */
	public void insertSerialRecPtIss(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, String wopartId,
			String ptisslistId);
	
	
	/**
	 * 부착된 Serial Parts의 5년후 탈거 W/O 생성
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param maWoResultMstrDetailDTO
	 * @return
	 */
	public int create5YearsWo(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
	
    
	/**
	 * 작업관리 결재관련 상태변경
	 * @author  js.lee
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param appReqDetailDTO
	 * @return
	 */
    public int setStatus(AppReqDetailDTO appReqDetailDTO);
    
	/**
     * 작업완료를 제외한 작업 Id 조회
     * @author  nhkim8548
     * @version $Id:$
	 * @param   user 
     * @since   1.0
     * 
     * @return
     */
    public String[] findWkorIds();
    
    /**
     * 시설 Id 조회
     * @author  nhkim8548
     * @version $Id:$
     * @param   user 
     * @since   1.0
     * 
     * @return
     */
    public String[] findMailLocUserMailList(String wkorId);
    
    /**
     * 메일 제목(시설명 + 교체작업 + 사용부품), 메일 발송자 no 조회
     * @author  nhkim8548
     * @version $Id:$
     * @param   user 
     * @since   1.0
     * 
     * @return
     */
    public List findTitleSender(String wkorId);
    
    /**
     * 시설 Id 조회
     * @author  nhkim8548
     * @version $Id:$
     * @param   user 
     * @since   1.0
     * 
     * @return
     */
    public List selectMaWoResultMstrDetail(String wkorId);
    
    /**
     * 결재완료 시 WorkOrder 조회
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param wkorId
     * @param compNo
     * @return
     */
    public MaWoResultMstrDetailDTO findApprWorkOrder(String wkorId);
    
    /**
     * 결재완료 시 WorkOrder cal조회
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public MaWoResultPmCalDTO findApprWorkOrderCal(String wkorId);
    
    public int cancelCompleteDetailPoint(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, User user);
}