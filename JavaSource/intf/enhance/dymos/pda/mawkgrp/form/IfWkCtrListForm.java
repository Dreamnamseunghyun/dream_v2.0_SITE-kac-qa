package intf.enhance.dymos.pda.mawkgrp.form;

import common.struts.BaseForm;
import intf.enhance.dymos.pda.mawkgrp.dto.IfWkCtrCommonDTO;

/**
 * 보전부서 - 목록 form
 * @author
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="ifWkCtrListForm"
 */
public class IfWkCtrListForm extends BaseForm
{
    //===============================================================
    /** 보전부서 공통 */
    private IfWkCtrCommonDTO ifWkCtrCommonDTO = new IfWkCtrCommonDTO();;

	public IfWkCtrCommonDTO getIfWkCtrCommonDTO()
	{
		return ifWkCtrCommonDTO;
	}

	public void setIfWkCtrCommonDTO(IfWkCtrCommonDTO ifDeptCommonDTO)
	{
		this.ifWkCtrCommonDTO = ifWkCtrCommonDTO;
	}

}
