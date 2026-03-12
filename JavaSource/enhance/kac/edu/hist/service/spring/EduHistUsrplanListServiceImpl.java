package enhance.kac.edu.hist.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.hist.service.EduHistUsrplanListService;
import enhance.kac.edu.hist.dao.EduHistUsrplanListDAO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrplanListDTO;

/**
 * 교육훈련기록 교육 목록
 * @author kim21017
 * @version $Id: EduHistUsrplanListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="eduHistUsrplanListServiceTarget"
 * @spring.txbn id="eduHistUsrplanListService"
 * @spring.property name="eduHistUsrplanListDAO" ref="eduHistUsrplanListDAO"
 */
public class EduHistUsrplanListServiceImpl implements EduHistUsrplanListService
{
    private EduHistUsrplanListDAO eduHistUsrplanListDAO = null;

    public EduHistUsrplanListDAO getEduHistUsrplanListDAO() {
		return eduHistUsrplanListDAO;
	}

	public void setEduHistUsrplanListDAO(EduHistUsrplanListDAO eduHistUsrplanListDAO) {
		this.eduHistUsrplanListDAO = eduHistUsrplanListDAO;
	}
	
	public List findList(EduHistCommonDTO eduHistCommonDTO, EduHistUsrplanListDTO eduHistUsrplanListDTO, User loginUser)
	{      
		return eduHistUsrplanListDAO.findList(eduHistCommonDTO, eduHistUsrplanListDTO, loginUser);
	}
}

