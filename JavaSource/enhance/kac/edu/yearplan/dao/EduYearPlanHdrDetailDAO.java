package enhance.kac.edu.yearplan.dao;

import common.bean.User;
import dream.pers.appreq.dto.AppReqDetailDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanHdrDetailDTO;

/**
 * 교육훈련계획 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 */
public interface EduYearPlanHdrDetailDAO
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
    public EduYearPlanHdrDetailDTO findDetail(EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser);

    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanHdrDetailDTO
     * @return
     */
    public int insertDetail(EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO, User loginUser);
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanHdrDetailDTO
     * @return
     */
    public int updateDetail(EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO, User loginUser);

    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanHdrDetailDTO
     * @return
     */
    public int confirmDetail(EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO);
    
    //결재
    public int appProcess(AppReqDetailDTO appReqDetailDTO);
}