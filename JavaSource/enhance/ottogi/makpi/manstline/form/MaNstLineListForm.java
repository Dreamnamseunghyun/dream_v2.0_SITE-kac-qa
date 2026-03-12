package enhance.ottogi.makpi.manstline.form;

import common.struts.BaseForm;
import enhance.ottogi.makpi.manstline.dto.MaNstLineListDTO;

/**
 * 무정지현황 FORM
 * @author  kim21017
 * @version $Id: MaNstLineListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maNstLineListForm"
 */
public class MaNstLineListForm extends BaseForm
{    
    private MaNstLineListDTO maNstLineListDTO = new MaNstLineListDTO();

	public MaNstLineListDTO getMaNstLineListDTO() {
		return maNstLineListDTO;
	}

	public void setMaNstLineListDTO(MaNstLineListDTO maNstLineListDTO) {
		this.maNstLineListDTO = maNstLineListDTO;
	}

}
