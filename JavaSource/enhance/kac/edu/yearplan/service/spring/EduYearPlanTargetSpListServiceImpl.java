package enhance.kac.edu.yearplan.service.spring;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.yearplan.dao.EduYearPlanTargetSpListDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetSpListDTO;
import enhance.kac.edu.yearplan.service.EduYearPlanTargetSpListService;

/**
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="eduYearPlanTargetSpListServiceTarget"
 * @spring.txbn id="eduYearPlanTargetSpListService"
 * @spring.property name="eduYearPlanTargetSpListDAO" ref="eduYearPlanTargetSpListDAO"
 */
public class EduYearPlanTargetSpListServiceImpl implements EduYearPlanTargetSpListService
{
    private EduYearPlanTargetSpListDAO eduYearPlanTargetSpListDAO = null;

	public EduYearPlanTargetSpListDAO getEduYearPlanTargetSpListDAO()
    {
        return eduYearPlanTargetSpListDAO;
    }

    public void setEduYearPlanTargetSpListDAO(
            EduYearPlanTargetSpListDAO eduYearPlanTargetSpListDAO)
    {
        this.eduYearPlanTargetSpListDAO = eduYearPlanTargetSpListDAO;
    }

    public List findList(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetSpListDTO eduYearPlanTargetSpListDTO, User user) throws IOException
    {      
        return eduYearPlanTargetSpListDAO.findList(eduYearPlanCommonDTO, eduYearPlanTargetSpListDTO, user);
    }

    public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetSpListDTO eduYearPlanTargetSpListDTO, User user) throws IOException
    {
        return eduYearPlanTargetSpListDAO.findTotalCount(eduYearPlanCommonDTO, eduYearPlanTargetSpListDTO, user);
    }
}
