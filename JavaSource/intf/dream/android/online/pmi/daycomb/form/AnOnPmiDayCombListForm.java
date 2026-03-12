package intf.dream.android.online.pmi.daycomb.form;

import common.struts.BaseForm;
import intf.dream.android.online.pmi.daycomb.dto.AnOnPmiDayCombCommonDTO;

/**
 * form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="anOnPmiDayCombListForm"
 */
public class AnOnPmiDayCombListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private AnOnPmiDayCombCommonDTO anOnPmiDayCombCommonDTO = new AnOnPmiDayCombCommonDTO();

	public AnOnPmiDayCombCommonDTO getAnOnPmiDayCombCommonDTO() {
		return anOnPmiDayCombCommonDTO;
	}

	public void setAnOnPmiDayCombCommonDTO(AnOnPmiDayCombCommonDTO anOnPmiDayCombCommonDTO) {
		this.anOnPmiDayCombCommonDTO = anOnPmiDayCombCommonDTO;
	}

    
}
