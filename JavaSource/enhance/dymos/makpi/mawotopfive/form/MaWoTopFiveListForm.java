package enhance.dymos.makpi.mawotopfive.form;

import common.struts.BaseForm;
import enhance.dymos.makpi.mawotopfive.dto.MaWoTopFiveCommonDTO;

/**
 * top5 - 목록 form
 * @author  kim21017
 * @version $Id: MaWoTopFiveListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maWoTopFiveListForm"
 */
public class MaWoTopFiveListForm extends BaseForm
{    
    //===============================================================
    /** top5 공통 */
    private MaWoTopFiveCommonDTO maWoTopFiveCommonDTO = new MaWoTopFiveCommonDTO();
    
	public MaWoTopFiveCommonDTO getMaWoTopFiveCommonDTO() {
		return maWoTopFiveCommonDTO;
	}

	public void setMaWoTopFiveCommonDTO(MaWoTopFiveCommonDTO maWoTopFiveCommonDTO) {
		this.maWoTopFiveCommonDTO = maWoTopFiveCommonDTO;
	}
}
