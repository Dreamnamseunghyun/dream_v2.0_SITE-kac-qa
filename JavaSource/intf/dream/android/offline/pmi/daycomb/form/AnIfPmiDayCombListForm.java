package intf.dream.android.offline.pmi.daycomb.form;

import common.struts.BaseForm;
import intf.dream.android.offline.pmi.daycomb.dto.AnIfPmiDayCombCommonDTO;

/**
 * form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="anIfPmiDayCombListForm"
 */
public class AnIfPmiDayCombListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private AnIfPmiDayCombCommonDTO anIfPmiDayCombCommonDTO = new AnIfPmiDayCombCommonDTO();

	public AnIfPmiDayCombCommonDTO getAnIfPmiDayCombCommonDTO() {
		return anIfPmiDayCombCommonDTO;
	}

	public void setAnIfPmiDayCombCommonDTO(AnIfPmiDayCombCommonDTO anIfPmiDayCombCommonDTO) {
		this.anIfPmiDayCombCommonDTO = anIfPmiDayCombCommonDTO;
	}

    
}
