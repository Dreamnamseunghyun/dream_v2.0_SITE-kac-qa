package enhance.kac.edu.yearplan.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;

/**
 * 교육훈련계획 - 목록 service
 * @author kim21017 
 * @version $Id:  $
 * @since   1.0
 */
public interface EduYearPlanHdrListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id:  $
     * @since   1.0
     * 
     * @param eduYearPlanCommonDTO
     * @param loginUser
     * @return 조회 결과 
     * @throws Exception
     */
    public List findStdPointHdrList(EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser);    
    public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser);
    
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
