package enhance.kac.edu.trplan.job.service.spring;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.trplan.job.service.EduTrplanJobSchedListService;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobSchedListDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;

/**
 * 직무교육훈련 교과목 목록
 * @author kim21017
 * @version $Id: EduTrplanJobSchedListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="eduTrplanJobSchedListServiceTarget"
 * @spring.txbn id="eduTrplanJobSchedListService"
 * @spring.property name="eduTrplanJobSchedListDAO" ref="eduTrplanJobSchedListDAO"
 */
public class EduTrplanJobSchedListServiceImpl implements EduTrplanJobSchedListService
{
    private EduTrplanJobSchedListDAO eduTrplanJobSchedListDAO = null;

	public EduTrplanJobSchedListDAO getEduTrplanJobSchedListDAO() {
		return eduTrplanJobSchedListDAO;
	}

	public void setEduTrplanJobSchedListDAO(EduTrplanJobSchedListDAO eduTrplanJobSchedListDAO) {
		this.eduTrplanJobSchedListDAO = eduTrplanJobSchedListDAO;
	}
	
	public List findList(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, User loginUser)
    {      
        return eduTrplanJobSchedListDAO.findList(eduTrplanJobCommonDTO, eduTrplanJobSchedListDTO, loginUser);
    }
	
	public String findTotalCount(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, User loginUser)
	{
	    return eduTrplanJobSchedListDAO.findTotalCount(eduTrplanJobCommonDTO, eduTrplanJobSchedListDTO, loginUser);
	}
	
	public int deleteList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
            	result += eduTrplanJobSchedListDAO.deleteList(id, compNo);
            }
        
        return result;
    }
}
