package intf.enhance.dymos.erp.mapt.mamstr.form;

import common.struts.BaseForm;
import intf.enhance.dymos.erp.mapt.mamstr.dto.MaIfPtMstrCommonDTO;

/**
 * 자재마스터 Interface - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maIfPtMstrListForm"
 */
public class MaIfPtMstrListForm extends BaseForm
{    
    //===============================================================
    private MaIfPtMstrCommonDTO maIfPtMstrCommonDTO = new MaIfPtMstrCommonDTO();;

	public MaIfPtMstrCommonDTO getMaIfPtMstrCommonDTO() 
	{
		return maIfPtMstrCommonDTO;
	}

	public void setMaIfPtMstrCommonDTO(MaIfPtMstrCommonDTO maIfPtMstrCommonDTO) 
	{
		this.maIfPtMstrCommonDTO = maIfPtMstrCommonDTO;
	}

}
