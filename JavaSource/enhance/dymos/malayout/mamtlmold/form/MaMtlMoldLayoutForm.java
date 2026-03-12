package enhance.dymos.malayout.mamtlmold.form;

import common.struts.BaseForm;
import enhance.dymos.malayout.mamtlmold.dto.MaMtlMoldLayoutCommonDTO;

/**
 * 금형 layout form
 * @author  kim21017
 * @version $Id: MaMtlMoldLayoutForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maMtlMoldLayoutForm"
 */
public class MaMtlMoldLayoutForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaMtlMoldLayoutCommonDTO maMtlMoldLayoutCommonDTO = new MaMtlMoldLayoutCommonDTO();

	public MaMtlMoldLayoutCommonDTO getMaMtlMoldLayoutCommonDTO() {
		return maMtlMoldLayoutCommonDTO;
	}

	public void setMaMtlMoldLayoutCommonDTO(MaMtlMoldLayoutCommonDTO maMtlMoldLayoutCommonDTO) {
		this.maMtlMoldLayoutCommonDTO = maMtlMoldLayoutCommonDTO;
	}
    
}
