package enhance.kac.edu.mng.eqtype.form;

import dream.comm.form.MaFinderAcForm;
import enhance.kac.edu.mng.eqtype.dto.LovEduMngEqTypeListDTO;

/**
 * @author  hyosung
 * @version $Id: LovEduMngEqTypeListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovEduMngEqTypeListForm"
 */
public class LovEduMngEqTypeListForm extends MaFinderAcForm
{    
    private LovEduMngEqTypeListDTO lovEduMngEqTypeListDTO=new LovEduMngEqTypeListDTO();

    public LovEduMngEqTypeListDTO getLovEduMngEqTypeListDTO()
    {
        return lovEduMngEqTypeListDTO;
    }

    public void setLovEduMngEqTypeListDTO(LovEduMngEqTypeListDTO lovEduMngEqTypeListDTO)
    {
        this.lovEduMngEqTypeListDTO = lovEduMngEqTypeListDTO;
    }
}
