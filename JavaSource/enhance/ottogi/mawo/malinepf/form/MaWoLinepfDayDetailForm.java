package enhance.ottogi.mawo.malinepf.form;

import common.struts.BaseForm;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfDayDetailDTO;

/**
 * 라인작동내역 작업자
 * @author  kim2107
 * @version $Id: MaWoLinepfDayDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="maWoLinepfDayDetailForm"
 */
public class MaWoLinepfDayDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private MaWoLinepfCommonDTO maWoLinepfCommonDTO = new MaWoLinepfCommonDTO();
	/** 상세 DTO  */
    private MaWoLinepfDayDetailDTO maWoLinepfDayDetailDTO = new MaWoLinepfDayDetailDTO();
    
	public MaWoLinepfDayDetailDTO getMaWoLinepfDayDetailDTO() {
		return maWoLinepfDayDetailDTO;
	}
	public void setMaWoLinepfDayDetailDTO(MaWoLinepfDayDetailDTO maWoLinepfDayDetailDTO) {
		this.maWoLinepfDayDetailDTO = maWoLinepfDayDetailDTO;
	}
	public MaWoLinepfCommonDTO getMaWoLinepfCommonDTO() {
		return maWoLinepfCommonDTO;
	}
	public void setMaWoLinepfCommonDTO(MaWoLinepfCommonDTO maWoLinepfCommonDTO) {
		this.maWoLinepfCommonDTO = maWoLinepfCommonDTO;
	}
}
