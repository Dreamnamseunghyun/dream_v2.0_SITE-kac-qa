package enhance.kac.edu.treval.job.service.spring;

import common.bean.User;
import enhance.kac.edu.treval.job.dao.EduTrevalJobDetailDAO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobDetailDTO;
import enhance.kac.edu.treval.job.service.EduTrevalJobDetailService;

/**
 * 직무교육훈련실기 - 상세 serviceimpl 
 * @author  hoysung
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduTrevalJobDetailServiceTarget"
 * @spring.txbn id="eduTrevalJobDetailService"
 * @spring.property name="eduTrevalJobDetailDAO" ref="eduTrevalJobDetailDAO"
 */
public class EduTrevalJobDetailServiceImpl implements EduTrevalJobDetailService
{
    private EduTrevalJobDetailDAO eduTrevalJobDetailDAO=null;
    
    public EduTrevalJobDetailDAO getEduTrevalJobDetailDAO()
    {
        return eduTrevalJobDetailDAO;
    }

    public void setEduTrevalJobDetailDAO(EduTrevalJobDetailDAO eduTrevalJobDetailDAO)
    {
        this.eduTrevalJobDetailDAO = eduTrevalJobDetailDAO;
    }

    @Override
    public EduTrevalJobDetailDTO findDetail(EduTrevalJobCommonDTO eduTrevalJobCommonDTO, User user) throws Exception
    {
        return eduTrevalJobDetailDAO.findDetail(eduTrevalJobCommonDTO, user);
    }

    @Override
    public int insertDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduTrevalJobDetailDAO.insertDetail(eduTrevalJobDetailDTO, loginUser);
    }

    @Override
    public int updateDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduTrevalJobDetailDAO.updateDetail(eduTrevalJobDetailDTO,loginUser);
    }
    
    @Override
    public int reExamDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser)
            throws Exception
    {
        
        return eduTrevalJobDetailDAO.reExamDetail(eduTrevalJobDetailDTO,loginUser);
    }

    @Override
    public int certConfirmDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser)
            throws Exception
    {
        int returnVal = 0;
        returnVal += eduTrevalJobDetailDAO.certConfirmDetail(eduTrevalJobDetailDTO,loginUser);
        returnVal += eduTrevalJobDetailDAO.updateEduUserPlan(eduTrevalJobDetailDTO,loginUser);
        
        String eduUsrCertId = eduTrevalJobDetailDAO.getNextSequence("SQAEDUUSRCERT_ID");
        returnVal += eduTrevalJobDetailDAO.insertUserCert(eduUsrCertId, eduTrevalJobDetailDTO,loginUser);
        returnVal += eduTrevalJobDetailDAO.insertUserCertHist(eduUsrCertId, eduTrevalJobDetailDTO,loginUser);
        
        return returnVal;
    }
}
