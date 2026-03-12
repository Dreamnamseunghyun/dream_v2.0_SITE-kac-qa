package enhance.ottogi.makpi.maptbg.form;

import common.struts.BaseForm;
import enhance.ottogi.makpi.maptbg.dto.MaPtBgListDTO;

/**
 * FORM
 * @author  kim21017
 * @version $Id: MaPtBgListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maPtBgListForm"
 */
public class MaPtBgListForm extends BaseForm
{    
    private MaPtBgListDTO maPtBgListDTO = new MaPtBgListDTO();

	public MaPtBgListDTO getMaPtBgListDTO() {
		return maPtBgListDTO;
	}

	public void setMaPtBgListDTO(MaPtBgListDTO maPtBgListDTO) {
		this.maPtBgListDTO = maPtBgListDTO;
	}

}
