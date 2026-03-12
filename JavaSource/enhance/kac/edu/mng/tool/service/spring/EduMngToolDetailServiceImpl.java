package enhance.kac.edu.mng.tool.service.spring;

import common.bean.User;
import enhance.kac.edu.mng.tool.dao.EduMngToolDetailDAO;
import enhance.kac.edu.mng.tool.dto.EduMngToolCommonDTO;
import enhance.kac.edu.mng.tool.dto.EduMngToolDetailDTO;
import enhance.kac.edu.mng.tool.service.EduMngToolDetailService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduMngToolDetailServiceTarget"
 * @spring.txbn id="eduMngToolDetailService"
 * @spring.property name="eduMngToolDetailDAO" ref="eduMngToolDetailDAO"
 */
public class EduMngToolDetailServiceImpl implements EduMngToolDetailService
{
    private EduMngToolDetailDAO eduMngToolDetailDAO=null;
    
    public EduMngToolDetailDAO getEduMngToolDetailDAO()
    {
        return eduMngToolDetailDAO;
    }

    public void setEduMngToolDetailDAO(EduMngToolDetailDAO eduMngToolDetailDAO)
    {
        this.eduMngToolDetailDAO = eduMngToolDetailDAO;
    }

    public EduMngToolDetailDTO findDetail(EduMngToolCommonDTO eduMngToolCommonDTO, User user) throws Exception
    {
        return eduMngToolDetailDAO.findDetail(eduMngToolCommonDTO, user);
    }

    public int insertDetail(EduMngToolDetailDTO eduMngToolDetailDTO, User loginUser)
            throws Exception
    {
        return eduMngToolDetailDAO.insertDetail(eduMngToolDetailDTO, loginUser);
    }

    public int updateDetail(EduMngToolDetailDTO eduMngToolDetailDTO, User loginUser)
            throws Exception
    {
        return eduMngToolDetailDAO.updateDetail(eduMngToolDetailDTO,loginUser);
    }
}
