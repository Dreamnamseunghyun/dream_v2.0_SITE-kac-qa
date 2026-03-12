package intf.enhance.dymos.erp.mapt.mapo.form;

import common.struts.BaseForm;
import intf.enhance.dymos.erp.mapt.mapo.dto.MaIfPtPoCommonDTO;

/**
 * 구매청구 Interface - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maIfPtPoListForm"
 */
public class MaIfPtPoListForm extends BaseForm
{    
    //===============================================================
    private MaIfPtPoCommonDTO maIfPtPoCommonDTO = new MaIfPtPoCommonDTO();;

	public MaIfPtPoCommonDTO getMaIfPtPoCommonDTO() 
	{
		return maIfPtPoCommonDTO;
	}

	public void setMaIfPtPoCommonDTO(MaIfPtPoCommonDTO maIfPtPoCommonDTO) 
	{
		this.maIfPtPoCommonDTO = maIfPtPoCommonDTO;
	}

}
