package enhance.kac.edu.course.form;

import common.struts.BaseForm;
import enhance.kac.edu.course.dto.EduCourseCertiCommonDTO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 교육훈련과정- 자격증-목록 form
 * @author  hyosung
 * @version $Id: EduCourseCertiListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduCourseCertiListForm"
 */
public class EduCourseCertiListForm extends BaseForm
{    

    /**교육훈련과정 공통 DTO*/
    private EduCourseCommonDTO eduCourseCommonDTO=new EduCourseCommonDTO();
    /** 교육훈련과정 자격증DTO*/
    private EduCourseCertiCommonDTO eduCourseCertiCommonDTO=new EduCourseCertiCommonDTO();
    public EduCourseCommonDTO getEduCourseCommonDTO()
    {
        return eduCourseCommonDTO;
    }
    public void setEduCourseCommonDTO(EduCourseCommonDTO eduCourseCommonDTO)
    {
        this.eduCourseCommonDTO = eduCourseCommonDTO;
    }
    public EduCourseCertiCommonDTO getEduCourseCertiCommonDTO()
    {
        return eduCourseCertiCommonDTO;
    }
    public void setEduCourseCertiCommonDTO(
            EduCourseCertiCommonDTO eduCourseCertiCommonDTO)
    {
        this.eduCourseCertiCommonDTO = eduCourseCertiCommonDTO;
    }
    

}
