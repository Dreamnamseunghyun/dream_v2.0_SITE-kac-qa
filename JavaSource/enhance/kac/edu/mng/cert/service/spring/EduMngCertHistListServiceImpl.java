package enhance.kac.edu.mng.cert.service.spring;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.cert.dao.EduMngCertHistListDAO;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;
import enhance.kac.edu.mng.cert.service.EduMngCertHistListService;

/**
 * 자격증관리 이력 목록
 * @author kim21017
 * @version $Id: EduMngCertHistListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="eduMngCertHistListServiceTarget"
 * @spring.txbn id="eduMngCertHistListService"
 * @spring.property name="eduMngCertHistListDAO" ref="eduMngCertHistListDAO"
 */
public class EduMngCertHistListServiceImpl implements EduMngCertHistListService
{
    private EduMngCertHistListDAO eduMngCertHistListDAO = null;

	public EduMngCertHistListDAO getEduMngCertHistListDAO() {
		return eduMngCertHistListDAO;
	}

	public void setEduMngCertHistListDAO(EduMngCertHistListDAO eduMngCertHistListDAO) {
		this.eduMngCertHistListDAO = eduMngCertHistListDAO;
	}

	public List findList(EduMngCertCommonDTO eduMngCertCommonDTO, User loginUser)
	{      
		return eduMngCertHistListDAO.findList(eduMngCertCommonDTO, loginUser);
	}

    public String findTotalCount(EduMngCertCommonDTO eduMngCertCommonDTO, User user) throws IOException
    {
        return eduMngCertHistListDAO.findTotalCount(eduMngCertCommonDTO, user);
    }

    @Override
    public int deleteList(String[] deleteRows, User loginUser) throws Exception
    {
        int result = 0;
        
        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                result = result + eduMngCertHistListDAO.deleteList(id, loginUser);
            }
        }
        
        return result;
    }
}