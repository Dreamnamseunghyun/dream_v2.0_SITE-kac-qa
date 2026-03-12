package enhance.kac.kpi.locinfo.form;

import common.struts.BaseForm;
import enhance.kac.kpi.locinfo.dto.KacLocInfoDTO;

/**
 * 현장개요
 * @author  euna0207
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="kacLocInfoForm"
 */
public class KacLocInfoForm extends BaseForm
{    
    //===============================================================
	/** 항행안전시설관리 */
    private KacLocInfoDTO kacLocInfoDTO = new KacLocInfoDTO();

    public KacLocInfoDTO getKacLocInfoDTO()
    {
        return kacLocInfoDTO;
    }

    public void setKacLocInfoDTO(
            KacLocInfoDTO kacLocInfoDTO)
    {
        this.kacLocInfoDTO = kacLocInfoDTO;
    }
}
