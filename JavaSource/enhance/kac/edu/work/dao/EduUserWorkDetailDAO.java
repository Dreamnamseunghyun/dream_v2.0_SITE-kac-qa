package enhance.kac.edu.work.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;
import enhance.kac.edu.work.dto.EduUserWorkDetailDTO;

/**
 * 개인별근무표 상세 DAO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduUserWorkDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduUserWorkDetailDTO findDetail(EduUserWorkCommonDTO eduUserWorkCommonDTO, User user) throws Exception;
  
    public int insertDetail(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser)throws Exception;
    public int updateDetail(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception;
    public int changeDetail(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception;
    
    public int makeWorkTable(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception;
    public int changeWorkTable(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception;
    public int makeEduPlan(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception;
    public int makeEduEqPlan(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception;

    public int makeEduEqCtg(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception;
    public int deleteNotUsedWorkTable(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception;
    public int deleteNotUsedWorkEqctg(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception;
}
