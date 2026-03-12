package enhance.kac.edu.user.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.user.dto.EduUserPlanContCommonDTO;
import enhance.kac.edu.user.dto.EduUserPlanContDetailDTO;

/**
 * 개인별훈련교과목 상세 DAO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduUserPlanContDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduUserPlanContDetailDTO findDetail(EduUserPlanContCommonDTO eduUserPlanContCommonDTO, User user) throws Exception;
  
    public int insertDetail(EduUserPlanContDetailDTO eduUserPlanContDetailDTO, User loginUser)throws Exception;
    public int updateDetail(EduUserPlanContDetailDTO eduUserPlanContDetailDTO, User loginUser) throws Exception;
}
