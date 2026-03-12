package intf.enhance.dymos.pda.mawh.form;

import common.struts.BaseForm;
import intf.enhance.dymos.pda.mawh.dto.IfPtWhCommonDTO;

/**
 * 자재재고 - 목록 form
 * @author  ssong
 * @version $Id: IfPtWhListForm.java,v 1.0 2015/12/01 09:13:09 ssong Exp $
 * @since   1.0
 *
 * @struts.form name="ifPtWhListForm"
 */
public class IfPtWhListForm extends BaseForm
{    
    //===============================================================
    /** 자재재고 공통 */
    private IfPtWhCommonDTO ifPtWhCommonDTO = new IfPtWhCommonDTO();
    
	public IfPtWhCommonDTO getIfPtWhCommonDTO() {
		return ifPtWhCommonDTO;
	}

	public void setIfPtWhCommonDTO(IfPtWhCommonDTO ifPtWhCommonDTO) {
		this.ifPtWhCommonDTO = ifPtWhCommonDTO;
	}
}
