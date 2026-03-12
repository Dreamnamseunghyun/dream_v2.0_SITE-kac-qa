package enhance.kac.edu.hist.service.spring;

import common.bean.User;
import enhance.kac.edu.hist.dao.EduHistUsrplanDetailDAO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrplanDetailDTO;
import enhance.kac.edu.hist.dto.EduHistUsrworkDetailDTO;
import enhance.kac.edu.hist.service.EduHistUsrplanDetailService;

/**
 * 교육훈련기록 교육
 * @author kim21017
 * @version $Id: EduHistUsrplanDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="eduHistUsrplanDetailServiceTarget"
 * @spring.txbn id="eduHistUsrplanDetailService"
 * @spring.property name="eduHistUsrplanDetailDAO" ref="eduHistUsrplanDetailDAO"
 */
public class EduHistUsrplanDetailServiceImpl implements EduHistUsrplanDetailService
{
    private EduHistUsrplanDetailDAO eduHistUsrplanDetailDAO = null;
    
    public EduHistUsrplanDetailDAO getEduHistUsrplanDetailDAO() {
		return eduHistUsrplanDetailDAO;
	}

	public void setEduHistUsrplanDetailDAO(EduHistUsrplanDetailDAO eduHistUsrplanDetailDAO) {
		this.eduHistUsrplanDetailDAO = eduHistUsrplanDetailDAO;
	}

	public EduHistUsrplanDetailDTO findDetail(String eduUsrplanId, User user)throws Exception
    {
        return eduHistUsrplanDetailDAO.findDetail(eduUsrplanId, user);
    }
	
	public int updateDetail(EduHistUsrplanDetailDTO eduHistUsrplanDetailDTO, EduHistCommonDTO eduHistCommonDTO) throws Exception
    {        
        return eduHistUsrplanDetailDAO.updateDetail(eduHistUsrplanDetailDTO, eduHistCommonDTO);
    }
}
