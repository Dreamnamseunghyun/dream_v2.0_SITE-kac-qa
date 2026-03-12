package enhance.kac.edu.mng.eqtype.service.spring;

import common.bean.User;
import enhance.kac.edu.mng.eqtype.dao.EduMngEqTypeDetailDAO;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeCommonDTO;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeDetailDTO;
import enhance.kac.edu.mng.eqtype.service.EduMngEqTypeDetailService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduMngEqTypeDetailServiceTarget"
 * @spring.txbn id="eduMngEqTypeDetailService"
 * @spring.property name="eduMngEqTypeDetailDAO" ref="eduMngEqTypeDetailDAO"
 */
public class EduMngEqTypeDetailServiceImpl implements EduMngEqTypeDetailService
{
    private EduMngEqTypeDetailDAO eduMngEqTypeDetailDAO=null;
    
    public EduMngEqTypeDetailDAO getEduMngEqTypeDetailDAO()
    {
        return eduMngEqTypeDetailDAO;
    }

    public void setEduMngEqTypeDetailDAO(EduMngEqTypeDetailDAO eduMngEqTypeDetailDAO)
    {
        this.eduMngEqTypeDetailDAO = eduMngEqTypeDetailDAO;
    }

    public EduMngEqTypeDetailDTO findDetail(EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO, User user) throws Exception
    {
        return eduMngEqTypeDetailDAO.findDetail(eduMngEqTypeCommonDTO, user);
    }

    public int insertDetail(EduMngEqTypeDetailDTO eduMngEqTypeDetailDTO, User loginUser)
            throws Exception
    {
        return eduMngEqTypeDetailDAO.insertDetail(eduMngEqTypeDetailDTO, loginUser);
    }

    public int updateDetail(EduMngEqTypeDetailDTO eduMngEqTypeDetailDTO, User loginUser)
            throws Exception
    {
        return eduMngEqTypeDetailDAO.updateDetail(eduMngEqTypeDetailDTO,loginUser);
    }
}
