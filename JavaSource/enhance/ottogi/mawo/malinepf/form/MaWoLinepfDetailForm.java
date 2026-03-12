package enhance.ottogi.mawo.malinepf.form;

import common.struts.BaseForm;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfDetailDTO;

/**
 * 라인가동내역 - 상세 Form
 * @author  kim21017
 * @version $Id: MaWoLinepfDetailForm.java,v 1.0 2015/12/02 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maWoLinepfDetailForm"
 */
public class MaWoLinepfDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private MaWoLinepfCommonDTO maWoLinepfCommonDTO = new MaWoLinepfCommonDTO();
    //========================================================================
    /** 상세 */
    private MaWoLinepfDetailDTO maWoLinepfDetailDTO = new MaWoLinepfDetailDTO();
    
	public MaWoLinepfCommonDTO getMaWoLinepfCommonDTO() {
		return maWoLinepfCommonDTO;
	}

    public void setMaWoLinepfCommonDTO(MaWoLinepfCommonDTO maWoLinepfCommonDTO) {
		this.maWoLinepfCommonDTO = maWoLinepfCommonDTO;
	}

	public MaWoLinepfDetailDTO getMaWoLinepfDetailDTO() {
		return maWoLinepfDetailDTO;
	}

	public void setMaWoLinepfDetailDTO(MaWoLinepfDetailDTO maWoLinepfDetailDTO) {
		this.maWoLinepfDetailDTO = maWoLinepfDetailDTO;
	}
}
