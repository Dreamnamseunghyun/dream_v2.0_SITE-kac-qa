package enhance.kac.edu.user.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;
import enhance.kac.edu.user.dto.EduUserPlanDetailDTO;

/**
 * 개인별훈련계획 상세 DAO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduUserPlanDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduUserPlanDetailDTO findDetail(EduUserPlanCommonDTO eduUserPlanCommonDTO, User user) throws Exception;
  
    public int insertDetail(EduUserPlanDetailDTO eduUserPlanDetailDTO, User loginUser)throws Exception;
    public int updateDetail(EduUserPlanDetailDTO eduUserPlanDetailDTO, User loginUser) throws Exception;
    public int eduMDetail(EduUserPlanDetailDTO eduUserPlanDetailDTO, User loginUser) throws Exception;
}
