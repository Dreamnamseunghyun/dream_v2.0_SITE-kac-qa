package enhance.kac.edu.yearplan.form;

import common.struts.BaseForm;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCourseCommonDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduYearPlanCourseListForm"
 */
public class EduYearPlanCourseListForm extends BaseForm
{    
    private EduYearPlanCommonDTO eduYearPlanCommonDTO = new EduYearPlanCommonDTO();
    private EduYearPlanCourseCommonDTO eduYearPlanCourseCommonDTO = new EduYearPlanCourseCommonDTO();
    
    public EduYearPlanCommonDTO getEduYearPlanCommonDTO()
    {
        return eduYearPlanCommonDTO;
    }
    public void setEduYearPlanCommonDTO(EduYearPlanCommonDTO eduYearPlanCommonDTO)
    {
        this.eduYearPlanCommonDTO = eduYearPlanCommonDTO;
    }
    public EduYearPlanCourseCommonDTO getEduYearPlanCourseCommonDTO()
    {
        return eduYearPlanCourseCommonDTO;
    }
    public void setEduYearPlanCourseCommonDTO(
            EduYearPlanCourseCommonDTO eduYearPlanCourseCommonDTO)
    {
        this.eduYearPlanCourseCommonDTO = eduYearPlanCourseCommonDTO;
    }
}
