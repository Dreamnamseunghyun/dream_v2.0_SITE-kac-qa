package dream.radio.intr.form;

import common.struts.BaseForm;
import dream.radio.intr.dto.RadioIntrCommonDTO;

/**
 * 목록 form
 * @author  kim21017
 * @version $Id: RadioIntrListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="radioIntrListForm"
 */
public class RadioIntrListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private RadioIntrCommonDTO radioIntrCommonDTO = new RadioIntrCommonDTO();
    
	public RadioIntrCommonDTO getRadioIntrCommonDTO() {
		return radioIntrCommonDTO;
	}
	public void setRadioIntrCommonDTO(RadioIntrCommonDTO radioIntrCommonDTO) {
		this.radioIntrCommonDTO = radioIntrCommonDTO;
	}
}
