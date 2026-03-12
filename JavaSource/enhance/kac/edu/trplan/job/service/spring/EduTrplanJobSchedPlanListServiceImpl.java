package enhance.kac.edu.trplan.job.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.trplan.job.service.EduTrplanJobSchedPlanListService;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobSchedPlanListDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanListDTO;

/**
 * 직무교육훈련 교과목 목록
 * @author kim21017
 * @version $Id: EduTrplanJobSchedPlanListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="eduTrplanJobSchedPlanListServiceTarget"
 * @spring.txbn id="eduTrplanJobSchedPlanListService"
 * @spring.property name="eduTrplanJobSchedPlanListDAO" ref="eduTrplanJobSchedPlanListDAO"
 */
public class EduTrplanJobSchedPlanListServiceImpl implements EduTrplanJobSchedPlanListService
{
    private EduTrplanJobSchedPlanListDAO eduTrplanJobSchedPlanListDAO = null;
    
	public EduTrplanJobSchedPlanListDAO getEduTrplanJobSchedPlanListDAO()
    {
        return eduTrplanJobSchedPlanListDAO;
    }

    public void setEduTrplanJobSchedPlanListDAO(
            EduTrplanJobSchedPlanListDAO eduTrplanJobSchedPlanListDAO)
    {
        this.eduTrplanJobSchedPlanListDAO = eduTrplanJobSchedPlanListDAO;
    }

    public List findList(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO, User loginUser)
    {
        return eduTrplanJobSchedPlanListDAO.findList(eduTrplanJobCommonDTO, eduTrplanJobSchedListDTO, eduTrplanJobSchedPlanListDTO, loginUser);
    }
    
    public String findTotalCount(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO, User loginUser)
    {
        return eduTrplanJobSchedPlanListDAO.findTotalCount(eduTrplanJobCommonDTO, eduTrplanJobSchedListDTO, eduTrplanJobSchedPlanListDTO, loginUser);
    }
    
    public int deleteList(String[] deleteRows, String compNo) throws Exception
    {
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + eduTrplanJobSchedPlanListDAO.deleteList(id, compNo);
            }
        
        return result;
    }
}

