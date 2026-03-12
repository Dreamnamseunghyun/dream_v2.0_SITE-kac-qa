package enhance.kac.edu.yearplan.service;

import common.bean.User;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsDetailDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsListDTO;

/**
 * 교육훈련계획 리스트 - 상세 service
 * 
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 */
public interface EduYearPlanCrsDetailService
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
    public EduYearPlanCrsDetailDTO findDetail(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanCrsListDTO eduYearPlanCrsListDTO, User loginUser)throws Exception;
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduYearPlanCrsDetailDTO
     * @param eduYearPlanCommonDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(EduYearPlanCrsDetailDTO eduYearPlanCrsDetailDTO,EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduYearPlanCrsDetailDTO
     * @param eduYearPlanCommonDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int updateDetail(EduYearPlanCrsDetailDTO eduYearPlanCrsDetailDTO, EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser) throws Exception;
}
