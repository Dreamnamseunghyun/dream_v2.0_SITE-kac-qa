package enhance.kac.edu.trplan.job.service.spring;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobListDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.service.EduTrplanJobListService;

/**
 * 직무교육훈련 - 목록 serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="eduTrplanJobListServiceTarget"
 * @spring.txbn id="eduTrplanJobListService"
 * @spring.property name="eduTrplanJobListDAO" ref="eduTrplanJobListDAO"
 */
public class EduTrplanJobListServiceImpl implements EduTrplanJobListService
{
    private EduTrplanJobListDAO eduTrplanJobListDAO = null;

    public EduTrplanJobListDAO getEduTrplanJobListDAO() 
    {
		return eduTrplanJobListDAO;
	}

	public void setEduTrplanJobListDAO(EduTrplanJobListDAO eduTrplanJobListDAO) 
	{
		this.eduTrplanJobListDAO = eduTrplanJobListDAO;
	}

	public List findList(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, User user) throws IOException
    {      
        return eduTrplanJobListDAO.findList(eduTrplanJobCommonDTO, user);
    }

    public String findTotalCount(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, User user) throws IOException
    {
        return eduTrplanJobListDAO.findTotalCount(eduTrplanJobCommonDTO, user);
    }
}
