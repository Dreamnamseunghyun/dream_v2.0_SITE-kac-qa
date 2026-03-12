package intf.enhance.dymos.pda.madept.form;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.collections.ListUtils;

import common.struts.BaseForm;
import intf.enhance.dymos.pda.madept.dto.IfDeptCommonDTO;

/**
 * 보전부서 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="ifDeptListForm"
 */
public class IfDeptListForm extends BaseForm
{    
    //===============================================================
    /** 보전부서 공통 */
    private IfDeptCommonDTO ifDeptCommonDTO = new IfDeptCommonDTO();;

	public IfDeptCommonDTO getIfDeptCommonDTO() 
	{
		return ifDeptCommonDTO;
	}

	public void setIfDeptCommonDTO(IfDeptCommonDTO ifDeptCommonDTO) 
	{
		this.ifDeptCommonDTO = ifDeptCommonDTO;
	}
	
}
