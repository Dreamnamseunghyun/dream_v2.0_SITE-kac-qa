package enhance.kac.fins.rslt.form;

import common.struts.BaseForm;
import enhance.kac.fins.rslt.dto.KacFInsRsltCommonDTO;
import enhance.kac.fins.rslt.dto.KacFInsRsltInputListDTO;

/**
 * 비행검사결과입력 - 목록 form
 * @author  gnhan
 * @version $Id: KacFInsRsltInputListForm.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since   1.0
 *
 * @struts.form name="kacFInsRsltInputListForm"
 */
public class KacFInsRsltInputListForm extends BaseForm
{    
    private KacFInsRsltCommonDTO kacFInsRsltCommonDTO = new KacFInsRsltCommonDTO();
    
    private KacFInsRsltInputListDTO kacFInsRsltInputListDTO = new KacFInsRsltInputListDTO();
    
    public KacFInsRsltCommonDTO getKacFInsRsltCommonDTO()
    {
        return kacFInsRsltCommonDTO;
    }
    public void setKacFInsRsltCommonDTO(KacFInsRsltCommonDTO kacFInsRsltCommonDTO)
    {
        this.kacFInsRsltCommonDTO = kacFInsRsltCommonDTO;
    }
    public KacFInsRsltInputListDTO getKacFInsRsltInputListDTO()
    {
        return kacFInsRsltInputListDTO;
    }
    public void setKacFInsRsltInputListDTO(
            KacFInsRsltInputListDTO kacFInsRsltInputListDTO)
    {
        this.kacFInsRsltInputListDTO = kacFInsRsltInputListDTO;
    }
}
