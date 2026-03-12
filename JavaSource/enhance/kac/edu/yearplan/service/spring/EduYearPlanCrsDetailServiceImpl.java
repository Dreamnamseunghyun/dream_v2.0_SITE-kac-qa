package enhance.kac.edu.yearplan.service.spring;

import common.bean.User;
import enhance.kac.edu.yearplan.dao.EduYearPlanCrsDetailDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsDetailDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsListDTO;
import enhance.kac.edu.yearplan.service.EduYearPlanCrsDetailService;

/**
 * 교육훈련계획 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="eduYearPlanCrsDetailServiceTarget"
 * @spring.txbn id="eduYearPlanCrsDetailService"
 * @spring.property name="eduYearPlanCrsDetailDAO" ref="eduYearPlanCrsDetailDAO"
 */
public class EduYearPlanCrsDetailServiceImpl implements EduYearPlanCrsDetailService
{
    private EduYearPlanCrsDetailDAO eduYearPlanCrsDetailDAO = null;
    
    public EduYearPlanCrsDetailDAO getEduYearPlanCrsDetailDAO() 
    {
		return eduYearPlanCrsDetailDAO;
	}

	public void setEduYearPlanCrsDetailDAO(EduYearPlanCrsDetailDAO eduYearPlanCrsDetailDAO) 
	{
		this.eduYearPlanCrsDetailDAO = eduYearPlanCrsDetailDAO;
	}

	public EduYearPlanCrsDetailDTO findDetail(EduYearPlanCommonDTO eduYearPlanCommonDTO,EduYearPlanCrsListDTO eduYearPlanCrsListDTO, User loginUser)throws Exception
    {
        return eduYearPlanCrsDetailDAO.findDetail(eduYearPlanCommonDTO, eduYearPlanCrsListDTO, loginUser);
    }
    
	public int insertDetail(EduYearPlanCrsDetailDTO eduYearPlanCrsDetailDTO, EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser) throws Exception
    {        
        return eduYearPlanCrsDetailDAO.insertDetail(eduYearPlanCrsDetailDTO, eduYearPlanCommonDTO, loginUser);
    }
	
	public int updateDetail(EduYearPlanCrsDetailDTO eduYearPlanCrsDetailDTO, EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser) throws Exception
    {        
        return eduYearPlanCrsDetailDAO.updateDetail(eduYearPlanCrsDetailDTO, eduYearPlanCommonDTO, loginUser);
    }
	
}
