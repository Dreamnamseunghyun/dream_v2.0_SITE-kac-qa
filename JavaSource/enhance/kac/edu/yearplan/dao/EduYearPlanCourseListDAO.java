package enhance.kac.edu.yearplan.dao;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCourseCommonDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface EduYearPlanCourseListDAO
{
    public List findList(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanCourseCommonDTO eduYearPlanCourseCommonDTO, User user) throws IOException;
    public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanCourseCommonDTO eduYearPlanCourseCommonDTO, User user) throws IOException;
}
