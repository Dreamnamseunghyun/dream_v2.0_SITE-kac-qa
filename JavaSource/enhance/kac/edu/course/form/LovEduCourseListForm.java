package enhance.kac.edu.course.form;

import dream.comm.form.MaFinderAcForm;
import enhance.kac.edu.course.dto.LovEduCourseListDTO;

/**
 * 교육훈련과정- LOV form
 * @author  hyosung
 * @version $Id: LovEduCourseListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovEduCourseListForm"
 */
public class LovEduCourseListForm extends MaFinderAcForm
{    

    /**교육훈련과정 LOV DTO*/
    private LovEduCourseListDTO lovEduCourseListDTO= new LovEduCourseListDTO();

    public LovEduCourseListDTO getLovEduCourseListDTO()
    {
        return lovEduCourseListDTO;
    }

    public void setLovEduCourseListDTO(LovEduCourseListDTO lovEduCourseListDTO)
    {
        this.lovEduCourseListDTO = lovEduCourseListDTO;
    }
    
}
