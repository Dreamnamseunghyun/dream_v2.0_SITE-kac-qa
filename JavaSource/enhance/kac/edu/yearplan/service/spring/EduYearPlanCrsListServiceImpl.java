package enhance.kac.edu.yearplan.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.yearplan.dao.EduYearPlanCrsListDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsListDTO;
import enhance.kac.edu.yearplan.service.EduYearPlanCrsListService;

/**
 * 교육훈련계획 리스트 - 목록 serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="eduYearPlanCrsListServiceTarget"
 * @spring.txbn id="eduYearPlanCrsListService"
 * @spring.property name="eduYearPlanCrsListDAO" ref="eduYearPlanCrsListDAO"
 */
public class EduYearPlanCrsListServiceImpl implements EduYearPlanCrsListService
{
    private EduYearPlanCrsListDAO eduYearPlanCrsListDAO = null;

    public EduYearPlanCrsListDAO getEduYearPlanCrsListDAO() 
    {
		return eduYearPlanCrsListDAO;
	}

	public void setEduYearPlanCrsListDAO(EduYearPlanCrsListDAO eduYearPlanCrsListDAO) 
	{
		this.eduYearPlanCrsListDAO = eduYearPlanCrsListDAO;
	}

	public List findStdPointList(EduYearPlanCommonDTO eduYearPlanCommonDTO,EduYearPlanCrsListDTO eduYearPlanCrsListDTO, User loginUser)
    {      
        return eduYearPlanCrsListDAO.findStdPointList(eduYearPlanCommonDTO,eduYearPlanCrsListDTO, loginUser);
    }

	public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanCrsListDTO eduYearPlanCrsListDTO, User loginUser)
	{
	    return eduYearPlanCrsListDAO.findTotalCount(eduYearPlanCommonDTO, eduYearPlanCrsListDTO, loginUser);
	}
	
	public int deleteList(String[] deleteRows, User loginUser) throws Exception
    {
        int result = 0;
        
        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                result = result + eduYearPlanCrsListDAO.deleteList(id, loginUser);
            }
        }
        
        return result;
    }
}

