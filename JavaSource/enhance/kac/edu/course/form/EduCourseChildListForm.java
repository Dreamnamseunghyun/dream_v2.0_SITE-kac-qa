package enhance.kac.edu.course.form;

import common.struts.BaseForm;
import enhance.kac.edu.course.dto.EduCourseChildCommonDTO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 교육훈련과정- 입교가능- 목록 form
 * @author  hyosung
 * @version $Id: EduCourseListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduCourseChildListForm"
 */
public class EduCourseChildListForm extends BaseForm
{    

    /**교육훈련과정 공통 DTO*/
    private EduCourseCommonDTO eduCourseCommonDTO=new EduCourseCommonDTO();
    /** 교육훈련과정 입교가능DTO*/
    private EduCourseChildCommonDTO eduCourseChildCommonDTO=new EduCourseChildCommonDTO();
    
    public EduCourseCommonDTO getEduCourseCommonDTO()
    {
        return eduCourseCommonDTO;
    }

    public void setEduCourseCommonDTO(EduCourseCommonDTO eduCourseCommonDTO)
    {
        this.eduCourseCommonDTO = eduCourseCommonDTO;
    }

    public EduCourseChildCommonDTO getEduCourseChildCommonDTO()
    {
        return eduCourseChildCommonDTO;
    }

    public void setEduCourseChildCommonDTO(
            EduCourseChildCommonDTO eduCourseChildCommonDTO)
    {
        this.eduCourseChildCommonDTO = eduCourseChildCommonDTO;
    }

}
