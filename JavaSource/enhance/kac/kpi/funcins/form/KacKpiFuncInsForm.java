package enhance.kac.kpi.funcins.form;

import common.struts.BaseForm;
import enhance.kac.kpi.funcins.dto.KacKpiFuncInsDTO;

/**
 * 성능확인점검실적
 * @author  ghlee
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="kacKpiFuncInsForm"
 */
public class KacKpiFuncInsForm extends BaseForm
{    
    //===============================================================
	/** 성능확인점검실적 */
    private KacKpiFuncInsDTO kacKpiFuncInsDTO = new KacKpiFuncInsDTO();

    public KacKpiFuncInsDTO getKacKpiFuncInsDTO()
    {
        return kacKpiFuncInsDTO;
    }

    public void setKacKpiFuncInsDTO(
            KacKpiFuncInsDTO kacKpiFuncInsDTO)
    {
        this.kacKpiFuncInsDTO = kacKpiFuncInsDTO;
    }
}
