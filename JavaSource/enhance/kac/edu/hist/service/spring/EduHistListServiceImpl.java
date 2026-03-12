package enhance.kac.edu.hist.service.spring;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.hist.dao.EduHistListDAO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.service.EduHistListService;

/**
 * 교육훈련기록 - 목록 serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="eduHistListServiceTarget"
 * @spring.txbn id="eduHistListService"
 * @spring.property name="eduHistListDAO" ref="eduHistListDAO"
 */
public class EduHistListServiceImpl implements EduHistListService
{
    private EduHistListDAO eduHistListDAO = null;

    public EduHistListDAO getEduHistListDAO() 
    {
		return eduHistListDAO;
	}

	public void setEduHistListDAO(EduHistListDAO eduHistListDAO) 
	{
		this.eduHistListDAO = eduHistListDAO;
	}

	public List findList(EduHistCommonDTO eduHistCommonDTO, User user) throws IOException
    {      
        return eduHistListDAO.findList(eduHistCommonDTO, user);
    }
}

