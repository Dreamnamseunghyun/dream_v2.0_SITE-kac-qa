package enhance.dymos.malayout.mamold.form;

import common.struts.BaseForm;
import enhance.dymos.malayout.mamold.dto.MaMoldLayoutCommonDTO;

/**
 * 금형 layout form
 * @author  kim21017
 * @version $Id: MaMoldLayoutForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maMoldLayoutForm"
 */
public class MaMoldLayoutForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaMoldLayoutCommonDTO maMoldLayoutCommonDTO = new MaMoldLayoutCommonDTO();

	public MaMoldLayoutCommonDTO getMaMoldLayoutCommonDTO() {
		return maMoldLayoutCommonDTO;
	}

	public void setMaMoldLayoutCommonDTO(MaMoldLayoutCommonDTO maMoldLayoutCommonDTO) {
		this.maMoldLayoutCommonDTO = maMoldLayoutCommonDTO;
	}
    
}
