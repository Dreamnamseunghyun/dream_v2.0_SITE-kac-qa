package dream.part.stk.form;

import common.struts.BaseForm;
import dream.part.stk.dto.MaPtStckCommonDTO;

/**
 * 예비품현재고 - 부품세부목록 - 목록 form
 * @author  kim21017
 * @version $Id: MaPtStckChargListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maPtStckChargListForm"
 */
public class MaPtStckChargListForm extends BaseForm
{    
    //===============================================================
    /** 질의 공통 */
    private MaPtStckCommonDTO maPtStckCommonDTO = new MaPtStckCommonDTO();

	public MaPtStckCommonDTO getMaPtStckCommonDTO() {
		return maPtStckCommonDTO;
	}

	public void setMaPtStckCommonDTO(MaPtStckCommonDTO maPtStckCommonDTO) {
		this.maPtStckCommonDTO = maPtStckCommonDTO;
	}
}
