package enhance.kac.edu.hist.service.spring;

import java.util.List;

import common.bean.User;

import enhance.kac.edu.hist.dao.EduHistUsrcertHistListDAO;
import enhance.kac.edu.hist.dto.EduHistUsrcertHistListDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.service.EduHistUsrcertHistListService;

/**
 * 자격 발급이력 목록 serviceimpl
 * @author kim21017
 * @version $Id: EduHistUsrcertHistListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="eduHistUsrcertHistListServiceTarget"
 * @spring.txbn id="eduHistUsrcertHistListService"
 * @spring.property name="eduHistUsrcertHistListDAO" ref="eduHistUsrcertHistListDAO"
 */
public class EduHistUsrcertHistListServiceImpl implements EduHistUsrcertHistListService
{
    private EduHistUsrcertHistListDAO eduHistUsrcertHistListDAO = null;

    public EduHistUsrcertHistListDAO getEduHistUsrcertHistListDAO() {
		return eduHistUsrcertHistListDAO;
	}
	public void setEduHistUsrcertHistListDAO(EduHistUsrcertHistListDAO eduHistUsrcertHistListDAO) {
		this.eduHistUsrcertHistListDAO = eduHistUsrcertHistListDAO;
	}
	
	public List findList(EduHistCommonDTO eduHistCommonDTO, EduHistUsrcertHistListDTO eduHistUsrcertHistListDTO, User user)
    {      
        return eduHistUsrcertHistListDAO.findList(eduHistCommonDTO, eduHistUsrcertHistListDTO, user);
    }
}

