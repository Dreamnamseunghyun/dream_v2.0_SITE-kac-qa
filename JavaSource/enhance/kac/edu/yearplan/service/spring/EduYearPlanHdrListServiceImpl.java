package enhance.kac.edu.yearplan.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.yearplan.dao.EduYearPlanHdrListDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.service.EduYearPlanHdrListService;

/**
 * 교육훈련계획 - 목록 serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="eduYearPlanHdrListServiceTarget"
 * @spring.txbn id="eduYearPlanHdrListService"
 * @spring.property name="eduYearPlanHdrListDAO" ref="eduYearPlanHdrListDAO"
 */
public class EduYearPlanHdrListServiceImpl implements EduYearPlanHdrListService
{
    private EduYearPlanHdrListDAO eduYearPlanHdrListDAO = null;

    public EduYearPlanHdrListDAO getEduYearPlanHdrListDAO() 
    {
		return eduYearPlanHdrListDAO;
	}

	public void setEduYearPlanHdrListDAO(EduYearPlanHdrListDAO eduYearPlanHdrListDAO) 
	{
		this.eduYearPlanHdrListDAO = eduYearPlanHdrListDAO;
	}

	public List findStdPointHdrList(EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser)
    {      
        return eduYearPlanHdrListDAO.findStdPointHdrList(eduYearPlanCommonDTO, loginUser);
    }
	
	public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser)
	{
	    return eduYearPlanHdrListDAO.findTotalCount(eduYearPlanCommonDTO, loginUser);
	}

	public int deleteList(String[] deleteRows, User loginUser) throws Exception
    {
        int result = 0;
        
        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                result = result + eduYearPlanHdrListDAO.deleteList(id, loginUser);
            }
        }
        
        return result;
    }
}

