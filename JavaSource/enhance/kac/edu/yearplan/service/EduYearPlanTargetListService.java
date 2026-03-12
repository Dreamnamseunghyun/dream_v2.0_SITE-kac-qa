package enhance.kac.edu.yearplan.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetListDTO;

/**
 * 교육훈련계획 리스트- 목록 service
 * @author kim21017 
 * @version $Id:  $
 * @since   1.0
 */
public interface EduYearPlanTargetListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id:  $
     * @since   1.0
     * 
     * @param eduYearPlanCommonDTO
     * @param eduYearPlanTargetListDTO
     * @param loginUser
     * @return 조회 결과 
     * @throws Exception
     */
    public List findStdPointList(EduYearPlanCommonDTO eduYearPlanCommonDTO,EduYearPlanTargetListDTO eduYearPlanTargetListDTO, User loginUser);    
    public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetListDTO eduYearPlanTargetListDTO, User loginUser);
    
    
    /**
     * delete List
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param deleteRows
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int deleteList(String[] deleteRows, User loginUser) throws Exception;
}
