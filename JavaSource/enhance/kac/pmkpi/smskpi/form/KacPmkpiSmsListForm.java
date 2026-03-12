package enhance.kac.pmkpi.smskpi.form;

import common.struts.BaseForm;
import enhance.kac.pmkpi.smskpi.dto.KacPmkpiSmsCommonDTO;

/**
 * SMSKPI - 목록 form
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="kacPmkpiSmsListForm"
 */
public class KacPmkpiSmsListForm extends BaseForm
{    
    //===============================================================
    /** SMSKPI 공통 */
    private KacPmkpiSmsCommonDTO kacPmkpiSmsCommonDTO = new KacPmkpiSmsCommonDTO();
    
	public KacPmkpiSmsCommonDTO getKacPmkpiSmsCommonDTO() {
	    
		return kacPmkpiSmsCommonDTO;
	}

	public void setKacPmkpiSmsCommonDTO(KacPmkpiSmsCommonDTO kacPmkpiSmsCommonDTO) {
		this.kacPmkpiSmsCommonDTO = kacPmkpiSmsCommonDTO;
	}
}
