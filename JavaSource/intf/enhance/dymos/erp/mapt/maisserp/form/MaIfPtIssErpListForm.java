package intf.enhance.dymos.erp.mapt.maisserp.form;

import common.struts.BaseForm;
import intf.enhance.dymos.erp.mapt.maisserp.dto.MaIfPtIssErpCommonDTO;

/**
 * 자재출고처리내역 Interface - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maIfPtIssErpListForm"
 */
public class MaIfPtIssErpListForm extends BaseForm
{    
    //===============================================================
    private MaIfPtIssErpCommonDTO maIfPtIssErpCommonDTO = new MaIfPtIssErpCommonDTO();;

	public MaIfPtIssErpCommonDTO getMaIfPtIssErpCommonDTO() 
	{
		return maIfPtIssErpCommonDTO;
	}

	public void setMaIfPtIssErpCommonDTO(MaIfPtIssErpCommonDTO maIfPtIssErpCommonDTO) 
	{
		this.maIfPtIssErpCommonDTO = maIfPtIssErpCommonDTO;
	}

}
