package enhance.kac.edu.yearplan.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetListDTO;

/**
 * 교육훈련계획 리스트 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface EduYearPlanTargetListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanCommonDTO
     * @param eduYearPlanTargetListDTO
     * @param loginUser
     * @return List
     */
    public List findStdPointList(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetListDTO eduYearPlanTargetListDTO, User loginUser);
    public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetListDTO eduYearPlanTargetListDTO, User loginUser);
    
    /**
     * 교육훈련계획 삭제
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param id
     * @param loginUser
     * @return
     */
    public int deleteList(String id, User loginUser);
}