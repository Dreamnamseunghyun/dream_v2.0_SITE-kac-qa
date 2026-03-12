package enhance.kac.edu.yearplan.service;

import common.bean.User;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetDetailDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetListDTO;

/**
 * 교육훈련계획 리스트 - 상세 service
 * 
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 */
public interface EduYearPlanTargetDetailService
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
    public EduYearPlanTargetDetailDTO findDetail(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetListDTO eduYearPlanTargetListDTO, User loginUser)throws Exception;
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduYearPlanTargetDetailDTO
     * @param eduYearPlanCommonDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(EduYearPlanTargetDetailDTO eduYearPlanTargetDetailDTO,EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduYearPlanTargetDetailDTO
     * @param eduYearPlanCommonDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int updateDetail(EduYearPlanTargetDetailDTO eduYearPlanTargetDetailDTO, EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser) throws Exception;
}
