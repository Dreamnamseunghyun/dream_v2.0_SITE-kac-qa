package dream.part.iss.wo.form;

import dream.comm.form.MaFinderAcForm;
import dream.part.iss.wo.dto.LovRecPartListDTO;

/**
 * RecPart팝업 Form
 * @author  hyosung
 * @version $Id: LovRecPartListForm.java,v 1.0 2016/01/18 09:12:46 hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovRecPartListForm"
 */
public class LovRecPartListForm extends MaFinderAcForm
{
    /** RecPart팝업 DTO */
    private LovRecPartListDTO lovRecPartListDTO = new LovRecPartListDTO();

    public LovRecPartListDTO getLovRecPartListDTO()
    {
        return lovRecPartListDTO;
    }

    public void setLovRecPartListDTO(LovRecPartListDTO lovRecPartListDTO)
    {
        this.lovRecPartListDTO = lovRecPartListDTO;
    }
    
}
