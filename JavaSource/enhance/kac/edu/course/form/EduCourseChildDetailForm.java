package enhance.kac.edu.course.form;

import common.struts.BaseForm;
import enhance.kac.edu.course.dto.EduCourseChildCommonDTO;
import enhance.kac.edu.course.dto.EduCourseChildDetailDTO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 교육훈련과정- 상세 Form
 * @author  hyosung
 * @version $Id: EduCourseChildDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduCourseChildDetailForm"
 */
public class EduCourseChildDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private EduCourseCommonDTO eduCourseCommonDTO=new EduCourseCommonDTO(); 
    //========================================================================
    /** 입교가능 공통 */
    private EduCourseChildCommonDTO eduCourseChildCommonDTO=new EduCourseChildCommonDTO();
    /** 입교가능 상세*/
    private EduCourseChildDetailDTO eduCourseChildDetailDTO=new EduCourseChildDetailDTO();
  //========================================================================
    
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
    public EduCourseChildDetailDTO getEduCourseChildDetailDTO()
    {
        return eduCourseChildDetailDTO;
    }
    public void setEduCourseChildDetailDTO(
            EduCourseChildDetailDTO eduCourseChildDetailDTO)
    {
        this.eduCourseChildDetailDTO = eduCourseChildDetailDTO;
    }
    
    
}
