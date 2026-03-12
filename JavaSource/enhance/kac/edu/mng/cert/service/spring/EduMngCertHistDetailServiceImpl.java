package enhance.kac.edu.mng.cert.service.spring;

import common.bean.User;
import enhance.kac.edu.mng.cert.dao.EduMngCertHistDetailDAO;
import enhance.kac.edu.mng.cert.dto.EduMngCertHistDetailDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertHistListDTO;
import enhance.kac.edu.mng.cert.service.EduMngCertHistDetailService;

/**
 * 자격증관리 이력
 * @author kim21017
 * @version $Id: EduMngCertHistDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="eduMngCertHistDetailServiceTarget"
 * @spring.txbn id="eduMngCertHistDetailService"
 * @spring.property name="eduMngCertHistDetailDAO" ref="eduMngCertHistDetailDAO"
 */
public class EduMngCertHistDetailServiceImpl implements EduMngCertHistDetailService
{
    private EduMngCertHistDetailDAO eduMngCertHistDetailDAO = null;
    
    public EduMngCertHistDetailDAO getEduMngCertHistDetailDAO() {
		return eduMngCertHistDetailDAO;
	}

	public void setEduMngCertHistDetailDAO(EduMngCertHistDetailDAO eduMngCertHistDetailDAO) {
		this.eduMngCertHistDetailDAO = eduMngCertHistDetailDAO;
	}

	public EduMngCertHistDetailDTO findDetail(EduMngCertHistListDTO eduMngCertHistListDTO, User user)throws Exception
    {
        return eduMngCertHistDetailDAO.findDetail(eduMngCertHistListDTO, user);
    }

    @Override
    public int update(EduMngCertHistDetailDTO eduMngCertHistDetailDTO, User user) throws Exception 
    {
        int rtnValue = 0;
        
        // 가장 최신의 history는 지울 수 없게? => 일단 구현안함. 필요한 경우 작성할 것.
        
        rtnValue = eduMngCertHistDetailDAO.update(eduMngCertHistDetailDTO, user);
        
        return rtnValue;
    }
}
