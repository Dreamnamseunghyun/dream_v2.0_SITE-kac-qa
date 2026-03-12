package intf.enhance.dymos.erp.mapt.mastock.form;

import common.struts.BaseForm;
import intf.enhance.dymos.erp.mapt.mastock.dto.MaIfPtStockCommonDTO;

/**
 * 재고 Interface - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maIfPtStockListForm"
 */
public class MaIfPtStockListForm extends BaseForm
{    
    //===============================================================
    private MaIfPtStockCommonDTO maIfPtStockCommonDTO = new MaIfPtStockCommonDTO();;

	public MaIfPtStockCommonDTO getMaIfPtStockCommonDTO() 
	{
		return maIfPtStockCommonDTO;
	}

	public void setMaIfPtStockCommonDTO(MaIfPtStockCommonDTO maIfPtStockCommonDTO) 
	{
		this.maIfPtStockCommonDTO = maIfPtStockCommonDTO;
	}

}
