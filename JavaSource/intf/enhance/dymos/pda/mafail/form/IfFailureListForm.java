package intf.enhance.dymos.pda.mafail.form;

import common.struts.BaseForm;
import intf.enhance.dymos.pda.mafail.dto.IfFailureCommonDTO;

/**
 * 고장코드 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="ifFailureListForm"
 */
public class IfFailureListForm extends BaseForm
{    
    //===============================================================
    /** 고장코드 공통 */
    private IfFailureCommonDTO ifFailureCommonDTO = new IfFailureCommonDTO();;

	public IfFailureCommonDTO getIfFailureCommonDTO() 
	{
		return ifFailureCommonDTO;
	}

	public void setIfFailureCommonDTO(IfFailureCommonDTO ifFailureCommonDTO) 
	{
		this.ifFailureCommonDTO = ifFailureCommonDTO;
	}

}
