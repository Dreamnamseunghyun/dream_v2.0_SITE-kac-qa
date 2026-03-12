package enhance.kac.edu.course.form;

import common.struts.BaseForm;
import enhance.kac.edu.course.dto.EduCourseCertiCommonDTO;
import enhance.kac.edu.course.dto.EduCourseCertiDetailDTO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 교육훈련과정-자격증- 상세 Form
 * @author  hyosung
 * @version $Id: EduCourseCertiDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduCourseCertiDetailForm"
 */
public class EduCourseCertiDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private EduCourseCommonDTO eduCourseCommonDTO=new EduCourseCommonDTO(); 
    //========================================================================
    /** 자격증 공통 */
    private EduCourseCertiCommonDTO eduCourseCertiCommonDTO=new EduCourseCertiCommonDTO();
    /** 자격증 상세*/
    private EduCourseCertiDetailDTO eduCourseCertiDetailDTO=new EduCourseCertiDetailDTO();
  //========================================================================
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
    public EduCourseCertiDetailDTO getEduCourseCertiDetailDTO()
    {
        return eduCourseCertiDetailDTO;
    }
    public void setEduCourseCertiDetailDTO(
            EduCourseCertiDetailDTO eduCourseCertiDetailDTO)
    {
        this.eduCourseCertiDetailDTO = eduCourseCertiDetailDTO;
    }
   
    
}
