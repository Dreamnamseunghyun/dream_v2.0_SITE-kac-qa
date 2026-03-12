package enhance.kac.edu.treval.job.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobDetailDTO;

/**
 * 직무교육훈련실기  - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduTrevalJobDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduTrevalJobDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduTrevalJobDetailDTO findDetail(EduTrevalJobCommonDTO eduTrevalJobCommonDTo, User user) throws Exception;

    public int insertDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser)throws Exception;
    public int updateDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser) throws Exception;
    public int reExamDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser) throws Exception;
    public int certConfirmDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser) throws Exception;
    public int updateEduUserPlan(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser) throws Exception;

    public int insertUserCert(String eduUsrCertId, EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser) throws Exception;
    public int insertUserCertHist(String eduUsrCertId, EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser) throws Exception;
}
