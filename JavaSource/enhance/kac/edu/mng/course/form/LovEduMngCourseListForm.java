package enhance.kac.edu.mng.course.form;

import dream.comm.form.MaFinderAcForm;
import enhance.kac.edu.mng.course.dto.LovEduMngCourseListDTO;

/**
 * 교과목관리- LOV form
 * @author  hyosung
 * @version $Id: LovEduMngCourseListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovEduMngCourseListForm"
 */
public class LovEduMngCourseListForm extends MaFinderAcForm
{    
    private LovEduMngCourseListDTO lovEduMngCourseListDTO=new LovEduMngCourseListDTO();

    public LovEduMngCourseListDTO getLovEduMngCourseListDTO()
    {
        return lovEduMngCourseListDTO;
    }

    public void setLovEduMngCourseListDTO(LovEduMngCourseListDTO lovEduMngCourseListDTO)
    {
        this.lovEduMngCourseListDTO = lovEduMngCourseListDTO;
    }
}
