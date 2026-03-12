package enhance.kac.edu.treval.job.service.spring;

import common.bean.User;
import enhance.kac.edu.treval.job.dao.EduTrevalJobPracDetailDAO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracDetailDTO;
import enhance.kac.edu.treval.job.service.EduTrevalJobPracDetailService;

/**
 * 직무교육훈련실기 - 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduTrevalJobPracDetailServiceTarget"
 * @spring.txbn id="eduTrevalJobPracDetailService"
 * @spring.property name="eduTrevalJobPracDetailDAO" ref="eduTrevalJobPracDetailDAO"
 * 
 */
public class EduTrevalJobPracDetailServiceImpl implements EduTrevalJobPracDetailService
{
    private EduTrevalJobPracDetailDAO eduTrevalJobPracDetailDAO=null;
    
    public EduTrevalJobPracDetailDAO getEduTrevalJobPracDetailDAO()
    {
        return eduTrevalJobPracDetailDAO;
    }

    public void setEduTrevalJobPracDetailDAO(EduTrevalJobPracDetailDAO eduTrevalJobPracDetailDAO)
    {
        this.eduTrevalJobPracDetailDAO = eduTrevalJobPracDetailDAO;
    }

    public EduTrevalJobPracDetailDTO findDetail(EduTrevalJobPracCommonDTO eduTrevalJobPracCommonDTO, User user) throws Exception
    {
        return eduTrevalJobPracDetailDAO.findDetail(eduTrevalJobPracCommonDTO, user);
    }

    public int insertDetail(EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO, User loginUser)
            throws Exception
    {
        int resultVal = 0;
        resultVal += eduTrevalJobPracDetailDAO.insertDetail(eduTrevalJobPracDetailDTO, loginUser);
        resultVal += eduTrevalJobPracDetailDAO.updateJobDetail(eduTrevalJobPracDetailDTO, loginUser);
        return resultVal;
    }

    public int updateDetail(EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO, User loginUser)
            throws Exception
    {
        int resultVal = 0;
        resultVal += eduTrevalJobPracDetailDAO.updateDetail(eduTrevalJobPracDetailDTO,loginUser);
        resultVal += eduTrevalJobPracDetailDAO.updateJobDetail(eduTrevalJobPracDetailDTO, loginUser);
        return resultVal;
    }
}
