package enhance.dymos.mapt.mastckgoal.form;

import common.struts.BaseForm;
import enhance.dymos.mapt.mastckgoal.dto.MaMonthStockGoalCommonDTO;
import enhance.dymos.mapt.mastckgoal.dto.MaMonthStockGoalDetailDTO;

/**
 * 월별재고목표- 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maMonthStockGoalDetailForm"
 */
public class MaMonthStockGoalDetailForm extends BaseForm
{
    //========================================================================
    /** 월별재고목표 공통 */ 
    private MaMonthStockGoalCommonDTO maMonthStockGoalCommonDTO = new MaMonthStockGoalCommonDTO();
    //========================================================================
    /** 월별재고목표 상세 */
    private MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO = new MaMonthStockGoalDetailDTO();
    
	public MaMonthStockGoalCommonDTO getMaMonthStockGoalCommonDTO() 
	{
		return maMonthStockGoalCommonDTO;
	}

	public void setMaMonthStockGoalCommonDTO(MaMonthStockGoalCommonDTO maMonthStockGoalCommonDTO) 
	{
		this.maMonthStockGoalCommonDTO = maMonthStockGoalCommonDTO;
	}

	public MaMonthStockGoalDetailDTO getMaMonthStockGoalDetailDTO() 
	{
		return maMonthStockGoalDetailDTO;
	}

	public void setMaMonthStockGoalDetailDTO(MaMonthStockGoalDetailDTO maMonthStockGoalDetailDTO) 
	{
		this.maMonthStockGoalDetailDTO = maMonthStockGoalDetailDTO;
	}

}
