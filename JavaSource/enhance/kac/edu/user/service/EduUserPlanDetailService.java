package enhance.kac.edu.user.service;

import common.bean.User;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;
import enhance.kac.edu.user.dto.EduUserPlanDetailDTO;

/**
 * 개인별훈련계획 상세 Service
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduUserPlanDetailService
{    
    public EduUserPlanDetailDTO findDetail(EduUserPlanCommonDTO eduUserPlanCommonDTO, User user)throws Exception;
   
    public int insertDetail(EduUserPlanDetailDTO eduUserPlanDetailDTO, User loginUser) throws Exception;
    public int updateDetail(EduUserPlanDetailDTO eduUserPlanDetailDTO, User loginUser) throws Exception;
}
