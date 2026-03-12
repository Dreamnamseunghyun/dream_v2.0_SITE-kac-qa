package intf.enhance.dymos.pda.maeqmstr.form;

import common.struts.BaseForm;
import intf.enhance.dymos.pda.maeqmstr.dto.IfEqMstrCommonDTO;

/**
 * 설비마스터 - 목록 form
 * @author  kim21017
 * @version $Id: IfEqMstrListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="ifEqMstrListForm"
 */
public class IfEqMstrListForm extends BaseForm
{    
    //===============================================================
    /** 설비마스터 공통 */
    private IfEqMstrCommonDTO ifEqMstrCommonDTO = new IfEqMstrCommonDTO();
    
	public IfEqMstrCommonDTO getIfEqMstrCommonDTO() {
		return ifEqMstrCommonDTO;
	}

	public void setIfEqMstrCommonDTO(IfEqMstrCommonDTO ifEqMstrCommonDTO) {
		this.ifEqMstrCommonDTO = ifEqMstrCommonDTO;
	}
}
