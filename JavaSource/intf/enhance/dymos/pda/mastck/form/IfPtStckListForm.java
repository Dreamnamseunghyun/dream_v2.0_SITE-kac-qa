package intf.enhance.dymos.pda.mastck.form;

import common.struts.BaseForm;
import intf.enhance.dymos.pda.mastck.dto.IfPtStckCommonDTO;

/**
 * 자재재고 - 목록 form
 * @author  ssong
 * @version $Id: IfPtStckListForm.java,v 1.0 2015/12/01 09:13:09 ssong Exp $
 * @since   1.0
 *
 * @struts.form name="ifPtStckListForm"
 */
public class IfPtStckListForm extends BaseForm
{    
    //===============================================================
    /** 자재재고 공통 */
    private IfPtStckCommonDTO ifPtStckCommonDTO = new IfPtStckCommonDTO();
    
	public IfPtStckCommonDTO getIfPtStckCommonDTO() {
		return ifPtStckCommonDTO;
	}

	public void setIfPtStckCommonDTO(IfPtStckCommonDTO ifPtStckCommonDTO) {
		this.ifPtStckCommonDTO = ifPtStckCommonDTO;
	}
}
