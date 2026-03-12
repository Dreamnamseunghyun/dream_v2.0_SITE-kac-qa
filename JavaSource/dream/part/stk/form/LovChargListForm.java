package dream.part.stk.form;

import dream.comm.form.MaFinderAcForm;
import dream.part.stk.dto.LovChargListDTO;

/**
 * 배치번호LOV- LOV form
 * @author  hyosung
 * @version $Id: LovChargListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovChargListForm"
 */
public class LovChargListForm extends MaFinderAcForm
{    

    /**배치번호LOV LOV DTO*/
    private LovChargListDTO lovChargListDTO= new LovChargListDTO();

    public LovChargListDTO getLovChargListDTO()
    {
        return lovChargListDTO;
    }

    public void setLovChargListDTO(LovChargListDTO lovChargListDTO)
    {
        this.lovChargListDTO = lovChargListDTO;
    }
    
}
