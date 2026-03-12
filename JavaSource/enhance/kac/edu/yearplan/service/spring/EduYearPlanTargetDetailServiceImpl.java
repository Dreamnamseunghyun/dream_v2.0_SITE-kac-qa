package enhance.kac.edu.yearplan.service.spring;

import common.bean.User;
import enhance.kac.edu.yearplan.dao.EduYearPlanTargetDetailDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetDetailDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetListDTO;
import enhance.kac.edu.yearplan.service.EduYearPlanTargetDetailService;

/**
 * 교육훈련계획 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="eduYearPlanTargetDetailServiceTarget"
 * @spring.txbn id="eduYearPlanTargetDetailService"
 * @spring.property name="eduYearPlanTargetDetailDAO" ref="eduYearPlanTargetDetailDAO"
 */
public class EduYearPlanTargetDetailServiceImpl implements EduYearPlanTargetDetailService
{
    private EduYearPlanTargetDetailDAO eduYearPlanTargetDetailDAO = null;
    
    public EduYearPlanTargetDetailDAO getEduYearPlanTargetDetailDAO() 
    {
		return eduYearPlanTargetDetailDAO;
	}

	public void setEduYearPlanTargetDetailDAO(EduYearPlanTargetDetailDAO eduYearPlanTargetDetailDAO) 
	{
		this.eduYearPlanTargetDetailDAO = eduYearPlanTargetDetailDAO;
	}

	public EduYearPlanTargetDetailDTO findDetail(EduYearPlanCommonDTO eduYearPlanCommonDTO,EduYearPlanTargetListDTO eduYearPlanTargetListDTO, User loginUser)throws Exception
    {
        return eduYearPlanTargetDetailDAO.findDetail(eduYearPlanCommonDTO, eduYearPlanTargetListDTO, loginUser);
    }
    
	public int insertDetail(EduYearPlanTargetDetailDTO eduYearPlanTargetDetailDTO, EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser) throws Exception
    {        
        return eduYearPlanTargetDetailDAO.insertDetail(eduYearPlanTargetDetailDTO, eduYearPlanCommonDTO, loginUser);
    }
	
	public int updateDetail(EduYearPlanTargetDetailDTO eduYearPlanTargetDetailDTO, EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser) throws Exception
    {        
        return eduYearPlanTargetDetailDAO.updateDetail(eduYearPlanTargetDetailDTO, eduYearPlanCommonDTO, loginUser);
    }
	
}
