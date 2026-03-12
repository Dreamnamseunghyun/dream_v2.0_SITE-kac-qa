package enhance.kac.edu.mng.cert.service.spring;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.cert.dao.EduMngCertListDAO;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;
import enhance.kac.edu.mng.cert.service.EduMngCertListService;

/**
 * 자격증관리 - 목록 serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="eduMngCertListServiceTarget"
 * @spring.txbn id="eduMngCertListService"
 * @spring.property name="eduMngCertListDAO" ref="eduMngCertListDAO"
 */
public class EduMngCertListServiceImpl implements EduMngCertListService
{
    private EduMngCertListDAO eduMngCertListDAO = null;

    public EduMngCertListDAO getEduMngCertListDAO() 
    {
		return eduMngCertListDAO;
	}

	public void setEduMngCertListDAO(EduMngCertListDAO eduMngCertListDAO) 
	{
		this.eduMngCertListDAO = eduMngCertListDAO;
	}

	public List findList(EduMngCertCommonDTO eduMngCertCommonDTO, User user) throws IOException
    {      
        return eduMngCertListDAO.findList(eduMngCertCommonDTO, user);
    }

    public String findTotalCount(EduMngCertCommonDTO eduMngCertCommonDTO, User user) throws IOException
    {
        return eduMngCertListDAO.findTotalCount(eduMngCertCommonDTO, user);
    }
    
	public int deleteList(String[] deleteRows, User loginUser) throws Exception
    {
        int result = 0;
        
        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                result = result + eduMngCertListDAO.deleteList(id, loginUser);
            }
        }
        
        return result;
    }
}

