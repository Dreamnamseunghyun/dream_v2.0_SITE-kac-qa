package intf.enhance.dymos.pda.maemp.form;

import common.struts.BaseForm;
import intf.enhance.dymos.pda.maemp.dto.IfEmpCommonDTO;

/**
 * 사원 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="ifEmpListForm"
 */
public class IfEmpListForm extends BaseForm
{    
    //===============================================================
    /** 사원 공통 */
    private IfEmpCommonDTO ifEmpCommonDTO = new IfEmpCommonDTO();

    public IfEmpCommonDTO getIfEmpCommonDTO() 
	{
		return ifEmpCommonDTO;
	}

	public void setIfEmpCommonDTO(IfEmpCommonDTO ifEmpCommonDTO) 
	{
		this.ifEmpCommonDTO = ifEmpCommonDTO;
	}
}
