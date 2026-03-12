package enhance.kac.edu.yearplan.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.yearplan.dao.EduYearPlanTargetListDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetListDTO;
import enhance.kac.edu.yearplan.service.EduYearPlanTargetListService;

/**
 * 교육훈련계획 리스트 - 목록 serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="eduYearPlanTargetListServiceTarget"
 * @spring.txbn id="eduYearPlanTargetListService"
 * @spring.property name="eduYearPlanTargetListDAO" ref="eduYearPlanTargetListDAO"
 */
public class EduYearPlanTargetListServiceImpl implements EduYearPlanTargetListService
{
    private EduYearPlanTargetListDAO eduYearPlanTargetListDAO = null;

    public EduYearPlanTargetListDAO getEduYearPlanTargetListDAO() 
    {
		return eduYearPlanTargetListDAO;
	}

	public void setEduYearPlanTargetListDAO(EduYearPlanTargetListDAO eduYearPlanTargetListDAO) 
	{
		this.eduYearPlanTargetListDAO = eduYearPlanTargetListDAO;
	}

	public List findStdPointList(EduYearPlanCommonDTO eduYearPlanCommonDTO,EduYearPlanTargetListDTO eduYearPlanTargetListDTO, User loginUser)
    {      
        return eduYearPlanTargetListDAO.findStdPointList(eduYearPlanCommonDTO,eduYearPlanTargetListDTO, loginUser);
    }

	public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetListDTO eduYearPlanTargetListDTO, User loginUser)
	{
	    return eduYearPlanTargetListDAO.findTotalCount(eduYearPlanCommonDTO, eduYearPlanTargetListDTO, loginUser);
	}
	
	public int deleteList(String[] deleteRows, User loginUser) throws Exception
    {
        int result = 0;
        
        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                result = result + eduYearPlanTargetListDAO.deleteList(id, loginUser);
            }
        }
        
        return result;
    }
}

