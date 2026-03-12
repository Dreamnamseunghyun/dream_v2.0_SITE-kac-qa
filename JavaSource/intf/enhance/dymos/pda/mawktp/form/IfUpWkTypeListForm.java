package intf.enhance.dymos.pda.mawktp.form;

import intf.enhance.dymos.pda.mawktp.dto.IfUpWkTypeCommonDTO;
import common.struts.BaseForm;

/**
 * 보전부서 - 목록 form
 * @author
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="ifUpWkTypeListForm"
 */
public class IfUpWkTypeListForm extends BaseForm
{
    //===============================================================
    /** 보전부서 공통 */
    private IfUpWkTypeCommonDTO ifUpWkTypeCommonDTO = new IfUpWkTypeCommonDTO();

	public IfUpWkTypeCommonDTO getIfUpWkTypeCommonDTO() {
		return ifUpWkTypeCommonDTO;
	}

	public void setIfUpWkTypeCommonDTO(IfUpWkTypeCommonDTO ifUpWkTypeCommonDTO) {
		this.ifUpWkTypeCommonDTO = ifUpWkTypeCommonDTO;
	};

	
    

}
