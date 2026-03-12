package enhance.kac.edu.course.form;

import common.struts.BaseForm;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.dto.EduCourseDetailDTO;

/**
 * 교육훈련과정- 상세 Form
 * @author  hyosung
 * @version $Id: EduCourseDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduCourseDetailForm"
 */
public class EduCourseDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private EduCourseCommonDTO eduCourseCommonDTO=new EduCourseCommonDTO(); 
    //========================================================================
    /** 상세 */
    private EduCourseDetailDTO eduCourseDetailDTO=new  EduCourseDetailDTO();
    //========================================================================
    public EduCourseCommonDTO getEduCourseCommonDTO()
    {
        return eduCourseCommonDTO;
    }
    public void setEduCourseCommonDTO(EduCourseCommonDTO eduCourseCommonDTO)
    {
        this.eduCourseCommonDTO = eduCourseCommonDTO;
    }
    public EduCourseDetailDTO getEduCourseDetailDTO()
    {
        return eduCourseDetailDTO;
    }
    public void setEduCourseDetailDTO(EduCourseDetailDTO eduCourseDetailDTO)
    {
        this.eduCourseDetailDTO = eduCourseDetailDTO;
    }
   
}
