package enhance.kac.edu.hist.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.hist.service.EduHistUsrcertListService;
import enhance.kac.edu.hist.dao.EduHistUsrcertListDAO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrcertListDTO;

/**
 * 교육훈련기록 자격 목록
 * @author kim21017
 * @version $Id: EduHistUsrcertListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="eduHistUsrcertListServiceTarget"
 * @spring.txbn id="eduHistUsrcertListService"
 * @spring.property name="eduHistUsrcertListDAO" ref="eduHistUsrcertListDAO"
 */
public class EduHistUsrcertListServiceImpl implements EduHistUsrcertListService
{
    private EduHistUsrcertListDAO eduHistUsrcertListDAO = null;

	public EduHistUsrcertListDAO getEduHistUsrcertListDAO() {
		return eduHistUsrcertListDAO;
	}

	public void setEduHistUsrcertListDAO(EduHistUsrcertListDAO eduHistUsrcertListDAO) {
		this.eduHistUsrcertListDAO = eduHistUsrcertListDAO;
	}

	public List findList(EduHistCommonDTO eduHistCommonDTO, EduHistUsrcertListDTO eduHistUsrcertListDTO, User loginUser)
	{      
		return eduHistUsrcertListDAO.findList(eduHistCommonDTO, eduHistUsrcertListDTO, loginUser);
	}

}