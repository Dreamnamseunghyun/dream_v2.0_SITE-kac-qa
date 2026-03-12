package enhance.kac.fins.rslt.form;

import common.struts.BaseForm;
import enhance.kac.fins.rslt.dto.KacFInsRsltCommonDTO;
import enhance.kac.fins.rslt.dto.KacFInsRsltInputDetailDTO;

/**
 * 비행검사결과입력 - 상세 form
 * @author  gnhan
 * @version $Id: KacFInsRsltInputDetailForm.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since   1.0
 *
 * @struts.form name="kacFInsRsltInputDetailForm"
 */
public class KacFInsRsltInputDetailForm extends BaseForm
{    
    private KacFInsRsltCommonDTO kacFInsRsltCommonDTO = new KacFInsRsltCommonDTO();
    
    private KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO = new KacFInsRsltInputDetailDTO();
    
    public KacFInsRsltCommonDTO getKacFInsRsltCommonDTO()
    {
        return kacFInsRsltCommonDTO;
    }
    public void setKacFInsRsltCommonDTO(KacFInsRsltCommonDTO kacFInsRsltCommonDTO)
    {
        this.kacFInsRsltCommonDTO = kacFInsRsltCommonDTO;
    }
    public KacFInsRsltInputDetailDTO getKacFInsRsltInputDetailDTO()
    {
        return kacFInsRsltInputDetailDTO;
    }
    public void setKacFInsRsltInputDetailDTO(
            KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO)
    {
        this.kacFInsRsltInputDetailDTO = kacFInsRsltInputDetailDTO;
    }
}
