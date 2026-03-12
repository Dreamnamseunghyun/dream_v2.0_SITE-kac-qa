package enhance.kac.edu.user.service;

import common.bean.User;
import enhance.kac.edu.user.dto.EduUserPlanContCommonDTO;
import enhance.kac.edu.user.dto.EduUserPlanContDetailDTO;

/**
 * 개인별훈련교과목 상세 Service
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduUserPlanContDetailService
{    
    public EduUserPlanContDetailDTO findDetail(EduUserPlanContCommonDTO eduUserPlanContCommonDTO, User user)throws Exception;
   
    public int insertDetail(EduUserPlanContDetailDTO eduUserPlanContDetailDTO, User loginUser) throws Exception;
    public int updateDetail(EduUserPlanContDetailDTO eduUserPlanContDetailDTO, User loginUser) throws Exception;
}
