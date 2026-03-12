package enhance.kac.edu.trplan.job.service.spring;

import common.bean.User;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobSchedPlanDetailDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanListDTO;
import enhance.kac.edu.trplan.job.service.EduTrplanJobSchedPlanDetailService;

/**
 * 직무교육훈련 교과목
 * @author kim21017
 * @version $Id: EduTrplanJobSchedPlanDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="eduTrplanJobSchedPlanDetailServiceTarget"
 * @spring.txbn id="eduTrplanJobSchedPlanDetailService"
 * @spring.property name="eduTrplanJobSchedPlanDetailDAO" ref="eduTrplanJobSchedPlanDetailDAO"
 */
public class EduTrplanJobSchedPlanDetailServiceImpl implements EduTrplanJobSchedPlanDetailService
{
    private EduTrplanJobSchedPlanDetailDAO eduTrplanJobSchedPlanDetailDAO = null;
    
    public EduTrplanJobSchedPlanDetailDAO getEduTrplanJobSchedPlanDetailDAO() 
    {
		return eduTrplanJobSchedPlanDetailDAO;
	}

	public void setEduTrplanJobSchedPlanDetailDAO(EduTrplanJobSchedPlanDetailDAO eduTrplanJobSchedPlanDetailDAO) 
	{
		this.eduTrplanJobSchedPlanDetailDAO = eduTrplanJobSchedPlanDetailDAO;
	}

    public EduTrplanJobSchedPlanDetailDTO findDetail(EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO, User user)
    {
        return eduTrplanJobSchedPlanDetailDAO.findDetail(eduTrplanJobSchedPlanListDTO, user);
    }

    public int updateDetail(EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO, User user)
    {
        return eduTrplanJobSchedPlanDetailDAO.updateDetail(eduTrplanJobSchedPlanDetailDTO, user);
    }
    
    public int insertDetail(EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO, User user)
    {
        return eduTrplanJobSchedPlanDetailDAO.insertDetail( eduTrplanJobSchedPlanDetailDTO, user);
    }
}
