package enhance.kac.kpi.ins.form;

import common.struts.BaseForm;
import enhance.kac.kpi.ins.dto.KacKpiInsDTO;

/**
 * 성능점검실적
 * @author  ghlee
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="kacKpiInsForm"
 */
public class KacKpiInsForm extends BaseForm
{    
    //===============================================================
	/** 성능점검실적 */
    private KacKpiInsDTO kacKpiInsDTO = new KacKpiInsDTO();

    public KacKpiInsDTO getKacKpiInsDTO()
    {
        return kacKpiInsDTO;
    }

    public void setKacKpiInsDTO(
            KacKpiInsDTO kacKpiInsDTO)
    {
        this.kacKpiInsDTO = kacKpiInsDTO;
    }
}
