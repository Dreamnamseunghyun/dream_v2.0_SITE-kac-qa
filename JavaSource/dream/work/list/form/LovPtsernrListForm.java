package dream.work.list.form;

import dream.comm.form.MaFinderAcForm;
import dream.work.list.dto.LovPtsernrListDTO;

/**
 * 투입부품시리얼-LOV form
 * @author  hyosung
 * @version $Id: LovPtsernrListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="lovPtsernrListForm"
 */
public class LovPtsernrListForm extends MaFinderAcForm
{    
    /** LOV*/
    private LovPtsernrListDTO lovPtsernrListDTO=new LovPtsernrListDTO();

    public LovPtsernrListDTO getLovPtsernrListDTO()
    {
        return lovPtsernrListDTO;
    }

    public void setLovPtsernrListDTO(
            LovPtsernrListDTO lovPtsernrListDTO)
    {
        this.lovPtsernrListDTO = lovPtsernrListDTO;
    }
}
