package enhance.kac.edu.yearplan.dao;

import common.bean.User;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetDetailDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetListDTO;

/**
 * 교육훈련계획 리스트 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 */
public interface EduYearPlanTargetDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param eduYearPlanCommonDTO
     * @param loginUser
     * @return
     */
    public EduYearPlanTargetDetailDTO findDetail(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetListDTO eduYearPlanTargetListDTO, User loginUser);

    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanTargetDetailDTO
     * @return
     */
    public int insertDetail(EduYearPlanTargetDetailDTO eduYearPlanTargetDetailDTO, EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser);
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanTargetDetailDTO
     * @return
     */
    public int updateDetail(EduYearPlanTargetDetailDTO eduYearPlanTargetDetailDTO,EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser);
}