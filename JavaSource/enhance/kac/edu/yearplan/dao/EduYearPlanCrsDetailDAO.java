package enhance.kac.edu.yearplan.dao;

import common.bean.User;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsDetailDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsListDTO;

/**
 * 교육훈련계획 리스트 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 */
public interface EduYearPlanCrsDetailDAO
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
    public EduYearPlanCrsDetailDTO findDetail(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanCrsListDTO eduYearPlanCrsListDTO, User loginUser);

    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanCrsDetailDTO
     * @return
     */
    public int insertDetail(EduYearPlanCrsDetailDTO eduYearPlanCrsDetailDTO, EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser);
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanCrsDetailDTO
     * @return
     */
    public int updateDetail(EduYearPlanCrsDetailDTO eduYearPlanCrsDetailDTO,EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser);
}