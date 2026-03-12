package enhance.kac.edu.course.form;

import dream.comm.form.MaFinderAcForm;
import enhance.kac.edu.course.dto.LovEduCourseCertListDTO;

/**
 * 교육훈련과정- 자격증-LOV form
 * @author  hyosung
 * @version $Id: LovEduCourseCertListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovEduCourseCertListForm"
 */
public class LovEduCourseCertListForm extends MaFinderAcForm
{    

    /** 자격증LOV*/
    private LovEduCourseCertListDTO lovEduCourseCertListDTO=new LovEduCourseCertListDTO();

    public LovEduCourseCertListDTO getLovEduCourseCertListDTO()
    {
        return lovEduCourseCertListDTO;
    }

    public void setLovEduCourseCertListDTO(
            LovEduCourseCertListDTO lovEduCourseCertListDTO)
    {
        this.lovEduCourseCertListDTO = lovEduCourseCertListDTO;
    }
    
    
    

}
