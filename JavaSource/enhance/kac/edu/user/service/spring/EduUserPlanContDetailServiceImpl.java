package enhance.kac.edu.user.service.spring;

import common.bean.User;
import enhance.kac.edu.user.dao.EduUserPlanContDetailDAO;
import enhance.kac.edu.user.dto.EduUserPlanContCommonDTO;
import enhance.kac.edu.user.dto.EduUserPlanContDetailDTO;
import enhance.kac.edu.user.service.EduUserPlanContDetailService;

/**
 * 개인별훈련교과목 상세 ServiceImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @spring.bean id="eduUserPlanContDetailServiceTarget"
 * @spring.txbn id="eduUserPlanContDetailService"
 * @spring.property name="eduUserPlanContDetailDAO" ref="eduUserPlanContDetailDAO"
 */
public class EduUserPlanContDetailServiceImpl implements EduUserPlanContDetailService
{
    private EduUserPlanContDetailDAO eduUserPlanContDetailDAO = null;
    
    public EduUserPlanContDetailDAO getEduUserPlanContDetailDAO()
    {
        return eduUserPlanContDetailDAO;
    }

    public void setEduUserPlanContDetailDAO(EduUserPlanContDetailDAO eduUserPlanContDetailDAO)
    {
        this.eduUserPlanContDetailDAO = eduUserPlanContDetailDAO;
    }

    public EduUserPlanContDetailDTO findDetail(EduUserPlanContCommonDTO eduUserPlanContCommonDTO, User user) throws Exception
    {
        return eduUserPlanContDetailDAO.findDetail(eduUserPlanContCommonDTO, user);
    }

    public int insertDetail(EduUserPlanContDetailDTO eduUserPlanContDetailDTO, User loginUser) throws Exception
    {
        return eduUserPlanContDetailDAO.insertDetail(eduUserPlanContDetailDTO, loginUser);
    }

    public int updateDetail(EduUserPlanContDetailDTO eduUserPlanContDetailDTO, User loginUser) throws Exception
    {
        return eduUserPlanContDetailDAO.updateDetail(eduUserPlanContDetailDTO,loginUser);
    }
}
