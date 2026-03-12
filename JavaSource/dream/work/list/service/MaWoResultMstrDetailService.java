package dream.work.list.service;

import java.util.List;

import common.bean.User;
import dream.pers.appreq.dto.AppReqDetailDTO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.MaWoResultMstrDetailDTO;
import dream.work.list.dto.MaWoResultPmCalDTO;
import dream.work.pm.list.dto.WorkPmiDInsDetailDTO;
import enhance.ottogi.mawo.woresult.dto.MaWoResultFailDetailDTO;

/**
 * 작업결과 - 상세 service
 * 
 * @author kim21017
 * @version $Id: MaWoResultMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 */
public interface MaWoResultMstrDetailService 
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return
     * @throws Exception
     */
    public MaWoResultMstrDetailDTO findDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO)throws Exception;
    /**
     * detail fail find
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return
     * @throws Exception
     */
    public MaWoResultFailDetailDTO findFailDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO)throws Exception;
    /**
     * detail calib find
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return
     * @throws Exception
     */
    public MaWoResultPmCalDTO findCalDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO)throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @param maWoResultMstrCommonDTO 
     * @return
     * @throws Exception
     */
    public int insertDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO) throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) throws Exception;
    /**
     * detail fail update
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @param maWoResultFailDetailDTO
     * @return
     * @throws Exception
     */
    public int updateFailDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO,MaWoResultFailDetailDTO maWoResultFailDetailDTO) throws Exception;
    /**
     * detail calib update
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @param maWoResultPmCalDTO
     * @return
     * @throws Exception
     */
    public int updateCalDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO,MaWoResultPmCalDTO maWoResultPmCalDTO) throws Exception;
    
    /**
     * detail complete
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     * @throws Exception
     */
    public int completeDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, MaWoResultPmCalDTO maWoResultPmCalDTO) throws Exception;
    public int create4wp(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) throws Exception;
    

    
    /**
     * create point data
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     * @throws Exception
     */
    public int createPoint(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) throws Exception;
    /**
     * report
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public List getReportView(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    /**
     * report
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public List getPmGnlReportView(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    /**
     * report
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public List getPmPrsReportView(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    /**
     * report
     * @author kim21017
     * @version $Id: MaWoResultMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @return
     */
    public List getPmSclReportView(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
    /**
     * 점검항목 검사
     * @param maWoResultMstrDetailDTO
     * @param user
     * @return
     */
    public String checkPoint(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO,User user) throws Exception;
	/**
	 * Serial Contn CHeck 
	 * @param maWoResultMstrCommonDTO
	 * @return
	 */
	public int findSerialCount(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
	/**
	 * 상태 업데이트
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param maWoResultMstrDetailDTO
	 */
	public void updateStatus(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO);
	/**
	 * 사용개수=재활용자재
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param maWoResultMstrDetailDTO
	 */
	public int recCount(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO); 
	
	/**
     * 예방점검관리 - 장애/작업 업무 관리 - 작업 관리(수리/교체) 1개월 전 기준으로 메일발송
     * @author  nhkim8548
     * @version $Id:$
     * @since   1.0
     * 
     * @throws Exception
     */
    public void sendWoResultMstrDetailEmail() throws Exception;
    
	
	/**
	 * 작업관리 결재 관련 상태 업데이트
	 * @author  js.lee
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param appReqDetailDTO
	 */
    public void appProcess(AppReqDetailDTO appReqDetailDTO);
    
    /**
     * 확정 취소
     * @param workPmiDInsDetailDTO
     * @param user
     * @return
     */
    public int cancelCompleteDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, User user) throws Exception;
  
}
