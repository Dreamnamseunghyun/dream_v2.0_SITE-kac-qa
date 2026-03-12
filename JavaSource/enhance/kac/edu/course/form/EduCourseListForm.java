package enhance.kac.edu.course.form;

import common.struts.BaseForm;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 교육훈련과정- 목록 form
 * @author  hyosung
 * @version $Id: EduCourseListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduCourseListForm"
 */
public class EduCourseListForm extends BaseForm
{    

    /**교육훈련과정 공통 DTO*/
    private EduCourseCommonDTO eduCourseCommonDTO=new EduCourseCommonDTO();

    public EduCourseCommonDTO getEduCourseCommonDTO()
    {
        return eduCourseCommonDTO;
    }

    public void setEduCourseCommonDTO(EduCourseCommonDTO eduCourseCommonDTO)
    {
        this.eduCourseCommonDTO = eduCourseCommonDTO;
    }
    
    
}
