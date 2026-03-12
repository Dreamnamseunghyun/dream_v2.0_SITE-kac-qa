package enhance.kac.edu.trplan.job.service.spring;

import common.bean.User;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobSchedDetailDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;
import enhance.kac.edu.trplan.job.service.EduTrplanJobSchedDetailService;

/**
 * 직무교육훈련 교과목
 * @author kim21017
 * @version $Id: EduTrplanJobSchedDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="eduTrplanJobSchedDetailServiceTarget"
 * @spring.txbn id="eduTrplanJobSchedDetailService"
 * @spring.property name="eduTrplanJobSchedDetailDAO" ref="eduTrplanJobSchedDetailDAO"
 */
public class EduTrplanJobSchedDetailServiceImpl implements EduTrplanJobSchedDetailService
{
    private EduTrplanJobSchedDetailDAO eduTrplanJobSchedDetailDAO = null;
    
    public EduTrplanJobSchedDetailDAO getEduTrplanJobSchedDetailDAO() {
		return eduTrplanJobSchedDetailDAO;
	}

	public void setEduTrplanJobSchedDetailDAO(EduTrplanJobSchedDetailDAO eduTrplanJobSchedDetailDAO) {
		this.eduTrplanJobSchedDetailDAO = eduTrplanJobSchedDetailDAO;
	}

	public EduTrplanJobSchedDetailDTO findDetail(EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, User user)throws Exception
    {
        return eduTrplanJobSchedDetailDAO.findDetail(eduTrplanJobSchedListDTO, user);
    }
    
	public int updateDetail(EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO, User user) throws Exception
    {        
        return eduTrplanJobSchedDetailDAO.updateDetail(eduTrplanJobSchedDetailDTO, user);
    }
	public int insertDetail(EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO, User user) throws Exception
    {        
        return eduTrplanJobSchedDetailDAO.insertDetail( eduTrplanJobSchedDetailDTO, user);
    }
	public int completeDetail(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO, User user) throws Exception
	{        
	    int resultVal = 0;
	    resultVal += eduTrplanJobSchedDetailDAO.completeDetail(eduTrplanJobSchedDetailDTO, user);
	    resultVal += eduTrplanJobSchedDetailDAO.checkSpecialDetail(eduTrplanJobCommonDTO, user);
	    return resultVal;
	}
}
