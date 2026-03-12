package intf.enhance.dymos.erp.mapt.marec.form;

import common.struts.BaseForm;
import intf.enhance.dymos.erp.mapt.marec.dto.MaIfPtRecCommonDTO;

/**
 * Interface - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maIfPtRecListForm"
 */
public class MaIfPtRecListForm extends BaseForm
{    
    //===============================================================
    private MaIfPtRecCommonDTO maIfPtRecCommonDTO = new MaIfPtRecCommonDTO();;

	public MaIfPtRecCommonDTO getMaIfPtRecCommonDTO() 
	{
		return maIfPtRecCommonDTO;
	}

	public void setMaIfPtRecCommonDTO(MaIfPtRecCommonDTO maIfPtRecCommonDTO) 
	{
		this.maIfPtRecCommonDTO = maIfPtRecCommonDTO;
	}

}
