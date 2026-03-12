package enhance.kac.edu.course.form;

import common.struts.BaseForm;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.dto.EduCourseEqCommonDTO;

/**
 * 교육훈련과정- 설비-목록 form
 * @author  hyosung
 * @version $Id: EduCourseEqListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduCourseEqListForm"
 */
public class EduCourseEqListForm extends BaseForm
{    

    /**교육훈련과정 공통 DTO*/
    private EduCourseCommonDTO eduCourseCommonDTO=new EduCourseCommonDTO();
    /** 교육훈련과정 설비DTO*/
    private EduCourseEqCommonDTO eduCourseEqCommonDTO=new EduCourseEqCommonDTO();
    public EduCourseCommonDTO getEduCourseCommonDTO()
    {
        return eduCourseCommonDTO;
    }
    public void setEduCourseCommonDTO(EduCourseCommonDTO eduCourseCommonDTO)
    {
        this.eduCourseCommonDTO = eduCourseCommonDTO;
    }
    public EduCourseEqCommonDTO getEduCourseEqCommonDTO()
    {
        return eduCourseEqCommonDTO;
    }
    public void setEduCourseEqCommonDTO(EduCourseEqCommonDTO eduCourseEqCommonDTO)
    {
        this.eduCourseEqCommonDTO = eduCourseEqCommonDTO;
    }
  

}
