package enhance.kac.edu.cert.service.spring;

import common.bean.User;
import enhance.kac.edu.cert.dao.EduCertDetailDAO;
import enhance.kac.edu.cert.dto.EduCertCommonDTO;
import enhance.kac.edu.cert.dto.EduCertDetailDTO;
import enhance.kac.edu.cert.service.EduCertDetailService;

/**
 * 자격증마스터 상세 ServiceImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @spring.bean id="eduCertDetailServiceTarget"
 * @spring.txbn id="eduCertDetailService"
 * @spring.property name="eduCertDetailDAO" ref="eduCertDetailDAO"
 */
public class EduCertDetailServiceImpl implements EduCertDetailService
{
    private EduCertDetailDAO eduCertDetailDAO = null;
    
    public EduCertDetailDAO getEduCertDetailDAO()
    {
        return eduCertDetailDAO;
    }

    public void setEduCertDetailDAO(EduCertDetailDAO eduCertDetailDAO)
    {
        this.eduCertDetailDAO = eduCertDetailDAO;
    }

    public EduCertDetailDTO findDetail(EduCertCommonDTO eduCertCommonDTO, User user) throws Exception
    {
        return eduCertDetailDAO.findDetail(eduCertCommonDTO, user);
    }

    public int insertDetail(EduCertDetailDTO eduCertDetailDTO, User loginUser) throws Exception
    {
        return eduCertDetailDAO.insertDetail(eduCertDetailDTO, loginUser);
    }

    public int updateDetail(EduCertDetailDTO eduCertDetailDTO, User loginUser) throws Exception
    {
        return eduCertDetailDAO.updateDetail(eduCertDetailDTO,loginUser);
    }
}
