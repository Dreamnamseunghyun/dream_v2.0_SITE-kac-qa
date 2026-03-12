package enhance.kac.edu.yearplan.service.spring;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.yearplan.dao.EduYearPlanCourseListDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCourseCommonDTO;
import enhance.kac.edu.yearplan.service.EduYearPlanCourseListService;

/**
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="eduYearPlanCourseListServiceTarget"
 * @spring.txbn id="eduYearPlanCourseListService"
 * @spring.property name="eduYearPlanCourseListDAO" ref="eduYearPlanCourseListDAO"
 */
public class EduYearPlanCourseListServiceImpl implements EduYearPlanCourseListService
{
    private EduYearPlanCourseListDAO eduYearPlanCourseListDAO = null;

	public EduYearPlanCourseListDAO getEduYearPlanCourseListDAO()
    {
        return eduYearPlanCourseListDAO;
    }

    public void setEduYearPlanCourseListDAO(
            EduYearPlanCourseListDAO eduYearPlanCourseListDAO)
    {
        this.eduYearPlanCourseListDAO = eduYearPlanCourseListDAO;
    }

    public List findList(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanCourseCommonDTO eduYearPlanCourseCommonDTO, User user) throws IOException
    {      
        return eduYearPlanCourseListDAO.findList(eduYearPlanCommonDTO, eduYearPlanCourseCommonDTO, user);
    }

    public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanCourseCommonDTO eduYearPlanCourseCommonDTO, User user) throws IOException
    {
        return eduYearPlanCourseListDAO.findTotalCount(eduYearPlanCommonDTO, eduYearPlanCourseCommonDTO, user);
    }
}
