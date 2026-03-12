package enhance.ottogi.mawo.malinepf.form;

import common.struts.BaseForm;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;

/**
 * 라인가동내역 - 목록 form
 * @author  kim21017
 * @version $Id: MaWoLinepfListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maWoLinepfListForm"
 */
public class MaWoLinepfListForm extends BaseForm
{    
    //===============================================================
    /**공통 */
    private MaWoLinepfCommonDTO maWoLinepfCommonDTO = new MaWoLinepfCommonDTO();
    
	public MaWoLinepfCommonDTO getMaWoLinepfCommonDTO() {
		return maWoLinepfCommonDTO;
	}

	public void setMaWoLinepfCommonDTO(MaWoLinepfCommonDTO maWoLinepfCommonDTO) {
		this.maWoLinepfCommonDTO = maWoLinepfCommonDTO;
	}
}
