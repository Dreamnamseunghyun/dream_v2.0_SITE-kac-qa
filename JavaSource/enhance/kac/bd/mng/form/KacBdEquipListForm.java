package enhance.kac.bd.mng.form;

import common.struts.BaseForm;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.dto.KacBdDetailDTO;

/**
 * 예방설비 
 * @author  kim21017
 * @version $Id: KacBdEquipListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="kacBdEquipListForm"
 */
public class KacBdEquipListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private KacBdCommonDTO kacBdCommonDTO = new KacBdCommonDTO();
    private KacBdDetailDTO kacBdDetailDTO = new KacBdDetailDTO();

	public KacBdDetailDTO getKacBdDetailDTO() {
		return kacBdDetailDTO;
	}

	public void setKacBdDetailDTO(KacBdDetailDTO kacBdDetailDTO) {
		this.kacBdDetailDTO = kacBdDetailDTO;
	}

	public KacBdCommonDTO getKacBdCommonDTO() {
		return kacBdCommonDTO;
	}

	public void setKacBdCommonDTO(KacBdCommonDTO kacBdCommonDTO) {
		this.kacBdCommonDTO = kacBdCommonDTO;
	}
}
