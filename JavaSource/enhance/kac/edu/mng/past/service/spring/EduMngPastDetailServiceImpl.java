package enhance.kac.edu.mng.past.service.spring;

import common.bean.User;
import enhance.kac.edu.mng.past.dao.EduMngPastDetailDAO;
import enhance.kac.edu.mng.past.dto.EduMngPastCommonDTO;
import enhance.kac.edu.mng.past.dto.EduMngPastDetailDTO;
import enhance.kac.edu.mng.past.service.EduMngPastDetailService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduMngPastDetailServiceTarget"
 * @spring.txbn id="eduMngPastDetailService"
 * @spring.property name="eduMngPastDetailDAO" ref="eduMngPastDetailDAO"
 */
public class EduMngPastDetailServiceImpl implements EduMngPastDetailService
{
    private EduMngPastDetailDAO eduMngPastDetailDAO=null;
    
    public EduMngPastDetailDAO getEduMngPastDetailDAO()
    {
        return eduMngPastDetailDAO;
    }

    public void setEduMngPastDetailDAO(EduMngPastDetailDAO eduMngPastDetailDAO)
    {
        this.eduMngPastDetailDAO = eduMngPastDetailDAO;
    }

    public EduMngPastDetailDTO findDetail(EduMngPastCommonDTO eduMngPastCommonDTO, User user) throws Exception
    {
        return eduMngPastDetailDAO.findDetail(eduMngPastCommonDTO, user);
    }

    public int insertDetail(EduMngPastDetailDTO eduMngPastDetailDTO, User loginUser)
            throws Exception
    {
        return eduMngPastDetailDAO.insertDetail(eduMngPastDetailDTO, loginUser);
    }

    public int updateDetail(EduMngPastDetailDTO eduMngPastDetailDTO, User loginUser)
            throws Exception
    {
        return eduMngPastDetailDAO.updateDetail(eduMngPastDetailDTO,loginUser);
    }
}
