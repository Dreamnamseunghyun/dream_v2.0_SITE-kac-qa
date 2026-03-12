package enhance.dymos.mapt.mastckgoal.service.spring;

import java.util.List;

import enhance.dymos.mapt.mastckgoal.dao.MaMonthStockGoalListDAO;
import enhance.dymos.mapt.mastckgoal.dto.MaMonthStockGoalCommonDTO;
import enhance.dymos.mapt.mastckgoal.service.MaMonthStockGoalListService;

/**
 * 월별재고목표 - 목록 serviceimpl
 * @author kim21017
 * @version
 * @since 1.0
 * 
 * @spring.bean id="maMonthStockGoalListServiceTarget"
 * @spring.txbn id="maMonthStockGoalListService"
 * @spring.property name="maMonthStockGoalListDAO" ref="maMonthStockGoalListDAO"
 */
public class MaMonthStockGoalListServiceImpl implements MaMonthStockGoalListService
{
    private MaMonthStockGoalListDAO maMonthStockGoalListDAO = null;

    public MaMonthStockGoalListDAO getMaMonthStockGoalListDAO() 
    {
		return maMonthStockGoalListDAO;
	}

	public void setMaMonthStockGoalListDAO(MaMonthStockGoalListDAO maMonthStockGoalListDAO) 
	{
		this.maMonthStockGoalListDAO = maMonthStockGoalListDAO;
	}

	public List findList(MaMonthStockGoalCommonDTO maMonthStockGoalCommonDTO)
    {      
        return maMonthStockGoalListDAO.findList(maMonthStockGoalCommonDTO);
    }

	public int deleteList(String compNo, String[] deleteRows, String[] deleteRowsExt) throws Exception
	{
        int result = 0;

        if(!deleteRows.equals(null)){
        	for (int i = 0; i < deleteRows.length; i++) {
        		result = result + maMonthStockGoalListDAO.deleteList(compNo, deleteRows[i],deleteRowsExt[i]);
			}
        }
        return result;
    }
}

