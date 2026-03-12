package enhance.kac.edu.trplan.job.service.spring;

import common.bean.User;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobTchDetailDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchListDTO;
import enhance.kac.edu.trplan.job.service.EduTrplanJobTchDetailService;

/**
 * 직무교육훈련 교관
 * @author kim21017
 * @version $Id: EduTrplanJobTchDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="eduTrplanJobTchDetailServiceTarget"
 * @spring.txbn id="eduTrplanJobTchDetailService"
 * @spring.property name="eduTrplanJobTchDetailDAO" ref="eduTrplanJobTchDetailDAO"
 */
public class EduTrplanJobTchDetailServiceImpl implements EduTrplanJobTchDetailService
{
    private EduTrplanJobTchDetailDAO eduTrplanJobTchDetailDAO = null;
    
    public EduTrplanJobTchDetailDAO getEduTrplanJobTchDetailDAO() {
		return eduTrplanJobTchDetailDAO;
	}

	public void setEduTrplanJobTchDetailDAO(EduTrplanJobTchDetailDAO eduTrplanJobTchDetailDAO) {
		this.eduTrplanJobTchDetailDAO = eduTrplanJobTchDetailDAO;
	}

	public EduTrplanJobTchDetailDTO findDetail(EduTrplanJobTchListDTO eduTrplanJobTchListDTO, User user)throws Exception
    {
        return eduTrplanJobTchDetailDAO.findDetail(eduTrplanJobTchListDTO, user);
    }
    
	public int updateDetail(EduTrplanJobTchDetailDTO eduTrplanJobTchDetailDTO, User user) throws Exception
    {        
        return eduTrplanJobTchDetailDAO.updateDetail(eduTrplanJobTchDetailDTO, user);
    }
	public int insertDetail(EduTrplanJobTchDetailDTO eduTrplanJobTchDetailDTO, User user) throws Exception
    {        
        return eduTrplanJobTchDetailDAO.insertDetail( eduTrplanJobTchDetailDTO, user);
    }
}
