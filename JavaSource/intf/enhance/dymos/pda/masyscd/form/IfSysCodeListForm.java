package intf.enhance.dymos.pda.masyscd.form;

import common.struts.BaseForm;
import intf.enhance.dymos.pda.masyscd.dto.IfSysCodeCommonDTO;

/**
 * 고장코드 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="ifSysCodeListForm"
 */
public class IfSysCodeListForm extends BaseForm
{    
    //===============================================================
    /** 고장코드 공통 */
    private IfSysCodeCommonDTO ifSysCodeCommonDTO = new IfSysCodeCommonDTO();;

	public IfSysCodeCommonDTO getIfSysCodeCommonDTO() 
	{
		return ifSysCodeCommonDTO;
	}

	public void setIfSysCodeCommonDTO(IfSysCodeCommonDTO ifSysCodeCommonDTO) 
	{
		this.ifSysCodeCommonDTO = ifSysCodeCommonDTO;
	}

}
