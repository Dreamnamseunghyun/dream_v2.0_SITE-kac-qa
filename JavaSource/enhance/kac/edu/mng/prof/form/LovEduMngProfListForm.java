package enhance.kac.edu.mng.prof.form;

import dream.comm.form.MaFinderAcForm;
import enhance.kac.edu.mng.prof.dto.LovEduMngProfListDTO;

/**
 * 교수관리- LOV form
 * @author  hyosung
 * @version $Id: LovEduMngProfListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovEduMngProfListForm"
 */
public class LovEduMngProfListForm extends MaFinderAcForm
{    
    private LovEduMngProfListDTO lovEduMngProfListDTO=new LovEduMngProfListDTO();

    public LovEduMngProfListDTO getLovEduMngProfListDTO()
    {
        return lovEduMngProfListDTO;
    }

    public void setLovEduMngProfListDTO(LovEduMngProfListDTO lovEduMngProfListDTO)
    {
        this.lovEduMngProfListDTO = lovEduMngProfListDTO;
    }
}
