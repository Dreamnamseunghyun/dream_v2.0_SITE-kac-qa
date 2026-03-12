package enhance.kac.edu.course.form;

import common.struts.BaseForm;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.dto.EduCourseContCommonDTO;
import enhance.kac.edu.course.dto.EduCourseContDetailDTO;

/**
 * 교육훈련과정- 상세 Form
 * @author  hyosung
 * @version $Id: EduCourseContDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduCourseContDetailForm"
 */
public class EduCourseContDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private EduCourseCommonDTO eduCourseCommonDTO=new EduCourseCommonDTO(); 
    //========================================================================
    /** 입교가능 공통 */
    private EduCourseContCommonDTO eduCourseContCommonDTO=new EduCourseContCommonDTO();
    /** 입교가능 상세*/
    private EduCourseContDetailDTO eduCourseContDetailDTO=new EduCourseContDetailDTO();
  //========================================================================
    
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
    public EduCourseContDetailDTO getEduCourseContDetailDTO()
    {
        return eduCourseContDetailDTO;
    }
    public void setEduCourseContDetailDTO(
            EduCourseContDetailDTO eduCourseContDetailDTO)
    {
        this.eduCourseContDetailDTO = eduCourseContDetailDTO;
    }
    
    
}
