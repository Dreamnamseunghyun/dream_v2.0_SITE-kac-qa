package enhance.kac.edu.work.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.work.dto.EduUserWorkDailyCommonDTO;
import enhance.kac.edu.work.dto.EduUserWorkDailyDetailDTO;

/**
 * 개인별근무표일정 상세 DAO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduUserWorkDailyDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduUserWorkDailyDetailDTO findDetail(EduUserWorkDailyCommonDTO eduUserWorkDailyCommonDTO, User user) throws Exception;
  
    public int updateDetail(EduUserWorkDailyDetailDTO eduUserWorkDailyDetailDTO, User loginUser) throws Exception;
    public int updateEqDetail(EduUserWorkDailyDetailDTO eduUserWorkDailyDetailDTO, User loginUser) throws Exception;
}
