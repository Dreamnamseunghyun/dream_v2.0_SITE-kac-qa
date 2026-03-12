package enhance.kac.edu.mng.stopcert.service.spring;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.stopcert.dao.EduMngStopCertListDAO;
import enhance.kac.edu.mng.stopcert.dto.EduMngStopCertCommonDTO;
import enhance.kac.edu.mng.stopcert.service.EduMngStopCertListService;

/**
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="eduMngStopCertListServiceTarget"
 * @spring.txbn id="eduMngStopCertListService"
 * @spring.property name="eduMngStopCertListDAO" ref="eduMngStopCertListDAO"
 */
public class EduMngStopCertListServiceImpl implements EduMngStopCertListService
{
    private EduMngStopCertListDAO eduMngStopCertListDAO = null;

    public EduMngStopCertListDAO getEduMngStopCertListDAO() 
    {
		return eduMngStopCertListDAO;
	}

	public void setEduMngStopCertListDAO(EduMngStopCertListDAO eduMngStopCertListDAO) 
	{
		this.eduMngStopCertListDAO = eduMngStopCertListDAO;
	}

	public List findList(EduMngStopCertCommonDTO eduMngStopCertCommonDTO, User user) throws IOException
    {      
        return eduMngStopCertListDAO.findList(eduMngStopCertCommonDTO, user);
    }

    public String findTotalCount(EduMngStopCertCommonDTO eduMngStopCertCommonDTO, User user) throws IOException
    {
        return eduMngStopCertListDAO.findTotalCount(eduMngStopCertCommonDTO, user);
    }
}

