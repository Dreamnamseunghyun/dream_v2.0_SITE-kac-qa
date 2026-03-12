package intf.enhance.dymos.pda.mauser.form;

import intf.enhance.dymos.pda.mauser.dto.IfLoginCommonDTO;
import common.struts.BaseForm;

/**
 * 작업결과 - 목록 form
 * @author  kim21017
 * @version $Id: IfLoginListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="ifLoginListForm"
 */
public class IfLoginListForm extends BaseForm
{    
    //===============================================================
    /** 작업결과 공통 */
    private IfLoginCommonDTO ifLoginCommonDTO = new IfLoginCommonDTO();

	public IfLoginCommonDTO getIfLoginCommonDTO() {
		return ifLoginCommonDTO;
	}

	public void setIfLoginCommonDTO(IfLoginCommonDTO ifLoginCommonDTO) {
		this.ifLoginCommonDTO = ifLoginCommonDTO;
	}
        
	
}
