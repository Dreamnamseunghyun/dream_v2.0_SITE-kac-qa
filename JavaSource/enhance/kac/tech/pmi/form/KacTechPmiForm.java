package enhance.kac.tech.pmi.form;

import common.struts.BaseForm;
import enhance.kac.tech.pmi.dto.KacTechPmiDTO;

/**
 * 성능점검일지 - Form
 * @author  nhkim8548
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="kacTechPmiForm"
 */
public class KacTechPmiForm extends BaseForm
{    
    //===============================================================
	/** 항행안전시설관리 */
    private KacTechPmiDTO kacTechPmiDTO = new KacTechPmiDTO();

    public KacTechPmiDTO getKacTechPmiDTO()
    {
        return kacTechPmiDTO;
    }

    public void setKacTechPmiDTO(
            KacTechPmiDTO kacTechPmiDTO)
    {
        this.kacTechPmiDTO = kacTechPmiDTO;
    }
}
