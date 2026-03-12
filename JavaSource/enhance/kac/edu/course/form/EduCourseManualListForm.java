package enhance.kac.edu.course.form;

import common.struts.BaseForm;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.dto.EduCourseManualCommonDTO;

/**
 * 교육훈련과정- 교범-목록 form
 * @author  hyosung
 * @version $Id: EduCourseManualListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduCourseManualListForm"
 */
public class EduCourseManualListForm extends BaseForm
{    

    /**교육훈련과정 공통 DTO*/
    private EduCourseCommonDTO eduCourseCommonDTO=new EduCourseCommonDTO();
    /** 교육훈련과정 교범DTO*/
    private EduCourseManualCommonDTO eduCourseManualCommonDTO=new EduCourseManualCommonDTO();
    public EduCourseCommonDTO getEduCourseCommonDTO()
    {
        return eduCourseCommonDTO;
    }
    public void setEduCourseCommonDTO(EduCourseCommonDTO eduCourseCommonDTO)
    {
        this.eduCourseCommonDTO = eduCourseCommonDTO;
    }
    public EduCourseManualCommonDTO getEduCourseManualCommonDTO()
    {
        return eduCourseManualCommonDTO;
    }
    public void setEduCourseManualCommonDTO(
            EduCourseManualCommonDTO eduCourseManualCommonDTO)
    {
        this.eduCourseManualCommonDTO = eduCourseManualCommonDTO;
    }
 
}
