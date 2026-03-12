package enhance.kac.bd.mng.form;

import common.struts.BaseForm;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.dto.KacBdDetailDTO;
import enhance.kac.bd.mng.dto.KacBdEquipDetailDTO;

/**
 * 예방설비 
 * @author  kim21017
 * @version $Id: KacBdEquipDetailForm.java,v 1.0 2015/12/04 09:09:54 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="kacBdEquipDetailForm"
 */
public class KacBdEquipDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private KacBdCommonDTO kacBdCommonDTO = new KacBdCommonDTO();
    private KacBdDetailDTO kacBdDetailDTO = new KacBdDetailDTO();
	/** 사용자재 투입자재 상세 DTO  */
    private KacBdEquipDetailDTO kacBdEquipDetailDTO = new KacBdEquipDetailDTO();

	public KacBdDetailDTO getKacBdDetailDTO() {
		return kacBdDetailDTO;
	}
	public void setKacBdDetailDTO(KacBdDetailDTO kacBdDetailDTO) {
		this.kacBdDetailDTO = kacBdDetailDTO;
	}
	public KacBdEquipDetailDTO getKacBdEquipDetailDTO() {
		return kacBdEquipDetailDTO;
	}
	public void setKacBdEquipDetailDTO(KacBdEquipDetailDTO kacBdEquipDetailDTO) {
		this.kacBdEquipDetailDTO = kacBdEquipDetailDTO;
	}
	public KacBdCommonDTO getKacBdCommonDTO() {
		return kacBdCommonDTO;
	}
	public void setKacBdCommonDTO(KacBdCommonDTO kacBdCommonDTO) {
		this.kacBdCommonDTO = kacBdCommonDTO;
	}
}
