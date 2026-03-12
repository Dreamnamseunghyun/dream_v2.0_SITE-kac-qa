package enhance.dymos.magkpi.mastock.form;

import common.struts.BaseForm;
import enhance.dymos.magkpi.mastock.dto.MaGlStockCommonDTO;

/**
 * 공장별 현재고 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maGlStockListForm"
 */
public class MaGlStockListForm extends BaseForm
{    
    //===============================================================
    /** 공장별 현재고 공통 */
    private MaGlStockCommonDTO maGlStockCommonDTO = new MaGlStockCommonDTO();
    
    public MaGlStockCommonDTO getMaGlStockCommonDTO() 
	{
		return maGlStockCommonDTO;
	}

	public void setMaGlStockCommonDTO(MaGlStockCommonDTO maGlStockCommonDTO) 
	{
		this.maGlStockCommonDTO = maGlStockCommonDTO;
	}
}
