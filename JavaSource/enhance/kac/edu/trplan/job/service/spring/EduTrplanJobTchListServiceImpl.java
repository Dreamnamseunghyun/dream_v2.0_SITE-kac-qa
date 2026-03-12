package enhance.kac.edu.trplan.job.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.trplan.job.service.EduTrplanJobTchListService;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobTchListDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchListDTO;

/**
 * 직무교육훈련 교관 목록
 * @author kim21017
 * @version $Id: EduTrplanJobTchListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="eduTrplanJobTchListServiceTarget"
 * @spring.txbn id="eduTrplanJobTchListService"
 * @spring.property name="eduTrplanJobTchListDAO" ref="eduTrplanJobTchListDAO"
 */
public class EduTrplanJobTchListServiceImpl implements EduTrplanJobTchListService
{
    private EduTrplanJobTchListDAO eduTrplanJobTchListDAO = null;

	public EduTrplanJobTchListDAO getEduTrplanJobTchListDAO()
    {
        return eduTrplanJobTchListDAO;
    }

    public void setEduTrplanJobTchListDAO(
            EduTrplanJobTchListDAO eduTrplanJobTchListDAO)
    {
        this.eduTrplanJobTchListDAO = eduTrplanJobTchListDAO;
    }

    public List findList(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobTchListDTO eduTrplanJobTchListDTO, User loginUser)
    {      
        return eduTrplanJobTchListDAO.findList(eduTrplanJobCommonDTO, eduTrplanJobTchListDTO, loginUser);
    }
    
    public String findTotalCount(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobTchListDTO eduTrplanJobTchListDTO, User loginUser)
    {
        return eduTrplanJobTchListDAO.findTotalCount(eduTrplanJobCommonDTO, eduTrplanJobTchListDTO, loginUser);
    }
	
	public int deleteList(String[] deleteRows, String compNo) throws Exception
	{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
            	result += eduTrplanJobTchListDAO.deleteList(id, compNo);
            }
        
        return result;
    }
}
