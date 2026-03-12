package enhance.kac.edu.course.form;

import dream.comm.form.MaFinderAcForm;
import enhance.kac.edu.course.dto.LovEduCourseTypeListDTO;

/**
 * 교육훈련과정 교육종류 LOV Form
 * @author  hyosung
 * @version $Id: LovEduCourseTypeListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovEduCourseTypeListForm"
 */
public class LovEduCourseTypeListForm extends MaFinderAcForm
{    
    /** 교육훈련과정 교육종류 LOV DTO */
    private LovEduCourseTypeListDTO lovEduCourseTypeListDTO= new LovEduCourseTypeListDTO();

    public LovEduCourseTypeListDTO getLovEduCourseTypeListDTO()
    {
        return lovEduCourseTypeListDTO;
    }

    public void setLovEduCourseTypeListDTO(LovEduCourseTypeListDTO lovEduCourseTypeListDTO)
    {
        this.lovEduCourseTypeListDTO = lovEduCourseTypeListDTO;
    }
}
