package enhance.kac.edu.course.form;

import common.struts.BaseForm;
import enhance.kac.edu.course.dto.EduCourseCertiCommonDTO;
import enhance.kac.edu.course.dto.EduCourseCertiDetailDTO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.dto.EduCourseEqCommonDTO;
import enhance.kac.edu.course.dto.EduCourseEqDetailDTO;

/**
 * 교육훈련과정-설비- 상세 Form
 * @author  hyosung
 * @version $Id: EduCourseEqDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduCourseEqDetailForm"
 */
public class EduCourseEqDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private EduCourseCommonDTO eduCourseCommonDTO=new EduCourseCommonDTO(); 
    //========================================================================
    /** 설비 공통 */
    private EduCourseEqCommonDTO eduCourseEqCommonDTO=new EduCourseEqCommonDTO();
    /** 설비 상세*/
    private EduCourseEqDetailDTO eduCourseEqDetailDTO=new EduCourseEqDetailDTO();
  //========================================================================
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
    public EduCourseEqDetailDTO getEduCourseEqDetailDTO()
    {
        return eduCourseEqDetailDTO;
    }
    public void setEduCourseEqDetailDTO(EduCourseEqDetailDTO eduCourseEqDetailDTO)
    {
        this.eduCourseEqDetailDTO = eduCourseEqDetailDTO;
    }
   
    
}
