package intf.enhance.dymos.pda.maworesult.form;

import common.struts.BaseForm;
import intf.enhance.dymos.pda.maworesult.dto.IfWoResultMstrCommonDTO;

/**
 * 작업결과 - 목록 form
 * @author  kim21017
 * @version $Id: IfWoResultMstrListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="ifWoResultMstrListForm"
 */
public class IfWoResultMstrListForm extends BaseForm
{    
    //===============================================================
    /** 작업결과 공통 */
    private IfWoResultMstrCommonDTO ifWoResultMstrCommonDTO = new IfWoResultMstrCommonDTO();
    
	public IfWoResultMstrCommonDTO getIfWoResultMstrCommonDTO() {
		return ifWoResultMstrCommonDTO;
	}

	public void setIfWoResultMstrCommonDTO(IfWoResultMstrCommonDTO ifWoResultMstrCommonDTO) {
		this.ifWoResultMstrCommonDTO = ifWoResultMstrCommonDTO;
	}
}
