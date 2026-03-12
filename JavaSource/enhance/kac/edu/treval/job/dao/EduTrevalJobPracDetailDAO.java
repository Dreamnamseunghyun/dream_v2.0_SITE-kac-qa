package enhance.kac.edu.treval.job.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracDetailDTO;

/**
 * 직무교육훈련실기  - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduTrevalJobPracDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduTrevalJobPracDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduTrevalJobPracDetailDTO findDetail(EduTrevalJobPracCommonDTO eduTrevalJobPracCommonDTo, User user) throws Exception;

    public int insertDetail(EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO, User loginUser)throws Exception;
    public int updateDetail(EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO, User loginUser) throws Exception;
    public int updateJobDetail(EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO, User loginUser) throws Exception;
}
