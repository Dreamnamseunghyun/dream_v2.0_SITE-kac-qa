package enhance.dymos.mapt.mastckgoal.form;

import common.struts.BaseForm;
import enhance.dymos.mapt.mastckgoal.dto.MaMonthStockGoalCommonDTO;

/**
 * 월별재고목표 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maMonthStockGoalListForm"
 */
public class MaMonthStockGoalListForm extends BaseForm
{    
    //===============================================================
    /** 월별재고목표 공통 */
    private MaMonthStockGoalCommonDTO maMonthStockGoalCommonDTO = new MaMonthStockGoalCommonDTO();;

	public MaMonthStockGoalCommonDTO getMaMonthStockGoalCommonDTO() 
	{
		return maMonthStockGoalCommonDTO;
	}

	public void setMaMonthStockGoalCommonDTO(MaMonthStockGoalCommonDTO maMonthStockGoalCommonDTO) 
	{
		this.maMonthStockGoalCommonDTO = maMonthStockGoalCommonDTO;
	}
}
