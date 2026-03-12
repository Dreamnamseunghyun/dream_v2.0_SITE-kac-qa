package enhance.kac.edu.course.form;

import common.struts.BaseForm;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.dto.EduCourseContCommonDTO;

/**
 * 교육훈련과정- 교과목- 목록 form
 * @author  hyosung
 * @version $Id: EduCourseListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduCourseContListForm"
 */
public class EduCourseContListForm extends BaseForm
{    

    /**교육훈련과정 공통 DTO*/
    private EduCourseCommonDTO eduCourseCommonDTO=new EduCourseCommonDTO();
    /** 교육훈련과정 교과목가능DTO*/
    private EduCourseContCommonDTO eduCourseContCommonDTO=new EduCourseContCommonDTO();
    public EduCourseCommonDTO getEduCourseCommonDTO()
    {
        return eduCourseCommonDTO;
    }
    public void setEduCourseCommonDTO(EduCourseCommonDTO eduCourseCommonDTO)
    {
        this.eduCourseCommonDTO = eduCourseCommonDTO;
    }
    public EduCourseContCommonDTO getEduCourseContCommonDTO()
    {
        return eduCourseContCommonDTO;
    }
    public void setEduCourseContCommonDTO(
            EduCourseContCommonDTO eduCourseContCommonDTO)
    {
        this.eduCourseContCommonDTO = eduCourseContCommonDTO;
    }
   
}
