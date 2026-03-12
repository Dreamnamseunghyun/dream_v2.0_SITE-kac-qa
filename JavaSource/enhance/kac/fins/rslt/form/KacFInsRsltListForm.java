package enhance.kac.fins.rslt.form;

import common.struts.BaseForm;
import enhance.kac.fins.rslt.dto.KacFInsRsltCommonDTO;
import enhance.kac.fins.rslt.dto.KacFInsRsltListDTO;

/**
 * 비행검사결과 - 목록 form
 * @author  gnhan
 * @version $Id: KacFInsRsltListForm.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since   1.0
 *
 * @struts.form name="kacFInsRsltListForm"
 */
public class KacFInsRsltListForm extends BaseForm
{    
    private KacFInsRsltCommonDTO kacFInsRsltCommonDTO = new KacFInsRsltCommonDTO();
    
    private KacFInsRsltListDTO kacFInsRsltListDTO = new KacFInsRsltListDTO();
    
    public KacFInsRsltCommonDTO getKacFInsRsltCommonDTO()
    {
        return kacFInsRsltCommonDTO;
    }
    public void setKacFInsRsltCommonDTO(KacFInsRsltCommonDTO kacFInsRsltCommonDTO)
    {
        this.kacFInsRsltCommonDTO = kacFInsRsltCommonDTO;
    }
    public KacFInsRsltListDTO getKacFInsRsltListDTO()
    {
        return kacFInsRsltListDTO;
    }
    public void setKacFInsRsltListDTO(KacFInsRsltListDTO kacFInsRsltListDTO)
    {
        this.kacFInsRsltListDTO = kacFInsRsltListDTO;
    }
}