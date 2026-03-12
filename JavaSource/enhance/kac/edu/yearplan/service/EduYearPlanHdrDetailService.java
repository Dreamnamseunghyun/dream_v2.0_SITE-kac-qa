package enhance.kac.edu.yearplan.service;

import common.bean.User;
import dream.pers.appreq.dto.AppReqDetailDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanHdrDetailDTO;

/**
 * 교육훈련계획 - 상세 service
 * 
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 */
public interface EduYearPlanHdrDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduYearPlanCommonDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public EduYearPlanHdrDetailDTO findDetail(EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser)throws Exception;
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduYearPlanHdrDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduYearPlanHdrDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int updateDetail(EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO, User loginUser) throws Exception;
    /**
     * detail confirm
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduYearPlanHdrDetailDTO
     * @return
     * @throws Exception
     */
    public int confirmDetail(EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO) throws Exception;
    

    /**
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param appReqDetailDTO
     * @return
     */
    public int appProcess(AppReqDetailDTO appReqDetailDTO);
}
