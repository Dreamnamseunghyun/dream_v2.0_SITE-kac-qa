package dream.work.mng.form;

import dream.comm.form.MaFinderAcForm;
import dream.work.mng.dto.LovMnginsListDTO;

/**
 * WrkgrpLOV Form
 * @author  hyosung
 * @version $Id: LovMnginsListForm.java,v 1.0 2016/01/18 09:12:46 hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovMnginsListForm"
 */
public class LovMnginsListForm extends MaFinderAcForm
{
    /** WrkgrpLOV DTO */
    private LovMnginsListDTO lovMnginsListDTO = new LovMnginsListDTO();

    public LovMnginsListDTO getLovMnginsListDTO()
    {
        return lovMnginsListDTO;
    }
    public void setLovMnginsListDTO(LovMnginsListDTO lovMnginsListDTO)
    {
        this.lovMnginsListDTO = lovMnginsListDTO;
    }
}
